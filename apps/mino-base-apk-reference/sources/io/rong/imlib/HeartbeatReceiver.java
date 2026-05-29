package io.rong.imlib;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import io.rong.common.rlog.RLog;

/* loaded from: classes2.dex */
public class HeartbeatReceiver extends BroadcastReceiver {
    private static final String TAG = "HeartbeatReceiver";

    @Override // android.content.BroadcastReceiver
    public void onReceive(final Context context, Intent intent) {
        RLog.d(TAG, "onReceive: " + (intent != null ? intent.toString() : "null"));
        RongCoreClientImpl.getInstanceForInterior().sendHeartBeatPing();
    }
}
