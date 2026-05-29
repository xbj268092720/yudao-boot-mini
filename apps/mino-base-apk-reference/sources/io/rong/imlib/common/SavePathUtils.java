package io.rong.imlib.common;

import android.text.TextUtils;
import io.rong.common.rlog.RLog;
import java.io.File;

/* loaded from: classes2.dex */
public class SavePathUtils {
    private static final String TAG = "SavePathUtils";
    private static String savePath = "";

    public static String getSavePath() {
        return savePath;
    }

    public static String getSavePath(String defaultPath) {
        return isSavePathEmpty() ? defaultPath : savePath;
    }

    public static File getSavePath(File defaultFile) {
        return isSavePathEmpty() ? defaultFile : new File(savePath);
    }

    public static void setSavePath(String path) {
        if (isDir(path)) {
            savePath = path;
        }
    }

    public static boolean isSavePathEmpty() {
        return TextUtils.isEmpty(savePath);
    }

    public static boolean isDir(String path) {
        File file = new File(path);
        if (!file.exists()) {
            RLog.e(TAG, "SavePath not exists..");
            return false;
        }
        if (file.isDirectory()) {
            return true;
        }
        RLog.e(TAG, "SavePath not Directory..");
        return false;
    }
}
