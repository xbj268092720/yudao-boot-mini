package com.eidlink.idocr.e;

import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.util.Enumeration;
import java.util.Vector;

/* compiled from: BEROctetString.java */
/* loaded from: classes.dex */
public class z1 extends i1 {
    public i1[] W;

    /* compiled from: BEROctetString.java */
    public class a implements Enumeration {
        public int a = 0;

        public a() {
        }

        @Override // java.util.Enumeration
        public boolean hasMoreElements() {
            return this.a < z1.this.W.length;
        }

        @Override // java.util.Enumeration
        public Object nextElement() {
            i1[] i1VarArr = z1.this.W;
            int i = this.a;
            this.a = i + 1;
            return i1VarArr[i];
        }
    }

    public z1(byte[] bArr) {
        super(bArr);
    }

    @Override // com.eidlink.idocr.e.m1
    public int f() {
        Enumeration enumerationL = l();
        int iF = 0;
        while (enumerationL.hasMoreElements()) {
            iF += ((y0) enumerationL.nextElement()).b().f();
        }
        return iF + 2 + 2;
    }

    @Override // com.eidlink.idocr.e.m1
    public boolean g() {
        return true;
    }

    @Override // com.eidlink.idocr.e.i1
    public byte[] j() {
        return this.V;
    }

    public final Vector k() {
        Vector vector = new Vector();
        int i = 0;
        while (true) {
            byte[] bArr = this.V;
            if (i >= bArr.length) {
                return vector;
            }
            int i2 = i + 1000;
            int length = (i2 > bArr.length ? bArr.length : i2) - i;
            byte[] bArr2 = new byte[length];
            System.arraycopy(this.V, i, bArr2, 0, length);
            vector.addElement(new v2(bArr2));
            i = i2;
        }
    }

    public Enumeration l() {
        return this.W == null ? k().elements() : new a();
    }

    public z1(i1[] i1VarArr) {
        super(a(i1VarArr));
        this.W = i1VarArr;
    }

    public static byte[] a(i1[] i1VarArr) {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        for (int i = 0; i != i1VarArr.length; i++) {
            try {
                byteArrayOutputStream.write(((v2) i1VarArr[i]).j());
            } catch (IOException e) {
                throw new IllegalArgumentException("exception converting octets " + e.toString());
            } catch (ClassCastException unused) {
                throw new IllegalArgumentException(i1VarArr[i].getClass().getName() + " found in input should only contain DEROctetString");
            }
        }
        return byteArrayOutputStream.toByteArray();
    }

    @Override // com.eidlink.idocr.e.m1
    public void a(k1 k1Var) {
        k1Var.a(36);
        k1Var.a(128);
        Enumeration enumerationL = l();
        while (enumerationL.hasMoreElements()) {
            k1Var.a((y0) enumerationL.nextElement());
        }
        k1Var.a(0);
        k1Var.a(0);
    }

    public static z1 a(n1 n1Var) {
        i1[] i1VarArr = new i1[n1Var.k()];
        Enumeration enumerationJ = n1Var.j();
        int i = 0;
        while (enumerationJ.hasMoreElements()) {
            i1VarArr[i] = (i1) enumerationJ.nextElement();
            i++;
        }
        return new z1(i1VarArr);
    }
}
