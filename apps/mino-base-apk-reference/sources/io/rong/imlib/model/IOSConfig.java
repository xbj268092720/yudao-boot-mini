package io.rong.imlib.model;

import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes3.dex */
public class IOSConfig implements Parcelable {
    public static final Parcelable.Creator<IOSConfig> CREATOR = new Parcelable.Creator<IOSConfig>() { // from class: io.rong.imlib.model.IOSConfig.1
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public IOSConfig createFromParcel(Parcel source) {
            return new IOSConfig(source);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public IOSConfig[] newArray(int size) {
            return new IOSConfig[size];
        }
    };
    public static final String ChannelKey = "APNS";
    private String apns_collapse_id;
    private String category;
    private String interruptionLevel;
    private String richMediaUri;
    private String thread_id;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public IOSConfig() {
        this(null, null, null, null);
    }

    public IOSConfig(String thread_id, String apns_collapse_id) {
        this(thread_id, apns_collapse_id, null, null);
    }

    public IOSConfig(String thread_id, String apns_collapse_id, String category, String richMediaUri) {
        this.thread_id = thread_id;
        this.apns_collapse_id = apns_collapse_id;
        this.category = category;
        this.richMediaUri = richMediaUri;
        this.interruptionLevel = "active";
    }

    protected IOSConfig(Parcel in) {
        this.thread_id = in.readString();
        this.apns_collapse_id = in.readString();
        this.category = in.readString();
        this.richMediaUri = in.readString();
        this.interruptionLevel = in.readString();
    }

    public JSONObject toJson() throws JSONException {
        JSONObject jSONObject = new JSONObject();
        JSONObject jSONObject2 = new JSONObject();
        try {
            if (!TextUtils.isEmpty(getThread_id())) {
                jSONObject2.put("thread-id", getThread_id());
            }
            if (!TextUtils.isEmpty(getApns_collapse_id())) {
                jSONObject2.put("apns-collapse-id", getApns_collapse_id());
            }
            if (!TextUtils.isEmpty(getCategory())) {
                jSONObject2.put("category", getCategory());
            }
            if (!TextUtils.isEmpty(getRichMediaUri())) {
                jSONObject2.put("richMediaUri", getRichMediaUri());
            }
            if (!TextUtils.isEmpty(getInterruptionLevel())) {
                jSONObject2.put("interruption-level", getInterruptionLevel());
            }
            jSONObject.put(ChannelKey, jSONObject2);
        } catch (JSONException e) {
            e.printStackTrace();
        }
        return jSONObject;
    }

    public String getThread_id() {
        return this.thread_id;
    }

    public void setThread_id(String thread_id) {
        this.thread_id = thread_id;
    }

    public String getApns_collapse_id() {
        return this.apns_collapse_id;
    }

    public void setApns_collapse_id(String apns_collapse_id) {
        this.apns_collapse_id = apns_collapse_id;
    }

    public String getCategory() {
        return this.category;
    }

    public void setCategory(String category) {
        this.category = category;
    }

    public String getRichMediaUri() {
        return this.richMediaUri;
    }

    public void setRichMediaUri(String richMediaUri) {
        this.richMediaUri = richMediaUri;
    }

    public String getInterruptionLevel() {
        return this.interruptionLevel;
    }

    public void setInterruptionLevel(String interruptionLevel) {
        this.interruptionLevel = interruptionLevel;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int flags) {
        dest.writeString(this.thread_id);
        dest.writeString(this.apns_collapse_id);
        dest.writeString(this.category);
        dest.writeString(this.richMediaUri);
        dest.writeString(this.interruptionLevel);
    }

    public String toString() {
        return "IOSConfig{thread_id='" + this.thread_id + "', apns_collapse_id='" + this.apns_collapse_id + "', apns_collapse_id='" + this.category + "', apns_collapse_id='" + this.richMediaUri + "', interruptionLevel='" + this.interruptionLevel + "'}";
    }
}
