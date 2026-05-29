package com.alipay.alipaysecuritysdk.face;

import com.alipay.alipaysecuritysdk.apdid.manager.ApdidManager;
import com.alipay.alipaysecuritysdk.api.service.LogService;
import com.alipay.alipaysecuritysdk.common.config.ConfigManager;
import com.alipay.alipaysecuritysdk.common.config.GlobalConfig;
import com.alipay.alipaysecuritysdk.common.exception.APSecException;
import com.alipay.alipaysecuritysdk.common.exception.APSecExceptionEnums;
import com.alipay.alipaysecuritysdk.common.guard.bridge.CrashGuardJNIBridge;
import com.alipay.alipaysecuritysdk.common.model.InitResultListener;
import com.alipay.alipaysecuritysdk.common.model.TokenResult;
import com.alipay.alipaysecuritysdk.modules.x.b0;
import com.alipay.alipaysecuritysdk.modules.x.h;
import com.alipay.alipaysecuritysdk.modules.x.v;
import com.alipay.alipaysecuritysdk.modules.x.w;
import com.alipay.alipaysecuritysdk.modules.x.y;
import com.alipay.alipaysecuritysdk.modules.x.z;
import java.util.Map;

/* loaded from: classes.dex */
public class APDID {
    private static void baseInitToken(final String str, final Map<String, String> map, final boolean z, final InitResultListener initResultListener) throws Exception {
        if (!APSecuritySdk.getInstance().hasInited(str)) {
            throw new APSecException(APSecExceptionEnums.CONTEXT_NULL);
        }
        String globalSwitch = GlobalConfig.getGlobalSwitch("sync_config_switch");
        w.b().getClass();
        boolean zIsCrashedBefore = CrashGuardJNIBridge.isCrashedBefore();
        String str2 = "CrashGuard isCrashedBefore : " + zIsCrashedBefore;
        if (!(zIsCrashedBefore || !h.d(CrashGuardJNIBridge.getCrashInfo())) || !globalSwitch.equals("1")) {
            ApdidManager.getInstance().baseInitToken(str, map, z, initResultListener);
            return;
        }
        String str3 = "crash info : " + w.b().a();
        ConfigManager.getInstance().addConfigUpdatedListener(new v() { // from class: com.alipay.alipaysecuritysdk.face.APDID.1
            @Override // com.alipay.alipaysecuritysdk.modules.x.v
            public void onConigUpdated() {
                try {
                    ApdidManager.getInstance().baseInitToken(str, map, z, initResultListener);
                } catch (Exception e) {
                    e.printStackTrace();
                }
            }
        });
        ConfigManager.refreshConfigDataFromRpc(b0.b().b, str, true);
    }

    public static String getApdidToken(String str) throws Exception {
        LogService logService = z.a;
        logService.i("SEC_SDK-apdid", "getApdidToken IN #1");
        if (!b0.b().c()) {
            throw new APSecException(APSecExceptionEnums.CONTEXT_NULL);
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        String localToken = ApdidManager.getInstance().getLocalToken(str);
        if (!ApdidManager.getInstance().isIniting(str) && (h.d(localToken) || !ApdidManager.getInstance().isInited(str))) {
            logService.i("SEC_SDK-apdid", "token in cache is null, recall init");
            try {
                initToken(str, null, null);
            } catch (Exception e) {
                z.a.e("SEC_SDK-apdid", "recall init error", e);
            }
            if (h.d(localToken)) {
                localToken = ApdidManager.genDegradeToken(b0.b().b, str);
            }
        }
        z.a.i("SEC_SDK-apdid", "apdidToken:  " + localToken);
        y.a("client_token", "string_time", String.valueOf(System.currentTimeMillis() - jCurrentTimeMillis));
        return localToken;
    }

    public static TokenResult getTokenResult(String str) throws Exception {
        LogService logService = z.a;
        logService.i("SEC_SDK-apdid", "getTokenResult IN #1");
        if (!b0.b().c()) {
            throw new APSecException(APSecExceptionEnums.CONTEXT_NULL);
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        TokenResult tokenResult = ApdidManager.getInstance().getTokenResult(str);
        if (!ApdidManager.getInstance().isIniting(str) && (tokenResult == null || !ApdidManager.getInstance().isInited(str))) {
            logService.i("SEC_SDK-apdid", "token in cache is null, recall init");
            try {
                initToken(str, null, null);
            } catch (Exception e) {
                z.a.e("SEC_SDK-apdid", "recall init error", e);
            }
            if (h.d(tokenResult.apdidToken)) {
                tokenResult.apdidToken = ApdidManager.genDegradeToken(b0.b().b, str);
            }
        }
        y.a("client_token", "string_time", String.valueOf(System.currentTimeMillis() - jCurrentTimeMillis));
        return tokenResult;
    }

    public static void initToken(String str, Map<String, String> map, InitResultListener initResultListener) throws Exception {
        z.a.i("SEC_SDK-apdid", "initToken IN #1");
        if (!b0.b().c()) {
            throw new APSecException(APSecExceptionEnums.CONTEXT_NULL);
        }
        baseInitToken(str, map, false, initResultListener);
    }

    public static void updateToken(String str, Map<String, String> map, InitResultListener initResultListener) throws Exception {
        z.a.i("SEC_SDK-apdid", "updateToken IN #1");
        if (!b0.b().c()) {
            throw new APSecException(APSecExceptionEnums.CONTEXT_NULL);
        }
        baseInitToken(str, map, true, initResultListener);
    }

    @Deprecated
    public static void initToken(Map<String, String> map, InitResultListener initResultListener) throws Exception {
        initToken(ApdidManager.cacheAppName, map, initResultListener);
    }

    @Deprecated
    public static void updateToken(Map<String, String> map, InitResultListener initResultListener) throws Exception {
        updateToken(ApdidManager.cacheAppName, map, initResultListener);
    }

    @Deprecated
    public static TokenResult getTokenResult() throws Exception {
        return getTokenResult(ApdidManager.cacheAppName);
    }

    @Deprecated
    public static String getApdidToken() throws Exception {
        return getApdidToken(ApdidManager.cacheAppName);
    }
}
