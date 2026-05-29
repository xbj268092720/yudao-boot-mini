package io.rong.imlib.stats.model;

import androidx.media3.exoplayer.upstream.CmcdConfiguration;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes3.dex */
public class RmtpDisconnectStatsModel extends AbstractBaseStatsModel {
    private String cid;
    private int code;
    private long dur;
    private int ec;

    public RmtpDisconnectStatsModel(ConnectStatsOption option, int code, int ec, long dur) {
        this.cid = option.getUuid() + "_" + option.getRetryCount();
        this.code = code;
        this.ec = ec;
        this.dur = dur;
    }

    @Override // io.rong.imlib.stats.model.AbstractBaseStatsModel
    protected JSONObject convertJSON() throws JSONException {
        JSONObject jSONObjectConvertJSON = super.convertJSON();
        try {
            jSONObjectConvertJSON.put(CmcdConfiguration.KEY_CONTENT_ID, this.cid);
            jSONObjectConvertJSON.put("cod", this.code);
            jSONObjectConvertJSON.put("ec", this.ec);
            jSONObjectConvertJSON.put("dur", this.dur);
        } catch (JSONException e) {
            e.printStackTrace();
        }
        return jSONObjectConvertJSON;
    }
}
