package io.rong.push.notification;

import android.text.TextUtils;
import android.util.LruCache;

/* loaded from: classes3.dex */
public class RongNotificationHelper {
    private static final String DEFAULT_CHANNEL_ID = "rc_notification_id";
    private static final String DEFAULT_CHANNEL_NAME = "rc_notification_channel_name";
    private static final String DEFAULT_VOIP_CHANNEL_ID = "rc_notification_voip_id";
    private static final String DEFAULT_VOIP_CHANNEL_NAME = "rc_notification_voip_channel_name";
    private static final String TAG = "RongNotificationHelper";
    private static final int VOIP_NOTIFICATION_ID = 3000;
    private static final LruCache<String, Integer> NOTIFICATION_ID_CACHE = new LruCache<>(100);
    private static int BASE_NOTIFICATION_ID = 1000;
    private static int PUSH_SERVICE_NOTIFICATION_ID = 2000;

    public static String getDefaultChannelId() {
        return DEFAULT_CHANNEL_ID;
    }

    public static String getDefaultChannelName() {
        return DEFAULT_CHANNEL_NAME;
    }

    public static String getDefaultVoipChannelId() {
        return DEFAULT_VOIP_CHANNEL_ID;
    }

    public static String getDefaultVoipChannelName() {
        return DEFAULT_VOIP_CHANNEL_NAME;
    }

    public static int getVoipNotificationId() {
        return 3000;
    }

    public static synchronized int getNotificationId(String messageUId) {
        if (TextUtils.isEmpty(messageUId)) {
            int i = BASE_NOTIFICATION_ID + 1;
            BASE_NOTIFICATION_ID = i;
            return i;
        }
        LruCache<String, Integer> lruCache = NOTIFICATION_ID_CACHE;
        Integer num = lruCache.get(messageUId);
        if (num != null) {
            return num.intValue();
        }
        int i2 = BASE_NOTIFICATION_ID + 1;
        BASE_NOTIFICATION_ID = i2;
        Integer numValueOf = Integer.valueOf(i2);
        lruCache.put(messageUId, numValueOf);
        return numValueOf.intValue();
    }

    public static synchronized int getNotificationId() {
        return BASE_NOTIFICATION_ID;
    }

    public static int getPushServiceNotificationId() {
        int i = PUSH_SERVICE_NOTIFICATION_ID + 1;
        PUSH_SERVICE_NOTIFICATION_ID = i;
        return i;
    }

    public static synchronized void resetNotificationId() {
        BASE_NOTIFICATION_ID = 1000;
    }

    public static synchronized void resetPushServiceNotificationId() {
        PUSH_SERVICE_NOTIFICATION_ID = 2000;
    }
}
