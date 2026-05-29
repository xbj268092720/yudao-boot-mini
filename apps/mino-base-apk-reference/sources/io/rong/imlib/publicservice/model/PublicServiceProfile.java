package io.rong.imlib.publicservice.model;

import android.net.Uri;
import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import io.rong.common.ParcelUtils;
import io.rong.common.rlog.RLog;
import io.rong.imlib.model.Conversation;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes3.dex */
public class PublicServiceProfile implements Parcelable {
    public static final Parcelable.Creator<PublicServiceProfile> CREATOR = new Parcelable.Creator<PublicServiceProfile>() { // from class: io.rong.imlib.publicservice.model.PublicServiceProfile.1
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public PublicServiceProfile createFromParcel(Parcel source) {
            return new PublicServiceProfile(source);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public PublicServiceProfile[] newArray(int size) {
            return new PublicServiceProfile[size];
        }
    };
    private String introduction;
    private boolean isFollowed;
    private boolean isGlobal;
    private PublicServiceMenu menu;
    private String name;
    private Uri portraitUri;
    private String publicServiceId;
    private Conversation.ConversationType publicServiceType;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        ParcelUtils.writeToParcel(parcel, this.name);
        ParcelUtils.writeToParcel(parcel, this.portraitUri);
        ParcelUtils.writeToParcel(parcel, this.publicServiceId);
        Conversation.ConversationType conversationType = this.publicServiceType;
        if (conversationType != null) {
            ParcelUtils.writeToParcel(parcel, Integer.valueOf(conversationType.getValue()));
        } else {
            ParcelUtils.writeToParcel(parcel, (Integer) 0);
        }
        ParcelUtils.writeToParcel(parcel, this.introduction);
        ParcelUtils.writeToParcel(parcel, Integer.valueOf(this.isFollowed ? 1 : 0));
        ParcelUtils.writeToParcel(parcel, Integer.valueOf(this.isGlobal ? 1 : 0));
        ParcelUtils.writeToParcel(parcel, this.menu);
    }

    public PublicServiceProfile() {
    }

    public void setExtra(String extra) {
        try {
            if (TextUtils.isEmpty(extra)) {
                return;
            }
            JSONObject jSONObject = new JSONObject(extra);
            if (jSONObject.has("introduction")) {
                setIntroduction(jSONObject.optString("introduction"));
            }
            if (jSONObject.has("follow")) {
                setIsFollow(jSONObject.optBoolean("follow"));
            }
            if (jSONObject.has("isGlobal")) {
                setIsGlobal(jSONObject.optBoolean("isGlobal"));
            }
            if (!jSONObject.has("menu") || jSONObject.getJSONArray("menu") == null) {
                return;
            }
            try {
                this.menu = new PublicServiceMenu(jSONObject.getJSONArray("menu"));
            } catch (Exception e) {
                RLog.e("DecodePSMenu", e.getMessage());
            }
        } catch (JSONException e2) {
            RLog.e("JSONException", e2.getMessage());
        }
    }

    public PublicServiceProfile(Parcel source) {
        this.name = ParcelUtils.readFromParcel(source);
        this.portraitUri = (Uri) ParcelUtils.readFromParcel(source, Uri.class);
        this.publicServiceId = ParcelUtils.readFromParcel(source);
        this.publicServiceType = Conversation.ConversationType.setValue(ParcelUtils.readIntFromParcel(source).intValue());
        this.introduction = ParcelUtils.readFromParcel(source);
        this.isFollowed = ParcelUtils.readIntFromParcel(source).intValue() == 1;
        this.isGlobal = ParcelUtils.readIntFromParcel(source).intValue() == 1;
        this.menu = (PublicServiceMenu) ParcelUtils.readFromParcel(source, PublicServiceMenu.class);
    }

    public void setIsGlobal(boolean global) {
        this.isGlobal = global;
    }

    public Uri getPortraitUri() {
        return this.portraitUri;
    }

    public void setPortraitUri(Uri portraitUri) {
        this.portraitUri = portraitUri;
    }

    public String getName() {
        return this.name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getTargetId() {
        return this.publicServiceId;
    }

    public void setTargetId(String targetId) {
        this.publicServiceId = targetId;
    }

    public void setIntroduction(String intro) {
        this.introduction = intro;
    }

    public boolean isFollow() {
        return this.isFollowed;
    }

    public void setIsFollow(boolean isFollow) {
        this.isFollowed = isFollow;
    }

    public Conversation.ConversationType getConversationType() {
        return this.publicServiceType;
    }

    public void setPublicServiceType(Conversation.ConversationType publicServiceType) {
        this.publicServiceType = publicServiceType;
    }

    public boolean isGlobal() {
        return this.isGlobal;
    }

    public String getIntroduction() {
        return this.introduction;
    }

    public PublicServiceMenu getMenu() {
        return this.menu;
    }

    public void setMenu(PublicServiceMenu menu) {
        this.menu = menu;
    }
}
