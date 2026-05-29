package com.alipay.face.api;

import android.content.Context;

/* loaded from: classes.dex */
public class ZIMFacadeBuilder {
    private static ZIMFacade s_instance;

    public static synchronized ZIMFacade create(Context context) {
        if (context == null) {
            throw new RuntimeException("context Can't be null");
        }
        ZIMFacade zIMFacade = s_instance;
        if (zIMFacade == null) {
            s_instance = new ZIMFacade(context);
        } else {
            zIMFacade.updateContext(context);
        }
        return s_instance;
    }
}
