package com.eidlink.idocr.e;

import java.math.BigInteger;
import java.util.Random;

/* compiled from: ECFieldElement.java */
/* loaded from: classes.dex */
public abstract class va implements ta {

    /* compiled from: ECFieldElement.java */
    public static class a extends va {
        public int f;
        public int g;
        public int[] h;
        public ab i;

        public a(int i, int i2, int i3, int i4, BigInteger bigInteger) {
            if (bigInteger == null || bigInteger.signum() < 0 || bigInteger.bitLength() > i) {
                throw new IllegalArgumentException("x value invalid in F2m field element");
            }
            if (i3 == 0 && i4 == 0) {
                this.f = 2;
                this.h = new int[]{i2};
            } else {
                if (i3 >= i4) {
                    throw new IllegalArgumentException("k2 must be smaller than k3");
                }
                if (i3 <= 0) {
                    throw new IllegalArgumentException("k2 must be larger than 0");
                }
                this.f = 3;
                this.h = new int[]{i2, i3, i4};
            }
            this.g = i;
            this.i = new ab(bigInteger);
        }

        @Override // com.eidlink.idocr.e.va
        public va a(va vaVar) {
            ab abVar = (ab) this.i.clone();
            abVar.a(((a) vaVar).i, 0);
            return new a(this.g, this.h, abVar);
        }

        @Override // com.eidlink.idocr.e.va
        public int b() {
            return this.i.b();
        }

        @Override // com.eidlink.idocr.e.va
        public va c(va vaVar) {
            int i = this.g;
            int[] iArr = this.h;
            return new a(i, iArr, this.i.a(((a) vaVar).i, i, iArr));
        }

        @Override // com.eidlink.idocr.e.va
        public int d() {
            return this.g;
        }

        @Override // com.eidlink.idocr.e.va
        public va e() {
            int i = this.g;
            int[] iArr = this.h;
            return new a(i, iArr, this.i.a(i, iArr));
        }

        public boolean equals(Object obj) {
            if (obj == this) {
                return true;
            }
            if (!(obj instanceof a)) {
                return false;
            }
            a aVar = (a) obj;
            return this.g == aVar.g && this.f == aVar.f && fk.a(this.h, aVar.h) && this.i.equals(aVar.i);
        }

        @Override // com.eidlink.idocr.e.va
        public boolean f() {
            return this.i.d();
        }

        @Override // com.eidlink.idocr.e.va
        public boolean g() {
            return this.i.e();
        }

        @Override // com.eidlink.idocr.e.va
        public va h() {
            return this;
        }

        public int hashCode() {
            return (this.i.hashCode() ^ this.g) ^ fk.b(this.h);
        }

        @Override // com.eidlink.idocr.e.va
        public va i() {
            return (this.i.e() || this.i.d()) ? this : a(this.g - 1);
        }

        @Override // com.eidlink.idocr.e.va
        public va j() {
            int i = this.g;
            int[] iArr = this.h;
            return new a(i, iArr, this.i.b(i, iArr));
        }

        @Override // com.eidlink.idocr.e.va
        public boolean k() {
            return this.i.f();
        }

        @Override // com.eidlink.idocr.e.va
        public BigInteger l() {
            return this.i.g();
        }

        public static void b(va vaVar, va vaVar2) {
            if (!(vaVar instanceof a) || !(vaVar2 instanceof a)) {
                throw new IllegalArgumentException("Field elements are not both instances of ECFieldElement.F2m");
            }
            a aVar = (a) vaVar;
            a aVar2 = (a) vaVar2;
            if (aVar.f != aVar2.f) {
                throw new IllegalArgumentException("One of the F2m field elements has incorrect representation");
            }
            if (aVar.g != aVar2.g || !fk.a(aVar.h, aVar2.h)) {
                throw new IllegalArgumentException("Field elements are not elements of the same field F2m");
            }
        }

        @Override // com.eidlink.idocr.e.va
        public va d(va vaVar) {
            return a(vaVar);
        }

        @Override // com.eidlink.idocr.e.va
        public va a() {
            return new a(this.g, this.h, this.i.a());
        }

        @Override // com.eidlink.idocr.e.va
        public va a(va vaVar, va vaVar2, va vaVar3) {
            return b(vaVar, vaVar2, vaVar3);
        }

        @Override // com.eidlink.idocr.e.va
        public va a(va vaVar, va vaVar2) {
            ab abVar = this.i;
            ab abVar2 = ((a) vaVar).i;
            ab abVar3 = ((a) vaVar2).i;
            ab abVarD = abVar.d(this.g, this.h);
            ab abVarB = abVar2.b(abVar3, this.g, this.h);
            if (abVarD == abVar) {
                abVarD = (ab) abVarD.clone();
            }
            abVarD.a(abVarB, 0);
            abVarD.c(this.g, this.h);
            return new a(this.g, this.h, abVarD);
        }

        @Override // com.eidlink.idocr.e.va
        public va a(int i) {
            if (i < 1) {
                return this;
            }
            int i2 = this.g;
            int[] iArr = this.h;
            return new a(i2, iArr, this.i.a(i, i2, iArr));
        }

        @Override // com.eidlink.idocr.e.va
        public va b(va vaVar, va vaVar2, va vaVar3) {
            ab abVar = this.i;
            ab abVar2 = ((a) vaVar).i;
            ab abVar3 = ((a) vaVar2).i;
            ab abVar4 = ((a) vaVar3).i;
            ab abVarB = abVar.b(abVar2, this.g, this.h);
            ab abVarB2 = abVar3.b(abVar4, this.g, this.h);
            if (abVarB == abVar || abVarB == abVar2) {
                abVarB = (ab) abVarB.clone();
            }
            abVarB.a(abVarB2, 0);
            abVarB.c(this.g, this.h);
            return new a(this.g, this.h, abVarB);
        }

        public a(int i, int[] iArr, ab abVar) {
            this.g = i;
            this.f = iArr.length == 1 ? 2 : 3;
            this.h = iArr;
            this.i = abVar;
        }

        @Override // com.eidlink.idocr.e.va
        public va b(va vaVar) {
            return c(vaVar.e());
        }
    }

    /* compiled from: ECFieldElement.java */
    public static class b extends va {
        public BigInteger f;
        public BigInteger g;
        public BigInteger h;

        public b(BigInteger bigInteger, BigInteger bigInteger2, BigInteger bigInteger3) {
            if (bigInteger3 == null || bigInteger3.signum() < 0 || bigInteger3.compareTo(bigInteger) >= 0) {
                throw new IllegalArgumentException("x value invalid in Fp field element");
            }
            this.f = bigInteger;
            this.g = bigInteger2;
            this.h = bigInteger3;
        }

        public static BigInteger e(BigInteger bigInteger) {
            int iBitLength = bigInteger.bitLength();
            if (iBitLength < 96 || bigInteger.shiftRight(iBitLength - 64).longValue() != -1) {
                return null;
            }
            return ta.b.shiftLeft(iBitLength).subtract(bigInteger);
        }

        @Override // com.eidlink.idocr.e.va
        public va a(va vaVar) {
            return new b(this.f, this.g, a(this.h, vaVar.l()));
        }

        @Override // com.eidlink.idocr.e.va
        public va b(va vaVar, va vaVar2, va vaVar3) {
            BigInteger bigInteger = this.h;
            BigInteger bigIntegerL = vaVar.l();
            BigInteger bigIntegerL2 = vaVar2.l();
            BigInteger bigIntegerL3 = vaVar3.l();
            return new b(this.f, this.g, d(bigInteger.multiply(bigIntegerL).add(bigIntegerL2.multiply(bigIntegerL3))));
        }

        @Override // com.eidlink.idocr.e.va
        public va c(va vaVar) {
            return new b(this.f, this.g, b(this.h, vaVar.l()));
        }

        @Override // com.eidlink.idocr.e.va
        public int d() {
            return this.f.bitLength();
        }

        public boolean equals(Object obj) {
            if (obj == this) {
                return true;
            }
            if (!(obj instanceof b)) {
                return false;
            }
            b bVar = (b) obj;
            return this.f.equals(bVar.f) && this.h.equals(bVar.h);
        }

        @Override // com.eidlink.idocr.e.va
        public va h() {
            if (this.h.signum() == 0) {
                return this;
            }
            BigInteger bigInteger = this.f;
            return new b(bigInteger, this.g, bigInteger.subtract(this.h));
        }

        public int hashCode() {
            return this.f.hashCode() ^ this.h.hashCode();
        }

        @Override // com.eidlink.idocr.e.va
        public va i() {
            if (g() || f()) {
                return this;
            }
            if (!this.f.testBit(0)) {
                throw new RuntimeException("not done yet");
            }
            if (this.f.testBit(1)) {
                BigInteger bigIntegerAdd = this.f.shiftRight(2).add(ta.b);
                BigInteger bigInteger = this.f;
                return e(new b(bigInteger, this.g, this.h.modPow(bigIntegerAdd, bigInteger)));
            }
            if (this.f.testBit(2)) {
                BigInteger bigIntegerModPow = this.h.modPow(this.f.shiftRight(3), this.f);
                BigInteger bigIntegerB = b(bigIntegerModPow, this.h);
                if (b(bigIntegerB, bigIntegerModPow).equals(ta.b)) {
                    return e(new b(this.f, this.g, bigIntegerB));
                }
                return e(new b(this.f, this.g, b(bigIntegerB, ta.c.modPow(this.f.shiftRight(2), this.f))));
            }
            BigInteger bigIntegerShiftRight = this.f.shiftRight(1);
            if (!this.h.modPow(bigIntegerShiftRight, this.f).equals(ta.b)) {
                return null;
            }
            BigInteger bigInteger2 = this.h;
            BigInteger bigIntegerA = a(a(bigInteger2));
            BigInteger bigIntegerAdd2 = bigIntegerShiftRight.add(ta.b);
            BigInteger bigIntegerSubtract = this.f.subtract(ta.b);
            Random random = new Random();
            while (true) {
                BigInteger bigInteger3 = new BigInteger(this.f.bitLength(), random);
                if (bigInteger3.compareTo(this.f) < 0 && d(bigInteger3.multiply(bigInteger3).subtract(bigIntegerA)).modPow(bigIntegerShiftRight, this.f).equals(bigIntegerSubtract)) {
                    BigInteger[] bigIntegerArrA = a(bigInteger3, bigInteger2, bigIntegerAdd2);
                    BigInteger bigInteger4 = bigIntegerArrA[0];
                    BigInteger bigInteger5 = bigIntegerArrA[1];
                    if (b(bigInteger5, bigInteger5).equals(bigIntegerA)) {
                        return new b(this.f, this.g, b(bigInteger5));
                    }
                    if (!bigInteger4.equals(ta.b) && !bigInteger4.equals(bigIntegerSubtract)) {
                        return null;
                    }
                }
            }
        }

        @Override // com.eidlink.idocr.e.va
        public va j() {
            BigInteger bigInteger = this.f;
            BigInteger bigInteger2 = this.g;
            BigInteger bigInteger3 = this.h;
            return new b(bigInteger, bigInteger2, b(bigInteger3, bigInteger3));
        }

        @Override // com.eidlink.idocr.e.va
        public BigInteger l() {
            return this.h;
        }

        @Override // com.eidlink.idocr.e.va
        public va a() {
            BigInteger bigIntegerAdd = this.h.add(ta.b);
            if (bigIntegerAdd.compareTo(this.f) == 0) {
                bigIntegerAdd = ta.a;
            }
            return new b(this.f, this.g, bigIntegerAdd);
        }

        public BigInteger c(BigInteger bigInteger) {
            int iD = d();
            int i = (iD + 31) >> 5;
            int[] iArrA = ng.a(iD, this.f);
            int[] iArrA2 = ng.a(iD, bigInteger);
            int[] iArrA3 = ng.a(i);
            cg.a(iArrA, iArrA2, iArrA3);
            return ng.f(i, iArrA3);
        }

        @Override // com.eidlink.idocr.e.va
        public va d(va vaVar) {
            return new b(this.f, this.g, c(this.h, vaVar.l()));
        }

        public BigInteger d(BigInteger bigInteger) {
            if (this.g != null) {
                boolean z = bigInteger.signum() < 0;
                if (z) {
                    bigInteger = bigInteger.abs();
                }
                int iBitLength = this.f.bitLength();
                boolean zEquals = this.g.equals(ta.b);
                while (bigInteger.bitLength() > iBitLength + 1) {
                    BigInteger bigIntegerShiftRight = bigInteger.shiftRight(iBitLength);
                    BigInteger bigIntegerSubtract = bigInteger.subtract(bigIntegerShiftRight.shiftLeft(iBitLength));
                    if (!zEquals) {
                        bigIntegerShiftRight = bigIntegerShiftRight.multiply(this.g);
                    }
                    bigInteger = bigIntegerShiftRight.add(bigIntegerSubtract);
                }
                while (bigInteger.compareTo(this.f) >= 0) {
                    bigInteger = bigInteger.subtract(this.f);
                }
                return (!z || bigInteger.signum() == 0) ? bigInteger : this.f.subtract(bigInteger);
            }
            return bigInteger.mod(this.f);
        }

        @Override // com.eidlink.idocr.e.va
        public va b(va vaVar) {
            return new b(this.f, this.g, b(this.h, c(vaVar.l())));
        }

        public BigInteger b(BigInteger bigInteger) {
            if (bigInteger.testBit(0)) {
                bigInteger = this.f.subtract(bigInteger);
            }
            return bigInteger.shiftRight(1);
        }

        @Override // com.eidlink.idocr.e.va
        public va a(va vaVar, va vaVar2, va vaVar3) {
            BigInteger bigInteger = this.h;
            BigInteger bigIntegerL = vaVar.l();
            BigInteger bigIntegerL2 = vaVar2.l();
            BigInteger bigIntegerL3 = vaVar3.l();
            return new b(this.f, this.g, d(bigInteger.multiply(bigIntegerL).subtract(bigIntegerL2.multiply(bigIntegerL3))));
        }

        @Override // com.eidlink.idocr.e.va
        public va e() {
            return new b(this.f, this.g, c(this.h));
        }

        public BigInteger c(BigInteger bigInteger, BigInteger bigInteger2) {
            BigInteger bigIntegerSubtract = bigInteger.subtract(bigInteger2);
            return bigIntegerSubtract.signum() < 0 ? bigIntegerSubtract.add(this.f) : bigIntegerSubtract;
        }

        public final va e(va vaVar) {
            if (vaVar.j().equals(this)) {
                return vaVar;
            }
            return null;
        }

        public BigInteger b(BigInteger bigInteger, BigInteger bigInteger2) {
            return d(bigInteger.multiply(bigInteger2));
        }

        @Override // com.eidlink.idocr.e.va
        public va a(va vaVar, va vaVar2) {
            BigInteger bigInteger = this.h;
            BigInteger bigIntegerL = vaVar.l();
            BigInteger bigIntegerL2 = vaVar2.l();
            return new b(this.f, this.g, d(bigInteger.multiply(bigInteger).add(bigIntegerL.multiply(bigIntegerL2))));
        }

        public final BigInteger[] a(BigInteger bigInteger, BigInteger bigInteger2, BigInteger bigInteger3) {
            int iBitLength = bigInteger3.bitLength();
            int lowestSetBit = bigInteger3.getLowestSetBit();
            BigInteger bigIntegerD = ta.b;
            BigInteger bigIntegerD2 = ta.c;
            BigInteger bigIntegerB = ta.b;
            BigInteger bigIntegerD3 = bigInteger;
            BigInteger bigIntegerB2 = bigIntegerB;
            for (int i = iBitLength - 1; i >= lowestSetBit + 1; i--) {
                bigIntegerB = b(bigIntegerB, bigIntegerB2);
                if (bigInteger3.testBit(i)) {
                    bigIntegerB2 = b(bigIntegerB, bigInteger2);
                    bigIntegerD = b(bigIntegerD, bigIntegerD3);
                    bigIntegerD2 = d(bigIntegerD3.multiply(bigIntegerD2).subtract(bigInteger.multiply(bigIntegerB)));
                    bigIntegerD3 = d(bigIntegerD3.multiply(bigIntegerD3).subtract(bigIntegerB2.shiftLeft(1)));
                } else {
                    bigIntegerD = d(bigIntegerD.multiply(bigIntegerD2).subtract(bigIntegerB));
                    BigInteger bigIntegerD4 = d(bigIntegerD3.multiply(bigIntegerD2).subtract(bigInteger.multiply(bigIntegerB)));
                    bigIntegerD2 = d(bigIntegerD2.multiply(bigIntegerD2).subtract(bigIntegerB.shiftLeft(1)));
                    bigIntegerD3 = bigIntegerD4;
                    bigIntegerB2 = bigIntegerB;
                }
            }
            BigInteger bigIntegerB3 = b(bigIntegerB, bigIntegerB2);
            BigInteger bigIntegerB4 = b(bigIntegerB3, bigInteger2);
            BigInteger bigIntegerD5 = d(bigIntegerD.multiply(bigIntegerD2).subtract(bigIntegerB3));
            BigInteger bigIntegerD6 = d(bigIntegerD3.multiply(bigIntegerD2).subtract(bigInteger.multiply(bigIntegerB3)));
            BigInteger bigIntegerB5 = b(bigIntegerB3, bigIntegerB4);
            for (int i2 = 1; i2 <= lowestSetBit; i2++) {
                bigIntegerD5 = b(bigIntegerD5, bigIntegerD6);
                bigIntegerD6 = d(bigIntegerD6.multiply(bigIntegerD6).subtract(bigIntegerB5.shiftLeft(1)));
                bigIntegerB5 = b(bigIntegerB5, bigIntegerB5);
            }
            return new BigInteger[]{bigIntegerD5, bigIntegerD6};
        }

        public BigInteger a(BigInteger bigInteger, BigInteger bigInteger2) {
            BigInteger bigIntegerAdd = bigInteger.add(bigInteger2);
            return bigIntegerAdd.compareTo(this.f) >= 0 ? bigIntegerAdd.subtract(this.f) : bigIntegerAdd;
        }

        public BigInteger a(BigInteger bigInteger) {
            BigInteger bigIntegerShiftLeft = bigInteger.shiftLeft(1);
            return bigIntegerShiftLeft.compareTo(this.f) >= 0 ? bigIntegerShiftLeft.subtract(this.f) : bigIntegerShiftLeft;
        }
    }

    public abstract va a();

    public abstract va a(va vaVar);

    public va a(va vaVar, va vaVar2, va vaVar3) {
        return c(vaVar).d(vaVar2.c(vaVar3));
    }

    public int b() {
        return l().bitLength();
    }

    public abstract va b(va vaVar);

    public abstract va c(va vaVar);

    public byte[] c() {
        return gk.a((d() + 7) / 8, l());
    }

    public abstract int d();

    public abstract va d(va vaVar);

    public abstract va e();

    public boolean f() {
        return b() == 1;
    }

    public boolean g() {
        return l().signum() == 0;
    }

    public abstract va h();

    public abstract va i();

    public abstract va j();

    public boolean k() {
        return l().testBit(0);
    }

    public abstract BigInteger l();

    public String toString() {
        return l().toString(16);
    }

    public va a(va vaVar, va vaVar2) {
        return j().a(vaVar.c(vaVar2));
    }

    public va b(va vaVar, va vaVar2, va vaVar3) {
        return c(vaVar).a(vaVar2.c(vaVar3));
    }

    public va a(int i) {
        va vaVarJ = this;
        for (int i2 = 0; i2 < i; i2++) {
            vaVarJ = vaVarJ.j();
        }
        return vaVarJ;
    }
}
