package io.rong.imlib.cs.model;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.HashMap;
import java.util.Map;

/* loaded from: classes2.dex */
public class CSLMessageItem implements Parcelable {
    public static final Parcelable.Creator<CSLMessageItem> CREATOR = new Parcelable.Creator<CSLMessageItem>() { // from class: io.rong.imlib.cs.model.CSLMessageItem.1
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public CSLMessageItem createFromParcel(Parcel source) {
            return new CSLMessageItem(source);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public CSLMessageItem[] newArray(int size) {
            return new CSLMessageItem[size];
        }
    };
    private String defaultText;
    private int max;
    private String name;
    private Map<String, String> remindMessage;
    private boolean required;
    private String title;
    private String type;
    private String verification;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public String getTitle() {
        return this.title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getName() {
        return this.name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getType() {
        return this.type;
    }

    public void setType(String type) {
        this.type = type;
    }

    public String getDefaultText() {
        return this.defaultText;
    }

    public void setDefaultText(String defaultText) {
        this.defaultText = defaultText;
    }

    public boolean isRequired() {
        return this.required;
    }

    public void setRequired(boolean required) {
        this.required = required;
    }

    public String getVerification() {
        return this.verification;
    }

    public void setVerification(String verification) {
        this.verification = verification;
    }

    public int getMax() {
        return this.max;
    }

    public void setMax(int max) {
        this.max = max;
    }

    public Map<String, String> getMessage() {
        return this.remindMessage;
    }

    public void setMessage(Map<String, String> message) {
        this.remindMessage = message;
    }

    public enum RemindType {
        EMPTY("empty"),
        WRONG_FORMAT("wrong_format"),
        OVER_LENGTH("over_length");

        private String name;

        RemindType(String type) {
            this.name = type;
        }

        public String getName() {
            return this.name;
        }
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.name);
        parcel.writeString(this.title);
        parcel.writeString(this.type);
        parcel.writeString(this.defaultText);
        parcel.writeByte(this.required ? (byte) 1 : (byte) 0);
        parcel.writeString(this.verification);
        parcel.writeInt(this.max);
        parcel.writeInt(this.remindMessage.size());
        for (Map.Entry<String, String> entry : this.remindMessage.entrySet()) {
            parcel.writeString(entry.getKey());
            parcel.writeString(entry.getValue());
        }
    }

    public CSLMessageItem() {
    }

    protected CSLMessageItem(Parcel in) {
        this.name = in.readString();
        this.title = in.readString();
        this.type = in.readString();
        this.defaultText = in.readString();
        this.required = in.readByte() != 0;
        this.verification = in.readString();
        this.max = in.readInt();
        int i = in.readInt();
        this.remindMessage = new HashMap(i);
        for (int i2 = 0; i2 < i; i2++) {
            this.remindMessage.put(in.readString(), in.readString());
        }
    }
}
