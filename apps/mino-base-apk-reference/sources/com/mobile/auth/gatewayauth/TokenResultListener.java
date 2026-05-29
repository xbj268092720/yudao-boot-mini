package com.mobile.auth.gatewayauth;

/* loaded from: classes2.dex */
public interface TokenResultListener {
    void onTokenFailed(String str);

    void onTokenSuccess(String str);
}
