package io.rong.push.notification;

import android.content.BroadcastReceiver;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.text.TextUtils;
import com.alipay.sdk.m.c0.d;
import io.rong.push.PushErrorCode;
import io.rong.push.PushType;
import io.rong.push.RongPushClient;
import io.rong.push.common.PushConst;
import io.rong.push.common.RLog;
import io.rong.push.core.PushUtils;
import io.rong.push.notification.PushNotificationMessage;

/* loaded from: classes3.dex */
public class PushMessageReceiver extends BroadcastReceiver {
    private static final String TAG = "PushMessageReceiver";

    public boolean onNotificationMessageArrived(Context context, PushType pushType, PushNotificationMessage notificationMessage) {
        return false;
    }

    public boolean onNotificationMessageClicked(Context context, PushType pushType, PushNotificationMessage notificationMessage) {
        return false;
    }

    @Override // android.content.BroadcastReceiver
    public final void onReceive(Context context, Intent intent) {
        PushType type;
        boolean zOnNotificationMessageClicked;
        RLog.d(TAG, "onReceive.action:" + intent.getAction());
        if (intent.getAction() == null) {
            RLog.e(TAG, "the intent action is null, return directly. ");
        }
        String stringExtra = intent.getStringExtra(PushConst.PUSH_TYPE);
        boolean zOnNotificationMessageArrived = false;
        int intExtra = intent.getIntExtra("left", 0);
        PushNotificationMessage pushNotificationMessage = (PushNotificationMessage) intent.getParcelableExtra(PushConst.MESSAGE);
        if (pushNotificationMessage == null && !intent.getAction().equals(PushConst.ACTION_THIRD_PARTY_PUSH_STATE)) {
            RLog.e(TAG, "message is null. Return directly!");
            return;
        }
        type = PushType.getType(stringExtra);
        String action = intent.getAction();
        action.hashCode();
        switch (action) {
            case "io.rong.push.intent.MESSAGE_CLICKED":
                if (pushNotificationMessage != null && !TextUtils.isEmpty(pushNotificationMessage.getPushId()) && (PushType.RONG.equals(type) || PushType.GOOGLE_FCM.equals(type))) {
                    RongPushClient.recordNotificationEvent(pushNotificationMessage, type);
                }
                if (RongPushClient.getPushEventListener() != null) {
                    zOnNotificationMessageClicked = RongPushClient.getPushEventListener().onNotificationMessageClicked(context, type, pushNotificationMessage);
                } else {
                    zOnNotificationMessageClicked = onNotificationMessageClicked(context, type, pushNotificationMessage);
                }
                if (!zOnNotificationMessageClicked && pushNotificationMessage != null && !handleVoIPNotification(context, pushNotificationMessage, intent.getAction())) {
                    handleNotificationClickEvent(context, intent.getBooleanExtra(PushConst.IS_MULTI, false), pushNotificationMessage);
                    break;
                }
                break;
            case "io.rong.push.intent.THIRD_PARTY_PUSH_STATE":
                String stringExtra2 = intent.getStringExtra("action");
                long longExtra = intent.getLongExtra(PushConst.RESULT_CODE, PushErrorCode.UNKNOWN.getCode());
                if (RongPushClient.getPushEventListener() != null) {
                    RongPushClient.getPushEventListener().onThirdPartyPushState(type, stringExtra2, longExtra);
                    break;
                } else {
                    onThirdPartyPushState(type, stringExtra2, longExtra);
                    break;
                }
            case "io.rong.push.intent.MESSAGE_ARRIVED":
                if (RongPushClient.getPushEventListener() != null && type.equals(PushType.RONG)) {
                    zOnNotificationMessageArrived = RongPushClient.getPushEventListener().preNotificationMessageArrived(context, type, pushNotificationMessage);
                } else if (RongPushClient.getPushEventListener() == null) {
                    zOnNotificationMessageArrived = onNotificationMessageArrived(context, type, pushNotificationMessage);
                }
                if (!zOnNotificationMessageArrived) {
                    if ((type.equals(PushType.RONG) || type.equals(PushType.GOOGLE_FCM) || type.equals(PushType.GOOGLE_GCM)) && pushNotificationMessage != null && !handleVoIPNotification(context, pushNotificationMessage, intent.getAction())) {
                        RLog.d(TAG, "switch message: sendNotification");
                        RongNotificationInterface.sendNotification(context, pushNotificationMessage, type, intExtra);
                        break;
                    }
                }
                break;
            default:
                RLog.e(TAG, "Unknown action, do nothing!");
                break;
        }
    }

    public void onThirdPartyPushState(PushType pushType, String action, long resultCode) {
        RLog.e(TAG, "onThirdPartyPushState pushType: " + pushType + " action: " + action + " resultCode: " + resultCode);
    }

    private void handleNotificationClickEvent(Context context, boolean isMulti, PushNotificationMessage notificationMessage) {
        String pushTitle;
        PushNotificationMessage.PushSourceType sourceType = notificationMessage.getSourceType();
        String str = sourceType.equals(PushNotificationMessage.PushSourceType.FROM_OFFLINE_MESSAGE) || sourceType.equals(PushNotificationMessage.PushSourceType.FROM_ADMIN) ? "true" : "false";
        Intent intent = new Intent();
        intent.setFlags(268435456);
        Uri.Builder builderBuildUpon = Uri.parse("rong://" + context.getPackageName()).buildUpon();
        if (notificationMessage.getSourceType().equals(PushNotificationMessage.PushSourceType.FROM_ADMIN)) {
            builderBuildUpon.appendPath("push_message").appendQueryParameter("targetId", notificationMessage.getTargetId()).appendQueryParameter("pushContent", notificationMessage.getPushContent()).appendQueryParameter("pushData", notificationMessage.getPushData()).appendQueryParameter("extra", notificationMessage.getExtra()).appendQueryParameter("isFromPush", str);
        } else if (isMulti) {
            builderBuildUpon.appendPath("conversationlist").appendQueryParameter("isFromPush", str);
        } else {
            Uri.Builder builderAppendQueryParameter = builderBuildUpon.appendPath("conversation").appendPath(notificationMessage.getConversationType().getName()).appendQueryParameter("targetId", notificationMessage.getTargetId());
            if (TextUtils.isEmpty(notificationMessage.getPushTitle())) {
                pushTitle = notificationMessage.getTargetUserName();
            } else {
                pushTitle = notificationMessage.getPushTitle();
            }
            builderAppendQueryParameter.appendQueryParameter(d.w, pushTitle).appendQueryParameter("isFromPush", str);
        }
        intent.setData(builderBuildUpon.build());
        intent.setPackage(context.getPackageName());
        try {
            context.startActivity(intent);
        } catch (Exception unused) {
            Uri data = intent.getData();
            RLog.e(TAG, "not found target activity:" + (data == null ? "null" : data.toString()));
        }
    }

    private boolean isVoIPMessage(String objName) {
        if (TextUtils.isEmpty(objName)) {
            return false;
        }
        return objName.equals("RC:VCInvite") || objName.equals("RC:VCModifyMem") || objName.equals("RC:VCHangup");
    }

    public boolean handleVoIPNotification(Context context, PushNotificationMessage notificationMessage, String type) {
        if (!isVoIPMessage(notificationMessage.getObjectName())) {
            return false;
        }
        Intent intent = new Intent();
        String pushBroadcastReceiverInfo = PushUtils.getPushBroadcastReceiverInfo(context, PushConst.PUSH_ACTION_VOIP_CALLINVITEMESSAGE);
        if (TextUtils.isEmpty(pushBroadcastReceiverInfo)) {
            RLog.i(TAG, "no receiver to handle voip message!");
            return false;
        }
        intent.setComponent(new ComponentName(context, pushBroadcastReceiverInfo));
        intent.setPackage(context.getPackageName());
        intent.putExtra(PushConst.MESSAGE, notificationMessage);
        if (PushConst.ACTION_NOTIFICATION_MESSAGE_ARRIVED.equals(type)) {
            intent.setAction(PushConst.PUSH_ACTION_VOIP_CALLINVITEMESSAGE);
        } else if (PushConst.ACTION_NOTIFICATION_MESSAGE_CLICKED.equals(type)) {
            intent.setAction(PushConst.PUSH_ACTION_VOIP_CALLINVITEMESSAGE_CLICKED);
        }
        context.sendBroadcast(intent);
        return true;
    }
}
