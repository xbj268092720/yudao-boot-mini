package com.alipay.alipaysecuritysdk.modules.x;

import com.alipay.alipaysecuritysdk.common.model.DynamicModel;
import java.util.Iterator;
import java.util.List;

/* compiled from: DynamicDetectingController.java */
/* loaded from: classes.dex */
public class w2 implements Runnable {
    public final /* synthetic */ List a;
    public final /* synthetic */ String b;
    public final /* synthetic */ x2 c;

    public w2(x2 x2Var, List list, String str) {
        this.c = x2Var;
        this.a = list;
        this.b = str;
    }

    @Override // java.lang.Runnable
    public void run() {
        Iterator it = this.a.iterator();
        while (it.hasNext()) {
            if (this.c.a((DynamicModel) it.next())) {
                this.c.a(this.b);
            }
        }
    }
}
