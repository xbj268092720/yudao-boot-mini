package io.rong.imlib.listener;

import io.rong.imlib.model.DirectionType;
import io.rong.imlib.model.FriendApplicationStatus;
import io.rong.imlib.model.FriendApplicationType;
import java.util.List;
import java.util.Map;

/* loaded from: classes.dex */
public interface FriendEventListener {
    void onFriendAdd(DirectionType directionType, String userId, String name, String portraitUri, long operationTime);

    void onFriendApplicationStatusChanged(String userId, FriendApplicationType applicationType, FriendApplicationStatus applicationStatus, DirectionType directionType, long operationTime, String extra);

    void onFriendCleared(long operationTime);

    void onFriendDelete(DirectionType directionType, List<String> userIds, long operationTime);

    void onFriendInfoChangedSync(String userId, String remark, Map<String, String> extProfile, long operationTime);
}
