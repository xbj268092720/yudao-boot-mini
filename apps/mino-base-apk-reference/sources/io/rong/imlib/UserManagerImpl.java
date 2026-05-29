package io.rong.imlib;

import android.os.RemoteException;
import io.rong.common.rlog.RLog;
import io.rong.imlib.ChannelClientImpl;
import io.rong.imlib.IRongCoreCallback;
import io.rong.imlib.IRongCoreEnum;
import io.rong.imlib.ISubscribeEventCallback;
import io.rong.imlib.IUpdateUserProfileCallback;
import io.rong.imlib.LibManagerProvider;
import io.rong.imlib.LibParamsVerify;
import io.rong.imlib.internal.manager.UserManager;
import io.rong.imlib.model.SubscribeEvent;
import io.rong.imlib.model.SubscribeEventRequest;
import io.rong.imlib.model.SubscribeInfoEvent;
import io.rong.imlib.model.SubscribeUserOnlineStatus;
import io.rong.imlib.model.UserProfile;
import io.rong.imlib.model.UserProfileVisibility;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* loaded from: classes2.dex */
class UserManagerImpl implements UserManager {
    private static final String TAG = "UserManagerImpl";

    UserManagerImpl() {
    }

    @Override // io.rong.imlib.internal.manager.UserManager
    public void subscribeEvent(final SubscribeEventRequest request, final IRongCoreCallback.SubscribeEventCallback<List<String>> callback) {
        if (request == null || isSubscribeTypeInvalid(request.getSubscribeType())) {
            callback.onFail(IRongCoreEnum.CoreErrorCode.INVALID_PARAMETER_SUBSCRIBE_TYPE.getValue(), (int) new ArrayList());
            return;
        }
        if (request.getExpiry() < 60 || request.getExpiry() > 2592000) {
            callback.onFail(IRongCoreEnum.CoreErrorCode.INVALID_PARAMETER_SUBSCRIBE_EXPIRY.getValue(), (int) new ArrayList());
            return;
        }
        if (LibParamsVerify.isUserListInvalid(request.getUserIds(), 200)) {
            callback.onFail(IRongCoreEnum.CoreErrorCode.INVALID_PARAMETER_SUBSCRIBE_PUBLISHER_USERIDS.getValue(), (int) new ArrayList());
        } else if (!RongCoreClientImpl.hasInitialized("")) {
            callback.onFail(IRongCoreEnum.CoreErrorCode.BIZ_ERROR_CLIENT_NOT_INIT.getValue(), (int) new ArrayList());
        } else {
            RongCoreClientImpl.getInstanceForInterior().runOnWorkThreadForIpc(new IIpcAction() { // from class: io.rong.imlib.UserManagerImpl.1
                @Override // io.rong.imlib.IIpcAction
                public void onAction(IHandler iHandler) throws Exception {
                    if (!iHandler.isSubscribeEnabled(request.getSubscribeType().getType())) {
                        callback.onFail(IRongCoreEnum.CoreErrorCode.RC_SUBSCRIBE_ONLINE_SERVICE_UNAVAILABLE.getValue(), (int) new ArrayList());
                    } else {
                        iHandler.subscribeEvent(request, new ISubscribeEventCallback.Stub() { // from class: io.rong.imlib.UserManagerImpl.1.1
                            @Override // io.rong.imlib.ISubscribeEventCallback
                            public void onSuccess() throws RemoteException {
                                callback.onCallback();
                            }

                            @Override // io.rong.imlib.ISubscribeEventCallback
                            public void onError(int errorCode, List<String> t) throws RemoteException {
                                callback.onFail(errorCode, (int) t);
                            }
                        });
                    }
                }

                @Override // io.rong.imlib.IIpcAction
                public void onIpcError(IRongCoreEnum.CoreErrorCode errorCode) {
                    callback.onFail(errorCode.getValue(), (int) new ArrayList());
                }
            });
        }
    }

    @Override // io.rong.imlib.internal.manager.UserManager
    public void unSubscribeEvent(final SubscribeEventRequest request, final IRongCoreCallback.SubscribeEventCallback<List<String>> callback) {
        if (request == null || isSubscribeTypeInvalid(request.getSubscribeType())) {
            callback.onFail(IRongCoreEnum.CoreErrorCode.INVALID_PARAMETER_SUBSCRIBE_TYPE.getValue(), (int) new ArrayList());
            return;
        }
        if (LibParamsVerify.isUserListInvalid(request.getUserIds(), 200)) {
            callback.onFail(IRongCoreEnum.CoreErrorCode.INVALID_PARAMETER_SUBSCRIBE_PUBLISHER_USERIDS.getValue(), (int) new ArrayList());
        } else if (!RongCoreClientImpl.hasInitialized("")) {
            callback.onFail(IRongCoreEnum.CoreErrorCode.BIZ_ERROR_CLIENT_NOT_INIT.getValue(), (int) new ArrayList());
        } else {
            RongCoreClientImpl.getInstanceForInterior().runOnWorkThreadForIpc(new IIpcAction() { // from class: io.rong.imlib.UserManagerImpl.2
                @Override // io.rong.imlib.IIpcAction
                public void onAction(IHandler iHandler) throws Exception {
                    if (!iHandler.isSubscribeEnabled(request.getSubscribeType().getType())) {
                        callback.onFail(IRongCoreEnum.CoreErrorCode.RC_SUBSCRIBE_ONLINE_SERVICE_UNAVAILABLE.getValue(), (int) new ArrayList());
                    } else {
                        iHandler.unSubscribeEvent(request, new ISubscribeEventCallback.Stub() { // from class: io.rong.imlib.UserManagerImpl.2.1
                            @Override // io.rong.imlib.ISubscribeEventCallback
                            public void onSuccess() throws RemoteException {
                                callback.onCallback();
                            }

                            @Override // io.rong.imlib.ISubscribeEventCallback
                            public void onError(int errorCode, List<String> t) throws RemoteException {
                                callback.onFail(errorCode, (int) t);
                            }
                        });
                    }
                }

                @Override // io.rong.imlib.IIpcAction
                public void onIpcError(IRongCoreEnum.CoreErrorCode errorCode) {
                    callback.onFail(errorCode.getValue(), (int) new ArrayList());
                }
            });
        }
    }

    @Override // io.rong.imlib.internal.manager.UserManager
    public void querySubscribeEvent(final SubscribeEventRequest request, final IRongCoreCallback.ResultCallback<List<SubscribeInfoEvent>> callback) {
        if (callback == null) {
            RLog.e(TAG, "querySubscribeEvent error,callback is null");
            return;
        }
        if (request == null || isSubscribeTypeInvalid(request.getSubscribeType())) {
            callback.onFail(IRongCoreEnum.CoreErrorCode.INVALID_PARAMETER_SUBSCRIBE_TYPE);
            return;
        }
        if (LibParamsVerify.isUserListInvalid(request.getUserIds(), 200)) {
            callback.onFail(IRongCoreEnum.CoreErrorCode.INVALID_PARAMETER_SUBSCRIBE_PUBLISHER_USERIDS);
        } else if (!RongCoreClientImpl.hasInitialized("")) {
            callback.onFail(IRongCoreEnum.CoreErrorCode.BIZ_ERROR_CLIENT_NOT_INIT);
        } else {
            RongCoreClientImpl.getInstanceForInterior().runOnWorkThreadForIpc(new IIpcAction() { // from class: io.rong.imlib.UserManagerImpl.3
                @Override // io.rong.imlib.IIpcAction
                public void onAction(IHandler iHandler) throws Exception {
                    if (!iHandler.isSubscribeEnabled(request.getSubscribeType().getType())) {
                        callback.onFail(IRongCoreEnum.CoreErrorCode.RC_SUBSCRIBE_ONLINE_SERVICE_UNAVAILABLE);
                    } else {
                        iHandler.getSubscribeStatusByUserIds(request, new ChannelClientImpl.ProgressResultCallback<SubscribeInfoEvent>(callback) { // from class: io.rong.imlib.UserManagerImpl.3.1
                            @Override // io.rong.imlib.ChannelClientImpl.ProgressResultCallback, io.rong.imlib.IProgressResultCallback
                            public void onComplete() {
                                if (getCallback() != null) {
                                    getCallback().onCallback(getResult());
                                }
                            }
                        });
                    }
                }

                @Override // io.rong.imlib.IIpcAction
                public void onIpcError(IRongCoreEnum.CoreErrorCode errorCode) {
                    callback.onFail(errorCode);
                }
            });
        }
    }

    @Override // io.rong.imlib.internal.manager.UserManager
    public void querySubscribeEvent(final SubscribeEventRequest request, final int pageSize, final int startIndex, final IRongCoreCallback.ResultCallback<List<SubscribeInfoEvent>> callback) {
        if (callback == null) {
            RLog.e(TAG, "querySubscribeEvent error,callback is null");
            return;
        }
        if (request == null || isSubscribeTypeInvalid(request.getSubscribeType())) {
            callback.onFail(IRongCoreEnum.CoreErrorCode.INVALID_PARAMETER_SUBSCRIBE_TYPE);
            return;
        }
        if (pageSize < 1 || pageSize > 200) {
            callback.onFail(IRongCoreEnum.CoreErrorCode.INVALID_PARAMETER_SUBSCRIBE_PAGESIZE);
        } else if (!RongCoreClientImpl.hasInitialized("")) {
            callback.onFail(IRongCoreEnum.CoreErrorCode.BIZ_ERROR_CLIENT_NOT_INIT);
        } else {
            RongCoreClientImpl.getInstanceForInterior().runOnWorkThreadForIpc(new IIpcAction() { // from class: io.rong.imlib.UserManagerImpl.4
                @Override // io.rong.imlib.IIpcAction
                public void onAction(IHandler iHandler) throws Exception {
                    if (!iHandler.isSubscribeEnabled(request.getSubscribeType().getType())) {
                        callback.onFail(IRongCoreEnum.CoreErrorCode.RC_SUBSCRIBE_ONLINE_SERVICE_UNAVAILABLE);
                    } else {
                        iHandler.getSubscribeUserList(request, pageSize, startIndex, new ChannelClientImpl.ProgressResultCallback<SubscribeInfoEvent>(callback) { // from class: io.rong.imlib.UserManagerImpl.4.1
                            @Override // io.rong.imlib.ChannelClientImpl.ProgressResultCallback, io.rong.imlib.IProgressResultCallback
                            public void onComplete() {
                                if (getCallback() != null) {
                                    getCallback().onCallback(getResult());
                                }
                            }
                        });
                    }
                }

                @Override // io.rong.imlib.IIpcAction
                public void onIpcError(IRongCoreEnum.CoreErrorCode errorCode) {
                    callback.onFail(errorCode);
                }
            });
        }
    }

    private boolean isSubscribeTypeInvalid(SubscribeEvent.SubscribeType type) {
        return type == null || SubscribeEvent.SubscribeType.FRIEND_ONLINE_STATUS == type || SubscribeEvent.SubscribeType.FRIEND_USER_PROFILE == type;
    }

    @Override // io.rong.imlib.internal.manager.UserManager
    public void updateMyUserProfile(final UserProfile profile, final IRongCoreCallback.DefaultExamineCallback callback) {
        LibManagerProvider.execute(new LibManagerProvider.InfoManagerAction() { // from class: io.rong.imlib.UserManagerImpl.5
            @Override // io.rong.imlib.LibManagerProvider.InfoManagerAction
            void onFail(IRongCoreEnum.CoreErrorCode code) {
                callback.onFail(code.getValue(), Collections.emptyList());
            }

            @Override // io.rong.imlib.LibManagerProvider.InfoManagerAction
            void onInfoManagerEnabled(IHandler iHandler) throws Exception {
                iHandler.updateMyUserProfile(profile, new IUpdateUserProfileCallback.Stub() { // from class: io.rong.imlib.UserManagerImpl.5.1
                    @Override // io.rong.imlib.IUpdateUserProfileCallback
                    public void onCallback() throws RemoteException {
                        callback.onComplete(0);
                    }

                    @Override // io.rong.imlib.IUpdateUserProfileCallback
                    public void onFail(int errorCode, List<String> errorKeys) throws RemoteException {
                        callback.onFail(errorCode, errorKeys);
                    }
                });
            }
        }, callback, new LibParamsVerify.Task() { // from class: io.rong.imlib.UserManagerImpl$$ExternalSyntheticLambda4
            @Override // io.rong.imlib.LibParamsVerify.Task
            public final IRongCoreEnum.CoreErrorCode verify() {
                return LibParamsVerify.checkUserProfile(profile);
            }
        });
    }

    @Override // io.rong.imlib.internal.manager.UserManager
    public void getUserProfiles(final List<String> userIdList, final IRongCoreCallback.ResultCallback<List<UserProfile>> callback) {
        if (callback == null) {
            RLog.e(TAG, "getUserProfiles error,callback is null");
        } else {
            LibManagerProvider.execute(new LibManagerProvider.DefaultInfoManagerAction(callback) { // from class: io.rong.imlib.UserManagerImpl.6
                @Override // io.rong.imlib.LibManagerProvider.InfoManagerAction
                void onInfoManagerEnabled(IHandler iHandler) throws Exception {
                    iHandler.getUserProfiles(userIdList, new ChannelClientImpl.ProgressResultCallback(callback));
                }
            }, new LibParamsVerify.Task() { // from class: io.rong.imlib.UserManagerImpl$$ExternalSyntheticLambda1
                @Override // io.rong.imlib.LibParamsVerify.Task
                public final IRongCoreEnum.CoreErrorCode verify() {
                    return LibParamsVerify.checkUserIds(userIdList);
                }
            });
        }
    }

    @Override // io.rong.imlib.internal.manager.UserManager
    public void getMyUserProfile(final IRongCoreCallback.ResultCallback<UserProfile> callback) {
        if (callback == null) {
            RLog.e(TAG, "getMyUserProfile error,callback is null");
        } else {
            LibManagerProvider.execute(new LibManagerProvider.DefaultInfoManagerAction(callback) { // from class: io.rong.imlib.UserManagerImpl.7
                @Override // io.rong.imlib.LibManagerProvider.InfoManagerAction
                void onInfoManagerEnabled(IHandler iHandler) throws Exception {
                    iHandler.getMyUserProfile(new ChannelClientImpl.ResultCallback(callback));
                }
            }, new LibParamsVerify.Task[0]);
        }
    }

    @Override // io.rong.imlib.internal.manager.UserManager
    public void updateMyUserProfileVisibility(final UserProfileVisibility visibility, final IRongCoreCallback.ResultCallback<Boolean> callback) {
        LibManagerProvider.execute(new LibManagerProvider.DefaultInfoManagerAction(callback) { // from class: io.rong.imlib.UserManagerImpl.8
            @Override // io.rong.imlib.LibManagerProvider.InfoManagerAction
            void onInfoManagerEnabled(IHandler iHandler) throws Exception {
                iHandler.updateMyUserProfileVisibility(visibility.getValue(), new ChannelClientImpl.BooleanCallback((IRongCoreCallback.ResultCallback<Boolean>) callback));
            }
        }, new LibParamsVerify.Task() { // from class: io.rong.imlib.UserManagerImpl$$ExternalSyntheticLambda2
            @Override // io.rong.imlib.LibParamsVerify.Task
            public final IRongCoreEnum.CoreErrorCode verify() {
                return LibParamsVerify.checkEnum(visibility, UserProfileVisibility.class);
            }
        });
    }

    @Override // io.rong.imlib.internal.manager.UserManager
    public void getMyUserProfileVisibility(final IRongCoreCallback.ResultCallback<UserProfileVisibility> callback) {
        if (callback == null) {
            RLog.e(TAG, "getMyUserProfileVisibility error,callback is null");
        } else {
            LibManagerProvider.execute(new LibManagerProvider.DefaultInfoManagerAction(callback) { // from class: io.rong.imlib.UserManagerImpl.9
                @Override // io.rong.imlib.LibManagerProvider.InfoManagerAction
                void onInfoManagerEnabled(IHandler iHandler) throws Exception {
                    iHandler.getMyUserProfileVisibility(new ChannelClientImpl.IntegerCallback(new IRongCoreCallback.ResultCallback<Integer>() { // from class: io.rong.imlib.UserManagerImpl.9.1
                        @Override // io.rong.imlib.IRongCoreCallback.ResultCallback
                        public void onSuccess(Integer integer) {
                            callback.onCallback(UserProfileVisibility.valueOf(integer.intValue()));
                        }

                        @Override // io.rong.imlib.IRongCoreCallback.ResultCallback
                        public void onError(IRongCoreEnum.CoreErrorCode e) {
                            callback.onFail(e);
                        }
                    }));
                }
            }, new LibParamsVerify.Task[0]);
        }
    }

    @Override // io.rong.imlib.internal.manager.UserManager
    public void searchUserProfileByUniqueId(final String uniqueId, final IRongCoreCallback.ResultCallback<UserProfile> callback) {
        if (callback == null) {
            RLog.e(TAG, "searchUserProfileByUniqueId error,callback is null");
        } else {
            LibManagerProvider.execute(new LibManagerProvider.DefaultInfoManagerAction(callback) { // from class: io.rong.imlib.UserManagerImpl.10
                @Override // io.rong.imlib.LibManagerProvider.InfoManagerAction
                void onInfoManagerEnabled(IHandler iHandler) throws Exception {
                    iHandler.searchUserProfileByUniqueId(uniqueId, new ChannelClientImpl.ResultCallback(callback));
                }
            }, new LibParamsVerify.Task() { // from class: io.rong.imlib.UserManagerImpl$$ExternalSyntheticLambda0
                @Override // io.rong.imlib.LibParamsVerify.Task
                public final IRongCoreEnum.CoreErrorCode verify() {
                    return LibParamsVerify.checkUniqueIdInvalid(uniqueId);
                }
            });
        }
    }

    @Override // io.rong.imlib.internal.manager.UserManager
    public void getSubscribeUsersOnlineStatus(final List<String> userIds, final IRongCoreCallback.ResultCallback<List<SubscribeUserOnlineStatus>> callback) {
        if (callback == null) {
            RLog.e(TAG, "getSubscribeUsersOnlineStatus error,callback is null");
        } else {
            LibManagerProvider.execute(new LibManagerProvider.DefaultInfoManagerAction(callback) { // from class: io.rong.imlib.UserManagerImpl.11
                @Override // io.rong.imlib.LibManagerProvider.InfoManagerAction
                void onInfoManagerEnabled(IHandler iHandler) throws Exception {
                    iHandler.getSubscribeUsersOnlineStatus(userIds, new ChannelClientImpl.ProgressResultCallback<SubscribeUserOnlineStatus>(callback) { // from class: io.rong.imlib.UserManagerImpl.11.1
                        @Override // io.rong.imlib.ChannelClientImpl.ProgressResultCallback, io.rong.imlib.IProgressResultCallback
                        public void onComplete() {
                            if (getCallback() != null) {
                                getCallback().onCallback(getResult());
                            }
                        }
                    });
                }
            }, new LibParamsVerify.Task() { // from class: io.rong.imlib.UserManagerImpl$$ExternalSyntheticLambda3
                @Override // io.rong.imlib.LibParamsVerify.Task
                public final IRongCoreEnum.CoreErrorCode verify() {
                    return LibParamsVerify.checkUserIds(userIds, 200);
                }
            });
        }
    }
}
