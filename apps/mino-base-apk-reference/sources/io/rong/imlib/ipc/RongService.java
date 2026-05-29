package io.rong.imlib.ipc;

import android.app.Service;
import android.content.Intent;
import android.os.IBinder;
import android.os.Process;
import android.text.TextUtils;
import io.rong.common.SystemUtils;
import io.rong.common.fwlog.FwLog;
import io.rong.common.rlog.RLog;
import io.rong.imlib.LibHandlerStub;
import io.rong.imlib.RCConfiguration;
import io.rong.imlib.statistics.CrashDetails;
import java.lang.Thread;

/* loaded from: classes.dex */
public class RongService extends Service implements Thread.UncaughtExceptionHandler {
    private final String TAG = "RongService";
    private Thread.UncaughtExceptionHandler defaultExceptionHandler;

    @Override // android.app.Service
    public void onCreate() {
        super.onCreate();
        RLog.d(this.TAG, "onCreate, pid=" + Process.myPid());
        this.defaultExceptionHandler = Thread.getDefaultUncaughtExceptionHandler();
        Thread.setDefaultUncaughtExceptionHandler(this);
    }

    @Override // android.app.Service
    public IBinder onBind(Intent intent) {
        RLog.d(this.TAG, "onBind, pid=" + Process.myPid());
        String stringExtra = intent.getStringExtra("appKey");
        String stringExtra2 = intent.getStringExtra("deviceId");
        String stringExtra3 = intent.getStringExtra("soDir");
        String stringExtra4 = intent.getStringExtra("config");
        RLog.d(this.TAG, "onBind, success configJson " + stringExtra4);
        RCConfiguration.getInstance().fromJsonString(stringExtra4);
        RCConfiguration rCConfiguration = RCConfiguration.getInstance();
        int intExtra = intent.getIntExtra("pingTimeout", 0);
        boolean booleanExtra = intent.getBooleanExtra("isBackUpDb", false);
        if (!SystemUtils.isValidAppKey(stringExtra) || TextUtils.isEmpty(stringExtra2) || rCConfiguration == null) {
            return null;
        }
        return new LibHandlerStub(getApplicationContext(), stringExtra, stringExtra2, rCConfiguration, stringExtra3, intExtra, booleanExtra, false);
    }

    @Override // android.app.Service
    public boolean onUnbind(Intent intent) {
        RLog.d(this.TAG, "onUnbind, pid=" + Process.myPid());
        return super.onUnbind(intent);
    }

    @Override // android.app.Service
    public void onDestroy() {
        RLog.d(this.TAG, "onDestroy, pid=" + Process.myPid());
        Process.killProcess(Process.myPid());
    }

    @Override // java.lang.Thread.UncaughtExceptionHandler
    public void uncaughtException(Thread t, Throwable e) {
        String string = e.toString();
        if (!TextUtils.isEmpty(string) && string.contains(":")) {
            string = string.substring(0, string.indexOf(":"));
        }
        FwLog.write(1, 0, FwLog.LogTag.L_CRASH_IPC_TRB_F.getTag(), "stacks|reason|env", FwLog.stackToString(e), string, CrashDetails.getIMCrashData(getApplicationContext(), e.toString()));
        this.defaultExceptionHandler.uncaughtException(t, e);
    }
}
