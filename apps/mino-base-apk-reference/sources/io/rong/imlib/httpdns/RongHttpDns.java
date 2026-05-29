package io.rong.imlib.httpdns;

import android.content.Context;
import android.content.IntentFilter;
import android.text.TextUtils;
import io.rong.common.SystemUtils;
import io.rong.imlib.httpdns.HostCacheManager;
import io.rong.imlib.httpdns.HttpDnsClient;
import io.rong.imlib.httpdns.RongHttpDnsResult;
import io.rong.rtslog.RtsLogConst;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashSet;
import java.util.Iterator;

/* loaded from: classes.dex */
public final class RongHttpDns {
    private static final int ACCOUNT_ID_MAX_LEN = 64;
    private static final int SECRET_MAX_LEN = 64;
    private static final int SECRET_MIN_LEN = 8;
    private static volatile RongHttpDns httpDns;
    private final Context context;
    private long lastReqTimeForExpiredHosts;
    private RongNetworkStateChangeReceiver networkStateChangeReceiver;
    private int preResolveNum;
    private long preResolveStartTime;
    private String[] hostWhiteList = {"nav.cn.ronghub.com", "rtc-info.ronghub.com"};
    private final HttpDnsClient httpDnsClient = HttpDnsClient.getInstance();
    private final HostCacheManager httpDnsCache = new HostCacheManager("HTTPDNS", false);
    private CachePolicy cachePolicy = CachePolicy.POLICY_TOLERANT;

    public enum CachePolicy {
        POLICY_AGGRESSIVE,
        POLICY_TOLERANT,
        POLICY_STRICT
    }

    public interface CompletionHandler {
        void completionHandler(RongHttpDnsResult result);
    }

    private RongHttpDns(Context context) {
        this.context = context;
        registerNetworkChangeReceiver();
        this.networkStateChangeReceiver.refreshIpReachable();
        this.lastReqTimeForExpiredHosts = System.currentTimeMillis();
    }

    private void registerNetworkChangeReceiver() {
        this.networkStateChangeReceiver = new RongNetworkStateChangeReceiver();
        IntentFilter intentFilter = new IntentFilter();
        intentFilter.addAction("android.net.conn.CONNECTIVITY_CHANGE");
        SystemUtils.registerReceiverCompat(this.context, this.networkStateChangeReceiver, intentFilter);
    }

    public static RongHttpDns getService(Context context) {
        if (httpDns == null) {
            synchronized (RongHttpDns.class) {
                if (httpDns == null) {
                    httpDns = new RongHttpDns(context);
                }
            }
        }
        return httpDns;
    }

    public void setCachePolicy(CachePolicy policy) {
        this.cachePolicy = policy;
        this.httpDnsCache.setStrictCachePolicy(policy == CachePolicy.POLICY_STRICT);
        Logger.printLog("Set cache policy to %s", policy.name());
    }

    public void setPreResolveTag(String tag) {
        if (tag == null || tag.isEmpty()) {
            Logger.printLog("Set pre resolve hosts error, get empty tag", new Object[0]);
            return;
        }
        int i = this.preResolveNum + 1;
        this.preResolveNum = i;
        if (i > 1) {
            Logger.printLog("You have already set PreResolveHosts, it is best to set it only once.", new Object[0]);
        }
        Logger.printLog(" Set preResolve tag : %s", tag);
        HttpDnsCompletion httpDnsCompletion = new HttpDnsCompletion(this.context);
        this.preResolveStartTime = System.currentTimeMillis();
        this.httpDnsClient.asyncSendRequest(tag, HttpDnsClient.RequestParamType.TAG_OF_HOSTS, httpDnsCompletion);
    }

    public void setPreResolveHosts(ArrayList<String> hosts, HttpDnsCompletion completion) {
        Iterator<String> it = hosts.iterator();
        while (it.hasNext()) {
            if (filterHostRequest(it.next())) {
                it.remove();
            }
        }
        if (hosts.isEmpty()) {
            Logger.printLog("Set pre resolve hosts error, get empty hosts", new Object[0]);
            return;
        }
        ArrayList arrayList = new ArrayList(new HashSet(hosts));
        int maxHostNum = this.httpDnsClient.getMaxHostNum();
        if (arrayList.size() > maxHostNum) {
            Logger.printLog("The current number of hosts is %d, and the max supported size is %s.Please reduce it to %s or less.", Integer.valueOf(arrayList.size()), Integer.valueOf(maxHostNum), Integer.valueOf(maxHostNum));
            return;
        }
        int i = this.preResolveNum + 1;
        this.preResolveNum = i;
        if (i > 1) {
            Logger.printLog("You have already set PreResolveHosts, it is best to set it only once.", new Object[0]);
        }
        this.preResolveStartTime = System.currentTimeMillis();
        StringBuilder sb = new StringBuilder();
        for (int i2 = 0; i2 < arrayList.size(); i2++) {
            sb.append((String) arrayList.get(i2)).append(RtsLogConst.COMMA);
        }
        if (sb.length() > 0) {
            String strSubstring = sb.substring(0, sb.length() - 1);
            Logger.printLog("Set pre resolve hosts: %s", strSubstring);
            if (completion == null) {
                completion = new HttpDnsCompletion(this.context);
            }
            this.httpDnsClient.asyncSendRequest(strSubstring, HttpDnsClient.RequestParamType.DNLIST_HOSTS, completion);
        }
    }

    public void setNetworkSwitchPolicy(boolean clearCache, boolean httpDnsPrefetch) {
        this.networkStateChangeReceiver.setClearCache(clearCache);
        this.networkStateChangeReceiver.setHttpDnsPrefetch(httpDnsPrefetch);
        Logger.printLog("Set network change policy, clearCache(%b), httpDnsPrefetch(%b)", Boolean.valueOf(clearCache), Boolean.valueOf(httpDnsPrefetch));
    }

    public void setAccountID(String accountID) {
        if (accountID.length() > 64) {
            throw new IllegalArgumentException("accountID length(" + accountID.length() + ") is bigger than 64");
        }
        this.httpDnsClient.setAccountID(accountID);
    }

    public void setSecret(String secret) {
        int length = secret.length();
        if (length > 64 || length < 8) {
            throw new IllegalArgumentException("secret length(" + secret.length() + ") check failed");
        }
        this.httpDnsClient.setSecret(secret);
    }

    public RongHttpDnsResult syncResolve(String host) {
        RongHttpDnsResult.ResolveType resolveType;
        if (RongHttpDnsUtil.validateIpv4(host)) {
            ArrayList arrayList = new ArrayList();
            arrayList.add(host);
            return new RongHttpDnsResult(RongHttpDnsResult.ResolveType.RESOLVE_NONEED, RongHttpDnsResult.ResolveStatus.BDHttpDnsResolveOK, arrayList, null);
        }
        if (RongHttpDnsUtil.validateIpv6(host)) {
            ArrayList arrayList2 = new ArrayList();
            arrayList2.add(host.replaceAll("[\\[\\]]", ""));
            return new RongHttpDnsResult(RongHttpDnsResult.ResolveType.RESOLVE_NONEED, RongHttpDnsResult.ResolveStatus.BDHttpDnsResolveOK, null, arrayList2);
        }
        RongHttpDnsResult.ResolveType resolveType2 = RongHttpDnsResult.ResolveType.RESOLVE_NONE;
        HostCacheManager.HostEntry hostCacheEntry = this.httpDnsCache.getHostCacheEntry(host);
        if (hostCacheEntry != null) {
            if (hostCacheEntry.isExpired()) {
                resolveType = RongHttpDnsResult.ResolveType.RESOLVE_FROM_HTTPDNS_EXPIRED_CACHE;
            } else {
                resolveType = RongHttpDnsResult.ResolveType.RESOLVE_FROM_HTTPDNS_CACHE;
            }
            RongHttpDnsResult.ResolveType resolveType3 = resolveType;
            Logger.printLog("Sync resolve successful, host(%s) ipv4List(%s) ipv6List(null) resolveType(%s)", host, hostCacheEntry.getIpv4List().toString(), resolveType3.toString());
            return new RongHttpDnsResult(resolveType3, RongHttpDnsResult.ResolveStatus.BDHttpDnsResolveOK, hostCacheEntry.getIpv4List(), hostCacheEntry.getIpv6List(), hostCacheEntry.getClientIp());
        }
        Logger.printLog("Sync resolve failed, host(%s), find no httpdns cache entry", host);
        return new RongHttpDnsResult(resolveType2, RongHttpDnsResult.ResolveStatus.BDHttpDnsResolveErrorCacheMiss, null, null);
    }

    public void asyncResolve(String host, final CompletionHandler callback, HttpDnsCompletion completion) {
        final RongHttpDnsResult.ResolveType resolveType;
        if (RongHttpDnsUtil.validateIpv4(host)) {
            final ArrayList arrayList = new ArrayList();
            arrayList.add(host);
            ThreadPool.getInstance().getExecutor().execute(new Runnable() { // from class: io.rong.imlib.httpdns.RongHttpDns.1
                @Override // java.lang.Runnable
                public void run() {
                    callback.completionHandler(new RongHttpDnsResult(RongHttpDnsResult.ResolveType.RESOLVE_NONEED, RongHttpDnsResult.ResolveStatus.BDHttpDnsResolveOK, arrayList, null));
                }
            });
            return;
        }
        if (RongHttpDnsUtil.validateIpv6(host)) {
            final ArrayList arrayList2 = new ArrayList();
            arrayList2.add(host.replaceAll("[\\[\\]]", ""));
            ThreadPool.getInstance().getExecutor().execute(new Runnable() { // from class: io.rong.imlib.httpdns.RongHttpDns.2
                @Override // java.lang.Runnable
                public void run() {
                    callback.completionHandler(new RongHttpDnsResult(RongHttpDnsResult.ResolveType.RESOLVE_NONEED, RongHttpDnsResult.ResolveStatus.BDHttpDnsResolveOK, null, arrayList2));
                }
            });
            return;
        }
        final HostCacheManager.HostEntry hostCacheEntry = this.httpDnsCache.getHostCacheEntry(host);
        long jCurrentTimeMillis = System.currentTimeMillis();
        ArrayList<String> arrayList3 = new ArrayList<>();
        if (allowSendRequest(jCurrentTimeMillis)) {
            if (hostCacheEntry == null || hostCacheEntry.isExpired()) {
                arrayList3.add(host);
            }
            if (completion == null) {
                completion = new HttpDnsCompletion(this.context);
            }
            this.httpDnsClient.splitHostsAndSendRequest(arrayList3, completion);
        } else {
            Logger.printLog("please wait a moment to send request for %s, until preResolve finished or has passed 1000ms ", host);
        }
        if (hostCacheEntry != null) {
            if (hostCacheEntry.isExpired()) {
                resolveType = RongHttpDnsResult.ResolveType.RESOLVE_FROM_HTTPDNS_EXPIRED_CACHE;
            } else {
                resolveType = RongHttpDnsResult.ResolveType.RESOLVE_FROM_HTTPDNS_CACHE;
            }
            Logger.printLog("Async resolve successful, host(%s) ipv4List(%s) resolveType(%s)", host, hostCacheEntry.getIpv4List().toString(), resolveType.toString());
            ThreadPool.getInstance().getExecutor().execute(new Runnable() { // from class: io.rong.imlib.httpdns.RongHttpDns.3
                @Override // java.lang.Runnable
                public void run() {
                    callback.completionHandler(new RongHttpDnsResult(resolveType, RongHttpDnsResult.ResolveStatus.BDHttpDnsResolveOK, hostCacheEntry.getIpv4List(), null));
                }
            });
            return;
        }
        Logger.printLog("Async resolve failed, host(%s), find no httpdns cache entry ", host);
        ThreadPool.getInstance().getExecutor().execute(new Runnable() { // from class: io.rong.imlib.httpdns.RongHttpDns.4
            @Override // java.lang.Runnable
            public void run() {
                callback.completionHandler(new RongHttpDnsResult(RongHttpDnsResult.ResolveType.RESOLVE_NONE, RongHttpDnsResult.ResolveStatus.BDHttpDnsResolveErrorCacheMiss, null, null));
            }
        });
    }

    private boolean filterHostRequest(String host) {
        return (TextUtils.isEmpty(host) || Arrays.asList(this.hostWhiteList).contains(host)) ? false : true;
    }

    private boolean allowSendRequest(long curTime) {
        return this.httpDnsClient.getPreResolveFinish() || (curTime - this.preResolveStartTime > 1000 && !this.networkStateChangeReceiver.isIPv6Only());
    }

    public void setHttpsRequestEnable(boolean httpsEnabled) {
        this.httpDnsClient.setHttps(httpsEnabled);
        Logger.printLog("Set https enabled to %b", Boolean.valueOf(httpsEnabled));
    }

    public void setLogEnable(boolean debugEnabled) {
        Logger.setLogEnable(debugEnabled);
        Logger.printLog("Set debug log enabled to %b", Boolean.valueOf(debugEnabled));
    }

    public void setServerIp(String defaultServerIp) {
        this.httpDnsClient.setDefaultServerIp(defaultServerIp);
    }

    public String getDefaultServerIp() {
        return this.httpDnsClient.getDefaultServerIp();
    }

    RongNetworkStateChangeReceiver getNetworkStateChangeReceiver() {
        return this.networkStateChangeReceiver;
    }

    HostCacheManager getHttpDnsCache() {
        return this.httpDnsCache;
    }

    CachePolicy getCachePolicy() {
        return this.cachePolicy;
    }

    HttpDnsClient getHttpDnsClient() {
        return this.httpDnsClient;
    }

    int getPreResolveNum() {
        return this.preResolveNum;
    }
}
