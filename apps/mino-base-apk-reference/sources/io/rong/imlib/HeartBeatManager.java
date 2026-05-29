package io.rong.imlib;

import android.content.Context;
import android.os.PowerManager;
import android.os.SystemClock;
import android.text.TextUtils;
import androidx.media3.exoplayer.ExoPlayer;
import io.rong.common.WakeLockUtils;
import io.rong.common.fwlog.FwLog;
import io.rong.common.rlog.RLog;
import io.rong.imlib.ConnectionService;
import io.rong.imlib.IRongCoreListener;
import io.rong.imlib.NativeClient;
import io.rong.imlib.NativeObject;
import io.rong.imlib.model.InitOption;
import io.rong.imlib.stats.StatsDataManager;
import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedList;
import java.util.List;
import java.util.Objects;
import java.util.Timer;
import java.util.TimerTask;

/* loaded from: classes2.dex */
public class HeartBeatManager {
    private static final long PING_ACQUIRE_WAKELOCK_TIME = 1000;
    private static final int PING_PERIOD = 15000;
    private static final int PING_TIMEOUT_TIME_ERROR = 1000;
    private static final int SERVER_TIME_OUT = 300000;
    private static final String TAG = "heartBeatManager";
    private final int PINT_TIME_OUT_QUIC;
    private volatile long acquireWakeLockTime;
    private volatile boolean firstForegroundPingCheck;
    private volatile int heartBeatInterval;
    private HeartBeatListener heartBeatListener;
    private final List<PingInfo> heartBeatQueue;
    private volatile boolean isBackground;
    private volatile long lastPongOrConnectedTime;
    private long mFirstPingTimeout;
    private volatile int mPingTimeoutNumbers;
    private PowerManager.WakeLock mRunWakeLock;
    private NativeObject nativeObject;
    private PowerManager pm;
    private Timer timer;

    interface HeartBeatListener {
        void onPongReceiveFail(PingFailedReason reason);
    }

    public enum PingFailedReason {
        LOST_PONG_LIMIT,
        SERVER_TIMEOUT,
        FIRST_PING_TIMEOUT,
        RECEIVE_PONG_TIMEOUT,
        NO_CONNECTED_FIRST_FOREGROUND
    }

    private HeartBeatManager() {
        this.mRunWakeLock = null;
        this.heartBeatQueue = Collections.synchronizedList(new LinkedList());
        this.PINT_TIME_OUT_QUIC = 30000;
        this.mFirstPingTimeout = ExoPlayer.DEFAULT_DETACH_SURFACE_TIMEOUT_MS;
        this.acquireWakeLockTime = 1000L;
        this.heartBeatInterval = PING_PERIOD;
        this.mPingTimeoutNumbers = 6;
    }

    void updatePingTimeoutNumbers(InitOption initOption) {
        InitOption.HeartbeatLevel heartbeatLevel;
        if (initOption == null || (heartbeatLevel = initOption.getHeartbeatLevel()) == null) {
            return;
        }
        if (heartbeatLevel.getValue() < InitOption.HeartbeatLevel.URGENT.getValue()) {
            this.mPingTimeoutNumbers = InitOption.HeartbeatLevel.URGENT.getValue();
        } else if (heartbeatLevel.getValue() > InitOption.HeartbeatLevel.NORMAL.getValue()) {
            this.mPingTimeoutNumbers = InitOption.HeartbeatLevel.NORMAL.getValue();
        } else {
            this.mPingTimeoutNumbers = heartbeatLevel.getValue();
        }
    }

    public void setFirstPingTimeout(int pingTimeout) {
        if (pingTimeout > 0) {
            this.mFirstPingTimeout = pingTimeout;
        }
    }

    static class HeartBeatManagerHolder {
        static final HeartBeatManager instance = new HeartBeatManager();

        HeartBeatManagerHolder() {
        }
    }

    public static HeartBeatManager getInstance() {
        return HeartBeatManagerHolder.instance;
    }

    void setHeartBeatListener(HeartBeatListener heartBeatListener) {
        this.heartBeatListener = heartBeatListener;
    }

    void init(NativeObject nativeObject, RCConfiguration configuration) {
        RLog.d(TAG, "init : " + nativeObject);
        this.nativeObject = nativeObject;
        initConfig(configuration);
    }

    private void initConfig(RCConfiguration configuration) {
        RLog.d(TAG, "initConfig");
        try {
            this.acquireWakeLockTime = Long.parseLong(configuration.getHeartbeatAcquireTime());
        } catch (Exception unused) {
            this.acquireWakeLockTime = 1000L;
            RLog.e(TAG, "Read config file exception. Use default heartbeat time value.");
        }
        if (this.acquireWakeLockTime < 1000) {
            this.acquireWakeLockTime = 1000L;
        }
        this.heartBeatInterval = configuration.getHeartBeatInterval();
    }

    void ping(final Context context) {
        RLog.d(TAG, "ping");
        ConnectionService.getInstance().runOnHandler(new ConnectionService.ConnectHandlerCallback() { // from class: io.rong.imlib.HeartBeatManager.1
            @Override // io.rong.imlib.ConnectionService.ConnectHandlerCallback
            public void call() {
                HeartBeatManager.this.acquirePingWakeLock(context);
                FwLog.write(4, 0, FwLog.LogTag.L_PING_S.getTag(), "time", Long.valueOf(SystemClock.elapsedRealtime()));
                if (HeartBeatManager.this.nativeObject != null) {
                    HeartBeatManager.this.enqueue(SystemClock.elapsedRealtime(), HeartBeatManager.this.nativeObject.ping(), true);
                    HeartBeatManager.this.scheduleHeartbeat(context);
                }
            }
        });
    }

    void sendPing(final Context context) {
        if (this.nativeObject == null) {
            return;
        }
        ConnectionService.getInstance().runOnHandler(new ConnectionService.ConnectHandlerCallback() { // from class: io.rong.imlib.HeartBeatManager.2
            @Override // io.rong.imlib.ConnectionService.ConnectHandlerCallback
            public void call() {
                RLog.d(HeartBeatManager.TAG, "sendPing");
                HeartBeatManager.this.acquirePingWakeLock(context);
                FwLog.write(4, 0, FwLog.LogTag.L_PING_S.getTag(), "time", Long.valueOf(SystemClock.elapsedRealtime()));
                HeartBeatManager.this.enqueue(SystemClock.elapsedRealtime(), HeartBeatManager.this.nativeObject.ping(), false);
            }
        });
    }

    void scheduleHeartbeat(final Context context) {
        ConnectionService.getInstance().runOnHandler(new ConnectionService.ConnectHandlerCallback() { // from class: io.rong.imlib.HeartBeatManager.3
            @Override // io.rong.imlib.ConnectionService.ConnectHandlerCallback
            public void call() {
                RLog.d(HeartBeatManager.TAG, "scheduleHeartbeat");
                WakeLockUtils.scheduleHeartbeat(context);
            }
        });
    }

    void removeHeartbeatFromAM(final Context context) {
        ConnectionService.getInstance().runOnHandler(new ConnectionService.ConnectHandlerCallback() { // from class: io.rong.imlib.HeartBeatManager.4
            @Override // io.rong.imlib.ConnectionService.ConnectHandlerCallback
            public void call() {
                RLog.d(HeartBeatManager.TAG, "cancelHeartbeat");
                WakeLockUtils.cancelHeartbeat(context);
            }
        });
    }

    void cancelSDKHeartBeat(final Context context) {
        ConnectionService.getInstance().runOnHandler(new ConnectionService.ConnectHandlerCallback() { // from class: io.rong.imlib.HeartBeatManager.5
            @Override // io.rong.imlib.ConnectionService.ConnectHandlerCallback
            public void call() {
                RLog.d(HeartBeatManager.TAG, "cancelSDKHeartBeat");
                FwLog.write(3, 0, FwLog.LogTag.L_PING_S.getTag(), DataBuriedHelper.CANCEL, true);
                WakeLockUtils.disableSDKHeartBeat(context);
            }
        });
    }

    void onReceivePong() {
        ConnectionService.getInstance().runOnHandler(new ConnectionService.ConnectHandlerCallback() { // from class: io.rong.imlib.HeartBeatManager.6
            @Override // io.rong.imlib.ConnectionService.ConnectHandlerCallback
            public void call() {
                PingInfo pingInfo;
                long jElapsedRealtime = SystemClock.elapsedRealtime();
                HeartBeatManager.this.lastPongOrConnectedTime = jElapsedRealtime;
                List list = HeartBeatManager.this.heartBeatQueue;
                if (list.size() == 1 && (pingInfo = HeartBeatManager.this.getPingInfo(0)) != null) {
                    StatsDataManager.getInstance().recordPing((int) (jElapsedRealtime - pingInfo.getTimestamp()));
                }
                boolean zIsPingTimeOut = HeartBeatManager.this.isPingTimeOut(jElapsedRealtime);
                RLog.d(HeartBeatManager.TAG, "dequeue，isTimeOut = " + zIsPingTimeOut);
                if (zIsPingTimeOut) {
                    FwLog.write(3, 0, FwLog.LogTag.L_PING_CHECK_S.getTag(), "lastTime|timeout|reason", Long.valueOf(HeartBeatManager.this.lastPongOrConnectedTime), 300000, PingFailedReason.RECEIVE_PONG_TIMEOUT);
                    HeartBeatManager.this.resetQueueAndReconnect(PingFailedReason.RECEIVE_PONG_TIMEOUT);
                } else if (!list.isEmpty()) {
                    list.remove(0);
                }
                HeartBeatManager.this.releasePingWakeLock();
            }
        });
    }

    void onConnectionStatusChange(final Context context, final int status) {
        ConnectionService.getInstance().runOnHandler(new ConnectionService.ConnectHandlerCallback() { // from class: io.rong.imlib.HeartBeatManager.7
            @Override // io.rong.imlib.ConnectionService.ConnectHandlerCallback
            public void call() {
                if (status == IRongCoreListener.ConnectionStatusListener.ConnectionStatus.CONNECTED.getValue()) {
                    HeartBeatManager.this.lastPongOrConnectedTime = SystemClock.elapsedRealtime();
                    if (HeartBeatManager.this.isBackground) {
                        HeartBeatManager.this.stopReplenishHeartbeat();
                        return;
                    } else {
                        HeartBeatManager.this.heartBeatQueue.clear();
                        HeartBeatManager.this.startReplenishHeartbeatOnConnectHanlder();
                        return;
                    }
                }
                HeartBeatManager.this.removeHeartbeatFromAM(context);
                HeartBeatManager.this.heartBeatQueue.clear();
                HeartBeatManager.this.stopReplenishHeartbeat();
            }
        });
    }

    void onAppBackgroundChanged(final boolean isBackground) {
        ConnectionService.getInstance().runOnHandler(new ConnectionService.ConnectHandlerCallback() { // from class: io.rong.imlib.HeartBeatManager.8
            @Override // io.rong.imlib.ConnectionService.ConnectHandlerCallback
            public void call() {
                HeartBeatManager.getInstance().isBackground = isBackground;
                IRongCoreListener.ConnectionStatusListener.ConnectionStatus currentStatus = ConnectionService.getInstance().getConnectionState().getCurrentStatus();
                if (!isBackground) {
                    HeartBeatManager.this.onForeground(currentStatus.getValue());
                    return;
                }
                if (currentStatus != IRongCoreListener.ConnectionStatusListener.ConnectionStatus.CONNECTED) {
                    HeartBeatManager.this.heartBeatQueue.clear();
                }
                HeartBeatManager.this.stopReplenishHeartbeat();
            }
        });
    }

    static int getPingOutTime() {
        if (CMPStrategy.getInstance().isQuicForConnectedCmp()) {
            Objects.requireNonNull(getInstance());
            return 30000;
        }
        return getInstance().heartBeatInterval * getInstance().mPingTimeoutNumbers;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void stopReplenishHeartbeat() {
        if (this.timer != null) {
            FwLog.write(4, 0, FwLog.LogTag.L_PING_S.getTag(), "interval|enabled", this.heartBeatInterval, false);
            this.timer.cancel();
            this.timer = null;
            RLog.d(TAG, "stop replenish heartbeat");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void onForeground(int state) {
        if (state == IRongCoreListener.ConnectionStatusListener.ConnectionStatus.CONNECTED.getValue()) {
            long jElapsedRealtime = SystemClock.elapsedRealtime() - this.lastPongOrConnectedTime;
            if (jElapsedRealtime >= 300000) {
                FwLog.write(3, 0, FwLog.LogTag.L_PING_CHECK_S.getTag(), "lastTime|diff|timeout|reason", Long.valueOf(this.lastPongOrConnectedTime), Long.valueOf(jElapsedRealtime), 300000, PingFailedReason.SERVER_TIMEOUT);
                resetQueueAndReconnect(PingFailedReason.SERVER_TIMEOUT);
                return;
            } else {
                this.heartBeatQueue.clear();
                sendFirstForegroundPing();
                return;
            }
        }
        if (TextUtils.isEmpty(NativeClient.getInstance().getCurrentUserId())) {
            FwLog.write(3, 0, FwLog.LogTag.L_PING_CHECK_S.getTag(), "lastTime|diff|timeout|state|reason|info", Long.valueOf(this.lastPongOrConnectedTime), Long.valueOf(SystemClock.elapsedRealtime() - this.lastPongOrConnectedTime), 300000, Integer.valueOf(state), PingFailedReason.NO_CONNECTED_FIRST_FOREGROUND, "userId is empty");
            return;
        }
        this.heartBeatQueue.clear();
        stopReplenishHeartbeat();
        FwLog.write(3, 0, FwLog.LogTag.L_PING_CHECK_S.getTag(), "lastTime|diff|timeout|state|reason", Long.valueOf(this.lastPongOrConnectedTime), Long.valueOf(SystemClock.elapsedRealtime() - this.lastPongOrConnectedTime), 300000, Integer.valueOf(state), PingFailedReason.NO_CONNECTED_FIRST_FOREGROUND);
        resetQueueAndReconnect(PingFailedReason.NO_CONNECTED_FIRST_FOREGROUND);
    }

    private void sendFirstForegroundPing() {
        ConnectionService.getInstance().runOnHandler(new ConnectionService.ConnectHandlerCallback() { // from class: io.rong.imlib.HeartBeatManager.9
            @Override // io.rong.imlib.ConnectionService.ConnectHandlerCallback
            public void call() {
                FwLog.write(4, 0, FwLog.LogTag.L_PING_S.getTag(), "interval|isFirst", HeartBeatManager.this.mFirstPingTimeout, true);
                HeartBeatManager.this.firstForegroundPingCheck = true;
                HeartBeatManager.this.enqueue(SystemClock.elapsedRealtime(), HeartBeatManager.this.nativeObject.ping(), false);
                ConnectionService.getInstance().getConnectHandler().postDelayed(new Runnable() { // from class: io.rong.imlib.HeartBeatManager.9.1
                    @Override // java.lang.Runnable
                    public void run() {
                        if (HeartBeatManager.this.isFirstPingTimeout()) {
                            FwLog.write(3, 0, FwLog.LogTag.L_PING_CHECK_S.getTag(), "lastTime|timeout|isFirst|reason", Long.valueOf(HeartBeatManager.this.lastPongOrConnectedTime), Long.valueOf(HeartBeatManager.this.mFirstPingTimeout), true, PingFailedReason.FIRST_PING_TIMEOUT);
                            HeartBeatManager.this.resetQueueAndReconnect(PingFailedReason.FIRST_PING_TIMEOUT);
                            RLog.d(HeartBeatManager.TAG, "timer check time = " + SystemClock.elapsedRealtime() + ",isTimeOut = true");
                        } else {
                            FwLog.write(4, 0, FwLog.LogTag.L_PING_S.getTag(), "firstPing|interval|enabled", DataBuriedHelper.SUCCESS, Integer.valueOf(HeartBeatManager.this.heartBeatInterval), "polling");
                            RLog.d(HeartBeatManager.TAG, "timer check time = " + SystemClock.elapsedRealtime() + ",isTimeOut = false");
                            if (!HeartBeatManager.this.isBackground) {
                                HeartBeatManager.this.startReplenishHeartbeatOnConnectHanlder();
                            } else {
                                RLog.d(HeartBeatManager.TAG, "app is background ,needn't start");
                            }
                        }
                    }
                }, HeartBeatManager.this.mFirstPingTimeout);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean isFirstPingTimeout() {
        ArrayList arrayList = new ArrayList(this.heartBeatQueue);
        if (arrayList.size() == 2) {
            return true;
        }
        if (arrayList.size() != 1) {
            return false;
        }
        PingInfo pingInfo = getPingInfo(0);
        return (pingInfo == null || pingInfo.isBackgroundPing()) ? false : true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void acquirePingWakeLock(Context context) {
        PowerManager powerManager;
        if (this.pm == null) {
            RLog.d(TAG, "acquirePingWakeLock pm is null");
            this.pm = (PowerManager) context.getApplicationContext().getSystemService("power");
        }
        if (this.mRunWakeLock == null && (powerManager = this.pm) != null) {
            this.mRunWakeLock = powerManager.newWakeLock(1, "HeartBeatManager:run");
        }
        PowerManager.WakeLock wakeLock = this.mRunWakeLock;
        if (wakeLock == null || wakeLock.isHeld()) {
            return;
        }
        try {
            RLog.d(TAG, "acquirePingWakeLock");
            this.mRunWakeLock.acquire(this.acquireWakeLockTime);
        } catch (SecurityException unused) {
            RLog.d(TAG, "acquirePingWakeLock,no WAKE_LOCK permission.");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void releasePingWakeLock() {
        PowerManager.WakeLock wakeLock = this.mRunWakeLock;
        if (wakeLock == null || !wakeLock.isHeld()) {
            return;
        }
        try {
            try {
                RLog.d(TAG, "releasePingWakeLock");
                this.mRunWakeLock.setReferenceCounted(false);
                this.mRunWakeLock.release();
            } catch (Exception e) {
                RLog.e(TAG, "releasePingWakeLock exception ", e);
            }
        } finally {
            this.mRunWakeLock = null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void enqueue(long ts, int pingResponseCode, boolean isBackground) {
        boolean zIsPingTimeOut = isPingTimeOut(ts);
        RLog.d(TAG, "enqueue pingCode =" + pingResponseCode + ",time=" + ts + ",isTimeOut = " + zIsPingTimeOut);
        if (zIsPingTimeOut) {
            FwLog.write(3, 0, FwLog.LogTag.L_PING_CHECK_S.getTag(), "queueSize|isBackground|reason", Integer.valueOf(this.heartBeatQueue.size()), Boolean.valueOf(isBackground), PingFailedReason.LOST_PONG_LIMIT);
            resetQueueAndReconnect(PingFailedReason.LOST_PONG_LIMIT);
        } else if (pingResponseCode == 0) {
            this.heartBeatQueue.add(new PingInfo(ts, isBackground));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void resetQueueAndReconnect(PingFailedReason reason) {
        RLog.d(TAG, "resetQueueAndReconnect:" + reason);
        this.heartBeatQueue.clear();
        HeartBeatListener heartBeatListener = this.heartBeatListener;
        if (heartBeatListener != null) {
            heartBeatListener.onPongReceiveFail(reason);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean isPingTimeOut(long time) {
        PingInfo pingInfo;
        RLog.d(TAG, "isPingTimeOut,heartBeatQueue size= " + this.heartBeatQueue.size());
        if (this.heartBeatQueue.isEmpty() || (pingInfo = getPingInfo(0)) == null) {
            return false;
        }
        long timestamp = pingInfo.getTimestamp();
        if (this.firstForegroundPingCheck) {
            this.firstForegroundPingCheck = false;
            boolean z = time - timestamp > this.mFirstPingTimeout;
            if (z) {
                FwLog.write(3, 0, FwLog.LogTag.L_PING_S.getTag(), "time|firstTs|timeOut", Long.valueOf(time), Long.valueOf(timestamp), true);
            }
            return z;
        }
        long j = time - timestamp;
        boolean z2 = j > ((long) (getPingOutTime() + (-1000)));
        if (z2) {
            FwLog.write(3, 0, FwLog.LogTag.L_PING_S.getTag(), "time|firstTs|tap", Long.valueOf(time), Long.valueOf(timestamp), Long.valueOf(j));
        }
        return z2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void startReplenishHeartbeatOnConnectHanlder() {
        ConnectionService.getInstance().runOnHandler(new ConnectionService.ConnectHandlerCallback() { // from class: io.rong.imlib.HeartBeatManager.10
            @Override // io.rong.imlib.ConnectionService.ConnectHandlerCallback
            public void call() {
                HeartBeatManager.this.startReplenishHeartbeat();
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void startReplenishHeartbeat() {
        if (this.timer != null || this.nativeObject == null) {
            return;
        }
        RLog.d(TAG, "start replenish heartbeat");
        this.timer = new Timer();
        this.timer.schedule(new TimerTask() { // from class: io.rong.imlib.HeartBeatManager.11
            @Override // java.util.TimerTask, java.lang.Runnable
            public void run() {
                FwLog.write(4, 0, FwLog.LogTag.L_PING_S.getTag(), "interval|enabled", Integer.valueOf(HeartBeatManager.this.heartBeatInterval), "polling");
                HeartBeatManager.this.enqueue(SystemClock.elapsedRealtime(), HeartBeatManager.this.nativeObject.ping(), false);
            }
        }, 0L, this.heartBeatInterval);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public PingInfo getPingInfo(int index) {
        if (this.heartBeatQueue.isEmpty() || index < 0 || index >= this.heartBeatQueue.size()) {
            return null;
        }
        try {
            return this.heartBeatQueue.get(index);
        } catch (Exception e) {
            RLog.d(TAG, "getPingInfo e " + e);
            return null;
        }
    }

    private static class PingInfo {
        private final boolean isBackgroundPing;
        private final long timestamp;

        public PingInfo(long timestamp, boolean isBackgroundPing) {
            this.timestamp = timestamp;
            this.isBackgroundPing = isBackgroundPing;
        }

        public long getTimestamp() {
            return this.timestamp;
        }

        public boolean isBackgroundPing() {
            return this.isBackgroundPing;
        }
    }

    void setHeartbeatInterval(int interval, final NativeClient.OperationCallback callback) {
        this.nativeObject.SetHeartbeatInterval(interval, new NativeObject.PublishAckListener() { // from class: io.rong.imlib.HeartBeatManager.12
            @Override // io.rong.imlib.NativeObject.PublishAckListener
            public void operationComplete(int code, String msgUId, long sendTime) {
                if (code != 0) {
                    FwLog.write(4, 0, FwLog.LogTag.L_PING_S.getTag(), "code", Integer.valueOf(code));
                    NativeClient.OperationCallback operationCallback = callback;
                    if (operationCallback != null) {
                        operationCallback.onError(code);
                        return;
                    }
                    return;
                }
                NativeClient.OperationCallback operationCallback2 = callback;
                if (operationCallback2 != null) {
                    operationCallback2.onSuccess();
                }
            }
        });
    }
}
