package io.rong.push.rongpush;

import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.content.SharedPreferences;
import android.net.NetworkInfo;
import android.os.Process;
import android.text.TextUtils;
import io.rong.common.SystemUtils;
import io.rong.imlib.RongJobIntentService;
import io.rong.imlib.common.NetUtils;
import io.rong.imlib.common.SharedPreferencesUtils;
import io.rong.push.common.PushConst;
import io.rong.push.common.RLog;
import io.rong.push.rongpush.PushConnectivityManager;

/* loaded from: classes3.dex */
public class PushService extends RongJobIntentService {
    private static final String TAG = "PushService";
    private static final int UNIQUE_JOB_ID = 2017113004;
    int mainPid;
    private volatile boolean pushCanceled = false;
    private PushReceiver pushReceiver;

    @Override // io.rong.imlib.RongJobIntentService, android.app.Service
    public void onCreate() {
        super.onCreate();
        try {
            this.pushReceiver = new PushReceiver();
            IntentFilter intentFilter = new IntentFilter();
            intentFilter.addAction("android.net.conn.CONNECTIVITY_CHANGE");
            SystemUtils.registerReceiverCompat(this, this.pushReceiver, intentFilter);
        } catch (Exception unused) {
            RLog.d(TAG, "Failed to register push receiver.");
        }
        RLog.d(TAG, "OnCreate");
    }

    @Override // io.rong.imlib.RongJobIntentService, android.app.Service
    public int onStartCommand(Intent intent, int flags, int startId) {
        RLog.d(TAG, "onStartCommand, intent " + intent);
        return handleWork(intent);
    }

    @Override // io.rong.imlib.RongJobIntentService
    protected void onHandleWork(Intent intent) {
        handleWork(intent);
    }

    @Override // io.rong.imlib.RongJobIntentService, android.app.Service
    public void onDestroy() {
        RLog.d(TAG, "onDestroy");
        super.onDestroy();
        try {
            unregisterReceiver(this.pushReceiver);
        } catch (Exception unused) {
            RLog.d(TAG, "Failed to unregister push receiver.");
        }
        int iMyPid = Process.myPid();
        RLog.d(TAG, "mainPid-currentPid:" + this.mainPid + "-" + iMyPid);
        if (this.mainPid != iMyPid) {
            try {
                Process.killProcess(iMyPid);
            } catch (Exception unused2) {
                RLog.d(TAG, "kill push process fail");
            }
        }
    }

    public static void enqueueWork(Context context, Intent intent) {
        enqueueWork(context, PushService.class, UNIQUE_JOB_ID, intent);
    }

    private void initWithCachedParams() {
        SharedPreferences sharedPreferences = SharedPreferencesUtils.get(this, PushConst.PUSH_SHARE_PREFERENCE, 0);
        String string = sharedPreferences == null ? "" : sharedPreferences.getString("appKey", "");
        String string2 = sharedPreferences == null ? "" : sharedPreferences.getString("deviceId", "");
        String string3 = sharedPreferences != null ? sharedPreferences.getString(PushConst.PushDomain, "") : "";
        if (TextUtils.isEmpty(string) || TextUtils.isEmpty(string2) || PushConnectivityManager.getInstance().isInitialized()) {
            return;
        }
        PushConnectivityManager.getInstance().init(this, string2, string);
        if (TextUtils.isEmpty(string3)) {
            return;
        }
        PushConnectivityManager.getInstance().setServerDomain(string3);
    }

    private void initAndUpdateWithIntentParams(Intent intent) {
        String stringExtra = intent.getStringExtra("appKey");
        String stringExtra2 = intent.getStringExtra("deviceId");
        String stringExtra3 = intent.getStringExtra(PushConst.PushDomain);
        SharedPreferences sharedPreferences = SharedPreferencesUtils.get(this, PushConst.PUSH_SHARE_PREFERENCE, 0);
        String string = sharedPreferences == null ? "" : sharedPreferences.getString("appKey", "");
        String string2 = sharedPreferences == null ? "" : sharedPreferences.getString("deviceId", "");
        String string3 = sharedPreferences != null ? sharedPreferences.getString(PushConst.PushDomain, "") : "";
        PushConnectivityManager.getInstance().init(this, stringExtra2, stringExtra);
        PushConnectivityManager.getInstance().setServerDomain(stringExtra3);
        if (sharedPreferences == null) {
            return;
        }
        SharedPreferences.Editor editorEdit = sharedPreferences.edit();
        if (!string3.equals(stringExtra3)) {
            editorEdit.putString(PushConst.PushDomain, stringExtra3);
        }
        if (!string.equals(stringExtra) || !string2.equals(stringExtra2)) {
            editorEdit.putString("appKey", stringExtra);
            editorEdit.putString("deviceId", stringExtra2);
            RLog.d(TAG, "update cached values.");
        }
        editorEdit.commit();
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Removed duplicated region for block: B:113:0x01e7  */
    /* JADX WARN: Removed duplicated region for block: B:114:0x01f1  */
    /* JADX WARN: Removed duplicated region for block: B:121:0x024c  */
    /* JADX WARN: Removed duplicated region for block: B:122:0x0254  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private int handleWork(Intent intent) {
        NetworkInfo.State state;
        NetworkInfo.State state2;
        PushConnectivityManager.NetworkType networkType;
        SharedPreferences sharedPreferences = SharedPreferencesUtils.get(this, PushConst.PUSH_SHARE_PREFERENCE, 0);
        NetworkInfo.State state3 = null;
        SharedPreferences.Editor editorEdit = sharedPreferences != null ? sharedPreferences.edit() : null;
        if (intent == null || intent.getAction() == null) {
            RLog.d(TAG, "intent is null.");
            if (!PushConnectivityManager.getInstance().isInitialized()) {
                initWithCachedParams();
            }
            PushConnectivityManager.getInstance().connect();
            return 1;
        }
        this.mainPid = intent.getIntExtra(PushConst.MAIN_PID, 0);
        if (intent.getAction().equals(PushConst.ACTION_INIT_PUSH)) {
            if (!PushConnectivityManager.getInstance().isInitialized()) {
                initAndUpdateWithIntentParams(intent);
            }
            PushConnectivityManager.getInstance().connect();
        } else {
            if (!PushConnectivityManager.getInstance().isInitialized()) {
                initWithCachedParams();
            }
            String action = intent.getAction();
            action.hashCode();
            switch (action) {
                case "android.intent.action.ACTION_POWER_DISCONNECTED":
                case "android.intent.action.BOOT_COMPLETED":
                case "android.intent.action.USER_PRESENT":
                case "android.intent.action.ACTION_POWER_CONNECTED":
                    PushConnectivityManager.getInstance().connect();
                    break;
                case "io.rong.push.intent.action.CANCEL_HEART_BEAT":
                    this.pushCanceled = true;
                    PushConnectivityManager.getInstance().cancelHeartbeat();
                    break;
                case "io.rong.push.intent.action.HEART_BEAT":
                    if (!this.pushCanceled) {
                        String stringExtra = intent.getStringExtra(PushConst.PING_STRING_EXTRA);
                        if (stringExtra == null) {
                            PushConnectivityManager.getInstance().ping();
                            break;
                        } else if (stringExtra.equals(PushConst.PING_STRING_EXTRA)) {
                            PushConnectivityManager.getInstance().onPingTimeout();
                            break;
                        }
                    } else {
                        return 1;
                    }
                    break;
                case "android.net.conn.CONNECTIVITY_CHANGE":
                    PushConnectivityManager.NetworkType networkType2 = PushConnectivityManager.getInstance().getNetworkType();
                    if (NetUtils.getConnectivityManager(this) != null) {
                        try {
                            NetworkInfo networkInfo = NetUtils.getNetworkInfo(this, 1);
                            state = networkInfo != null ? networkInfo.getState() : null;
                            try {
                                NetworkInfo networkInfo2 = NetUtils.getNetworkInfo(this, 0);
                                if (networkInfo2 != null) {
                                    state3 = networkInfo2.getState();
                                }
                            } catch (Exception unused) {
                                RLog.e(TAG, "getNetworkInfo exception");
                                NetworkInfo.State state4 = state3;
                                state3 = state;
                                state2 = state4;
                                if (state3 != NetworkInfo.State.CONNECTED) {
                                }
                                networkType = PushConnectivityManager.getInstance().getNetworkType();
                                RLog.d(TAG, "wifi = " + state3 + ", mobile = " + state2 + ", last = " + networkType2 + ", current = " + networkType);
                                if (!networkType.equals(PushConnectivityManager.NetworkType.ERROR)) {
                                }
                                return 1;
                            }
                        } catch (Exception unused2) {
                            state = null;
                        }
                        NetworkInfo.State state42 = state3;
                        state3 = state;
                        state2 = state42;
                        if (state3 != NetworkInfo.State.CONNECTED) {
                            PushConnectivityManager.getInstance().setNetworkType(PushConnectivityManager.NetworkType.WIFI);
                        } else if (state2 == NetworkInfo.State.CONNECTED) {
                            PushConnectivityManager.getInstance().setNetworkType(PushConnectivityManager.NetworkType.MOBILE);
                        } else {
                            PushConnectivityManager.getInstance().setNetworkType(PushConnectivityManager.NetworkType.ERROR);
                        }
                    } else {
                        state2 = null;
                    }
                    networkType = PushConnectivityManager.getInstance().getNetworkType();
                    RLog.d(TAG, "wifi = " + state3 + ", mobile = " + state2 + ", last = " + networkType2 + ", current = " + networkType);
                    if (!networkType.equals(PushConnectivityManager.NetworkType.ERROR)) {
                        PushConnectivityManager.getInstance().disconnect();
                    } else if (networkType2.equals(PushConnectivityManager.NetworkType.ERROR) || networkType2.equals(PushConnectivityManager.NetworkType.NONE)) {
                        PushConnectivityManager.getInstance().connect();
                    } else {
                        PushConnectivityManager.getInstance().disconnect();
                        PushConnectivityManager.getInstance().connect();
                    }
                    break;
                case "io.rong.push.intent.action.REGISTRATION_INFO":
                    String string = sharedPreferences != null ? sharedPreferences.getString("pushTypeUsed", "") : "";
                    String stringExtra2 = intent.getStringExtra("regInfo");
                    if (!TextUtils.isEmpty(stringExtra2)) {
                        String[] strArrSplit = stringExtra2.split("\\|");
                        String str = TAG;
                        RLog.i(str, "received info:" + stringExtra2 + ",pushType cached:" + string);
                        if (strArrSplit[0].equals(string)) {
                            PushConnectivityManager.getInstance().sendRegistrationIDToServer(stringExtra2);
                            break;
                        } else {
                            RLog.e(str, "Push type received is different from the one cached. So ignore this event.");
                            break;
                        }
                    } else {
                        RLog.e(TAG, "regInfo value error. So ignore this event.");
                        break;
                    }
                case "io.rong.push.intent.action.REDIRECT":
                    if (editorEdit != null) {
                        editorEdit.remove("navigation_ip_value");
                        editorEdit.remove("navigation_time");
                        editorEdit.commit();
                    }
                    PushConnectivityManager.getInstance().disconnect();
                    PushConnectivityManager.getInstance().connect();
                    break;
                case "io.rong.push.intent.action.UNINIT":
                    if (editorEdit != null) {
                        editorEdit.clear().commit();
                    }
                    PushConnectivityManager.getInstance().uninit();
                    stopSelf();
                    break;
                case "io.rong.push.intent.action.CUSTOM_HEART_BEAT":
                    String stringExtra3 = intent.getStringExtra(PushConst.PING_STRING_EXTRA);
                    if (stringExtra3 == null) {
                        PushConnectivityManager.getInstance().customPing();
                        break;
                    } else if (stringExtra3.equals(PushConst.PING_STRING_EXTRA)) {
                        PushConnectivityManager.getInstance().onPingTimeout();
                        break;
                    }
                    break;
                case "io.rong.push.intent.action.STOP_PUSH":
                    PushConnectivityManager.getInstance().disconnect();
                    stopSelf();
                    break;
            }
        }
        return 1;
    }
}
