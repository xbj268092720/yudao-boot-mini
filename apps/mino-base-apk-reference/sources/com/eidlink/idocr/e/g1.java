package com.eidlink.idocr.e;

import java.io.ByteArrayOutputStream;

/* compiled from: ASN1Object.java */
/* loaded from: classes.dex */
public abstract class g1 implements y0, hk {
    public byte[] a(String str) {
        if (str.equals("DER")) {
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            new x2(byteArrayOutputStream).a(this);
            return byteArrayOutputStream.toByteArray();
        }
        if (!str.equals("DL")) {
            return e();
        }
        ByteArrayOutputStream byteArrayOutputStream2 = new ByteArrayOutputStream();
        new k3(byteArrayOutputStream2).a(this);
        return byteArrayOutputStream2.toByteArray();
    }

    @Override // com.eidlink.idocr.e.y0
    public abstract m1 b();

    public byte[] e() {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        new k1(byteArrayOutputStream).a(this);
        return byteArrayOutputStream.toByteArray();
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof y0) {
            return b().equals(((y0) obj).b());
        }
        return false;
    }

    public int hashCode() {
        return b().hashCode();
    }
}
