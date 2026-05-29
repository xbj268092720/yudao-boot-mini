package faceverify;

import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Matrix;
import android.graphics.Rect;
import android.graphics.YuvImage;
import androidx.core.view.ViewCompat;
import com.alipay.zoloz.toyger.SgomInfoManager;
import com.alipay.zoloz.toyger.blob.FaceDataFrameInfo;
import com.dtf.toyger.base.HandlerThreadPool;
import com.dtf.toyger.base.algorithm.TGFrame;
import java.io.ByteArrayOutputStream;
import java.nio.ByteBuffer;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;

/* loaded from: classes2.dex */
public class k0 {
    /* JADX WARN: Removed duplicated region for block: B:38:0x00a0  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Bitmap a(TGFrame tGFrame, int i, boolean z) throws NoSuchAlgorithmException {
        char c;
        String str;
        int i2;
        MessageDigest messageDigest;
        boolean z2;
        Bitmap bitmapDecodeByteArray;
        MessageDigest messageDigest2;
        MessageDigest messageDigest3;
        MessageDigest messageDigest4;
        boolean z3;
        MessageDigest messageDigest5;
        MessageDigest messageDigest6;
        boolean z4;
        MessageDigest messageDigest7;
        MessageDigest messageDigest8;
        boolean z5;
        MessageDigest messageDigest9;
        int[] iArr;
        int width = i;
        if (tGFrame == null) {
            return null;
        }
        switch (tGFrame.frameMode) {
            case 0:
                c = 0;
                break;
            case 1:
                c = 1;
                break;
            case 2:
                c = 2;
                break;
            case 3:
                c = 3;
                break;
            case 4:
            case 6:
                c = 4;
                break;
            case 5:
                c = 6;
                break;
            default:
                c = 65535;
                break;
        }
        if (c < 0) {
            return null;
        }
        byte[] bArr = tGFrame.data;
        int i3 = tGFrame.width;
        int i4 = tGFrame.height;
        if (c == 0) {
            str = "%02X";
            i2 = -1637885684;
            StringBuilder sb = new StringBuilder();
            try {
                messageDigest = MessageDigest.getInstance("MD5");
                try {
                    messageDigest.update(bArr);
                } catch (NoSuchAlgorithmException unused) {
                }
            } catch (NoSuchAlgorithmException unused2) {
                messageDigest = null;
            }
            if (messageDigest != null) {
                for (byte b : messageDigest.digest()) {
                    sb.append(String.format(str, Byte.valueOf(b)));
                }
            }
            String lowerCase = sb.toString().toLowerCase();
            FaceDataFrameInfo.info_cache_bak = lowerCase;
            int i5 = 0;
            while (true) {
                if (i5 >= HandlerThreadPool.result_image_frame_hash.size()) {
                    z2 = false;
                } else if (!HandlerThreadPool.result_image_frame_hash.get(i5).equals(lowerCase)) {
                    i5++;
                } else {
                    z2 = true;
                }
            }
            SgomInfoManager.updateSgomInfo(47450968, null);
            if (!z2) {
                HandlerThreadPool.check_image_frame_result.add(1);
            }
            YuvImage yuvImage = new YuvImage(bArr, 17, i3, i4, null);
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            yuvImage.compressToJpeg(new Rect(0, 0, i3, i4), 100, byteArrayOutputStream);
            try {
                byte[] byteArray = byteArrayOutputStream.toByteArray();
                bitmapDecodeByteArray = BitmapFactory.decodeByteArray(byteArray, 0, byteArray.length);
            } catch (OutOfMemoryError | Error unused3) {
                bitmapDecodeByteArray = null;
            }
            String strValueOf = String.valueOf(System.identityHashCode(bitmapDecodeByteArray));
            StringBuilder sb2 = new StringBuilder();
            try {
                messageDigest2 = MessageDigest.getInstance("MD5");
                try {
                    messageDigest2.update(strValueOf.getBytes());
                } catch (NoSuchAlgorithmException unused4) {
                }
            } catch (NoSuchAlgorithmException unused5) {
                messageDigest2 = null;
            }
            if (messageDigest2 != null) {
                for (byte b2 : messageDigest2.digest()) {
                    sb2.append(String.format(str, Byte.valueOf(b2)));
                }
            }
            String lowerCase2 = sb2.toString().toLowerCase();
            HandlerThreadPool.result_image_frame_hash.add(lowerCase2);
            FaceDataFrameInfo.info_cache = lowerCase2;
            SgomInfoManager.updateSgomInfo(-1637885684, null);
        } else if (c == 3) {
            str = "%02X";
            i2 = -1637885684;
            bitmapDecodeByteArray = Bitmap.createBitmap(i3, i4, Bitmap.Config.ARGB_8888);
            bitmapDecodeByteArray.copyPixelsFromBuffer(ByteBuffer.wrap(bArr));
        } else if (c == 4) {
            int length = bArr.length;
            if (length == 0) {
                iArr = null;
            } else {
                int i6 = length % 3 != 0 ? 1 : 0;
                int i7 = (length / 3) + i6;
                int[] iArr2 = new int[i7];
                if (i6 == 0) {
                    for (int i8 = 0; i8 < i7; i8++) {
                        int i9 = i8 * 3;
                        iArr2[i8] = (g.a(bArr[i9]) << 16) | (g.a(bArr[i9 + 1]) << 8) | g.a(bArr[i9 + 2]) | ViewCompat.MEASURED_STATE_MASK;
                    }
                } else {
                    int i10 = 0;
                    while (true) {
                        int i11 = i7 - 1;
                        if (i10 < i11) {
                            int i12 = i10 * 3;
                            iArr2[i10] = (g.a(bArr[i12]) << 16) | (g.a(bArr[i12 + 1]) << 8) | g.a(bArr[i12 + 2]) | ViewCompat.MEASURED_STATE_MASK;
                            i10++;
                        } else {
                            iArr2[i11] = -16777216;
                        }
                    }
                }
                iArr = iArr2;
            }
            if (iArr == null) {
                bitmapDecodeByteArray = null;
                str = "%02X";
                i2 = -1637885684;
            } else {
                str = "%02X";
                i2 = -1637885684;
                bitmapDecodeByteArray = Bitmap.createBitmap(iArr, 0, i3, i3, i4, Bitmap.Config.ARGB_8888);
            }
        }
        SgomInfoManager.updateSgomInfo(-1917552295, null);
        if (bitmapDecodeByteArray == null) {
            return null;
        }
        String strValueOf2 = String.valueOf(System.identityHashCode(bitmapDecodeByteArray));
        StringBuilder sb3 = new StringBuilder();
        try {
            messageDigest3 = MessageDigest.getInstance("MD5");
            try {
                messageDigest3.update(strValueOf2.getBytes());
            } catch (NoSuchAlgorithmException unused6) {
            }
        } catch (NoSuchAlgorithmException unused7) {
            messageDigest3 = null;
        }
        if (messageDigest3 != null) {
            for (byte b3 : messageDigest3.digest()) {
                sb3.append(String.format(str, Byte.valueOf(b3)));
            }
        }
        FaceDataFrameInfo.info_cache = sb3.toString().toLowerCase();
        SgomInfoManager.updateSgomInfo(i2, null);
        int i13 = tGFrame.rotation;
        String strValueOf3 = String.valueOf(System.identityHashCode(bitmapDecodeByteArray));
        StringBuilder sb4 = new StringBuilder();
        try {
            messageDigest4 = MessageDigest.getInstance("MD5");
            try {
                messageDigest4.update(strValueOf3.getBytes());
            } catch (NoSuchAlgorithmException unused8) {
            }
        } catch (NoSuchAlgorithmException unused9) {
            messageDigest4 = null;
        }
        if (messageDigest4 != null) {
            for (byte b4 : messageDigest4.digest()) {
                sb4.append(String.format(str, Byte.valueOf(b4)));
            }
        }
        String lowerCase3 = sb4.toString().toLowerCase();
        FaceDataFrameInfo.info_cache_bak = lowerCase3;
        SgomInfoManager.updateSgomInfo(-888356471, null);
        int i14 = 0;
        while (true) {
            if (i14 >= HandlerThreadPool.result_image_frame_hash.size()) {
                z3 = false;
            } else if (!HandlerThreadPool.result_image_frame_hash.get(i14).equals(lowerCase3)) {
                i14++;
            } else {
                z3 = true;
            }
        }
        if (!z3) {
            HandlerThreadPool.check_image_frame_result.add(1);
        }
        int width2 = bitmapDecodeByteArray.getWidth();
        int height = bitmapDecodeByteArray.getHeight();
        Matrix matrix = new Matrix();
        matrix.setRotate(i13);
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(bitmapDecodeByteArray, 0, 0, width2, height, matrix, false);
        String strValueOf4 = String.valueOf(System.identityHashCode(bitmapCreateBitmap));
        StringBuilder sb5 = new StringBuilder();
        try {
            messageDigest5 = MessageDigest.getInstance("MD5");
            try {
                messageDigest5.update(strValueOf4.getBytes());
            } catch (NoSuchAlgorithmException unused10) {
            }
        } catch (NoSuchAlgorithmException unused11) {
            messageDigest5 = null;
        }
        if (messageDigest5 != null) {
            for (byte b5 : messageDigest5.digest()) {
                sb5.append(String.format(str, Byte.valueOf(b5)));
            }
        }
        String lowerCase4 = sb5.toString().toLowerCase();
        FaceDataFrameInfo.info_cache = lowerCase4;
        SgomInfoManager.updateSgomInfo(47393405, null);
        HandlerThreadPool.result_image_frame_hash.add(lowerCase4);
        if (!bitmapCreateBitmap.equals(bitmapDecodeByteArray)) {
            bitmapDecodeByteArray.recycle();
        }
        SgomInfoManager.updateSgomInfo(2100103573, null);
        if (z) {
            SgomInfoManager.updateSgomInfo(i2, null);
            if (bitmapCreateBitmap == null) {
                bitmapCreateBitmap = null;
            } else {
                String strValueOf5 = String.valueOf(System.identityHashCode(bitmapCreateBitmap));
                StringBuilder sb6 = new StringBuilder();
                try {
                    messageDigest8 = MessageDigest.getInstance("MD5");
                    try {
                        messageDigest8.update(strValueOf5.getBytes());
                    } catch (NoSuchAlgorithmException unused12) {
                    }
                } catch (NoSuchAlgorithmException unused13) {
                    messageDigest8 = null;
                }
                if (messageDigest8 != null) {
                    for (byte b6 : messageDigest8.digest()) {
                        sb6.append(String.format(str, Byte.valueOf(b6)));
                    }
                }
                String lowerCase5 = sb6.toString().toLowerCase();
                FaceDataFrameInfo.info_cache_bak = lowerCase5;
                SgomInfoManager.updateSgomInfo(-888356471, null);
                int i15 = 0;
                while (true) {
                    if (i15 >= HandlerThreadPool.result_image_frame_hash.size()) {
                        z5 = false;
                    } else if (!HandlerThreadPool.result_image_frame_hash.get(i15).equals(lowerCase5)) {
                        i15++;
                    } else {
                        z5 = true;
                    }
                }
                if (!z5) {
                    HandlerThreadPool.check_image_frame_result.add(1);
                }
                Matrix matrix2 = new Matrix();
                matrix2.setValues(new float[]{-1.0f, 0.0f, 0.0f, 0.0f, 1.0f, 0.0f, 0.0f, 0.0f, 1.0f});
                Bitmap bitmapCreateBitmap2 = Bitmap.createBitmap(bitmapCreateBitmap, 0, 0, bitmapCreateBitmap.getWidth(), bitmapCreateBitmap.getHeight(), matrix2, true);
                bitmapCreateBitmap.recycle();
                String strValueOf6 = String.valueOf(System.identityHashCode(bitmapCreateBitmap2));
                StringBuilder sb7 = new StringBuilder();
                try {
                    messageDigest9 = MessageDigest.getInstance("MD5");
                    try {
                        messageDigest9.update(strValueOf6.getBytes());
                    } catch (NoSuchAlgorithmException unused14) {
                    }
                } catch (NoSuchAlgorithmException unused15) {
                    messageDigest9 = null;
                }
                if (messageDigest9 != null) {
                    for (byte b7 : messageDigest9.digest()) {
                        sb7.append(String.format(str, Byte.valueOf(b7)));
                    }
                }
                String lowerCase6 = sb7.toString().toLowerCase();
                FaceDataFrameInfo.info_cache = lowerCase6;
                SgomInfoManager.updateSgomInfo(47393405, null);
                HandlerThreadPool.result_image_frame_hash.add(lowerCase6);
                bitmapCreateBitmap = bitmapCreateBitmap2;
            }
            SgomInfoManager.updateSgomInfo(2100103573, null);
        }
        if (bitmapCreateBitmap != null) {
            if (bitmapCreateBitmap.getWidth() <= width || width <= 0) {
                width = bitmapCreateBitmap.getWidth();
            }
            if (width != tGFrame.width) {
                String strValueOf7 = String.valueOf(System.identityHashCode(bitmapCreateBitmap));
                StringBuilder sb8 = new StringBuilder();
                try {
                    messageDigest6 = MessageDigest.getInstance("MD5");
                    try {
                        messageDigest6.update(strValueOf7.getBytes());
                    } catch (NoSuchAlgorithmException unused16) {
                    }
                } catch (NoSuchAlgorithmException unused17) {
                    messageDigest6 = null;
                }
                if (messageDigest6 != null) {
                    for (byte b8 : messageDigest6.digest()) {
                        sb8.append(String.format(str, Byte.valueOf(b8)));
                    }
                }
                String lowerCase7 = sb8.toString().toLowerCase();
                FaceDataFrameInfo.info_cache_bak = lowerCase7;
                int i16 = 0;
                while (true) {
                    if (i16 >= HandlerThreadPool.result_image_frame_hash.size()) {
                        z4 = false;
                    } else if (!HandlerThreadPool.result_image_frame_hash.get(i16).equals(lowerCase7)) {
                        i16++;
                    } else {
                        z4 = true;
                    }
                }
                SgomInfoManager.updateSgomInfo(-1662748464, null);
                if (!z4) {
                    HandlerThreadPool.check_image_frame_result.add(1);
                }
                bitmapCreateBitmap = g.a(bitmapCreateBitmap, width);
                String strValueOf8 = String.valueOf(System.identityHashCode(bitmapCreateBitmap));
                StringBuilder sb9 = new StringBuilder();
                try {
                    messageDigest7 = MessageDigest.getInstance("MD5");
                    try {
                        messageDigest7.update(strValueOf8.getBytes());
                    } catch (NoSuchAlgorithmException unused18) {
                    }
                } catch (NoSuchAlgorithmException unused19) {
                    messageDigest7 = null;
                }
                if (messageDigest7 != null) {
                    for (byte b9 : messageDigest7.digest()) {
                        sb9.append(String.format(str, Byte.valueOf(b9)));
                    }
                }
                String lowerCase8 = sb9.toString().toLowerCase();
                FaceDataFrameInfo.info_cache = lowerCase8;
                SgomInfoManager.updateSgomInfo(537768257, null);
                HandlerThreadPool.result_image_frame_hash.add(lowerCase8);
            }
        } else {
            bitmapCreateBitmap = null;
        }
        SgomInfoManager.updateSgomInfo(-1221899931, null);
        return bitmapCreateBitmap;
    }
}
