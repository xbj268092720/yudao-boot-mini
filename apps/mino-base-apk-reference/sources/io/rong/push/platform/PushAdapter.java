package io.rong.push.platform;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.text.TextUtils;
import io.rong.push.PushManager;
import io.rong.push.PushType;
import io.rong.push.common.PushCacheHelper;
import io.rong.push.common.PushConst;
import io.rong.push.common.RLog;
import io.rong.push.core.PushUtils;
import io.rong.push.notification.PushNotificationMessage;
import org.json.JSONException;

/* loaded from: classes3.dex */
public enum PushAdapter {
    DefaultAdapter,
    VivoAdapter { // from class: io.rong.push.platform.PushAdapter.1
        @Override // io.rong.push.platform.PushAdapter
        public void handlePushIntent(Context context, Intent intent) {
            super.handlePushIntent(context, intent);
            PushNotificationMessage pushNotificationMessageTransformVivo = PushUtils.transformVivo(intent);
            if (pushNotificationMessageTransformVivo != null) {
                PushManager.getInstance().onNotificationMessageClicked(context, intent, PushType.VIVO, pushNotificationMessageTransformVivo);
            }
        }
    },
    MeiZuAdapter { // from class: io.rong.push.platform.PushAdapter.2
        @Override // io.rong.push.platform.PushAdapter
        public void handlePushIntent(Context context, Intent intent) {
            super.handlePushIntent(context, intent);
            PushNotificationMessage pushNotificationMessageTransformMeizu = PushUtils.transformMeizu(intent);
            if (pushNotificationMessageTransformMeizu != null) {
                PushManager.getInstance().onNotificationMessageClicked(context, intent, PushType.MEIZU, pushNotificationMessageTransformMeizu);
            } else {
                RLog.d(PushAdapter.TAG, "handlePushIntent: pushNotificationMessage is null");
            }
        }
    },
    XiaomiAdapter { // from class: io.rong.push.platform.PushAdapter.3
        @Override // io.rong.push.platform.PushAdapter
        public void handlePushIntent(Context context, Intent intent) {
            super.handlePushIntent(context, intent);
            PushNotificationMessage pushNotificationMessageTransformXiaomi = PushUtils.transformXiaomi(intent);
            if (pushNotificationMessageTransformXiaomi != null) {
                PushManager.getInstance().onNotificationMessageClicked(context, intent, PushType.XIAOMI, pushNotificationMessageTransformXiaomi);
            }
        }
    },
    HuaWeiAdapter { // from class: io.rong.push.platform.PushAdapter.4
        @Override // io.rong.push.platform.PushAdapter
        public void handlePushIntent(Context context, Intent intent) throws JSONException {
            super.handlePushIntent(context, intent);
            PushNotificationMessage pushNotificationMessageTransformHuaWei = PushUtils.transformHuaWei(intent);
            if (pushNotificationMessageTransformHuaWei != null) {
                PushManager.getInstance().onNotificationMessageClicked(context, intent, PushType.HUAWEI, pushNotificationMessageTransformHuaWei);
            }
        }
    },
    HonorAdapter { // from class: io.rong.push.platform.PushAdapter.5
        @Override // io.rong.push.platform.PushAdapter
        public void handlePushIntent(Context context, Intent intent) throws JSONException {
            super.handlePushIntent(context, intent);
            PushNotificationMessage pushNotificationMessageTransformHonor = PushUtils.transformHonor(intent);
            if (pushNotificationMessageTransformHonor != null) {
                PushManager.getInstance().onNotificationMessageClicked(context, intent, PushType.HONOR, pushNotificationMessageTransformHonor);
            }
        }
    },
    GoogleAdapter { // from class: io.rong.push.platform.PushAdapter.6
        @Override // io.rong.push.platform.PushAdapter
        public void handlePushIntent(Context context, Intent intent) throws JSONException {
            super.handlePushIntent(context, intent);
            Bundle extras = intent.getExtras();
            if (extras == null || extras.get(PushConst.MESSAGE) == null) {
                RLog.d(PushAdapter.TAG, "GoogleAdapter handlePushIntent: message is null");
                return;
            }
            Object obj = extras.get(PushConst.MESSAGE);
            if (obj instanceof String) {
                PushNotificationMessage pushNotificationMessageTransformToPushMessage = PushUtils.transformToPushMessage(obj.toString());
                if (pushNotificationMessageTransformToPushMessage == null || TextUtils.isEmpty(pushNotificationMessageTransformToPushMessage.getIntent())) {
                    return;
                }
                PushManager.getInstance().onNotificationMessageClicked(context, intent, PushType.GOOGLE_FCM, pushNotificationMessageTransformToPushMessage);
                return;
            }
            if (obj instanceof PushNotificationMessage) {
                PushManager.getInstance().onNotificationMessageClicked(context, intent, PushType.GOOGLE_FCM, (PushNotificationMessage) obj);
            }
        }
    },
    OppoAdapter { // from class: io.rong.push.platform.PushAdapter.7
        @Override // io.rong.push.platform.PushAdapter
        public void handlePushIntent(Context context, Intent intent) {
            super.handlePushIntent(context, intent);
            PushNotificationMessage pushNotificationMessageTransformOppo = PushUtils.transformOppo(intent);
            if (pushNotificationMessageTransformOppo != null) {
                PushManager.getInstance().onNotificationMessageClicked(context, intent, PushType.OPPO, pushNotificationMessageTransformOppo);
            }
        }
    },
    RongAdapter { // from class: io.rong.push.platform.PushAdapter.8
        @Override // io.rong.push.platform.PushAdapter
        public void handlePushIntent(Context context, Intent intent) {
            Bundle extras;
            super.handlePushIntent(context, intent);
            if (intent == null || intent.getExtras() == null || (extras = intent.getExtras()) == null) {
                return;
            }
            Object obj = extras.get(PushConst.MESSAGE);
            if (obj instanceof PushNotificationMessage) {
                PushManager.getInstance().onNotificationMessageClicked(context, intent, PushType.RONG, (PushNotificationMessage) obj);
            }
        }
    };

    private static final String TAG = "PushAdapter";
    private static Handler handler;

    public interface Handler {
        boolean handlePushIntent(PushType pushType, Context context, Intent intent);
    }

    public void handlePushIntent(Context context, Intent intent) {
        RLog.v(TAG, "handlePushIntent");
    }

    public static PushType getPushType(Context context) {
        return PushCacheHelper.getInstance().getConfigPushType(context);
    }

    public static PushAdapter getAdapter(Context context) {
        PushAdapter pushAdapter;
        switch (AnonymousClass9.$SwitchMap$io$rong$push$PushType[PushCacheHelper.getInstance().getConfigPushType(context).ordinal()]) {
            case 1:
                pushAdapter = OppoAdapter;
                break;
            case 2:
                pushAdapter = VivoAdapter;
                break;
            case 3:
                pushAdapter = MeiZuAdapter;
                break;
            case 4:
                pushAdapter = HuaWeiAdapter;
                break;
            case 5:
                pushAdapter = HonorAdapter;
                break;
            case 6:
                pushAdapter = XiaomiAdapter;
                break;
            case 7:
            case 8:
                pushAdapter = GoogleAdapter;
                break;
            case 9:
                pushAdapter = RongAdapter;
                break;
            default:
                pushAdapter = DefaultAdapter;
                break;
        }
        RLog.d(TAG, "getAdapter: " + pushAdapter);
        return pushAdapter;
    }

    /* renamed from: io.rong.push.platform.PushAdapter$9, reason: invalid class name */
    static /* synthetic */ class AnonymousClass9 {
        static final /* synthetic */ int[] $SwitchMap$io$rong$push$PushType;

        static {
            int[] iArr = new int[PushType.values().length];
            $SwitchMap$io$rong$push$PushType = iArr;
            try {
                iArr[PushType.OPPO.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                $SwitchMap$io$rong$push$PushType[PushType.VIVO.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                $SwitchMap$io$rong$push$PushType[PushType.MEIZU.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                $SwitchMap$io$rong$push$PushType[PushType.HUAWEI.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                $SwitchMap$io$rong$push$PushType[PushType.HONOR.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                $SwitchMap$io$rong$push$PushType[PushType.XIAOMI.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                $SwitchMap$io$rong$push$PushType[PushType.GOOGLE_FCM.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                $SwitchMap$io$rong$push$PushType[PushType.GOOGLE_GCM.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                $SwitchMap$io$rong$push$PushType[PushType.RONG.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
        }
    }

    public static Handler getHandler() {
        return handler;
    }

    public static void setHandler(Handler handler2) {
        handler = handler2;
    }
}
