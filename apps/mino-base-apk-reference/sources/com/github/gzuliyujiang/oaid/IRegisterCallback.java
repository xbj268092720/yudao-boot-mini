package com.github.gzuliyujiang.oaid;

/* loaded from: classes.dex */
public interface IRegisterCallback {
    default void onComplete(String str, Exception exc) {
    }

    @Deprecated
    default void onComplete() {
        onComplete("", null);
    }
}
