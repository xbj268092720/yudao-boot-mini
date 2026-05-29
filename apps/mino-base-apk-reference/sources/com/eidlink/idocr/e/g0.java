package com.eidlink.idocr.e;

import android.text.TextUtils;
import androidx.exifinterface.media.ExifInterface;
import com.eidlink.idocr.sdk.bean.IdentityBean;
import java.util.Arrays;
import java.util.List;
import java.util.Locale;

/* compiled from: IdentityUtil.java */
/* loaded from: classes.dex */
public class g0 {
    public static String a = "01";
    public static String b = "I";
    public static String c = "Y";
    public static String d = "J";

    public static Integer a(String str) {
        int[] iArr = {0, 1, 2, 3, 4, 5, 6, 7, 8, 9, 0, 0, 10, 11, 12, 13, 14, 15, 16, 17, 18, 19, 20, 21, 22, 23, 24, 25, 26, 27, 28, 29, 30, 31, 32, 33, 34, 35};
        String[] strArr = {"0", "1", "2", ExifInterface.GPS_MEASUREMENT_3D, "4", "5", "6", "7", "8", "9", "<", " ", ExifInterface.GPS_MEASUREMENT_IN_PROGRESS, "B", "C", "D", ExifInterface.LONGITUDE_EAST, "F", "G", "H", "I", "J", "K", "L", "M", "N", "O", "P", "Q", "R", ExifInterface.LATITUDE_SOUTH, ExifInterface.GPS_DIRECTION_TRUE, "U", ExifInterface.GPS_MEASUREMENT_INTERRUPTED, ExifInterface.LONGITUDE_WEST, "X", "Y", "Z"};
        int[] iArr2 = {7, 3, 1};
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        String upperCase = str.toUpperCase(Locale.ROOT);
        List listAsList = Arrays.asList(strArr);
        int i = 0;
        for (int i2 = 0; i2 < upperCase.length(); i2++) {
            int iIndexOf = listAsList.indexOf(String.valueOf(upperCase.charAt(i2)));
            if (iIndexOf != -1) {
                i += iArr[iIndexOf] * iArr2[i2 % 3];
            }
        }
        if (i == 0) {
            return null;
        }
        return Integer.valueOf(i % 10);
    }

    public static String a(int i) {
        if (i == 98) {
            return "外国血统中国籍人士";
        }
        switch (i) {
            case 1:
                return "汉";
            case 2:
                return "蒙古";
            case 3:
                return "回";
            case 4:
                return "藏";
            case 5:
                return "维吾尔";
            case 6:
                return "苗";
            case 7:
                return "彝";
            case 8:
                return "壮";
            case 9:
                return "布依";
            case 10:
                return "朝鲜";
            case 11:
                return "满";
            case 12:
                return "侗";
            case 13:
                return "瑶";
            case 14:
                return "白";
            case 15:
                return "土家";
            case 16:
                return "哈尼";
            case 17:
                return "哈萨克";
            case 18:
                return "傣";
            case 19:
                return "黎";
            case 20:
                return "傈僳";
            case 21:
                return "佤";
            case 22:
                return "畲";
            case 23:
                return "高山";
            case 24:
                return "拉祜";
            case 25:
                return "水";
            case 26:
                return "东乡";
            case 27:
                return "纳西";
            case 28:
                return "景颇";
            case 29:
                return "柯尔克孜";
            case 30:
                return "土";
            case 31:
                return "达斡尔";
            case 32:
                return "仫佬";
            case 33:
                return "羌";
            case 34:
                return "布朗";
            case 35:
                return "撒拉";
            case 36:
                return "毛南";
            case 37:
                return "仡佬";
            case 38:
                return "锡伯";
            case 39:
                return "阿昌";
            case 40:
                return "普米";
            case 41:
                return "塔吉克";
            case 42:
                return "怒";
            case 43:
                return "乌孜别克";
            case 44:
                return "俄罗斯";
            case 45:
                return "鄂温克";
            case 46:
                return "德昂";
            case 47:
                return "保安";
            case 48:
                return "裕固";
            case 49:
                return "京";
            case 50:
                return "塔塔尔";
            case 51:
                return "独龙";
            case 52:
                return "鄂伦春";
            case 53:
                return "赫哲";
            case 54:
                return "门巴";
            case 55:
                return "珞巴";
            case 56:
                return "基诺";
            default:
                return "其他";
        }
    }

    public static IdentityBean b(String str) {
        IdentityBean identityBeanA;
        int i;
        b0.a("getIdentity:" + str, b0.c);
        int i2 = s.y ? 0 : 28;
        IdentityBean identityBean = null;
        if (!s.y && str.length() != 512 && str.length() != 514) {
            b0.a("getIdentity:" + str, b0.c);
            return null;
        }
        if (s.y && (TextUtils.isEmpty(str) || str.length() < 540)) {
            return null;
        }
        try {
            identityBeanA = new IdentityBean();
            i = 540 - i2;
        } catch (Exception e) {
            e = e;
        }
        try {
            String strSubstring = str.substring(28 - i2, i);
            if (str.length() >= 2588) {
                identityBeanA.setPicture(str.substring(i, 2588 - i2));
            }
            String str2 = new String(c(strSubstring), "UTF-16LE");
            b0.a("TmpStr:  ".concat(str2), b0.c);
            String str3 = new String(str2.getBytes("UTF-8"));
            b0.a("TmpStr:  ".concat(str3), b0.c);
            String strTrim = str3.substring(124, 125).trim();
            if (TextUtils.isEmpty(strTrim)) {
                b0.a("DATA:大陆身份证" + str3.length(), b0.c);
                b(str3, identityBeanA);
            } else if (d.equalsIgnoreCase(strTrim)) {
                b0.a("DATA:港澳台身份证" + str3.length(), b0.c);
                a(str3, identityBeanA);
            } else if (b.equalsIgnoreCase(strTrim)) {
                b0.a("DATA:外国人永久身份证" + str3.length(), b0.c);
                c(str3, identityBeanA);
            } else if (c.equalsIgnoreCase(strTrim)) {
                b0.a("DATA:外国人永久身份证新" + str3.length(), b0.c);
                d(str3, identityBeanA);
            }
        } catch (Exception e2) {
            e = e2;
            identityBean = identityBeanA;
            b0.a(e);
            identityBeanA = identityBean;
            if (str.length() >= 2592) {
                identityBeanA = c0.a(identityBeanA);
            }
            if (str.length() == 514) {
                identityBeanA = c0.a(identityBeanA);
            }
            b0.a("getIdentity:" + identityBeanA.toString(), b0.c);
            return identityBeanA;
        }
        if (str.length() >= 2592 && str.substring(2590, 2592).equals("01")) {
            identityBeanA = c0.a(identityBeanA);
        }
        if (str.length() == 514 && str.substring(512, 514).equals("01")) {
            identityBeanA = c0.a(identityBeanA);
        }
        b0.a("getIdentity:" + identityBeanA.toString(), b0.c);
        return identityBeanA;
    }

    public static void c(String str, IdentityBean identityBean) {
        try {
            identityBean.setEnName(str.substring(0, 60).trim());
            if (str.substring(60, 61).trim().equals("1")) {
                identityBean.setSex("男");
            } else {
                identityBean.setSex("女");
            }
            identityBean.setIdnum(str.substring(61, 76).trim());
            identityBean.setCountryCode(str.substring(76, 79).trim());
            identityBean.setName(str.substring(79, 94).trim());
            String strTrim = str.substring(94, 102).trim();
            identityBean.setBeginTime(strTrim);
            identityBean.setEndTime(str.substring(102, 110).trim());
            identityBean.setBirthDate(str.substring(110, 118).trim());
            identityBean.setPaperVersion(str.substring(118, 120).trim());
            identityBean.setIssueOrgCode(str.substring(120, 124).trim());
            if (Integer.valueOf(strTrim).intValue() >= 20190601) {
                identityBean.setSigningOrganization("中华人民共和国国家移民管理局");
            } else {
                identityBean.setSigningOrganization("公安部/Ministry of Public Security");
            }
            identityBean.setClassify("1");
            identityBean.setIdType("13");
        } catch (Exception unused) {
        }
    }

    public static void d(String str, IdentityBean identityBean) {
        try {
            identityBean.setClassify("1");
            identityBean.setIdType("13");
            String strTrim = str.substring(0, 15).trim();
            String strA = "";
            if ("无中文姓名".equals(strTrim)) {
                strTrim = "";
            }
            identityBean.setName(strTrim);
            if (str.substring(15, 16).equals("1")) {
                identityBean.setSex("男");
            } else {
                identityBean.setSex("女");
            }
            identityBean.setSigningTimes(str.substring(16, 18).trim());
            identityBean.setBirthDate(str.substring(18, 26).trim());
            identityBean.setIdnum(str.substring(61, 79).trim());
            identityBean.setSigningOrganization("中华人民共和国国家移民管理局");
            identityBean.setBeginTime(str.substring(94, 102).trim());
            identityBean.setEndTime(str.substring(102, 110).trim());
            String strSubstring = str.substring(26, 61);
            String strSubstring2 = str.substring(110, 121);
            if (!TextUtils.isEmpty(strSubstring2)) {
                strSubstring = strSubstring + strSubstring2;
            }
            identityBean.setEnName(strSubstring.trim());
            identityBean.setCountryCode(str.substring(121, 124).trim());
            String strTrim2 = str.substring(125, 128).trim();
            String strTrim3 = identityBean.getIdnum().trim();
            String strTrim4 = identityBean.getCountryCode().trim();
            if (!TextUtils.isEmpty(strTrim2) && strTrim2.length() == 3 && !TextUtils.isEmpty(strTrim3) && !TextUtils.isEmpty(strTrim4)) {
                strA = a(strTrim3, strTrim2, strTrim4);
            }
            identityBean.setOtherIdNum(strA);
        } catch (Exception unused) {
        }
    }

    public static String a(String str, String str2, String str3) {
        StringBuilder sb = new StringBuilder();
        sb.append(str3).append(str.substring(1, 3)).append(str2.substring(0, 2)).append(str.substring(8, 14)).append(str2.substring(2, 3));
        Integer numA = a(sb.toString());
        if (numA == null) {
            return "";
        }
        sb.append(numA);
        return sb.toString();
    }

    public static void a(String str, IdentityBean identityBean) {
        try {
            identityBean.setIdType("14");
            identityBean.setClassify("1");
            identityBean.setName(str.substring(0, 15).trim());
            try {
                if (str.substring(15, 16).trim().equals("1")) {
                    identityBean.setSex("男");
                } else {
                    identityBean.setSex("女");
                }
            } catch (Exception e) {
                identityBean.setSex("");
                b0.a(e);
            }
            identityBean.setBirthDate(str.substring(18, 26).trim());
            identityBean.setAddress(str.substring(26, 61).trim());
            identityBean.setIdnum(str.substring(61, 79).trim());
            identityBean.setSigningOrganization(str.substring(79, 94).trim());
            identityBean.setBeginTime(str.substring(94, 102).trim());
            identityBean.setEndTime(str.substring(102, 110).trim());
            identityBean.setOtherIdNum(str.substring(110, 119).trim());
            identityBean.setSigningTimes(str.substring(119, 121).trim());
        } catch (Exception unused) {
        }
    }

    public static byte[] c(String str) {
        int length = str.length();
        byte[] bArr = new byte[length / 2];
        for (int i = 0; i < length; i += 2) {
            bArr[i / 2] = (byte) ((Character.digit(str.charAt(i), 16) << 4) + Character.digit(str.charAt(i + 1), 16));
        }
        return bArr;
    }

    public static void b(String str, IdentityBean identityBean) {
        String strTrim = str.substring(61, 79).trim();
        identityBean.setIdnum(strTrim);
        if (!TextUtils.isEmpty(strTrim) && (strTrim.startsWith("81") || strTrim.startsWith("82") || strTrim.startsWith("83"))) {
            a(str, identityBean);
            return;
        }
        try {
            if (TextUtils.isEmpty(str.substring(16, 18).trim())) {
                identityBean.setNation("其他");
            } else {
                identityBean.setNation(a(Integer.parseInt(str.substring(16, 18).trim())).trim());
            }
        } catch (Exception e) {
            identityBean.setNation("其他");
            b0.a(e);
        }
        identityBean.setIdType(a);
        try {
            if (str.substring(15, 16).trim().equals("1")) {
                identityBean.setSex("男");
            } else {
                identityBean.setSex("女");
            }
        } catch (Exception e2) {
            identityBean.setSex("");
            b0.a(e2);
        }
        identityBean.setName(str.substring(0, 15).trim());
        identityBean.setBirthDate(str.substring(18, 26).trim());
        identityBean.setAddress(str.substring(26, 61).trim());
        identityBean.setSigningOrganization(str.substring(79, 94).trim());
        identityBean.setBeginTime(str.substring(94, 102).trim());
        identityBean.setEndTime(str.substring(102, 110).trim());
        identityBean.setClassify("1");
    }
}
