package io.rong.imlib.stats.model;

import androidx.media3.exoplayer.upstream.CmcdConfiguration;
import com.alipay.alipaysecuritysdk.common.config.Constant;
import com.alipay.sdk.m.m.b;
import io.rong.imlib.NativeClient;
import io.rong.imlib.common.NetUtils;
import java.util.Collections;
import java.util.List;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes3.dex */
public class ConnectStartStatsModel extends AbstractBaseStatsModel {
    private String cid;
    private List<String> cr = Collections.emptyList();

    /* renamed from: net, reason: collision with root package name */
    private String f1net;
    private int reason;
    private int retryCount;
    private int spr;
    private int stage;
    private int timeLimit;

    public ConnectStartStatsModel(final ConnectStatsOption option, final int spr, final String net2, final int stage, int timeLimit) {
        this.cid = option.getUuid() + "_" + option.getRetryCount();
        this.retryCount = option.getRetryCount();
        this.reason = option.getRsn();
        this.spr = spr;
        this.f1net = net2;
        this.stage = stage;
        this.timeLimit = timeLimit;
    }

    @Override // io.rong.imlib.stats.model.AbstractBaseStatsModel
    protected JSONObject convertJSON() throws JSONException {
        JSONObject jSONObjectConvertJSON = super.convertJSON();
        try {
            jSONObjectConvertJSON.put(CmcdConfiguration.KEY_CONTENT_ID, this.cid);
            jSONObjectConvertJSON.put(Constant.IN_KEY_REASON, this.reason);
            jSONObjectConvertJSON.put("cr", this.cr);
            jSONObjectConvertJSON.put(b.k, this.f1net);
            jSONObjectConvertJSON.put("stage", this.stage);
            jSONObjectConvertJSON.put("spr", this.spr);
            jSONObjectConvertJSON.put("timelimit", this.timeLimit);
            jSONObjectConvertJSON.put("vpn", NetUtils.checkVPN(NativeClient.getApplicationContext()));
            jSONObjectConvertJSON.put("sts", System.currentTimeMillis());
        } catch (JSONException e) {
            e.printStackTrace();
        }
        return jSONObjectConvertJSON;
    }
}
