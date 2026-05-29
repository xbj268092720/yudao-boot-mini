package io.rong.imlib.stats.model;

import com.alipay.sdk.m.u0.b;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes3.dex */
public class ConnectFailedStats extends AbstractBaseStatsModel {
    private final int code;
    private final String param;
    private final String value;

    public ConnectFailedStats(int code, String param, String value) {
        this.code = code;
        this.param = param;
        this.value = value;
    }

    @Override // io.rong.imlib.stats.model.AbstractBaseStatsModel
    protected JSONObject convertJSON() throws JSONException {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("code", this.code);
            jSONObject.put("param", this.param);
            jSONObject.put(b.d, this.value);
        } catch (JSONException e) {
            e.printStackTrace();
        }
        return jSONObject;
    }
}
