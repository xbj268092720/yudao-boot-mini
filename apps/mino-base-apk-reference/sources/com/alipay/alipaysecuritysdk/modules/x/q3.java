package com.alipay.alipaysecuritysdk.modules.x;

import java.lang.reflect.Field;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/* compiled from: Wire.java */
/* loaded from: classes.dex */
public final class q3 {
    public final Map<Class<? extends k3>, l3<? extends k3>> a = new LinkedHashMap();
    public final Map<Class<? extends m3>, g3<? extends m3>> b;
    public final Map<Class<? extends k3>, f3<? extends k3>> c;
    public final j3 d;

    public q3(List<Class<?>> list) {
        new LinkedHashMap();
        this.b = new LinkedHashMap();
        this.c = new LinkedHashMap();
        this.d = new j3();
        Iterator<Class<?>> it = list.iterator();
        while (it.hasNext()) {
            for (Field field : it.next().getDeclaredFields()) {
                if (field.getType().equals(i3.class)) {
                    try {
                        this.d.a((i3) field.get(null));
                    } catch (IllegalAccessException e) {
                        throw new AssertionError(e);
                    }
                }
            }
        }
    }

    public synchronized <E extends m3> g3<E> a(Class<E> cls) {
        g3<E> g3Var;
        g3Var = (g3) this.b.get(cls);
        if (g3Var == null) {
            g3Var = new g3<>(cls);
            this.b.put(cls, g3Var);
        }
        return g3Var;
    }

    public synchronized <M extends k3> l3<M> b(Class<M> cls) {
        l3<M> l3Var;
        l3Var = (l3) this.a.get(cls);
        if (l3Var == null) {
            l3Var = new l3<>(this, cls);
            this.a.put(cls, l3Var);
        }
        return l3Var;
    }
}
