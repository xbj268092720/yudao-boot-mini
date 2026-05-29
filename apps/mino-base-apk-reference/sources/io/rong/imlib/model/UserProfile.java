package io.rong.imlib.model;

import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import io.rong.common.ParcelUtils;
import java.util.HashMap;
import java.util.Map;

/* loaded from: classes3.dex */
public class UserProfile implements Parcelable {
    public static final Parcelable.Creator<UserProfile> CREATOR = new Parcelable.Creator<UserProfile>() { // from class: io.rong.imlib.model.UserProfile.1
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public UserProfile createFromParcel(Parcel source) {
            return new UserProfile(source);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public UserProfile[] newArray(int size) {
            return new UserProfile[size];
        }
    };
    private String birthday;
    private String email;
    private int gender;
    private int level;
    private String location;
    private String name;
    private String portraitUri;
    private int role;
    private String uniqueId;
    private HashMap<String, String> userExtProfile;
    private String userId;
    private HashMap<String, String> userProfile;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public UserProfile() {
    }

    public UserProfile(Parcel in) {
        this.userId = ParcelUtils.readFromParcel(in);
        setName(ParcelUtils.readFromParcel(in));
        setPortraitUri(ParcelUtils.readFromParcel(in));
        setUniqueId(ParcelUtils.readFromParcel(in));
        setEmail(ParcelUtils.readFromParcel(in));
        setBirthday(ParcelUtils.readFromParcel(in));
        setGender(ParcelUtils.readIntFromParcel(in).intValue());
        setLocation(ParcelUtils.readFromParcel(in));
        setRole(ParcelUtils.readIntFromParcel(in).intValue());
        setLevel(ParcelUtils.readIntFromParcel(in).intValue());
        Map mapFromParcel = ParcelUtils.readMapFromParcel(in);
        this.userExtProfile = mapFromParcel != null ? (HashMap) mapFromParcel : null;
        Map mapFromParcel2 = ParcelUtils.readMapFromParcel(in);
        setUserExtProfile(mapFromParcel2 != null ? (HashMap) mapFromParcel2 : null);
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int flags) {
        ParcelUtils.writeToParcel(dest, this.userId);
        ParcelUtils.writeToParcel(dest, getName());
        ParcelUtils.writeToParcel(dest, getPortraitUri());
        ParcelUtils.writeToParcel(dest, getUniqueId());
        ParcelUtils.writeToParcel(dest, getEmail());
        ParcelUtils.writeToParcel(dest, getBirthday());
        ParcelUtils.writeToParcel(dest, Integer.valueOf(getGender()));
        ParcelUtils.writeToParcel(dest, getLocation());
        ParcelUtils.writeToParcel(dest, Integer.valueOf(getRole()));
        ParcelUtils.writeToParcel(dest, Integer.valueOf(getLevel()));
        ParcelUtils.writeToParcel(dest, this.userExtProfile);
        ParcelUtils.writeToParcel(dest, getUserExtProfile());
    }

    public String getUserId() {
        return this.userId;
    }

    public void setUserId(String userId) {
        this.userId = userId;
    }

    public String getName() {
        return this.name;
    }

    public void setName(String name) {
        this.name = name;
        putProfile(UserProfileKeys.NAME.getValue(), name);
    }

    public String getPortraitUri() {
        return this.portraitUri;
    }

    public void setPortraitUri(String portraitUri) {
        this.portraitUri = portraitUri;
        putProfile(UserProfileKeys.PORTRAIT_URI.getValue(), portraitUri);
    }

    public String getUniqueId() {
        return this.uniqueId;
    }

    public void setUniqueId(String uniqueId) {
        this.uniqueId = uniqueId;
    }

    public String getEmail() {
        return this.email;
    }

    public void setEmail(String email) {
        this.email = email;
        putProfile(UserProfileKeys.EMAIL.getValue(), email);
    }

    public String getBirthday() {
        return this.birthday;
    }

    public void setBirthday(String birthday) {
        this.birthday = birthday;
        putProfile(UserProfileKeys.BIRTHDAY.getValue(), birthday);
    }

    public int getGender() {
        return this.gender;
    }

    public void setGender(int gender) {
        this.gender = gender;
        putProfile(UserProfileKeys.GENDER.getValue(), String.valueOf(gender));
    }

    public String getLocation() {
        return this.location;
    }

    public void setLocation(String location) {
        this.location = location;
        putProfile(UserProfileKeys.LOCATION.getValue(), location);
    }

    public int getRole() {
        return this.role;
    }

    public void setRole(int role) {
        this.role = role;
        putProfile(UserProfileKeys.ROLE.getValue(), String.valueOf(role));
    }

    public int getLevel() {
        return this.level;
    }

    public void setLevel(int level) {
        this.level = level;
        putProfile(UserProfileKeys.LEVEL.getValue(), String.valueOf(level));
    }

    private void putProfile(String key, String value) {
        if (TextUtils.isEmpty(key) || value == null) {
            return;
        }
        if (this.userProfile == null) {
            this.userProfile = new HashMap<>();
        }
        this.userProfile.put(key, value);
    }

    public HashMap<String, String> getUserProfile() {
        return this.userProfile;
    }

    public HashMap<String, String> getUserExtProfile() {
        return this.userExtProfile;
    }

    public void setUserExtProfile(HashMap<String, String> userExtProfile) {
        this.userExtProfile = userExtProfile;
    }

    public String toString() {
        return "UserProfile{userId='" + this.userId + "', name='" + this.name + "', portraitUri='" + this.portraitUri + "', uniqueId='" + this.uniqueId + "', email='" + this.email + "', birthday='" + this.birthday + "', gender=" + this.gender + ", location='" + this.location + "', role=" + this.role + ", level=" + this.level + ", userProfile=" + this.userProfile + ", userExtProfile=" + this.userExtProfile + '}';
    }
}
