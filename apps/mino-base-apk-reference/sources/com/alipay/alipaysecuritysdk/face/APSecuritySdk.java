package com.alipay.alipaysecuritysdk.face;

import android.content.Context;
import android.text.TextUtils;
import com.alipay.alipaysecuritysdk.apdid.manager.ApdidManager;
import com.alipay.alipaysecuritysdk.api.service.ConfigService;
import com.alipay.alipaysecuritysdk.api.service.ServiceManager;
import com.alipay.alipaysecuritysdk.api.service.SyncService;
import com.alipay.alipaysecuritysdk.common.config.ConfigManager;
import com.alipay.alipaysecuritysdk.common.config.Configuration;
import com.alipay.alipaysecuritysdk.common.config.Constant;
import com.alipay.alipaysecuritysdk.common.config.GlobalConfig;
import com.alipay.alipaysecuritysdk.common.config.Locale;
import com.alipay.alipaysecuritysdk.common.guard.bridge.CrashGuardJNIBridge;
import com.alipay.alipaysecuritysdk.common.lib.APSE;
import com.alipay.alipaysecuritysdk.devicecolor.manager.DeviceColorManager;
import com.alipay.alipaysecuritysdk.modules.x.a0;
import com.alipay.alipaysecuritysdk.modules.x.b0;
import com.alipay.alipaysecuritysdk.modules.x.b1;
import com.alipay.alipaysecuritysdk.modules.x.g1;
import com.alipay.alipaysecuritysdk.modules.x.h;
import com.alipay.alipaysecuritysdk.modules.x.r0;
import com.alipay.alipaysecuritysdk.modules.x.u0;
import com.alipay.alipaysecuritysdk.modules.x.w;
import com.alipay.alipaysecuritysdk.modules.x.x;
import com.alipay.alipaysecuritysdk.modules.x.x0;
import com.alipay.alipaysecuritysdk.modules.x.x2;
import com.alipay.alipaysecuritysdk.modules.x.y0;
import com.alipay.alipaysecuritysdk.modules.x.z;
import com.alipay.alipaysecuritysdk.sign.manager.SignManager;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;

/* loaded from: classes.dex */
public class APSecuritySdk {
    private static final int SLEEP_SECTION = 50;
    private static APSecuritySdk mInstance;
    private String rpcServiceClassName = null;
    private String logServiceClassName = null;
    private String configServiceClassName = null;
    private String fileUploadServiceClassName = null;
    private String fgBgServiceClassName = null;
    private String mdapServiceClassName = null;
    private String exNetServiceClassName = null;
    private Configuration configuration = null;
    private String tenantId = null;
    private List<String> hasInitedList = new CopyOnWriteArrayList();

    private APSecuritySdk() {
    }

    public static APSecuritySdk getInstance() {
        if (mInstance == null) {
            synchronized (APSecuritySdk.class) {
                if (mInstance == null) {
                    mInstance = new APSecuritySdk();
                }
            }
        }
        return mInstance;
    }

    private void initOtherTasks() {
        r0 r0VarA = r0.a();
        r0VarA.b.execute(new Runnable() { // from class: com.alipay.alipaysecuritysdk.face.APSecuritySdk.1
            @Override // java.lang.Runnable
            public void run() throws InterruptedException {
                for (int i = 10000; i > 0; i -= 50) {
                    try {
                        Thread.sleep(50L);
                    } catch (Exception e) {
                        z.a.e("SEC_SDK-apdid", e);
                        return;
                    }
                }
                b0.b().h.getColorLabel(0, b0.b().c, null);
            }
        });
    }

    private void initServiveManager(String str) {
        if (this.exNetServiceClassName != null) {
            this.rpcServiceClassName = "com.alipay.alipaysecuritysdk.api.service.impl.ExNetRPCServiceImpl";
            GlobalConfig.setConfiguration(str, Configuration.createConfiguration(str, 0));
        }
        ServiceManager.setServiceClass(str, ServiceManager.TYPE_SERVICE_EXTERNAL_NET, this.exNetServiceClassName);
        this.exNetServiceClassName = null;
        ServiceManager.setServiceClass(str, ServiceManager.TYPE_SERVICE_RPC, this.rpcServiceClassName);
        this.rpcServiceClassName = null;
        ServiceManager.setServiceClass(str, ServiceManager.TYPE_SERVICE_LOG, this.logServiceClassName);
        this.logServiceClassName = null;
        ServiceManager.setServiceClass(str, ServiceManager.TYPE_SERVICE_MDAP, this.mdapServiceClassName);
        this.mdapServiceClassName = null;
        ServiceManager.setServiceClass(str, ServiceManager.TYPE_SERVICE_CONFIG, this.configServiceClassName);
        this.configServiceClassName = null;
        ServiceManager.setServiceClass(str, ServiceManager.TYPE_SERVICE_FILE_UPLOAD, this.fileUploadServiceClassName);
        this.fileUploadServiceClassName = null;
        ServiceManager.setServiceClass(str, ServiceManager.TYPE_SERVICE_FGBG, this.fgBgServiceClassName);
        this.fgBgServiceClassName = null;
    }

    private void initToken(String str) {
        try {
            if ("1".equals(GlobalConfig.getGlobalSwitch("apdid_do_first_swich"))) {
                APDID.initToken(str, null, null);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public static boolean isSupportFaceShield() {
        return true;
    }

    public APSecuritySdk configServiceClassName(String str) {
        this.configServiceClassName = str;
        return this;
    }

    public APSecuritySdk configuration(Configuration configuration) {
        this.configuration = configuration;
        return this;
    }

    public Configuration createDefaultConfig() {
        HashMap map = new HashMap();
        if (!TextUtils.isEmpty(this.tenantId)) {
            map.put(Constant.IN_KEY_TENANT_ID, new String(this.tenantId));
        }
        return Configuration.createConfiguration("https://nearx-hk-sail-api.zoloz.com/mgw2.htm", 0, map, false, "1");
    }

    public APSecuritySdk exNetServiceClassName(String str) {
        this.exNetServiceClassName = str;
        return this;
    }

    public APSecuritySdk fgBgServiceClassName(String str) {
        this.fgBgServiceClassName = str;
        return this;
    }

    public APSecuritySdk fileUploadServiceClassName(String str) {
        this.fileUploadServiceClassName = str;
        return this;
    }

    public boolean hasInited(String str) {
        if (h.d(str)) {
            str = ServiceManager.DEFAULT_APP_NAME;
        }
        return this.hasInitedList.contains(str);
    }

    public synchronized void init(Context context, String str) throws Exception {
        if (this.configuration == null) {
            configuration(createDefaultConfig());
        }
        init(context, str, "tQmCMK0PIgds+7Cr0OFJdWhG");
    }

    public void initSyncService(Context context, String str) {
        SyncService syncService = (SyncService) ServiceManager.getService(str, ServiceManager.TYPE_SERVICE_SYNC);
        if (syncService != null) {
            syncService.addListener(g1.a());
            syncService.registerBiz();
        }
        ConfigService configService = (ConfigService) ServiceManager.getService(ServiceManager.DEFAULT_APP_NAME, ServiceManager.TYPE_SERVICE_CONFIG);
        if (configService != null) {
            configService.addConfigChangeListener("terminal_dynamic_config", g1.a());
        }
    }

    public APSecuritySdk logServiceClassName(String str) {
        this.logServiceClassName = str;
        return this;
    }

    public APSecuritySdk mdapServiceClassName(String str) {
        this.mdapServiceClassName = str;
        return this;
    }

    public void onResume() {
        ArrayList arrayList = new ArrayList();
        Iterator<String> it = this.hasInitedList.iterator();
        while (it.hasNext()) {
            SyncService syncService = (SyncService) ServiceManager.getService(it.next(), ServiceManager.TYPE_SERVICE_SYNC);
            if (syncService != null && !arrayList.contains(syncService)) {
                arrayList.add(syncService);
                syncService.onResume();
            }
        }
    }

    public void onStop() {
        ArrayList arrayList = new ArrayList();
        Iterator<String> it = this.hasInitedList.iterator();
        while (it.hasNext()) {
            SyncService syncService = (SyncService) ServiceManager.getService(it.next(), ServiceManager.TYPE_SERVICE_SYNC);
            if (syncService != null && !arrayList.contains(syncService)) {
                arrayList.add(syncService);
                syncService.onStop();
            }
        }
    }

    public APSecuritySdk rpcServiceClassName(String str) {
        this.rpcServiceClassName = str;
        return this;
    }

    public void setConfiguration(Configuration configuration) {
        setConfiguration(ServiceManager.DEFAULT_APP_NAME, configuration);
    }

    public APSecuritySdk setTenantId(String str) {
        this.tenantId = str;
        return this;
    }

    public void setUserId(String str) {
        b0.b().d = str;
    }

    public APSecuritySdk configuration(String str, Configuration configuration) {
        z.a.i("SEC_SDK-sdk", "appName: " + str + ",set local: " + configuration.locale + ", gateway:" + configuration.gateway + ", env:" + configuration.envMode);
        GlobalConfig.setConfiguration(str, configuration);
        return this;
    }

    public void setConfiguration(String str, Configuration configuration) {
        z.a.i("SEC_SDK-sdk", "appName: " + str + ", set local: " + configuration.locale + ", gateway:" + configuration.gateway + ", env:" + configuration.envMode);
        GlobalConfig.setConfiguration(str, configuration);
    }

    public APSecuritySdk configuration(Locale locale, int i) {
        this.configuration = Configuration.getConfiguration(locale, i);
        return this;
    }

    /* JADX WARN: Removed duplicated region for block: B:30:0x0079 A[Catch: all -> 0x007b, DONT_GENERATE, TryCatch #3 {, blocks: (B:22:0x0057, B:24:0x005b, B:29:0x0076, B:30:0x0079, B:26:0x006a), top: B:75:0x0057, outer: #4, inners: #0 }] */
    /* JADX WARN: Removed duplicated region for block: B:38:0x00b2 A[Catch: Exception -> 0x00d6, all -> 0x013e, TryCatch #2 {Exception -> 0x00d6, blocks: (B:36:0x00a4, B:38:0x00b2, B:39:0x00c2, B:42:0x00c7), top: B:73:0x00a4, outer: #4 }] */
    /* JADX WARN: Removed duplicated region for block: B:39:0x00c2 A[Catch: Exception -> 0x00d6, all -> 0x013e, TryCatch #2 {Exception -> 0x00d6, blocks: (B:36:0x00a4, B:38:0x00b2, B:39:0x00c2, B:42:0x00c7), top: B:73:0x00a4, outer: #4 }] */
    /* JADX WARN: Removed duplicated region for block: B:48:0x00f2  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public synchronized void init(Context context, String str, String str2) throws Exception {
        if (h.d(str)) {
            str = ServiceManager.DEFAULT_APP_NAME;
        }
        ApdidManager.cacheAppName = str;
        if (this.hasInitedList.contains(str)) {
            z.a.i("SEC_SDK-apdid", "has inited : " + str);
            return;
        }
        if (context != null) {
            if (!h.d(str2)) {
                Configuration configuration = this.configuration;
                if (configuration != null) {
                    GlobalConfig.setConfiguration(str, configuration);
                    this.configuration = null;
                }
                initServiveManager(str);
                ServiceManager.checkService(str);
                b0.b().b = context;
                b0.b().c = str2;
                if (APSE.b == null) {
                    synchronized (APSE.class) {
                        if (APSE.b == null) {
                            APSE.b = new APSE();
                            if (!APSE.a.get()) {
                                try {
                                    System.loadLibrary("APSE_8.0.0");
                                    APSE.a.set(true);
                                } catch (Throwable th) {
                                    th.printStackTrace();
                                }
                            }
                        }
                    }
                    APSE apse = APSE.b;
                    w wVarB = w.b();
                    String strD = h.d();
                    wVarB.getClass();
                    CrashGuardJNIBridge.initCrashGuard(context, strD);
                    w.b().getClass();
                    CrashGuardJNIBridge.startCrashGuard("e37f013");
                    b1.a().b();
                    ApdidManager.getInstance();
                    try {
                        if (!"0".equals(GlobalConfig.getGlobalSwitch("repack_switch"))) {
                            a0.a(x.UC_RDS_APK_VERIFY, com.mobile.auth.gatewayauth.Constant.CODE_ERROR_START_AUTH_PAGE_FAIL, "1", "1-1");
                        } else if (!y0.a) {
                            r0.a().b.execute(new x0());
                        }
                    } catch (Exception e) {
                        z.a.e("SEC_SDK-apdid", e);
                    }
                    ConfigManager.refreshConfigDataFromRpc(context, str, !this.hasInitedList.contains(str));
                    initSyncService(context, str);
                    u0.a();
                    if (x2.a == null) {
                        synchronized (x2.class) {
                            if (x2.a == null) {
                                x2.a = new x2();
                                b0.b().j = x2.a;
                            }
                        }
                    }
                    SignManager.getInstance().initColorInfo(0);
                    DeviceColorManager.getInstance();
                    initOtherTasks();
                    this.hasInitedList.add(str);
                    w.b().getClass();
                    CrashGuardJNIBridge.releaseCrashGuard("e37f013");
                    return;
                }
                APSE apse2 = APSE.b;
                w wVarB2 = w.b();
                String strD2 = h.d();
                wVarB2.getClass();
                CrashGuardJNIBridge.initCrashGuard(context, strD2);
                w.b().getClass();
                CrashGuardJNIBridge.startCrashGuard("e37f013");
                b1.a().b();
                ApdidManager.getInstance();
                if (!"0".equals(GlobalConfig.getGlobalSwitch("repack_switch"))) {
                }
                ConfigManager.refreshConfigDataFromRpc(context, str, !this.hasInitedList.contains(str));
                initSyncService(context, str);
                u0.a();
                if (x2.a == null) {
                }
                SignManager.getInstance().initColorInfo(0);
                DeviceColorManager.getInstance();
                initOtherTasks();
                this.hasInitedList.add(str);
                w.b().getClass();
                CrashGuardJNIBridge.releaseCrashGuard("e37f013");
                return;
            }
            throw new IllegalArgumentException("APSecuritySdk initialization error: bizToken is null.");
        }
        throw new IllegalArgumentException("APSecuritySdk initialization error: mContext is null.");
    }

    public void setConfiguration(Locale locale, int i) {
        setConfiguration(ServiceManager.DEFAULT_APP_NAME, locale, i);
    }

    public void setConfiguration(String str, Locale locale, int i) {
        z.a.i("SEC_SDK-apdid", "appName: " + str + ", set local: " + locale + ", env:" + i);
        GlobalConfig.setConfiguration(str, Configuration.getConfiguration(locale, i));
    }

    public APSecuritySdk configuration(String str, Locale locale, int i) {
        z.a.i("SEC_SDK-apdid", "appName: " + str + ", set local: " + locale + ", env:" + i);
        GlobalConfig.setConfiguration(str, Configuration.getConfiguration(locale, i));
        return this;
    }
}
