package io.rong.imlib.cloudcontroller;

import android.content.Context;
import android.content.SharedPreferences;
import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import com.alipay.sdk.m.n.a;
import io.rong.common.fwlog.FwLog;
import io.rong.common.rlog.RLog;
import io.rong.imlib.NativeClient;
import io.rong.imlib.NativeObject;
import io.rong.imlib.RongCoreClientImpl;
import io.rong.imlib.common.NetUtils;
import io.rong.imlib.common.SharedPreferencesUtils;
import io.rong.imlib.model.ConnectOption;
import io.rong.imlib.thread.IAction;
import io.rong.imlib.thread.SingleThreadPool;
import io.rong.message.LogCmdMessage;
import io.rong.message.QueryContentMessage;
import io.rong.message.QueryUidMessage;
import io.rong.rtlog.upload.RtLogUploadManager;
import java.util.List;

/* loaded from: classes2.dex */
public final class CloudController implements CloudUpdaterListener, CloudConfigurationListener {
    private static final String TAG = "CloudController";
    private String mAppKey;
    private final CloudConfig mConfig;
    private Context mContext;
    private final DbModule mDbModule;
    private final Handler mFetchDelayHandler;
    private final int mFetchDelayTime;
    private final FetchRunnable mFetchRunnable;
    private long mFetchTimeFired;
    private String mTokenString;
    private final CloudUpdater mUpdater;
    private String serverUrl;

    public static void destroy() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static CloudController getInstance() {
        return SingletonHolder.sInstance;
    }

    private static class SingletonHolder {
        static CloudController sInstance = new CloudController();

        private SingletonHolder() {
        }
    }

    private CloudController() {
        CloudConfig cloudConfig = new CloudConfig();
        this.mConfig = cloudConfig;
        this.mUpdater = new CloudUpdater();
        this.mDbModule = new DbModule();
        this.mFetchRunnable = new FetchRunnable();
        this.mFetchDelayTime = 5000;
        this.mFetchDelayHandler = new Handler(Looper.getMainLooper());
        cloudConfig.addConfigurationListener(CloudGlobalMacro.CategoryUploadLogKey, this);
        cloudConfig.addConfigurationListener(CloudGlobalMacro.CategoryMrtrKey, this);
        setDbQueryListener();
    }

    public static void configureAppKey(final Context context, final String appKey) {
        if (context == null) {
            RLog.d(TAG, "configureAppKey: context is null");
        } else if (TextUtils.isEmpty(appKey)) {
            RLog.d(TAG, "configureAppKey: appKey is empty");
        } else {
            SingleThreadPool.getInstance().execute(new IAction() { // from class: io.rong.imlib.cloudcontroller.CloudController.1
                @Override // io.rong.imlib.thread.IAction
                public void action() {
                    CloudController.getInstance().configAppKey(context, appKey);
                    CloudController.requestConfigForInitialize();
                }
            });
        }
    }

    public static void configureServerUrl(final String serverUrl) {
        if (TextUtils.isEmpty(serverUrl)) {
            RLog.d(TAG, "configureServerUrl: serverUrl is empty");
        } else {
            SingleThreadPool.getInstance().execute(new IAction() { // from class: io.rong.imlib.cloudcontroller.CloudController.2
                @Override // io.rong.imlib.thread.IAction
                public void action() {
                    CloudController.getInstance().configServerUrl(serverUrl);
                }
            });
        }
    }

    public static void configureToken(ConnectOption option) {
        if (option == null) {
            return;
        }
        final String token = option.getToken();
        if (TextUtils.isEmpty(token)) {
            RLog.d(TAG, "configureToken: token is empty");
        } else {
            SingleThreadPool.getInstance().execute(new IAction() { // from class: io.rong.imlib.cloudcontroller.CloudController.3
                @Override // io.rong.imlib.thread.IAction
                public void action() {
                    CloudController.getInstance().configToken(token);
                }
            });
        }
    }

    public static void requestConfigForInitialize() {
        SingleThreadPool.getInstance().execute(new IAction() { // from class: io.rong.imlib.cloudcontroller.CloudController.4
            @Override // io.rong.imlib.thread.IAction
            public void action() {
                CloudController.getInstance().fetchCloudInfoIfNeed();
            }
        });
    }

    public static void addConfigurationListener(final String categoryKey, final CloudConfigurationListener listener) {
        if (TextUtils.isEmpty(categoryKey)) {
            RLog.d(TAG, "addConfigurationListener error: categoryKey is empty");
        } else if (listener == null) {
            RLog.d(TAG, "addConfigurationListener error: listener is null");
        } else {
            SingleThreadPool.getInstance().execute(new IAction() { // from class: io.rong.imlib.cloudcontroller.CloudController.5
                @Override // io.rong.imlib.thread.IAction
                public void action() {
                    CloudController.getInstance().addListener(categoryKey, listener);
                }
            });
        }
    }

    public static void removeConfigurationListener(final String categoryKey, final CloudConfigurationListener listener) {
        if (TextUtils.isEmpty(categoryKey)) {
            RLog.d(TAG, "removeConfigurationListener error: categoryKey is empty");
        } else if (listener == null) {
            RLog.d(TAG, "removeConfigurationListener error: listener is null");
        } else {
            SingleThreadPool.getInstance().execute(new IAction() { // from class: io.rong.imlib.cloudcontroller.CloudController.6
                @Override // io.rong.imlib.thread.IAction
                public void action() {
                    CloudController.getInstance().removeListener(categoryKey, listener);
                }
            });
        }
    }

    public static void notifyNetworkChanged() {
        SingleThreadPool.getInstance().execute(new IAction() { // from class: io.rong.imlib.cloudcontroller.CloudController.7
            @Override // io.rong.imlib.thread.IAction
            public void action() {
                CloudController.getInstance().onNetworkChanged();
            }
        });
    }

    public static void notifyAppBackgroundChanged(final boolean isInBackground) {
        SingleThreadPool.getInstance().execute(new IAction() { // from class: io.rong.imlib.cloudcontroller.CloudController.8
            @Override // io.rong.imlib.thread.IAction
            public void action() {
                CloudController.getInstance().onAppBackgroundChanged(isInBackground);
            }
        });
    }

    public static void fetch() {
        SingleThreadPool.getInstance().execute(new IAction() { // from class: io.rong.imlib.cloudcontroller.CloudController.9
            @Override // io.rong.imlib.thread.IAction
            public void action() {
                CloudController.getInstance().fetchCloudInfoIfNeed();
            }
        });
    }

    public static void forceFetch() {
        SingleThreadPool.getInstance().execute(new IAction() { // from class: io.rong.imlib.cloudcontroller.CloudController.10
            @Override // io.rong.imlib.thread.IAction
            public void action() {
                CloudController.getInstance().fetchCloudInfoForce();
            }
        });
    }

    static Context getContext() {
        return getInstance().mContext;
    }

    static String getAppKey() {
        return getInstance().mAppKey;
    }

    static String getServerUrl() {
        return getInstance().serverUrl;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void configAppKey(Context context, String appKey) {
        this.mAppKey = appKey;
        this.mUpdater.config(this);
        this.mConfig.loadCached(context);
        this.mContext = context;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void configServerUrl(String serverUrl) {
        this.serverUrl = serverUrl;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void configToken(String token) {
        this.mTokenString = token;
        fetchCloudInfoIfNeed();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void addListener(String categoryKey, CloudConfigurationListener listener) {
        this.mConfig.addConfigurationListener(categoryKey, listener);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void removeListener(String categoryKey, CloudConfigurationListener listener) {
        this.mConfig.removeConfigurationListener(categoryKey, listener);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void fetchCloudInfoIfNeed() {
        String str = TAG;
        RLog.d(str, "fetchCloudInfoIfNeed");
        if (RongCoreClientImpl.isPrivateSDK()) {
            RLog.d(str, "fetchCloudInfoIfNeed stop : 私有云不启用云控");
            return;
        }
        boolean zIsEnable = this.mConfig.isEnable();
        boolean zIsExpired = this.mConfig.isExpired();
        if (!zIsEnable && !zIsExpired) {
            RLog.d(str, "fetchCloudInfoIfNeed stop : 云控启用:" + zIsEnable + " 云控过期:" + zIsExpired);
        } else if (this.mUpdater.isFetching()) {
            RLog.d(str, "fetchCloudInfoIfNeed stop : 正在获取云控中");
        } else {
            fetchCloudInfoImmediately();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void fetchCloudInfoForce() {
        String str = TAG;
        RLog.d(str, "fetchCloudInfoForce");
        if (RongCoreClientImpl.isPrivateSDK()) {
            RLog.d(str, "fetchCloudInfoForce stop : 私有云不启用云控");
            return;
        }
        if (this.mUpdater.isFetching()) {
            RLog.d(str, "fetchCloudInfoForce stop : 正在获取云控中");
            return;
        }
        long jCurrentTimeMillis = System.currentTimeMillis() - this.mFetchTimeFired;
        if (jCurrentTimeMillis > 0) {
            this.mFetchDelayHandler.removeCallbacks(this.mFetchRunnable);
            this.mFetchDelayHandler.postDelayed(this.mFetchRunnable, 5000L);
            this.mFetchTimeFired = System.currentTimeMillis();
            RLog.d(str, "fetchCloudInfoForce after 5000 ms");
            return;
        }
        RLog.d(str, "fetchCloudInfoForce stop diff = " + jCurrentTimeMillis);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void fetchCloudInfoImmediately() {
        this.mUpdater.requestAsync(this.mTokenString, this.mConfig.getTimestamp());
    }

    private class FetchRunnable implements Runnable {
        private FetchRunnable() {
        }

        @Override // java.lang.Runnable
        public void run() {
            CloudController.this.fetchCloudInfoImmediately();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void onNetworkChanged() {
        if (!NetUtils.isNetWorkConnectedOrConnecting(getContext())) {
            RLog.d(TAG, "onNetworkChanged not available");
        } else {
            fetchCloudInfoIfNeed();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void onAppBackgroundChanged(boolean isInBackground) {
        if (isInBackground) {
            RLog.d(TAG, "onAppBackgroundChanged: status = background");
        } else {
            fetchCloudInfoIfNeed();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public String getUploadUrl(String uploadUrl) {
        if (TextUtils.isEmpty(uploadUrl) || uploadUrl.toLowerCase().startsWith(a.s)) {
            return uploadUrl;
        }
        return String.format(NetUtils.isHttpsEnable() ? "https://%s/" : "http://%s/", uploadUrl);
    }

    @Override // io.rong.imlib.cloudcontroller.CloudUpdaterListener
    public void onFetchCloudInfoSuccess(String conf) {
        this.mConfig.updateConfig(conf);
    }

    @Override // io.rong.imlib.cloudcontroller.CloudUpdaterListener
    public void onFetchCloudInfoFailed(int code) {
        RLog.d(TAG, "onFetchCloudInfoFailed: code = " + code);
    }

    @Override // io.rong.imlib.cloudcontroller.CloudConfigurationListener
    public void onConfigurationChanged(String categoryKey, CloudBaseConfigModel model) {
        RLog.d(TAG, "onConfigurationChanged: categoryKey = " + categoryKey + " model = " + model);
        if (TextUtils.isEmpty(categoryKey) || model == null) {
            return;
        }
        categoryKey.hashCode();
        switch (categoryKey) {
            case "ac":
                doAndroidConfig(model);
                break;
            case "mrtr":
                doUpdateMrtrConfig(model);
                break;
            case "uploadLog":
                doUploadLog(model);
                break;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0027  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private void doAndroidConfig(CloudBaseConfigModel model) {
        boolean z;
        SharedPreferences sharedPreferences;
        SharedPreferences sharedPreferences2;
        if (model instanceof CloudAndroidConfigModel) {
            RLog.d(TAG, "doAndroidConfig: model = " + model);
            CloudAndroidConfigModel cloudAndroidConfigModel = (CloudAndroidConfigModel) model;
            if (cloudAndroidConfigModel.isValueChange()) {
                z = true;
            } else {
                String appKey = getAppKey();
                if (TextUtils.isEmpty(appKey) || (sharedPreferences = SharedPreferencesUtils.get(this.mContext, "rc_cloud_config_" + appKey, 0)) == null || System.currentTimeMillis() - sharedPreferences.getLong("last_report_android_config_timestamp", 0L) < 86400000) {
                    z = false;
                }
            }
            if (z) {
                FwLog.write(-1, 0, FwLog.LogTag.CLOUD_ANDROID_CONFIG.getTag(), "androidConfig", cloudAndroidConfigModel.getJsonString());
                String appKey2 = getAppKey();
                if (TextUtils.isEmpty(appKey2) || (sharedPreferences2 = SharedPreferencesUtils.get(this.mContext, "rc_cloud_config_" + appKey2, 0)) == null) {
                    return;
                }
                sharedPreferences2.edit().putLong("last_report_android_config_timestamp", System.currentTimeMillis());
            }
        }
    }

    private void doUpdateMrtrConfig(CloudBaseConfigModel model) {
        if (model instanceof CloudMrtrModel) {
            RLog.d(TAG, "doUpdateMrtrConfig: model = " + model);
            CloudMrtrModel cloudMrtrModel = (CloudMrtrModel) model;
            NativeObject.CloudConfig cloudConfig = new NativeObject.CloudConfig();
            cloudConfig.setMrtrChatroom(cloudMrtrModel.getMrtrChatroom());
            cloudConfig.setMrtrGroup(cloudMrtrModel.getMrtrGroup());
            cloudConfig.setMrtrPrivate(cloudMrtrModel.getMrtrPrivate());
            cloudConfig.setMrtrUltraGroup(cloudMrtrModel.getMrtrUltraGroup());
            NativeClient.getInstance().updateCloudConfigToProtocol(cloudConfig);
        }
    }

    private void doUploadLog(CloudBaseConfigModel model) {
        if (model instanceof CloudUploadLogModel) {
            CloudUploadLogModel cloudUploadLogModel = (CloudUploadLogModel) model;
            List<LogCmdMessage> listPopLogCmdMessageList = cloudUploadLogModel.popLogCmdMessageList();
            if (!listPopLogCmdMessageList.isEmpty()) {
                RtLogUploadManager.getInstance().addUploadFullLogTaskByCloud(listPopLogCmdMessageList);
            }
            this.mDbModule.start(cloudUploadLogModel);
        }
    }

    private void setDbQueryListener() {
        this.mDbModule.setQueryListener(new DbQueryListener() { // from class: io.rong.imlib.cloudcontroller.CloudController.11
            @Override // io.rong.imlib.cloudcontroller.DbQueryListener
            public void onQueryMessageUid(QueryUidMessage queryUidMessage, List<NativeObject.MsgUidInfo> infoList) {
                RtLogUploadManager.getInstance().addUploadMessageUidTaskByCloud(CloudController.this.getUploadUrl(queryUidMessage.getUri()), queryUidMessage.getLogId(), infoList, System.currentTimeMillis());
            }

            @Override // io.rong.imlib.cloudcontroller.DbQueryListener
            public void onQueryMessageContent(QueryContentMessage queryContentMessage, String[] uidArray, NativeObject.Message[] msgArray) {
                RtLogUploadManager.getInstance().addUploadMessageContentTaskByCloud(CloudController.this.getUploadUrl(queryContentMessage.getUri()), queryContentMessage.getLogId(), uidArray, msgArray, System.currentTimeMillis());
            }
        });
    }

    public static CloudAndroidConfigModel getAndroidConfigFromDiskStorage(Context context, String appKey) {
        CloudConfig cloudConfig = new CloudConfig();
        CloudAndroidConfigModel cloudAndroidConfigModel = new CloudAndroidConfigModel();
        cloudAndroidConfigModel.updateFromString(cloudConfig.loadCachedConfig(context, CloudGlobalMacro.CATEGORY_ANDROID_CONFIG, appKey));
        return cloudAndroidConfigModel;
    }
}
