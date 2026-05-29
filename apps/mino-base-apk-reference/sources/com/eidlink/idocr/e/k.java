package com.eidlink.idocr.e;

import android.content.Intent;
import android.net.Uri;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.text.TextUtils;
import android.util.Base64;
import androidx.exifinterface.media.ExifInterface;
import androidx.media3.exoplayer.upstream.CmcdConfiguration;
import cn.eid.mobile.opensdk.openapi.TeIDSignEngine;
import cn.eid.mobile.opensdk.openapi.req.ReqParams;
import cn.eid.mobile.opensdk.openapi.resp.StringResult;
import cn.eid.mobile.opensdk.openapi.resp.TeIDResultCode;
import com.eidlink.idocr.sdk.bean.EidlinkResult;
import com.eidlink.jni.EIDReadCardJNI;
import io.rong.push.common.PushConst;
import java.io.IOException;
import java.net.InetAddress;
import java.net.UnknownHostException;
import java.text.DecimalFormat;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.UUID;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: ReadWebEcManager.java */
/* loaded from: classes.dex */
public class k extends l {
    public static k n;
    public String g;
    public String h;
    public String j;
    public TeIDSignEngine l;
    public String a = "wallet://com.huawei.wallet/openwallet?action=com.huawei.wallet.action.geteidcode&request=";
    public String b = "wallet://com.huawei.wallet/openwallet?action=com.huawei.wallet.action.eidsign&sign=";
    public String c = "";
    public String d = "";
    public int e = 0;
    public int f = 0;
    public int i = 10999;
    public Handler k = new a(Looper.getMainLooper());
    public com.eidlink.idocr.e.b m = new d();

    /* compiled from: ReadWebEcManager.java */
    public class a extends Handler {
        public a(Looper looper) {
            super(looper);
        }

        @Override // android.os.Handler
        public void handleMessage(Message message) throws JSONException, IOException {
            int i = message.what;
            if (i == 658) {
                k kVar = k.this;
                kVar.a(kVar.b, k.this.d, 1);
                return;
            }
            if (i == 60000001) {
                if (k.this.f >= 10) {
                    k.this.a(-35005);
                    return;
                } else {
                    k kVar2 = k.this;
                    kVar2.a(kVar2.c, 0);
                    return;
                }
            }
            if (i != 60000002) {
                return;
            }
            if (k.this.e >= 20) {
                k.this.a(-35005);
            } else {
                k kVar3 = k.this;
                kVar3.a(kVar3.c, 1);
            }
        }
    }

    /* compiled from: ReadWebEcManager.java */
    public class b implements Runnable {
        public final /* synthetic */ String a;

        public b(String str) {
            this.a = str;
        }

        @Override // java.lang.Runnable
        public void run() throws NumberFormatException, IOException {
            if (TextUtils.isEmpty(s.L)) {
                try {
                    s.L = InetAddress.getByName(s.K).getHostAddress();
                    s.p = 0;
                } catch (UnknownHostException e) {
                    s.p = -13009;
                    b0.a(e);
                    s.L = null;
                    k.this.onFailed(s.p);
                    return;
                }
            }
            String str = s.l + v.a(32 - s.l.length());
            k kVar = k.this;
            kVar.a(s.Q, s.m, str, kVar.h, k.this.g, this.a);
        }
    }

    /* compiled from: ReadWebEcManager.java */
    public class c implements Runnable {
        public final /* synthetic */ String a;
        public final /* synthetic */ String b;
        public final /* synthetic */ String c;

        public c(String str, String str2, String str3) {
            this.a = str;
            this.b = str2;
            this.c = str3;
        }

        @Override // java.lang.Runnable
        public void run() throws IOException {
            if (TextUtils.isEmpty(s.L)) {
                try {
                    s.L = InetAddress.getByName(s.K).getHostAddress();
                    s.p = 0;
                } catch (Exception e) {
                    s.p = -13009;
                    b0.a(e);
                    s.L = null;
                    k.this.onFailed(s.p);
                    return;
                }
            }
            String str = s.l + v.a(32 - s.l.length());
            k kVar = k.this;
            kVar.a(s.Q, s.m, str, kVar.h, k.this.g, this.a, this.b, this.c);
        }
    }

    public static k getInstance() {
        if (n == null) {
            synchronized (k.class) {
                if (n == null) {
                    n = new k();
                }
            }
        }
        return n;
    }

    public static String b(String str, String str2, String str3) {
        if (TextUtils.isEmpty(str)) {
            TextUtils.isEmpty(str3);
            return b() + ":" + UUID.randomUUID().toString().replace("-", "") + ":" + s.Q + ":" + str2 + ":123";
        }
        return b() + ":" + str + ":" + s.Q + ":" + str2 + ":123";
    }

    public void a(String str, String str2) {
        a(str, str2, (String) null);
    }

    public void a(String str, String str2, String str3) {
        try {
            b0.a("readWebEC  sequenceId=" + str + "     dataToBeDisplayed=" + str2, b0.d);
            b0.a("   厂商   " + Build.MANUFACTURER, b0.c);
            s.G = false;
            s.T = null;
            s.F = true;
            this.j = ExifInterface.GPS_MEASUREMENT_3D;
            if (s.d()) {
                if (TextUtils.isEmpty(str2)) {
                    a(-13008);
                    return;
                }
                if (str2.length() > 140) {
                    a(-13009);
                    return;
                }
                onStart();
                b0.a("  readWEBECImpl   读卡开始  ", b0.d);
                this.g = str2;
                this.h = b(str, str2, str3);
                s.m = a0.f();
                if (TextUtils.isEmpty(s.m)) {
                    onFailed(-13002);
                    return;
                } else {
                    new Thread(new b(str3)).start();
                    return;
                }
            }
            a(s.p);
        } catch (SecurityException e) {
            a(-13002);
            b0.a(e);
        } catch (Exception e2) {
            a(-53001);
            b0.a(e2);
        }
    }

    public static String b() {
        return new SimpleDateFormat("yyyyMMddHHmmss").format(new Date(System.currentTimeMillis()));
    }

    public static String b(int i) {
        return new DecimalFormat("00").format(Integer.valueOf(i));
    }

    public final String b(String str) {
        StringResult stringResult = new StringResult();
        if (TeIDResultCode.RC_00.getIndex() != this.l.eID_PerformSign(str, stringResult)) {
            b0.a("getSignPacketError" + this.l.eID_GetLastError(), b0.c);
            return "";
        }
        return stringResult.data;
    }

    /* compiled from: ReadWebEcManager.java */
    public class d implements com.eidlink.idocr.e.b {
        public d() {
        }

        @Override // com.eidlink.idocr.e.b
        public void a(String str, String str2) {
            try {
                b0.a(" type " + str + "     onSuccess " + str2, b0.c);
                if (TextUtils.isEmpty(str2)) {
                    b0.a("result为空:" + str2, b0.c);
                    k.this.a(-35006);
                } else {
                    JSONObject jSONObject = new JSONObject(str2);
                    b0.a("eid:" + jSONObject.get(com.alipay.sdk.m.y.o.c).toString(), b0.c);
                    if ("sign".equals(str)) {
                        if (!jSONObject.has(com.alipay.sdk.m.y.o.c) || !"Y".equals(jSONObject.get(com.alipay.sdk.m.y.o.c).toString())) {
                            k kVar = k.this;
                            kVar.a(kVar.a(jSONObject.getString("msg")));
                        } else if (TextUtils.isEmpty(jSONObject.getString("msg"))) {
                            k.this.k.sendEmptyMessageDelayed(60000001, 500L);
                        } else {
                            k.this.d = jSONObject.getString("msg");
                            k.this.k.sendEmptyMessageDelayed(658, 500L);
                        }
                    } else if (!jSONObject.has(com.alipay.sdk.m.y.o.c) || !"Y".equals(jSONObject.get(com.alipay.sdk.m.y.o.c).toString())) {
                        k kVar2 = k.this;
                        kVar2.a(kVar2.a(jSONObject.getString("msg")));
                    } else if (TextUtils.isEmpty(jSONObject.getString("msg"))) {
                        k.this.k.sendEmptyMessageDelayed(60000002, 1000L);
                    } else {
                        f.d().a(new EidlinkResult(s.m));
                        q.c().a(999, k.this.j);
                    }
                }
            } catch (Exception e) {
                b0.a(e);
            }
        }

        @Override // com.eidlink.idocr.e.b
        public void a(String str) throws IOException {
            b0.a("onFail  " + str, b0.c);
            k.this.a(Integer.parseInt(str));
        }
    }

    public void a(String str, String str2, String str3, String str4, String str5) {
        try {
            s.G = false;
            s.T = null;
            this.j = "4";
            if (s.d()) {
                if (TextUtils.isEmpty(str2)) {
                    a(-13008);
                } else if (str2.length() > 140) {
                    a(-13009);
                } else {
                    onStart();
                    b0.a("  readeIDSign   读卡开始  ", b0.d);
                    this.g = str2;
                    this.h = b(str, str2, null);
                    s.m = a0.f();
                    new Thread(new c(str3, str4, str5)).start();
                }
            } else {
                a(s.p);
            }
        } catch (SecurityException e) {
            a(-13002);
            b0.a(e);
        } catch (Exception e2) {
            a(-53001);
            b0.a(e2);
        }
    }

    public final void a(String str, String str2, String str3, String str4, String str5, String str6) throws NumberFormatException, IOException {
        String strEncryptJNI;
        try {
            b0.a("web EC   cid=" + str + "   reqid=" + str2 + "   seid=" + str3 + "   dataToBeDisplayed=" + str5 + "    dataToSign=" + str4, b0.c);
            int iB = q.c().b();
            if (iB != 0) {
                a(iB);
                return;
            }
            int iA = q.c().a(str, str2, str3, System.currentTimeMillis(), "23");
            if (iA == 0) {
                this.e = 0;
                this.f = 0;
                this.c = UUID.randomUUID().toString().replace("-", "");
                b0.a("    ecUUID+dataToSign++dataToBeDisplayed   " + this.c + com.alipay.sdk.m.y.l.b + str4 + com.alipay.sdk.m.y.l.b + str5, b0.c);
                b0.a("str2HexStr   3   " + v.d(this.c + com.alipay.sdk.m.y.l.b + str4 + com.alipay.sdk.m.y.l.b + str5), b0.c);
                if (TextUtils.isEmpty(str6)) {
                    strEncryptJNI = EIDReadCardJNI.getInstance().encryptJNI(v.d(this.c + com.alipay.sdk.m.y.l.b + str4 + com.alipay.sdk.m.y.l.b + str5), 1, s.R);
                } else {
                    strEncryptJNI = EIDReadCardJNI.getInstance().encryptJNI(v.d(this.c + com.alipay.sdk.m.y.l.b + str4 + com.alipay.sdk.m.y.l.b + str5 + com.alipay.sdk.m.y.l.b + str6), 1, s.R);
                }
                b0.a("web EC    encryptStr=" + strEncryptJNI, b0.c);
                String strA = q.c().a(v.a(strEncryptJNI));
                b0.a("web EC    result=" + strA, b0.c);
                byte[] bArrSM4DecryptJNI = EIDReadCardJNI.getInstance().SM4DecryptJNI(strA, 0);
                b0.a(" bbf " + bArrSM4DecryptJNI.length, b0.c);
                String strA2 = v.a(bArrSM4DecryptJNI);
                b0.a(" readWEBECFun 业务数据解密   resultStrF  " + strA2, b0.c);
                String strC = v.c(strA2);
                b0.a(" resultStrF resultStrF=" + strC, b0.c);
                StringBuilder sb = new StringBuilder();
                if (!TextUtils.isEmpty(strC) && strC.startsWith("000000") && strC.length() > 6) {
                    b0.a("web EC   resultStrF= " + strC, b0.c);
                    int i = Integer.parseInt(strC.substring(6, 8));
                    int i2 = Integer.parseInt(strC.substring(8));
                    b0.a("web EC   getNum = " + i + "   dataLen = " + i2, b0.c);
                    for (int i3 = 1; i3 <= i; i3++) {
                        String strA3 = q.c().a(v.a("FFFFFF" + b(i3)));
                        b0.a(" 解密完数据  1 " + strA3, b0.c);
                        byte[] bArrSM4DecryptJNI2 = EIDReadCardJNI.getInstance().SM4DecryptJNI(strA3, 0);
                        b0.a(" 解密完数据  2 " + bArrSM4DecryptJNI2.length, b0.c);
                        String str7 = new String(bArrSM4DecryptJNI2, "UTF-8");
                        b0.a(" 解密完数据  3 " + str7, b0.c);
                        if (!TextUtils.isEmpty(str7)) {
                            if (str7.startsWith("F") && str7.length() == 6) {
                                a(a(str7));
                                return;
                            }
                            sb.append(str7);
                        } else {
                            a(a(str7));
                            return;
                        }
                    }
                    b0.a("web EC   receiveData = " + sb.toString(), b0.c);
                    if (TextUtils.isEmpty(str6)) {
                        if (sb.length() == i2) {
                            b0.a("web EC   do  wallet 1  ", b0.c);
                            a(this.a, sb.toString(), 0);
                            return;
                        } else {
                            b0.a("web EC receiveData length: " + sb.length() + " receiveData = " + sb.toString() + "........dataLen:" + i2, b0.c);
                            a(-35006);
                            return;
                        }
                    }
                    if (sb.length() == i2) {
                        b0.a("web EC   do  wallet 1  url ", b0.c);
                        a(this.a, sb.toString(), 1);
                        return;
                    } else {
                        b0.a("web EC receiveData length: " + sb.length() + " receiveData = " + sb.toString() + "........dataLen:" + i2, b0.c);
                        a(-35006);
                        return;
                    }
                }
                if (!TextUtils.isEmpty(strC) && strC.startsWith("F")) {
                    b0.a("web EC   错误1    ", b0.c);
                    a(a(strC));
                    return;
                } else if (!TextUtils.isEmpty(strA) && strA.startsWith("F")) {
                    b0.a("web EC   错误1    ", b0.c);
                    a(a(strA));
                    return;
                } else {
                    b0.a("web EC   错误2    ", b0.c);
                    a(a(strA));
                    return;
                }
            }
            a(iA);
        } catch (Exception e) {
            a(-53001);
            b0.a(e);
        }
    }

    public final void a(String str, String str2, int i) {
        b0.a("pass:" + str2, b0.c);
        Intent intent = new Intent("android.intent.action.VIEW", Uri.parse(str + str2));
        intent.setFlags(268435456);
        s.k.startActivity(intent);
        if (i == 0) {
            this.k.sendEmptyMessageDelayed(60000001, 1000L);
        } else {
            this.k.sendEmptyMessageDelayed(60000002, 3000L);
        }
    }

    public final int a(String str) {
        if (str.equals("22003") || str.equals("20002")) {
            str = "-" + str;
        }
        b0.a(" 错误码   " + str, b0.c);
        return Integer.parseInt(str.replaceAll("F", "-"));
    }

    public final void a(String str, int i) throws JSONException {
        try {
            String str2 = "http://" + s.L + ":" + this.i + "/idocr-dataquery/query/signpass.do";
            JSONObject jSONObject = new JSONObject();
            if (i == 0) {
                this.f++;
                jSONObject.put(PushConst.PUSH_ACTION_QUERY_TYPE, "SignPass");
            } else {
                this.e++;
                jSONObject.put(PushConst.PUSH_ACTION_QUERY_TYPE, "EcertResult");
            }
            jSONObject.put("serialNumber", str);
            com.eidlink.idocr.e.c.b().c(str2).b(i == 0 ? "sign" : "dataquery").a(jSONObject.toString()).a(this.m).a();
        } catch (Exception e) {
            b0.a(e);
        }
    }

    public final void a(String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8) throws IOException {
        String str9;
        String str10;
        try {
            if (TextUtils.isEmpty(str6)) {
                str9 = "eIDSign   encryptStr=";
                str10 = " eIDSign  bbf ";
            } else {
                str9 = "eIDSign   encryptStr=";
                str10 = " eIDSign  bbf ";
                if (str6.length() > 30 && str6.contains(com.alipay.sdk.m.y.l.b) && str6.contains("#")) {
                    a(-13009);
                    return;
                }
            }
            if (TextUtils.isEmpty(str6) || !TextUtils.isEmpty(str7)) {
                if (!TextUtils.isEmpty(str6) || TextUtils.isEmpty(str7)) {
                    if (!TextUtils.isEmpty(str7) && str7.length() > 18) {
                        a(-13009);
                        return;
                    }
                    b0.a("eIDSign   cid=" + str + "   reqid=" + str2 + "   seid=" + str3, b0.c);
                    int iB = q.c().b();
                    if (iB != 0) {
                        a(iB);
                        return;
                    }
                    String strA = s.a();
                    b0.a("eIDSign   appPackage " + strA, b0.c);
                    if (TextUtils.isEmpty(strA)) {
                        b0.a("eIDSign   appPackage 失败  ", b0.c);
                        a(-13015);
                        return;
                    }
                    b0.a(CmcdConfiguration.KEY_CONTENT_ID + str + "reqid" + str2 + "seid" + str3, b0.c);
                    String str11 = str9;
                    String str12 = str10;
                    int iA = q.c().a(str, str2, str3, System.currentTimeMillis(), "42");
                    if (iA == 0) {
                        String strA2 = a();
                        b0.a("eIDSign   eIDReqPacket  " + strA2, b0.c);
                        if (TextUtils.isEmpty(strA2)) {
                            b0.a("eIDSign   eIDReqPacket 失败  ", b0.c);
                            a(-33003);
                            return;
                        }
                        EIDReadCardJNI eIDReadCardJNI = EIDReadCardJNI.getInstance();
                        String strTrim = "N/A";
                        StringBuilder sbAppend = new StringBuilder().append(Base64.encodeToString(str4.getBytes(), 2)).append(com.alipay.sdk.m.y.l.b).append(str5).append(com.alipay.sdk.m.y.l.b).append(strA2).append(com.alipay.sdk.m.y.l.b).append(strA).append(com.alipay.sdk.m.y.l.b).append(str8).append(com.alipay.sdk.m.y.l.b).append(TextUtils.isEmpty(str6) ? "N/A" : str6.trim()).append(com.alipay.sdk.m.y.l.b);
                        if (!TextUtils.isEmpty(str7)) {
                            strTrim = str7.trim();
                        }
                        String strEncryptJNI = eIDReadCardJNI.encryptJNI(v.d(sbAppend.append(strTrim).toString()), 1, s.R);
                        b0.a(str11 + strEncryptJNI, b0.c);
                        String strA3 = q.c().a(v.a(strEncryptJNI));
                        b0.a("eIDSign   result= " + strA3, b0.c);
                        byte[] bArrSM4DecryptJNI = EIDReadCardJNI.getInstance().SM4DecryptJNI(strA3, 0);
                        b0.a(str12 + bArrSM4DecryptJNI.length, b0.c);
                        String strA4 = v.a(bArrSM4DecryptJNI);
                        b0.a(" eIDSign 业务数据解密   resultStrF  " + strA4, b0.c);
                        String strC = v.c(strA4);
                        b0.a(" eIDSign  resultStrF " + strC, b0.c);
                        if (!TextUtils.isEmpty(strC) && strC.length() == 6 && strC.startsWith("F")) {
                            a(Integer.parseInt(strC.replace("F", "-")));
                            return;
                        }
                        b0.a(" eIDSign resultStrF :" + strC, b0.c);
                        String strB = b(strC);
                        b0.a(" eIDSign  eidSigmPacket " + strB, b0.c);
                        if (TextUtils.isEmpty(strB)) {
                            a(-33004);
                            return;
                        } else {
                            onSignSuccess(str2, strB);
                            return;
                        }
                    }
                    a(iA);
                    return;
                }
            }
            a(-13009);
        } catch (Exception e) {
            a(-53001);
            b0.a(e);
        }
    }

    public final String a() {
        ReqParams reqParams = new ReqParams();
        reqParams.setServiceId("dsfdsfsf");
        this.l = TeIDSignEngine.eID_GetInstance(s.k);
        StringResult stringResult = new StringResult();
        return TeIDResultCode.RC_00.getIndex() != this.l.eID_GetInfo(reqParams, stringResult) ? "" : stringResult.data;
    }

    public final void a(int i) throws IOException {
        onFailed(i);
        q.c().a(i, this.j);
    }
}
