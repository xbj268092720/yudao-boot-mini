package com.eidlink.idocr.e;

import java.io.IOException;

/* compiled from: DERApplicationSpecific.java */
/* loaded from: classes.dex */
public class j2 extends t0 {
    public j2(boolean z, int i, byte[] bArr) {
        super(z, i, bArr);
    }

    @Override // com.eidlink.idocr.e.t0, com.eidlink.idocr.e.m1
    public void a(k1 k1Var) throws IOException {
        k1Var.a(this.V ? 96 : 64, this.W, this.X);
    }

    public String toString() {
        StringBuffer stringBuffer = new StringBuffer("[");
        if (g()) {
            stringBuffer.append("CONSTRUCTED ");
        }
        stringBuffer.append("APPLICATION ");
        stringBuffer.append(Integer.toString(j()));
        stringBuffer.append("]");
        if (this.X != null) {
            stringBuffer.append(" #");
            stringBuffer.append(rk.b(this.X));
        } else {
            stringBuffer.append(" #null");
        }
        stringBuffer.append(" ");
        return stringBuffer.toString();
    }
}
