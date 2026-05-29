package com.eidlink.idocr.e;

import com.alibaba.fastjson.asm.Opcodes;
import com.eidlink.idocr.e.ua;
import java.math.BigInteger;

/* compiled from: SecT163R1Curve.java */
/* loaded from: classes.dex */
public class de extends ua.a {
    public ee j;

    public de() {
        super(Opcodes.IF_ICMPGT, 3, 6, 7);
        this.j = new ee(this, null, null);
        this.b = a(new BigInteger(1, rk.a("07B6882CAAEFA84F9554FF8428BD88E246D2782AE2")));
        this.c = a(new BigInteger(1, rk.a("0713612DCDDCB40AAB946BDA29CA91F73AF958AFD9")));
        this.d = new BigInteger(1, rk.a("03FFFFFFFFFFFFFFFFFFFF48AAB689C29CA710279B"));
        this.e = BigInteger.valueOf(2L);
        this.f = 6;
    }

    @Override // com.eidlink.idocr.e.ua
    public ua a() {
        return new de();
    }

    @Override // com.eidlink.idocr.e.ua
    public boolean a(int i) {
        return i == 6;
    }

    @Override // com.eidlink.idocr.e.ua
    public int i() {
        return Opcodes.IF_ICMPGT;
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
        return new ae(bigInteger);
    }

    @Override // com.eidlink.idocr.e.ua
    public xa a(va vaVar, va vaVar2, boolean z) {
        return new ee(this, vaVar, vaVar2, z);
    }

    @Override // com.eidlink.idocr.e.ua
    public xa a(va vaVar, va vaVar2, va[] vaVarArr, boolean z) {
        return new ee(this, vaVar, vaVar2, vaVarArr, z);
    }
}
