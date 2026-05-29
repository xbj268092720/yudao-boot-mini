package io.rong.common;

import android.content.Context;
import android.content.SharedPreferences;
import android.database.Cursor;
import android.graphics.Bitmap;
import android.media.ExifInterface;
import android.net.Uri;
import android.os.Environment;
import android.os.ParcelFileDescriptor;
import android.text.TextUtils;
import android.util.Base64;
import android.webkit.MimeTypeMap;
import com.alipay.sdk.m.n.a;
import com.dtf.face.ToygerConst;
import com.dtf.voice.constant.SDKConstants;
import com.google.common.primitives.UnsignedBytes;
import io.agora.rtc2.Constants;
import io.rong.imlib.NativeClient;
import io.rong.imlib.common.DeviceUtils;
import io.rong.imlib.common.RongLibConst;
import io.rong.imlib.common.SavePathUtils;
import io.rong.imlib.common.SharedPreferencesUtils;
import io.rong.imlib.filetransfer.FtConst;
import io.rong.imlib.filetransfer.Request;
import io.rong.imlib.model.Message;
import io.rong.imlib.model.PrivateSliceUploadInfo;
import java.io.BufferedOutputStream;
import java.io.BufferedReader;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.HashMap;

/* loaded from: classes2.dex */
public class FileUtils {
    private static final String CREATED_FOLDERS_FAIL = "Created folders unSuccessfully";
    public static final int FILE_SCHEME_LENGTH = 7;
    private static final HashMap<String, String> FILE_TYPE_MAP;
    private static final int INT_4 = 4;
    private static String TAG = "FileUtils";

    static {
        HashMap<String, String> map = new HashMap<>();
        FILE_TYPE_MAP = map;
        map.put("FFD8FF", "jpg");
        map.put("89504E", "png");
        map.put("47494638", "gif");
        map.put("52494646", "webp");
        map.put("1A45DFA3934282886D6174726F736B61", "mkv");
        map.put("000000", ToygerConst.TOYGER_VERIFY_FILE_EXT_MP4);
        map.put("255044", "pdf");
        map.put("49492A", "tif");
        map.put("424d22", "bmp");
        map.put("424d82", "bmp");
        map.put("424d8e", "bmp");
        map.put("414331", "dwg");
        map.put("3C2144", "htm");
        map.put("3C21444F4354", "html");
        map.put("48544d", "css");
        map.put("696b2e", "js");
        map.put("7B5C72", "rtf");
        map.put("384250", "psd");
        map.put("00000100", "ico");
        map.put("44656C69766572792D646174653A", "eml");
        map.put("5374616E64617264204A", "mdb");
        map.put("252150532D41646F6265", "ps");
        map.put("25215053", "eps");
        map.put("2E524D46", "rmvb");
        map.put("2E524D", "rm");
        map.put("464C5601", "flv");
        map.put("494433", "mp3");
        map.put("000001BA", "mpg");
        map.put("000001B3", "mpg");
        map.put("3026b2", "wmv");
        map.put("3026B2758E66CF11", "asf");
        map.put("57415645", SDKConstants.FORMAT_WAV);
        map.put("41564920", "avi");
        map.put("4D546864", "mid");
        map.put("504B3030504B0304", ToygerConst.TOYGER_VERIFY_FILE_EXT_ZIP);
        map.put("52617221", "rar");
        map.put("235468", "ini");
        map.put("4d5a90", "exe");
        map.put("3c2540", "jsp");
        map.put("4d616e", "mf");
        map.put("3C3F786D6C", "xml");
        map.put("494e53", "sql");
        map.put("706163", "java");
        map.put("406563", "bat");
        map.put("1f8b", "gz");
        map.put("6c6f67", "properties");
        map.put("cafeba", "class");
        map.put("49545346", "chm");
        map.put("040000", "mxp");
        map.put("643130", "torrent");
        map.put("6D6F6F76", "mov");
        map.put("FF575043", "wpd");
        map.put("CFAD12FEC5FD746F", "dbx");
        map.put("2142444E", "pst");
        map.put("AC9EBD8F", "qdf");
        map.put("E3828596", "pwl");
        map.put("2E7261FD", "ram");
    }

    private FileUtils() {
    }

    public static InputStream getFileInputStream(String path) {
        if (!TextUtils.isEmpty(path)) {
            try {
                return new FileInputStream(new File(path));
            } catch (FileNotFoundException e) {
                RLog.e(TAG, "getFileInputStream", e);
            }
        }
        return null;
    }

    public static byte[] getByteFromUri(Uri uri) throws IOException {
        if (uri == null) {
            RLog.e(TAG, "getByteFromUri uri should not be null!");
            return new byte[0];
        }
        InputStream fileInputStream = getFileInputStream(uri.getPath());
        if (fileInputStream == null) {
            RLog.e(TAG, "getByteFromUri getFileInputStream null!");
            return new byte[0];
        }
        int iAvailable = 0;
        do {
            if (iAvailable != 0) {
                break;
            }
            try {
                try {
                    iAvailable = fileInputStream.available();
                } catch (Exception unused) {
                    byte[] bArr = new byte[0];
                    try {
                        fileInputStream.close();
                    } catch (IOException e) {
                        RLog.e(TAG, "getByteFromUri", e);
                    }
                    return bArr;
                }
            } finally {
                try {
                    fileInputStream.close();
                } catch (IOException e2) {
                    RLog.e(TAG, "getByteFromUri", e2);
                }
            }
        } while (iAvailable != 0);
        byte[] bArr2 = new byte[iAvailable];
        RLog.i(TAG, "byteCount = " + fileInputStream.read(bArr2));
        return bArr2;
    }

    public static void writeByte(Uri uri, byte[] data) throws IOException {
        if (uri == null || uri.getPath() == null || uri.getPath().lastIndexOf("/") == -1) {
            return;
        }
        if (!new File(uri.getPath().substring(0, uri.getPath().lastIndexOf("/"))).mkdirs()) {
            RLog.e(TAG, CREATED_FOLDERS_FAIL);
        }
        try {
            FileOutputStream fileOutputStream = new FileOutputStream(new File(uri.getPath()));
            try {
                BufferedOutputStream bufferedOutputStream = new BufferedOutputStream(fileOutputStream);
                try {
                    bufferedOutputStream.write(data);
                    bufferedOutputStream.close();
                    fileOutputStream.close();
                } finally {
                }
            } finally {
            }
        } catch (IOException e) {
            RLog.e(TAG, "writeByte", e);
        }
    }

    public static File convertBitmap2File(Bitmap bm, String dir, String name) throws IOException {
        if (bm == null || TextUtils.isEmpty(dir)) {
            RLog.e(TAG, "convertBitmap2File bm or dir should not be null!");
            return null;
        }
        File file = new File(dir);
        if (!file.exists()) {
            RLog.e(TAG, "convertBitmap2File: dir does not exist! -" + file.getAbsolutePath());
            if (!file.mkdirs()) {
                RLog.e(TAG, CREATED_FOLDERS_FAIL);
            }
        }
        File file2 = new File(file.getPath() + File.separator + name);
        if (file2.exists()) {
            RLog.e(TAG, "convertBitmap2File targetFile isDelete:" + file2.delete());
        }
        File file3 = new File(file.getPath() + File.separator + name + ".tmp");
        try {
            BufferedOutputStream bufferedOutputStream = new BufferedOutputStream(new FileOutputStream(file3));
            bm.compress(Bitmap.CompressFormat.PNG, 100, bufferedOutputStream);
            bufferedOutputStream.flush();
            bufferedOutputStream.close();
        } catch (IOException e) {
            RLog.e(TAG, "convertBitmap2File: Exception!", e);
        }
        File file4 = new File(file.getPath() + File.separator + name);
        return file3.renameTo(file4) ? file4 : file3;
    }

    public static File copyFile(File src, String path, String name) throws IOException {
        if (src == null) {
            RLog.e(TAG, "copyFile src should not be null!");
            return null;
        }
        if (!src.exists()) {
            RLog.e(TAG, "copyFile: src file does not exist! -" + src.getAbsolutePath());
            return null;
        }
        File file = new File(path);
        if (!file.exists()) {
            RLog.d(TAG, "copyFile: dir does not exist!");
            if (!file.mkdirs()) {
                RLog.e(TAG, CREATED_FOLDERS_FAIL);
            }
        }
        File file2 = new File(path + name);
        try {
            FileInputStream fileInputStream = new FileInputStream(src);
            try {
                FileOutputStream fileOutputStream = new FileOutputStream(file2);
                try {
                    byte[] bArr = new byte[1024];
                    while (true) {
                        int i = fileInputStream.read(bArr);
                        if (i != -1) {
                            fileOutputStream.write(bArr, 0, i);
                        } else {
                            fileOutputStream.flush();
                            fileOutputStream.close();
                            fileInputStream.close();
                            return file2;
                        }
                    }
                } finally {
                }
            } finally {
            }
        } catch (IOException e) {
            RLog.e(TAG, "copyFile: Exception!", e);
            return file2;
        }
    }

    public static boolean copyFile(String srcPath, String path, String name) throws Throwable {
        FileInputStream fileInputStream;
        FileOutputStream fileOutputStream;
        if (TextUtils.isEmpty(srcPath)) {
            RLog.e(TAG, "copyFile src should not be null!");
            return false;
        }
        File file = new File(srcPath);
        if (!file.exists()) {
            RLog.e(TAG, "copyFile: src file does not exist! -" + file.getAbsolutePath());
            return false;
        }
        File file2 = new File(path);
        if (!file2.exists()) {
            RLog.d(TAG, "copyFile: dir does not exist!");
            if (!file2.mkdirs()) {
                RLog.e(TAG, CREATED_FOLDERS_FAIL);
            }
        }
        File file3 = new File(path, name);
        FileOutputStream fileOutputStream2 = null;
        try {
            fileInputStream = new FileInputStream(file);
            try {
                try {
                    fileOutputStream = new FileOutputStream(file3);
                } catch (IOException e) {
                    e = e;
                }
            } catch (Throwable th) {
                th = th;
            }
        } catch (IOException e2) {
            e = e2;
            fileInputStream = null;
        } catch (Throwable th2) {
            th = th2;
            fileInputStream = null;
        }
        try {
            byte[] bArr = new byte[1024];
            while (true) {
                int i = fileInputStream.read(bArr);
                if (i == -1) {
                    break;
                }
                fileOutputStream.write(bArr, 0, i);
            }
            fileOutputStream.flush();
            try {
                fileOutputStream.close();
            } catch (IOException e3) {
                RLog.e(TAG, "copyFile fos close", e3);
            }
            try {
                fileInputStream.close();
                return true;
            } catch (IOException e4) {
                RLog.e(TAG, "copyFile fis close", e4);
                return true;
            }
        } catch (IOException e5) {
            e = e5;
            fileOutputStream2 = fileOutputStream;
            RLog.e(TAG, "copyFile: Exception!", e);
            if (fileOutputStream2 != null) {
                try {
                    fileOutputStream2.close();
                } catch (IOException e6) {
                    RLog.e(TAG, "copyFile fos close", e6);
                }
            }
            if (fileInputStream != null) {
                try {
                    fileInputStream.close();
                } catch (IOException e7) {
                    RLog.e(TAG, "copyFile fis close", e7);
                }
            }
            return false;
        } catch (Throwable th3) {
            th = th3;
            fileOutputStream2 = fileOutputStream;
            if (fileOutputStream2 != null) {
                try {
                    fileOutputStream2.close();
                } catch (IOException e8) {
                    RLog.e(TAG, "copyFile fos close", e8);
                }
            }
            if (fileInputStream != null) {
                try {
                    fileInputStream.close();
                    throw th;
                } catch (IOException e9) {
                    RLog.e(TAG, "copyFile fis close", e9);
                    throw th;
                }
            }
            throw th;
        }
    }

    public static boolean copyFileToInternal(Context context, Uri srcUri, String desPath, String name) {
        try {
            File file = new File(desPath);
            if (!file.exists() && !file.mkdirs()) {
                RLog.d(TAG, "create dir failed, path is" + desPath);
                return false;
            }
            if (uriStartWithFile(srcUri)) {
                return copyFile(srcUri.toString().substring(7), desPath, name);
            }
            if (uriStartWithContent(srcUri)) {
                return copyFile(context, srcUri, new File(desPath, name).getAbsolutePath());
            }
            return copyFile(srcUri != null ? srcUri.toString() : "", desPath, name);
        } catch (Exception unused) {
            RLog.d(TAG, "create dir exception, path is" + desPath);
            return false;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:69:0x0074 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:71:0x0080 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:84:? A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static boolean copyFile(Context context, Uri srcUri, String desPath) throws Throwable {
        FileOutputStream fileOutputStream;
        if (!uriStartWithContent(srcUri)) {
            return false;
        }
        InputStream inputStream = null;
        try {
            InputStream inputStreamOpenInputStream = context.getContentResolver().openInputStream(srcUri);
            try {
                fileOutputStream = new FileOutputStream(desPath);
            } catch (IOException e) {
                e = e;
                fileOutputStream = null;
            } catch (Throwable th) {
                th = th;
                fileOutputStream = null;
            }
            try {
                byte[] bArr = new byte[1024];
                while (true) {
                    int i = inputStreamOpenInputStream.read(bArr);
                    if (i == -1) {
                        break;
                    }
                    fileOutputStream.write(bArr, 0, i);
                }
                fileOutputStream.flush();
                if (inputStreamOpenInputStream != null) {
                    try {
                        inputStreamOpenInputStream.close();
                    } catch (IOException e2) {
                        RLog.e(TAG, "copyFile: Exception!", e2);
                    }
                }
                try {
                    fileOutputStream.close();
                    return true;
                } catch (IOException e3) {
                    RLog.e(TAG, "copyFile: Exception!", e3);
                    return true;
                }
            } catch (IOException e4) {
                e = e4;
                inputStream = inputStreamOpenInputStream;
                try {
                    RLog.e(TAG, "copyFile: Exception!", e);
                    if (inputStream != null) {
                        try {
                            inputStream.close();
                        } catch (IOException e5) {
                            RLog.e(TAG, "copyFile: Exception!", e5);
                        }
                    }
                    if (fileOutputStream != null) {
                        try {
                            fileOutputStream.close();
                        } catch (IOException e6) {
                            RLog.e(TAG, "copyFile: Exception!", e6);
                        }
                    }
                    return false;
                } catch (Throwable th2) {
                    th = th2;
                    if (inputStream != null) {
                        try {
                            inputStream.close();
                        } catch (IOException e7) {
                            RLog.e(TAG, "copyFile: Exception!", e7);
                        }
                    }
                    if (fileOutputStream == null) {
                        try {
                            fileOutputStream.close();
                            throw th;
                        } catch (IOException e8) {
                            RLog.e(TAG, "copyFile: Exception!", e8);
                            throw th;
                        }
                    }
                    throw th;
                }
            } catch (Throwable th3) {
                th = th3;
                inputStream = inputStreamOpenInputStream;
                if (inputStream != null) {
                }
                if (fileOutputStream == null) {
                }
            }
        } catch (IOException e9) {
            e = e9;
            fileOutputStream = null;
        } catch (Throwable th4) {
            th = th4;
            fileOutputStream = null;
        }
    }

    public static String getFileNameWithPath(String path) {
        if (TextUtils.isEmpty(path)) {
            RLog.e(TAG, "getFileNameWithPath path should not be null!");
            return null;
        }
        int iLastIndexOf = path.lastIndexOf("/");
        if (iLastIndexOf != -1) {
            return path.substring(iLastIndexOf + 1);
        }
        return null;
    }

    /* JADX WARN: Removed duplicated region for block: B:39:0x0073 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static byte[] file2byte(File file) throws Throwable {
        FileInputStream fileInputStream;
        if (file == null) {
            RLog.e(TAG, "file2byte file should not be null!");
            return new byte[0];
        }
        if (!file.exists()) {
            RLog.e(TAG, "file2byte: src file does not exist! -" + file.getAbsolutePath());
            return new byte[0];
        }
        byte[] byteArray = null;
        byteArray = null;
        byteArray = null;
        FileInputStream fileInputStream2 = null;
        try {
            try {
                fileInputStream = new FileInputStream(file);
                try {
                    try {
                        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                        byte[] bArr = new byte[1024];
                        while (true) {
                            int i = fileInputStream.read(bArr);
                            if (i == -1) {
                                break;
                            }
                            byteArrayOutputStream.write(bArr, 0, i);
                        }
                        byteArrayOutputStream.close();
                        byteArray = byteArrayOutputStream.toByteArray();
                        fileInputStream.close();
                    } catch (Exception e) {
                        e = e;
                        RLog.e(TAG, "file2byte: Exception!", e);
                        if (fileInputStream != null) {
                            fileInputStream.close();
                        }
                        return byteArray;
                    }
                } catch (Throwable th) {
                    th = th;
                    fileInputStream2 = fileInputStream;
                    if (fileInputStream2 != null) {
                        try {
                            fileInputStream2.close();
                        } catch (IOException e2) {
                            RLog.e(TAG, "file2byte: fis close!", e2);
                        }
                    }
                    throw th;
                }
            } catch (IOException e3) {
                RLog.e(TAG, "file2byte: fis close!", e3);
            }
        } catch (Exception e4) {
            e = e4;
            fileInputStream = null;
        } catch (Throwable th2) {
            th = th2;
            if (fileInputStream2 != null) {
            }
            throw th;
        }
        return byteArray;
    }

    public static byte[] file2byte(Context context, Uri uri) {
        if (uriStartWithFile(uri)) {
            return file2byte(new File(uri.toString().substring(7)));
        }
        return uriStartWithContent(uri) ? contentFile2byte(context, uri) : new byte[0];
    }

    /* JADX WARN: Removed duplicated region for block: B:42:0x0060 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static byte[] contentFile2byte(Context context, Uri uri) throws Throwable {
        FileInputStream fileInputStream;
        if (context == null || uri == null || !uriStartWithContent(uri)) {
            RLog.e(TAG, "contentFile2byte params error");
            return new byte[0];
        }
        try {
            ParcelFileDescriptor parcelFileDescriptorOpenFileDescriptor = context.getContentResolver().openFileDescriptor(uri, "r");
            byte[] byteArray = null;
            byteArray = null;
            byteArray = null;
            FileInputStream fileInputStream2 = null;
            try {
                try {
                    fileInputStream = new FileInputStream(parcelFileDescriptorOpenFileDescriptor.getFileDescriptor());
                    try {
                        try {
                            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                            byte[] bArr = new byte[1024];
                            while (true) {
                                int i = fileInputStream.read(bArr);
                                if (i == -1) {
                                    break;
                                }
                                byteArrayOutputStream.write(bArr, 0, i);
                            }
                            byteArrayOutputStream.close();
                            byteArray = byteArrayOutputStream.toByteArray();
                            fileInputStream.close();
                        } catch (Exception e) {
                            e = e;
                            RLog.e(TAG, "file2byte: Exception!", e);
                            if (fileInputStream != null) {
                                fileInputStream.close();
                            }
                            return byteArray;
                        }
                    } catch (Throwable th) {
                        th = th;
                        fileInputStream2 = fileInputStream;
                        if (fileInputStream2 != null) {
                            try {
                                fileInputStream2.close();
                            } catch (IOException e2) {
                                RLog.e(TAG, "file2byte fis close", e2);
                            }
                        }
                        throw th;
                    }
                } catch (IOException e3) {
                    RLog.e(TAG, "file2byte fis close", e3);
                }
            } catch (Exception e4) {
                e = e4;
                fileInputStream = null;
            } catch (Throwable th2) {
                th = th2;
                if (fileInputStream2 != null) {
                }
                throw th;
            }
            return byteArray;
        } catch (FileNotFoundException unused) {
            RLog.e(TAG, "contentFile2byte file not found uri is " + uri.toString());
            return new byte[0];
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r5v13 */
    /* JADX WARN: Type inference failed for: r5v14 */
    /* JADX WARN: Type inference failed for: r5v15 */
    /* JADX WARN: Type inference failed for: r5v2 */
    /* JADX WARN: Type inference failed for: r5v7 */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:19:0x005e -> B:65:0x008d). Please report as a decompilation issue!!! */
    public static File byte2File(byte[] bArr, String str, String str2) throws Throwable {
        FileOutputStream fileOutputStream;
        BufferedOutputStream bufferedOutputStream;
        BufferedOutputStream bufferedOutputStream2 = null;
        try {
            try {
                try {
                    File file = new File(str);
                    if (!file.exists()) {
                        RLog.d(TAG, "byte2File: dir does not exist!");
                        if (!file.mkdirs()) {
                            RLog.e(TAG, CREATED_FOLDERS_FAIL);
                        }
                    }
                    str = new File(file.getPath() + File.separator + str2);
                    try {
                        fileOutputStream = new FileOutputStream(str);
                        try {
                            try {
                                bufferedOutputStream = new BufferedOutputStream(fileOutputStream);
                            } catch (Exception e) {
                                e = e;
                            }
                        } catch (Throwable th) {
                            th = th;
                        }
                    } catch (Exception e2) {
                        e = e2;
                        fileOutputStream = null;
                    }
                } catch (IOException e3) {
                    RLog.e(TAG, "byte2File: IOException!", e3);
                    str = str;
                }
            } catch (Exception e4) {
                e = e4;
                str = 0;
                fileOutputStream = null;
            }
        } catch (Throwable th2) {
            th = th2;
            fileOutputStream = null;
        }
        try {
            bufferedOutputStream.write(bArr);
            try {
                bufferedOutputStream.close();
            } catch (IOException e5) {
                RLog.e(TAG, "byte2File: IOException!", e5);
            }
            fileOutputStream.close();
            str = str;
        } catch (Exception e6) {
            e = e6;
            bufferedOutputStream2 = bufferedOutputStream;
            RLog.e(TAG, "byte2File: Exception!", e);
            if (bufferedOutputStream2 != null) {
                try {
                    bufferedOutputStream2.close();
                } catch (IOException e7) {
                    RLog.e(TAG, "byte2File: IOException!", e7);
                }
            }
            if (fileOutputStream != null) {
                fileOutputStream.close();
                str = str;
            }
            return str;
        } catch (Throwable th3) {
            th = th3;
            bufferedOutputStream2 = bufferedOutputStream;
            if (bufferedOutputStream2 != null) {
                try {
                    bufferedOutputStream2.close();
                } catch (IOException e8) {
                    RLog.e(TAG, "byte2File: IOException!", e8);
                }
            }
            if (fileOutputStream != null) {
                try {
                    fileOutputStream.close();
                    throw th;
                } catch (IOException e9) {
                    RLog.e(TAG, "byte2File: IOException!", e9);
                    throw th;
                }
            }
            throw th;
        }
        return str;
    }

    public static String getCachePath(Context context) {
        return getCachePath(context, "");
    }

    private static boolean hasFilePermission(Context context) {
        return context.checkCallingOrSelfPermission("android.permission.WRITE_EXTERNAL_STORAGE") == 0;
    }

    public static String getFileKey(Message message) {
        if (message == null) {
            return String.valueOf(System.currentTimeMillis());
        }
        if (!TextUtils.isEmpty(message.getUId())) {
            return message.getUId();
        }
        if (message.getMessageId() > 0) {
            return String.valueOf(message.getMessageId());
        }
        return String.valueOf(message.getSentTime());
    }

    public static String getCachePath(Context context, String dir) {
        boolean zEquals;
        if (!SavePathUtils.isSavePathEmpty()) {
            return SavePathUtils.getSavePath();
        }
        try {
            zEquals = "mounted".equals(Environment.getExternalStorageState());
        } catch (Exception e) {
            RLog.e(TAG, "getCachePath", e);
            zEquals = false;
        }
        File externalCacheDir = getExternalCacheDir(context);
        if (!zEquals || externalCacheDir == null || (!externalCacheDir.exists() && !externalCacheDir.mkdirs())) {
            externalCacheDir = context.getCacheDir();
        }
        File file = new File(externalCacheDir.getPath() + File.separator + dir);
        if (file.exists() && file.isFile()) {
            RLog.e(TAG, "getCachePath isDelete:" + file.delete());
        }
        if (!file.exists()) {
            boolean zMkdir = file.mkdir();
            RLog.w(TAG, "getCachePath = " + file.getPath() + ", result = " + zMkdir);
            if (!zMkdir) {
                if (DeviceUtils.isBuildVersionFromAndroidM() && hasFilePermission(context)) {
                    File file2 = new File("/sdcard/cache/" + dir);
                    if (!file2.exists()) {
                        zMkdir = file2.mkdirs();
                    }
                    file = file2;
                } else {
                    file = new File(context.getFilesDir(), dir);
                    if (!file.exists()) {
                        zMkdir = file.mkdirs();
                    }
                }
                RLog.e(TAG, "change path = " + file.getPath() + ", result = " + zMkdir);
            }
        }
        return file.getPath();
    }

    public static String getCacheDirsPath(Context context, String dir) {
        boolean zEquals;
        if (!SavePathUtils.isSavePathEmpty()) {
            return SavePathUtils.getSavePath();
        }
        try {
            zEquals = "mounted".equals(Environment.getExternalStorageState());
        } catch (Exception e) {
            RLog.e(TAG, "getCacheDirsPath ", e);
            zEquals = false;
        }
        File externalCacheDir = getExternalCacheDir(context);
        if (!zEquals || externalCacheDir == null || (!externalCacheDir.exists() && !externalCacheDir.mkdirs())) {
            externalCacheDir = context.getCacheDir();
        }
        File file = new File(externalCacheDir.getPath() + File.separator + dir);
        if (file.exists()) {
            if (file.isFile()) {
                RLog.e(TAG, "getCacheDirsPath isDelete:" + file.delete());
            }
        } else if (!file.mkdirs()) {
            RLog.e(TAG, "getCacheDirsPath Created folders unSuccessfully");
        }
        if (!file.exists()) {
            boolean zMkdir = file.mkdir();
            RLog.w(TAG, "getCachePath = " + file.getPath() + ", result = " + zMkdir);
            if (!zMkdir) {
                if (DeviceUtils.isBuildVersionFromAndroidM() && hasFilePermission(context)) {
                    File file2 = new File("/sdcard/cache/" + dir);
                    if (!file2.exists()) {
                        zMkdir = file2.mkdirs();
                    }
                    file = file2;
                } else {
                    file = new File(context.getFilesDir(), dir);
                    if (!file.exists()) {
                        zMkdir = file.mkdirs();
                    }
                }
                RLog.e(TAG, "change path = " + file.getPath() + ", result = " + zMkdir);
            }
        }
        return file.getPath();
    }

    public static String getTempFilePath(Context context, int messageId) {
        return getTempFilePath(context, messageId + "");
    }

    public static String getTempFilePath(Context context, String id) {
        SharedPreferences sharedPreferences = SharedPreferencesUtils.get(context, RongLibConst.SP_STATISTICS, 0);
        String currentUserId = "Null";
        String string = sharedPreferences == null ? "Null" : sharedPreferences.getString("appKey", "Null");
        if ("Null".equals(string)) {
            string = NativeClient.getInstance().getCurrentAppKey();
        }
        if (!SystemUtils.getCurrentProcessName(context).equals(context.getPackageName())) {
            currentUserId = NativeClient.getInstance().getCurrentUserId();
        } else if (sharedPreferences != null) {
            currentUserId = sharedPreferences.getString("userId", "Null");
        }
        return getCacheDirsPath(context, FtConst.TEMP_TRANSFER_FILE_DIR + File.separator + string + File.separator + currentUserId) + File.separator + id + ".txt";
    }

    public static String getInternalCachePath(Context context, String dir) {
        if (context == null) {
            return null;
        }
        if (!SavePathUtils.isSavePathEmpty()) {
            return SavePathUtils.getSavePath();
        }
        File file = new File(context.getCacheDir().getPath() + File.separator + dir);
        if (!file.exists()) {
            RLog.w(TAG, "getInternalCachePath = " + file.getPath() + ", result = " + file.mkdir());
        }
        return file.getPath();
    }

    @Deprecated
    public static String getMediaDownloadDir(Context context) {
        return LibStorageUtils.getMediaDownloadDir(context);
    }

    public static String getMediaDownloadDir(Context context, String dir) {
        return LibStorageUtils.getMediaDownloadDir(context, dir);
    }

    public static long getFileSize(File file) throws Throwable {
        long jAvailable = 0;
        FileInputStream fileInputStream = null;
        try {
            try {
                try {
                    if (file.exists()) {
                        FileInputStream fileInputStream2 = new FileInputStream(file);
                        try {
                            jAvailable = fileInputStream2.available();
                            fileInputStream2.close();
                            fileInputStream = fileInputStream2;
                        } catch (Exception e) {
                            e = e;
                            fileInputStream = fileInputStream2;
                            RLog.e(TAG, "getFileSize", e);
                            if (fileInputStream != null) {
                                fileInputStream.close();
                            }
                            return jAvailable;
                        } catch (Throwable th) {
                            th = th;
                            fileInputStream = fileInputStream2;
                            if (fileInputStream != null) {
                                try {
                                    fileInputStream.close();
                                } catch (IOException e2) {
                                    RLog.e(TAG, "getFileSize: fis close!", e2);
                                }
                            }
                            throw th;
                        }
                    } else {
                        RLog.d(TAG, "file doesn't exist");
                    }
                } catch (Throwable th2) {
                    th = th2;
                }
            } catch (Exception e3) {
                e = e3;
            }
            if (fileInputStream != null) {
                fileInputStream.close();
            }
        } catch (IOException e4) {
            RLog.e(TAG, "getFileSize: fis close!", e4);
        }
        return jAvailable;
    }

    public static void saveFile(String str, String filePath) throws Throwable {
        FileOutputStream fileOutputStream;
        FileOutputStream fileOutputStream2 = null;
        try {
            try {
                try {
                    File file = new File(filePath);
                    if (!file.exists()) {
                        if (!new File(file.getParent()).mkdirs()) {
                            RLog.e(TAG, CREATED_FOLDERS_FAIL);
                        }
                        RLog.e(TAG, "saveFile isCreateNewFile" + file.createNewFile());
                    }
                    fileOutputStream = new FileOutputStream(file);
                } catch (Throwable th) {
                    th = th;
                }
            } catch (Exception e) {
                e = e;
            }
            try {
                fileOutputStream.write(str.getBytes());
                fileOutputStream.close();
            } catch (Exception e2) {
                e = e2;
                fileOutputStream2 = fileOutputStream;
                RLog.e(TAG, "saveFile", e);
                if (fileOutputStream2 != null) {
                    fileOutputStream2.close();
                }
            } catch (Throwable th2) {
                th = th2;
                fileOutputStream2 = fileOutputStream;
                if (fileOutputStream2 != null) {
                    try {
                        fileOutputStream2.close();
                    } catch (IOException e3) {
                        RLog.e(TAG, "saveFile: outStream close!", e3);
                    }
                }
                throw th;
            }
        } catch (IOException e4) {
            RLog.e(TAG, "saveFile: outStream close!", e4);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v0 */
    /* JADX WARN: Type inference failed for: r3v1 */
    /* JADX WARN: Type inference failed for: r3v11 */
    /* JADX WARN: Type inference failed for: r3v2, types: [java.io.BufferedReader] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:43:0x0089 -> B:63:0x008e). Please report as a decompilation issue!!! */
    public static String getStringFromFile(String str) throws Throwable {
        FileInputStream fileInputStream;
        IOException e;
        BufferedReader bufferedReader;
        ?? r3 = 0;
        r3 = 0;
        if (TextUtils.isEmpty(str)) {
            RLog.e(TAG, "getStringFromFile path should not be null!");
            return null;
        }
        if (!new File(str).exists()) {
            RLog.e(TAG, "getStringFromFile file is not exists,path:" + str);
            return "";
        }
        StringBuilder sb = new StringBuilder();
        try {
            try {
                try {
                    fileInputStream = new FileInputStream(str);
                    try {
                        bufferedReader = new BufferedReader(new InputStreamReader(fileInputStream));
                        while (true) {
                            try {
                                String line = bufferedReader.readLine();
                                if (line != null) {
                                    sb.append(line);
                                } else {
                                    try {
                                        break;
                                    } catch (IOException e2) {
                                        RLog.e(TAG, "getStringFromFile IOException", e2);
                                    }
                                }
                            } catch (IOException e3) {
                                e = e3;
                                RLog.e(TAG, "getStringFromFile IOException", e);
                                if (bufferedReader != null) {
                                    try {
                                        bufferedReader.close();
                                    } catch (IOException e4) {
                                        RLog.e(TAG, "getStringFromFile IOException", e4);
                                    }
                                }
                                if (fileInputStream != null) {
                                    fileInputStream.close();
                                }
                                return sb.toString();
                            }
                        }
                        bufferedReader.close();
                        fileInputStream.close();
                    } catch (IOException e5) {
                        e = e5;
                        bufferedReader = null;
                    } catch (Throwable th) {
                        th = th;
                        if (r3 != 0) {
                            try {
                                r3.close();
                            } catch (IOException e6) {
                                RLog.e(TAG, "getStringFromFile IOException", e6);
                            }
                        }
                        if (fileInputStream != null) {
                            try {
                                fileInputStream.close();
                                throw th;
                            } catch (IOException e7) {
                                RLog.e(TAG, "getStringFromFile: in close!", e7);
                                throw th;
                            }
                        }
                        throw th;
                    }
                } catch (IOException e8) {
                    RLog.e(TAG, "getStringFromFile: in close!", e8);
                }
            } catch (IOException e9) {
                fileInputStream = null;
                e = e9;
                bufferedReader = null;
            } catch (Throwable th2) {
                th = th2;
                fileInputStream = null;
            }
            return sb.toString();
        } catch (Throwable th3) {
            th = th3;
            r3 = str;
        }
    }

    public static void removeFile(String path) {
        try {
            File file = new File(path);
            if (file.exists()) {
                RLog.e(TAG, "removeFile isDelete:" + file.delete());
            }
        } catch (Exception e) {
            RLog.e(TAG, "removeFile Exception", e);
        }
    }

    public static String getTempFileMD5(Context context, int messageId) {
        return getTempFileMD5(context, messageId + "");
    }

    public static String getTempFileMD5(Context context, String tag) {
        String currentUserId;
        if (context == null) {
            return null;
        }
        SharedPreferences sharedPreferences = SharedPreferencesUtils.get(context, RongLibConst.SP_STATISTICS, 0);
        String string = sharedPreferences.getString("appKey", "Null");
        if (SystemUtils.getCurrentProcessName(context).equals(context.getPackageName())) {
            currentUserId = sharedPreferences.getString("userId", "Null");
        } else {
            currentUserId = NativeClient.getInstance().getCurrentUserId();
        }
        return DeviceUtils.ShortMD5(0, string, currentUserId, tag);
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x003b A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:16:0x003c A[Catch: Exception -> 0x0057, TRY_LEAVE, TryCatch #0 {Exception -> 0x0057, blocks: (B:3:0x0001, B:5:0x0007, B:7:0x0011, B:9:0x0021, B:16:0x003c, B:11:0x002d, B:12:0x0033), top: B:29:0x0001 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static int readPictureDegree(Context context, String path) throws FileNotFoundException {
        ExifInterface exifInterface;
        try {
            if (LibStorageUtils.isBuildAndTargetForQ(context) && uriStartWithContent(Uri.parse(path))) {
                ParcelFileDescriptor parcelFileDescriptorOpenFileDescriptor = context.getContentResolver().openFileDescriptor(Uri.parse(path), "r");
                exifInterface = parcelFileDescriptorOpenFileDescriptor != null ? new ExifInterface(parcelFileDescriptorOpenFileDescriptor.getFileDescriptor()) : null;
                if (exifInterface != null) {
                }
            } else {
                ExifInterface exifInterface2 = new ExifInterface(path);
                exifInterface = exifInterface2;
                if (exifInterface != null) {
                    return 0;
                }
                int attributeInt = exifInterface.getAttributeInt(androidx.exifinterface.media.ExifInterface.TAG_ORIENTATION, 1);
                if (attributeInt == 3) {
                    return 180;
                }
                if (attributeInt == 6) {
                    return 90;
                }
                if (attributeInt != 8) {
                    return 0;
                }
                return Constants.VIDEO_ORIENTATION_270;
            }
        } catch (Exception unused) {
            RLog.e(TAG, "readPictureDegree error");
            return 0;
        }
    }

    public static boolean isFileExistsWithUri(Context pContext, Uri pUri) throws IOException {
        if (pUri == null) {
            return false;
        }
        if (uriStartWithFile(pUri)) {
            return new File(pUri.toString().substring(7)).exists();
        }
        if (uriStartWithContent(pUri)) {
            try {
                InputStream inputStreamOpenInputStream = pContext.getContentResolver().openInputStream(pUri);
                boolean z = inputStreamOpenInputStream != null;
                if (inputStreamOpenInputStream != null) {
                    try {
                        inputStreamOpenInputStream.close();
                    } catch (IOException unused) {
                        RLog.d(TAG, "isFileExistsWithUri IOException");
                    }
                }
                return z;
            } catch (Exception unused2) {
                return false;
            }
        }
        if (pUri.toString().startsWith("/")) {
            return new File(pUri.toString()).exists();
        }
        return false;
    }

    public static long getFileLengthWithUri(Context pContext, Uri pUri) {
        if (pUri == null) {
            return -1L;
        }
        if (uriStartWithFile(pUri)) {
            File file = new File(pUri.toString().substring(7));
            if (file.exists()) {
                return file.length();
            }
            return -1L;
        }
        if (uriStartWithContent(pUri)) {
            InputStream inputStreamOpenInputStream = null;
            try {
                inputStreamOpenInputStream = pContext.getContentResolver().openInputStream(pUri);
                if (inputStreamOpenInputStream != null) {
                    return inputStreamOpenInputStream.available();
                }
                return -1L;
            } catch (Exception unused) {
                return -1L;
            } finally {
                Request.closeInputStream(inputStreamOpenInputStream);
            }
        }
        File file2 = new File(pUri.toString());
        if (file2.exists()) {
            return file2.length();
        }
        return -1L;
    }

    public static boolean isValidateLocalUri(Uri pUri) {
        return uriStartWithFile(pUri) || uriStartWithContent(pUri);
    }

    public static boolean uriStartWithFile(Uri pUri) {
        return pUri != null && LibStorageUtils.FILE.equals(pUri.getScheme()) && pUri.toString().length() > 7;
    }

    public static boolean uriStartWithContent(Uri srcUri) {
        return srcUri != null && "content".equals(srcUri.getScheme());
    }

    public static String getSuffix(Uri srcUri) {
        if (srcUri == null) {
            return null;
        }
        return getSuffix(srcUri.toString());
    }

    public static String getSuffix(String path) {
        int iLastIndexOf;
        if (!TextUtils.isEmpty(path) && (iLastIndexOf = path.lastIndexOf(".")) >= 0) {
            return path.substring(iLastIndexOf + 1);
        }
        return null;
    }

    public static FileInfo getFileInfoByUri(Context context, Uri uri) {
        if (uriStartWithContent(uri)) {
            return getFileInfoByContent(context, uri);
        }
        if (uriStartWithFile(uri)) {
            return getFileInfoByFile(uri);
        }
        return null;
    }

    private static FileInfo getFileInfoByFile(Uri uri) {
        if (uriStartWithFile(uri)) {
            File file = new File(uri.toString().substring(7));
            if (!file.exists()) {
                return null;
            }
            FileInfo fileInfo = new FileInfo();
            String name = file.getName();
            fileInfo.setSize(file.length());
            fileInfo.setName(name);
            int iLastIndexOf = name.lastIndexOf(".");
            if (iLastIndexOf > 0) {
                fileInfo.setType(file.getName().substring(iLastIndexOf + 1));
            }
            return fileInfo;
        }
        RLog.e(TAG, "getDocumentByFile uri is not file");
        return null;
    }

    public static FileInfo getFileInfoByFile(File file) {
        if (file != null) {
            if (file.exists()) {
                FileInfo fileInfo = new FileInfo();
                String name = file.getName();
                fileInfo.setSize(file.length());
                fileInfo.setName(name);
                int iLastIndexOf = name.lastIndexOf(".");
                if (iLastIndexOf > 0) {
                    fileInfo.setType(file.getName().substring(iLastIndexOf + 1));
                }
                return fileInfo;
            }
            RLog.e(TAG, "getFileInfoByFile file is not exist");
            return null;
        }
        RLog.e(TAG, "getFileInfoByFile file is null");
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:70:0x0127  */
    /* JADX WARN: Type inference failed for: r3v0 */
    /* JADX WARN: Type inference failed for: r3v1, types: [android.database.Cursor] */
    /* JADX WARN: Type inference failed for: r3v2 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private static FileInfo getFileInfoByContent(Context context, Uri uri) throws Throwable {
        Cursor cursorQuery;
        String strSanitizeFilename;
        long j;
        ?? r3 = 0;
        if (!uriStartWithContent(uri)) {
            RLog.e(TAG, "getDocumentByContent uri is not content");
            return null;
        }
        String[] strArr = {"_display_name", "_size", "mime_type"};
        try {
            try {
                FileInfo fileInfo = new FileInfo();
                cursorQuery = context.getContentResolver().query(uri, strArr, null, null, null);
                try {
                    if (cursorQuery == null) {
                        RLog.e(TAG, "getFileInfoByContent cursor is null");
                        if (cursorQuery != null) {
                            cursorQuery.close();
                        }
                        return null;
                    }
                    if (!cursorQuery.moveToFirst()) {
                        if (cursorQuery != null) {
                            cursorQuery.close();
                        }
                        return null;
                    }
                    if (cursorQuery.getColumnCount() <= 0) {
                        if (cursorQuery != null) {
                            cursorQuery.close();
                        }
                        return null;
                    }
                    int columnIndex = cursorQuery.getColumnIndex("_display_name");
                    String string = "";
                    if (columnIndex >= 0) {
                        strSanitizeFilename = sanitizeFilename(cursorQuery.getString(columnIndex));
                    } else {
                        RLog.e(TAG, "getFileInfoByContent columnIndex name");
                        strSanitizeFilename = "";
                    }
                    int columnIndex2 = cursorQuery.getColumnIndex("_size");
                    if (columnIndex2 >= 0) {
                        j = cursorQuery.getLong(columnIndex2);
                    } else {
                        RLog.e(TAG, "getFileInfoByContent columnIndex size");
                        j = 0;
                    }
                    int columnIndex3 = cursorQuery.getColumnIndex("mime_type");
                    if (columnIndex3 >= 0) {
                        string = cursorQuery.getString(columnIndex3);
                    } else {
                        RLog.e(TAG, "getFileInfoByContent columnIndex mimeType");
                    }
                    fileInfo.setName(strSanitizeFilename);
                    fileInfo.setSize(j);
                    if (strSanitizeFilename == null || TextUtils.isEmpty(strSanitizeFilename)) {
                        RLog.e(TAG, "getFileInfoByContent getName is empty");
                        if (cursorQuery != null) {
                            cursorQuery.close();
                        }
                        return null;
                    }
                    int iLastIndexOf = strSanitizeFilename.lastIndexOf(".");
                    if (iLastIndexOf > 0) {
                        fileInfo.setType(strSanitizeFilename.substring(iLastIndexOf + 1));
                    } else if (TextUtils.isEmpty(string)) {
                        RLog.e(TAG, "getFileInfoByContent mimeType null");
                    } else {
                        String extensionFromMimeType = MimeTypeMap.getSingleton().getExtensionFromMimeType(string);
                        if (!TextUtils.isEmpty(extensionFromMimeType)) {
                            fileInfo.setName(fileInfo.getName() + "." + extensionFromMimeType);
                            fileInfo.setType(extensionFromMimeType);
                        }
                    }
                    if (cursorQuery.moveToNext()) {
                        RLog.e(TAG, "uri is error,cursor has second value,uri is" + uri);
                    }
                    if (cursorQuery != null) {
                        cursorQuery.close();
                    }
                    return fileInfo;
                } catch (Exception e) {
                    e = e;
                    RLog.e(TAG, "getDocumentByContent is error", e);
                    if (cursorQuery != null) {
                        cursorQuery.close();
                    }
                    return null;
                }
            } catch (Throwable th) {
                th = th;
                r3 = context;
                if (r3 != 0) {
                    r3.close();
                }
                throw th;
            }
        } catch (Exception e2) {
            e = e2;
            cursorQuery = null;
        } catch (Throwable th2) {
            th = th2;
            if (r3 != 0) {
            }
            throw th;
        }
    }

    public static String getFileTypeFromInputStream(InputStream inputStream) {
        String strBytesToHexString;
        if (inputStream == null) {
            return "";
        }
        byte[] bArr = new byte[4];
        try {
            if (inputStream.read(bArr, 0, 4) != 4 || (strBytesToHexString = bytesToHexString(bArr)) == null || strBytesToHexString.length() <= 0) {
                return "";
            }
            for (String str : new ArrayList(FILE_TYPE_MAP.keySet())) {
                if (strBytesToHexString.contains(str.toUpperCase()) || str.toUpperCase().contains(strBytesToHexString)) {
                    return FILE_TYPE_MAP.get(str);
                }
            }
            return "";
        } catch (IOException e) {
            e.printStackTrace();
            return "";
        }
    }

    public static String getFileTypeFromByteData(byte[] data) {
        if (data == null) {
            return null;
        }
        try {
            if (data.length <= 4) {
                return null;
            }
            byte[] bArr = new byte[4];
            System.arraycopy(data, 0, bArr, 0, 4);
            String strBytesToHexString = bytesToHexString(bArr);
            if (strBytesToHexString == null || strBytesToHexString.length() <= 0) {
                return "";
            }
            for (String str : new ArrayList(FILE_TYPE_MAP.keySet())) {
                if (strBytesToHexString.contains(str.toUpperCase()) || str.toUpperCase().contains(strBytesToHexString)) {
                    return FILE_TYPE_MAP.get(str);
                }
            }
            return "";
        } catch (Exception e) {
            e.printStackTrace();
            return "";
        }
    }

    private static String bytesToHexString(byte[] src) {
        StringBuilder sb = new StringBuilder();
        if (src == null || src.length <= 0) {
            return null;
        }
        for (byte b : src) {
            String upperCase = Integer.toHexString(b & UnsignedBytes.MAX_VALUE).toUpperCase();
            if (upperCase.length() < 2) {
                sb.append(0);
            }
            sb.append(upperCase);
        }
        return sb.toString();
    }

    public static InputStream getFileInputStream(Context context, Uri uri) {
        try {
            if (uriStartWithFile(uri)) {
                return new FileInputStream(new File(uri.toString().substring(7)));
            }
            if (uriStartWithContent(uri)) {
                return context.getContentResolver().openInputStream(uri);
            }
            if (uri != null) {
                return new FileInputStream(new File(uri.toString()));
            }
            return null;
        } catch (Exception e) {
            RLog.e(TAG, "getFileInputStream error:" + e.getMessage());
            return null;
        }
    }

    public static File getExternalCacheDir(Context context) {
        if (context == null) {
            return null;
        }
        try {
            return context.getExternalCacheDir();
        } catch (Exception unused) {
            return null;
        }
    }

    public static String generateKey() {
        byte[] bytes = String.valueOf(System.currentTimeMillis()).getBytes();
        int length = bytes.length - 4;
        int i = 0;
        int i2 = length;
        while (i < length) {
            bytes[i] = (byte) (bytes[i2] ^ bytes[i]);
            i++;
            i2 = (i % 4) + length;
        }
        return Base64.encodeToString(bytes, 8).replace("+", "-").replace("/", "-");
    }

    public static String getJsonOutPath(Context context) {
        try {
            return context.getExternalFilesDir(Environment.DIRECTORY_DOCUMENTS).getAbsolutePath() + "/" + System.currentTimeMillis() + PrivateSliceUploadInfo.FILE_SUFFIX;
        } catch (Exception e) {
            e.printStackTrace();
            return "";
        }
    }

    public static String sanitizeFilename(String displayName) {
        if (displayName == null) {
            return null;
        }
        String[] strArr = {"..", "/"};
        String strReplace = displayName.split("/")[r1.length - 1];
        for (int i = 0; i < 2; i++) {
            strReplace = strReplace.replace(strArr[i], "_");
        }
        if (!displayName.equals(strReplace)) {
            io.rong.common.rlog.RLog.e(TAG, "sanitizeFilename: " + displayName + " -> " + strReplace);
        }
        return strReplace;
    }

    public static String getUrlFileName(String url, String fileName) {
        if (url.startsWith(a.s)) {
            Uri uri = Uri.parse(url);
            if (!TextUtils.isEmpty(uri.getPath())) {
                return uri.getPath().replace("/", "");
            }
        }
        return fileName;
    }
}
