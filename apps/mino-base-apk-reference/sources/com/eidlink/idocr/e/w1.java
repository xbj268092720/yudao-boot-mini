package com.eidlink.idocr.e;

import java.io.ByteArrayOutputStream;
import java.io.IOException;

/* compiled from: BERApplicationSpecific.java */
/* loaded from: classes.dex */
public class w1 extends t0 {
    public w1(int i, z0 z0Var) {
        super(true, i, a(z0Var));
    }

    public static byte[] a(z0 z0Var) {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        for (int i = 0; i != z0Var.a(); i++) {
            try {
                byteArrayOutputStream.write(((g1) z0Var.a(i)).a("BER"));
            } catch (IOException e) {
                throw new l1("malformed object: " + e, e);
            }
        }
        return byteArrayOutputStream.toByteArray();
    }

    @Override // com.eidlink.idocr.e.t0, com.eidlink.idocr.e.m1
    public void a(k1 k1Var) throws IOException {
        k1Var.a(this.V ? 96 : 64, this.W);
        k1Var.a(128);
        k1Var.a(this.X);
        k1Var.a(0);
        k1Var.a(0);
    }
}
