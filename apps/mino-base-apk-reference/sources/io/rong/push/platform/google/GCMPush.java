package io.rong.push.platform.google;

import android.content.Context;
import android.os.Bundle;
import androidx.media3.extractor.text.ttml.TtmlNode;
import com.google.android.gms.iid.InstanceID;
import io.rong.common.fwlog.FwLog;
import io.rong.push.PushErrorCode;
import io.rong.push.PushManager;
import io.rong.push.PushType;
import io.rong.push.common.PushConst;
import io.rong.push.common.RLog;
import io.rong.push.core.PushUtils;
import io.rong.push.platform.IPush;
import io.rong.push.pushconfig.PushConfig;
import java.io.IOException;

/* loaded from: classes3.dex */
public class GCMPush implements IPush {
    private final String TAG = "GCMPush";

    @Override // io.rong.push.platform.IPush
    public void register(Context context, PushConfig pushConfig, long pushConfigId) {
        FwLog.info(FwLog.LogTag.L_PUSH_CONFIG_REGISTER_T, FwLog.param(TtmlNode.ATTR_ID, Long.valueOf(pushConfigId)).add(PushConst.PUSH_TYPE, PushType.GOOGLE_GCM.getName()).add("info", "start register"));
        long jCheckPlayServices = PushUtils.checkPlayServices(context);
        if (jCheckPlayServices != 0) {
            PushManager.getInstance().onErrorResponse(context, PushType.GOOGLE_GCM, PushConst.PUSH_ACTION_CHECK_PLAYER_SERVICE, jCheckPlayServices);
            IPush.onGetTokenError(getPushType(), jCheckPlayServices, "checkPlayServices failed, result:" + jCheckPlayServices);
            return;
        }
        try {
            PushManager.getInstance().onReceiveToken(context, PushType.GOOGLE_GCM, InstanceID.getInstance(context).getToken(context.getResources().getString(context.getResources().getIdentifier("gcm_defaultSenderId", "string", context.getPackageName())), "GCM", (Bundle) null), null, true);
        } catch (IOException e) {
            RLog.e(this.TAG, e.getMessage());
            PushManager.getInstance().onErrorResponse(context, PushType.GOOGLE_GCM, PushConst.PUSH_ACTION_CHECK_PLAYER_SERVICE, PushErrorCode.IO_EXCEPTION.getCode());
            IPush.onGetTokenError(getPushType(), PushErrorCode.IO_EXCEPTION.getCode(), "get token failed, e:" + e.getMessage());
        }
    }

    @Override // io.rong.push.platform.IPush
    public PushType getPushType() {
        return PushType.GOOGLE_GCM;
    }
}
