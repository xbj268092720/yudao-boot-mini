package com.eidlink.idocr.e;

import com.eidlink.idocr.e.ua;
import java.math.BigInteger;

/* compiled from: SecP224K1Curve.java */
/* loaded from: classes.dex */
public class pc extends ua.b {
    public static final BigInteger j = new BigInteger(1, rk.a("FFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFEFFFFE56D"));
    public sc i;

    public pc() {
        super(j);
        this.i = new sc(this, null, null);
        this.b = a(ta.a);
        this.c = a(BigInteger.valueOf(5L));
        this.d = new BigInteger(1, rk.a("010000000000000000000000000001DCE8D2EC6184CAF0A971769FB1F7"));
        this.e = BigInteger.valueOf(1L);
        this.f = 2;
    }

    @Override // com.eidlink.idocr.e.ua
    public ua a() {
        return new pc();
    }

    @Override // com.eidlink.idocr.e.ua
    public boolean a(int i) {
        return i == 2;
    }

    @Override // com.eidlink.idocr.e.ua
    public int i() {
        return j.bitLength();
    }

    @Override // com.eidlink.idocr.e.ua
    public xa j() {
        return this.i;
    }

    @Override // com.eidlink.idocr.e.ua
    public va a(BigInteger bigInteger) {
        return new rc(bigInteger);
    }

    @Override // com.eidlink.idocr.e.ua
    public xa a(va vaVar, va vaVar2, boolean z) {
        return new sc(this, vaVar, vaVar2, z);
    }

    @Override // com.eidlink.idocr.e.ua
    public xa a(va vaVar, va vaVar2, va[] vaVarArr, boolean z) {
        return new sc(this, vaVar, vaVar2, vaVarArr, z);
    }
}
