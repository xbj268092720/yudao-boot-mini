package io.rong.imlib.stats;

import android.content.Context;
import android.util.Pair;
import io.rong.common.fwlog.FwLog;
import io.rong.common.rlog.RLog;
import io.rong.imlib.ConnectionService;
import io.rong.imlib.HttpDnsOption;
import io.rong.imlib.IRongCoreEnum;
import io.rong.imlib.IRongCoreListener;
import io.rong.imlib.NativeObject;
import io.rong.imlib.RongCoreClientImpl;
import io.rong.imlib.common.DeviceUtils;
import io.rong.imlib.navigation.NavigationCacheHelper;
import io.rong.imlib.stats.model.BaseConnectStatsModel;
import io.rong.imlib.stats.model.CmpDurationStatsModel;
import io.rong.imlib.stats.model.CmpRtmpStatsModel;
import io.rong.imlib.stats.model.CmpStatsModel;
import io.rong.imlib.stats.model.ConnectFailedStats;
import io.rong.imlib.stats.model.ConnectStartStatsModel;
import io.rong.imlib.stats.model.ConnectStatsOption;
import io.rong.imlib.stats.model.NaviStatsModel;
import io.rong.imlib.stats.model.NetworkChangeStatsModel;
import io.rong.imlib.stats.model.RmtpDisconnectStatsModel;
import io.rong.imlib.stats.model.StageChangeStatsModel;
import java.net.URL;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.regex.Pattern;
import org.json.JSONObject;

/* loaded from: classes3.dex */
public enum QAStatisticsHelper {
    INSTANCE;

    private static final int DNS_TYPE_DEFAULT = -1;
    private static final int DNS_TYPE_SYSTEM = 0;
    public static final String TAG = "QAStatisticsHelper";
    private Context context;
    private boolean isReconnect;
    private static final String IPV4_PATTERN = "^((0|1\\d?\\d?|2[0-4]?\\d?|25[0-5]?|[3-9]\\d?)\\.){3}(0|1\\d?\\d?|2[0-4]?\\d?|25[0-5]?|[3-9]\\d?)$";
    private static final Pattern ipv4Pattern = Pattern.compile(IPV4_PATTERN);
    private boolean inForeground = true;
    private String lastNetworkStatus = "none";
    private long imConnectedTime = -1;
    private String cachedToken = "";
    private String cachedUserId = "";
    private volatile boolean resetCid = false;
    private ConnectStatsOption option = new ConnectStatsOption();
    private Map<String, Pair<NativeObject.ConnectionEntry, Integer>> cmpIndexMap = new ConcurrentHashMap();

    @Deprecated
    public void startRetry(final int rsn) {
    }

    QAStatisticsHelper() {
    }

    public void init(Context context) {
        this.context = context;
    }

    private void notifyConnectTcpCompleteAfterProtocol(NativeObject.ConnectionEntry connectionEntry, String str) {
        if (connectionEntry == null) {
            RLog.e(TAG, "notifyConnectTcpCompleteAfterProtocol Failed: entry is null");
            return;
        }
        ConnectStatsOption connectStatsOption = new ConnectStatsOption();
        connectStatsOption.updateByStatsContextString(str);
        CmpStatsModel cmpStatsModel = new CmpStatsModel(connectStatsOption, connectStatsOption.getRetryCount());
        long duration = connectionEntry.getDuration();
        int error = connectionEntry.getError();
        String str2 = connectionEntry.getHost() + ":" + connectionEntry.getPort();
        CmpStatsModel cmpStatsModel2 = (CmpStatsModel) updateConnectStatsModel(cmpStatsModel, error, duration, str2);
        cmpStatsModel2.dip = connectionEntry.getConnectIP();
        if (!validateIpv4(connectionEntry.getHost()) && !validateIpv6(connectionEntry.getHost())) {
            cmpStatsModel2.dt = 0;
        } else {
            cmpStatsModel2.dt = -1;
        }
        cmpStatsModel2.ddu = connectionEntry.getDnsDuration();
        cmpStatsModel2.dh = "";
        cmpStatsModel2.idx = Integer.valueOf(getOrderedCMPEntryIndex(str2));
        cmpStatsModel2.weight = getOrderedCMPEntryWeight(str2);
        cmpStatsModel2.rct = Integer.valueOf(this.isReconnect ? 1 : 0);
        cmpStatsModel2.rsn = this.option.getRsn();
        cmpStatsModel2.ptc = connectionEntry.getMode();
        reportData(FwLog.LogTag.IM_STATS_CMP_S, cmpStatsModel2.toJson());
    }

    public void notifyTcpCompleteAfterProtocol(final NativeObject.ConnectionEntry entry, final String statsContext) {
        notifyConnectTcpCompleteAfterProtocol(entry, statsContext);
    }

    public void notifyConnectStart(final int rsn, final int timeLimit) {
        resetOption(rsn);
        reportData(FwLog.LogTag.IM_STATS_CS_S, new ConnectStartStatsModel(this.option, getSpr(), DeviceUtils.getNetworkType(this.context), getForeground(), timeLimit).toJson());
    }

    public void updateConnectReason(final int rsn) {
        this.option.update(rsn);
    }

    public void notifyConnectCmpStart(final NativeObject.ConnectionEntry[] connectionEntries, final boolean isReconnect) {
        orderCMPEntry(connectionEntries);
        this.isReconnect = isReconnect;
    }

    public void notifyNetworkChange(final String currentNetStatus) {
        if (this.lastNetworkStatus.equalsIgnoreCase(currentNetStatus)) {
            return;
        }
        String str = this.lastNetworkStatus;
        this.lastNetworkStatus = currentNetStatus;
        reportData(FwLog.LogTag.IM_STATS_NETWORK_CHANGE_S, new NetworkChangeStatsModel(this.option, str, currentNetStatus).toJson());
    }

    public void reportConnectFailed(int code, String param, String value) {
        reportData(FwLog.LogTag.IM_STATS_CONNECT_FAILED_S, new ConnectFailedStats(code, param, value).toJson());
    }

    public void reportUploadResult(int result) {
        String tag;
        if (result >= -1) {
            if (result == 200) {
                tag = FwLog.LogTag.IM_STATS_UPLOAD_SUCCESS_S.getTag();
            } else {
                tag = FwLog.LogTag.IM_STATS_UPLOAD_FAILED_S.getTag();
            }
            FwLog.write(-2, 0, tag, "code", Integer.valueOf(result));
        }
    }

    public void notifyRmtpCompleteAfterProtocol(final int status, final int errCode, final int duration, final String statsContext, final String cid, final String ssid) {
        notifyIMConnectedAfterProtocol(status, statsContext);
        ConnectStatsOption connectStatsOption = new ConnectStatsOption();
        connectStatsOption.updateByStatsContextString(statsContext);
        if (status == 0) {
            this.resetCid = true;
        }
        CmpRtmpStatsModel cmpRtmpStatsModel = new CmpRtmpStatsModel(connectStatsOption, getSpr(), errCode, ssid);
        cmpRtmpStatsModel.cod = status;
        cmpRtmpStatsModel.fg = getForeground();
        cmpRtmpStatsModel.bid = this.context.getPackageName();
        cmpRtmpStatsModel.dur = duration;
        reportData(FwLog.LogTag.IM_STATS_CMP_RMTP_S, cmpRtmpStatsModel.toJson());
    }

    public void notifyRmtpDisconnectAfterProtocol(final int errorCode, final int statusCode, long connectDuration, final String statsContext) {
        ConnectStatsOption connectStatsOption = new ConnectStatsOption();
        connectStatsOption.updateByStatsContextString(statsContext);
        reportData(FwLog.LogTag.IM_STATS_RD_S, new RmtpDisconnectStatsModel(connectStatsOption, errorCode, statusCode, connectDuration).toJson());
    }

    private void orderCMPEntry(NativeObject.ConnectionEntry[] connectionEntries) {
        this.cmpIndexMap.clear();
        if (connectionEntries == null || connectionEntries.length == 0) {
            return;
        }
        for (int i = 0; i < connectionEntries.length; i++) {
            this.cmpIndexMap.put(connectionEntries[i].getHost() + ":" + connectionEntries[i].getPort(), new Pair<>(connectionEntries[i], Integer.valueOf(i)));
        }
    }

    private int getOrderedCMPEntryIndex(String url) {
        Pair<NativeObject.ConnectionEntry, Integer> pair = this.cmpIndexMap.get(url);
        if (pair == null || pair.second == null) {
            return 0;
        }
        return ((Integer) pair.second).intValue();
    }

    private int getOrderedCMPEntryWeight(String url) {
        Pair<NativeObject.ConnectionEntry, Integer> pair = this.cmpIndexMap.get(url);
        if (pair == null || pair.first == null) {
            return 0;
        }
        return ((NativeObject.ConnectionEntry) pair.first).getWeight();
    }

    public void notifyAppBackgroundChanged(final boolean isInBackground) {
        this.inForeground = !isInBackground;
        reportData(FwLog.LogTag.IM_STATS_STAGE_CHANGE_S, new StageChangeStatsModel(this.option, this.inForeground).toJson());
    }

    public void notifyNaviCompleteFromHttp(final URL url, final HttpDnsOption dnsOption, final int responseCode, final long delta, final int requestCount, String reason) {
        statsNaviData((NaviStatsModel) updateConnectStatsModel(new NaviStatsModel(this.option, requestCount), responseCode, delta, url == null ? "" : url.getHost()), dnsOption, requestCount, 0, reason, "");
    }

    public void notifyNaviFailFromHttp(final URL url, final HttpDnsOption dnsOption, final int responseCode, final long delta, final int requestCount, String reason, String location) {
        statsNaviData((NaviStatsModel) updateConnectStatsModel(new NaviStatsModel(this.option, requestCount), responseCode, delta, url == null ? "" : url.getHost()), dnsOption, requestCount, 0, reason, location);
    }

    public void notifyNaviCompleteFromCache(final URL url, final HttpDnsOption dnsOption) {
        statsNaviData((NaviStatsModel) updateConnectStatsModel(new NaviStatsModel(this.option, 0), 200, 0, url == null ? "" : url.getHost()), dnsOption, 0, 1, "", "");
    }

    private void statsNaviData(final NaviStatsModel model, final HttpDnsOption dnsOption, final int requestCount, final int cache, final String reason, final String location) {
        model.dip = dnsOption.resolveIp;
        model.dh = dnsOption.dnsServerIp;
        model.dt = dnsOption.dnsType;
        model.ddu = dnsOption.dns_delta_time;
        model.idx = Integer.valueOf(requestCount);
        model.rsn = this.option.getRsn();
        if (ConnectionService.NAVI_CACHE_TIME_OUT.equals(reason)) {
            model.rsn = 5;
        }
        model.location = location;
        model.update(this.option, requestCount, cache);
        reportData(FwLog.LogTag.IM_STATS_NAVI_S, model.toJson());
    }

    public synchronized String getStatsContextString() {
        return this.option.contextString();
    }

    private BaseConnectStatsModel updateConnectStatsModel(BaseConnectStatsModel baseConnectStatsModel, int i, long j, String str) {
        baseConnectStatsModel.bid = this.context.getPackageName();
        baseConnectStatsModel.ptc = 2;
        baseConnectStatsModel.f0net = DeviceUtils.getNetworkType(this.context);
        baseConnectStatsModel.fg = getForeground();
        baseConnectStatsModel.dur = j;
        baseConnectStatsModel.cod = i;
        baseConnectStatsModel.pr = NavigationCacheHelper.getPrivateCloudConfig(this.context) ? 1 : 0;
        baseConnectStatsModel.spr = getSpr();
        baseConnectStatsModel.hos = str;
        return baseConnectStatsModel;
    }

    private int getForeground() {
        return this.inForeground ? 1 : 0;
    }

    private void reportData(FwLog.LogTag tag, String data) {
        FwLog.write(-2, 0, tag.getTag(), "data", data);
    }

    private void reportData(FwLog.LogTag tag, JSONObject data) {
        FwLog.write(-2, 0, tag.getTag(), "data", data);
    }

    private void notifyIMConnectedAfterProtocol(final int status, final String statsContext) {
        if (status != 0) {
            return;
        }
        this.imConnectedTime = System.currentTimeMillis();
    }

    public void notifyImDisconnected(final int currentConnectStatus) {
        if (this.imConnectedTime <= 0) {
            RLog.e(TAG, "imDisconnected failed: imConnectedTime less 0");
            return;
        }
        if (currentConnectStatus == IRongCoreListener.ConnectionStatusListener.ConnectionStatus.CONNECTED.getValue()) {
            return;
        }
        long jCurrentTimeMillis = System.currentTimeMillis() - this.imConnectedTime;
        this.imConnectedTime = -1L;
        CmpDurationStatsModel cmpDurationStatsModel = new CmpDurationStatsModel(this.option);
        cmpDurationStatsModel.bid = this.context.getPackageName();
        cmpDurationStatsModel.cod = -1;
        cmpDurationStatsModel.f0net = DeviceUtils.getNetworkType(this.context);
        cmpDurationStatsModel.dur = jCurrentTimeMillis;
        cmpDurationStatsModel.fg = getForeground();
        reportData(FwLog.LogTag.IM_STATS_CON_DUR_S, cmpDurationStatsModel.toJson());
    }

    boolean validateIpv4(final String ip) {
        return ipv4Pattern.matcher(ip).matches();
    }

    boolean validateIpv6(String ip) {
        String strReplaceAll = ip.replaceAll("[\\[\\]]", "");
        return isIPv6Std(strReplaceAll) || isIPV6Compress(strReplaceAll);
    }

    private boolean isIPv6Std(String ip) {
        return Pattern.matches("^(?:[0-9a-fA-F]{1,4}:){7}[0-9a-fA-F]{1,4}$", ip);
    }

    private boolean isIPV6Compress(String ip) {
        return Pattern.matches("^((?:[0-9A-Fa-f]{1,4}(?::[0-9A-Fa-f]{1,4})*)?)::((?:[0-9A-Fa-f]{1,4}(?::[0-9A-Fa-f]{1,4})*)?)$", ip);
    }

    public String MD5(String s) throws NoSuchAlgorithmException {
        char[] cArr = {'0', '1', '2', '3', '4', '5', '6', '7', '8', '9', 'A', 'B', 'C', 'D', 'E', 'F'};
        try {
            byte[] bytes = s.getBytes();
            MessageDigest messageDigest = MessageDigest.getInstance("MD5");
            messageDigest.update(bytes);
            byte[] bArrDigest = messageDigest.digest();
            char[] cArr2 = new char[bArrDigest.length * 2];
            int i = 0;
            for (byte b : bArrDigest) {
                int i2 = i + 1;
                cArr2[i] = cArr[(b >>> 4) & 15];
                i = i2 + 1;
                cArr2[i2] = cArr[b & 15];
            }
            return new String(cArr2);
        } catch (Exception e) {
            RLog.e(TAG, "MD5 " + e);
            return "";
        }
    }

    private synchronized void resetOption(final int rsn) {
        if (this.resetCid) {
            this.option.reset();
            this.resetCid = false;
        }
        if (IRongCoreEnum.ConnectReason.APP_CONNECT.value == rsn) {
            this.option.reset();
            this.option.update(rsn);
        } else if (IRongCoreEnum.ConnectReason.NAVI_TIMEOUT_CONNECT.value == rsn) {
            this.option.updateRsn(rsn);
        } else {
            this.option.update(rsn);
        }
    }

    private int getSpr() {
        return RongCoreClientImpl.isPrivateSDK() ? 1 : 0;
    }

    public synchronized String getCurrentCid() {
        if (this.option == null) {
            return "";
        }
        return this.option.getUuid() + "_" + this.option.getRetryCount();
    }

    public void setCachedToken(String token) {
        this.cachedToken = token;
    }

    public String getCachedToken() {
        return this.cachedToken;
    }

    public void setCachedUserId(String userId) {
        this.cachedUserId = userId;
    }

    public String getCachedUserId() {
        return this.cachedUserId;
    }
}
