package io.rong.imlib.stats.model;

import androidx.media3.exoplayer.upstream.CmcdConfiguration;
import com.alipay.alipaysecuritysdk.common.model.DynamicModel;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes3.dex */
public class StageChangeStatsModel extends AbstractBaseStatsModel {
    private String cid;
    private boolean isForeground;
    private final String valueOfForeground = "f";
    private final String valueOfBackground = "b";

    public StageChangeStatsModel(ConnectStatsOption option, boolean isForeground) {
        this.cid = option.getUuid() + "_" + option.getRetryCount();
        this.isForeground = isForeground;
    }

    @Override // io.rong.imlib.stats.model.AbstractBaseStatsModel
    protected JSONObject convertJSON() throws JSONException {
        JSONObject jSONObjectConvertJSON = super.convertJSON();
        try {
            jSONObjectConvertJSON.put(CmcdConfiguration.KEY_CONTENT_ID, this.cid);
            boolean z = this.isForeground;
            String str = z ? "f" : "b";
            String str2 = z ? "b" : "f";
            jSONObjectConvertJSON.put("cs", str);
            jSONObjectConvertJSON.put(DynamicModel.KEY_DYNAMIC_OS, str2);
        } catch (JSONException e) {
            e.printStackTrace();
        }
        return jSONObjectConvertJSON;
    }
}
