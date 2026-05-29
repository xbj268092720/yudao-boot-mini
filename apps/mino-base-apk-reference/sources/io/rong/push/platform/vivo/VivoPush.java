package io.rong.push.platform.vivo;

import android.content.Context;
import androidx.media3.extractor.text.ttml.TtmlNode;
import com.vivo.push.IPushActionListener;
import com.vivo.push.PushClient;
import com.vivo.push.PushConfig;
import com.vivo.push.listener.IPushQueryActionListener;
import com.vivo.push.util.VivoPushException;
import io.rong.common.fwlog.FwLog;
import io.rong.push.PushErrorCode;
import io.rong.push.PushManager;
import io.rong.push.PushType;
import io.rong.push.common.PushConst;
import io.rong.push.common.RLog;
import io.rong.push.platform.IPush;
import io.rong.push.pushconfig.PushConfig;

/* loaded from: classes3.dex */
public class VivoPush implements IPush {
    private final String TAG = "VivoPush";

    @Override // io.rong.push.platform.IPush
    public void register(final Context context, PushConfig pushConfig, long pushConfigId) {
        FwLog.info(FwLog.LogTag.L_PUSH_CONFIG_REGISTER_T, FwLog.param(TtmlNode.ATTR_ID, Long.valueOf(pushConfigId)).add(PushConst.PUSH_TYPE, PushType.VIVO.getName()).add("info", "start register"));
        try {
            PushClient.getInstance(context.getApplicationContext()).initialize(new PushConfig.Builder().agreePrivacyStatement(true).build());
            try {
                PushClient.getInstance(context.getApplicationContext()).turnOnPush(new IPushActionListener() { // from class: io.rong.push.platform.vivo.VivoPush.1
                    public void onStateChanged(int i) {
                        RLog.d(VivoPush.this.TAG, "Vivo push onStateChanged:" + i);
                        if (i == 0) {
                            PushClient.getInstance(context.getApplicationContext()).getRegId(new IPushQueryActionListener() { // from class: io.rong.push.platform.vivo.VivoPush.1.1
                                public void onSuccess(String regid) {
                                    PushManager.getInstance().onReceiveToken(context, PushType.VIVO, regid, null, true);
                                }

                                public void onFail(Integer integer) {
                                    PushManager.getInstance().onErrorResponse(context, PushType.VIVO, PushConst.PUSH_ACTION_REQUEST_TOKEN, PushErrorCode.NOT_SUPPORT_BY_OFFICIAL_PUSH.getCode());
                                }
                            });
                            return;
                        }
                        if (i == 101) {
                            PushManager.getInstance().onErrorResponse(context, PushType.VIVO, PushConst.PUSH_ACTION_REQUEST_TOKEN, PushErrorCode.NOT_SUPPORT_BY_OFFICIAL_PUSH.getCode());
                        } else {
                            PushManager.getInstance().onErrorResponse(context, PushType.VIVO, PushConst.PUSH_ACTION_REQUEST_TOKEN, i);
                        }
                        IPush.onGetTokenError(VivoPush.this.getPushType(), i, "Vivo Push register error");
                    }
                });
            } catch (Exception unused) {
                RLog.i(this.TAG, "vivo push exception");
            }
        } catch (VivoPushException e) {
            RLog.d(this.TAG, "Vivo push initialize VivoPushException code=" + e.getCode());
            PushManager.getInstance().onErrorResponse(context, PushType.VIVO, PushConst.PUSH_ACTION_INITIALIZE, e.getCode());
            IPush.onGetTokenError(getPushType(), e.getCode(), "Vivo Push initialize error");
        }
    }

    @Override // io.rong.push.platform.IPush
    public PushType getPushType() {
        return PushType.VIVO;
    }
}
