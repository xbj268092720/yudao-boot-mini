package io.rong.imlib.chatroom.base;

import io.rong.imlib.IRongCoreCallback;
import io.rong.imlib.IRongCoreEnum;
import io.rong.imlib.IRongCoreListener;
import io.rong.imlib.RongCoreClientImpl;

/* loaded from: classes2.dex */
public class ChatRoomParamsVerify {
    private ChatRoomParamsVerify() {
    }

    static ChatRoomParamsVerify obtain() {
        return new ChatRoomParamsVerify();
    }

    static boolean checkInvalid(IRongCoreEnum.CoreErrorCode errorCode) {
        return !IRongCoreEnum.CoreErrorCode.SUCCESS.equals(errorCode);
    }

    static <T> boolean checkInvalid(IRongCoreEnum.CoreErrorCode errorCode, IRongCoreCallback.ResultCallback<T> resultCallback) {
        if (!checkInvalid(errorCode)) {
            return false;
        }
        if (resultCallback == null) {
            return true;
        }
        resultCallback.onFail(errorCode);
        return true;
    }

    static boolean checkInvalid(IRongCoreEnum.CoreErrorCode errorCode, final IRongCoreCallback.OperationCallback resultCallback) {
        if (!checkInvalid(errorCode)) {
            return false;
        }
        if (resultCallback == null) {
            return true;
        }
        resultCallback.onFail(errorCode);
        return true;
    }

    static boolean checkInvalid(IRongCoreEnum.CoreErrorCode errorCode, final IRongCoreCallback.CreateGroupCallback resultCallback) {
        if (!checkInvalid(errorCode)) {
            return false;
        }
        if (resultCallback == null) {
            return true;
        }
        resultCallback.onError(errorCode, null);
        return true;
    }

    static boolean checkInvalid(IRongCoreEnum.CoreErrorCode errorCode, final IRongCoreCallback.IDownloadMediaFileCallback resultCallback) {
        if (!checkInvalid(errorCode)) {
            return false;
        }
        if (resultCallback == null) {
            return true;
        }
        resultCallback.onError(errorCode);
        return true;
    }

    static boolean checkInvalid(IRongCoreEnum.CoreErrorCode errorCode, final IRongCoreCallback.IDownloadMediaMessageCallback resultCallback) {
        if (!checkInvalid(errorCode)) {
            return false;
        }
        if (resultCallback == null) {
            return true;
        }
        resultCallback.onError(null, errorCode);
        return true;
    }

    static boolean checkInvalid(IRongCoreEnum.CoreErrorCode errorCode, final IRongCoreCallback.PageResultCallback resultCallback) {
        if (!checkInvalid(errorCode)) {
            return false;
        }
        if (resultCallback == null) {
            return true;
        }
        resultCallback.onError(errorCode);
        return true;
    }

    static boolean checkInvalid(IRongCoreEnum.CoreErrorCode errorCode, final IRongCoreCallback.ResultCallbackEx resultCallback) {
        if (!checkInvalid(errorCode)) {
            return false;
        }
        if (resultCallback == null) {
            return true;
        }
        resultCallback.onError(errorCode);
        return true;
    }

    static boolean checkInvalid(IRongCoreEnum.CoreErrorCode errorCode, final IRongCoreCallback.IGetMessageCallback resultCallback) {
        if (!checkInvalid(errorCode)) {
            return false;
        }
        if (resultCallback == null) {
            return true;
        }
        resultCallback.onComplete(null, errorCode);
        return true;
    }

    static boolean checkInvalid(IRongCoreEnum.CoreErrorCode errorCode, final IRongCoreCallback.ISendMessageCallback resultCallback) {
        if (!checkInvalid(errorCode)) {
            return false;
        }
        if (resultCallback == null) {
            return true;
        }
        resultCallback.onError(null, errorCode);
        return true;
    }

    static boolean checkInvalid(IRongCoreEnum.CoreErrorCode errorCode, final IRongCoreCallback.SendImageMessageWithUploadListenerCallback resultCallback) {
        if (!checkInvalid(errorCode)) {
            return false;
        }
        if (resultCallback == null) {
            return true;
        }
        resultCallback.onError(null, errorCode);
        return true;
    }

    static boolean checkInvalid(IRongCoreEnum.CoreErrorCode errorCode, final IRongCoreCallback.ISendMediaMessageCallbackWithUploader resultCallback) {
        if (!checkInvalid(errorCode)) {
            return false;
        }
        if (resultCallback == null) {
            return true;
        }
        resultCallback.onError(null, errorCode);
        return true;
    }

    static boolean checkInvalid(IRongCoreEnum.CoreErrorCode errorCode, final IRongCoreCallback.SubscribeEventCallback resultCallback) {
        if (!checkInvalid(errorCode)) {
            return false;
        }
        if (resultCallback == null) {
            return true;
        }
        resultCallback.onError((IRongCoreEnum.CoreErrorCode) null, errorCode);
        return true;
    }

    static boolean checkInvalid(IRongCoreEnum.CoreErrorCode errorCode, final IRongCoreCallback.OperationCallbackEx resultCallback) {
        if (!checkInvalid(errorCode)) {
            return false;
        }
        if (resultCallback == null) {
            return true;
        }
        resultCallback.onError(null, errorCode);
        return true;
    }

    static boolean checkInvalid(IRongCoreEnum.CoreErrorCode errorCode, final IRongCoreCallback.IGetMessageCallbackEx resultCallback) {
        if (!checkInvalid(errorCode)) {
            return false;
        }
        if (resultCallback == null) {
            return true;
        }
        resultCallback.onFail(errorCode);
        return true;
    }

    static boolean checkInvalid(IRongCoreEnum.CoreErrorCode errorCode, final IRongCoreListener.IGetGroupMessageDeliverListCallback resultCallback) {
        if (!checkInvalid(errorCode)) {
            return false;
        }
        if (resultCallback == null) {
            return true;
        }
        resultCallback.onError(errorCode);
        return true;
    }

    static boolean checkInvalid(IRongCoreEnum.CoreErrorCode errorCode, final IRongCoreCallback.IGetBatchRemoteUltraGroupMessageCallback resultCallback) {
        if (!checkInvalid(errorCode)) {
            return false;
        }
        if (resultCallback == null) {
            return true;
        }
        resultCallback.onError(errorCode);
        return true;
    }

    static boolean checkInvalid(IRongCoreEnum.CoreErrorCode errorCode, final IRongCoreCallback.IGetMessagesByUIDsCallback resultCallback) {
        if (!checkInvalid(errorCode)) {
            return false;
        }
        if (resultCallback == null) {
            return true;
        }
        resultCallback.onError(errorCode);
        return true;
    }

    static boolean checkInvalid(IRongCoreEnum.CoreErrorCode errorCode, final IRongCoreCallback.SetChatRoomKVCallback resultCallback) {
        if (!checkInvalid(errorCode)) {
            return false;
        }
        if (resultCallback == null) {
            return true;
        }
        resultCallback.onError(errorCode, null);
        return true;
    }

    static boolean checkInvalid(IRongCoreEnum.CoreErrorCode errorCode, final IRongCoreCallback.IChatRoomHistoryMessageCallback resultCallback) {
        if (!checkInvalid(errorCode)) {
            return false;
        }
        if (resultCallback == null) {
            return true;
        }
        resultCallback.onError(errorCode);
        return true;
    }

    static IRongCoreEnum.CoreErrorCode checkInit() {
        if (!RongCoreClientImpl.hasInitialized("")) {
            return IRongCoreEnum.CoreErrorCode.BIZ_ERROR_CLIENT_NOT_INIT;
        }
        return IRongCoreEnum.CoreErrorCode.SUCCESS;
    }

    static IRongCoreEnum.CoreErrorCode checkConnection() {
        if (RongCoreClientImpl.getInstance().getCurrentConnectionStatus() != IRongCoreListener.ConnectionStatusListener.ConnectionStatus.CONNECTED) {
            return IRongCoreEnum.CoreErrorCode.RC_NET_UNAVAILABLE;
        }
        return IRongCoreEnum.CoreErrorCode.SUCCESS;
    }
}
