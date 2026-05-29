package io.rong.imlib.stats;

import android.os.SystemClock;
import android.text.TextUtils;
import com.alipay.sdk.m.n.a;
import com.alipay.sdk.m.n.c;
import com.google.gson.Gson;
import io.rong.common.fwlog.FwLog;
import io.rong.common.rlog.RLog;
import io.rong.imlib.IRongCoreListener;
import io.rong.imlib.model.Message;
import io.rong.imlib.statistics.Statistics;
import io.rong.rtlog.upload.RecordMsgUidLogManager;
import java.lang.reflect.Method;
import java.net.MalformedURLException;
import java.net.URL;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Timer;
import java.util.TimerTask;
import java.util.concurrent.Executor;
import java.util.concurrent.Executors;
import java.util.concurrent.ThreadFactory;

/* loaded from: classes3.dex */
public class StatsDataManager {
    public static final String AVG_DURATION = "avg_duration";
    public static final String COUNT = "count";
    public static final String MAX_DURATION = "max_duration";
    public static final String MIN_DURATION = "min_duration";
    public static final String SUCCESS_COUNT = "success_count";
    private static final int TIMER_DURATION = 300;
    private long connectedTimeMillis;
    private Executor executor;
    private long foregroundTimeMillis;
    private Map<String, MediaDownloadStatsData> mediaDownloadMap;
    private Map<String, MediaUploadStatsData> mediaUploadMap;
    private Map<String, MethodStatsData> methodCallMap;
    private MsgSendStatsData msgSendStatsData;
    private PingStatsData pingData;
    private RecordMsgUidLogManager recordMsgUIdMgr;
    private Timer timer;
    private TimerTask timerTask;

    /* JADX INFO: Access modifiers changed from: private */
    public String handleMapKey(String key) {
        return key == null ? "" : key;
    }

    private boolean shouldRecord(int duration) {
        return false;
    }

    private StatsDataManager() {
        this.mediaUploadMap = new HashMap();
        this.mediaDownloadMap = new HashMap();
        this.methodCallMap = new HashMap();
        this.timer = new Timer();
        this.executor = Executors.newSingleThreadExecutor(new ThreadFactory() { // from class: io.rong.imlib.stats.StatsDataManager.1
            @Override // java.util.concurrent.ThreadFactory
            public Thread newThread(Runnable r) {
                return new Thread(r, "RC_STATS_DATA");
            }
        });
        this.recordMsgUIdMgr = new RecordMsgUidLogManager();
        this.foregroundTimeMillis = SystemClock.elapsedRealtime();
    }

    public static StatsDataManager getInstance() {
        return SingleHolder.instance;
    }

    public void recordMediaUpload(final boolean success, final String serverType, final String host, final int size, final int duration) {
        this.executor.execute(new Runnable() { // from class: io.rong.imlib.stats.StatsDataManager.2
            @Override // java.lang.Runnable
            public void run() {
                String strHandleMapKey = StatsDataManager.this.handleMapKey(serverType);
                MediaUploadStatsData mediaUploadStatsData = (MediaUploadStatsData) StatsDataManager.this.mediaUploadMap.get(strHandleMapKey);
                if (mediaUploadStatsData == null) {
                    mediaUploadStatsData = StatsDataManager.this.new MediaUploadStatsData();
                }
                mediaUploadStatsData.calculate(success, serverType, host, size, duration);
                StatsDataManager.this.mediaUploadMap.put(strHandleMapKey, mediaUploadStatsData);
            }
        });
    }

    public void recordMediaDownload(final boolean success, final String urlString, final int size, final int duration) {
        this.executor.execute(new Runnable() { // from class: io.rong.imlib.stats.StatsDataManager.3
            @Override // java.lang.Runnable
            public void run() {
                if (TextUtils.isEmpty(urlString)) {
                    return;
                }
                String str = urlString;
                if (!str.toLowerCase().startsWith(a.s)) {
                    str = "http://" + str;
                }
                try {
                    String host = new URL(str).getHost();
                    if (host == null) {
                        return;
                    }
                    String strHandleMapKey = StatsDataManager.this.handleMapKey(host);
                    MediaDownloadStatsData mediaDownloadStatsData = (MediaDownloadStatsData) StatsDataManager.this.mediaDownloadMap.get(strHandleMapKey);
                    if (mediaDownloadStatsData == null) {
                        mediaDownloadStatsData = StatsDataManager.this.new MediaDownloadStatsData();
                    }
                    mediaDownloadStatsData.calculate(success, strHandleMapKey, size, duration);
                    StatsDataManager.this.mediaDownloadMap.put(strHandleMapKey, mediaDownloadStatsData);
                } catch (MalformedURLException e) {
                    RLog.e(Statistics.TAG, e.toString());
                }
            }
        });
    }

    public void recordSendMsg(final boolean success, final int duration) {
        this.executor.execute(new Runnable() { // from class: io.rong.imlib.stats.StatsDataManager.4
            @Override // java.lang.Runnable
            public void run() {
                if (StatsDataManager.this.msgSendStatsData == null) {
                    StatsDataManager.this.msgSendStatsData = StatsDataManager.this.new MsgSendStatsData();
                }
                StatsDataManager.this.msgSendStatsData.calculate(success, duration);
            }
        });
    }

    public void recordPing(int duration) {
        final int i = (int) (duration / 2.0d);
        this.executor.execute(new Runnable() { // from class: io.rong.imlib.stats.StatsDataManager.5
            @Override // java.lang.Runnable
            public void run() {
                if (StatsDataManager.this.pingData == null) {
                    StatsDataManager.this.pingData = StatsDataManager.this.new PingStatsData();
                }
                StatsDataManager.this.pingData.calculate(i);
            }
        });
    }

    public void recordMethodCall(final boolean success, final String methodName, final int duration) {
        if (shouldRecord(duration)) {
            this.executor.execute(new Runnable() { // from class: io.rong.imlib.stats.StatsDataManager.6
                @Override // java.lang.Runnable
                public void run() {
                    String strHandleMapKey = StatsDataManager.this.handleMapKey(methodName);
                    MethodStatsData methodStatsData = (MethodStatsData) StatsDataManager.this.methodCallMap.get(strHandleMapKey);
                    if (methodStatsData == null) {
                        methodStatsData = StatsDataManager.this.new MethodStatsData();
                    }
                    methodStatsData.calculate(success, strHandleMapKey, duration);
                    StatsDataManager.this.methodCallMap.put(strHandleMapKey, methodStatsData);
                }
            });
        }
    }

    public String getCurrentMethodName(Class curClass, Method curMethod) {
        if (curClass == null) {
            return "";
        }
        String simpleName = curClass.getSimpleName();
        StringBuilder sb = new StringBuilder();
        if (curMethod == null) {
            return simpleName;
        }
        String name = curMethod.getName();
        Class<?>[] parameterTypes = curMethod.getParameterTypes();
        if (parameterTypes == null || parameterTypes.length <= 0) {
            return sb.append(simpleName).append(".").append(name).toString();
        }
        sb.append(simpleName).append(".").append(name);
        for (Class<?> cls : parameterTypes) {
            sb.append(simpleName).append(".").append(cls.getSimpleName());
        }
        return sb.toString();
    }

    public void start() {
        startTimer();
    }

    private synchronized void startTimer() {
        TimerTask timerTask = this.timerTask;
        if (timerTask != null) {
            timerTask.cancel();
        }
        TimerTask timerTask2 = new TimerTask() { // from class: io.rong.imlib.stats.StatsDataManager.7
            @Override // java.util.TimerTask, java.lang.Runnable
            public void run() {
                StatsDataManager.this.doAllStatsData();
            }
        };
        this.timerTask = timerTask2;
        this.timer.schedule(timerTask2, 0L, 300000L);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void doAllStatsData() {
        this.executor.execute(new Runnable() { // from class: io.rong.imlib.stats.StatsDataManager.8
            @Override // java.lang.Runnable
            public void run() {
                StatsDataManager.this.statsMediaUploadData();
                StatsDataManager.this.statsMediaDownloadData();
                StatsDataManager.this.statsMsgSendData();
                StatsDataManager.this.statsPingData();
                StatsDataManager.this.statsMethodCallData();
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void statsMediaUploadData() {
        if (this.mediaUploadMap.size() <= 0) {
            return;
        }
        ArrayList arrayList = new ArrayList();
        Iterator<MediaUploadStatsData> it = this.mediaUploadMap.values().iterator();
        while (it.hasNext()) {
            Map map = it.next().toMap();
            if (map != null) {
                arrayList.add(map);
            }
        }
        FwLog.write(-1, 0, "L-stats_media_upload-S", "data", jsonFromObject(arrayList));
        this.mediaUploadMap.clear();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void statsMediaDownloadData() {
        if (this.mediaDownloadMap.size() <= 0) {
            return;
        }
        ArrayList arrayList = new ArrayList();
        Iterator<MediaDownloadStatsData> it = filterMediaDownloadMap(this.mediaDownloadMap).iterator();
        while (it.hasNext()) {
            Map map = it.next().toMap();
            if (map != null) {
                arrayList.add(map);
            }
        }
        FwLog.write(-1, 0, "L-stats_media_download-S", "data", jsonFromObject(arrayList));
        this.mediaDownloadMap.clear();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void statsMsgSendData() {
        MsgSendStatsData msgSendStatsData = this.msgSendStatsData;
        if (msgSendStatsData == null) {
            return;
        }
        FwLog.write(-1, 0, "L-stats_msg_send-S", "data", jsonFromObject(msgSendStatsData.toMap()));
        this.msgSendStatsData = null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void statsPingData() {
        PingStatsData pingStatsData = this.pingData;
        if (pingStatsData == null) {
            return;
        }
        FwLog.write(4, 0, "L-stats_ping-S", "data", jsonFromObject(pingStatsData.toMap()));
        this.pingData = null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void statsMethodCallData() {
        if (this.methodCallMap.size() <= 0) {
            return;
        }
        List<MethodStatsData> listFilterMethodCallMap = filterMethodCallMap(this.methodCallMap);
        ArrayList arrayList = new ArrayList();
        for (int i = 0; i < listFilterMethodCallMap.size(); i++) {
            Map map = listFilterMethodCallMap.get(i).toMap();
            if (map != null) {
                arrayList.add(map);
            }
            if (arrayList.size() >= 5 || i == listFilterMethodCallMap.size() - 1) {
                FwLog.write(-1, 0, "L-stats_method-S", "data", jsonFromObject(arrayList));
                arrayList.clear();
            }
        }
        this.methodCallMap.clear();
    }

    private String jsonFromObject(Object obj) {
        return new Gson().toJson(obj);
    }

    private List<MediaDownloadStatsData> filterMediaDownloadMap(Map mediaDownloadMap) {
        if (mediaDownloadMap == null) {
            return Collections.emptyList();
        }
        if (mediaDownloadMap.size() <= 10) {
            return new ArrayList(mediaDownloadMap.values());
        }
        return new ArrayList(mediaDownloadMap.values()).subList(0, 9);
    }

    private List<MethodStatsData> filterMethodCallMap(Map methodCallMap) {
        if (methodCallMap == null) {
            return Collections.emptyList();
        }
        if (methodCallMap.size() <= 50) {
            return new ArrayList(methodCallMap.values());
        }
        ArrayList arrayList = new ArrayList(methodCallMap.values());
        Collections.sort(arrayList, new Comparator<MethodStatsData>() { // from class: io.rong.imlib.stats.StatsDataManager.9
            @Override // java.util.Comparator
            public int compare(MethodStatsData o1, MethodStatsData o2) {
                return o2.getAvgDuration() - o1.getAvgDuration();
            }
        });
        return arrayList.subList(0, 49);
    }

    public void recordReceiveMessage(final Message msg) {
        this.recordMsgUIdMgr.recordReceiveMessage(msg);
    }

    public void recordSendMessage(final Message msg) {
        this.recordMsgUIdMgr.recordSendMessage(msg);
    }

    public void setIsBackgroundMode(final boolean isBackground) {
        this.recordMsgUIdMgr.setIsBackgroundMode(isBackground);
        if (!isBackground) {
            this.foregroundTimeMillis = SystemClock.elapsedRealtime();
        } else {
            this.foregroundTimeMillis = 0L;
        }
    }

    public void onConnectionStatusChange(int status) {
        if (status == IRongCoreListener.ConnectionStatusListener.ConnectionStatus.CONNECTED.getValue()) {
            this.connectedTimeMillis = SystemClock.elapsedRealtime();
        } else {
            this.connectedTimeMillis = 0L;
        }
    }

    public void recordMessageExcluded(final String msgUid, final int count, final int type) {
        this.recordMsgUIdMgr.recordMessageExcluded(msgUid, count, type);
    }

    private static class SingleHolder {
        static StatsDataManager instance = new StatsDataManager();

        private SingleHolder() {
        }
    }

    abstract class BaseStatsSpeedData {
        private int count = 0;
        private int successCount = 0;
        private int maxSpeed = Integer.MIN_VALUE;
        private int minSpeed = Integer.MAX_VALUE;
        private int totalSpeed = 0;

        public abstract Map toMap();

        public BaseStatsSpeedData() {
        }

        public int getSutableMaxSpeed() {
            int i = this.maxSpeed;
            if (i == Integer.MIN_VALUE) {
                return 0;
            }
            return i;
        }

        public int getSutableMinSpeed() {
            int i = this.minSpeed;
            if (i == Integer.MAX_VALUE) {
                return 0;
            }
            return i;
        }

        public int getCount() {
            return this.count;
        }

        public void setCount(int count) {
            this.count = count;
        }

        public int getSuccessCount() {
            return this.successCount;
        }

        public void setSuccessCount(int successCount) {
            this.successCount = successCount;
        }

        public int getMaxSpeed() {
            return this.maxSpeed;
        }

        public void setMaxSpeed(int maxSpeed) {
            this.maxSpeed = maxSpeed;
        }

        public int getMinSpeed() {
            return this.minSpeed;
        }

        public void setMinSpeed(int minSpeed) {
            this.minSpeed = minSpeed;
        }

        public int getTotalSpeed() {
            return this.totalSpeed;
        }

        public void setTotalSpeed(int totalSpeed) {
            this.totalSpeed = totalSpeed;
        }
    }

    abstract class BaseStatsDurationData {
        private int count = 0;
        private int successCount = 0;
        private long maxDuration = -2147483648L;
        private long minDuration = 2147483647L;
        private long totalDuration = 0;

        public abstract Map toMap();

        public BaseStatsDurationData() {
        }

        public long getSutableMaxDuration() {
            long j = this.maxDuration;
            if (j == -2147483648L) {
                return 0L;
            }
            return j;
        }

        public long getSutableMinDuration() {
            long j = this.minDuration;
            if (j == 2147483647L) {
                return 0L;
            }
            return j;
        }

        public int getCount() {
            return this.count;
        }

        public void setCount(int count) {
            this.count = count;
        }

        public int getSuccessCount() {
            return this.successCount;
        }

        public void setSuccessCount(int successCount) {
            this.successCount = successCount;
        }

        public long getMaxDuration() {
            return this.maxDuration;
        }

        public void setMaxDuration(long maxDuration) {
            this.maxDuration = maxDuration;
        }

        public long getMinDuration() {
            return this.minDuration;
        }

        public void setMinDuration(long minDuration) {
            this.minDuration = minDuration;
        }

        public long getTotalDuration() {
            return this.totalDuration;
        }

        public void setTotalDuration(long totalDuration) {
            this.totalDuration = totalDuration;
        }
    }

    class MediaUploadStatsData extends BaseStatsSpeedData {
        private String host;
        private String serverType;

        MediaUploadStatsData() {
            super();
        }

        public void calculate(boolean success, String serverType, String host, int size, int duration) {
            setCount(getCount() + 1);
            this.serverType = serverType;
            this.host = host;
            if (success) {
                setSuccessCount(getSuccessCount() + 1);
                if (duration <= 0) {
                    duration = 1;
                }
                int i = (int) (size / (duration / 1000.0d));
                if (getMaxSpeed() < i) {
                    setMaxSpeed(i);
                }
                if (getMinSpeed() > i) {
                    setMinSpeed(i);
                }
                setTotalSpeed(getTotalSpeed() + i);
            }
        }

        @Override // io.rong.imlib.stats.StatsDataManager.BaseStatsSpeedData
        public Map toMap() {
            HashMap map = new HashMap();
            String str = this.serverType;
            if (TextUtils.isEmpty(str)) {
                str = "";
            }
            String str2 = this.host;
            String str3 = TextUtils.isEmpty(str2) ? "" : str2;
            map.put("server_type", str);
            map.put(StatsDataManager.COUNT, Integer.valueOf(getCount()));
            map.put(StatsDataManager.SUCCESS_COUNT, Integer.valueOf(getSuccessCount()));
            map.put(c.f, str3);
            map.put("max_speed", Integer.valueOf(getSutableMaxSpeed()));
            map.put("min_speed", Integer.valueOf(getSutableMinSpeed()));
            if (getSuccessCount() > 0) {
                map.put("avg_speed", Integer.valueOf((int) ((getTotalSpeed() * 1.0d) / getSuccessCount())));
            }
            return map;
        }
    }

    class MediaDownloadStatsData extends BaseStatsSpeedData {
        private String host;

        MediaDownloadStatsData() {
            super();
        }

        public void calculate(boolean success, String host, int size, int duration) {
            setCount(getCount() + 1);
            this.host = host;
            if (success) {
                if (duration <= 0) {
                    duration = 1;
                }
                int i = (int) (size / (duration / 1000.0d));
                setSuccessCount(getSuccessCount() + 1);
                if (getMaxSpeed() < i) {
                    setMaxSpeed(i);
                }
                if (getMinSpeed() > i) {
                    setMinSpeed(i);
                }
                setTotalSpeed(getTotalSpeed() + i);
            }
        }

        @Override // io.rong.imlib.stats.StatsDataManager.BaseStatsSpeedData
        public Map toMap() {
            HashMap map = new HashMap();
            String str = this.host;
            if (TextUtils.isEmpty(str)) {
                str = "";
            }
            map.put(StatsDataManager.COUNT, Integer.valueOf(getCount()));
            map.put(StatsDataManager.SUCCESS_COUNT, Integer.valueOf(getSuccessCount()));
            map.put(c.f, str);
            map.put("max_speed", Integer.valueOf(getSutableMaxSpeed()));
            map.put("min_speed", Integer.valueOf(getSutableMinSpeed()));
            if (getSuccessCount() > 0) {
                map.put("avg_speed", Integer.valueOf((int) ((getTotalSpeed() * 1.0d) / getSuccessCount())));
            }
            return map;
        }
    }

    class NaviStatsData extends BaseStatsDurationData {
        private String host;

        NaviStatsData() {
            super();
        }

        public void calculate(boolean success, String host, long duration) {
            setCount(getCount() + 1);
            this.host = host;
            if (success) {
                setSuccessCount(getSuccessCount() + 1);
                if (getMaxDuration() < duration) {
                    setMaxDuration(duration);
                }
                if (getMinDuration() > duration) {
                    setMinDuration(duration);
                }
                setTotalDuration(getTotalDuration() + duration);
            }
        }

        @Override // io.rong.imlib.stats.StatsDataManager.BaseStatsDurationData
        public Map toMap() {
            HashMap map = new HashMap();
            String str = this.host;
            if (TextUtils.isEmpty(str)) {
                str = "";
            }
            map.put(c.f, str);
            map.put(StatsDataManager.COUNT, Integer.valueOf(getCount()));
            map.put(StatsDataManager.SUCCESS_COUNT, Integer.valueOf(getSuccessCount()));
            map.put(StatsDataManager.MAX_DURATION, Long.valueOf(getSutableMaxDuration()));
            map.put(StatsDataManager.MIN_DURATION, Long.valueOf(getSutableMinDuration()));
            if (getSuccessCount() > 0) {
                map.put(StatsDataManager.AVG_DURATION, Integer.valueOf((int) ((getTotalDuration() * 1.0d) / getSuccessCount())));
            }
            return map;
        }
    }

    class CmpStatsData extends BaseStatsDurationData {
        private String host;

        CmpStatsData() {
            super();
        }

        public void calculate(boolean success, String host, int duration) {
            if (TextUtils.isEmpty(host)) {
                host = "unknown";
            }
            setCount(getCount() + 1);
            this.host = host;
            if (success) {
                setSuccessCount(getSuccessCount() + 1);
                long j = duration;
                if (getMaxDuration() < j) {
                    setMaxDuration(j);
                }
                if (getMinDuration() > j) {
                    setMinDuration(j);
                }
                setTotalDuration(getTotalDuration() + j);
            }
        }

        @Override // io.rong.imlib.stats.StatsDataManager.BaseStatsDurationData
        public Map toMap() {
            HashMap map = new HashMap();
            String str = this.host;
            if (TextUtils.isEmpty(str)) {
                str = "";
            }
            map.put(c.f, str);
            map.put(StatsDataManager.COUNT, Integer.valueOf(getCount()));
            map.put(StatsDataManager.SUCCESS_COUNT, Integer.valueOf(getSuccessCount()));
            map.put(StatsDataManager.MAX_DURATION, Long.valueOf(getSutableMaxDuration()));
            map.put(StatsDataManager.MIN_DURATION, Long.valueOf(getSutableMinDuration()));
            if (getSuccessCount() > 0) {
                map.put(StatsDataManager.AVG_DURATION, Integer.valueOf((int) ((getTotalDuration() * 1.0d) / getSuccessCount())));
            }
            return map;
        }
    }

    class MsgSendStatsData extends BaseStatsDurationData {
        MsgSendStatsData() {
            super();
        }

        public void calculate(boolean success, int duration) {
            setCount(getCount() + 1);
            if (success) {
                setSuccessCount(getSuccessCount() + 1);
                long j = duration;
                if (getMaxDuration() < j) {
                    setMaxDuration(j);
                }
                if (getMinDuration() > j) {
                    setMinDuration(j);
                }
                setTotalDuration(getTotalDuration() + j);
            }
        }

        @Override // io.rong.imlib.stats.StatsDataManager.BaseStatsDurationData
        public Map toMap() {
            HashMap map = new HashMap();
            map.put(StatsDataManager.COUNT, Integer.valueOf(getCount()));
            map.put(StatsDataManager.SUCCESS_COUNT, Integer.valueOf(getSuccessCount()));
            map.put(StatsDataManager.MAX_DURATION, Long.valueOf(getSutableMaxDuration()));
            map.put(StatsDataManager.MIN_DURATION, Long.valueOf(getSutableMinDuration()));
            if (getSuccessCount() > 0) {
                map.put(StatsDataManager.AVG_DURATION, Integer.valueOf((int) ((getTotalDuration() * 1.0d) / getSuccessCount())));
            }
            return map;
        }
    }

    class PingStatsData extends BaseStatsDurationData {
        PingStatsData() {
            super();
        }

        public void calculate(int duration) {
            setCount(getCount() + 1);
            long j = duration;
            if (getMaxDuration() < j) {
                setMaxDuration(j);
            }
            if (getMinDuration() > j) {
                setMinDuration(j);
            }
            setTotalDuration(getTotalDuration() + j);
        }

        @Override // io.rong.imlib.stats.StatsDataManager.BaseStatsDurationData
        public Map toMap() {
            HashMap map = new HashMap();
            map.put(StatsDataManager.COUNT, Integer.valueOf(getCount()));
            map.put(StatsDataManager.MAX_DURATION, Long.valueOf(getSutableMaxDuration()));
            map.put(StatsDataManager.MIN_DURATION, Long.valueOf(getSutableMinDuration()));
            if (getCount() > 0) {
                map.put(StatsDataManager.AVG_DURATION, Integer.valueOf((int) ((getTotalDuration() * 1.0d) / getCount())));
            }
            return map;
        }
    }

    class MethodStatsData extends BaseStatsDurationData {
        private String name;

        MethodStatsData() {
            super();
        }

        public void calculate(boolean success, String methodName, int duration) {
            setCount(getCount() + 1);
            this.name = methodName;
            if (success) {
                setSuccessCount(getSuccessCount() + 1);
                long j = duration;
                if (getMaxDuration() < j) {
                    setMaxDuration(j);
                }
                if (getMinDuration() > j) {
                    setMinDuration(j);
                }
                setTotalDuration(getTotalDuration() + j);
            }
        }

        @Override // io.rong.imlib.stats.StatsDataManager.BaseStatsDurationData
        public Map toMap() {
            HashMap map = new HashMap();
            String str = this.name;
            if (TextUtils.isEmpty(str)) {
                str = "";
            }
            map.put("name", str);
            map.put(StatsDataManager.COUNT, Integer.valueOf(getCount()));
            map.put(StatsDataManager.SUCCESS_COUNT, Integer.valueOf(getSuccessCount()));
            map.put(StatsDataManager.MAX_DURATION, Long.valueOf(getSutableMaxDuration()));
            map.put(StatsDataManager.MIN_DURATION, Long.valueOf(getSutableMinDuration()));
            if (getSuccessCount() > 0) {
                map.put(StatsDataManager.AVG_DURATION, Integer.valueOf((int) ((getTotalDuration() * 1.0d) / getSuccessCount())));
            }
            return map;
        }

        public int getAvgDuration() {
            if (getSuccessCount() <= 0) {
                return 0;
            }
            return (int) ((getTotalDuration() * 1.0d) / getSuccessCount());
        }
    }
}
