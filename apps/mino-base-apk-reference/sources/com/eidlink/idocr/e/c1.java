package com.eidlink.idocr.e;

import com.dtf.voice.constant.SDKConstants;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.SimpleTimeZone;
import java.util.TimeZone;

/* compiled from: ASN1GeneralizedTime.java */
/* loaded from: classes.dex */
public class c1 extends m1 {
    public byte[] V;

    public c1(String str) {
        this.V = nk.a(str);
        try {
            k();
        } catch (ParseException e) {
            throw new IllegalArgumentException("invalid date string: " + e.getMessage());
        }
    }

    public final String a(int i) {
        return i < 10 ? "0" + i : Integer.toString(i);
    }

    public final boolean b(int i) {
        byte b;
        byte[] bArr = this.V;
        return bArr.length > i && (b = bArr[i]) >= 48 && b <= 57;
    }

    @Override // com.eidlink.idocr.e.m1
    public int f() {
        int length = this.V.length;
        return v3.a(length) + 1 + length;
    }

    @Override // com.eidlink.idocr.e.m1
    public boolean g() {
        return false;
    }

    @Override // com.eidlink.idocr.e.m1
    public m1 h() {
        return new q2(this.V);
    }

    @Override // com.eidlink.idocr.e.g1
    public int hashCode() {
        return fk.b(this.V);
    }

    public final String j() {
        String str;
        TimeZone timeZone = TimeZone.getDefault();
        int rawOffset = timeZone.getRawOffset();
        if (rawOffset < 0) {
            rawOffset = -rawOffset;
            str = "-";
        } else {
            str = "+";
        }
        int i = rawOffset / 3600000;
        int i2 = (rawOffset - (((i * 60) * 60) * 1000)) / SDKConstants.RECORD_MAX_DURATION;
        try {
            if (timeZone.useDaylightTime() && timeZone.inDaylightTime(k())) {
                i += str.equals("+") ? 1 : -1;
            }
        } catch (ParseException unused) {
        }
        return "GMT" + str + a(i) + ":" + a(i2);
    }

    public Date k() {
        SimpleDateFormat simpleDateFormat;
        char cCharAt;
        String strB = nk.b(this.V);
        if (strB.endsWith("Z")) {
            simpleDateFormat = m() ? new SimpleDateFormat("yyyyMMddHHmmss.SSS'Z'") : o() ? new SimpleDateFormat("yyyyMMddHHmmss'Z'") : n() ? new SimpleDateFormat("yyyyMMddHHmm'Z'") : new SimpleDateFormat("yyyyMMddHH'Z'");
            simpleDateFormat.setTimeZone(new SimpleTimeZone(0, "Z"));
        } else if (strB.indexOf(45) > 0 || strB.indexOf(43) > 0) {
            strB = l();
            simpleDateFormat = m() ? new SimpleDateFormat("yyyyMMddHHmmss.SSSz") : o() ? new SimpleDateFormat("yyyyMMddHHmmssz") : n() ? new SimpleDateFormat("yyyyMMddHHmmz") : new SimpleDateFormat("yyyyMMddHHz");
            simpleDateFormat.setTimeZone(new SimpleTimeZone(0, "Z"));
        } else {
            simpleDateFormat = m() ? new SimpleDateFormat("yyyyMMddHHmmss.SSS") : o() ? new SimpleDateFormat("yyyyMMddHHmmss") : n() ? new SimpleDateFormat("yyyyMMddHHmm") : new SimpleDateFormat("yyyyMMddHH");
            simpleDateFormat.setTimeZone(new SimpleTimeZone(0, TimeZone.getDefault().getID()));
        }
        if (m()) {
            String strSubstring = strB.substring(14);
            int i = 1;
            while (i < strSubstring.length() && '0' <= (cCharAt = strSubstring.charAt(i)) && cCharAt <= '9') {
                i++;
            }
            int i2 = i - 1;
            if (i2 > 3) {
                strB = strB.substring(0, 14) + (strSubstring.substring(0, 4) + strSubstring.substring(i));
            } else if (i2 == 1) {
                strB = strB.substring(0, 14) + (strSubstring.substring(0, i) + "00" + strSubstring.substring(i));
            } else if (i2 == 2) {
                strB = strB.substring(0, 14) + (strSubstring.substring(0, i) + "0" + strSubstring.substring(i));
            }
        }
        return simpleDateFormat.parse(strB);
    }

    public String l() {
        String strB = nk.b(this.V);
        if (strB.charAt(strB.length() - 1) == 'Z') {
            return strB.substring(0, strB.length() - 1) + "GMT+00:00";
        }
        int length = strB.length() - 5;
        char cCharAt = strB.charAt(length);
        if (cCharAt == '-' || cCharAt == '+') {
            int i = length + 3;
            return strB.substring(0, length) + "GMT" + strB.substring(length, i) + ":" + strB.substring(i);
        }
        int length2 = strB.length() - 3;
        char cCharAt2 = strB.charAt(length2);
        return (cCharAt2 == '-' || cCharAt2 == '+') ? strB.substring(0, length2) + "GMT" + strB.substring(length2) + ":00" : strB + j();
    }

    public boolean m() {
        int i = 0;
        while (true) {
            byte[] bArr = this.V;
            if (i == bArr.length) {
                return false;
            }
            if (bArr[i] == 46 && i == 14) {
                return true;
            }
            i++;
        }
    }

    public boolean n() {
        return b(10) && b(11);
    }

    public boolean o() {
        return b(12) && b(13);
    }

    @Override // com.eidlink.idocr.e.m1
    public void a(k1 k1Var) {
        k1Var.a(24, this.V);
    }

    @Override // com.eidlink.idocr.e.m1
    public boolean a(m1 m1Var) {
        if (m1Var instanceof c1) {
            return fk.a(this.V, ((c1) m1Var).V);
        }
        return false;
    }

    public c1(byte[] bArr) {
        this.V = bArr;
    }
}
