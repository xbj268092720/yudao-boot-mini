package com.alipay.alipaysecuritysdk.modules.x;

import com.alipay.alipaysecuritysdk.api.service.MdapService;
import com.alipay.alipaysecuritysdk.api.service.ServiceManager;

/* compiled from: MEvent.java */
/* loaded from: classes.dex */
public class y {
    public static final MdapService a = (MdapService) ServiceManager.getService(ServiceManager.DEFAULT_APP_NAME, ServiceManager.TYPE_SERVICE_MDAP);

    public static void a(String str, String str2, String str3) {
        z.a.i("SEC_SDK-event", "event: " + str + ", " + str2 + ", " + str3 + ", ");
    }
}
