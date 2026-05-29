package com.alipay.alipaysecuritysdk.modules.x;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;
import okio.ByteString;

/* compiled from: UnknownFieldMap.java */
/* loaded from: classes.dex */
public final class p3 {
    public Map<Integer, List<a>> a;

    /* compiled from: UnknownFieldMap.java */
    public static abstract class a {
        public final s3 a;

        public a(int i, s3 s3Var) {
            this.a = s3Var;
        }

        public abstract int a();

        public abstract void a(int i, r3 r3Var) throws IOException;
    }

    /* compiled from: UnknownFieldMap.java */
    public static final class b extends a {
        public final Integer b;

        public b(int i, Integer num) {
            super(i, s3.FIXED32);
            this.b = num;
        }

        @Override // com.alipay.alipaysecuritysdk.modules.x.p3.a
        public int a() {
            return 4;
        }

        @Override // com.alipay.alipaysecuritysdk.modules.x.p3.a
        public void a(int i, r3 r3Var) throws IOException {
            r3Var.b(i, s3.FIXED32);
            r3Var.b(this.b.intValue());
        }
    }

    /* compiled from: UnknownFieldMap.java */
    public static final class c extends a {
        public final Long b;

        public c(int i, Long l) {
            super(i, s3.FIXED64);
            this.b = l;
        }

        @Override // com.alipay.alipaysecuritysdk.modules.x.p3.a
        public int a() {
            return 8;
        }

        @Override // com.alipay.alipaysecuritysdk.modules.x.p3.a
        public void a(int i, r3 r3Var) throws IOException {
            r3Var.b(i, s3.FIXED64);
            r3Var.b(this.b.longValue());
        }
    }

    /* compiled from: UnknownFieldMap.java */
    public static final class d extends a {
        public final ByteString b;

        public d(int i, ByteString byteString) {
            super(i, s3.LENGTH_DELIMITED);
            this.b = byteString;
        }

        @Override // com.alipay.alipaysecuritysdk.modules.x.p3.a
        public int a() {
            return r3.a(this.b.size()) + this.b.size();
        }

        @Override // com.alipay.alipaysecuritysdk.modules.x.p3.a
        public void a(int i, r3 r3Var) throws IOException {
            r3Var.b(i, s3.LENGTH_DELIMITED);
            r3Var.d(this.b.size());
            r3Var.a(this.b.toByteArray());
        }
    }

    /* compiled from: UnknownFieldMap.java */
    public static final class e extends a {
        public final Long b;

        public e(int i, Long l) {
            super(i, s3.VARINT);
            this.b = l;
        }

        @Override // com.alipay.alipaysecuritysdk.modules.x.p3.a
        public int a() {
            return r3.a(this.b.longValue());
        }

        @Override // com.alipay.alipaysecuritysdk.modules.x.p3.a
        public void a(int i, r3 r3Var) throws IOException {
            r3Var.b(i, s3.VARINT);
            r3Var.c(this.b.longValue());
        }
    }

    public p3() {
    }

    public final Map<Integer, List<a>> a() {
        if (this.a == null) {
            this.a = new TreeMap();
        }
        return this.a;
    }

    public p3(p3 p3Var) {
        if (p3Var.a != null) {
            a().putAll(p3Var.a);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final <T> void a(Map<Integer, List<a>> map, int i, T t, s3 s3Var) throws IOException {
        a eVar;
        List<a> arrayList = map.get(Integer.valueOf(i));
        if (arrayList == null) {
            arrayList = new ArrayList<>();
            map.put(Integer.valueOf(i), arrayList);
        }
        int iOrdinal = s3Var.ordinal();
        if (iOrdinal == 0) {
            eVar = new e(i, (Long) t);
        } else if (iOrdinal == 1) {
            eVar = new c(i, (Long) t);
        } else if (iOrdinal == 2) {
            eVar = new d(i, (ByteString) t);
        } else if (iOrdinal == 5) {
            eVar = new b(i, (Integer) t);
        } else {
            throw new IllegalArgumentException("Unsupported wireType = " + s3Var);
        }
        if (arrayList.size() > 0 && arrayList.get(0).a != eVar.a) {
            throw new IOException(String.format("Wire type %s differs from previous type %s for tag %s", eVar.a, arrayList.get(0).a, Integer.valueOf(i)));
        }
        arrayList.add(eVar);
    }
}
