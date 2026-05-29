package io.rong.push.pushconfig;

import io.rong.push.PushErrorCode;
import io.rong.push.PushType;

/* loaded from: classes3.dex */
public interface IPushConfigObserver {
    void onError(PushErrorCode code);

    void onFail(PushType pushType, PushErrorCode code);

    void onGetServerInfo();

    void onSuccess(PushType pushType);
}
