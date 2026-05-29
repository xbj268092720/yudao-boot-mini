package io.rong.imlib.publicservice.base;

import android.content.Context;
import android.os.IBinder;
import io.rong.imlib.IMLibExtensionModuleIPC;
import io.rong.imlib.IOperationCallback;
import io.rong.imlib.IResultCallback;
import io.rong.imlib.NativeObject;
import java.util.Collections;
import java.util.Map;

/* loaded from: classes3.dex */
class PublicServiceExtensionIPCModule implements IMLibExtensionModuleIPC {
    private static final String TAG = "PublicServiceExtensionModuleIPCManager";

    @Override // io.rong.imlib.IMLibExtensionModuleIPC
    public void onIPCProcessInit(Context context, NativeObject nativeObject) {
    }

    private static class SingletonHolder {
        static PublicServiceExtensionIPCModule sInstance = new PublicServiceExtensionIPCModule();

        private SingletonHolder() {
        }
    }

    public static PublicServiceExtensionIPCModule getInstance() {
        return SingletonHolder.sInstance;
    }

    private PublicServiceExtensionIPCModule() {
    }

    @Override // io.rong.imlib.IMLibExtensionModuleIPC
    public Map onMethodCall(String className, String methodKey, Map param, NativeObject nativeObject) {
        if (methodKey.equals(MethodKey.Method_SearchPublicService)) {
            PublicServiceNativeClient.getInstance().searchPublicService((String) param.get("keyWords"), ((Integer) param.get("businessType")).intValue(), ((Integer) param.get("searchType")).intValue(), IResultCallback.Stub.asInterface((IBinder) param.get("callback")), nativeObject);
        } else if (methodKey.equals(MethodKey.Method_SubscribePublicService)) {
            PublicServiceNativeClient.getInstance().subscribePublicService((String) param.get("targetId"), ((Integer) param.get("categoryId")).intValue(), ((Boolean) param.get("subscribe")).booleanValue(), IOperationCallback.Stub.asInterface((IBinder) param.get("callback")), nativeObject);
        } else if (methodKey.equals(MethodKey.Method_GetPublicServiceProfile)) {
            PublicServiceNativeClient.getInstance().getPublicServiceProfile((String) param.get("targetId"), ((Integer) param.get("conversationType")).intValue(), IResultCallback.Stub.asInterface((IBinder) param.get("callback")), nativeObject);
        } else if (methodKey.equals(MethodKey.Method_GetPublicServiceList)) {
            PublicServiceNativeClient.getInstance().getPublicServiceList(IResultCallback.Stub.asInterface((IBinder) param.get("callback")), nativeObject);
        }
        return Collections.emptyMap();
    }
}
