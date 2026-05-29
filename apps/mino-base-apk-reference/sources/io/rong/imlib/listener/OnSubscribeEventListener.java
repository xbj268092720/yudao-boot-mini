package io.rong.imlib.listener;

import io.rong.imlib.model.SubscribeEvent;
import io.rong.imlib.model.SubscribeInfoEvent;
import java.util.List;

/* loaded from: classes.dex */
public interface OnSubscribeEventListener {
    default void onEventChange(List<SubscribeInfoEvent> subscribeEvents) {
    }

    default void onSubscriptionChangedOnOtherDevices(List<SubscribeEvent> subscribeEvents) {
    }

    @Deprecated
    default void onSubscriptionSyncCompleted() {
    }

    default void onSubscriptionSyncCompleted(SubscribeEvent.SubscribeType type) {
        if (SubscribeEvent.SubscribeType.ONLINE_STATUS == type) {
            onSubscriptionSyncCompleted();
        }
    }
}
