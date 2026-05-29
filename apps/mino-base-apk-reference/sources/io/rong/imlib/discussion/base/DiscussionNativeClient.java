package io.rong.imlib.discussion.base;

import android.os.RemoteException;
import android.text.TextUtils;
import io.rong.common.fwlog.FwLogUtil;
import io.rong.imlib.IOperationCallback;
import io.rong.imlib.IResultCallback;
import io.rong.imlib.NativeClient;
import io.rong.imlib.NativeObject;
import io.rong.imlib.discussion.message.DiscussionNotificationMessage;
import io.rong.imlib.discussion.model.Discussion;
import io.rong.imlib.model.Message;
import io.rong.imlib.model.RemoteModelWrap;
import io.rong.rtslog.RtsLogConst;
import java.util.List;

/* loaded from: classes2.dex */
class DiscussionNativeClient {

    private static class NativeClientHolder {
        private static final DiscussionNativeClient client = new DiscussionNativeClient();

        private NativeClientHolder() {
        }
    }

    DiscussionNativeClient() {
    }

    public static DiscussionNativeClient getInstance() {
        return NativeClientHolder.client;
    }

    public void init(NativeObject nativeObject) {
        initReceiver(nativeObject);
    }

    private void initReceiver(final NativeObject nativeObject) {
        NativeClient.getInstance().setModuleReceiveMessageListener(new NativeClient.OnReceiveMessageListener() { // from class: io.rong.imlib.discussion.base.DiscussionNativeClient.1
            @Override // io.rong.imlib.NativeClient.OnReceiveMessageListener
            public void onOfflineMessageSyncCompleted() {
            }

            @Override // io.rong.imlib.NativeClient.OnReceiveMessageListener
            public void onReceived(Message message, int left, boolean offline, boolean hasMsg, int cmdLeft) {
                if (message.getContent() instanceof DiscussionNotificationMessage) {
                    DiscussionNotificationMessage discussionNotificationMessage = (DiscussionNotificationMessage) message.getContent();
                    if (!NativeClient.getInstance().getCurrentUserId().equals(discussionNotificationMessage.getOperator()) && discussionNotificationMessage.getType() == 4) {
                        String extension = discussionNotificationMessage.getExtension();
                        if (TextUtils.isEmpty(extension)) {
                            return;
                        }
                        for (String str : extension.split(RtsLogConst.COMMA)) {
                            nativeObject.RemoveMemberFromDiscussionSync(message.getTargetId(), str);
                        }
                        return;
                    }
                    nativeObject.GetDiscussionInfo(message.getTargetId(), new NativeObject.DiscussionInfoListener() { // from class: io.rong.imlib.discussion.base.DiscussionNativeClient.1.1
                        @Override // io.rong.imlib.NativeObject.DiscussionInfoListener
                        public void OnError(int status) {
                        }

                        @Override // io.rong.imlib.NativeObject.DiscussionInfoListener
                        public void onReceived(NativeObject.DiscussionInfo info) {
                        }
                    });
                }
            }
        });
    }

    public void getDiscussion(String discussionId, final IResultCallback callback, NativeObject nativeObject) {
        try {
            if (nativeObject == null) {
                throw new RuntimeException("NativeClient has not been initialized yet!");
            }
            if (TextUtils.isEmpty(discussionId)) {
                throw new IllegalArgumentException(" discussionId Parameter exception。");
            }
            NativeObject.DiscussionInfo discussionInfoGetDiscussionInfoSync = nativeObject.GetDiscussionInfoSync(discussionId);
            if (discussionInfoGetDiscussionInfoSync != null) {
                Discussion discussion = new Discussion(discussionInfoGetDiscussionInfoSync);
                if (discussion.getMemberIdList() != null && !discussion.getMemberIdList().isEmpty()) {
                    if (callback != null) {
                        try {
                            callback.onComplete(new RemoteModelWrap(discussion));
                            return;
                        } catch (RemoteException e) {
                            FwLogUtil.handleRemoteException(e, NativeClient.getApplicationContext());
                            return;
                        }
                    }
                    return;
                }
                nativeObject.GetDiscussionInfo(discussionId, new NativeObject.DiscussionInfoListener() { // from class: io.rong.imlib.discussion.base.DiscussionNativeClient.2
                    @Override // io.rong.imlib.NativeObject.DiscussionInfoListener
                    public void onReceived(NativeObject.DiscussionInfo info) {
                        if (callback != null) {
                            try {
                                callback.onComplete(new RemoteModelWrap(new Discussion(info)));
                            } catch (RemoteException e2) {
                                FwLogUtil.handleRemoteException(e2, NativeClient.getApplicationContext());
                            }
                        }
                    }

                    @Override // io.rong.imlib.NativeObject.DiscussionInfoListener
                    public void OnError(int status) {
                        IResultCallback iResultCallback = callback;
                        if (iResultCallback != null) {
                            try {
                                iResultCallback.onFailure(status);
                            } catch (RemoteException e2) {
                                FwLogUtil.handleRemoteException(e2, NativeClient.getApplicationContext());
                            }
                        }
                    }
                });
                return;
            }
            nativeObject.GetDiscussionInfo(discussionId, new NativeObject.DiscussionInfoListener() { // from class: io.rong.imlib.discussion.base.DiscussionNativeClient.3
                @Override // io.rong.imlib.NativeObject.DiscussionInfoListener
                public void onReceived(NativeObject.DiscussionInfo info) {
                    if (callback != null) {
                        try {
                            callback.onComplete(new RemoteModelWrap(new Discussion(info)));
                        } catch (RemoteException e2) {
                            FwLogUtil.handleRemoteException(e2, NativeClient.getApplicationContext());
                        }
                    }
                }

                @Override // io.rong.imlib.NativeObject.DiscussionInfoListener
                public void OnError(int status) {
                    IResultCallback iResultCallback = callback;
                    if (iResultCallback != null) {
                        try {
                            iResultCallback.onFailure(status);
                        } catch (RemoteException e2) {
                            FwLogUtil.handleRemoteException(e2, NativeClient.getApplicationContext());
                        }
                    }
                }
            });
        } catch (RuntimeException e2) {
            FwLogUtil.handleRuntimeException(e2, NativeClient.getApplicationContext());
        }
    }

    public void createDiscussion(final String name, final List<String> userIdList, final IResultCallback callback, NativeObject nativeObject) {
        try {
            if (!TextUtils.isEmpty(NativeClient.getInstance().getCurrentUserId())) {
                userIdList.remove(NativeClient.getInstance().getCurrentUserId());
            }
            String[] strArr = new String[userIdList.size()];
            userIdList.toArray(strArr);
            nativeObject.CreateInviteDiscussion(name, strArr, new NativeObject.CreateDiscussionCallback() { // from class: io.rong.imlib.discussion.base.DiscussionNativeClient.4
                @Override // io.rong.imlib.NativeObject.CreateDiscussionCallback
                public void OnError(final int errorCode) {
                    IResultCallback iResultCallback = callback;
                    if (iResultCallback != null) {
                        try {
                            iResultCallback.onFailure(errorCode);
                        } catch (RemoteException e) {
                            FwLogUtil.handleRemoteException(e, NativeClient.getApplicationContext());
                        }
                    }
                }

                @Override // io.rong.imlib.NativeObject.CreateDiscussionCallback
                public void OnSuccess(final String discussionId) {
                    if (callback != null) {
                        try {
                            callback.onComplete(new RemoteModelWrap(new Discussion(discussionId, name, NativeClient.getInstance().getCurrentUserId(), true, userIdList)));
                        } catch (RemoteException e) {
                            FwLogUtil.handleRemoteException(e, NativeClient.getApplicationContext());
                        }
                    }
                }
            });
        } catch (RuntimeException e) {
            FwLogUtil.handleRuntimeException(e, NativeClient.getApplicationContext());
        }
    }

    public void setDiscussionName(String discussionId, String name, final IOperationCallback callback, NativeObject nativeObject) {
        try {
            if (nativeObject == null) {
                throw new RuntimeException("NativeClient has not been initialized yet!");
            }
            if (TextUtils.isEmpty(discussionId) || TextUtils.isEmpty(discussionId.trim()) || TextUtils.isEmpty(name) || TextUtils.isEmpty(name.trim())) {
                throw new IllegalArgumentException(" discussionId or name Parameter exception.");
            }
            nativeObject.RenameDiscussion(discussionId, name, new NativeObject.PublishAckListener() { // from class: io.rong.imlib.discussion.base.DiscussionNativeClient.5
                @Override // io.rong.imlib.NativeObject.PublishAckListener
                public void operationComplete(int code, String msgUId, long timestamp) {
                    IOperationCallback iOperationCallback = callback;
                    if (iOperationCallback != null) {
                        try {
                            if (code == 0) {
                                iOperationCallback.onComplete();
                            } else {
                                iOperationCallback.onFailure(code);
                            }
                        } catch (RemoteException e) {
                            FwLogUtil.handleRemoteException(e, NativeClient.getApplicationContext());
                        }
                    }
                }
            });
        } catch (RuntimeException e) {
            FwLogUtil.handleRuntimeException(e, NativeClient.getApplicationContext());
        }
    }

    public void addMemberToDiscussion(String discussionId, List<String> userIdList, final IOperationCallback callback, NativeObject nativeObject) {
        try {
            if (nativeObject == null) {
                throw new RuntimeException("NativeClient has not been initialized yet!");
            }
            if (TextUtils.isEmpty(discussionId) || userIdList == null || userIdList.isEmpty()) {
                throw new IllegalArgumentException("discussionId or userIdList parameter exception.");
            }
            String[] strArr = new String[userIdList.size()];
            userIdList.toArray(strArr);
            nativeObject.InviteMemberToDiscussion(discussionId, strArr, new NativeObject.PublishAckListener() { // from class: io.rong.imlib.discussion.base.DiscussionNativeClient.6
                @Override // io.rong.imlib.NativeObject.PublishAckListener
                public void operationComplete(int code, String msgUId, long timestamp) {
                    IOperationCallback iOperationCallback = callback;
                    if (iOperationCallback != null) {
                        try {
                            if (code == 0) {
                                iOperationCallback.onComplete();
                            } else {
                                iOperationCallback.onFailure(code);
                            }
                        } catch (RemoteException e) {
                            FwLogUtil.handleRemoteException(e, NativeClient.getApplicationContext());
                        }
                    }
                }
            });
        } catch (RuntimeException e) {
            FwLogUtil.handleRuntimeException(e, NativeClient.getApplicationContext());
        }
    }

    public void removeDiscussionMember(String discussionId, String userId, final IOperationCallback callback, NativeObject nativeObject) {
        try {
            if (nativeObject == null) {
                throw new RuntimeException("NativeClient has not been initialized yet!");
            }
            if (TextUtils.isEmpty(discussionId) || TextUtils.isEmpty(userId)) {
                throw new IllegalArgumentException("discussionId or userId parameter exception。");
            }
            nativeObject.RemoveMemberFromDiscussion(discussionId, userId, new NativeObject.PublishAckListener() { // from class: io.rong.imlib.discussion.base.DiscussionNativeClient.7
                @Override // io.rong.imlib.NativeObject.PublishAckListener
                public void operationComplete(int code, String msgUId, long timestamp) {
                    IOperationCallback iOperationCallback = callback;
                    if (iOperationCallback == null) {
                        return;
                    }
                    try {
                        if (code == 0) {
                            iOperationCallback.onComplete();
                        } else {
                            iOperationCallback.onFailure(code);
                        }
                    } catch (RemoteException e) {
                        FwLogUtil.handleRemoteException(e, NativeClient.getApplicationContext());
                    }
                }
            });
        } catch (RuntimeException e) {
            FwLogUtil.handleRuntimeException(e, NativeClient.getApplicationContext());
        }
    }

    public void quitDiscussion(String discussionId, final IOperationCallback callback, NativeObject nativeObject) {
        try {
            if (nativeObject == null) {
                throw new RuntimeException("NativeClient has not been initialized yet!");
            }
            if (TextUtils.isEmpty(discussionId)) {
                throw new IllegalArgumentException("discussionId parameter exception。");
            }
            nativeObject.QuitDiscussion(discussionId, new NativeObject.PublishAckListener() { // from class: io.rong.imlib.discussion.base.DiscussionNativeClient.8
                @Override // io.rong.imlib.NativeObject.PublishAckListener
                public void operationComplete(int code, String msgUId, long timestamp) {
                    IOperationCallback iOperationCallback = callback;
                    if (iOperationCallback == null) {
                        return;
                    }
                    try {
                        if (code == 0) {
                            iOperationCallback.onComplete();
                        } else {
                            iOperationCallback.onFailure(code);
                        }
                    } catch (RemoteException e) {
                        FwLogUtil.handleRemoteException(e, NativeClient.getApplicationContext());
                    }
                }
            });
        } catch (RuntimeException e) {
            FwLogUtil.handleRuntimeException(e, NativeClient.getApplicationContext());
        }
    }

    public void setDiscussionInviteStatus(String targetId, int status, final IOperationCallback callback, NativeObject nativeObject) {
        try {
            if (nativeObject == null) {
                throw new RuntimeException("NativeClient has not been initialized yet!");
            }
            if (TextUtils.isEmpty(targetId)) {
                throw new IllegalArgumentException("targetId parameter exception。");
            }
            nativeObject.SetInviteStatus(targetId, status, new NativeObject.PublishAckListener() { // from class: io.rong.imlib.discussion.base.DiscussionNativeClient.9
                @Override // io.rong.imlib.NativeObject.PublishAckListener
                public void operationComplete(int statusCode, String msgUId, long timestamp) {
                    IOperationCallback iOperationCallback = callback;
                    if (iOperationCallback == null) {
                        return;
                    }
                    try {
                        if (statusCode == 0) {
                            iOperationCallback.onComplete();
                        } else {
                            iOperationCallback.onFailure(statusCode);
                        }
                    } catch (RemoteException e) {
                        FwLogUtil.handleRemoteException(e, NativeClient.getApplicationContext());
                    }
                }
            });
        } catch (RuntimeException e) {
            FwLogUtil.handleRuntimeException(e, NativeClient.getApplicationContext());
        }
    }
}
