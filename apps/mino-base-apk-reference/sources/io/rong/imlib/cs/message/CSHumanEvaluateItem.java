package io.rong.imlib.cs.message;

import android.os.Parcel;
import android.os.Parcelable;
import io.rong.common.ParcelUtils;

/* loaded from: classes2.dex */
public class CSHumanEvaluateItem implements Parcelable {
    public static final Parcelable.Creator<CSHumanEvaluateItem> CREATOR = new Parcelable.Creator<CSHumanEvaluateItem>() { // from class: io.rong.imlib.cs.message.CSHumanEvaluateItem.1
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public CSHumanEvaluateItem createFromParcel(Parcel source) {
            return new CSHumanEvaluateItem(source);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public CSHumanEvaluateItem[] newArray(int size) {
            return new CSHumanEvaluateItem[size];
        }
    };
    private String description;
    private int value;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public CSHumanEvaluateItem(int value, String description) {
        this.value = value;
        this.description = description;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int flags) {
        ParcelUtils.writeToParcel(dest, Integer.valueOf(this.value));
        ParcelUtils.writeToParcel(dest, this.description);
    }

    public CSHumanEvaluateItem(Parcel in) {
        this.value = ParcelUtils.readIntFromParcel(in).intValue();
        this.description = ParcelUtils.readFromParcel(in);
    }

    public int getValue() {
        return this.value;
    }

    public String getDescription() {
        return this.description;
    }
}
