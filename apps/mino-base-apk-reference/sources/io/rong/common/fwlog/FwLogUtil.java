package io.rong.common.fwlog;

import android.content.Context;
import android.os.RemoteException;
import io.rong.imlib.model.SubscribeEventRequest;
import io.rong.imlib.model.UserProfile;

/* loaded from: classes2.dex */
public class FwLogUtil {
    public static void handleRuntimeException(RuntimeException e, Context context) {
        throw e;
    }

    public static void handleRemoteException(RemoteException e, Context context) {
        e.printStackTrace();
    }

    public static String print(SubscribeEventRequest model) {
        return model == null ? "" : "type=" + model.getSubscribeType() + "expiry=" + model.getExpiry() + "userIds=" + model.getUserIds();
    }

    public static String print(UserProfile model) {
        if (model == null) {
            return "";
        }
        return ("userId=" + model.getUserId() + ",name=" + model.getName() + ",portraitUri=" + model.getPortraitUri()) + ",extKey=" + (model.getUserExtProfile() != null && !model.getUserExtProfile().isEmpty() ? model.getUserExtProfile().keySet() : "null");
    }
}
