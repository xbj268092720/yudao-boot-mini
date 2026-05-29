package com.alipay.apmobilesecuritysdk.d;

import android.content.Context;
import androidx.media3.exoplayer.rtsp.RtpPayloadFormat;
import com.alipay.alipaysecuritysdk.common.config.Constant;
import com.alipay.alipaysecuritysdk.face.APSecFlow;
import com.alipay.apmobilesecuritysdk.e.h;
import java.util.HashMap;
import java.util.Map;

/* loaded from: classes.dex */
public class b {
    public static synchronized Map<String, String> a(Context context, Map<String, String> map) {
        HashMap map2;
        map2 = new HashMap();
        String strA = com.alipay.sdk.m.d0.a.a(map, "tid", "");
        String strA2 = com.alipay.sdk.m.d0.a.a(map, "utdid", "");
        String strA3 = com.alipay.sdk.m.d0.a.a(map, "userId", "");
        String strA4 = com.alipay.sdk.m.d0.a.a(map, APSecFlow.KEY_APP_NAME, "");
        String strA5 = com.alipay.sdk.m.d0.a.a(map, Constant.IN_KEY_APP_KEY, "");
        String strA6 = com.alipay.sdk.m.d0.a.a(map, Constant.IN_KEY_TMX_SESSION_ID, "");
        String strF = h.f(context);
        String strA7 = com.alipay.sdk.m.d0.a.a(map, Constant.IN_KEY_SESSION_ID, "");
        map2.put("AC1", strA);
        map2.put("AC2", strA2);
        map2.put(RtpPayloadFormat.RTP_MEDIA_AC3, "");
        map2.put("AC4", strF);
        map2.put("AC5", strA3);
        map2.put("AC6", strA6);
        map2.put("AC7", com.alipay.apmobilesecuritysdk.c.b.a(context));
        map2.put("AC8", strA4);
        map2.put("AC9", strA5);
        if (com.alipay.sdk.m.d0.a.b(strA7)) {
            map2.put("AC10", strA7);
        }
        return map2;
    }
}
