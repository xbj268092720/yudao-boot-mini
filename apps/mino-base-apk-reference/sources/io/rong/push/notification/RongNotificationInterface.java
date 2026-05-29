package io.rong.push.notification;

import android.app.Notification;
import android.app.NotificationChannel;
import android.app.NotificationManager;
import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.drawable.AdaptiveIconDrawable;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.media.RingtoneManager;
import android.net.Uri;
import android.text.TextUtils;
import androidx.media3.common.C;
import io.rong.imlib.common.DeviceUtils;
import io.rong.imlib.thread.IAction;
import io.rong.imlib.thread.SingleThreadPool;
import io.rong.push.PushType;
import io.rong.push.RongPushClient;
import io.rong.push.common.PushCacheHelper;
import io.rong.push.common.PushConst;
import io.rong.push.common.RLog;
import java.lang.reflect.InvocationTargetException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* loaded from: classes3.dex */
public class RongNotificationInterface {
    private static final int NEGLECT_TIME = 3000;
    private static final int PUSH_REQUEST_CODE = 200;
    private static final String TAG = "RongNotificationInterface";
    private static long lastNotificationTimestamp;
    private static Uri mSound;
    private static final Map<String, List<PushNotificationMessage>> messageCache = new ConcurrentHashMap();
    private static boolean recallUpdate = false;

    @Deprecated
    public static void sendNotification(Context context, PushNotificationMessage message) {
        sendNotification(context, message, PushType.RONG, 0);
    }

    public static void sendNotification(final Context context, final PushNotificationMessage message, final PushType pushType, final int left) {
        SingleThreadPool.getInstance().execute(new IAction() { // from class: io.rong.push.notification.RongNotificationInterface$$ExternalSyntheticLambda0
            @Override // io.rong.imlib.thread.IAction
            public final void action() throws IllegalAccessException, Resources.NotFoundException, IllegalArgumentException, InvocationTargetException {
                RongNotificationInterface.sendNotificationBackground(context, message, pushType, left);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Can't wrap try/catch for region: R(15:27|(1:(2:29|(2:152|40)(3:139|35|39))(2:149|41))|42|(2:44|(1:46)(2:47|(1:49)))|50|56|(1:58)|59|(7:64|(1:66)|143|68|72|(1:74)|75)(1:63)|67|143|68|72|(0)|75) */
    /* JADX WARN: Code restructure failed: missing block: B:70:0x019a, code lost:
    
        r0 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:71:0x019b, code lost:
    
        io.rong.push.common.RLog.d(io.rong.push.notification.RongNotificationInterface.TAG, "parse notificationId exception:" + r0.toString());
     */
    /* JADX WARN: Removed duplicated region for block: B:58:0x016e  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x0184  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x018a  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x01b5  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static void sendNotificationBackground(Context context, PushNotificationMessage message, PushType pushType, int left) throws IllegalAccessException, Resources.NotFoundException, IllegalArgumentException, InvocationTargetException {
        String str;
        Integer numValueOf;
        Integer num;
        String str2;
        SoundType soundType;
        String pushContent;
        PendingIntent pendingIntentCreatePendingIntent;
        Notification notificationCreateNotification;
        String string;
        Integer numValueOf2;
        Integer numValueOf3;
        Integer numValueOf4;
        String pushTitle;
        String str3;
        RongPushClient.ConversationType conversationType = message.getConversationType();
        String objectName = message.getObjectName();
        SoundType soundType2 = SoundType.DEFAULT;
        RLog.i(TAG, "sendNotification() messageType: " + message.getConversationType() + " messagePushContent: " + message.getPushContent() + " messageObjectName: " + message.getObjectName());
        if (TextUtils.isEmpty(objectName) || conversationType == null) {
            return;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (jCurrentTimeMillis - lastNotificationTimestamp < 3000) {
            soundType2 = SoundType.SILENT;
        } else {
            lastNotificationTimestamp = jCurrentTimeMillis;
        }
        String defaultChannelId = RongNotificationHelper.getDefaultChannelId();
        String defaultChannelName = RongNotificationHelper.getDefaultChannelName();
        if (conversationType.equals(RongPushClient.ConversationType.SYSTEM) || conversationType.equals(RongPushClient.ConversationType.PUSH_SERVICE)) {
            String pushTitle2 = message.getPushTitle();
            if (TextUtils.isEmpty(pushTitle2)) {
                pushTitle2 = (String) context.getPackageManager().getApplicationLabel(context.getApplicationInfo());
            }
            str = pushTitle2;
            String pushContent2 = message.getPushContent();
            try {
                numValueOf = Integer.valueOf(Integer.parseInt(message.getNotificationId()));
            } catch (Exception e) {
                RLog.d(TAG, "parse notificationId exception:" + e.toString());
                numValueOf = null;
            }
            if (numValueOf == null) {
                numValueOf = Integer.valueOf(RongNotificationHelper.getPushServiceNotificationId());
                message.setNotificationId(numValueOf.toString());
            }
            num = numValueOf;
            str2 = defaultChannelId;
            soundType = soundType2;
            pushContent = pushContent2;
        } else if (objectName.equals("RC:VCInvite") || objectName.equals("RC:VCModifyMem") || objectName.equals("RC:VCHangup")) {
            if (objectName.equals("RC:VCHangup")) {
                removeNotification(context, RongNotificationHelper.getVoipNotificationId());
                return;
            }
            try {
                numValueOf2 = Integer.valueOf(Integer.parseInt(message.getNotificationId()));
            } catch (Exception e2) {
                RLog.d(TAG, "parse notificationId exception:" + e2.toString());
                numValueOf2 = null;
            }
            if (numValueOf2 == null) {
                numValueOf2 = Integer.valueOf(RongNotificationHelper.getVoipNotificationId());
                message.setNotificationId(numValueOf2.toString());
            }
            Integer num2 = numValueOf2;
            SoundType soundType3 = SoundType.VOIP;
            String defaultVoipChannelId = RongNotificationHelper.getDefaultVoipChannelId();
            defaultChannelName = RongNotificationHelper.getDefaultVoipChannelName();
            String pushTitle3 = message.getPushTitle();
            if (TextUtils.isEmpty(pushTitle3) && message.isShowDetail()) {
                pushTitle3 = message.getSenderName();
            } else if (!message.isShowDetail()) {
                pushTitle3 = null;
            }
            soundType = soundType3;
            str2 = defaultVoipChannelId;
            num = num2;
            str = pushTitle3;
            pushContent = message.getPushContent();
        } else {
            Map<String, List<PushNotificationMessage>> map = messageCache;
            List<PushNotificationMessage> list = map.get(message.getTargetId());
            if (list == null) {
                ArrayList arrayList = new ArrayList();
                arrayList.add(message);
                map.put(message.getTargetId(), arrayList);
            } else if (objectName.equals("RC:RcNtf")) {
                int size = list.size() - 1;
                while (true) {
                    if (size < 0) {
                        numValueOf3 = null;
                        break;
                    }
                    if (list.get(size) != null && list.get(size).getPushId() != null && list.get(size).getPushId().equals(message.getPushId())) {
                        try {
                            numValueOf3 = Integer.valueOf(Integer.parseInt(list.get(size).getNotificationId()));
                        } catch (Exception e3) {
                            RLog.d(TAG, "parse notificationId exception:" + e3.toString());
                            numValueOf3 = null;
                        }
                        list.remove(list.get(size));
                        break;
                    }
                    size--;
                }
                if (list.isEmpty()) {
                    Map<String, List<PushNotificationMessage>> map2 = messageCache;
                    if (map2.size() == 1) {
                        list.add(message);
                    } else {
                        map2.remove(message.getTargetId());
                        if (map2.size() == 1) {
                            recallUpdate = true;
                        }
                    }
                }
                numValueOf4 = numValueOf3;
                z = messageCache.size() > 1;
                pushTitle = message.getPushTitle();
                if (!TextUtils.isEmpty(pushTitle) && message.isShowDetail()) {
                    pushTitle = message.getTargetUserName();
                } else {
                    if (message.isShowDetail()) {
                        str3 = null;
                    }
                    numValueOf4 = Integer.valueOf(Integer.parseInt(message.getNotificationId()));
                    String pushContent3 = message.getPushContent();
                    if (numValueOf4 == null) {
                        numValueOf4 = Integer.valueOf(RongNotificationHelper.getNotificationId(message.getPushId()));
                        message.setNotificationId(numValueOf4.toString());
                    }
                    SoundType soundType4 = soundType2;
                    pushContent = pushContent3;
                    str2 = defaultChannelId;
                    soundType = soundType4;
                    String str4 = str3;
                    num = numValueOf4;
                    str = str4;
                }
                str3 = pushTitle;
                numValueOf4 = Integer.valueOf(Integer.parseInt(message.getNotificationId()));
                String pushContent32 = message.getPushContent();
                if (numValueOf4 == null) {
                }
                SoundType soundType42 = soundType2;
                pushContent = pushContent32;
                str2 = defaultChannelId;
                soundType = soundType42;
                String str42 = str3;
                num = numValueOf4;
                str = str42;
            } else {
                if (list.get(list.size() - 1).getObjectName().equals("RC:RcNtf")) {
                    list.remove(list.size() - 1);
                }
                list.add(message);
            }
            numValueOf4 = null;
            if (messageCache.size() > 1) {
            }
            pushTitle = message.getPushTitle();
            if (!TextUtils.isEmpty(pushTitle)) {
                if (message.isShowDetail()) {
                    str3 = pushTitle;
                }
                numValueOf4 = Integer.valueOf(Integer.parseInt(message.getNotificationId()));
                String pushContent322 = message.getPushContent();
                if (numValueOf4 == null) {
                }
                SoundType soundType422 = soundType2;
                pushContent = pushContent322;
                str2 = defaultChannelId;
                soundType = soundType422;
                String str422 = str3;
                num = numValueOf4;
                str = str422;
            }
        }
        if (left > 0) {
            return;
        }
        int iIntValue = num.intValue();
        if (recallUpdate) {
            pendingIntentCreatePendingIntent = updateRecallPendingIntent(context, iIntValue, z);
        } else {
            pendingIntentCreatePendingIntent = createPendingIntent(context, message, pushType, iIntValue, z);
        }
        NotificationManager notificationManager = (NotificationManager) context.getSystemService("notification");
        if (notificationManager == null) {
            return;
        }
        if (DeviceUtils.isBuildVersionFromAndroidO()) {
            String channelId = getChannelId(context, message, str2);
            NotificationChannel notificationChannel = notificationManager.getNotificationChannel(channelId);
            if (notificationChannel == null) {
                try {
                    string = context.getResources().getString(context.getResources().getIdentifier(defaultChannelName, "string", context.getPackageName()));
                } catch (Resources.NotFoundException e4) {
                    e4.printStackTrace();
                    string = null;
                }
                if (!TextUtils.isEmpty(string)) {
                    channelId = string;
                }
                notificationChannel = new NotificationChannel(RongNotificationHelper.getDefaultChannelId(), channelId, 4);
                notificationChannel.enableLights(true);
                notificationChannel.setLightColor(-16711936);
                notificationChannel.setLockscreenVisibility(1);
                notificationChannel.setSound(getSoundByType(soundType), null);
            }
            notificationCreateNotification = createNotification(context, str, pendingIntentCreatePendingIntent, pushContent, soundType, notificationChannel.getId());
            notificationManager.createNotificationChannel(notificationChannel);
        } else {
            notificationCreateNotification = createNotification(context, str, pendingIntentCreatePendingIntent, pushContent, soundType, "");
        }
        if (notificationCreateNotification != null) {
            RLog.i(TAG, "sendNotification() real notify! notificationId: " + num + " notification: " + notificationCreateNotification.toString());
            try {
                notificationManager.notify(num.intValue(), notificationCreateNotification);
            } catch (Exception e5) {
                RLog.i(TAG, "notify for local notification Exception e:" + e5);
            }
        }
    }

    public static void removeNotification(Context context, int notificationId) {
        if (notificationId < 0) {
            return;
        }
        if (notificationId >= RongNotificationHelper.getNotificationId() && notificationId < RongNotificationHelper.getPushServiceNotificationId()) {
            messageCache.clear();
        }
        ((NotificationManager) context.getSystemService("notification")).cancel(notificationId);
    }

    private static PendingIntent updateRecallPendingIntent(Context context, int requestCode, boolean isMulti) {
        PushNotificationMessage pushNotificationMessage = messageCache.values().iterator().next().get(0);
        Intent intent = new Intent(context, (Class<?>) RongBridgeActivity.class);
        intent.putExtra(PushConst.MESSAGE, pushNotificationMessage);
        intent.putExtra(PushConst.IS_MULTI, isMulti);
        intent.setPackage(context.getPackageName());
        intent.addFlags(268435456);
        return PendingIntent.getActivity(context, requestCode, intent, DeviceUtils.isBuildVersionFromAndroidM() ? 201326592 : C.BUFFER_FLAG_FIRST_SAMPLE);
    }

    private static PendingIntent createPendingIntent(Context context, PushNotificationMessage message, PushType pushType, int requestCode, boolean isMulti) {
        Intent intent = new Intent(context, (Class<?>) RongBridgeActivity.class);
        intent.putExtra(PushConst.MESSAGE, message);
        intent.putExtra(PushConst.PUSH_TYPE, pushType.getName());
        intent.putExtra(PushConst.IS_MULTI, isMulti);
        intent.setPackage(context.getPackageName());
        intent.addFlags(268435456);
        return PendingIntent.getActivity(context, requestCode, intent, DeviceUtils.isBuildVersionFromAndroidM() ? 201326592 : C.BUFFER_FLAG_FIRST_SAMPLE);
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x0042  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private static String getChannelId(Context context, PushNotificationMessage message, String defaultChannelId) {
        String channelIdFCM;
        if (DeviceUtils.isBuildVersionFromAndroidO()) {
            PushType configPushType = PushCacheHelper.getInstance().getConfigPushType(context);
            if (PushType.XIAOMI.equals(configPushType)) {
                channelIdFCM = message.getChannelIdMi();
            } else if (PushType.HUAWEI.equals(configPushType)) {
                channelIdFCM = message.getChannelIdHW();
            } else if (PushType.OPPO.equals(configPushType)) {
                channelIdFCM = message.getChannelIdOPPO();
            } else {
                channelIdFCM = PushType.GOOGLE_FCM.equals(configPushType) ? message.getChannelIdFCM() : null;
            }
        }
        return TextUtils.isEmpty(channelIdFCM) ? defaultChannelId : channelIdFCM;
    }

    /* JADX WARN: Removed duplicated region for block: B:41:0x0115  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x013e  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x0164  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static Notification createNotification(Context context, String title, PendingIntent pendingIntent, String content, SoundType soundType, String channelId) throws IllegalAccessException, Resources.NotFoundException, IllegalArgumentException, InvocationTargetException {
        Uri defaultUri;
        int i;
        Bitmap bitmap;
        Notification.Builder builder;
        Uri uri;
        String string = context.getResources().getString(context.getResources().getIdentifier("rc_notification_ticker_text", "string", context.getPackageName()));
        String notificationContent = TextUtils.isEmpty(content) ? getNotificationContent(context) : content;
        if (DeviceUtils.isBuildVersionBelowAndroidH()) {
            try {
                Notification notification = new Notification(context.getApplicationInfo().icon, string, System.currentTimeMillis());
                Notification.class.getMethod("setLatestEventInfo", Context.class, CharSequence.class, CharSequence.class, PendingIntent.class).invoke(notification, context, title, notificationContent, pendingIntent);
                notification.flags |= 16;
                notification.defaults = -1;
                return notification;
            } catch (Exception e) {
                e.printStackTrace();
                return null;
            }
        }
        boolean zIsBuildVersionFromAndroidL = DeviceUtils.isBuildVersionFromAndroidL();
        int identifier = context.getResources().getIdentifier("notification_small_icon", "drawable", context.getPackageName());
        if (identifier <= 0 || !zIsBuildVersionFromAndroidL) {
            identifier = context.getApplicationInfo().icon;
        }
        if (soundType.equals(SoundType.SILENT)) {
            defaultUri = null;
            i = 4;
        } else if (soundType.equals(SoundType.VOIP)) {
            i = 6;
            defaultUri = RingtoneManager.getDefaultUri(1);
        } else {
            defaultUri = RingtoneManager.getDefaultUri(2);
            i = 1;
        }
        Drawable drawableLoadIcon = context.getApplicationInfo().loadIcon(context.getPackageManager());
        try {
            if (DeviceUtils.isBuildVersionFromAndroidO() && (drawableLoadIcon instanceof AdaptiveIconDrawable)) {
                bitmap = Bitmap.createBitmap(drawableLoadIcon.getIntrinsicWidth(), drawableLoadIcon.getIntrinsicHeight(), Bitmap.Config.ARGB_8888);
                try {
                    Canvas canvas = new Canvas(bitmap);
                    drawableLoadIcon.setBounds(0, 0, canvas.getWidth(), canvas.getHeight());
                    drawableLoadIcon.draw(canvas);
                } catch (Exception e2) {
                    e = e2;
                    e.printStackTrace();
                    builder = new Notification.Builder(context);
                    builder.setLargeIcon(bitmap);
                    if (!soundType.equals(SoundType.SILENT)) {
                    }
                    builder.setSmallIcon(identifier);
                    builder.setTicker(string);
                    builder.setContentTitle(title);
                    builder.setContentText(notificationContent);
                    builder.setContentIntent(pendingIntent);
                    builder.setLights(-16711936, 3000, 3000);
                    builder.setAutoCancel(true);
                    if (DeviceUtils.isBuildVersionFromAndroidO()) {
                    }
                    uri = mSound;
                    if (uri != null) {
                        builder.setSound(defaultUri);
                        builder.setDefaults(i);
                    }
                    Notification notificationBuild = builder.build();
                    notificationBuild.flags |= 16;
                    notificationBuild.flags |= 1;
                    return notificationBuild;
                }
            } else {
                bitmap = ((BitmapDrawable) drawableLoadIcon).getBitmap();
            }
        } catch (Exception e3) {
            e = e3;
            bitmap = null;
        }
        builder = new Notification.Builder(context);
        builder.setLargeIcon(bitmap);
        if (!soundType.equals(SoundType.SILENT)) {
            builder.setVibrate(new long[]{0, 200, 250, 200});
        }
        builder.setSmallIcon(identifier);
        builder.setTicker(string);
        builder.setContentTitle(title);
        builder.setContentText(notificationContent);
        builder.setContentIntent(pendingIntent);
        builder.setLights(-16711936, 3000, 3000);
        builder.setAutoCancel(true);
        if (DeviceUtils.isBuildVersionFromAndroidO()) {
            if (!TextUtils.isEmpty(channelId)) {
                builder.setChannelId(channelId);
            } else {
                builder.setChannelId("rc_notification_id");
            }
        }
        uri = mSound;
        if (uri != null || TextUtils.isEmpty(uri.toString())) {
            builder.setSound(defaultUri);
            builder.setDefaults(i);
        } else {
            builder.setSound(mSound);
        }
        Notification notificationBuild2 = builder.build();
        notificationBuild2.flags |= 16;
        notificationBuild2.flags |= 1;
        return notificationBuild2;
    }

    private static Uri getSoundByType(SoundType type) {
        if (type.equals(SoundType.VOIP)) {
            return RingtoneManager.getDefaultUri(1);
        }
        return RingtoneManager.getDefaultUri(2);
    }

    private static String getNotificationContent(Context context) throws Resources.NotFoundException {
        String string = context.getResources().getString(context.getResources().getIdentifier("rc_notification_new_msg", "string", context.getPackageName()));
        String string2 = context.getResources().getString(context.getResources().getIdentifier("rc_notification_new_plural_msg", "string", context.getPackageName()));
        Map<String, List<PushNotificationMessage>> map = messageCache;
        if (map.size() == 1) {
            List<PushNotificationMessage> next = map.values().iterator().next();
            PushNotificationMessage pushNotificationMessage = next.get(0);
            if (next.size() == 1) {
                return pushNotificationMessage.getPushContent();
            }
            if (next.get(next.size() - 1).getObjectName().equals("RC:RcNtf")) {
                return next.get(next.size() - 1).getPushContent();
            }
            return String.format(string, pushNotificationMessage.getTargetUserName(), Integer.valueOf(next.size()));
        }
        Iterator<List<PushNotificationMessage>> it = map.values().iterator();
        int size = 0;
        while (it.hasNext()) {
            size += it.next().size();
        }
        return String.format(string2, Integer.valueOf(messageCache.size()), Integer.valueOf(size));
    }

    public static void removeAllNotification(Context context) {
        messageCache.clear();
        try {
            ((NotificationManager) context.getSystemService("notification")).cancelAll();
        } catch (Exception e) {
            RLog.e(TAG, "removeAllNotification" + e.getMessage());
        }
        RongNotificationHelper.resetNotificationId();
    }

    public static void removeAllPushNotification(Context context) {
        messageCache.clear();
        NotificationManager notificationManager = (NotificationManager) context.getSystemService("notification");
        notificationManager.cancel(RongNotificationHelper.getNotificationId());
        notificationManager.cancel(RongNotificationHelper.getVoipNotificationId());
    }

    public static void removeAllPushServiceNotification(Context context) {
        NotificationManager notificationManager = (NotificationManager) context.getSystemService("notification");
        for (int pushServiceNotificationId = RongNotificationHelper.getPushServiceNotificationId(); pushServiceNotificationId >= 1000; pushServiceNotificationId--) {
            notificationManager.cancel(pushServiceNotificationId);
        }
        RongNotificationHelper.resetPushServiceNotificationId();
    }

    private static String getNotificationTitle(Context context) {
        Map<String, List<PushNotificationMessage>> map = messageCache;
        if (map.size() == 1) {
            return map.values().iterator().next().get(0).getTargetUserName();
        }
        return (String) context.getPackageManager().getApplicationLabel(context.getApplicationInfo());
    }

    /* JADX WARN: Removed duplicated region for block: B:41:0x0115  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x0150  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x016b  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x0185  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static Notification createNotification(Context context, String title, PendingIntent pendingIntent, String content, SoundType soundType, boolean isShowDetail) throws IllegalAccessException, Resources.NotFoundException, IllegalArgumentException, InvocationTargetException {
        Uri defaultUri;
        int i;
        Bitmap bitmap;
        Notification.Builder builder;
        Uri uri;
        String string;
        String string2 = context.getResources().getString(context.getResources().getIdentifier("rc_notification_ticker_text", "string", context.getPackageName()));
        String notificationContent = TextUtils.isEmpty(content) ? getNotificationContent(context) : content;
        if (DeviceUtils.isBuildVersionBelowAndroidH()) {
            try {
                Notification notification = new Notification(context.getApplicationInfo().icon, string2, System.currentTimeMillis());
                Notification.class.getMethod("setLatestEventInfo", Context.class, CharSequence.class, CharSequence.class, PendingIntent.class).invoke(notification, context, title, notificationContent, pendingIntent);
                notification.flags |= 16;
                notification.defaults = -1;
                return notification;
            } catch (Exception e) {
                e.printStackTrace();
                return null;
            }
        }
        boolean zIsBuildVersionFromAndroidL = DeviceUtils.isBuildVersionFromAndroidL();
        int identifier = context.getResources().getIdentifier("notification_small_icon", "drawable", context.getPackageName());
        if (identifier <= 0 || !zIsBuildVersionFromAndroidL) {
            identifier = context.getApplicationInfo().icon;
        }
        if (soundType.equals(SoundType.SILENT)) {
            defaultUri = null;
            i = 4;
        } else if (soundType.equals(SoundType.VOIP)) {
            i = 6;
            defaultUri = RingtoneManager.getDefaultUri(1);
        } else {
            defaultUri = RingtoneManager.getDefaultUri(2);
            i = 1;
        }
        Drawable drawableLoadIcon = context.getApplicationInfo().loadIcon(context.getPackageManager());
        try {
            if (DeviceUtils.isBuildVersionFromAndroidO() && (drawableLoadIcon instanceof AdaptiveIconDrawable)) {
                bitmap = Bitmap.createBitmap(drawableLoadIcon.getIntrinsicWidth(), drawableLoadIcon.getIntrinsicHeight(), Bitmap.Config.ARGB_8888);
                try {
                    Canvas canvas = new Canvas(bitmap);
                    drawableLoadIcon.setBounds(0, 0, canvas.getWidth(), canvas.getHeight());
                    drawableLoadIcon.draw(canvas);
                } catch (Exception e2) {
                    e = e2;
                    e.printStackTrace();
                    builder = new Notification.Builder(context);
                    builder.setLargeIcon(bitmap);
                    if (!soundType.equals(SoundType.SILENT)) {
                    }
                    builder.setSmallIcon(identifier);
                    builder.setTicker(string2);
                    if (!PushCacheHelper.getInstance().getPushContentShowStatus(context)) {
                        builder.setContentTitle(title);
                        builder.setContentText(notificationContent);
                    }
                    builder.setContentIntent(pendingIntent);
                    builder.setLights(-16711936, 3000, 3000);
                    builder.setAutoCancel(true);
                    if (DeviceUtils.isBuildVersionFromAndroidO()) {
                    }
                    uri = mSound;
                    if (uri != null) {
                        builder.setSound(defaultUri);
                        builder.setDefaults(i);
                    }
                    Notification notificationBuild = builder.build();
                    notificationBuild.flags |= 16;
                    notificationBuild.flags |= 1;
                    return notificationBuild;
                }
            } else {
                bitmap = ((BitmapDrawable) drawableLoadIcon).getBitmap();
            }
        } catch (Exception e3) {
            e = e3;
            bitmap = null;
        }
        builder = new Notification.Builder(context);
        builder.setLargeIcon(bitmap);
        if (!soundType.equals(SoundType.SILENT)) {
            builder.setVibrate(new long[]{0, 200, 250, 200});
        }
        builder.setSmallIcon(identifier);
        builder.setTicker(string2);
        if (!PushCacheHelper.getInstance().getPushContentShowStatus(context) || isShowDetail) {
            builder.setContentTitle(title);
            builder.setContentText(notificationContent);
        } else {
            PackageManager packageManager = context.getPackageManager();
            try {
                string = packageManager.getApplicationLabel(packageManager.getApplicationInfo(context.getPackageName(), 128)).toString();
            } catch (PackageManager.NameNotFoundException unused) {
                string = "";
            }
            builder.setContentTitle(string);
            builder.setContentText(string2);
        }
        builder.setContentIntent(pendingIntent);
        builder.setLights(-16711936, 3000, 3000);
        builder.setAutoCancel(true);
        if (DeviceUtils.isBuildVersionFromAndroidO()) {
            builder.setChannelId("rc_notification_id");
        }
        uri = mSound;
        if (uri != null || TextUtils.isEmpty(uri.toString())) {
            builder.setSound(defaultUri);
            builder.setDefaults(i);
        } else {
            builder.setSound(mSound);
        }
        Notification notificationBuild2 = builder.build();
        notificationBuild2.flags |= 16;
        notificationBuild2.flags |= 1;
        return notificationBuild2;
    }

    public static void setNotificationSound(Uri uri) {
        mSound = uri;
    }

    public enum SoundType {
        DEFAULT(0),
        SILENT(1),
        VOIP(2);

        int value;

        SoundType(int v) {
            this.value = v;
        }
    }
}
