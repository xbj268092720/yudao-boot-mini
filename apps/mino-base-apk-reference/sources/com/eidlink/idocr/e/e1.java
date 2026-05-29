package com.eidlink.idocr.e;

import com.google.common.primitives.UnsignedBytes;
import java.math.BigInteger;

/* compiled from: ASN1Integer.java */
/* loaded from: classes.dex */
public class e1 extends m1 {
    public final byte[] V;

    public e1(long j) {
        this.V = BigInteger.valueOf(j).toByteArray();
    }

    public static e1 a(Object obj) {
        if (obj == null || (obj instanceof e1)) {
            return (e1) obj;
        }
        if (!(obj instanceof byte[])) {
            throw new IllegalArgumentException("illegal object in getInstance: " + obj.getClass().getName());
        }
        try {
            return (e1) m1.a((byte[]) obj);
        } catch (Exception e) {
            throw new IllegalArgumentException("encoding error in getInstance: " + e.toString());
        }
    }

    public static boolean b(byte[] bArr) {
        if (bArr.length > 1) {
            byte b = bArr[0];
            if (b == 0 && (bArr[1] & 128) == 0) {
                return true;
            }
            if (b == -1 && (bArr[1] & 128) != 0) {
                return true;
            }
        }
        return false;
    }

    @Override // com.eidlink.idocr.e.m1
    public int f() {
        return v3.a(this.V.length) + 1 + this.V.length;
    }

    @Override // com.eidlink.idocr.e.m1
    public boolean g() {
        return false;
    }

    @Override // com.eidlink.idocr.e.g1
    public int hashCode() {
        int i = 0;
        int i2 = 0;
        while (true) {
            byte[] bArr = this.V;
            if (i == bArr.length) {
                return i2;
            }
            i2 ^= (bArr[i] & UnsignedBytes.MAX_VALUE) << (i % 4);
            i++;
        }
    }

    public BigInteger j() {
        return new BigInteger(1, this.V);
    }

    public BigInteger k() {
        return new BigInteger(this.V);
    }

    public String toString() {
        return k().toString();
    }

    public e1(BigInteger bigInteger) {
        this.V = bigInteger.toByteArray();
    }

    public e1(byte[] bArr) {
        this(bArr, true);
    }

    public e1(byte[] bArr, boolean z) {
        if (!mk.b("org.eid_bc.bouncycastle.asn1.allow_unsafe_integer") && b(bArr)) {
            throw new IllegalArgumentException("malformed integer");
        }
        this.V = z ? fk.a(bArr) : bArr;
    }

    public static e1 a(t1 t1Var, boolean z) {
        m1 m1VarJ = t1Var.j();
        if (!z && !(m1VarJ instanceof e1)) {
            return new e1(i1.a((Object) m1VarJ).j());
        }
        return a((Object) m1VarJ);
    }

    @Override // com.eidlink.idocr.e.m1
    public void a(k1 k1Var) {
        k1Var.a(2, this.V);
    }

    @Override // com.eidlink.idocr.e.m1
    public boolean a(m1 m1Var) {
        if (m1Var instanceof e1) {
            return fk.a(this.V, ((e1) m1Var).V);
        }
        return false;
    }
}
