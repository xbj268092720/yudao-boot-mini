package io.rong.imlib.stats.model;

import androidx.media3.exoplayer.upstream.CmcdConfiguration;
import io.rong.imlib.NativeClient;
import io.rong.imlib.common.NetUtils;
import io.rong.imlib.stats.StatsDataManager;
import java.util.Objects;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes3.dex */
public class CmpRtmpStatsModel extends BaseStatsModel {
    private String cid;
    private int count;
    private int ec;
    private int spr;
    private String ssid;
    private final int v = 2;

    public CmpRtmpStatsModel(final ConnectStatsOption option, final int spr, final int ec, final String ssid) {
        this.cid = option.getUuid() + "_" + option.getRetryCount();
        this.spr = spr;
        this.ec = ec;
        this.count = option.getRetryCount();
        this.ssid = ssid;
    }

    @Override // io.rong.imlib.stats.model.BaseStatsModel, io.rong.imlib.stats.model.AbstractBaseStatsModel
    protected JSONObject convertJSON() throws JSONException {
        JSONObject jSONObjectConvertJSON = super.convertJSON();
        try {
            jSONObjectConvertJSON.put(CmcdConfiguration.KEY_CONTENT_ID, this.cid);
            jSONObjectConvertJSON.put("spr", this.spr);
            jSONObjectConvertJSON.put("ec", this.ec);
            Objects.requireNonNull(this);
            jSONObjectConvertJSON.put("v", 2);
            jSONObjectConvertJSON.put("ssid", this.ssid);
            jSONObjectConvertJSON.put(StatsDataManager.COUNT, this.count);
            jSONObjectConvertJSON.put("vpn", NetUtils.checkVPN(NativeClient.getApplicationContext()));
            jSONObjectConvertJSON.put("sts", System.currentTimeMillis());
        } catch (JSONException e) {
            e.printStackTrace();
        }
        return jSONObjectConvertJSON;
    }
}
