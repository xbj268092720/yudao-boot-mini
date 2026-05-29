package com.alipay.alipaysecuritysdk.modules.x;

import java.util.concurrent.Callable;
import java.util.concurrent.FutureTask;

/* compiled from: HttpManager.java */
/* loaded from: classes.dex */
public class f2 extends FutureTask<l2> {
    public final /* synthetic */ t2 a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f2(g2 g2Var, Callable callable, t2 t2Var) {
        super(callable);
        this.a = t2Var;
    }

    @Override // java.util.concurrent.FutureTask
    public void done() {
        this.a.f.getClass();
        super.done();
    }
}
