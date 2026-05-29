package com.eidlink.idocr.e;

/* compiled from: XMSSAddress.java */
/* loaded from: classes.dex */
public abstract class bi {
    public final int a;
    public final long b;
    public final int c;
    public final int d;

    /* compiled from: XMSSAddress.java */
    public static abstract class a<T extends a> {
        public final int a;
        public int b = 0;
        public long c = 0;
        public int d = 0;

        public a(int i) {
            this.a = i;
        }

        public abstract T a();

        public T a(long j) {
            this.c = j;
            return (T) a();
        }

        public T b(int i) {
            this.b = i;
            return (T) a();
        }

        public T a(int i) {
            this.d = i;
            return (T) a();
        }
    }

    public bi(a aVar) {
        this.a = aVar.b;
        this.b = aVar.c;
        this.c = aVar.a;
        this.d = aVar.d;
    }

    public final int a() {
        return this.d;
    }

    public final int b() {
        return this.a;
    }

    public final long c() {
        return this.b;
    }

    public byte[] d() {
        byte[] bArr = new byte[32];
        lk.a(this.a, bArr, 0);
        lk.a(this.b, bArr, 4);
        lk.a(this.c, bArr, 12);
        lk.a(this.d, bArr, 28);
        return bArr;
    }
}
