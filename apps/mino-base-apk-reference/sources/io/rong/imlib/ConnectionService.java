package io.rong.imlib;

import android.content.Context;
import android.os.Build;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Message;
import android.os.RemoteException;
import android.text.TextUtils;
import android.util.Pair;
import com.google.gson.Gson;
import io.rong.common.SystemUtils;
import io.rong.common.fwlog.FwLog;
import io.rong.common.fwlog.FwLogUtil;
import io.rong.common.rlog.RLog;
import io.rong.imlib.HeartBeatManager;
import io.rong.imlib.IRongCoreCallback;
import io.rong.imlib.IRongCoreEnum;
import io.rong.imlib.IRongCoreListener;
import io.rong.imlib.NativeClient;
import io.rong.imlib.NativeObject;
import io.rong.imlib.common.DeviceUtils;
import io.rong.imlib.common.NetUtils;
import io.rong.imlib.common.SignatureUtils;
import io.rong.imlib.model.CmpData;
import io.rong.imlib.model.ConnectOption;
import io.rong.imlib.model.InitOption;
import io.rong.imlib.model.RCIMProxy;
import io.rong.imlib.navigation.NavigationCacheHelper;
import io.rong.imlib.navigation.NavigationClient;
import io.rong.imlib.navigation.NavigationObserver;
import io.rong.imlib.navigation.NegotiateConnectionType;
import io.rong.imlib.navigation.NetDetection;
import io.rong.imlib.proxy.IMProxyManager;
import io.rong.imlib.stats.QAStatisticsHelper;
import io.rong.imlib.stats.StatsDataManager;
import io.rong.imlib.url.URLCenter;
import io.rong.rtslog.RtsLogConst;
import java.net.URL;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Timer;
import java.util.TimerTask;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;

/* loaded from: classes2.dex */
public class ConnectionService {
    private static final long MAX_CONNECT_DURATION = 1000;
    public static final String NAVI_CACHE_TIME_OUT = "navi cache timeout";
    private static final int RECONNECT_INTERVAL = 1000;
    private static final int RECONNECT_INTERVAL_MAX_LENGTH = 10;
    private static int RETRY_MESSAGE_WHAT = 100002;
    static final int RTC_FORCE_RECONNECT = -100;
    private static final String TAG = "ConnectionService";
    private Timer connectTimeoutTimer;
    private String currentCmpHost;
    private int currentMode;
    private NativeClient.IConnectResultCallback<String> forceReConnectCallback;
    private String mAppKey;
    private ConnectStatusListener mConnectListener;
    private NativeClient.IConnectResultCallback<String> mConnectResultCallback;
    private ConnectionState mConnectionState;
    private Context mContext;
    private IOnDatabaseStatusListener mDataBaseListener;
    private boolean mEnableReconnectKick;
    private Handler mHandler;
    private AtomicBoolean mInForeground;
    private boolean mIsAppkeyBlocked;
    private boolean mIsBackupDb;
    private Boolean mIsCallPlusEnable;
    private boolean mIsForeground;
    private AtomicBoolean mIsReconnect;
    private NativeClient.IConnectResultCallback<String> mLogConnectCallback;
    private AtomicInteger mManualRetryInterval;
    private NativeObject mNativeObj;
    private NaviObserver mNaviObserver;
    private volatile ConnectOption mOption;
    private AtomicInteger mRcRetryCount;
    private List<Float> mReconnectInterval;
    private ReconnectRunnable mReconnectRunnable;
    private int mRsn;
    private ConcurrentHashMap<String, Integer> mTcpResultMap;
    private final URLCenter mUrlCenter;

    protected interface ConnectHandlerCallback {
        void call();
    }

    private ConnectionService() {
        this.mContext = null;
        this.mEnableReconnectKick = false;
        this.mIsReconnect = new AtomicBoolean(false);
        this.mInForeground = new AtomicBoolean(true);
        this.mRcRetryCount = new AtomicInteger(0);
        this.mManualRetryInterval = new AtomicInteger(0);
        this.mUrlCenter = new URLCenter();
        this.mNaviObserver = new NaviObserver();
        this.mIsCallPlusEnable = null;
        this.mDataBaseListener = null;
        this.mIsAppkeyBlocked = false;
        HandlerThread handlerThread = new HandlerThread("IPC_RECONNECT_WORK");
        handlerThread.start();
        this.mHandler = new Handler(handlerThread.getLooper()) { // from class: io.rong.imlib.ConnectionService.1
            @Override // android.os.Handler
            public void handleMessage(Message msg) {
                if (msg.what == ConnectionService.RETRY_MESSAGE_WHAT) {
                    int i = msg.arg1;
                    int i2 = msg.arg2;
                    RLog.d(ConnectionService.TAG, "handleMessage: msg = " + msg);
                    if (ConnectionService.this.mReconnectRunnable == null) {
                        ConnectionService.this.mReconnectRunnable = ConnectionService.this.new ReconnectRunnable(i, i2);
                    }
                    ConnectionService.this.mReconnectRunnable.run();
                }
            }
        };
        this.mConnectionState = new ConnectionState();
    }

    public static ConnectionService getInstance() {
        return SingleHolder.instance;
    }

    void initService(Context context, NativeObject obj, String akey) {
        int size;
        this.mContext = context;
        this.mNativeObj = obj;
        this.mAppKey = akey;
        ConnectStatusListener connectStatusListener = new ConnectStatusListener();
        this.mConnectListener = connectStatusListener;
        this.mNativeObj.SetConnectionStatusListener(connectStatusListener);
        CMPStrategy.getInstance().setEnvironment(this.mContext);
        this.mTcpResultMap = new ConcurrentHashMap<>(4);
        try {
            List<Float> reconnectInterval = RCConfiguration.getInstance().getReconnectInterval();
            this.mReconnectInterval = reconnectInterval;
            size = reconnectInterval.size();
            RLog.i(TAG, "mReconnectInterval " + size);
        } catch (Exception e) {
            RLog.e(TAG, "getReconnectInterval", e);
            this.mReconnectInterval = Arrays.asList(RCConfiguration.rc_reconnect_interval);
        }
        if (size == 0 || this.mReconnectInterval.get(0) == null) {
            throw new IllegalArgumentException("rc_reconnect_interval must have a value and the type of the field must be string-array");
        }
        if (size > 10) {
            throw new IllegalArgumentException("The numbers of rc_reconnect_interval must less than 10");
        }
        setHeartBeatListener();
    }

    private void setHeartBeatListener() {
        HeartBeatManager.getInstance().setHeartBeatListener(new HeartBeatManager.HeartBeatListener() { // from class: io.rong.imlib.ConnectionService.2
            @Override // io.rong.imlib.HeartBeatManager.HeartBeatListener
            public void onPongReceiveFail(HeartBeatManager.PingFailedReason reason) {
                ConnectionService.getInstance().updateConnectReason(ConnectionService.this.getConnectionReasonFromPingFailedReason(reason).value);
                if (reason == HeartBeatManager.PingFailedReason.SERVER_TIMEOUT || reason == HeartBeatManager.PingFailedReason.FIRST_PING_TIMEOUT || reason == HeartBeatManager.PingFailedReason.NO_CONNECTED_FIRST_FOREGROUND) {
                    ConnectionService.this.resetReconnectCount();
                }
                ConnectionService.this.disposeReconnectByErrorCode(IRongCoreEnum.CoreErrorCode.RC_PONG_RECV_FAIL.getValue(), -1, reason.name());
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public IRongCoreEnum.ConnectReason getConnectionReasonFromPingFailedReason(HeartBeatManager.PingFailedReason reason) {
        IRongCoreEnum.ConnectReason connectReason = IRongCoreEnum.ConnectReason.PING_TIMEOUT_CONNECT;
        if (reason.equals(HeartBeatManager.PingFailedReason.LOST_PONG_LIMIT) || reason.equals(HeartBeatManager.PingFailedReason.RECEIVE_PONG_TIMEOUT)) {
            return IRongCoreEnum.ConnectReason.PING_TIMEOUT_CONNECT;
        }
        return (reason.equals(HeartBeatManager.PingFailedReason.SERVER_TIMEOUT) || reason.equals(HeartBeatManager.PingFailedReason.FIRST_PING_TIMEOUT) || reason.equals(HeartBeatManager.PingFailedReason.NO_CONNECTED_FIRST_FOREGROUND)) ? IRongCoreEnum.ConnectReason.FOREGROUND_CONNECT : connectReason;
    }

    boolean disposeReconnectByErrorCode(final int errorCode, int statusCode, String rsn) {
        FwLog.write(5, 0, "P-connect-S", "status_code|native_code|network|rsn", Integer.valueOf(errorCode), Integer.valueOf(statusCode), DeviceUtils.getNetworkType(this.mContext), rsn);
        this.mConnectionState.onEvent(errorCode);
        IRongCoreListener.ConnectionStatusListener.ConnectionStatus currentStatus = this.mConnectionState.getCurrentStatus();
        if (currentStatus.equals(IRongCoreListener.ConnectionStatusListener.ConnectionStatus.CONNECTED)) {
            stopRetry();
            return false;
        }
        if (currentStatus.equals(IRongCoreListener.ConnectionStatusListener.ConnectionStatus.SUSPEND)) {
            if (errorCode == IRongCoreEnum.CoreErrorCode.RC_CONN_REDIRECTED.getValue()) {
                RLog.e(TAG, "Connect redirectedAppKey=" + this.mAppKey + ",Token=" + getToken());
                this.mIsReconnect.set(false);
            } else {
                this.mIsReconnect.set(true);
            }
            handleSuspend(errorCode);
            return true;
        }
        RLog.d(TAG, "disposeReconnectByErrorCode cannot reconnect : status = " + this.mConnectionState.getCurrentStatus());
        if (currentStatus.equals(IRongCoreListener.ConnectionStatusListener.ConnectionStatus.TIMEOUT) || currentStatus.equals(IRongCoreListener.ConnectionStatusListener.ConnectionStatus.CONNECTION_STATUS_PROXY_UNAVAILABLE)) {
            m303lambda$disconnectOnHandler$0$iorongimlibConnectionService(true, false, null);
        }
        stopRetry();
        return false;
    }

    private void stopRetry() {
        RLog.d(TAG, "stopRetry: ");
        this.mHandler.removeMessages(RETRY_MESSAGE_WHAT);
    }

    private void handleSuspend(int errorCode) {
        if (shouldUpdateErrorCmpData(errorCode)) {
            CMPStrategy.getInstance().updateErrorCmpData();
        } else if (needClearNavi(errorCode)) {
            CMPStrategy.getInstance().clearCache(this.mContext);
            updateConnectReason(IRongCoreEnum.ConnectReason.REDIRECT_CONNECT.value);
        }
        retry();
    }

    void setInitOption(InitOption initOption) {
        NavigationClient.getInstance().setEnv(initOption.getEnv());
        this.mUrlCenter.updateIntiOption(initOption);
    }

    public URLCenter getUrlCenter() {
        return this.mUrlCenter;
    }

    protected void disconnectOnHandler(final boolean isReceivePush, final boolean isCloseDB, final NativeClient.OperationCallback callback) {
        runOnHandler(new ConnectHandlerCallback() { // from class: io.rong.imlib.ConnectionService$$ExternalSyntheticLambda0
            @Override // io.rong.imlib.ConnectionService.ConnectHandlerCallback
            public final void call() {
                this.f$0.m303lambda$disconnectOnHandler$0$iorongimlibConnectionService(isReceivePush, isCloseDB, callback);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: disconnect, reason: merged with bridge method [inline-methods] */
    public void m303lambda$disconnectOnHandler$0$iorongimlibConnectionService(boolean isReceivePush, boolean isCloseDB, final NativeClient.OperationCallback callback) {
        resetReconnectCount();
        stopRetry();
        if (this.mNativeObj == null) {
            RLog.e(TAG, "[connect] disconnect:NativeClient has not been initialized yet!");
            return;
        }
        RLog.d(TAG, "[connect] disconnect:" + isReceivePush);
        this.mConnectionState.signUp();
        this.mOption = null;
        this.mNativeObj.Disconnect(isReceivePush ? 2 : 4, isCloseDB, new NativeObject.PostQueryCallback() { // from class: io.rong.imlib.ConnectionService$$ExternalSyntheticLambda1
            @Override // io.rong.imlib.NativeObject.PostQueryCallback
            public final void OnQueryComplete(int i) {
                ConnectionService.lambda$disconnect$1(callback, i);
            }
        });
    }

    static /* synthetic */ void lambda$disconnect$1(NativeClient.OperationCallback operationCallback, int i) {
        if (operationCallback == null) {
            RLog.i(TAG, "disconnect callback is null.");
        } else if (i == 0) {
            operationCallback.onSuccess();
        } else {
            operationCallback.onError(i);
        }
    }

    private boolean needClearNavi(int errorCode) {
        FwLog.write(4, 0, "L-reconnect-S", "code|info", Integer.valueOf(errorCode), "needClearNavi");
        return errorCode == IRongCoreEnum.CoreErrorCode.RC_CONN_REDIRECTED.getValue() || errorCode == IRongCoreEnum.CoreErrorCode.PARAMETER_ERROR.getValue() || errorCode == IRongCoreEnum.CoreErrorCode.RC_CONN_REFUSED.getValue() || errorCode == IRongCoreEnum.CoreErrorCode.RC_CONN_ENCRYPT_AUTH_FAILURE.getValue();
    }

    private void retry() {
        FwLog.write(4, 0, "L-reconnect-T", "rsn|state", Integer.valueOf(this.mRsn), this.mConnectionState.getCurrentStatus().getMessage());
        Pair<Boolean, String> pairCanReconnect = canReconnect();
        FwLog.write(4, 0, "L-reconnect-S", "method|canReconnect|info", "retry", pairCanReconnect.first, pairCanReconnect.second);
        if (!((Boolean) pairCanReconnect.first).booleanValue()) {
            RLog.d(TAG, "retry, canReconnect return");
            return;
        }
        if (!handleRetryTask()) {
            RLog.d(TAG, "retry, handleRetryTask return");
            return;
        }
        int retryInterval = getRetryInterval();
        RLog.d(TAG, "onStatusChange, Will reconnect after " + retryInterval);
        FwLog.write(5, 0, "L-reconnect-S", "retry_after", Integer.valueOf(retryInterval));
        Handler handler = this.mHandler;
        handler.sendMessageDelayed(Message.obtain(handler, RETRY_MESSAGE_WHAT, this.mRsn, this.mRcRetryCount.get()), retryInterval);
        incrementCount();
        checkProxyAvailable();
    }

    private boolean handleRetryTask() {
        if (this.mHandler.hasMessages(RETRY_MESSAGE_WHAT)) {
            if (this.mRcRetryCount.get() > 0) {
                FwLog.write(4, 0, "L-reconnect-S", "method|rcRetryCount", "handleRetryTask", Integer.valueOf(this.mRcRetryCount.get()));
                return false;
            }
            RLog.d(TAG, "has retry message. but rcRetryCount is 0, remove current message task");
            this.mHandler.removeMessages(RETRY_MESSAGE_WHAT);
        }
        return true;
    }

    private int getRetryInterval() {
        float fFloatValue;
        int i = this.mManualRetryInterval.get();
        if (i > 0) {
            this.mManualRetryInterval.set(0);
            return i * 1000;
        }
        int size = this.mReconnectInterval.size() - 1;
        if (this.mRcRetryCount.get() >= 0 && this.mRcRetryCount.get() <= size) {
            fFloatValue = this.mReconnectInterval.get(this.mRcRetryCount.get()).floatValue();
        } else {
            fFloatValue = this.mReconnectInterval.get(size).floatValue();
        }
        return (int) (fFloatValue * 1000.0f);
    }

    private void checkProxyAvailable() {
        List<String> listFetchAllNaviURLs;
        if (this.mRcRetryCount.get() < 10 || IMProxyManager.getInstance().getRCIMProxy() == null || !IMProxyManager.getInstance().getRCIMProxy().isValid() || (listFetchAllNaviURLs = NavigationClient.getInstance().fetchAllNaviURLs(NavigationCacheHelper.getToken(this.mContext))) == null || listFetchAllNaviURLs.isEmpty()) {
            return;
        }
        IMProxyManager.getInstance().testProxy(IMProxyManager.getInstance().getRCIMProxy(), listFetchAllNaviURLs.get(0), new IRongCoreCallback.Callback() { // from class: io.rong.imlib.ConnectionService.3
            @Override // io.rong.imlib.IRongCoreCallback.Callback
            public void onSuccess() {
                RLog.d(ConnectionService.TAG, "checkProxyAvailable: check success do nothing");
            }

            @Override // io.rong.imlib.IRongCoreCallback.Callback
            public void onError(IRongCoreEnum.CoreErrorCode coreErrorCode) {
                if (coreErrorCode == IRongCoreEnum.CoreErrorCode.INVALID_CONNECT_TEST_HOST_FAILED) {
                    ConnectionService.this.setProxyAvailableState();
                }
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void resetReconnectCount() {
        RLog.i(TAG, "reset reconnectCount");
        this.mRcRetryCount.set(0);
    }

    void reconnectBySendMsgError(final int errorCode) {
        runOnHandler(new ConnectHandlerCallback() { // from class: io.rong.imlib.ConnectionService.4
            @Override // io.rong.imlib.ConnectionService.ConnectHandlerCallback
            public void call() {
                ConnectionService.this.updateConnectReason(IRongCoreEnum.ConnectReason.MSG_RESP_TIMEOUT_CONNECT.value);
                ConnectionService.getInstance().resetReconnectCount();
                ConnectionService.getInstance().disposeReconnectByErrorCode(errorCode, -1, IRongCoreEnum.CoreErrorCode.RC_MSG_RESP_TIMEOUT.name());
            }
        });
    }

    private Pair<Boolean, String> canReconnect() {
        if (this.mConnectionState.isTerminate()) {
            RLog.e(TAG, "globalConnectionState can not reconnect");
            this.mOption = null;
            stopRetry();
            return Pair.create(false, "globalConnectionState can not reconnect");
        }
        if (this.mConnectionState.getCurrentStatus().equals(IRongCoreListener.ConnectionStatusListener.ConnectionStatus.CONNECTED)) {
            RLog.i(TAG, "already connected. ignore this connect event.");
            return Pair.create(false, "already connected. ignore this connect event.");
        }
        if (this.mOption == null) {
            RLog.e(TAG, "mToken is cleared for terminal reconnect reason");
            return Pair.create(false, "mToken is cleared for terminal reconnect reason");
        }
        if (!NetUtils.isNetWorkConnectedOrConnecting(this.mContext)) {
            resetReconnectCount();
            this.mConnectionState.networkUnavailable();
            FwLog.write(4, 0, "L-reconnect-T", "network", "none");
            return Pair.create(false, "network is unavailable");
        }
        return Pair.create(true, "");
    }

    private void incrementCount() {
        this.mRcRetryCount.incrementAndGet();
    }

    void setMainProgressConnectionStatusListener(final NativeClient.ICodeListener listener) {
        this.mConnectionState.setConnectionStatusListener(listener);
    }

    void connectWithOption(final ConnectOption option, final boolean isReconnect, final boolean inForeground, final int rsn, final boolean isBackupDb, final NativeClient.IConnectResultCallback<String> callback) {
        runOnHandler(new ConnectHandlerCallback() { // from class: io.rong.imlib.ConnectionService.5
            @Override // io.rong.imlib.ConnectionService.ConnectHandlerCallback
            public void call() {
                ConnectionService.this.mIsBackupDb = isBackupDb;
                if (ConnectionService.this.isConnectionExist(rsn)) {
                    NativeClient.IConnectResultCallback iConnectResultCallback = callback;
                    if (iConnectResultCallback != null) {
                        iConnectResultCallback.onError(IRongCoreEnum.ConnectionErrorCode.RC_CONNECTION_EXIST.getValue());
                        return;
                    }
                    return;
                }
                NativeClient.IConnectResultCallback iConnectResultCallback2 = callback;
                if (iConnectResultCallback2 != null) {
                    ConnectionService.this.mConnectResultCallback = iConnectResultCallback2;
                }
                ConnectionService.this.startConnectTimeoutTimer(option);
                ConnectionService.this.resetReconnectCount();
                ConnectionService connectionService = ConnectionService.this;
                connectionService.connectServer(option, isReconnect, inForeground, rsn, connectionService.mRcRetryCount.get());
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void connectServer(final ConnectOption option, final boolean isReconnect, final boolean inForeground, int rsn, int retryCount) {
        if (option == null || TextUtils.isEmpty(option.getToken())) {
            RLog.e(TAG, "connectServer token is null");
            responseConnectErrorBlock(IRongCoreEnum.CoreErrorCode.RC_CONN_USER_OR_PASSWD_ERROR.getValue());
            return;
        }
        NavigationCacheHelper.updateToken(option.getToken(), this.mContext);
        if (isReconnect) {
            FwLog.write(4, 0, "L-reconnect-T", "method|option|foreground|rsn|state", "connectServer", 1, Boolean.valueOf(inForeground), Integer.valueOf(rsn), this.mConnectionState.getCurrentStatus().getMessage());
            Pair<Boolean, String> pairCanReconnect = canReconnect();
            if (!((Boolean) pairCanReconnect.first).booleanValue()) {
                RLog.i(TAG, "[connect] can't connect status " + this.mConnectionState.getCurrentStatus());
                FwLog.write(4, 0, FwLog.LogTag.L_RECONNECT_S.getTag(), "method|option|foreground|rsn|state|info", "connectServer", 1, Boolean.valueOf(inForeground), Integer.valueOf(rsn), this.mConnectionState.getCurrentStatus().getMessage(), pairCanReconnect.second);
                return;
            }
        } else {
            this.mOption = option;
        }
        this.mInForeground.set(inForeground);
        StatsDataManager.getInstance().start();
        this.mUrlCenter.updateIMToken(option.getToken());
        this.mConnectionState.connecting();
        stopRetry();
        QAStatisticsHelper.INSTANCE.notifyConnectStart(rsn, option.getTimeLimit());
        this.mNaviObserver.doUpdate(rsn, isReconnect, inForeground);
        NavigationClient.getInstance().addObserver(this.mNaviObserver);
        NavigationClient.getInstance().getCMPServerString(this.mContext, this.mAppKey, option.getToken(), option.getTimeLimit());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void internalConnect(final String userId, final boolean isReconnect, boolean inForeground, final int rsn) {
        FwLog.write(4, 0, isReconnect ? "L-reconnect-T" : "L-connect-T", "sequences|rsn", Integer.valueOf(this.mRcRetryCount.get()), Integer.valueOf(rsn));
        this.mLogConnectCallback = new NativeClient.IConnectResultCallback<String>() { // from class: io.rong.imlib.ConnectionService.6
            @Override // io.rong.imlib.NativeClient.IConnectResultCallback
            public void OnDatabaseOpened(int code, boolean recreate) {
            }

            @Override // io.rong.imlib.NativeClient.IResultCallback
            public void onSuccess(String s) {
                FwLog.write(4, 0, isReconnect ? "L-reconnect-R" : "L-connect-R", "code|sequences|rsn", 0, Integer.valueOf(ConnectionService.this.mRcRetryCount.get()), Integer.valueOf(rsn));
            }

            @Override // io.rong.imlib.NativeClient.IResultCallback
            public void onError(int code) {
                FwLog.write(3, 0, isReconnect ? "L-reconnect-R" : "L-connect-R", "code|network|sequences|rsn", Integer.valueOf(code), DeviceUtils.getNetworkType(ConnectionService.this.mContext), Integer.valueOf(ConnectionService.this.mRcRetryCount.get()), Integer.valueOf(rsn));
            }
        };
        tryConnect(userId, isReconnect, inForeground);
    }

    private String getToken() {
        if (this.mOption == null) {
            return null;
        }
        return this.mOption.getToken();
    }

    private void tryConnect(String userId, boolean isReconnect, final boolean inForeground) {
        ConnectOption connectOption = this.mOption;
        this.mIsForeground = inForeground;
        this.mTcpResultMap.clear();
        if (connectOption == null) {
            OnConnectCmpComplete(IRongCoreEnum.CoreErrorCode.RC_INVALID_PARAMETER_CONNECTION_OPTION_NULL.getValue(), "", 0, 0, "", false);
            return;
        }
        String str = userId == null ? "" : userId;
        List<CmpData> cmpList = CMPStrategy.getInstance().getCmpList();
        List<CmpData> filterCmpList = getFilterCmpList(cmpList);
        if (getLegalCmpList(filterCmpList).isEmpty()) {
            CMPStrategy.getInstance().clearCache(this.mContext);
            OnConnectCmpComplete(IRongCoreEnum.CoreErrorCode.RC_NODE_NOT_FOUND.getValue(), "", 0, 0, "", false);
            return;
        }
        NativeObject.ConnectionEntry[] connectionEntries = getConnectionEntries(filterCmpList);
        NativeClient.getInstance().setCurrentUserId(str);
        boolean zIsMPOpened = NavigationClient.getInstance().isMPOpened(this.mContext);
        boolean zIsUSOpened = NavigationClient.getInstance().isUSOpened(this.mContext);
        boolean zIsGROpened = NavigationClient.getInstance().isGROpened(this.mContext);
        boolean zIsKvStorageEnabled = NavigationCacheHelper.isKvStorageEnabled(this.mContext);
        boolean zIsRepairMsgEnabled = NavigationClient.getInstance().isRepairMsgEnabled(this.mContext);
        boolean zIsUltraGroupEnabled = NavigationClient.getInstance().isUltraGroupEnabled(this.mContext);
        boolean zIsUserProfileEnabled = NavigationClient.getInstance().isUserProfileEnabled(this.mContext);
        int enableChatroomZipConfig = NavigationClient.getInstance().getEnableChatroomZipConfig(this.mContext);
        int subscribeDriven = NavigationClient.getInstance().getSubscribeDriven(this.mContext);
        int eventDriven = NavigationClient.getInstance().getEventDriven(this.mContext);
        boolean zIsEntrustGroupNotify = NavigationClient.getInstance().isEntrustGroupNotify(this.mContext);
        boolean openAnti = NavigationCacheHelper.getOpenAnti(this.mContext);
        RLog.d(TAG, "[connect] device info: " + Build.MANUFACTURER + ", " + Build.MODEL + ", " + Build.VERSION.SDK_INT + ", " + RongCoreClient.getVersion() + ", " + DeviceUtils.getNetworkType(this.mContext) + ", " + DeviceUtils.getTelephonyNetworkOperator(this.mContext));
        RLog.d(TAG, "[connect] tryConnect::cmp:" + SystemUtils.listCmpDataToString(filterCmpList) + ", userId : " + str);
        String clientIp = NavigationCacheHelper.getClientIp(this.mContext);
        if (!NetUtils.isLegalServer(clientIp)) {
            clientIp = "";
        }
        RCIMProxy rCIMProxy = IMProxyManager.getInstance().getRCIMProxy();
        FwLog.write(4, 0, FwLog.LogTag.P_CONNECT_T.getTag(), "use|cache|clientIp|vpn", SystemUtils.listCmpDataToString(filterCmpList), SystemUtils.listCmpDataToString(cmpList), clientIp, Integer.valueOf(NetUtils.checkVPN(this.mContext)));
        boolean z = this.mEnableReconnectKick && isReconnect;
        int groupMessageLimit = zIsGROpened ? NavigationClient.getInstance().getGroupMessageLimit(this.mContext) : 0;
        NavigationCacheHelper.getClientMsgReadCacheTime(this.mContext);
        NavigationCacheHelper.getClientMsgReadCacheCnt(this.mContext);
        NativeObject.ConnectProfile connectProfile = new NativeObject.ConnectProfile();
        connectProfile.setIpv6Preferred(false);
        connectProfile.setPublicService(zIsMPOpened);
        connectProfile.setPushSetting(zIsUSOpened);
        connectProfile.setSdkReconnect(z);
        connectProfile.setGroupMessageLimit(groupMessageLimit);
        connectProfile.setClientIp(clientIp);
        connectProfile.setKvStorageOpened(zIsKvStorageEnabled);
        connectProfile.setIdentification(SignatureUtils.getAppSignatureSHA1(this.mContext));
        connectProfile.setMsgShortagesEnabled(zIsRepairMsgEnabled);
        connectProfile.setAntiEnabled(openAnti);
        connectProfile.setApiReconnect(isReconnect);
        connectProfile.setTokenExt(new Gson().toJson(connectOption.getConnectExt()));
        connectProfile.setUltraGroupEnabled(zIsUltraGroupEnabled);
        connectProfile.setContext(QAStatisticsHelper.INSTANCE.getStatsContextString());
        connectProfile.setCID(QAStatisticsHelper.INSTANCE.getCurrentCid());
        connectProfile.setCallPlusEnabled(getCallPlusEnable());
        connectProfile.setSubDriven(subscribeDriven);
        connectProfile.setUserProfileEnabled(zIsUserProfileEnabled);
        connectProfile.setEventDriven(eventDriven);
        connectProfile.setEnableNtfChangeToOptClient(zIsEntrustGroupNotify);
        connectProfile.setBackupCorruptedDb(this.mIsBackupDb);
        connectProfile.setEnableChatroomGzip(enableChatroomZipConfig);
        connectProfile.setEnableServerDriveUnread(NavigationClient.getInstance().getUnreadCountDroveByServer(this.mContext));
        connectProfile.setIpType(NavigationClient.getInstance().getIPType(this.mContext));
        String excludeLogTag = NavigationCacheHelper.getExcludeLogTag(this.mContext);
        if (TextUtils.isEmpty(excludeLogTag)) {
            excludeLogTag = "";
        }
        connectProfile.setTagBlacklist(excludeLogTag);
        if (rCIMProxy != null) {
            connectProfile.setProxyType(0);
            connectProfile.setProxyHost(rCIMProxy.getHost());
            connectProfile.setProxyPort(rCIMProxy.getPort());
            connectProfile.setProxyName(rCIMProxy.getUserName());
            connectProfile.setProxyPassword(rCIMProxy.getPassword());
        }
        String tokenExceptNavi = NavigationClient.getInstance().getTokenExceptNavi(connectOption.getToken());
        QAStatisticsHelper.INSTANCE.notifyConnectCmpStart(connectionEntries, isReconnect);
        this.mNativeObj.SetNaviInfo(NavigationClient.getInstance().getRcNaviWholeJson());
        int iConnect = this.mNativeObj.Connect(tokenExceptNavi, connectionEntries, str, connectProfile);
        if (iConnect != 0) {
            OnConnectCmpComplete(iConnect, "", -1, 0, "", true);
        }
    }

    private List<URL> getLegalCmpList(List<CmpData> list) {
        ArrayList arrayList = new ArrayList();
        for (CmpData cmpData : new ArrayList(list)) {
            if (cmpData != null) {
                URL legalServer = NetUtils.getLegalServer(cmpData.addr, true);
                if (legalServer != null) {
                    arrayList.add(legalServer);
                } else {
                    FwLog.write(2, 0, "L-check_cmp-S", "cmp", cmpData.addr);
                }
            }
        }
        return arrayList;
    }

    private NativeObject.ConnectionEntry[] getConnectionEntries(List<CmpData> cmpList) {
        List<CmpData> sortedCmpList = getSortedCmpList(cmpList);
        ArrayList arrayList = new ArrayList();
        for (CmpData cmpData : sortedCmpList) {
            URL legalServer = NetUtils.getLegalServer(cmpData.addr, true);
            if (legalServer != null) {
                NativeObject.ConnectionEntry connectionEntry = new NativeObject.ConnectionEntry();
                connectionEntry.setHost(legalServer.getHost().replace("[", "").replace("]", ""));
                connectionEntry.setPort(legalServer.getPort());
                connectionEntry.setMode(cmpData.protocol);
                connectionEntry.setWeight(cmpData.weight);
                connectionEntry.setRace(cmpData.race);
                arrayList.add(connectionEntry);
            }
        }
        RLog.d(TAG, "getConnectionEntries sortList:" + arrayList);
        return (NativeObject.ConnectionEntry[]) arrayList.toArray(new NativeObject.ConnectionEntry[0]);
    }

    private List<CmpData> getSortedCmpList(List<CmpData> cmpList) {
        ArrayList arrayList = new ArrayList();
        for (CmpData cmpData : cmpList) {
            if (cmpData != null) {
                arrayList.add(cmpData);
            }
        }
        ArrayList arrayList2 = new ArrayList(arrayList);
        Collections.sort(arrayList2, new Comparator<CmpData>() { // from class: io.rong.imlib.ConnectionService.7
            @Override // java.util.Comparator
            public int compare(CmpData a, CmpData b) {
                if (a.weight == b.weight) {
                    return 0;
                }
                return a.weight < b.weight ? 1 : -1;
            }
        });
        return arrayList2;
    }

    private List<CmpData> getFilterCmpList(final List<CmpData> cmpList) {
        return getFilterSameTlsCmpList(getFilterSupportCmpList(cmpList));
    }

    private List<CmpData> getFilterSupportCmpList(final List<CmpData> cmpList) {
        if (cmpList == null || cmpList.isEmpty()) {
            return new ArrayList();
        }
        ArrayList arrayList = new ArrayList();
        for (CmpData cmpData : cmpList) {
            if (cmpData != null) {
                if (NegotiateConnectionType.CONN_RTMP.getType() == cmpData.protocol || NegotiateConnectionType.CONN_TLS.getType() == cmpData.protocol) {
                    arrayList.add(cmpData);
                } else if (cmpData.protocol == NegotiateConnectionType.CONN_QUIC.getType() && NegotiateConnectionType.canSupportQuic()) {
                    arrayList.add(cmpData);
                }
            }
        }
        return arrayList;
    }

    private List<CmpData> getFilterSameTlsCmpList(final List<CmpData> cmpList) {
        if (cmpList == null || cmpList.isEmpty()) {
            return new ArrayList();
        }
        ArrayList arrayList = new ArrayList(cmpList);
        for (CmpData cmpData : cmpList) {
            if (cmpData != null && cmpData.protocol == NegotiateConnectionType.CONN_QUIC.getType()) {
                for (CmpData cmpData2 : cmpList) {
                    if (cmpData2 != null && cmpData2.protocol == NegotiateConnectionType.CONN_TLS.getType() && TextUtils.equals(cmpData2.addr, cmpData.addr)) {
                        cmpData.race = true;
                        arrayList.remove(cmpData2);
                    }
                }
            }
        }
        return arrayList;
    }

    private void OnProtocolRmtpComplete(int i, String str, int i2, int i3, String str2) {
        RLog.d(TAG, "[connect] operationComplete status:" + i + ", logInfo:" + str2);
        boolean openTls = NavigationCacheHelper.getOpenTls(this.mContext);
        RCIMProxy rCIMProxy = IMProxyManager.getInstance().getRCIMProxy();
        if (i == 0) {
            CMPStrategy.getInstance().updateSuccessCmpData(this.currentCmpHost, this.currentMode);
            String tag = FwLog.LogTag.P_CONNECT_R.getTag();
            Object[] objArr = new Object[14];
            objArr[0] = this.currentCmpHost;
            objArr[1] = Integer.valueOf(this.currentMode);
            objArr[2] = Integer.valueOf(i);
            objArr[3] = str;
            objArr[4] = Integer.valueOf(i2);
            objArr[5] = Integer.valueOf(i3);
            objArr[6] = DeviceUtils.getNetworkType(this.mContext);
            objArr[7] = 0;
            objArr[8] = rCIMProxy == null ? null : rCIMProxy.getHost();
            objArr[9] = Integer.valueOf(rCIMProxy == null ? -1 : rCIMProxy.getPort());
            objArr[10] = rCIMProxy == null ? null : rCIMProxy.getUserName();
            objArr[11] = rCIMProxy == null ? null : rCIMProxy.getPassword();
            objArr[12] = Integer.valueOf(openTls ? 1 : 0);
            objArr[13] = Integer.valueOf(NetUtils.checkVPN(this.mContext));
            FwLog.write(4, 0, tag, "cmp|protocol|status_code|user_id|native_code|duration|network|proxy|host|port|userName|password|tls|vpn", objArr);
            resetReconnectCount();
            stopRetry();
            stopConnectTimeoutTimer();
            this.mConnectionState.onEvent(i);
            NativeClient.getInstance().setCurrentUserId(str);
            NavigationCacheHelper.saveUserId(this.mContext, str);
            NativeClient.IConnectResultCallback<String> iConnectResultCallback = this.mLogConnectCallback;
            if (iConnectResultCallback != null) {
                iConnectResultCallback.onSuccess(str);
                this.mLogConnectCallback = null;
            }
            responseConnectSuccessBlock(str);
            CMPStrategy.getInstance().onConnected();
            this.mIsReconnect.set(false);
        } else {
            String tag2 = FwLog.LogTag.P_CONNECT_R.getTag();
            Object[] objArr2 = new Object[13];
            objArr2[0] = Integer.valueOf(i);
            objArr2[1] = str;
            objArr2[2] = Integer.valueOf(i2);
            objArr2[3] = Integer.valueOf(i3);
            objArr2[4] = DeviceUtils.getNetworkType(this.mContext);
            objArr2[5] = this.mIsForeground ? "false" : "true";
            objArr2[6] = 0;
            objArr2[7] = rCIMProxy == null ? null : rCIMProxy.getHost();
            objArr2[8] = Integer.valueOf(rCIMProxy == null ? -1 : rCIMProxy.getPort());
            objArr2[9] = rCIMProxy == null ? null : rCIMProxy.getUserName();
            objArr2[10] = rCIMProxy == null ? null : rCIMProxy.getPassword();
            objArr2[11] = Integer.valueOf(openTls ? 1 : 0);
            objArr2[12] = Integer.valueOf(NetUtils.checkVPN(this.mContext));
            FwLog.write(2, 0, tag2, "status_code|user_id|native_code|duration|network|bg|proxy|host|port|userName|password|tls|vpn", objArr2);
            this.mConnectionState.onEvent(i);
            NativeClient.IConnectResultCallback<String> iConnectResultCallback2 = this.mLogConnectCallback;
            if (iConnectResultCallback2 != null) {
                iConnectResultCallback2.onError(i);
                this.mLogConnectCallback = null;
            }
            if (!this.mConnectionState.getCurrentStatus().equals(IRongCoreListener.ConnectionStatusListener.ConnectionStatus.SUSPEND)) {
                responseConnectErrorBlock(i);
            }
            disposeReconnectByErrorCode(i, i2, "OnProtocolRmtpComplete");
        }
        if (needClearNavi(i)) {
            return;
        }
        requestNavi(false, NAVI_CACHE_TIME_OUT);
    }

    public void requestNavi(boolean shouldNotifyObserver, String reason) {
        boolean zIsFetching = NavigationClient.getInstance().isFetching();
        if (NavigationClient.getInstance().isNaviCacheValid(this.mContext, this.mAppKey, getToken()) || zIsFetching || TextUtils.isEmpty(getToken())) {
            return;
        }
        NavigationClient.getInstance().requestNavi(this.mAppKey, getToken(), shouldNotifyObserver, reason);
    }

    private void responseConnectSuccessBlock(final String userId) {
        NativeClient.IConnectResultCallback<String> iConnectResultCallback = this.mConnectResultCallback;
        if (iConnectResultCallback != null) {
            iConnectResultCallback.onSuccess(userId);
            this.mConnectResultCallback = null;
        }
        NativeClient.IConnectResultCallback<String> iConnectResultCallback2 = this.forceReConnectCallback;
        if (iConnectResultCallback2 != null) {
            iConnectResultCallback2.onSuccess(userId);
            this.forceReConnectCallback = null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void responseConnectErrorBlock(final int status) {
        NativeClient.IConnectResultCallback<String> iConnectResultCallback = this.mConnectResultCallback;
        if (iConnectResultCallback != null) {
            iConnectResultCallback.onError(status);
            this.mConnectResultCallback = null;
        }
        NativeClient.IConnectResultCallback<String> iConnectResultCallback2 = this.forceReConnectCallback;
        if (iConnectResultCallback2 != null) {
            iConnectResultCallback2.onError(status);
            this.forceReConnectCallback = null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void OnProtocolRmtpDisconnectedOnHandler(final int status, final int errorCode, final String logInfo) {
        runOnHandler(new ConnectHandlerCallback() { // from class: io.rong.imlib.ConnectionService.8
            @Override // io.rong.imlib.ConnectionService.ConnectHandlerCallback
            public void call() {
                ConnectionService.this.OnProtocolRmtpDisconnected(status, errorCode, logInfo);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void OnProtocolRmtpDisconnected(int status, int errorCode, String logInfo) {
        RLog.i(TAG, "ExceptionListener onError. errorCode: " + status);
        if (status == IRongCoreEnum.CoreErrorCode.RC_UDP_DISCONNECTED.getValue() && errorCode > 0) {
            this.mManualRetryInterval.set(errorCode);
        }
        disposeReconnectByErrorCode(status, errorCode, "OnProtocolRmtpDisconnected");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void OnProtocolTcpCompleteOnHandler(final NativeObject.ConnectionEntry entry) {
        runOnHandler(new ConnectHandlerCallback() { // from class: io.rong.imlib.ConnectionService.9
            @Override // io.rong.imlib.ConnectionService.ConnectHandlerCallback
            public void call() {
                ConnectionService.this.OnProtocolTcpComplete(entry);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void OnProtocolTcpComplete(NativeObject.ConnectionEntry entry) {
        int i;
        RLog.e(TAG, "connectionCollection onComplete:" + entry.toString());
        if (entry.getError() == IRongCoreEnum.CoreErrorCode.RC_CONN_APP_BLOCKED_OR_DELETED.getValue()) {
            this.mIsAppkeyBlocked = true;
        }
        int mode = entry.getMode();
        if (NegotiateConnectionType.CONN_QUIC.getType() == mode && !entry.isQuic()) {
            mode = NegotiateConnectionType.CONN_TLS.getType();
        }
        if (entry.getError() == 0) {
            this.currentCmpHost = entry.getHost() + ":" + entry.getPort();
            this.currentMode = mode;
        } else {
            if (entry.getError() != -1 && entry.getError() != 115) {
                i = 3;
            }
            FwLog.write(i, 0, "P-connect_entry-S", "code|cmp|protocol|duration", Integer.valueOf(entry.getError()), entry.getHost() + ":" + entry.getPort(), Integer.valueOf(mode), Integer.valueOf(entry.getDuration()));
            detectNaviIfNeed(entry.getHost(), entry.getPort(), entry.getError());
        }
        i = 4;
        FwLog.write(i, 0, "P-connect_entry-S", "code|cmp|protocol|duration", Integer.valueOf(entry.getError()), entry.getHost() + ":" + entry.getPort(), Integer.valueOf(mode), Integer.valueOf(entry.getDuration()));
        detectNaviIfNeed(entry.getHost(), entry.getPort(), entry.getError());
    }

    private void detectNaviIfNeed(String host, int port, int code) {
        boolean z;
        if (IRongCoreEnum.CoreErrorCode.RC_CONN_ID_REJECT.getValue() == code || IRongCoreEnum.CoreErrorCode.RC_CONN_USER_OR_PASSWD_ERROR.getValue() == code || IRongCoreEnum.CoreErrorCode.RC_CONN_NOT_AUTHRORIZED.getValue() == code || IRongCoreEnum.CoreErrorCode.RC_CONN_APP_BLOCKED_OR_DELETED.getValue() == code || IRongCoreEnum.CoreErrorCode.RC_CONN_APP_LICENSE_EXPIRED.getValue() == code || IRongCoreEnum.CoreErrorCode.RC_CONN_USER_BLOCKED.getValue() == code || IRongCoreEnum.CoreErrorCode.RC_CONN_USER_ABANDON.getValue() == code || IRongCoreEnum.CoreErrorCode.RC_DISCONN_KICK.getValue() == code || IRongCoreEnum.CoreErrorCode.RC_CONN_OTHER_DEVICE_LOGIN.getValue() == code || IRongCoreEnum.CoreErrorCode.BIZ_ERROR_CLIENT_NOT_INIT.getValue() == code || IRongCoreEnum.CoreErrorCode.PARAMETER_ERROR.getValue() == code || IRongCoreEnum.CoreErrorCode.RC_ENVIRONMENT_ERROR.getValue() == code) {
            return;
        }
        this.mTcpResultMap.put(host + ":" + port, Integer.valueOf(code));
        if (this.mTcpResultMap.size() >= getLegalCmpList(CMPStrategy.getInstance().getCmpList()).size()) {
            Iterator<Map.Entry<String, Integer>> it = this.mTcpResultMap.entrySet().iterator();
            while (true) {
                if (!it.hasNext()) {
                    z = false;
                    break;
                }
                Map.Entry<String, Integer> next = it.next();
                if (next.getValue() != null && next.getValue().intValue() == 0) {
                    z = true;
                    break;
                }
            }
            if (!z) {
                NetDetection.detectNavi(this.mContext, false, new NetDetection.DetectionCallback() { // from class: io.rong.imlib.ConnectionService.10
                    @Override // io.rong.imlib.navigation.NetDetection.DetectionCallback
                    public void onError() {
                    }

                    @Override // io.rong.imlib.navigation.NetDetection.DetectionCallback
                    public void onSuccess(String navi, String ip, String net2) {
                        FwLog.write(2, 0, FwLog.LogTag.L_DETECT_CMP_S.getTag(), "navi|ip|net", navi, ip, net2);
                    }
                });
            }
            this.mTcpResultMap.clear();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void OnProtocolDBOpenedOnHandler(final int code, final boolean recreate) {
        runOnHandler(new ConnectHandlerCallback() { // from class: io.rong.imlib.ConnectionService.11
            @Override // io.rong.imlib.ConnectionService.ConnectHandlerCallback
            public void call() {
                ConnectionService.this.OnProtocolDBOpened(code, recreate);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void OnProtocolDBOpened(int code, boolean recreate) {
        responseDBOpenBlock(code, recreate);
    }

    private void responseDBOpenBlock(final int code, final boolean recreate) {
        RLog.d(TAG, "onDatabaseOpened.");
        NativeClient.IConnectResultCallback<String> iConnectResultCallback = this.mConnectResultCallback;
        if (iConnectResultCallback != null) {
            iConnectResultCallback.OnDatabaseOpened(code, recreate);
        }
        NativeClient.IConnectResultCallback<String> iConnectResultCallback2 = this.forceReConnectCallback;
        if (iConnectResultCallback2 != null) {
            iConnectResultCallback2.OnDatabaseOpened(code, recreate);
        }
    }

    void setReconnectKickEnable(boolean enable) {
        this.mEnableReconnectKick = enable;
    }

    void setProxyAvailableState() {
        runOnHandler(new ConnectHandlerCallback() { // from class: io.rong.imlib.ConnectionService.12
            @Override // io.rong.imlib.ConnectionService.ConnectHandlerCallback
            public void call() {
                if (ConnectionService.this.mConnectionState.getCurrentStatus().equals(IRongCoreListener.ConnectionStatusListener.ConnectionStatus.CONNECTED) || ConnectionService.this.mRcRetryCount.get() < 10) {
                    return;
                }
                RLog.e(ConnectionService.TAG, "proxy not available, the connection will not continue");
                ConnectionService.this.disposeReconnectByErrorCode(IRongCoreEnum.CoreErrorCode.RC_CONN_PROXY_UNAVAILABLE.getValue(), -1, IRongCoreEnum.CoreErrorCode.RC_CONN_PROXY_UNAVAILABLE.name());
                ConnectionService.this.responseConnectErrorBlock(IRongCoreEnum.CoreErrorCode.RC_CONN_PROXY_UNAVAILABLE.getValue());
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setIpcConnectTimeOut() {
        runOnHandler(new ConnectHandlerCallback() { // from class: io.rong.imlib.ConnectionService.13
            @Override // io.rong.imlib.ConnectionService.ConnectHandlerCallback
            public void call() {
                if (ConnectionService.this.mConnectionState.getCurrentStatus().equals(IRongCoreListener.ConnectionStatusListener.ConnectionStatus.CONNECTED)) {
                    return;
                }
                RLog.e(ConnectionService.TAG, "IM reconnect timeout, the connection will not continue");
                FwLog.write(2, 0, FwLog.LogTag.L_CONNECT_S.getTag(), "cid|code", QAStatisticsHelper.INSTANCE.getCurrentCid(), Integer.valueOf(IRongCoreEnum.CoreErrorCode.RC_CONNECT_TIMEOUT.getValue()));
                ConnectionService.this.disposeReconnectByErrorCode(IRongCoreEnum.CoreErrorCode.RC_CONNECT_TIMEOUT.getValue(), -1, IRongCoreEnum.CoreErrorCode.RC_CONNECT_TIMEOUT.name());
                ConnectionService.this.responseConnectErrorBlock(IRongCoreEnum.CoreErrorCode.RC_CONNECT_TIMEOUT.getValue());
            }
        });
    }

    void initIPCEnviroment(ConnectOption option, int status) {
        this.mOption = option;
        this.mConnectionState.initConnectStatus(status);
    }

    public IRongCoreListener.ConnectionStatusListener.ConnectionStatus getCurrentConnectStatus() {
        return getConnectionState().getCurrentStatus();
    }

    ConnectionState getConnectionState() {
        return this.mConnectionState;
    }

    protected void forceReconnectOnHandler(final NativeClient.IConnectResultCallback<String> callback) {
        runOnHandler(new ConnectHandlerCallback() { // from class: io.rong.imlib.ConnectionService.14
            @Override // io.rong.imlib.ConnectionService.ConnectHandlerCallback
            public void call() {
                ConnectionService.this.forceReconnect(callback);
            }
        });
    }

    protected void notifyAppNetworkChanged() {
        runOnHandler(new ConnectHandlerCallback() { // from class: io.rong.imlib.ConnectionService.15
            @Override // io.rong.imlib.ConnectionService.ConnectHandlerCallback
            public void call() {
                if (NetUtils.isNetWorkConnectedOrConnecting(ConnectionService.this.mContext)) {
                    ConnectionService.this.resetReconnectCount();
                    ConnectionService connectionService = ConnectionService.this;
                    connectionService.connectServer(connectionService.mOption, true, ConnectionService.this.mIsForeground, IRongCoreEnum.ConnectReason.NETWORK_CHANGE_CONNECT.value, ConnectionService.this.mRcRetryCount.get());
                } else {
                    NativeClient.getInstance().notifyNetworkUnavailable();
                    ConnectionService.this.mConnectionState.networkUnavailable();
                }
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void forceReconnect(NativeClient.IConnectResultCallback<String> callback) {
        getInstance().stopRetry();
        getInstance().resetReconnectCount();
        this.forceReConnectCallback = callback;
        getInstance().disposeReconnectByErrorCode(-100, 0, "forceReconnect");
    }

    private static class SingleHolder {
        static ConnectionService instance = new ConnectionService();

        private SingleHolder() {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void OnConnectCmpCompleteOnHandler(final int status, final String userId, final int code, final int duration, final String logInfo, final boolean reportStatistics) {
        runOnHandler(new ConnectHandlerCallback() { // from class: io.rong.imlib.ConnectionService.16
            @Override // io.rong.imlib.ConnectionService.ConnectHandlerCallback
            public void call() {
                ConnectionService.this.OnConnectCmpComplete(status, userId, code, duration, logInfo, reportStatistics);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void OnConnectCmpComplete(final int status, final String userId, final int code, final int duration, final String logInfo, final boolean reportStatistics) {
        OnProtocolRmtpComplete(status, userId, code, duration, logInfo);
    }

    private class ConnectStatusListener implements NativeObject.ConnectionStatusListener {
        private ConnectStatusListener() {
        }

        @Override // io.rong.imlib.NativeObject.ConnectionStatusListener
        public void OnHandshakeComplete(final NativeObject.ConnectionEntry entry, String statsContext) {
            QAStatisticsHelper.INSTANCE.notifyTcpCompleteAfterProtocol(entry, statsContext);
            ConnectionService.this.OnProtocolTcpCompleteOnHandler(entry);
        }

        @Override // io.rong.imlib.NativeObject.ConnectionStatusListener
        public void OnRmtpComplete(final int status, final String userId, final int code, final int duration, final String logInfo, String statsContext, String cid, String ssid) {
            QAStatisticsHelper.INSTANCE.notifyRmtpCompleteAfterProtocol(status, code, duration, statsContext, cid, ssid);
            ConnectionService.this.OnConnectCmpCompleteOnHandler(status, userId, code, duration, logInfo, true);
        }

        @Override // io.rong.imlib.NativeObject.ConnectionStatusListener
        public void OnRmtpDisconnected(final int status, final int errorCode, final long connectDuration, final String logInfo, String statsContext) {
            QAStatisticsHelper.INSTANCE.notifyRmtpDisconnectAfterProtocol(status, errorCode, connectDuration, statsContext);
            ConnectionService.this.OnProtocolRmtpDisconnectedOnHandler(status, errorCode, logInfo);
            ConnectionService.this.updateErrorCmpData(status, connectDuration);
        }

        @Override // io.rong.imlib.NativeObject.ConnectionStatusListener
        public void OnPongReceived() {
            HeartBeatManager.getInstance().onReceivePong();
        }

        @Override // io.rong.imlib.NativeObject.ConnectionStatusListener
        public void OnDatabaseOpened(final int code, final boolean recreate, final int recreateReason) {
            ConnectionService.this.OnProtocolDBOpenedOnHandler(code, recreate);
        }

        @Override // io.rong.imlib.NativeObject.ConnectionStatusListener
        public void OnDatabaseUpgradeStart() {
            if (ConnectionService.this.mDataBaseListener != null) {
                try {
                    ConnectionService.this.mDataBaseListener.databaseUpgradeWillStart();
                } catch (RemoteException e) {
                    FwLogUtil.handleRemoteException(e, NativeClient.getApplicationContext());
                }
            }
        }

        @Override // io.rong.imlib.NativeObject.ConnectionStatusListener
        public void OnDatabaseUpgrading(int progress) {
            if (ConnectionService.this.mDataBaseListener != null) {
                try {
                    ConnectionService.this.mDataBaseListener.databaseIsUpgrading(progress);
                } catch (RemoteException e) {
                    FwLogUtil.handleRemoteException(e, NativeClient.getApplicationContext());
                }
            }
        }

        @Override // io.rong.imlib.NativeObject.ConnectionStatusListener
        public void OnDatabaseUpgradeComplete(int code) {
            if (ConnectionService.this.mDataBaseListener != null) {
                try {
                    ConnectionService.this.mDataBaseListener.databaseUpgradeDidComplete(code);
                } catch (RemoteException e) {
                    FwLogUtil.handleRemoteException(e, NativeClient.getApplicationContext());
                }
            }
        }
    }

    public void addDatabaseStatusListener(IOnDatabaseStatusListener listener) {
        this.mDataBaseListener = listener;
    }

    public void removeDatabaseStatusListener(IOnDatabaseStatusListener listener) {
        this.mDataBaseListener = null;
    }

    private boolean shouldUpdateErrorCmpData(int errorCode) {
        if (errorCode == IRongCoreEnum.CoreErrorCode.RC_CONNECTION_RESET_BY_PEER.getValue() || errorCode == IRongCoreEnum.CoreErrorCode.RC_CONN_ACK_TIMEOUT.getValue() || errorCode == IRongCoreEnum.CoreErrorCode.RC_TCP_DISCONNECTED_NO_RMTP.getValue()) {
            return true;
        }
        return errorCode == IRongCoreEnum.CoreErrorCode.RC_PONG_RECV_FAIL.getValue() && NetUtils.isNetWorkAvailable(this.mContext);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void updateErrorCmpData(int status, final long connectDuration) {
        if (!shouldUpdateErrorCmpData(status) && status != IRongCoreEnum.CoreErrorCode.RC_PONG_RECV_FAIL.getValue() && connectDuration >= 0 && connectDuration <= 1000) {
            CMPStrategy.getInstance().updateErrorCmpData();
        }
    }

    private class ReconnectRunnable implements Runnable {
        private int mRetryCountOfRunnable;
        private int mRsnOfRunnable;

        ReconnectRunnable(int rsn, int retryCount) {
            RLog.d(ConnectionService.TAG, "ReconnectRunnable");
            this.mRsnOfRunnable = rsn;
            this.mRetryCountOfRunnable = retryCount;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (ConnectionService.this.mOption != null) {
                boolean z = ConnectionService.this.mIsReconnect.get();
                boolean z2 = ConnectionService.this.mInForeground.get();
                RLog.d(ConnectionService.TAG, "ReconnectRunnable, count = " + ConnectionService.this.mRcRetryCount.get() + ", reConnect =" + z + ", isForground = " + z2);
                ConnectionService connectionService = ConnectionService.this;
                connectionService.connectServer(connectionService.mOption, z, z2, this.mRsnOfRunnable, this.mRetryCountOfRunnable);
            }
            ConnectionService.this.mReconnectRunnable = null;
        }
    }

    private class NaviObserver implements NavigationObserver {
        private boolean mInForegroundOfObserver;
        private boolean mIsReconnectOfObserver;
        private int mRsnOfObserver;

        @Override // io.rong.imlib.navigation.NavigationObserver
        public void onUpdate(String reason) {
        }

        private NaviObserver() {
        }

        protected void doUpdate(int rsn, boolean isReconnect, boolean isForground) {
            this.mRsnOfObserver = rsn;
            this.mIsReconnectOfObserver = isReconnect;
            this.mInForegroundOfObserver = isForground;
        }

        @Override // io.rong.imlib.navigation.NavigationObserver
        public void onSuccess(final String userId) {
            if (!Thread.currentThread().equals(ConnectionService.this.mHandler.getLooper().getThread())) {
                ConnectionService.this.mHandler.post(new Runnable() { // from class: io.rong.imlib.ConnectionService.NaviObserver.1
                    @Override // java.lang.Runnable
                    public void run() {
                        NaviObserver.this.onSuccess(userId);
                    }
                });
                return;
            }
            RLog.d(ConnectionService.TAG, "[connect] get cmp success");
            boolean privateCloudConfig = NavigationCacheHelper.getPrivateCloudConfig(ConnectionService.this.mContext);
            FwLog.write(4, 0, "L-Env-S", "private", Boolean.valueOf(privateCloudConfig));
            ConnectionService.this.mNativeObj.SetEnvironment(privateCloudConfig);
            ConnectionService.this.internalConnect(userId, this.mIsReconnectOfObserver, this.mInForegroundOfObserver, this.mRsnOfObserver);
        }

        @Override // io.rong.imlib.navigation.NavigationObserver
        public void onSuccess(final String userId, final String reason) {
            if (!Thread.currentThread().equals(ConnectionService.this.mHandler.getLooper().getThread())) {
                ConnectionService.this.mHandler.post(new Runnable() { // from class: io.rong.imlib.ConnectionService.NaviObserver.2
                    @Override // java.lang.Runnable
                    public void run() {
                        NaviObserver.this.onSuccess(userId, reason);
                    }
                });
                return;
            }
            RLog.d(ConnectionService.TAG, "[connect] get cmp success," + userId + RtsLogConst.COMMA + reason);
            if (TextUtils.isEmpty(reason)) {
                onSuccess(userId);
            }
        }

        @Override // io.rong.imlib.navigation.NavigationObserver
        public void onError(final String userId, final int errorCode) {
            if (!Thread.currentThread().equals(ConnectionService.this.mHandler.getLooper().getThread())) {
                ConnectionService.this.mHandler.post(new Runnable() { // from class: io.rong.imlib.ConnectionService.NaviObserver.3
                    @Override // java.lang.Runnable
                    public void run() {
                        NaviObserver.this.onError(userId, errorCode);
                    }
                });
                return;
            }
            RLog.e(ConnectionService.TAG, "[connect] get cmp error, errorCode = " + errorCode);
            if (IRongCoreEnum.CoreErrorCode.RC_CONN_USER_OR_PASSWD_ERROR.getValue() != errorCode && IRongCoreEnum.CoreErrorCode.RC_ENVIRONMENT_ERROR.getValue() != errorCode) {
                boolean privateCloudConfig = NavigationCacheHelper.getPrivateCloudConfig(ConnectionService.this.mContext);
                List<CmpData> cmpList = CMPStrategy.getInstance().getCmpList();
                if (cmpList != null && !cmpList.isEmpty()) {
                    FwLog.write(4, 0, "L-Env-S", "private:", Boolean.valueOf(privateCloudConfig));
                    ConnectionService.this.mNativeObj.SetEnvironment(privateCloudConfig);
                    ConnectionService.this.internalConnect(userId, this.mIsReconnectOfObserver, this.mInForegroundOfObserver, this.mRsnOfObserver);
                } else {
                    ConnectionService.this.disposeReconnectByErrorCode(errorCode, -1, "NaviCmpListEmpty");
                }
                if (errorCode == 30008) {
                    FwLog.write(2, 0, "P-rtcon-E", "code|method|nativeCode|sessionId|seq_id", Integer.valueOf(errorCode), "navi", 0, 0, "0");
                    return;
                }
                return;
            }
            ConnectionService.this.disposeReconnectByErrorCode(errorCode, -1, "NaviError");
            ConnectionService.this.responseConnectErrorBlock(errorCode);
        }
    }

    protected Handler getConnectHandler() {
        return this.mHandler;
    }

    protected void updateConnectReason(int reason) {
        this.mRsn = reason;
    }

    protected void runOnHandler(final ConnectHandlerCallback callback) {
        if (callback == null) {
            return;
        }
        if (!Thread.currentThread().equals(this.mHandler.getLooper().getThread())) {
            this.mHandler.post(new Runnable() { // from class: io.rong.imlib.ConnectionService.17
                @Override // java.lang.Runnable
                public void run() {
                    callback.call();
                }
            });
        } else {
            callback.call();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean isConnectionExist(int rsn) {
        if (rsn == IRongCoreEnum.ConnectReason.IPC_DISCONNECT.value) {
            return false;
        }
        IRongCoreListener.ConnectionStatusListener.ConnectionStatus currentConnectStatus = getCurrentConnectStatus();
        return IRongCoreListener.ConnectionStatusListener.ConnectionStatus.CONNECTING.equals(currentConnectStatus) || IRongCoreListener.ConnectionStatusListener.ConnectionStatus.SUSPEND.equals(currentConnectStatus) || IRongCoreListener.ConnectionStatusListener.ConnectionStatus.CONNECTED.equals(currentConnectStatus) || IRongCoreListener.ConnectionStatusListener.ConnectionStatus.NETWORK_UNAVAILABLE.equals(currentConnectStatus);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void startConnectTimeoutTimer(ConnectOption option) {
        int timeLimit = option != null ? option.getTimeLimit() : 0;
        if (timeLimit <= 0) {
            return;
        }
        stopConnectTimeoutTimer();
        this.connectTimeoutTimer = new Timer();
        this.connectTimeoutTimer.schedule(new TimerTask() { // from class: io.rong.imlib.ConnectionService.18
            @Override // java.util.TimerTask, java.lang.Runnable
            public void run() {
                ConnectionService.this.setIpcConnectTimeOut();
            }
        }, timeLimit * 1000);
    }

    private void stopConnectTimeoutTimer() {
        Timer timer = this.connectTimeoutTimer;
        if (timer != null) {
            timer.cancel();
            this.connectTimeoutTimer = null;
        }
    }

    private boolean getCallPlusEnable() throws ClassNotFoundException {
        Boolean bool = this.mIsCallPlusEnable;
        if (bool != null) {
            return bool.booleanValue();
        }
        try {
            Class.forName("cn.rongcloud.callplus.api.RCCallPlusClient");
            this.mIsCallPlusEnable = true;
        } catch (ClassNotFoundException unused) {
            this.mIsCallPlusEnable = false;
        }
        return this.mIsCallPlusEnable.booleanValue();
    }

    public boolean isAppkeyBlocked() {
        return this.mIsAppkeyBlocked;
    }
}
