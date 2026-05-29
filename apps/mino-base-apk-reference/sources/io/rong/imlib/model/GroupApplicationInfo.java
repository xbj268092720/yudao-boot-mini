package io.rong.imlib.model;

import android.os.Parcel;
import android.os.Parcelable;
import io.rong.common.ParcelUtils;

/* loaded from: classes3.dex */
public class GroupApplicationInfo implements Parcelable {
    public static final Parcelable.Creator<GroupApplicationInfo> CREATOR = new Parcelable.Creator<GroupApplicationInfo>() { // from class: io.rong.imlib.model.GroupApplicationInfo.1
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public GroupApplicationInfo createFromParcel(Parcel source) {
            return new GroupApplicationInfo(source);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public GroupApplicationInfo[] newArray(int size) {
            return new GroupApplicationInfo[size];
        }
    };
    private GroupApplicationDirection direction;
    private String groupId;
    private GroupMemberInfo inviterInfo;
    private GroupMemberInfo joinMemberInfo;
    private long operationTime;
    private GroupMemberInfo operatorInfo;
    private String reason;
    private GroupApplicationStatus status;
    private GroupApplicationType type;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public GroupApplicationInfo() {
    }

    public String getGroupId() {
        return this.groupId;
    }

    public void setGroupId(String groupId) {
        this.groupId = groupId;
    }

    public GroupMemberInfo getJoinMemberInfo() {
        return this.joinMemberInfo;
    }

    public void setJoinMemberInfo(GroupMemberInfo joinMemberInfo) {
        this.joinMemberInfo = joinMemberInfo;
    }

    public GroupMemberInfo getInviterInfo() {
        return this.inviterInfo;
    }

    public void setInviterInfo(GroupMemberInfo inviterInfo) {
        this.inviterInfo = inviterInfo;
    }

    public GroupMemberInfo getOperatorInfo() {
        return this.operatorInfo;
    }

    public void setOperatorInfo(GroupMemberInfo operatorInfo) {
        this.operatorInfo = operatorInfo;
    }

    public GroupApplicationStatus getStatus() {
        return this.status;
    }

    public void setStatus(GroupApplicationStatus status) {
        this.status = status;
    }

    public GroupApplicationDirection getDirection() {
        return this.direction;
    }

    public void setDirection(GroupApplicationDirection direction) {
        this.direction = direction;
    }

    public GroupApplicationType getType() {
        return this.type;
    }

    public void setType(GroupApplicationType type) {
        this.type = type;
    }

    public long getOperationTime() {
        return this.operationTime;
    }

    public void setOperationTime(long operationTime) {
        this.operationTime = operationTime;
    }

    public String getReason() {
        return this.reason;
    }

    public void setReason(String reason) {
        this.reason = reason;
    }

    public GroupApplicationInfo(Parcel in) {
        setGroupId(ParcelUtils.readFromParcel(in));
        setJoinMemberInfo((GroupMemberInfo) ParcelUtils.readFromParcel(in, GroupMemberInfo.class));
        setInviterInfo((GroupMemberInfo) ParcelUtils.readFromParcel(in, GroupMemberInfo.class));
        setOperatorInfo((GroupMemberInfo) ParcelUtils.readFromParcel(in, GroupMemberInfo.class));
        setStatus(GroupApplicationStatus.ordinalOf(ParcelUtils.readIntFromParcel(in).intValue()));
        setDirection(GroupApplicationDirection.ordinalOf(ParcelUtils.readIntFromParcel(in).intValue()));
        setType(GroupApplicationType.ordinalOf(ParcelUtils.readIntFromParcel(in).intValue()));
        setOperationTime(ParcelUtils.readLongFromParcel(in).longValue());
        setReason(ParcelUtils.readFromParcel(in));
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int flags) {
        ParcelUtils.writeToParcel(dest, getGroupId());
        ParcelUtils.writeToParcel(dest, getJoinMemberInfo());
        ParcelUtils.writeToParcel(dest, getInviterInfo());
        ParcelUtils.writeToParcel(dest, getOperatorInfo());
        ParcelUtils.writeToParcel(dest, Integer.valueOf(getStatus() != null ? getStatus().ordinal() : -1));
        ParcelUtils.writeToParcel(dest, Integer.valueOf(getDirection() != null ? getDirection().ordinal() : -1));
        ParcelUtils.writeToParcel(dest, Integer.valueOf(getType() != null ? getType().ordinal() : -1));
        ParcelUtils.writeToParcel(dest, Long.valueOf(getOperationTime()));
        ParcelUtils.writeToParcel(dest, getReason());
    }
}
