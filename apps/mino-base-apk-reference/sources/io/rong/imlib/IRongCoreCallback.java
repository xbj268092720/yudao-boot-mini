package io.rong.imlib;

import android.net.Uri;
import android.os.RemoteException;
import io.rong.common.rlog.RLog;
import io.rong.imlib.GroupCallListener;
import io.rong.imlib.IChatRoomOperationCallback;
import io.rong.imlib.IExamineCallback;
import io.rong.imlib.IGroupCallSignalCallBack;
import io.rong.imlib.IGroupCallSignalListener;
import io.rong.imlib.IOperationCallback;
import io.rong.imlib.IOperationCallbackEx;
import io.rong.imlib.IPageResultCallback;
import io.rong.imlib.IRongCoreEnum;
import io.rong.imlib.IRongCoreListener;
import io.rong.imlib.common.ExecutorFactory;
import io.rong.imlib.ipc.IpcCallbackProxy;
import io.rong.imlib.model.Message;
import io.rong.imlib.model.MessageResult;
import io.rong.imlib.model.PagingQueryResult;
import io.rong.imlib.model.RemoteModelWrap;
import io.rong.imlib.model.SendMessageOption;
import io.rong.imlib.model.UserOnlineStatusInfo;
import io.rong.message.MediaMessageContent;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

/* loaded from: classes2.dex */
public interface IRongCoreCallback {

    public static abstract class GetBlacklistCallback extends ResultCallback<String[]> {
    }

    public interface IChatRoomHistoryMessageCallback {
        void onError(IRongCoreEnum.CoreErrorCode code);

        void onSuccess(List<Message> messages, long syncTime);
    }

    public interface IDownloadMediaMessageCallback {
        void onCanceled(Message message);

        void onError(Message message, IRongCoreEnum.CoreErrorCode code);

        void onProgress(Message message, int progress);

        void onSuccess(Message message);
    }

    public interface IGetMessageCallback {
        void onComplete(List<Message> messageList, IRongCoreEnum.CoreErrorCode errorCode);
    }

    public interface IGetMessageCallbackEx {
        void onComplete(List<Message> messageList, long syncTimestamp, boolean hasMoreMsg, IRongCoreEnum.CoreErrorCode errorCode);

        void onFail(IRongCoreEnum.CoreErrorCode errorCode);
    }

    public interface IGetUserOnlineStatusCallback {
        void onError(int errorCode);

        void onSuccess(ArrayList<UserOnlineStatusInfo> userOnlineStatusInfoList);
    }

    public interface ISendMediaMessageCallback extends ISendMessageCallback {
        void onCanceled(Message message);

        void onProgress(Message message, int progress);
    }

    public interface ISendMediaMessageCallbackWithUploader {
        void onAttached(Message message, MediaMessageUploader uploader);

        void onCanceled(Message message);

        void onError(Message message, IRongCoreEnum.CoreErrorCode coreErrorCode);

        void onProgress(Message message, int progress);

        void onSuccess(Message message);
    }

    public interface ISendMessageCallback {
        void onAttached(Message message);

        void onError(Message message, IRongCoreEnum.CoreErrorCode coreErrorCode);

        void onSuccess(Message message);
    }

    public interface ISetSubscribeStatusCallback {
        void onStatusReceived(String userId, ArrayList<UserOnlineStatusInfo> userOnlineStatusInfos);
    }

    public interface ISetUserOnlineStatusCallback {
        void onError(int errorCode);

        void onSuccess();
    }

    public interface ModifyMessageCallback {
        void onComplete(IRongCoreEnum.CoreErrorCode errorCode, Message message);
    }

    public static abstract class OperationCallback extends Callback {
    }

    public interface RefreshReferenceMessageCallback {
        void onError(IRongCoreEnum.CoreErrorCode errorCode);

        void onLocalMessageBlock(List<MessageResult> msgList);

        void onRemoteMessageBlock(List<MessageResult> msgList);
    }

    public static abstract class SendMediaMessageCallback extends SendImageMessageCallback {
    }

    public interface UpdateUserProfileEnhancedCallback extends OperationCallbackEx<List<String>> {
        @Override // io.rong.imlib.IRongCoreCallback.OperationCallbackEx
        default void onError(IRongCoreEnum.CoreErrorCode errorCode, List<String> errorData) {
        }
    }

    public static class MediaMessageUploader {
        protected ISendMediaMessageCallbackWithUploader callbackWithUploader;
        protected Message message;
        protected SendMessageOption option;
        protected String pushContent;
        protected String pushData;

        public MediaMessageUploader(Message message, String pushContent, String pushData, ISendMediaMessageCallbackWithUploader callbackWithUploader) {
            this.callbackWithUploader = callbackWithUploader;
            this.message = message;
            this.pushContent = pushContent;
            this.pushData = pushData;
        }

        public MediaMessageUploader(Message message, String pushContent, String pushData, SendMessageOption option, ISendMediaMessageCallbackWithUploader callbackWithUploader) {
            this.callbackWithUploader = callbackWithUploader;
            this.message = message;
            this.pushContent = pushContent;
            this.pushData = pushData;
            this.option = option;
        }

        public ISendMediaMessageCallbackWithUploader getCallbackWithUploader() {
            return this.callbackWithUploader;
        }

        public Message getMessage() {
            return this.message;
        }

        public String getPushContent() {
            return this.pushContent;
        }

        public String getPushData() {
            return this.pushData;
        }

        public SendMessageOption getOption() {
            return this.option;
        }

        public void update(int progress) {
            ISendMediaMessageCallbackWithUploader iSendMediaMessageCallbackWithUploader = this.callbackWithUploader;
            if (iSendMediaMessageCallbackWithUploader != null) {
                iSendMediaMessageCallbackWithUploader.onProgress(this.message, progress);
            }
        }

        public void error() {
            this.message.setSentStatus(Message.SentStatus.FAILED);
            RongCoreClient.getInstance().setMessageSentStatus(this.message, null);
            ISendMediaMessageCallbackWithUploader iSendMediaMessageCallbackWithUploader = this.callbackWithUploader;
            if (iSendMediaMessageCallbackWithUploader != null) {
                iSendMediaMessageCallbackWithUploader.onError(this.message, IRongCoreEnum.CoreErrorCode.RC_MSG_SEND_FAIL);
            }
        }

        public void cancel() {
            ISendMediaMessageCallbackWithUploader iSendMediaMessageCallbackWithUploader = this.callbackWithUploader;
            if (iSendMediaMessageCallbackWithUploader != null) {
                iSendMediaMessageCallbackWithUploader.onCanceled(this.message);
            }
        }

        public void success(final Uri uploadedUri) {
            if (uploadedUri == null) {
                RLog.e("MediaMessageUploader", "uploadedUri is null.");
                ISendMediaMessageCallbackWithUploader iSendMediaMessageCallbackWithUploader = this.callbackWithUploader;
                if (iSendMediaMessageCallbackWithUploader != null) {
                    iSendMediaMessageCallbackWithUploader.onError(this.message, IRongCoreEnum.CoreErrorCode.RC_MSG_SEND_FAIL);
                    return;
                }
                return;
            }
            ((MediaMessageContent) this.message.getContent()).setMediaUrl(uploadedUri);
            RongCoreClient.getInstance().sendMediaMessage(this.message, this.pushContent, this.pushData, this.option, new ISendMediaMessageCallback() { // from class: io.rong.imlib.IRongCoreCallback.MediaMessageUploader.1
                @Override // io.rong.imlib.IRongCoreCallback.ISendMessageCallback
                public void onAttached(Message message) {
                }

                @Override // io.rong.imlib.IRongCoreCallback.ISendMediaMessageCallback
                public void onCanceled(Message message) {
                }

                @Override // io.rong.imlib.IRongCoreCallback.ISendMediaMessageCallback
                public void onProgress(Message message, int progress) {
                }

                @Override // io.rong.imlib.IRongCoreCallback.ISendMessageCallback
                public void onSuccess(Message message) {
                    if (MediaMessageUploader.this.callbackWithUploader != null) {
                        MediaMessageUploader.this.callbackWithUploader.onSuccess(message);
                    }
                }

                @Override // io.rong.imlib.IRongCoreCallback.ISendMessageCallback
                public void onError(Message message, IRongCoreEnum.CoreErrorCode coreErrorCode) {
                    if (MediaMessageUploader.this.callbackWithUploader != null) {
                        MediaMessageUploader.this.callbackWithUploader.onError(message, coreErrorCode);
                    }
                }
            });
        }
    }

    public interface IDownloadMediaFileCallback {
        void onCanceled();

        void onError(IRongCoreEnum.CoreErrorCode code);

        void onFileNameChanged(String newFileName);

        void onProgress(int progress);

        void onSuccess();

        default void onFileNameChanged(String uid, String newFileName) {
            onFileNameChanged(newFileName);
        }

        default void onSuccess(String uid, String localPath) {
            onSuccess();
        }

        default void onProgress(String uid, int progress) {
            onProgress(progress);
        }

        default void onError(String uid, IRongCoreEnum.CoreErrorCode code) {
            onError(code);
        }

        default void onCanceled(String uid) {
            onCanceled();
        }
    }

    public static abstract class Callback {
        public abstract void onError(IRongCoreEnum.CoreErrorCode coreErrorCode);

        public abstract void onSuccess();

        public void onCallback() {
            ExecutorFactory.getInstance().getMainHandler().post(new Runnable() { // from class: io.rong.imlib.IRongCoreCallback.Callback.1
                @Override // java.lang.Runnable
                public void run() {
                    Callback.this.onSuccess();
                }
            });
        }

        public void onFail(final int errorCode) {
            ExecutorFactory.runOnMainThreadSafety(new Runnable() { // from class: io.rong.imlib.IRongCoreCallback.Callback.2
                @Override // java.lang.Runnable
                public void run() {
                    Callback.this.onError(IRongCoreEnum.CoreErrorCode.valueOf(errorCode));
                }
            });
        }

        public void onFail(final IRongCoreEnum.CoreErrorCode coreErrorCode) {
            ExecutorFactory.runOnMainThreadSafety(new Runnable() { // from class: io.rong.imlib.IRongCoreCallback.Callback.3
                @Override // java.lang.Runnable
                public void run() {
                    Callback.this.onError(coreErrorCode);
                }
            });
        }
    }

    public static abstract class ResultCallback<T> {

        public static class Result<T> {
            public T t;
        }

        public abstract void onError(IRongCoreEnum.CoreErrorCode e);

        public abstract void onSuccess(T t);

        public void onFail(final int errorCode) {
            ExecutorFactory.runOnMainThreadSafety(new Runnable() { // from class: io.rong.imlib.IRongCoreCallback.ResultCallback.1
                @Override // java.lang.Runnable
                public void run() {
                    ResultCallback.this.onError(IRongCoreEnum.CoreErrorCode.valueOf(errorCode));
                }
            });
        }

        public void onFail(final IRongCoreEnum.CoreErrorCode coreErrorCode) {
            ExecutorFactory.runOnMainThreadSafety(new Runnable() { // from class: io.rong.imlib.IRongCoreCallback.ResultCallback.2
                @Override // java.lang.Runnable
                public void run() {
                    ResultCallback.this.onError(coreErrorCode);
                }
            });
        }

        public void onCallback(final T t) {
            ExecutorFactory.getInstance().getMainHandler().post(new Runnable() { // from class: io.rong.imlib.IRongCoreCallback.ResultCallback.3
                /* JADX WARN: Multi-variable type inference failed */
                @Override // java.lang.Runnable
                public void run() {
                    ResultCallback.this.onSuccess(t);
                }
            });
        }
    }

    public static abstract class ExResultCallback<T, V> {
        public abstract void onError(IRongCoreEnum.CoreErrorCode e);

        public abstract void onSuccess(T t, V v);

        public void onFail(final int errorCode) {
            ExecutorFactory.getInstance().getMainHandler().post(new Runnable() { // from class: io.rong.imlib.IRongCoreCallback.ExResultCallback.1
                @Override // java.lang.Runnable
                public void run() {
                    ExResultCallback.this.onError(IRongCoreEnum.CoreErrorCode.valueOf(errorCode));
                }
            });
        }

        public void onFail(final IRongCoreEnum.CoreErrorCode coreErrorCode) {
            ExecutorFactory.getInstance().getMainHandler().post(new Runnable() { // from class: io.rong.imlib.IRongCoreCallback.ExResultCallback.2
                @Override // java.lang.Runnable
                public void run() {
                    ExResultCallback.this.onError(coreErrorCode);
                }
            });
        }

        public void onCallback(final T t, final V v) {
            ExecutorFactory.getInstance().getMainHandler().post(new Runnable() { // from class: io.rong.imlib.IRongCoreCallback.ExResultCallback.3
                /* JADX WARN: Multi-variable type inference failed */
                @Override // java.lang.Runnable
                public void run() {
                    ExResultCallback.this.onSuccess(t, v);
                }
            });
        }
    }

    public interface OperationCallbackEx<T> {
        void onError(IRongCoreEnum.CoreErrorCode errorCode, T errorData);

        void onSuccess();

        default void onCallback() {
            ExecutorFactory.runOnMainThreadSafety(new Runnable() { // from class: io.rong.imlib.IRongCoreCallback$OperationCallbackEx$$ExternalSyntheticLambda1
                @Override // java.lang.Runnable
                public final void run() {
                    this.f$0.onSuccess();
                }
            });
        }

        default void onFail(final int code, final T errorData) {
            ExecutorFactory.runOnMainThreadSafety(new Runnable() { // from class: io.rong.imlib.IRongCoreCallback$OperationCallbackEx$$ExternalSyntheticLambda2
                @Override // java.lang.Runnable
                public final void run() {
                    this.f$0.onError(IRongCoreEnum.CoreErrorCode.valueOf(code), errorData);
                }
            });
        }

        default void onFail(final IRongCoreEnum.CoreErrorCode code, final T errorData) {
            ExecutorFactory.runOnMainThreadSafety(new Runnable() { // from class: io.rong.imlib.IRongCoreCallback$OperationCallbackEx$$ExternalSyntheticLambda0
                @Override // java.lang.Runnable
                public final void run() {
                    this.f$0.onError(code, errorData);
                }
            });
        }
    }

    public interface PageResultCallback<T> {
        void onError(IRongCoreEnum.CoreErrorCode e);

        void onSuccess(PagingQueryResult<T> result);

        default void onFail(final int errorCode) {
            ExecutorFactory.runOnMainThreadSafety(new Runnable() { // from class: io.rong.imlib.IRongCoreCallback$PageResultCallback$$ExternalSyntheticLambda0
                @Override // java.lang.Runnable
                public final void run() {
                    this.f$0.onError(IRongCoreEnum.CoreErrorCode.valueOf(errorCode));
                }
            });
        }

        default void onFail(final IRongCoreEnum.CoreErrorCode coreErrorCode) {
            ExecutorFactory.runOnMainThreadSafety(new Runnable() { // from class: io.rong.imlib.IRongCoreCallback$PageResultCallback$$ExternalSyntheticLambda2
                @Override // java.lang.Runnable
                public final void run() {
                    this.f$0.onError(coreErrorCode);
                }
            });
        }

        default void onCallback(final PagingQueryResult<T> t) {
            ExecutorFactory.getInstance().getMainHandler().post(new Runnable() { // from class: io.rong.imlib.IRongCoreCallback$PageResultCallback$$ExternalSyntheticLambda1
                @Override // java.lang.Runnable
                public final void run() {
                    this.f$0.onSuccess(t);
                }
            });
        }
    }

    public static abstract class ConnectCallback {
        public abstract void onDatabaseOpened(IRongCoreEnum.DatabaseOpenStatus code);

        public void onDatabaseOpened(IRongCoreEnum.DatabaseOpenStatus code, boolean recreate) {
        }

        public abstract void onError(IRongCoreEnum.ConnectionErrorCode e);

        public abstract void onSuccess(String t);

        void onFail(final int errorCode) {
            ExecutorFactory.getInstance().getMainHandler().post(new Runnable() { // from class: io.rong.imlib.IRongCoreCallback.ConnectCallback.1
                @Override // java.lang.Runnable
                public void run() {
                    ConnectCallback.this.onError(IRongCoreEnum.ConnectionErrorCode.valueOf(errorCode));
                }
            });
        }

        void onFail(final IRongCoreEnum.ConnectionErrorCode errorCode) {
            ExecutorFactory.getInstance().getMainHandler().post(new Runnable() { // from class: io.rong.imlib.IRongCoreCallback.ConnectCallback.2
                @Override // java.lang.Runnable
                public void run() {
                    ConnectCallback.this.onError(errorCode);
                }
            });
        }

        void onCallback(final String t) {
            ExecutorFactory.getInstance().getMainHandler().post(new Runnable() { // from class: io.rong.imlib.IRongCoreCallback.ConnectCallback.3
                @Override // java.lang.Runnable
                public void run() {
                    ConnectCallback.this.onSuccess(t);
                }
            });
        }
    }

    public static abstract class SyncCallback<T> extends ResultCallback<T> {
        @Override // io.rong.imlib.IRongCoreCallback.ResultCallback
        public void onFail(int errorCode) {
            onError(IRongCoreEnum.CoreErrorCode.valueOf(errorCode));
        }

        @Override // io.rong.imlib.IRongCoreCallback.ResultCallback
        public void onFail(IRongCoreEnum.CoreErrorCode coreErrorCode) {
            onError(coreErrorCode);
        }

        @Override // io.rong.imlib.IRongCoreCallback.ResultCallback
        public void onCallback(T t) {
            onSuccess(t);
        }
    }

    public interface ExamineOperationCallback {
        void onError(IRongCoreEnum.CoreErrorCode coreErrorCode, List<String> errorKeys);

        void onSuccess();

        default void onCallback() {
            ExecutorFactory.getInstance().getMainHandler().post(new Runnable() { // from class: io.rong.imlib.IRongCoreCallback.ExamineOperationCallback.1
                @Override // java.lang.Runnable
                public void run() {
                    ExamineOperationCallback.this.onSuccess();
                }
            });
        }

        default void onFail(final int errorCode, final List<String> errorKeys) {
            ExecutorFactory.runOnMainThreadSafety(new Runnable() { // from class: io.rong.imlib.IRongCoreCallback.ExamineOperationCallback.2
                @Override // java.lang.Runnable
                public void run() {
                    ExamineOperationCallback.this.onError(IRongCoreEnum.CoreErrorCode.valueOf(errorCode), errorKeys);
                }
            });
        }
    }

    public static abstract class SetChatRoomKVCallback {
        public abstract void onError(IRongCoreEnum.CoreErrorCode errorCode, Map<String, IRongCoreEnum.CoreErrorCode> map);

        public abstract void onSuccess();

        public void onCallback() {
            ExecutorFactory.getInstance().getMainHandler().post(new Runnable() { // from class: io.rong.imlib.IRongCoreCallback.SetChatRoomKVCallback.1
                @Override // java.lang.Runnable
                public void run() {
                    SetChatRoomKVCallback.this.onSuccess();
                }
            });
        }

        public void onFail(final IRongCoreEnum.CoreErrorCode errorCode, final Map<String, IRongCoreEnum.CoreErrorCode> map) {
            ExecutorFactory.getInstance().getMainHandler().post(new Runnable() { // from class: io.rong.imlib.IRongCoreCallback.SetChatRoomKVCallback.2
                @Override // java.lang.Runnable
                public void run() {
                    SetChatRoomKVCallback.this.onError(errorCode, map);
                }
            });
        }
    }

    public static abstract class SendMessageCallback extends ResultCallback<Integer> {
        @Override // io.rong.imlib.IRongCoreCallback.ResultCallback
        public final void onError(IRongCoreEnum.CoreErrorCode e) {
        }

        public abstract void onError(Integer messageId, IRongCoreEnum.CoreErrorCode e);

        @Override // io.rong.imlib.IRongCoreCallback.ResultCallback
        public final void onFail(int errorCode) {
            super.onFail(errorCode);
        }

        @Override // io.rong.imlib.IRongCoreCallback.ResultCallback
        public final void onFail(IRongCoreEnum.CoreErrorCode coreErrorCode) {
            super.onFail(coreErrorCode);
        }

        public final void onFail(final Integer messageId, final int errorCode) {
            ExecutorFactory.getInstance().getMainHandler().postDelayed(new Runnable() { // from class: io.rong.imlib.IRongCoreCallback.SendMessageCallback.1
                @Override // java.lang.Runnable
                public void run() {
                    SendMessageCallback.this.onError(messageId, IRongCoreEnum.CoreErrorCode.valueOf(errorCode));
                }
            }, 100L);
        }

        public final void onFail(final Integer messageId, final IRongCoreEnum.CoreErrorCode coreErrorCode) {
            ExecutorFactory.getInstance().getMainHandler().postDelayed(new Runnable() { // from class: io.rong.imlib.IRongCoreCallback.SendMessageCallback.2
                @Override // java.lang.Runnable
                public void run() {
                    SendMessageCallback.this.onError(messageId, coreErrorCode);
                }
            }, 100L);
        }
    }

    public static abstract class SendImageMessageWithUploadListenerCallback {
        public abstract void onAttached(Message message, IRongCoreListener.UploadImageStatusListener watcher);

        public abstract void onError(Message message, IRongCoreEnum.CoreErrorCode code);

        public abstract void onProgress(Message message, int progress);

        public abstract void onSuccess(Message message);

        void onAttachedCallback(final Message message, final IRongCoreListener.UploadImageStatusListener watcher) {
            ExecutorFactory.getInstance().getMainHandler().post(new Runnable() { // from class: io.rong.imlib.IRongCoreCallback.SendImageMessageWithUploadListenerCallback.1
                @Override // java.lang.Runnable
                public void run() {
                    SendImageMessageWithUploadListenerCallback.this.onAttached(message, watcher);
                }
            });
        }

        void onFail(final Message message, final IRongCoreEnum.CoreErrorCode code) {
            ExecutorFactory.getInstance().getMainHandler().post(new Runnable() { // from class: io.rong.imlib.IRongCoreCallback.SendImageMessageWithUploadListenerCallback.2
                @Override // java.lang.Runnable
                public void run() {
                    SendImageMessageWithUploadListenerCallback.this.onError(message, code);
                }
            });
        }
    }

    public static abstract class SendImageMessageCallback extends SendMessageCallback {
        public abstract void onAttached(Message message);

        public abstract void onError(Message message, IRongCoreEnum.CoreErrorCode code);

        @Override // io.rong.imlib.IRongCoreCallback.SendMessageCallback
        public void onError(Integer messageId, IRongCoreEnum.CoreErrorCode e) {
        }

        public abstract void onProgress(Message message, int progress);

        public abstract void onSuccess(Message message);

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // io.rong.imlib.IRongCoreCallback.ResultCallback
        public void onSuccess(Integer integer) {
        }

        void onProgressCallback(final Message message, final int progress) {
            ExecutorFactory.getInstance().getMainHandler().post(new Runnable() { // from class: io.rong.imlib.IRongCoreCallback.SendImageMessageCallback.1
                @Override // java.lang.Runnable
                public void run() {
                    SendImageMessageCallback.this.onProgress(message, progress);
                }
            });
        }

        void onAttachedCallback(final Message message) {
            ExecutorFactory.getInstance().getMainHandler().post(new Runnable() { // from class: io.rong.imlib.IRongCoreCallback.SendImageMessageCallback.2
                @Override // java.lang.Runnable
                public void run() {
                    SendImageMessageCallback.this.onAttached(message);
                }
            });
        }

        void onFail(final Message message, final IRongCoreEnum.CoreErrorCode code) {
            ExecutorFactory.getInstance().getMainHandler().post(new Runnable() { // from class: io.rong.imlib.IRongCoreCallback.SendImageMessageCallback.3
                @Override // java.lang.Runnable
                public void run() {
                    SendImageMessageCallback.this.onError(message, code);
                }
            });
        }
    }

    public static abstract class UploadMediaCallback extends ResultCallback<Message> {
        @Override // io.rong.imlib.IRongCoreCallback.ResultCallback
        public void onError(IRongCoreEnum.CoreErrorCode e) {
        }

        public abstract void onError(Message message, IRongCoreEnum.CoreErrorCode coreErrorCode);

        public abstract void onProgress(Message message, int progress);

        void onProgressCallback(final Message message, final int progress) {
            ExecutorFactory.getInstance().getMainHandler().post(new Runnable() { // from class: io.rong.imlib.IRongCoreCallback.UploadMediaCallback.1
                @Override // java.lang.Runnable
                public void run() {
                    UploadMediaCallback.this.onProgress(message, progress);
                }
            });
        }

        void onFail(final Message message, final IRongCoreEnum.CoreErrorCode code) {
            ExecutorFactory.getInstance().getMainHandler().postDelayed(new Runnable() { // from class: io.rong.imlib.IRongCoreCallback.UploadMediaCallback.2
                @Override // java.lang.Runnable
                public void run() {
                    UploadMediaCallback.this.onError(message, code);
                }
            }, 100L);
        }
    }

    public static abstract class DownloadMediaCallback extends ResultCallback<String> {
        public abstract void onProgress(int progress);

        void onProgressCallback(final int progress) {
            ExecutorFactory.getInstance().getMainHandler().post(new Runnable() { // from class: io.rong.imlib.IRongCoreCallback.DownloadMediaCallback.1
                @Override // java.lang.Runnable
                public void run() {
                    DownloadMediaCallback.this.onProgress(progress);
                }
            });
        }
    }

    public static abstract class GetNotificationQuietHoursCallback extends ResultCallback<String> {
        @Override // io.rong.imlib.IRongCoreCallback.ResultCallback
        public abstract void onError(IRongCoreEnum.CoreErrorCode coreErrorCode);

        public abstract void onSuccess(String startTime, int spanMinutes);

        @Override // io.rong.imlib.IRongCoreCallback.ResultCallback
        public final void onSuccess(String s) {
            throw new RuntimeException("not support");
        }

        void onCallback(final String startTime, final int spanMinutes) {
            ExecutorFactory.getInstance().getMainHandler().post(new Runnable() { // from class: io.rong.imlib.IRongCoreCallback.GetNotificationQuietHoursCallback.1
                @Override // java.lang.Runnable
                public void run() {
                    GetNotificationQuietHoursCallback.this.onSuccess(startTime, spanMinutes);
                }
            });
        }
    }

    public static class DefaultOperationCallback extends IOperationCallback.Stub {
        private OperationCallback callback;
        private IpcCallbackProxy<OperationCallback> ipcCallbackProxy;

        public DefaultOperationCallback(IpcCallbackProxy<OperationCallback> ipcCallbackProxy) {
            this.ipcCallbackProxy = ipcCallbackProxy;
        }

        public DefaultOperationCallback(OperationCallback callback) {
            this.callback = callback;
        }

        public void onComplete() {
            OperationCallback operationCallback = this.callback;
            if (operationCallback != null) {
                operationCallback.onCallback();
            }
            IpcCallbackProxy<OperationCallback> ipcCallbackProxy = this.ipcCallbackProxy;
            if (ipcCallbackProxy == null || ipcCallbackProxy.callback == null) {
                return;
            }
            this.ipcCallbackProxy.callback.onCallback();
            this.ipcCallbackProxy.callback = null;
        }

        @Override // io.rong.imlib.IOperationCallback
        public void onFailure(final int errorCode) {
            OperationCallback operationCallback = this.callback;
            if (operationCallback != null) {
                operationCallback.onFail(errorCode);
            }
            IpcCallbackProxy<OperationCallback> ipcCallbackProxy = this.ipcCallbackProxy;
            if (ipcCallbackProxy == null || ipcCallbackProxy.callback == null) {
                return;
            }
            this.ipcCallbackProxy.callback.onFail(errorCode);
            this.ipcCallbackProxy.callback = null;
        }
    }

    public static class DefaultOperationCallbackEx extends IOperationCallbackEx.Stub {
        private CreateGroupCallback createGroupCallback;
        private OperationCallback operationCallback;
        private OperationCallbackEx<String> operationCallbackEx;
        private ResultCallback<IRongCoreEnum.CoreErrorCode> resultCallback;

        public DefaultOperationCallbackEx(OperationCallbackEx<String> callback) {
            this.operationCallbackEx = callback;
        }

        public DefaultOperationCallbackEx(CreateGroupCallback callback) {
            this.createGroupCallback = callback;
        }

        public DefaultOperationCallbackEx(OperationCallback callback) {
            this.operationCallback = callback;
        }

        public DefaultOperationCallbackEx(ResultCallback<IRongCoreEnum.CoreErrorCode> callback) {
            this.resultCallback = callback;
        }

        @Override // io.rong.imlib.IOperationCallbackEx
        public void onComplete(int processCode) throws RemoteException {
            OperationCallbackEx<String> operationCallbackEx = this.operationCallbackEx;
            if (operationCallbackEx != null) {
                operationCallbackEx.onCallback();
                return;
            }
            CreateGroupCallback createGroupCallback = this.createGroupCallback;
            if (createGroupCallback != null) {
                createGroupCallback.onCallback(processCode);
                return;
            }
            OperationCallback operationCallback = this.operationCallback;
            if (operationCallback != null) {
                operationCallback.onCallback();
                return;
            }
            ResultCallback<IRongCoreEnum.CoreErrorCode> resultCallback = this.resultCallback;
            if (resultCallback != null) {
                resultCallback.onCallback(IRongCoreEnum.CoreErrorCode.valueOf(processCode));
            }
        }

        @Override // io.rong.imlib.IOperationCallbackEx
        public void onFailure(int errorCode, String context) throws RemoteException {
            OperationCallbackEx<String> operationCallbackEx = this.operationCallbackEx;
            if (operationCallbackEx != null) {
                operationCallbackEx.onFail(errorCode, (int) context);
                return;
            }
            CreateGroupCallback createGroupCallback = this.createGroupCallback;
            if (createGroupCallback != null) {
                createGroupCallback.onFail(errorCode, context);
                return;
            }
            OperationCallback operationCallback = this.operationCallback;
            if (operationCallback != null) {
                operationCallback.onFail(errorCode);
                return;
            }
            ResultCallback<IRongCoreEnum.CoreErrorCode> resultCallback = this.resultCallback;
            if (resultCallback != null) {
                resultCallback.onFail(errorCode);
            }
        }
    }

    public static class DefaultExamineCallback extends IExamineCallback.Stub {
        private CreateGroupCallback createGroupCallback;
        private ExamineCreateGroupCallback examineCreateGroupCallback;
        private ExamineOperationCallback examineOperationCallback;
        private OperationCallback operationCallback;
        private OperationCallbackEx<String> operationCallbackEx;
        private ResultCallback<IRongCoreEnum.CoreErrorCode> resultCallback;

        public DefaultExamineCallback(OperationCallbackEx<String> callback) {
            this.operationCallbackEx = callback;
        }

        public DefaultExamineCallback(CreateGroupCallback callback) {
            this.createGroupCallback = callback;
        }

        public DefaultExamineCallback(ExamineCreateGroupCallback callback) {
            this.examineCreateGroupCallback = callback;
        }

        public DefaultExamineCallback(OperationCallback callback) {
            this.operationCallback = callback;
        }

        public DefaultExamineCallback(ExamineOperationCallback callback) {
            this.examineOperationCallback = callback;
        }

        public DefaultExamineCallback(ResultCallback<IRongCoreEnum.CoreErrorCode> callback) {
            this.resultCallback = callback;
        }

        @Override // io.rong.imlib.IExamineCallback
        public void onComplete(int processCode) throws RemoteException {
            OperationCallbackEx<String> operationCallbackEx = this.operationCallbackEx;
            if (operationCallbackEx != null) {
                operationCallbackEx.onCallback();
                return;
            }
            CreateGroupCallback createGroupCallback = this.createGroupCallback;
            if (createGroupCallback != null) {
                createGroupCallback.onCallback(processCode);
                return;
            }
            OperationCallback operationCallback = this.operationCallback;
            if (operationCallback != null) {
                operationCallback.onCallback();
                return;
            }
            ResultCallback<IRongCoreEnum.CoreErrorCode> resultCallback = this.resultCallback;
            if (resultCallback != null) {
                resultCallback.onCallback(IRongCoreEnum.CoreErrorCode.valueOf(processCode));
                return;
            }
            ExamineCreateGroupCallback examineCreateGroupCallback = this.examineCreateGroupCallback;
            if (examineCreateGroupCallback != null) {
                examineCreateGroupCallback.onCallback(processCode);
                return;
            }
            ExamineOperationCallback examineOperationCallback = this.examineOperationCallback;
            if (examineOperationCallback != null) {
                examineOperationCallback.onCallback();
            }
        }

        @Override // io.rong.imlib.IExamineCallback
        public void onFailure(int errorCode, List<String> errorKeys) throws RemoteException {
            onFail(errorCode, errorKeys);
        }

        public void onFail(int errorCode, List<String> errorKeys) {
            String str = errorKeys.isEmpty() ? null : errorKeys.get(0);
            OperationCallbackEx<String> operationCallbackEx = this.operationCallbackEx;
            if (operationCallbackEx != null) {
                operationCallbackEx.onFail(errorCode, (int) str);
                return;
            }
            CreateGroupCallback createGroupCallback = this.createGroupCallback;
            if (createGroupCallback != null) {
                createGroupCallback.onFail(errorCode, str);
                return;
            }
            OperationCallback operationCallback = this.operationCallback;
            if (operationCallback != null) {
                operationCallback.onFail(errorCode);
                return;
            }
            ResultCallback<IRongCoreEnum.CoreErrorCode> resultCallback = this.resultCallback;
            if (resultCallback != null) {
                resultCallback.onFail(errorCode);
                return;
            }
            ExamineCreateGroupCallback examineCreateGroupCallback = this.examineCreateGroupCallback;
            if (examineCreateGroupCallback != null) {
                examineCreateGroupCallback.onFail(errorCode, errorKeys);
                return;
            }
            ExamineOperationCallback examineOperationCallback = this.examineOperationCallback;
            if (examineOperationCallback != null) {
                examineOperationCallback.onFail(errorCode, errorKeys);
            }
        }
    }

    public static class DefaultPageResultCallback<T> extends IPageResultCallback.Stub {
        private PageResultCallback<T> callback;
        protected final List<T> result = new ArrayList();

        DefaultPageResultCallback(PageResultCallback<T> callback) {
            this.callback = callback;
        }

        @Override // io.rong.imlib.IPageResultCallback
        public void onNext(List model) {
            this.result.addAll(model);
        }

        @Override // io.rong.imlib.IPageResultCallback
        public void onComplete(String pageToken, int totalCount) throws RemoteException {
            PageResultCallback<T> pageResultCallback = this.callback;
            if (pageResultCallback != null) {
                pageResultCallback.onCallback(new PagingQueryResult<>(pageToken, totalCount, this.result));
            }
        }

        @Override // io.rong.imlib.IPageResultCallback
        public void onFailure(int coreErrorCode) {
            PageResultCallback<T> pageResultCallback = this.callback;
            if (pageResultCallback != null) {
                pageResultCallback.onFail(coreErrorCode);
            }
        }
    }

    public static class DefaultResultCallback<T> extends IChatRoomOperationCallback.Stub {
        private final IpcCallbackProxy<T> ipcCallbackProxy;

        public DefaultResultCallback(IpcCallbackProxy<T> ipcCallbackProxy) {
            this.ipcCallbackProxy = ipcCallbackProxy;
        }

        @Override // io.rong.imlib.IChatRoomOperationCallback
        public void onComplete(int i, RemoteModelWrap remoteModelWrap) {
            if (this.ipcCallbackProxy.callback instanceof OperationCallback) {
                ((OperationCallback) this.ipcCallbackProxy.callback).onSuccess();
                this.ipcCallbackProxy.callback = null;
            } else if (this.ipcCallbackProxy.callback instanceof ResultCallback) {
                ((ResultCallback) this.ipcCallbackProxy.callback).onSuccess(remoteModelWrap.getContent());
                this.ipcCallbackProxy.callback = null;
            }
        }

        @Override // io.rong.imlib.IChatRoomOperationCallback
        public void onFailure(int i) {
            if (this.ipcCallbackProxy.callback instanceof OperationCallback) {
                ((OperationCallback) this.ipcCallbackProxy.callback).onFail(i);
                this.ipcCallbackProxy.callback = null;
            } else if (this.ipcCallbackProxy.callback instanceof ResultCallback) {
                ((ResultCallback) this.ipcCallbackProxy.callback).onFail(i);
                this.ipcCallbackProxy.callback = null;
            }
        }
    }

    public interface IGetBatchRemoteUltraGroupMessageCallback {
        void onError(IRongCoreEnum.CoreErrorCode errorCode);

        void onSuccess(List<Message> matchedMsgList, List<Message> notMatchedMsgList);

        default void callback(final List<Message> matchedMsgList, final List<Message> notMatchedMsgList) {
            ExecutorFactory.runOnMainThreadSafety(new Runnable() { // from class: io.rong.imlib.IRongCoreCallback.IGetBatchRemoteUltraGroupMessageCallback.1
                @Override // java.lang.Runnable
                public void run() {
                    IGetBatchRemoteUltraGroupMessageCallback.this.onSuccess(matchedMsgList, notMatchedMsgList);
                }
            });
        }

        default void onFail(final IRongCoreEnum.CoreErrorCode errorCode) {
            ExecutorFactory.runOnMainThreadSafety(new Runnable() { // from class: io.rong.imlib.IRongCoreCallback.IGetBatchRemoteUltraGroupMessageCallback.2
                @Override // java.lang.Runnable
                public void run() {
                    IGetBatchRemoteUltraGroupMessageCallback.this.onError(errorCode);
                }
            });
        }
    }

    public interface IGetMessagesByUIDsCallback {
        void onError(IRongCoreEnum.CoreErrorCode errorCode);

        void onSuccess(List<Message> messageList, List<String> mismatchList);

        default void callback(final List<Message> messageList, final List<String> mismatchList) {
            ExecutorFactory.runOnMainThreadSafety(new Runnable() { // from class: io.rong.imlib.IRongCoreCallback.IGetMessagesByUIDsCallback.1
                @Override // java.lang.Runnable
                public void run() {
                    IGetMessagesByUIDsCallback.this.onSuccess(messageList, mismatchList);
                }
            });
        }

        default void onFail(final IRongCoreEnum.CoreErrorCode errorCode) {
            ExecutorFactory.runOnMainThreadSafety(new Runnable() { // from class: io.rong.imlib.IRongCoreCallback.IGetMessagesByUIDsCallback.2
                @Override // java.lang.Runnable
                public void run() {
                    IGetMessagesByUIDsCallback.this.onError(errorCode);
                }
            });
        }
    }

    public static abstract class SyncResultCallbackEx<T, K, M> {
        public abstract void onError(IRongCoreEnum.CoreErrorCode e);

        public abstract void onSuccess(T t, K k, M m);

        public class Result<T, k, M> {
            public K k;
            public M m;
            public T t;

            public Result() {
            }
        }

        public void onFail(final int errorCode) {
            onError(IRongCoreEnum.CoreErrorCode.valueOf(errorCode));
        }

        public void onFail(final IRongCoreEnum.CoreErrorCode coreErrorCode) {
            onError(coreErrorCode);
        }

        public void onCallback(final T t, final K k, final M m) {
            onSuccess(t, k, m);
        }
    }

    public static abstract class ResultCallbackEx<T, K, M> {
        public abstract void onError(IRongCoreEnum.CoreErrorCode e);

        public abstract void onSuccess(T t, K k, M m);

        public class Result<T, k, M> {
            public K k;
            public M m;
            public T t;

            public Result() {
            }
        }

        public void onFail(final int errorCode) {
            ExecutorFactory.runOnMainThreadSafety(new Runnable() { // from class: io.rong.imlib.IRongCoreCallback.ResultCallbackEx.1
                @Override // java.lang.Runnable
                public void run() {
                    ResultCallbackEx.this.onError(IRongCoreEnum.CoreErrorCode.valueOf(errorCode));
                }
            });
        }

        public void onFail(final IRongCoreEnum.CoreErrorCode coreErrorCode) {
            ExecutorFactory.runOnMainThreadSafety(new Runnable() { // from class: io.rong.imlib.IRongCoreCallback.ResultCallbackEx.2
                @Override // java.lang.Runnable
                public void run() {
                    ResultCallbackEx.this.onError(coreErrorCode);
                }
            });
        }

        public void onCallback(final T t, final K k, final M m) {
            ExecutorFactory.runOnMainThreadSafety(new Runnable() { // from class: io.rong.imlib.IRongCoreCallback.ResultCallbackEx.3
                /* JADX WARN: Multi-variable type inference failed */
                @Override // java.lang.Runnable
                public void run() {
                    ResultCallbackEx.this.onSuccess(t, k, m);
                }
            });
        }
    }

    public static abstract class GetNotificationQuietHoursCallbackEx extends ResultCallback<String> {
        @Override // io.rong.imlib.IRongCoreCallback.ResultCallback
        public abstract void onError(IRongCoreEnum.CoreErrorCode coreErrorCode);

        public abstract void onSuccess(String startTime, int spanMinutes, IRongCoreEnum.PushNotificationQuietHoursLevel level);

        @Override // io.rong.imlib.IRongCoreCallback.ResultCallback
        public final void onSuccess(String s) {
            throw new RuntimeException("not support");
        }

        void onCallback(final String startTime, final int spanMinutes, final IRongCoreEnum.PushNotificationQuietHoursLevel level) {
            ExecutorFactory.getInstance().getMainHandler().post(new Runnable() { // from class: io.rong.imlib.IRongCoreCallback.GetNotificationQuietHoursCallbackEx.1
                @Override // java.lang.Runnable
                public void run() {
                    GetNotificationQuietHoursCallbackEx.this.onSuccess(startTime, spanMinutes, level);
                }
            });
        }
    }

    public static class DefaultGroupCallSignalCallback extends IGroupCallSignalCallBack.Stub {
        private IpcCallbackProxy<GroupCallListener.GroupCallSignalCallBack> ipcCallbackProxy;

        public DefaultGroupCallSignalCallback(IpcCallbackProxy<GroupCallListener.GroupCallSignalCallBack> ipcCallbackProxy) {
            this.ipcCallbackProxy = ipcCallbackProxy;
        }

        @Override // io.rong.imlib.IGroupCallSignalCallBack
        public void onSuccess(String key, String signalInfo) throws RemoteException {
            if (this.ipcCallbackProxy.callback != null) {
                this.ipcCallbackProxy.callback.onSuccess(key, signalInfo);
            }
        }

        @Override // io.rong.imlib.IGroupCallSignalCallBack
        public void onError(int code) throws RemoteException {
            if (this.ipcCallbackProxy.callback != null) {
                RLog.e("GroupCallSignalCallBack", "error code:" + code);
                this.ipcCallbackProxy.callback.onError(IRongCoreEnum.CoreErrorCode.valueOf(code));
            }
        }
    }

    public static class DefaultGroupCallSignalListener extends IGroupCallSignalListener.Stub {
        private IpcCallbackProxy<GroupCallListener.GroupCallSignalListener> ipcCallbackProxy;

        public DefaultGroupCallSignalListener(IpcCallbackProxy<GroupCallListener.GroupCallSignalListener> ipcCallbackProxy) {
            this.ipcCallbackProxy = ipcCallbackProxy;
        }

        @Override // io.rong.imlib.IGroupCallSignalListener
        public void onCallSignalReceived(Map map) throws RemoteException {
            if (this.ipcCallbackProxy.callback != null) {
                this.ipcCallbackProxy.callback.onCallSignalReceived(map);
            }
        }
    }

    public interface SubscribeEventCallback<T> extends OperationCallbackEx<T> {
        @Deprecated
        void onError(int errorCode, T errorData);

        @Override // io.rong.imlib.IRongCoreCallback.OperationCallbackEx
        default void onError(IRongCoreEnum.CoreErrorCode errorCode, T errorData) {
            onError(errorCode.getValue(), (int) errorData);
        }
    }

    public interface UpdateUserProfileCallback extends OperationCallbackEx<String> {
        @Deprecated
        void onError(int errorCode, String errorData);

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // io.rong.imlib.IRongCoreCallback.OperationCallbackEx
        default void onError(IRongCoreEnum.CoreErrorCode errorCode, String errorData) {
            onError(errorCode.getValue(), errorData);
        }
    }

    public interface CreateGroupCallback {
        void onError(IRongCoreEnum.CoreErrorCode errorCode, String errorData);

        void onSuccess(IRongCoreEnum.CoreErrorCode processCode);

        default void onFail(final int code, final String errorData) {
            ExecutorFactory.runOnMainThreadSafety(new Runnable() { // from class: io.rong.imlib.IRongCoreCallback$CreateGroupCallback$$ExternalSyntheticLambda1
                @Override // java.lang.Runnable
                public final void run() {
                    this.f$0.onError(IRongCoreEnum.CoreErrorCode.valueOf(code), errorData);
                }
            });
        }

        default void onFail(final IRongCoreEnum.CoreErrorCode code, final String errorData) {
            ExecutorFactory.runOnMainThreadSafety(new Runnable() { // from class: io.rong.imlib.IRongCoreCallback$CreateGroupCallback$$ExternalSyntheticLambda0
                @Override // java.lang.Runnable
                public final void run() {
                    this.f$0.onError(code, errorData);
                }
            });
        }

        default void onCallback(final int code) {
            ExecutorFactory.runOnMainThreadSafety(new Runnable() { // from class: io.rong.imlib.IRongCoreCallback$CreateGroupCallback$$ExternalSyntheticLambda2
                @Override // java.lang.Runnable
                public final void run() {
                    this.f$0.onSuccess(IRongCoreEnum.CoreErrorCode.valueOf(code));
                }
            });
        }
    }

    public interface ExamineCreateGroupCallback {
        void onError(IRongCoreEnum.CoreErrorCode errorCode, List<String> errorKeys);

        void onSuccess(IRongCoreEnum.CoreErrorCode processCode);

        default void onFail(final int code, final List<String> errorKeys) {
            ExecutorFactory.runOnMainThreadSafety(new Runnable() { // from class: io.rong.imlib.IRongCoreCallback$ExamineCreateGroupCallback$$ExternalSyntheticLambda0
                @Override // java.lang.Runnable
                public final void run() {
                    this.f$0.onError(IRongCoreEnum.CoreErrorCode.valueOf(code), errorKeys);
                }
            });
        }

        default void onCallback(final int code) {
            ExecutorFactory.runOnMainThreadSafety(new Runnable() { // from class: io.rong.imlib.IRongCoreCallback$ExamineCreateGroupCallback$$ExternalSyntheticLambda1
                @Override // java.lang.Runnable
                public final void run() {
                    this.f$0.onSuccess(IRongCoreEnum.CoreErrorCode.valueOf(code));
                }
            });
        }
    }
}
