package io.rong.imlib.stats.model;

import androidx.media3.exoplayer.upstream.CmcdConfiguration;
import io.rong.imlib.stats.StatsDataManager;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes3.dex */
public class BaseConnectStatsModel extends BaseStatsModel {
    public String cid;
    public int count;
    public String dip;
    public String hos;
    public Integer idx;
    public String location;
    public int pr;
    public int ptc;
    public Integer rct;
    public int rsn;
    public int spr;
    public int dt = -1;
    public long ddu = 0;
    public String dh = "";
    public final int v = 2;

    public BaseConnectStatsModel(final ConnectStatsOption option, final int count) {
        this.cid = option.getUuid() + "_" + option.getRetryCount();
        this.count = count;
        this.rsn = option.getRsn();
    }

    @Override // io.rong.imlib.stats.model.BaseStatsModel, io.rong.imlib.stats.model.AbstractBaseStatsModel
    protected JSONObject convertJSON() throws JSONException {
        JSONObject jSONObjectConvertJSON = super.convertJSON();
        try {
            jSONObjectConvertJSON.put("ptc", this.ptc);
            jSONObjectConvertJSON.put("pr", this.pr);
            jSONObjectConvertJSON.put("spr", this.spr);
            jSONObjectConvertJSON.put("hos", this.hos);
            jSONObjectConvertJSON.put("dip", this.dip);
            jSONObjectConvertJSON.put("dt", this.dt);
            jSONObjectConvertJSON.put("ddu", this.ddu);
            jSONObjectConvertJSON.put("dh", this.dh);
            jSONObjectConvertJSON.put("idx", this.idx);
            jSONObjectConvertJSON.put("rct", this.rct);
            jSONObjectConvertJSON.put("rsn", this.rsn);
            jSONObjectConvertJSON.put("v", 2);
            jSONObjectConvertJSON.put(CmcdConfiguration.KEY_CONTENT_ID, this.cid);
            jSONObjectConvertJSON.put(StatsDataManager.COUNT, this.count);
            jSONObjectConvertJSON.put("loc", this.location);
        } catch (JSONException e) {
            e.printStackTrace();
        }
        return jSONObjectConvertJSON;
    }
}
