package io.rong.push.platform.google;

import android.os.Bundle;
import com.google.android.gms.gcm.GcmListenerService;
import io.rong.push.PushManager;
import io.rong.push.PushType;
import io.rong.push.common.PushConst;
import io.rong.push.common.RLog;
import org.json.JSONException;

/* loaded from: classes3.dex */
public class RongGcmListenerService extends GcmListenerService {
    private static final String TAG = "RongGcmListenerService";

    /* JADX WARN: Multi-variable type inference failed */
    public void onMessageReceived(String from, Bundle data) throws JSONException {
        RLog.d(TAG, "onMessageReceived");
        if (data == null) {
            return;
        }
        PushManager.getInstance().onPushRawData(this, PushType.GOOGLE_GCM, data.getString(PushConst.MESSAGE));
    }
}
