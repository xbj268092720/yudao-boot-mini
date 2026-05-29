package com.alipay.blueshield;

import android.content.Context;

/* loaded from: classes.dex */
public interface ITrustedEngineModule extends ITrustedModule {

    public interface ITrustedEngine {
        <T> T invoke(String str, Class cls, Object... objArr) throws TrustedException;
    }

    ITrustedEngine createEngine(Context context, String str, String str2) throws TrustedException;

    ITrustedEngine createEngine(Context context, String str, String str2, int i) throws TrustedException;

    boolean destroyEngine(ITrustedEngine iTrustedEngine) throws TrustedException;
}
