package com.alipay.blueshield;

import android.content.Context;
import com.alipay.alipaysecuritysdk.common.config.GlobalConfig;
import com.alipay.alipaysecuritysdk.modules.x.r0;
import com.alipay.alipaysecuritysdk.modules.x.z;
import java.util.concurrent.atomic.AtomicBoolean;

/* loaded from: classes.dex */
public class TrustedTerminalUtils {
    private static AtomicBoolean isPreInited = new AtomicBoolean(false);
    private static int sampleRate = GlobalConfig.getGlobalSwitchInt("edge_buleshield_sample_switch", 0);

    public static void preInit(Context context) {
        boolean zPreInitInternal;
        if (isPreInited.getAndSet(true)) {
            return;
        }
        int globalSwitchInt = GlobalConfig.getGlobalSwitchInt("edge_buleshield_preinit_switch", 0);
        String str = "TTM pre init begin: " + globalSwitchInt;
        if (globalSwitchInt != 0) {
            zPreInitInternal = preInitInternal(context, globalSwitchInt);
            String str2 = "TTM pre init end: " + zPreInitInternal;
        } else {
            zPreInitInternal = false;
        }
        if (zPreInitInternal) {
            return;
        }
        isPreInited.set(false);
    }

    private static boolean preInitInternal(final Context context, final int i) {
        try {
            r0.a().b.execute(new Runnable() { // from class: com.alipay.blueshield.TrustedTerminalUtils.1
                @Override // java.lang.Runnable
                public void run() {
                    TrustedTerminalManager trustedTerminalManager = TrustedTerminalManager.getInstance(context, "");
                    if (trustedTerminalManager != null) {
                        if ((i & 1) == 1) {
                            trustedTerminalManager.getModule(ITrustedSignatureModule.class);
                        }
                        if ((i & 2) == 2) {
                            trustedTerminalManager.getModule(IEvelopeCryptoModule.class);
                        }
                        if ((i & 4) == 4) {
                            trustedTerminalManager.getModule(IDynamicCryptoModule.class);
                        }
                    }
                }
            });
            return false;
        } catch (Throwable th) {
            z.a.e("SEC_SDK-ttm", "TTM pre init failed: ", th);
            return false;
        }
    }

    public static boolean shouldSample(int i) {
        int i2;
        if (i != 0) {
            return true;
        }
        try {
            i2 = sampleRate;
        } catch (Exception e) {
            z.a.e("SEC_SDK-ttm", e);
        }
        if (i2 == 0) {
            return false;
        }
        if (i2 == 10000) {
            return true;
        }
        if (((int) (Math.random() * 10000.0d)) < sampleRate) {
            return true;
        }
        return false;
    }
}
