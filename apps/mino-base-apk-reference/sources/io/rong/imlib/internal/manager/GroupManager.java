package io.rong.imlib.internal.manager;

import io.rong.imlib.IRongCoreCallback;
import io.rong.imlib.IRongCoreEnum;
import io.rong.imlib.model.FollowInfo;
import io.rong.imlib.model.GroupApplicationDirection;
import io.rong.imlib.model.GroupApplicationInfo;
import io.rong.imlib.model.GroupApplicationStatus;
import io.rong.imlib.model.GroupInfo;
import io.rong.imlib.model.GroupMemberInfo;
import io.rong.imlib.model.GroupMemberRole;
import io.rong.imlib.model.PagingQueryOption;
import io.rong.imlib.model.QuitGroupConfig;
import java.util.List;

/* loaded from: classes.dex */
public interface GroupManager {
    void acceptGroupApplication(String groupId, String inviterId, String applicantId, IRongCoreCallback.ResultCallback<IRongCoreEnum.CoreErrorCode> callback);

    void acceptGroupInvite(String groupId, String inviterId, IRongCoreCallback.OperationCallback callback);

    void addGroupFollows(String groupId, List<String> userIds, IRongCoreCallback.OperationCallback callback);

    void addGroupManagers(final String groupId, final List<String> managerUserIds, final IRongCoreCallback.OperationCallback callback);

    void createGroup(final GroupInfo groupInfo, final List<String> inviteeUserIds, final IRongCoreCallback.DefaultExamineCallback callback);

    void dismissGroup(final String groupId, final IRongCoreCallback.OperationCallback callback);

    void getGroupApplications(PagingQueryOption option, GroupApplicationDirection[] directions, GroupApplicationStatus[] status, IRongCoreCallback.PageResultCallback<GroupApplicationInfo> callback);

    void getGroupFollows(String groupId, IRongCoreCallback.ResultCallback<List<FollowInfo>> callback);

    void getGroupMembers(final String groupId, final List<String> userIds, final IRongCoreCallback.ResultCallback<List<GroupMemberInfo>> callback);

    void getGroupMembersByRole(final String groupId, final GroupMemberRole role, final PagingQueryOption option, final IRongCoreCallback.PageResultCallback<GroupMemberInfo> callback);

    void getGroupsInfo(final List<String> groupIds, final IRongCoreCallback.ResultCallback<List<GroupInfo>> callback);

    void getJoinedGroups(List<String> groupIds, IRongCoreCallback.ResultCallback<List<GroupInfo>> callback);

    void getJoinedGroupsByRole(GroupMemberRole role, PagingQueryOption option, IRongCoreCallback.PageResultCallback<GroupInfo> callback);

    void inviteUsersToGroup(final String groupId, final List<String> userIds, final IRongCoreCallback.ResultCallback<IRongCoreEnum.CoreErrorCode> callback);

    void joinGroup(final String groupId, final IRongCoreCallback.ResultCallback<IRongCoreEnum.CoreErrorCode> callback);

    void kickGroupMembers(final String groupId, final List<String> userIds, final QuitGroupConfig config, final IRongCoreCallback.OperationCallback callback);

    void quitGroup(final String groupId, final QuitGroupConfig config, final IRongCoreCallback.OperationCallback callback);

    void refuseGroupApplication(String groupId, String inviterId, String applicantId, String reason, IRongCoreCallback.OperationCallback callback);

    void refuseGroupInvite(String groupId, String inviterId, String reason, IRongCoreCallback.OperationCallback callback);

    void removeGroupFollows(String groupId, List<String> userIds, IRongCoreCallback.OperationCallback callback);

    void removeGroupManagers(final String groupId, final List<String> managerUserIds, final IRongCoreCallback.OperationCallback callback);

    void searchGroupMembers(final String groupId, final String name, final PagingQueryOption option, final IRongCoreCallback.PageResultCallback<GroupMemberInfo> callback);

    void searchJoinedGroups(String groupName, PagingQueryOption option, IRongCoreCallback.PageResultCallback<GroupInfo> callback);

    void setGroupMemberInfo(final String groupId, final String userId, final String nickname, final String extra, final IRongCoreCallback.DefaultExamineCallback callback);

    void setGroupRemark(String groupId, String remark, IRongCoreCallback.OperationCallback callback);

    void transferGroupOwner(final String groupId, final String newOwnerId, final boolean quitGroup, final QuitGroupConfig config, final IRongCoreCallback.OperationCallback callback);

    void updateGroupInfo(final GroupInfo groupInfo, final IRongCoreCallback.DefaultExamineCallback callback);
}
