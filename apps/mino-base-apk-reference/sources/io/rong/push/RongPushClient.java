package io.rong.push;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Build;
import android.os.Process;
import android.text.TextUtils;
import androidx.media3.extractor.text.ttml.TtmlNode;
import com.xiaomi.mipush.sdk.MiPushClient;
import io.rong.imlib.RongCoreClient;
import io.rong.imlib.common.RongLibConst;
import io.rong.imlib.filetransfer.sse.SSEManager;
import io.rong.imlib.model.InitOption;
import io.rong.imlib.statistics.Statistics;
import io.rong.push.common.PushCacheHelper;
import io.rong.push.common.PushConst;
import io.rong.push.common.RLog;
import io.rong.push.core.PushUtils;
import io.rong.push.notification.PushNotificationMessage;
import io.rong.push.notification.RongNotificationInterface;
import io.rong.push.platform.IPush;
import io.rong.push.pushconfig.PushConfig;
import io.rong.push.pushconfig.PushFactory;
import io.rong.push.rongpush.PushReceiver;
import io.rong.push.rongpush.PushService;
import java.util.ArrayList;
import java.util.HashMap;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes3.dex */
public class RongPushClient {
    private static final String TAG = "RongPushClient";
    private static String miAppId;
    private static String miAppKey;
    private static String mzAppId;
    private static String mzAppKey;
    private static PushConfig pushConfig;
    private static final ArrayList<PushType> registeredType = new ArrayList<>();
    private static PushEventListener sPushEventListener;

    @Deprecated
    public static void checkManifest(Context context) {
    }

    public static void recordPushArriveEvent(Context context, PushType pushType, PushNotificationMessage pushNotificationMessage) {
    }

    @Deprecated
    public static void registerGCM(Context context) {
        registeredType.add(PushType.GOOGLE_GCM);
    }

    @Deprecated
    public static void registerFCM(Context context) {
        registeredType.add(PushType.GOOGLE_FCM);
    }

    @Deprecated
    public static void registerMiPush(Context context, String miAppId2, String miAppKey2) {
        if (TextUtils.isEmpty(miAppId2) || TextUtils.isEmpty(miAppKey2)) {
            throw new IllegalArgumentException("Failed registerMiPush. miAppId or miAppKey can't be empty.");
        }
        miAppId = miAppId2;
        miAppKey = miAppKey2;
        registeredType.add(PushType.XIAOMI);
    }

    @Deprecated
    public static void registerHWPush(Context context) {
        registeredType.add(PushType.HUAWEI);
    }

    @Deprecated
    public static void registerMZPush(Context context, String appId, String appKey) {
        if (TextUtils.isEmpty(appId) || TextUtils.isEmpty(appKey)) {
            throw new IllegalArgumentException("Failed registerMZPush. appKey or appId can't be empty.");
        }
        registeredType.add(PushType.MEIZU);
        mzAppId = appId;
        mzAppKey = appKey;
    }

    @Deprecated
    public static void resolveHWPushError(Activity activity, long errorCode) throws IllegalStateException {
        if (activity == null) {
            throw new IllegalStateException("resolve HWPush Error activity is null !");
        }
    }

    public static void resolveHMSCoreUpdate(Activity activity) throws IllegalStateException {
        if (activity == null) {
            throw new IllegalStateException("resolve HWPush Error activity is null !");
        }
        PushType serverPushType = PushManager.getInstance().getServerPushType();
        if (!PushCacheHelper.getInstance().isConfigDone(activity) && serverPushType != null && serverPushType.getName().equals(PushType.HUAWEI.getName())) {
            IPush pushProcessorByType = PushFactory.getPushProcessorByType(PushType.HUAWEI);
            long jCurrentTimeMillis = System.currentTimeMillis();
            if (pushProcessorByType != null) {
                pushProcessorByType.register(activity, PushManager.getInstance().getPushConfig(), jCurrentTimeMillis);
                return;
            } else {
                RLog.e(TAG, "no register HWPush");
                return;
            }
        }
        RLog.i(TAG, "current pushType is " + serverPushType);
    }

    public static void setPushConfig(PushConfig config) {
        pushConfig = config;
    }

    public static void init(Context context, String appKey) {
        init(context, appKey, null, true);
    }

    public static void init(Context context, String appKey, final InitOption initOption, boolean isPushEnable) {
        if (!isPushEnable) {
            PushUtils.setComponentStateDisabled(context, PushReceiver.class);
            return;
        }
        String navi = PushUtils.getNavi(initOption);
        PushConfig pushConfig2 = pushConfig;
        if (pushConfig2 == null) {
            ArrayList<PushType> arrayList = registeredType;
            boolean zContains = arrayList.contains(PushType.HUAWEI);
            pushConfig = new PushConfig.Builder().enableHWPush(zContains).enableMiPush(miAppId, miAppKey).enableMeiZuPush(mzAppId, mzAppKey).enableFCM(arrayList.contains(PushType.GOOGLE_FCM)).enableGCM(arrayList.contains(PushType.GOOGLE_GCM)).setAppKey(appKey).setPushNaviAddress(navi).build();
        } else {
            pushConfig2.setPushNaviAddress(navi);
            pushConfig.setAppKey(appKey);
        }
        PushManager.getInstance().init(context, pushConfig);
    }

    public static void setPushEventListener(PushEventListener listener) {
        sPushEventListener = listener;
    }

    public static PushEventListener getPushEventListener() {
        return sPushEventListener;
    }

    public static void stopService(Context context) {
        try {
            if (!PushCacheHelper.getInstance().getConfigPushType(context).equals(PushType.HUAWEI) && PushCacheHelper.getInstance().getConfigPushType(context).equals(PushType.XIAOMI)) {
                MiPushClient.unregisterPush(context);
            }
        } catch (Exception e) {
            e.printStackTrace();
            RLog.e(TAG, "stopService throw exception: " + e.getMessage());
        }
        stopRongPushService(context);
    }

    public static void stopRongPushService(Context context) {
        PushUtils.setComponentStateDisabled(context, PushReceiver.class);
        Intent intent = new Intent(context, (Class<?>) PushService.class);
        intent.putExtra(PushConst.MAIN_PID, Process.myPid());
        intent.setAction(PushConst.ACTION_UNINIT_PUSH);
        PushService.enqueueWork(context, intent);
    }

    public static void redirected(Context context) {
        if (TextUtils.isEmpty(PushCacheHelper.getInstance().getConfigPushType(context).getName())) {
            Intent intent = new Intent(context, (Class<?>) PushService.class);
            intent.setAction(PushConst.ACTION_REDIRECT);
            PushService.enqueueWork(context, intent);
        }
    }

    public static void clearAllNotifications(Context context) {
        RLog.i(TAG, "clearAllNotifications");
        if (PushCacheHelper.getInstance().getConfigPushType(context).equals(PushType.XIAOMI)) {
            MiPushClient.clearNotification(context);
        }
        RongNotificationInterface.removeAllNotification(context);
    }

    public static PushType getCurrentPushType(Context context) {
        if (PushCacheHelper.getInstance().isConfigDone(context)) {
            return PushCacheHelper.getInstance().getConfigPushType(context);
        }
        return PushType.UNKNOWN;
    }

    public static void clearAllPushNotifications(Context context) {
        RLog.i(TAG, "clearAllPushNotifications");
        if (PushCacheHelper.getInstance().getConfigPushType(context).equals(PushType.XIAOMI)) {
            MiPushClient.clearNotification(context);
        }
        RongNotificationInterface.removeAllPushNotification(context);
    }

    public static void clearAllPushServiceNotifications(Context context) {
        if (PushCacheHelper.getInstance().getConfigPushType(context).equals(PushType.XIAOMI)) {
            MiPushClient.clearNotification(context);
        }
        RongNotificationInterface.removeAllPushServiceNotification(context);
    }

    public static void clearNotificationById(Context context, int notificationId) {
        if (PushCacheHelper.getInstance().getConfigPushType(context).equals(PushType.XIAOMI)) {
            MiPushClient.clearNotification(context, notificationId);
        }
        RongNotificationInterface.removeNotification(context, notificationId);
    }

    @Deprecated
    public static void recordNotificationEvent(String pushId) {
        HashMap map = new HashMap();
        if (pushId == null || pushId.equals("")) {
            RLog.e(TAG, "pushId can't be null!");
        } else {
            if (!Statistics.sharedInstance().isInitialized()) {
                RLog.e(TAG, "Statistics should be initialized firstly!");
                return;
            }
            RLog.i(TAG, "recordNotificationEvent");
            map.put(TtmlNode.ATTR_ID, pushId);
            Statistics.sharedInstance().recordEvent("pushEvent", map);
        }
    }

    public static void recordNotificationEvent(PushNotificationMessage pushNotificationMessage, PushType pushType) {
        recordNotificationEvent(pushNotificationMessage.getPushId(), pushNotificationMessage.getToId(), pushNotificationMessage.getPid(), pushNotificationMessage.getObjectName(), pushType, pushNotificationMessage.getSourceType());
    }

    private static void recordNotificationEvent(String pushId, String userId, String pid, String objName, PushType pushType, PushNotificationMessage.PushSourceType type) {
        HashMap map = new HashMap();
        if (!Statistics.sharedInstance().isInitialized()) {
            RLog.e(TAG, "Statistics should be initialized firstly!");
            return;
        }
        RLog.i(TAG, "recordNotificationEvent");
        map.put(TtmlNode.ATTR_ID, pushId);
        map.put("osName", SSEManager.PLATFORM_VALUE);
        map.put("osVersion", String.format("%s|%s", Build.MANUFACTURER, Build.MODEL));
        map.put(SSEManager.SDK_VERSION, RongCoreClient.getVersion());
        if (TextUtils.isEmpty(objName)) {
            objName = "unknown";
        }
        map.put("objectName", objName);
        map.put(PushConst.PUSH_TYPE, pushType.getName());
        if (TextUtils.isEmpty(userId)) {
            userId = "push_targetId";
        }
        map.put("userId", userId);
        map.put("pId", pid);
        map.put("sourceType", Integer.toString(type.ordinal()));
        Statistics.sharedInstance().recordEvent("pushEvent", map);
    }

    public static void recordHWNotificationEvent(Intent intent) {
        if (intent == null) {
            return;
        }
        String stringExtra = intent.getStringExtra("options");
        if (TextUtils.isEmpty(stringExtra)) {
            return;
        }
        try {
            JSONObject jSONObject = new JSONObject(stringExtra);
            if (jSONObject.has("rc")) {
                JSONObject jSONObject2 = new JSONObject(jSONObject.optString("rc"));
                String strOptString = jSONObject2.optString(TtmlNode.ATTR_ID);
                String strOptString2 = jSONObject2.optString("pId");
                if (TextUtils.isEmpty(strOptString)) {
                    RLog.d(TAG, "pushId is empty,recordNotificationEvent is failure");
                    return;
                }
                String strOptString3 = jSONObject2.optString("objectName");
                String strOptString4 = jSONObject2.optString("tId");
                String strOptString5 = jSONObject2.optString("sourceType");
                recordNotificationEvent(strOptString, strOptString4, strOptString2, strOptString3, PushType.HUAWEI, !TextUtils.isEmpty(strOptString5) ? PushNotificationMessage.PushSourceType.values()[Integer.parseInt(strOptString5)] : PushNotificationMessage.PushSourceType.FROM_ADMIN);
            }
        } catch (JSONException e) {
            e.printStackTrace();
        }
    }

    @Deprecated
    public static void stopRongPush(Context context) {
        Intent intent = new Intent(context, (Class<?>) PushService.class);
        intent.setAction(PushConst.ACTION_STOP_PUSH);
        PushService.enqueueWork(context, intent);
    }

    public static void sendNotification(Context context, PushNotificationMessage notificationMessage) {
        String packageName = context.getPackageName();
        if (TextUtils.isEmpty(packageName)) {
            RLog.e(TAG, "package name can't empty!");
            return;
        }
        if (notificationMessage == null) {
            RLog.e(TAG, "notificationMessage  can't be  null!");
            return;
        }
        Intent intent = new Intent();
        intent.setAction(PushConst.ACTION_NOTIFICATION_MESSAGE_ARRIVED);
        intent.setPackage(packageName);
        intent.putExtra(PushConst.PUSH_TYPE, PushType.RONG.getName());
        intent.putExtra(PushConst.MESSAGE, notificationMessage);
        intent.setFlags(32);
        context.sendBroadcast(intent, context.getApplicationInfo().packageName + RongLibConst.RONG_ACCESS_RECEIVER);
    }

    public static void sendNotification(Context context, PushNotificationMessage notificationMessage, int left) {
        String packageName = context.getPackageName();
        if (TextUtils.isEmpty(packageName)) {
            RLog.e(TAG, "package name can't empty!");
            return;
        }
        if (notificationMessage == null) {
            RLog.e(TAG, "notificationMessage  can't be  null!");
            return;
        }
        Intent intent = new Intent();
        intent.setAction(PushConst.ACTION_NOTIFICATION_MESSAGE_ARRIVED);
        intent.setPackage(packageName);
        intent.putExtra(PushConst.PUSH_TYPE, PushType.RONG.getName());
        intent.putExtra(PushConst.MESSAGE, notificationMessage);
        intent.putExtra("left", left);
        intent.setFlags(32);
        context.sendBroadcast(intent, context.getApplicationInfo().packageName + RongLibConst.RONG_ACCESS_RECEIVER);
    }

    public static void setNotifiationSound(Uri uri) {
        RongNotificationInterface.setNotificationSound(uri);
    }

    public static void cancelPushHeartBeat(Context context) {
        Intent intent = new Intent(context, (Class<?>) PushService.class);
        intent.setAction(PushConst.ACTION_CANCEL_PUSH_HEARTBEAT);
        PushService.enqueueWork(context, intent);
    }

    public static void sendPushPing(Context context) {
        Intent intent = new Intent(context, (Class<?>) PushService.class);
        intent.setAction(PushConst.ACTION_CUSTOM_PUSH_HEARTBEAT);
        PushService.enqueueWork(context, intent);
    }

    public enum ConversationType {
        NONE(0, "none"),
        PRIVATE(1, "private"),
        DISCUSSION(2, "discussion"),
        GROUP(3, "group"),
        CHATROOM(4, "chatroom"),
        CUSTOMER_SERVICE(5, "customer_service"),
        SYSTEM(6, "system"),
        APP_PUBLIC_SERVICE(7, "app_public_service"),
        PUBLIC_SERVICE(8, "public_service"),
        PUSH_SERVICE(9, "push_service"),
        ULTRA_GROUP(10, "ULTRA_GROUP"),
        ENCRYPTED(11, "encrypted"),
        RTC_ROOM(12, "rtc_room");

        private String name;
        private int value;

        ConversationType(int value, String name) {
            this.value = value;
            this.name = name;
        }

        public int getValue() {
            return this.value;
        }

        public String getName() {
            return this.name;
        }

        public static ConversationType setValue(int code) {
            for (ConversationType conversationType : values()) {
                if (code == conversationType.getValue()) {
                    return conversationType;
                }
            }
            return NONE;
        }
    }

    public static void updatePushContentShowStatus(Context context, boolean isShow) {
        if (PushCacheHelper.getInstance().getPushContentShowStatus(context) ^ isShow) {
            PushCacheHelper.getInstance().setPushContentShowStatus(context, isShow);
        }
    }
}
