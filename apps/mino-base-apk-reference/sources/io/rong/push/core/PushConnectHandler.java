package io.rong.push.core;

import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import io.rong.common.rlog.RLog;
import io.rong.imlib.common.DeviceUtils;
import io.rong.imlib.common.NetUtils;
import io.rong.push.PushErrorCode;
import io.rong.push.core.PushClient;
import io.rong.push.pushconfig.IResultCallback;
import java.io.IOException;
import java.net.URL;
import java.util.ArrayList;

/* loaded from: classes3.dex */
public class PushConnectHandler extends Handler {
    private final String TAG;
    private String appKey;
    private IResultCallback<String> callback;
    private Context context;
    private int index;
    private ArrayList<String> ipList;
    private PushClient pushClient;

    public PushConnectHandler(Looper looper) {
        super(looper);
        this.TAG = "PushConnectHandler";
    }

    public void connect(Context context, PushClient pushClient, ArrayList<String> ipList, String appKey, IResultCallback<String> callback) {
        this.pushClient = pushClient;
        this.ipList = ipList;
        this.appKey = appKey;
        this.callback = callback;
        this.context = context;
        sendEmptyMessage(0);
    }

    @Override // android.os.Handler
    public void handleMessage(Message msg) throws IOException {
        URL legalServer = NetUtils.getLegalServer(this.ipList.get(this.index), true);
        if (legalServer == null) {
            if (this.index < this.ipList.size() - 1) {
                sendEmptyMessage(this.index + 1);
            }
        } else {
            RLog.i(this.TAG, "push connect URL=" + legalServer);
            this.pushClient.connect(legalServer.getHost().replace("[", "").replace("]", ""), legalServer.getPort(), DeviceUtils.getDeviceId(this.context), new PushClient.ConnectStatusCallback() { // from class: io.rong.push.core.PushConnectHandler.1
                @Override // io.rong.push.core.PushClient.ConnectStatusCallback
                public void onConnected() {
                    RLog.i(PushConnectHandler.this.TAG, "push connect success.");
                    PushConnectHandler.this.callback.onSuccess("");
                }

                @Override // io.rong.push.core.PushClient.ConnectStatusCallback
                public void onError() {
                    RLog.i(PushConnectHandler.this.TAG, "push connect error.");
                    PushConnectHandler.this.pushClient.reset();
                    if (PushConnectHandler.this.index >= PushConnectHandler.this.ipList.size() - 1) {
                        PushConnectHandler.this.callback.onError(PushErrorCode.IO_EXCEPTION);
                    } else {
                        PushConnectHandler pushConnectHandler = PushConnectHandler.this;
                        pushConnectHandler.sendEmptyMessage(pushConnectHandler.index + 1);
                    }
                }
            });
        }
    }
}
