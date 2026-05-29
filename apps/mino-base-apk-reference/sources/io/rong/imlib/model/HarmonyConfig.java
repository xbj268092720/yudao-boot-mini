package io.rong.imlib.model;

import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes3.dex */
public class HarmonyConfig implements Parcelable {
    public static final Parcelable.Creator<HarmonyConfig> CREATOR = new Parcelable.Creator<HarmonyConfig>() { // from class: io.rong.imlib.model.HarmonyConfig.1
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public HarmonyConfig createFromParcel(Parcel in) {
            return new HarmonyConfig(in);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public HarmonyConfig[] newArray(int size) {
            return new HarmonyConfig[size];
        }
    };
    public static final String ChannelKey = "OHOS";
    private String category;
    private String imageUrl;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    protected HarmonyConfig(Parcel in) {
        this.category = in.readString();
        this.imageUrl = in.readString();
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int flag) {
        dest.writeString(this.category);
        dest.writeString(this.imageUrl);
    }

    public String getCategory() {
        return this.category;
    }

    public void setCategory(String category) {
        this.category = category;
    }

    public String getImageUrl() {
        return this.imageUrl;
    }

    public void setImageUrl(String imageUrl) {
        this.imageUrl = imageUrl;
    }

    public HarmonyConfig() {
        this(null, null);
    }

    public HarmonyConfig(String category, String imageUrl) {
        this.category = category;
        this.imageUrl = imageUrl;
    }

    public JSONObject toJson() throws JSONException {
        JSONObject jSONObject = new JSONObject();
        JSONObject jSONObject2 = new JSONObject();
        try {
            if (!TextUtils.isEmpty(getCategory())) {
                jSONObject2.put("category", getCategory());
            }
            if (!TextUtils.isEmpty(getImageUrl())) {
                jSONObject2.put("image", getImageUrl());
            }
            jSONObject.put(ChannelKey, jSONObject2);
        } catch (JSONException e) {
            e.printStackTrace();
        }
        return jSONObject;
    }

    public String toString() {
        return "HarmonyConfig{category='" + this.category + "', image='" + this.imageUrl + "'}";
    }
}
