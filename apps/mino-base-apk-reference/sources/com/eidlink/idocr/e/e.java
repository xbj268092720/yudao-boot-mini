package com.eidlink.idocr.e;

import com.eidlink.idocr.sdk.bean.BusinessDataBean;
import com.eidlink.idocr.sdk.bean.TravelFirstBean;

/* compiled from: TravelHttp.java */
/* loaded from: classes.dex */
public class e {
    public static void a(TravelFirstBean travelFirstBean, b bVar) {
        b0.a("-----旅行证件首条firstData------" + travelFirstBean.toString(), b0.c);
        new d("https://" + s.L + ":" + s.N + "/idocr-iams/readCard/firstData", travelFirstBean.toString(), bVar).start();
    }

    public static void a(BusinessDataBean businessDataBean, b bVar) {
        new d("https://" + s.L + ":" + s.N + "/idocr-iams/readCard/businessData", businessDataBean.toString(), bVar).start();
    }
}
