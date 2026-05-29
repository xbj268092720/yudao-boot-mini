package io.rong.imlib.model;

import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import io.rong.common.ParcelUtils;

/* loaded from: classes3.dex */
public class ChatRoomMemberInfo implements Parcelable {
    public static final Parcelable.Creator<ChatRoomMemberInfo> CREATOR = new Parcelable.Creator<ChatRoomMemberInfo>() { // from class: io.rong.imlib.model.ChatRoomMemberInfo.1
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public ChatRoomMemberInfo createFromParcel(Parcel source) {
            return new ChatRoomMemberInfo(source);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public ChatRoomMemberInfo[] newArray(int size) {
            return new ChatRoomMemberInfo[size];
        }
    };
    private String id;
    private long joinTime;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public ChatRoomMemberInfo() {
    }

    public long getJoinTime() {
        return this.joinTime;
    }

    public void setJoinTime(long joinTime) {
        this.joinTime = joinTime;
    }

    private ChatRoomMemberInfo(Parcel in) {
        setUserId(ParcelUtils.readFromParcel(in));
        setJoinTime(ParcelUtils.readLongFromParcel(in).longValue());
    }

    public String getUserId() {
        if (TextUtils.isEmpty(this.id)) {
            throw new NullPointerException("userId  is null");
        }
        return this.id;
    }

    public void setUserId(String userId) {
        this.id = userId;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int flags) {
        ParcelUtils.writeToParcel(dest, getUserId());
        ParcelUtils.writeToParcel(dest, Long.valueOf(this.joinTime));
    }
}
