package io.rong.push.platform;

import android.content.Context;
import io.rong.push.PushEventListener;
import io.rong.push.PushType;
import io.rong.push.RongPushClient;
import io.rong.push.pushconfig.PushConfig;

/* loaded from: classes3.dex */
public interface IPush {
    PushType getPushType();

    void register(Context context, PushConfig pushConfig, long pushConfigId);

    static void onGetTokenError(PushType pushType, long code, String errorMessage) {
        PushEventListener pushEventListener = RongPushClient.getPushEventListener();
        if (pushEventListener != null) {
            pushEventListener.onGetTokenError(pushType, code, errorMessage);
        }
    }
}
