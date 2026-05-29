package io.rong.push.platform.honor;

import com.hihonor.push.sdk.HonorMessageService;
import com.hihonor.push.sdk.HonorPushDataMsg;
import io.rong.push.PushManager;
import io.rong.push.PushType;

/* loaded from: classes3.dex */
public class HonorPushService extends HonorMessageService {
    /* JADX WARN: Multi-variable type inference failed */
    public void onNewToken(String s) {
        super.onNewToken(s);
        PushManager.getInstance().onReceiveToken(this, PushType.HONOR, s, null, true);
    }

    public void onMessageReceived(HonorPushDataMsg honorPushDataMsg) {
        super.onMessageReceived(honorPushDataMsg);
    }
}
