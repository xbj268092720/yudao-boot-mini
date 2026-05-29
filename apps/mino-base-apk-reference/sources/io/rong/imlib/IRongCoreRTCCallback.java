package io.rong.imlib;

import io.rong.imlib.IRongCoreEnum;
import io.rong.imlib.model.RTCUser;
import java.util.List;
import java.util.Map;

/* loaded from: classes2.dex */
public interface IRongCoreRTCCallback {

    public interface IRTCConfigCallback {
        void onError(IRongCoreEnum.CoreErrorCode coreErrorCode);

        void onSuccess(String config, long version);
    }

    public interface IRTCDataCallback {
        void onError(IRongCoreEnum.CoreErrorCode coreErrorCode);

        void onSuccess(List<RTCUser> rtcUsers);
    }

    public interface IRTCJoinRoomCallback extends IRTCJoinRoomCallbackEx<Object> {
    }

    public interface IRTCJoinRoomCallbackEx<T> {
        void onError(IRongCoreEnum.CoreErrorCode coreErrorCode);

        void onSuccess(List<RTCUser> rtcUsers, T exarams);
    }

    public interface IRtcIODataCallback {
        void onError(IRongCoreEnum.CoreErrorCode coreErrorCode);

        void onSuccess(Map<String, String> data);
    }
}
