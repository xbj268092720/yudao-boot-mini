package com.alipay.alipaysecuritysdk.modules.x;

import android.content.Context;
import androidx.vectordrawable.graphics.drawable.PathInterpolatorCompat;
import com.alipay.alipaysecuritysdk.common.model.DynamicProcessListener;

/* compiled from: DynamicManager.java */
/* loaded from: classes.dex */
public class s0 implements Runnable {
    public final /* synthetic */ String a;
    public final /* synthetic */ String b;
    public final /* synthetic */ DynamicProcessListener c;
    public final /* synthetic */ u0 d;

    public s0(u0 u0Var, String str, String str2, DynamicProcessListener dynamicProcessListener) {
        this.d = u0Var;
        this.a = str;
        this.b = str2;
        this.c = dynamicProcessListener;
    }

    @Override // java.lang.Runnable
    public void run() {
        for (int i = PathInterpolatorCompat.MAX_NUM_POINTS; i > 0; i -= 50) {
            try {
                Thread.sleep(50L);
            } catch (Throwable th) {
                z.a.e("SEC_SDK-apdid", th);
                return;
            }
        }
        u0 u0Var = this.d;
        Context context = b0.b().b;
        String str = this.a;
        String str2 = this.b;
        DynamicProcessListener dynamicProcessListener = this.c;
        u0Var.getClass();
        r0.a().b.execute(new t0(u0Var, str2, dynamicProcessListener, context, str));
    }
}
