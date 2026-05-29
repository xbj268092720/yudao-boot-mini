package io.rong.push;

import android.content.Context;
import io.rong.push.notification.PushNotificationMessage;
import io.rong.push.pushconfig.PushConfig;
import java.util.List;
import java.util.Map;

/* loaded from: classes3.dex */
public interface PushEventListener {
    void afterNotificationMessageArrived(Context context, PushType pushType, PushNotificationMessage notificationMessage);

    default void onGetTokenError(PushType pushType, long code, String errorMessage) {
    }

    default void onGetTokenServer(boolean isSuccess) {
    }

    boolean onNotificationMessageClicked(Context context, PushType pushType, PushNotificationMessage notificationMessage);

    default void onPreferPushType(List<PushType> preferType) {
    }

    default void onPushConfigInitFinish(PushConfig.Builder pushConfig) {
    }

    default void onStartRegister(List<PushType> preferTypes) {
    }

    default List<TokenBean> onStartTokenReport(List<TokenBean> tokenList) {
        return tokenList;
    }

    void onThirdPartyPushState(PushType pushType, String action, long resultCode);

    void onTokenReceived(PushType pushType, String token);

    void onTokenReportResult(PushType reportType, int code, PushType finalType, String finalToken);

    boolean preNotificationMessageArrived(Context context, PushType pushType, PushNotificationMessage notificationMessage);

    default void onTokenReportResult(PushType reportType, int code, PushType finalType, String finalToken, String message, Map<String, String> failMap) {
        onTokenReportResult(reportType, code, finalType, finalToken, message);
    }

    default void onTokenReportResult(PushType reportType, int code, PushType finalType, String finalToken, String message) {
        onTokenReportResult(reportType, code, finalType, finalToken);
    }
}
