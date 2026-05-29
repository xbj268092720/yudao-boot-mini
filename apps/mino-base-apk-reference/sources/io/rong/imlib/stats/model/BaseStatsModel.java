package io.rong.imlib.stats.model;

import com.alipay.sdk.m.m.b;
import java.util.Collections;
import java.util.List;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes3.dex */
public class BaseStatsModel extends AbstractBaseStatsModel {
    public int cod;
    public long dur;
    public int fg;

    /* renamed from: net, reason: collision with root package name */
    public String f0net;
    public List<String> cr = Collections.emptyList();
    public String bid = "";

    @Override // io.rong.imlib.stats.model.AbstractBaseStatsModel
    protected JSONObject convertJSON() throws JSONException {
        JSONObject jSONObjectConvertJSON = super.convertJSON();
        try {
            jSONObjectConvertJSON.put("cr", this.cr);
            jSONObjectConvertJSON.put(b.k, this.f0net);
            jSONObjectConvertJSON.put("dur", this.dur);
            jSONObjectConvertJSON.put("cod", this.cod);
            jSONObjectConvertJSON.put("fg", this.fg);
            jSONObjectConvertJSON.put("bid", this.bid);
        } catch (JSONException e) {
            e.printStackTrace();
        }
        return jSONObjectConvertJSON;
    }
}
