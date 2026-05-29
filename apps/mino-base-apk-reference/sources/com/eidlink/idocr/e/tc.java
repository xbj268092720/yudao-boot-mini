package com.eidlink.idocr.e;

import com.eidlink.idocr.e.ua;
import java.math.BigInteger;

/* compiled from: SecP224R1Curve.java */
/* loaded from: classes.dex */
public class tc extends ua.b {
    public static final BigInteger j = new BigInteger(1, rk.a("FFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFF000000000000000000000001"));
    public wc i;

    public tc() {
        super(j);
        this.i = new wc(this, null, null);
        this.b = a(new BigInteger(1, rk.a("FFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFEFFFFFFFFFFFFFFFFFFFFFFFE")));
        this.c = a(new BigInteger(1, rk.a("B4050A850C04B3ABF54132565044B0B7D7BFD8BA270B39432355FFB4")));
        this.d = new BigInteger(1, rk.a("FFFFFFFFFFFFFFFFFFFFFFFFFFFF16A2E0B8F03E13DD29455C5C2A3D"));
        this.e = BigInteger.valueOf(1L);
        this.f = 2;
    }

    @Override // com.eidlink.idocr.e.ua
    public ua a() {
        return new tc();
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
        return new vc(bigInteger);
    }

    @Override // com.eidlink.idocr.e.ua
    public xa a(va vaVar, va vaVar2, boolean z) {
        return new wc(this, vaVar, vaVar2, z);
    }

    @Override // com.eidlink.idocr.e.ua
    public xa a(va vaVar, va vaVar2, va[] vaVarArr, boolean z) {
        return new wc(this, vaVar, vaVar2, vaVarArr, z);
    }
}
