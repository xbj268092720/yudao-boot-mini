package io.rong.push.platform.vivo;

import android.content.Context;
import androidx.media3.extractor.text.ttml.TtmlNode;
import com.vivo.push.model.UPSNotificationMessage;
import com.vivo.push.sdk.OpenClientPushMessageReceiver;
import io.rong.push.PushManager;
import io.rong.push.PushType;
import io.rong.push.RongPushClient;
import io.rong.push.common.RLog;
import io.rong.push.notification.PushNotificationMessage;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes3.dex */
public class VivoPushMessageReceiver extends OpenClientPushMessageReceiver {
    private static final String TAG = "VivoPushMessageReceiver";

    public void onNotificationMessageClicked(Context context, UPSNotificationMessage message) {
        if (message == null) {
            return;
        }
        RLog.v(TAG, "onNotificationMessageClicked is called. " + message.getContent() + ", " + message.getParams());
        PushNotificationMessage pushNotificationMessageTransformVivoToPushMessage = transformVivoToPushMessage(message.getTitle(), message.getContent(), message.getParams());
        if (pushNotificationMessageTransformVivoToPushMessage != null) {
            PushManager.getInstance().onNotificationMessageClicked(context, null, PushType.VIVO, pushNotificationMessageTransformVivoToPushMessage);
        }
    }

    public void onReceiveRegId(Context context, String token) {
        RLog.d(TAG, "Vivo onReceiveRegId:" + token);
        PushManager.getInstance().onReceiveToken(context, PushType.VIVO, token, null, true);
    }

    private PushNotificationMessage transformVivoToPushMessage(String title, String content, Map<String, String> params) {
        String str;
        if (params == null || (str = params.get("rc")) == null) {
            return null;
        }
        try {
            JSONObject jSONObject = new JSONObject(str);
            PushNotificationMessage pushNotificationMessage = new PushNotificationMessage();
            pushNotificationMessage.setPushTitle(title);
            pushNotificationMessage.setPushContent(content);
            pushNotificationMessage.setConversationType(RongPushClient.ConversationType.setValue(jSONObject.optInt("conversationType")));
            pushNotificationMessage.setSourceType(getType(jSONObject.optInt("sourceType")));
            pushNotificationMessage.setSenderId(jSONObject.optString("fromUserId"));
            pushNotificationMessage.setObjectName(jSONObject.optString("objectName"));
            pushNotificationMessage.setPushId(jSONObject.optString(TtmlNode.ATTR_ID));
            pushNotificationMessage.setToId(jSONObject.optString("tId"));
            pushNotificationMessage.setTargetId(jSONObject.optString("targetId"));
            String str2 = params.get("appData");
            if (str2 != null) {
                pushNotificationMessage.setPushData(str2);
            }
            return pushNotificationMessage;
        } catch (JSONException e) {
            RLog.e("PushUtils", "transformToPushMessage:" + e.getMessage());
            return null;
        }
    }

    private PushNotificationMessage.PushSourceType getType(int type) {
        for (PushNotificationMessage.PushSourceType pushSourceType : PushNotificationMessage.PushSourceType.values()) {
            if (pushSourceType.ordinal() == type) {
                return pushSourceType;
            }
        }
        return PushNotificationMessage.PushSourceType.LOCAL_MESSAGE;
    }
}
