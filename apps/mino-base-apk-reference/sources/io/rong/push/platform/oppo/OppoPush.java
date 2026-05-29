package io.rong.push.platform.oppo;

import android.app.NotificationChannel;
import android.app.NotificationManager;
import android.content.Context;
import androidx.media3.extractor.text.ttml.TtmlNode;
import com.heytap.msp.push.HeytapPushManager;
import com.heytap.msp.push.callback.ICallBackResultService;
import io.rong.common.fwlog.FwLog;
import io.rong.imlib.common.DeviceUtils;
import io.rong.push.PushErrorCode;
import io.rong.push.PushManager;
import io.rong.push.PushType;
import io.rong.push.common.PushConst;
import io.rong.push.common.RLog;
import io.rong.push.platform.IPush;
import io.rong.push.pushconfig.PushConfig;

/* loaded from: classes3.dex */
public class OppoPush implements IPush {
    private final String TAG = "OppoPush";

    @Override // io.rong.push.platform.IPush
    public void register(final Context context, PushConfig pushConfig, long pushConfigId) {
        NotificationManager notificationManager;
        FwLog.info(FwLog.LogTag.L_PUSH_CONFIG_REGISTER_T, FwLog.param(TtmlNode.ATTR_ID, Long.valueOf(pushConfigId)).add(PushConst.PUSH_TYPE, PushType.OPPO.getName()).add("info", "start register"));
        HeytapPushManager.init(context, true);
        boolean zIsSupportPush = false;
        try {
            zIsSupportPush = HeytapPushManager.isSupportPush(context);
        } catch (Error e) {
            RLog.e(this.TAG, "CheckOppoPush, the oppo sdk version may not support current im sdk version! e:" + e);
        } catch (Exception e2) {
            RLog.e(this.TAG, "CheckOppoPush Exception, e:" + e2);
        }
        if (!zIsSupportPush) {
            RLog.e(this.TAG, "the phone is not support oppo push!");
            PushManager.getInstance().onErrorResponse(context, PushType.OPPO, PushConst.PUSH_ACTION_REQUEST_TOKEN, PushErrorCode.NOT_SUPPORT_BY_OFFICIAL_PUSH.getCode());
            IPush.onGetTokenError(getPushType(), PushErrorCode.NOT_SUPPORT_BY_OFFICIAL_PUSH.getCode(), "Oppo Push not support");
            return;
        }
        RLog.d(this.TAG, "Oppo push start to register");
        HeytapPushManager.register(context.getApplicationContext(), pushConfig.getOppoAppKey(), pushConfig.getOppoAppSecret(), new ICallBackResultService() { // from class: io.rong.push.platform.oppo.OppoPush.1
            public void onError(int errorCode, String message, String packageName, String miniPackageName) {
            }

            public void onRegister(int responseCode, String registerID, String packageName, String miniPackageName) {
                RLog.d(OppoPush.this.TAG, "Oppo Push onRegister responseCode " + responseCode + ",registerID:" + registerID);
                if (responseCode == 0) {
                    PushManager.getInstance().onReceiveToken(context, PushType.OPPO, registerID, null, true);
                    return;
                }
                long j = responseCode;
                PushManager.getInstance().onErrorResponse(context, PushType.OPPO, PushConst.PUSH_ACTION_REQUEST_TOKEN, j);
                IPush.onGetTokenError(OppoPush.this.getPushType(), j, "Oppo Push register error");
            }

            public void onUnRegister(int responseCode, String packageName, String miniPackageName) {
                RLog.d(OppoPush.this.TAG, "OPPO Push onUnRegister - responseCode:" + responseCode);
            }

            public void onSetPushTime(int responseCode, String pushTime) {
                RLog.d(OppoPush.this.TAG, "OPPO Push onSetPushTime - responseCode:" + responseCode + ",pushTime:" + pushTime);
            }

            public void onGetPushStatus(int responseCode, int status) {
                RLog.d(OppoPush.this.TAG, "OPPO Push onGetPushStatus - responseCode:" + responseCode + ",status:" + status);
            }

            public void onGetNotificationStatus(int responseCode, int status) {
                RLog.d(OppoPush.this.TAG, "OPPO Push onGetNotificationStatus - responseCode:" + responseCode + ",status:" + status);
            }
        });
        if (!DeviceUtils.isBuildVersionFromAndroidO() || (notificationManager = (NotificationManager) context.getSystemService("notification")) == null) {
            return;
        }
        NotificationChannel notificationChannel = new NotificationChannel("rc_notification_id", context.getResources().getString(context.getResources().getIdentifier("rc_notification_channel_name", "string", context.getPackageName())), 3);
        notificationChannel.enableLights(true);
        notificationChannel.setLightColor(-16711936);
        notificationManager.createNotificationChannel(notificationChannel);
    }

    @Override // io.rong.push.platform.IPush
    public PushType getPushType() {
        return PushType.OPPO;
    }
}
