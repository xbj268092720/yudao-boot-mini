package io.rong.imlib.model;

import android.os.Parcel;
import android.os.Parcelable;
import io.rong.imlib.IRongCoreEnum;
import java.util.List;

/* loaded from: classes3.dex */
public class TranslateTextsParams implements Parcelable {
    public static final Parcelable.Creator<TranslateTextsParams> CREATOR = new Parcelable.Creator<TranslateTextsParams>() { // from class: io.rong.imlib.model.TranslateTextsParams.1
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public TranslateTextsParams createFromParcel(Parcel in) {
            return new TranslateTextsParams(in);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public TranslateTextsParams[] newArray(int size) {
            return new TranslateTextsParams[size];
        }
    };
    private List<TranslateTextParam> list;
    private IRongCoreEnum.TranslateMode mode;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public TranslateTextsParams() {
        this.mode = IRongCoreEnum.TranslateMode.MECHANICAL;
    }

    public TranslateTextsParams(List<TranslateTextParam> list) {
        this.mode = IRongCoreEnum.TranslateMode.MECHANICAL;
        this.list = list;
    }

    protected TranslateTextsParams(Parcel in) {
        this.mode = IRongCoreEnum.TranslateMode.MECHANICAL;
        this.list = in.createTypedArrayList(TranslateTextParam.CREATOR);
        this.mode = IRongCoreEnum.TranslateMode.fromValue(in.readInt());
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int flags) {
        dest.writeTypedList(this.list);
        IRongCoreEnum.TranslateMode translateMode = this.mode;
        if (translateMode == null) {
            translateMode = IRongCoreEnum.TranslateMode.MECHANICAL;
        }
        dest.writeInt(translateMode.getValue());
    }

    public List<TranslateTextParam> getList() {
        return this.list;
    }

    public void setList(List<TranslateTextParam> list) {
        this.list = list;
    }

    public IRongCoreEnum.TranslateMode getMode() {
        return this.mode;
    }

    public void setMode(IRongCoreEnum.TranslateMode mode) {
        this.mode = mode;
    }

    public String toString() {
        return "TranslateTextsParams{list=" + this.list + ", mode=" + this.mode + '}';
    }
}
