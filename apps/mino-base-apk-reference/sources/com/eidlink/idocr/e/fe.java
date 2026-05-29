package com.eidlink.idocr.e;

import com.alibaba.fastjson.asm.Opcodes;
import com.eidlink.idocr.e.ua;
import java.math.BigInteger;

/* compiled from: SecT163R2Curve.java */
/* loaded from: classes.dex */
public class fe extends ua.a {
    public ge j;

    public fe() {
        super(Opcodes.IF_ICMPGT, 3, 6, 7);
        this.j = new ge(this, null, null);
        this.b = a(BigInteger.valueOf(1L));
        this.c = a(new BigInteger(1, rk.a("020A601907B8C953CA1481EB10512F78744A3205FD")));
        this.d = new BigInteger(1, rk.a("040000000000000000000292FE77E70C12A4234C33"));
        this.e = BigInteger.valueOf(2L);
        this.f = 6;
    }

    @Override // com.eidlink.idocr.e.ua
    public ua a() {
        return new fe();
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
        return new ge(this, vaVar, vaVar2, z);
    }

    @Override // com.eidlink.idocr.e.ua
    public xa a(va vaVar, va vaVar2, va[] vaVarArr, boolean z) {
        return new ge(this, vaVar, vaVar2, vaVarArr, z);
    }
}
