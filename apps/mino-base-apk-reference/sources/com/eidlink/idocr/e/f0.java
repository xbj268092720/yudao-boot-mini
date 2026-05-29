package com.eidlink.idocr.e;

import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Date;
import java.util.TimeZone;

/* compiled from: EidTimeUtil.java */
/* loaded from: classes.dex */
public class f0 {
    public static String a(long j) {
        return new SimpleDateFormat("yyyyMMddHHmmss").format(new Date(j));
    }

    public static String b() {
        int timeInMillis;
        long timeInMillis2;
        Calendar calendar = Calendar.getInstance();
        int i = calendar.get(1);
        int i2 = calendar.get(2) + 1;
        int i3 = calendar.get(5);
        calendar.get(11);
        calendar.get(12);
        calendar.get(13);
        calendar.get(14);
        Calendar calendar2 = Calendar.getInstance();
        if (i2 < 7) {
            calendar2.set(i, 0, 1, 0, 0, 0);
            timeInMillis = (int) (((calendar.getTimeInMillis() - calendar2.getTimeInMillis()) / 1000) + 86400);
            if (i2 == 1 && i3 == 1) {
                timeInMillis2 = (calendar.getTimeInMillis() - calendar2.getTimeInMillis()) / 1000;
                timeInMillis = (int) timeInMillis2;
            }
        } else {
            calendar2.set(i, 6, 1, 0, 0, 0);
            timeInMillis = (int) (((calendar.getTimeInMillis() - calendar2.getTimeInMillis()) / 1000) + 86400);
            if (i2 == 7 && i3 == 1) {
                timeInMillis2 = (calendar.getTimeInMillis() - calendar2.getTimeInMillis()) / 1000;
                timeInMillis = (int) timeInMillis2;
            }
        }
        String hexString = Integer.toHexString(timeInMillis);
        int length = 6 - hexString.length();
        StringBuilder sb = new StringBuilder();
        for (int i4 = 0; i4 < length; i4++) {
            sb.append("0");
        }
        sb.append(hexString);
        b0.a("getReqTime：" + sb.toString(), b0.c);
        return sb.toString();
    }

    public static String c() {
        if (s.c() == 8) {
            return b();
        }
        Calendar calendar = Calendar.getInstance();
        int i = calendar.get(1);
        int i2 = calendar.get(2) + 1;
        int i3 = calendar.get(5);
        int i4 = calendar.get(11);
        int i5 = calendar.get(12);
        int i6 = calendar.get(13);
        int i7 = calendar.get(14);
        String hexString = Integer.toHexString(i);
        String hexString2 = Integer.toHexString(i2);
        b0.a("年：" + hexString2.length(), b0.c);
        String hexString3 = Integer.toHexString(i3);
        if (hexString3.length() < 2) {
            hexString3 = "0" + hexString3;
        }
        String hexString4 = Integer.toHexString(i4);
        if (hexString4.length() < 2) {
            hexString4 = "0" + hexString4;
        }
        String hexString5 = Integer.toHexString(i5);
        if (hexString5.length() < 2) {
            hexString5 = "0" + hexString5;
        }
        String hexString6 = Integer.toHexString(i6);
        if (hexString6.length() < 2) {
            hexString6 = "0" + hexString6;
        }
        String hexString7 = Integer.toHexString(i7);
        if (hexString7.length() == 1) {
            hexString7 = "000" + hexString7;
        }
        if (hexString7.length() == 2) {
            hexString7 = "00" + hexString7;
        }
        if (hexString7.length() == 3) {
            hexString7 = "0" + hexString7;
        }
        StringBuilder sb = new StringBuilder();
        sb.append(hexString).append(hexString2).append(hexString3).append(hexString4).append(hexString5).append(hexString6).append(hexString7);
        b0.a("getReqTime：" + sb.toString(), b0.c);
        return sb.toString();
    }

    public static String a() {
        SimpleDateFormat simpleDateFormat = new SimpleDateFormat("yyyyMMddHHmmss");
        simpleDateFormat.setTimeZone(TimeZone.getTimeZone("GMT+08"));
        return simpleDateFormat.format(new Date());
    }

    public static long a(String str) {
        SimpleDateFormat simpleDateFormat = new SimpleDateFormat("yyyyMMddHHmmss");
        simpleDateFormat.setTimeZone(TimeZone.getTimeZone("GMT+08"));
        return simpleDateFormat.parse(str).getTime();
    }

    public static String b(long j) {
        SimpleDateFormat simpleDateFormat = new SimpleDateFormat("yyyyMMddHHmmss");
        simpleDateFormat.setTimeZone(TimeZone.getTimeZone("GMT+08"));
        return simpleDateFormat.format(new Date(new Long(j).longValue()));
    }
}
