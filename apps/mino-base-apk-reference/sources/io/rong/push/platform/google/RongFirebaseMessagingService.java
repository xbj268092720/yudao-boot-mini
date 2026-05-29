package io.rong.push.platform.google;

import com.google.firebase.messaging.FirebaseMessagingService;
import com.google.firebase.messaging.RemoteMessage;
import io.rong.common.fwlog.FwLog;
import io.rong.push.PushManager;
import io.rong.push.PushType;
import io.rong.push.common.PushConst;
import io.rong.push.common.RLog;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes3.dex */
public class RongFirebaseMessagingService extends FirebaseMessagingService {
    private static final String TAG = "RongFirebaseMessagingService";

    /* JADX WARN: Multi-variable type inference failed */
    public void onMessageReceived(RemoteMessage remoteMessage) {
        if (remoteMessage == null) {
            return;
        }
        try {
            FwLog.write(4, 0, FwLog.LogTag.L_FCMPush_S.getTag(), "arriveTime|priority|OriginalPriority|SentTime", Long.valueOf(System.currentTimeMillis()), Integer.valueOf(remoteMessage.getPriority()), Integer.valueOf(remoteMessage.getOriginalPriority()), Long.valueOf(remoteMessage.getSentTime()));
            PushManager.getInstance().onPushRawData(this, PushType.GOOGLE_FCM, new JSONObject(remoteMessage.getData()).getString(PushConst.MESSAGE));
        } catch (JSONException e) {
            e.printStackTrace();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void onNewToken(String s) {
        super.onNewToken(s);
        RLog.d(TAG, "on NewToken");
        PushManager.getInstance().onReceiveToken(this, PushType.GOOGLE_FCM, s, null, true);
    }
}
