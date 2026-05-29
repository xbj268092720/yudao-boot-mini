package com.alipay.alipaysecuritysdk.rds.v2.model;

import android.content.Context;
import com.alipay.blueshield.ITrustedSignatureModule;
import java.util.HashMap;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes.dex */
public class SdkNodeModel extends BaseNodeModel {
    public static final String[] mapKeys = {"dev", "loc", ITrustedSignatureModule.SIGN_PARAM_KEY_SIGN_ENV, "usr"};
    private BaseNodeModel dev;
    private BaseNodeModel env;
    private BaseNodeModel loc;
    private Map<String, Object> map;
    private BaseNodeModel usr;

    public SdkNodeModel(Context context) {
        this();
    }

    public void injectNodes(BaseNodeModel baseNodeModel, BaseNodeModel baseNodeModel2, BaseNodeModel baseNodeModel3, BaseNodeModel baseNodeModel4) {
        this.dev = baseNodeModel;
        this.loc = baseNodeModel2;
        this.env = baseNodeModel3;
        this.usr = baseNodeModel4;
        this.map.put("dev", baseNodeModel);
        this.map.put("loc", this.loc);
        this.map.put(ITrustedSignatureModule.SIGN_PARAM_KEY_SIGN_ENV, this.env);
        this.map.put("usr", this.usr);
    }

    private SdkNodeModel() {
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
            } else if (obj != null && (obj instanceof BaseNodeModel)) {
                jSONObject.put(str, ((BaseNodeModel) obj).buildJsonNode());
            }
        }
        return jSONObject;
    }
}
