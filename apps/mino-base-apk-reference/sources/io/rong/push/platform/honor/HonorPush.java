package io.rong.push.platform.honor;

import android.content.Context;
import androidx.media3.extractor.text.ttml.TtmlNode;
import com.hihonor.push.sdk.HonorPushCallback;
import com.hihonor.push.sdk.HonorPushClient;
import io.rong.common.fwlog.FwLog;
import io.rong.push.PushManager;
import io.rong.push.PushType;
import io.rong.push.common.PushConst;
import io.rong.push.platform.IPush;
import io.rong.push.pushconfig.PushConfig;

/* loaded from: classes3.dex */
public class HonorPush implements IPush {
    private static final String TAG = "HonorPush";

    @Override // io.rong.push.platform.IPush
    public void register(final Context context, final PushConfig pushConfig, final long pushConfigId) {
        FwLog.info(FwLog.LogTag.L_PUSH_CONFIG_REGISTER_T, FwLog.param(TtmlNode.ATTR_ID, Long.valueOf(pushConfigId)).add(PushConst.PUSH_TYPE, getPushType().getName()).add("info", "start register"));
        if (HonorPushClient.getInstance().checkSupportHonorPush(context)) {
            HonorPushClient.getInstance().init(context, false);
            HonorPushClient.getInstance().getPushToken(new HonorPushCallback<String>() { // from class: io.rong.push.platform.honor.HonorPush.1
                public void onSuccess(String s) {
                    PushManager.getInstance().onReceiveToken(context, HonorPush.this.getPushType(), s, null, true);
                }

                public void onFailure(int i, String s) {
                    FwLog.info(FwLog.LogTag.L_PUSH_CONFIG_REGISTER_R, FwLog.param(TtmlNode.ATTR_ID, Long.valueOf(pushConfigId)).add(PushConst.PUSH_TYPE, HonorPush.this.getPushType().getName()).add("info", "errorCode:" + i + ",errorMsg:" + s));
                    long j = i;
                    PushManager.getInstance().onErrorResponse(context, HonorPush.this.getPushType(), PushConst.PUSH_ACTION_REQUEST_TOKEN, j);
                    IPush.onGetTokenError(HonorPush.this.getPushType(), j, s);
                }
            });
        }
    }

    @Override // io.rong.push.platform.IPush
    public PushType getPushType() {
        return PushType.HONOR;
    }
}
