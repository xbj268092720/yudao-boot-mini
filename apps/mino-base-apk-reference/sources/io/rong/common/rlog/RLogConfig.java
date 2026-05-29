package io.rong.common.rlog;

import android.content.Context;
import android.content.SharedPreferences;
import android.content.pm.ApplicationInfo;
import io.rong.common.LibStorageUtils;
import java.io.File;
import java.io.FileFilter;
import java.util.Comparator;
import java.util.TreeSet;

/* loaded from: classes2.dex */
public class RLogConfig {
    public static final long DEFAULT_MAX_SIZE = 1048576;
    private static final String LOG_DIR = "RLog";
    public static final String LOG_SUFFIX = ".log";
    private static final String R_FILE_MAX_SIZE = "r_file_max_size";
    private static final String R_LOG_LEVEL = "r_log_level";
    private static final String R_START_TIME = "r_start_time";
    private static final String R_UPLOAD_URL = "r_upload_url";
    private static final String R_ZIP_CONFIG = "r_zip_config";
    private static final String R_ZIP_MAX_SIZE = "r_zip_max_size";
    private static final String SP_NAME = "FwLog";
    private static final String TAG = "RLogConfig";
    public static final String ZIP_SUFFIX = ".gz";
    private static SharedPreferences mSp;
    private boolean isDebugMode;
    private String mAppKey;
    private String mLogPath;
    private String mSdkVersion;
    private long mStartTime;
    private ZipConfig mZipConfig;
    private String uploadUrl;
    private String userId;
    private String mFileName = "r.log";
    private int mLogLevel = 0;
    private long mFileMaxSize = DEFAULT_MAX_SIZE;
    private long mZipMaxSize = DEFAULT_MAX_SIZE;
    private boolean isFirstGetLevel = true;
    private boolean isFirstFileMaxSize = true;
    private boolean isFirstZipMaxSize = true;
    private boolean isFirstStartTime = true;

    public RLogConfig(Context pContext, String pAppKey, String pSdkVersion) {
        ApplicationInfo applicationInfo = pContext.getApplicationInfo();
        this.isDebugMode = (applicationInfo == null || (applicationInfo.flags & 2) == 0) ? false : true;
        this.mAppKey = pAppKey;
        this.mSdkVersion = pSdkVersion;
        mSp = pContext.getSharedPreferences(SP_NAME, 0);
        this.mLogPath = LibStorageUtils.getFilesDir(pContext, LOG_DIR);
        initZipConfig();
    }

    public String getLogPath() {
        return this.mLogPath;
    }

    public void setLogPath(String pLogPath) {
        this.mLogPath = pLogPath;
    }

    public String getFileName() {
        return this.mFileName;
    }

    public void setFileName(String pFileName) {
        this.mFileName = pFileName;
    }

    public String getFilePath() {
        return this.mLogPath + File.separator + this.mFileName;
    }

    public void setLogLevel(int pLogLevel) {
        this.mLogLevel = pLogLevel;
        SharedPreferences sharedPreferences = mSp;
        if (sharedPreferences != null) {
            sharedPreferences.edit().putInt(R_LOG_LEVEL, pLogLevel).apply();
        }
    }

    public void setFileMaxSize(long pFileMaxSize) {
        this.mFileMaxSize = pFileMaxSize;
        SharedPreferences sharedPreferences = mSp;
        if (sharedPreferences != null) {
            sharedPreferences.edit().putLong(R_FILE_MAX_SIZE, pFileMaxSize).apply();
        }
    }

    public void setZipMaxSize(long pZipMaxSize) {
        this.mZipMaxSize = pZipMaxSize;
        SharedPreferences sharedPreferences = mSp;
        if (sharedPreferences != null) {
            sharedPreferences.edit().putLong(R_ZIP_MAX_SIZE, pZipMaxSize).apply();
        }
    }

    public void setStartTime(long pStartTime) {
        this.mStartTime = pStartTime;
        SharedPreferences sharedPreferences = mSp;
        if (sharedPreferences != null) {
            sharedPreferences.edit().putLong(R_START_TIME, pStartTime).apply();
        }
    }

    public int getLogLevel() {
        SharedPreferences sharedPreferences;
        if (this.isFirstGetLevel && (sharedPreferences = mSp) != null) {
            this.mLogLevel = sharedPreferences.getInt(R_LOG_LEVEL, 0);
            this.isFirstGetLevel = false;
        }
        return this.mLogLevel;
    }

    public long getFileMaxSize() {
        SharedPreferences sharedPreferences;
        if (this.isFirstFileMaxSize && (sharedPreferences = mSp) != null) {
            this.mFileMaxSize = sharedPreferences.getLong(R_FILE_MAX_SIZE, DEFAULT_MAX_SIZE);
            this.isFirstFileMaxSize = false;
        }
        return this.mFileMaxSize;
    }

    public long getZipMaxSize() {
        SharedPreferences sharedPreferences;
        if (this.isFirstZipMaxSize && (sharedPreferences = mSp) != null) {
            this.mZipMaxSize = sharedPreferences.getLong(R_ZIP_MAX_SIZE, DEFAULT_MAX_SIZE);
            this.isFirstZipMaxSize = false;
        }
        return this.mZipMaxSize;
    }

    public long getStartTime() {
        SharedPreferences sharedPreferences;
        if (this.isFirstStartTime && (sharedPreferences = mSp) != null) {
            this.mStartTime = sharedPreferences.getLong(R_START_TIME, System.currentTimeMillis());
            this.isFirstStartTime = false;
        }
        return this.mStartTime;
    }

    public String getUploadUrl() {
        SharedPreferences sharedPreferences;
        if (this.uploadUrl == null && (sharedPreferences = mSp) != null) {
            this.uploadUrl = sharedPreferences.getString(R_UPLOAD_URL, "https://feedback.rong-edge.com");
        }
        return this.uploadUrl;
    }

    public void setUploadUrl(String uploadUrl) {
        this.uploadUrl = uploadUrl;
        SharedPreferences sharedPreferences = mSp;
        if (sharedPreferences != null) {
            sharedPreferences.edit().putString(R_UPLOAD_URL, uploadUrl).apply();
        }
    }

    public String getUserId() {
        return this.userId;
    }

    public void setUserId(String userId) {
        this.userId = userId;
    }

    public String getAppKey() {
        return this.mAppKey;
    }

    public String getSdkVersion() {
        return this.mSdkVersion;
    }

    public boolean isDebugMode() {
        return this.isDebugMode;
    }

    public ZipConfig getZipConfig() {
        return this.mZipConfig;
    }

    public void clearZipConfig() {
        ZipConfig zipConfig = this.mZipConfig;
        if (zipConfig != null) {
            zipConfig.clear();
            this.mZipConfig = null;
        }
    }

    public void initZipConfig() {
        this.mZipConfig = refreshZipConfig();
    }

    private ZipConfig refreshZipConfig() {
        File file = new File(this.mLogPath);
        if (!file.exists() || !file.isDirectory()) {
            return null;
        }
        File[] fileArrListFiles = file.listFiles(new FileFilter() { // from class: io.rong.common.rlog.RLogConfig.1
            @Override // java.io.FileFilter
            public boolean accept(File pathname) {
                if (pathname.isFile()) {
                    return pathname.getName().endsWith(RLogConfig.ZIP_SUFFIX);
                }
                return false;
            }
        });
        TreeSet treeSet = new TreeSet(new Comparator<File>() { // from class: io.rong.common.rlog.RLogConfig.2
            @Override // java.util.Comparator
            public int compare(File o1, File o2) {
                return o1.lastModified() - o2.lastModified() < 0 ? -1 : 1;
            }
        });
        long length = 0;
        if (fileArrListFiles != null) {
            for (File file2 : fileArrListFiles) {
                length += file2.length();
                treeSet.add(file2);
            }
        }
        return new ZipConfig(length, treeSet);
    }

    public static class ZipConfig {
        private long currentSize;
        private TreeSet<File> zipFiles;

        public ZipConfig(long pCurrentSize, TreeSet<File> pZipFiles) {
            this.currentSize = pCurrentSize;
            this.zipFiles = pZipFiles;
        }

        public void setCurrentSize(long pCurrentSize) {
            this.currentSize = pCurrentSize;
        }

        public long getCurrentSize() {
            return this.currentSize;
        }

        public TreeSet<File> getZipFiles() {
            return this.zipFiles;
        }

        public void addFile(File pFile) {
            this.zipFiles.add(pFile);
        }

        public void clear() {
            TreeSet<File> treeSet = this.zipFiles;
            if (treeSet != null) {
                treeSet.clear();
                this.zipFiles = null;
            }
        }
    }
}
