package io.rong.common.utils;

import android.text.TextUtils;
import io.rong.common.rlog.RLog;
import io.rong.imlib.common.DeviceUtils;
import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.StandardCopyOption;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes2.dex */
public class FileUtils {
    private static final String TAG = "FileUtils";

    public static File[] getDirFiles(String dir) {
        if (TextUtils.isEmpty(dir)) {
            return null;
        }
        File file = new File(dir);
        if (file.isDirectory()) {
            return file.listFiles();
        }
        return null;
    }

    public static List<String> moveFile(String sourceDir, String destDir, boolean existJump) throws IOException {
        String[] list;
        int i;
        File file;
        if (TextUtils.isEmpty(sourceDir) || TextUtils.isEmpty(destDir)) {
            return null;
        }
        File file2 = new File(sourceDir);
        File file3 = new File(destDir);
        if (!file3.exists()) {
            file3.mkdirs();
        } else if (!file3.isDirectory()) {
            throw new IllegalArgumentException("target must is directory!!!");
        }
        String path = file2.getPath();
        String path2 = file3.getPath();
        char c = 0;
        int i2 = 1;
        if (file2.isDirectory()) {
            list = file2.list();
        } else {
            path = file2.getParent();
            list = new String[]{file2.getName()};
        }
        ArrayList arrayList = new ArrayList();
        int length = list.length;
        int i3 = 0;
        while (i3 < length) {
            String str = list[i3];
            File file4 = new File(path + File.separator + str);
            File file5 = new File(path2 + File.separator + str);
            if (file4.isDirectory()) {
                List<String> listMoveFile = moveFile(path + File.separator + str, path2 + File.separator + str, existJump);
                if (!listMoveFile.isEmpty()) {
                    arrayList.addAll(listMoveFile);
                }
            } else {
                if (!file5.exists()) {
                    i = i2;
                    String strMoveFileCompat = moveFileCompat(file4, file5);
                    if (strMoveFileCompat != null && strMoveFileCompat.length() != 0) {
                        arrayList.add(strMoveFileCompat);
                    }
                } else if (!existJump) {
                    int i4 = i2;
                    while (true) {
                        String[] strArrSplit = str.split("\\.");
                        String str2 = strArrSplit[c] + "(" + i4 + ")";
                        i = 1;
                        if (strArrSplit.length > 1) {
                            str2 = str2 + "." + strArrSplit[1];
                        }
                        file = new File(file3, str2);
                        if (!file.exists()) {
                            break;
                        }
                        i4++;
                        c = 0;
                    }
                    String strMoveFileCompat2 = moveFileCompat(file4, file);
                    if (strMoveFileCompat2 != null && strMoveFileCompat2.length() != 0) {
                        arrayList.add(strMoveFileCompat2);
                    }
                }
                i3++;
                i2 = i;
                c = 0;
            }
            i = i2;
            i3++;
            i2 = i;
            c = 0;
        }
        if (file2.isDirectory() && (file2.list() == null || file2.list().length == 0)) {
            RLog.d(TAG, "delete: " + file2.delete());
        }
        return arrayList;
    }

    public static boolean checkFileDir(String path) {
        if (TextUtils.isEmpty(path)) {
            return false;
        }
        File file = new File(path);
        if (file.exists() && file.isDirectory()) {
            return true;
        }
        return !file.exists() && file.mkdir();
    }

    public static String moveFileCompat(File oldFile, File newFile) throws IOException {
        if (oldFile == null || newFile == null) {
            return null;
        }
        if (DeviceUtils.isBuildVersionFromAndroidO()) {
            try {
                Files.move(oldFile.toPath(), newFile.toPath(), StandardCopyOption.ATOMIC_MOVE);
                return newFile.getPath();
            } catch (IOException e) {
                e.printStackTrace();
                return null;
            }
        }
        if (oldFile.renameTo(newFile)) {
            return newFile.getPath();
        }
        return null;
    }

    public static File[] getFilesFromPath(String dir) {
        if (TextUtils.isEmpty(dir)) {
            return null;
        }
        File file = new File(dir);
        if (file.isDirectory()) {
            return file.listFiles();
        }
        return null;
    }
}
