package com.mobile.auth.e;

import android.content.Context;
import android.text.TextUtils;
import androidx.exifinterface.media.ExifInterface;
import com.cmic.sso.sdk.b;
import com.mobile.auth.l.h;
import com.mobile.auth.l.k;
import com.mobile.auth.l.l;
import java.io.UnsupportedEncodingException;
import java.security.InvalidKeyException;
import java.security.NoSuchAlgorithmException;
import java.util.UUID;
import javax.crypto.NoSuchPaddingException;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes2.dex */
public class c {
    private static c c;
    private final com.mobile.auth.j.a a = com.mobile.auth.j.a.a();
    private final Context b;

    private c(Context context) {
        this.b = context.getApplicationContext();
    }

    public static c a(Context context) {
        if (c == null) {
            synchronized (c.class) {
                if (c == null) {
                    c = new c(context);
                }
            }
        }
        return c;
    }

    private void a(com.cmic.sso.sdk.a aVar) throws NoSuchAlgorithmException {
        String packageName = this.b.getPackageName();
        String strA = com.mobile.auth.l.d.a(l.a(this.b, packageName));
        aVar.a("apppackage", packageName);
        aVar.a("appsign", strA);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:29:0x00a0  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x00ce  */
    /* JADX WARN: Type inference failed for: r12v10 */
    /* JADX WARN: Type inference failed for: r12v5 */
    /* JADX WARN: Type inference failed for: r12v6, types: [org.json.JSONObject] */
    /* JADX WARN: Type inference failed for: r12v7, types: [org.json.JSONObject] */
    /* JADX WARN: Type inference failed for: r22v0, types: [com.mobile.auth.e.d] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void a(com.cmic.sso.sdk.a aVar, d dVar, String str, String str2, JSONObject jSONObject) throws JSONException {
        JSONObject jSONObjectB;
        JSONException jSONException;
        String str3;
        String strOptString;
        String strOptString2;
        ?? r12;
        if ("103000".equals(str)) {
            String strOptString3 = jSONObject.optString("resultdata");
            String string = TextUtils.isEmpty(strOptString3) ? jSONObject.toString() : com.mobile.auth.l.a.b(aVar.a(b.a.a), strOptString3, aVar.a(b.a.b));
            String strOptString4 = null;
            try {
                ?? jSONObject2 = new JSONObject(string);
                try {
                    strOptString = jSONObject2.optString("phonescrip");
                    try {
                        strOptString2 = jSONObject2.optString("securityphone");
                        try {
                            strOptString4 = jSONObject2.optString("openId");
                            if (TextUtils.isEmpty(strOptString4)) {
                                strOptString4 = jSONObject2.optString("pcid");
                            }
                            k.a("securityphone", strOptString2);
                            r12 = jSONObject2;
                        } catch (JSONException e) {
                            jSONException = e;
                            str3 = strOptString4;
                            strOptString4 = jSONObject2;
                            jSONException.printStackTrace();
                            r12 = strOptString4;
                            strOptString4 = str3;
                            String str4 = strOptString2;
                            String str5 = strOptString;
                            com.mobile.auth.l.c.b("AuthnBusiness", "securityPhone  = " + str4);
                            aVar.a("openId", strOptString4);
                            aVar.a("phonescrip", str5);
                            aVar.a("securityphone", str4);
                            if (r12 == 0) {
                            }
                        }
                    } catch (JSONException e2) {
                        e = e2;
                        strOptString2 = null;
                        strOptString4 = jSONObject2;
                        jSONException = e;
                        str3 = strOptString2;
                        jSONException.printStackTrace();
                        r12 = strOptString4;
                        strOptString4 = str3;
                        String str42 = strOptString2;
                        String str52 = strOptString;
                        com.mobile.auth.l.c.b("AuthnBusiness", "securityPhone  = " + str42);
                        aVar.a("openId", strOptString4);
                        aVar.a("phonescrip", str52);
                        aVar.a("securityphone", str42);
                        if (r12 == 0) {
                        }
                    }
                } catch (JSONException e3) {
                    e = e3;
                    strOptString = null;
                    strOptString2 = null;
                }
            } catch (JSONException e4) {
                jSONException = e4;
                str3 = null;
                strOptString = null;
                strOptString2 = null;
            }
            String str422 = strOptString2;
            String str522 = strOptString;
            com.mobile.auth.l.c.b("AuthnBusiness", "securityPhone  = " + str422);
            aVar.a("openId", strOptString4);
            aVar.a("phonescrip", str522);
            aVar.a("securityphone", str422);
            if (r12 == 0) {
                com.mobile.auth.l.c.a("AuthnBusiness", "返回103000，但是数据解析出错");
                dVar.a(String.valueOf(102223), "数据解析异常", aVar, f.a(String.valueOf(102223), "数据解析异常"));
                return;
            } else {
                h.a(this.b, str522, Long.parseLong(r12.optString("scripExpiresIn", "0")), aVar.b("scripKey", ""), aVar.b("scripType", ""));
                if (aVar.c("logintype") != 3) {
                    dVar.a(str, str2, aVar, r12);
                    return;
                }
                jSONObjectB = f.a(str422);
            }
        } else {
            if (aVar.c("logintype") != 3) {
                dVar.a(str, str2, aVar, jSONObject);
                return;
            }
            jSONObjectB = f.b(str, str2);
        }
        dVar.a(str, "true", aVar, jSONObjectB);
    }

    private void b(com.cmic.sso.sdk.a aVar) throws UnsupportedEncodingException {
        byte[] bytes = new byte[0];
        if (aVar.b("use2048PublicKey", false)) {
            com.mobile.auth.l.c.a("AuthnBusiness", "使用2048公钥对应的对称秘钥生成方式");
            bytes = com.mobile.auth.l.a.a();
        } else {
            com.mobile.auth.l.c.a("AuthnBusiness", "使用1024公钥对应的对称秘钥生成方式");
            try {
                bytes = UUID.randomUUID().toString().substring(0, 16).getBytes("utf-8");
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
        byte[] bArrA = com.mobile.auth.l.a.a();
        aVar.a(b.a.a, bytes);
        aVar.a(b.a.b, bArrA);
        aVar.a("authType", ExifInterface.GPS_MEASUREMENT_3D);
    }

    void a(com.cmic.sso.sdk.a aVar, d dVar) {
        com.mobile.auth.l.c.b("AuthnBusiness", "LoginCheck method start");
        int iC = aVar.c("logintype");
        if (!aVar.b("isCacheScrip", false)) {
            b(aVar, dVar);
            return;
        }
        String strB = aVar.b("securityphone", "");
        if (iC == 3) {
            dVar.a("103000", "true", aVar, f.a(strB));
        } else {
            b(aVar, dVar);
        }
    }

    public void b(final com.cmic.sso.sdk.a aVar, final d dVar) throws NoSuchPaddingException, NoSuchAlgorithmException, InvalidKeyException, UnsupportedEncodingException {
        String str;
        com.mobile.auth.l.c.b("AuthnBusiness", "getScripAndToken start");
        a(aVar);
        if (!aVar.b("isCacheScrip", false)) {
            b(aVar);
        }
        if (aVar.c("logintype") != 1) {
            str = aVar.c("logintype") == 0 ? "50" : "200";
            this.a.a(aVar, new com.mobile.auth.j.d() { // from class: com.mobile.auth.e.c.1
                @Override // com.mobile.auth.j.d
                public void a(String str2, String str3, JSONObject jSONObject) throws JSONException {
                    c.this.a(aVar, dVar, str2, str3, jSONObject);
                }
            });
        }
        aVar.a("userCapaid", str);
        this.a.a(aVar, new com.mobile.auth.j.d() { // from class: com.mobile.auth.e.c.1
            @Override // com.mobile.auth.j.d
            public void a(String str2, String str3, JSONObject jSONObject) throws JSONException {
                c.this.a(aVar, dVar, str2, str3, jSONObject);
            }
        });
    }
}
