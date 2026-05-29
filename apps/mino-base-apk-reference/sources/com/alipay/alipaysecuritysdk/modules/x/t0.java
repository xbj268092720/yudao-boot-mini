package com.alipay.alipaysecuritysdk.modules.x;

import android.content.Context;
import androidx.vectordrawable.graphics.drawable.PathInterpolatorCompat;
import com.alibaba.fastjson.JSON;
import com.alipay.alipaysecuritysdk.common.config.Constant;
import com.alipay.alipaysecuritysdk.common.model.DynamicModel;
import com.alipay.alipaysecuritysdk.common.model.DynamicProcessListener;

/* compiled from: DynamicManager.java */
/* loaded from: classes.dex */
public class t0 implements Runnable {
    public final /* synthetic */ String a;
    public final /* synthetic */ DynamicProcessListener b;
    public final /* synthetic */ Context c;
    public final /* synthetic */ String d;
    public final /* synthetic */ u0 e;

    public t0(u0 u0Var, String str, DynamicProcessListener dynamicProcessListener, Context context, String str2) {
        this.e = u0Var;
        this.a = str;
        this.b = dynamicProcessListener;
        this.c = context;
        this.d = str2;
    }

    @Override // java.lang.Runnable
    public void run() throws InterruptedException {
        String strA;
        String strA2;
        for (int i = PathInterpolatorCompat.MAX_NUM_POINTS; i > 0; i -= 50) {
            try {
                Thread.sleep(50L);
            } catch (Exception e) {
                z.a.e("SEC_SDK-dynamic", e);
                DynamicProcessListener dynamicProcessListener = this.b;
                if (dynamicProcessListener != null) {
                    dynamicProcessListener.onResult(Boolean.FALSE, "exception happened");
                    return;
                }
                return;
            }
        }
        String str = "dynamicJson: " + this.a;
        if (h.d(this.a)) {
            DynamicProcessListener dynamicProcessListener2 = this.b;
            if (dynamicProcessListener2 != null) {
                dynamicProcessListener2.onResult(Boolean.FALSE, "config is null process end");
                return;
            }
            return;
        }
        DynamicModel dynamicModel = (DynamicModel) JSON.parseObject(this.a, DynamicModel.class);
        if (!Constant.SDK_OS.equals(dynamicModel.getOs().toLowerCase())) {
            DynamicProcessListener dynamicProcessListener3 = this.b;
            if (dynamicProcessListener3 != null) {
                dynamicProcessListener3.onResult(Boolean.FALSE, "os is not current system");
                return;
            }
            return;
        }
        String str2 = "dynamicModel: " + JSON.toJSONString(dynamicModel);
        boolean z = true;
        if (this.e.b(1 << dynamicModel.getCmd())) {
            strA = null;
        } else {
            strA = this.e.a(dynamicModel);
            if (strA != null && (strA2 = this.e.a(this.c, this.d, dynamicModel, strA)) != null) {
                String str3 = "resultJson: " + strA2;
                u0 u0Var = this.e;
                Context context = this.c;
                String str4 = this.d;
                u0Var.getClass();
                r0.a().b.execute(new t0(u0Var, strA2, null, context, str4));
            }
        }
        DynamicProcessListener dynamicProcessListener4 = this.b;
        if (dynamicProcessListener4 != null) {
            if (strA == null || strA.isEmpty()) {
                z = false;
            }
            dynamicProcessListener4.onResult(Boolean.valueOf(z), strA);
        }
    }
}
