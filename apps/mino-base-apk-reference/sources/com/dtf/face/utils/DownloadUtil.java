package com.dtf.face.utils;

import android.text.TextUtils;
import android.util.Pair;
import com.dtf.face.log.RecordService;
import com.dtf.face.network.APICallback;
import com.dtf.face.thread.ThreadControl;
import io.rong.imlib.filetransfer.download.BaseRequest;
import java.io.BufferedInputStream;
import java.io.File;
import java.io.FileOutputStream;
import java.net.HttpURLConnection;
import java.net.URL;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArrayList;

/* loaded from: classes.dex */
public class DownloadUtil {
    private static final String ERR_CODE_DOWNLOAD_ERROR = "DOWNLOAD-ERROR";
    public static final String ERR_CODE_INVALID_MODEL = "INVALID_FILE";
    public static final String ERR_CODE_MD5_ERROR = "MD5-ERROR";
    public static final String ERR_CODE_NO_URLS = "NO_URL";
    public static final String ERR_CODE_NULL_PARAMS = "NULL-PARAMS";
    public static final String ERR_CODE_RETRY_OVER = "RETRY-OVER";
    private static Map<String, CopyOnWriteArrayList<APICallback<Pair<File, String>>>> sDownLoadCallBack = new ConcurrentHashMap();

    public static Pair<File, String> downloadFile(String str, String str2, String str3, String str4, int i) {
        String str5 = str;
        String str6 = str2;
        String str7 = str4;
        if (TextUtils.isEmpty(str) || TextUtils.isEmpty(str2)) {
            RecordService recordService = RecordService.getInstance();
            String[] strArr = new String[10];
            strArr[0] = "url";
            if (str5 == null) {
                str5 = "null";
            }
            strArr[1] = str5;
            strArr[2] = "fileSavePath";
            if (str6 == null) {
                str6 = "null";
            }
            strArr[3] = str6;
            strArr[4] = "fileName";
            strArr[5] = str3 == null ? "null" : str3;
            strArr[6] = "fileMD5";
            if (str7 == null) {
                str7 = "null";
            }
            strArr[7] = str7;
            strArr[8] = "retryTimes";
            strArr[9] = String.valueOf(i);
            recordService.recordEvent(4, "dowloadFileError", strArr);
            return null;
        }
        String md5 = TextUtils.isEmpty(str3) ? MiscUtil.getMd5(str.getBytes()) : str3;
        File file = new File(str6 + File.separator + md5);
        if (file.exists()) {
            return new Pair<>(file, file.getAbsolutePath());
        }
        File file2 = file;
        int i2 = -1;
        BufferedInputStream bufferedInputStream = null;
        FileOutputStream fileOutputStream = null;
        while (i2 < i) {
            try {
                File file3 = new File(str6);
                if (!file3.exists()) {
                    FileUtil.mkDir(file3);
                }
                URL url = new URL(str5);
                HttpURLConnection httpURLConnection = (HttpURLConnection) url.openConnection();
                httpURLConnection.setRequestMethod(BaseRequest.METHOD_GET);
                httpURLConnection.setConnectTimeout(5000);
                httpURLConnection.setReadTimeout(10000);
                httpURLConnection.setRequestProperty("Charset", "UTF-8");
                httpURLConnection.connect();
                File file4 = new File(str6 + File.separator + md5);
                try {
                    url.openConnection();
                    BufferedInputStream bufferedInputStream2 = new BufferedInputStream(httpURLConnection.getInputStream());
                    try {
                        FileOutputStream fileOutputStream2 = new FileOutputStream(file4);
                        try {
                            byte[] bArr = new byte[1024];
                            while (true) {
                                int i3 = bufferedInputStream2.read(bArr);
                                if (i3 == -1) {
                                    break;
                                }
                                fileOutputStream2.write(bArr, 0, i3);
                            }
                            if (TextUtils.isEmpty(str4)) {
                                Pair<File, String> pair = new Pair<>(file4, str5);
                                try {
                                    bufferedInputStream2.close();
                                    fileOutputStream2.close();
                                } catch (Throwable th) {
                                    RecordService.getInstance().recordException(th);
                                }
                                return pair;
                            }
                            if (str7.equals(MiscUtil.getFileMd5(file4.getAbsolutePath()))) {
                                Pair<File, String> pair2 = new Pair<>(file4, str5);
                                try {
                                    bufferedInputStream2.close();
                                    fileOutputStream2.close();
                                } catch (Throwable th2) {
                                    RecordService.getInstance().recordException(th2);
                                }
                                return pair2;
                            }
                            FileUtil.deleteFile(file4);
                            Pair<File, String> pair3 = new Pair<>(null, ERR_CODE_MD5_ERROR);
                            try {
                                bufferedInputStream2.close();
                                fileOutputStream2.close();
                            } catch (Throwable th3) {
                                RecordService.getInstance().recordException(th3);
                            }
                            return pair3;
                        } catch (Throwable th4) {
                            th = th4;
                            bufferedInputStream = bufferedInputStream2;
                            fileOutputStream = fileOutputStream2;
                            file2 = file4;
                            try {
                                RecordService.getInstance().recordException(th);
                                FileUtil.deleteFile(file2);
                                i2++;
                                if (i2 >= i) {
                                    Pair<File, String> pair4 = new Pair<>(null, ERR_CODE_RETRY_OVER);
                                    if (bufferedInputStream != null) {
                                        try {
                                            bufferedInputStream.close();
                                        } catch (Throwable th5) {
                                            RecordService.getInstance().recordException(th5);
                                            return pair4;
                                        }
                                    }
                                    if (fileOutputStream != null) {
                                        fileOutputStream.close();
                                    }
                                    return pair4;
                                }
                                if (bufferedInputStream != null) {
                                    try {
                                        bufferedInputStream.close();
                                    } catch (Throwable th6) {
                                        RecordService.getInstance().recordException(th6);
                                    }
                                }
                                if (fileOutputStream != null) {
                                    fileOutputStream.close();
                                }
                            } finally {
                            }
                        }
                    } catch (Throwable th7) {
                        th = th7;
                        bufferedInputStream = bufferedInputStream2;
                    }
                } catch (Throwable th8) {
                    th = th8;
                }
            } catch (Throwable th9) {
                th = th9;
            }
        }
        return new Pair<>(file2, file2.getAbsolutePath());
    }

    public static void downloadFileAsync(final String str, final String str2, final String str3, final String str4, final int i, APICallback<Pair<File, String>> aPICallback) {
        if (TextUtils.isEmpty(str) || TextUtils.isEmpty(str2)) {
            if (aPICallback != null) {
                aPICallback.onError(ERR_CODE_NULL_PARAMS, TextUtils.isEmpty(str) ? "urlPath is null" : "fileSavePath is null", null);
                return;
            }
            return;
        }
        synchronized (DownloadUtil.class) {
            if (sDownLoadCallBack.get(str) != null) {
                if (aPICallback != null) {
                    sDownLoadCallBack.get(str).add(aPICallback);
                }
                return;
            }
            CopyOnWriteArrayList<APICallback<Pair<File, String>>> copyOnWriteArrayList = new CopyOnWriteArrayList<>();
            if (aPICallback != null) {
                copyOnWriteArrayList.add(aPICallback);
            }
            sDownLoadCallBack.put(str, copyOnWriteArrayList);
            ThreadControl.runOnMultiThread(new Runnable() { // from class: com.dtf.face.utils.DownloadUtil.1
                @Override // java.lang.Runnable
                public void run() {
                    Pair<File, String> pair;
                    File file = new File(str2 + File.separator + str3);
                    String str5 = "UNKNOWN";
                    if (file.exists()) {
                        pair = new Pair<>(file, file.getAbsolutePath());
                    } else {
                        Pair<File, String> pairDownloadFile = DownloadUtil.downloadFile(str, str2, str3, str4, i);
                        if (pairDownloadFile != null) {
                            File file2 = (File) pairDownloadFile.first;
                            String str6 = (String) pairDownloadFile.second;
                            pair = pairDownloadFile;
                            file = file2;
                            str5 = str6;
                        } else {
                            pair = pairDownloadFile;
                            file = null;
                        }
                    }
                    synchronized (DownloadUtil.class) {
                        CopyOnWriteArrayList copyOnWriteArrayList2 = (CopyOnWriteArrayList) DownloadUtil.sDownLoadCallBack.remove(str);
                        if (file != null) {
                            Iterator it = copyOnWriteArrayList2.iterator();
                            while (it.hasNext()) {
                                ((APICallback) it.next()).onSuccess(pair);
                            }
                        } else {
                            Iterator it2 = copyOnWriteArrayList2.iterator();
                            while (it2.hasNext()) {
                                ((APICallback) it2.next()).onError(DownloadUtil.ERR_CODE_DOWNLOAD_ERROR, str5, null);
                            }
                        }
                    }
                }
            });
        }
    }

    public static boolean downloadFileSync(String str, String str2, String str3, String str4, int i) {
        Pair<File, String> pairDownloadFile = downloadFile(str, str2, str3, str4, i);
        return (pairDownloadFile == null || pairDownloadFile.first == null) ? false : true;
    }
}
