package com.alipay.alipaysecuritysdk.jnitools;

import android.content.Context;
import com.alipay.alipaysecuritysdk.api.service.FileUploadService;
import com.alipay.alipaysecuritysdk.api.service.ServiceManager;
import com.alipay.alipaysecuritysdk.modules.x.a0;
import com.alipay.alipaysecuritysdk.modules.x.x;
import com.alipay.alipaysecuritysdk.modules.x.z;
import java2jni_do_not_delete_this.java2jni_do_not_delete_this_library_APSE_1J;

/* loaded from: classes.dex */
public class mmMisc {
    private static final String MM_STORAGE_KEY = "MM_STORAGE_0";
    private static final int SLEEP_SECTION = 50;

    public static class a implements Runnable {
        public final /* synthetic */ int a;
        public final /* synthetic */ String b;

        public a(int i, String str) {
            this.a = i;
            this.b = str;
        }

        @Override // java.lang.Runnable
        public void run() throws InterruptedException {
            try {
                for (int i = this.a * 1000; i > 0; i -= 50) {
                    Thread.sleep(50L);
                }
                a0.a(x.UC_MM_FILE_UPLOAD, ((FileUploadService) ServiceManager.getService(ServiceManager.DEFAULT_APP_NAME, ServiceManager.TYPE_SERVICE_FILE_UPLOAD)).uploadFiles(this.b));
            } catch (Exception e) {
                z.a.e("SEC_SDK-dynamic", e);
            }
        }
    }

    static {
        java2jni_do_not_delete_this_library_APSE_1J.loadLibrary();
    }

    public static native void burnedPoint(String str);

    private static native byte[] generateRandomSequence(int i);

    private static native String generateUniqueString(int i);

    private static native String getCurrentProcessName(Context context);

    public static native String getFatalSwitch(Context context, int i);

    public static native String getPath(Context context);

    public static native boolean isMainProcess(Context context);

    public static native String mmDoubleCheck(String str, int i);

    public static native String processFeature();

    public static native void recordError(String str, String str2, int i);

    public static native String sendSerializedData(Context context, String str);

    public static native String uploadCustomData(String str, String str2, int i, int i2);

    public static native String uploadCustomFile(String str);
}
