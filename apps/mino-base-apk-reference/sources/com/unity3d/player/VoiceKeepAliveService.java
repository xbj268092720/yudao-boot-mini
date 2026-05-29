package com.unity3d.player;

import android.app.Notification;
import android.app.NotificationChannel;
import android.app.NotificationManager;
import android.app.PendingIntent;
import android.app.Service;
import android.content.Intent;
import android.os.Build;
import android.os.IBinder;
import androidx.core.app.NotificationCompat;

/* loaded from: classes2.dex */
public class VoiceKeepAliveService extends Service {
    private static final String CHANNEL_ID = "mino_voice_keep_alive_channel";
    private static final String CHANNEL_NAME = "MinoAI语音";
    private static final int NOTIFICATION_ID = 10086;

    @Override // android.app.Service
    public IBinder onBind(Intent intent) {
        return null;
    }

    @Override // android.app.Service
    public void onCreate() {
        super.onCreate();
        createNotificationChannel();
    }

    @Override // android.app.Service
    public int onStartCommand(Intent intent, int i, int i2) {
        startForeground(NOTIFICATION_ID, buildForegroundNotification());
        return 1;
    }

    private Notification buildForegroundNotification() {
        PendingIntent activity;
        Intent launchAppIntent = getLaunchAppIntent();
        if (Build.VERSION.SDK_INT >= 31) {
            activity = PendingIntent.getActivity(this, 0, launchAppIntent, 201326592);
        } else {
            activity = PendingIntent.getActivity(this, 0, launchAppIntent, androidx.media3.common.C.BUFFER_FLAG_FIRST_SAMPLE);
        }
        NotificationCompat.Builder autoCancel = new NotificationCompat.Builder(this, CHANNEL_ID).setContentTitle("Mino-AI语音").setContentText("Mino-AI语音运行中...").setContentIntent(activity).setSmallIcon(R.drawable.ic_logo).setAutoCancel(false);
        if (Build.VERSION.SDK_INT >= 33) {
            autoCancel.setOngoing(true);
        }
        return autoCancel.build();
    }

    private void createNotificationChannel() {
        NotificationChannel notificationChannel = new NotificationChannel(CHANNEL_ID, CHANNEL_NAME, 2);
        notificationChannel.setDescription("用于在后台运行语音房时保持应用运行");
        ((NotificationManager) getSystemService("notification")).createNotificationChannel(notificationChannel);
    }

    private Intent getLaunchAppIntent() {
        Intent launchIntentForPackage = getPackageManager().getLaunchIntentForPackage(getPackageName());
        if (launchIntentForPackage != null) {
            launchIntentForPackage.addFlags(337641472);
            return launchIntentForPackage;
        }
        Intent intent = new Intent(this, (Class<?>) UnityPlayerActivity.class);
        intent.addFlags(335544320);
        return intent;
    }
}
