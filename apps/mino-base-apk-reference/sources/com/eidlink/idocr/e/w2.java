package com.eidlink.idocr.e;

import java.io.IOException;
import java.io.InputStream;

/* compiled from: DEROctetStringParser.java */
/* loaded from: classes.dex */
public class w2 implements j1 {
    public o3 V;

    public w2(o3 o3Var) {
        this.V = o3Var;
    }

    @Override // com.eidlink.idocr.e.p3
    public m1 a() {
        return new v2(this.V.b());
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
        return this.V;
    }
}
