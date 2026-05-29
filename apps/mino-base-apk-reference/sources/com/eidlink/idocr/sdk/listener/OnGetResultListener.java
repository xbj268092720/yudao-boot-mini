package com.eidlink.idocr.sdk.listener;

import com.eidlink.idocr.sdk.bean.EidlinkResult;

/* loaded from: classes.dex */
public abstract class OnGetResultListener {
    public void onApdu() {
    }

    public void onCardState(int i) {
    }

    public abstract void onFailed(int i, String str, String str2);

    public void onStart() {
    }

    public abstract void onSuccess(EidlinkResult eidlinkResult);
}
