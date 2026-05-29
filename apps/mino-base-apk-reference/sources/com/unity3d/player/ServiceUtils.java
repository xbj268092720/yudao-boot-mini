package com.unity3d.player;

import android.content.Context;
import android.content.Intent;
import android.util.Log;

/* loaded from: classes2.dex */
public class ServiceUtils {
    public static void startKeepAliveService(Context context) {
        Log.d("[KEEPALIVE]", "启动前台保活服务");
        try {
            context.startForegroundService(new Intent(context, (Class<?>) VoiceKeepAliveService.class));
        } catch (Exception e) {
            Log.e("[KEEPALIVE]", "启动前台保活服务失败", e);
            e.printStackTrace();
        }
    }

    public static void stopKeepAliveService(Context context) {
        try {
            Log.d("[KEEPALIVE]", "停止前台保活服务");
            context.stopService(new Intent(context, (Class<?>) VoiceKeepAliveService.class));
        } catch (Exception e) {
            Log.e("[KEEPALIVE]", "停止前台保活服务失败", e);
            e.printStackTrace();
        }
    }

    public static void startKeepAliveService2(Context context) {
        Log.d("[KEEPALIVE]", "启动前台保活服务2");
        try {
            context.startForegroundService(new Intent(context, (Class<?>) VoiceKeepAliveService2.class));
        } catch (Exception e) {
            Log.e("[KEEPALIVE]", "启动前台保活服务失败2", e);
            e.printStackTrace();
        }
    }

    public static void stopKeepAliveService2(Context context) {
        try {
            Log.d("[KEEPALIVE]", "停止前台保活服务2");
            context.stopService(new Intent(context, (Class<?>) VoiceKeepAliveService2.class));
        } catch (Exception e) {
            Log.e("[KEEPALIVE]", "停止前台保活服务失败2", e);
            e.printStackTrace();
        }
    }
}
