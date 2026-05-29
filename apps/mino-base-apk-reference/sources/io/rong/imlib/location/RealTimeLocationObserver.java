package io.rong.imlib.location;

import io.rong.imlib.location.RealTimeLocationConstant;

/* loaded from: classes.dex */
public interface RealTimeLocationObserver {
    void onError(RealTimeLocationConstant.RealTimeLocationErrorCode errorCode);

    void onParticipantsJoin(String userId);

    void onParticipantsQuit(String userId);

    @Deprecated
    void onReceiveLocation(double latitude, double longitude, String userId);

    void onReceiveLocationWithType(double latitude, double longitude, RealTimeLocationType type, String userId);

    void onStatusChange(RealTimeLocationConstant.RealTimeLocationStatus status);
}
