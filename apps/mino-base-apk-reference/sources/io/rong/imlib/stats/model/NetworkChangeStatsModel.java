package io.rong.imlib.stats.model;

import androidx.media3.exoplayer.upstream.CmcdConfiguration;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes3.dex */
public class NetworkChangeStatsModel extends AbstractBaseStatsModel {
    private String cid;
    private String cn;
    private String on;

    public NetworkChangeStatsModel(final ConnectStatsOption option, final String on, final String cn) {
        this.cid = option.getUuid() + "_" + option.getRetryCount();
        this.on = on;
        this.cn = cn;
    }

    @Override // io.rong.imlib.stats.model.AbstractBaseStatsModel
    protected JSONObject convertJSON() throws JSONException {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put(CmcdConfiguration.KEY_CONTENT_ID, this.cid);
            jSONObject.put("cn", this.cn);
            jSONObject.put("on", this.on);
        } catch (JSONException e) {
            e.printStackTrace();
        }
        return jSONObject;
    }
}
