package com.alipay.blueshield;

import android.content.Context;
import com.alipay.alipaysecuritysdk.common.config.GlobalConfig;
import com.alipay.alipaysecuritysdk.modules.x.a0;
import com.alipay.alipaysecuritysdk.modules.x.z;
import com.alipay.edge.face.EdgeException;
import com.alipay.edge.impl.EdgeNativeImplBridge;
import java.util.HashMap;

/* loaded from: classes.dex */
public class StaticStoreModule implements IStaticStoreModule {
    private Context context;
    private int storeSwitch = 0;

    private String doTrustedStaticStore(String str, String str2) throws EdgeException {
        return (String) EdgeNativeImplBridge.scpInvokeEvent(-924719318, str, str2);
    }

    @Override // com.alipay.blueshield.ITrustedModule
    public int finitialize() {
        return 0;
    }

    @Override // com.alipay.blueshield.IStaticStoreModule
    public String getCustomData(String str, String str2) {
        int errorCode;
        String strDoTrustedStaticStore;
        long jCurrentTimeMillis = System.currentTimeMillis();
        try {
            strDoTrustedStaticStore = doTrustedStaticStore(str, str2);
            errorCode = 0;
        } catch (EdgeException e) {
            errorCode = e.getErrorCode();
            z.a.e("SEC_SDK-ttm", "get static store fail:" + e.getErrorCode());
            strDoTrustedStaticStore = null;
        }
        long jCurrentTimeMillis2 = System.currentTimeMillis();
        if (TrustedTerminalUtils.shouldSample(errorCode)) {
            String strValueOf = String.valueOf(0);
            String strValueOf2 = String.valueOf(jCurrentTimeMillis2 - jCurrentTimeMillis);
            String strValueOf3 = String.valueOf(errorCode);
            HashMap map = new HashMap();
            map.put("cost", strValueOf2);
            map.put("error", strValueOf3);
            map.put("switch", String.valueOf(this.storeSwitch));
            a0.c("StaticStoreModule", "getCustomData", strValueOf, map);
        }
        return strDoTrustedStaticStore;
    }

    @Override // com.alipay.blueshield.ITrustedModule
    public int initialize(Context context) {
        this.context = context;
        try {
            this.storeSwitch = Integer.parseInt(GlobalConfig.getGlobalSwitch("edge_security_guard_store_switch"));
        } catch (Throwable unused) {
            this.storeSwitch = 0;
        }
        return 0;
    }
}
