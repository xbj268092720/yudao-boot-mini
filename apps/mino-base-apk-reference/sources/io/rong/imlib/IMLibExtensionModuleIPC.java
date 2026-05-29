package io.rong.imlib;

import android.content.Context;
import java.io.Serializable;
import java.util.Map;

/* loaded from: classes2.dex */
public interface IMLibExtensionModuleIPC extends Serializable {
    void onIPCProcessInit(Context context, NativeObject nativeObject);

    Map onMethodCall(String className, String methodKey, Map param, NativeObject nativeObject);
}
