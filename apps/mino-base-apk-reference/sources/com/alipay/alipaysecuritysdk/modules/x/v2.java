package com.alipay.alipaysecuritysdk.modules.x;

import android.util.Log;
import java.lang.reflect.Type;
import org.json.JSONObject;

/* compiled from: JsonDeserializer.java */
/* loaded from: classes.dex */
public class v2 extends u2 {
    public v2(Type type, byte[] bArr) {
        super(type, bArr);
    }

    public Object a() throws n2 {
        try {
            String str = new String(this.b);
            Log.v("HttpCaller", "threadid = " + Thread.currentThread().getId() + "; rpc response:  " + str);
            JSONObject jSONObject = new JSONObject(str);
            int i = jSONObject.getInt(com.alipay.sdk.m.y.o.a);
            if (i == 1000) {
                return this.a == String.class ? jSONObject.optString(com.alipay.sdk.m.y.o.c) : h.a(jSONObject.optString(com.alipay.sdk.m.y.o.c), this.a);
            }
            throw new n2(Integer.valueOf(i), jSONObject.optString("tips"));
        } catch (Exception e) {
            throw new n2(10, new StringBuilder("response  =").append(new String(this.b)).append(":").append(e).toString() == null ? "" : e.getMessage());
        }
    }
}
