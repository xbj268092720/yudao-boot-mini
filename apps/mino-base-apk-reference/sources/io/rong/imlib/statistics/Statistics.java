package io.rong.imlib.statistics;

import android.app.Application;
import android.content.Context;
import android.text.TextUtils;
import com.alipay.sdk.m.t.e;
import com.alipay.sdk.m.w.a;
import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;
import io.rong.common.fwlog.FwLog;
import io.rong.common.rlog.RLog;
import io.rong.imlib.IRongCoreListener;
import io.rong.imlib.RongCoreClient;
import io.rong.imlib.common.ExecutorFactory;
import io.rong.imlib.model.InitOption;
import io.rong.imlib.statistics.delivery.PushDeliveryBean;
import io.rong.imlib.statistics.delivery.PushDeliveryUpload;
import io.rong.push.common.PushConst;
import java.io.IOException;
import java.io.UnsupportedEncodingException;
import java.net.MalformedURLException;
import java.net.URL;
import java.net.URLEncoder;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes3.dex */
public final class Statistics {
    static final String DEFAULT_APP_VERSION = "1.0";
    private static final String SP_KEY = "arrived";
    private static final String SP_NAME = "push_arrived";
    public static final String TAG = "Statistics";
    private static final long UPLOAD_INTERVAL = 900000;
    private static List<PushDeliveryBean> arrivedList;
    private IRongCoreListener.ConnectionStatusListener connectionStatusListener;
    private ExecutorService executor;
    private IRongCoreListener.ConnectionStatusListener.ConnectionStatus lastStatus;
    private String mAppKey;
    private Context mContext;
    private String mDeviceID;
    private boolean mEnableLogging;
    private Runnable mFixedDelyRunnable;
    private volatile StatisticsStore mStore;
    private volatile StatisticsProcessor processor;
    private PushDeliveryUpload pushDeliveryUpload;

    /* synthetic */ Statistics(AnonymousClass1 anonymousClass1) {
        this();
    }

    /* renamed from: io.rong.imlib.statistics.Statistics$1, reason: invalid class name */
    class AnonymousClass1 implements IRongCoreListener.ConnectionStatusListener {
        AnonymousClass1() {
        }

        @Override // io.rong.imlib.IRongCoreListener.ConnectionStatusListener
        public void onChanged(IRongCoreListener.ConnectionStatusListener.ConnectionStatus status) {
            if (Statistics.this.lastStatus == status || !status.equals(IRongCoreListener.ConnectionStatusListener.ConnectionStatus.CONNECTED)) {
                return;
            }
            Statistics.this.executor.execute(new Runnable() { // from class: io.rong.imlib.statistics.Statistics$1$$ExternalSyntheticLambda0
                @Override // java.lang.Runnable
                public final void run() {
                    this.f$0.m426lambda$onChanged$0$iorongimlibstatisticsStatistics$1();
                }
            });
        }

        /* renamed from: lambda$onChanged$0$io-rong-imlib-statistics-Statistics$1, reason: not valid java name */
        /* synthetic */ void m426lambda$onChanged$0$iorongimlibstatisticsStatistics$1() {
            Statistics.this.uploadPushEvent();
        }
    }

    private Statistics() {
        this.connectionStatusListener = new AnonymousClass1();
        this.executor = new ThreadPoolExecutor(1, 1, 60L, TimeUnit.SECONDS, new LinkedBlockingQueue(), ExecutorFactory.threadFactory(TAG));
    }

    public static Statistics sharedInstance() {
        return SingletonHolder.INSTANCE;
    }

    private static class SingletonHolder {
        private static final Statistics INSTANCE = new Statistics(null);

        private SingletonHolder() {
        }
    }

    public Statistics init(Context context, InitOption initOption, String appKey, String deviceID) {
        if (context == null) {
            RLog.e(TAG, "Statistics init error : valid context is required");
            return this;
        }
        if (TextUtils.isEmpty(appKey)) {
            RLog.e(TAG, "Statistics init error : valid appKey is required");
            return this;
        }
        if (TextUtils.isEmpty(deviceID)) {
            RLog.e(TAG, "Statistics init error : valid deviceID is required");
            return this;
        }
        if (isInitialized()) {
            RLog.e(TAG, "Statistics cannot be reinitialized.");
            return this;
        }
        this.mAppKey = appKey;
        this.mDeviceID = deviceID;
        this.mContext = context instanceof Application ? context : context.getApplicationContext();
        this.mStore = new StatisticsStore(context);
        this.processor = new StatisticsProcessor(initOption, this.mStore, this.mDeviceID);
        RongCoreClient.addConnectionStatusListener(this.connectionStatusListener);
        this.mFixedDelyRunnable = new Runnable() { // from class: io.rong.imlib.statistics.Statistics.2
            @Override // java.lang.Runnable
            public void run() {
                Statistics.this.executor.execute(new Runnable() { // from class: io.rong.imlib.statistics.Statistics.2.1
                    @Override // java.lang.Runnable
                    public void run() throws IOException {
                        Statistics.this.processor.upload();
                    }
                });
                ExecutorFactory.getInstance().getMainHandler().postDelayed(Statistics.this.mFixedDelyRunnable, Statistics.UPLOAD_INTERVAL);
            }
        };
        ExecutorFactory.getInstance().getMainHandler().postDelayed(this.mFixedDelyRunnable, UPLOAD_INTERVAL);
        return this;
    }

    public void onStart() {
        this.executor.execute(new Runnable() { // from class: io.rong.imlib.statistics.Statistics.3
            @Override // java.lang.Runnable
            public void run() throws IOException {
                if (Statistics.this.isInitialized()) {
                    if (Statistics.this.mStore.uploadIfNeed()) {
                        String strBuildSDKInitEventData = RCStatisticsHelper.buildSDKInitEventData(Statistics.this.mContext, Statistics.this.mDeviceID, Statistics.this.mAppKey);
                        Statistics.this.mStore.addConnection(strBuildSDKInitEventData);
                        RLog.e(Statistics.TAG, "onStart= " + strBuildSDKInitEventData);
                        Statistics.this.processor.upload();
                        return;
                    }
                    return;
                }
                RLog.e(Statistics.TAG, "Statistics.sharedInstance().init must be called before onStart");
            }
        });
    }

    public void recordEvent(final String eventKey, final Map<String, String> segmentation) {
        this.executor.execute(new Runnable() { // from class: io.rong.imlib.statistics.Statistics.4
            @Override // java.lang.Runnable
            public void run() throws IOException {
                if (!Statistics.this.isInitialized()) {
                    RLog.e(Statistics.TAG, "Statistics.sharedInstance().init must be called before recordEvent");
                    return;
                }
                if (TextUtils.isEmpty(eventKey)) {
                    RLog.e(Statistics.TAG, "Valid Statistics event key is required");
                    return;
                }
                Map map = segmentation;
                if (map == null || map.isEmpty()) {
                    RLog.e(Statistics.TAG, "Valid Statistics event data is required");
                    return;
                }
                try {
                    String strBuildNotificationEventData = RCStatisticsHelper.buildNotificationEventData(Statistics.this.mDeviceID, Statistics.this.mAppKey, eventKey, segmentation);
                    RLog.e(Statistics.TAG, "recordEvent= " + strBuildNotificationEventData);
                    Statistics.this.mStore.addConnection(strBuildNotificationEventData);
                    Statistics.this.processor.upload();
                } catch (UnsupportedEncodingException | JSONException e) {
                    RLog.e(Statistics.TAG, "recordEvent= null");
                    RLog.e(Statistics.TAG, e.toString());
                }
            }
        });
    }

    public boolean isInitialized() {
        return (this.mStore == null || this.processor == null) ? false : true;
    }

    public Statistics setLoggingEnabled(boolean enableLogging) {
        this.mEnableLogging = enableLogging;
        return this;
    }

    boolean isLoggingEnabled() {
        return this.mEnableLogging;
    }

    public static class RCStatisticsHelper {
        static int currentTimestamp() {
            return (int) (System.currentTimeMillis() / 1000);
        }

        static String buildEventJson(Map<String, String> segmentation) throws JSONException, UnsupportedEncodingException {
            JSONObject jSONObject = new JSONObject();
            for (Map.Entry<String, String> entry : segmentation.entrySet()) {
                if (entry.getValue() != null && entry.getValue().length() != 0) {
                    jSONObject.put(entry.getKey(), entry.getValue());
                }
            }
            return URLEncoder.encode(jSONObject.toString(), "UTF-8");
        }

        static boolean isValidURL(String url) {
            if (url != null && url.length() > 0) {
                try {
                    new URL(url);
                    return true;
                } catch (MalformedURLException e) {
                    RLog.e(Statistics.TAG, e.toString());
                }
            }
            return false;
        }

        static String buildSDKInitEventData(Context context, String deviceID, String appKey) {
            return getCommonParameters(deviceID, appKey).append("&deviceInfo=").append(DeviceInfo.getMetrics(context)).toString();
        }

        static String buildNotificationEventData(String deviceID, String appKey, String eventKey, Map<String, String> segmentation) throws JSONException, UnsupportedEncodingException {
            return getCommonParameters(deviceID, appKey).append(a.p + eventKey + "=").append(buildEventJson(segmentation)).toString();
        }

        static StringBuilder getCommonParameters(String deviceID, String appKey) {
            return new StringBuilder().append("deviceId=").append(deviceID).append("&appKey=").append(appKey).append("&timestamp=").append(currentTimestamp());
        }
    }

    public void uploadPushEvent(Context context, PushDeliveryBean pushDeliveryBean) {
        if (pushDeliveryBean != null) {
            FwLog.info(FwLog.LogTag.L_PUSH_CONFIG_O, FwLog.param(e.s, "uploadPushEvent").add(PushConst.PUSH_TYPE, pushDeliveryBean.getPushType()).add("msgId", pushDeliveryBean.getMsgId()));
        } else {
            FwLog.info(FwLog.LogTag.L_PUSH_CONFIG_O, FwLog.param(e.s, "uploadPushEvent"));
        }
        if (this.pushDeliveryUpload == null) {
            this.pushDeliveryUpload = new PushDeliveryUpload();
        }
        if (context != null) {
            getArrivedList(context);
            saveArrived(context, pushDeliveryBean);
        }
        this.pushDeliveryUpload.uploadPushArriveEvent(context, pushDeliveryBean);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void uploadPushEvent() {
        if (this.pushDeliveryUpload == null) {
            this.pushDeliveryUpload = new PushDeliveryUpload();
        }
        ArrayList arrayList = new ArrayList(getArrivedList(this.mContext));
        int size = arrayList.size();
        if (size > 0) {
            int size2 = 0;
            while (size > 0) {
                if (size > 50) {
                    List<PushDeliveryBean> listSubList = arrayList.subList(size2, size2 + 50);
                    size -= listSubList.size();
                    size2 += listSubList.size();
                    this.pushDeliveryUpload.uploadPushArriveEvent(this.mContext, listSubList);
                } else {
                    this.pushDeliveryUpload.uploadPushArriveEvent(this.mContext, arrayList.subList(size2, arrayList.size()));
                    size = 0;
                }
            }
        }
    }

    public static synchronized List<PushDeliveryBean> getArrivedList(Context context) {
        List<PushDeliveryBean> list = arrivedList;
        if (list != null) {
            return list;
        }
        try {
            String string = context.getSharedPreferences(SP_NAME, 0).getString(SP_KEY, null);
            if (string == null) {
                arrivedList = new ArrayList();
            } else {
                arrivedList = (List) new Gson().fromJson(string, new TypeToken<List<PushDeliveryBean>>() { // from class: io.rong.imlib.statistics.Statistics.5
                }.getType());
            }
        } catch (Exception e) {
            RLog.e(TAG, "getArrivedList error", e);
            arrivedList = new ArrayList();
        }
        return arrivedList;
    }

    public static synchronized void saveArrived(Context context, PushDeliveryBean arrived) {
        arrivedList.add(0, arrived);
        if (arrivedList.size() > 100) {
            arrivedList = arrivedList.subList(0, 100);
        }
        try {
            context.getSharedPreferences(SP_NAME, 0).edit().putString(SP_KEY, new Gson().toJson(arrivedList)).apply();
        } catch (Exception e) {
            RLog.e(TAG, "saveArrivedList error", e);
        }
    }

    public static synchronized void removeArrived(Context context, PushDeliveryBean arrived) {
        arrivedList.remove(arrived);
        try {
            context.getSharedPreferences(SP_NAME, 0).edit().putString(SP_KEY, new Gson().toJson(arrivedList)).apply();
        } catch (Exception e) {
            RLog.e(TAG, "saveArrivedList error", e);
        }
    }

    public static synchronized void removeArrived(Context context, List<PushDeliveryBean> arrived) {
        arrivedList.removeAll(arrived);
        try {
            context.getSharedPreferences(SP_NAME, 0).edit().putString(SP_KEY, new Gson().toJson(arrivedList)).apply();
        } catch (Exception e) {
            RLog.e(TAG, "saveArrivedList error", e);
        }
    }
}
