package io.rong.message;

import android.os.Parcel;
import android.os.Parcelable;
import com.alipay.sdk.m.c0.d;
import io.rong.common.ParcelUtils;
import io.rong.common.rlog.RLog;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes3.dex */
public class RichContentItem implements Parcelable {
    public static final Parcelable.Creator<RichContentItem> CREATOR = new Parcelable.Creator<RichContentItem>() { // from class: io.rong.message.RichContentItem.1
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public RichContentItem createFromParcel(Parcel source) {
            return new RichContentItem(source);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public RichContentItem[] newArray(int size) {
            return new RichContentItem[size];
        }
    };
    private String digest;
    private String imageUrl;
    private String title;
    private String url;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public RichContentItem(JSONObject jsonObj) {
        if (jsonObj != null) {
            System.out.println("json=" + jsonObj.toString());
            if (jsonObj.has(d.w)) {
                setTitle(jsonObj.optString(d.w));
            }
            if (jsonObj.has("digest")) {
                setDigest(jsonObj.optString("digest"));
            }
            if (jsonObj.has("picurl")) {
                setImageUrl(jsonObj.optString("picurl"));
            }
            if (jsonObj.has("url")) {
                setUrl(jsonObj.optString("url"));
            }
        }
    }

    public RichContentItem(String jsonStr) {
        try {
            JSONObject jSONObject = new JSONObject(jsonStr);
            if (jSONObject.has(d.w)) {
                setTitle(jSONObject.optString(d.w));
            }
            if (jSONObject.has("digest")) {
                setDigest(jSONObject.optString("digest"));
            }
            if (jSONObject.has("picurl")) {
                setImageUrl(jSONObject.optString("picurl"));
            }
            if (jSONObject.has("url")) {
                setUrl(jSONObject.optString("url"));
            }
        } catch (JSONException e) {
            RLog.e("JSONException", e.getMessage());
        }
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int flags) {
        ParcelUtils.writeToParcel(dest, this.title);
        ParcelUtils.writeToParcel(dest, this.digest);
        ParcelUtils.writeToParcel(dest, this.imageUrl);
        ParcelUtils.writeToParcel(dest, this.url);
    }

    public RichContentItem(Parcel in) {
        setTitle(ParcelUtils.readFromParcel(in));
        setDigest(ParcelUtils.readFromParcel(in));
        setImageUrl(ParcelUtils.readFromParcel(in));
        setUrl(ParcelUtils.readFromParcel(in));
    }

    public String getDigest() {
        return this.digest;
    }

    public void setDigest(String digest) {
        this.digest = digest;
    }

    public String getImageUrl() {
        return this.imageUrl;
    }

    public void setImageUrl(String imageUrl) {
        this.imageUrl = imageUrl;
    }

    public String getTitle() {
        return this.title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getUrl() {
        return this.url;
    }

    public void setUrl(String url) {
        this.url = url;
    }
}
