package io.rong.imlib.params;

import android.os.Parcel;
import android.os.Parcelable;

/* loaded from: classes3.dex */
public class ConversationListOption implements Parcelable {
    public static final Parcelable.Creator<ConversationListOption> CREATOR = new Parcelable.Creator<ConversationListOption>() { // from class: io.rong.imlib.params.ConversationListOption.1
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public ConversationListOption createFromParcel(Parcel in) {
            return new ConversationListOption(in);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public ConversationListOption[] newArray(int size) {
            return new ConversationListOption[size];
        }
    };
    private int count;
    private long startTime;
    private boolean topPriority;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public ConversationListOption() {
    }

    public ConversationListOption(int count) {
        this.count = count;
    }

    public ConversationListOption(int count, long startTime) {
        this.count = count;
        this.startTime = startTime;
    }

    public ConversationListOption(int count, long startTime, boolean topPriority) {
        this.count = count;
        this.startTime = startTime;
        this.topPriority = topPriority;
    }

    protected ConversationListOption(Parcel in) {
        this.count = in.readInt();
        this.startTime = in.readLong();
        this.topPriority = in.readInt() == 1;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeInt(this.count);
        parcel.writeLong(this.startTime);
        parcel.writeInt(this.topPriority ? 1 : 0);
    }

    public int getCount() {
        return this.count;
    }

    public void setCount(int count) {
        this.count = count;
    }

    public long getStartTime() {
        return this.startTime;
    }

    public void setStartTime(long startTime) {
        this.startTime = startTime;
    }

    public boolean isTopPriority() {
        return this.topPriority;
    }

    public void setTopPriority(boolean topPriority) {
        this.topPriority = topPriority;
    }

    public String toString() {
        return "ConversationListOption{count=" + this.count + ", startTime=" + this.startTime + ", topPriority=" + this.topPriority + '}';
    }
}
