package io.rong.imlib;

import io.rong.common.SystemUtils;
import io.rong.common.rlog.RLog;
import io.rong.imlib.ChannelClientImpl;
import io.rong.imlib.IRongCoreCallback;
import io.rong.imlib.IRongCoreEnum;
import io.rong.imlib.LibManagerProvider;
import io.rong.imlib.LibParamsVerify;
import io.rong.imlib.internal.manager.FriendManager;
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

/* loaded from: classes2.dex */
class FriendManagerImpl implements FriendManager {
    private static final String TAG = "FriendManagerImpl";

    FriendManagerImpl() {
    }

    @Override // io.rong.imlib.internal.manager.FriendManager
    public void addFriend(final String userId, final DirectionType directionType, final String extra, final IRongCoreCallback.ResultCallback<IRongCoreEnum.CoreErrorCode> callback) {
        LibManagerProvider.execute(new LibManagerProvider.DefaultInfoManagerAction(callback) { // from class: io.rong.imlib.FriendManagerImpl.1
            @Override // io.rong.imlib.LibManagerProvider.InfoManagerAction
            void onInfoManagerEnabled(IHandler iHandler) throws Exception {
                iHandler.addFriend(userId, directionType.getValue(), extra, new IRongCoreCallback.DefaultOperationCallbackEx((IRongCoreCallback.ResultCallback<IRongCoreEnum.CoreErrorCode>) callback));
            }
        }, new LibParamsVerify.Task() { // from class: io.rong.imlib.FriendManagerImpl$$ExternalSyntheticLambda0
            @Override // io.rong.imlib.LibParamsVerify.Task
            public final IRongCoreEnum.CoreErrorCode verify() {
                return LibParamsVerify.checkUserId(userId);
            }
        }, new LibParamsVerify.Task() { // from class: io.rong.imlib.FriendManagerImpl$$ExternalSyntheticLambda11
            @Override // io.rong.imlib.LibParamsVerify.Task
            public final IRongCoreEnum.CoreErrorCode verify() {
                return LibParamsVerify.checkEnum(directionType, DirectionType.class);
            }
        }, new LibParamsVerify.Task() { // from class: io.rong.imlib.FriendManagerImpl$$ExternalSyntheticLambda13
            @Override // io.rong.imlib.LibParamsVerify.Task
            public final IRongCoreEnum.CoreErrorCode verify() {
                return LibParamsVerify.checkExtra(extra, true);
            }
        });
    }

    @Override // io.rong.imlib.internal.manager.FriendManager
    public void deleteFriends(final List<String> userIds, final DirectionType directionType, final IRongCoreCallback.OperationCallback callback) {
        LibManagerProvider.execute(new LibManagerProvider.DefaultInfoManagerAction(callback) { // from class: io.rong.imlib.FriendManagerImpl.2
            @Override // io.rong.imlib.LibManagerProvider.InfoManagerAction
            void onInfoManagerEnabled(IHandler iHandler) throws Exception {
                iHandler.deleteFriends(userIds, directionType.getValue(), new IRongCoreCallback.DefaultOperationCallback(callback));
            }
        }, new LibParamsVerify.Task() { // from class: io.rong.imlib.FriendManagerImpl$$ExternalSyntheticLambda18
            @Override // io.rong.imlib.LibParamsVerify.Task
            public final IRongCoreEnum.CoreErrorCode verify() {
                return LibParamsVerify.checkUserIds(userIds, 100);
            }
        }, new LibParamsVerify.Task() { // from class: io.rong.imlib.FriendManagerImpl$$ExternalSyntheticLambda19
            @Override // io.rong.imlib.LibParamsVerify.Task
            public final IRongCoreEnum.CoreErrorCode verify() {
                return LibParamsVerify.checkEnum(directionType, DirectionType.class);
            }
        });
    }

    @Override // io.rong.imlib.internal.manager.FriendManager
    public void acceptFriendApplication(final String userId, final IRongCoreCallback.OperationCallback callback) {
        LibManagerProvider.execute(new LibManagerProvider.DefaultInfoManagerAction(callback) { // from class: io.rong.imlib.FriendManagerImpl.3
            @Override // io.rong.imlib.LibManagerProvider.InfoManagerAction
            void onInfoManagerEnabled(IHandler iHandler) throws Exception {
                iHandler.handleFriendApplication(userId, "", true, new IRongCoreCallback.DefaultOperationCallback(callback));
            }
        }, new LibParamsVerify.Task() { // from class: io.rong.imlib.FriendManagerImpl$$ExternalSyntheticLambda8
            @Override // io.rong.imlib.LibParamsVerify.Task
            public final IRongCoreEnum.CoreErrorCode verify() {
                return LibParamsVerify.checkUserId(userId);
            }
        });
    }

    @Override // io.rong.imlib.internal.manager.FriendManager
    public void refuseFriendApplication(final String userId, final String reason, final IRongCoreCallback.OperationCallback callback) {
        LibManagerProvider.execute(new LibManagerProvider.DefaultInfoManagerAction(callback) { // from class: io.rong.imlib.FriendManagerImpl.4
            @Override // io.rong.imlib.LibManagerProvider.InfoManagerAction
            void onInfoManagerEnabled(IHandler iHandler) throws Exception {
                iHandler.handleFriendApplication(userId, reason, false, new IRongCoreCallback.DefaultOperationCallback(callback));
            }
        }, new LibParamsVerify.Task() { // from class: io.rong.imlib.FriendManagerImpl$$ExternalSyntheticLambda16
            @Override // io.rong.imlib.LibParamsVerify.Task
            public final IRongCoreEnum.CoreErrorCode verify() {
                return LibParamsVerify.checkUserId(userId);
            }
        }, new LibParamsVerify.Task() { // from class: io.rong.imlib.FriendManagerImpl$$ExternalSyntheticLambda17
            @Override // io.rong.imlib.LibParamsVerify.Task
            public final IRongCoreEnum.CoreErrorCode verify() {
                return LibParamsVerify.checkReason(reason, 128);
            }
        });
    }

    @Override // io.rong.imlib.internal.manager.FriendManager
    public void setFriendInfo(final String userId, final String remark, final Map<String, String> extProfile, final IRongCoreCallback.DefaultExamineCallback callback) {
        LibManagerProvider.execute(new LibManagerProvider.DefaultInfoManagerAction(callback) { // from class: io.rong.imlib.FriendManagerImpl.5
            @Override // io.rong.imlib.LibManagerProvider.InfoManagerAction
            void onInfoManagerEnabled(IHandler iHandler) throws Exception {
                iHandler.setFriendInfo(userId, remark, extProfile, callback);
            }
        }, new LibParamsVerify.Task() { // from class: io.rong.imlib.FriendManagerImpl$$ExternalSyntheticLambda14
            @Override // io.rong.imlib.LibParamsVerify.Task
            public final IRongCoreEnum.CoreErrorCode verify() {
                return LibParamsVerify.checkUserId(userId);
            }
        }, new LibParamsVerify.Task() { // from class: io.rong.imlib.FriendManagerImpl$$ExternalSyntheticLambda15
            @Override // io.rong.imlib.LibParamsVerify.Task
            public final IRongCoreEnum.CoreErrorCode verify() {
                return LibParamsVerify.checkRemark(remark);
            }
        });
    }

    @Override // io.rong.imlib.internal.manager.FriendManager
    public void checkFriends(final List<String> userIds, final DirectionType directionType, final IRongCoreCallback.ResultCallback<List<FriendRelationInfo>> callback) {
        if (callback == null) {
            RLog.e(TAG, "checkFriends error,callback is null");
        } else {
            LibManagerProvider.execute(new LibManagerProvider.DefaultInfoManagerAction(callback) { // from class: io.rong.imlib.FriendManagerImpl.6
                @Override // io.rong.imlib.LibManagerProvider.InfoManagerAction
                void onInfoManagerEnabled(IHandler iHandler) throws Exception {
                    iHandler.checkFriends(userIds, directionType.getValue(), new ChannelClientImpl.ProgressResultCallback(callback));
                }
            }, new LibParamsVerify.Task() { // from class: io.rong.imlib.FriendManagerImpl$$ExternalSyntheticLambda4
                @Override // io.rong.imlib.LibParamsVerify.Task
                public final IRongCoreEnum.CoreErrorCode verify() {
                    return LibParamsVerify.checkUserIds(userIds, 20);
                }
            }, new LibParamsVerify.Task() { // from class: io.rong.imlib.FriendManagerImpl$$ExternalSyntheticLambda5
                @Override // io.rong.imlib.LibParamsVerify.Task
                public final IRongCoreEnum.CoreErrorCode verify() {
                    return LibParamsVerify.checkEnum(directionType, DirectionType.class);
                }
            });
        }
    }

    @Override // io.rong.imlib.internal.manager.FriendManager
    public void getFriends(final QueryFriendsDirectionType type, final IRongCoreCallback.ResultCallback<List<FriendInfo>> callback) {
        if (callback == null) {
            RLog.e(TAG, "getFriends error,callback is null");
        } else {
            LibManagerProvider.execute(new LibManagerProvider.DefaultInfoManagerAction(callback) { // from class: io.rong.imlib.FriendManagerImpl.7
                @Override // io.rong.imlib.LibManagerProvider.InfoManagerAction
                void onInfoManagerEnabled(IHandler iHandler) throws Exception {
                    iHandler.getFriends(type.getValue(), new ChannelClientImpl.ProgressResultCallback(callback));
                }
            }, new LibParamsVerify.Task() { // from class: io.rong.imlib.FriendManagerImpl$$ExternalSyntheticLambda10
                @Override // io.rong.imlib.LibParamsVerify.Task
                public final IRongCoreEnum.CoreErrorCode verify() {
                    return LibParamsVerify.checkEnum(type, QueryFriendsDirectionType.class);
                }
            });
        }
    }

    @Override // io.rong.imlib.internal.manager.FriendManager
    public void getFriendApplications(final PagingQueryOption option, final FriendApplicationType[] types, final FriendApplicationStatus[] status, final IRongCoreCallback.PageResultCallback<FriendApplicationInfo> callback) {
        if (callback == null) {
            RLog.e(TAG, "getFriendApplications error,callback is null");
        } else {
            LibManagerProvider.execute(new LibManagerProvider.DefaultInfoManagerAction(callback) { // from class: io.rong.imlib.FriendManagerImpl.8
                @Override // io.rong.imlib.LibManagerProvider.InfoManagerAction
                void onInfoManagerEnabled(IHandler iHandler) throws Exception {
                    iHandler.getFriendApplications(FriendApplicationType.valueArray(types), SystemUtils.enumArrayToOrdinalArray(status), option, new IRongCoreCallback.DefaultPageResultCallback(callback));
                }
            }, new LibParamsVerify.Task() { // from class: io.rong.imlib.FriendManagerImpl$$ExternalSyntheticLambda1
                @Override // io.rong.imlib.LibParamsVerify.Task
                public final IRongCoreEnum.CoreErrorCode verify() {
                    return LibParamsVerify.checkPagingQueryOption(option, 100);
                }
            }, new LibParamsVerify.Task() { // from class: io.rong.imlib.FriendManagerImpl$$ExternalSyntheticLambda2
                @Override // io.rong.imlib.LibParamsVerify.Task
                public final IRongCoreEnum.CoreErrorCode verify() {
                    return LibParamsVerify.checkEnums(types, FriendApplicationType.class);
                }
            }, new LibParamsVerify.Task() { // from class: io.rong.imlib.FriendManagerImpl$$ExternalSyntheticLambda3
                @Override // io.rong.imlib.LibParamsVerify.Task
                public final IRongCoreEnum.CoreErrorCode verify() {
                    return LibParamsVerify.checkEnums(status, FriendApplicationStatus.class);
                }
            });
        }
    }

    @Override // io.rong.imlib.internal.manager.FriendManager
    public void deleteFriendApplication(final String userId, final FriendApplicationType type, final IRongCoreCallback.OperationCallback callback) {
        LibManagerProvider.execute(new LibManagerProvider.DefaultInfoManagerAction(callback) { // from class: io.rong.imlib.FriendManagerImpl.9
            @Override // io.rong.imlib.LibManagerProvider.InfoManagerAction
            void onInfoManagerEnabled(IHandler iHandler) throws Exception {
                iHandler.deleteFriendApplication(userId, type.getValue(), new IRongCoreCallback.DefaultOperationCallback(callback));
            }
        }, new LibParamsVerify.Task() { // from class: io.rong.imlib.FriendManagerImpl$$ExternalSyntheticLambda6
            @Override // io.rong.imlib.LibParamsVerify.Task
            public final IRongCoreEnum.CoreErrorCode verify() {
                return LibParamsVerify.checkUserId(userId);
            }
        }, new LibParamsVerify.Task() { // from class: io.rong.imlib.FriendManagerImpl$$ExternalSyntheticLambda7
            @Override // io.rong.imlib.LibParamsVerify.Task
            public final IRongCoreEnum.CoreErrorCode verify() {
                return LibParamsVerify.checkEnum(type, FriendApplicationType.class);
            }
        });
    }

    @Override // io.rong.imlib.internal.manager.FriendManager
    public void getFriendsInfo(final List<String> userIds, final IRongCoreCallback.ResultCallback<List<FriendInfo>> callback) {
        if (callback == null) {
            RLog.e(TAG, "getFriendsInfo error,callback is null");
        } else {
            LibManagerProvider.execute(new LibManagerProvider.DefaultInfoManagerAction(callback) { // from class: io.rong.imlib.FriendManagerImpl.10
                @Override // io.rong.imlib.LibManagerProvider.InfoManagerAction
                void onInfoManagerEnabled(IHandler iHandler) throws Exception {
                    iHandler.getFriendsInfo(userIds, new ChannelClientImpl.ProgressResultCallback(callback));
                }
            }, new LibParamsVerify.Task() { // from class: io.rong.imlib.FriendManagerImpl$$ExternalSyntheticLambda20
                @Override // io.rong.imlib.LibParamsVerify.Task
                public final IRongCoreEnum.CoreErrorCode verify() {
                    return LibParamsVerify.checkUserIds(userIds, 100);
                }
            });
        }
    }

    @Override // io.rong.imlib.internal.manager.FriendManager
    public void searchFriendsInfo(final String name, final IRongCoreCallback.ResultCallback<List<FriendInfo>> callback) {
        if (callback == null) {
            RLog.e(TAG, "searchFriendsInfo error,callback is null");
        } else {
            LibManagerProvider.execute(new LibManagerProvider.DefaultInfoManagerAction(callback) { // from class: io.rong.imlib.FriendManagerImpl.11
                @Override // io.rong.imlib.LibManagerProvider.InfoManagerAction
                void onInfoManagerEnabled(IHandler iHandler) throws Exception {
                    iHandler.searchFriendsInfo(name, new ChannelClientImpl.ProgressResultCallback(callback));
                }
            }, new LibParamsVerify.Task() { // from class: io.rong.imlib.FriendManagerImpl$$ExternalSyntheticLambda9
                @Override // io.rong.imlib.LibParamsVerify.Task
                public final IRongCoreEnum.CoreErrorCode verify() {
                    return LibParamsVerify.checkNickname(name, false);
                }
            });
        }
    }

    @Override // io.rong.imlib.internal.manager.FriendManager
    public void setFriendAddPermission(final FriendAddPermission permission, final IRongCoreCallback.OperationCallback callback) {
        LibManagerProvider.execute(new LibManagerProvider.DefaultInfoManagerAction(callback) { // from class: io.rong.imlib.FriendManagerImpl.12
            @Override // io.rong.imlib.LibManagerProvider.InfoManagerAction
            void onInfoManagerEnabled(IHandler iHandler) throws Exception {
                iHandler.setFriendAddPermission(permission.getValue(), new IRongCoreCallback.DefaultOperationCallback(callback));
            }
        }, new LibParamsVerify.Task() { // from class: io.rong.imlib.FriendManagerImpl$$ExternalSyntheticLambda12
            @Override // io.rong.imlib.LibParamsVerify.Task
            public final IRongCoreEnum.CoreErrorCode verify() {
                return LibParamsVerify.checkEnum(permission, FriendAddPermission.class);
            }
        });
    }

    @Override // io.rong.imlib.internal.manager.FriendManager
    public void getFriendAddPermission(final IRongCoreCallback.ResultCallback<FriendAddPermission> callback) {
        if (callback == null) {
            RLog.e(TAG, "getAddFriendPermission error,callback is null");
        } else {
            LibManagerProvider.execute(new LibManagerProvider.DefaultInfoManagerAction(callback) { // from class: io.rong.imlib.FriendManagerImpl.13
                @Override // io.rong.imlib.LibManagerProvider.InfoManagerAction
                void onInfoManagerEnabled(IHandler iHandler) throws Exception {
                    iHandler.getFriendAddPermission(new ChannelClientImpl.IntegerCallback(new IRongCoreCallback.ResultCallback<Integer>() { // from class: io.rong.imlib.FriendManagerImpl.13.1
                        @Override // io.rong.imlib.IRongCoreCallback.ResultCallback
                        public void onSuccess(Integer val) {
                            callback.onSuccess(FriendAddPermission.valueOf(val.intValue()));
                        }

                        @Override // io.rong.imlib.IRongCoreCallback.ResultCallback
                        public void onError(IRongCoreEnum.CoreErrorCode e) {
                            callback.onError(e);
                        }
                    }));
                }
            }, new LibParamsVerify.Task[0]);
        }
    }
}
