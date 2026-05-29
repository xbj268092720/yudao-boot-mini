package io.rong.push.platform.meizu;

import android.content.Context;
import android.text.TextUtils;
import androidx.media3.extractor.text.ttml.TtmlNode;
import io.rong.common.fwlog.FwLog;
import io.rong.push.PushErrorCode;
import io.rong.push.PushManager;
import io.rong.push.PushType;
import io.rong.push.common.PushConst;
import io.rong.push.common.RLog;
import io.rong.push.platform.IPush;
import io.rong.push.pushconfig.PushConfig;

/* loaded from: classes3.dex */
public class MeizuPush implements IPush {
    private final String TAG = "MeizuPush";

    @Override // io.rong.push.platform.IPush
    public void register(Context context, PushConfig pushConfig, long pushConfigId) {
        FwLog.info(FwLog.LogTag.L_PUSH_CONFIG_REGISTER_T, FwLog.param(TtmlNode.ATTR_ID, Long.valueOf(pushConfigId)).add(PushConst.PUSH_TYPE, PushType.MEIZU.getName()).add("info", "start register"));
        if (TextUtils.isEmpty(pushConfig.getMzAppId()) || TextUtils.isEmpty(pushConfig.getMzAppKey())) {
            RLog.e(this.TAG, "appId or appKey can't be empty!");
            PushManager.getInstance().onErrorResponse(context, PushType.MEIZU, PushConst.PUSH_ACTION_REQUEST_TOKEN, PushErrorCode.PARAMETER_ERROR.getCode());
            IPush.onGetTokenError(getPushType(), PushErrorCode.PARAMETER_ERROR.getCode(), "appId or appKey can't be empty!");
        } else {
            String pushId = com.meizu.cloud.pushsdk.PushManager.getPushId(context);
            if (TextUtils.isEmpty(pushId)) {
                com.meizu.cloud.pushsdk.PushManager.register(context, pushConfig.getMzAppId(), pushConfig.getMzAppKey());
            } else {
                PushManager.getInstance().onReceiveToken(context, PushType.MEIZU, pushId, null, true);
            }
        }
    }

    @Override // io.rong.push.platform.IPush
    public PushType getPushType() {
        return PushType.MEIZU;
    }
}
