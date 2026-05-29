package com.alipay.alipaysecuritysdk.modules.x;

import android.content.Context;
import com.alipay.alipaysecuritysdk.rds.v2.model.AlipayNodeModel;
import com.alipay.alipaysecuritysdk.rds.v2.model.DevNodeModel;
import com.alipay.alipaysecuritysdk.rds.v2.model.EnvNodeModel;
import com.alipay.alipaysecuritysdk.rds.v2.model.LocNodeModel;
import com.alipay.alipaysecuritysdk.rds.v2.model.RootNodeModel;
import com.alipay.alipaysecuritysdk.rds.v2.model.SdkNodeModel;
import com.alipay.alipaysecuritysdk.rds.v2.model.SensorNodeModel;
import com.alipay.alipaysecuritysdk.rds.v2.model.TaobaoNodeModel;
import com.alipay.alipaysecuritysdk.rds.v2.model.UaNodeModel;
import com.alipay.alipaysecuritysdk.rds.v2.model.UsrNodeModel;

/* compiled from: RDSModelManager.java */
/* loaded from: classes.dex */
public class w0 {
    public DevNodeModel a;
    public EnvNodeModel b;
    public LocNodeModel c;
    public SdkNodeModel d;
    public SensorNodeModel e;
    public UaNodeModel f;
    public UsrNodeModel g;

    public w0(Context context, String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, String str10, boolean z) {
        new AlipayNodeModel(context);
        this.a = new DevNodeModel(context, str, str2, str3, str4, str5);
        this.b = new EnvNodeModel(context);
        this.c = new LocNodeModel(context);
        new RootNodeModel(context);
        this.d = new SdkNodeModel(context);
        this.e = new SensorNodeModel(context);
        new TaobaoNodeModel(context);
        this.f = new UaNodeModel(context);
        this.g = new UsrNodeModel(context, str6, str7, str8, str9, str10);
        if (z) {
            this.e.start(context);
        }
    }
}
