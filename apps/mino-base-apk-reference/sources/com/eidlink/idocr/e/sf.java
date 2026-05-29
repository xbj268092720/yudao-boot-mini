package com.eidlink.idocr.e;

import java.math.BigInteger;

/* compiled from: GLVTypeBParameters.java */
/* loaded from: classes.dex */
public class sf {
    public final BigInteger a;
    public final BigInteger b;
    public final BigInteger c;
    public final BigInteger d;
    public final BigInteger e;
    public final BigInteger f;
    public final BigInteger g;
    public final int h;

    public sf(BigInteger bigInteger, BigInteger bigInteger2, BigInteger[] bigIntegerArr, BigInteger[] bigIntegerArr2, BigInteger bigInteger3, BigInteger bigInteger4, int i) {
        a(bigIntegerArr, com.alipay.sdk.m.c0.c.c);
        a(bigIntegerArr2, com.alipay.sdk.m.c0.c.d);
        this.a = bigInteger;
        this.b = bigIntegerArr[0];
        this.c = bigIntegerArr[1];
        this.d = bigIntegerArr2[0];
        this.e = bigIntegerArr2[1];
        this.f = bigInteger3;
        this.g = bigInteger4;
        this.h = i;
    }

    public static void a(BigInteger[] bigIntegerArr, String str) {
        if (bigIntegerArr == null || bigIntegerArr.length != 2 || bigIntegerArr[0] == null || bigIntegerArr[1] == null) {
            throw new IllegalArgumentException("'" + str + "' must consist of exactly 2 (non-null) values");
        }
    }

    public int b() {
        return this.h;
    }

    public BigInteger c() {
        return this.f;
    }

    public BigInteger d() {
        return this.g;
    }

    public BigInteger e() {
        return this.b;
    }

    public BigInteger f() {
        return this.c;
    }

    public BigInteger g() {
        return this.d;
    }

    public BigInteger h() {
        return this.e;
    }

    public BigInteger a() {
        return this.a;
    }
}
