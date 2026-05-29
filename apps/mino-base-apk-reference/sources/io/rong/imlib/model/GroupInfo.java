package io.rong.imlib.model;

import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import io.rong.common.ParcelUtils;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* loaded from: classes3.dex */
public class GroupInfo implements Parcelable {
    public static final Parcelable.Creator<GroupInfo> CREATOR = new Parcelable.Creator<GroupInfo>() { // from class: io.rong.imlib.model.GroupInfo.1
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public GroupInfo createFromParcel(Parcel source) {
            return new GroupInfo(source);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public GroupInfo[] newArray(int size) {
            return new GroupInfo[size];
        }
    };
    private long createTime;
    private String creatorId;
    private HashMap<String, String> extProfile;
    private String groupId;
    private GroupOperationPermission groupInfoEditPermission;
    private String groupName;
    private GroupStatus groupStatus;
    private long groupStatusUpdateTime;
    private String introduction;
    private GroupInviteHandlePermission inviteHandlePermission;
    private GroupOperationPermission invitePermission;
    private GroupJoinPermission joinPermission;
    private long joinedTime;
    private GroupMemberInfoEditPermission memberInfoEditPermission;
    private int membersCount;
    private String notice;
    private String ownerId;
    private String portraitUri;
    private HashMap<String, String> profile;
    private String remark;
    private GroupOperationPermission removeMemberPermission;
    private GroupMemberRole role;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public GroupInfo() {
        this.groupStatus = GroupStatus.Using;
        this.profile = new HashMap<>();
    }

    public GroupInfo(String groupId, String groupName) {
        this.groupStatus = GroupStatus.Using;
        this.profile = new HashMap<>();
        setGroupId(groupId);
        setGroupName(groupName);
    }

    public String getGroupId() {
        return this.groupId;
    }

    public void setGroupId(String groupId) {
        this.groupId = groupId;
    }

    public String getGroupName() {
        return this.groupName;
    }

    public void setGroupName(String groupName) {
        if (TextUtils.isEmpty(groupName)) {
            return;
        }
        this.groupName = groupName;
        putProfile(GroupInfoKeys.NAME.getValue(), groupName);
    }

    public String getPortraitUri() {
        return this.portraitUri;
    }

    public void setPortraitUri(String portraitUri) {
        this.portraitUri = portraitUri;
        putProfile(GroupInfoKeys.PORTRAIT_URI.getValue(), portraitUri);
    }

    public String getIntroduction() {
        return this.introduction;
    }

    public void setIntroduction(String introduction) {
        this.introduction = introduction;
        putProfile(GroupInfoKeys.INTRODUCTION.getValue(), introduction);
    }

    public String getNotice() {
        return this.notice;
    }

    public void setNotice(String notice) {
        this.notice = notice;
        putProfile(GroupInfoKeys.NOTICE.getValue(), notice);
    }

    public GroupJoinPermission getJoinPermission() {
        return this.joinPermission;
    }

    public void setJoinPermission(GroupJoinPermission permission) {
        if (permission == null) {
            this.joinPermission = GroupJoinPermission.OwnerVerify;
        } else {
            this.joinPermission = permission;
        }
        putProfile(GroupInfoKeys.JOIN_PERMISSION.getValue(), this.joinPermission.ordinal() + "");
    }

    public GroupOperationPermission getRemoveMemberPermission() {
        return this.removeMemberPermission;
    }

    public void setRemoveMemberPermission(GroupOperationPermission permission) {
        if (permission == null) {
            this.removeMemberPermission = GroupOperationPermission.Owner;
        } else {
            this.removeMemberPermission = permission;
        }
        putProfile(GroupInfoKeys.REMOVE_MEMBER_PERMISSION.getValue(), this.removeMemberPermission.ordinal() + "");
    }

    public GroupOperationPermission getInvitePermission() {
        return this.invitePermission;
    }

    public void setInvitePermission(GroupOperationPermission permission) {
        if (permission == null) {
            this.invitePermission = GroupOperationPermission.Owner;
        } else {
            this.invitePermission = permission;
        }
        putProfile(GroupInfoKeys.INVITE_PERMISSION.getValue(), this.invitePermission.ordinal() + "");
    }

    public GroupInviteHandlePermission getInviteHandlePermission() {
        return this.inviteHandlePermission;
    }

    public GroupStatus getGroupStatus() {
        return this.groupStatus;
    }

    public void setGroupStatus(GroupStatus groupStatus) {
        this.groupStatus = groupStatus;
    }

    public long getGroupStatusUpdateTime() {
        return this.groupStatusUpdateTime;
    }

    public void setGroupStatusUpdateTime(long groupStatusUpdateTime) {
        this.groupStatusUpdateTime = groupStatusUpdateTime;
    }

    public void setInviteHandlePermission(GroupInviteHandlePermission permission) {
        if (permission == null) {
            this.inviteHandlePermission = GroupInviteHandlePermission.Free;
        } else {
            this.inviteHandlePermission = permission;
        }
        putProfile(GroupInfoKeys.INVITE_HANDLE_PERMISSION.getValue(), this.inviteHandlePermission.ordinal() + "");
    }

    public GroupOperationPermission getGroupInfoEditPermission() {
        return this.groupInfoEditPermission;
    }

    public void setGroupInfoEditPermission(GroupOperationPermission permission) {
        if (permission == null) {
            this.groupInfoEditPermission = GroupOperationPermission.Owner;
        } else {
            this.groupInfoEditPermission = permission;
        }
        putProfile(GroupInfoKeys.GROUP_INFO_EDIT_PERMISSION.getValue(), this.groupInfoEditPermission.ordinal() + "");
    }

    public GroupMemberInfoEditPermission getMemberInfoEditPermission() {
        return this.memberInfoEditPermission;
    }

    public void setMemberInfoEditPermission(GroupMemberInfoEditPermission permission) {
        if (permission == null) {
            this.memberInfoEditPermission = GroupMemberInfoEditPermission.OwnerOrManagerOrSelf;
        } else {
            this.memberInfoEditPermission = permission;
        }
        putProfile(GroupInfoKeys.MEMBER_INFO_EDIT_PERMISSION.getValue(), this.memberInfoEditPermission.ordinal() + "");
    }

    public HashMap<String, String> getExtProfile() {
        return this.extProfile;
    }

    public void setExtProfile(HashMap<String, String> extProfile) {
        this.extProfile = extProfile;
    }

    public String getCreatorId() {
        return this.creatorId;
    }

    public void setCreatorId(String creatorId) {
        this.creatorId = creatorId;
    }

    public String getOwnerId() {
        return this.ownerId;
    }

    public void setOwnerId(String ownerId) {
        this.ownerId = ownerId;
    }

    public long getCreateTime() {
        return this.createTime;
    }

    public void setCreateTime(long createTime) {
        this.createTime = createTime;
    }

    public int getMembersCount() {
        return this.membersCount;
    }

    public void setMembersCount(int membersCount) {
        this.membersCount = membersCount;
    }

    public String getRemark() {
        return this.remark;
    }

    public void setRemark(String remark) {
        this.remark = remark;
    }

    public long getJoinedTime() {
        return this.joinedTime;
    }

    public void setJoinedTime(long joinedTime) {
        this.joinedTime = joinedTime;
    }

    public GroupMemberRole getRole() {
        return this.role;
    }

    public void setRole(GroupMemberRole role) {
        this.role = role;
    }

    public GroupInfo(Parcel in) {
        this.groupStatus = GroupStatus.Using;
        this.profile = new HashMap<>();
        setGroupId(ParcelUtils.readFromParcel(in));
        setGroupName(ParcelUtils.readFromParcel(in));
        setPortraitUri(ParcelUtils.readFromParcel(in));
        setIntroduction(ParcelUtils.readFromParcel(in));
        setNotice(ParcelUtils.readFromParcel(in));
        setJoinPermission(GroupJoinPermission.ordinalOf(ParcelUtils.readIntFromParcel(in).intValue()));
        setRemoveMemberPermission(GroupOperationPermission.ordinalOf(ParcelUtils.readIntFromParcel(in).intValue()));
        setInvitePermission(GroupOperationPermission.ordinalOf(ParcelUtils.readIntFromParcel(in).intValue()));
        setInviteHandlePermission(GroupInviteHandlePermission.ordinalOf(ParcelUtils.readIntFromParcel(in).intValue()));
        setGroupInfoEditPermission(GroupOperationPermission.ordinalOf(ParcelUtils.readIntFromParcel(in).intValue()));
        setMemberInfoEditPermission(GroupMemberInfoEditPermission.ordinalOf(ParcelUtils.readIntFromParcel(in).intValue()));
        Map mapFromParcel = ParcelUtils.readMapFromParcel(in);
        setExtProfile(mapFromParcel != null ? (HashMap) mapFromParcel : null);
        Map mapFromParcel2 = ParcelUtils.readMapFromParcel(in);
        this.profile = mapFromParcel2 != null ? (HashMap) mapFromParcel2 : null;
        this.creatorId = ParcelUtils.readFromParcel(in);
        this.ownerId = ParcelUtils.readFromParcel(in);
        this.remark = ParcelUtils.readFromParcel(in);
        this.createTime = ParcelUtils.readLongFromParcel(in).longValue();
        this.joinedTime = ParcelUtils.readLongFromParcel(in).longValue();
        this.membersCount = ParcelUtils.readIntFromParcel(in).intValue();
        this.role = GroupMemberRole.ordinalOf(ParcelUtils.readIntFromParcel(in).intValue());
        this.groupStatus = GroupStatus.ordinalOf(ParcelUtils.readIntFromParcel(in).intValue());
        this.groupStatusUpdateTime = ParcelUtils.readLongFromParcel(in).longValue();
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int flags) {
        ParcelUtils.writeToParcel(dest, getGroupId());
        ParcelUtils.writeToParcel(dest, getGroupName());
        ParcelUtils.writeToParcel(dest, getPortraitUri());
        ParcelUtils.writeToParcel(dest, getIntroduction());
        ParcelUtils.writeToParcel(dest, getNotice());
        ParcelUtils.writeToParcel(dest, Integer.valueOf(getPermissionOrdinal(this.joinPermission)));
        ParcelUtils.writeToParcel(dest, Integer.valueOf(getPermissionOrdinal(this.removeMemberPermission)));
        ParcelUtils.writeToParcel(dest, Integer.valueOf(getPermissionOrdinal(this.invitePermission)));
        ParcelUtils.writeToParcel(dest, Integer.valueOf(getPermissionOrdinal(this.inviteHandlePermission)));
        ParcelUtils.writeToParcel(dest, Integer.valueOf(getPermissionOrdinal(this.groupInfoEditPermission)));
        ParcelUtils.writeToParcel(dest, Integer.valueOf(getPermissionOrdinal(this.memberInfoEditPermission)));
        ParcelUtils.writeToParcel(dest, getExtProfile());
        ParcelUtils.writeToParcel(dest, getProfile());
        ParcelUtils.writeToParcel(dest, this.creatorId);
        ParcelUtils.writeToParcel(dest, this.ownerId);
        ParcelUtils.writeToParcel(dest, this.remark);
        ParcelUtils.writeToParcel(dest, Long.valueOf(this.createTime));
        ParcelUtils.writeToParcel(dest, Long.valueOf(this.joinedTime));
        ParcelUtils.writeToParcel(dest, Integer.valueOf(this.membersCount));
        GroupMemberRole groupMemberRole = this.role;
        ParcelUtils.writeToParcel(dest, Integer.valueOf(groupMemberRole != null ? groupMemberRole.ordinal() : -1));
        GroupStatus groupStatus = this.groupStatus;
        if (groupStatus == null) {
            groupStatus = GroupStatus.Using;
        }
        ParcelUtils.writeToParcel(dest, Integer.valueOf(groupStatus.ordinal()));
        ParcelUtils.writeToParcel(dest, Long.valueOf(this.groupStatusUpdateTime));
    }

    private int getPermissionOrdinal(Enum e) {
        if (e != null) {
            return e.ordinal();
        }
        return -1;
    }

    private void putProfile(String key, String value) {
        if (TextUtils.isEmpty(key)) {
            return;
        }
        this.profile.put(key, value);
    }

    public HashMap<String, String> getProfile() {
        return this.profile;
    }

    public String toString() {
        return "GroupInfo{id='" + this.groupId + "', name='" + this.groupName + "', portraitUri='" + this.portraitUri + "', introduction='" + this.introduction + "', notice='" + this.notice + "', extProfile=" + this.extProfile + ", joinPermission=" + this.joinPermission + ", removeMemberPermission=" + this.removeMemberPermission + ", invitePermission=" + this.invitePermission + ", inviteHandlePermission=" + this.inviteHandlePermission + ", groupInfoEditPermission=" + this.groupInfoEditPermission + ", memberInfoEditPermission=" + this.memberInfoEditPermission + ", creatorId='" + this.creatorId + "', ownerId='" + this.ownerId + "', createTime=" + this.createTime + ", membersCount=" + this.membersCount + ", groupNick='" + this.remark + "', joinedTime=" + this.joinedTime + ", role=" + this.role + ", groupStatus=" + this.groupStatus + ", groupStatusUpdateTime=" + this.groupStatusUpdateTime + '}';
    }

    public static List<String> convert(List<String> keys) {
        ArrayList arrayList = new ArrayList();
        if (keys != null && !keys.isEmpty()) {
            for (String str : keys) {
                if (str.equals("name")) {
                    arrayList.add("groupName");
                } else if (str.equals("portraitUrl")) {
                    arrayList.add("portraitUri");
                } else if (str.equals("introduction")) {
                    arrayList.add("introduction");
                } else if (str.equals("announcement")) {
                    arrayList.add("notice");
                } else if (str.equals("joinPerm")) {
                    arrayList.add("joinPermission");
                } else if (str.equals("removePerm")) {
                    arrayList.add("removeMemberPermission");
                } else if (str.equals("memInvitePerm")) {
                    arrayList.add("invitePermission");
                } else if (str.equals("invitePerm")) {
                    arrayList.add("inviteHandlePermission");
                } else if (str.equals("profilePerm")) {
                    arrayList.add("groupInfoEditPermission");
                } else if (str.equals("memProfilePerm")) {
                    arrayList.add("memberInfoEditPermission");
                }
            }
        }
        return arrayList;
    }
}
