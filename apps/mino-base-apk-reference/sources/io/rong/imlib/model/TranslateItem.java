package io.rong.imlib.model;

import android.os.Parcel;
import android.os.Parcelable;
import io.rong.imlib.IRongCoreEnum;

/* loaded from: classes3.dex */
public class TranslateItem implements Parcelable {
    public static final Parcelable.Creator<TranslateItem> CREATOR = new Parcelable.Creator<TranslateItem>() { // from class: io.rong.imlib.model.TranslateItem.1
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public TranslateItem createFromParcel(Parcel in) {
            return new TranslateItem(in);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public TranslateItem[] newArray(int size) {
            return new TranslateItem[size];
        }
    };
    private IRongCoreEnum.CoreErrorCode code;
    private TranslateResultType from;
    private String identifier;
    private TranslateInfo translateInfo;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public TranslateItem() {
    }

    protected TranslateItem(Parcel in) {
        this.identifier = in.readString();
        this.from = TranslateResultType.fromValue(in.readInt());
        this.code = IRongCoreEnum.CoreErrorCode.valueOf(in.readInt());
        this.translateInfo = (TranslateInfo) in.readParcelable(TranslateInfo.class.getClassLoader());
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int flags) {
        dest.writeString(this.identifier);
        TranslateResultType translateResultType = this.from;
        if (translateResultType == null) {
            translateResultType = TranslateResultType.MESSAGE;
        }
        dest.writeInt(translateResultType.getValue());
        IRongCoreEnum.CoreErrorCode coreErrorCode = this.code;
        if (coreErrorCode == null) {
            coreErrorCode = IRongCoreEnum.CoreErrorCode.SUCCESS;
        }
        dest.writeInt(coreErrorCode.getValue());
        dest.writeParcelable(this.translateInfo, flags);
    }

    public String getIdentifier() {
        return this.identifier;
    }

    public void setIdentifier(String identifier) {
        this.identifier = identifier;
    }

    public TranslateResultType getFrom() {
        return this.from;
    }

    public void setFrom(TranslateResultType from) {
        this.from = from;
    }

    public IRongCoreEnum.CoreErrorCode getCode() {
        return this.code;
    }

    public void setCode(IRongCoreEnum.CoreErrorCode code) {
        this.code = code;
    }

    public TranslateInfo getTranslateInfo() {
        return this.translateInfo;
    }

    public void setTranslateInfo(TranslateInfo translateInfo) {
        this.translateInfo = translateInfo;
    }

    public String toString() {
        return "TranslateItem{identifier='" + this.identifier + "', from=" + this.from + ", code=" + this.code + ", translateInfo=" + this.translateInfo + '}';
    }

    public enum TranslateResultType {
        MESSAGE(0),
        CUSTOM_TEXT(1);

        private final int value;

        TranslateResultType(int value) {
            this.value = value;
        }

        public int getValue() {
            return this.value;
        }

        public static TranslateResultType fromValue(int value) {
            for (TranslateResultType translateResultType : values()) {
                if (translateResultType.value == value) {
                    return translateResultType;
                }
            }
            return MESSAGE;
        }
    }
}
