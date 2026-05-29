package com.alipay.alipaysecuritysdk.sign.manager;

import com.alipay.alipaysecuritysdk.common.exception.APSecException;
import com.alipay.alipaysecuritysdk.common.guard.bridge.CrashGuardJNIBridge;
import com.alipay.alipaysecuritysdk.modules.x.a0;
import com.alipay.alipaysecuritysdk.modules.x.g0;
import com.alipay.alipaysecuritysdk.modules.x.w;
import com.alipay.alipaysecuritysdk.modules.x.z0;
import com.alipay.blueshield.IDeviceColorModule;
import java.util.HashMap;
import java.util.Map;
import java2jni_do_not_delete_this.java2jni_do_not_delete_this_library_APSE_1J;

/* loaded from: classes.dex */
public class SignManager implements g0 {
    private static final String EDGE_APPID_KEY = "appid";
    private static final String EDGE_MODE_KEY = "mode";
    private static final String EDGE_TRACE_KEY = "edge-traceID";
    public static final String MODE_ENHANCE = "1";
    public static final String MODE_NORMAL = "0";
    private static final int SLEEP_SECTION = 50;
    public static final String UPDATE_CODE_SCENE_CONFIG = "config";
    public static final String UPDATE_CODE_SCENE_PULL = "pull";
    private static IDeviceColorModule deviceColorModule;
    private static volatile SignManager mInstance;
    private boolean isInitRecorded = false;

    public class a implements Runnable {
        public final /* synthetic */ int a;
        public final /* synthetic */ String b;
        public final /* synthetic */ String c;

        public a(SignManager signManager, int i, String str, String str2) {
            this.a = i;
            this.b = str;
            this.c = str2;
        }

        @Override // java.lang.Runnable
        public void run() throws InterruptedException {
            try {
                for (int i = this.a * 1000; i > 0; i -= 50) {
                    Thread.sleep(50L);
                }
                double dCurrentTimeMillis = System.currentTimeMillis();
                w.b().getClass();
                CrashGuardJNIBridge.startCrashGuard("8e81ac");
                int iA = z0.a(this.b, -1);
                w.b().getClass();
                CrashGuardJNIBridge.releaseCrashGuard("8e81ac");
                double dCurrentTimeMillis2 = System.currentTimeMillis();
                if (iA != 0) {
                    String strValueOf = String.valueOf(dCurrentTimeMillis2 - dCurrentTimeMillis);
                    String strValueOf2 = String.valueOf(iA);
                    HashMap map = new HashMap();
                    map.put("cost", strValueOf);
                    map.put("error", strValueOf2);
                    String str = "color_info: update " + this.c + " " + strValueOf + " " + iA;
                    a0.a("color_info", "update", this.c, map);
                }
            } catch (Exception unused) {
            }
        }
    }

    static {
        java2jni_do_not_delete_this_library_APSE_1J.loadLibrary();
    }

    private SignManager() {
    }

    public static native SignManager getInstance();

    private native boolean isSwitchClose(int i);

    @Override // com.alipay.alipaysecuritysdk.modules.x.g0
    public native String getColorInfo(int i, String str, String str2, Map<String, String> map) throws APSecException;

    public native synchronized int initColorInfo(int i);

    public native String preColorInfo(int i, String str) throws APSecException;

    @Override // com.alipay.alipaysecuritysdk.modules.x.g0
    public native void updateColorCode(String str, String str2);
}
