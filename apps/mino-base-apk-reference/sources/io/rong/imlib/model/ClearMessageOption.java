package io.rong.imlib.model;

import android.os.Parcel;
import android.os.Parcelable;
import io.rong.common.ParcelUtils;
import io.rong.imlib.model.Conversation;

/* loaded from: classes3.dex */
public class ClearMessageOption implements Parcelable {
    public static final Parcelable.Creator<ClearMessageOption> CREATOR = new Parcelable.Creator<ClearMessageOption>() { // from class: io.rong.imlib.model.ClearMessageOption.1
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public ClearMessageOption createFromParcel(Parcel in) {
            return new ClearMessageOption(in);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public ClearMessageOption[] newArray(int size) {
            return new ClearMessageOption[size];
        }
    };
    private String channelId;
    private String targetId;
    private long timestamp;
    private Conversation.ConversationType type;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    private ClearMessageOption() {
        this.type = Conversation.ConversationType.NONE;
    }

    public ClearMessageOption(Conversation.ConversationType type, String targetId, String channelId, long timestamp) {
        Conversation.ConversationType conversationType = Conversation.ConversationType.NONE;
        this.type = type;
        this.targetId = targetId;
        this.channelId = channelId;
        this.timestamp = timestamp;
    }

    public Conversation.ConversationType getType() {
        return this.type;
    }

    public void setType(Conversation.ConversationType type) {
        this.type = type;
    }

    public String getTargetId() {
        return this.targetId;
    }

    public void setTargetId(String targetId) {
        this.targetId = targetId;
    }

    public String getChannelId() {
        return this.channelId;
    }

    public void setChannelId(String channelId) {
        this.channelId = channelId;
    }

    public long getTimestamp() {
        return this.timestamp;
    }

    public void setTimestamp(long timestamp) {
        this.timestamp = timestamp;
    }

    protected ClearMessageOption(Parcel in) {
        this.type = Conversation.ConversationType.NONE;
        setType(Conversation.ConversationType.setValue(ParcelUtils.readIntFromParcel(in).intValue()));
        this.targetId = in.readString();
        this.channelId = in.readString();
        this.timestamp = in.readLong();
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int flags) {
        ParcelUtils.writeToParcel(dest, Integer.valueOf(getType() == null ? 0 : getType().getValue()));
        dest.writeString(this.targetId);
        dest.writeString(this.channelId);
        dest.writeLong(this.timestamp);
    }
}
