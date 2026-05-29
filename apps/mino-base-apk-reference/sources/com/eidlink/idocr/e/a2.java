package com.eidlink.idocr.e;

import java.io.IOException;
import java.io.InputStream;

/* compiled from: BEROctetStringParser.java */
/* loaded from: classes.dex */
public class a2 implements j1 {
    public r1 V;

    public a2(r1 r1Var) {
        this.V = r1Var;
    }

    @Override // com.eidlink.idocr.e.p3
    public m1 a() {
        return new z1(tk.a(c()));
    }

    @Override // com.eidlink.idocr.e.y0
    public m1 b() {
        try {
            return a();
        } catch (IOException e) {
            throw new l1("IOException converting stream to byte array: " + e.getMessage(), e);
        }
    }

    @Override // com.eidlink.idocr.e.j1
    public InputStream c() {
        return new i2(this.V);
    }
}
