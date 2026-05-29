package com.alipay.alipaysecuritysdk.rds.v2.model.action;

import com.alipay.alipaysecuritysdk.common.model.DynamicModel;
import com.alipay.alipaysecuritysdk.modules.x.h;
import com.alipay.alipaysecuritysdk.rds.v2.model.BaseNodeModel;
import io.rong.imlib.cloudcontroller.CloudGlobalMacro;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes.dex */
public class ActionControlClickNodeModel extends BaseNodeModel {
    public static final String[] mapKeys = {"type", "pn", "cn", "et", "ad", DynamicModel.KEY_ABBR_DYNAMIC_TRACE, "seq", "num"};
    private Map<String, Object> map = new HashMap();
    private List<Map<String, String>> ad = new ArrayList();

    public ActionControlClickNodeModel(String str, String str2, String str3, int i) {
        this.map.put("type", str3);
        this.map.put("pn", h.d(str) ? "-" : str);
        this.map.put("cn", h.d(str2) ? "-" : str2);
        this.map.put("et", CloudGlobalMacro.CategoryCloudConfigKey);
        this.map.put("ad", this.ad);
        this.map.put(DynamicModel.KEY_ABBR_DYNAMIC_TRACE, String.valueOf(System.currentTimeMillis()));
        this.map.put("seq", String.valueOf(i));
        this.map.put("num", 1);
    }

    public synchronized void addData() {
        HashMap map = new HashMap();
        map.put(DynamicModel.KEY_ABBR_DYNAMIC_TRACE, String.valueOf(System.currentTimeMillis()));
        this.ad.add(map);
    }

    public synchronized void update(int i) {
        this.map.put("num", Integer.valueOf(((Integer) this.map.get("num")).intValue() + i));
        addData();
    }

    @Override // com.alipay.alipaysecuritysdk.rds.v2.model.BaseNodeModel
    public JSONObject buildJsonNode() throws JSONException {
        JSONObject jSONObject = new JSONObject();
        Map<String, Object> map = this.map;
        map.put("num", String.valueOf(map.get("num")));
        for (String str : mapKeys) {
            Object obj = this.map.get(str);
            if (obj != null && (obj instanceof String)) {
                try {
                    jSONObject.put(str, obj);
                } catch (JSONException unused) {
                }
            } else if (obj != null && (obj instanceof BaseNodeModel)) {
                jSONObject.put(str, ((BaseNodeModel) obj).buildJsonNode());
            } else if (obj != null && (obj instanceof List)) {
                List listSubList = (List) obj;
                if (listSubList.size() > 20) {
                    listSubList = listSubList.subList(listSubList.size() - 20, listSubList.size());
                }
                jSONObject.put(str, h.b((List<Map<String, String>>) listSubList));
            }
        }
        return jSONObject;
    }
}
