package com.alipay.alipaysecuritysdk.modules.x;

import java.util.LinkedHashMap;
import java.util.Map;

/* compiled from: ExtensionRegistry.java */
/* loaded from: classes.dex */
public final class j3 {
    public final Map<Class<? extends h3>, Map<Integer, i3<?, ?>>> a = new LinkedHashMap();
    public final Map<Class<? extends h3>, Map<String, i3<?, ?>>> b = new LinkedHashMap();

    public <T extends h3<?>, E> void a(i3<T, E> i3Var) {
        i3Var.getClass();
        Map<Integer, i3<?, ?>> linkedHashMap = this.a.get(null);
        Map<String, i3<?, ?>> linkedHashMap2 = this.b.get(null);
        if (linkedHashMap == null) {
            linkedHashMap = new LinkedHashMap<>();
            linkedHashMap2 = new LinkedHashMap<>();
            this.a.put(null, linkedHashMap);
            this.b.put(null, linkedHashMap2);
        }
        linkedHashMap.put(0, i3Var);
        linkedHashMap2.put(null, i3Var);
    }
}
