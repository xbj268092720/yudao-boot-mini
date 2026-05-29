package com.dtf.face.api;

import android.content.Context;
import com.dtf.face.network.BizRequestProxy;
import com.dtf.face.network.IDTNetWokProxy;

/* loaded from: classes.dex */
public class DTFacadeBuilder {
    private static DTFacade s_instance;

    public static synchronized DTFacade create(Context context) {
        if (context == null) {
            throw new RuntimeException("context Can't be null");
        }
        DTFacade dTFacade = s_instance;
        if (dTFacade == null) {
            s_instance = new DTFacade(context);
        } else {
            dTFacade.updateContext(context);
        }
        return s_instance;
    }

    public static void setNetworkProxy(IDTNetWokProxy iDTNetWokProxy) {
        BizRequestProxy.getInstance().setBizRequest(iDTNetWokProxy);
    }
}
