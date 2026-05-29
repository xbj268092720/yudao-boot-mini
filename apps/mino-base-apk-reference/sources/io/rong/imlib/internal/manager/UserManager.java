package io.rong.imlib.internal.manager;

import io.rong.imlib.IRongCoreCallback;
import io.rong.imlib.model.SubscribeEventRequest;
import io.rong.imlib.model.SubscribeInfoEvent;
import io.rong.imlib.model.SubscribeUserOnlineStatus;
import io.rong.imlib.model.UserProfile;
import io.rong.imlib.model.UserProfileVisibility;
import java.util.List;

/* loaded from: classes.dex */
public interface UserManager {
    void getMyUserProfile(IRongCoreCallback.ResultCallback<UserProfile> callback);

    void getMyUserProfileVisibility(IRongCoreCallback.ResultCallback<UserProfileVisibility> callback);

    void getSubscribeUsersOnlineStatus(List<String> userIds, IRongCoreCallback.ResultCallback<List<SubscribeUserOnlineStatus>> callback);

    void getUserProfiles(List<String> userIdList, IRongCoreCallback.ResultCallback<List<UserProfile>> callback);

    void querySubscribeEvent(SubscribeEventRequest request, int pageSize, int startIndex, IRongCoreCallback.ResultCallback<List<SubscribeInfoEvent>> callback);

    void querySubscribeEvent(SubscribeEventRequest request, IRongCoreCallback.ResultCallback<List<SubscribeInfoEvent>> callback);

    void searchUserProfileByUniqueId(String uniqueId, IRongCoreCallback.ResultCallback<UserProfile> callback);

    void subscribeEvent(SubscribeEventRequest request, IRongCoreCallback.SubscribeEventCallback<List<String>> callback);

    void unSubscribeEvent(SubscribeEventRequest request, IRongCoreCallback.SubscribeEventCallback<List<String>> callback);

    void updateMyUserProfile(UserProfile profile, IRongCoreCallback.DefaultExamineCallback callback);

    void updateMyUserProfileVisibility(UserProfileVisibility visibility, IRongCoreCallback.ResultCallback<Boolean> callback);
}
