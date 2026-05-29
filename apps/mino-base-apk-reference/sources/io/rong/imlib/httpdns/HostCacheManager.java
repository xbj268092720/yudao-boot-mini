package io.rong.imlib.httpdns;

import android.util.LruCache;
import java.util.ArrayList;

/* loaded from: classes.dex */
class HostCacheManager {
    private final String dnsPrefix;
    private final LruCache<String, HostEntry> hostCache = new LruCache<>(((int) Runtime.getRuntime().maxMemory()) / 16);
    private boolean strictCachePolicy;

    static class HostEntry {
        private String clientIp;
        private ArrayList<String> ipv4List;
        private ArrayList<String> ipv6List;
        private long queryTime;
        private long ttl;

        HostEntry() {
        }

        public boolean isExpired() {
            return getQueryTime() + this.ttl < System.currentTimeMillis() / 1000;
        }

        ArrayList<String> getIpv4List() {
            return this.ipv4List;
        }

        ArrayList<String> getIpv6List() {
            return this.ipv6List;
        }

        void setIpv4List(ArrayList<String> ipv4List) {
            this.ipv4List = ipv4List;
        }

        void setIpv6List(ArrayList<String> ipv6List) {
            this.ipv6List = ipv6List;
        }

        long getTtl() {
            return this.ttl;
        }

        void setTtl(long ttl) {
            this.ttl = ttl;
        }

        long getQueryTime() {
            return this.queryTime;
        }

        void setQueryTime(long queryTime) {
            this.queryTime = queryTime;
        }

        public String getClientIp() {
            return this.clientIp;
        }

        public void setClientIp(String clientIp) {
            this.clientIp = clientIp;
        }
    }

    HostCacheManager(String dnsPrefix, boolean strictCachePolicy) {
        this.dnsPrefix = dnsPrefix;
        this.strictCachePolicy = strictCachePolicy;
    }

    void clearHostCacheMemory() {
        this.hostCache.evictAll();
        Logger.printLog("Clear %s cache", this.dnsPrefix);
    }

    void setHostCacheEntry(String host, HostEntry hostEntry) {
        ArrayList<String> ipv4List = hostEntry.getIpv4List();
        ArrayList<String> ipv6List = hostEntry.getIpv6List();
        if ((ipv4List == null || ipv4List.isEmpty()) && (ipv6List == null || ipv6List.isEmpty())) {
            return;
        }
        this.hostCache.put(host, hostEntry);
        Object[] objArr = new Object[5];
        objArr[0] = this.dnsPrefix;
        objArr[1] = host;
        objArr[2] = ipv4List != null ? ipv4List.toString() : null;
        objArr[3] = ipv6List != null ? ipv6List.toString() : null;
        objArr[4] = Long.valueOf(hostEntry.getTtl());
        Logger.printLog("Set entry to %s cache, host(%s), ipv4List(%s), ipv6List(%s), ttl(%d)", objArr);
    }

    HostEntry getHostCacheEntry(String host) {
        HostEntry hostEntry = this.hostCache.get(host);
        if (hostEntry == null || !hostEntry.isExpired() || !this.strictCachePolicy) {
            return hostEntry;
        }
        this.hostCache.remove(host);
        Logger.printLog("Remove expired entry from %s cache while reading, host(%s)", this.dnsPrefix, host);
        return null;
    }

    void removeExpiredEntry(String host) {
        HostEntry hostCacheEntry = getHostCacheEntry(host);
        if (hostCacheEntry == null || !hostCacheEntry.isExpired()) {
            return;
        }
        this.hostCache.remove(host);
        Logger.printLog("Remove expired entry from %s cache, host(%s)", this.dnsPrefix, host);
    }

    ArrayList<String> getAllHosts() {
        ArrayList<String> arrayList = new ArrayList<>();
        arrayList.addAll(this.hostCache.snapshot().keySet());
        return arrayList;
    }

    void setStrictCachePolicy(boolean strictCachePolicy) {
        this.strictCachePolicy = strictCachePolicy;
    }

    boolean isStrictCachePolicy() {
        return this.strictCachePolicy;
    }
}
