package com.alipay.alipaysecuritysdk.modules.x;

import com.alipay.alipaysecuritysdk.common.model.DynamicModel;
import com.alipay.alipaysecuritysdk.modules.x.l3;
import com.alipay.alipaysecuritysdk.modules.x.p3;
import io.rong.push.common.PushConst;
import java.io.IOException;
import java.lang.reflect.Field;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.Comparator;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import okio.ByteString;

/* compiled from: Message.java */
/* loaded from: classes.dex */
public abstract class k3 {
    private static final q3 WIRE = new q3(Arrays.asList(new Class[0]));
    private transient int cachedSerializedSize;
    public transient int hashCode = 0;
    private transient boolean haveCachedSerializedSize;
    private transient p3 unknownFields;

    /* compiled from: Message.java */
    public static abstract class a<T extends k3> {
    }

    /* compiled from: Message.java */
    public enum b {
        INT32(1),
        INT64(2),
        UINT32(3),
        UINT64(4),
        SINT32(5),
        SINT64(6),
        BOOL(7),
        ENUM(8),
        STRING(9),
        BYTES(10),
        MESSAGE(11),
        FIXED32(12),
        SFIXED32(13),
        FIXED64(14),
        SFIXED64(15),
        FLOAT(16),
        DOUBLE(17);

        public static final Comparator<b> ORDER_BY_NAME;
        private static final Map<String, b> TYPES_BY_NAME;
        private final int value;

        /* compiled from: Message.java */
        public static class a implements Comparator<b> {
            @Override // java.util.Comparator
            public int compare(b bVar, b bVar2) {
                return bVar.name().compareTo(bVar2.name());
            }
        }

        static {
            b bVar = INT32;
            b bVar2 = INT64;
            b bVar3 = UINT32;
            b bVar4 = UINT64;
            b bVar5 = SINT32;
            b bVar6 = SINT64;
            b bVar7 = BOOL;
            b bVar8 = ENUM;
            b bVar9 = STRING;
            b bVar10 = BYTES;
            b bVar11 = MESSAGE;
            b bVar12 = FIXED32;
            b bVar13 = SFIXED32;
            b bVar14 = FIXED64;
            b bVar15 = SFIXED64;
            b bVar16 = FLOAT;
            b bVar17 = DOUBLE;
            ORDER_BY_NAME = new a();
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            TYPES_BY_NAME = linkedHashMap;
            linkedHashMap.put("int32", bVar);
            linkedHashMap.put("int64", bVar2);
            linkedHashMap.put("uint32", bVar3);
            linkedHashMap.put("uint64", bVar4);
            linkedHashMap.put("sint32", bVar5);
            linkedHashMap.put("sint64", bVar6);
            linkedHashMap.put("bool", bVar7);
            linkedHashMap.put("enum", bVar8);
            linkedHashMap.put("string", bVar9);
            linkedHashMap.put("bytes", bVar10);
            linkedHashMap.put(PushConst.MESSAGE, bVar11);
            linkedHashMap.put("fixed32", bVar12);
            linkedHashMap.put("sfixed32", bVar13);
            linkedHashMap.put("fixed64", bVar14);
            linkedHashMap.put("sfixed64", bVar15);
            linkedHashMap.put("float", bVar16);
            linkedHashMap.put("double", bVar17);
        }

        b(int i) {
            this.value = i;
        }

        public static b of(String str) {
            return TYPES_BY_NAME.get(str);
        }

        public int value() {
            return this.value;
        }

        public s3 wireType() {
            switch (this) {
                case INT32:
                case INT64:
                case UINT32:
                case UINT64:
                case SINT32:
                case SINT64:
                case BOOL:
                case ENUM:
                    return s3.VARINT;
                case STRING:
                case BYTES:
                case MESSAGE:
                    return s3.LENGTH_DELIMITED;
                case FIXED32:
                case SFIXED32:
                case FLOAT:
                    return s3.FIXED32;
                case FIXED64:
                case SFIXED64:
                case DOUBLE:
                    return s3.FIXED64;
                default:
                    throw new AssertionError("No wiretype for datatype " + this);
            }
        }
    }

    /* compiled from: Message.java */
    public enum c {
        REQUIRED(32),
        OPTIONAL(64),
        REPEATED(128),
        PACKED(256);

        public static final Comparator<c> ORDER_BY_NAME = new a();
        private final int value;

        /* compiled from: Message.java */
        public static class a implements Comparator<c> {
            @Override // java.util.Comparator
            public int compare(c cVar, c cVar2) {
                return cVar.name().compareTo(cVar2.name());
            }
        }

        c(int i) {
            this.value = i;
        }

        public boolean isPacked() {
            return this == PACKED;
        }

        public boolean isRepeated() {
            return this == REPEATED || this == PACKED;
        }

        public int value() {
            return this.value;
        }
    }

    public k3(k3 k3Var) {
        p3 p3Var;
        if (k3Var == null || (p3Var = k3Var.unknownFields) == null) {
            return;
        }
        this.unknownFields = new p3(p3Var);
    }

    public static <T> List<T> copyOf(List<T> list) {
        if (list == null) {
            return null;
        }
        return new ArrayList(list);
    }

    public static <E extends Enum & m3> E enumFromInt(Class<E> cls, int i) {
        g3 g3VarA = WIRE.a(cls);
        try {
            return (E) ((Enum) g3VarA.d[g3VarA.e ? i - 1 : Arrays.binarySearch(g3VarA.c, i)]);
        } catch (IndexOutOfBoundsException unused) {
            throw new IllegalArgumentException("Unknown enum tag " + i + " for " + g3VarA.b.getCanonicalName());
        }
    }

    public static <T> List<T> immutableCopyOf(List<T> list) {
        return list == null ? Collections.emptyList() : Collections.unmodifiableList(new ArrayList(list));
    }

    public static <E extends Enum & m3> int intFromEnum(E e) {
        WIRE.a(e.getClass());
        return e.a();
    }

    private void write(r3 r3Var) {
        try {
            WIRE.b(getClass()).a((l3) this, r3Var);
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }

    public void addFixed32(int i, int i2) {
        try {
            p3 p3VarEnsureUnknownFieldMap = ensureUnknownFieldMap();
            p3VarEnsureUnknownFieldMap.a(p3VarEnsureUnknownFieldMap.a(), i, Integer.valueOf(i2), s3.FIXED32);
        } catch (IOException e) {
            throw new IllegalArgumentException(e.getMessage());
        }
    }

    public void addFixed64(int i, long j) {
        try {
            p3 p3VarEnsureUnknownFieldMap = ensureUnknownFieldMap();
            p3VarEnsureUnknownFieldMap.a(p3VarEnsureUnknownFieldMap.a(), i, Long.valueOf(j), s3.FIXED64);
        } catch (IOException e) {
            throw new IllegalArgumentException(e.getMessage());
        }
    }

    public void addLengthDelimited(int i, ByteString byteString) {
        try {
            p3 p3VarEnsureUnknownFieldMap = ensureUnknownFieldMap();
            p3VarEnsureUnknownFieldMap.a(p3VarEnsureUnknownFieldMap.a(), i, byteString, s3.LENGTH_DELIMITED);
        } catch (IOException e) {
            throw new IllegalArgumentException(e.getMessage());
        }
    }

    public void addVarint(int i, long j) {
        try {
            p3 p3VarEnsureUnknownFieldMap = ensureUnknownFieldMap();
            p3VarEnsureUnknownFieldMap.a(p3VarEnsureUnknownFieldMap.a(), i, Long.valueOf(j), s3.VARINT);
        } catch (IOException e) {
            throw new IllegalArgumentException(e.getMessage());
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void checkAvailability() throws IllegalAccessException, IllegalArgumentException {
        f3<? extends k3> f3Var;
        q3 q3Var = WIRE;
        Class<?> cls = getClass();
        synchronized (q3Var) {
            f3Var = q3Var.c.get(cls);
            if (f3Var == null) {
                f3Var = new f3<>(cls);
                q3Var.c.put(cls, f3Var);
            }
        }
        String str = "";
        try {
            int size = f3Var.b.size();
            StringBuilder sb = null;
            for (int i = 0; i < size; i++) {
                Field field = f3Var.b.get(i);
                if (field.get(this) == null) {
                    if (sb == null) {
                        sb = new StringBuilder();
                    } else {
                        str = DynamicModel.KEY_ABBR_ADYNAMIC_SWI;
                    }
                    sb.append("\n  ");
                    sb.append(field.getName());
                }
            }
            if (sb != null) {
                throw new IllegalStateException("Required field" + str + " not set:" + ((Object) sb));
            }
            for (Field field2 : f3Var.c) {
                try {
                    List list = (List) field2.get(this);
                    if (list == null) {
                        field2.set(this, Collections.emptyList());
                    } else if (list.isEmpty()) {
                        continue;
                    } else {
                        int size2 = list.size();
                        for (int i2 = 0; i2 < size2; i2++) {
                            if (list.get(i2) == null) {
                                throw new NullPointerException(String.format("Element at index %d of field %s is null", Integer.valueOf(i2), field2.getName()));
                            }
                        }
                    }
                } catch (IllegalAccessException unused) {
                    throw new AssertionError("Unable to access required fields");
                } catch (IllegalArgumentException unused2) {
                    throw new AssertionError("Unable to access required fields");
                }
            }
        } catch (IllegalAccessException unused3) {
            throw new AssertionError("Unable to access required fields");
        }
    }

    public p3 ensureUnknownFieldMap() {
        if (this.unknownFields == null) {
            this.unknownFields = new p3();
        }
        return this.unknownFields;
    }

    public boolean equals(Object obj, Object obj2) {
        return obj == obj2 || (obj != null && obj.equals(obj2));
    }

    public int getSerializedSize() {
        if (!this.haveCachedSerializedSize) {
            this.cachedSerializedSize = WIRE.b(getClass()).a((l3) this);
            this.haveCachedSerializedSize = true;
        }
        return this.cachedSerializedSize;
    }

    public int getUnknownFieldsSerializedSize() {
        Map<Integer, List<p3.a>> map;
        p3 p3Var = this.unknownFields;
        int iA = 0;
        if (p3Var != null && (map = p3Var.a) != null) {
            for (Map.Entry<Integer, List<p3.a>> entry : map.entrySet()) {
                Iterator<p3.a> it = entry.getValue().iterator();
                while (it.hasNext()) {
                    iA = iA + r3.a(r3.a(entry.getKey().intValue(), s3.VARINT)) + it.next().a();
                }
            }
        }
        return iA;
    }

    public void invalidCachedSerializedSize() {
        this.haveCachedSerializedSize = false;
    }

    public void setBuilder(a aVar) {
        throw null;
    }

    public byte[] toByteArray() throws IllegalAccessException, IllegalArgumentException {
        checkAvailability();
        l3 l3VarB = WIRE.b(getClass());
        int iA = l3VarB.a((l3) this);
        byte[] bArr = new byte[iA];
        try {
            l3VarB.a((l3) this, new r3(bArr, 0, iA));
            return bArr;
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }

    public String toString() {
        l3 l3VarB = WIRE.b(getClass());
        StringBuilder sb = new StringBuilder();
        sb.append(l3VarB.b.getSimpleName());
        sb.append("{");
        String str = "";
        for (l3.b bVar : l3VarB.d.b) {
            Object objA = l3VarB.a((l3) this, bVar);
            if (objA != null) {
                sb.append(str);
                sb.append(bVar.b);
                sb.append("=");
                if (bVar.e) {
                    objA = "██";
                }
                sb.append(objA);
                str = ", ";
            }
        }
        if (this instanceof h3) {
            sb.append(str);
            sb.append("{extensions={}}");
        }
        sb.append(com.alipay.sdk.m.y.l.d);
        return sb.toString();
    }

    public Collection<List<p3.a>> unknownFields() {
        p3 p3Var = this.unknownFields;
        return p3Var == null ? Collections.emptySet() : p3Var.a.values();
    }

    public void writeTo(byte[] bArr) throws IllegalAccessException, IllegalArgumentException {
        checkAvailability();
        writeTo(bArr, 0, bArr.length);
    }

    public void writeUnknownFieldMap(r3 r3Var) throws IOException {
        Map<Integer, List<p3.a>> map;
        p3 p3Var = this.unknownFields;
        if (p3Var == null || (map = p3Var.a) == null) {
            return;
        }
        for (Map.Entry<Integer, List<p3.a>> entry : map.entrySet()) {
            int iIntValue = entry.getKey().intValue();
            Iterator<p3.a> it = entry.getValue().iterator();
            while (it.hasNext()) {
                it.next().a(iIntValue, r3Var);
            }
        }
    }

    public boolean equals(List<?> list, List<?> list2) {
        if (list != null && list.isEmpty()) {
            list = null;
        }
        if (list2 != null && list2.isEmpty()) {
            list2 = null;
        }
        return list == list2 || (list != null && list.equals(list2));
    }

    public void writeTo(byte[] bArr, int i, int i2) throws IllegalAccessException, IllegalArgumentException {
        checkAvailability();
        write(new r3(bArr, i, i2));
    }

    public k3() {
    }
}
