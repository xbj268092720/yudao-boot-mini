package io.rong.imlib;

import io.rong.imlib.IRongCoreCallback;
import io.rong.imlib.IRongCoreEnum;
import io.rong.imlib.RongIMClient;
import io.rong.imlib.model.Message;
import io.rong.imlib.model.RTCUser;
import io.rong.imlib.model.SendMessageOption;
import io.rong.imlib.model.UserOnlineStatusInfo;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

/* loaded from: classes2.dex */
public interface IRongCallback {

    public interface IChatRoomHistoryMessageCallback {
        void onError(RongIMClient.ErrorCode code);

        void onSuccess(List<Message> messages, long syncTime);
    }

    public interface IDownloadMediaFileCallback {
        void onCanceled();

        void onError(RongIMClient.ErrorCode code);

        void onFileNameChanged(String newFileName);

        void onProgress(int progress);

        void onSuccess();
    }

    public interface IDownloadMediaMessageCallback {
        void onCanceled(Message message);

        void onError(Message message, RongIMClient.ErrorCode code);

        void onProgress(Message message, int progress);

        void onSuccess(Message message);
    }

    public interface IGetUserOnlineStatusCallback {
        void onError(int errorCode);

        void onSuccess(ArrayList<UserOnlineStatusInfo> userOnlineStatusInfoList);
    }

    public interface IRTCConfigCallback {
        void onError(RongIMClient.ErrorCode errorCode);

        void onSuccess(String config, long version);
    }

    public interface IRTCDataCallback {
        void onError(RongIMClient.ErrorCode errorCode);

        void onSuccess(List<RTCUser> rtcUsers);
    }

    public interface IRTCJoinRoomCallback extends IRTCJoinRoomCallbackEx<Object> {
    }

    public interface IRTCJoinRoomCallbackEx<T> {
        void onError(RongIMClient.ErrorCode errorCode);

        void onSuccess(List<RTCUser> rtcUsers, T exarams);
    }

    public interface IRtcIODataCallback {
        void onError(RongIMClient.ErrorCode errorCode);

        void onSuccess(Map<String, String> data);
    }

    public interface ISendMediaMessageCallback extends ISendMessageCallback {
        void onCanceled(Message message);

        void onProgress(Message message, int progress);
    }

    public interface ISendMessageCallback {
        void onAttached(Message message);

        void onError(Message message, RongIMClient.ErrorCode errorCode);

        void onSuccess(Message message);
    }

    public interface ISetSubscribeStatusCallback {
        void onStatusReceived(String userId, ArrayList<UserOnlineStatusInfo> userOnlineStatusInfos);
    }

    public interface ISetUserOnlineStatusCallback {
        void onError(int errorCode);

        void onSuccess();
    }

    public static abstract class ISendMediaMessageCallbackWithUploader implements IRongCoreCallback.ISendMediaMessageCallbackWithUploader {
        public abstract void onAttached(Message message, MediaMessageUploader uploader);

        public abstract void onError(Message message, RongIMClient.ErrorCode errorCode);

        @Override // io.rong.imlib.IRongCoreCallback.ISendMediaMessageCallbackWithUploader
        public void onAttached(Message message, IRongCoreCallback.MediaMessageUploader uploader) {
            onAttached(message, new MediaMessageUploader(uploader));
        }

        @Override // io.rong.imlib.IRongCoreCallback.ISendMediaMessageCallbackWithUploader
        public void onError(Message message, IRongCoreEnum.CoreErrorCode coreErrorCode) {
            onError(message, RongIMClient.ErrorCode.valueOf(coreErrorCode.getValue()));
        }
    }

    public static class MediaMessageUploader extends IRongCoreCallback.MediaMessageUploader {
        public MediaMessageUploader(IRongCoreCallback.MediaMessageUploader uploader) {
            super(uploader.message, uploader.pushContent, uploader.pushData, uploader.option, uploader.callbackWithUploader);
        }

        public MediaMessageUploader(Message message, String pushContent, String pushData, ISendMediaMessageCallbackWithUploader callbackWithUploader) {
            super(message, pushContent, pushData, new SendMessageOption(), callbackWithUploader);
        }

        public MediaMessageUploader(Message message, String pushContent, String pushData, SendMessageOption option, ISendMediaMessageCallbackWithUploader callbackWithUploader) {
            super(message, pushContent, pushData, option, callbackWithUploader);
        }
    }
}
