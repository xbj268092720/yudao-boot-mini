package com.dtf.face.utils;

import android.app.Activity;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Matrix;
import android.graphics.RectF;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.Base64;
import android.util.Log;
import android.view.Window;
import android.view.WindowManager;
import com.alibaba.fastjson.JSON;
import com.dtf.face.log.RecordConst;
import com.dtf.face.log.RecordService;
import com.google.common.primitives.UnsignedBytes;
import java.io.BufferedReader;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.security.MessageDigest;
import java.util.Map;
import java.util.UUID;
import java.util.regex.Pattern;

/* loaded from: classes.dex */
public class MiscUtil {
    public static final String PROC_MAPS_PATH = "/proc/self/maps";

    public static byte[] base64Decode(String str) {
        try {
            return Base64.decode(str, 2);
        } catch (Throwable unused) {
            return null;
        }
    }

    public static String base64Encode(String str) {
        try {
            return Base64.encodeToString(str.getBytes(), 2);
        } catch (Throwable unused) {
            return "";
        }
    }

    public static byte[] bitmap2Bytes(Bitmap bitmap) {
        ByteArrayOutputStream byteArrayOutputStream;
        if (bitmap != null) {
            try {
                byteArrayOutputStream = new ByteArrayOutputStream();
                try {
                    bitmap.compress(Bitmap.CompressFormat.JPEG, 80, byteArrayOutputStream);
                    byteArrayOutputStream.flush();
                    return byteArrayOutputStream.toByteArray();
                } catch (Throwable th) {
                    th = th;
                    try {
                        RecordService.getInstance().recordException(th);
                        return null;
                    } finally {
                        safeClose(byteArrayOutputStream);
                    }
                }
            } catch (Throwable th2) {
                th = th2;
                byteArrayOutputStream = null;
            }
        } else {
            safeClose((OutputStream) null);
        }
        return null;
    }

    public static String bitmapToBase64(Bitmap bitmap) {
        ByteArrayOutputStream byteArrayOutputStream;
        String strBase64Encode = "";
        ByteArrayOutputStream byteArrayOutputStream2 = null;
        if (bitmap != null) {
            try {
                byteArrayOutputStream = new ByteArrayOutputStream();
            } catch (Throwable th) {
                th = th;
            }
            try {
                bitmap.compress(Bitmap.CompressFormat.JPEG, 100, byteArrayOutputStream);
                byteArrayOutputStream.flush();
                strBase64Encode = base64Encode(byteArrayOutputStream.toByteArray());
                byteArrayOutputStream2 = byteArrayOutputStream;
            } catch (Throwable th2) {
                th = th2;
                byteArrayOutputStream2 = byteArrayOutputStream;
                try {
                    RecordService.getInstance().recordException(th);
                    return strBase64Encode;
                } finally {
                    safeClose(byteArrayOutputStream2);
                }
            }
        }
        return strBase64Encode;
    }

    public static String byteToHex(byte[] bArr) {
        if (bArr == null) {
            return "";
        }
        StringBuilder sb = new StringBuilder("");
        for (byte b : bArr) {
            String hexString = Integer.toHexString(b & UnsignedBytes.MAX_VALUE);
            if (hexString.length() == 1) {
                hexString = "0" + hexString;
            }
            sb.append(hexString);
        }
        return sb.toString().trim();
    }

    public static byte[] compressBitmap(byte[] bArr, double d) {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        try {
            Bitmap bitmapDecodeByteArray = BitmapFactory.decodeByteArray(bArr, 0, bArr.length);
            for (int i = 90; i >= 0; i -= 10) {
                byteArrayOutputStream.reset();
                bitmapDecodeByteArray.compress(Bitmap.CompressFormat.JPEG, i, byteArrayOutputStream);
                if (byteArrayOutputStream.size() <= d) {
                    if (!bitmapDecodeByteArray.isRecycled()) {
                        bitmapDecodeByteArray.recycle();
                    }
                    return byteArrayOutputStream.toByteArray();
                }
            }
            RecordService.getInstance().recordEvent(3, "bitmapCompressEx", "sourceSize", String.valueOf(bArr.length), "resultSize", String.valueOf(byteArrayOutputStream.toByteArray().length), "maxSize", String.valueOf(d));
            if (!bitmapDecodeByteArray.isRecycled()) {
                bitmapDecodeByteArray.recycle();
            }
        } catch (Throwable th) {
            RecordService.getInstance().recordException(th);
        }
        return byteArrayOutputStream.toByteArray();
    }

    public static Bitmap cropBitmap(Bitmap bitmap, RectF rectF) {
        try {
            int width = bitmap.getWidth();
            int height = bitmap.getHeight();
            float f = width;
            float f2 = rectF.left;
            int i = (int) (f * f2);
            float f3 = height;
            float f4 = rectF.top;
            return Bitmap.createBitmap(bitmap, i, (int) (f3 * f4), (int) (f * (rectF.right - f2)), (int) (f3 * (rectF.bottom - f4)), (Matrix) null, false);
        } catch (Throwable th) {
            RecordService.getInstance().recordException(th);
            return bitmap;
        }
    }

    public static String genOssFileName(String str, String str2, String str3) {
        StringBuilder sb = new StringBuilder();
        sb.append(str);
        sb.append("_");
        sb.append(str2);
        sb.append("_");
        sb.append(UUID.randomUUID().toString().substring(r1.length() - 4));
        sb.append(".");
        sb.append(str3);
        return sb.toString();
    }

    public static byte[] getAssetsData(Context context, String str) throws IOException {
        InputStream inputStreamOpen;
        byte[] bArrInput2byte = null;
        try {
            inputStreamOpen = context.getAssets().open(str);
        } catch (Throwable th) {
            th = th;
            inputStreamOpen = null;
        }
        try {
            bArrInput2byte = InputStreamUtils.input2byte(inputStreamOpen);
        } catch (Throwable th2) {
            th = th2;
            try {
                RecordService.getInstance().recordException(th);
                return bArrInput2byte;
            } finally {
                InputStreamUtils.close(inputStreamOpen);
            }
        }
        return bArrInput2byte;
    }

    public static String getFileMd5(String str) {
        FileInputStream fileInputStream = null;
        try {
            File file = new File(str);
            if (!file.exists()) {
                return "";
            }
            int length = (int) file.length();
            byte[] bArr = new byte[length];
            FileInputStream fileInputStream2 = new FileInputStream(file);
            try {
                if (fileInputStream2.read(bArr, 0, length) != length) {
                    safeClose(fileInputStream2);
                    return "";
                }
                String md5 = getMd5(bArr);
                safeClose(fileInputStream2);
                return md5;
            } catch (Throwable th) {
                th = th;
                fileInputStream = fileInputStream2;
                try {
                    RecordService.getInstance().recordException(th);
                    return "";
                } finally {
                    safeClose(fileInputStream);
                }
            }
        } catch (Throwable th2) {
            th = th2;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:10:0x0038, code lost:
    
        if (r5 == (-1)) goto L16;
     */
    /* JADX WARN: Code restructure failed: missing block: B:11:0x003a, code lost:
    
        r2 = r4.substring(r5 + 1);
     */
    /* JADX WARN: Code restructure failed: missing block: B:12:0x0043, code lost:
    
        if (android.text.TextUtils.isEmpty(r2) != false) goto L16;
     */
    /* JADX WARN: Code restructure failed: missing block: B:13:0x0045, code lost:
    
        r4 = getFileMd5(r2);
     */
    /* JADX WARN: Code restructure failed: missing block: B:14:0x004d, code lost:
    
        if (android.text.TextUtils.isEmpty(r4) != false) goto L16;
     */
    /* JADX WARN: Code restructure failed: missing block: B:8:0x002f, code lost:
    
        r2 = "";
     */
    /* JADX WARN: Code restructure failed: missing block: B:9:0x0033, code lost:
    
        r5 = r4.lastIndexOf(32);
     */
    /* JADX WARN: Removed duplicated region for block: B:35:0x008d  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x00a3  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static String getLoadedSoPath(String str, Throwable th) throws IOException {
        Throwable th2;
        String str2;
        String fileMd5;
        BufferedReader bufferedReader = null;
        strSubstring = null;
        String strSubstring = null;
        try {
            BufferedReader bufferedReader2 = new BufferedReader(new FileReader(PROC_MAPS_PATH));
            while (true) {
                try {
                    String line = bufferedReader2.readLine();
                    if (line == null) {
                        break;
                    }
                    if (line.contains(str + ".so")) {
                        break;
                    }
                } catch (Throwable th3) {
                    th2 = th3;
                    str2 = strSubstring;
                    bufferedReader = bufferedReader2;
                    try {
                        RecordService.getInstance().recordException(th2);
                        fileMd5 = "NULL";
                        strSubstring = str2;
                        RecordService recordService = RecordService.getInstance();
                        String[] strArr = new String[10];
                        strArr[0] = RecordConst.LOG_ERR_MSG;
                        strArr[1] = th != null ? Log.getStackTraceString(th) : "NULL";
                        strArr[2] = "fileName";
                        strArr[3] = str;
                        strArr[4] = "isLoaded";
                        strArr[5] = String.valueOf(strSubstring != null);
                        strArr[6] = "path";
                        strArr[7] = strSubstring;
                        strArr[8] = "fileMd5";
                        strArr[9] = fileMd5;
                        recordService.recordEvent(4, "isSoLoadedCheck", strArr);
                        return strSubstring;
                    } finally {
                        if (bufferedReader != null) {
                            try {
                                bufferedReader.close();
                            } catch (IOException e) {
                                RecordService.getInstance().recordException(e);
                            }
                        }
                    }
                }
            }
            fileMd5 = "NULL";
            try {
                bufferedReader2.close();
            } catch (IOException e2) {
                RecordService.getInstance().recordException(e2);
            }
        } catch (Throwable th4) {
            th2 = th4;
            str2 = null;
        }
        RecordService recordService2 = RecordService.getInstance();
        String[] strArr2 = new String[10];
        strArr2[0] = RecordConst.LOG_ERR_MSG;
        strArr2[1] = th != null ? Log.getStackTraceString(th) : "NULL";
        strArr2[2] = "fileName";
        strArr2[3] = str;
        strArr2[4] = "isLoaded";
        strArr2[5] = String.valueOf(strSubstring != null);
        strArr2[6] = "path";
        strArr2[7] = strSubstring;
        strArr2[8] = "fileMd5";
        strArr2[9] = fileMd5;
        recordService2.recordEvent(4, "isSoLoadedCheck", strArr2);
        return strSubstring;
    }

    public static String getMd5(byte[] bArr) {
        try {
            MessageDigest messageDigest = MessageDigest.getInstance("MD5");
            messageDigest.update(bArr);
            return byteToHex(messageDigest.digest());
        } catch (Throwable th) {
            RecordService.getInstance().recordException(th);
            return "";
        }
    }

    public static int isIdCardNameValid(String str) {
        if (TextUtils.isEmpty(str)) {
            return 1;
        }
        return str.length() > 100 ? 2 : 0;
    }

    public static int isIdCardNoValid(String str) {
        if (TextUtils.isEmpty(str)) {
            return 1;
        }
        return Pattern.compile("^[0-9]{17}[0-9Xx]$").matcher(str).matches() ? 0 : 2;
    }

    public static <T> T json2Object(String str, Class<T> cls) {
        try {
            return (T) JSON.parseObject(str, cls);
        } catch (Throwable unused) {
            return null;
        }
    }

    public static Bundle mapToBundle(Map<String, Object> map) {
        Bundle bundle = new Bundle();
        if (map == null) {
            return bundle;
        }
        for (Map.Entry<String, Object> entry : map.entrySet()) {
            String key = entry.getKey();
            Object value = entry.getValue();
            if (value instanceof Boolean) {
                bundle.putBoolean(key, ((Boolean) value).booleanValue());
            } else {
                bundle.putString(key, String.valueOf(value));
            }
        }
        return bundle;
    }

    public static String object2Json(Object obj) {
        try {
            return JSON.toJSONString(obj);
        } catch (Throwable unused) {
            return "";
        }
    }

    public static String readAssetsFile(Context context, String str) {
        try {
            StringBuilder sb = new StringBuilder();
            InputStream inputStreamOpen = context.getResources().getAssets().open(str);
            byte[] bArr = new byte[1024];
            while (true) {
                int i = inputStreamOpen.read(bArr);
                if (-1 == i) {
                    return sb.toString();
                }
                sb.append(new String(bArr, 0, i));
            }
        } catch (Throwable th) {
            RecordService.getInstance().recordException(th);
            return "";
        }
    }

    public static byte[] readFileContent(String str) {
        ByteArrayOutputStream byteArrayOutputStream;
        FileInputStream fileInputStream;
        try {
            byteArrayOutputStream = new ByteArrayOutputStream();
            try {
                byte[] bArr = new byte[1024];
                fileInputStream = new FileInputStream(str);
                while (true) {
                    try {
                        int i = fileInputStream.read(bArr, 0, 1024);
                        if (-1 == i) {
                            byte[] byteArray = byteArrayOutputStream.toByteArray();
                            safeClose(fileInputStream);
                            safeClose(byteArrayOutputStream);
                            return byteArray;
                        }
                        byteArrayOutputStream.write(bArr, 0, i);
                    } catch (Throwable unused) {
                        safeClose(fileInputStream);
                        safeClose(byteArrayOutputStream);
                        return null;
                    }
                }
            } catch (Throwable unused2) {
                fileInputStream = null;
            }
        } catch (Throwable unused3) {
            byteArrayOutputStream = null;
            fileInputStream = null;
        }
    }

    public static void safeClose(InputStream inputStream) {
        if (inputStream != null) {
            try {
                inputStream.close();
            } catch (Throwable unused) {
            }
        }
    }

    public static Bitmap scaleBitmap(Bitmap bitmap, int i) {
        if (bitmap == null) {
            return bitmap;
        }
        try {
            return Bitmap.createScaledBitmap(bitmap, i, (int) ((bitmap.getHeight() / bitmap.getWidth()) * i), true);
        } catch (Throwable th) {
            RecordService.getInstance().recordException(th);
            return bitmap;
        }
    }

    public static void setActivityScreenBrightness(Activity activity, float f) {
        Window window;
        if (activity == null || (window = activity.getWindow()) == null) {
            return;
        }
        WindowManager.LayoutParams attributes = window.getAttributes();
        attributes.screenBrightness = f;
        window.setAttributes(attributes);
    }

    public static String base64Encode(byte[] bArr) {
        try {
            return Base64.encodeToString(bArr, 2);
        } catch (Throwable unused) {
            return "";
        }
    }

    public static void safeClose(OutputStream outputStream) {
        if (outputStream != null) {
            try {
                outputStream.close();
            } catch (Throwable unused) {
            }
        }
    }
}
