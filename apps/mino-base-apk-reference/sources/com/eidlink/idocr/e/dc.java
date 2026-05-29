package com.eidlink.idocr.e;

import com.eidlink.idocr.e.ua;
import java.math.BigInteger;

/* compiled from: SecP160R2Curve.java */
/* loaded from: classes.dex */
public class dc extends ua.b {
    public static final BigInteger j = new BigInteger(1, rk.a("FFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFEFFFFAC73"));
    public gc i;

    public dc() {
        super(j);
        this.i = new gc(this, null, null);
        this.b = a(new BigInteger(1, rk.a("FFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFEFFFFAC70")));
        this.c = a(new BigInteger(1, rk.a("B4E134D3FB59EB8BAB57274904664D5AF50388BA")));
        this.d = new BigInteger(1, rk.a("0100000000000000000000351EE786A818F3A1A16B"));
        this.e = BigInteger.valueOf(1L);
        this.f = 2;
    }

    @Override // com.eidlink.idocr.e.ua
    public ua a() {
        return new dc();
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
        return new fc(bigInteger);
    }

    @Override // com.eidlink.idocr.e.ua
    public xa a(va vaVar, va vaVar2, boolean z) {
        return new gc(this, vaVar, vaVar2, z);
    }

    @Override // com.eidlink.idocr.e.ua
    public xa a(va vaVar, va vaVar2, va[] vaVarArr, boolean z) {
        return new gc(this, vaVar, vaVar2, vaVarArr, z);
    }
}
