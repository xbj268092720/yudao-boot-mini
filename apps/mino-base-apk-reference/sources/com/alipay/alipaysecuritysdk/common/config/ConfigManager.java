package com.alipay.alipaysecuritysdk.common.config;

import android.content.Context;
import com.alipay.alipaysecuritysdk.api.service.LogService;
import com.alipay.alipaysecuritysdk.api.service.model.DeviceConfigRequest;
import com.alipay.alipaysecuritysdk.api.service.model.DeviceConfigResult;
import com.alipay.alipaysecuritysdk.api.service.model.DeviceRpcResponse;
import com.alipay.alipaysecuritysdk.common.guard.bridge.CrashGuardJNIBridge;
import com.alipay.alipaysecuritysdk.modules.x.b0;
import com.alipay.alipaysecuritysdk.modules.x.h;
import com.alipay.alipaysecuritysdk.modules.x.l0;
import com.alipay.alipaysecuritysdk.modules.x.r0;
import com.alipay.alipaysecuritysdk.modules.x.v;
import com.alipay.alipaysecuritysdk.modules.x.w;
import com.alipay.alipaysecuritysdk.modules.x.z;
import com.alipay.blueshield.IDeviceColorModule;
import java.util.ArrayList;
import java.util.List;
import java2jni_do_not_delete_this.java2jni_do_not_delete_this_library_APSE_1J;
import org.json.JSONObject;

/* loaded from: classes.dex */
public class ConfigManager {
    private static String CONFIG_DATA_TIMESTAMP_KEY = "device_config_timestamp";
    private static String CONFIG_DATA_VALUE_KEY = "device_config_value";
    private static ConfigManager INSTANCE;
    private static long currentConfigTimestamp;
    private List<v> listeners = new ArrayList();

    public static class a implements Runnable {
        public final /* synthetic */ Context a;
        public final /* synthetic */ String b;
        public final /* synthetic */ DeviceConfigRequest c;

        /* renamed from: com.alipay.alipaysecuritysdk.common.config.ConfigManager$a$a, reason: collision with other inner class name */
        public class RunnableC0005a implements Runnable {
            public final /* synthetic */ String a;

            public RunnableC0005a(a aVar, String str) {
                this.a = str;
            }

            @Override // java.lang.Runnable
            public void run() {
                long unused = ConfigManager.currentConfigTimestamp = System.currentTimeMillis();
                int iRefreshConfigData = ConfigJNIBridge.refreshConfigData(this.a);
                if (iRefreshConfigData != 0) {
                    z.a.i("SEC_SDK-config", "refreshConfigData error " + iRefreshConfigData);
                } else {
                    if (h.d(w.b().a())) {
                        return;
                    }
                    w.b().getClass();
                    CrashGuardJNIBridge.clearCrashInfo();
                }
            }
        }

        public class b implements Runnable {
            public final /* synthetic */ String a;

            public b(String str) {
                this.a = str;
            }

            @Override // java.lang.Runnable
            public void run() {
                b0.b().g.a(a.this.b, this.a);
            }
        }

        public class c implements Runnable {
            public final /* synthetic */ String a;

            public c(String str) {
                this.a = str;
            }

            @Override // java.lang.Runnable
            public void run() {
                b0.b().f.updateCollecterCode(a.this.a, this.a);
            }
        }

        public class d implements Runnable {
            public final /* synthetic */ String a;

            public d(a aVar, String str) {
                this.a = str;
            }

            @Override // java.lang.Runnable
            public void run() {
                try {
                    l0 l0Var = b0.b().i;
                    new JSONObject(this.a);
                    l0Var.getClass();
                } catch (Exception e) {
                    e.printStackTrace();
                }
            }
        }

        public a(Context context, String str, DeviceConfigRequest deviceConfigRequest) {
            this.a = context;
            this.b = str;
            this.c = deviceConfigRequest;
        }

        @Override // java.lang.Runnable
        public void run() {
            DeviceConfigResult deviceConfigResultRequestConfigData = ConfigManager.requestConfigData(this.a, this.b, this.c);
            if (deviceConfigResultRequestConfigData == null) {
                ConfigManager.notifyConfigUpdated();
            }
            if (deviceConfigResultRequestConfigData == null || deviceConfigResultRequestConfigData.resultData == null) {
                return;
            }
            String str = "requestConfigData ret is: " + deviceConfigResultRequestConfigData.resultData;
            LogService logService = z.a;
            logService.i("SEC_SDK-config", str);
            String str2 = deviceConfigResultRequestConfigData.resultData.get("config");
            if (h.d(str2)) {
                str2 = deviceConfigResultRequestConfigData.resultData.get("configData");
            }
            logService.i("SEC_SDK-config", "config: " + str2);
            if (!h.d(str2)) {
                r0.a().b.execute(new RunnableC0005a(this, str2));
            }
            String str3 = deviceConfigResultRequestConfigData.resultData.get(IDeviceColorModule.UPDATE_LABEL_SCENE_DYNAMIC);
            logService.i("SEC_SDK-config", "dynamic: " + str3);
            if (!h.d(str3)) {
                r0.a().b.execute(new b(str3));
            }
            String str4 = deviceConfigResultRequestConfigData.resultData.get(DeviceRpcResponse.KEY_VM_COLLECT_CONFIG);
            logService.i("SEC_SDK-config", "vmCollectConfig: " + str4);
            if (!h.d(str4)) {
                r0.a().b.execute(new c(str4));
            }
            String str5 = deviceConfigResultRequestConfigData.resultData.get("edgeResourceData");
            logService.i("SEC_SDK-config", "edgeResourceData: " + str5);
            if (h.d(str5)) {
                return;
            }
            r0.a().b.execute(new d(this, str5));
        }
    }

    static {
        java2jni_do_not_delete_this_library_APSE_1J.loadLibrary();
    }

    public static native ConfigManager getInstance();

    public static native void initConfigData(Context context);

    public static native void notifyConfigUpdated();

    public static native void refreshConfigData(String str);

    public static native synchronized void refreshConfigDataFromRpc(Context context, String str, boolean z);

    /* JADX INFO: Access modifiers changed from: private */
    public static native DeviceConfigResult requestConfigData(Context context, String str, DeviceConfigRequest deviceConfigRequest);

    public native void addConfigUpdatedListener(v vVar);
}
