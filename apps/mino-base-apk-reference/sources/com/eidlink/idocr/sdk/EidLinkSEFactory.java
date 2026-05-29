package com.eidlink.idocr.sdk;

import com.eidlink.idocr.e.f;
import com.eidlink.idocr.sdk.bean.EidlinkInitParams;
import com.eidlink.idocr.sdk.listener.OnEidInitListener;

/* loaded from: classes.dex */
public class EidLinkSEFactory {
    @Deprecated
    public static EidLinkSE getEidLinkSE(EidlinkInitParams eidlinkInitParams, OnEidInitListener onEidInitListener) {
        return f.d().a(eidlinkInitParams, onEidInitListener);
    }

    public static EidLinkSE getEidLinkSE(EidlinkInitParams eidlinkInitParams) {
        return f.d().a(eidlinkInitParams, (OnEidInitListener) null);
    }
}
