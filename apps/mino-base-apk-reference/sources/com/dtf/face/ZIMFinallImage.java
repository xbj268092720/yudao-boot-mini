package com.dtf.face;

import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Matrix;
import android.graphics.Rect;
import android.graphics.YuvImage;
import com.dtf.face.utils.CameraUtil;
import com.dtf.face.utils.MiscUtil;
import com.dtf.toyger.base.face.ToygerFaceAttr;
import io.rong.rtslog.RtsLogConst;
import java.io.ByteArrayOutputStream;
import java.util.ArrayList;

/* loaded from: classes.dex */
public class ZIMFinallImage {
    public static ZIMFinallImage a = new ZIMFinallImage();
    public byte[] b;
    public int c;
    public int d;
    public int e;
    public Bitmap f = null;
    public ArrayList<ToygerFaceAttr> g;
    public byte[] h;
    public ToygerFaceAttr i;

    public static ZIMFinallImage getInstance() {
        return a;
    }

    public byte[] a() {
        Bitmap bitmapA = a(this.b, this.c, this.d, this.e, true);
        if (bitmapA != null) {
            return MiscUtil.bitmap2Bytes(bitmapA);
        }
        return null;
    }

    public void clean() {
        ArrayList<ToygerFaceAttr> arrayList = this.g;
        if (arrayList != null) {
            arrayList.clear();
        }
        this.g = new ArrayList<>();
        this.h = null;
        this.i = null;
    }

    public String getAttrArrayString() {
        StringBuilder sb = new StringBuilder("[");
        if (this.g != null) {
            for (int i = 0; i < this.g.size(); i++) {
                ToygerFaceAttr toygerFaceAttr = this.g.get(i);
                if (i != 0) {
                    sb.append(RtsLogConst.COMMA);
                }
                sb.append(toygerFaceAttr.toString());
            }
        }
        sb.append("]");
        return sb.toString();
    }

    public void release() {
        clean();
    }

    public final synchronized Bitmap a(byte[] bArr, int i, int i2, int i3, boolean z) {
        Bitmap bitmap = this.f;
        if (bitmap != null) {
            return bitmap;
        }
        if (bArr == null || i == 0 || i2 == 0) {
            return null;
        }
        try {
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            new YuvImage(bArr, 17, i, i2, null).compressToJpeg(new Rect(0, 0, i, i2), 100, byteArrayOutputStream);
            byte[] byteArray = byteArrayOutputStream.toByteArray();
            BitmapFactory.Options options = new BitmapFactory.Options();
            options.inJustDecodeBounds = true;
            BitmapFactory.decodeByteArray(byteArray, 0, byteArray.length, options);
            options.inSampleSize = CameraUtil.calculateInSampleSize(options, options.outWidth / 2, options.outHeight / 2);
            options.inJustDecodeBounds = false;
            options.inPreferredConfig = Bitmap.Config.ARGB_8888;
            options.inPurgeable = true;
            options.inInputShareable = true;
            Bitmap bitmapDecodeByteArray = BitmapFactory.decodeByteArray(byteArray, 0, byteArray.length, options);
            if (bitmapDecodeByteArray != null) {
                Matrix matrix = new Matrix();
                matrix.setRotate(i3);
                Bitmap bitmapCreateBitmap = Bitmap.createBitmap(bitmapDecodeByteArray, 0, 0, bitmapDecodeByteArray.getWidth(), bitmapDecodeByteArray.getHeight(), matrix, false);
                if (z) {
                    Matrix matrix2 = new Matrix();
                    matrix2.setValues(new float[]{-1.0f, 0.0f, 0.0f, 0.0f, 1.0f, 0.0f, 0.0f, 0.0f, 1.0f});
                    Bitmap bitmapCreateBitmap2 = Bitmap.createBitmap(bitmapCreateBitmap, 0, 0, bitmapCreateBitmap.getWidth(), bitmapCreateBitmap.getHeight(), matrix2, true);
                    if (bitmapCreateBitmap != bitmapCreateBitmap2) {
                        bitmapCreateBitmap.recycle();
                    }
                    bitmapCreateBitmap = bitmapCreateBitmap2;
                }
                if (bitmapDecodeByteArray != bitmapCreateBitmap && !bitmapDecodeByteArray.isRecycled()) {
                    bitmapDecodeByteArray.recycle();
                }
                this.f = bitmapCreateBitmap;
            }
        } catch (Exception unused) {
        }
        return this.f;
    }
}
