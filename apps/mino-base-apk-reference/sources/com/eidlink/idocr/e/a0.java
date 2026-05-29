package com.eidlink.idocr.e;

import android.content.Context;
import android.os.Build;
import android.text.TextUtils;
import com.eidlink.jni.EIDReadCardJNI;
import java.util.UUID;

/* compiled from: EidLinkSEUtil.java */
/* loaded from: classes.dex */
public class a0 {
    public static String a() {
        String upperCase = Build.MANUFACTURER.toUpperCase();
        return Integer.toHexString(Integer.parseInt(upperCase.equals(y.HZRPOS.a()) ? y.HZRPOS.b() : upperCase.equals(y.WANGPOS.a()) ? y.WANGPOS.b() : upperCase.equals(y.SHENGTENGPOS.a()) ? y.SHENGTENGPOS.b() : upperCase.equals(y.LIANDIPOS.a()) ? y.LIANDIPOS.b() : upperCase.equals(y.SUNMI.a()) ? y.SUNMI.b() : upperCase.equals(y.SAMSUNG.a()) ? y.SAMSUNG.b() : upperCase.equals(y.VIVO.a()) ? y.VIVO.b() : upperCase.equals(y.HUAWEI.a()) ? y.HUAWEI.b() : upperCase.equals(y.ZTE.a()) ? y.ZTE.b() : upperCase.equals(y.OPPO.a()) ? y.OPPO.b() : upperCase.equals(y.LG.a()) ? y.LG.b() : upperCase.equals(y.HTC.a()) ? y.HTC.b() : upperCase.equals(y.Coolpad.a()) ? y.Coolpad.b() : upperCase.equals(y.CMCC.a()) ? y.CMCC.b() : upperCase.equals(y.HUIYINGPOS.a()) ? y.HUIYINGPOS.b() : upperCase.equals(y.XIAOMI.a()) ? y.XIAOMI.b() : upperCase.equals(y.MEIZU.a()) ? y.MEIZU.b() : y.Other.b(), 2));
    }

    public static String b(Context context) {
        StringBuilder sb = new StringBuilder();
        sb.append(a());
        sb.append(f0.c());
        if (!s.U && s.h) {
            sb.append("00000");
        }
        if (s.U) {
            s.s = 0;
            if (s.j) {
                String strA = a(context);
                if (TextUtils.isEmpty(strA)) {
                    sb.append(d());
                } else {
                    sb.append(strA);
                }
            } else {
                sb.append(d());
            }
        } else {
            String strB = (s.c && s.z == -1) ? b() : e();
            if (TextUtils.isEmpty(strB)) {
                return null;
            }
            sb.append(strB);
        }
        return sb.toString();
    }

    public static String c() {
        StringBuilder sb = new StringBuilder();
        sb.append(System.currentTimeMillis() + "");
        sb.append(UUID.randomUUID().toString().replace("-", ""));
        return r0.b(sb.toString().trim().getBytes()).substring(8, 25).toLowerCase();
    }

    public static String d() {
        StringBuilder sb = new StringBuilder();
        String strC = c();
        if (TextUtils.isEmpty(strC)) {
            strC = UUID.randomUUID().toString().replace("-", "");
        }
        return sb.append(strC).append(v.a(17 - strC.length())).toString();
    }

    public static String e() {
        if (!TextUtils.isEmpty(s.C)) {
            String strA = w.a();
            if (TextUtils.isEmpty(strA)) {
                strA = w.d();
            }
            if (TextUtils.isEmpty(strA)) {
                s.s = 2;
                String strA2 = e0.a();
                return TextUtils.isEmpty(strA2) ? "FABFABFABFABFABFA" : strA2;
            }
            StringBuilder sb = new StringBuilder();
            s.s = 3;
            return sb.append(strA).append(v.a(17 - strA.length())).toString();
        }
        StringBuilder sb2 = new StringBuilder();
        if (s.z == 1) {
            s.s = 0;
            String strD = w.d();
            if (TextUtils.isEmpty(strD) || strD.contains("unknown") || strD.toUpperCase().equals("UNKNOWN")) {
                return null;
            }
            return strD.length() == 17 ? strD : strD.length() > 17 ? strD.substring(strD.length() - 17) : sb2.append(strD).append(v.a(17 - strD.length())).toString();
        }
        String strA3 = w.a();
        if (!TextUtils.isEmpty(strA3)) {
            s.s = 0;
            return sb2.append(strA3).append(v.a(17 - strA3.length())).toString();
        }
        s.s = 1;
        String strA4 = e0.a();
        return TextUtils.isEmpty(strA4) ? "FABFABFABFABFABFA" : strA4;
    }

    public static String f() {
        String strB;
        String str;
        String str2 = "";
        int iC = s.c();
        if (s.h) {
            iC += 5;
        }
        try {
            b0.a("splitReqID   mimei  " + s.l, b0.c);
            strB = b(s.k);
            b0.a("splitReqID   reqid  " + strB, b0.c);
            b0.a("splitReqID   mimei  " + s.l, b0.c);
        } catch (Exception e) {
            b0.a(e);
        }
        if (TextUtils.isEmpty(strB)) {
            return null;
        }
        if (s.s != 0 && s.s != 3) {
            if (strB.contains("FABFABFABFABFABFA")) {
                s.t = "19700101";
                s.l = "FABFABFABFABFABFA";
                if (TextUtils.isEmpty(s.C)) {
                    return strB;
                }
                StringBuilder sb = new StringBuilder();
                str = s.C.length() > 17 ? strB.substring(0, iC) + ((Object) sb.append(s.C.substring(s.C.length() - 17))) : strB.substring(0, iC) + sb.append(s.C).append(v.a(17 - s.C.length())).toString();
            } else {
                b0.a("  splitReqID 解密前    " + strB.substring(iC), b0.c);
                String strA = v.a(EIDReadCardJNI.getInstance().SM4DecryptJNI(strB.substring(iC), 1));
                b0.a("  splitReqID 解密文件数据 1 " + strA, b0.c);
                b0.a("  splitReqID 解密文件数据 2 " + strA.substring(0, strA.length() - 1), b0.c);
                s.l = strA.substring(0, 17);
                s.t = strA.substring(17, strA.length() - 1);
                if (TextUtils.isEmpty(s.C)) {
                    str = strB.substring(0, iC) + s.l;
                } else {
                    StringBuilder sb2 = new StringBuilder();
                    str = s.C.length() > 17 ? strB.substring(0, iC) + ((Object) sb2.append(s.C.substring(s.C.length() - 17))) : strB.substring(0, iC) + sb2.append(s.C).append(v.a(17 - s.C.length())).toString();
                }
            }
            return str;
        }
        s.t = "19700101";
        if (s.s == 3) {
            StringBuilder sb3 = new StringBuilder();
            str2 = s.C.length() > 17 ? strB.substring(0, iC) + ((Object) sb3.append(s.C.substring(s.C.length() - 17))) : strB.substring(0, iC) + sb3.append(s.C).append(v.a(17 - s.C.length())).toString();
        } else {
            str2 = strB;
        }
        s.l = str2.substring(iC);
        b0.a("ParamsManager mimei" + s.l, b0.c);
        return str2;
    }

    public static String b() {
        s.s = 1;
        String strA = e0.a();
        return !TextUtils.isEmpty(strA) ? strA : "FABFABFABFABFABFA";
    }

    public static String a(Context context) {
        String strA;
        StringBuilder sb = new StringBuilder();
        if (s.z == 1) {
            strA = w.d();
        } else {
            strA = w.a();
        }
        if (TextUtils.isEmpty(strA) || strA.contains("unknown") || strA.toUpperCase().contains("UNKNOWN")) {
            return null;
        }
        if (strA.length() == 17) {
            return strA;
        }
        if (strA.length() > 17) {
            return strA.substring(strA.length() - 17);
        }
        return sb.append(strA).append(v.a(17 - strA.length())).toString();
    }
}
