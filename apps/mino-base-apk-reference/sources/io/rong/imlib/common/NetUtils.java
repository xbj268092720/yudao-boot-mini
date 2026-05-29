package io.rong.imlib.common;

import android.content.Context;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.security.NetworkSecurityPolicy;
import android.text.TextUtils;
import android.util.Base64;
import com.alipay.alipaysecuritysdk.common.model.DynamicModel;
import com.alipay.sdk.m.n.a;
import com.alipay.sdk.m.n.b;
import com.google.common.net.HttpHeaders;
import com.ypx.imagepicker.bean.ImageSet;
import io.rong.common.rlog.RLog;
import io.rong.common.utils.SSLUtils;
import io.rong.imlib.IRongCoreCallback;
import io.rong.imlib.IRongCoreEnum;
import io.rong.imlib.model.RCIMProxy;
import io.rong.imlib.proxy.IMProxyManager;
import io.rong.imlib.thread.GetNetworkInfoThreadPool;
import io.rong.imlib.thread.IAction;
import java.io.IOException;
import java.net.HttpURLConnection;
import java.net.InetSocketAddress;
import java.net.MalformedURLException;
import java.net.Proxy;
import java.net.URL;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.TimeUnit;
import javax.net.ssl.HostnameVerifier;
import javax.net.ssl.HttpsURLConnection;

/* loaded from: classes2.dex */
public class NetUtils {
    private static long ASYNC_GET_ACTIVE_NETWORK_INFO_TIME_OUT = 100;
    private static final String TAG = "NetUtils";
    private static Boolean isLatestNetWorkAvailable = null;
    private static int rongNetworkType = 2;

    public static HttpURLConnection createURLConnection(String urlStr) throws IOException {
        HttpsURLConnection httpsURLConnection;
        RCIMProxy proxy = getProxy();
        Proxy proxy2 = (proxy == null || !proxy.isValid()) ? null : new Proxy(Proxy.Type.SOCKS, new InetSocketAddress(proxy.getHost(), proxy.getPort()));
        if (TextUtils.isEmpty(urlStr)) {
            if (proxy2 == null) {
                return (HttpsURLConnection) new URL("").openConnection();
            }
            HttpsURLConnection httpsURLConnection2 = (HttpsURLConnection) new URL("").openConnection(proxy2);
            setProxyAuth(proxy, httpsURLConnection2);
            return httpsURLConnection2;
        }
        if (urlStr.toLowerCase().startsWith(b.a)) {
            URL url = new URL(urlStr);
            if (proxy2 == null) {
                httpsURLConnection = (HttpsURLConnection) url.openConnection();
            } else {
                httpsURLConnection = (HttpsURLConnection) url.openConnection(proxy2);
                setProxyAuth(proxy, httpsURLConnection);
            }
            if (SSLUtils.getSslSocketFactory() != null) {
                httpsURLConnection.setSSLSocketFactory(SSLUtils.getSslSocketFactory());
            } else if (SSLUtils.getSSLContext() != null) {
                httpsURLConnection.setSSLSocketFactory(SSLUtils.getSSLContext().getSocketFactory());
            }
            HostnameVerifier hostVerifier = SSLUtils.getHostVerifier();
            if (hostVerifier == null) {
                return httpsURLConnection;
            }
            httpsURLConnection.setHostnameVerifier(hostVerifier);
            return httpsURLConnection;
        }
        URL url2 = new URL(urlStr);
        if (proxy2 == null) {
            return (HttpURLConnection) url2.openConnection();
        }
        HttpURLConnection httpURLConnection = (HttpURLConnection) url2.openConnection(proxy2);
        setProxyAuth(proxy, httpURLConnection);
        return httpURLConnection;
    }

    private static void setProxyAuth(RCIMProxy proxy, HttpURLConnection httpURLConnection) {
        if (proxy == null || !proxy.isValid() || TextUtils.isEmpty(proxy.getUserName()) || TextUtils.isEmpty(proxy.getPassword())) {
            return;
        }
        httpURLConnection.setRequestProperty(HttpHeaders.PROXY_AUTHORIZATION, "Basic " + Base64.encode((proxy.getUserName() + ":" + proxy.getPassword()).getBytes(StandardCharsets.UTF_8), 0).toString());
    }

    private static RCIMProxy getProxy() {
        RCIMProxy rCIMProxy = IMProxyManager.getInstance().getRCIMProxy();
        if (rCIMProxy == null || !rCIMProxy.isValid()) {
            return null;
        }
        return rCIMProxy;
    }

    public static String getNetWorkInfoString(NetworkInfo networkInfo) {
        if (networkInfo != null) {
            return "-" + (networkInfo.isAvailable() ? "0" : "1") + "-" + (networkInfo.isConnected() ? "0" : "1");
        }
        return "";
    }

    public static boolean isNetWorkAvailable(Context context) {
        return isNetWorkAvailable(getActiveNetworkInfo(context));
    }

    public static boolean isNetWorkAvailable(NetworkInfo activeNetworkInfo) {
        return activeNetworkInfo != null && activeNetworkInfo.isConnected() && activeNetworkInfo.isAvailable() && activeNetworkInfo.getState() == NetworkInfo.State.CONNECTED;
    }

    public static boolean isNetWorkConnectedOrConnecting(Context context) throws InterruptedException {
        boolean zAwait;
        ConnectivityManager connectivityManager = getConnectivityManager(context);
        if (connectivityManager == null) {
            return true;
        }
        final CountDownLatch countDownLatch = new CountDownLatch(1);
        final IRongCoreCallback.ResultCallback.Result result = new IRongCoreCallback.ResultCallback.Result();
        asyncGetActiveNetworkInfo(connectivityManager, new IRongCoreCallback.SyncCallback<NetworkInfo>() { // from class: io.rong.imlib.common.NetUtils.1
            /* JADX WARN: Multi-variable type inference failed */
            @Override // io.rong.imlib.IRongCoreCallback.ResultCallback
            public void onSuccess(NetworkInfo networkInfo) {
                result.t = networkInfo;
                countDownLatch.countDown();
            }

            @Override // io.rong.imlib.IRongCoreCallback.ResultCallback
            public void onError(IRongCoreEnum.CoreErrorCode e) {
                result.t = null;
                countDownLatch.countDown();
            }
        });
        try {
            zAwait = countDownLatch.await(ASYNC_GET_ACTIVE_NETWORK_INFO_TIME_OUT, TimeUnit.MILLISECONDS);
        } catch (InterruptedException e) {
            RLog.e(TAG, "getNetwork InterruptedException, e : ", e);
            Thread.currentThread().interrupt();
        }
        if (zAwait) {
            return result.t != 0;
        }
        RLog.i(TAG, "getNetwork r=" + (result.t != 0 ? DynamicModel.KEY_ABBR_DYNAMIC_TRACE : "f") + ",await=" + zAwait);
        return true;
    }

    public static int checkVPN(Context context) {
        ConnectivityManager connectivityManager = getConnectivityManager(context);
        if (connectivityManager == null) {
            return -1;
        }
        final Integer[] numArr = new Integer[1];
        final CountDownLatch countDownLatch = new CountDownLatch(1);
        asyncUseVPN(context, connectivityManager, new IRongCoreCallback.SyncCallback<Integer>() { // from class: io.rong.imlib.common.NetUtils.2
            @Override // io.rong.imlib.IRongCoreCallback.ResultCallback
            public void onSuccess(Integer vpn) {
                numArr[0] = vpn;
                countDownLatch.countDown();
            }

            @Override // io.rong.imlib.IRongCoreCallback.ResultCallback
            public void onError(IRongCoreEnum.CoreErrorCode e) {
                numArr[0] = -1;
                countDownLatch.countDown();
            }
        });
        try {
            if (countDownLatch.await(ASYNC_GET_ACTIVE_NETWORK_INFO_TIME_OUT, TimeUnit.MILLISECONDS)) {
                return numArr[0].intValue();
            }
            return -2;
        } catch (InterruptedException unused) {
            Thread.currentThread().interrupt();
            return -1;
        }
    }

    private static void asyncUseVPN(final Context context, final ConnectivityManager connectivityManager, final IRongCoreCallback.SyncCallback<Integer> callback) {
        GetNetworkInfoThreadPool.getInstance().execute(new IAction() { // from class: io.rong.imlib.common.NetUtils.3
            @Override // io.rong.imlib.thread.IAction
            public void action() {
                IRongCoreCallback.SyncCallback syncCallback = callback;
                if (syncCallback == null) {
                    return;
                }
                ConnectivityManager connectivityManager2 = connectivityManager;
                if (connectivityManager2 != null) {
                    try {
                        callback.onSuccess(Integer.valueOf(NetUtils.checkVPN(connectivityManager2) | NetUtils.isWifiProxy(context) ? 1 : 0));
                        return;
                    } catch (Exception e) {
                        RLog.e(NetUtils.TAG, "getActiveNetworkInfo Exception, e : ", e);
                        callback.onSuccess(-1);
                        return;
                    }
                }
                syncCallback.onSuccess(-1);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static boolean checkVPN(ConnectivityManager connMgr) {
        NetworkInfo networkInfo = connMgr.getNetworkInfo(17);
        return networkInfo != null && networkInfo.isConnected();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static boolean isWifiProxy(Context context) {
        String property = System.getProperty("http.proxyHost");
        String property2 = System.getProperty("http.proxyPort");
        if (property2 == null) {
            property2 = ImageSet.ID_ALL_MEDIA;
        }
        return (TextUtils.isEmpty(property) || Integer.parseInt(property2) == -1) ? false : true;
    }

    public static boolean getCacheNetworkAvailable(Context context) {
        if (isLatestNetWorkAvailable == null) {
            isLatestNetWorkAvailable = Boolean.valueOf(isNetWorkAvailable(context));
        }
        return isLatestNetWorkAvailable.booleanValue();
    }

    public static void updateCacheNetworkAvailable(boolean isAvailable) {
        isLatestNetWorkAvailable = Boolean.valueOf(isAvailable);
    }

    public static boolean isHttpsEnable() {
        int i = rongNetworkType;
        if (i == 2 || i == 0) {
            return true;
        }
        if (DeviceUtils.isBuildVersionFromAndroidM()) {
            return !NetworkSecurityPolicy.getInstance().isCleartextTrafficPermitted();
        }
        return false;
    }

    public static void setRongNetworkType(int rongNetworkType2) {
        rongNetworkType = rongNetworkType2;
    }

    public static int getRongNetworkType() {
        return rongNetworkType;
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x0072  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static URL getLegalServer(String server, boolean containPort) {
        String strReplace;
        if (TextUtils.isEmpty(server)) {
            return null;
        }
        if (server.startsWith(a.s)) {
            strReplace = server.replace("http://", "").replace("https://", "");
        } else {
            strReplace = server;
            server = "http://" + server;
        }
        try {
            URL url = new URL(server);
            boolean z = true;
            if (containPort) {
                if (url.getHost() == null || url.getPort() < 0 || !(url.getHost() + ":" + url.getPort() + url.getPath()).equals(strReplace)) {
                    z = false;
                }
            } else if (url.getHost() == null || !(url.getHost() + url.getPath()).equals(strReplace)) {
            }
            if (z) {
                return url;
            }
            return null;
        } catch (MalformedURLException e) {
            RLog.e(TAG, e.toString());
            return null;
        }
    }

    public static boolean isLegalServer(String server) {
        return (getLegalServer(server, true) == null && getLegalServer(server, false) == null) ? false : true;
    }

    public static String formatServerAddress(String domain, String path) {
        if (TextUtils.isEmpty(domain)) {
            return "";
        }
        if (domain.endsWith("/")) {
            domain = domain.substring(0, domain.length() - 1);
        }
        String strConcat = "%s/%s";
        if (!domain.toLowerCase().startsWith(a.s)) {
            strConcat = (isHttpsEnable() ? "https://" : "http://").concat("%s/%s");
        }
        return String.format(strConcat, domain, path);
    }

    public static String serverListToString(List<String> list, String splitStr) {
        StringBuilder sb = new StringBuilder();
        if (list != null && !list.isEmpty()) {
            for (int i = 0; i < list.size(); i++) {
                if (!TextUtils.isEmpty(list.get(i))) {
                    sb.append(list.get(i));
                    sb.append(splitStr);
                }
            }
        }
        return sb.toString();
    }

    public static List<String> serverStringToFormatList(String urlStr, String splitStr, String path) {
        ArrayList arrayList = new ArrayList();
        if (TextUtils.isEmpty(urlStr)) {
            return arrayList;
        }
        for (String str : urlStr.split(splitStr)) {
            if (!TextUtils.isEmpty(str)) {
                String serverAddress = formatServerAddress(str.trim(), path);
                if (!arrayList.contains(serverAddress)) {
                    arrayList.add(serverAddress);
                }
            }
        }
        return arrayList;
    }

    public static String getHost(String urlStr) {
        try {
            URL url = new URL(urlStr);
            String host = url.getHost();
            int port = url.getPort();
            return (port == -1 || url.getDefaultPort() == url.getPort()) ? host : host + ":" + port;
        } catch (MalformedURLException e) {
            RLog.e(TAG, "MalformedURLException ", e);
            return null;
        }
    }

    public static ConnectivityManager getConnectivityManager(Context context) {
        if (context == null) {
            return null;
        }
        return (ConnectivityManager) context.getSystemService("connectivity");
    }

    public static String getActiveNetworkInfoTypeName(Context context) {
        NetworkInfo activeNetworkInfo = getActiveNetworkInfo(context);
        return activeNetworkInfo != null ? activeNetworkInfo.getTypeName() : "";
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static NetworkInfo getActiveNetworkInfo(Context context) throws InterruptedException {
        ConnectivityManager connectivityManager = getConnectivityManager(context);
        if (connectivityManager == null) {
            return null;
        }
        final CountDownLatch countDownLatch = new CountDownLatch(1);
        final IRongCoreCallback.ResultCallback.Result result = new IRongCoreCallback.ResultCallback.Result();
        asyncGetActiveNetworkInfo(connectivityManager, new IRongCoreCallback.SyncCallback<NetworkInfo>() { // from class: io.rong.imlib.common.NetUtils.4
            /* JADX WARN: Multi-variable type inference failed */
            @Override // io.rong.imlib.IRongCoreCallback.ResultCallback
            public void onSuccess(NetworkInfo networkInfo) {
                result.t = networkInfo;
                countDownLatch.countDown();
            }

            @Override // io.rong.imlib.IRongCoreCallback.ResultCallback
            public void onError(IRongCoreEnum.CoreErrorCode e) {
                result.t = null;
                countDownLatch.countDown();
            }
        });
        try {
            RLog.i(TAG, "getNetwork r=" + (result.t != 0 ? DynamicModel.KEY_ABBR_DYNAMIC_TRACE : "f") + ",await=" + countDownLatch.await(ASYNC_GET_ACTIVE_NETWORK_INFO_TIME_OUT, TimeUnit.MILLISECONDS));
        } catch (InterruptedException e) {
            RLog.e(TAG, "getNetwork InterruptedException, e : ", e);
            Thread.currentThread().interrupt();
        }
        return (NetworkInfo) result.t;
    }

    private static void asyncGetActiveNetworkInfo(final ConnectivityManager connectivityManager, final IRongCoreCallback.SyncCallback<NetworkInfo> callback) {
        GetNetworkInfoThreadPool.getInstance().execute(new IAction() { // from class: io.rong.imlib.common.NetUtils.5
            @Override // io.rong.imlib.thread.IAction
            public void action() {
                IRongCoreCallback.SyncCallback syncCallback = callback;
                if (syncCallback == null) {
                    return;
                }
                ConnectivityManager connectivityManager2 = connectivityManager;
                if (connectivityManager2 == null) {
                    syncCallback.onSuccess(null);
                    return;
                }
                try {
                    try {
                        callback.onSuccess(connectivityManager2.getActiveNetworkInfo());
                    } catch (Exception e) {
                        RLog.e(NetUtils.TAG, "getActiveNetworkInfo Exception, e : ", e);
                        callback.onSuccess(null);
                    }
                } catch (Throwable th) {
                    callback.onSuccess(null);
                    throw th;
                }
            }
        });
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static NetworkInfo getNetworkInfo(Context context, int networkType) throws InterruptedException {
        ConnectivityManager connectivityManager = getConnectivityManager(context);
        if (connectivityManager == null) {
            return null;
        }
        final CountDownLatch countDownLatch = new CountDownLatch(1);
        final IRongCoreCallback.ResultCallback.Result result = new IRongCoreCallback.ResultCallback.Result();
        asyncGetNetworkInfo(connectivityManager, networkType, new IRongCoreCallback.SyncCallback<NetworkInfo>() { // from class: io.rong.imlib.common.NetUtils.6
            /* JADX WARN: Multi-variable type inference failed */
            @Override // io.rong.imlib.IRongCoreCallback.ResultCallback
            public void onSuccess(NetworkInfo networkInfo) {
                result.t = networkInfo;
                countDownLatch.countDown();
            }

            @Override // io.rong.imlib.IRongCoreCallback.ResultCallback
            public void onError(IRongCoreEnum.CoreErrorCode e) {
                result.t = null;
                countDownLatch.countDown();
            }
        });
        try {
            RLog.i(TAG, "getNetwork r=" + (result.t != 0 ? DynamicModel.KEY_ABBR_DYNAMIC_TRACE : "f") + ",await=" + countDownLatch.await(ASYNC_GET_ACTIVE_NETWORK_INFO_TIME_OUT, TimeUnit.MILLISECONDS));
        } catch (InterruptedException e) {
            RLog.e(TAG, "getNetwork InterruptedException, e : ", e);
            Thread.currentThread().interrupt();
        }
        return (NetworkInfo) result.t;
    }

    private static void asyncGetNetworkInfo(final ConnectivityManager connectivityManager, final int networkType, final IRongCoreCallback.SyncCallback<NetworkInfo> callback) {
        GetNetworkInfoThreadPool.getInstance().execute(new IAction() { // from class: io.rong.imlib.common.NetUtils.7
            @Override // io.rong.imlib.thread.IAction
            public void action() {
                IRongCoreCallback.SyncCallback syncCallback = callback;
                if (syncCallback == null) {
                    return;
                }
                ConnectivityManager connectivityManager2 = connectivityManager;
                if (connectivityManager2 == null) {
                    syncCallback.onSuccess(null);
                    return;
                }
                try {
                    try {
                        callback.onSuccess(connectivityManager2.getNetworkInfo(networkType));
                    } catch (Exception e) {
                        RLog.e(NetUtils.TAG, "getActiveNetworkInfo Exception, e : ", e);
                        callback.onSuccess(null);
                    }
                } catch (Throwable th) {
                    callback.onSuccess(null);
                    throw th;
                }
            }
        });
    }
}
