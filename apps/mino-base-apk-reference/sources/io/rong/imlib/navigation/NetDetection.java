package io.rong.imlib.navigation;

import android.content.Context;
import android.text.TextUtils;
import androidx.vectordrawable.graphics.drawable.PathInterpolatorCompat;
import io.rong.imlib.ConnectionService;
import io.rong.imlib.HttpDnsManager;
import io.rong.imlib.IRongCoreListener;
import io.rong.imlib.RongCoreClientImpl;
import io.rong.imlib.common.DeviceUtils;
import io.rong.imlib.common.ExecutorFactory;
import io.rong.imlib.common.NetUtils;
import java.io.IOException;
import java.net.InetSocketAddress;
import java.net.MalformedURLException;
import java.net.Socket;
import java.net.URL;
import java.util.List;

/* loaded from: classes3.dex */
public class NetDetection {

    public static abstract class DetectionCallback {
        public abstract void onError();

        public abstract void onSuccess(String navi, String ip, String net2);
    }

    public static void detectNavi(final Context context, final boolean checkConnStatus, final DetectionCallback callback) {
        if (!needDetect(context, checkConnStatus)) {
            if (callback != null) {
                callback.onError();
                return;
            }
            return;
        }
        List<String> naviUrlList = NavigationClient.getInstance().getNaviUrlList();
        String str = !naviUrlList.isEmpty() ? naviUrlList.get(0) : null;
        if (TextUtils.isEmpty(str)) {
            if (callback != null) {
                callback.onError();
            }
        } else {
            try {
                detectWithUrl(context, new URL(str), callback);
            } catch (MalformedURLException unused) {
                if (callback != null) {
                    callback.onError();
                }
            }
        }
    }

    private static void detectWithUrl(final Context context, final URL url, final DetectionCallback callback) {
        if (url != null && !TextUtils.isEmpty(url.getHost())) {
            final int port = url.getPort() > 0 ? url.getPort() : 80;
            ExecutorFactory.getInstance().PriorityExecutor().execute(new Runnable() { // from class: io.rong.imlib.navigation.NetDetection.1
                @Override // java.lang.Runnable
                public void run() {
                    boolean zIsConnected;
                    String ip = NetDetection.getIp(context, url);
                    if (TextUtils.isEmpty(ip)) {
                        DetectionCallback detectionCallback = callback;
                        if (detectionCallback != null) {
                            detectionCallback.onError();
                            return;
                        }
                        return;
                    }
                    InetSocketAddress inetSocketAddress = new InetSocketAddress(ip, port);
                    Socket socket = new Socket();
                    try {
                        try {
                            socket.connect(inetSocketAddress, PathInterpolatorCompat.MAX_NUM_POINTS);
                            zIsConnected = socket.isConnected();
                            try {
                                socket.close();
                            } catch (IOException e) {
                                e.printStackTrace();
                            }
                        } catch (IOException e2) {
                            e2.printStackTrace();
                            try {
                                socket.close();
                            } catch (IOException e3) {
                                e3.printStackTrace();
                            }
                            zIsConnected = false;
                        }
                        if (zIsConnected) {
                            String networkType = DeviceUtils.getNetworkType(context);
                            DetectionCallback detectionCallback2 = callback;
                            if (detectionCallback2 != null) {
                                detectionCallback2.onSuccess(url.getHost(), ip, networkType);
                                return;
                            }
                            return;
                        }
                        DetectionCallback detectionCallback3 = callback;
                        if (detectionCallback3 != null) {
                            detectionCallback3.onError();
                        }
                    } catch (Throwable th) {
                        try {
                            socket.close();
                        } catch (IOException e4) {
                            e4.printStackTrace();
                        }
                        throw th;
                    }
                }
            });
        } else if (callback != null) {
            callback.onError();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static String getIp(Context context, URL url) {
        String str = HttpDnsManager.getInstance().getHttpDnsIpsOption(context, url.getHost()).resolveIp;
        return TextUtils.isEmpty(str) ? NavigationCacheHelper.queryRequestIP(url.getHost()) : str;
    }

    private static boolean needDetect(Context context, boolean checkConnStatus) {
        if (!RongCoreClientImpl.isPrivateSDK() && NetUtils.getCacheNetworkAvailable(context)) {
            return !checkConnStatus || IRongCoreListener.ConnectionStatusListener.ConnectionStatus.CONNECTED.getValue() == ConnectionService.getInstance().getCurrentConnectStatus().getValue();
        }
        return false;
    }
}
