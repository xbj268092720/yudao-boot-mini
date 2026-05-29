package com.ali.security;

import java.util.concurrent.atomic.AtomicBoolean;

/* loaded from: classes.dex */
public class MinosSecurityLoad_714568ed00e79c533b6152d1225bd353 {
    private static AtomicBoolean isLoadLibrary = new AtomicBoolean(false);

    public static void SLoad(String str) {
        if (isLoadLibrary.compareAndSet(false, true)) {
            System.loadLibrary(str);
            isLoadLibrary.set(false);
        }
    }
}
