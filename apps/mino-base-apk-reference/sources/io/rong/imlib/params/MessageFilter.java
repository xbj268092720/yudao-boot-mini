package io.rong.imlib.params;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.List;

/* loaded from: classes3.dex */
public class MessageFilter implements Parcelable {
    public static final Parcelable.Creator<MessageFilter> CREATOR = new Parcelable.Creator<MessageFilter>() { // from class: io.rong.imlib.params.MessageFilter.1
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public MessageFilter createFromParcel(Parcel in) {
            return new MessageFilter(in);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public MessageFilter[] newArray(int size) {
            return new MessageFilter[size];
        }
    };
    private List<String> objectNames;
    private List<String> senderIds;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public MessageFilter() {
    }

    public MessageFilter(List<String> senderIds, List<String> objectNames) {
        this.senderIds = senderIds;
        this.objectNames = objectNames;
    }

    protected MessageFilter(Parcel in) {
        this.senderIds = in.createStringArrayList();
        this.objectNames = in.createStringArrayList();
    }

    public List<String> getSenderIds() {
        return this.senderIds;
    }

    public void setSenderIds(List<String> senderIds) {
        this.senderIds = senderIds;
    }

    public List<String> getObjectNames() {
        return this.objectNames;
    }

    public void setObjectNames(List<String> objectNames) {
        this.objectNames = objectNames;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int flags) {
        dest.writeStringList(this.senderIds);
        dest.writeStringList(this.objectNames);
    }

    public String toString() {
        return "MessageFilter{senderIds=" + this.senderIds + ", objectNames=" + this.objectNames + '}';
    }
}
