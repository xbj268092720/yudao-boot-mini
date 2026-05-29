package com.dtf.face.utils;

import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Matrix;
import android.graphics.Rect;
import android.graphics.YuvImage;
import com.dtf.face.camera.CameraData;
import java.io.ByteArrayOutputStream;
import java.nio.ByteBuffer;
import java.nio.ReadOnlyBufferException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes.dex */
public class CameraUtil {
    public static ArrayList<ByteBuffer> bytesToBufferList(List<byte[]> list) {
        if (list == null) {
            return new ArrayList<>();
        }
        ArrayList<ByteBuffer> arrayList = new ArrayList<>();
        Iterator<byte[]> it = list.iterator();
        while (it.hasNext()) {
            try {
                arrayList.add(ByteBuffer.wrap(it.next()));
            } catch (Throwable unused) {
            }
        }
        return arrayList;
    }

    public static int calculateInSampleSize(BitmapFactory.Options options, int i, int i2) {
        int i3 = options.outHeight;
        int i4 = options.outWidth;
        int i5 = 1;
        if (i3 > i2 || i4 > i) {
            int i6 = i3 / 2;
            int i7 = i4 / 2;
            while (i6 / i5 >= i2 && i7 / i5 >= i) {
                i5 *= 2;
            }
        }
        return i5;
    }

    public static byte[] cameraDataToByte(CameraData cameraData) {
        ByteBuffer colorData = cameraData.getColorData();
        byte[] bArr = null;
        try {
            byte[] bArrArray = colorData.array();
            bArr = new byte[bArrArray.length];
            System.arraycopy(bArrArray, 0, bArr, 0, bArrArray.length);
            return bArr;
        } catch (ReadOnlyBufferException unused) {
            if (bArr != null) {
                return bArr;
            }
            byte[] bArr2 = new byte[colorData.remaining()];
            colorData.get(bArr2);
            return bArr2;
        } catch (UnsupportedOperationException unused2) {
            if (bArr != null) {
                return bArr;
            }
            byte[] bArr3 = new byte[colorData.remaining()];
            colorData.get(bArr3);
            return bArr3;
        } catch (Throwable th) {
            if (bArr == null) {
                colorData.get(new byte[colorData.remaining()]);
            }
            throw th;
        }
    }

    public static Bitmap toBitmap(CameraData cameraData) {
        if (cameraData == null) {
            return null;
        }
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        try {
            new YuvImage(cameraData.getColorData().array(), 17, cameraData.getPreviewWidth(), cameraData.getPreviewHeight(), null).compressToJpeg(new Rect(0, 0, cameraData.getPreviewWidth(), cameraData.getPreviewHeight()), 100, byteArrayOutputStream);
            byte[] byteArray = byteArrayOutputStream.toByteArray();
            Bitmap bitmapDecodeByteArray = BitmapFactory.decodeByteArray(byteArray, 0, byteArray.length);
            if (bitmapDecodeByteArray == null) {
                MiscUtil.safeClose(byteArrayOutputStream);
                return null;
            }
            Matrix matrix = new Matrix();
            matrix.setRotate(cameraData.getRotateAngle());
            Bitmap bitmapCreateBitmap = Bitmap.createBitmap(bitmapDecodeByteArray, 0, 0, bitmapDecodeByteArray.getWidth(), bitmapDecodeByteArray.getHeight(), matrix, false);
            if (bitmapDecodeByteArray != bitmapCreateBitmap && !bitmapDecodeByteArray.isRecycled()) {
                bitmapDecodeByteArray.recycle();
            }
            MiscUtil.safeClose(byteArrayOutputStream);
            return bitmapCreateBitmap;
        } catch (Throwable unused) {
            MiscUtil.safeClose(byteArrayOutputStream);
            return null;
        }
    }

    public static ArrayList<ByteBuffer> toBufferList(List<CameraData> list) {
        if (list == null) {
            return new ArrayList<>();
        }
        ArrayList<ByteBuffer> arrayList = new ArrayList<>();
        Iterator<CameraData> it = list.iterator();
        while (it.hasNext()) {
            try {
                arrayList.add(it.next().getColorData());
            } catch (Throwable unused) {
            }
        }
        return arrayList;
    }
}
