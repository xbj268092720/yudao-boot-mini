package com.eidlink.idocr.e;

import com.alibaba.fastjson.asm.Opcodes;
import com.eidlink.idocr.e.ua;
import java.math.BigInteger;

/* compiled from: SecT163K1Curve.java */
/* loaded from: classes.dex */
public class be extends ua.a {
    public ce j;

    public be() {
        super(Opcodes.IF_ICMPGT, 3, 6, 7);
        this.j = new ce(this, null, null);
        this.b = a(BigInteger.valueOf(1L));
        this.c = this.b;
        this.d = new BigInteger(1, rk.a("04000000000000000000020108A2E0CC0D99F8A5EF"));
        this.e = BigInteger.valueOf(2L);
        this.f = 6;
    }

    @Override // com.eidlink.idocr.e.ua
    public ua a() {
        return new be();
    }

    @Override // com.eidlink.idocr.e.ua
    public boolean a(int i) {
        return i == 6;
    }

    @Override // com.eidlink.idocr.e.ua
    public wa c() {
        return new ib();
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
        return true;
    }

    @Override // com.eidlink.idocr.e.ua
    public va a(BigInteger bigInteger) {
        return new ae(bigInteger);
    }

    @Override // com.eidlink.idocr.e.ua
    public xa a(va vaVar, va vaVar2, boolean z) {
        return new ce(this, vaVar, vaVar2, z);
    }

    @Override // com.eidlink.idocr.e.ua
    public xa a(va vaVar, va vaVar2, va[] vaVarArr, boolean z) {
        return new ce(this, vaVar, vaVar2, vaVarArr, z);
    }
}
