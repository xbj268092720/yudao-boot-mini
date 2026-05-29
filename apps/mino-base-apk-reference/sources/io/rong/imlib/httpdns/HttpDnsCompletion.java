package io.rong.imlib.httpdns;

import android.content.Context;
import io.rong.common.rlog.RLog;
import io.rong.imlib.httpdns.HostCacheManager;
import io.rong.imlib.httpdns.HttpDnsClient;
import io.rong.imlib.httpdns.RongHttpDns;
import io.rong.rtslog.RtsLogConst;
import java.util.ArrayList;
import java.util.Map;

/* loaded from: classes.dex */
public class HttpDnsCompletion implements HttpDnsClient.AsyncHttpDnsCompletion {
    private static final String TAG = "HttpDnsCompletion";
    private final RongHttpDns.CachePolicy cachePolicy;
    private final RongHttpDns httpDns;
    private final HostCacheManager httpDnsCache;
    private final HttpDnsClient httpDnsClient;

    public HttpDnsCompletion(Context context) {
        RongHttpDns service = RongHttpDns.getService(context);
        this.httpDns = service;
        this.httpDnsCache = service.getHttpDnsCache();
        this.cachePolicy = service.getCachePolicy();
        this.httpDnsClient = service.getHttpDnsClient();
    }

    @Override // io.rong.imlib.httpdns.HttpDnsClient.AsyncHttpDnsCompletion
    public void callback(int ret, HttpDnsClient.RequestParamType requestParamType, Map<String, HttpDnsClient.Result> resultsMap, String hostsOrTag) {
        if (ret == -1) {
            if (requestParamType.equals(HttpDnsClient.RequestParamType.DNLIST_HOSTS) && this.cachePolicy == RongHttpDns.CachePolicy.POLICY_TOLERANT) {
                for (String str : hostsOrTag.split(RtsLogConst.COMMA)) {
                    this.httpDnsCache.removeExpiredEntry(str);
                }
            }
            onFailed(-1);
        } else if (ret == 0) {
            for (Map.Entry<String, HttpDnsClient.Result> entry : resultsMap.entrySet()) {
                String key = entry.getKey();
                HttpDnsClient.Result value = entry.getValue();
                if (value != null) {
                    HostCacheManager.HostEntry hostEntry = new HostCacheManager.HostEntry();
                    hostEntry.setTtl(value.getTtl());
                    hostEntry.setQueryTime(System.currentTimeMillis() / 1000);
                    hostEntry.setIpv4List(value.getIpv4List());
                    hostEntry.setClientIp(value.getClientIp());
                    this.httpDnsCache.setHostCacheEntry(key, hostEntry);
                    onSuccess(value.getIpv4List());
                } else {
                    if (this.cachePolicy == RongHttpDns.CachePolicy.POLICY_TOLERANT) {
                        this.httpDnsCache.removeExpiredEntry(key);
                    }
                    onFailed(-1);
                }
            }
        } else {
            onFailed(-1);
            Logger.printLog("Internal error: async httpdns resolve completion get error ret(%d)", Integer.valueOf(ret));
        }
        if (this.httpDns.getPreResolveNum() <= 0 || this.httpDnsClient.getPreResolveFinish()) {
            return;
        }
        this.httpDnsClient.setPreResolveFinish(true);
        Logger.printLog("preResolve has finished", new Object[0]);
    }

    protected void onSuccess(ArrayList<String> hosts) {
        RLog.i(TAG, "onSuccess()");
    }

    protected void onFailed(int code) {
        RLog.i(TAG, "onFailed()");
    }
}
