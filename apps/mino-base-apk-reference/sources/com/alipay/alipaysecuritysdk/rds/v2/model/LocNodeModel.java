package com.alipay.alipaysecuritysdk.rds.v2.model;

import android.content.Context;
import androidx.media3.exoplayer.upstream.CmcdConfiguration;
import com.alipay.alipaysecuritysdk.common.model.DynamicModel;
import com.alipay.alipaysecuritysdk.modules.x.c;
import com.alipay.alipaysecuritysdk.modules.x.d;
import com.alipay.alipaysecuritysdk.modules.x.h;
import com.alipay.alipaysecuritysdk.modules.x.v0;
import java.util.HashMap;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes.dex */
public class LocNodeModel extends BaseNodeModel {
    public static final String[] mapKeys = {"active", "bssid", CmcdConfiguration.KEY_CONTENT_ID, "omac", "la", "lac", "lo", "mcc", "mnc", "acc", "ssid", "strength", "carrier", "nettype", DynamicModel.KEY_ABBR_DYNAMIC_TRACE};
    private Map<String, Object> map;

    public LocNodeModel(Context context) {
        this();
        v0 v0VarA = v0.a(context);
        this.map.put("active", h.d(v0VarA.b()) ? "false" : "true");
        String strA = v0VarA.a();
        String strC = v0VarA.c();
        String strD = v0VarA.d();
        String strD2 = c.d(context);
        String strA2 = d.a(context);
        this.map.put("bssid", h.d(strA) ? "" : strA);
        this.map.put(CmcdConfiguration.KEY_CONTENT_ID, h.d(null) ? "" : null);
        this.map.put("omac", new JSONArray());
        this.map.put("la", h.d(null) ? "" : null);
        this.map.put("lac", h.d(null) ? "" : null);
        this.map.put("lo", h.d(null) ? "" : null);
        this.map.put("mcc", h.d(null) ? "" : null);
        this.map.put("mnc", h.d(null) ? "" : null);
        this.map.put("acc", "");
        this.map.put("ssid", h.d(strC) ? "" : strC);
        this.map.put("strength", h.d(strD) ? "" : strD);
        this.map.put("carrier", h.d(strD2) ? "" : strD2);
        this.map.put("nettype", h.d(strA2) ? "" : strA2);
        this.map.put(DynamicModel.KEY_ABBR_DYNAMIC_TRACE, Long.valueOf(System.currentTimeMillis()));
    }

    @Override // com.alipay.alipaysecuritysdk.rds.v2.model.BaseNodeModel
    public JSONObject buildJsonNode() throws JSONException {
        JSONObject jSONObject = new JSONObject();
        for (String str : mapKeys) {
            Object obj = this.map.get(str);
            if (obj != null && ((obj instanceof String) || (obj instanceof JSONArray))) {
                try {
                    jSONObject.put(str, obj);
                } catch (JSONException unused) {
                }
            }
        }
        return jSONObject;
    }

    private LocNodeModel() {
        this.map = new HashMap();
    }
}
