package com.eidlink.idocr.e;

import com.eidlink.idocr.e.ua;
import java.math.BigInteger;

/* compiled from: SecT131R1Curve.java */
/* loaded from: classes.dex */
public class vd extends ua.a {
    public wd j;

    public vd() {
        super(131, 2, 3, 8);
        this.j = new wd(this, null, null);
        this.b = a(new BigInteger(1, rk.a("07A11B09A76B562144418FF3FF8C2570B8")));
        this.c = a(new BigInteger(1, rk.a("0217C05610884B63B9C6C7291678F9D341")));
        this.d = new BigInteger(1, rk.a("0400000000000000023123953A9464B54D"));
        this.e = BigInteger.valueOf(2L);
        this.f = 6;
    }

    @Override // com.eidlink.idocr.e.ua
    public ua a() {
        return new vd();
    }

    @Override // com.eidlink.idocr.e.ua
    public boolean a(int i) {
        return i == 6;
    }

    @Override // com.eidlink.idocr.e.ua
    public int i() {
        return 131;
    }

    @Override // com.eidlink.idocr.e.ua
    public xa j() {
        return this.j;
    }

    @Override // com.eidlink.idocr.e.ua.a
    public boolean n() {
        return false;
    }

    @Override // com.eidlink.idocr.e.ua
    public va a(BigInteger bigInteger) {
        return new ud(bigInteger);
    }

    @Override // com.eidlink.idocr.e.ua
    public xa a(va vaVar, va vaVar2, boolean z) {
        return new wd(this, vaVar, vaVar2, z);
    }

    @Override // com.eidlink.idocr.e.ua
    public xa a(va vaVar, va vaVar2, va[] vaVarArr, boolean z) {
        return new wd(this, vaVar, vaVar2, vaVarArr, z);
    }
}
