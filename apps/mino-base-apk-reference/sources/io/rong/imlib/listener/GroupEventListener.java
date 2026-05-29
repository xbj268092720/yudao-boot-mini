package io.rong.imlib.listener;

import io.rong.imlib.model.GroupApplicationInfo;
import io.rong.imlib.model.GroupInfo;
import io.rong.imlib.model.GroupInfoKeys;
import io.rong.imlib.model.GroupMemberInfo;
import io.rong.imlib.model.GroupOperation;
import io.rong.imlib.model.GroupOperationType;
import java.util.List;

/* loaded from: classes.dex */
public interface GroupEventListener {
    void onGroupApplicationEvent(GroupApplicationInfo info);

    void onGroupFollowsChangedSync(String groupId, GroupOperationType operationType, List<String> userIds, long operationTime);

    @Deprecated
    void onGroupInfoChanged(GroupMemberInfo operatorInfo, GroupInfo changedGroupInfo, List<GroupInfoKeys> updateKeys, long operationTime);

    void onGroupMemberInfoChanged(String groupId, GroupMemberInfo operatorInfo, GroupMemberInfo memberInfo, long operationTime);

    void onGroupOperation(String groupId, GroupMemberInfo operatorInfo, GroupInfo groupInfo, GroupOperation operation, List<GroupMemberInfo> memberInfos, long operationTime);

    void onGroupRemarkChangedSync(String groupId, GroupOperationType operationType, String groupRemark, long operationTime);
}
