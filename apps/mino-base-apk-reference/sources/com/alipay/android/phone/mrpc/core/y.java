package com.alipay.android.phone.mrpc.core;

import java.lang.reflect.Proxy;

/* loaded from: classes.dex */
public class y {
    private g a;
    private aa b = new aa(this);

    public y(g gVar) {
        this.a = gVar;
    }

    public g a() {
        return this.a;
    }

    public <T> T a(Class<T> cls) {
        return (T) Proxy.newProxyInstance(cls.getClassLoader(), new Class[]{cls}, new z(this.a, cls, this.b));
    }
}
