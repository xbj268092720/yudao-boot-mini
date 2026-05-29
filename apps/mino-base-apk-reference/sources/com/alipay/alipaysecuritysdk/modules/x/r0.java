package com.alipay.alipaysecuritysdk.modules.x;

import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

/* compiled from: ThreadPoolTool.java */
/* loaded from: classes.dex */
public class r0 {
    public static volatile r0 a;
    public ExecutorService b;

    public r0() {
        this.b = null;
        Executors.newSingleThreadExecutor();
        this.b = Executors.newFixedThreadPool(20);
    }

    public static synchronized r0 a() {
        if (a == null) {
            a = new r0();
        }
        return a;
    }
}
