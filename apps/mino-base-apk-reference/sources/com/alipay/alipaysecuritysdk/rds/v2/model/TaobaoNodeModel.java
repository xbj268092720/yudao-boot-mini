package com.alipay.alipaysecuritysdk.rds.v2.model;

import android.content.Context;
import com.alipay.alipaysecuritysdk.common.model.DynamicModel;
import java.util.HashMap;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes.dex */
public class TaobaoNodeModel extends BaseNodeModel {
    public static final String[] mapKeys = {"appKey", DynamicModel.KEY_ABBR_DYNAMIC_TRACE, "wua"};
    private Map<String, Object> map;

    public TaobaoNodeModel(Context context) {
        this();
    }

    private TaobaoNodeModel() {
        this.map = new HashMap();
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
}
