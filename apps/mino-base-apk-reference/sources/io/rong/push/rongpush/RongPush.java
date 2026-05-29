package io.rong.push.rongpush;

import android.content.Context;
import android.content.Intent;
import android.os.Process;
import androidx.media3.extractor.text.ttml.TtmlNode;
import io.rong.common.fwlog.FwLog;
import io.rong.imlib.common.DeviceUtils;
import io.rong.push.PushManager;
import io.rong.push.PushType;
import io.rong.push.common.PushConst;
import io.rong.push.common.RLog;
import io.rong.push.platform.IPush;
import io.rong.push.pushconfig.PushConfig;

/* loaded from: classes3.dex */
public class RongPush implements IPush {
    private static final String TAG = "RongPush";
    private final String RONG_TOKEN = "RongToken";

    @Override // io.rong.push.platform.IPush
    public void register(Context context, PushConfig pushConfig, long pushConfigId) {
        FwLog.info(FwLog.LogTag.L_PUSH_CONFIG_REGISTER_T, FwLog.param(TtmlNode.ATTR_ID, Long.valueOf(pushConfigId)).add(PushConst.PUSH_TYPE, PushType.RONG.getName()).add("info", "start register"));
        try {
            Intent intent = new Intent(context, (Class<?>) PushService.class);
            intent.setAction(PushConst.ACTION_INIT_PUSH);
            intent.putExtra("deviceId", DeviceUtils.getDeviceId(context));
            intent.putExtra("appKey", pushConfig.getAppKey());
            intent.putExtra(PushConst.PushDomain, pushConfig.getPushDomain());
            intent.putExtra(PushConst.MAIN_PID, Process.myPid());
            PushService.enqueueWork(context, intent);
        } catch (SecurityException e) {
            RLog.e(TAG, "start PushService. " + e.getMessage());
        }
        PushManager.getInstance().onReceiveToken(context, PushType.RONG, "RongToken", null, true);
    }

    @Override // io.rong.push.platform.IPush
    public PushType getPushType() {
        return PushType.RONG;
    }
}
