package com.eidlink.idocr.e;

import java.io.IOException;
import java.io.OutputStream;

/* compiled from: DLOutputStream.java */
/* loaded from: classes.dex */
public class k3 extends k1 {
    public k3(OutputStream outputStream) {
        super(outputStream);
    }

    @Override // com.eidlink.idocr.e.k1
    public void a(y0 y0Var) {
        if (y0Var == null) {
            throw new IOException("null object detected");
        }
        y0Var.b().i().a(this);
    }
}
