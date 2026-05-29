package com.eidlink.idocr.e;

import android.text.TextUtils;
import com.eidlink.idocr.sdk.bean.IdentityBean;

/* compiled from: EidMaskUtils.java */
/* loaded from: classes.dex */
public class c0 {
    public static IdentityBean a(IdentityBean identityBean) {
        if (identityBean == null) {
            return null;
        }
        identityBean.setName(d(identityBean.getName()));
        identityBean.setIdnum(h(identityBean.getIdnum()));
        identityBean.setBirthDate(c(identityBean.getBirthDate()));
        identityBean.setAddress(a(identityBean.getAddress()));
        identityBean.setBeginTime(b(identityBean.getBeginTime()));
        identityBean.setEndTime(b(identityBean.getEndTime()));
        identityBean.setSigningOrganization(g(identityBean.getSigningOrganization()));
        identityBean.setNation(e(identityBean.getNation()));
        identityBean.setSex(f(identityBean.getSex()));
        return identityBean;
    }

    public static String b(String str) {
        return TextUtils.isEmpty(str) ? "" : "长期".equals(str) ? str : str.substring(0, 2) + a(str.length() - 2);
    }

    public static String c(String str) {
        return TextUtils.isEmpty(str) ? "" : str.substring(0, 2) + a(str.length() - 2);
    }

    public static String d(String str) {
        return TextUtils.isEmpty(str) ? "" : a(str.length() - 1) + str.substring(str.length() - 1, str.length());
    }

    public static String e(String str) {
        return TextUtils.isEmpty(str) ? "" : str.substring(0, 1) + a(str.length() - 1);
    }

    public static String f(String str) {
        return TextUtils.isEmpty(str) ? "" : ("Female".equalsIgnoreCase(str) || "Male".equalsIgnoreCase(str)) ? str.substring(0, 1) : str;
    }

    public static String g(String str) {
        return TextUtils.isEmpty(str) ? "" : a(str.length() - 3) + str.substring(str.length() - 3, str.length());
    }

    public static String h(String str) {
        return TextUtils.isEmpty(str) ? "" : str.substring(0, 1) + a(str.length() - 2) + str.substring(str.length() - 1, str.length());
    }

    public static String a(String str) {
        return TextUtils.isEmpty(str) ? "" : str.substring(0, 2) + a(str.length() - 2);
    }

    public static String a(int i) {
        String str = "";
        for (int i2 = 0; i2 < i; i2++) {
            str = str + "*";
        }
        return str;
    }
}
