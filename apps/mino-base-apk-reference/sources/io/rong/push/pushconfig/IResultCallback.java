package io.rong.push.pushconfig;

import io.rong.push.PushErrorCode;

/* loaded from: classes3.dex */
public interface IResultCallback<T> {
    void onError(PushErrorCode code);

    void onSuccess(T t);
}
