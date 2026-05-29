package io.rong.imlib.stats.model;

import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes3.dex */
public class CmpStatsModel extends BaseConnectStatsModel {
    public int weight;

    public CmpStatsModel(final ConnectStatsOption option, final int count) {
        super(option, count);
    }

    @Override // io.rong.imlib.stats.model.BaseConnectStatsModel, io.rong.imlib.stats.model.BaseStatsModel, io.rong.imlib.stats.model.AbstractBaseStatsModel
    protected JSONObject convertJSON() throws JSONException {
        JSONObject jSONObjectConvertJSON = super.convertJSON();
        try {
            jSONObjectConvertJSON.put("weight", this.weight);
        } catch (JSONException e) {
            e.printStackTrace();
        }
        return jSONObjectConvertJSON;
    }
}
