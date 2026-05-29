package io.rong.push.rongpush;

import android.app.AlarmManager;
import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import android.content.res.Resources;
import android.os.Build;
import android.os.HandlerThread;
import android.os.Message;
import android.os.SystemClock;
import android.text.TextUtils;
import androidx.core.app.NotificationCompat;
import androidx.media3.common.C;
import io.rong.imlib.common.DeviceUtils;
import io.rong.push.PushErrorCode;
import io.rong.push.PushType;
import io.rong.push.common.PushConst;
import io.rong.push.common.RLog;
import io.rong.push.common.stateMachine.State;
import io.rong.push.common.stateMachine.StateMachine;
import io.rong.push.core.PushClient;
import io.rong.push.core.PushConnectHandler;
import io.rong.push.core.PushNaviClient;
import io.rong.push.core.PushProtocalStack;
import io.rong.push.core.PushUtils;
import io.rong.push.notification.PushNotificationMessage;
import io.rong.push.pushconfig.IResultCallback;
import io.rong.push.pushconfig.PushNaviObserver;
import java.util.ArrayList;
import org.json.JSONException;

/* loaded from: classes3.dex */
public class PushConnectivityManager extends StateMachine {
    private static final int EVENT_CONNECTED = 3;
    private static final int EVENT_CONNECT_TO_NAVI = 1;
    private static final int EVENT_CONNECT_TO_SERVER = 2;
    private static final int EVENT_CUSTOM_HEART_BEAT = 11;
    private static final int EVENT_DISCONNECT = 4;
    private static final int EVENT_DISCONNECTED = 5;
    private static final int EVENT_HEART_BEAT = 6;
    private static final int EVENT_NAVI_CONNECTED = 2;
    private static final int EVENT_PING_FAILURE = 7;
    private static final int EVENT_PING_SUCCESS = 8;
    private static final int EVENT_SEND_REGISTRATION_INFO = 10;
    private static final int EVENT_USER_OPERATION = 9;
    private static final String TAG = "PushConnectivityManager";
    private int ALARM_PING_REQUEST_CODE;
    private int ALARM_REQUEST_CODE;
    private String appKey;
    private PushConnectHandler connectHandler;
    private ConnectedState connectedState;
    private ConnectingState connectingState;
    private CustomPingState customPingState;
    private DisconnectedState disconnectedState;
    private boolean initialized;
    private Context mContext;
    private NaviConnectingState naviConnectingState;
    private NetworkType networkType;
    private PingState pingState;
    private PushClient pushClient;
    private PushNaviClient pushNaviClient;
    private ArrayList<String> serverIpList;

    public enum NetworkType {
        NONE,
        WIFI,
        MOBILE,
        ERROR
    }

    protected PushConnectivityManager() {
        super(TAG);
        this.networkType = NetworkType.NONE;
        this.initialized = false;
        this.ALARM_REQUEST_CODE = 101;
        this.ALARM_PING_REQUEST_CODE = 102;
        this.disconnectedState = new DisconnectedState();
        this.naviConnectingState = new NaviConnectingState();
        this.connectingState = new ConnectingState();
        this.customPingState = new CustomPingState();
        this.pingState = new PingState();
        this.connectedState = new ConnectedState();
    }

    public static PushConnectivityManager getInstance() {
        return Singleton.sInstance;
    }

    public boolean isInitialized() {
        return this.initialized;
    }

    public synchronized void init(final Context context, String deviceId, String appKey) {
        RLog.d(TAG, "init, initialized = " + this.initialized + ", deviceId = " + deviceId + ", appKey = " + appKey);
        this.mContext = context;
        this.initialized = true;
        this.appKey = appKey;
        this.pushNaviClient = new PushNaviClient(context);
        HandlerThread handlerThread = new HandlerThread("connect");
        handlerThread.start();
        this.connectHandler = new PushConnectHandler(handlerThread.getLooper());
        this.pushClient = new PushClient(context, appKey, DeviceUtils.getPhoneInformation(context), new PushClient.ClientListener() { // from class: io.rong.push.rongpush.PushConnectivityManager.1
            @Override // io.rong.push.core.PushClient.ClientListener
            public void onMessageArrived(PushProtocalStack.PublishMessage msg) throws JSONException {
                if (msg == null || TextUtils.isEmpty(msg.getDataAsString())) {
                    RLog.e(PushConnectivityManager.TAG, "sendNotification, msg = null");
                    return;
                }
                RLog.i(PushConnectivityManager.TAG, msg.getDataAsString());
                PushNotificationMessage pushNotificationMessageTransformToPushMessage = PushUtils.transformToPushMessage(msg.getDataAsString());
                String packageName = PushUtils.getPackageName(msg.getDataAsString());
                if (TextUtils.isEmpty(packageName)) {
                    RLog.e(PushConnectivityManager.TAG, "package name can't empty!");
                    return;
                }
                Intent intent = new Intent();
                intent.setAction(PushConst.ACTION_NOTIFICATION_MESSAGE_ARRIVED);
                intent.setPackage(packageName);
                intent.putExtra(PushConst.PUSH_TYPE, PushType.RONG.getName());
                intent.putExtra(PushConst.MESSAGE, pushNotificationMessageTransformToPushMessage);
                intent.setFlags(268435488);
                context.sendBroadcast(intent);
            }

            @Override // io.rong.push.core.PushClient.ClientListener
            public void onDisConnected() {
                RLog.d(PushConnectivityManager.TAG, "onDisConnected");
                PushConnectivityManager.this.getHandler().sendEmptyMessage(5);
            }

            @Override // io.rong.push.core.PushClient.ClientListener
            public void onPingSuccess() {
                RLog.d(PushConnectivityManager.TAG, "onPingSuccess");
                PushConnectivityManager.this.getHandler().sendEmptyMessage(8);
            }

            @Override // io.rong.push.core.PushClient.ClientListener
            public void onPingFailure() {
                RLog.d(PushConnectivityManager.TAG, "onPingFailure");
                PushConnectivityManager.this.getHandler().sendEmptyMessage(7);
            }
        });
        addState(this.disconnectedState);
        addState(this.naviConnectingState, this.disconnectedState);
        addState(this.connectingState, this.disconnectedState);
        addState(this.connectedState, this.disconnectedState);
        addState(this.pingState, this.disconnectedState);
        addState(this.customPingState, this.disconnectedState);
        setInitialState(this.disconnectedState);
        start();
    }

    public void setServerDomain(final String domain) {
        RLog.i(TAG, "setServerDomain " + domain);
        if (TextUtils.isEmpty(domain)) {
            RLog.e(TAG, "server address can't be empty!!");
            return;
        }
        PushNaviClient pushNaviClient = this.pushNaviClient;
        if (pushNaviClient == null) {
            RLog.e(TAG, "should init first!");
        } else {
            pushNaviClient.setPushNaviUrl(domain);
        }
    }

    public void connect() {
        if (!isInitialized()) {
            RLog.e(TAG, "connect does not init.");
        } else {
            getHandler().sendEmptyMessage(1);
        }
    }

    public void ping() {
        if (!isInitialized()) {
            RLog.e(TAG, "ping: does not init.");
        } else {
            getHandler().sendEmptyMessage(6);
        }
    }

    public void customPing() {
        if (!isInitialized()) {
            RLog.e(TAG, "customPing: does not init.");
        } else {
            getHandler().sendEmptyMessage(11);
        }
    }

    public void onPingTimeout() {
        if (!isInitialized()) {
            RLog.e(TAG, "onPingTimeout: does not init.");
        } else {
            getHandler().sendEmptyMessage(7);
        }
    }

    public void sendRegistrationIDToServer(String regInfo) {
        if (!isInitialized()) {
            RLog.e(TAG, "sendRegistrationIDToServer: does not init.");
            return;
        }
        Message message = new Message();
        message.what = 10;
        message.obj = regInfo;
        getHandler().sendMessage(message);
    }

    public void disconnect() {
        if (!isInitialized()) {
            RLog.e(TAG, "disconnect does not init.");
        } else {
            cancelHeartbeat();
            getHandler().sendEmptyMessage(4);
        }
    }

    public NetworkType getNetworkType() {
        return this.networkType;
    }

    public void setNetworkType(NetworkType networkType) {
        this.networkType = networkType;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void connectToNavi() {
        this.pushNaviClient.getPushServerInfo(this.mContext, this.appKey, true, new PushNaviObserver() { // from class: io.rong.push.rongpush.PushConnectivityManager.2
            @Override // io.rong.push.pushconfig.PushNaviObserver
            public void onSuccess(ArrayList<String> addressList) {
                PushConnectivityManager.this.serverIpList = addressList;
                PushConnectivityManager.this.getHandler().sendEmptyMessage(2);
            }

            @Override // io.rong.push.pushconfig.PushNaviObserver
            public void onError(PushErrorCode errorCode, String errorInfo) {
                RLog.e(PushConnectivityManager.TAG, "get navi onError.");
                PushConnectivityManager.this.getHandler().sendEmptyMessage(5);
            }
        }, System.currentTimeMillis());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void connectToServer() {
        if (!isInitialized()) {
            RLog.e(TAG, "connect does not init.");
            return;
        }
        ArrayList<String> arrayList = this.serverIpList;
        if (arrayList == null || arrayList.isEmpty()) {
            RLog.e(TAG, "server ip can't be null.");
            getHandler().sendEmptyMessage(5);
        } else {
            this.connectHandler.connect(this.mContext, this.pushClient, this.serverIpList, this.appKey, new IResultCallback<String>() { // from class: io.rong.push.rongpush.PushConnectivityManager.3
                @Override // io.rong.push.pushconfig.IResultCallback
                public void onSuccess(String s) {
                    PushConnectivityManager.this.getHandler().sendEmptyMessage(3);
                }

                @Override // io.rong.push.pushconfig.IResultCallback
                public void onError(PushErrorCode code) {
                    PushConnectivityManager.this.getHandler().sendEmptyMessage(5);
                }
            });
        }
    }

    public void startPingTimer() {
        RLog.i(TAG, "startPingTimer, 10s");
        if (!isInitialized()) {
            RLog.e(TAG, "startPingTimer. does not init.");
            return;
        }
        try {
            startPushTimer(PushConst.PING_STRING_EXTRA, PushConst.PING_STRING_EXTRA, this.ALARM_PING_REQUEST_CODE, SystemClock.elapsedRealtime() + 10000);
        } catch (NoClassDefFoundError unused) {
            RLog.e(TAG, "NoClassDefFoundError");
        }
    }

    public void stopPingTimer() {
        RLog.i(TAG, "stopPingTimer");
        if (!isInitialized()) {
            RLog.e(TAG, "stopPingTimer. does not init.");
        } else {
            stopPushTimer(PushConst.PING_STRING_EXTRA, PushConst.PING_STRING_EXTRA, this.ALARM_PING_REQUEST_CODE);
        }
    }

    public void setNextHeartbeat() throws Resources.NotFoundException, NumberFormatException {
        long jElapsedRealtime;
        long j;
        RLog.i(TAG, "startHeartbeat");
        if (!isInitialized()) {
            RLog.e(TAG, "setNextHeartbeat. does not init.");
            return;
        }
        try {
            String string = this.mContext.getResources().getString(this.mContext.getResources().getIdentifier("push_heartbeat_timer", "string", this.mContext.getPackageName()));
            jElapsedRealtime = SystemClock.elapsedRealtime();
            j = Long.parseLong(string);
        } catch (Exception unused) {
            RLog.d(TAG, "use default heartbeat timer.");
            jElapsedRealtime = SystemClock.elapsedRealtime();
            j = 240000;
        }
        try {
            startPushTimer(null, null, this.ALARM_REQUEST_CODE, jElapsedRealtime + j);
        } catch (NoClassDefFoundError unused2) {
            RLog.e(TAG, "NoClassDefFoundError");
        }
    }

    private void startPushTimer(String pushExtraName, String pushExtraValue, int requestCode, long nextMillis) {
        Intent intent = new Intent(this.mContext, (Class<?>) PushReceiver.class);
        intent.setPackage(this.mContext.getPackageName());
        intent.setAction(PushConst.ACTION_HEARTBEAT);
        if (!TextUtils.isEmpty(pushExtraName) && !TextUtils.isEmpty(pushExtraValue)) {
            intent.putExtra(pushExtraName, pushExtraValue);
        }
        PendingIntent broadcast = PendingIntent.getBroadcast(this.mContext, requestCode, intent, DeviceUtils.isBuildVersionFromAndroidM() ? 201326592 : C.BUFFER_FLAG_FIRST_SAMPLE);
        AlarmManager alarmManager = (AlarmManager) this.mContext.getSystemService(NotificationCompat.CATEGORY_ALARM);
        if (alarmManager == null || broadcast == null) {
            io.rong.common.rlog.RLog.e(TAG, "alarmManager or pendingIntent is null");
            return;
        }
        alarmManager.cancel(broadcast);
        try {
            if (Build.VERSION.SDK_INT < 31 || alarmManager.canScheduleExactAlarms()) {
                alarmManager.setExact(2, nextMillis, broadcast);
            } else {
                alarmManager.set(2, nextMillis, broadcast);
            }
        } catch (Exception e) {
            RLog.e(TAG, e.getMessage());
        }
    }

    private void stopPushTimer(String pushExtraName, String pushExtraValue, int requestCode) {
        Intent intent = new Intent(this.mContext, (Class<?>) PushReceiver.class);
        intent.setAction(PushConst.ACTION_HEARTBEAT);
        intent.setPackage(this.mContext.getPackageName());
        if (!TextUtils.isEmpty(pushExtraName) && !TextUtils.isEmpty(pushExtraValue)) {
            intent.putExtra(pushExtraName, pushExtraValue);
        }
        PendingIntent broadcast = PendingIntent.getBroadcast(this.mContext, requestCode, intent, DeviceUtils.isBuildVersionFromAndroidM() ? 201326592 : C.BUFFER_FLAG_FIRST_SAMPLE);
        AlarmManager alarmManager = (AlarmManager) this.mContext.getSystemService(NotificationCompat.CATEGORY_ALARM);
        if (broadcast == null || alarmManager == null) {
            return;
        }
        alarmManager.cancel(broadcast);
    }

    public void cancelHeartbeat() {
        RLog.i(TAG, "cancelHeartbeat");
        if (!isInitialized()) {
            RLog.e(TAG, "cancelHeartbeat. does not init.");
        } else {
            stopPushTimer(null, null, this.ALARM_REQUEST_CODE);
            stopPingTimer();
        }
    }

    public void uninit() {
        PushClient pushClient = this.pushClient;
        if (pushClient != null) {
            pushClient.uninit();
        }
        cancelHeartbeat();
        this.initialized = false;
    }

    private static class Singleton {
        static PushConnectivityManager sInstance = new PushConnectivityManager();

        private Singleton() {
        }
    }

    private class DisconnectedState extends State {
        private DisconnectedState() {
        }

        @Override // io.rong.push.common.stateMachine.State, io.rong.push.common.stateMachine.IState
        public void enter() {
            RLog.d(PushConnectivityManager.TAG, "enter " + getClass().getSimpleName());
        }

        /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
        /* JADX WARN: Removed duplicated region for block: B:15:0x004e  */
        @Override // io.rong.push.common.stateMachine.State, io.rong.push.common.stateMachine.IState
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public boolean processMessage(Message msg) {
            RLog.d(PushConnectivityManager.TAG, getClass().getSimpleName() + ": process msg = " + msg.what);
            int i = msg.what;
            if (i == 1 || i == 2) {
                PushConnectivityManager.this.connectToNavi();
                PushConnectivityManager pushConnectivityManager = PushConnectivityManager.this;
                pushConnectivityManager.transitionTo(pushConnectivityManager.naviConnectingState);
            } else if (i == 5) {
                PushConnectivityManager.this.pushClient.reset();
            } else if (i != 6) {
                switch (i) {
                    case 8:
                        PushConnectivityManager.this.stopPingTimer();
                        break;
                    case 10:
                        PushConnectivityManager.this.deferMessage(msg);
                        break;
                }
            }
            return true;
        }
    }

    private class NaviConnectingState extends State {
        private NaviConnectingState() {
        }

        @Override // io.rong.push.common.stateMachine.State, io.rong.push.common.stateMachine.IState
        public void enter() {
            RLog.d(PushConnectivityManager.TAG, "enter " + getClass().getSimpleName());
        }

        @Override // io.rong.push.common.stateMachine.State, io.rong.push.common.stateMachine.IState
        public boolean processMessage(Message msg) {
            int i = msg.what;
            if (i == 2) {
                PushConnectivityManager.this.connectToServer();
                PushConnectivityManager pushConnectivityManager = PushConnectivityManager.this;
                pushConnectivityManager.transitionTo(pushConnectivityManager.connectingState);
                return true;
            }
            if (i != 5) {
                return true;
            }
            PushConnectivityManager.this.pushClient.reset();
            PushConnectivityManager pushConnectivityManager2 = PushConnectivityManager.this;
            pushConnectivityManager2.transitionTo(pushConnectivityManager2.disconnectedState);
            return true;
        }
    }

    private class ConnectingState extends State {
        private ConnectingState() {
        }

        @Override // io.rong.push.common.stateMachine.State, io.rong.push.common.stateMachine.IState
        public void enter() {
            RLog.d(PushConnectivityManager.TAG, "enter " + getClass().getSimpleName());
        }

        @Override // io.rong.push.common.stateMachine.State, io.rong.push.common.stateMachine.IState
        public boolean processMessage(Message msg) throws Resources.NotFoundException, NumberFormatException {
            RLog.d(PushConnectivityManager.TAG, getClass().getSimpleName() + ": process msg = " + msg.what);
            int i = msg.what;
            if (i != 2) {
                if (i == 3) {
                    PushConnectivityManager.this.setNextHeartbeat();
                    PushConnectivityManager pushConnectivityManager = PushConnectivityManager.this;
                    pushConnectivityManager.transitionTo(pushConnectivityManager.connectedState);
                    return true;
                }
                if (i == 4 || i == 5) {
                    PushConnectivityManager.this.pushClient.reset();
                    PushConnectivityManager pushConnectivityManager2 = PushConnectivityManager.this;
                    pushConnectivityManager2.transitionTo(pushConnectivityManager2.disconnectedState);
                    return true;
                }
                if (i == 8) {
                    PushConnectivityManager.this.stopPingTimer();
                    return true;
                }
                if (i != 10) {
                    return true;
                }
            }
            PushConnectivityManager.this.deferMessage(msg);
            return true;
        }
    }

    private class CustomPingState extends PingState {
        private CustomPingState() {
            super();
        }

        @Override // io.rong.push.rongpush.PushConnectivityManager.PingState, io.rong.push.common.stateMachine.State, io.rong.push.common.stateMachine.IState
        public boolean processMessage(Message msg) {
            RLog.d(PushConnectivityManager.TAG, getClass().getSimpleName() + ": process msg = " + msg.what);
            int i = msg.what;
            if (i != 3 && i != 8) {
                return true;
            }
            PushConnectivityManager.this.stopPingTimer();
            PushConnectivityManager pushConnectivityManager = PushConnectivityManager.this;
            pushConnectivityManager.transitionTo(pushConnectivityManager.connectedState);
            return true;
        }
    }

    private class PingState extends State {
        private PingState() {
        }

        @Override // io.rong.push.common.stateMachine.State, io.rong.push.common.stateMachine.IState
        public void enter() {
            RLog.d(PushConnectivityManager.TAG, "enter " + getClass().getSimpleName());
            PushConnectivityManager.this.startPingTimer();
        }

        @Override // io.rong.push.common.stateMachine.State, io.rong.push.common.stateMachine.IState
        public boolean processMessage(Message msg) throws Resources.NotFoundException, NumberFormatException {
            RLog.d(PushConnectivityManager.TAG, getClass().getSimpleName() + ": process msg = " + msg.what);
            switch (msg.what) {
                case 2:
                    PushConnectivityManager.this.connectToServer();
                    PushConnectivityManager pushConnectivityManager = PushConnectivityManager.this;
                    pushConnectivityManager.transitionTo(pushConnectivityManager.connectingState);
                    return true;
                case 3:
                case 8:
                    PushConnectivityManager.this.stopPingTimer();
                    PushConnectivityManager.this.setNextHeartbeat();
                    PushConnectivityManager pushConnectivityManager2 = PushConnectivityManager.this;
                    pushConnectivityManager2.transitionTo(pushConnectivityManager2.connectedState);
                    return true;
                case 4:
                    PushConnectivityManager.this.pushClient.disconnect();
                    PushConnectivityManager pushConnectivityManager3 = PushConnectivityManager.this;
                    pushConnectivityManager3.transitionTo(pushConnectivityManager3.disconnectedState);
                    return true;
                case 5:
                    PushConnectivityManager.this.pushClient.reset();
                    PushConnectivityManager pushConnectivityManager4 = PushConnectivityManager.this;
                    pushConnectivityManager4.transitionTo(pushConnectivityManager4.disconnectedState);
                    break;
                case 6:
                case 11:
                    PushConnectivityManager.this.pushClient.reset();
                    PushConnectivityManager pushConnectivityManager5 = PushConnectivityManager.this;
                    pushConnectivityManager5.transitionTo(pushConnectivityManager5.disconnectedState);
                    PushConnectivityManager.this.getHandler().sendEmptyMessage(2);
                    return true;
                case 7:
                    PushConnectivityManager.this.stopPingTimer();
                    PushConnectivityManager.this.pushClient.reset();
                    PushConnectivityManager.this.getHandler().sendEmptyMessage(2);
                    PushConnectivityManager pushConnectivityManager6 = PushConnectivityManager.this;
                    pushConnectivityManager6.transitionTo(pushConnectivityManager6.disconnectedState);
                    return true;
                case 9:
                default:
                    return true;
                case 10:
                    break;
            }
            PushConnectivityManager.this.deferMessage(msg);
            return true;
        }
    }

    private class ConnectedState extends State {
        private ConnectedState() {
        }

        @Override // io.rong.push.common.stateMachine.State, io.rong.push.common.stateMachine.IState
        public void enter() {
            RLog.d(PushConnectivityManager.TAG, "enter " + getClass().getSimpleName());
        }

        @Override // io.rong.push.common.stateMachine.State, io.rong.push.common.stateMachine.IState
        public boolean processMessage(Message msg) {
            RLog.d(PushConnectivityManager.TAG, getClass().getSimpleName() + ": process msg = " + msg.what);
            int i = msg.what;
            if (i == 4) {
                PushConnectivityManager.this.pushClient.disconnect();
                return true;
            }
            if (i == 5) {
                PushConnectivityManager.this.pushClient.reset();
                PushConnectivityManager pushConnectivityManager = PushConnectivityManager.this;
                pushConnectivityManager.transitionTo(pushConnectivityManager.disconnectedState);
                return true;
            }
            if (i == 6) {
                PushConnectivityManager.this.pushClient.ping();
                PushConnectivityManager pushConnectivityManager2 = PushConnectivityManager.this;
                pushConnectivityManager2.transitionTo(pushConnectivityManager2.pingState);
                return true;
            }
            if (i != 7) {
                if (i != 11) {
                    return true;
                }
                PushConnectivityManager.this.pushClient.ping();
                PushConnectivityManager pushConnectivityManager3 = PushConnectivityManager.this;
                pushConnectivityManager3.transitionTo(pushConnectivityManager3.customPingState);
                return true;
            }
            PushConnectivityManager.this.stopPingTimer();
            PushConnectivityManager.this.pushClient.reset();
            PushConnectivityManager pushConnectivityManager4 = PushConnectivityManager.this;
            pushConnectivityManager4.transitionTo(pushConnectivityManager4.disconnectedState);
            PushConnectivityManager.this.getHandler().sendEmptyMessage(2);
            return true;
        }
    }
}
