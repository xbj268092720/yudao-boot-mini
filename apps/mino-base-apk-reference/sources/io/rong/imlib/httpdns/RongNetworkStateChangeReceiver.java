package io.rong.imlib.httpdns;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.net.NetworkInfo;
import io.rong.common.rlog.RLog;
import io.rong.imlib.common.NetUtils;
import java.net.DatagramSocket;
import java.net.InetSocketAddress;
import java.net.SocketException;
import java.util.ArrayList;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

/* loaded from: classes.dex */
public class RongNetworkStateChangeReceiver extends BroadcastReceiver {
    private static final long ALLOW_CLEAR_CACHE_TIMEOUT = 600000;
    private static final String TAG = "RongNetworkStateChangeReceiver";
    private long clearCacheStartTime;
    private boolean isFirstNotify = false;
    private boolean clearCache = true;
    private boolean httpDnsPrefetch = true;
    private String beforeNetInfo = "";
    private boolean isIPv6Reachable = true;
    private boolean isIPv4Reachable = true;
    ExecutorService service = Executors.newFixedThreadPool(1);

    void setClearCache(boolean clearCache) {
        this.clearCache = clearCache;
    }

    void setHttpDnsPrefetch(boolean httpDnsPrefetch) {
        this.httpDnsPrefetch = httpDnsPrefetch;
    }

    private void processCacheOnNetworkChange(Context context) {
        Logger.printLog("Network change, clearCache(%b) httpDnsPrefetch(%b)", Boolean.valueOf(this.clearCache), Boolean.valueOf(this.httpDnsPrefetch));
        HttpDnsClient httpDnsClient = HttpDnsClient.getInstance();
        RongHttpDns service = RongHttpDns.getService(context);
        refreshIpReachable();
        ArrayList<String> allHosts = service.getHttpDnsCache().getAllHosts();
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (this.clearCache && allowClearCache(jCurrentTimeMillis)) {
            this.clearCacheStartTime = System.currentTimeMillis();
            service.getHttpDnsCache().clearHostCacheMemory();
        }
        if (this.httpDnsPrefetch) {
            if (isIPv6Only()) {
                Logger.printLog("Now the network is Ipv6 Only, Will not send prefetch request. ", new Object[0]);
            } else {
                if (allHosts == null || allHosts.isEmpty()) {
                    return;
                }
                httpDnsClient.splitHostsAndSendRequest(allHosts, new HttpDnsCompletion(context));
            }
        }
    }

    @Override // android.content.BroadcastReceiver
    public void onReceive(Context context, Intent intent) throws InterruptedException {
        String extraInfo;
        String str = "";
        if (!this.isFirstNotify) {
            this.isFirstNotify = true;
            return;
        }
        try {
        } catch (RuntimeException e) {
            e = e;
        }
        if (NetUtils.getConnectivityManager(context) == null) {
            processCacheOnNetworkChange(context);
            return;
        }
        NetworkInfo networkInfo = NetUtils.getNetworkInfo(context, 1);
        NetworkInfo networkInfo2 = NetUtils.getNetworkInfo(context, 0);
        if (networkInfo != null && networkInfo.getExtraInfo() != null && networkInfo.getState() == NetworkInfo.State.CONNECTED) {
            extraInfo = networkInfo.getExtraInfo();
        } else {
            extraInfo = (networkInfo2 == null || networkInfo2.getExtraInfo() == null || networkInfo2.getState() != NetworkInfo.State.CONNECTED) ? "" : networkInfo2.getExtraInfo();
        }
        try {
            if (!this.beforeNetInfo.equals(extraInfo) && !extraInfo.equals("")) {
                Logger.printLog("Current net type: %s.", extraInfo);
                processCacheOnNetworkChange(context);
            }
        } catch (RuntimeException e2) {
            String str2 = extraInfo;
            e = e2;
            str = str2;
            RLog.e(TAG, "onReceive RuntimeException", e);
            try {
                processCacheOnNetworkChange(context);
            } catch (Exception e3) {
                RLog.e(TAG, "processCacheOnNetworkChange Exception", e3);
            }
            extraInfo = str;
            this.beforeNetInfo = extraInfo;
        }
        this.beforeNetInfo = extraInfo;
    }

    public boolean isIPv6Only() {
        return !this.isIPv4Reachable && this.isIPv6Reachable;
    }

    public void refreshIpReachable() {
        this.service.submit(new RefreshIpReachableTask());
    }

    class RefreshIpReachableTask implements Callable<Object> {
        RefreshIpReachableTask() {
        }

        /* JADX WARN: Removed duplicated region for block: B:31:0x0074  */
        @Override // java.util.concurrent.Callable
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public Object call() throws Throwable {
            DatagramSocket datagramSocket;
            DatagramSocket datagramSocket2;
            InetSocketAddress inetSocketAddress = new InetSocketAddress("2001:4860:4860::8888", 443);
            InetSocketAddress inetSocketAddress2 = new InetSocketAddress("180.76.76.76", 80);
            DatagramSocket datagramSocket3 = null;
            try {
                try {
                    datagramSocket = new DatagramSocket();
                    try {
                        datagramSocket.connect(inetSocketAddress2);
                    } catch (SocketException unused) {
                        RongNetworkStateChangeReceiver.this.isIPv4Reachable = false;
                        if (datagramSocket != null) {
                            datagramSocket.close();
                        }
                        try {
                            datagramSocket2 = new DatagramSocket();
                            datagramSocket2.connect(inetSocketAddress);
                            datagramSocket2.close();
                        } catch (SocketException unused2) {
                        }
                        Logger.printLog("isIPv4Reachable(%s), isIPv6Reachable(%s)", Boolean.valueOf(RongNetworkStateChangeReceiver.this.isIPv4Reachable), Boolean.valueOf(RongNetworkStateChangeReceiver.this.isIPv6Reachable));
                        return null;
                    }
                } catch (Throwable th) {
                    th = th;
                    datagramSocket3 = datagramSocket;
                    if (datagramSocket3 != null) {
                        datagramSocket3.close();
                    }
                    throw th;
                }
            } catch (SocketException unused3) {
                datagramSocket = null;
            } catch (Throwable th2) {
                th = th2;
                if (datagramSocket3 != null) {
                }
                throw th;
            }
            datagramSocket.close();
            try {
                datagramSocket2 = new DatagramSocket();
            } catch (Throwable th3) {
                th = th3;
            }
            try {
                datagramSocket2.connect(inetSocketAddress);
                datagramSocket2.close();
            } catch (SocketException unused4) {
                datagramSocket = datagramSocket2;
                RongNetworkStateChangeReceiver.this.isIPv6Reachable = false;
                if (datagramSocket != null) {
                    datagramSocket.close();
                }
                Logger.printLog("isIPv4Reachable(%s), isIPv6Reachable(%s)", Boolean.valueOf(RongNetworkStateChangeReceiver.this.isIPv4Reachable), Boolean.valueOf(RongNetworkStateChangeReceiver.this.isIPv6Reachable));
                return null;
            } catch (Throwable th4) {
                th = th4;
                datagramSocket = datagramSocket2;
                if (datagramSocket != null) {
                    datagramSocket.close();
                }
                throw th;
            }
            Logger.printLog("isIPv4Reachable(%s), isIPv6Reachable(%s)", Boolean.valueOf(RongNetworkStateChangeReceiver.this.isIPv4Reachable), Boolean.valueOf(RongNetworkStateChangeReceiver.this.isIPv6Reachable));
            return null;
        }
    }

    private boolean allowClearCache(long curTime) {
        return curTime - this.clearCacheStartTime > ALLOW_CLEAR_CACHE_TIMEOUT;
    }
}
