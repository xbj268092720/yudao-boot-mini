package com.eidlink.idocr.e;

import java.util.Enumeration;
import java.util.Hashtable;

/* compiled from: SkeinParameters.java */
/* loaded from: classes.dex */
public class r9 implements h6 {
    public r9(Hashtable hashtable) {
    }

    /* compiled from: SkeinParameters.java */
    public static class b {
        public Hashtable a = new Hashtable();

        public b(Hashtable hashtable) {
            Enumeration enumerationKeys = hashtable.keys();
            while (enumerationKeys.hasMoreElements()) {
                Integer num = (Integer) enumerationKeys.nextElement();
                this.a.put(num, hashtable.get(num));
            }
        }

        public b a(int i, byte[] bArr) {
            if (bArr == null) {
                throw new IllegalArgumentException("Parameter value must not be null.");
            }
            if (i != 0 && (i <= 4 || i >= 63 || i == 48)) {
                throw new IllegalArgumentException("Parameter types must be in the range 0,5..47,49..62.");
            }
            if (i == 4) {
                throw new IllegalArgumentException("Parameter type 4 is reserved for internal use.");
            }
            this.a.put(ik.a(i), bArr);
            return this;
        }

        public b a(byte[] bArr) {
            return a(0, bArr);
        }

        public r9 a() {
            return new r9(this.a);
        }
    }
}
