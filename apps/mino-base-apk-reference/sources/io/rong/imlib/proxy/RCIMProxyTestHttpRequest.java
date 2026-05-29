package io.rong.imlib.proxy;

import android.util.Base64;
import com.alipay.sdk.m.n.b;
import com.google.common.net.HttpHeaders;
import io.rong.common.rlog.RLog;
import io.rong.common.utils.SSLUtils;
import io.rong.imlib.IRongCoreCallback;
import io.rong.imlib.IRongCoreEnum;
import io.rong.imlib.common.ExecutorFactory;
import io.rong.imlib.filetransfer.download.BaseRequest;
import io.rong.imlib.model.RCIMProxy;
import java.net.HttpURLConnection;
import java.net.InetSocketAddress;
import java.net.Proxy;
import java.net.URL;
import java.nio.charset.StandardCharsets;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import javax.net.ssl.HostnameVerifier;
import javax.net.ssl.HttpsURLConnection;
import javax.net.ssl.SSLContext;

/* loaded from: classes3.dex */
class RCIMProxyTestHttpRequest {
    private static final String TAG = "ProxyTestHttpRequest";
    private static final int TIME_OUT = 5000;
    private final ThreadPoolExecutor threadPoolExecutor;

    public RCIMProxyTestHttpRequest() {
        ThreadPoolExecutor threadPoolExecutor = new ThreadPoolExecutor(1, 3, 60L, TimeUnit.SECONDS, new LinkedBlockingQueue(3), ExecutorFactory.threadFactory("translationRequest"));
        this.threadPoolExecutor = threadPoolExecutor;
        threadPoolExecutor.allowCoreThreadTimeOut(true);
    }

    public void testProxyHost(final RCIMProxy rcimProxy, final String host, final IRongCoreCallback.Callback callback) {
        this.threadPoolExecutor.submit(new Runnable() { // from class: io.rong.imlib.proxy.RCIMProxyTestHttpRequest.1
            @Override // java.lang.Runnable
            public void run() {
                HttpURLConnection httpURLConnectionCreateUrlConnection = null;
                try {
                    try {
                        httpURLConnectionCreateUrlConnection = RCIMProxyTestHttpRequest.this.createUrlConnection(rcimProxy, host);
                        httpURLConnectionCreateUrlConnection.connect();
                        if (httpURLConnectionCreateUrlConnection.getErrorStream() == null) {
                            callback.onSuccess();
                        } else {
                            callback.onError(IRongCoreEnum.CoreErrorCode.INVALID_CONNECT_TEST_HOST_FAILED);
                        }
                        if (httpURLConnectionCreateUrlConnection == null) {
                            return;
                        }
                    } catch (Exception e) {
                        RLog.e(RCIMProxyTestHttpRequest.TAG, "testProxyHost: ", e);
                        callback.onError(IRongCoreEnum.CoreErrorCode.INVALID_CONNECT_TEST_HOST_FAILED);
                        if (0 == 0) {
                            return;
                        }
                    }
                    httpURLConnectionCreateUrlConnection.disconnect();
                } catch (Throwable th) {
                    if (0 != 0) {
                        httpURLConnectionCreateUrlConnection.disconnect();
                    }
                    throw th;
                }
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public HttpURLConnection createUrlConnection(RCIMProxy rCIMProxy, String str) throws Exception {
        HttpURLConnection httpURLConnection;
        Proxy proxy = new Proxy(Proxy.Type.SOCKS, new InetSocketAddress(rCIMProxy.getHost(), rCIMProxy.getPort()));
        if (str.toLowerCase().startsWith(b.a)) {
            HttpsURLConnection httpsURLConnection = (HttpsURLConnection) new URL(str).openConnection(proxy);
            setProxyAuth(rCIMProxy, httpsURLConnection);
            SSLContext sSLContext = SSLUtils.getSSLContext();
            if (sSLContext != null) {
                httpsURLConnection.setSSLSocketFactory(sSLContext.getSocketFactory());
            }
            HostnameVerifier hostVerifier = SSLUtils.getHostVerifier();
            httpURLConnection = httpsURLConnection;
            if (hostVerifier != null) {
                httpsURLConnection.setHostnameVerifier(hostVerifier);
                httpURLConnection = httpsURLConnection;
            }
        } else {
            HttpURLConnection httpURLConnection2 = (HttpURLConnection) new URL(str).openConnection(proxy);
            setProxyAuth(rCIMProxy, httpURLConnection2);
            httpURLConnection = httpURLConnection2;
        }
        httpURLConnection.setConnectTimeout(5000);
        httpURLConnection.setReadTimeout(5000);
        httpURLConnection.setUseCaches(false);
        httpURLConnection.setDoInput(true);
        httpURLConnection.setDoOutput(false);
        httpURLConnection.setRequestMethod(BaseRequest.METHOD_HEAD);
        return httpURLConnection;
    }

    private static void setProxyAuth(RCIMProxy proxy, HttpURLConnection httpURLConnection) {
        if (proxy == null || !proxy.isValid()) {
            return;
        }
        httpURLConnection.setRequestProperty(HttpHeaders.PROXY_AUTHORIZATION, "Basic " + Base64.encode((proxy.getUserName() + ":" + proxy.getPassword()).getBytes(StandardCharsets.UTF_8), 0).toString());
    }
}
