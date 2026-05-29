package com.alipay.alipaysecuritysdk.rds.v2.model;

import android.content.Context;
import com.alipay.alipaysecuritysdk.modules.x.h;
import com.alipay.alipaysecuritysdk.rds.constant.Constant;
import com.alipay.alipaysecuritysdk.rds.constant.DictionaryKeys;
import faceverify.a0;
import java.util.HashMap;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes.dex */
public class UsrNodeModel extends BaseNodeModel {
    public static final String[] mapKeys = {DictionaryKeys.V2_APPVER, "ua", DictionaryKeys.V2_USER, DictionaryKeys.V2_APPNAME, DictionaryKeys.V2_SDKVER, DictionaryKeys.V2_SDKNAME, a0.KEY_PUBLIC_KEY, "appkey"};
    private Map<String, Object> map;
    private BaseNodeModel ua;

    public UsrNodeModel(Context context, String str, String str2, String str3, String str4, String str5) {
        this();
        byte[] bArrB = h.b(context, str5);
        this.map.put(DictionaryKeys.V2_APPVER, str);
        this.map.put(DictionaryKeys.V2_USER, str2);
        this.map.put(DictionaryKeys.V2_APPNAME, str3);
        this.map.put(DictionaryKeys.V2_SDKVER, Constant.SDK_VER);
        this.map.put(DictionaryKeys.V2_SDKNAME, Constant.SDK_NAME);
        this.map.put(a0.KEY_PUBLIC_KEY, h.a(bArrB));
        this.map.put("appkey", h.d(str4) ? "" : str4);
    }

    public void injectNodes(BaseNodeModel baseNodeModel) {
        this.ua = baseNodeModel;
        this.map.put("ua", baseNodeModel);
    }

    public void updateUser(String str) {
        this.map.put(DictionaryKeys.V2_USER, str);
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

    private UsrNodeModel() {
        this.map = new HashMap();
    }
}
