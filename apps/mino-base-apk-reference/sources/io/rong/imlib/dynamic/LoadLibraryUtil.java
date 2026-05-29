package io.rong.imlib.dynamic;

import android.os.Build;
import io.rong.common.rlog.RLog;
import java.io.File;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes2.dex */
public class LoadLibraryUtil {
    private static final String TAG = "LoadLibraryUtil-duqian";
    private static File lastSoDir;

    public static synchronized boolean installNativeLibraryPath(ClassLoader classLoader, String folderPath) throws Throwable {
        return installNativeLibraryPath(classLoader, new File(folderPath));
    }

    public static synchronized boolean installNativeLibraryPath(ClassLoader classLoader, File folder) throws Throwable {
        if (classLoader != null && folder != null) {
            if (folder.exists()) {
                V25.install(classLoader, folder);
                lastSoDir = folder;
                return true;
            }
        }
        RLog.e(TAG, "classLoader or folder is illegal " + folder);
        return false;
    }

    private static final class V23 {
        private V23() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static void install(ClassLoader classLoader, File folder) throws Throwable {
            Object obj = ReflectUtil.findField(classLoader, "pathList").get(classLoader);
            List arrayList = (List) ReflectUtil.findField(obj, "nativeLibraryDirectories").get(obj);
            if (arrayList == null) {
                arrayList = new ArrayList(2);
            }
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                if (folder.equals((File) it.next()) || folder.equals(LoadLibraryUtil.lastSoDir)) {
                    it.remove();
                    RLog.d(LoadLibraryUtil.TAG, "dq libDirIt.remove() " + folder.getAbsolutePath());
                    break;
                }
            }
            arrayList.add(0, folder);
            List arrayList2 = (List) ReflectUtil.findField(obj, "systemNativeLibraryDirectories").get(obj);
            if (arrayList2 == null) {
                arrayList2 = new ArrayList(2);
            }
            RLog.d(LoadLibraryUtil.TAG, "dq systemLibDirs,size=" + arrayList2.size());
            Method methodFindMethod = ReflectUtil.findMethod(obj, "makePathElements", List.class, File.class, List.class);
            ArrayList arrayList3 = new ArrayList();
            arrayList.addAll(arrayList2);
            Object[] objArr = (Object[]) methodFindMethod.invoke(obj, arrayList, null, arrayList3);
            Field fieldFindField = ReflectUtil.findField(obj, "nativeLibraryPathElements");
            fieldFindField.setAccessible(true);
            fieldFindField.set(obj, objArr);
        }
    }

    private static final class V25 {
        private V25() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static void install(ClassLoader classLoader, File folder) throws Throwable {
            Object obj = ReflectUtil.findField(classLoader, "pathList").get(classLoader);
            List arrayList = (List) ReflectUtil.findField(obj, "nativeLibraryDirectories").get(obj);
            if (arrayList == null) {
                arrayList = new ArrayList(2);
            }
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                if (folder.equals((File) it.next()) || folder.equals(LoadLibraryUtil.lastSoDir)) {
                    it.remove();
                    RLog.d(LoadLibraryUtil.TAG, "dq libDirIt.remove()" + folder.getAbsolutePath());
                    break;
                }
            }
            arrayList.add(0, folder);
            List arrayList2 = (List) ReflectUtil.findField(obj, "systemNativeLibraryDirectories").get(obj);
            if (arrayList2 == null) {
                arrayList2 = new ArrayList(2);
            }
            RLog.d(LoadLibraryUtil.TAG, "dq systemLibDirs,size=" + arrayList2.size());
            Method methodFindMethod = ReflectUtil.findMethod(obj, "makePathElements", List.class);
            arrayList.addAll(arrayList2);
            Object[] objArr = (Object[]) methodFindMethod.invoke(obj, arrayList);
            Field fieldFindField = ReflectUtil.findField(obj, "nativeLibraryPathElements");
            fieldFindField.setAccessible(true);
            fieldFindField.set(obj, objArr);
        }
    }

    private static final class V14 {
        private V14() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static void install(ClassLoader classLoader, File folder) throws Throwable {
            ReflectUtil.expandFieldArray(ReflectUtil.findField(classLoader, "pathList").get(classLoader), "nativeLibraryDirectories", new File[]{folder});
        }
    }

    private static int getPreviousSdkInt() {
        try {
            return Build.VERSION.PREVIEW_SDK_INT;
        } catch (Throwable unused) {
            return 1;
        }
    }
}
