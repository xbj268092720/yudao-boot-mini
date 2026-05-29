package com.eidlink.idocr.e;

import android.text.TextUtils;
import androidx.exifinterface.media.ExifInterface;
import com.eidlink.idocr.sdk.bean.TravelFirstBean;
import com.eidlink.jni.EIDReadCardJNI;
import java.io.IOException;

/* compiled from: BusinessManager.java */
/* loaded from: classes.dex */
public class n {
    public static n a;

    public static n a() {
        if (a == null) {
            synchronized (n.class) {
                if (a == null) {
                    a = new n();
                }
            }
        }
        return a;
    }

    public int b(String str, String str2, String str3, long j) {
        StringBuffer stringBuffer = new StringBuffer("04");
        stringBuffer.append(EIDReadCardJNI.getInstance().encryptJNI("", 2, s.R));
        stringBuffer.append("FFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFF");
        stringBuffer.append(v.d(str + str2 + str3));
        stringBuffer.append(f0.a(j));
        stringBuffer.append("00");
        stringBuffer.append(s.v);
        stringBuffer.append("540000");
        stringBuffer.append(s.t);
        stringBuffer.append(s.s);
        if (TextUtils.isEmpty(s.T)) {
            stringBuffer.append("46464646464646464646464646464646464646460");
        } else {
            stringBuffer.append(s.T + "0");
        }
        stringBuffer.append(s.b());
        b0.a("     busydata     sb    " + stringBuffer.toString(), b0.c);
        String strA = q.c().a(v.a(stringBuffer.toString()));
        b0.a("     busydata     sb retu   " + strA, b0.c);
        if (!TextUtils.isEmpty(strA) && strA.startsWith("000000")) {
            return 0;
        }
        if (strA.equals("22003") || strA.equals("20002")) {
            strA = "-" + strA;
        }
        b0.a(" 错误码  resultStr  2 " + strA, b0.c);
        return Integer.parseInt(strA.replaceAll("F", "-"));
    }

    public String a(String str) {
        b0.a("业务数据返回" + str, b0.c);
        if (!TextUtils.isEmpty(str) && ((str.length() == 38 || str.length() == 40) && (str.startsWith("000000") || str.startsWith("F")))) {
            int i = str.length() == 40 ? 2 : 0;
            b0.a("    splitDIDFirstData 第一条业务数据返回处理  走did  " + str, b0.c);
            int i2 = i + 6;
            b0.a("    splitDIDFirstData 第一条业务数据返回处理  走did 截取  " + str.substring(i2), b0.c);
            b0.a("    splitDIDFirstData 第一条业务数据返回处理  走did  " + str.substring(i2, i + 31), b0.c);
            String strA = v.a(EIDReadCardJNI.getInstance().SM4DecryptJNI(str.substring(i2), 0));
            b0.a("    splitDIDFirstData 第一条业务数据返回处理  走did  解密  " + strA, b0.c);
            String strEncryptJNI = EIDReadCardJNI.getInstance().encryptJNI(strA, 3, s.R);
            b0.a("    splitDIDFirstData 第一条业务数据返回处理  走did  解密后  在SM4加密  " + strEncryptJNI, b0.c);
            s.l = strA.substring(0, 17);
            if (s.h && !TextUtils.isEmpty(str) && str.length() >= 8 && str.startsWith("000000")) {
                s.i = str.substring(6, 8);
                b0.a("tag_address" + s.i, b0.c);
            }
            b0.a("    splitDIDFirstData mimei  " + s.l, b0.c);
            b0.a("    splitDIDFirstData mreqid  " + s.m, b0.c);
            b0.a("    splitDIDFirstData tag_address  " + s.i, b0.c);
            if (s.h && s.S == 18 && s.m.length() == 40 && s.h && !TextUtils.isEmpty(s.i) && s.m.length() == 40) {
                s.m = s.m.substring(0, 18) + s.i + s.m.substring(20);
            }
            b0.a("    splitDIDFirstData mreqid 11 " + s.m, b0.c);
            if (!s.A) {
                if (s.S == 18 && s.h) {
                    String str2 = s.m;
                    s.m = str2.replace(str2.substring(s.c() + 5), s.l);
                } else {
                    String str3 = s.m;
                    s.m = str3.replace(str3.substring(s.c()), s.l);
                }
            }
            b0.a("    splitDIDFirstData mreqid  " + s.m, b0.c);
            try {
                e0.a(strEncryptJNI);
            } catch (Exception e) {
                b0.a("splitDIDFirstData Exception" + e.getMessage(), b0.c);
            }
            return str.length() == 40 ? str.substring(0, 8) : "000000";
        }
        if (str.startsWith("000000") && str.length() == 8 && s.h && s.S == 18 && s.m.length() == 40) {
            s.i = str.substring(6, 8);
            b0.a("tag_address" + s.i, b0.c);
            if (s.h && !TextUtils.isEmpty(s.i) && s.m.length() == 40) {
                s.m = s.m.substring(0, 18) + s.i + s.m.substring(20);
            }
        }
        return str;
    }

    public int a(String str, String str2, String str3, long j) throws IOException {
        StringBuffer stringBuffer = new StringBuffer("04");
        stringBuffer.append(EIDReadCardJNI.getInstance().encryptJNI("", 2, s.R));
        stringBuffer.append("FFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFF");
        stringBuffer.append(v.d(str + str2 + str3));
        stringBuffer.append(f0.a(j));
        stringBuffer.append("0");
        if (s.x) {
            stringBuffer.append(ExifInterface.GPS_MEASUREMENT_3D);
        } else {
            stringBuffer.append("0");
        }
        stringBuffer.append(s.v);
        stringBuffer.append("220000");
        stringBuffer.append(s.t);
        stringBuffer.append(s.s);
        b0.a("btSN" + s.T, b0.c);
        if (TextUtils.isEmpty(s.T)) {
            if (s.A) {
                stringBuffer.append("46464646464646464646464646464646464646461");
            } else {
                stringBuffer.append("46464646464646464646464646464646464646460");
            }
        } else if (s.A) {
            stringBuffer.append(v.d(s.T) + "1");
        } else {
            stringBuffer.append(v.d(s.T) + "0");
        }
        stringBuffer.append(s.b());
        b0.a("     busydata     sb    " + stringBuffer.toString(), b0.c);
        String strA = q.c().a(v.a(stringBuffer.toString()));
        b0.a("     busydata     sb retu   " + strA, b0.c);
        if (!TextUtils.isEmpty(strA) && strA.startsWith("000000")) {
            return 0;
        }
        if (strA.equals("22003") || strA.equals("20002")) {
            strA = "-" + strA;
        }
        b0.a(" 错误码  resultStr  2 " + strA, b0.c);
        return Integer.parseInt(strA.replaceAll("F", "-"));
    }

    public int a(String str, String str2, String str3, long j, int i, String str4) {
        String hexString = Integer.toHexString(i + 1);
        StringBuffer stringBuffer = new StringBuffer("04");
        stringBuffer.append(EIDReadCardJNI.getInstance().encryptJNI("", 2, s.R));
        stringBuffer.append("FF");
        stringBuffer.append(str4);
        stringBuffer.append(v.d(str + str2 + str3));
        stringBuffer.append(f0.a());
        stringBuffer.append("00");
        stringBuffer.append(s.v);
        stringBuffer.append("11");
        if (hexString.length() == 1) {
            hexString = "0" + hexString;
        }
        stringBuffer.append(hexString);
        stringBuffer.append("90");
        stringBuffer.append(s.t);
        stringBuffer.append(s.s);
        if (TextUtils.isEmpty(s.T)) {
            if (s.A) {
                stringBuffer.append("46464646464646464646464646464646464646461");
            } else {
                stringBuffer.append("46464646464646464646464646464646464646460");
            }
        } else if (s.A) {
            stringBuffer.append(v.d(s.T) + "1");
        } else {
            stringBuffer.append(v.d(s.T) + "0");
        }
        stringBuffer.append(s.b());
        b0.a("     busydata     sb    " + stringBuffer.toString(), b0.c);
        String strC = q.c().c(v.a(stringBuffer.toString()));
        b0.a("     busydata     sb retu   " + strC, b0.c);
        if (!TextUtils.isEmpty(strC) && strC.startsWith("000000")) {
            return 0;
        }
        if (strC.equals("22003") || strC.equals("20002")) {
            strC = "-" + strC;
        }
        b0.a(" 错误码  resultStr  2 " + strC, b0.c);
        return Integer.parseInt(strC.replaceAll("F", "-"));
    }

    public void a(String str, String str2, b bVar) {
        StringBuffer stringBuffer = new StringBuffer("04");
        stringBuffer.append(EIDReadCardJNI.getInstance().encryptJNI("", 2, s.R));
        stringBuffer.append("FF");
        stringBuffer.append(str2);
        stringBuffer.append(v.d(str));
        stringBuffer.append(f0.a(System.currentTimeMillis()));
        if (s.y) {
            stringBuffer.append("0");
        } else {
            stringBuffer.append("1");
        }
        if (s.x) {
            stringBuffer.append("0");
        } else {
            stringBuffer.append("1");
        }
        stringBuffer.append(s.v);
        stringBuffer.append("110090");
        stringBuffer.append(s.t);
        stringBuffer.append(s.s);
        if (TextUtils.isEmpty(s.T)) {
            stringBuffer.append("46464646464646464646464646464646464646460");
        } else {
            stringBuffer.append(s.T + "0");
        }
        stringBuffer.append(s.b());
        b0.a("     busydata     sb    " + stringBuffer.toString(), b0.c);
        TravelFirstBean travelFirstBean = new TravelFirstBean();
        travelFirstBean.setBiz_time(f0.a(System.currentTimeMillis()));
        travelFirstBean.setFirst_data(stringBuffer.toString());
        e.a(travelFirstBean, bVar);
    }
}
