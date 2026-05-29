package com.alipay.sdk.app;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.net.Uri;
import android.os.Bundle;
import android.os.SystemClock;
import android.text.TextUtils;
import androidx.media3.exoplayer.upstream.CmcdConfiguration;
import androidx.media3.extractor.text.ttml.TtmlNode;
import com.alipay.sdk.R;
import com.alipay.sdk.app.PayResultActivity;
import com.alipay.sdk.app.debug.AlipayDebugOptions;
import com.alipay.sdk.m.o.b;
import com.alipay.sdk.m.u.h;
import com.alipay.sdk.m.w.a;
import com.alipay.sdk.m.y.g;
import com.alipay.sdk.m.y.k;
import com.alipay.sdk.m.y.l;
import com.alipay.sdk.m.y.m;
import com.alipay.sdk.m.y.o;
import com.alipay.sdk.m.y.p;
import com.alipay.sdk.m.y.q;
import com.alipay.sdk.util.H5PayResultModel;
import com.dtf.face.config.IConstValues;
import io.rong.imlib.filetransfer.download.BaseRequest;
import io.rong.imlib.navigation.NavigationConstant;
import java.io.IOException;
import java.io.UnsupportedEncodingException;
import java.lang.ref.WeakReference;
import java.net.URLDecoder;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.regex.Pattern;
import org.json.JSONObject;

/* loaded from: classes.dex */
public class PayTask {
    public static final Object h = k.class;
    public static long i;
    public Activity a;
    public com.alipay.sdk.m.c0.a b;
    public final String c = "wappaygw.alipay.com/service/rest.htm";
    public final String d = "mclient.alipay.com/service/rest.htm";
    public final String e = "mclient.alipay.com/home/exterfaceAssign.htm";
    public final String f = "mclient.alipay.com/cashier/mobilepay.htm";
    public Map<String, e> g = new HashMap();

    public class b implements Runnable {
        public final /* synthetic */ String a;
        public final /* synthetic */ boolean b;
        public final /* synthetic */ H5PayCallback c;

        public b(String str, boolean z, H5PayCallback h5PayCallback) {
            this.a = str;
            this.b = z;
            this.c = h5PayCallback;
        }

        @Override // java.lang.Runnable
        public void run() {
            H5PayResultModel h5PayResultModelH5Pay = PayTask.this.h5Pay(new com.alipay.sdk.m.w.a(PayTask.this.a, this.a, "payInterceptorWithUrl"), this.a, this.b);
            g.d(com.alipay.sdk.m.n.a.B, "inc finished: " + h5PayResultModelH5Pay.getResultCode());
            this.c.onPayResult(h5PayResultModelH5Pay);
        }
    }

    public class c implements k.f {
        public c() {
        }

        @Override // com.alipay.sdk.m.y.k.f
        public void a() {
            PayTask.this.dismissLoading();
        }

        @Override // com.alipay.sdk.m.y.k.f
        public void b() {
        }
    }

    public class d implements Runnable {
        public final /* synthetic */ com.alipay.sdk.m.w.a a;
        public final /* synthetic */ String b;

        public d(com.alipay.sdk.m.w.a aVar, String str) {
            this.a = aVar;
            this.b = str;
        }

        @Override // java.lang.Runnable
        public void run() {
            PayTask.this.b(this.a, this.b);
        }
    }

    public class e {
        public String a;
        public String b;
        public String c;
        public String d;

        public e() {
            this.a = "";
            this.b = "";
            this.c = "";
            this.d = "";
        }

        public String a() {
            return this.c;
        }

        public String b() {
            return this.a;
        }

        public String c() {
            return this.b;
        }

        public String d() {
            return this.d;
        }

        public void a(String str) {
            this.c = str;
        }

        public void b(String str) {
            this.a = str;
        }

        public void c(String str) {
            this.b = str;
        }

        public void d(String str) {
            this.d = str;
        }
    }

    public PayTask(Activity activity) {
        this.a = activity;
        com.alipay.sdk.m.w.b.c().a(this.a);
        this.b = new com.alipay.sdk.m.c0.a(activity, this.a.getString(R.string.alipay_standard_sdk_loading_go_pay));
    }

    public static synchronized boolean fetchSdkConfig(Context context) {
        try {
            com.alipay.sdk.m.w.b.c().a(context);
            long jElapsedRealtime = SystemClock.elapsedRealtime() / 1000;
            if (jElapsedRealtime - i < com.alipay.sdk.m.o.b.i().e()) {
                return false;
            }
            i = jElapsedRealtime;
            com.alipay.sdk.m.o.b.i().a(com.alipay.sdk.m.w.a.f(), context.getApplicationContext(), false, 4);
            return true;
        } catch (Exception e2) {
            g.a(e2);
            return false;
        }
    }

    public final void b(com.alipay.sdk.m.w.a aVar, JSONObject jSONObject) {
        try {
            String strOptString = jSONObject.optString("tid");
            String strOptString2 = jSONObject.optString(com.alipay.sdk.m.x.a.j);
            if (TextUtils.isEmpty(strOptString) || TextUtils.isEmpty(strOptString2)) {
                return;
            }
            com.alipay.sdk.m.x.a.a(com.alipay.sdk.m.w.b.c().b()).a(strOptString, strOptString2);
        } catch (Throwable th) {
            com.alipay.sdk.m.m.a.a(aVar, com.alipay.sdk.m.m.b.l, com.alipay.sdk.m.m.b.P, th);
        }
    }

    public final void c(com.alipay.sdk.m.w.a aVar, String str) {
        if (aVar.a() && com.alipay.sdk.m.o.b.i().i(aVar)) {
            new Thread(new d(aVar, str)).start();
        }
    }

    public void dismissLoading() {
        com.alipay.sdk.m.c0.a aVar = this.b;
        if (aVar != null) {
            aVar.a();
            this.b = null;
        }
    }

    public synchronized String fetchOrderInfoFromH5PayUrl(String str) {
        try {
            if (!TextUtils.isEmpty(str)) {
                String strTrim = str.trim();
                if (strTrim.startsWith("https://wappaygw.alipay.com/service/rest.htm") || strTrim.startsWith("http://wappaygw.alipay.com/service/rest.htm")) {
                    String strTrim2 = strTrim.replaceFirst("(http|https)://wappaygw.alipay.com/service/rest.htm\\?", "").trim();
                    if (!TextUtils.isEmpty(strTrim2)) {
                        return "_input_charset=\"utf-8\"&ordertoken=\"" + q.a("<request_token>", "</request_token>", q.b(strTrim2).get("req_data")) + "\"&pay_channel_id=\"alipay_sdk\"&bizcontext=\"" + a(this.a) + "\"";
                    }
                }
                if (strTrim.startsWith("https://mclient.alipay.com/service/rest.htm") || strTrim.startsWith("http://mclient.alipay.com/service/rest.htm")) {
                    String strTrim3 = strTrim.replaceFirst("(http|https)://mclient.alipay.com/service/rest.htm\\?", "").trim();
                    if (!TextUtils.isEmpty(strTrim3)) {
                        return "_input_charset=\"utf-8\"&ordertoken=\"" + q.a("<request_token>", "</request_token>", q.b(strTrim3).get("req_data")) + "\"&pay_channel_id=\"alipay_sdk\"&bizcontext=\"" + a(this.a) + "\"";
                    }
                }
                if ((strTrim.startsWith("https://mclient.alipay.com/home/exterfaceAssign.htm") || strTrim.startsWith("http://mclient.alipay.com/home/exterfaceAssign.htm")) && ((strTrim.contains("alipay.wap.create.direct.pay.by.user") || strTrim.contains("create_forex_trade_wap")) && !TextUtils.isEmpty(strTrim.replaceFirst("(http|https)://mclient.alipay.com/home/exterfaceAssign.htm\\?", "").trim()))) {
                    JSONObject jSONObject = new JSONObject();
                    jSONObject.put("url", str);
                    jSONObject.put("bizcontext", a(this.a));
                    return com.alipay.sdk.m.w.a.I + jSONObject.toString();
                }
                if (Pattern.compile("^(http|https)://(maliprod\\.alipay\\.com/w/trade_pay\\.do.?|mali\\.alipay\\.com/w/trade_pay\\.do.?|mclient\\.alipay\\.com/w/trade_pay\\.do.?)").matcher(str).find()) {
                    String strA = q.a(NavigationConstant.NAVI_QUERY_SYMBOL, "", str);
                    if (!TextUtils.isEmpty(strA)) {
                        Map<String, String> mapB = q.b(strA);
                        StringBuilder sb = new StringBuilder();
                        if (a(false, true, com.alipay.sdk.m.m.b.B0, sb, mapB, com.alipay.sdk.m.m.b.B0, "alipay_trade_no")) {
                            a(true, false, "pay_phase_id", sb, mapB, "payPhaseId", "pay_phase_id", "out_relation_id");
                            sb.append("&biz_sub_type=\"TRADE\"");
                            sb.append("&biz_type=\"trade\"");
                            String str2 = mapB.get("app_name");
                            if (TextUtils.isEmpty(str2) && !TextUtils.isEmpty(mapB.get(CmcdConfiguration.KEY_CONTENT_ID))) {
                                str2 = "ali1688";
                            } else if (TextUtils.isEmpty(str2) && (!TextUtils.isEmpty(mapB.get(CmcdConfiguration.KEY_SESSION_ID)) || !TextUtils.isEmpty(mapB.get("s_id")))) {
                                str2 = TtmlNode.VERTICAL;
                            }
                            sb.append("&app_name=\"" + str2 + "\"");
                            if (!a(true, true, "extern_token", sb, mapB, "extern_token", CmcdConfiguration.KEY_CONTENT_ID, CmcdConfiguration.KEY_SESSION_ID, "s_id")) {
                                return "";
                            }
                            a(true, false, "appenv", sb, mapB, "appenv");
                            sb.append("&pay_channel_id=\"alipay_sdk\"");
                            e eVar = new e();
                            eVar.b(mapB.get("return_url"));
                            eVar.c(mapB.get("show_url"));
                            eVar.a(mapB.get("pay_order_id"));
                            String str3 = sb.toString() + "&bizcontext=\"" + a(this.a) + "\"";
                            this.g.put(str3, eVar);
                            return str3;
                        }
                    }
                }
                if (!strTrim.startsWith("https://mclient.alipay.com/cashier/mobilepay.htm") && !strTrim.startsWith("http://mclient.alipay.com/cashier/mobilepay.htm") && (!EnvUtils.isSandBox() || !strTrim.contains("mobileclientgw.alipaydev.com/cashier/mobilepay.htm"))) {
                    if (com.alipay.sdk.m.o.b.i().j() && Pattern.compile("^https?://(maliprod\\.alipay\\.com|mali\\.alipay\\.com)/batch_payment\\.do\\?").matcher(strTrim).find()) {
                        Uri uri = Uri.parse(strTrim);
                        String queryParameter = uri.getQueryParameter("return_url");
                        String queryParameter2 = uri.getQueryParameter("show_url");
                        String queryParameter3 = uri.getQueryParameter("pay_order_id");
                        String strA2 = a(uri.getQueryParameter("trade_nos"), uri.getQueryParameter("alipay_trade_no"));
                        String strA3 = a(uri.getQueryParameter("payPhaseId"), uri.getQueryParameter("pay_phase_id"), uri.getQueryParameter("out_relation_id"));
                        String[] strArr = new String[4];
                        strArr[0] = uri.getQueryParameter("app_name");
                        strArr[1] = !TextUtils.isEmpty(uri.getQueryParameter(CmcdConfiguration.KEY_CONTENT_ID)) ? "ali1688" : "";
                        strArr[2] = !TextUtils.isEmpty(uri.getQueryParameter(CmcdConfiguration.KEY_SESSION_ID)) ? TtmlNode.VERTICAL : "";
                        strArr[3] = !TextUtils.isEmpty(uri.getQueryParameter("s_id")) ? TtmlNode.VERTICAL : "";
                        String strA4 = a(strArr);
                        String strA5 = a(uri.getQueryParameter("extern_token"), uri.getQueryParameter(CmcdConfiguration.KEY_CONTENT_ID), uri.getQueryParameter(CmcdConfiguration.KEY_SESSION_ID), uri.getQueryParameter("s_id"));
                        String strA6 = a(uri.getQueryParameter("appenv"));
                        if (!TextUtils.isEmpty(strA2) && !TextUtils.isEmpty(strA4) && !TextUtils.isEmpty(strA5)) {
                            String str4 = String.format("trade_no=\"%s\"&pay_phase_id=\"%s\"&biz_type=\"trade\"&biz_sub_type=\"TRADE\"&app_name=\"%s\"&extern_token=\"%s\"&appenv=\"%s\"&pay_channel_id=\"alipay_sdk\"&bizcontext=\"%s\"", strA2, strA3, strA4, strA5, strA6, a(this.a));
                            e eVar2 = new e();
                            eVar2.b(queryParameter);
                            eVar2.c(queryParameter2);
                            eVar2.a(queryParameter3);
                            eVar2.d(strA2);
                            this.g.put(str4, eVar2);
                            return str4;
                        }
                    }
                }
                String strA7 = a(this.a);
                JSONObject jSONObject2 = new JSONObject();
                jSONObject2.put("url", strTrim);
                jSONObject2.put("bizcontext", strA7);
                return String.format("new_external_info==%s", jSONObject2.toString());
            }
        } catch (Throwable th) {
            g.a(th);
        }
        return "";
    }

    public synchronized String fetchTradeToken() {
        return l.a(new com.alipay.sdk.m.w.a(this.a, "", "fetchTradeToken"), this.a.getApplicationContext());
    }

    public String getVersion() {
        return "15.8.40";
    }

    public synchronized H5PayResultModel h5Pay(com.alipay.sdk.m.w.a aVar, String str, boolean z) {
        H5PayResultModel h5PayResultModel;
        h5PayResultModel = new H5PayResultModel();
        try {
            String[] strArrSplit = a(aVar, str, z).split(l.b);
            HashMap map = new HashMap();
            for (String str2 : strArrSplit) {
                int iIndexOf = str2.indexOf("={");
                if (iIndexOf >= 0) {
                    String strSubstring = str2.substring(0, iIndexOf);
                    map.put(strSubstring, a(str2, strSubstring));
                }
            }
            if (map.containsKey(o.a)) {
                h5PayResultModel.setResultCode(map.get(o.a));
            }
            h5PayResultModel.setReturnUrl(a(str, map));
            if (TextUtils.isEmpty(h5PayResultModel.getReturnUrl())) {
                com.alipay.sdk.m.m.a.b(aVar, com.alipay.sdk.m.m.b.l, com.alipay.sdk.m.m.b.n0, "");
            }
        } catch (Throwable th) {
            com.alipay.sdk.m.m.a.a(aVar, com.alipay.sdk.m.m.b.l, com.alipay.sdk.m.m.b.o0, th);
            g.a(th);
        }
        return h5PayResultModel;
    }

    public synchronized String pay(String str, boolean z) {
        if (com.alipay.sdk.m.y.c.a()) {
            return com.alipay.sdk.m.l.b.b();
        }
        return a(new com.alipay.sdk.m.w.a(this.a, str, "pay"), str, z);
    }

    public synchronized boolean payInterceptorWithUrl(String str, boolean z, H5PayCallback h5PayCallback) {
        String strFetchOrderInfoFromH5PayUrl;
        strFetchOrderInfoFromH5PayUrl = fetchOrderInfoFromH5PayUrl(str);
        if (!TextUtils.isEmpty(strFetchOrderInfoFromH5PayUrl)) {
            g.d(com.alipay.sdk.m.n.a.B, "intercepted: " + strFetchOrderInfoFromH5PayUrl);
            new Thread(new b(strFetchOrderInfoFromH5PayUrl, z, h5PayCallback)).start();
        }
        return !TextUtils.isEmpty(strFetchOrderInfoFromH5PayUrl);
    }

    public synchronized Map<String, String> payV2(String str, boolean z) {
        String strA;
        com.alipay.sdk.m.w.a aVar;
        if (com.alipay.sdk.m.y.c.a()) {
            strA = com.alipay.sdk.m.l.b.b();
            aVar = null;
        } else {
            com.alipay.sdk.m.w.a aVar2 = new com.alipay.sdk.m.w.a(this.a, str, "payV2");
            strA = a(aVar2, str, z);
            aVar = aVar2;
        }
        return o.a(aVar, strA);
    }

    public void showLoading() {
        com.alipay.sdk.m.c0.a aVar = this.b;
        if (aVar != null) {
            aVar.d();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:101:0x0343 A[Catch: all -> 0x0384, DONT_GENERATE, FINALLY_INSNS, TryCatch #2 {, blocks: (B:4:0x000d, B:6:0x0026, B:7:0x0029, B:9:0x003b, B:11:0x004f, B:12:0x0053, B:14:0x0074, B:16:0x007c, B:17:0x007f, B:19:0x0083, B:21:0x008b, B:22:0x0098, B:24:0x00a0, B:28:0x00e1, B:30:0x00eb, B:37:0x0112, B:38:0x0115, B:40:0x011f, B:41:0x012d, B:43:0x017a, B:44:0x0187, B:46:0x019c, B:48:0x01a2, B:81:0x028c, B:52:0x01af, B:82:0x0295, B:56:0x01bc, B:58:0x01c6, B:65:0x01ed, B:66:0x01f0, B:68:0x01fa, B:69:0x0208, B:71:0x0255, B:72:0x0262, B:74:0x0277, B:76:0x027d, B:80:0x0289, B:86:0x02aa, B:88:0x02b4, B:95:0x02db, B:96:0x02de, B:98:0x02e8, B:99:0x02f6, B:101:0x0343, B:102:0x0350, B:104:0x0365, B:106:0x036b, B:111:0x037a, B:110:0x0377, B:112:0x0383, B:13:0x006f, B:32:0x00f7, B:34:0x0108, B:27:0x00b0, B:107:0x0370, B:77:0x0282, B:55:0x01b5, B:90:0x02c0, B:92:0x02d1, B:60:0x01d2, B:62:0x01e3, B:49:0x01a7), top: B:120:0x000d, inners: #0, #1, #3, #4, #5, #6, #7, #8 }] */
    /* JADX WARN: Removed duplicated region for block: B:104:0x0365 A[Catch: all -> 0x0384, DONT_GENERATE, FINALLY_INSNS, TryCatch #2 {, blocks: (B:4:0x000d, B:6:0x0026, B:7:0x0029, B:9:0x003b, B:11:0x004f, B:12:0x0053, B:14:0x0074, B:16:0x007c, B:17:0x007f, B:19:0x0083, B:21:0x008b, B:22:0x0098, B:24:0x00a0, B:28:0x00e1, B:30:0x00eb, B:37:0x0112, B:38:0x0115, B:40:0x011f, B:41:0x012d, B:43:0x017a, B:44:0x0187, B:46:0x019c, B:48:0x01a2, B:81:0x028c, B:52:0x01af, B:82:0x0295, B:56:0x01bc, B:58:0x01c6, B:65:0x01ed, B:66:0x01f0, B:68:0x01fa, B:69:0x0208, B:71:0x0255, B:72:0x0262, B:74:0x0277, B:76:0x027d, B:80:0x0289, B:86:0x02aa, B:88:0x02b4, B:95:0x02db, B:96:0x02de, B:98:0x02e8, B:99:0x02f6, B:101:0x0343, B:102:0x0350, B:104:0x0365, B:106:0x036b, B:111:0x037a, B:110:0x0377, B:112:0x0383, B:13:0x006f, B:32:0x00f7, B:34:0x0108, B:27:0x00b0, B:107:0x0370, B:77:0x0282, B:55:0x01b5, B:90:0x02c0, B:92:0x02d1, B:60:0x01d2, B:62:0x01e3, B:49:0x01a7), top: B:120:0x000d, inners: #0, #1, #3, #4, #5, #6, #7, #8 }] */
    /* JADX WARN: Removed duplicated region for block: B:133:? A[Catch: all -> 0x0384, DONT_GENERATE, FINALLY_INSNS, SYNTHETIC, TRY_LEAVE, TryCatch #2 {, blocks: (B:4:0x000d, B:6:0x0026, B:7:0x0029, B:9:0x003b, B:11:0x004f, B:12:0x0053, B:14:0x0074, B:16:0x007c, B:17:0x007f, B:19:0x0083, B:21:0x008b, B:22:0x0098, B:24:0x00a0, B:28:0x00e1, B:30:0x00eb, B:37:0x0112, B:38:0x0115, B:40:0x011f, B:41:0x012d, B:43:0x017a, B:44:0x0187, B:46:0x019c, B:48:0x01a2, B:81:0x028c, B:52:0x01af, B:82:0x0295, B:56:0x01bc, B:58:0x01c6, B:65:0x01ed, B:66:0x01f0, B:68:0x01fa, B:69:0x0208, B:71:0x0255, B:72:0x0262, B:74:0x0277, B:76:0x027d, B:80:0x0289, B:86:0x02aa, B:88:0x02b4, B:95:0x02db, B:96:0x02de, B:98:0x02e8, B:99:0x02f6, B:101:0x0343, B:102:0x0350, B:104:0x0365, B:106:0x036b, B:111:0x037a, B:110:0x0377, B:112:0x0383, B:13:0x006f, B:32:0x00f7, B:34:0x0108, B:27:0x00b0, B:107:0x0370, B:77:0x0282, B:55:0x01b5, B:90:0x02c0, B:92:0x02d1, B:60:0x01d2, B:62:0x01e3, B:49:0x01a7), top: B:120:0x000d, inners: #0, #1, #3, #4, #5, #6, #7, #8 }] */
    /* JADX WARN: Removed duplicated region for block: B:38:0x0115 A[Catch: all -> 0x0384, TryCatch #2 {, blocks: (B:4:0x000d, B:6:0x0026, B:7:0x0029, B:9:0x003b, B:11:0x004f, B:12:0x0053, B:14:0x0074, B:16:0x007c, B:17:0x007f, B:19:0x0083, B:21:0x008b, B:22:0x0098, B:24:0x00a0, B:28:0x00e1, B:30:0x00eb, B:37:0x0112, B:38:0x0115, B:40:0x011f, B:41:0x012d, B:43:0x017a, B:44:0x0187, B:46:0x019c, B:48:0x01a2, B:81:0x028c, B:52:0x01af, B:82:0x0295, B:56:0x01bc, B:58:0x01c6, B:65:0x01ed, B:66:0x01f0, B:68:0x01fa, B:69:0x0208, B:71:0x0255, B:72:0x0262, B:74:0x0277, B:76:0x027d, B:80:0x0289, B:86:0x02aa, B:88:0x02b4, B:95:0x02db, B:96:0x02de, B:98:0x02e8, B:99:0x02f6, B:101:0x0343, B:102:0x0350, B:104:0x0365, B:106:0x036b, B:111:0x037a, B:110:0x0377, B:112:0x0383, B:13:0x006f, B:32:0x00f7, B:34:0x0108, B:27:0x00b0, B:107:0x0370, B:77:0x0282, B:55:0x01b5, B:90:0x02c0, B:92:0x02d1, B:60:0x01d2, B:62:0x01e3, B:49:0x01a7), top: B:120:0x000d, inners: #0, #1, #3, #4, #5, #6, #7, #8 }] */
    /* JADX WARN: Removed duplicated region for block: B:40:0x011f A[Catch: all -> 0x0384, TryCatch #2 {, blocks: (B:4:0x000d, B:6:0x0026, B:7:0x0029, B:9:0x003b, B:11:0x004f, B:12:0x0053, B:14:0x0074, B:16:0x007c, B:17:0x007f, B:19:0x0083, B:21:0x008b, B:22:0x0098, B:24:0x00a0, B:28:0x00e1, B:30:0x00eb, B:37:0x0112, B:38:0x0115, B:40:0x011f, B:41:0x012d, B:43:0x017a, B:44:0x0187, B:46:0x019c, B:48:0x01a2, B:81:0x028c, B:52:0x01af, B:82:0x0295, B:56:0x01bc, B:58:0x01c6, B:65:0x01ed, B:66:0x01f0, B:68:0x01fa, B:69:0x0208, B:71:0x0255, B:72:0x0262, B:74:0x0277, B:76:0x027d, B:80:0x0289, B:86:0x02aa, B:88:0x02b4, B:95:0x02db, B:96:0x02de, B:98:0x02e8, B:99:0x02f6, B:101:0x0343, B:102:0x0350, B:104:0x0365, B:106:0x036b, B:111:0x037a, B:110:0x0377, B:112:0x0383, B:13:0x006f, B:32:0x00f7, B:34:0x0108, B:27:0x00b0, B:107:0x0370, B:77:0x0282, B:55:0x01b5, B:90:0x02c0, B:92:0x02d1, B:60:0x01d2, B:62:0x01e3, B:49:0x01a7), top: B:120:0x000d, inners: #0, #1, #3, #4, #5, #6, #7, #8 }] */
    /* JADX WARN: Removed duplicated region for block: B:43:0x017a A[Catch: all -> 0x0384, TryCatch #2 {, blocks: (B:4:0x000d, B:6:0x0026, B:7:0x0029, B:9:0x003b, B:11:0x004f, B:12:0x0053, B:14:0x0074, B:16:0x007c, B:17:0x007f, B:19:0x0083, B:21:0x008b, B:22:0x0098, B:24:0x00a0, B:28:0x00e1, B:30:0x00eb, B:37:0x0112, B:38:0x0115, B:40:0x011f, B:41:0x012d, B:43:0x017a, B:44:0x0187, B:46:0x019c, B:48:0x01a2, B:81:0x028c, B:52:0x01af, B:82:0x0295, B:56:0x01bc, B:58:0x01c6, B:65:0x01ed, B:66:0x01f0, B:68:0x01fa, B:69:0x0208, B:71:0x0255, B:72:0x0262, B:74:0x0277, B:76:0x027d, B:80:0x0289, B:86:0x02aa, B:88:0x02b4, B:95:0x02db, B:96:0x02de, B:98:0x02e8, B:99:0x02f6, B:101:0x0343, B:102:0x0350, B:104:0x0365, B:106:0x036b, B:111:0x037a, B:110:0x0377, B:112:0x0383, B:13:0x006f, B:32:0x00f7, B:34:0x0108, B:27:0x00b0, B:107:0x0370, B:77:0x0282, B:55:0x01b5, B:90:0x02c0, B:92:0x02d1, B:60:0x01d2, B:62:0x01e3, B:49:0x01a7), top: B:120:0x000d, inners: #0, #1, #3, #4, #5, #6, #7, #8 }] */
    /* JADX WARN: Removed duplicated region for block: B:66:0x01f0 A[Catch: all -> 0x0384, TryCatch #2 {, blocks: (B:4:0x000d, B:6:0x0026, B:7:0x0029, B:9:0x003b, B:11:0x004f, B:12:0x0053, B:14:0x0074, B:16:0x007c, B:17:0x007f, B:19:0x0083, B:21:0x008b, B:22:0x0098, B:24:0x00a0, B:28:0x00e1, B:30:0x00eb, B:37:0x0112, B:38:0x0115, B:40:0x011f, B:41:0x012d, B:43:0x017a, B:44:0x0187, B:46:0x019c, B:48:0x01a2, B:81:0x028c, B:52:0x01af, B:82:0x0295, B:56:0x01bc, B:58:0x01c6, B:65:0x01ed, B:66:0x01f0, B:68:0x01fa, B:69:0x0208, B:71:0x0255, B:72:0x0262, B:74:0x0277, B:76:0x027d, B:80:0x0289, B:86:0x02aa, B:88:0x02b4, B:95:0x02db, B:96:0x02de, B:98:0x02e8, B:99:0x02f6, B:101:0x0343, B:102:0x0350, B:104:0x0365, B:106:0x036b, B:111:0x037a, B:110:0x0377, B:112:0x0383, B:13:0x006f, B:32:0x00f7, B:34:0x0108, B:27:0x00b0, B:107:0x0370, B:77:0x0282, B:55:0x01b5, B:90:0x02c0, B:92:0x02d1, B:60:0x01d2, B:62:0x01e3, B:49:0x01a7), top: B:120:0x000d, inners: #0, #1, #3, #4, #5, #6, #7, #8 }] */
    /* JADX WARN: Removed duplicated region for block: B:68:0x01fa A[Catch: all -> 0x0384, TryCatch #2 {, blocks: (B:4:0x000d, B:6:0x0026, B:7:0x0029, B:9:0x003b, B:11:0x004f, B:12:0x0053, B:14:0x0074, B:16:0x007c, B:17:0x007f, B:19:0x0083, B:21:0x008b, B:22:0x0098, B:24:0x00a0, B:28:0x00e1, B:30:0x00eb, B:37:0x0112, B:38:0x0115, B:40:0x011f, B:41:0x012d, B:43:0x017a, B:44:0x0187, B:46:0x019c, B:48:0x01a2, B:81:0x028c, B:52:0x01af, B:82:0x0295, B:56:0x01bc, B:58:0x01c6, B:65:0x01ed, B:66:0x01f0, B:68:0x01fa, B:69:0x0208, B:71:0x0255, B:72:0x0262, B:74:0x0277, B:76:0x027d, B:80:0x0289, B:86:0x02aa, B:88:0x02b4, B:95:0x02db, B:96:0x02de, B:98:0x02e8, B:99:0x02f6, B:101:0x0343, B:102:0x0350, B:104:0x0365, B:106:0x036b, B:111:0x037a, B:110:0x0377, B:112:0x0383, B:13:0x006f, B:32:0x00f7, B:34:0x0108, B:27:0x00b0, B:107:0x0370, B:77:0x0282, B:55:0x01b5, B:90:0x02c0, B:92:0x02d1, B:60:0x01d2, B:62:0x01e3, B:49:0x01a7), top: B:120:0x000d, inners: #0, #1, #3, #4, #5, #6, #7, #8 }] */
    /* JADX WARN: Removed duplicated region for block: B:71:0x0255 A[Catch: all -> 0x0384, TryCatch #2 {, blocks: (B:4:0x000d, B:6:0x0026, B:7:0x0029, B:9:0x003b, B:11:0x004f, B:12:0x0053, B:14:0x0074, B:16:0x007c, B:17:0x007f, B:19:0x0083, B:21:0x008b, B:22:0x0098, B:24:0x00a0, B:28:0x00e1, B:30:0x00eb, B:37:0x0112, B:38:0x0115, B:40:0x011f, B:41:0x012d, B:43:0x017a, B:44:0x0187, B:46:0x019c, B:48:0x01a2, B:81:0x028c, B:52:0x01af, B:82:0x0295, B:56:0x01bc, B:58:0x01c6, B:65:0x01ed, B:66:0x01f0, B:68:0x01fa, B:69:0x0208, B:71:0x0255, B:72:0x0262, B:74:0x0277, B:76:0x027d, B:80:0x0289, B:86:0x02aa, B:88:0x02b4, B:95:0x02db, B:96:0x02de, B:98:0x02e8, B:99:0x02f6, B:101:0x0343, B:102:0x0350, B:104:0x0365, B:106:0x036b, B:111:0x037a, B:110:0x0377, B:112:0x0383, B:13:0x006f, B:32:0x00f7, B:34:0x0108, B:27:0x00b0, B:107:0x0370, B:77:0x0282, B:55:0x01b5, B:90:0x02c0, B:92:0x02d1, B:60:0x01d2, B:62:0x01e3, B:49:0x01a7), top: B:120:0x000d, inners: #0, #1, #3, #4, #5, #6, #7, #8 }] */
    /* JADX WARN: Removed duplicated region for block: B:96:0x02de A[Catch: all -> 0x0384, DONT_GENERATE, FINALLY_INSNS, TryCatch #2 {, blocks: (B:4:0x000d, B:6:0x0026, B:7:0x0029, B:9:0x003b, B:11:0x004f, B:12:0x0053, B:14:0x0074, B:16:0x007c, B:17:0x007f, B:19:0x0083, B:21:0x008b, B:22:0x0098, B:24:0x00a0, B:28:0x00e1, B:30:0x00eb, B:37:0x0112, B:38:0x0115, B:40:0x011f, B:41:0x012d, B:43:0x017a, B:44:0x0187, B:46:0x019c, B:48:0x01a2, B:81:0x028c, B:52:0x01af, B:82:0x0295, B:56:0x01bc, B:58:0x01c6, B:65:0x01ed, B:66:0x01f0, B:68:0x01fa, B:69:0x0208, B:71:0x0255, B:72:0x0262, B:74:0x0277, B:76:0x027d, B:80:0x0289, B:86:0x02aa, B:88:0x02b4, B:95:0x02db, B:96:0x02de, B:98:0x02e8, B:99:0x02f6, B:101:0x0343, B:102:0x0350, B:104:0x0365, B:106:0x036b, B:111:0x037a, B:110:0x0377, B:112:0x0383, B:13:0x006f, B:32:0x00f7, B:34:0x0108, B:27:0x00b0, B:107:0x0370, B:77:0x0282, B:55:0x01b5, B:90:0x02c0, B:92:0x02d1, B:60:0x01d2, B:62:0x01e3, B:49:0x01a7), top: B:120:0x000d, inners: #0, #1, #3, #4, #5, #6, #7, #8 }] */
    /* JADX WARN: Removed duplicated region for block: B:98:0x02e8 A[Catch: all -> 0x0384, DONT_GENERATE, FINALLY_INSNS, TryCatch #2 {, blocks: (B:4:0x000d, B:6:0x0026, B:7:0x0029, B:9:0x003b, B:11:0x004f, B:12:0x0053, B:14:0x0074, B:16:0x007c, B:17:0x007f, B:19:0x0083, B:21:0x008b, B:22:0x0098, B:24:0x00a0, B:28:0x00e1, B:30:0x00eb, B:37:0x0112, B:38:0x0115, B:40:0x011f, B:41:0x012d, B:43:0x017a, B:44:0x0187, B:46:0x019c, B:48:0x01a2, B:81:0x028c, B:52:0x01af, B:82:0x0295, B:56:0x01bc, B:58:0x01c6, B:65:0x01ed, B:66:0x01f0, B:68:0x01fa, B:69:0x0208, B:71:0x0255, B:72:0x0262, B:74:0x0277, B:76:0x027d, B:80:0x0289, B:86:0x02aa, B:88:0x02b4, B:95:0x02db, B:96:0x02de, B:98:0x02e8, B:99:0x02f6, B:101:0x0343, B:102:0x0350, B:104:0x0365, B:106:0x036b, B:111:0x037a, B:110:0x0377, B:112:0x0383, B:13:0x006f, B:32:0x00f7, B:34:0x0108, B:27:0x00b0, B:107:0x0370, B:77:0x0282, B:55:0x01b5, B:90:0x02c0, B:92:0x02d1, B:60:0x01d2, B:62:0x01e3, B:49:0x01a7), top: B:120:0x000d, inners: #0, #1, #3, #4, #5, #6, #7, #8 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final synchronized String a(com.alipay.sdk.m.w.a aVar, String str, boolean z) {
        String strA;
        AlipayDebugOptions alipayDebugOptions;
        JSONObject jSONObject;
        String strOptString;
        AlipayDebugOptions alipayDebugOptions2;
        String strOptString2;
        synchronized (this) {
            com.alipay.sdk.m.o.b.i().c(aVar);
            com.alipay.sdk.m.o.b.i().e(aVar);
            com.alipay.sdk.m.o.b.i().g(aVar);
            boolean z2 = AlipayApi.e;
            if (z) {
                showLoading();
            }
            com.alipay.sdk.m.m.a.a(aVar, com.alipay.sdk.m.m.b.l, "isDebugApp", "false");
            if (str.contains("payment_inst=")) {
                String strSubstring = str.substring(str.indexOf("payment_inst=") + 13);
                int iIndexOf = strSubstring.indexOf(38);
                if (iIndexOf > 0) {
                    strSubstring = strSubstring.substring(0, iIndexOf);
                }
                com.alipay.sdk.m.l.a.a(strSubstring.replaceAll("\"", "").toLowerCase(Locale.getDefault()).replaceAll("alipay", ""));
            } else {
                com.alipay.sdk.m.l.a.a("");
            }
            if (str.contains(com.alipay.sdk.m.n.a.x)) {
                com.alipay.sdk.m.n.a.y = true;
            }
            if (com.alipay.sdk.m.n.a.y) {
                if (str.startsWith(com.alipay.sdk.m.n.a.z)) {
                    str = str.substring(str.indexOf(com.alipay.sdk.m.n.a.z) + 53);
                } else if (str.startsWith(com.alipay.sdk.m.n.a.A)) {
                    str = str.substring(str.indexOf(com.alipay.sdk.m.n.a.A) + 52);
                }
            }
            strA = "";
            try {
                g.d(com.alipay.sdk.m.n.a.B, "pay prepared: " + str);
                strA = a(str, aVar);
                g.d(com.alipay.sdk.m.n.a.B, "pay raw result: " + strA);
                l.a(aVar, this.a.getApplicationContext(), strA);
            } catch (Throwable th) {
                try {
                    strA = com.alipay.sdk.m.l.b.a();
                    g.a(th);
                    if (!com.alipay.sdk.m.o.b.i().a(aVar)) {
                        String strB = o.b(strA, o.d);
                        if (!TextUtils.isEmpty(strB)) {
                            try {
                                strOptString = new JSONObject(strB).optString(com.alipay.sdk.m.w.a.E);
                            } catch (Throwable th2) {
                                g.a(th2);
                            }
                            if (!TextUtils.isEmpty(strOptString)) {
                                m.b(aVar, this.a, com.alipay.sdk.m.w.a.H, strOptString);
                                if (com.alipay.sdk.m.o.b.i().h(null)) {
                                    com.alipay.sdk.m.r.b.e().a();
                                    com.alipay.sdk.m.r.b.e().d();
                                }
                                com.alipay.sdk.m.m.a.a(aVar, com.alipay.sdk.m.m.b.l, com.alipay.sdk.m.m.b.V, "" + SystemClock.elapsedRealtime());
                                com.alipay.sdk.m.m.a.a(aVar, com.alipay.sdk.m.m.b.l, com.alipay.sdk.m.m.b.W, o.a(strA, o.a) + "|" + o.a(strA, o.b));
                                if (!com.alipay.sdk.m.o.b.i().t()) {
                                    com.alipay.sdk.m.o.b.i().a(aVar, this.a.getApplicationContext(), false, 3);
                                }
                                dismissLoading();
                                a(aVar);
                                com.alipay.sdk.m.m.a.b(this.a.getApplicationContext(), aVar, str, aVar.d);
                                alipayDebugOptions = AlipayApi.g;
                                if (alipayDebugOptions != null && alipayDebugOptions.getAlipayPayLifeCycle() != null) {
                                    jSONObject = new JSONObject();
                                    try {
                                        jSONObject.put("isHitPreHeatApp", z2);
                                    } catch (Throwable th3) {
                                        g.a(th3);
                                    }
                                }
                            } else {
                                if (com.alipay.sdk.m.o.b.i().h(null)) {
                                }
                                com.alipay.sdk.m.m.a.a(aVar, com.alipay.sdk.m.m.b.l, com.alipay.sdk.m.m.b.V, "" + SystemClock.elapsedRealtime());
                                com.alipay.sdk.m.m.a.a(aVar, com.alipay.sdk.m.m.b.l, com.alipay.sdk.m.m.b.W, o.a(strA, o.a) + "|" + o.a(strA, o.b));
                                if (!com.alipay.sdk.m.o.b.i().t()) {
                                }
                                dismissLoading();
                                a(aVar);
                                com.alipay.sdk.m.m.a.b(this.a.getApplicationContext(), aVar, str, aVar.d);
                                alipayDebugOptions = AlipayApi.g;
                                if (alipayDebugOptions != null) {
                                    jSONObject = new JSONObject();
                                    jSONObject.put("isHitPreHeatApp", z2);
                                }
                            }
                        }
                    }
                } finally {
                }
            }
            if (!com.alipay.sdk.m.o.b.i().a(aVar)) {
                String strB2 = o.b(strA, o.d);
                if (!TextUtils.isEmpty(strB2)) {
                    try {
                        strOptString2 = new JSONObject(strB2).optString(com.alipay.sdk.m.w.a.E);
                    } catch (Throwable th4) {
                        g.a(th4);
                    }
                    if (!TextUtils.isEmpty(strOptString2)) {
                        m.b(aVar, this.a, com.alipay.sdk.m.w.a.H, strOptString2);
                        if (com.alipay.sdk.m.o.b.i().h(null)) {
                            com.alipay.sdk.m.r.b.e().a();
                            com.alipay.sdk.m.r.b.e().d();
                        }
                        com.alipay.sdk.m.m.a.a(aVar, com.alipay.sdk.m.m.b.l, com.alipay.sdk.m.m.b.V, "" + SystemClock.elapsedRealtime());
                        com.alipay.sdk.m.m.a.a(aVar, com.alipay.sdk.m.m.b.l, com.alipay.sdk.m.m.b.W, o.a(strA, o.a) + "|" + o.a(strA, o.b));
                        if (!com.alipay.sdk.m.o.b.i().t()) {
                            com.alipay.sdk.m.o.b.i().a(aVar, this.a.getApplicationContext(), false, 3);
                        }
                        dismissLoading();
                        a(aVar);
                        com.alipay.sdk.m.m.a.b(this.a.getApplicationContext(), aVar, str, aVar.d);
                        alipayDebugOptions2 = AlipayApi.g;
                        if (alipayDebugOptions2 != null && alipayDebugOptions2.getAlipayPayLifeCycle() != null) {
                            jSONObject = new JSONObject();
                            try {
                                jSONObject.put("isHitPreHeatApp", z2);
                            } catch (Throwable th5) {
                                g.a(th5);
                            }
                            AlipayApi.g.getAlipayPayLifeCycle().onPayEnd(jSONObject);
                        }
                    } else {
                        if (com.alipay.sdk.m.o.b.i().h(null)) {
                        }
                        com.alipay.sdk.m.m.a.a(aVar, com.alipay.sdk.m.m.b.l, com.alipay.sdk.m.m.b.V, "" + SystemClock.elapsedRealtime());
                        com.alipay.sdk.m.m.a.a(aVar, com.alipay.sdk.m.m.b.l, com.alipay.sdk.m.m.b.W, o.a(strA, o.a) + "|" + o.a(strA, o.b));
                        if (!com.alipay.sdk.m.o.b.i().t()) {
                        }
                        dismissLoading();
                        a(aVar);
                        com.alipay.sdk.m.m.a.b(this.a.getApplicationContext(), aVar, str, aVar.d);
                        alipayDebugOptions2 = AlipayApi.g;
                        if (alipayDebugOptions2 != null) {
                            jSONObject = new JSONObject();
                            jSONObject.put("isHitPreHeatApp", z2);
                            AlipayApi.g.getAlipayPayLifeCycle().onPayEnd(jSONObject);
                        }
                    }
                }
            }
            g.d(com.alipay.sdk.m.n.a.B, "pay returning: " + strA);
        }
        return strA;
    }

    public final void b(com.alipay.sdk.m.w.a aVar, String str) {
        g.b(com.alipay.sdk.m.n.a.B, "requestPreheatPay");
        com.alipay.sdk.m.m.a.a(aVar, com.alipay.sdk.m.m.b.l, "requestPreheatStart", aVar.g());
        try {
            g.b(com.alipay.sdk.m.n.a.B, "requestPreheatPay respData:" + new h().a(aVar, this.a.getApplicationContext(), str).c());
        } catch (Throwable th) {
            g.a(th);
            com.alipay.sdk.m.m.a.a(aVar, com.alipay.sdk.m.m.b.l, "requestPreheatError", th);
        }
        com.alipay.sdk.m.m.a.a(aVar, com.alipay.sdk.m.m.b.l, "requestPreheatEnd", aVar.g());
    }

    public final void a(com.alipay.sdk.m.w.a aVar) {
        WeakReference<Context> weakReference;
        if (com.alipay.sdk.m.o.b.i().c(null)) {
            return;
        }
        g.d(com.alipay.sdk.m.n.a.B, "unbindRegisterAppService registerAppServiceConnectSuccess=" + AlipayApi.e);
        com.alipay.sdk.m.m.a.a(aVar, com.alipay.sdk.m.m.b.l, "registerApp", "unbindServiceStart");
        if (AlipayApi.d != null && AlipayApi.e && (weakReference = AlipayApi.f) != null && weakReference.get() != null) {
            try {
                AlipayApi.f.get().unbindService(AlipayApi.d);
                com.alipay.sdk.m.m.a.a(aVar, com.alipay.sdk.m.m.b.l, "registerApp", "unbindServiceEnd");
            } catch (Throwable th) {
                g.a(th);
                com.alipay.sdk.m.m.a.a(aVar, "wr", "registerAppUnbindServiceError", th);
            }
        }
        AlipayApi.f = null;
        AlipayApi.e = false;
        AlipayApi.d = null;
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x0053 A[Catch: all -> 0x005d, TryCatch #2 {all -> 0x005d, blocks: (B:11:0x001e, B:13:0x0053, B:14:0x0058), top: B:23:0x001e }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static String a(Context context) throws PackageManager.NameNotFoundException {
        String str;
        String str2;
        PackageInfo packageInfo;
        try {
            packageInfo = context.getPackageManager().getPackageInfo(context.getPackageName(), 0);
            str = packageInfo.versionName;
        } catch (Exception e2) {
            e = e2;
            str = "";
        }
        try {
            str2 = packageInfo.packageName;
        } catch (Exception e3) {
            e = e3;
            g.a(e);
            str2 = "";
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("appkey", com.alipay.sdk.m.n.a.h);
            jSONObject.put(com.alipay.sdk.m.w.a.u, "and_lite");
            jSONObject.put(com.alipay.sdk.m.w.a.v, "h.a.3.8.40");
            jSONObject.put(com.alipay.sdk.m.w.a.w, str2);
            jSONObject.put(com.alipay.sdk.m.w.a.y, str);
            jSONObject.put(com.alipay.sdk.m.w.a.z, System.currentTimeMillis());
            if (!TextUtils.isEmpty("sc")) {
            }
            return jSONObject.toString();
        }
        try {
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put("appkey", com.alipay.sdk.m.n.a.h);
            jSONObject2.put(com.alipay.sdk.m.w.a.u, "and_lite");
            jSONObject2.put(com.alipay.sdk.m.w.a.v, "h.a.3.8.40");
            jSONObject2.put(com.alipay.sdk.m.w.a.w, str2);
            jSONObject2.put(com.alipay.sdk.m.w.a.y, str);
            jSONObject2.put(com.alipay.sdk.m.w.a.z, System.currentTimeMillis());
            if (!TextUtils.isEmpty("sc")) {
                jSONObject2.put("sc", "h5tonative");
            }
            return jSONObject2.toString();
        } catch (Throwable th) {
            g.a(th);
            return "";
        }
    }

    public static final String a(String... strArr) {
        if (strArr == null) {
            return "";
        }
        for (String str : strArr) {
            if (!TextUtils.isEmpty(str)) {
                return str;
            }
        }
        return "";
    }

    public final boolean a(boolean z, boolean z2, String str, StringBuilder sb, Map<String, String> map, String... strArr) {
        String str2;
        int length = strArr.length;
        int i2 = 0;
        while (true) {
            if (i2 >= length) {
                str2 = "";
                break;
            }
            String str3 = strArr[i2];
            if (!TextUtils.isEmpty(map.get(str3))) {
                str2 = map.get(str3);
                break;
            }
            i2++;
        }
        if (TextUtils.isEmpty(str2)) {
            return !z2;
        }
        if (z) {
            sb.append(com.alipay.sdk.m.w.a.p).append(str).append("=\"").append(str2).append("\"");
            return true;
        }
        sb.append(str).append("=\"").append(str2).append("\"");
        return true;
    }

    public final String a(String str, Map<String, String> map) throws UnsupportedEncodingException {
        boolean zEquals = "9000".equals(map.get(o.a));
        String str2 = map.get(o.c);
        e eVarRemove = this.g.remove(str);
        if (map.containsKey("callBackUrl")) {
            return map.get("callBackUrl");
        }
        if (str2.length() > 15) {
            String strA = a(q.a("&callBackUrl=\"", "\"", str2), q.a("&call_back_url=\"", "\"", str2), q.a(com.alipay.sdk.m.n.a.v, "\"", str2), URLDecoder.decode(q.a(com.alipay.sdk.m.n.a.w, com.alipay.sdk.m.w.a.p, str2), "utf-8"), URLDecoder.decode(q.a("&callBackUrl=", com.alipay.sdk.m.w.a.p, str2), "utf-8"), q.a("call_back_url=\"", "\"", str2));
            if (!TextUtils.isEmpty(strA)) {
                return strA;
            }
        }
        if (eVarRemove != null) {
            String strB = zEquals ? eVarRemove.b() : eVarRemove.c();
            if (!TextUtils.isEmpty(strB)) {
                return strB;
            }
        }
        return eVarRemove != null ? com.alipay.sdk.m.o.b.i().s() : "";
    }

    public final String a(String str, String str2) {
        String str3 = str2 + "={";
        return str.substring(str.indexOf(str3) + str3.length(), str.lastIndexOf(l.d));
    }

    public final k.f a() {
        return new c();
    }

    public final String a(String str, com.alipay.sdk.m.w.a aVar) {
        String strA = aVar.a(str);
        g.b(com.alipay.sdk.m.n.a.B, "payResult orderInfo=" + strA);
        if (strA.contains("paymethod=\"expressGateway\"")) {
            return a(aVar, strA);
        }
        List<b.C0024b> listM = com.alipay.sdk.m.o.b.i().m();
        if (!com.alipay.sdk.m.o.b.i().g || listM == null) {
            listM = com.alipay.sdk.m.l.a.d;
        }
        if (q.a(aVar, (Context) this.a, listM, true)) {
            k kVar = new k(this.a, aVar, a());
            g.d(com.alipay.sdk.m.n.a.B, "pay inner started: " + strA);
            c(aVar, strA);
            String strA2 = kVar.a(strA, false);
            if (!TextUtils.isEmpty(strA2) && strA2.contains("resultStatus={" + com.alipay.sdk.m.l.c.ACTIVITY_NOT_START_EXIT.c() + l.d)) {
                q.a("alipaySdk", com.alipay.sdk.m.n.b.q, this.a, aVar);
                strA2 = kVar.a(strA, true);
            }
            g.d(com.alipay.sdk.m.n.a.B, "pay inner raw result: " + strA2);
            kVar.a();
            boolean zY = com.alipay.sdk.m.o.b.i().y();
            if (!TextUtils.equals(strA2, k.j) && !TextUtils.equals(strA2, k.k) && (!zY || !aVar.i())) {
                if (TextUtils.isEmpty(strA2)) {
                    return com.alipay.sdk.m.l.b.a();
                }
                if (!strA2.contains(PayResultActivity.b)) {
                    return strA2;
                }
                com.alipay.sdk.m.m.a.a(aVar, com.alipay.sdk.m.m.b.l, com.alipay.sdk.m.m.b.k0);
                return a(aVar, strA, listM, strA2, this.a);
            }
            com.alipay.sdk.m.m.a.a(aVar, com.alipay.sdk.m.m.b.l, com.alipay.sdk.m.m.b.i0);
            return a(aVar, strA);
        }
        com.alipay.sdk.m.m.a.a(aVar, com.alipay.sdk.m.m.b.l, com.alipay.sdk.m.m.b.j0);
        return a(aVar, strA);
    }

    public static String a(com.alipay.sdk.m.w.a aVar, String str, List<b.C0024b> list, String str2, Activity activity) {
        q.c cVarA = q.a(aVar, activity, list);
        if (cVarA == null || cVarA.a(aVar) || cVarA.a() || !TextUtils.equals(cVarA.a.packageName, "hk.alipay.wallet")) {
            return str2;
        }
        g.b(com.alipay.sdk.m.n.a.B, "PayTask not_login");
        String strValueOf = String.valueOf(str.hashCode());
        Object obj = new Object();
        HashMap<String, Object> map = PayResultActivity.c;
        map.put(strValueOf, obj);
        Intent intent = new Intent(activity, (Class<?>) PayResultActivity.class);
        intent.putExtra(PayResultActivity.f, str);
        intent.putExtra(PayResultActivity.g, activity.getPackageName());
        intent.putExtra(PayResultActivity.e, strValueOf);
        a.C0035a.a(aVar, intent);
        activity.startActivity(intent);
        synchronized (map.get(strValueOf)) {
            try {
                g.b(com.alipay.sdk.m.n.a.B, "PayTask wait");
                map.get(strValueOf).wait();
            } catch (InterruptedException unused) {
                g.b(com.alipay.sdk.m.n.a.B, "PayTask interrupted");
                return com.alipay.sdk.m.l.b.a();
            }
        }
        String str3 = PayResultActivity.b.b;
        g.b(com.alipay.sdk.m.n.a.B, "PayTask ret: " + str3);
        return str3;
    }

    /* JADX WARN: Removed duplicated region for block: B:54:0x0146  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final String a(com.alipay.sdk.m.w.a aVar, String str) {
        com.alipay.sdk.m.t.b bVarA;
        JSONObject jSONObjectOptJSONObject;
        JSONObject jSONObjectOptJSONObject2;
        showLoading();
        com.alipay.sdk.m.l.c cVarA = null;
        try {
            try {
                com.alipay.sdk.m.m.a.a(aVar, com.alipay.sdk.m.m.b.l, "h5CashierRequest");
                if (com.alipay.sdk.m.o.b.i().h(aVar)) {
                    com.alipay.sdk.m.r.b.e().a(aVar);
                    bVarA = new com.alipay.sdk.m.u.d().a(aVar, this.a.getApplicationContext(), str, p.a());
                } else {
                    bVarA = new com.alipay.sdk.m.u.g().a(aVar, this.a.getApplicationContext(), str);
                }
                JSONObject jSONObjectC = bVarA.c();
                com.alipay.sdk.m.m.a.a(aVar, com.alipay.sdk.m.m.b.l, "h5CashierResponse");
                String strOptString = jSONObjectC.optString("end_code", null);
                JSONObject jSONObjectOptJSONObject3 = (!com.alipay.sdk.m.o.b.i().h(null) || (jSONObjectOptJSONObject = jSONObjectC.optJSONObject("data")) == null || (jSONObjectOptJSONObject2 = jSONObjectOptJSONObject.optJSONObject(com.alipay.sdk.m.n.c.c)) == null) ? null : jSONObjectOptJSONObject2.optJSONObject(com.alipay.sdk.m.n.c.d);
                if (jSONObjectOptJSONObject3 == null) {
                    jSONObjectOptJSONObject3 = jSONObjectC.optJSONObject(com.alipay.sdk.m.n.c.c).optJSONObject(com.alipay.sdk.m.n.c.d);
                }
                List<com.alipay.sdk.m.v.b> listA = com.alipay.sdk.m.v.b.a(jSONObjectOptJSONObject3);
                for (int i2 = 0; i2 < listA.size(); i2++) {
                    if (listA.get(i2).a() == com.alipay.sdk.m.v.a.Update) {
                        com.alipay.sdk.m.v.b.a(listA.get(i2));
                    }
                }
                b(aVar, jSONObjectC);
                dismissLoading();
                com.alipay.sdk.m.m.a.a(this.a, aVar, str, aVar.d);
                for (int i3 = 0; i3 < listA.size(); i3++) {
                    com.alipay.sdk.m.v.b bVar = listA.get(i3);
                    if (bVar.a() == com.alipay.sdk.m.v.a.WapPay) {
                        return a(aVar, bVar);
                    }
                    if (bVar.a() == com.alipay.sdk.m.v.a.OpenWeb) {
                        return a(aVar, bVar, strOptString);
                    }
                    if (com.alipay.sdk.m.o.b.i().h(null) && bVar.a() == com.alipay.sdk.m.v.a.LocalWebPay) {
                        return a(aVar, jSONObjectC);
                    }
                }
            } finally {
                dismissLoading();
                com.alipay.sdk.m.m.a.a(this.a, aVar, str, aVar.d);
            }
        } catch (IOException e2) {
            cVarA = com.alipay.sdk.m.l.c.a(com.alipay.sdk.m.l.c.NETWORK_ERROR.c());
            com.alipay.sdk.m.m.a.a(aVar, com.alipay.sdk.m.m.b.k, e2);
            dismissLoading();
            com.alipay.sdk.m.m.a.a(this.a, aVar, str, aVar.d);
            if (cVarA == null) {
            }
            return com.alipay.sdk.m.l.b.a(cVarA.c(), cVarA.b(), "");
        } catch (Throwable th) {
            g.a(th);
            com.alipay.sdk.m.m.a.a(aVar, com.alipay.sdk.m.m.b.l, com.alipay.sdk.m.m.b.B, th);
            dismissLoading();
            com.alipay.sdk.m.m.a.a(this.a, aVar, str, aVar.d);
            if (cVarA == null) {
            }
            return com.alipay.sdk.m.l.b.a(cVarA.c(), cVarA.b(), "");
        }
        if (cVarA == null) {
            cVarA = com.alipay.sdk.m.l.c.a(com.alipay.sdk.m.l.c.FAILED.c());
        }
        return com.alipay.sdk.m.l.b.a(cVarA.c(), cVarA.b(), "");
    }

    public final String a(com.alipay.sdk.m.w.a aVar, JSONObject jSONObject) {
        g.b(com.alipay.sdk.m.n.a.B, "processLocalWebPay");
        com.alipay.sdk.m.l.b.a(false);
        com.alipay.sdk.m.l.b.a((String) null);
        Intent intent = new Intent(this.a, (Class<?>) H5PayActivity.class);
        try {
            JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("data").optJSONObject("local_web_pay_data");
            String strOptString = jSONObjectOptJSONObject.optString("h5_cashier_url");
            JSONObject jSONObjectOptJSONObject2 = jSONObjectOptJSONObject.optJSONObject("h5_local_data");
            String strOptString2 = jSONObjectOptJSONObject2.optString("sha256", "");
            String strOptString3 = jSONObjectOptJSONObject2.optString("source_url", "");
            String strOptString4 = jSONObjectOptJSONObject2.optString("update_strategy");
            com.alipay.sdk.m.r.b.e().a(new com.alipay.sdk.m.r.a(strOptString2, strOptString3, strOptString4));
            com.alipay.sdk.m.m.a.a(aVar, com.alipay.sdk.m.m.b.l, "h5LocalDataUpdateStrategy", strOptString4);
            intent.putExtra("url", strOptString);
            intent.putExtra(IConstValues.VERSION, com.alipay.sdk.m.c0.c.c);
            intent.putExtra("cashierBizData", jSONObject.toString());
            Bundle bundle = new Bundle();
            bundle.putBoolean("backisexit", com.alipay.sdk.m.o.b.i().d(aVar));
            intent.putExtras(bundle);
            a.C0035a.a(aVar, intent);
            this.a.startActivity(intent);
            Object obj = h;
            synchronized (obj) {
                try {
                    obj.wait();
                } catch (InterruptedException e2) {
                    g.a(e2);
                    return com.alipay.sdk.m.l.b.a();
                }
            }
            String strD = com.alipay.sdk.m.l.b.d();
            return TextUtils.isEmpty(strD) ? com.alipay.sdk.m.l.b.a() : strD;
        } catch (Throwable th) {
            g.a(th);
            com.alipay.sdk.m.m.a.a(aVar, com.alipay.sdk.m.m.b.l, "processLocalWebPay", th);
            return com.alipay.sdk.m.l.b.a();
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:15:0x0093, code lost:
    
        r0 = r6.c();
        r11 = com.alipay.sdk.m.l.b.a(java.lang.Integer.valueOf(r0[1]).intValue(), r0[0], com.alipay.sdk.m.y.q.e(r10, r0[2]));
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final String a(com.alipay.sdk.m.w.a aVar, com.alipay.sdk.m.v.b bVar, String str) {
        boolean zC;
        String strD;
        String[] strArrC = bVar.c();
        Intent intent = new Intent(this.a, (Class<?>) H5PayActivity.class);
        try {
            JSONObject jSONObjectH = q.h(new String(com.alipay.sdk.m.p.a.a(strArrC[2])));
            intent.putExtra("url", strArrC[0]);
            intent.putExtra(com.alipay.sdk.m.c0.d.w, strArrC[1]);
            intent.putExtra(IConstValues.VERSION, com.alipay.sdk.m.c0.c.d);
            intent.putExtra(com.alipay.sdk.m.t.e.s, jSONObjectH.optString(com.alipay.sdk.m.t.e.s, BaseRequest.METHOD_POST));
            com.alipay.sdk.m.l.b.a(false);
            com.alipay.sdk.m.l.b.a((String) null);
            a.C0035a.a(aVar, intent);
            this.a.startActivity(intent);
            Object obj = h;
            synchronized (obj) {
                try {
                    obj.wait();
                    zC = com.alipay.sdk.m.l.b.c();
                    strD = com.alipay.sdk.m.l.b.d();
                    com.alipay.sdk.m.l.b.a(false);
                    com.alipay.sdk.m.l.b.a((String) null);
                } catch (InterruptedException e2) {
                    g.a(e2);
                    return com.alipay.sdk.m.l.b.a();
                }
            }
            String strA = "";
            if (zC) {
                try {
                    List<com.alipay.sdk.m.v.b> listA = com.alipay.sdk.m.v.b.a(q.h(new String(com.alipay.sdk.m.p.a.a(strD))));
                    int i2 = 0;
                    while (true) {
                        if (i2 >= listA.size()) {
                            break;
                        }
                        com.alipay.sdk.m.v.b bVar2 = listA.get(i2);
                        if (bVar2.a() == com.alipay.sdk.m.v.a.SetResult) {
                            break;
                        }
                        i2++;
                    }
                } catch (Throwable th) {
                    g.a(th);
                    com.alipay.sdk.m.m.a.a(aVar, com.alipay.sdk.m.m.b.l, com.alipay.sdk.m.m.b.B, th, strD);
                }
            }
            if (!TextUtils.isEmpty(strA)) {
                return strA;
            }
            try {
                return com.alipay.sdk.m.l.b.a(Integer.valueOf(str).intValue(), "", "");
            } catch (Throwable th2) {
                com.alipay.sdk.m.m.a.a(aVar, com.alipay.sdk.m.m.b.l, com.alipay.sdk.m.m.b.B, th2, "endCode: " + str);
                return com.alipay.sdk.m.l.b.a(8000, "", "");
            }
        } catch (Throwable th3) {
            g.a(th3);
            com.alipay.sdk.m.m.a.a(aVar, com.alipay.sdk.m.m.b.l, com.alipay.sdk.m.m.b.B, th3, Arrays.toString(strArrC));
            return com.alipay.sdk.m.l.b.a();
        }
    }

    public final String a(com.alipay.sdk.m.w.a aVar, com.alipay.sdk.m.v.b bVar) {
        com.alipay.sdk.m.l.b.a(false);
        com.alipay.sdk.m.l.b.a((String) null);
        String[] strArrC = bVar.c();
        Intent intent = new Intent(this.a, (Class<?>) H5PayActivity.class);
        Bundle bundle = new Bundle();
        bundle.putString("url", strArrC[0]);
        if (strArrC.length == 2) {
            bundle.putString("cookie", strArrC[1]);
        }
        intent.putExtras(bundle);
        a.C0035a.a(aVar, intent);
        this.a.startActivity(intent);
        Object obj = h;
        synchronized (obj) {
            try {
                obj.wait();
            } catch (InterruptedException e2) {
                g.a(e2);
                return com.alipay.sdk.m.l.b.a();
            }
        }
        String strD = com.alipay.sdk.m.l.b.d();
        return TextUtils.isEmpty(strD) ? com.alipay.sdk.m.l.b.a() : strD;
    }
}
