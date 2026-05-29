package io.rong.imlib.listener;

import io.rong.imlib.model.GroupInfo;
import io.rong.imlib.model.GroupMemberInfo;
import java.util.List;

/* loaded from: classes.dex */
public interface GroupEventExListener extends GroupEventListener {
    @Deprecated
    void onGroupInfoChanged(GroupMemberInfo operatorInfo, GroupInfo fullGroupInfo, GroupInfo changedGroupInfo, long operationTime);

    void onGroupInfoChangedEx(GroupMemberInfo operatorInfo, GroupInfo fullGroupInfo, List<String> properties, long operationTime);
}
