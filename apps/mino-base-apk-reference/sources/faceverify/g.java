package faceverify;

import android.graphics.Bitmap;
import android.graphics.Matrix;
import android.text.TextUtils;
import android.util.Pair;
import androidx.core.view.MotionEventCompat;
import androidx.core.view.ViewCompat;
import com.alipay.zoloz.toyger.SgomInfoManager;
import com.alipay.zoloz.toyger.blob.FaceDataFrameInfo;
import com.dtf.face.ToygerConst;
import com.dtf.face.network.model.Meta;
import com.dtf.face.network.request.ValidateParams;
import com.dtf.toyger.base.HandlerThreadPool;
import com.dtf.toyger.base.algorithm.TGFrame;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.lang.reflect.Array;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.List;
import java.util.Map;

/* loaded from: classes2.dex */
public class g {
    public static int a(byte b) {
        return (((b >> 4) & 15) * 16) + (b & 15);
    }

    public static String a(int i) {
        switch (i) {
            case 0:
                return "noLiveness";
            case 1:
                return "blink";
            case 2:
                return "headLeft";
            case 3:
                return "headRight";
            case 4:
            default:
                return "null";
            case 5:
                return ToygerConst.TOYGER_UI_MSG_LIP_MOVEMENT;
            case 6:
                return a0.KEY_PHOTINUS_CONFIG;
            case 7:
                return "nearFar";
            case 8:
                return "equipment";
        }
    }

    /* JADX WARN: Can't wrap try/catch for region: R(23:6|(3:66|7|(2:68|8))|11|(3:13|(1:15)|70)|16|(2:17|(2:19|(1:21)(2:72|22))(2:71|23))|24|(1:26)|27|(14:32|(1:34)|36|64|37|41|62|42|60|43|(3:47|(1:49)|73)|50|(1:52)(1:53)|54)(1:31)|35|36|64|37|41|62|42|60|43|(0)|50|(0)(0)|54) */
    /* JADX WARN: Code restructure failed: missing block: B:39:0x00af, code lost:
    
        r10 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:40:0x00b0, code lost:
    
        com.dtf.face.log.RecordService.getInstance().recordException(r10);
     */
    /* JADX WARN: Code restructure failed: missing block: B:45:0x00c8, code lost:
    
        r12 = null;
     */
    /* JADX WARN: Removed duplicated region for block: B:47:0x00cb  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x00ef  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x00f8  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static byte[] a(TGFrame tGFrame, int i, float f, String str, boolean z) throws NoSuchAlgorithmException, IOException {
        byte[] byteArray;
        Bitmap bitmapA;
        MessageDigest messageDigest;
        boolean z2;
        int i2;
        MessageDigest messageDigest2;
        k0 k0Var = new k0();
        System.currentTimeMillis();
        if (tGFrame == null || (bitmapA = k0Var.a(tGFrame, i, false)) == null) {
            byteArray = null;
        } else {
            String strValueOf = String.valueOf(System.identityHashCode(bitmapA));
            StringBuilder sb = new StringBuilder();
            try {
                messageDigest = MessageDigest.getInstance("MD5");
                try {
                    messageDigest.update(strValueOf.getBytes());
                } catch (NoSuchAlgorithmException unused) {
                }
            } catch (NoSuchAlgorithmException unused2) {
                messageDigest = null;
            }
            if (messageDigest != null) {
                for (byte b : messageDigest.digest()) {
                    sb.append(String.format("%02X", Byte.valueOf(b)));
                }
            }
            String lowerCase = sb.toString().toLowerCase();
            FaceDataFrameInfo.info_cache_bak = lowerCase;
            int i3 = 0;
            while (true) {
                if (i3 >= HandlerThreadPool.result_image_frame_hash.size()) {
                    z2 = false;
                    break;
                }
                if (HandlerThreadPool.result_image_frame_hash.get(i3).equals(lowerCase)) {
                    z2 = true;
                    break;
                }
                i3++;
            }
            SgomInfoManager.updateSgomInfo(1424421581, null);
            if (!z2) {
                HandlerThreadPool.check_image_frame_result.add(1);
            }
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            if (f > 1.0f || f <= 0.0f) {
                if (f <= 0.0f) {
                    i2 = 70;
                }
                bitmapA.compress(Bitmap.CompressFormat.JPEG, i2, byteArrayOutputStream);
                byteArrayOutputStream.flush();
                byteArrayOutputStream.close();
                byteArray = byteArrayOutputStream.toByteArray();
                StringBuilder sb2 = new StringBuilder();
                messageDigest2 = MessageDigest.getInstance("MD5");
                messageDigest2.update(byteArray);
                if (messageDigest2 != null) {
                    for (byte b2 : messageDigest2.digest()) {
                        sb2.append(String.format("%02X", Byte.valueOf(b2)));
                    }
                }
                String lowerCase2 = !TextUtils.isEmpty(tGFrame.md5) ? sb2.toString().toLowerCase() : tGFrame.md5;
                HandlerThreadPool.result_image_frame_hash.add(lowerCase2);
                FaceDataFrameInfo.info_cache = lowerCase2;
                SgomInfoManager.updateSgomInfo(1186066869, null);
            } else {
                f *= 100.0f;
            }
            i2 = (int) f;
            bitmapA.compress(Bitmap.CompressFormat.JPEG, i2, byteArrayOutputStream);
            byteArrayOutputStream.flush();
            byteArrayOutputStream.close();
            byteArray = byteArrayOutputStream.toByteArray();
            StringBuilder sb22 = new StringBuilder();
            messageDigest2 = MessageDigest.getInstance("MD5");
            messageDigest2.update(byteArray);
            if (messageDigest2 != null) {
            }
            if (!TextUtils.isEmpty(tGFrame.md5)) {
            }
            HandlerThreadPool.result_image_frame_hash.add(lowerCase2);
            FaceDataFrameInfo.info_cache = lowerCase2;
            SgomInfoManager.updateSgomInfo(1186066869, null);
        }
        SgomInfoManager.updateSgomInfo(-1574272955, null);
        return byteArray;
    }

    public static void b(Meta meta, ValidateParams validateParams) {
        if (meta != null) {
            String ossPhotinusMetaFile = validateParams.getOssPhotinusMetaFile();
            String ossPhotinusVideoFile = validateParams.getOssPhotinusVideoFile();
            Map<String, Object> map = meta.collectInfo;
            if (map != null) {
                if (ossPhotinusMetaFile != null) {
                    map.put("photinusMetadataFileId", ossPhotinusMetaFile);
                }
                if (ossPhotinusVideoFile != null) {
                    meta.collectInfo.put("photinusVideoFileId", ossPhotinusVideoFile);
                }
            }
        }
    }

    public static Bitmap a(Bitmap bitmap, int i, boolean z) {
        int[] iArr;
        int i2 = i;
        Bitmap bitmapCopy = z ? bitmap : bitmap.copy(bitmap.getConfig(), true);
        if (i2 < 1) {
            return null;
        }
        int width = bitmapCopy.getWidth();
        int height = bitmapCopy.getHeight();
        int i3 = width * height;
        int[] iArr2 = new int[i3];
        bitmapCopy.getPixels(iArr2, 0, width, 0, 0, width, height);
        int i4 = width - 1;
        int i5 = height - 1;
        int i6 = i2 + i2 + 1;
        int[] iArr3 = new int[i3];
        int[] iArr4 = new int[i3];
        int[] iArr5 = new int[i3];
        int[] iArr6 = new int[Math.max(width, height)];
        int i7 = (i6 + 1) >> 1;
        int i8 = i7 * i7;
        int i9 = i8 * 256;
        int[] iArr7 = new int[i9];
        for (int i10 = 0; i10 < i9; i10++) {
            iArr7[i10] = i10 / i8;
        }
        int[][] iArr8 = (int[][]) Array.newInstance((Class<?>) Integer.TYPE, i6, 3);
        int i11 = i2 + 1;
        int i12 = 0;
        int i13 = 0;
        int i14 = 0;
        while (i12 < height) {
            Bitmap bitmap2 = bitmapCopy;
            int i15 = height;
            int i16 = 0;
            int i17 = 0;
            int i18 = 0;
            int i19 = 0;
            int i20 = 0;
            int i21 = 0;
            int i22 = 0;
            int i23 = 0;
            int i24 = -i2;
            int i25 = 0;
            while (i24 <= i2) {
                int i26 = i5;
                int[] iArr9 = iArr6;
                int i27 = iArr2[i13 + Math.min(i4, Math.max(i24, 0))];
                int[] iArr10 = iArr8[i24 + i2];
                iArr10[0] = (i27 & 16711680) >> 16;
                iArr10[1] = (i27 & MotionEventCompat.ACTION_POINTER_INDEX_MASK) >> 8;
                iArr10[2] = i27 & 255;
                int iAbs = i11 - Math.abs(i24);
                int i28 = iArr10[0];
                i17 += i28 * iAbs;
                int i29 = iArr10[1];
                i16 += i29 * iAbs;
                int i30 = iArr10[2];
                i25 += iAbs * i30;
                if (i24 > 0) {
                    i23 += i28;
                    i22 += i29;
                    i21 += i30;
                } else {
                    i20 += i28;
                    i19 += i29;
                    i18 += i30;
                }
                i24++;
                i5 = i26;
                iArr6 = iArr9;
            }
            int i31 = i5;
            int[] iArr11 = iArr6;
            int i32 = i2;
            int i33 = i25;
            int i34 = 0;
            while (i34 < width) {
                iArr3[i13] = iArr7[i17];
                iArr4[i13] = iArr7[i16];
                iArr5[i13] = iArr7[i33];
                int i35 = i17 - i20;
                int i36 = i16 - i19;
                int i37 = i33 - i18;
                int[] iArr12 = iArr8[((i32 - i2) + i6) % i6];
                int i38 = i20 - iArr12[0];
                int i39 = i19 - iArr12[1];
                int i40 = i18 - iArr12[2];
                if (i12 == 0) {
                    iArr = iArr7;
                    iArr11[i34] = Math.min(i34 + i2 + 1, i4);
                } else {
                    iArr = iArr7;
                }
                int i41 = iArr2[i14 + iArr11[i34]];
                int i42 = (i41 & 16711680) >> 16;
                iArr12[0] = i42;
                int i43 = (i41 & MotionEventCompat.ACTION_POINTER_INDEX_MASK) >> 8;
                iArr12[1] = i43;
                int i44 = i41 & 255;
                iArr12[2] = i44;
                int i45 = i23 + i42;
                int i46 = i22 + i43;
                int i47 = i21 + i44;
                i17 = i35 + i45;
                i16 = i36 + i46;
                i33 = i37 + i47;
                i32 = (i32 + 1) % i6;
                int[] iArr13 = iArr8[i32 % i6];
                int i48 = iArr13[0];
                i20 = i38 + i48;
                int i49 = iArr13[1];
                i19 = i39 + i49;
                int i50 = iArr13[2];
                i18 = i40 + i50;
                i23 = i45 - i48;
                i22 = i46 - i49;
                i21 = i47 - i50;
                i13++;
                i34++;
                iArr7 = iArr;
            }
            i14 += width;
            i12++;
            bitmapCopy = bitmap2;
            height = i15;
            i5 = i31;
            iArr6 = iArr11;
        }
        Bitmap bitmap3 = bitmapCopy;
        int i51 = i5;
        int[] iArr14 = iArr6;
        int i52 = height;
        int[] iArr15 = iArr7;
        int i53 = 0;
        while (i53 < width) {
            int i54 = -i2;
            int i55 = i6;
            int[] iArr16 = iArr2;
            int i56 = 0;
            int i57 = 0;
            int i58 = 0;
            int i59 = 0;
            int i60 = 0;
            int i61 = 0;
            int i62 = 0;
            int i63 = i54;
            int i64 = i54 * width;
            int i65 = 0;
            int i66 = 0;
            while (i63 <= i2) {
                int i67 = width;
                int iMax = Math.max(0, i64) + i53;
                int[] iArr17 = iArr8[i63 + i2];
                iArr17[0] = iArr3[iMax];
                iArr17[1] = iArr4[iMax];
                iArr17[2] = iArr5[iMax];
                int iAbs2 = i11 - Math.abs(i63);
                i56 += iArr3[iMax] * iAbs2;
                i66 += iArr4[iMax] * iAbs2;
                i65 += iArr5[iMax] * iAbs2;
                if (i63 > 0) {
                    i62 += iArr17[0];
                    i61 += iArr17[1];
                    i60 += iArr17[2];
                } else {
                    i59 += iArr17[0];
                    i58 += iArr17[1];
                    i57 += iArr17[2];
                }
                int i68 = i51;
                if (i63 < i68) {
                    i64 += i67;
                }
                i63++;
                i51 = i68;
                width = i67;
            }
            int i69 = width;
            int i70 = i51;
            int i71 = i2;
            int i72 = i53;
            int i73 = i52;
            int i74 = 0;
            while (i74 < i73) {
                iArr16[i72] = (iArr16[i72] & ViewCompat.MEASURED_STATE_MASK) | (iArr15[i56] << 16) | (iArr15[i66] << 8) | iArr15[i65];
                int i75 = i56 - i59;
                int i76 = i66 - i58;
                int i77 = i65 - i57;
                int[] iArr18 = iArr8[((i71 - i2) + i55) % i55];
                int i78 = i59 - iArr18[0];
                int i79 = i58 - iArr18[1];
                int i80 = i57 - iArr18[2];
                if (i53 == 0) {
                    iArr14[i74] = Math.min(i74 + i11, i70) * i69;
                }
                int i81 = iArr14[i74] + i53;
                int i82 = iArr3[i81];
                iArr18[0] = i82;
                int i83 = iArr4[i81];
                iArr18[1] = i83;
                int i84 = iArr5[i81];
                iArr18[2] = i84;
                int i85 = i62 + i82;
                int i86 = i61 + i83;
                int i87 = i60 + i84;
                i56 = i75 + i85;
                i66 = i76 + i86;
                i65 = i77 + i87;
                i71 = (i71 + 1) % i55;
                int[] iArr19 = iArr8[i71];
                int i88 = iArr19[0];
                i59 = i78 + i88;
                int i89 = iArr19[1];
                i58 = i79 + i89;
                int i90 = iArr19[2];
                i57 = i80 + i90;
                i62 = i85 - i88;
                i61 = i86 - i89;
                i60 = i87 - i90;
                i72 += i69;
                i74++;
                i2 = i;
            }
            i53++;
            i2 = i;
            i51 = i70;
            i52 = i73;
            i6 = i55;
            iArr2 = iArr16;
            width = i69;
        }
        int i91 = width;
        bitmap3.setPixels(iArr2, 0, i91, 0, 0, i91, i52);
        return bitmap3;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void a(Meta meta, ValidateParams validateParams) {
        List<Pair<String, String>> ossOptionalFiles;
        if (meta != null) {
            if (meta.collectInfo != null && (ossOptionalFiles = validateParams.getOssOptionalFiles()) != null) {
                for (Pair<String, String> pair : ossOptionalFiles) {
                    meta.collectInfo.put(pair.first, pair.second);
                }
            }
            if (TextUtils.isEmpty(validateParams.getVerifyCollectSig())) {
                return;
            }
            meta.collectInfoSig = validateParams.getVerifyCollectSig();
        }
    }

    public static Bitmap a(Bitmap bitmap, int i) {
        int width = bitmap.getWidth();
        int height = bitmap.getHeight();
        float f = i / width;
        Matrix matrix = new Matrix();
        matrix.postScale(f, f);
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(bitmap, 0, 0, width, height, matrix, true);
        if (bitmapCreateBitmap != bitmap) {
            bitmap.recycle();
        }
        return bitmapCreateBitmap;
    }

    public static void a(Map<String, Object> map, ValidateParams validateParams) {
        if (validateParams.getChameleonFileName() != null) {
            map.put("chameleonFrameFile", validateParams.getChameleonFileName());
        } else {
            map.remove("chameleonFrameFile");
        }
        if (validateParams.getChameleonMetaInfo() != null) {
            map.put("chameleonMetaInfo", validateParams.getChameleonMetaInfo());
        } else {
            map.remove("chameleonMetaInfo");
        }
    }
}
