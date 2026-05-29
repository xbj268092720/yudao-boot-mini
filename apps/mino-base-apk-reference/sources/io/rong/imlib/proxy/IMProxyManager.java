package io.rong.imlib.proxy;

import android.text.TextUtils;
import io.rong.imlib.IRongCoreCallback;
import io.rong.imlib.IRongCoreEnum;
import io.rong.imlib.model.RCIMProxy;

/* loaded from: classes3.dex */
public class IMProxyManager {
    private static final String TAG = "ProxyManager";
    private RCIMProxy mRCIMProxy;
    private final RCIMProxyTestHttpRequest mRCIMProxyTestHttpRequest;

    private IMProxyManager() {
        this.mRCIMProxyTestHttpRequest = new RCIMProxyTestHttpRequest();
    }

    public static IMProxyManager getInstance() {
        return SingleHolder.INSTANCE;
    }

    private static class SingleHolder {
        private static final IMProxyManager INSTANCE = new IMProxyManager();

        private SingleHolder() {
        }
    }

    public RCIMProxy getRCIMProxy() {
        return this.mRCIMProxy;
    }

    public void setRCIMProxy(RCIMProxy RCIMProxy) {
        this.mRCIMProxy = RCIMProxy;
    }

    public void testProxy(RCIMProxy proxy, String testHost, IRongCoreCallback.Callback callback) {
        if (proxy == null || !proxy.isValid()) {
            callback.onError(IRongCoreEnum.CoreErrorCode.INVALID_PARAMETER_PROXY);
            return;
        }
        if (TextUtils.isEmpty(testHost) || TextUtils.isEmpty(testHost.trim())) {
            callback.onError(IRongCoreEnum.CoreErrorCode.INVALID_PARAMETER_TEST_HOST);
            return;
        }
        if (!testHost.startsWith("http://") && !testHost.startsWith("https://")) {
            testHost = "https://" + testHost;
        }
        this.mRCIMProxyTestHttpRequest.testProxyHost(proxy, testHost, callback);
    }
}
