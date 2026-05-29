package io.rong.push.pushconfig;

import io.rong.push.PushErrorCode;
import java.util.ArrayList;

/* loaded from: classes3.dex */
public interface PushNaviObserver {
    void onError(PushErrorCode errorCode, String errorInfo);

    void onSuccess(ArrayList<String> addressList);
}
