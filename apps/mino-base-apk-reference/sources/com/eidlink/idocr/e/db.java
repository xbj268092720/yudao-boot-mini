package com.eidlink.idocr.e;

import java.math.BigInteger;

/* compiled from: SimpleBigDecimal.java */
/* loaded from: classes.dex */
public class db {
    public final BigInteger a;
    public final int b;

    public db(BigInteger bigInteger, int i) {
        if (i < 0) {
            throw new IllegalArgumentException("scale may not be negative");
        }
        this.a = bigInteger;
        this.b = i;
    }

    public db a(int i) {
        if (i < 0) {
            throw new IllegalArgumentException("scale may not be negative");
        }
        int i2 = this.b;
        return i == i2 ? this : new db(this.a.shiftLeft(i - i2), i);
    }

    public final void b(db dbVar) {
        if (this.b != dbVar.b) {
            throw new IllegalArgumentException("Only SimpleBigDecimal of same scale allowed in arithmetic operations");
        }
    }

    public db c() {
        return new db(this.a.negate(), this.b);
    }

    public BigInteger d() {
        return a(new db(ta.b, 1).a(this.b)).a();
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof db)) {
            return false;
        }
        db dbVar = (db) obj;
        return this.a.equals(dbVar.a) && this.b == dbVar.b;
    }

    public int hashCode() {
        return this.a.hashCode() ^ this.b;
    }

    public String toString() {
        if (this.b == 0) {
            return this.a.toString();
        }
        BigInteger bigIntegerA = a();
        BigInteger bigIntegerSubtract = this.a.subtract(bigIntegerA.shiftLeft(this.b));
        if (this.a.signum() == -1) {
            bigIntegerSubtract = ta.b.shiftLeft(this.b).subtract(bigIntegerSubtract);
        }
        if (bigIntegerA.signum() == -1 && !bigIntegerSubtract.equals(ta.a)) {
            bigIntegerA = bigIntegerA.add(ta.b);
        }
        String string = bigIntegerA.toString();
        char[] cArr = new char[this.b];
        String string2 = bigIntegerSubtract.toString(2);
        int length = string2.length();
        int i = this.b - length;
        for (int i2 = 0; i2 < i; i2++) {
            cArr[i2] = '0';
        }
        for (int i3 = 0; i3 < length; i3++) {
            cArr[i + i3] = string2.charAt(i3);
        }
        String str = new String(cArr);
        StringBuffer stringBuffer = new StringBuffer(string);
        stringBuffer.append(".");
        stringBuffer.append(str);
        return stringBuffer.toString();
    }

    public db c(db dbVar) {
        return a(dbVar.c());
    }

    public db b(BigInteger bigInteger) {
        return new db(this.a.subtract(bigInteger.shiftLeft(this.b)), this.b);
    }

    public int b() {
        return this.b;
    }

    public db a(db dbVar) {
        b(dbVar);
        return new db(this.a.add(dbVar.a), this.b);
    }

    public int a(BigInteger bigInteger) {
        return this.a.compareTo(bigInteger.shiftLeft(this.b));
    }

    public BigInteger a() {
        return this.a.shiftRight(this.b);
    }
}
