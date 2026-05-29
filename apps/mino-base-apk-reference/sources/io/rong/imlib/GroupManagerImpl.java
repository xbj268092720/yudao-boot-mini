package io.rong.imlib;

import io.rong.common.SystemUtils;
import io.rong.common.rlog.RLog;
import io.rong.imlib.ChannelClientImpl;
import io.rong.imlib.IRongCoreCallback;
import io.rong.imlib.IRongCoreEnum;
import io.rong.imlib.LibManagerProvider;
import io.rong.imlib.LibParamsVerify;
import io.rong.imlib.internal.manager.GroupManager;
import io.rong.imlib.model.FollowInfo;
import io.rong.imlib.model.GroupApplicationDirection;
import io.rong.imlib.model.GroupApplicationInfo;
import io.rong.imlib.model.GroupApplicationStatus;
import io.rong.imlib.model.GroupInfo;
import io.rong.imlib.model.GroupMemberInfo;
import io.rong.imlib.model.GroupMemberRole;
import io.rong.imlib.model.PagingQueryOption;
import io.rong.imlib.model.QuitGroupConfig;
import java.util.Collections;
import java.util.List;

/* loaded from: classes2.dex */
class GroupManagerImpl implements GroupManager {
    private static final String TAG = "GroupManagerImpl";

    GroupManagerImpl() {
    }

    @Override // io.rong.imlib.internal.manager.GroupManager
    public void createGroup(final GroupInfo groupInfo, final List<String> userIds, final IRongCoreCallback.DefaultExamineCallback callback) {
        LibManagerProvider.execute(new LibManagerProvider.InfoManagerAction() { // from class: io.rong.imlib.GroupManagerImpl.1
            @Override // io.rong.imlib.LibManagerProvider.InfoManagerAction
            void onFail(IRongCoreEnum.CoreErrorCode code) {
                callback.onFail(code.getCode(), Collections.emptyList());
            }

            @Override // io.rong.imlib.LibManagerProvider.InfoManagerAction
            void onInfoManagerEnabled(IHandler iHandler) throws Exception {
                iHandler.createGroup(groupInfo, userIds, callback);
            }
        }, callback, new LibParamsVerify.Task() { // from class: io.rong.imlib.GroupManagerImpl$$ExternalSyntheticLambda32
            @Override // io.rong.imlib.LibParamsVerify.Task
            public final IRongCoreEnum.CoreErrorCode verify() {
                return LibParamsVerify.checkGroupInfo(groupInfo, true);
            }
        }, new LibParamsVerify.Task() { // from class: io.rong.imlib.GroupManagerImpl$$ExternalSyntheticLambda34
            @Override // io.rong.imlib.LibParamsVerify.Task
            public final IRongCoreEnum.CoreErrorCode verify() {
                return LibParamsVerify.checkGroupName(groupInfo.getGroupName(), false);
            }
        }, new LibParamsVerify.Task() { // from class: io.rong.imlib.GroupManagerImpl$$ExternalSyntheticLambda35
            @Override // io.rong.imlib.LibParamsVerify.Task
            public final IRongCoreEnum.CoreErrorCode verify() {
                return LibParamsVerify.checkUserIds(userIds, 30, true);
            }
        });
    }

    @Override // io.rong.imlib.internal.manager.GroupManager
    public void updateGroupInfo(final GroupInfo groupInfo, final IRongCoreCallback.DefaultExamineCallback callback) {
        LibManagerProvider.execute(new LibManagerProvider.InfoManagerAction() { // from class: io.rong.imlib.GroupManagerImpl.2
            @Override // io.rong.imlib.LibManagerProvider.InfoManagerAction
            void onFail(IRongCoreEnum.CoreErrorCode code) {
                callback.onFail(code.getCode(), Collections.emptyList());
            }

            @Override // io.rong.imlib.LibManagerProvider.InfoManagerAction
            void onInfoManagerEnabled(IHandler iHandler) throws Exception {
                iHandler.updateGroupInfo(groupInfo, callback);
            }
        }, callback, new LibParamsVerify.Task() { // from class: io.rong.imlib.GroupManagerImpl$$ExternalSyntheticLambda18
            @Override // io.rong.imlib.LibParamsVerify.Task
            public final IRongCoreEnum.CoreErrorCode verify() {
                return LibParamsVerify.checkGroupInfo(groupInfo, false);
            }
        }, new LibParamsVerify.Task() { // from class: io.rong.imlib.GroupManagerImpl$$ExternalSyntheticLambda19
            @Override // io.rong.imlib.LibParamsVerify.Task
            public final IRongCoreEnum.CoreErrorCode verify() {
                return LibParamsVerify.checkGroupName(groupInfo.getGroupName(), true);
            }
        });
    }

    @Override // io.rong.imlib.internal.manager.GroupManager
    public void getGroupsInfo(final List<String> groupIds, final IRongCoreCallback.ResultCallback<List<GroupInfo>> callback) {
        if (callback == null) {
            RLog.e(TAG, "getGroupsInfo error,callback is null");
        } else {
            LibManagerProvider.execute(new LibManagerProvider.DefaultInfoManagerAction(callback) { // from class: io.rong.imlib.GroupManagerImpl.3
                @Override // io.rong.imlib.LibManagerProvider.InfoManagerAction
                void onInfoManagerEnabled(IHandler iHandler) throws Exception {
                    iHandler.getGroupsInfo(groupIds, new ChannelClientImpl.ProgressResultCallback(callback));
                }
            }, new LibParamsVerify.Task() { // from class: io.rong.imlib.GroupManagerImpl$$ExternalSyntheticLambda39
                @Override // io.rong.imlib.LibParamsVerify.Task
                public final IRongCoreEnum.CoreErrorCode verify() {
                    return LibParamsVerify.checkGroupIds(groupIds, 20);
                }
            });
        }
    }

    @Override // io.rong.imlib.internal.manager.GroupManager
    public void kickGroupMembers(final String groupId, final List<String> userIds, final QuitGroupConfig config, final IRongCoreCallback.OperationCallback callback) {
        LibManagerProvider.execute(new LibManagerProvider.DefaultInfoManagerAction(callback) { // from class: io.rong.imlib.GroupManagerImpl.4
            @Override // io.rong.imlib.LibManagerProvider.InfoManagerAction
            void onInfoManagerEnabled(IHandler iHandler) throws Exception {
                iHandler.kickGroupMembers(groupId, userIds, config, new IRongCoreCallback.DefaultOperationCallback(callback));
            }
        }, new LibParamsVerify.Task() { // from class: io.rong.imlib.GroupManagerImpl$$ExternalSyntheticLambda45
            @Override // io.rong.imlib.LibParamsVerify.Task
            public final IRongCoreEnum.CoreErrorCode verify() {
                return LibParamsVerify.checkGroupId(groupId);
            }
        }, new LibParamsVerify.Task() { // from class: io.rong.imlib.GroupManagerImpl$$ExternalSyntheticLambda1
            @Override // io.rong.imlib.LibParamsVerify.Task
            public final IRongCoreEnum.CoreErrorCode verify() {
                return LibParamsVerify.checkUserIds(userIds, 100);
            }
        });
    }

    @Override // io.rong.imlib.internal.manager.GroupManager
    public void quitGroup(final String groupId, final QuitGroupConfig config, final IRongCoreCallback.OperationCallback callback) {
        LibManagerProvider.execute(new LibManagerProvider.DefaultInfoManagerAction(callback) { // from class: io.rong.imlib.GroupManagerImpl.5
            @Override // io.rong.imlib.LibManagerProvider.InfoManagerAction
            void onInfoManagerEnabled(IHandler iHandler) throws Exception {
                iHandler.quitGroup(groupId, config, new IRongCoreCallback.DefaultOperationCallback(callback));
            }
        }, new LibParamsVerify.Task() { // from class: io.rong.imlib.GroupManagerImpl$$ExternalSyntheticLambda27
            @Override // io.rong.imlib.LibParamsVerify.Task
            public final IRongCoreEnum.CoreErrorCode verify() {
                return LibParamsVerify.checkGroupId(groupId);
            }
        });
    }

    @Override // io.rong.imlib.internal.manager.GroupManager
    public void dismissGroup(final String groupId, final IRongCoreCallback.OperationCallback callback) {
        LibManagerProvider.execute(new LibManagerProvider.DefaultInfoManagerAction(callback) { // from class: io.rong.imlib.GroupManagerImpl.6
            @Override // io.rong.imlib.LibManagerProvider.InfoManagerAction
            void onInfoManagerEnabled(IHandler iHandler) throws Exception {
                iHandler.dismissGroup(groupId, new IRongCoreCallback.DefaultOperationCallback(callback));
            }
        }, new LibParamsVerify.Task() { // from class: io.rong.imlib.GroupManagerImpl$$ExternalSyntheticLambda17
            @Override // io.rong.imlib.LibParamsVerify.Task
            public final IRongCoreEnum.CoreErrorCode verify() {
                return LibParamsVerify.checkGroupId(groupId);
            }
        });
    }

    @Override // io.rong.imlib.internal.manager.GroupManager
    public void transferGroupOwner(final String groupId, final String newOwnerId, final boolean quitGroup, final QuitGroupConfig config, final IRongCoreCallback.OperationCallback callback) {
        LibManagerProvider.execute(new LibManagerProvider.DefaultInfoManagerAction(callback) { // from class: io.rong.imlib.GroupManagerImpl.7
            @Override // io.rong.imlib.LibManagerProvider.InfoManagerAction
            void onInfoManagerEnabled(IHandler iHandler) throws Exception {
                iHandler.transferGroupOwner(groupId, newOwnerId, quitGroup, config, new IRongCoreCallback.DefaultOperationCallback(callback));
            }
        }, new LibParamsVerify.Task() { // from class: io.rong.imlib.GroupManagerImpl$$ExternalSyntheticLambda9
            @Override // io.rong.imlib.LibParamsVerify.Task
            public final IRongCoreEnum.CoreErrorCode verify() {
                return LibParamsVerify.checkGroupId(groupId);
            }
        }, new LibParamsVerify.Task() { // from class: io.rong.imlib.GroupManagerImpl$$ExternalSyntheticLambda10
            @Override // io.rong.imlib.LibParamsVerify.Task
            public final IRongCoreEnum.CoreErrorCode verify() {
                return LibParamsVerify.checkUserId(newOwnerId);
            }
        });
    }

    @Override // io.rong.imlib.internal.manager.GroupManager
    public void addGroupManagers(final String groupId, final List<String> managerUserIds, final IRongCoreCallback.OperationCallback callback) {
        updateGroupManagers(groupId, managerUserIds, true, callback);
    }

    @Override // io.rong.imlib.internal.manager.GroupManager
    public void removeGroupManagers(final String groupId, final List<String> managerUserIds, final IRongCoreCallback.OperationCallback callback) {
        updateGroupManagers(groupId, managerUserIds, false, callback);
    }

    private void updateGroupManagers(final String groupId, final List<String> userIds, final boolean isAddManager, final IRongCoreCallback.OperationCallback callback) {
        LibManagerProvider.execute(new LibManagerProvider.DefaultInfoManagerAction(callback) { // from class: io.rong.imlib.GroupManagerImpl.8
            @Override // io.rong.imlib.LibManagerProvider.InfoManagerAction
            void onInfoManagerEnabled(IHandler iHandler) throws Exception {
                iHandler.updateGroupManagers(groupId, userIds, isAddManager, new IRongCoreCallback.DefaultOperationCallback(callback));
            }
        }, new LibParamsVerify.Task() { // from class: io.rong.imlib.GroupManagerImpl$$ExternalSyntheticLambda0
            @Override // io.rong.imlib.LibParamsVerify.Task
            public final IRongCoreEnum.CoreErrorCode verify() {
                return LibParamsVerify.checkGroupId(groupId);
            }
        }, new LibParamsVerify.Task() { // from class: io.rong.imlib.GroupManagerImpl$$ExternalSyntheticLambda11
            @Override // io.rong.imlib.LibParamsVerify.Task
            public final IRongCoreEnum.CoreErrorCode verify() {
                return LibParamsVerify.checkUserIds(userIds, 10);
            }
        });
    }

    @Override // io.rong.imlib.internal.manager.GroupManager
    public void getGroupMembersByRole(final String groupId, final GroupMemberRole role, final PagingQueryOption option, final IRongCoreCallback.PageResultCallback<GroupMemberInfo> callback) {
        if (callback == null) {
            RLog.e(TAG, "getGroupMembersByRoles error,callback is null");
        } else {
            LibManagerProvider.execute(new LibManagerProvider.DefaultInfoManagerAction(callback) { // from class: io.rong.imlib.GroupManagerImpl.9
                @Override // io.rong.imlib.LibManagerProvider.InfoManagerAction
                void onInfoManagerEnabled(IHandler iHandler) throws Exception {
                    iHandler.getGroupMembersByRole(groupId, role.ordinal(), option, new IRongCoreCallback.DefaultPageResultCallback(callback));
                }
            }, new LibParamsVerify.Task() { // from class: io.rong.imlib.GroupManagerImpl$$ExternalSyntheticLambda22
                @Override // io.rong.imlib.LibParamsVerify.Task
                public final IRongCoreEnum.CoreErrorCode verify() {
                    return LibParamsVerify.checkGroupId(groupId);
                }
            }, new LibParamsVerify.Task() { // from class: io.rong.imlib.GroupManagerImpl$$ExternalSyntheticLambda33
                @Override // io.rong.imlib.LibParamsVerify.Task
                public final IRongCoreEnum.CoreErrorCode verify() {
                    return LibParamsVerify.checkEnum(role, GroupMemberRole.class);
                }
            }, new LibParamsVerify.Task() { // from class: io.rong.imlib.GroupManagerImpl$$ExternalSyntheticLambda40
                @Override // io.rong.imlib.LibParamsVerify.Task
                public final IRongCoreEnum.CoreErrorCode verify() {
                    return LibParamsVerify.checkPagingQueryOption(option, 100);
                }
            });
        }
    }

    @Override // io.rong.imlib.internal.manager.GroupManager
    public void getGroupMembers(final String groupId, final List<String> userIds, final IRongCoreCallback.ResultCallback<List<GroupMemberInfo>> callback) {
        if (callback == null) {
            RLog.e(TAG, "getGroupMembers error,callback is null");
        } else {
            LibManagerProvider.execute(new LibManagerProvider.DefaultInfoManagerAction(callback) { // from class: io.rong.imlib.GroupManagerImpl.10
                @Override // io.rong.imlib.LibManagerProvider.InfoManagerAction
                void onInfoManagerEnabled(IHandler iHandler) throws Exception {
                    iHandler.getGroupMembers(groupId, userIds, new ChannelClientImpl.ProgressResultCallback(callback));
                }
            }, new LibParamsVerify.Task() { // from class: io.rong.imlib.GroupManagerImpl$$ExternalSyntheticLambda7
                @Override // io.rong.imlib.LibParamsVerify.Task
                public final IRongCoreEnum.CoreErrorCode verify() {
                    return LibParamsVerify.checkGroupId(groupId);
                }
            }, new LibParamsVerify.Task() { // from class: io.rong.imlib.GroupManagerImpl$$ExternalSyntheticLambda8
                @Override // io.rong.imlib.LibParamsVerify.Task
                public final IRongCoreEnum.CoreErrorCode verify() {
                    return LibParamsVerify.checkUserIds(userIds, 100);
                }
            });
        }
    }

    @Override // io.rong.imlib.internal.manager.GroupManager
    public void setGroupMemberInfo(final String groupId, final String userId, final String nickname, final String extra, final IRongCoreCallback.DefaultExamineCallback callback) {
        LibManagerProvider.execute(new LibManagerProvider.DefaultInfoManagerAction(callback) { // from class: io.rong.imlib.GroupManagerImpl.11
            @Override // io.rong.imlib.LibManagerProvider.InfoManagerAction
            void onInfoManagerEnabled(IHandler iHandler) throws Exception {
                iHandler.setGroupMemberInfo(groupId, userId, nickname, extra, callback);
            }
        }, new LibParamsVerify.Task() { // from class: io.rong.imlib.GroupManagerImpl$$ExternalSyntheticLambda23
            @Override // io.rong.imlib.LibParamsVerify.Task
            public final IRongCoreEnum.CoreErrorCode verify() {
                return LibParamsVerify.checkGroupId(groupId);
            }
        }, new LibParamsVerify.Task() { // from class: io.rong.imlib.GroupManagerImpl$$ExternalSyntheticLambda24
            @Override // io.rong.imlib.LibParamsVerify.Task
            public final IRongCoreEnum.CoreErrorCode verify() {
                return LibParamsVerify.checkUserId(userId);
            }
        }, new LibParamsVerify.Task() { // from class: io.rong.imlib.GroupManagerImpl$$ExternalSyntheticLambda25
            @Override // io.rong.imlib.LibParamsVerify.Task
            public final IRongCoreEnum.CoreErrorCode verify() {
                return LibParamsVerify.checkNickname(nickname, true);
            }
        }, new LibParamsVerify.Task() { // from class: io.rong.imlib.GroupManagerImpl$$ExternalSyntheticLambda26
            @Override // io.rong.imlib.LibParamsVerify.Task
            public final IRongCoreEnum.CoreErrorCode verify() {
                return LibParamsVerify.checkExtra(extra, true);
            }
        });
    }

    @Override // io.rong.imlib.internal.manager.GroupManager
    public void searchGroupMembers(final String groupId, final String name, final PagingQueryOption option, final IRongCoreCallback.PageResultCallback<GroupMemberInfo> callback) {
        if (callback == null) {
            RLog.e(TAG, "searchGroupMembers error,callback is null");
        } else {
            LibManagerProvider.execute(new LibManagerProvider.DefaultInfoManagerAction(callback) { // from class: io.rong.imlib.GroupManagerImpl.12
                @Override // io.rong.imlib.LibManagerProvider.InfoManagerAction
                void onInfoManagerEnabled(IHandler iHandler) throws Exception {
                    iHandler.searchGroupMembers(groupId, name, option, new IRongCoreCallback.DefaultPageResultCallback(callback));
                }
            }, new LibParamsVerify.Task() { // from class: io.rong.imlib.GroupManagerImpl$$ExternalSyntheticLambda2
                @Override // io.rong.imlib.LibParamsVerify.Task
                public final IRongCoreEnum.CoreErrorCode verify() {
                    return LibParamsVerify.checkGroupId(groupId);
                }
            }, new LibParamsVerify.Task() { // from class: io.rong.imlib.GroupManagerImpl$$ExternalSyntheticLambda3
                @Override // io.rong.imlib.LibParamsVerify.Task
                public final IRongCoreEnum.CoreErrorCode verify() {
                    return LibParamsVerify.checkNickname(name, false);
                }
            }, new LibParamsVerify.Task() { // from class: io.rong.imlib.GroupManagerImpl$$ExternalSyntheticLambda4
                @Override // io.rong.imlib.LibParamsVerify.Task
                public final IRongCoreEnum.CoreErrorCode verify() {
                    return LibParamsVerify.checkPagingQueryOption(option, 200);
                }
            });
        }
    }

    @Override // io.rong.imlib.internal.manager.GroupManager
    public void joinGroup(final String groupId, final IRongCoreCallback.ResultCallback<IRongCoreEnum.CoreErrorCode> callback) {
        LibManagerProvider.execute(new LibManagerProvider.DefaultInfoManagerAction(callback) { // from class: io.rong.imlib.GroupManagerImpl.13
            @Override // io.rong.imlib.LibManagerProvider.InfoManagerAction
            void onInfoManagerEnabled(IHandler iHandler) throws Exception {
                iHandler.joinGroup(groupId, new IRongCoreCallback.DefaultOperationCallbackEx((IRongCoreCallback.ResultCallback<IRongCoreEnum.CoreErrorCode>) callback));
            }
        }, new LibParamsVerify.Task() { // from class: io.rong.imlib.GroupManagerImpl$$ExternalSyntheticLambda43
            @Override // io.rong.imlib.LibParamsVerify.Task
            public final IRongCoreEnum.CoreErrorCode verify() {
                return LibParamsVerify.checkGroupId(groupId);
            }
        });
    }

    @Override // io.rong.imlib.internal.manager.GroupManager
    public void inviteUsersToGroup(final String groupId, final List<String> userIds, final IRongCoreCallback.ResultCallback<IRongCoreEnum.CoreErrorCode> callback) {
        LibManagerProvider.execute(new LibManagerProvider.DefaultInfoManagerAction(callback) { // from class: io.rong.imlib.GroupManagerImpl.14
            @Override // io.rong.imlib.LibManagerProvider.InfoManagerAction
            void onInfoManagerEnabled(IHandler iHandler) throws Exception {
                iHandler.inviteUsersToGroup(groupId, userIds, new IRongCoreCallback.DefaultOperationCallbackEx((IRongCoreCallback.ResultCallback<IRongCoreEnum.CoreErrorCode>) callback));
            }
        }, new LibParamsVerify.Task() { // from class: io.rong.imlib.GroupManagerImpl$$ExternalSyntheticLambda12
            @Override // io.rong.imlib.LibParamsVerify.Task
            public final IRongCoreEnum.CoreErrorCode verify() {
                return LibParamsVerify.checkGroupId(groupId);
            }
        }, new LibParamsVerify.Task() { // from class: io.rong.imlib.GroupManagerImpl$$ExternalSyntheticLambda13
            @Override // io.rong.imlib.LibParamsVerify.Task
            public final IRongCoreEnum.CoreErrorCode verify() {
                return LibParamsVerify.checkUserIds(userIds, 30);
            }
        });
    }

    @Override // io.rong.imlib.internal.manager.GroupManager
    public void acceptGroupInvite(String groupId, String inviterId, IRongCoreCallback.OperationCallback callback) {
        handleGroupInvite(groupId, inviterId, null, null, true, false, new IRongCoreCallback.DefaultOperationCallbackEx(callback));
    }

    @Override // io.rong.imlib.internal.manager.GroupManager
    public void refuseGroupInvite(String groupId, String inviterId, String reason, IRongCoreCallback.OperationCallback callback) {
        handleGroupInvite(groupId, inviterId, null, reason, false, false, new IRongCoreCallback.DefaultOperationCallbackEx(callback));
    }

    @Override // io.rong.imlib.internal.manager.GroupManager
    public void acceptGroupApplication(String groupId, String inviterId, String applicantId, IRongCoreCallback.ResultCallback<IRongCoreEnum.CoreErrorCode> callback) {
        handleGroupInvite(groupId, inviterId, applicantId, null, true, true, new IRongCoreCallback.DefaultOperationCallbackEx(callback));
    }

    @Override // io.rong.imlib.internal.manager.GroupManager
    public void refuseGroupApplication(String groupId, String inviterId, String applicantId, String reason, IRongCoreCallback.OperationCallback callback) {
        handleGroupInvite(groupId, inviterId, applicantId, reason, false, true, new IRongCoreCallback.DefaultOperationCallbackEx(callback));
    }

    private void handleGroupInvite(final String groupId, final String inviterId, final String applicantId, final String reason, final boolean isAgree, final boolean isAdmin, final IRongCoreCallback.DefaultOperationCallbackEx callback) {
        LibManagerProvider.execute(new LibManagerProvider.DefaultInfoManagerAction(callback) { // from class: io.rong.imlib.GroupManagerImpl.15
            @Override // io.rong.imlib.LibManagerProvider.InfoManagerAction
            void onInfoManagerEnabled(IHandler iHandler) throws Exception {
                String str = groupId;
                String str2 = inviterId;
                String str3 = applicantId;
                String str4 = str3 != null ? str3 : "";
                String str5 = reason;
                iHandler.handleGroupInvite(str, str2, str4, str5 != null ? str5 : "", isAgree, isAdmin, callback);
            }
        }, new LibParamsVerify.Task() { // from class: io.rong.imlib.GroupManagerImpl$$ExternalSyntheticLambda28
            @Override // io.rong.imlib.LibParamsVerify.Task
            public final IRongCoreEnum.CoreErrorCode verify() {
                return LibParamsVerify.checkGroupId(groupId);
            }
        }, new LibParamsVerify.Task() { // from class: io.rong.imlib.GroupManagerImpl$$ExternalSyntheticLambda29
            @Override // io.rong.imlib.LibParamsVerify.Task
            public final IRongCoreEnum.CoreErrorCode verify() {
                return LibParamsVerify.checkUserId(inviterId, isAdmin);
            }
        }, new LibParamsVerify.Task() { // from class: io.rong.imlib.GroupManagerImpl$$ExternalSyntheticLambda30
            @Override // io.rong.imlib.LibParamsVerify.Task
            public final IRongCoreEnum.CoreErrorCode verify() {
                return LibParamsVerify.checkUserId(applicantId, !isAdmin);
            }
        }, new LibParamsVerify.Task() { // from class: io.rong.imlib.GroupManagerImpl$$ExternalSyntheticLambda31
            @Override // io.rong.imlib.LibParamsVerify.Task
            public final IRongCoreEnum.CoreErrorCode verify() {
                return LibParamsVerify.checkReason(reason, 128);
            }
        });
    }

    @Override // io.rong.imlib.internal.manager.GroupManager
    public void getGroupApplications(final PagingQueryOption option, final GroupApplicationDirection[] directions, final GroupApplicationStatus[] status, final IRongCoreCallback.PageResultCallback<GroupApplicationInfo> callback) {
        if (callback == null) {
            RLog.e(TAG, "getGroupApplications error,callback is null");
        } else {
            LibManagerProvider.execute(new LibManagerProvider.DefaultInfoManagerAction(callback) { // from class: io.rong.imlib.GroupManagerImpl.16
                @Override // io.rong.imlib.LibManagerProvider.InfoManagerAction
                void onInfoManagerEnabled(IHandler iHandler) throws Exception {
                    iHandler.getGroupApplications(SystemUtils.enumArrayToOrdinalArray(directions), SystemUtils.enumArrayToOrdinalArray(status), option, new IRongCoreCallback.DefaultPageResultCallback(callback));
                }
            }, callback, new LibParamsVerify.Task() { // from class: io.rong.imlib.GroupManagerImpl$$ExternalSyntheticLambda14
                @Override // io.rong.imlib.LibParamsVerify.Task
                public final IRongCoreEnum.CoreErrorCode verify() {
                    return LibParamsVerify.checkEnums(directions, GroupApplicationDirection.class);
                }
            }, new LibParamsVerify.Task() { // from class: io.rong.imlib.GroupManagerImpl$$ExternalSyntheticLambda15
                @Override // io.rong.imlib.LibParamsVerify.Task
                public final IRongCoreEnum.CoreErrorCode verify() {
                    return LibParamsVerify.checkEnums(status, GroupApplicationStatus.class);
                }
            }, new LibParamsVerify.Task() { // from class: io.rong.imlib.GroupManagerImpl$$ExternalSyntheticLambda16
                @Override // io.rong.imlib.LibParamsVerify.Task
                public final IRongCoreEnum.CoreErrorCode verify() {
                    return LibParamsVerify.checkPagingQueryOption(option, 200);
                }
            });
        }
    }

    @Override // io.rong.imlib.internal.manager.GroupManager
    public void getJoinedGroupsByRole(final GroupMemberRole role, final PagingQueryOption option, final IRongCoreCallback.PageResultCallback<GroupInfo> callback) {
        if (callback == null) {
            RLog.e(TAG, "getJoinedGroupsByRoles error,callback is null");
        } else {
            LibManagerProvider.execute(new LibManagerProvider.DefaultInfoManagerAction(callback) { // from class: io.rong.imlib.GroupManagerImpl.17
                @Override // io.rong.imlib.LibManagerProvider.InfoManagerAction
                void onInfoManagerEnabled(IHandler iHandler) throws Exception {
                    iHandler.getJoinedGroupsByRole(role.ordinal(), option, new IRongCoreCallback.DefaultPageResultCallback(callback));
                }
            }, new LibParamsVerify.Task() { // from class: io.rong.imlib.GroupManagerImpl$$ExternalSyntheticLambda41
                @Override // io.rong.imlib.LibParamsVerify.Task
                public final IRongCoreEnum.CoreErrorCode verify() {
                    return LibParamsVerify.checkEnum(role, GroupMemberRole.class);
                }
            }, new LibParamsVerify.Task() { // from class: io.rong.imlib.GroupManagerImpl$$ExternalSyntheticLambda42
                @Override // io.rong.imlib.LibParamsVerify.Task
                public final IRongCoreEnum.CoreErrorCode verify() {
                    return LibParamsVerify.checkPagingQueryOption(option, 100);
                }
            });
        }
    }

    @Override // io.rong.imlib.internal.manager.GroupManager
    public void searchJoinedGroups(final String groupName, final PagingQueryOption option, final IRongCoreCallback.PageResultCallback<GroupInfo> callback) {
        if (callback == null) {
            RLog.e(TAG, "searchJoinedGroups error,callback is null");
        } else {
            LibManagerProvider.execute(new LibManagerProvider.DefaultInfoManagerAction(callback) { // from class: io.rong.imlib.GroupManagerImpl.18
                @Override // io.rong.imlib.LibManagerProvider.InfoManagerAction
                void onInfoManagerEnabled(IHandler iHandler) throws Exception {
                    iHandler.searchJoinedGroups(groupName, option, new IRongCoreCallback.DefaultPageResultCallback(callback));
                }
            }, new LibParamsVerify.Task() { // from class: io.rong.imlib.GroupManagerImpl$$ExternalSyntheticLambda5
                @Override // io.rong.imlib.LibParamsVerify.Task
                public final IRongCoreEnum.CoreErrorCode verify() {
                    return LibParamsVerify.checkGroupName(groupName, false);
                }
            }, new LibParamsVerify.Task() { // from class: io.rong.imlib.GroupManagerImpl$$ExternalSyntheticLambda6
                @Override // io.rong.imlib.LibParamsVerify.Task
                public final IRongCoreEnum.CoreErrorCode verify() {
                    return LibParamsVerify.checkPagingQueryOption(option, 200);
                }
            });
        }
    }

    @Override // io.rong.imlib.internal.manager.GroupManager
    public void getJoinedGroups(final List<String> groupIds, final IRongCoreCallback.ResultCallback<List<GroupInfo>> callback) {
        if (callback == null) {
            RLog.e(TAG, "getJoinedGroups error,callback is null");
        } else {
            LibManagerProvider.execute(new LibManagerProvider.DefaultInfoManagerAction(callback) { // from class: io.rong.imlib.GroupManagerImpl.19
                @Override // io.rong.imlib.LibManagerProvider.InfoManagerAction
                void onInfoManagerEnabled(IHandler iHandler) throws Exception {
                    iHandler.getJoinedGroups(groupIds, new ChannelClientImpl.ProgressResultCallback(callback));
                }
            }, new LibParamsVerify.Task() { // from class: io.rong.imlib.GroupManagerImpl$$ExternalSyntheticLambda36
                @Override // io.rong.imlib.LibParamsVerify.Task
                public final IRongCoreEnum.CoreErrorCode verify() {
                    return LibParamsVerify.checkGroupIds(groupIds, 20);
                }
            });
        }
    }

    @Override // io.rong.imlib.internal.manager.GroupManager
    public void setGroupRemark(final String groupId, final String remark, final IRongCoreCallback.OperationCallback callback) {
        LibManagerProvider.execute(new LibManagerProvider.DefaultInfoManagerAction(callback) { // from class: io.rong.imlib.GroupManagerImpl.20
            @Override // io.rong.imlib.LibManagerProvider.InfoManagerAction
            void onInfoManagerEnabled(IHandler iHandler) throws Exception {
                iHandler.setGroupRemark(groupId, remark, new IRongCoreCallback.DefaultOperationCallback(callback));
            }
        }, new LibParamsVerify.Task() { // from class: io.rong.imlib.GroupManagerImpl$$ExternalSyntheticLambda20
            @Override // io.rong.imlib.LibParamsVerify.Task
            public final IRongCoreEnum.CoreErrorCode verify() {
                return LibParamsVerify.checkGroupId(groupId);
            }
        }, new LibParamsVerify.Task() { // from class: io.rong.imlib.GroupManagerImpl$$ExternalSyntheticLambda21
            @Override // io.rong.imlib.LibParamsVerify.Task
            public final IRongCoreEnum.CoreErrorCode verify() {
                return LibParamsVerify.checkRemark(remark);
            }
        });
    }

    @Override // io.rong.imlib.internal.manager.GroupManager
    public void addGroupFollows(String groupId, List<String> userIds, IRongCoreCallback.OperationCallback callback) {
        updateGroupFollows(groupId, userIds, true, callback);
    }

    @Override // io.rong.imlib.internal.manager.GroupManager
    public void removeGroupFollows(String groupId, List<String> userIds, IRongCoreCallback.OperationCallback callback) {
        updateGroupFollows(groupId, userIds, false, callback);
    }

    private void updateGroupFollows(final String groupId, final List<String> userIds, final boolean isSetFollows, final IRongCoreCallback.OperationCallback callback) {
        LibManagerProvider.execute(new LibManagerProvider.DefaultInfoManagerAction(callback) { // from class: io.rong.imlib.GroupManagerImpl.21
            @Override // io.rong.imlib.LibManagerProvider.InfoManagerAction
            void onInfoManagerEnabled(IHandler iHandler) throws Exception {
                iHandler.updateGroupFollows(groupId, userIds, isSetFollows, new IRongCoreCallback.DefaultOperationCallback(callback));
            }
        }, new LibParamsVerify.Task() { // from class: io.rong.imlib.GroupManagerImpl$$ExternalSyntheticLambda37
            @Override // io.rong.imlib.LibParamsVerify.Task
            public final IRongCoreEnum.CoreErrorCode verify() {
                return LibParamsVerify.checkGroupId(groupId);
            }
        }, new LibParamsVerify.Task() { // from class: io.rong.imlib.GroupManagerImpl$$ExternalSyntheticLambda38
            @Override // io.rong.imlib.LibParamsVerify.Task
            public final IRongCoreEnum.CoreErrorCode verify() {
                return LibParamsVerify.checkUserIds(userIds, 100);
            }
        });
    }

    @Override // io.rong.imlib.internal.manager.GroupManager
    public void getGroupFollows(final String groupId, final IRongCoreCallback.ResultCallback<List<FollowInfo>> callback) {
        if (callback == null) {
            RLog.e(TAG, "getGroupFollows error,callback is null");
        } else {
            LibManagerProvider.execute(new LibManagerProvider.DefaultInfoManagerAction(callback) { // from class: io.rong.imlib.GroupManagerImpl.22
                @Override // io.rong.imlib.LibManagerProvider.InfoManagerAction
                void onInfoManagerEnabled(IHandler iHandler) throws Exception {
                    iHandler.getGroupFollows(groupId, new ChannelClientImpl.ProgressResultCallback(callback));
                }
            }, new LibParamsVerify.Task() { // from class: io.rong.imlib.GroupManagerImpl$$ExternalSyntheticLambda44
                @Override // io.rong.imlib.LibParamsVerify.Task
                public final IRongCoreEnum.CoreErrorCode verify() {
                    return LibParamsVerify.checkGroupId(groupId);
                }
            });
        }
    }
}
