package io.rong.imlib.stats.model;

import org.json.JSONObject;

/* loaded from: classes3.dex */
public abstract class AbstractBaseStatsModel {
    protected JSONObject convertJSON() {
        return new JSONObject();
    }

    public String toJsonString() {
        JSONObject jSONObjectConvertJSON = convertJSON();
        return jSONObjectConvertJSON == null ? "{}" : jSONObjectConvertJSON.toString();
    }

    public JSONObject toJson() {
        return convertJSON();
    }
}
