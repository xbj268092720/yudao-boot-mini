package com.alipay.alipaysecuritysdk.modules.x;

import android.content.Context;
import java.lang.reflect.Proxy;

/* compiled from: DefaultRpcClient.java */
/* loaded from: classes.dex */
public class b2 extends m2 {
    public Context a;

    public b2(Context context) {
        this.a = context;
    }

    @Override // com.alipay.alipaysecuritysdk.modules.x.m2
    public <T> T a(Class<T> cls, r2 r2Var) {
        o2 o2Var = new o2(new a2(this, r2Var));
        return (T) Proxy.newProxyInstance(cls.getClassLoader(), new Class[]{cls}, new p2(o2Var.a, cls, o2Var.b));
    }
}
