package io.rong.imlib.model;

import android.os.Parcel;
import android.os.Parcelable;
import io.rong.common.ParcelUtils;

/* loaded from: classes3.dex */
public class JoinChatRoomResponse implements Parcelable {
    public static final Parcelable.Creator<JoinChatRoomResponse> CREATOR = new Parcelable.Creator<JoinChatRoomResponse>() { // from class: io.rong.imlib.model.JoinChatRoomResponse.1
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public JoinChatRoomResponse createFromParcel(Parcel in) {
            return new JoinChatRoomResponse(in);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public JoinChatRoomResponse[] newArray(int size) {
            return new JoinChatRoomResponse[size];
        }
    };
    private final long createTime;
    private final boolean isAllChatRoomBanned;
    private final boolean isCurrentChatRoomBanned;
    private final boolean isCurrentChatRoomInWhitelist;
    private final boolean isCurrentUserBanned;
    private final long joinTime;
    private final int memberCount;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public long getCreateTime() {
        return this.createTime;
    }

    public int getMemberCount() {
        return this.memberCount;
    }

    public boolean isAllChatRoomBanned() {
        return this.isAllChatRoomBanned;
    }

    public boolean isCurrentUserBanned() {
        return this.isCurrentUserBanned;
    }

    public boolean isCurrentChatRoomBanned() {
        return this.isCurrentChatRoomBanned;
    }

    public boolean isCurrentChatRoomInWhitelist() {
        return this.isCurrentChatRoomInWhitelist;
    }

    public long getJoinTime() {
        return this.joinTime;
    }

    public JoinChatRoomResponse(long createTime, int memberCount, boolean isAllChatRoomBanned, boolean isCurrentUserBanned, boolean isCurrentChatRoomBanned, boolean isCurrentChatRoomInWhitelist) {
        this(createTime, memberCount, isAllChatRoomBanned, isCurrentUserBanned, isCurrentChatRoomBanned, isCurrentChatRoomInWhitelist, 0L);
    }

    public JoinChatRoomResponse(long createTime, int memberCount, boolean isAllChatRoomBanned, boolean isCurrentUserBanned, boolean isCurrentChatRoomBanned, boolean isCurrentChatRoomInWhitelist, long joinTime) {
        this.createTime = createTime;
        this.memberCount = memberCount;
        this.isAllChatRoomBanned = isAllChatRoomBanned;
        this.isCurrentUserBanned = isCurrentUserBanned;
        this.isCurrentChatRoomBanned = isCurrentChatRoomBanned;
        this.isCurrentChatRoomInWhitelist = isCurrentChatRoomInWhitelist;
        this.joinTime = joinTime;
    }

    protected JoinChatRoomResponse(Parcel in) {
        this.createTime = ParcelUtils.readLongFromParcel(in).longValue();
        this.memberCount = ParcelUtils.readIntFromParcel(in).intValue();
        this.isAllChatRoomBanned = ParcelUtils.readIntFromParcel(in).intValue() == 1;
        this.isCurrentUserBanned = ParcelUtils.readIntFromParcel(in).intValue() == 1;
        this.isCurrentChatRoomBanned = ParcelUtils.readIntFromParcel(in).intValue() == 1;
        this.isCurrentChatRoomInWhitelist = ParcelUtils.readIntFromParcel(in).intValue() == 1;
        this.joinTime = ParcelUtils.readLongFromParcel(in).longValue();
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        ParcelUtils.writeToParcel(parcel, Long.valueOf(getCreateTime()));
        ParcelUtils.writeToParcel(parcel, Integer.valueOf(getMemberCount()));
        ParcelUtils.writeToParcel(parcel, Integer.valueOf(isAllChatRoomBanned() ? 1 : 0));
        ParcelUtils.writeToParcel(parcel, Integer.valueOf(isCurrentUserBanned() ? 1 : 0));
        ParcelUtils.writeToParcel(parcel, Integer.valueOf(isCurrentChatRoomBanned() ? 1 : 0));
        ParcelUtils.writeToParcel(parcel, Integer.valueOf(isCurrentChatRoomInWhitelist() ? 1 : 0));
        ParcelUtils.writeToParcel(parcel, Long.valueOf(getJoinTime()));
    }

    public String toString() {
        return "JoinChatRoomResponse{createTime=" + this.createTime + ", memberCount=" + this.memberCount + ", isAllChatRoomBanned=" + this.isAllChatRoomBanned + ", isCurrentUserBanned=" + this.isCurrentUserBanned + ", isCurrentChatRoomBanned=" + this.isCurrentChatRoomBanned + ", isCurrentChatRoomInWhitelist=" + this.isCurrentChatRoomInWhitelist + ", joinTime=" + this.joinTime + '}';
    }
}
