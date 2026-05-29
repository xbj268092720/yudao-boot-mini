package io.rong.push;

import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.os.Handler;
import android.os.HandlerThread;
import android.text.TextUtils;
import androidx.media3.extractor.text.ttml.TtmlNode;
import io.rong.common.SystemUtils;
import io.rong.common.fwlog.FwLog;
import io.rong.imlib.RongCoreClient;
import io.rong.imlib.common.DeviceUtils;
import io.rong.imlib.common.ExecutorFactory;
import io.rong.imlib.statistics.Statistics;
import io.rong.imlib.statistics.delivery.PushDeliveryBean;
import io.rong.push.common.PushCacheHelper;
import io.rong.push.common.PushConst;
import io.rong.push.common.RLog;
import io.rong.push.core.PushUtils;
import io.rong.push.notification.PushNotificationMessage;
import io.rong.push.platform.IPush;
import io.rong.push.pushconfig.PushConfig;
import io.rong.push.pushconfig.PushConfigCenter;
import io.rong.push.pushconfig.PushConfigReceiver;
import io.rong.push.pushconfig.PushFactory;
import io.rong.push.pushconfig.PushRequestManager;
import io.rong.push.rongpush.PushReceiver;
import java.net.URISyntaxException;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import org.json.JSONException;

/* loaded from: classes3.dex */
public class PushManager {
    private static final int NAVI_IN_TOKEN_SPLIT_COMMON_LENGTH = 2;
    private static final String NAVI_IN_TOKEN_SPLIT_SYMBOL = "@";
    private static final String TAG = "PushManager";
    private long configId;
    private Context context;
    private PushConfigCenter mConfigCenter;
    private PushRequestManager mPushRequestManager;
    private PushConfig pushConfig;
    private PushConfigReceiver pushConfigReceiver;
    private PushType serverPushType;
    private Handler workHandler;

    private PushManager() {
        HandlerThread handlerThread = new HandlerThread("Push_Config");
        handlerThread.start();
        this.workHandler = new Handler(handlerThread.getLooper());
    }

    public static PushManager getInstance() {
        return SingletonHolder.sIns;
    }

    public void init(final Context context, final PushConfig pushConfig) {
        if (pushConfig != null && clearLastPushCacheIfNeed(context, pushConfig)) {
            PushCacheHelper.getInstance().clearAll(context);
            PushCacheHelper.getInstance().savePushConfig(context, pushConfig);
            PushCacheHelper.getInstance().savePushDomain(context, pushConfig.getPushDomain());
            PushCacheHelper.getInstance().cacheRongDeviceId(context, DeviceUtils.getDeviceId(context));
            PushCacheHelper.getInstance().saveEnablePushTypes(context, pushConfig.getEncodedEnabledPushTypes());
        }
        this.workHandler.post(new Runnable() { // from class: io.rong.push.PushManager.1
            @Override // java.lang.Runnable
            public void run() {
                PushManager.this.pushConfig = pushConfig;
                PushManager.this.context = context.getApplicationContext();
                PushEventListener pushEventListener = RongPushClient.getPushEventListener();
                if (pushEventListener != null && pushConfig != null) {
                    pushEventListener.onStartRegister(new ArrayList(pushConfig.getEnabledPushTypes()));
                }
                if (PushManager.this.mConfigCenter == null) {
                    PushManager.this.mConfigCenter = new PushConfigCenter();
                }
                PushManager.this.configId = System.currentTimeMillis();
                FwLog.info(FwLog.LogTag.L_PUSH_CONFIG_O, FwLog.param(TtmlNode.ATTR_ID, Long.valueOf(PushManager.this.configId)).add("info", "start config"));
                List<PushType> preferPushType = PushManager.this.mConfigCenter.getPreferPushType(context, pushConfig);
                if (pushEventListener != null) {
                    pushEventListener.onPreferPushType(preferPushType);
                }
                PushManager.this.register(preferPushType);
            }
        });
    }

    private boolean isConfigChange(Context context, PushConfig pushConfig) {
        String cachedEnablePushTypes = PushCacheHelper.getInstance().getCachedEnablePushTypes(context);
        String cachedPushDomain = PushCacheHelper.getInstance().getCachedPushDomain(context);
        String cachedDeviceId = PushCacheHelper.getInstance().getCachedDeviceId(context);
        if (!pushConfig.getPushDomain().equals(cachedPushDomain)) {
            PushCacheHelper.getInstance().setPushServerInIMToken(context, null);
        }
        boolean z = (TextUtils.isEmpty(cachedEnablePushTypes) || (pushConfig.getEncodedEnabledPushTypes().equals(cachedEnablePushTypes) && pushConfig.getPushDomain().equals(cachedPushDomain) && cachedDeviceId.equals(DeviceUtils.getDeviceId(context)))) ? false : true;
        RLog.d(TAG, "isConfigChanged:" + z + "; cachedEnablePush:" + cachedEnablePushTypes);
        return z;
    }

    private boolean clearLastPushCacheIfNeed(Context context, PushConfig pushConfig) {
        if (context != null && pushConfig != null) {
            PushConfig pushConfig2 = PushCacheHelper.getInstance().getPushConfig(context);
            String appKey = pushConfig2 != null ? pushConfig2.getAppKey() : "";
            if ((!TextUtils.isEmpty(appKey) && appKey.equals(pushConfig.getAppKey())) || !isConfigChange(context, pushConfig)) {
                return false;
            }
        }
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void register(List<PushType> preferPushType) {
        StringBuilder sb = new StringBuilder();
        for (PushType pushType : preferPushType) {
            IPush pushProcessorByType = PushFactory.getPushProcessorByType(pushType);
            if (pushProcessorByType != null) {
                pushProcessorByType.register(this.context, this.pushConfig, this.configId);
                sb.append(pushType.getName()).append("|");
            }
        }
        FwLog.info(FwLog.LogTag.L_PUSH_CONFIG_S, FwLog.param(TtmlNode.ATTR_ID, Long.valueOf(this.configId)).add("types", sb));
        RLog.d(TAG, "register types: " + ((Object) sb));
        PushCacheHelper.getInstance().cacheRegisterType(this.context, sb.toString());
    }

    public void onReceiveToken(final Context context, final PushType pushType, final String token) {
        onReceiveToken(context, pushType, token, null);
    }

    public void onReceiveToken(final Context context, final PushType pushType, final String token, String area) {
        onReceiveToken(context, pushType, token, area, false);
    }

    public void onReceiveToken(final Context context, final PushType pushType, final String token, final String area, final boolean internal) {
        this.workHandler.post(new Runnable() { // from class: io.rong.push.PushManager.2
            @Override // java.lang.Runnable
            public void run() {
                RLog.d(PushManager.TAG, "onReceiveToken. " + pushType.getName() + ",token:" + token);
                if (TextUtils.isEmpty(token)) {
                    RLog.d(PushManager.TAG, "token is null");
                    return;
                }
                FwLog.info(FwLog.LogTag.L_PUSH_CONFIG_REGISTER_R, FwLog.param(TtmlNode.ATTR_ID, Long.valueOf(PushManager.this.configId)).add(PushConst.PUSH_TYPE, pushType.getName()).add("token", token));
                if (context == null) {
                    FwLog.info(FwLog.LogTag.L_PUSH_CONFIG_S, FwLog.param("info", "ignore because module not init!").add(TtmlNode.ATTR_ID, Long.valueOf(PushManager.this.configId)));
                    return;
                }
                PushEventListener pushEventListener = RongPushClient.getPushEventListener();
                if (pushEventListener != null) {
                    pushEventListener.onTokenReceived(pushType, token);
                }
                if (PushManager.this.mConfigCenter == null) {
                    PushManager.this.mConfigCenter = new PushConfigCenter();
                }
                if (PushManager.this.mConfigCenter.isNeedReportToken(context, pushType, token)) {
                    RLog.d(PushManager.TAG, "onReceiveToken token change");
                    if (PushManager.this.mPushRequestManager == null) {
                        if (PushManager.this.pushConfig == null) {
                            PushManager.this.pushConfig = PushCacheHelper.getInstance().getPushConfig(context);
                        }
                        if (PushManager.this.pushConfig == null) {
                            FwLog.info(FwLog.LogTag.L_PUSH_CONFIG_S, FwLog.param(TtmlNode.ATTR_ID, Long.valueOf(PushManager.this.configId)).add(PushConst.PUSH_TYPE, pushType.getName()).add("token", token).add("info", "no pushConfig, return directly!"));
                            return;
                        } else {
                            PushManager.this.mPushRequestManager = new PushRequestManager(context, PushManager.this.pushConfig);
                        }
                    }
                    PushManager.this.reportToken(pushType, PushCacheHelper.getInstance().getToken(context), area);
                    return;
                }
                FwLog.info(FwLog.LogTag.L_PUSH_CONFIG_S, FwLog.param(TtmlNode.ATTR_ID, Long.valueOf(PushManager.this.configId)).add(PushConst.PUSH_TYPE, pushType.getName()).add("token", token).add("info", "onReceiveToken not need report,config done"));
                RLog.d(PushManager.TAG, "onReceiveToken not need report,config done");
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void reportToken(final PushType pushType, final List<TokenBean> tokenList, String area) {
        this.mPushRequestManager.reportToken(tokenList, area, new PushRequestManager.ISetPushTokenResultCallback() { // from class: io.rong.push.PushManager.3
            @Override // io.rong.push.pushconfig.PushRequestManager.ISetPushTokenResultCallback
            public void onSuccess(PushType serverPushType, String pushToken, String message, Map<String, String> failMap) {
                FwLog.info(FwLog.LogTag.L_PUSH_CONFIG_REPORT_TOKEN_R, FwLog.param(TtmlNode.ATTR_ID, Long.valueOf(PushManager.this.configId)).add("reportPushType", pushType).add("serverPushType", serverPushType.getName()).add("token", pushToken).add("info", "report token success"));
                PushManager pushManager = PushManager.this;
                pushManager.onSuccessResponse(pushManager.context, serverPushType, tokenList, failMap);
            }

            @Override // io.rong.push.pushconfig.PushRequestManager.ISetPushTokenResultCallback
            public void onError(PushErrorCode code, String errorInfo) {
                FwLog.info(FwLog.LogTag.L_PUSH_CONFIG_REPORT_TOKEN_R, FwLog.param(TtmlNode.ATTR_ID, Long.valueOf(PushManager.this.configId)).add("reportPushType", pushType).add("code", Integer.valueOf(code.getCode())).add("info", errorInfo));
                RLog.e(PushManager.TAG, "error when config push. Will reConfig when network changed!");
                PushManager pushManager = PushManager.this;
                pushManager.registerConfigReceiver(pushManager.context);
            }

            @Override // io.rong.push.pushconfig.PushRequestManager.ISetPushTokenResultCallback
            public void onFail(PushType pushType2, PushErrorCode code) {
                RLog.e(PushManager.TAG, "Failed to config push. type:" + pushType2 + "; errorCode:" + code);
                PushManager pushManager = PushManager.this;
                pushManager.onErrorResponse(pushManager.context, pushType2, PushConst.PUSH_ACTION_REPORT_TOKEN, code.getCode());
            }
        }, this.configId);
    }

    public void onSuccessResponse(final Context context, final PushType pushType, List<TokenBean> tokenList, Map<String, String> failMap) {
        RLog.d(TAG, "Success to config push: " + pushType.getName());
        PushCacheHelper.getInstance().saveToken(context, PushConfigCenter.updateTokenBeanReport(tokenList, failMap));
        finishConfig(context, pushType.getName());
        this.mPushRequestManager = null;
        if (pushType.equals(PushType.RONG)) {
            registerRong(context, PushType.RONG);
            return;
        }
        String registerType = PushCacheHelper.getInstance().getRegisterType(context);
        if (TextUtils.isEmpty(registerType) || !registerType.contains(PushType.RONG.getName())) {
            return;
        }
        RongPushClient.stopRongPushService(context);
    }

    private void finishConfig(Context context, String pushType) {
        PushCacheHelper.getInstance().savePushConfigInfo(context, pushType);
        PushCacheHelper.getInstance().savePushDomain(context, this.pushConfig.getPushDomain());
        try {
            PushConfigReceiver pushConfigReceiver = this.pushConfigReceiver;
            if (pushConfigReceiver != null) {
                context.unregisterReceiver(pushConfigReceiver);
            }
        } catch (Exception e) {
            RLog.i(TAG, e.getMessage());
        }
        if (TextUtils.isEmpty(pushType) || pushType.equals(PushType.RONG.getName())) {
            return;
        }
        PushUtils.setComponentStateDisabled(context, PushReceiver.class);
    }

    /* renamed from: onNetworkChangeEvent, reason: merged with bridge method [inline-methods] */
    public void m430lambda$onNetworkChangeEvent$0$iorongpushPushManager(final Context context) {
        if (ExecutorFactory.isMainThread()) {
            this.workHandler.post(new Runnable() { // from class: io.rong.push.PushManager$$ExternalSyntheticLambda0
                @Override // java.lang.Runnable
                public final void run() {
                    this.f$0.m430lambda$onNetworkChangeEvent$0$iorongpushPushManager(context);
                }
            });
            return;
        }
        if (PushCacheHelper.getInstance().isConfigDone(context)) {
            RLog.d(TAG, "Config finished. Ignore this event. ");
            return;
        }
        FwLog.info(FwLog.LogTag.L_PUSH_CONFIG_S, FwLog.param(TtmlNode.ATTR_ID, Long.valueOf(this.configId)).add("info", "NetWorkChange  reConfig"));
        if (this.pushConfig == null) {
            this.pushConfig = PushCacheHelper.getInstance().getPushConfig(context);
        }
        PushConfig pushConfig = this.pushConfig;
        if (pushConfig == null) {
            FwLog.info(FwLog.LogTag.L_PUSH_CONFIG_S, FwLog.param(TtmlNode.ATTR_ID, Long.valueOf(this.configId)).add("info", "no pushConfig, return directly!"));
        } else {
            register(this.mConfigCenter.getPreferPushType(context, pushConfig));
        }
    }

    public void registerRong(Context context, PushType pushType) {
        IPush pushProcessorByType;
        RLog.d(TAG, "register. type:" + pushType);
        if (PushType.RONG != pushType) {
            return;
        }
        String registerType = PushCacheHelper.getInstance().getRegisterType(context);
        if ((TextUtils.isEmpty(registerType) || !registerType.contains(PushType.RONG.getName())) && (pushProcessorByType = PushFactory.getPushProcessorByType(pushType)) != null) {
            pushProcessorByType.register(context, this.pushConfig, this.configId);
        }
    }

    public void onErrorResponse(Context context, PushType pushType, String action, long resultCode) {
        String str = TAG;
        RLog.d(str, "onErrorResponse. pushType:" + pushType + "; errorCode:" + resultCode);
        if (PushType.RONG.equals(PushCacheHelper.getInstance().getConfigPushType(context))) {
            registerConfigReceiver(context);
            FwLog.info(FwLog.LogTag.L_PUSH_CONFIG_S, FwLog.param(TtmlNode.ATTR_ID, Long.valueOf(this.configId)).add("code", Long.valueOf(resultCode)).add("info", "config error").add("action", action));
            if (resultCode == PushErrorCode.NOT_REGISTER_IN_ADMIN.getCode()) {
                RLog.e(str, "Please fill in the parameters of " + pushType.getName() + " in your RongCloud Admin.");
            }
            if (resultCode == PushErrorCode.NOT_SUPPORT_BY_OFFICIAL_PUSH.getCode()) {
                registerRong(context, PushType.RONG);
                finishConfig(context, PushType.RONG.getName());
                return;
            }
            Intent intent = new Intent();
            intent.setAction(PushConst.ACTION_THIRD_PARTY_PUSH_STATE);
            intent.putExtra(PushConst.PUSH_TYPE, pushType.getName());
            intent.putExtra("action", action);
            intent.putExtra(PushConst.RESULT_CODE, resultCode);
            intent.setPackage(context.getPackageName());
            context.sendBroadcast(intent);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void registerConfigReceiver(Context context) {
        RLog.d(TAG, "registerConfigReceiver");
        if (this.pushConfigReceiver != null) {
            return;
        }
        this.pushConfigReceiver = new PushConfigReceiver();
        try {
            IntentFilter intentFilter = new IntentFilter();
            intentFilter.addAction("android.net.conn.CONNECTIVITY_CHANGE");
            intentFilter.addAction("android.intent.action.USER_PRESENT");
            SystemUtils.registerReceiverCompat(context, this.pushConfigReceiver, intentFilter);
        } catch (Exception e) {
            RLog.i(TAG, "registerConfigReceiver failed: " + e.getMessage());
        }
    }

    public void onNotificationMessageArrived(Context context, PushType pushType, PushNotificationMessage pushNotificationMessage) {
        RLog.d(TAG, "onNotificationMessageArrived is called. " + pushNotificationMessage.toString());
        if (RongPushClient.getPushEventListener() != null) {
            RongPushClient.getPushEventListener().afterNotificationMessageArrived(context, pushType, pushNotificationMessage);
        } else {
            goDefaultActivity(context, pushType, pushNotificationMessage, PushConst.ACTION_NOTIFICATION_MESSAGE_ARRIVED);
        }
    }

    public void onNotificationMessageClicked(Context context, Intent pushIntent, PushType pushType, PushNotificationMessage pushNotificationMessage) {
        Intent intentCreateIntentFromIntentString;
        if (pushNotificationMessage == null) {
            return;
        }
        String str = TAG;
        RLog.d(str, "onNotificationMessageClicked is called. " + pushNotificationMessage.toString());
        if (!TextUtils.isEmpty(pushNotificationMessage.getPushId())) {
            RongPushClient.recordNotificationEvent(pushNotificationMessage, pushType);
        }
        if (RongPushClient.getPushEventListener() == null || !RongPushClient.getPushEventListener().onNotificationMessageClicked(context, pushType, pushNotificationMessage)) {
            if (TextUtils.isEmpty(pushNotificationMessage.getIntent())) {
                goDefaultActivity(context, pushType, pushNotificationMessage, PushConst.ACTION_NOTIFICATION_MESSAGE_CLICKED);
                return;
            }
            try {
                RLog.d(str, "onNotificationMessageClicked: start Custom activity :" + pushNotificationMessage.getIntent());
                intentCreateIntentFromIntentString = createIntentFromIntentString(pushNotificationMessage.getIntent(), context);
            } catch (URISyntaxException e) {
                RLog.e(TAG, e.getMessage());
                goDefaultActivity(context, pushType, pushNotificationMessage, PushConst.ACTION_NOTIFICATION_MESSAGE_CLICKED);
                intentCreateIntentFromIntentString = null;
            }
            if (intentCreateIntentFromIntentString == null) {
                RLog.e(TAG, "Parse intent failed or No Activity found to handle Intent");
                goDefaultActivity(context, pushType, pushNotificationMessage, PushConst.ACTION_NOTIFICATION_MESSAGE_CLICKED);
                return;
            }
            intentCreateIntentFromIntentString.putExtra(PushConst.PUSH_TYPE, pushType.getName());
            intentCreateIntentFromIntentString.putExtra(PushConst.MESSAGE, pushNotificationMessage);
            if (pushIntent != null) {
                intentCreateIntentFromIntentString.putExtras(pushIntent.getExtras());
            }
            try {
                context.startActivity(intentCreateIntentFromIntentString);
            } catch (Exception e2) {
                RLog.e(TAG, "startActivity Exception " + e2.getMessage());
                goDefaultActivity(context, pushType, pushNotificationMessage, PushConst.ACTION_NOTIFICATION_MESSAGE_CLICKED);
            }
        }
    }

    private Intent createIntentFromIntentString(String intentUri, Context context) throws URISyntaxException {
        Intent fromUri = PushUtils.parseFromUri(intentUri, 1);
        if (fromUri.resolveActivity(context.getPackageManager()) != null) {
            RLog.d(TAG, "intentStr is uri");
            return fromUri;
        }
        Intent intent = new Intent();
        intent.setAction(intentUri);
        intent.setFlags(268435456);
        if (intent.resolveActivity(context.getPackageManager()) != null) {
            RLog.d(TAG, "intentStr is action");
            return intent;
        }
        Intent intent2 = new Intent();
        intent2.setFlags(268435456);
        intent2.setPackage(context.getPackageName());
        intent2.setClassName(context.getPackageName(), intentUri);
        if (intent2.resolveActivity(context.getPackageManager()) == null) {
            return null;
        }
        RLog.d(TAG, "intentStr is activity class");
        return intent2;
    }

    private void goDefaultActivity(Context context, PushType pushType, PushNotificationMessage pushNotificationMessage, String actionNotificationMessageClicked) {
        Intent intent = new Intent();
        intent.setAction(actionNotificationMessageClicked);
        intent.putExtra(PushConst.PUSH_TYPE, pushType.getName());
        intent.putExtra(PushConst.MESSAGE, pushNotificationMessage);
        intent.setPackage(context.getPackageName());
        context.sendBroadcast(intent);
    }

    public void onPushRawData(Context context, PushType pushType, String data) throws JSONException {
        PushNotificationMessage pushNotificationMessageTransformToPushMessage = PushUtils.transformToPushMessage(data);
        if (context == null || pushType == null || pushNotificationMessageTransformToPushMessage == null) {
            RLog.e(TAG, "context, pushType, or pushNotificationMessage is null");
            return;
        }
        Statistics.sharedInstance().uploadPushEvent(context, buildPushDeliveryBean(context, pushType, pushNotificationMessageTransformToPushMessage));
        if (RongPushClient.getPushEventListener() == null || !RongPushClient.getPushEventListener().preNotificationMessageArrived(context, pushType, pushNotificationMessageTransformToPushMessage)) {
            Intent intent = new Intent();
            intent.setAction(PushConst.ACTION_NOTIFICATION_MESSAGE_ARRIVED);
            intent.putExtra(PushConst.PUSH_TYPE, pushType.getName());
            intent.putExtra(PushConst.MESSAGE, pushNotificationMessageTransformToPushMessage);
            intent.addFlags(268435488);
            intent.setPackage(context.getPackageName());
            context.sendBroadcast(intent);
        }
    }

    public void updatePushServerInfoFromToken(String token) {
        if (this.context == null) {
            RLog.e(TAG, "updatePushServerInfoFromToken return:context is null, may not init ");
            return;
        }
        if (TextUtils.isEmpty(token) || !token.contains(NAVI_IN_TOKEN_SPLIT_SYMBOL)) {
            return;
        }
        String[] strArrSplit = token.split(NAVI_IN_TOKEN_SPLIT_SYMBOL);
        if (strArrSplit.length == 2) {
            PushCacheHelper.getInstance().setPushServerInIMToken(this.context, strArrSplit[1]);
        }
    }

    public PushConfig getPushConfig() {
        return this.pushConfig;
    }

    public PushType getServerPushType() {
        return this.serverPushType;
    }

    public long getConfigId() {
        return this.configId;
    }

    private static class SingletonHolder {
        private static PushManager sIns = new PushManager();

        private SingletonHolder() {
        }
    }

    private PushDeliveryBean buildPushDeliveryBean(Context context, PushType pushType, PushNotificationMessage pushNotificationMessage) {
        PushDeliveryBean pushDeliveryBean = new PushDeliveryBean();
        String tokenServer = PushCacheHelper.getInstance().getTokenServer(context);
        String appey = PushCacheHelper.getInstance().getAppey(context);
        pushDeliveryBean.setFromId(pushNotificationMessage.getSenderId());
        pushDeliveryBean.setGroupId(pushNotificationMessage.getTargetId());
        pushDeliveryBean.setReceiverId(pushNotificationMessage.getToId());
        pushDeliveryBean.setConversationType(pushNotificationMessage.getConversationType().getValue());
        pushDeliveryBean.setBusChannel(pushNotificationMessage.getBusChannel());
        pushDeliveryBean.setMsgId(pushNotificationMessage.getPushId());
        pushDeliveryBean.setSourceType(String.valueOf(pushNotificationMessage.getSourceType().ordinal()));
        pushDeliveryBean.setObjectName(pushNotificationMessage.getObjectName());
        pushDeliveryBean.setPid(pushNotificationMessage.getPid());
        pushDeliveryBean.setSdkVersion(RongCoreClient.getVersion());
        pushDeliveryBean.setOsName(DeviceUtils.getDeviceManufacturer());
        pushDeliveryBean.setDeviceId(DeviceUtils.getDeviceId(context));
        pushDeliveryBean.setPushType(pushType.getName());
        pushDeliveryBean.setAppKey(appey);
        pushDeliveryBean.setTokenServer(tokenServer);
        pushDeliveryBean.setDeliveryTime(System.currentTimeMillis());
        pushDeliveryBean.setVoip(pushNotificationMessage.getVoip());
        return pushDeliveryBean;
    }
}
