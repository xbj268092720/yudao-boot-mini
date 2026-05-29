package io.rong.common;

import android.app.AlarmManager;
import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import android.os.Build;
import android.os.SystemClock;
import androidx.core.app.NotificationCompat;
import androidx.media3.common.C;
import io.rong.common.fwlog.FwLog;
import io.rong.imlib.HeartbeatReceiver;
import io.rong.imlib.RCConfiguration;
import io.rong.imlib.common.DeviceUtils;
import io.rong.push.core.PushUtils;

/* loaded from: classes2.dex */
public class WakeLockUtils {
    private static final int HEARTBEAT_TIMER_MIN = 10000;
    private static final String TAG = "WakeLockUtils";
    private static volatile boolean cancelHeartbeat = false;
    private static long interval;

    public static void scheduleHeartbeat(Context context) {
        PendingIntent broadcast;
        String str = TAG;
        RLog.d(str, "startNextHeartbeat " + context.getPackageName() + ", cancelHeartbeat " + cancelHeartbeat);
        if (cancelHeartbeat) {
            return;
        }
        Intent intent = new Intent(context, (Class<?>) HeartbeatReceiver.class);
        intent.setPackage(context.getPackageName());
        if (DeviceUtils.isBuildVersionFromAndroidM()) {
            broadcast = PendingIntent.getBroadcast(context, 0, intent, 201326592);
        } else {
            broadcast = PendingIntent.getBroadcast(context, 0, intent, C.BUFFER_FLAG_FIRST_SAMPLE);
        }
        AlarmManager alarmManager = (AlarmManager) context.getSystemService(NotificationCompat.CATEGORY_ALARM);
        if (alarmManager == null || broadcast == null) {
            RLog.e(str, "alarmManager or PendingIntent is null");
            return;
        }
        if (interval <= 0) {
            long heartbeatTimer = RCConfiguration.getInstance().getHeartbeatTimer();
            interval = heartbeatTimer;
            if (heartbeatTimer < 10000) {
                interval = 10000L;
            }
        }
        long jElapsedRealtime = SystemClock.elapsedRealtime() + interval;
        alarmManager.cancel(broadcast);
        FwLog.write(4, 0, FwLog.LogTag.L_PING_S.getTag(), "interval|enabled", interval, true);
        try {
            if (Build.VERSION.SDK_INT < 31 || alarmManager.canScheduleExactAlarms()) {
                alarmManager.setExact(2, jElapsedRealtime, broadcast);
            } else {
                alarmManager.set(2, jElapsedRealtime, broadcast);
            }
        } catch (Exception e) {
            RLog.e(TAG, "alarmManager setExact or set method exception", e);
        }
    }

    public static void cancelHeartbeat(Context context) {
        PendingIntent broadcast;
        FwLog.write(4, 0, FwLog.LogTag.L_PING_S.getTag(), "interval|enabled", interval, false);
        String str = TAG;
        RLog.d(str, "cancelHeartbeat " + context.getPackageName());
        Intent intent = new Intent(context, (Class<?>) HeartbeatReceiver.class);
        intent.setPackage(context.getPackageName());
        if (DeviceUtils.isBuildVersionFromAndroidM()) {
            broadcast = PendingIntent.getBroadcast(context, 0, intent, 201326592);
        } else {
            broadcast = PendingIntent.getBroadcast(context, 0, intent, C.BUFFER_FLAG_FIRST_SAMPLE);
        }
        AlarmManager alarmManager = (AlarmManager) context.getSystemService(NotificationCompat.CATEGORY_ALARM);
        if (alarmManager == null || broadcast == null) {
            RLog.e(str, "alarmManager or PendingIntent is null");
        } else {
            alarmManager.cancel(broadcast);
        }
    }

    public static void disableSDKHeartBeat(Context context) {
        RLog.d(TAG, "cancelSDKHeartBeat ");
        cancelHeartbeat = true;
        PushUtils.setComponentStateDisabled(context, HeartbeatReceiver.class);
    }
}
