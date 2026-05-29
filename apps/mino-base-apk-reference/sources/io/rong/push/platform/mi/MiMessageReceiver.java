package io.rong.push.platform.mi;

import android.content.Context;
import com.xiaomi.mipush.sdk.MiPushClient;
import com.xiaomi.mipush.sdk.MiPushCommandMessage;
import com.xiaomi.mipush.sdk.MiPushMessage;
import com.xiaomi.mipush.sdk.PushMessageReceiver;
import io.rong.push.PushManager;
import io.rong.push.PushType;
import io.rong.push.common.PushConst;
import io.rong.push.common.RLog;
import io.rong.push.core.PushUtils;
import io.rong.push.notification.PushNotificationMessage;
import io.rong.push.platform.IPush;
import java.util.List;
import org.json.JSONException;

/* loaded from: classes3.dex */
public class MiMessageReceiver extends PushMessageReceiver {
    private static final String TAG = "MiMessageReceiver";

    public void onReceivePassThroughMessage(Context context, MiPushMessage message) {
        if (message == null) {
            return;
        }
        RLog.v(TAG, "onReceivePassThroughMessage is called. " + message.toString());
    }

    public void onNotificationMessageClicked(Context context, MiPushMessage message) throws JSONException {
        if (message == null) {
            return;
        }
        RLog.v(TAG, "onNotificationMessageClicked is called. " + message.toString());
        PushManager.getInstance().onNotificationMessageClicked(context, null, PushType.XIAOMI, PushUtils.transformXiaomi(message));
    }

    public void onNotificationMessageArrived(Context context, MiPushMessage message) throws JSONException {
        if (message == null) {
            return;
        }
        RLog.v(TAG, "onNotificationMessageArrived is called. " + message.toString());
        PushNotificationMessage pushNotificationMessageTransformXiaomi = PushUtils.transformXiaomi(message);
        if (pushNotificationMessageTransformXiaomi != null) {
            PushManager.getInstance().onNotificationMessageArrived(context, PushType.XIAOMI, pushNotificationMessageTransformXiaomi);
        }
    }

    public void onCommandResult(Context context, MiPushCommandMessage message) {
        if (message == null) {
            return;
        }
        RLog.v(TAG, "onCommandResult is called. " + message.toString());
    }

    public void onReceiveRegisterResult(Context context, MiPushCommandMessage message) {
        if (message == null) {
            return;
        }
        String command = message.getCommand();
        List commandArguments = message.getCommandArguments();
        String str = null;
        String str2 = (commandArguments == null || commandArguments.isEmpty()) ? null : (String) commandArguments.get(0);
        if (commandArguments != null && commandArguments.size() > 1) {
            str = (String) commandArguments.get(1);
        }
        RLog.d(TAG, "onReceiveRegisterResult. cmdArg1: " + str2 + "; cmdArg2:" + str);
        if ("register".equals(command)) {
            if (message.getResultCode() == 0) {
                PushManager.getInstance().onReceiveToken(context, PushType.XIAOMI, str2, MiPushClient.getAppRegion(context), true);
            } else {
                PushManager.getInstance().onErrorResponse(context, PushType.XIAOMI, PushConst.PUSH_ACTION_REQUEST_TOKEN, message.getResultCode());
                IPush.onGetTokenError(PushType.XIAOMI, message.getResultCode(), message.getReason());
            }
        }
    }
}
