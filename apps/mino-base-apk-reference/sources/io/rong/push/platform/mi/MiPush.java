package io.rong.push.platform.mi;

import android.content.Context;
import android.text.TextUtils;
import androidx.media3.exoplayer.rtsp.RtspMediaSource;
import androidx.media3.extractor.text.ttml.TtmlNode;
import com.xiaomi.mipush.sdk.MiPushClient;
import io.rong.common.fwlog.FwLog;
import io.rong.push.PushErrorCode;
import io.rong.push.PushManager;
import io.rong.push.PushType;
import io.rong.push.TokenBean;
import io.rong.push.common.PushCacheHelper;
import io.rong.push.common.PushConst;
import io.rong.push.common.RLog;
import io.rong.push.platform.IPush;
import io.rong.push.pushconfig.PushConfig;
import io.rong.push.pushconfig.PushConfigCenter;
import java.util.List;
import java.util.Timer;
import java.util.TimerTask;

/* loaded from: classes3.dex */
public class MiPush implements IPush {
    private final String TAG = "MiPush";

    @Override // io.rong.push.platform.IPush
    public void register(Context context, PushConfig pushConfig, long pushConfigId) {
        registerMiPush(context, pushConfig, pushConfigId);
        retryRegisterMiPush(context, pushConfig, pushConfigId);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void registerMiPush(Context context, PushConfig pushConfig, long pushConfigId) {
        FwLog.info(FwLog.LogTag.L_PUSH_CONFIG_REGISTER_T, FwLog.param(TtmlNode.ATTR_ID, Long.valueOf(pushConfigId)).add(PushConst.PUSH_TYPE, PushType.XIAOMI.getName()).add("info", "start register"));
        if (TextUtils.isEmpty(pushConfig.getMiAppId()) || TextUtils.isEmpty(pushConfig.getMiAppKey())) {
            RLog.e(this.TAG, "appId or appKey can't be empty!");
            PushManager.getInstance().onErrorResponse(context, PushType.XIAOMI, PushConst.PUSH_ACTION_REQUEST_TOKEN, PushErrorCode.PARAMETER_ERROR.getCode());
            IPush.onGetTokenError(getPushType(), PushErrorCode.PARAMETER_ERROR.getCode(), "Mi Push register error");
        } else {
            try {
                MiPushClient.registerPush(context, pushConfig.getMiAppId(), pushConfig.getMiAppKey());
            } catch (Exception e) {
                FwLog.info(FwLog.LogTag.L_PUSH_CONFIG_REGISTER_R, FwLog.param(TtmlNode.ATTR_ID, Long.valueOf(pushConfigId)).add(PushConst.PUSH_TYPE, PushType.XIAOMI.getName()).add("error", FwLog.stackToString(e)));
            }
        }
    }

    private void retryRegisterMiPush(final Context context, final PushConfig pushConfig, final long pushConfigId) {
        new Timer().schedule(new TimerTask() { // from class: io.rong.push.platform.mi.MiPush.1
            @Override // java.util.TimerTask, java.lang.Runnable
            public void run() {
                List<TokenBean> token = PushCacheHelper.getInstance().getToken(context);
                if (PushConfigCenter.containsType(token, PushType.XIAOMI)) {
                    RLog.e(MiPush.this.TAG, "xiaomi push has registered");
                    RLog.e(MiPush.this.TAG, "xiaomi push has registered  " + token);
                } else {
                    RLog.e(MiPush.this.TAG, "retry register xiaomi push");
                    MiPush.this.registerMiPush(context, pushConfig, pushConfigId);
                }
            }
        }, RtspMediaSource.DEFAULT_TIMEOUT_MS);
    }

    @Override // io.rong.push.platform.IPush
    public PushType getPushType() {
        return PushType.XIAOMI;
    }
}
