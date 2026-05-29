package io.rong.imlib.internal.manager;

import io.rong.imlib.IRongCoreCallback;
import io.rong.imlib.model.Conversation;
import io.rong.imlib.model.ConversationsContainingRobotsOption;
import io.rong.imlib.model.GetGroupMembersOption;
import io.rong.imlib.model.GroupMemberInfo;
import io.rong.imlib.model.GroupMemberRole;
import io.rong.imlib.model.RobotInfo;
import java.util.List;

/* loaded from: classes.dex */
public interface RobotManager {
    void getAllRobots(IRongCoreCallback.ResultCallback<List<RobotInfo>> callback);

    void getConversationsIncludingRobots(ConversationsContainingRobotsOption option, IRongCoreCallback.ResultCallback<List<Conversation>> callback);

    void getGroupMembersByRole(String groupId, GroupMemberRole role, GetGroupMembersOption option, IRongCoreCallback.PageResultCallback<GroupMemberInfo> callback);

    void getRobotById(String robotId, IRongCoreCallback.ResultCallback<RobotInfo> callback);
}
