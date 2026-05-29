package com.eidlink.idocr.e;

import com.eidlink.idocr.e.va;
import com.eidlink.idocr.e.xa;
import java.math.BigInteger;
import java.util.Hashtable;
import java.util.Random;

/* compiled from: ECCurve.java */
/* loaded from: classes.dex */
public abstract class ua {
    public uf a;
    public va b;
    public va c;
    public BigInteger d;
    public BigInteger e;
    public int f = 0;
    public pf g = null;
    public wa h = null;

    /* compiled from: ECCurve.java */
    public static abstract class b extends ua {
        public b(BigInteger bigInteger) {
            super(vf.a(bigInteger));
        }

        @Override // com.eidlink.idocr.e.ua
        public xa a(int i, BigInteger bigInteger) {
            va vaVarA = a(bigInteger);
            va vaVarI = vaVarA.j().a(this.b).c(vaVarA).a(this.c).i();
            if (vaVarI == null) {
                throw new IllegalArgumentException("Invalid point compression");
            }
            if (vaVarI.k() != (i == 1)) {
                vaVarI = vaVarI.h();
            }
            return a(vaVarA, vaVarI, true);
        }
    }

    /* compiled from: ECCurve.java */
    public class c {
        public int a;
        public pf b;
        public wa c;

        public c(int i, pf pfVar, wa waVar) {
            this.a = i;
            this.b = pfVar;
            this.c = waVar;
        }

        public c a(pf pfVar) {
            this.b = pfVar;
            return this;
        }

        public ua a() {
            if (!ua.this.a(this.a)) {
                throw new IllegalStateException("unsupported coordinate system");
            }
            ua uaVarA = ua.this.a();
            if (uaVarA == ua.this) {
                throw new IllegalStateException("implementation returned current curve");
            }
            synchronized (uaVarA) {
                uaVarA.f = this.a;
                uaVarA.g = this.b;
                uaVarA.h = this.c;
            }
            return uaVarA;
        }
    }

    /* compiled from: ECCurve.java */
    public static class d extends a {
        public int j;
        public int k;
        public int l;
        public int m;
        public xa.c n;

        public d(int i, int i2, BigInteger bigInteger, BigInteger bigInteger2, BigInteger bigInteger3, BigInteger bigInteger4) {
            this(i, i2, 0, 0, bigInteger, bigInteger2, bigInteger3, bigInteger4);
        }

        @Override // com.eidlink.idocr.e.ua
        public ua a() {
            return new d(this.j, this.k, this.l, this.m, this.b, this.c, this.d, this.e);
        }

        @Override // com.eidlink.idocr.e.ua
        public boolean a(int i) {
            return i == 0 || i == 1 || i == 6;
        }

        @Override // com.eidlink.idocr.e.ua
        public wa c() {
            return n() ? new ib() : super.c();
        }

        @Override // com.eidlink.idocr.e.ua
        public int i() {
            return this.j;
        }

        @Override // com.eidlink.idocr.e.ua
        public xa j() {
            return this.n;
        }

        public d(int i, int i2, int i3, int i4, BigInteger bigInteger, BigInteger bigInteger2, BigInteger bigInteger3, BigInteger bigInteger4) {
            super(i, i2, i3, i4);
            this.j = i;
            this.k = i2;
            this.l = i3;
            this.m = i4;
            this.d = bigInteger3;
            this.e = bigInteger4;
            this.n = new xa.c(this, null, null);
            this.b = a(bigInteger);
            this.c = a(bigInteger2);
            this.f = 6;
        }

        @Override // com.eidlink.idocr.e.ua
        public va a(BigInteger bigInteger) {
            return new va.a(this.j, this.k, this.l, this.m, bigInteger);
        }

        @Override // com.eidlink.idocr.e.ua
        public xa a(va vaVar, va vaVar2, boolean z) {
            return new xa.c(this, vaVar, vaVar2, z);
        }

        @Override // com.eidlink.idocr.e.ua
        public xa a(va vaVar, va vaVar2, va[] vaVarArr, boolean z) {
            return new xa.c(this, vaVar, vaVar2, vaVarArr, z);
        }

        public d(int i, int i2, int i3, int i4, va vaVar, va vaVar2, BigInteger bigInteger, BigInteger bigInteger2) {
            super(i, i2, i3, i4);
            this.j = i;
            this.k = i2;
            this.l = i3;
            this.m = i4;
            this.d = bigInteger;
            this.e = bigInteger2;
            this.n = new xa.c(this, null, null);
            this.b = vaVar;
            this.c = vaVar2;
            this.f = 6;
        }
    }

    /* compiled from: ECCurve.java */
    public static class e extends b {
        public BigInteger i;
        public BigInteger j;
        public xa.d k;

        public e(BigInteger bigInteger, BigInteger bigInteger2, BigInteger bigInteger3) {
            this(bigInteger, bigInteger2, bigInteger3, null, null);
        }

        @Override // com.eidlink.idocr.e.ua
        public ua a() {
            return new e(this.i, this.j, this.b, this.c, this.d, this.e);
        }

        @Override // com.eidlink.idocr.e.ua
        public boolean a(int i) {
            return i == 0 || i == 1 || i == 2 || i == 4;
        }

        @Override // com.eidlink.idocr.e.ua
        public xa b(xa xaVar) {
            int iG;
            return (this == xaVar.e() || g() != 2 || xaVar.l() || !((iG = xaVar.e().g()) == 2 || iG == 3 || iG == 4)) ? super.b(xaVar) : new xa.d(this, a(xaVar.b.l()), a(xaVar.c.l()), new va[]{a(xaVar.d[0].l())}, xaVar.e);
        }

        @Override // com.eidlink.idocr.e.ua
        public int i() {
            return this.i.bitLength();
        }

        @Override // com.eidlink.idocr.e.ua
        public xa j() {
            return this.k;
        }

        public e(BigInteger bigInteger, BigInteger bigInteger2, BigInteger bigInteger3, BigInteger bigInteger4, BigInteger bigInteger5) {
            super(bigInteger);
            this.i = bigInteger;
            this.j = va.b.e(bigInteger);
            this.k = new xa.d(this, null, null);
            this.b = a(bigInteger2);
            this.c = a(bigInteger3);
            this.d = bigInteger4;
            this.e = bigInteger5;
            this.f = 4;
        }

        @Override // com.eidlink.idocr.e.ua
        public va a(BigInteger bigInteger) {
            return new va.b(this.i, this.j, bigInteger);
        }

        @Override // com.eidlink.idocr.e.ua
        public xa a(va vaVar, va vaVar2, boolean z) {
            return new xa.d(this, vaVar, vaVar2, z);
        }

        @Override // com.eidlink.idocr.e.ua
        public xa a(va vaVar, va vaVar2, va[] vaVarArr, boolean z) {
            return new xa.d(this, vaVar, vaVar2, vaVarArr, z);
        }

        public e(BigInteger bigInteger, BigInteger bigInteger2, va vaVar, va vaVar2, BigInteger bigInteger3, BigInteger bigInteger4) {
            super(bigInteger);
            this.i = bigInteger;
            this.j = bigInteger2;
            this.k = new xa.d(this, null, null);
            this.b = vaVar;
            this.c = vaVar2;
            this.d = bigInteger3;
            this.e = bigInteger4;
            this.f = 4;
        }
    }

    public ua(uf ufVar) {
        this.a = ufVar;
    }

    public abstract ua a();

    public abstract va a(BigInteger bigInteger);

    public abstract xa a(int i, BigInteger bigInteger);

    public abstract xa a(va vaVar, va vaVar2, boolean z);

    public abstract xa a(va vaVar, va vaVar2, va[] vaVarArr, boolean z);

    public xa a(BigInteger bigInteger, BigInteger bigInteger2) {
        return a(bigInteger, bigInteger2, false);
    }

    public boolean a(int i) {
        return i == 0;
    }

    public synchronized c b() {
        return new c(this.f, this.g, this.h);
    }

    public wa c() {
        pf pfVar = this.g;
        return pfVar instanceof qf ? new za(this, (qf) pfVar) : new fb();
    }

    public va d() {
        return this.b;
    }

    public va e() {
        return this.c;
    }

    public boolean equals(Object obj) {
        return this == obj || ((obj instanceof ua) && a((ua) obj));
    }

    public BigInteger f() {
        return this.e;
    }

    public int g() {
        return this.f;
    }

    public uf h() {
        return this.a;
    }

    public int hashCode() {
        return (h().hashCode() ^ ik.a(d().l().hashCode(), 8)) ^ ik.a(e().l().hashCode(), 16);
    }

    public abstract int i();

    public abstract xa j();

    public synchronized wa k() {
        if (this.h == null) {
            this.h = c();
        }
        return this.h;
    }

    public BigInteger l() {
        return this.d;
    }

    public xa a(BigInteger bigInteger, BigInteger bigInteger2, boolean z) {
        return a(a(bigInteger), a(bigInteger2), z);
    }

    public xa b(BigInteger bigInteger, BigInteger bigInteger2) {
        xa xaVarA = a(bigInteger, bigInteger2);
        if (xaVarA.n()) {
            return xaVarA;
        }
        throw new IllegalArgumentException("Invalid point coordinates");
    }

    public bb a(xa xaVar, String str) {
        bb bbVar;
        a(xaVar);
        synchronized (xaVar) {
            Hashtable hashtable = xaVar.f;
            bbVar = hashtable == null ? null : (bb) hashtable.get(str);
        }
        return bbVar;
    }

    public xa b(BigInteger bigInteger, BigInteger bigInteger2, boolean z) {
        xa xaVarA = a(bigInteger, bigInteger2, z);
        if (xaVarA.n()) {
            return xaVarA;
        }
        throw new IllegalArgumentException("Invalid point coordinates");
    }

    public void a(xa xaVar, String str, bb bbVar) {
        a(xaVar);
        synchronized (xaVar) {
            Hashtable hashtable = xaVar.f;
            if (hashtable == null) {
                hashtable = new Hashtable(4);
                xaVar.f = hashtable;
            }
            hashtable.put(str, bbVar);
        }
    }

    public xa b(xa xaVar) {
        if (this == xaVar.e()) {
            return xaVar;
        }
        if (xaVar.l()) {
            return j();
        }
        xa xaVarP = xaVar.p();
        return b(xaVarP.j().l(), xaVarP.k().l(), xaVarP.e);
    }

    public void a(xa[] xaVarArr) {
        a(xaVarArr, 0, xaVarArr.length, (va) null);
    }

    public void a(xa[] xaVarArr, int i, int i2, va vaVar) {
        a(xaVarArr, i, i2);
        int iG = g();
        if (iG == 0 || iG == 5) {
            if (vaVar != null) {
                throw new IllegalArgumentException("'iso' not valid for affine coordinates");
            }
            return;
        }
        va[] vaVarArr = new va[i2];
        int[] iArr = new int[i2];
        int i3 = 0;
        for (int i4 = 0; i4 < i2; i4++) {
            int i5 = i + i4;
            xa xaVar = xaVarArr[i5];
            if (xaVar != null && (vaVar != null || !xaVar.m())) {
                vaVarArr[i3] = xaVar.a(0);
                iArr[i3] = i5;
                i3++;
            }
        }
        if (i3 == 0) {
            return;
        }
        sa.a(vaVarArr, 0, i3, vaVar);
        for (int i6 = 0; i6 < i3; i6++) {
            int i7 = iArr[i6];
            xaVarArr[i7] = xaVarArr[i7].a(vaVarArr[i6]);
        }
    }

    /* compiled from: ECCurve.java */
    public static abstract class a extends ua {
        public BigInteger[] i;

        public a(int i, int i2, int i3, int i4) {
            super(a(i, i2, i3, i4));
            this.i = null;
        }

        public static uf a(int i, int i2, int i3, int i4) {
            if (i2 == 0) {
                throw new IllegalArgumentException("k1 must be > 0");
            }
            if (i3 == 0) {
                if (i4 == 0) {
                    return vf.a(new int[]{0, i2, i});
                }
                throw new IllegalArgumentException("k3 must be 0 if k2 == 0");
            }
            if (i3 <= i2) {
                throw new IllegalArgumentException("k2 must be > k1");
            }
            if (i4 > i3) {
                return vf.a(new int[]{0, i2, i3, i4, i});
            }
            throw new IllegalArgumentException("k3 must be > k2");
        }

        public synchronized BigInteger[] m() {
            if (this.i == null) {
                this.i = eb.a(this);
            }
            return this.i;
        }

        public boolean n() {
            return this.d != null && this.e != null && this.c.f() && (this.b.g() || this.b.f());
        }

        @Override // com.eidlink.idocr.e.ua
        public xa a(BigInteger bigInteger, BigInteger bigInteger2, boolean z) {
            va vaVarA = a(bigInteger);
            va vaVarA2 = a(bigInteger2);
            int iG = g();
            if (iG == 5 || iG == 6) {
                if (vaVarA.g()) {
                    if (!vaVarA2.j().equals(e())) {
                        throw new IllegalArgumentException();
                    }
                } else {
                    vaVarA2 = vaVarA2.b(vaVarA).a(vaVarA);
                }
            }
            return a(vaVarA, vaVarA2, z);
        }

        @Override // com.eidlink.idocr.e.ua
        public xa a(int i, BigInteger bigInteger) {
            va vaVarA;
            va vaVarA2 = a(bigInteger);
            if (vaVarA2.g()) {
                vaVarA = e().i();
            } else {
                va vaVarA3 = a(vaVarA2.j().e().c(e()).a(d()).a(vaVarA2));
                if (vaVarA3 != null) {
                    if (vaVarA3.k() != (i == 1)) {
                        vaVarA3 = vaVarA3.a();
                    }
                    int iG = g();
                    if (iG != 5 && iG != 6) {
                        vaVarA = vaVarA3.c(vaVarA2);
                    } else {
                        vaVarA = vaVarA3.a(vaVarA2);
                    }
                } else {
                    vaVarA = null;
                }
            }
            if (vaVarA != null) {
                return a(vaVarA2, vaVarA, true);
            }
            throw new IllegalArgumentException("Invalid point compression");
        }

        public final va a(va vaVar) {
            va vaVarA;
            if (vaVar.g()) {
                return vaVar;
            }
            va vaVarA2 = a(ta.a);
            int i = i();
            Random random = new Random();
            do {
                va vaVarA3 = a(new BigInteger(i, random));
                va vaVarA4 = vaVar;
                vaVarA = vaVarA2;
                for (int i2 = 1; i2 < i; i2++) {
                    va vaVarJ = vaVarA4.j();
                    vaVarA = vaVarA.j().a(vaVarJ.c(vaVarA3));
                    vaVarA4 = vaVarJ.a(vaVar);
                }
                if (!vaVarA4.g()) {
                    return null;
                }
            } while (vaVarA.j().a(vaVarA).g());
            return vaVarA;
        }
    }

    public xa a(byte[] bArr) {
        xa xaVarJ;
        int i = (i() + 7) / 8;
        byte b2 = bArr[0];
        if (b2 != 0) {
            if (b2 == 2 || b2 == 3) {
                if (bArr.length == i + 1) {
                    xaVarJ = a(b2 & 1, gk.a(bArr, 1, i));
                    if (!xaVarJ.q()) {
                        throw new IllegalArgumentException("Invalid point");
                    }
                } else {
                    throw new IllegalArgumentException("Incorrect length for compressed encoding");
                }
            } else if (b2 != 4) {
                if (b2 != 6 && b2 != 7) {
                    throw new IllegalArgumentException("Invalid point encoding 0x" + Integer.toString(b2, 16));
                }
                if (bArr.length == (i * 2) + 1) {
                    BigInteger bigIntegerA = gk.a(bArr, 1, i);
                    BigInteger bigIntegerA2 = gk.a(bArr, i + 1, i);
                    if (bigIntegerA2.testBit(0) == (b2 == 7)) {
                        xaVarJ = b(bigIntegerA, bigIntegerA2);
                    } else {
                        throw new IllegalArgumentException("Inconsistent Y coordinate in hybrid encoding");
                    }
                } else {
                    throw new IllegalArgumentException("Incorrect length for hybrid encoding");
                }
            } else if (bArr.length == (i * 2) + 1) {
                xaVarJ = b(gk.a(bArr, 1, i), gk.a(bArr, i + 1, i));
            } else {
                throw new IllegalArgumentException("Incorrect length for uncompressed encoding");
            }
        } else if (bArr.length == 1) {
            xaVarJ = j();
        } else {
            throw new IllegalArgumentException("Incorrect length for infinity encoding");
        }
        if (b2 == 0 || !xaVarJ.l()) {
            return xaVarJ;
        }
        throw new IllegalArgumentException("Invalid infinity encoding");
    }

    public void a(xa xaVar) {
        if (xaVar == null || this != xaVar.e()) {
            throw new IllegalArgumentException("'point' must be non-null and on this curve");
        }
    }

    public void a(xa[] xaVarArr, int i, int i2) {
        if (xaVarArr != null) {
            if (i < 0 || i2 < 0 || i > xaVarArr.length - i2) {
                throw new IllegalArgumentException("invalid range specified for 'points'");
            }
            for (int i3 = 0; i3 < i2; i3++) {
                xa xaVar = xaVarArr[i + i3];
                if (xaVar != null && this != xaVar.e()) {
                    throw new IllegalArgumentException("'points' entries must be null or on this curve");
                }
            }
            return;
        }
        throw new IllegalArgumentException("'points' cannot be null");
    }

    public boolean a(ua uaVar) {
        return this == uaVar || (uaVar != null && h().equals(uaVar.h()) && d().l().equals(uaVar.d().l()) && e().l().equals(uaVar.e().l()));
    }
}
