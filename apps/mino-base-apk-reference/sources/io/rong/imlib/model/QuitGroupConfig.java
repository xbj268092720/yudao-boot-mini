package io.rong.imlib.model;

import android.os.Parcel;
import android.os.Parcelable;
import io.rong.common.ParcelUtils;

/* loaded from: classes3.dex */
public class QuitGroupConfig implements Parcelable {
    public static final Parcelable.Creator<QuitGroupConfig> CREATOR = new Parcelable.Creator<QuitGroupConfig>() { // from class: io.rong.imlib.model.QuitGroupConfig.1
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public QuitGroupConfig createFromParcel(Parcel source) {
            return new QuitGroupConfig(source);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public QuitGroupConfig[] newArray(int size) {
            return new QuitGroupConfig[size];
        }
    };
    private boolean removeFollow;
    private boolean removeMuteStatus;
    private boolean removeWhiteList;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public QuitGroupConfig() {
        this.removeMuteStatus = true;
        this.removeWhiteList = true;
        this.removeFollow = true;
    }

    public QuitGroupConfig(boolean removeMuteStatus, boolean removeWhiteList, boolean removeFollow) {
        this.removeMuteStatus = removeMuteStatus;
        this.removeWhiteList = removeWhiteList;
        this.removeFollow = removeFollow;
    }

    public boolean isRemoveMuteStatus() {
        return this.removeMuteStatus;
    }

    public void setRemoveMuteStatus(boolean removeMuteStatus) {
        this.removeMuteStatus = removeMuteStatus;
    }

    public boolean isRemoveWhiteList() {
        return this.removeWhiteList;
    }

    public void setRemoveWhiteList(boolean removeWhiteList) {
        this.removeWhiteList = removeWhiteList;
    }

    public boolean isRemoveFollow() {
        return this.removeFollow;
    }

    public void setRemoveFollow(boolean removeFollow) {
        this.removeFollow = removeFollow;
    }

    public QuitGroupConfig(Parcel in) {
        this.removeMuteStatus = true;
        this.removeWhiteList = true;
        this.removeFollow = true;
        setRemoveMuteStatus(ParcelUtils.readIntFromParcel(in).intValue() == 1);
        setRemoveWhiteList(ParcelUtils.readIntFromParcel(in).intValue() == 1);
        setRemoveFollow(ParcelUtils.readIntFromParcel(in).intValue() == 1);
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        ParcelUtils.writeToParcel(parcel, Integer.valueOf(isRemoveMuteStatus() ? 1 : 0));
        ParcelUtils.writeToParcel(parcel, Integer.valueOf(isRemoveWhiteList() ? 1 : 0));
        ParcelUtils.writeToParcel(parcel, Integer.valueOf(isRemoveFollow() ? 1 : 0));
    }
}
