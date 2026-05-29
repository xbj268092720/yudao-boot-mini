package io.rong.imlib;

import io.rong.common.rlog.RLog;
import io.rong.imlib.IRongCoreCallback;
import io.rong.imlib.IRongCoreEnum;
import io.rong.imlib.LibParamsVerify;
import io.rong.imlib.internal.manager.FriendManager;
import io.rong.imlib.internal.manager.GroupManager;
import io.rong.imlib.internal.manager.RobotManager;
import io.rong.imlib.internal.manager.UserManager;
import java.util.Collections;

/* loaded from: classes2.dex */
class LibManagerProvider {
    private volatile FriendManager friendManager;
    private volatile GroupManager groupManager;
    private volatile RobotManager robotManager;
    private volatile UserManager userManager;

    private LibManagerProvider() {
    }

    private static class Holder {
        private static final LibManagerProvider INSTANCE = new LibManagerProvider();

        private Holder() {
        }
    }

    static LibManagerProvider getInstance() {
        return Holder.INSTANCE;
    }

    UserManager getUserManager() {
        if (this.userManager == null) {
            synchronized (LibManagerProvider.class) {
                if (this.userManager == null) {
                    this.userManager = new UserManagerImpl();
                }
            }
        }
        return this.userManager;
    }

    GroupManager getGroupManager() {
        if (this.groupManager == null) {
            synchronized (LibManagerProvider.class) {
                if (this.groupManager == null) {
                    this.groupManager = new GroupManagerImpl();
                }
            }
        }
        return this.groupManager;
    }

    FriendManager getFriendManager() {
        if (this.friendManager == null) {
            synchronized (LibManagerProvider.class) {
                if (this.friendManager == null) {
                    this.friendManager = new FriendManagerImpl();
                }
            }
        }
        return this.friendManager;
    }

    RobotManager getRobotManager() {
        if (this.robotManager == null) {
            synchronized (LibManagerProvider.class) {
                if (this.robotManager == null) {
                    this.robotManager = new RobotManagerImpl();
                }
            }
        }
        return this.robotManager;
    }

    static void execute(DefaultInfoManagerAction action, LibParamsVerify.Task... tasks) {
        if (action == null) {
            return;
        }
        execute(action, action.resultCallback, tasks);
    }

    static void execute(InfoManagerAction action, Object callback, LibParamsVerify.Task... tasks) {
        if (action == null || LibParamsVerify.obtain().addAll(tasks).checkInvalid(callback)) {
            return;
        }
        if (!RongCoreClientImpl.hasInitialized("")) {
            action.onFail(IRongCoreEnum.CoreErrorCode.BIZ_ERROR_CLIENT_NOT_INIT);
        } else {
            RongCoreClientImpl.getInstanceForInterior().runOnWorkThreadForIpc(action);
        }
    }

    static abstract class InfoManagerAction implements IIpcAction {
        abstract void onFail(IRongCoreEnum.CoreErrorCode code);

        abstract void onInfoManagerEnabled(IHandler iHandler) throws Exception;

        InfoManagerAction() {
        }

        @Override // io.rong.imlib.IIpcAction
        public void onAction(IHandler iHandler) throws Exception {
            if (!iHandler.isUserProfileEnabled()) {
                onFail(IRongCoreEnum.CoreErrorCode.RC_USER_PROFILE_SERVICE_UNAVAILABLE);
            } else {
                onInfoManagerEnabled(iHandler);
            }
        }

        @Override // io.rong.imlib.IIpcAction
        public void onIpcError(IRongCoreEnum.CoreErrorCode errorCode) {
            onFail(errorCode);
        }
    }

    static abstract class DefaultInfoManagerAction extends InfoManagerAction {
        private static final String TAG = "InfoManagerAction";
        Object resultCallback;

        public DefaultInfoManagerAction(Object resultCallback) {
            this.resultCallback = resultCallback;
        }

        @Override // io.rong.imlib.LibManagerProvider.InfoManagerAction
        void onFail(IRongCoreEnum.CoreErrorCode code) {
            try {
                Object obj = this.resultCallback;
                if (obj instanceof IRongCoreCallback.PageResultCallback) {
                    ((IRongCoreCallback.PageResultCallback) obj).onFail(code);
                } else if (obj instanceof IRongCoreCallback.OperationCallback) {
                    ((IRongCoreCallback.OperationCallback) obj).onFail(code);
                } else if (obj instanceof IRongCoreCallback.OperationCallbackEx) {
                    ((IRongCoreCallback.OperationCallbackEx) obj).onFail(code, (IRongCoreEnum.CoreErrorCode) "");
                } else if (obj instanceof IRongCoreCallback.ResultCallback) {
                    ((IRongCoreCallback.ResultCallback) obj).onFail(code);
                } else if (obj instanceof IRongCoreCallback.CreateGroupCallback) {
                    ((IRongCoreCallback.CreateGroupCallback) obj).onFail(code, "");
                } else if (obj instanceof IRongCoreCallback.DefaultOperationCallbackEx) {
                    ((IRongCoreCallback.DefaultOperationCallbackEx) obj).onFailure(code.getCode(), "");
                } else if (obj instanceof IRongCoreCallback.DefaultExamineCallback) {
                    ((IRongCoreCallback.DefaultExamineCallback) obj).onFailure(code.getCode(), Collections.emptyList());
                }
            } catch (Exception e) {
                RLog.e(TAG, "onFail", e);
            }
        }
    }
}
