package io.rong.imlib.stats.model;

import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes3.dex */
public class NaviStatsModel extends BaseConnectStatsModel {
    private int cache;

    public NaviStatsModel(final ConnectStatsOption option, final int count) {
        super(option, count);
    }

    @Override // io.rong.imlib.stats.model.BaseConnectStatsModel, io.rong.imlib.stats.model.BaseStatsModel, io.rong.imlib.stats.model.AbstractBaseStatsModel
    protected JSONObject convertJSON() throws JSONException {
        JSONObject jSONObjectConvertJSON = super.convertJSON();
        try {
            jSONObjectConvertJSON.put("cache", this.cache);
        } catch (JSONException e) {
            e.printStackTrace();
        }
        return jSONObjectConvertJSON;
    }

    public void update(final ConnectStatsOption option, final int count, final int cache) {
        this.cid = option.getUuid() + "_" + option.getRetryCount();
        this.count = count;
        this.cache = cache;
    }
}
