package com.alipay.alipaysecuritysdk.modules.x;

/* compiled from: HttpException.java */
/* loaded from: classes.dex */
public class e2 extends Exception {
    public int a;
    public String b;

    public e2(Integer num, String str) {
        super(a(num, str));
        this.a = num.intValue();
        this.b = str;
    }

    public static String a(Integer num, String str) {
        StringBuilder sb = new StringBuilder("Http Transport error");
        if (num != null) {
            sb.append("[").append(num).append("]");
        }
        sb.append(" : ");
        if (str != null) {
            sb.append(str);
        }
        return sb.toString();
    }
}
