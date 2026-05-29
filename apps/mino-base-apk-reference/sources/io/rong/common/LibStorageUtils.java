package io.rong.common;

import android.content.Context;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.os.Build;
import android.os.Environment;
import android.text.TextUtils;
import io.rong.imlib.RCConfiguration;
import io.rong.imlib.common.SavePathUtils;
import java.io.File;

/* loaded from: classes2.dex */
public class LibStorageUtils {
    public static final String AUDIO = "audio";
    public static final String DB_STORAGE = "storage";
    public static final String DB_STORAGE_PRIVATE = "storage.db";
    public static final String DIR = "RongCloud";
    public static final String FILE = "file";
    public static final String IMAGE = "image";
    public static final String MEDIA = "media";
    private static final String TAG = "LibStorageUtils";
    public static final String VIDEO = "video";
    private static Boolean isBuildAndTargetForQ;

    public static boolean isScopedStorageMode(Context context) {
        boolean zIsqStorageModeEnable = RCConfiguration.getInstance().isqStorageModeEnable();
        if (context.getApplicationInfo().targetSdkVersion < 30 || zIsqStorageModeEnable) {
            return zIsqStorageModeEnable;
        }
        return true;
    }

    private static boolean isForceScopedStorage(Context context) {
        return context.getApplicationInfo().targetSdkVersion >= 30 && Build.VERSION.SDK_INT >= 30;
    }

    public static boolean isBuildAndTargetForQ(Context context) {
        if (isBuildAndTargetForQ == null) {
            isBuildAndTargetForQ = Boolean.valueOf(Build.VERSION.SDK_INT >= 29 && context.getApplicationInfo().targetSdkVersion >= 29);
        }
        return isBuildAndTargetForQ.booleanValue();
    }

    public static boolean isOsAndTargetForR(Context context) {
        return Build.VERSION.SDK_INT >= 30 && context.getApplicationInfo().targetSdkVersion >= 30;
    }

    @Deprecated
    public static String getMediaDownloadDir(Context context) {
        return getMediaDownloadDir(context, MEDIA);
    }

    public static String getMediaDownloadDir(Context context, String dir) {
        if (!SavePathUtils.isSavePathEmpty()) {
            File file = new File(SavePathUtils.getSavePath(), MEDIA);
            if (!file.exists() && !file.mkdirs()) {
                RLog.e(TAG, "getSavePath mkdirs error path is  " + file.getAbsolutePath());
            }
            return file.getAbsolutePath();
        }
        boolean zEquals = Environment.getExternalStorageState().equals("mounted");
        String path = context.getCacheDir().getPath();
        if (!zEquals) {
            RLog.d(TAG, "getSavePath error, sdcard does not exist.");
            return path;
        }
        String mediaMessageDefaultSavePath = RCConfiguration.getInstance().getMediaMessageDefaultSavePath();
        File externalFilesDir = context.getExternalFilesDir(null);
        File file2 = new File(externalFilesDir + mediaMessageDefaultSavePath, dir);
        if (file2.exists() || file2.mkdirs()) {
            return file2.getPath();
        }
        return externalFilesDir != null ? externalFilesDir.getPath() : path;
    }

    public static String getFilesDir(Context pContext, String dir) {
        File externalFilesDir;
        if (!SavePathUtils.isSavePathEmpty()) {
            RLog.e(TAG, "getDir dir:" + dir + ",path:" + SavePathUtils.getSavePath());
            String str = SavePathUtils.getSavePath() + File.separator + dir;
            File file = new File(str);
            if (!file.exists() && !file.mkdirs()) {
                RLog.e(TAG, "getDir dir:" + dir + " ,SavePath mkdirs failed!");
            }
            return str;
        }
        try {
            externalFilesDir = pContext.getExternalFilesDir(dir);
        } catch (ArrayIndexOutOfBoundsException e) {
            RLog.e(TAG, "getDir dir:" + dir, e);
            externalFilesDir = null;
        }
        if (externalFilesDir != null) {
            return externalFilesDir.getAbsolutePath();
        }
        try {
            return pContext.getFilesDir().getAbsoluteFile() + File.separator + dir;
        } catch (Exception e2) {
            RLog.e(TAG, "getDir dir:" + dir, e2);
            return "";
        }
    }

    public static String getAppName(Context context) throws PackageManager.NameNotFoundException {
        try {
            PackageInfo packageInfo = context.getPackageManager().getPackageInfo(context.getPackageName(), 0);
            int i = packageInfo.applicationInfo.labelRes;
            if (i > 0) {
                return context.getResources().getString(i);
            }
            CharSequence charSequence = packageInfo.applicationInfo.nonLocalizedLabel;
            if (TextUtils.isEmpty(charSequence)) {
                return null;
            }
            return charSequence.toString();
        } catch (PackageManager.NameNotFoundException e) {
            RLog.e(TAG, "getAppName", e);
            return null;
        } catch (Exception e2) {
            RLog.e(TAG, "getAppName", e2);
            return null;
        }
    }
}
