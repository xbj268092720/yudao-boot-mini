package io.rong.imlib;

import io.rong.common.rlog.RLog;
import io.rong.imlib.ChannelClientImpl;
import io.rong.imlib.IRongCoreCallback;
import io.rong.imlib.IRongCoreEnum;
import io.rong.imlib.LibManagerProvider;
import io.rong.imlib.LibParamsVerify;
import io.rong.imlib.internal.manager.RobotManager;
import io.rong.imlib.model.Conversation;
import io.rong.imlib.model.ConversationsContainingRobotsOption;
import io.rong.imlib.model.GetGroupMembersOption;
import io.rong.imlib.model.GroupMemberInfo;
import io.rong.imlib.model.GroupMemberRole;
import io.rong.imlib.model.RobotInfo;
import java.util.List;

/* loaded from: classes2.dex */
class RobotManagerImpl implements RobotManager {
    private static final String TAG = "RobotManagerImpl";

    RobotManagerImpl() {
    }

    @Override // io.rong.imlib.internal.manager.RobotManager
    public void getAllRobots(final IRongCoreCallback.ResultCallback<List<RobotInfo>> callback) {
        if (callback == null) {
            RLog.e(TAG, "getAllRobots error,callback is null");
        } else {
            LibManagerProvider.execute(new LibManagerProvider.DefaultInfoManagerAction(callback) { // from class: io.rong.imlib.RobotManagerImpl.1
                @Override // io.rong.imlib.LibManagerProvider.InfoManagerAction
                void onInfoManagerEnabled(IHandler iHandler) throws Exception {
                    iHandler.getAllRobots(new ChannelClientImpl.ProgressResultCallback(callback));
                }
            }, new LibParamsVerify.Task[0]);
        }
    }

    @Override // io.rong.imlib.internal.manager.RobotManager
    public void getRobotById(final String robotId, final IRongCoreCallback.ResultCallback<RobotInfo> callback) {
        if (callback == null) {
            RLog.e(TAG, "getRobotById error,callback is null");
        } else {
            LibManagerProvider.execute(new LibManagerProvider.DefaultInfoManagerAction(callback) { // from class: io.rong.imlib.RobotManagerImpl.2
                @Override // io.rong.imlib.LibManagerProvider.InfoManagerAction
                void onInfoManagerEnabled(IHandler iHandler) throws Exception {
                    iHandler.getRobotById(robotId, new ChannelClientImpl.ResultCallback(callback));
                }
            }, new LibParamsVerify.Task() { // from class: io.rong.imlib.RobotManagerImpl$$ExternalSyntheticLambda1
                @Override // io.rong.imlib.LibParamsVerify.Task
                public final IRongCoreEnum.CoreErrorCode verify() {
                    return LibParamsVerify.checkRobotId(robotId);
                }
            });
        }
    }

    @Override // io.rong.imlib.internal.manager.RobotManager
    public void getGroupMembersByRole(final String groupId, final GroupMemberRole role, final GetGroupMembersOption option, final IRongCoreCallback.PageResultCallback<GroupMemberInfo> callback) {
        if (callback == null) {
            RLog.e(TAG, "getGroupMembersByRole error,callback is null");
        } else {
            LibManagerProvider.execute(new LibManagerProvider.DefaultInfoManagerAction(callback) { // from class: io.rong.imlib.RobotManagerImpl.3
                @Override // io.rong.imlib.LibManagerProvider.InfoManagerAction
                void onInfoManagerEnabled(IHandler iHandler) throws Exception {
                    iHandler.getGroupMembersByRoleNew(groupId, role.ordinal(), option, new IRongCoreCallback.DefaultPageResultCallback(callback));
                }
            }, new LibParamsVerify.Task() { // from class: io.rong.imlib.RobotManagerImpl$$ExternalSyntheticLambda2
                @Override // io.rong.imlib.LibParamsVerify.Task
                public final IRongCoreEnum.CoreErrorCode verify() {
                    return LibParamsVerify.checkGroupId(groupId);
                }
            }, new LibParamsVerify.Task() { // from class: io.rong.imlib.RobotManagerImpl$$ExternalSyntheticLambda3
                @Override // io.rong.imlib.LibParamsVerify.Task
                public final IRongCoreEnum.CoreErrorCode verify() {
                    return LibParamsVerify.checkEnum(role, GroupMemberRole.class);
                }
            }, new LibParamsVerify.Task() { // from class: io.rong.imlib.RobotManagerImpl$$ExternalSyntheticLambda4
                @Override // io.rong.imlib.LibParamsVerify.Task
                public final IRongCoreEnum.CoreErrorCode verify() {
                    return LibParamsVerify.checkPagingQueryOption(option, 100);
                }
            });
        }
    }

    @Override // io.rong.imlib.internal.manager.RobotManager
    public void getConversationsIncludingRobots(final ConversationsContainingRobotsOption option, final IRongCoreCallback.ResultCallback<List<Conversation>> callback) {
        if (callback == null) {
            RLog.e(TAG, "getConversationsIncludingRobots error,callback is null");
        } else {
            LibManagerProvider.execute(new LibManagerProvider.DefaultInfoManagerAction(callback) { // from class: io.rong.imlib.RobotManagerImpl.4
                @Override // io.rong.imlib.LibManagerProvider.InfoManagerAction
                void onInfoManagerEnabled(IHandler iHandler) throws Exception {
                    iHandler.getConversationsIncludingRobots(option, new ChannelClientImpl.ProgressResultCallback(callback));
                }
            }, new LibParamsVerify.Task() { // from class: io.rong.imlib.RobotManagerImpl$$ExternalSyntheticLambda0
                @Override // io.rong.imlib.LibParamsVerify.Task
                public final IRongCoreEnum.CoreErrorCode verify() {
                    return LibParamsVerify.checkConversationsContainingRobotsOption(option, 100);
                }
            });
        }
    }
}
