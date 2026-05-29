package io.rong.imlib;

import io.rong.common.fwlog.FwLog;
import io.rong.common.rlog.RLog;
import io.rong.imlib.IRongCoreEnum;
import io.rong.imlib.IRongCoreListener;
import io.rong.imlib.NativeClient;

/* loaded from: classes2.dex */
public class ConnectionState {
    private static final int CONNECTING_CODE = 34996;
    private static final int NETWORK_UNAVAILABLE_CODE = 34997;
    private static final int SIGNUP_CODE = 34998;
    private static final int SUSPEND_CODE = 34995;
    private static final String TAG = "ConnectionState";
    private static final int UNCONNECT_CODE = 34999;
    private IRongCoreListener.ConnectionStatusListener.ConnectionStatus currentStatus = IRongCoreListener.ConnectionStatusListener.ConnectionStatus.UNCONNECTED;
    private NativeClient.ICodeListener mConnectionStatusUpdateListener;

    protected IRongCoreListener.ConnectionStatusListener.ConnectionStatus getCurrentStatus() {
        return this.currentStatus;
    }

    protected void setConnectionStatusListener(final NativeClient.ICodeListener listener) {
        this.mConnectionStatusUpdateListener = listener;
    }

    protected void initConnectStatus(int status) {
        this.currentStatus = IRongCoreListener.ConnectionStatusListener.ConnectionStatus.valueOf(status);
        RLog.i(TAG, "initIpcConnectStatus " + this.currentStatus);
    }

    /* renamed from: io.rong.imlib.ConnectionState$1, reason: invalid class name */
    static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] $SwitchMap$io$rong$imlib$IRongCoreListener$ConnectionStatusListener$ConnectionStatus;

        static {
            int[] iArr = new int[IRongCoreListener.ConnectionStatusListener.ConnectionStatus.values().length];
            $SwitchMap$io$rong$imlib$IRongCoreListener$ConnectionStatusListener$ConnectionStatus = iArr;
            try {
                iArr[IRongCoreListener.ConnectionStatusListener.ConnectionStatus.KICKED_OFFLINE_BY_OTHER_CLIENT.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                $SwitchMap$io$rong$imlib$IRongCoreListener$ConnectionStatusListener$ConnectionStatus[IRongCoreListener.ConnectionStatusListener.ConnectionStatus.UNCONNECTED.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                $SwitchMap$io$rong$imlib$IRongCoreListener$ConnectionStatusListener$ConnectionStatus[IRongCoreListener.ConnectionStatusListener.ConnectionStatus.SIGN_OUT.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                $SwitchMap$io$rong$imlib$IRongCoreListener$ConnectionStatusListener$ConnectionStatus[IRongCoreListener.ConnectionStatusListener.ConnectionStatus.TIMEOUT.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                $SwitchMap$io$rong$imlib$IRongCoreListener$ConnectionStatusListener$ConnectionStatus[IRongCoreListener.ConnectionStatusListener.ConnectionStatus.TOKEN_INCORRECT.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                $SwitchMap$io$rong$imlib$IRongCoreListener$ConnectionStatusListener$ConnectionStatus[IRongCoreListener.ConnectionStatusListener.ConnectionStatus.CONN_USER_BLOCKED.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                $SwitchMap$io$rong$imlib$IRongCoreListener$ConnectionStatusListener$ConnectionStatus[IRongCoreListener.ConnectionStatusListener.ConnectionStatus.USER_ABANDON.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
        }
    }

    public void onEvent(int errorCode) {
        switch (AnonymousClass1.$SwitchMap$io$rong$imlib$IRongCoreListener$ConnectionStatusListener$ConnectionStatus[this.currentStatus.ordinal()]) {
            case 1:
            case 2:
            case 3:
            case 4:
            case 5:
            case 6:
            case 7:
                unconnectedOnEvent(errorCode);
                break;
            default:
                defaultOnEvent(errorCode);
                break;
        }
    }

    public void unconnect() {
        onEvent(UNCONNECT_CODE);
    }

    public void signUp() {
        onEvent(SIGNUP_CODE);
    }

    public void networkUnavailable() {
        onEvent(NETWORK_UNAVAILABLE_CODE);
    }

    public void connecting() {
        onEvent(CONNECTING_CODE);
    }

    public void suspend() {
        onEvent(SUSPEND_CODE);
    }

    boolean isTerminate() {
        return this.currentStatus.equals(IRongCoreListener.ConnectionStatusListener.ConnectionStatus.KICKED_OFFLINE_BY_OTHER_CLIENT) || this.currentStatus.equals(IRongCoreListener.ConnectionStatusListener.ConnectionStatus.USER_ABANDON) || this.currentStatus.equals(IRongCoreListener.ConnectionStatusListener.ConnectionStatus.UNCONNECTED) || this.currentStatus.equals(IRongCoreListener.ConnectionStatusListener.ConnectionStatus.SIGN_OUT) || this.currentStatus.equals(IRongCoreListener.ConnectionStatusListener.ConnectionStatus.TIMEOUT) || this.currentStatus.equals(IRongCoreListener.ConnectionStatusListener.ConnectionStatus.TOKEN_INCORRECT) || this.currentStatus.equals(IRongCoreListener.ConnectionStatusListener.ConnectionStatus.CONN_USER_BLOCKED) || this.currentStatus.equals(IRongCoreListener.ConnectionStatusListener.ConnectionStatus.CONNECTION_STATUS_PROXY_UNAVAILABLE);
    }

    private void unconnectedOnEvent(int code) {
        if (code != CONNECTING_CODE) {
            return;
        }
        updateCurrentStatus(IRongCoreListener.ConnectionStatusListener.ConnectionStatus.CONNECTING);
    }

    private void defaultOnEvent(int code) {
        if (IRongCoreEnum.CoreErrorCode.SUCCESS.getValue() == code || IRongCoreEnum.CoreErrorCode.BIZ_ERROR_RECONNECT_SUCCESS.getValue() == code) {
            updateCurrentStatus(IRongCoreListener.ConnectionStatusListener.ConnectionStatus.CONNECTED);
            return;
        }
        if (IRongCoreEnum.CoreErrorCode.RC_DISCONN_KICK.getValue() == code || IRongCoreEnum.CoreErrorCode.RC_CONN_OTHER_DEVICE_LOGIN.getValue() == code) {
            updateCurrentStatus(IRongCoreListener.ConnectionStatusListener.ConnectionStatus.KICKED_OFFLINE_BY_OTHER_CLIENT);
            return;
        }
        if (IRongCoreEnum.CoreErrorCode.RC_CONN_USER_OR_PASSWD_ERROR.getValue() == code || IRongCoreEnum.CoreErrorCode.RC_CONN_TOKEN_EXPIRE.getValue() == code) {
            updateCurrentStatus(IRongCoreListener.ConnectionStatusListener.ConnectionStatus.TOKEN_INCORRECT);
            return;
        }
        if (IRongCoreEnum.CoreErrorCode.RC_CONN_USER_ABANDON.getValue() == code) {
            updateCurrentStatus(IRongCoreListener.ConnectionStatusListener.ConnectionStatus.USER_ABANDON);
            return;
        }
        if (IRongCoreEnum.CoreErrorCode.RC_CONN_USER_BLOCKED.getValue() == code || IRongCoreEnum.CoreErrorCode.RC_DISCONN_USER_BLOCKED.getValue() == code) {
            updateCurrentStatus(IRongCoreListener.ConnectionStatusListener.ConnectionStatus.CONN_USER_BLOCKED);
            return;
        }
        if (IRongCoreEnum.CoreErrorCode.RC_CONN_PROTO_VERSION_ERROR.getValue() == code || IRongCoreEnum.CoreErrorCode.RC_CONN_ID_REJECT.getValue() == code || IRongCoreEnum.CoreErrorCode.RC_CONN_NOT_AUTHRORIZED.getValue() == code || IRongCoreEnum.CoreErrorCode.RC_CONN_PACKAGE_NAME_INVALID.getValue() == code || IRongCoreEnum.CoreErrorCode.RC_CONN_APP_BLOCKED_OR_DELETED.getValue() == code || IRongCoreEnum.CoreErrorCode.RC_CONN_APP_LICENSE_EXPIRED.getValue() == code || IRongCoreEnum.CoreErrorCode.RC_QUERY_ACK_NO_DATA.getValue() == code || IRongCoreEnum.CoreErrorCode.RC_MSG_DATA_INCOMPLETE.getValue() == code || IRongCoreEnum.CoreErrorCode.BIZ_ERROR_CLIENT_NOT_INIT.getValue() == code || IRongCoreEnum.CoreErrorCode.BIZ_ERROR_DATABASE_ERROR.getValue() == code || IRongCoreEnum.CoreErrorCode.PARAMETER_ERROR.getValue() == code || IRongCoreEnum.CoreErrorCode.BIZ_ERROR_NO_CHANNEL.getValue() == code || IRongCoreEnum.CoreErrorCode.BIZ_ERROR_CONNECTING.getValue() == code || IRongCoreEnum.CoreErrorCode.CONCURRENT_LIMIT_ERROR.getValue() == code || IRongCoreEnum.CoreErrorCode.RC_ENVIRONMENT_ERROR.getValue() == code || IRongCoreEnum.CoreErrorCode.RC_CONN_CLUSTER_ERROR.getValue() == code || IRongCoreEnum.CoreErrorCode.RC_CONN_APP_AUTH_FAILED.getValue() == code || IRongCoreEnum.CoreErrorCode.RC_CONN_DISPOSABLE_TOKEN_USED.getValue() == code || IRongCoreEnum.CoreErrorCode.DATABASE_ENCRYPT_FAILED.getValue() == code || IRongCoreEnum.CoreErrorCode.DATABASE_DECRYPT_FAILED.getValue() == code) {
            updateCurrentStatus(IRongCoreListener.ConnectionStatusListener.ConnectionStatus.UNCONNECTED);
            return;
        }
        if (IRongCoreEnum.CoreErrorCode.RC_MSG_SEND_FAIL.getValue() == code || IRongCoreEnum.CoreErrorCode.RC_NET_CHANNEL_INVALID.getValue() == code || IRongCoreEnum.CoreErrorCode.RC_NET_UNAVAILABLE.getValue() == code || IRongCoreEnum.CoreErrorCode.RC_MSG_RESP_TIMEOUT.getValue() == code || IRongCoreEnum.CoreErrorCode.RC_HTTP_SEND_FAIL.getValue() == code || IRongCoreEnum.CoreErrorCode.RC_HTTP_REQ_TIMEOUT.getValue() == code || IRongCoreEnum.CoreErrorCode.RC_HTTP_RECV_FAIL.getValue() == code || IRongCoreEnum.CoreErrorCode.RC_NAVI_RESOURCE_ERROR.getValue() == code || IRongCoreEnum.CoreErrorCode.RC_NODE_NOT_FOUND.getValue() == code || IRongCoreEnum.CoreErrorCode.RC_DOMAIN_NOT_RESOLVE.getValue() == code || IRongCoreEnum.CoreErrorCode.RC_SOCKET_NOT_CREATED.getValue() == code || IRongCoreEnum.CoreErrorCode.RC_SOCKET_DISCONNECTED.getValue() == code || IRongCoreEnum.CoreErrorCode.RC_PONG_RECV_FAIL.getValue() == code || IRongCoreEnum.CoreErrorCode.RC_CONN_ACK_TIMEOUT.getValue() == code || IRongCoreEnum.CoreErrorCode.RC_CONN_OVERFREQUENCY.getValue() == code || IRongCoreEnum.CoreErrorCode.RC_CONN_REFUSED.getValue() == code || IRongCoreEnum.CoreErrorCode.RC_CONN_REDIRECTED.getValue() == code || IRongCoreEnum.CoreErrorCode.RC_CONN_ENCRYPT_AUTH_FAILURE.getValue() == code || IRongCoreEnum.CoreErrorCode.RC_NETWORK_IS_DOWN_OR_UNREACHABLE.getValue() == code || IRongCoreEnum.CoreErrorCode.RC_CONN_SERVER_UNAVAILABLE.getValue() == code || -100 == code) {
            updateCurrentStatus(IRongCoreListener.ConnectionStatusListener.ConnectionStatus.SUSPEND);
            return;
        }
        if (UNCONNECT_CODE == code) {
            updateCurrentStatus(IRongCoreListener.ConnectionStatusListener.ConnectionStatus.UNCONNECTED);
            return;
        }
        if (SIGNUP_CODE == code || IRongCoreEnum.CoreErrorCode.RC_INVALID_PARAMETER_CONNECTION_OPTION_NULL.getValue() == code) {
            updateCurrentStatus(IRongCoreListener.ConnectionStatusListener.ConnectionStatus.SIGN_OUT);
            return;
        }
        if (NETWORK_UNAVAILABLE_CODE == code) {
            updateCurrentStatus(IRongCoreListener.ConnectionStatusListener.ConnectionStatus.NETWORK_UNAVAILABLE);
            return;
        }
        if (CONNECTING_CODE == code) {
            updateCurrentStatus(IRongCoreListener.ConnectionStatusListener.ConnectionStatus.CONNECTING);
            return;
        }
        if (SUSPEND_CODE == code) {
            updateCurrentStatus(IRongCoreListener.ConnectionStatusListener.ConnectionStatus.SUSPEND);
            return;
        }
        if (IRongCoreEnum.CoreErrorCode.RC_CONNECT_TIMEOUT.getValue() == code) {
            updateCurrentStatus(IRongCoreListener.ConnectionStatusListener.ConnectionStatus.TIMEOUT);
        } else if (IRongCoreEnum.CoreErrorCode.RC_CONN_PROXY_UNAVAILABLE.getValue() == code) {
            updateCurrentStatus(IRongCoreListener.ConnectionStatusListener.ConnectionStatus.CONNECTION_STATUS_PROXY_UNAVAILABLE);
        } else {
            RLog.e(TAG, "errorCodeToConnectionStatus unknown code : " + code);
            updateCurrentStatus(IRongCoreListener.ConnectionStatusListener.ConnectionStatus.SUSPEND);
        }
    }

    private void updateCurrentStatus(IRongCoreListener.ConnectionStatusListener.ConnectionStatus status) {
        if (this.currentStatus != status) {
            FwLog.write(5, 0, FwLog.LogTag.L_CONNECT_S.getTag(), "last_status|status", this.currentStatus, status);
            this.currentStatus = status;
            NativeClient.ICodeListener iCodeListener = this.mConnectionStatusUpdateListener;
            if (iCodeListener != null) {
                iCodeListener.onChanged(status.getValue());
            }
            if (IRongCoreListener.ConnectionStatusListener.ConnectionStatus.CONNECTED.equals(status)) {
                return;
            }
            NativeClient.getInstance().setMessageSyncCompleted(false);
            NativeClient.getInstance().resetModifiedMessageSyncCompletedValue();
        }
    }
}
