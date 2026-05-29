package com.alipay.alipaysecuritysdk.modules.x;

import com.alipay.alipaysecuritysdk.modules.x.k3;
import java.io.IOException;
import java.lang.reflect.Field;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import okio.ByteString;

/* compiled from: MessageAdapter.java */
/* loaded from: classes.dex */
public final class l3<M extends k3> {
    public final q3 a;
    public final Class<M> b;
    public final Map<String, Integer> c = new LinkedHashMap();
    public final o3<b> d;

    /* compiled from: MessageAdapter.java */
    public static final class b {
        public final int a;
        public final String b;
        public final k3.b c;
        public final k3.c d;
        public final boolean e;
        public final Field f;

        public b(int i, String str, k3.b bVar, k3.c cVar, boolean z, Class<?> cls, Field field, Field field2) {
            this.a = i;
            this.b = str;
            this.c = bVar;
            this.d = cVar;
            this.e = z;
            if (bVar != k3.b.ENUM) {
                k3.b bVar2 = k3.b.MESSAGE;
            }
            this.f = field;
        }
    }

    public l3(q3 q3Var, Class<M> cls) {
        Field[] fieldArr;
        this.a = q3Var;
        this.b = cls;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        Field[] declaredFields = cls.getDeclaredFields();
        int length = declaredFields.length;
        int i = 0;
        while (i < length) {
            Field field = declaredFields[i];
            n3 n3Var = (n3) field.getAnnotation(n3.class);
            if (n3Var != null) {
                int iTag = n3Var.tag();
                String name = field.getName();
                this.c.put(name, Integer.valueOf(iTag));
                k3.b bVarType = n3Var.type();
                fieldArr = declaredFields;
                linkedHashMap.put(Integer.valueOf(iTag), new b(iTag, name, bVarType, n3Var.label(), n3Var.redacted(), bVarType == k3.b.ENUM ? a(field) : bVarType == k3.b.MESSAGE ? b(field) : null, field, a(name)));
            } else {
                fieldArr = declaredFields;
            }
            i++;
            declaredFields = fieldArr;
        }
        this.d = o3.a(linkedHashMap);
    }

    public Object a(M m, b bVar) {
        Field field = bVar.f;
        if (field == null) {
            throw new AssertionError("Field is not of type \"Message\"");
        }
        try {
            return field.get(m);
        } catch (IllegalAccessException e) {
            throw new AssertionError(e);
        }
    }

    public final Class<k3> b(Field field) {
        Class type = field.getType();
        if (k3.class.isAssignableFrom(type)) {
            return type;
        }
        if (!List.class.isAssignableFrom(type)) {
            return null;
        }
        Type type2 = ((ParameterizedType) field.getGenericType()).getActualTypeArguments()[0];
        if (!(type2 instanceof Class)) {
            return null;
        }
        Class<k3> cls = (Class) type2;
        if (k3.class.isAssignableFrom(cls)) {
            return cls;
        }
        return null;
    }

    public int a(M m) {
        int iA;
        int i = 0;
        for (b bVar : this.d.b) {
            Object objA = a((l3<M>) m, bVar);
            if (objA != null) {
                int i2 = bVar.a;
                k3.b bVar2 = bVar.c;
                k3.c cVar = bVar.d;
                if (cVar.isRepeated()) {
                    if (cVar.isPacked()) {
                        iA = a((List<?>) objA, i2, bVar2);
                    } else {
                        Iterator it = ((List) objA).iterator();
                        int iA2 = 0;
                        while (it.hasNext()) {
                            iA2 += a(i2, it.next(), bVar2);
                        }
                        i += iA2;
                    }
                } else {
                    iA = a(i2, objA, bVar2);
                }
                i += iA;
            }
        }
        if (m instanceof h3) {
            ((h3) m).getClass();
        }
        return i + m.getUnknownFieldsSerializedSize();
    }

    public void a(M m, r3 r3Var) throws IOException {
        for (b bVar : this.d.b) {
            Object objA = a((l3<M>) m, bVar);
            if (objA != null) {
                int i = bVar.a;
                k3.b bVar2 = bVar.c;
                k3.c cVar = bVar.d;
                if (cVar.isRepeated()) {
                    if (cVar.isPacked()) {
                        a(r3Var, (List<?>) objA, i, bVar2);
                    } else {
                        Iterator it = ((List) objA).iterator();
                        while (it.hasNext()) {
                            a(r3Var, i, it.next(), bVar2);
                        }
                    }
                } else {
                    a(r3Var, i, objA, bVar2);
                }
            }
        }
        if (m instanceof h3) {
            ((h3) m).getClass();
        }
        m.writeUnknownFieldMap(r3Var);
    }

    public final Field a(String str) {
        try {
            return this.b.getField(str);
        } catch (NoSuchFieldException unused) {
            throw new AssertionError("No builder field " + this.b.getName() + "." + str);
        }
    }

    public final int a(int i, Object obj, k3.b bVar) {
        return r3.a(r3.a(i, s3.VARINT)) + a(obj, bVar);
    }

    public final Class<Enum> a(Field field) {
        Class type = field.getType();
        if (Enum.class.isAssignableFrom(type)) {
            return type;
        }
        if (!List.class.isAssignableFrom(type)) {
            return null;
        }
        Type type2 = ((ParameterizedType) field.getGenericType()).getActualTypeArguments()[0];
        if (!(type2 instanceof Class)) {
            return null;
        }
        Class<Enum> cls = (Class) type2;
        if (Enum.class.isAssignableFrom(cls)) {
            return cls;
        }
        return null;
    }

    public final int a(List<?> list, int i, k3.b bVar) {
        Iterator<?> it = list.iterator();
        int iA = 0;
        while (it.hasNext()) {
            iA += a(it.next(), bVar);
        }
        return r3.a(r3.a(i, s3.LENGTH_DELIMITED)) + r3.a(iA) + iA;
    }

    public final void a(r3 r3Var, List<?> list, int i, k3.b bVar) throws IOException {
        Iterator<?> it = list.iterator();
        int iA = 0;
        while (it.hasNext()) {
            iA += a(it.next(), bVar);
        }
        r3Var.b(i, s3.LENGTH_DELIMITED);
        r3Var.d(iA);
        Iterator<?> it2 = list.iterator();
        while (it2.hasNext()) {
            a(r3Var, it2.next(), bVar);
        }
    }

    public final int a(Object obj, k3.b bVar) {
        int size;
        int iA;
        switch (bVar) {
            case INT32:
                int iIntValue = ((Integer) obj).intValue();
                if (iIntValue >= 0) {
                    return r3.a(iIntValue);
                }
                return 10;
            case INT64:
            case UINT64:
                return r3.a(((Long) obj).longValue());
            case UINT32:
                return r3.a(((Integer) obj).intValue());
            case SINT32:
                int iIntValue2 = ((Integer) obj).intValue();
                return r3.a((iIntValue2 >> 31) ^ (iIntValue2 << 1));
            case SINT64:
                long jLongValue = ((Long) obj).longValue();
                return r3.a((jLongValue >> 63) ^ (jLongValue << 1));
            case BOOL:
                return 1;
            case ENUM:
                m3 m3Var = (m3) obj;
                this.a.a(m3Var.getClass());
                return r3.a(m3Var.a());
            case STRING:
                String str = (String) obj;
                int length = str.length();
                int i = 0;
                int i2 = 0;
                while (i < length) {
                    char cCharAt = str.charAt(i);
                    if (cCharAt <= 127) {
                        i2++;
                    } else if (cCharAt <= 2047) {
                        i2 += 2;
                    } else if (Character.isHighSurrogate(cCharAt)) {
                        i2 += 4;
                        i++;
                    } else {
                        i2 += 3;
                    }
                    i++;
                }
                return r3.a(i2) + i2;
            case BYTES:
                size = ((ByteString) obj).size();
                iA = r3.a(size);
                break;
            case MESSAGE:
                size = ((k3) obj).getSerializedSize();
                iA = r3.a(size);
                break;
            case FIXED32:
            case SFIXED32:
            case FLOAT:
                return 4;
            case FIXED64:
            case SFIXED64:
            case DOUBLE:
                return 8;
            default:
                throw new RuntimeException();
        }
        return iA + size;
    }

    public final void a(r3 r3Var, int i, Object obj, k3.b bVar) throws IOException {
        r3Var.b(i, bVar.wireType());
        a(r3Var, obj, bVar);
    }

    public final void a(r3 r3Var, Object obj, k3.b bVar) throws IOException {
        switch (bVar) {
            case INT32:
                int iIntValue = ((Integer) obj).intValue();
                if (iIntValue >= 0) {
                    r3Var.d(iIntValue);
                    return;
                } else {
                    r3Var.c(iIntValue);
                    return;
                }
            case INT64:
            case UINT64:
                r3Var.c(((Long) obj).longValue());
                return;
            case UINT32:
                r3Var.d(((Integer) obj).intValue());
                return;
            case SINT32:
                int iIntValue2 = ((Integer) obj).intValue();
                r3Var.d((iIntValue2 >> 31) ^ (iIntValue2 << 1));
                return;
            case SINT64:
                long jLongValue = ((Long) obj).longValue();
                r3Var.c((jLongValue >> 63) ^ (jLongValue << 1));
                return;
            case BOOL:
                r3Var.c(((Boolean) obj).booleanValue() ? 1 : 0);
                return;
            case ENUM:
                m3 m3Var = (m3) obj;
                this.a.a(m3Var.getClass());
                r3Var.d(m3Var.a());
                return;
            case STRING:
                byte[] bytes = ((String) obj).getBytes("UTF-8");
                r3Var.d(bytes.length);
                r3Var.a(bytes);
                return;
            case BYTES:
                ByteString byteString = (ByteString) obj;
                r3Var.d(byteString.size());
                r3Var.a(byteString.toByteArray());
                return;
            case MESSAGE:
                k3 k3Var = (k3) obj;
                r3Var.d(k3Var.getSerializedSize());
                this.a.b(k3Var.getClass()).a((l3<M>) k3Var, r3Var);
                return;
            case FIXED32:
            case SFIXED32:
                r3Var.b(((Integer) obj).intValue());
                return;
            case FIXED64:
            case SFIXED64:
                r3Var.b(((Long) obj).longValue());
                return;
            case FLOAT:
                r3Var.b(Float.floatToIntBits(((Float) obj).floatValue()));
                return;
            case DOUBLE:
                r3Var.b(Double.doubleToLongBits(((Double) obj).doubleValue()));
                return;
            default:
                throw new RuntimeException();
        }
    }
}
