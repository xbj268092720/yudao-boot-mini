package com.alipay.alipaysecuritysdk.apdid.manager;

import android.content.Context;
import com.alipay.alipaysecuritysdk.api.service.LogService;
import com.alipay.alipaysecuritysdk.api.service.model.DeviceRpcRequest;
import com.alipay.alipaysecuritysdk.api.service.model.DeviceRpcResponse;
import com.alipay.alipaysecuritysdk.common.exception.APSecException;
import com.alipay.alipaysecuritysdk.common.guard.bridge.CrashGuardJNIBridge;
import com.alipay.alipaysecuritysdk.common.model.InitResultListener;
import com.alipay.alipaysecuritysdk.common.model.TokenResult;
import com.alipay.alipaysecuritysdk.modules.x.b0;
import com.alipay.alipaysecuritysdk.modules.x.d0;
import com.alipay.alipaysecuritysdk.modules.x.w;
import com.alipay.alipaysecuritysdk.modules.x.y;
import com.alipay.alipaysecuritysdk.modules.x.z;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java2jni_do_not_delete_this.java2jni_do_not_delete_this_library_APSE_1J;

/* loaded from: classes.dex */
public class ApdidManager implements d0 {
    private static final String TAG = "ApdidManager";
    public static volatile String cacheAppName;
    private static ApdidManager mInstance;
    private Map<String, Boolean> mInited = new ConcurrentHashMap();
    private Map<String, Boolean> mIniting = new ConcurrentHashMap();
    private Context mContext = b0.b().a();

    public class a implements Runnable {
        public final /* synthetic */ String a;
        public final /* synthetic */ Map b;
        public final /* synthetic */ boolean c;
        public final /* synthetic */ boolean d;
        public final /* synthetic */ InitResultListener e;
        public final /* synthetic */ long f;

        public a(String str, Map map, boolean z, boolean z2, InitResultListener initResultListener, long j) {
            this.a = str;
            this.b = map;
            this.c = z;
            this.d = z2;
            this.e = initResultListener;
            this.f = j;
        }

        @Override // java.lang.Runnable
        public void run() {
            TokenResult tokenResult;
            w.b().getClass();
            CrashGuardJNIBridge.startCrashGuard("0780aa");
            int iInit = ApdidManager.getInstance().init(this.a, this.b, this.c);
            try {
                tokenResult = ApdidManager.this.getTokenResult(this.a, this.d);
            } catch (APSecException e) {
                e.printStackTrace();
                String str = "" + e.getErrorCode();
                tokenResult = null;
            }
            w.b().getClass();
            CrashGuardJNIBridge.releaseCrashGuard("0780aa");
            String str2 = "callback finished, apdid token :" + tokenResult.apdidToken;
            LogService logService = z.a;
            logService.i("SEC_SDK-apdid", str2);
            InitResultListener initResultListener = this.e;
            if (initResultListener != null) {
                initResultListener.onResult(true, tokenResult, String.valueOf(iInit));
            }
            logService.i("SEC_SDK-apdid", "callback finished, return code:" + iInit);
            y.a("client_init", "callback_time", String.valueOf(System.currentTimeMillis() - this.f));
        }
    }

    static {
        java2jni_do_not_delete_this_library_APSE_1J.loadLibrary();
    }

    private ApdidManager() {
    }

    private native void baseInitToken(String str, Map<String, String> map, boolean z, InitResultListener initResultListener, boolean z2) throws Exception;

    private static native DeviceRpcRequest createStaticRequest(Context context, String str, Map<String, String> map);

    private native void doFirst(String str, Map<String, String> map, boolean z);

    private native int doResponse(String str, Map<String, String> map, DeviceRpcResponse deviceRpcResponse);

    public static native String genDegradeToken(Context context, String str);

    public static native ApdidManager getInstance();

    public static native String getLocalApdid(Context context, String str);

    private native void handleDvmCollectConfig(DeviceRpcResponse deviceRpcResponse);

    private native void saveToStorage(String str, DeviceRpcResponse deviceRpcResponse, Map<String, String> map);

    private native String updateTid(String str, Map<String, String> map);

    private native String updateUtdid(String str, Map<String, String> map);

    public native void baseInitToken(String str, Map<String, String> map, boolean z, InitResultListener initResultListener) throws Exception;

    @Override // com.alipay.alipaysecuritysdk.modules.x.d0
    public native String getLocalToken(String str);

    @Override // com.alipay.alipaysecuritysdk.modules.x.d0
    public native Map<String, String> getSimpleDeviceInfo(Context context);

    public native TokenResult getTokenResult(String str) throws APSecException;

    public native synchronized TokenResult getTokenResult(String str, boolean z) throws APSecException;

    @Override // com.alipay.alipaysecuritysdk.modules.x.d0
    public native TokenResult getTokenResultFromCache(String str) throws APSecException;

    public native int init(String str, Map<String, String> map, boolean z);

    public native boolean isInited(String str);

    public native boolean isIniting(String str);

    public native void setInited(String str, boolean z);

    public native void setIniting(String str, boolean z);

    @Override // com.alipay.alipaysecuritysdk.modules.x.d0
    public native void updateCollecterCode(Context context, String str);
}
