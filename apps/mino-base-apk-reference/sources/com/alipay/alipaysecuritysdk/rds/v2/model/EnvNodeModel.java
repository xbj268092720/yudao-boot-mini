package com.alipay.alipaysecuritysdk.rds.v2.model;

import android.content.Context;
import android.os.Build;
import com.alipay.alipaysecuritysdk.common.config.Constant;
import com.alipay.alipaysecuritysdk.common.model.DynamicModel;
import com.alipay.alipaysecuritysdk.modules.x.c;
import com.alipay.alipaysecuritysdk.modules.x.d;
import com.alipay.sdk.m.t.e;
import java.util.HashMap;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes.dex */
public class EnvNodeModel extends BaseNodeModel {
    public static final String[] mapKeys = {"asdk", "board", "brand", e.p, "displayid", "em", "manufacturer", "model", "name", "incremental", DynamicModel.KEY_DYNAMIC_OS, "qemu", "osRelease", "kerver", "root", "tags", "processor", "pf", "pn", "pm"};
    private Map<String, Object> map;

    public EnvNodeModel(Context context) {
        this();
        Map<String, Object> map = this.map;
        d.e();
        map.put("asdk", Build.VERSION.SDK);
        this.map.put("board", d.i());
        Map<String, Object> map2 = this.map;
        d.j();
        map2.put("brand", Build.BRAND);
        Map<String, Object> map3 = this.map;
        d.k();
        map3.put(e.p, Build.DEVICE);
        Map<String, Object> map4 = this.map;
        d.a();
        map4.put("displayid", Build.DISPLAY);
        this.map.put("em", d.q() ? "true" : "false");
        Map<String, Object> map5 = this.map;
        d.l();
        map5.put("manufacturer", Build.MANUFACTURER);
        Map<String, Object> map6 = this.map;
        d.m();
        map6.put("model", Build.MODEL);
        Map<String, Object> map7 = this.map;
        d.n();
        map7.put("name", Build.PRODUCT);
        this.map.put("incremental", d.c());
        this.map.put(DynamicModel.KEY_DYNAMIC_OS, Constant.SDK_OS);
        this.map.put("qemu", d.h());
        Map<String, Object> map8 = this.map;
        d.d();
        map8.put("osRelease", Build.VERSION.RELEASE);
        this.map.put("kerver", c.h());
        this.map.put("root", d.r() ? "true" : "false");
        this.map.put("tags", d.b());
        this.map.put("processor", c.e());
        this.map.put("pf", c.d());
        this.map.put("pn", c.c());
        this.map.put("pm", c.b());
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
            }
        }
        return jSONObject;
    }

    private EnvNodeModel() {
        this.map = new HashMap();
    }
}
