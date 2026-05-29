package com.alipay.blueshield;

import android.content.Context;
import com.alipay.alipaysecuritysdk.api.service.LogService;
import com.alipay.alipaysecuritysdk.modules.x.a0;
import com.alipay.alipaysecuritysdk.modules.x.b0;
import com.alipay.alipaysecuritysdk.modules.x.y2;
import com.alipay.alipaysecuritysdk.modules.x.z;
import com.alipay.alipaysecuritysdk.modules.x.z0;
import com.alipay.edge.face.EdgeException;
import com.alipay.edge.impl.EdgeNativeImplBridge;
import com.alipay.softtee.NativeHelper;
import java.util.HashMap;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArraySet;

/* loaded from: classes.dex */
public class TrustedTerminalManager {
    private static final Object LOCK = new Object();
    private static final Map<Class<?>, Class<?>> clazzMap = new HashMap();
    private static String initedAuthoCode = null;
    private static TrustedTerminalManager mInstance;
    private final Context mContext;
    private final ConcurrentHashMap<Class<?>, ITrustedModule> moduleMap = new ConcurrentHashMap<>();
    private final Set<String> initedAuthCodeSets = new CopyOnWriteArraySet();

    private TrustedTerminalManager(Context context) {
        this.mContext = context;
        Map<Class<?>, Class<?>> map = clazzMap;
        map.put(IEvelopeCryptoModule.class, EvelopeCryptoModule.class);
        map.put(ISafeOtpModule.class, SafeOtpModule.class);
        map.put(IDynamicCryptoModule.class, DynamicCryptoModule.class);
        map.put(ITrustedSignatureModule.class, TrustedSignatureModule.class);
        map.put(IStaticCryptoModule.class, StaticCryptoModule.class);
        map.put(ISafeSignatureModule.class, SafeSignatureModule.class);
        map.put(IStaticStoreModule.class, StaticStoreModule.class);
        map.put(IModelProtectModule.class, ModelProtectModule.class);
        map.put(ITrustedEngineModule.class, TrustedEngineModule.class);
        map.put(IDeviceColorModule.class, DeviceColorModule.class);
    }

    public static String getInitedAuthoCode() {
        return initedAuthoCode;
    }

    public static TrustedTerminalManager getInstance(Context context, String str) {
        if (mInstance == null) {
            synchronized (TrustedTerminalManager.class) {
                if (mInstance == null && initialize(context, str) == 0) {
                    mInstance = new TrustedTerminalManager(context);
                    initedAuthoCode = str;
                }
            }
        }
        String str2 = "TTM getInstance: " + (mInstance != null);
        return mInstance;
    }

    private static int initialize(Context context, String str) {
        int iInit;
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (!b0.b().c()) {
            b0.b().b = context;
        }
        int errorCode = 0;
        try {
            EdgeNativeImplBridge.scpInvokeEvent(533853635, new Object[0]);
        } catch (EdgeException e) {
            errorCode = e.getErrorCode();
        }
        LogService logService = z.a;
        logService.e("SEC_SDK-ttm", "TTM init Command: " + errorCode);
        if (errorCode == 0) {
            errorCode = z0.b();
            logService.e("SEC_SDK-ttm", "TTM init SCP:" + errorCode);
            if (errorCode == 0) {
                errorCode = EdgeNativeImplBridge.initSI(context, str);
                logService.e("SEC_SDK-ttm", "TTM init security image:" + errorCode);
                if (errorCode == 0) {
                    y2 y2VarB = y2.b();
                    y2VarB.getClass();
                    if (context == null) {
                        iInit = 1;
                    } else {
                        y2VarB.e = context;
                        iInit = NativeHelper.init(context);
                    }
                    errorCode = iInit;
                    logService.e("SEC_SDK-ttm", "TTM init Soft tee: " + errorCode);
                }
            }
        }
        long jCurrentTimeMillis2 = System.currentTimeMillis();
        if (errorCode != 0) {
            logService.e("SEC_SDK-ttm", "TTM init fail:", new TrustedException(errorCode));
        }
        if (TrustedTerminalUtils.shouldSample(errorCode)) {
            String strValueOf = String.valueOf(errorCode);
            String strValueOf2 = String.valueOf(jCurrentTimeMillis2 - jCurrentTimeMillis);
            String strValueOf3 = String.valueOf(errorCode);
            HashMap map = new HashMap();
            map.put("cost", strValueOf2);
            map.put("error", strValueOf3);
            a0.c("TrustedTerminalManager", "initialize", strValueOf, map);
        }
        return errorCode;
    }

    public ITrustedModule getModule(Class<?> cls) {
        int iInitialize;
        ITrustedModule iTrustedModule;
        if (cls == null) {
            iTrustedModule = null;
            iInitialize = 101;
        } else {
            ITrustedModule iTrustedModule2 = this.moduleMap.get(cls);
            if (iTrustedModule2 != null) {
                iTrustedModule = iTrustedModule2;
            } else {
                Class<?> cls2 = clazzMap.get(cls);
                if (cls2 == null) {
                    iInitialize = 102;
                    iTrustedModule = iTrustedModule2;
                } else {
                    synchronized (LOCK) {
                        ITrustedModule iTrustedModule3 = this.moduleMap.get(cls);
                        if (iTrustedModule3 != null) {
                            iInitialize = 0;
                        } else {
                            try {
                                String str = "TTM init new instance:" + cls.toString();
                                LogService logService = z.a;
                                logService.e("SEC_SDK-ttm", str);
                                ITrustedModule iTrustedModule4 = (ITrustedModule) cls2.newInstance();
                                logService.e("SEC_SDK-ttm", "TTM init instance:" + cls.toString());
                                iInitialize = iTrustedModule4.initialize(this.mContext);
                                if (iInitialize != 0) {
                                    iTrustedModule = iTrustedModule4;
                                } else {
                                    this.moduleMap.put(cls, iTrustedModule4);
                                    logService.e("SEC_SDK-ttm", "TTM init build instance success:" + cls.toString());
                                    iTrustedModule = iTrustedModule4;
                                }
                            } catch (IllegalAccessException unused) {
                                iInitialize = 104;
                            } catch (InstantiationException unused2) {
                                iInitialize = 103;
                            }
                        }
                        iTrustedModule = iTrustedModule3;
                    }
                }
            }
            iInitialize = 0;
        }
        if (iInitialize != 0) {
            z.a.e("SEC_SDK-ttm", "Get module fail:" + iInitialize);
        } else {
            String str2 = "Get module success: " + cls.getName();
        }
        return iTrustedModule;
    }

    public String getVersion() {
        return "";
    }
}
