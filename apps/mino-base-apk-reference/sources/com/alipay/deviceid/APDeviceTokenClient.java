package com.alipay.deviceid;

import android.content.Context;
import com.alipay.alipaysecuritysdk.common.config.Configuration;
import com.alipay.alipaysecuritysdk.common.config.Constant;
import com.alipay.alipaysecuritysdk.common.config.GlobalConfig;
import com.alipay.alipaysecuritysdk.common.config.Locale;
import com.alipay.alipaysecuritysdk.face.APDID;
import com.alipay.alipaysecuritysdk.face.APSecuritySdk;
import com.alipay.alipaysecuritysdk.modules.x.h;
import com.alipay.alipaysecuritysdk.modules.x.r;
import com.alipay.alipaysecuritysdk.modules.x.z;
import java.util.HashMap;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.CopyOnWriteArraySet;
import java.util.concurrent.atomic.AtomicBoolean;

/* loaded from: classes.dex */
public class APDeviceTokenClient {
    private static String DEEPSEC_BIZ_TOKEN = "YtXHDna32p1TjjvJLhTZNVH7";
    public static final int ENVIRONMENT_AAA = 4;
    public static final int ENVIRONMENT_DAILY = 1;
    public static final int ENVIRONMENT_ONLINE = 0;
    public static final int ENVIRONMENT_PRE = 2;
    public static final int ENVIRONMENT_SIT = 3;
    public static final int STATUS_APPKEYCLIENT_EMPTY = 3;
    public static final int STATUS_APPNAME_EMPTY = 2;
    public static final int STATUS_MODULE_NOT_FOUND = 4;
    public static final int STATUS_OK = 0;
    public static final int STATUS_UNKNOWD = 1;
    private static String appKeyClientCache = "";
    private static String appNameCache = "";
    private static APDeviceTokenClient deviceTokenClientInstance = null;
    private static String randomStr = "";
    private Context context;
    private Set<String> initSets = new CopyOnWriteArraySet();
    private AtomicBoolean isRepInitializing = new AtomicBoolean(false);

    public interface InitResultListener {
        void onResult(String str, int i);
    }

    public static class TokenResult {
        public String apdid;
        public String apdidToken;
        public String clientKey;
    }

    private APDeviceTokenClient(Context context) {
        this.context = null;
        if (context == null) {
            throw new IllegalArgumentException("DeviceTokenClient initialization error: context is null.");
        }
        this.context = context;
    }

    public static APDeviceTokenClient getInstance(Context context) {
        if (deviceTokenClientInstance == null) {
            synchronized (APDeviceTokenClient.class) {
                if (deviceTokenClientInstance == null) {
                    deviceTokenClientInstance = new APDeviceTokenClient(context);
                }
            }
        }
        return deviceTokenClientInstance;
    }

    public static void setEnvConfig(int i) {
        if (i == 1) {
            APSecuritySdk.getInstance().setConfiguration(Locale.China, 3);
            return;
        }
        if (i == 2) {
            APSecuritySdk.getInstance().setConfiguration(Locale.China, 1);
            return;
        }
        if (i == 3) {
            APSecuritySdk.getInstance().setConfiguration(Locale.China, 2);
        } else if (i != 4) {
            APSecuritySdk.getInstance().setConfiguration(Locale.China, 0);
        } else {
            APSecuritySdk.getInstance().setConfiguration(Locale.China, 4);
        }
    }

    public static void setGatewayAddress(String str) {
        APSecuritySdk.getInstance().setConfiguration(Configuration.createConfiguration(str, 0));
    }

    public String getExactID(Context context) {
        if (context == null) {
            return null;
        }
        try {
            return r.a(context);
        } catch (Throwable unused) {
            return "";
        }
    }

    public TokenResult getTokenResult() {
        return getTokenResult(appNameCache);
    }

    public void initToken(String str, String str2, InitResultListener initResultListener) {
        initToken(str, str2, null, false, initResultListener);
    }

    public void setConfiguration(String str, Configuration configuration) {
        z.a.i("SEC_SDK-sdk", "set local: " + configuration.locale + ", gateway:" + configuration.gateway + ", env:" + configuration.envMode);
        GlobalConfig.setConfiguration(str, configuration);
    }

    public void updateToken(String str, String str2, Map<String, String> map, InitResultListener initResultListener) {
        initToken(str, str2, map, true, initResultListener);
    }

    public TokenResult getTokenResult(String str) {
        TokenResult tokenResult = new TokenResult();
        tokenResult.apdid = "";
        tokenResult.clientKey = "";
        tokenResult.apdidToken = "";
        try {
            tokenResult.apdidToken = APDID.getTokenResult(str).apdidToken;
        } catch (Exception e) {
            e.printStackTrace();
        }
        String str2 = tokenResult.apdidToken;
        if (str2 != null && !"".equals(str2)) {
            z.a.i("SEC_SDK-apdid", "gettoken " + appNameCache);
            return tokenResult;
        }
        String str3 = appNameCache;
        if (str3 == null || appKeyClientCache == null || "".equals(str3) || "".equals(appKeyClientCache)) {
            tokenResult.apdidToken = "";
            return tokenResult;
        }
        initToken(appNameCache, appKeyClientCache, new InitResultListener() { // from class: com.alipay.deviceid.APDeviceTokenClient.3
            @Override // com.alipay.deviceid.APDeviceTokenClient.InitResultListener
            public void onResult(String str4, int i) {
            }
        });
        return tokenResult;
    }

    public void initToken(String str, String str2, Map<String, String> map, InitResultListener initResultListener) {
        initToken(str, str2, map, false, initResultListener);
    }

    private void initToken(String str, String str2, Map<String, String> map, boolean z, final InitResultListener initResultListener) {
        String str3;
        try {
            if (!this.initSets.contains(str)) {
                this.initSets.add(str);
                if (h.c(str, "zorro")) {
                    str3 = DEEPSEC_BIZ_TOKEN;
                    APSecuritySdk.getInstance().setConfiguration(str, Locale.FinTech, 0);
                } else {
                    APSecuritySdk.getInstance().setConfiguration(str, Locale.China, 0);
                    str3 = "";
                }
                APSecuritySdk.getInstance().init(this.context, str, str3);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        if (h.d(str)) {
            if (initResultListener != null) {
                initResultListener.onResult("", 2);
                return;
            }
            return;
        }
        if (h.d(str2)) {
            if (initResultListener != null) {
                initResultListener.onResult("", 3);
                return;
            }
            return;
        }
        appKeyClientCache = str2;
        appNameCache = str;
        HashMap map2 = new HashMap();
        map2.put(Constant.IN_KEY_APP_KEY, str2);
        map2.put(Constant.IN_KEY_APP_CHANNEL, Constant.APP_CHANNEL_OPEN_API);
        if (map != null && map.size() > 0) {
            String str4 = map.get(Constant.IN_KEY_FACE_MD5);
            String str5 = map.get(Constant.IN_KEY_FACE_TRACEID);
            if (str4 == null) {
                str4 = "";
            }
            map2.put(Constant.IN_KEY_FACE_MD5, str4);
            if (str5 == null) {
                str5 = "";
            }
            map2.put(Constant.IN_KEY_FACE_TRACEID, str5);
        }
        try {
            if (z) {
                APDID.updateToken(str, map2, new com.alipay.alipaysecuritysdk.common.model.InitResultListener() { // from class: com.alipay.deviceid.APDeviceTokenClient.1
                    @Override // com.alipay.alipaysecuritysdk.common.model.InitResultListener
                    public void onResult(Boolean bool, com.alipay.alipaysecuritysdk.common.model.TokenResult tokenResult, String str6) {
                        if (initResultListener == null) {
                            return;
                        }
                        if (bool.booleanValue()) {
                            initResultListener.onResult(tokenResult.apdidToken, 0);
                            return;
                        }
                        z.a.i("SEC_SDK-apdid", "init apdid failed " + str6);
                        initResultListener.onResult("", 1);
                    }
                });
            } else {
                APDID.initToken(str, map2, new com.alipay.alipaysecuritysdk.common.model.InitResultListener() { // from class: com.alipay.deviceid.APDeviceTokenClient.2
                    @Override // com.alipay.alipaysecuritysdk.common.model.InitResultListener
                    public void onResult(Boolean bool, com.alipay.alipaysecuritysdk.common.model.TokenResult tokenResult, String str6) {
                        if (initResultListener == null) {
                            return;
                        }
                        if (bool.booleanValue()) {
                            initResultListener.onResult(tokenResult.apdidToken, 0);
                            return;
                        }
                        z.a.i("SEC_SDK-apdid", "init apdid failed " + str6);
                        initResultListener.onResult("", 1);
                    }
                });
            }
        } catch (Exception unused) {
            if (initResultListener != null) {
                initResultListener.onResult("", 4);
            }
        }
    }
}
