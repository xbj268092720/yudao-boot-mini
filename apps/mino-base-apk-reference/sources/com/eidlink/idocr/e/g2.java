package com.eidlink.idocr.e;

import java.io.IOException;

/* compiled from: BERTaggedObjectParser.java */
/* loaded from: classes.dex */
public class g2 implements u1 {
    public boolean V;
    public int W;
    public r1 X;

    public g2(boolean z, int i, r1 r1Var) {
        this.V = z;
        this.W = i;
        this.X = r1Var;
    }

    @Override // com.eidlink.idocr.e.p3
    public m1 a() {
        return this.X.a(this.V, this.W);
    }

    @Override // com.eidlink.idocr.e.y0
    public m1 b() {
        try {
            return a();
        } catch (IOException e) {
            throw new l1(e.getMessage());
        }
    }
}
