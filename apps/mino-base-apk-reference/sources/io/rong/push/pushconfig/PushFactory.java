package io.rong.push.pushconfig;

import io.rong.push.PushType;
import io.rong.push.common.RLog;
import io.rong.push.platform.IPush;
import io.rong.push.platform.google.FCMPush;
import io.rong.push.platform.google.GCMPush;
import io.rong.push.platform.hms.HWPush;
import io.rong.push.platform.honor.HonorPush;
import io.rong.push.platform.meizu.MeizuPush;
import io.rong.push.platform.mi.MiPush;
import io.rong.push.platform.oppo.OppoPush;
import io.rong.push.platform.vivo.VivoPush;
import io.rong.push.rongpush.RongPush;
import java.util.concurrent.ConcurrentHashMap;

/* loaded from: classes3.dex */
public class PushFactory {
    private static final String TAG = "PushFactory";
    private static ConcurrentHashMap<PushType, IPush> pushProcessorMap = new ConcurrentHashMap<>();

    public static IPush getPushProcessorByType(PushType pushType) {
        IPush honorPush;
        IPush iPush = pushProcessorMap.get(pushType);
        if (iPush != null) {
            return iPush;
        }
        if (pushType.equals(PushType.GOOGLE_GCM)) {
            honorPush = new GCMPush();
        } else if (pushType.equals(PushType.GOOGLE_FCM)) {
            honorPush = new FCMPush();
        } else if (pushType.equals(PushType.HUAWEI)) {
            honorPush = new HWPush();
        } else if (pushType.equals(PushType.XIAOMI)) {
            honorPush = new MiPush();
        } else if (pushType.equals(PushType.MEIZU)) {
            honorPush = new MeizuPush();
        } else if (pushType.equals(PushType.RONG)) {
            honorPush = new RongPush();
        } else if (pushType.equals(PushType.VIVO)) {
            honorPush = new VivoPush();
        } else if (pushType.equals(PushType.OPPO)) {
            honorPush = new OppoPush();
        } else if (pushType.equals(PushType.HONOR)) {
            honorPush = new HonorPush();
        } else {
            RLog.e(TAG, "unsupported push type!!");
            return null;
        }
        pushProcessorMap.put(pushType, honorPush);
        return honorPush;
    }

    public static void setPushProcessor(PushType pushType, IPush processor) {
        pushProcessorMap.put(pushType, processor);
    }
}
