package com.alipay.alipaysecuritysdk.rds.v2.model;

import android.content.Context;
import com.alipay.alipaysecuritysdk.modules.x.c;
import com.alipay.alipaysecuritysdk.modules.x.d;
import com.alipay.alipaysecuritysdk.modules.x.h;
import faceverify.g0;
import java.util.HashMap;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes.dex */
public class DevNodeModel extends BaseNodeModel {
    public static final String[] mapKeys = {"apdid", "h", "imei", "imsi", "mac", "px", g0.BLOB_ELEM_TYPE_SENSOR, "umid", "utdid", "apdidToken", "w", "tid", "idfa", "gss", "gss2", "usb", "wi"};
    private Map<String, Object> map;
    private BaseNodeModel sensor;

    public DevNodeModel(Context context, String str, String str2, String str3, String str4, String str5) {
        this();
        this.map.put("apdid", str);
        this.map.put("umid", str2);
        this.map.put("utdid", str3);
        this.map.put("tid", str4);
        this.map.put("apdidToken", str5);
        this.map.put("imei", c.f());
        this.map.put("imsi", c.g());
        this.map.put("mac", c.c(context));
        this.map.put("px", c.f(context));
        this.map.put("w", c.g(context));
        this.map.put("h", c.e(context));
        this.map.put("idfa", "");
        this.map.put("gss", d.f());
        this.map.put("gss2", d.g());
        this.map.put("usb", d.o());
        this.map.put("wi", h.d(d.p()) ? "" : d.p());
    }

    public void injectNodes(BaseNodeModel baseNodeModel) {
        this.sensor = baseNodeModel;
        this.map.put(g0.BLOB_ELEM_TYPE_SENSOR, baseNodeModel);
    }

    @Override // com.alipay.alipaysecuritysdk.rds.v2.model.BaseNodeModel
    public JSONObject buildJsonNode() throws JSONException {
        JSONObject jSONObject = new JSONObject();
        for (String str : mapKeys) {
            Object obj = this.map.get(str);
            if (obj != null && (obj instanceof String)) {
                try {
                    jSONObject.put(str, obj);
                } catch (JSONException unused) {
                }
            } else if (obj != null && (obj instanceof BaseNodeModel)) {
                jSONObject.put(str, ((BaseNodeModel) obj).buildJsonNode());
            }
        }
        return jSONObject;
    }

    private DevNodeModel() {
        this.map = new HashMap();
    }
}
