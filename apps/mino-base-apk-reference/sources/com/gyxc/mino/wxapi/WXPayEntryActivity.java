package com.gyxc.mino.wxapi;

import android.app.Activity;
import android.os.Bundle;
import android.util.Log;
import android.widget.Toast;
import com.tencent.mm.opensdk.modelbase.BaseReq;
import com.tencent.mm.opensdk.modelbase.BaseResp;
import com.tencent.mm.opensdk.openapi.IWXAPI;
import com.tencent.mm.opensdk.openapi.IWXAPIEventHandler;
import com.tencent.mm.opensdk.openapi.WXAPIFactory;
import com.unity3d.player.UnityPlayer;
import com.unity3d.player.UnityPlayerActivity;

/* loaded from: classes2.dex */
public class WXPayEntryActivity extends Activity implements IWXAPIEventHandler {
    private IWXAPI api;

    @Override // com.tencent.mm.opensdk.openapi.IWXAPIEventHandler
    public void onReq(BaseReq baseReq) {
    }

    @Override // android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        IWXAPI iwxapiCreateWXAPI = WXAPIFactory.createWXAPI(this, UnityPlayerActivity.WX_APP_ID);
        this.api = iwxapiCreateWXAPI;
        iwxapiCreateWXAPI.handleIntent(getIntent(), this);
    }

    @Override // com.tencent.mm.opensdk.openapi.IWXAPIEventHandler
    public void onResp(BaseResp baseResp) {
        if (baseResp.getType() == 5) {
            int i = baseResp.errCode;
            if (i == 0) {
                Toast.makeText(this, "支付成功", 0).show();
                sendPayResult(1, true);
            } else if (i == -2) {
                Toast.makeText(this, "用户取消支付", 0).show();
                sendPayResult(1, false);
            } else {
                Toast.makeText(this, "支付失败:" + i, 0).show();
                sendPayResult(1, false);
            }
            finish();
        }
    }

    private void sendPayResult(int i, boolean z) {
        Log.d(UnityPlayerActivity.TAG_PAY, "支付结果：payType=" + i + ", success=" + z);
        UnityPlayer.UnitySendMessage("NativeInterface", "PayResult", (z ? 1 : 0) + "");
    }
}
