package com.alipay.alipaysecuritysdk.modules.x;

import android.content.Context;
import com.alipay.alipaysecuritysdk.common.config.GlobalConfig;
import java.io.UnsupportedEncodingException;
import java.net.URL;
import java.net.URLEncoder;

/* compiled from: AgentStub.java */
/* loaded from: classes.dex */
public class e {
    public static String a = "";

    public static void a(Context context, String str, String str2, String str3) {
        if (context == null) {
            return;
        }
        try {
            String strA = r.a(context, str, "agent_switch");
            String str4 = "agent switch = " + strA;
            if (strA != null && !strA.equals("")) {
                a = "https://" + strA + "/postToken.json";
                String packageName = context.getPackageName();
                String str5 = "package name = " + packageName + " , apdidToken = " + str2 + " , clientKey = " + str3;
                String str6 = "agent url = " + a(str, str2, packageName, str3);
                if (h.d(str2)) {
                    h.d(str3);
                }
            }
        } catch (Exception e) {
            z.a.e("SEC_SDK-apdid", e);
        }
    }

    public static String a(String str, String str2, String str3, String str4) throws UnsupportedEncodingException {
        String host;
        try {
            host = new URL(GlobalConfig.getConfiguration(str).gateway).getHost();
        } catch (Exception e) {
            z.a.e("SEC_SDK-apdid", e);
            host = "";
        }
        return a + "?tk=" + URLEncoder.encode(str2, "utf-8") + "&ck=" + URLEncoder.encode(str4, "utf-8") + "&app=" + str3 + "&t=" + System.currentTimeMillis() + "&host=" + host;
    }
}
