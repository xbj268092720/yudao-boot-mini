package com.mobile.auth.i;

import com.alipay.alipaysecuritysdk.rds.constant.DictionaryKeys;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes2.dex */
public class h extends a {
    protected String x = "";
    protected String y = "";

    @Override // com.mobile.auth.i.g
    protected String a(String str) {
        return this.b + this.c + this.d + this.e + this.f + this.g + this.h + this.i + this.j + this.m + this.n + str + this.o + this.q + this.r + this.s + this.t + this.u + this.v + this.x + this.y + this.w;
    }

    @Override // com.mobile.auth.i.a
    public void a_(String str) {
        this.v = t(str);
    }

    @Override // com.mobile.auth.i.g
    public JSONObject b() throws JSONException {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("ver", this.a);
            jSONObject.put(DictionaryKeys.V2_SDKVER, this.b);
            jSONObject.put("appid", this.c);
            jSONObject.put("imsi", this.d);
            jSONObject.put("operatortype", this.e);
            jSONObject.put("networktype", this.f);
            jSONObject.put("mobilebrand", this.g);
            jSONObject.put("mobilemodel", this.h);
            jSONObject.put("mobilesystem", this.i);
            jSONObject.put("clienttype", this.j);
            jSONObject.put("interfacever", this.k);
            jSONObject.put("expandparams", this.l);
            jSONObject.put("msgid", this.m);
            jSONObject.put("timestamp", this.n);
            jSONObject.put("subimsi", this.o);
            jSONObject.put("sign", this.p);
            jSONObject.put("apppackage", this.q);
            jSONObject.put("appsign", this.r);
            jSONObject.put("ipv4_list", this.s);
            jSONObject.put("ipv6_list", this.t);
            jSONObject.put("sdkType", this.u);
            jSONObject.put("tempPDR", this.v);
            jSONObject.put("scrip", this.x);
            jSONObject.put("userCapaid", this.y);
            jSONObject.put("funcType", this.w);
        } catch (JSONException e) {
            e.printStackTrace();
        }
        return jSONObject;
    }

    public String toString() {
        return this.a + com.alipay.sdk.m.w.a.p + this.b + com.alipay.sdk.m.w.a.p + this.c + com.alipay.sdk.m.w.a.p + this.d + com.alipay.sdk.m.w.a.p + this.e + com.alipay.sdk.m.w.a.p + this.f + com.alipay.sdk.m.w.a.p + this.g + com.alipay.sdk.m.w.a.p + this.h + com.alipay.sdk.m.w.a.p + this.i + com.alipay.sdk.m.w.a.p + this.j + com.alipay.sdk.m.w.a.p + this.k + com.alipay.sdk.m.w.a.p + this.l + com.alipay.sdk.m.w.a.p + this.m + com.alipay.sdk.m.w.a.p + this.n + com.alipay.sdk.m.w.a.p + this.o + com.alipay.sdk.m.w.a.p + this.p + com.alipay.sdk.m.w.a.p + this.q + com.alipay.sdk.m.w.a.p + this.r + "&&" + this.s + com.alipay.sdk.m.w.a.p + this.t + com.alipay.sdk.m.w.a.p + this.u + com.alipay.sdk.m.w.a.p + this.v + com.alipay.sdk.m.w.a.p + this.x + com.alipay.sdk.m.w.a.p + this.y + com.alipay.sdk.m.w.a.p + this.w;
    }

    public void v(String str) {
        this.x = t(str);
    }

    public void w(String str) {
        this.y = t(str);
    }
}
