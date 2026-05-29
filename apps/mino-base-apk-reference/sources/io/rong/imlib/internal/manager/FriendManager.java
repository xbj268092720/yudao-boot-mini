package io.rong.imlib.internal.manager;

import io.rong.imlib.IRongCoreCallback;
import io.rong.imlib.IRongCoreEnum;
import io.rong.imlib.model.DirectionType;
import io.rong.imlib.model.FriendAddPermission;
import io.rong.imlib.model.FriendApplicationInfo;
import io.rong.imlib.model.FriendApplicationStatus;
import io.rong.imlib.model.FriendApplicationType;
import io.rong.imlib.model.FriendInfo;
import io.rong.imlib.model.FriendRelationInfo;
import io.rong.imlib.model.PagingQueryOption;
import io.rong.imlib.model.QueryFriendsDirectionType;
import java.util.List;
import java.util.Map;

/* loaded from: classes.dex */
public interface FriendManager {
    void acceptFriendApplication(final String userId, final IRongCoreCallback.OperationCallback callback);

    void addFriend(final String userId, final DirectionType directionType, final String extra, final IRongCoreCallback.ResultCallback<IRongCoreEnum.CoreErrorCode> callback);

    void checkFriends(final List<String> userIds, final DirectionType directionType, final IRongCoreCallback.ResultCallback<List<FriendRelationInfo>> callback);

    void deleteFriendApplication(final String userId, final FriendApplicationType type, final IRongCoreCallback.OperationCallback callback);

    void deleteFriends(final List<String> userIds, final DirectionType directionType, final IRongCoreCallback.OperationCallback callback);

    void getFriendAddPermission(final IRongCoreCallback.ResultCallback<FriendAddPermission> callback);

    void getFriendApplications(final PagingQueryOption option, final FriendApplicationType[] types, final FriendApplicationStatus[] status, final IRongCoreCallback.PageResultCallback<FriendApplicationInfo> callback);

    void getFriends(final QueryFriendsDirectionType type, final IRongCoreCallback.ResultCallback<List<FriendInfo>> callback);

    void getFriendsInfo(final List<String> userIds, final IRongCoreCallback.ResultCallback<List<FriendInfo>> callback);

    void refuseFriendApplication(final String userId, final String reason, final IRongCoreCallback.OperationCallback callback);

    void searchFriendsInfo(final String name, final IRongCoreCallback.ResultCallback<List<FriendInfo>> callback);

    void setFriendAddPermission(final FriendAddPermission permission, final IRongCoreCallback.OperationCallback callback);

    void setFriendInfo(final String userId, final String remark, final Map<String, String> extProfile, final IRongCoreCallback.DefaultExamineCallback callback);
}
