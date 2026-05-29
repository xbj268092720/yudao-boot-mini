package io.rong.push.platform.google;

import android.content.Context;
import android.text.TextUtils;
import androidx.media3.extractor.text.ttml.TtmlNode;
import com.google.android.gms.tasks.OnCompleteListener;
import com.google.android.gms.tasks.Task;
import com.google.firebase.FirebaseApp;
import com.google.firebase.FirebaseOptions;
import com.google.firebase.messaging.FirebaseMessaging;
import io.rong.common.fwlog.FwLog;
import io.rong.common.rlog.RLog;
import io.rong.push.PushManager;
import io.rong.push.PushType;
import io.rong.push.common.PushCacheHelper;
import io.rong.push.common.PushConst;
import io.rong.push.core.PushUtils;
import io.rong.push.platform.IPush;
import io.rong.push.pushconfig.PushConfig;
import io.rong.push.pushconfig.PushConfigCenter;

/* loaded from: classes3.dex */
public class FCMPush implements IPush {
    private static final String TAG = "FCMPush";

    @Override // io.rong.push.platform.IPush
    public void register(final Context context, PushConfig pushConfig, long pushConfigId) {
        FwLog.info(FwLog.LogTag.L_PUSH_CONFIG_REGISTER_T, FwLog.param(TtmlNode.ATTR_ID, Long.valueOf(pushConfigId)).add(PushConst.PUSH_TYPE, PushType.GOOGLE_FCM.getName()).add("info", "start register"));
        if (FirebaseOptions.fromResource(context) == null) {
            FwLog.info(FwLog.LogTag.L_PUSH_CONFIG_REGISTER_R, FwLog.param(TtmlNode.ATTR_ID, Long.valueOf(pushConfigId)).add(PushConst.PUSH_TYPE, PushType.GOOGLE_FCM.getName()).add("info", "load fcm sdk applicationId failed, please check."));
            IPush.onGetTokenError(PushType.GOOGLE_FCM, -1L, "load fcm sdk applicationId failed, please check config.");
            return;
        }
        try {
            FirebaseApp.initializeApp(context);
            try {
                FirebaseMessaging.getInstance().setAutoInitEnabled(true);
                long jCheckPlayServices = PushUtils.checkPlayServices(context);
                if (jCheckPlayServices != 0) {
                    IPush.onGetTokenError(PushType.GOOGLE_FCM, jCheckPlayServices, "checkPlayServices failed, result:" + jCheckPlayServices);
                }
                FirebaseMessaging.getInstance().getToken().addOnCompleteListener(new OnCompleteListener<String>() { // from class: io.rong.push.platform.google.FCMPush.1
                    @Override // com.google.android.gms.tasks.OnCompleteListener
                    public void onComplete(Task<String> task) {
                        String message;
                        String token = PushConfigCenter.getToken(PushCacheHelper.getInstance().getToken(context), PushType.GOOGLE_FCM);
                        if (!task.isSuccessful()) {
                            if (task.getException() != null) {
                                message = task.getException().getMessage();
                                RLog.e(FCMPush.TAG, message);
                            } else {
                                message = "Unknown error";
                            }
                            FwLog.info(FwLog.LogTag.L_PUSH_CONFIG_S, FwLog.param("cachedToken", token).add(PushConst.PUSH_TYPE, PushType.GOOGLE_FCM.getName()).add("info", "get fcm token error ").add(PushConst.MESSAGE, message));
                            if (!TextUtils.isEmpty(token)) {
                                PushManager.getInstance().onReceiveToken(context, PushType.GOOGLE_FCM, token, null, true);
                                return;
                            } else {
                                Exception exception = task.getException();
                                IPush.onGetTokenError(FCMPush.this.getPushType(), -1L, exception == null ? "get fcm token error" : exception.getMessage());
                                return;
                            }
                        }
                        PushManager.getInstance().onReceiveToken(context, PushType.GOOGLE_FCM, task.getResult(), null, true);
                    }
                });
            } catch (Exception e) {
                RLog.e(TAG, "getInstance() is null", e);
                IPush.onGetTokenError(PushType.GOOGLE_FCM, -1L, "getInstance() is null, please check fcm sdk config.");
            }
        } catch (Exception e2) {
            FwLog.info(FwLog.LogTag.L_PUSH_CONFIG_REGISTER_R, FwLog.param(TtmlNode.ATTR_ID, Long.valueOf(pushConfigId)).add(PushConst.PUSH_TYPE, PushType.GOOGLE_FCM.getName()).add("info", "FirebaseApp initializeApp failed，e:" + e2.getMessage()));
            IPush.onGetTokenError(PushType.GOOGLE_FCM, -1L, "FirebaseApp initializeApp failed，e:" + e2.getMessage());
        }
    }

    @Override // io.rong.push.platform.IPush
    public PushType getPushType() {
        return PushType.GOOGLE_FCM;
    }
}
