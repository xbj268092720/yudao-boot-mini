package com.alibaba.fastjson.util;

import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONException;
import com.alibaba.fastjson.PropertyNamingStrategy;
import com.alibaba.fastjson.annotation.JSONCreator;
import com.alibaba.fastjson.annotation.JSONField;
import com.alibaba.fastjson.annotation.JSONPOJOBuilder;
import com.alibaba.fastjson.annotation.JSONType;
import com.alibaba.fastjson.parser.Feature;
import com.alibaba.fastjson.serializer.SerializerFeature;
import java.lang.annotation.Annotation;
import java.lang.reflect.Constructor;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.lang.reflect.Modifier;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.lang.reflect.TypeVariable;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;

/* loaded from: classes.dex */
public class JavaBeanInfo {
    public final Method buildMethod;
    public final Class<?> builderClass;
    public final Class<?> clazz;
    public final Constructor<?> creatorConstructor;
    public Type[] creatorConstructorParameterTypes;
    public String[] creatorConstructorParameters;
    public final Constructor<?> defaultConstructor;
    public final int defaultConstructorParameterSize;
    public final Method factoryMethod;
    public final FieldInfo[] fields;
    public final JSONType jsonType;
    public boolean kotlin;
    public Constructor<?> kotlinDefaultConstructor;
    public String[] orders;
    public final int parserFeatures;
    public final FieldInfo[] sortedFields;
    public final String typeKey;
    public final String typeName;

    public JavaBeanInfo(Class<?> cls, Class<?> cls2, Constructor<?> constructor, Constructor<?> constructor2, Method method, Method method2, JSONType jSONType, List<FieldInfo> list) {
        JSONField jSONField;
        this.clazz = cls;
        this.builderClass = cls2;
        this.defaultConstructor = constructor;
        this.creatorConstructor = constructor2;
        this.factoryMethod = method;
        this.parserFeatures = TypeUtils.getParserFeatures(cls);
        this.buildMethod = method2;
        this.jsonType = jSONType;
        if (jSONType != null) {
            String strTypeName = jSONType.typeName();
            String strTypeKey = jSONType.typeKey();
            this.typeKey = strTypeKey.length() <= 0 ? null : strTypeKey;
            if (strTypeName.length() != 0) {
                this.typeName = strTypeName;
            } else {
                this.typeName = cls.getName();
            }
            String[] strArrOrders = jSONType.orders();
            this.orders = strArrOrders.length == 0 ? null : strArrOrders;
        } else {
            this.typeName = cls.getName();
            this.typeKey = null;
            this.orders = null;
        }
        FieldInfo[] fieldInfoArr = new FieldInfo[list.size()];
        this.fields = fieldInfoArr;
        list.toArray(fieldInfoArr);
        FieldInfo[] fieldInfoArr2 = new FieldInfo[fieldInfoArr.length];
        boolean z = false;
        if (this.orders != null) {
            LinkedHashMap linkedHashMap = new LinkedHashMap(list.size());
            for (FieldInfo fieldInfo : fieldInfoArr) {
                linkedHashMap.put(fieldInfo.name, fieldInfo);
            }
            int i = 0;
            for (String str : this.orders) {
                FieldInfo fieldInfo2 = (FieldInfo) linkedHashMap.get(str);
                if (fieldInfo2 != null) {
                    fieldInfoArr2[i] = fieldInfo2;
                    linkedHashMap.remove(str);
                    i++;
                }
            }
            Iterator it = linkedHashMap.values().iterator();
            while (it.hasNext()) {
                fieldInfoArr2[i] = (FieldInfo) it.next();
                i++;
            }
        } else {
            System.arraycopy(fieldInfoArr, 0, fieldInfoArr2, 0, fieldInfoArr.length);
            Arrays.sort(fieldInfoArr2);
        }
        this.sortedFields = Arrays.equals(this.fields, fieldInfoArr2) ? this.fields : fieldInfoArr2;
        if (constructor != null) {
            this.defaultConstructorParameterSize = constructor.getParameterTypes().length;
        } else if (method != null) {
            this.defaultConstructorParameterSize = method.getParameterTypes().length;
        } else {
            this.defaultConstructorParameterSize = 0;
        }
        if (constructor2 != null) {
            this.creatorConstructorParameterTypes = constructor2.getParameterTypes();
            boolean zIsKotlin = TypeUtils.isKotlin(cls);
            this.kotlin = zIsKotlin;
            if (zIsKotlin) {
                this.creatorConstructorParameters = TypeUtils.getKoltinConstructorParameters(cls);
                try {
                    this.kotlinDefaultConstructor = cls.getConstructor(new Class[0]);
                } catch (Throwable unused) {
                }
                Annotation[][] parameterAnnotations = TypeUtils.getParameterAnnotations(constructor2);
                for (int i2 = 0; i2 < this.creatorConstructorParameters.length && i2 < parameterAnnotations.length; i2++) {
                    Annotation[] annotationArr = parameterAnnotations[i2];
                    int length = annotationArr.length;
                    int i3 = 0;
                    while (true) {
                        if (i3 >= length) {
                            jSONField = null;
                            break;
                        }
                        Annotation annotation = annotationArr[i3];
                        if (annotation instanceof JSONField) {
                            jSONField = (JSONField) annotation;
                            break;
                        }
                        i3++;
                    }
                    if (jSONField != null) {
                        String strName = jSONField.name();
                        if (strName.length() > 0) {
                            this.creatorConstructorParameters[i2] = strName;
                        }
                    }
                }
                return;
            }
            if (this.creatorConstructorParameterTypes.length == this.fields.length) {
                int i4 = 0;
                while (true) {
                    Type[] typeArr = this.creatorConstructorParameterTypes;
                    if (i4 >= typeArr.length) {
                        z = true;
                        break;
                    } else if (typeArr[i4] != this.fields[i4].fieldClass) {
                        break;
                    } else {
                        i4++;
                    }
                }
            }
            if (z) {
                return;
            }
            this.creatorConstructorParameters = ASMUtils.lookupParameterNames(constructor2);
        }
    }

    private static FieldInfo getField(List<FieldInfo> list, String str) {
        for (FieldInfo fieldInfo : list) {
            if (fieldInfo.name.equals(str)) {
                return fieldInfo;
            }
            Field field = fieldInfo.field;
            if (field != null && fieldInfo.getAnnotation() != null && field.getName().equals(str)) {
                return fieldInfo;
            }
        }
        return null;
    }

    static boolean add(List<FieldInfo> list, FieldInfo fieldInfo) {
        for (int size = list.size() - 1; size >= 0; size--) {
            FieldInfo fieldInfo2 = list.get(size);
            if (fieldInfo2.name.equals(fieldInfo.name) && (!fieldInfo2.getOnly || fieldInfo.getOnly)) {
                if (fieldInfo2.fieldClass.isAssignableFrom(fieldInfo.fieldClass)) {
                    list.set(size, fieldInfo);
                    return true;
                }
                if (fieldInfo2.compareTo(fieldInfo) >= 0) {
                    return false;
                }
                list.set(size, fieldInfo);
                return true;
            }
        }
        list.add(fieldInfo);
        return true;
    }

    public static JavaBeanInfo build(Class<?> cls, Type type, PropertyNamingStrategy propertyNamingStrategy) {
        return build(cls, type, propertyNamingStrategy, false, TypeUtils.compatibleWithJavaBean, false);
    }

    private static Map<TypeVariable, Type> buildGenericInfo(Class<?> cls) {
        Class<? super Object> superclass = cls.getSuperclass();
        HashMap map = null;
        if (superclass == null) {
            return null;
        }
        while (true) {
            Class<? super Object> cls2 = superclass;
            Class<?> cls3 = cls;
            cls = cls2;
            if (cls == null || cls == Object.class) {
                break;
            }
            if (cls3.getGenericSuperclass() instanceof ParameterizedType) {
                Type[] actualTypeArguments = ((ParameterizedType) cls3.getGenericSuperclass()).getActualTypeArguments();
                TypeVariable<Class<?>>[] typeParameters = cls.getTypeParameters();
                for (int i = 0; i < actualTypeArguments.length; i++) {
                    if (map == null) {
                        map = new HashMap();
                    }
                    if (map.containsKey(actualTypeArguments[i])) {
                        map.put(typeParameters[i], map.get(actualTypeArguments[i]));
                    } else {
                        map.put(typeParameters[i], actualTypeArguments[i]);
                    }
                }
            }
            superclass = cls.getSuperclass();
        }
        return map;
    }

    public static JavaBeanInfo build(Class<?> cls, Type type, PropertyNamingStrategy propertyNamingStrategy, boolean z, boolean z2) {
        return build(cls, type, propertyNamingStrategy, z, z2, false);
    }

    /* JADX WARN: Removed duplicated region for block: B:123:0x025d  */
    /* JADX WARN: Removed duplicated region for block: B:184:0x0341  */
    /* JADX WARN: Removed duplicated region for block: B:185:0x0347  */
    /* JADX WARN: Removed duplicated region for block: B:238:0x0474  */
    /* JADX WARN: Removed duplicated region for block: B:303:0x0641  */
    /* JADX WARN: Removed duplicated region for block: B:305:0x0655  */
    /* JADX WARN: Removed duplicated region for block: B:410:0x089a  */
    /* JADX WARN: Removed duplicated region for block: B:412:0x08a0  */
    /* JADX WARN: Removed duplicated region for block: B:416:0x08cd  */
    /* JADX WARN: Removed duplicated region for block: B:418:0x08d1  */
    /* JADX WARN: Removed duplicated region for block: B:430:0x0959  */
    /* JADX WARN: Removed duplicated region for block: B:433:0x096c  */
    /* JADX WARN: Removed duplicated region for block: B:438:0x09ba  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x00c1  */
    /* JADX WARN: Removed duplicated region for block: B:483:0x0a8c  */
    /* JADX WARN: Removed duplicated region for block: B:494:0x0b08  */
    /* JADX WARN: Removed duplicated region for block: B:525:0x099c A[EDGE_INSN: B:525:0x099c->B:436:0x099c BREAK  A[LOOP:4: B:301:0x063c->B:435:0x098a], SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:88:0x01a1  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x01ab  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static JavaBeanInfo build(Class<?> cls, Type type, PropertyNamingStrategy propertyNamingStrategy, boolean z, boolean z2, boolean z3) {
        Constructor<?> defaultConstructor;
        Constructor<?> constructor;
        ArrayList arrayList;
        boolean z4;
        PropertyNamingStrategy propertyNamingStrategy2;
        Method[] methodArr;
        Constructor<?> constructor2;
        String str;
        Field[] fieldArr;
        Class<?> cls2;
        JSONType jSONType;
        PropertyNamingStrategy propertyNamingStrategy3;
        Method[] methodArr2;
        int i;
        int length;
        int i2;
        String str2;
        int i3;
        int length2;
        int i4;
        int i5;
        int i6;
        String str3;
        int i7;
        Method[] methodArr3;
        Field[] fieldArr2;
        JSONField jSONField;
        String propertyNameByMethodName;
        Field[] fieldArr3;
        Field field;
        int i8;
        int i9;
        ArrayList arrayList2;
        Class<?> cls3;
        Field[] fieldArr4;
        String propertyNameByMethodName2;
        Field field2;
        boolean z5;
        int i10;
        Field[] fieldArr5;
        int i11;
        String str4;
        Method[] methodArr4;
        JSONField jSONField2;
        int i12;
        PropertyNamingStrategy propertyNamingStrategy4;
        Class<?> cls4;
        PropertyNamingStrategy propertyNamingStrategy5;
        Field[] fieldArr6;
        int i13;
        int i14;
        Method[] methodArr5;
        String str5;
        String str6;
        Field[] fieldArr7;
        Class<?> cls5;
        JSONType jSONType2;
        PropertyNamingStrategy propertyNamingStrategy6;
        Method[] methodArr6;
        int i15;
        int i16;
        int i17;
        String str7;
        StringBuilder sb;
        String str8;
        String str9;
        char cCharAt;
        Constructor<?> creatorConstructor;
        boolean z6;
        int i18;
        String[] strArrLookupParameterNames;
        boolean z7;
        String[] strArrLookupParameterNames2;
        JSONField jSONField3;
        int iOf;
        int i19;
        int i20;
        JSONField jSONField4;
        String strName;
        int i21;
        int i22;
        int iOf2;
        JSONField jSONField5;
        Field field3;
        String strName2;
        int iOrdinal;
        int iOf3;
        int iOf4;
        Field field4;
        Field field5;
        String[] strArr;
        Constructor<?> creatorConstructor2;
        PropertyNamingStrategy propertyNamingStrategyNaming;
        Class<?> cls6 = cls;
        boolean z8 = z3;
        JSONType jSONType3 = (JSONType) TypeUtils.getAnnotation(cls6, JSONType.class);
        PropertyNamingStrategy propertyNamingStrategy7 = (jSONType3 == null || (propertyNamingStrategyNaming = jSONType3.naming()) == null || propertyNamingStrategyNaming == PropertyNamingStrategy.CamelCase) ? propertyNamingStrategy : propertyNamingStrategyNaming;
        Class<?> builderClass = getBuilderClass(cls6, jSONType3);
        Field[] declaredFields = cls.getDeclaredFields();
        Method[] methods = cls.getMethods();
        Map<TypeVariable, Type> mapBuildGenericInfo = buildGenericInfo(cls);
        boolean zIsKotlin = TypeUtils.isKotlin(cls);
        Constructor<?>[] declaredConstructors = cls.getDeclaredConstructors();
        if (!zIsKotlin || declaredConstructors.length == 1) {
            if (builderClass == null) {
                defaultConstructor = getDefaultConstructor(cls6, declaredConstructors);
            } else {
                defaultConstructor = getDefaultConstructor(builderClass, builderClass.getDeclaredConstructors());
            }
            constructor = defaultConstructor;
        } else {
            constructor = null;
        }
        Method method = null;
        Method factoryMethod = null;
        ArrayList arrayList3 = new ArrayList();
        if (z) {
            for (Class<?> superclass = cls6; superclass != null; superclass = superclass.getSuperclass()) {
                computeFields(cls6, type, propertyNamingStrategy7, arrayList3, superclass.getDeclaredFields());
            }
            if (constructor != null) {
                TypeUtils.setAccessible(constructor);
            }
            return new JavaBeanInfo(cls, builderClass, constructor, null, null, null, jSONType3, arrayList3);
        }
        boolean z9 = cls.isInterface() || Modifier.isAbstract(cls.getModifiers());
        if ((constructor == null && builderClass == null) || z9) {
            Type mixInAnnotations = JSON.getMixInAnnotations(cls);
            if (!(mixInAnnotations instanceof Class) || (creatorConstructor2 = getCreatorConstructor(((Class) mixInAnnotations).getConstructors())) == null) {
                creatorConstructor = null;
                if (creatorConstructor == null) {
                    creatorConstructor = getCreatorConstructor(declaredConstructors);
                }
                constructor2 = creatorConstructor;
                if (constructor2 == null && !z9) {
                    TypeUtils.setAccessible(constructor2);
                    Class<?>[] parameterTypes = constructor2.getParameterTypes();
                    if (parameterTypes.length > 0) {
                        String[] strArrLookupParameterNames3 = null;
                        int i23 = 0;
                        for (Annotation[][] parameterAnnotations = TypeUtils.getParameterAnnotations(constructor2); i23 < parameterTypes.length && i23 < parameterAnnotations.length; parameterAnnotations = parameterAnnotations) {
                            Annotation[] annotationArr = parameterAnnotations[i23];
                            int length3 = annotationArr.length;
                            int i24 = 0;
                            while (true) {
                                if (i24 >= length3) {
                                    jSONField5 = null;
                                    break;
                                }
                                Annotation annotation = annotationArr[i24];
                                Annotation[] annotationArr2 = annotationArr;
                                if (annotation instanceof JSONField) {
                                    jSONField5 = (JSONField) annotation;
                                    break;
                                }
                                i24++;
                                annotationArr = annotationArr2;
                            }
                            Class<?> cls7 = parameterTypes[i23];
                            Type type2 = constructor2.getGenericParameterTypes()[i23];
                            if (jSONField5 != null) {
                                field3 = TypeUtils.getField(cls6, jSONField5.name(), declaredFields);
                                iOrdinal = jSONField5.ordinal();
                                iOf3 = SerializerFeature.of(jSONField5.serialzeFeatures());
                                iOf4 = Feature.of(jSONField5.parseFeatures());
                                strName2 = jSONField5.name();
                            } else {
                                field3 = null;
                                strName2 = null;
                                iOrdinal = 0;
                                iOf3 = 0;
                                iOf4 = 0;
                            }
                            if (strName2 == null || strName2.length() == 0) {
                                if (strArrLookupParameterNames3 == null) {
                                    strArrLookupParameterNames3 = ASMUtils.lookupParameterNames(constructor2);
                                }
                                strName2 = strArrLookupParameterNames3[i23];
                            }
                            if (field3 == null) {
                                if (strArrLookupParameterNames3 == null) {
                                    if (zIsKotlin) {
                                        strArrLookupParameterNames3 = TypeUtils.getKoltinConstructorParameters(cls);
                                    } else {
                                        strArrLookupParameterNames3 = ASMUtils.lookupParameterNames(constructor2);
                                    }
                                }
                                field4 = field3;
                                if (strArrLookupParameterNames3.length > i23) {
                                    strArr = strArrLookupParameterNames3;
                                    field5 = TypeUtils.getField(cls6, strArrLookupParameterNames3[i23], declaredFields);
                                }
                                ArrayList arrayList4 = arrayList3;
                                add(arrayList4, new FieldInfo(strName2, cls, cls7, type2, field5, iOrdinal, iOf3, iOf4));
                                i23++;
                                parameterTypes = parameterTypes;
                                methods = methods;
                                arrayList3 = arrayList4;
                                propertyNamingStrategy7 = propertyNamingStrategy7;
                                strArrLookupParameterNames3 = strArr;
                            } else {
                                field4 = field3;
                            }
                            field5 = field4;
                            strArr = strArrLookupParameterNames3;
                            ArrayList arrayList42 = arrayList3;
                            add(arrayList42, new FieldInfo(strName2, cls, cls7, type2, field5, iOrdinal, iOf3, iOf4));
                            i23++;
                            parameterTypes = parameterTypes;
                            methods = methods;
                            arrayList3 = arrayList42;
                            propertyNamingStrategy7 = propertyNamingStrategy7;
                            strArrLookupParameterNames3 = strArr;
                        }
                    }
                    arrayList = arrayList3;
                    propertyNamingStrategy2 = propertyNamingStrategy7;
                    methodArr = methods;
                } else {
                    arrayList = arrayList3;
                    propertyNamingStrategy2 = propertyNamingStrategy7;
                    methodArr = methods;
                    factoryMethod = getFactoryMethod(cls6, methodArr, z8);
                    if (factoryMethod == null) {
                        TypeUtils.setAccessible(factoryMethod);
                        Class<?>[] parameterTypes2 = factoryMethod.getParameterTypes();
                        if (parameterTypes2.length > 0) {
                            Annotation[][] parameterAnnotations2 = TypeUtils.getParameterAnnotations(factoryMethod);
                            String[] strArrLookupParameterNames4 = null;
                            int i25 = 0;
                            while (i25 < parameterTypes2.length) {
                                Annotation[] annotationArr3 = parameterAnnotations2[i25];
                                int length4 = annotationArr3.length;
                                int i26 = 0;
                                while (true) {
                                    if (i26 >= length4) {
                                        jSONField4 = null;
                                        break;
                                    }
                                    Annotation annotation2 = annotationArr3[i26];
                                    if (annotation2 instanceof JSONField) {
                                        jSONField4 = (JSONField) annotation2;
                                        break;
                                    }
                                    i26++;
                                }
                                if (jSONField4 == null && (!z8 || !TypeUtils.isJacksonCreator(factoryMethod))) {
                                    throw new JSONException("illegal json creator");
                                }
                                if (jSONField4 != null) {
                                    strName = jSONField4.name();
                                    int iOrdinal2 = jSONField4.ordinal();
                                    int iOf5 = SerializerFeature.of(jSONField4.serialzeFeatures());
                                    i21 = iOrdinal2;
                                    iOf2 = Feature.of(jSONField4.parseFeatures());
                                    i22 = iOf5;
                                } else {
                                    strName = null;
                                    i21 = 0;
                                    i22 = 0;
                                    iOf2 = 0;
                                }
                                if (strName == null || strName.length() == 0) {
                                    if (strArrLookupParameterNames4 == null) {
                                        strArrLookupParameterNames4 = ASMUtils.lookupParameterNames(factoryMethod);
                                    }
                                    strName = strArrLookupParameterNames4[i25];
                                }
                                String[] strArr2 = strArrLookupParameterNames4;
                                add(arrayList, new FieldInfo(strName, cls, parameterTypes2[i25], factoryMethod.getGenericParameterTypes()[i25], TypeUtils.getField(cls6, strName, declaredFields), i21, i22, iOf2));
                                i25++;
                                z8 = z3;
                                parameterTypes2 = parameterTypes2;
                                strArrLookupParameterNames4 = strArr2;
                            }
                            return new JavaBeanInfo(cls, builderClass, null, null, factoryMethod, null, jSONType3, arrayList);
                        }
                    } else if (!z9) {
                        String name = cls.getName();
                        if (zIsKotlin && declaredConstructors.length > 0) {
                            String[] koltinConstructorParameters = TypeUtils.getKoltinConstructorParameters(cls);
                            Constructor<?> kotlinConstructor = TypeUtils.getKotlinConstructor(declaredConstructors, koltinConstructorParameters);
                            TypeUtils.setAccessible(kotlinConstructor);
                            constructor2 = kotlinConstructor;
                            strArrLookupParameterNames = koltinConstructorParameters;
                        } else {
                            int length5 = declaredConstructors.length;
                            String[] strArr3 = null;
                            int i27 = 0;
                            while (true) {
                                if (i27 >= length5) {
                                    z6 = true;
                                    i18 = 0;
                                    strArrLookupParameterNames = strArr3;
                                    break;
                                }
                                Constructor<?> constructor3 = declaredConstructors[i27];
                                Class<?>[] parameterTypes3 = constructor3.getParameterTypes();
                                if (name.equals("org.springframework.security.web.authentication.WebAuthenticationDetails")) {
                                    if (parameterTypes3.length == 2) {
                                        z7 = false;
                                        if (parameterTypes3[0] == String.class) {
                                            if (parameterTypes3[1] == String.class) {
                                                constructor3.setAccessible(true);
                                                strArrLookupParameterNames = ASMUtils.lookupParameterNames(constructor3);
                                                constructor2 = constructor3;
                                                i18 = 0;
                                                z6 = true;
                                                break;
                                            }
                                        }
                                        i27++;
                                    } else {
                                        i27++;
                                    }
                                } else {
                                    z7 = false;
                                    if (name.equals("org.springframework.security.web.authentication.preauth.PreAuthenticatedAuthenticationToken")) {
                                        if (parameterTypes3.length == 3 && parameterTypes3[0] == Object.class) {
                                            if (parameterTypes3[1] == Object.class && parameterTypes3[2] == Collection.class) {
                                                constructor3.setAccessible(true);
                                                strArrLookupParameterNames = new String[]{"principal", "credentials", "authorities"};
                                                constructor2 = constructor3;
                                                break;
                                            }
                                            i27++;
                                        }
                                        i27++;
                                    } else {
                                        if (name.equals("org.springframework.security.core.authority.SimpleGrantedAuthority")) {
                                            z6 = true;
                                            i18 = 0;
                                            if (parameterTypes3.length == 1 && parameterTypes3[0] == String.class) {
                                                strArrLookupParameterNames = new String[]{"authority"};
                                                constructor2 = constructor3;
                                                break;
                                            }
                                        } else if (((constructor3.getModifiers() & 1) != 0) && (strArrLookupParameterNames2 = ASMUtils.lookupParameterNames(constructor3)) != null && strArrLookupParameterNames2.length != 0 && (constructor2 == null || strArr3 == null || strArrLookupParameterNames2.length > strArr3.length)) {
                                            constructor2 = constructor3;
                                            strArr3 = strArrLookupParameterNames2;
                                        }
                                        i27++;
                                    }
                                }
                            }
                            Class<?>[] parameterTypes4 = strArrLookupParameterNames == null ? constructor2.getParameterTypes() : null;
                            if (strArrLookupParameterNames == null && parameterTypes4.length == strArrLookupParameterNames.length) {
                                Annotation[][] parameterAnnotations3 = TypeUtils.getParameterAnnotations(constructor2);
                                int i28 = i18;
                                while (i28 < parameterTypes4.length) {
                                    Annotation[] annotationArr4 = parameterAnnotations3[i28];
                                    String str10 = strArrLookupParameterNames[i28];
                                    int length6 = annotationArr4.length;
                                    int i29 = i18;
                                    while (true) {
                                        if (i29 >= length6) {
                                            jSONField3 = null;
                                            break;
                                        }
                                        Annotation annotation3 = annotationArr4[i29];
                                        if (annotation3 instanceof JSONField) {
                                            jSONField3 = (JSONField) annotation3;
                                            break;
                                        }
                                        i29++;
                                    }
                                    Class<?> cls8 = parameterTypes4[i28];
                                    Type type3 = constructor2.getGenericParameterTypes()[i28];
                                    Field field6 = TypeUtils.getField(cls6, str10, declaredFields);
                                    if (field6 != null && jSONField3 == null) {
                                        jSONField3 = (JSONField) TypeUtils.getAnnotation(field6, JSONField.class);
                                    }
                                    if (jSONField3 == null) {
                                        if ("org.springframework.security.core.userdetails.User".equals(name) && "password".equals(str10)) {
                                            iOf = Feature.InitStringFieldAsEmpty.mask;
                                            i20 = i18;
                                            i19 = i20;
                                        } else {
                                            i20 = i18;
                                            i19 = i20;
                                            iOf = i19;
                                        }
                                    } else {
                                        String strName3 = jSONField3.name();
                                        if (strName3.length() != 0) {
                                            str10 = strName3;
                                        }
                                        int iOrdinal3 = jSONField3.ordinal();
                                        int iOf6 = SerializerFeature.of(jSONField3.serialzeFeatures());
                                        iOf = Feature.of(jSONField3.parseFeatures());
                                        i19 = iOf6;
                                        i20 = iOrdinal3;
                                    }
                                    add(arrayList, new FieldInfo(str10, cls, cls8, type3, field6, i20, i19, iOf));
                                    i28++;
                                    name = name;
                                    z6 = true;
                                    strArrLookupParameterNames = strArrLookupParameterNames;
                                    parameterTypes4 = parameterTypes4;
                                    i18 = 0;
                                }
                                z4 = z6;
                                if (!zIsKotlin && !cls.getName().equals("javax.servlet.http.Cookie")) {
                                    return new JavaBeanInfo(cls, builderClass, null, constructor2, null, null, jSONType3, arrayList);
                                }
                            } else {
                                throw new JSONException("default constructor not found. " + cls6);
                            }
                        }
                        z6 = true;
                        i18 = 0;
                        if (strArrLookupParameterNames == null) {
                        }
                        if (strArrLookupParameterNames == null) {
                        }
                        throw new JSONException("default constructor not found. " + cls6);
                    }
                }
                z4 = true;
            } else {
                try {
                    creatorConstructor = cls6.getConstructor(creatorConstructor2.getParameterTypes());
                } catch (NoSuchMethodException unused) {
                }
                if (creatorConstructor == null) {
                }
                constructor2 = creatorConstructor;
                if (constructor2 == null) {
                    arrayList = arrayList3;
                    propertyNamingStrategy2 = propertyNamingStrategy7;
                    methodArr = methods;
                    factoryMethod = getFactoryMethod(cls6, methodArr, z8);
                    if (factoryMethod == null) {
                    }
                    z4 = true;
                }
            }
        } else {
            arrayList = arrayList3;
            z4 = true;
            propertyNamingStrategy2 = propertyNamingStrategy7;
            methodArr = methods;
            constructor2 = null;
        }
        if (constructor != null) {
            TypeUtils.setAccessible(constructor);
        }
        String str11 = "set";
        if (builderClass != null) {
            JSONPOJOBuilder jSONPOJOBuilder = (JSONPOJOBuilder) TypeUtils.getAnnotation(builderClass, JSONPOJOBuilder.class);
            String strWithPrefix = jSONPOJOBuilder != null ? jSONPOJOBuilder.withPrefix() : null;
            if (strWithPrefix == null) {
                strWithPrefix = "with";
            }
            String str12 = strWithPrefix;
            Method[] methods2 = builderClass.getMethods();
            int length7 = methods2.length;
            int i30 = 0;
            while (i30 < length7) {
                Method method2 = methods2[i30];
                if (!Modifier.isStatic(method2.getModifiers()) && method2.getReturnType().equals(builderClass)) {
                    JSONField superMethodAnnotation = (JSONField) TypeUtils.getAnnotation(method2, JSONField.class);
                    if (superMethodAnnotation == null) {
                        superMethodAnnotation = TypeUtils.getSuperMethodAnnotation(cls6, method2);
                    }
                    JSONField jSONField6 = superMethodAnnotation;
                    if (jSONField6 == null) {
                        i13 = i30;
                        i14 = length7;
                        methodArr5 = methods2;
                        str5 = str12;
                        str6 = str11;
                        fieldArr7 = declaredFields;
                        cls5 = builderClass;
                        jSONType2 = jSONType3;
                        propertyNamingStrategy6 = propertyNamingStrategy2;
                        methodArr6 = methodArr;
                        i15 = 0;
                        i16 = 0;
                        i17 = 0;
                    } else if (jSONField6.deserialize()) {
                        int iOrdinal4 = jSONField6.ordinal();
                        int iOf7 = SerializerFeature.of(jSONField6.serialzeFeatures());
                        int iOf8 = Feature.of(jSONField6.parseFeatures());
                        if (jSONField6.name().length() != 0) {
                            i13 = i30;
                            i14 = length7;
                            methodArr5 = methods2;
                            fieldArr7 = declaredFields;
                            cls5 = builderClass;
                            jSONType2 = jSONType3;
                            propertyNamingStrategy6 = propertyNamingStrategy2;
                            methodArr6 = methodArr;
                            add(arrayList, new FieldInfo(jSONField6.name(), method2, null, cls, type, iOrdinal4, iOf7, iOf8, jSONField6, null, null, mapBuildGenericInfo));
                            str8 = str12;
                            str9 = str11;
                        } else {
                            i13 = i30;
                            i14 = length7;
                            methodArr5 = methods2;
                            str5 = str12;
                            str6 = str11;
                            fieldArr7 = declaredFields;
                            cls5 = builderClass;
                            jSONType2 = jSONType3;
                            propertyNamingStrategy6 = propertyNamingStrategy2;
                            methodArr6 = methodArr;
                            i15 = iOrdinal4;
                            i16 = iOf7;
                            i17 = iOf8;
                        }
                    } else {
                        i13 = i30;
                        i14 = length7;
                        methodArr5 = methods2;
                        str8 = str12;
                        str9 = str11;
                        fieldArr7 = declaredFields;
                        cls5 = builderClass;
                        jSONType2 = jSONType3;
                        propertyNamingStrategy6 = propertyNamingStrategy2;
                        methodArr6 = methodArr;
                    }
                    String name2 = method2.getName();
                    String str13 = str6;
                    if (name2.startsWith(str13) && name2.length() > 3) {
                        sb = new StringBuilder(name2.substring(3));
                    } else if (str5.length() == 0) {
                        sb = new StringBuilder(name2);
                    } else {
                        str7 = str5;
                        if (name2.startsWith(str7) && name2.length() > str7.length()) {
                            sb = new StringBuilder(name2.substring(str7.length()));
                            cCharAt = sb.charAt(0);
                            if (str7.length() != 0 || Character.isUpperCase(cCharAt)) {
                                sb.setCharAt(0, Character.toLowerCase(cCharAt));
                                str8 = str7;
                                str9 = str13;
                                add(arrayList, new FieldInfo(sb.toString(), method2, null, cls, type, i15, i16, i17, jSONField6, null, null, mapBuildGenericInfo));
                            }
                        }
                        str8 = str7;
                        str9 = str13;
                    }
                    str7 = str5;
                    cCharAt = sb.charAt(0);
                    if (str7.length() != 0) {
                    }
                    sb.setCharAt(0, Character.toLowerCase(cCharAt));
                    str8 = str7;
                    str9 = str13;
                    add(arrayList, new FieldInfo(sb.toString(), method2, null, cls, type, i15, i16, i17, jSONField6, null, null, mapBuildGenericInfo));
                }
                i30 = i13 + 1;
                cls6 = cls;
                methodArr = methodArr6;
                str12 = str8;
                jSONType3 = jSONType2;
                length7 = i14;
                methods2 = methodArr5;
                declaredFields = fieldArr7;
                builderClass = cls5;
                propertyNamingStrategy2 = propertyNamingStrategy6;
                str11 = str9;
                z4 = true;
            }
            str = str11;
            fieldArr = declaredFields;
            cls2 = builderClass;
            jSONType = jSONType3;
            propertyNamingStrategy3 = propertyNamingStrategy2;
            methodArr2 = methodArr;
            if (cls2 != null) {
                JSONPOJOBuilder jSONPOJOBuilder2 = (JSONPOJOBuilder) TypeUtils.getAnnotation(cls2, JSONPOJOBuilder.class);
                String strBuildMethod = jSONPOJOBuilder2 != null ? jSONPOJOBuilder2.buildMethod() : null;
                if (strBuildMethod == null || strBuildMethod.length() == 0) {
                    strBuildMethod = "build";
                }
                i = 0;
                try {
                    method = cls2.getMethod(strBuildMethod, new Class[0]);
                } catch (NoSuchMethodException | SecurityException unused2) {
                }
                if (method == null) {
                    try {
                        method = cls2.getMethod("create", new Class[0]);
                    } catch (NoSuchMethodException | SecurityException unused3) {
                    }
                }
                if (method == null) {
                    throw new JSONException("buildMethod not found.");
                }
                TypeUtils.setAccessible(method);
            }
            length = methodArr2.length;
            i2 = i;
            while (true) {
                str2 = "get";
                i3 = 4;
                if (i2 < length) {
                    break;
                }
                Method method3 = methodArr2[i2];
                int iOrdinal5 = 0;
                int iOf9 = 0;
                int i31 = 0;
                String name3 = method3.getName();
                if (Modifier.isStatic(method3.getModifiers())) {
                    i8 = i2;
                    i9 = length;
                    i11 = i;
                    cls4 = cls2;
                    methodArr4 = methodArr2;
                    fieldArr5 = fieldArr;
                    propertyNamingStrategy5 = propertyNamingStrategy3;
                    str4 = str;
                } else {
                    Class<?> returnType = method3.getReturnType();
                    if ((returnType.equals(Void.TYPE) || returnType.equals(method3.getDeclaringClass())) && method3.getDeclaringClass() != Object.class) {
                        Class<?>[] parameterTypes5 = method3.getParameterTypes();
                        if (parameterTypes5.length != 0) {
                            if (parameterTypes5.length > 2) {
                                i8 = i2;
                                i9 = length;
                                i11 = i;
                                cls4 = cls2;
                                methodArr4 = methodArr2;
                                fieldArr5 = fieldArr;
                                propertyNamingStrategy5 = propertyNamingStrategy3;
                                str4 = str;
                            } else {
                                JSONField superMethodAnnotation2 = (JSONField) TypeUtils.getAnnotation(method3, JSONField.class);
                                if (superMethodAnnotation2 != null && parameterTypes5.length == 2 && parameterTypes5[i] == String.class && parameterTypes5[1] == Object.class) {
                                    i8 = i2;
                                    i9 = length;
                                    add(arrayList, new FieldInfo("", method3, null, cls, type, 0, 0, 0, superMethodAnnotation2, null, null, mapBuildGenericInfo));
                                } else {
                                    i8 = i2;
                                    i9 = length;
                                    if (parameterTypes5.length == 1) {
                                        if (superMethodAnnotation2 == null) {
                                            superMethodAnnotation2 = TypeUtils.getSuperMethodAnnotation(cls, method3);
                                        }
                                        if (superMethodAnnotation2 != null || name3.length() >= 4) {
                                            if (superMethodAnnotation2 != null) {
                                                if (superMethodAnnotation2.deserialize()) {
                                                    iOrdinal5 = superMethodAnnotation2.ordinal();
                                                    iOf9 = SerializerFeature.of(superMethodAnnotation2.serialzeFeatures());
                                                    int iOf10 = Feature.of(superMethodAnnotation2.parseFeatures());
                                                    if (superMethodAnnotation2.name().length() != 0) {
                                                        add(arrayList, new FieldInfo(superMethodAnnotation2.name(), method3, null, cls, type, iOrdinal5, iOf9, iOf10, superMethodAnnotation2, null, null, mapBuildGenericInfo));
                                                    } else {
                                                        i31 = iOf10;
                                                    }
                                                }
                                            }
                                            String str14 = str;
                                            if ((superMethodAnnotation2 != null || name3.startsWith(str14)) && cls2 == null) {
                                                char cCharAt2 = name3.charAt(3);
                                                if (zIsKotlin) {
                                                    arrayList2 = new ArrayList();
                                                    for (int i32 = 0; i32 < methodArr2.length; i32++) {
                                                        if (methodArr2[i32].getName().startsWith("get")) {
                                                            arrayList2.add(methodArr2[i32].getName());
                                                        }
                                                    }
                                                } else {
                                                    arrayList2 = null;
                                                }
                                                if (Character.isUpperCase(cCharAt2) || cCharAt2 > 512) {
                                                    cls3 = cls;
                                                    fieldArr4 = fieldArr;
                                                    if (zIsKotlin) {
                                                        propertyNameByMethodName2 = TypeUtils.getPropertyNameByMethodName("g" + name3.substring(1));
                                                    } else if (TypeUtils.compatibleWithJavaBean) {
                                                        propertyNameByMethodName2 = TypeUtils.decapitalize(name3.substring(3));
                                                    } else {
                                                        propertyNameByMethodName2 = TypeUtils.getPropertyNameByMethodName(name3);
                                                    }
                                                } else {
                                                    if (cCharAt2 != '_') {
                                                        cls3 = cls;
                                                        fieldArr6 = fieldArr;
                                                        if (cCharAt2 == 'f') {
                                                            propertyNameByMethodName2 = name3.substring(3);
                                                        } else if (name3.length() >= 5 && Character.isUpperCase(name3.charAt(4))) {
                                                            propertyNameByMethodName2 = TypeUtils.decapitalize(name3.substring(3));
                                                        } else {
                                                            propertyNameByMethodName2 = name3.substring(3);
                                                            field2 = TypeUtils.getField(cls3, propertyNameByMethodName2, fieldArr6);
                                                            if (field2 == null) {
                                                                fieldArr5 = fieldArr6;
                                                                str4 = str14;
                                                                cls4 = cls2;
                                                                methodArr4 = methodArr2;
                                                            }
                                                        }
                                                        fieldArr4 = fieldArr6;
                                                    } else if (zIsKotlin) {
                                                        if (arrayList2.contains("g" + name3.substring(1))) {
                                                            propertyNameByMethodName2 = name3.substring(3);
                                                        } else {
                                                            propertyNameByMethodName2 = "is" + name3.substring(3);
                                                        }
                                                        cls3 = cls;
                                                        fieldArr6 = fieldArr;
                                                        field2 = TypeUtils.getField(cls3, propertyNameByMethodName2, fieldArr6);
                                                    } else {
                                                        cls3 = cls;
                                                        fieldArr6 = fieldArr;
                                                        String strSubstring = name3.substring(4);
                                                        Field field7 = TypeUtils.getField(cls3, strSubstring, fieldArr6);
                                                        if (field7 != null || (field7 = TypeUtils.getField(cls3, (propertyNameByMethodName2 = name3.substring(3)), fieldArr6)) == null) {
                                                            propertyNameByMethodName2 = strSubstring;
                                                        }
                                                        field2 = field7;
                                                    }
                                                    fieldArr4 = fieldArr6;
                                                    if (field2 == null) {
                                                        field2 = TypeUtils.getField(cls3, propertyNameByMethodName2, fieldArr4);
                                                    }
                                                    if (field2 != null) {
                                                        i10 = 0;
                                                        if (parameterTypes5[0] == Boolean.TYPE) {
                                                            z5 = true;
                                                            field2 = TypeUtils.getField(cls3, "is" + Character.toUpperCase(propertyNameByMethodName2.charAt(0)) + propertyNameByMethodName2.substring(1), fieldArr4);
                                                        } else {
                                                            z5 = true;
                                                        }
                                                    } else {
                                                        z5 = true;
                                                        i10 = 0;
                                                    }
                                                    if (field2 == null) {
                                                        JSONField jSONField7 = (JSONField) TypeUtils.getAnnotation(field2, JSONField.class);
                                                        if (jSONField7 != null) {
                                                            if (jSONField7.deserialize()) {
                                                                iOrdinal5 = jSONField7.ordinal();
                                                                iOf9 = SerializerFeature.of(jSONField7.serialzeFeatures());
                                                                int iOf11 = Feature.of(jSONField7.parseFeatures());
                                                                if (jSONField7.name().length() != 0) {
                                                                    fieldArr5 = fieldArr4;
                                                                    i11 = i10;
                                                                    methodArr4 = methodArr2;
                                                                    str4 = str14;
                                                                    add(arrayList, new FieldInfo(jSONField7.name(), method3, field2, cls, type, iOrdinal5, iOf9, iOf11, superMethodAnnotation2, jSONField7, null, mapBuildGenericInfo));
                                                                    cls4 = cls2;
                                                                } else {
                                                                    fieldArr5 = fieldArr4;
                                                                    i11 = i10;
                                                                    str4 = str14;
                                                                    methodArr4 = methodArr2;
                                                                    i12 = iOf11;
                                                                }
                                                            } else {
                                                                fieldArr5 = fieldArr4;
                                                                i11 = i10;
                                                                str4 = str14;
                                                                cls4 = cls2;
                                                                methodArr4 = methodArr2;
                                                            }
                                                            propertyNamingStrategy5 = propertyNamingStrategy3;
                                                        } else {
                                                            fieldArr5 = fieldArr4;
                                                            i11 = i10;
                                                            str4 = str14;
                                                            methodArr4 = methodArr2;
                                                            i12 = i31;
                                                        }
                                                        jSONField2 = jSONField7;
                                                    } else {
                                                        fieldArr5 = fieldArr4;
                                                        i11 = i10;
                                                        str4 = str14;
                                                        methodArr4 = methodArr2;
                                                        jSONField2 = null;
                                                        i12 = i31;
                                                    }
                                                    propertyNamingStrategy4 = propertyNamingStrategy3;
                                                    if (propertyNamingStrategy4 != null) {
                                                        propertyNameByMethodName2 = propertyNamingStrategy4.translate(propertyNameByMethodName2);
                                                    }
                                                    cls4 = cls2;
                                                    propertyNamingStrategy5 = propertyNamingStrategy4;
                                                    add(arrayList, new FieldInfo(propertyNameByMethodName2, method3, field2, cls, type, iOrdinal5, iOf9, i12, superMethodAnnotation2, jSONField2, null, mapBuildGenericInfo));
                                                }
                                                field2 = null;
                                                if (field2 == null) {
                                                }
                                                if (field2 != null) {
                                                }
                                                if (field2 == null) {
                                                }
                                                propertyNamingStrategy4 = propertyNamingStrategy3;
                                                if (propertyNamingStrategy4 != null) {
                                                }
                                                cls4 = cls2;
                                                propertyNamingStrategy5 = propertyNamingStrategy4;
                                                add(arrayList, new FieldInfo(propertyNameByMethodName2, method3, field2, cls, type, iOrdinal5, iOf9, i12, superMethodAnnotation2, jSONField2, null, mapBuildGenericInfo));
                                            } else {
                                                str4 = str14;
                                                cls4 = cls2;
                                                methodArr4 = methodArr2;
                                                fieldArr5 = fieldArr;
                                            }
                                            propertyNamingStrategy5 = propertyNamingStrategy3;
                                            i11 = 0;
                                        }
                                    }
                                    cls4 = cls2;
                                    methodArr4 = methodArr2;
                                    fieldArr5 = fieldArr;
                                    propertyNamingStrategy5 = propertyNamingStrategy3;
                                    str4 = str;
                                    i11 = 0;
                                }
                                cls4 = cls2;
                                methodArr4 = methodArr2;
                                fieldArr5 = fieldArr;
                                propertyNamingStrategy5 = propertyNamingStrategy3;
                                str4 = str;
                                i11 = 0;
                            }
                        }
                    }
                }
                i2 = i8 + 1;
                propertyNamingStrategy3 = propertyNamingStrategy5;
                length = i9;
                i = i11;
                methodArr2 = methodArr4;
                str = str4;
                cls2 = cls4;
                fieldArr = fieldArr5;
            }
            Class<?> cls9 = cls2;
            Field[] fieldArr8 = fieldArr;
            PropertyNamingStrategy propertyNamingStrategy8 = propertyNamingStrategy3;
            computeFields(cls, type, propertyNamingStrategy8, arrayList, cls.getFields());
            Method[] methods3 = cls.getMethods();
            length2 = methods3.length;
            i4 = i;
            while (i4 < length2) {
                Method method4 = methods3[i4];
                String name4 = method4.getName();
                if (name4.length() < i3 || Modifier.isStatic(method4.getModifiers()) || cls9 != null || !name4.startsWith(str2)) {
                    i5 = i4;
                    i6 = i3;
                    str3 = str2;
                    i7 = length2;
                    methodArr3 = methods3;
                    fieldArr2 = fieldArr8;
                } else if (Character.isUpperCase(name4.charAt(3)) && method4.getParameterTypes().length == 0 && ((Collection.class.isAssignableFrom(method4.getReturnType()) || Map.class.isAssignableFrom(method4.getReturnType()) || AtomicBoolean.class == method4.getReturnType() || AtomicInteger.class == method4.getReturnType() || AtomicLong.class == method4.getReturnType()) && ((jSONField = (JSONField) TypeUtils.getAnnotation(method4, JSONField.class)) == null || !jSONField.deserialize()))) {
                    if (jSONField != null && jSONField.name().length() > 0) {
                        propertyNameByMethodName = jSONField.name();
                        field = null;
                        fieldArr3 = fieldArr8;
                    } else {
                        propertyNameByMethodName = TypeUtils.getPropertyNameByMethodName(name4);
                        fieldArr3 = fieldArr8;
                        Field field8 = TypeUtils.getField(cls, propertyNameByMethodName, fieldArr3);
                        if (field8 == null) {
                            field = null;
                        } else {
                            JSONField jSONField8 = (JSONField) TypeUtils.getAnnotation(field8, JSONField.class);
                            if (jSONField8 == null || jSONField8.deserialize()) {
                                if (Collection.class.isAssignableFrom(method4.getReturnType()) || Map.class.isAssignableFrom(method4.getReturnType())) {
                                    field = field8;
                                }
                            }
                            fieldArr2 = fieldArr3;
                            i5 = i4;
                            i6 = i3;
                            str3 = str2;
                            i7 = length2;
                            methodArr3 = methods3;
                        }
                    }
                    if (propertyNamingStrategy8 != null) {
                        propertyNameByMethodName = propertyNamingStrategy8.translate(propertyNameByMethodName);
                    }
                    String str15 = propertyNameByMethodName;
                    if (getField(arrayList, str15) != null) {
                        fieldArr2 = fieldArr3;
                        i5 = i4;
                        i6 = i3;
                        str3 = str2;
                        i7 = length2;
                        methodArr3 = methods3;
                    } else {
                        fieldArr2 = fieldArr3;
                        i5 = i4;
                        i6 = i3;
                        str3 = str2;
                        i7 = length2;
                        methodArr3 = methods3;
                        add(arrayList, new FieldInfo(str15, method4, field, cls, type, 0, 0, 0, jSONField, null, null, mapBuildGenericInfo));
                    }
                } else {
                    i5 = i4;
                    i6 = i3;
                    str3 = str2;
                    i7 = length2;
                    methodArr3 = methods3;
                    fieldArr2 = fieldArr8;
                }
                i4 = i5 + 1;
                length2 = i7;
                i3 = i6;
                str2 = str3;
                methods3 = methodArr3;
                fieldArr8 = fieldArr2;
            }
            Field[] fieldArr9 = fieldArr8;
            if (arrayList.size() == 0) {
                if (TypeUtils.isXmlField(cls) ? true : z) {
                    for (Class<?> superclass2 = cls; superclass2 != null; superclass2 = superclass2.getSuperclass()) {
                        computeFields(cls, type, propertyNamingStrategy8, arrayList, fieldArr9);
                    }
                }
            }
            return new JavaBeanInfo(cls, cls9, constructor, constructor2, factoryMethod, method, jSONType, arrayList);
        }
        str = "set";
        fieldArr = declaredFields;
        cls2 = builderClass;
        jSONType = jSONType3;
        propertyNamingStrategy3 = propertyNamingStrategy2;
        methodArr2 = methodArr;
        i = 0;
        length = methodArr2.length;
        i2 = i;
        while (true) {
            str2 = "get";
            i3 = 4;
            if (i2 < length) {
            }
            i2 = i8 + 1;
            propertyNamingStrategy3 = propertyNamingStrategy5;
            length = i9;
            i = i11;
            methodArr2 = methodArr4;
            str = str4;
            cls2 = cls4;
            fieldArr = fieldArr5;
        }
        Class<?> cls92 = cls2;
        Field[] fieldArr82 = fieldArr;
        PropertyNamingStrategy propertyNamingStrategy82 = propertyNamingStrategy3;
        computeFields(cls, type, propertyNamingStrategy82, arrayList, cls.getFields());
        Method[] methods32 = cls.getMethods();
        length2 = methods32.length;
        i4 = i;
        while (i4 < length2) {
        }
        Field[] fieldArr92 = fieldArr82;
        if (arrayList.size() == 0) {
        }
        return new JavaBeanInfo(cls, cls92, constructor, constructor2, factoryMethod, method, jSONType, arrayList);
    }

    /* JADX WARN: Removed duplicated region for block: B:24:0x005a  */
    /* JADX WARN: Removed duplicated region for block: B:6:0x0019  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private static void computeFields(Class<?> cls, Type type, PropertyNamingStrategy propertyNamingStrategy, List<FieldInfo> list, Field[] fieldArr) {
        int i;
        int i2;
        int i3;
        int i4;
        int i5;
        Map<TypeVariable, Type> mapBuildGenericInfo = buildGenericInfo(cls);
        int length = fieldArr.length;
        int i6 = 0;
        while (i6 < length) {
            Field field = fieldArr[i6];
            int modifiers = field.getModifiers();
            if ((modifiers & 8) != 0) {
                i4 = i6;
                i5 = length;
            } else {
                boolean z = true;
                if ((modifiers & 16) != 0) {
                    Class<?> type2 = field.getType();
                    if (Map.class.isAssignableFrom(type2) || Collection.class.isAssignableFrom(type2) || AtomicLong.class.equals(type2) || AtomicInteger.class.equals(type2) || AtomicBoolean.class.equals(type2)) {
                        Iterator<FieldInfo> it = list.iterator();
                        while (true) {
                            if (!it.hasNext()) {
                                z = false;
                                break;
                            } else if (it.next().name.equals(field.getName())) {
                                break;
                            }
                        }
                        if (!z) {
                            String name = field.getName();
                            JSONField jSONField = (JSONField) TypeUtils.getAnnotation(field, JSONField.class);
                            if (jSONField != null) {
                                if (jSONField.deserialize()) {
                                    int iOrdinal = jSONField.ordinal();
                                    int iOf = SerializerFeature.of(jSONField.serialzeFeatures());
                                    int iOf2 = Feature.of(jSONField.parseFeatures());
                                    if (jSONField.name().length() != 0) {
                                        name = jSONField.name();
                                    }
                                    i = iOrdinal;
                                    i2 = iOf;
                                    i3 = iOf2;
                                }
                                i4 = i6;
                                i5 = length;
                            } else {
                                i = 0;
                                i2 = 0;
                                i3 = 0;
                            }
                            if (propertyNamingStrategy != null) {
                                name = propertyNamingStrategy.translate(name);
                            }
                            i4 = i6;
                            i5 = length;
                            add(list, new FieldInfo(name, null, field, cls, type, i, i2, i3, null, jSONField, null, mapBuildGenericInfo));
                        }
                    }
                }
            }
            i6 = i4 + 1;
            length = i5;
        }
    }

    static Constructor<?> getDefaultConstructor(Class<?> cls, Constructor<?>[] constructorArr) {
        Constructor<?> constructor = null;
        if (Modifier.isAbstract(cls.getModifiers())) {
            return null;
        }
        int length = constructorArr.length;
        int i = 0;
        while (true) {
            if (i >= length) {
                break;
            }
            Constructor<?> constructor2 = constructorArr[i];
            if (constructor2.getParameterTypes().length == 0) {
                constructor = constructor2;
                break;
            }
            i++;
        }
        if (constructor != null || !cls.isMemberClass() || Modifier.isStatic(cls.getModifiers())) {
            return constructor;
        }
        for (Constructor<?> constructor3 : constructorArr) {
            Class<?>[] parameterTypes = constructor3.getParameterTypes();
            if (parameterTypes.length == 1 && parameterTypes[0].equals(cls.getDeclaringClass())) {
                return constructor3;
            }
        }
        return constructor;
    }

    public static Constructor<?> getCreatorConstructor(Constructor[] constructorArr) {
        boolean z;
        Constructor constructor = null;
        for (Constructor constructor2 : constructorArr) {
            if (((JSONCreator) constructor2.getAnnotation(JSONCreator.class)) != null) {
                if (constructor != null) {
                    throw new JSONException("multi-JSONCreator");
                }
                constructor = constructor2;
            }
        }
        if (constructor != null) {
            return constructor;
        }
        for (Constructor constructor3 : constructorArr) {
            Annotation[][] parameterAnnotations = TypeUtils.getParameterAnnotations(constructor3);
            if (parameterAnnotations.length != 0) {
                int length = parameterAnnotations.length;
                int i = 0;
                while (true) {
                    z = true;
                    if (i >= length) {
                        break;
                    }
                    Annotation[] annotationArr = parameterAnnotations[i];
                    int length2 = annotationArr.length;
                    int i2 = 0;
                    while (true) {
                        if (i2 >= length2) {
                            z = false;
                            break;
                        }
                        if (annotationArr[i2] instanceof JSONField) {
                            break;
                        }
                        i2++;
                    }
                    if (!z) {
                        z = false;
                        break;
                    }
                    i++;
                }
                if (!z) {
                    continue;
                } else {
                    if (constructor != null) {
                        throw new JSONException("multi-JSONCreator");
                    }
                    constructor = constructor3;
                }
            }
        }
        return constructor;
    }

    private static Method getFactoryMethod(Class<?> cls, Method[] methodArr, boolean z) {
        Method method = null;
        for (Method method2 : methodArr) {
            if (Modifier.isStatic(method2.getModifiers()) && cls.isAssignableFrom(method2.getReturnType()) && ((JSONCreator) TypeUtils.getAnnotation(method2, JSONCreator.class)) != null) {
                if (method != null) {
                    throw new JSONException("multi-JSONCreator");
                }
                method = method2;
            }
        }
        if (method != null || !z) {
            return method;
        }
        for (Method method3 : methodArr) {
            if (TypeUtils.isJacksonCreator(method3)) {
                return method3;
            }
        }
        return method;
    }

    public static Class<?> getBuilderClass(JSONType jSONType) {
        return getBuilderClass(null, jSONType);
    }

    public static Class<?> getBuilderClass(Class<?> cls, JSONType jSONType) {
        Class<?> clsBuilder;
        if (cls != null && cls.getName().equals("org.springframework.security.web.savedrequest.DefaultSavedRequest")) {
            return TypeUtils.loadClass("org.springframework.security.web.savedrequest.DefaultSavedRequest$Builder");
        }
        if (jSONType == null || (clsBuilder = jSONType.builder()) == Void.class) {
            return null;
        }
        return clsBuilder;
    }
}
