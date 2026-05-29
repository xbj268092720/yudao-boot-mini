package com.alipay.alipaysecuritysdk.modules.x;

import com.alipay.alipaysecuritysdk.common.config.GlobalConfig;

/* compiled from: ScpManager.java */
/* loaded from: classes.dex */
public class b1 {
    public static b1 a;
    public boolean b = false;

    public static b1 a() {
        if (a == null) {
            synchronized (b1.class) {
                if (a == null) {
                    a = new b1();
                }
            }
        }
        return a;
    }

    public int b() {
        String globalSwitch = GlobalConfig.getGlobalSwitch("edge_scp_framework_init");
        if (globalSwitch != null && globalSwitch.equals("1")) {
            return 0;
        }
        synchronized (this) {
            if (!this.b) {
                z0.b();
                this.b = true;
            }
        }
        return 0;
    }
}
