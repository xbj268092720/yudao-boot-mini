package io.rong.imlib.model;

import android.os.Parcel;
import android.os.Parcelable;
import io.rong.imlib.IRongCoreEnum;
import java.util.List;

/* loaded from: classes3.dex */
public class TranslateMessagesParams implements Parcelable {
    public static final Parcelable.Creator<TranslateMessagesParams> CREATOR = new Parcelable.Creator<TranslateMessagesParams>() { // from class: io.rong.imlib.model.TranslateMessagesParams.1
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public TranslateMessagesParams createFromParcel(Parcel in) {
            return new TranslateMessagesParams(in);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public TranslateMessagesParams[] newArray(int size) {
            return new TranslateMessagesParams[size];
        }
    };
    private boolean force;
    private List<TranslateMessageParam> list;
    private IRongCoreEnum.TranslateMode mode;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public TranslateMessagesParams() {
        this.force = false;
        this.mode = IRongCoreEnum.TranslateMode.MECHANICAL;
    }

    public TranslateMessagesParams(List<TranslateMessageParam> list) {
        this.force = false;
        this.mode = IRongCoreEnum.TranslateMode.MECHANICAL;
        this.list = list;
    }

    protected TranslateMessagesParams(Parcel in) {
        this.force = false;
        this.mode = IRongCoreEnum.TranslateMode.MECHANICAL;
        this.list = in.createTypedArrayList(TranslateMessageParam.CREATOR);
        this.force = in.readByte() != 0;
        this.mode = IRongCoreEnum.TranslateMode.fromValue(in.readInt());
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeTypedList(this.list);
        parcel.writeByte(this.force ? (byte) 1 : (byte) 0);
        IRongCoreEnum.TranslateMode translateMode = this.mode;
        if (translateMode == null) {
            translateMode = IRongCoreEnum.TranslateMode.MECHANICAL;
        }
        parcel.writeInt(translateMode.getValue());
    }

    public List<TranslateMessageParam> getList() {
        return this.list;
    }

    public void setList(List<TranslateMessageParam> list) {
        this.list = list;
    }

    public boolean isForce() {
        return this.force;
    }

    public void setForce(boolean force) {
        this.force = force;
    }

    public IRongCoreEnum.TranslateMode getMode() {
        return this.mode;
    }

    public void setMode(IRongCoreEnum.TranslateMode mode) {
        this.mode = mode;
    }

    public String toString() {
        return "TranslateMessagesParams{list=" + this.list + ", force=" + this.force + ", mode=" + this.mode + '}';
    }
}
