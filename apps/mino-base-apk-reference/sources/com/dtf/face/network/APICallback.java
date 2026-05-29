package com.dtf.face.network;

/* loaded from: classes.dex */
public interface APICallback<T> {
    void onError(String str, String str2, String str3);

    void onSuccess(T t);
}
