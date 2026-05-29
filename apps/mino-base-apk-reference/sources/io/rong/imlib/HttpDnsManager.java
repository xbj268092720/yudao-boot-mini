package io.rong.imlib;

import android.content.Context;
import android.net.Uri;
import android.text.TextUtils;
import io.rong.common.rlog.RLog;
import io.rong.imlib.httpdns.HttpDnsCompletion;
import io.rong.imlib.httpdns.RongHttpDns;
import io.rong.imlib.httpdns.RongHttpDnsResult;
import io.rong.imlib.model.InitOption;
import io.rong.imlib.url.URLCenter;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.TimeUnit;

/* loaded from: classes2.dex */
public class HttpDnsManager {
    public static final int DNS_TYPE_BD = 1;
    public static final int DNS_TYPE_DEFAULT = -1;
    public static final int DNS_TYPE_SYSTEM = 0;
    public static final String KEY_CLIENT_IP = "clientIp";
    public static final String KEY_DNS_DELTA_TIME = "dnsDeltaTime";
    public static final String KEY_DNS_SERVER_IP = "dnsServerIp";
    public static final String KEY_DNS_TYPE = "dnsType";
    public static final String KEY_FROM_CACHE = "isFromCache";
    public static final String KEY_RESOLVE_IP = "resolveIp";
    private static final String NAVIGATION_HOST_SUFFIX = "ronghub.com";
    private static final String TAG = "HttpDnsManager";
    private static final int TIMEOUT = 3000;

    private HttpDnsManager() {
    }

    private static class HttpDnsManagerHolder {
        private static final HttpDnsManager instance = new HttpDnsManager();

        private HttpDnsManagerHolder() {
        }
    }

    public static HttpDnsManager getInstance() {
        return HttpDnsManagerHolder.instance;
    }

    public void initHttpDns(Context context, NativeObject nativeObject) {
        RongHttpDns service = RongHttpDns.getService(context);
        service.setLogEnable(true);
        try {
            service.setAccountID(nativeObject.GetHttpDnsAccountId());
            service.setSecret(nativeObject.GetHttpDnsSecret());
        } catch (IllegalArgumentException e) {
            RLog.e(TAG, "initHttpDns", e);
        }
        service.setHttpsRequestEnable(true);
        service.setNetworkSwitchPolicy(true, false);
        service.setCachePolicy(RongHttpDns.CachePolicy.POLICY_TOLERANT);
    }

    public boolean shouldEnableHttpDns(List<String> serverAddressList) {
        if (serverAddressList == null || serverAddressList.size() <= 0) {
            return false;
        }
        for (String str : serverAddressList) {
            if (!TextUtils.isEmpty(str)) {
                if (URLCenter.getDefaultNaviListFromAreaCode(InitOption.AreaCode.BJ).contains(Uri.parse(str).getHost())) {
                    return true;
                }
            }
        }
        return false;
    }

    public HttpDnsOption getHttpDnsIpsOption(Context context, final String host) {
        char c;
        HttpDnsOption httpDnsOption = new HttpDnsOption();
        boolean z = true;
        final CountDownLatch countDownLatch = new CountDownLatch(1);
        long jCurrentTimeMillis = System.currentTimeMillis();
        RongHttpDnsResult rongHttpDnsResultSyncResolve = RongHttpDns.getService(context).syncResolve(host);
        ArrayList<String> ipv4List = rongHttpDnsResultSyncResolve.getIpv4List();
        final String[] strArr = new String[1];
        String clientIp = rongHttpDnsResultSyncResolve.getClientIp();
        RLog.i(TAG, "host = " + host + ", + ipv4List = " + ipv4List + ", clientIp = " + clientIp);
        boolean z2 = rongHttpDnsResultSyncResolve.getResolveType() == RongHttpDnsResult.ResolveType.RESOLVE_NONEED;
        if (ipv4List == null || ipv4List.isEmpty()) {
            RongHttpDns.getService(context).asyncResolve(host, new RongHttpDns.CompletionHandler() { // from class: io.rong.imlib.HttpDnsManager.2
                @Override // io.rong.imlib.httpdns.RongHttpDns.CompletionHandler
                public void completionHandler(RongHttpDnsResult result) {
                }
            }, new HttpDnsCompletion(context) { // from class: io.rong.imlib.HttpDnsManager.1
                @Override // io.rong.imlib.httpdns.HttpDnsCompletion
                protected void onSuccess(ArrayList<String> hosts) {
                    strArr[0] = hosts.get(0);
                    RLog.i(HttpDnsManager.TAG, "resolveIp success = " + strArr[0]);
                    countDownLatch.countDown();
                }

                @Override // io.rong.imlib.httpdns.HttpDnsCompletion
                protected void onFailed(int code) {
                    strArr[0] = "";
                    RLog.i(HttpDnsManager.TAG, "resolveIp fail = " + strArr[0]);
                    countDownLatch.countDown();
                }
            });
            try {
                if (countDownLatch.await(3000L, TimeUnit.MILLISECONDS)) {
                    RLog.i(TAG, "request dns ip countDownLatch is success");
                    clientIp = RongHttpDns.getService(context).syncResolve(host).getClientIp();
                    RLog.i(TAG, "request clientIp = " + clientIp);
                } else {
                    RLog.i(TAG, "request dns ip countDownLatch is timeout");
                }
            } catch (InterruptedException e) {
                RLog.e(TAG, "request dns ip", e);
                Thread.currentThread().interrupt();
            }
            c = 0;
            z = false;
        } else {
            strArr[0] = ipv4List.get(0);
            c = 0;
        }
        httpDnsOption.resolveIp = strArr[c];
        httpDnsOption.clientIp = clientIp;
        if (z2) {
            httpDnsOption.dnsType = -1;
            httpDnsOption.dns_delta_time = System.currentTimeMillis() - jCurrentTimeMillis;
        } else {
            httpDnsOption.dnsType = 1;
            httpDnsOption.dnsServerIp = RongHttpDns.getService(context).getDefaultServerIp();
            httpDnsOption.fromCache = z;
            httpDnsOption.dns_delta_time = 0L;
        }
        return httpDnsOption;
    }

    void asyncSolveDnsIp(Context context, String host, RongHttpDns.CompletionHandler handler, HttpDnsCompletion completion) {
        RongHttpDns.getService(context).asyncResolve(host, handler, completion);
    }
}
