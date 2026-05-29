package com.eidlink.idocr.e;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: PasswordConverter.java */
/* loaded from: classes.dex */
public abstract class q6 implements g6 {
    public static final q6 V;
    public static final q6 W;
    public static final q6 X;
    public static final /* synthetic */ q6[] Y;

    /* compiled from: PasswordConverter.java */
    public enum a extends q6 {
        public a(String str, int i) {
            super(str, i, null);
        }

        @Override // com.eidlink.idocr.e.g6
        public byte[] a(char[] cArr) {
            return p6.b(cArr);
        }

        @Override // com.eidlink.idocr.e.g6
        public String getType() {
            return "ASCII";
        }
    }

    static {
        a aVar = new a("ASCII", 0);
        V = aVar;
        q6 q6Var = new q6("UTF8", 1) { // from class: com.eidlink.idocr.e.q6.b
            {
                a aVar2 = null;
            }

            @Override // com.eidlink.idocr.e.g6
            public byte[] a(char[] cArr) {
                return p6.c(cArr);
            }

            @Override // com.eidlink.idocr.e.g6
            public String getType() {
                return "UTF8";
            }
        };
        W = q6Var;
        q6 q6Var2 = new q6("PKCS12", 2) { // from class: com.eidlink.idocr.e.q6.c
            {
                a aVar2 = null;
            }

            @Override // com.eidlink.idocr.e.g6
            public byte[] a(char[] cArr) {
                return p6.a(cArr);
            }

            @Override // com.eidlink.idocr.e.g6
            public String getType() {
                return "PKCS12";
            }
        };
        X = q6Var2;
        Y = new q6[]{aVar, q6Var, q6Var2};
    }

    public q6(String str, int i) {
    }

    public static q6 valueOf(String str) {
        return (q6) Enum.valueOf(q6.class, str);
    }

    public static q6[] values() {
        return (q6[]) Y.clone();
    }

    public /* synthetic */ q6(String str, int i, a aVar) {
        this(str, i);
    }
}
