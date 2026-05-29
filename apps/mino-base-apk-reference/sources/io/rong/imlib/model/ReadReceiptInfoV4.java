package io.rong.imlib.model;

import android.os.Parcel;
import android.os.Parcelable;

/* loaded from: classes3.dex */
public class ReadReceiptInfoV4 extends GroupReadReceiptInfoV2 implements Parcelable {
    public static final Parcelable.Creator<ReadReceiptInfoV4> CREATOR = new Parcelable.Creator<ReadReceiptInfoV4>() { // from class: io.rong.imlib.model.ReadReceiptInfoV4.1
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public ReadReceiptInfoV4 createFromParcel(Parcel in) {
            return new ReadReceiptInfoV4(in);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public ReadReceiptInfoV4[] newArray(int size) {
            return new ReadReceiptInfoV4[size];
        }
    };

    @Override // io.rong.imlib.model.GroupReadReceiptInfoV2, android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public ReadReceiptInfoV4() {
    }

    public ReadReceiptInfoV4(GroupReadReceiptInfoV2 v2) {
        setReadCount(v2.getReadCount());
        setHasRespond(v2.hasRespond());
        setTotalCount(v2.getTotalCount());
        setRespondUserIdList(v2.getRespondUserIdList());
    }

    public ReadReceiptInfoV4(String jsonString) {
        super(jsonString);
    }

    protected ReadReceiptInfoV4(Parcel in) {
        super(in);
    }

    @Override // io.rong.imlib.model.GroupReadReceiptInfoV2, android.os.Parcelable
    public void writeToParcel(Parcel dest, int flags) {
        super.writeToParcel(dest, flags);
    }
}
