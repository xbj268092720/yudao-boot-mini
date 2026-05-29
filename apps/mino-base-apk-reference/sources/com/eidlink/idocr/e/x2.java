package com.eidlink.idocr.e;

import java.io.IOException;
import java.io.OutputStream;

/* compiled from: DEROutputStream.java */
/* loaded from: classes.dex */
public class x2 extends k1 {
    public x2(OutputStream outputStream) {
        super(outputStream);
    }

    @Override // com.eidlink.idocr.e.k1
    public k1 a() {
        return this;
    }

    @Override // com.eidlink.idocr.e.k1
    public void a(y0 y0Var) {
        if (y0Var == null) {
            throw new IOException("null object detected");
        }
        y0Var.b().h().a(this);
    }

    @Override // com.eidlink.idocr.e.k1
    public k1 b() {
        return this;
    }
}
