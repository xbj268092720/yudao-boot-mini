package io.rong.push.platform.hms;

import android.content.Context;
import android.os.Looper;
import android.text.TextUtils;
import androidx.media3.extractor.text.ttml.TtmlNode;
import com.huawei.agconnect.config.AGConnectServicesConfig;
import com.huawei.hms.aaid.HmsInstanceId;
import com.huawei.hms.common.ApiException;
import io.rong.common.fwlog.FwLog;
import io.rong.imlib.common.ExecutorFactory;
import io.rong.push.PushManager;
import io.rong.push.PushType;
import io.rong.push.common.PushConst;
import io.rong.push.common.RLog;
import io.rong.push.platform.IPush;
import io.rong.push.pushconfig.PushConfig;

/* loaded from: classes3.dex */
public class HWPush implements IPush {
    private static final String TAG = "HWPush";

    @Override // io.rong.push.platform.IPush
    public void register(final Context context, final PushConfig pushConfig, long pushConfigId) {
        FwLog.info(FwLog.LogTag.L_PUSH_CONFIG_REGISTER_T, FwLog.param(TtmlNode.ATTR_ID, Long.valueOf(pushConfigId)).add(PushConst.PUSH_TYPE, PushType.HUAWEI.getName()).add("info", "start register"));
        if (Looper.getMainLooper() != Looper.myLooper()) {
            action(context);
        } else {
            ExecutorFactory.getInstance().PriorityExecutor().execute(new Runnable() { // from class: io.rong.push.platform.hms.HWPush.1
                @Override // java.lang.Runnable
                public void run() {
                    HWPush.this.action(context);
                }
            });
        }
    }

    @Override // io.rong.push.platform.IPush
    public PushType getPushType() {
        return PushType.HUAWEI;
    }

    public void action(Context context) {
        RLog.d(TAG, "HMS start get token");
        try {
            String token = HmsInstanceId.getInstance(context).getToken(AGConnectServicesConfig.fromContext(context).getString("client/app_id"), "HCM");
            if (TextUtils.isEmpty(token)) {
                return;
            }
            PushManager.getInstance().onReceiveToken(context, PushType.HUAWEI, token, null, true);
        } catch (Throwable th) {
            long statusCode = th instanceof ApiException ? th.getStatusCode() : -1;
            PushManager.getInstance().onErrorResponse(context, PushType.HUAWEI, PushConst.PUSH_ACTION_REQUEST_TOKEN, statusCode);
            RLog.i(TAG, "getToken failed, " + th);
            IPush.onGetTokenError(getPushType(), statusCode, th.getMessage());
        }
    }
}
