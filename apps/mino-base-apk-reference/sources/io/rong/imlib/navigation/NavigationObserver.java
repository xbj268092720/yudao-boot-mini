package io.rong.imlib.navigation;

/* loaded from: classes3.dex */
public interface NavigationObserver {
    void onError(String userId, int errorCode);

    void onSuccess(String userId);

    void onUpdate(String reason);

    default void onSuccess(String userId, String reason) {
        onSuccess(userId);
    }
}
