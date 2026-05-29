package io.rong.push.platform.hms;

import android.text.TextUtils;
import com.huawei.hms.push.HmsMessageService;
import com.huawei.hms.push.RemoteMessage;
import io.rong.push.PushManager;
import io.rong.push.PushType;
import io.rong.push.common.RLog;
import io.rong.push.platform.IPush;
import org.json.JSONException;

/* loaded from: classes3.dex */
public class HMSPushService extends HmsMessageService {
    private static final String TAG = "HMSPushService";

    /* JADX WARN: Multi-variable type inference failed */
    public void onMessageReceived(RemoteMessage pRemoteMessage) throws JSONException {
        super.onMessageReceived(pRemoteMessage);
        RLog.d(TAG, "onPushMsg");
        if (pRemoteMessage == null) {
            RLog.e(TAG, "pRemoteMessage is empty");
        } else if (!TextUtils.isEmpty(pRemoteMessage.getData())) {
            PushManager.getInstance().onPushRawData(this, PushType.HUAWEI, pRemoteMessage.getData());
        } else {
            RLog.e(TAG, "pRemoteMessage.getData is empty");
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void onNewToken(String pS) {
        super.onNewToken(pS);
        PushManager.getInstance().onReceiveToken(this, PushType.HUAWEI, pS, null, true);
    }

    public void onTokenError(Exception e) {
        super.onTokenError(e);
        RLog.e(TAG, "onTokenError. stack:" + e.getMessage());
        IPush.onGetTokenError(PushType.HUAWEI, -1L, "onTokenError. stack:" + e.getMessage());
    }
}
