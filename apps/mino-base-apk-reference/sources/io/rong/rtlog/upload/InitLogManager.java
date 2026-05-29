package io.rong.rtlog.upload;

import android.content.Context;
import android.util.Log;
import io.rong.common.FileUtils;
import io.rong.common.rlog.RLog;
import io.rong.common.utils.SessionUtils;
import io.rong.rtslog.RtsLogConst;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileOutputStream;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;

/* loaded from: classes3.dex */
public class InitLogManager {
    private static final String SHARED_FILE = "/data/data/cn.rongcloud.im/shared_data";
    private static final String TAG = "InitLogManager";
    private final String COMMA = RtsLogConst.COMMA;
    private final String INIT_CRASH_LOG_SUFFIX = "init_crash_log";
    private String mInitLogFileName = "";

    InitLogManager() {
    }

    public static InitLogManager getInstance() {
        return SingletonHolder.instance;
    }

    private static class SingletonHolder {
        private static final InitLogManager instance = new InitLogManager();

        private SingletonHolder() {
        }
    }

    public synchronized void init(Context context) {
        String str = getUploadFileCacheDir(context) + "/init_crash_log";
        this.mInitLogFileName = str;
        setFilePath(str);
    }

    public synchronized void writeToInitLog(final int level, final int type, final String tag, final String metaJson, final long timestamp) {
        String str;
        String str2;
        String str3;
        FileOutputStream fileOutputStream;
        try {
            if (type == 0) {
                str = "IM";
            } else {
                if (type != 1) {
                    Log.d(TAG, "writeToInitLog fail. Error type.");
                    return;
                }
                str = "RTC";
            }
            String strEscape = escape(metaJson);
            int i = level - 1;
            int i2 = 4;
            if (i > 4) {
                i = i2;
            } else {
                i2 = -2;
                if (i < -2) {
                    i = i2;
                }
            }
            String str4 = (SessionUtils.getSessionId() + RtsLogConst.COMMA + timestamp + RtsLogConst.COMMA + str + RtsLogConst.COMMA + i + RtsLogConst.COMMA + tag + RtsLogConst.COMMA + strEscape).trim() + "\r\n";
            FileOutputStream fileOutputStream2 = null;
            try {
                try {
                    fileOutputStream = new FileOutputStream(new File(this.mInitLogFileName), true);
                } catch (Throwable th) {
                    th = th;
                }
            } catch (IOException | SecurityException unused) {
            }
            try {
                fileOutputStream.write(str4.getBytes());
                fileOutputStream.flush();
                try {
                    fileOutputStream.close();
                } catch (IOException unused2) {
                    str2 = TAG;
                    str3 = "Write init Crash log ignored";
                    RLog.i(str2, str3);
                }
            } catch (IOException | SecurityException unused3) {
                fileOutputStream2 = fileOutputStream;
                RLog.d(TAG, "Write init Crash log error");
                if (fileOutputStream2 != null) {
                    try {
                        fileOutputStream2.close();
                    } catch (IOException unused4) {
                        str2 = TAG;
                        str3 = "Write init Crash log ignored";
                        RLog.i(str2, str3);
                    }
                }
            } catch (Throwable th2) {
                th = th2;
                fileOutputStream2 = fileOutputStream;
                if (fileOutputStream2 != null) {
                    try {
                        fileOutputStream2.close();
                    } catch (IOException unused5) {
                        RLog.i(TAG, "Write init Crash log ignored");
                    }
                }
                throw th;
            }
        } catch (Throwable th3) {
            throw th3;
        }
    }

    private String escape(String input) {
        if (input == null) {
            return null;
        }
        return "\"" + input.replace("\"", "\"\"") + "\"";
    }

    public synchronized boolean isInitLogFile(String fileName) {
        if (this.mInitLogFileName.isEmpty()) {
            this.mInitLogFileName = getFilePath();
        }
        return this.mInitLogFileName.equals(fileName);
    }

    public synchronized String getInitLogFileName() {
        if (this.mInitLogFileName.isEmpty()) {
            this.mInitLogFileName = getFilePath();
        }
        if (!new File(this.mInitLogFileName).exists()) {
            RLog.d(TAG, "Init crash log file not exist. ");
            return "";
        }
        return this.mInitLogFileName;
    }

    public synchronized boolean deleteInitLog() {
        File file = new File(this.mInitLogFileName);
        if (!file.exists()) {
            RLog.d(TAG, "Init crash log file not exist. ");
            return false;
        }
        boolean zDelete = file.delete();
        if (!zDelete) {
            RLog.d(TAG, "Error occur while delete init crash log file. ");
        }
        return zDelete;
    }

    private String getUploadFileCacheDir(Context context) {
        if (context != null) {
            File externalCacheDir = FileUtils.getExternalCacheDir(context);
            if (externalCacheDir != null) {
                return externalCacheDir.getAbsolutePath();
            }
            File cacheDir = context.getCacheDir();
            if (cacheDir != null) {
                return cacheDir.getAbsolutePath();
            }
            return null;
        }
        RLog.d(TAG, "getUploadFileCacheDir - context is null, may not init.");
        return null;
    }

    private void setFilePath(String path) {
        try {
            FileWriter fileWriter = new FileWriter(SHARED_FILE);
            try {
                fileWriter.write(path);
                fileWriter.close();
            } finally {
            }
        } catch (IOException unused) {
            Log.d(TAG, "write to file fail.");
        }
    }

    private String getFilePath() throws IOException {
        try {
            BufferedReader bufferedReader = new BufferedReader(new FileReader(SHARED_FILE));
            try {
                String line = bufferedReader.readLine();
                bufferedReader.close();
                return line;
            } finally {
            }
        } catch (IOException unused) {
            return "";
        }
    }
}
