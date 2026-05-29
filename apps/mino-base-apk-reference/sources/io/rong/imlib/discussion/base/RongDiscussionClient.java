package io.rong.imlib.discussion.base;

import android.os.RemoteException;
import android.text.TextUtils;
import io.rong.common.rlog.RLog;
import io.rong.imlib.IResultCallback;
import io.rong.imlib.IRongCoreCallback;
import io.rong.imlib.IRongCoreEnum;
import io.rong.imlib.common.ExecutorFactory;
import io.rong.imlib.discussion.model.Discussion;
import io.rong.imlib.ipc.IpcCallbackProxy;
import io.rong.imlib.model.RemoteModelWrap;
import java.util.List;

/* loaded from: classes2.dex */
public class RongDiscussionClient {
    private static final String TAG = "RongDiscussionClient";

    public static abstract class CreateDiscussionCallback extends IRongCoreCallback.ResultCallback<String> {
    }

    private static class SingletonHolder {
        static RongDiscussionClient sInstance = new RongDiscussionClient();

        private SingletonHolder() {
        }
    }

    public static RongDiscussionClient getInstance() {
        return SingletonHolder.sInstance;
    }

    public void getDiscussion(final String discussionId, final IRongCoreCallback.ResultCallback<Discussion> callback) {
        if (TextUtils.isEmpty(discussionId)) {
            RLog.e(TAG, "the discussionId can't be empty!");
            if (callback != null) {
                callback.onError(IRongCoreEnum.CoreErrorCode.PARAMETER_ERROR);
                return;
            }
            return;
        }
        final IpcCallbackProxy ipcCallbackProxy = new IpcCallbackProxy(callback);
        ExecutorFactory.getInstance().getWorkExecutor().execute(new Runnable() { // from class: io.rong.imlib.discussion.base.RongDiscussionClient.1
            /* JADX WARN: Multi-variable type inference failed */
            @Override // java.lang.Runnable
            public void run() {
                try {
                    DiscussionHelper.getInstance().getDiscussion(discussionId, new IResultCallback.Stub() { // from class: io.rong.imlib.discussion.base.RongDiscussionClient.1.1
                        /* JADX WARN: Multi-variable type inference failed */
                        @Override // io.rong.imlib.IResultCallback
                        public void onComplete(final RemoteModelWrap model) throws RemoteException {
                            if (ipcCallbackProxy.callback != 0) {
                                if (model != null && model.getContent() != null && (model.getContent() instanceof Discussion)) {
                                    ((IRongCoreCallback.ResultCallback) ipcCallbackProxy.callback).onCallback((Discussion) model.getContent());
                                } else {
                                    ((IRongCoreCallback.ResultCallback) ipcCallbackProxy.callback).onCallback(null);
                                }
                                ipcCallbackProxy.callback = null;
                            }
                        }

                        /* JADX WARN: Multi-variable type inference failed */
                        @Override // io.rong.imlib.IResultCallback
                        public void onFailure(final int errorCode) throws RemoteException {
                            if (ipcCallbackProxy.callback != 0) {
                                ((IRongCoreCallback.ResultCallback) ipcCallbackProxy.callback).onFail(IRongCoreEnum.CoreErrorCode.valueOf(errorCode));
                                ipcCallbackProxy.callback = null;
                            }
                        }
                    });
                } catch (Exception e) {
                    RLog.e(RongDiscussionClient.TAG, MethodKey.Method_GetDiscussion, e);
                    if (ipcCallbackProxy.callback != 0) {
                        ((IRongCoreCallback.ResultCallback) ipcCallbackProxy.callback).onFail(IRongCoreEnum.CoreErrorCode.IPC_DISCONNECT);
                        ipcCallbackProxy.callback = null;
                    }
                }
            }
        });
    }

    public void createDiscussion(final String name, final List<String> userIdList, final CreateDiscussionCallback callback) {
        if (TextUtils.isEmpty(name) || userIdList == null || userIdList.size() == 0) {
            RLog.e(TAG, "name or userIdList is null");
            if (callback != null) {
                callback.onError(IRongCoreEnum.CoreErrorCode.PARAMETER_ERROR);
                return;
            }
            return;
        }
        final IpcCallbackProxy ipcCallbackProxy = new IpcCallbackProxy(callback);
        ExecutorFactory.getInstance().getWorkExecutor().execute(new Runnable() { // from class: io.rong.imlib.discussion.base.RongDiscussionClient.2
            /* JADX WARN: Multi-variable type inference failed */
            @Override // java.lang.Runnable
            public void run() {
                try {
                    String strSubstring = name;
                    if (!TextUtils.isEmpty(strSubstring) && name.length() > 40) {
                        strSubstring = name.substring(0, 39);
                    }
                    DiscussionHelper.getInstance().createDiscussion(strSubstring, userIdList, new IResultCallback.Stub() { // from class: io.rong.imlib.discussion.base.RongDiscussionClient.2.1
                        /* JADX WARN: Multi-variable type inference failed */
                        @Override // io.rong.imlib.IResultCallback
                        public void onComplete(final RemoteModelWrap model) throws RemoteException {
                            if (ipcCallbackProxy.callback != 0) {
                                if (model != null && model.getContent() != null && (model.getContent() instanceof Discussion)) {
                                    ((CreateDiscussionCallback) ipcCallbackProxy.callback).onCallback(((Discussion) model.getContent()).getId());
                                } else {
                                    ((CreateDiscussionCallback) ipcCallbackProxy.callback).onCallback(null);
                                }
                                ipcCallbackProxy.callback = null;
                            }
                        }

                        /* JADX WARN: Multi-variable type inference failed */
                        @Override // io.rong.imlib.IResultCallback
                        public void onFailure(final int errorCode) throws RemoteException {
                            if (ipcCallbackProxy.callback != 0) {
                                ((CreateDiscussionCallback) ipcCallbackProxy.callback).onFail(errorCode);
                                ipcCallbackProxy.callback = null;
                            }
                        }
                    });
                } catch (Exception unused) {
                    if (ipcCallbackProxy.callback != 0) {
                        ((CreateDiscussionCallback) ipcCallbackProxy.callback).onFail(IRongCoreEnum.CoreErrorCode.IPC_DISCONNECT);
                        ipcCallbackProxy.callback = null;
                    }
                }
            }
        });
    }

    public void setDiscussionName(final String discussionId, final String name, final IRongCoreCallback.OperationCallback callback) {
        if (TextUtils.isEmpty(discussionId) || TextUtils.isEmpty(name)) {
            RLog.e(TAG, "discussionId or name is null");
            if (callback != null) {
                callback.onError(IRongCoreEnum.CoreErrorCode.PARAMETER_ERROR);
                return;
            }
            return;
        }
        final IpcCallbackProxy ipcCallbackProxy = new IpcCallbackProxy(callback);
        ExecutorFactory.getInstance().getWorkExecutor().execute(new Runnable() { // from class: io.rong.imlib.discussion.base.RongDiscussionClient.3
            /* JADX WARN: Multi-variable type inference failed */
            @Override // java.lang.Runnable
            public void run() {
                try {
                    String strSubstring = name;
                    if (!TextUtils.isEmpty(strSubstring) && name.length() > 40) {
                        strSubstring = name.substring(0, 39);
                    }
                    DiscussionHelper.getInstance().setDiscussionName(discussionId, strSubstring, new IRongCoreCallback.DefaultOperationCallback((IpcCallbackProxy<IRongCoreCallback.OperationCallback>) ipcCallbackProxy));
                } catch (Exception e) {
                    RLog.e(RongDiscussionClient.TAG, MethodKey.Method_SetDiscussionName, e);
                    if (ipcCallbackProxy.callback != 0) {
                        ((IRongCoreCallback.OperationCallback) ipcCallbackProxy.callback).onFail(IRongCoreEnum.CoreErrorCode.IPC_DISCONNECT);
                        ipcCallbackProxy.callback = null;
                    }
                }
            }
        });
    }

    public void addMemberToDiscussion(final String discussionId, final List<String> userIdList, final IRongCoreCallback.OperationCallback callback) {
        if (TextUtils.isEmpty(discussionId) || userIdList == null || userIdList.size() == 0) {
            RLog.e(TAG, "discussionId or userIdList is null");
            if (callback != null) {
                callback.onError(IRongCoreEnum.CoreErrorCode.PARAMETER_ERROR);
                return;
            }
            return;
        }
        final IpcCallbackProxy ipcCallbackProxy = new IpcCallbackProxy(callback);
        ExecutorFactory.getInstance().getWorkExecutor().execute(new Runnable() { // from class: io.rong.imlib.discussion.base.RongDiscussionClient.4
            /* JADX WARN: Multi-variable type inference failed */
            @Override // java.lang.Runnable
            public void run() {
                try {
                    DiscussionHelper.getInstance().addMemberToDiscussion(discussionId, userIdList, new IRongCoreCallback.DefaultOperationCallback((IpcCallbackProxy<IRongCoreCallback.OperationCallback>) ipcCallbackProxy));
                } catch (Exception unused) {
                    if (ipcCallbackProxy.callback != 0) {
                        ((IRongCoreCallback.OperationCallback) ipcCallbackProxy.callback).onFail(IRongCoreEnum.CoreErrorCode.IPC_DISCONNECT);
                        ipcCallbackProxy.callback = null;
                    }
                }
            }
        });
    }

    public void quitDiscussion(final String discussionId, final IRongCoreCallback.OperationCallback callback) {
        if (TextUtils.isEmpty(discussionId)) {
            RLog.e(TAG, "discussionId is null");
            if (callback != null) {
                callback.onError(IRongCoreEnum.CoreErrorCode.PARAMETER_ERROR);
                return;
            }
            return;
        }
        final IpcCallbackProxy ipcCallbackProxy = new IpcCallbackProxy(callback);
        ExecutorFactory.getInstance().getWorkExecutor().execute(new Runnable() { // from class: io.rong.imlib.discussion.base.RongDiscussionClient.5
            /* JADX WARN: Multi-variable type inference failed */
            @Override // java.lang.Runnable
            public void run() {
                try {
                    DiscussionHelper.getInstance().quitDiscussion(discussionId, new IRongCoreCallback.DefaultOperationCallback((IpcCallbackProxy<IRongCoreCallback.OperationCallback>) ipcCallbackProxy));
                } catch (Exception e) {
                    RLog.e(RongDiscussionClient.TAG, MethodKey.Method_QuitDiscussion, e);
                    if (ipcCallbackProxy.callback != 0) {
                        ((IRongCoreCallback.OperationCallback) ipcCallbackProxy.callback).onFail(IRongCoreEnum.CoreErrorCode.IPC_DISCONNECT);
                        ipcCallbackProxy.callback = null;
                    }
                }
            }
        });
    }

    public void removeMemberFromDiscussion(final String discussionId, final String userId, final IRongCoreCallback.OperationCallback callback) {
        if (TextUtils.isEmpty(discussionId) || TextUtils.isEmpty(userId)) {
            RLog.e(TAG, "discussionId or userId is null");
            if (callback != null) {
                callback.onError(IRongCoreEnum.CoreErrorCode.PARAMETER_ERROR);
                return;
            }
            return;
        }
        final IpcCallbackProxy ipcCallbackProxy = new IpcCallbackProxy(callback);
        ExecutorFactory.getInstance().getWorkExecutor().execute(new Runnable() { // from class: io.rong.imlib.discussion.base.RongDiscussionClient.6
            /* JADX WARN: Multi-variable type inference failed */
            @Override // java.lang.Runnable
            public void run() {
                try {
                    DiscussionHelper.getInstance().removeDiscussionMember(discussionId, userId, new IRongCoreCallback.DefaultOperationCallback((IpcCallbackProxy<IRongCoreCallback.OperationCallback>) ipcCallbackProxy));
                } catch (Exception e) {
                    RLog.e(RongDiscussionClient.TAG, "removeMemberFromDiscussion", e);
                    if (ipcCallbackProxy.callback != 0) {
                        ((IRongCoreCallback.OperationCallback) ipcCallbackProxy.callback).onFail(IRongCoreEnum.CoreErrorCode.IPC_DISCONNECT);
                        ipcCallbackProxy.callback = null;
                    }
                }
            }
        });
    }

    public void setDiscussionInviteStatus(final String discussionId, final DiscussionInviteStatus status, final IRongCoreCallback.OperationCallback callback) {
        if (TextUtils.isEmpty(discussionId) || status == null) {
            RLog.e(TAG, "Parameter is error!");
            if (callback != null) {
                callback.onError(IRongCoreEnum.CoreErrorCode.PARAMETER_ERROR);
                return;
            }
            return;
        }
        final IpcCallbackProxy ipcCallbackProxy = new IpcCallbackProxy(callback);
        ExecutorFactory.getInstance().getWorkExecutor().execute(new Runnable() { // from class: io.rong.imlib.discussion.base.RongDiscussionClient.7
            /* JADX WARN: Multi-variable type inference failed */
            @Override // java.lang.Runnable
            public void run() {
                try {
                    DiscussionHelper.getInstance().setDiscussionInviteStatus(discussionId, status.getValue(), new IRongCoreCallback.DefaultOperationCallback((IpcCallbackProxy<IRongCoreCallback.OperationCallback>) ipcCallbackProxy));
                } catch (Exception e) {
                    RLog.e(RongDiscussionClient.TAG, MethodKey.Method_SetDiscussionInviteStatus, e);
                    if (ipcCallbackProxy.callback != 0) {
                        ((IRongCoreCallback.OperationCallback) ipcCallbackProxy.callback).onFail(IRongCoreEnum.CoreErrorCode.IPC_DISCONNECT);
                        ipcCallbackProxy.callback = null;
                    }
                }
            }
        });
    }

    public enum DiscussionInviteStatus {
        CLOSED(1),
        OPENED(0);

        private int value;

        DiscussionInviteStatus(int value) {
            this.value = value;
        }

        public int getValue() {
            return this.value;
        }

        public static DiscussionInviteStatus setValue(int code) {
            for (DiscussionInviteStatus discussionInviteStatus : values()) {
                if (code == discussionInviteStatus.getValue()) {
                    return discussionInviteStatus;
                }
            }
            return OPENED;
        }
    }
}
