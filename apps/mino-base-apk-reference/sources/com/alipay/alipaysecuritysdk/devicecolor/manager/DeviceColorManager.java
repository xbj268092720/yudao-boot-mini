package com.alipay.alipaysecuritysdk.devicecolor.manager;

import com.alipay.alipaysecuritysdk.common.exception.APSecException;
import com.alipay.alipaysecuritysdk.modules.x.a0;
import com.alipay.alipaysecuritysdk.modules.x.e0;
import com.alipay.alipaysecuritysdk.modules.x.z0;
import com.alipay.blueshield.IDeviceColorModule;
import java.util.HashMap;
import java.util.Map;
import java2jni_do_not_delete_this.java2jni_do_not_delete_this_library_APSE_1J;

/* loaded from: classes.dex */
public class DeviceColorManager implements e0 {
    private static final String COLOR_KEY = "color";
    private static final int SLEEP_SECTION = 50;
    private static IDeviceColorModule deviceColorModule;
    private static volatile DeviceColorManager mInstance;

    public class a implements Runnable {
        public final /* synthetic */ int a;
        public final /* synthetic */ String b;
        public final /* synthetic */ String c;

        public a(DeviceColorManager deviceColorManager, int i, String str, String str2) {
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
                int iB = z0.b(this.c, -1);
                double dCurrentTimeMillis2 = System.currentTimeMillis();
                if (iB != 0) {
                    String strValueOf = String.valueOf(dCurrentTimeMillis2 - dCurrentTimeMillis);
                    String strValueOf2 = String.valueOf(iB);
                    HashMap map = new HashMap();
                    map.put("cost", strValueOf);
                    map.put("error", strValueOf2);
                    String str = "color_label: update " + this.b + " " + strValueOf + " " + iB;
                    a0.a("color_label", "update", this.b, map);
                }
            } catch (Exception unused) {
            }
        }
    }

    static {
        java2jni_do_not_delete_this_library_APSE_1J.loadLibrary();
    }

    private DeviceColorManager() {
    }

    public static native DeviceColorManager getInstance();

    private native boolean isSwitchClose(int i);

    private native void updateColorLabelDegradation(String str, String str2);

    @Override // com.alipay.alipaysecuritysdk.modules.x.e0
    public native String getColorLabel(int i, String str, Map<String, String> map) throws APSecException;

    @Override // com.alipay.alipaysecuritysdk.modules.x.e0
    public native void updateColorLabel(String str, String str2);
}
