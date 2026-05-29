package io.rong.imlib.model;

import android.os.Parcel;
import android.os.Parcelable;

/* loaded from: classes3.dex */
public class MessageAuditInfo implements Parcelable {
    public static final Parcelable.Creator<MessageAuditInfo> CREATOR = new Parcelable.Creator<MessageAuditInfo>() { // from class: io.rong.imlib.model.MessageAuditInfo.1
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public MessageAuditInfo createFromParcel(Parcel in) {
            return new MessageAuditInfo(in);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public MessageAuditInfo[] newArray(int size) {
            return new MessageAuditInfo[size];
        }
    };
    private String project;
    private String strategy;
    private MessageAuditType type;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public MessageAuditInfo(MessageAuditType type, String project, String strategy) {
        this.type = type;
        this.project = project;
        this.strategy = strategy;
    }

    public MessageAuditType getType() {
        return this.type;
    }

    private void setType(MessageAuditType type) {
        this.type = type;
    }

    public String getProject() {
        return this.project;
    }

    private void setProject(String project) {
        this.project = project;
    }

    public String getStrategy() {
        return this.strategy;
    }

    private void setStrategy(String strategy) {
        this.strategy = strategy;
    }

    public String toString() {
        return "MessageAuditInfo{type=" + this.type.getValue() + ", project=" + this.project + ", strategy=" + this.strategy + '}';
    }

    protected MessageAuditInfo(Parcel in) {
        this.project = in.readString();
        this.type = MessageAuditType.valueOf(in.readInt());
        this.strategy = in.readString();
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int flags) {
        dest.writeString(this.project);
        dest.writeInt(this.type.getValue());
        dest.writeString(this.strategy);
    }
}
