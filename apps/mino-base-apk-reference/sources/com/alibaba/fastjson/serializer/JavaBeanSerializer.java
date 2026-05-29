package com.alibaba.fastjson.serializer;

import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONException;
import com.alibaba.fastjson.PropertyNamingStrategy;
import com.alibaba.fastjson.annotation.JSONField;
import com.alibaba.fastjson.annotation.JSONType;
import com.alibaba.fastjson.util.FieldInfo;
import com.alibaba.fastjson.util.TypeUtils;
import java.lang.reflect.Field;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Type;
import java.lang.reflect.WildcardType;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* loaded from: classes.dex */
public class JavaBeanSerializer extends SerializeFilterable implements ObjectSerializer {
    protected final SerializeBeanInfo beanInfo;
    protected final FieldSerializer[] getters;
    private volatile transient long[] hashArray;
    private volatile transient short[] hashArrayMapping;
    protected final FieldSerializer[] sortedGetters;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public JavaBeanSerializer(Class<?> cls) {
        this(cls, (Map<String, String>) null);
    }

    public JavaBeanSerializer(Class<?> cls, String... strArr) {
        this(cls, createAliasMap(strArr));
    }

    static Map<String, String> createAliasMap(String... strArr) {
        HashMap map = new HashMap();
        for (String str : strArr) {
            map.put(str, str);
        }
        return map;
    }

    public JSONType getJSONType() {
        return this.beanInfo.jsonType;
    }

    public Class<?> getType() {
        return this.beanInfo.beanType;
    }

    public JavaBeanSerializer(Class<?> cls, Map<String, String> map) {
        this(TypeUtils.buildBeanInfo(cls, map, null));
    }

    public JavaBeanSerializer(SerializeBeanInfo serializeBeanInfo) {
        boolean z;
        this.beanInfo = serializeBeanInfo;
        this.sortedGetters = new FieldSerializer[serializeBeanInfo.sortedFields.length];
        int i = 0;
        while (true) {
            FieldSerializer[] fieldSerializerArr = this.sortedGetters;
            if (i >= fieldSerializerArr.length) {
                break;
            }
            fieldSerializerArr[i] = new FieldSerializer(serializeBeanInfo.beanType, serializeBeanInfo.sortedFields[i]);
            i++;
        }
        if (serializeBeanInfo.fields == serializeBeanInfo.sortedFields) {
            this.getters = this.sortedGetters;
        } else {
            this.getters = new FieldSerializer[serializeBeanInfo.fields.length];
            int i2 = 0;
            while (true) {
                if (i2 >= this.getters.length) {
                    z = false;
                    break;
                }
                FieldSerializer fieldSerializer = getFieldSerializer(serializeBeanInfo.fields[i2].name);
                if (fieldSerializer == null) {
                    z = true;
                    break;
                } else {
                    this.getters[i2] = fieldSerializer;
                    i2++;
                }
            }
            if (z) {
                FieldSerializer[] fieldSerializerArr2 = this.sortedGetters;
                System.arraycopy(fieldSerializerArr2, 0, this.getters, 0, fieldSerializerArr2.length);
            }
        }
        if (serializeBeanInfo.jsonType != null) {
            for (Class<? extends SerializeFilter> cls : serializeBeanInfo.jsonType.serialzeFilters()) {
                try {
                    addFilter(cls.getConstructor(new Class[0]).newInstance(new Object[0]));
                } catch (Exception unused) {
                }
            }
        }
    }

    public void writeDirectNonContext(JSONSerializer jSONSerializer, Object obj, Object obj2, Type type, int i) throws Throwable {
        write(jSONSerializer, obj, obj2, type, i);
    }

    public void writeAsArray(JSONSerializer jSONSerializer, Object obj, Object obj2, Type type, int i) throws Throwable {
        write(jSONSerializer, obj, obj2, type, i);
    }

    public void writeAsArrayNonContext(JSONSerializer jSONSerializer, Object obj, Object obj2, Type type, int i) throws Throwable {
        write(jSONSerializer, obj, obj2, type, i);
    }

    @Override // com.alibaba.fastjson.serializer.ObjectSerializer
    public void write(JSONSerializer jSONSerializer, Object obj, Object obj2, Type type, int i) throws Throwable {
        write(jSONSerializer, obj, obj2, type, i, false);
    }

    public void writeNoneASM(JSONSerializer jSONSerializer, Object obj, Object obj2, Type type, int i) throws Throwable {
        write(jSONSerializer, obj, obj2, type, i, false);
    }

    /* JADX WARN: Removed duplicated region for block: B:105:0x0151 A[PHI: r25
  0x0151: PHI (r25v9 com.alibaba.fastjson.serializer.FieldSerializer) = 
  (r25v7 com.alibaba.fastjson.serializer.FieldSerializer)
  (r25v7 com.alibaba.fastjson.serializer.FieldSerializer)
  (r25v11 com.alibaba.fastjson.serializer.FieldSerializer)
  (r25v7 com.alibaba.fastjson.serializer.FieldSerializer)
  (r25v7 com.alibaba.fastjson.serializer.FieldSerializer)
 binds: [B:74:0x0101, B:87:0x0120, B:104:0x014f, B:92:0x0131, B:79:0x010c] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:106:0x015b  */
    /* JADX WARN: Removed duplicated region for block: B:257:0x035d  */
    /* JADX WARN: Removed duplicated region for block: B:258:0x035f A[Catch: Exception -> 0x0496, all -> 0x04f4, TryCatch #1 {Exception -> 0x0496, blocks: (B:115:0x0195, B:118:0x019d, B:120:0x01a9, B:122:0x01b8, B:124:0x01c2, B:127:0x01cc, B:129:0x01d7, B:131:0x01db, B:134:0x01e2, B:136:0x01e6, B:137:0x01ec, B:139:0x01f1, B:141:0x01f8, B:144:0x0202, B:146:0x020d, B:148:0x0211, B:151:0x0218, B:154:0x021f, B:156:0x0224, B:159:0x022c, B:161:0x0234, B:163:0x023f, B:165:0x0243, B:168:0x024a, B:170:0x024e, B:171:0x0253, B:173:0x0258, B:175:0x025f, B:176:0x0264, B:178:0x026c, B:180:0x0277, B:182:0x027b, B:185:0x0282, B:187:0x0286, B:188:0x028b, B:190:0x0290, B:192:0x0297, B:194:0x029e, B:196:0x02a2, B:198:0x02ac, B:202:0x02b7, B:204:0x02bb, B:206:0x02c4, B:208:0x02cf, B:210:0x02d5, B:212:0x02d9, B:215:0x02e4, B:217:0x02e8, B:219:0x02ec, B:222:0x02f7, B:224:0x02fb, B:226:0x02ff, B:229:0x030a, B:231:0x030e, B:233:0x0312, B:236:0x0320, B:238:0x0324, B:240:0x0328, B:243:0x0335, B:245:0x0339, B:247:0x033d, B:250:0x034b, B:252:0x034f, B:254:0x0353, B:258:0x035f, B:260:0x0363, B:262:0x0367, B:265:0x0375, B:267:0x0380, B:271:0x0389, B:273:0x038f, B:330:0x045c, B:332:0x0460, B:334:0x0464, B:337:0x046e, B:339:0x0476, B:340:0x047e, B:342:0x0484, B:278:0x039d, B:279:0x03a0, B:281:0x03a6, B:283:0x03b2, B:290:0x03c8, B:295:0x03d2, B:299:0x03e7, B:302:0x03f1, B:305:0x03fb, B:307:0x0403, B:308:0x0410, B:310:0x0419, B:312:0x0420, B:313:0x0424, B:315:0x042b, B:316:0x042f, B:317:0x0433, B:319:0x0438, B:320:0x043c, B:321:0x0440, B:323:0x0444, B:325:0x0448, B:328:0x0455, B:329:0x0459, B:296:0x03dd), top: B:427:0x0195 }] */
    /* JADX WARN: Removed duplicated region for block: B:270:0x0387  */
    /* JADX WARN: Removed duplicated region for block: B:275:0x0396  */
    /* JADX WARN: Removed duplicated region for block: B:297:0x03e3  */
    /* JADX WARN: Removed duplicated region for block: B:332:0x0460 A[Catch: Exception -> 0x0496, all -> 0x04f4, TryCatch #1 {Exception -> 0x0496, blocks: (B:115:0x0195, B:118:0x019d, B:120:0x01a9, B:122:0x01b8, B:124:0x01c2, B:127:0x01cc, B:129:0x01d7, B:131:0x01db, B:134:0x01e2, B:136:0x01e6, B:137:0x01ec, B:139:0x01f1, B:141:0x01f8, B:144:0x0202, B:146:0x020d, B:148:0x0211, B:151:0x0218, B:154:0x021f, B:156:0x0224, B:159:0x022c, B:161:0x0234, B:163:0x023f, B:165:0x0243, B:168:0x024a, B:170:0x024e, B:171:0x0253, B:173:0x0258, B:175:0x025f, B:176:0x0264, B:178:0x026c, B:180:0x0277, B:182:0x027b, B:185:0x0282, B:187:0x0286, B:188:0x028b, B:190:0x0290, B:192:0x0297, B:194:0x029e, B:196:0x02a2, B:198:0x02ac, B:202:0x02b7, B:204:0x02bb, B:206:0x02c4, B:208:0x02cf, B:210:0x02d5, B:212:0x02d9, B:215:0x02e4, B:217:0x02e8, B:219:0x02ec, B:222:0x02f7, B:224:0x02fb, B:226:0x02ff, B:229:0x030a, B:231:0x030e, B:233:0x0312, B:236:0x0320, B:238:0x0324, B:240:0x0328, B:243:0x0335, B:245:0x0339, B:247:0x033d, B:250:0x034b, B:252:0x034f, B:254:0x0353, B:258:0x035f, B:260:0x0363, B:262:0x0367, B:265:0x0375, B:267:0x0380, B:271:0x0389, B:273:0x038f, B:330:0x045c, B:332:0x0460, B:334:0x0464, B:337:0x046e, B:339:0x0476, B:340:0x047e, B:342:0x0484, B:278:0x039d, B:279:0x03a0, B:281:0x03a6, B:283:0x03b2, B:290:0x03c8, B:295:0x03d2, B:299:0x03e7, B:302:0x03f1, B:305:0x03fb, B:307:0x0403, B:308:0x0410, B:310:0x0419, B:312:0x0420, B:313:0x0424, B:315:0x042b, B:316:0x042f, B:317:0x0433, B:319:0x0438, B:320:0x043c, B:321:0x0440, B:323:0x0444, B:325:0x0448, B:328:0x0455, B:329:0x0459, B:296:0x03dd), top: B:427:0x0195 }] */
    /* JADX WARN: Removed duplicated region for block: B:348:0x0490  */
    /* JADX WARN: Removed duplicated region for block: B:350:0x0493  */
    /* JADX WARN: Removed duplicated region for block: B:402:0x0553 A[Catch: all -> 0x05e0, TRY_ENTER, TryCatch #0 {all -> 0x05e0, blocks: (B:399:0x052e, B:402:0x0553, B:410:0x05ac, B:412:0x05b2, B:413:0x05cd, B:415:0x05d1, B:419:0x05da, B:420:0x05df, B:404:0x056b, B:406:0x056f, B:408:0x0575, B:409:0x0593), top: B:425:0x052e }] */
    /* JADX WARN: Removed duplicated region for block: B:403:0x0569  */
    /* JADX WARN: Removed duplicated region for block: B:412:0x05b2 A[Catch: all -> 0x05e0, TryCatch #0 {all -> 0x05e0, blocks: (B:399:0x052e, B:402:0x0553, B:410:0x05ac, B:412:0x05b2, B:413:0x05cd, B:415:0x05d1, B:419:0x05da, B:420:0x05df, B:404:0x056b, B:406:0x056f, B:408:0x0575, B:409:0x0593), top: B:425:0x052e }] */
    /* JADX WARN: Removed duplicated region for block: B:415:0x05d1 A[Catch: all -> 0x05e0, TryCatch #0 {all -> 0x05e0, blocks: (B:399:0x052e, B:402:0x0553, B:410:0x05ac, B:412:0x05b2, B:413:0x05cd, B:415:0x05d1, B:419:0x05da, B:420:0x05df, B:404:0x056b, B:406:0x056f, B:408:0x0575, B:409:0x0593), top: B:425:0x052e }] */
    /* JADX WARN: Removed duplicated region for block: B:417:0x05d7  */
    /* JADX WARN: Removed duplicated region for block: B:418:0x05d8  */
    /* JADX WARN: Removed duplicated region for block: B:425:0x052e A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:456:0x04ad A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:52:0x00ab  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x010a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    protected void write(JSONSerializer jSONSerializer, Object obj, Object obj2, Type type, int i, boolean z) throws Throwable {
        FieldSerializer[] fieldSerializerArr;
        SerialContext serialContext;
        Object obj3;
        Exception exc;
        boolean z2;
        FieldSerializer fieldSerializer;
        Exception exc2;
        FieldSerializer fieldSerializer2;
        SerialContext serialContext2;
        Exception exc3;
        FieldSerializer fieldSerializer3;
        Field field;
        FieldInfo fieldInfo;
        String str;
        FieldSerializer[] fieldSerializerArr2;
        Class<?> cls;
        char c;
        boolean z3;
        Exception exc4;
        Object propertyValueDirect;
        Throwable th;
        char c2;
        char c3;
        char c4;
        char c5;
        Class<?> cls2;
        Object obj4 = obj;
        Type type2 = type;
        SerializeWriter serializeWriter = jSONSerializer.out;
        if (obj4 == null) {
            serializeWriter.writeNull();
            return;
        }
        if (writeReference(jSONSerializer, obj4, i)) {
            return;
        }
        if (serializeWriter.sortField) {
            fieldSerializerArr = this.sortedGetters;
        } else {
            fieldSerializerArr = this.getters;
        }
        FieldSerializer[] fieldSerializerArr3 = fieldSerializerArr;
        SerialContext serialContext3 = jSONSerializer.context;
        if (!this.beanInfo.beanType.isEnum()) {
            jSONSerializer.setContext(serialContext3, obj, obj2, this.beanInfo.features, i);
        }
        boolean zIsWriteAsArray = isWriteAsArray(jSONSerializer, i);
        char c6 = zIsWriteAsArray ? '[' : '{';
        char c7 = zIsWriteAsArray ? ']' : '}';
        if (!z) {
            try {
                try {
                    serializeWriter.append(c6);
                } catch (Throwable th2) {
                    th = th2;
                    serialContext = serialContext3;
                }
            } catch (Exception e) {
                exc = e;
                serialContext = serialContext3;
                obj3 = obj4;
                fieldSerializer2 = null;
                exc4 = exc;
                String str2 = "write javaBean error, fastjson version 1.2.83";
                if (obj3 != null) {
                }
                if (obj2 != null) {
                }
                if (exc4.getMessage() != null) {
                }
                if (exc4 instanceof InvocationTargetException) {
                }
                throw new JSONException(str2, cause == null ? exc4 : cause);
            }
        }
        try {
            try {
                if (fieldSerializerArr3.length > 0 && serializeWriter.isEnabled(SerializerFeature.PrettyFormat)) {
                    jSONSerializer.incrementIndent();
                    jSONSerializer.println();
                }
                if ((this.beanInfo.features & SerializerFeature.WriteClassName.mask) != 0 || (SerializerFeature.WriteClassName.mask & i) != 0 || jSONSerializer.isWriteClassName(type2, obj4)) {
                    Class<?> cls3 = obj.getClass();
                    if (cls3 != ((cls3 == type2 || !(type2 instanceof WildcardType)) ? type2 : TypeUtils.getClass(type))) {
                        writeClassName(jSONSerializer, this.beanInfo.typeKey, obj4);
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    char c8 = z2 ? ',' : (char) 0;
                    boolean zIsEnabled = serializeWriter.isEnabled(SerializerFeature.WriteClassName);
                    char c9 = writeBefore(jSONSerializer, obj4, c8) == ',' ? (char) 1 : (char) 0;
                    boolean zIsEnabled2 = serializeWriter.isEnabled(SerializerFeature.SkipTransientField);
                    boolean zIsEnabled3 = serializeWriter.isEnabled(SerializerFeature.IgnoreNonFieldGetter);
                    char c10 = c9;
                    FieldSerializer fieldSerializer4 = null;
                    int i2 = 0;
                    while (i2 < fieldSerializerArr3.length) {
                        try {
                            try {
                                fieldSerializer3 = fieldSerializerArr3[i2];
                                field = fieldSerializer3.fieldInfo.field;
                                fieldInfo = fieldSerializer3.fieldInfo;
                                str = fieldInfo.name;
                                fieldSerializerArr2 = fieldSerializerArr3;
                                cls = fieldInfo.fieldClass;
                                fieldSerializer = fieldSerializer4;
                            } catch (Exception e2) {
                                e = e2;
                                fieldSerializer = fieldSerializer4;
                            }
                        } catch (Exception e3) {
                            e = e3;
                            fieldSerializer = fieldSerializer4;
                            serialContext = serialContext3;
                            obj3 = obj4;
                        }
                        try {
                            int i3 = i2;
                            boolean zIsEnabled4 = SerializerFeature.isEnabled(serializeWriter.features, fieldInfo.serialzeFeatures, SerializerFeature.UseSingleQuotes);
                            boolean z4 = serializeWriter.quoteFieldNames && !zIsEnabled4;
                            if (zIsEnabled2) {
                                try {
                                    if (fieldInfo.fieldTransient) {
                                        c = c7;
                                        serialContext2 = serialContext3;
                                    } else if (!zIsEnabled3 || field != null) {
                                        if (!applyName(jSONSerializer, obj4, str) || !applyLabel(jSONSerializer, fieldInfo.label)) {
                                            z3 = zIsWriteAsArray;
                                            c = c7;
                                            serialContext2 = serialContext3;
                                        }
                                        if (!str.equals(this.beanInfo.typeKey) || !jSONSerializer.isWriteClassName(type2, obj4)) {
                                            if (!z3) {
                                                try {
                                                    propertyValueDirect = fieldSerializer3.getPropertyValueDirect(obj4);
                                                } catch (InvocationTargetException e4) {
                                                    try {
                                                        if (!serializeWriter.isEnabled(SerializerFeature.IgnoreErrorGetter)) {
                                                            fieldSerializer2 = fieldSerializer3;
                                                            serialContext2 = serialContext3;
                                                            try {
                                                                throw e4;
                                                            } catch (Exception e5) {
                                                                obj3 = obj;
                                                                exc3 = e5;
                                                                serialContext = serialContext2;
                                                                exc4 = exc3;
                                                                String str22 = "write javaBean error, fastjson version 1.2.83";
                                                                if (obj3 != null) {
                                                                }
                                                                if (obj2 != null) {
                                                                }
                                                                if (exc4.getMessage() != null) {
                                                                }
                                                                if (exc4 instanceof InvocationTargetException) {
                                                                }
                                                                throw new JSONException(str22, cause == null ? exc4 : cause);
                                                            }
                                                        }
                                                        fieldSerializer = fieldSerializer3;
                                                    } catch (Exception e6) {
                                                        fieldSerializer2 = fieldSerializer3;
                                                        obj3 = obj;
                                                        exc4 = e6;
                                                        serialContext = serialContext3;
                                                        String str222 = "write javaBean error, fastjson version 1.2.83";
                                                        if (obj3 != null) {
                                                        }
                                                        if (obj2 != null) {
                                                        }
                                                        if (exc4.getMessage() != null) {
                                                        }
                                                        if (exc4 instanceof InvocationTargetException) {
                                                        }
                                                        throw new JSONException(str222, cause == null ? exc4 : cause);
                                                    }
                                                }
                                                if (!apply(jSONSerializer, obj4, str, propertyValueDirect)) {
                                                }
                                            } else {
                                                propertyValueDirect = null;
                                                if (!apply(jSONSerializer, obj4, str, propertyValueDirect)) {
                                                    if (cls == String.class && "trim".equals(fieldInfo.format) && propertyValueDirect != null) {
                                                        propertyValueDirect = ((String) propertyValueDirect).trim();
                                                    }
                                                    Object obj5 = propertyValueDirect;
                                                    String strProcessKey = processKey(jSONSerializer, obj4, str, obj5);
                                                    c = c7;
                                                    serialContext2 = serialContext3;
                                                    try {
                                                        try {
                                                            Object objProcessValue = processValue(jSONSerializer, fieldSerializer3.fieldContext, obj, str, obj5, i);
                                                            if (objProcessValue == null) {
                                                                int iOf = fieldInfo.serialzeFeatures;
                                                                JSONField annotation = fieldInfo.getAnnotation();
                                                                if (this.beanInfo.jsonType != null) {
                                                                    iOf |= SerializerFeature.of(this.beanInfo.jsonType.serialzeFeatures());
                                                                }
                                                                if (annotation != null && !"".equals(annotation.defaultValue())) {
                                                                    objProcessValue = annotation.defaultValue();
                                                                } else if (cls == Boolean.class) {
                                                                    int i4 = SerializerFeature.WriteNullBooleanAsFalse.mask;
                                                                    int i5 = SerializerFeature.WriteMapNullValue.mask | i4;
                                                                    if (zIsWriteAsArray || (iOf & i5) != 0 || (i5 & serializeWriter.features) != 0) {
                                                                        if ((iOf & i4) != 0) {
                                                                            objProcessValue = false;
                                                                        } else if ((i4 & serializeWriter.features) != 0 && (iOf & SerializerFeature.WriteMapNullValue.mask) == 0) {
                                                                            objProcessValue = false;
                                                                        }
                                                                    }
                                                                } else if (cls == String.class) {
                                                                    int i6 = SerializerFeature.WriteNullStringAsEmpty.mask;
                                                                    int i7 = SerializerFeature.WriteMapNullValue.mask | i6;
                                                                    if (zIsWriteAsArray || (iOf & i7) != 0 || (i7 & serializeWriter.features) != 0) {
                                                                        if ((iOf & i6) != 0 || ((i6 & serializeWriter.features) != 0 && (iOf & SerializerFeature.WriteMapNullValue.mask) == 0)) {
                                                                            objProcessValue = "";
                                                                        }
                                                                    }
                                                                } else if (Number.class.isAssignableFrom(cls)) {
                                                                    int i8 = SerializerFeature.WriteNullNumberAsZero.mask;
                                                                    int i9 = SerializerFeature.WriteMapNullValue.mask | i8;
                                                                    if (zIsWriteAsArray || (iOf & i9) != 0 || (i9 & serializeWriter.features) != 0) {
                                                                        if ((iOf & i8) != 0) {
                                                                            objProcessValue = 0;
                                                                        } else if ((i8 & serializeWriter.features) != 0 && (iOf & SerializerFeature.WriteMapNullValue.mask) == 0) {
                                                                            objProcessValue = 0;
                                                                        }
                                                                    }
                                                                } else if (Collection.class.isAssignableFrom(cls)) {
                                                                    int i10 = SerializerFeature.WriteNullListAsEmpty.mask;
                                                                    int i11 = SerializerFeature.WriteMapNullValue.mask | i10;
                                                                    if (zIsWriteAsArray || (iOf & i11) != 0 || (i11 & serializeWriter.features) != 0) {
                                                                        if ((iOf & i10) != 0) {
                                                                            objProcessValue = Collections.emptyList();
                                                                        } else if ((i10 & serializeWriter.features) != 0 && (iOf & SerializerFeature.WriteMapNullValue.mask) == 0) {
                                                                            objProcessValue = Collections.emptyList();
                                                                        }
                                                                    }
                                                                } else if (zIsWriteAsArray || fieldSerializer3.writeNull || serializeWriter.isEnabled(SerializerFeature.WriteMapNullValue.mask) || (iOf & SerializerFeature.WriteMapNullValue.mask) != 0) {
                                                                }
                                                                if (objProcessValue != null || ((!serializeWriter.notWriteDefaultValue && (fieldInfo.serialzeFeatures & SerializerFeature.NotWriteDefaultValue.mask) == 0 && (this.beanInfo.features & SerializerFeature.NotWriteDefaultValue.mask) == 0) || (((cls2 = fieldInfo.fieldClass) != Byte.TYPE || !(objProcessValue instanceof Byte) || ((Byte) objProcessValue).byteValue() != 0) && ((cls2 != Short.TYPE || !(objProcessValue instanceof Short) || ((Short) objProcessValue).shortValue() != 0) && ((cls2 != Integer.TYPE || !(objProcessValue instanceof Integer) || ((Integer) objProcessValue).intValue() != 0) && ((cls2 != Long.TYPE || !(objProcessValue instanceof Long) || ((Long) objProcessValue).longValue() != 0) && ((cls2 != Float.TYPE || !(objProcessValue instanceof Float) || ((Float) objProcessValue).floatValue() != 0.0f) && ((cls2 != Double.TYPE || !(objProcessValue instanceof Double) || ((Double) objProcessValue).doubleValue() != 0.0d) && (cls2 != Boolean.TYPE || !(objProcessValue instanceof Boolean) || ((Boolean) objProcessValue).booleanValue()))))))))) {
                                                                    if (c10 != 0) {
                                                                        if (!fieldInfo.unwrapped || !(objProcessValue instanceof Map) || ((Map) objProcessValue).size() != 0) {
                                                                            serializeWriter.write(44);
                                                                            if (serializeWriter.isEnabled(SerializerFeature.PrettyFormat)) {
                                                                                jSONSerializer.println();
                                                                            }
                                                                        }
                                                                    }
                                                                    if (strProcessKey == str) {
                                                                        if (zIsWriteAsArray) {
                                                                            c2 = 1;
                                                                        } else {
                                                                            c2 = 1;
                                                                            serializeWriter.writeFieldName(strProcessKey, true);
                                                                        }
                                                                        jSONSerializer.write(objProcessValue);
                                                                    } else {
                                                                        c2 = 1;
                                                                        if (obj5 != objProcessValue) {
                                                                            if (!zIsWriteAsArray) {
                                                                                fieldSerializer3.writePrefix(jSONSerializer);
                                                                            }
                                                                            jSONSerializer.write(objProcessValue);
                                                                        } else if (!zIsWriteAsArray) {
                                                                            boolean zIsAssignableFrom = Map.class.isAssignableFrom(cls);
                                                                            boolean z5 = !(cls.isPrimitive() || cls.getName().startsWith("java.")) || cls == Object.class;
                                                                            if (!zIsEnabled && fieldInfo.unwrapped && (zIsAssignableFrom || z5)) {
                                                                                c3 = 0;
                                                                            } else if (z4) {
                                                                                c3 = 0;
                                                                                serializeWriter.write(fieldInfo.name_chars, 0, fieldInfo.name_chars.length);
                                                                            } else {
                                                                                c3 = 0;
                                                                                fieldSerializer3.writePrefix(jSONSerializer);
                                                                            }
                                                                            if (!zIsWriteAsArray) {
                                                                                JSONField annotation2 = fieldInfo.getAnnotation();
                                                                                if (cls == String.class && (annotation2 == null || annotation2.serializeUsing() == Void.class)) {
                                                                                    if (objProcessValue == null) {
                                                                                        int iOf2 = fieldSerializer3.features;
                                                                                        if (this.beanInfo.jsonType != null) {
                                                                                            iOf2 |= SerializerFeature.of(this.beanInfo.jsonType.serialzeFeatures());
                                                                                        }
                                                                                        if (((serializeWriter.features & SerializerFeature.WriteNullStringAsEmpty.mask) != 0 && (SerializerFeature.WriteMapNullValue.mask & iOf2) == 0) || (iOf2 & SerializerFeature.WriteNullStringAsEmpty.mask) != 0) {
                                                                                            serializeWriter.writeString("");
                                                                                        } else {
                                                                                            serializeWriter.writeNull();
                                                                                        }
                                                                                    } else {
                                                                                        String str3 = (String) objProcessValue;
                                                                                        if (zIsEnabled4) {
                                                                                            serializeWriter.writeStringWithSingleQuote(str3);
                                                                                        } else {
                                                                                            serializeWriter.writeStringWithDoubleQuote(str3, c3);
                                                                                        }
                                                                                    }
                                                                                } else if (fieldInfo.unwrapped && (objProcessValue instanceof Map) && ((Map) objProcessValue).size() == 0) {
                                                                                    c10 = c3;
                                                                                } else {
                                                                                    fieldSerializer3.writeValue(jSONSerializer, objProcessValue);
                                                                                }
                                                                            } else {
                                                                                fieldSerializer3.writeValue(jSONSerializer, objProcessValue);
                                                                            }
                                                                            if (fieldInfo.unwrapped && (objProcessValue instanceof Map)) {
                                                                                Map map = (Map) objProcessValue;
                                                                                if (map.size() != 0) {
                                                                                    if (!jSONSerializer.isEnabled(SerializerFeature.WriteMapNullValue)) {
                                                                                        Iterator it = map.values().iterator();
                                                                                        while (true) {
                                                                                            if (!it.hasNext()) {
                                                                                                c5 = c3;
                                                                                                break;
                                                                                            } else if (it.next() != null) {
                                                                                                c5 = c2;
                                                                                                break;
                                                                                            }
                                                                                        }
                                                                                        if (c5 == 0) {
                                                                                        }
                                                                                        if (c4 == 0) {
                                                                                        }
                                                                                    }
                                                                                    c4 = c3;
                                                                                    if (c4 == 0) {
                                                                                    }
                                                                                }
                                                                                c4 = c2;
                                                                                if (c4 == 0) {
                                                                                }
                                                                            } else {
                                                                                c4 = c3;
                                                                                if (c4 == 0) {
                                                                                    c10 = c2;
                                                                                }
                                                                            }
                                                                        }
                                                                    }
                                                                    c3 = 0;
                                                                    if (fieldInfo.unwrapped) {
                                                                        c4 = c3;
                                                                        if (c4 == 0) {
                                                                        }
                                                                    }
                                                                }
                                                            } else if (objProcessValue != null) {
                                                                if (c10 != 0) {
                                                                }
                                                                if (strProcessKey == str) {
                                                                }
                                                                c3 = 0;
                                                                if (fieldInfo.unwrapped) {
                                                                }
                                                            }
                                                        } catch (Exception e7) {
                                                            e = e7;
                                                            obj3 = obj;
                                                            exc3 = e;
                                                            fieldSerializer2 = fieldSerializer;
                                                            serialContext = serialContext2;
                                                            exc4 = exc3;
                                                            String str2222 = "write javaBean error, fastjson version 1.2.83";
                                                            if (obj3 != null) {
                                                                try {
                                                                    str2222 = "write javaBean error, fastjson version 1.2.83, class " + obj.getClass().getName();
                                                                } catch (Throwable th3) {
                                                                    th = th3;
                                                                    th = th;
                                                                    jSONSerializer.context = serialContext;
                                                                    throw th;
                                                                }
                                                            }
                                                            if (obj2 != null) {
                                                                str2222 = str2222 + ", fieldName : " + obj2;
                                                            } else if (fieldSerializer2 != null && fieldSerializer2.fieldInfo != null) {
                                                                FieldInfo fieldInfo2 = fieldSerializer2.fieldInfo;
                                                                if (fieldInfo2.method != null) {
                                                                    str2222 = str2222 + ", method : " + fieldInfo2.method.getName();
                                                                } else {
                                                                    str2222 = str2222 + ", fieldName : " + fieldSerializer2.fieldInfo.name;
                                                                }
                                                            }
                                                            if (exc4.getMessage() != null) {
                                                                str2222 = str2222 + ", " + exc4.getMessage();
                                                            }
                                                            Throwable cause = exc4 instanceof InvocationTargetException ? exc4.getCause() : null;
                                                            throw new JSONException(str2222, cause == null ? exc4 : cause);
                                                        }
                                                    } catch (Throwable th4) {
                                                        th = th4;
                                                        serialContext = serialContext2;
                                                    }
                                                }
                                            }
                                        }
                                    }
                                    fieldSerializer4 = fieldSerializer;
                                    i2 = i3 + 1;
                                    obj4 = obj;
                                    type2 = type;
                                    fieldSerializerArr3 = fieldSerializerArr2;
                                    c7 = c;
                                    serialContext3 = serialContext2;
                                } catch (Exception e8) {
                                    exc2 = e8;
                                    serialContext = serialContext3;
                                    obj3 = obj4;
                                    fieldSerializer2 = fieldSerializer;
                                    exc4 = exc2;
                                    String str22222 = "write javaBean error, fastjson version 1.2.83";
                                    if (obj3 != null) {
                                    }
                                    if (obj2 != null) {
                                    }
                                    if (exc4.getMessage() != null) {
                                    }
                                    if (exc4 instanceof InvocationTargetException) {
                                    }
                                    throw new JSONException(str22222, cause == null ? exc4 : cause);
                                }
                            }
                        } catch (Exception e9) {
                            e = e9;
                            obj3 = obj;
                            exc2 = e;
                            serialContext = serialContext3;
                            fieldSerializer2 = fieldSerializer;
                            exc4 = exc2;
                            String str222222 = "write javaBean error, fastjson version 1.2.83";
                            if (obj3 != null) {
                            }
                            if (obj2 != null) {
                            }
                            if (exc4.getMessage() != null) {
                            }
                            if (exc4 instanceof InvocationTargetException) {
                            }
                            throw new JSONException(str222222, cause == null ? exc4 : cause);
                        }
                    }
                    fieldSerializer = fieldSerializer4;
                    char c11 = c7;
                    serialContext2 = serialContext3;
                    FieldSerializer[] fieldSerializerArr4 = fieldSerializerArr3;
                    obj3 = obj;
                    try {
                        writeAfter(jSONSerializer, obj3, c10 != 0 ? ',' : (char) 0);
                        if (fieldSerializerArr4.length > 0) {
                            try {
                                if (serializeWriter.isEnabled(SerializerFeature.PrettyFormat)) {
                                    jSONSerializer.decrementIdent();
                                    jSONSerializer.println();
                                }
                            } catch (Exception e10) {
                                e = e10;
                                exc3 = e;
                                fieldSerializer2 = fieldSerializer;
                                serialContext = serialContext2;
                                exc4 = exc3;
                                String str2222222 = "write javaBean error, fastjson version 1.2.83";
                                if (obj3 != null) {
                                }
                                if (obj2 != null) {
                                }
                                if (exc4.getMessage() != null) {
                                }
                                if (exc4 instanceof InvocationTargetException) {
                                }
                                throw new JSONException(str2222222, cause == null ? exc4 : cause);
                            }
                        }
                        if (!z) {
                            serializeWriter.append(c11);
                        }
                        jSONSerializer.context = serialContext2;
                        return;
                    } catch (Exception e11) {
                        e = e11;
                        serialContext = serialContext2;
                        exc2 = e;
                        fieldSerializer2 = fieldSerializer;
                        exc4 = exc2;
                        String str22222222 = "write javaBean error, fastjson version 1.2.83";
                        if (obj3 != null) {
                        }
                        if (obj2 != null) {
                        }
                        if (exc4.getMessage() != null) {
                        }
                        if (exc4 instanceof InvocationTargetException) {
                        }
                        throw new JSONException(str22222222, cause == null ? exc4 : cause);
                    } catch (Throwable th5) {
                        th = th5;
                        serialContext = serialContext2;
                        th = th;
                        jSONSerializer.context = serialContext;
                        throw th;
                    }
                }
            } catch (Exception e12) {
                serialContext = serialContext3;
                obj3 = obj4;
                exc = e12;
                fieldSerializer2 = null;
                exc4 = exc;
                String str222222222 = "write javaBean error, fastjson version 1.2.83";
                if (obj3 != null) {
                }
                if (obj2 != null) {
                }
                if (exc4.getMessage() != null) {
                }
                if (exc4 instanceof InvocationTargetException) {
                }
                throw new JSONException(str222222222, cause == null ? exc4 : cause);
            }
        } catch (Throwable th6) {
            th = th6;
            serialContext = serialContext3;
        }
        jSONSerializer.context = serialContext;
        throw th;
    }

    protected void writeClassName(JSONSerializer jSONSerializer, String str, Object obj) {
        if (str == null) {
            str = jSONSerializer.config.typeKey;
        }
        jSONSerializer.out.writeFieldName(str, false);
        String name = this.beanInfo.typeName;
        if (name == null) {
            Class<?> superclass = obj.getClass();
            if (TypeUtils.isProxy(superclass)) {
                superclass = superclass.getSuperclass();
            }
            name = superclass.getName();
        }
        jSONSerializer.write(name);
    }

    public boolean writeReference(JSONSerializer jSONSerializer, Object obj, int i) {
        SerialContext serialContext = jSONSerializer.context;
        int i2 = SerializerFeature.DisableCircularReferenceDetect.mask;
        if (serialContext == null || (serialContext.features & i2) != 0 || (i & i2) != 0 || jSONSerializer.references == null || !jSONSerializer.references.containsKey(obj)) {
            return false;
        }
        jSONSerializer.writeReference(obj);
        return true;
    }

    protected boolean isWriteAsArray(JSONSerializer jSONSerializer) {
        return isWriteAsArray(jSONSerializer, 0);
    }

    protected boolean isWriteAsArray(JSONSerializer jSONSerializer, int i) {
        int i2 = SerializerFeature.BeanToArray.mask;
        return ((this.beanInfo.features & i2) == 0 && !jSONSerializer.out.beanToArray && (i & i2) == 0) ? false : true;
    }

    public Object getFieldValue(Object obj, String str) {
        FieldSerializer fieldSerializer = getFieldSerializer(str);
        if (fieldSerializer == null) {
            throw new JSONException("field not found. " + str);
        }
        try {
            return fieldSerializer.getPropertyValue(obj);
        } catch (IllegalAccessException e) {
            throw new JSONException("getFieldValue error." + str, e);
        } catch (InvocationTargetException e2) {
            throw new JSONException("getFieldValue error." + str, e2);
        }
    }

    public Object getFieldValue(Object obj, String str, long j, boolean z) {
        FieldSerializer fieldSerializer = getFieldSerializer(j);
        if (fieldSerializer == null) {
            if (z) {
                throw new JSONException("field not found. " + str);
            }
            return null;
        }
        try {
            return fieldSerializer.getPropertyValue(obj);
        } catch (IllegalAccessException e) {
            throw new JSONException("getFieldValue error." + str, e);
        } catch (InvocationTargetException e2) {
            throw new JSONException("getFieldValue error." + str, e2);
        }
    }

    public FieldSerializer getFieldSerializer(String str) {
        if (str == null) {
            return null;
        }
        int length = this.sortedGetters.length - 1;
        int i = 0;
        while (i <= length) {
            int i2 = (i + length) >>> 1;
            int iCompareTo = this.sortedGetters[i2].fieldInfo.name.compareTo(str);
            if (iCompareTo < 0) {
                i = i2 + 1;
            } else {
                if (iCompareTo <= 0) {
                    return this.sortedGetters[i2];
                }
                length = i2 - 1;
            }
        }
        return null;
    }

    public FieldSerializer getFieldSerializer(long j) {
        PropertyNamingStrategy[] propertyNamingStrategyArrValues;
        int iBinarySearch;
        if (this.hashArray == null) {
            propertyNamingStrategyArrValues = PropertyNamingStrategy.values();
            long[] jArr = new long[this.sortedGetters.length * propertyNamingStrategyArrValues.length];
            int i = 0;
            int i2 = 0;
            while (true) {
                FieldSerializer[] fieldSerializerArr = this.sortedGetters;
                if (i >= fieldSerializerArr.length) {
                    break;
                }
                String str = fieldSerializerArr[i].fieldInfo.name;
                jArr[i2] = TypeUtils.fnv1a_64(str);
                i2++;
                for (PropertyNamingStrategy propertyNamingStrategy : propertyNamingStrategyArrValues) {
                    String strTranslate = propertyNamingStrategy.translate(str);
                    if (!str.equals(strTranslate)) {
                        jArr[i2] = TypeUtils.fnv1a_64(strTranslate);
                        i2++;
                    }
                }
                i++;
            }
            Arrays.sort(jArr, 0, i2);
            this.hashArray = new long[i2];
            System.arraycopy(jArr, 0, this.hashArray, 0, i2);
        } else {
            propertyNamingStrategyArrValues = null;
        }
        int iBinarySearch2 = Arrays.binarySearch(this.hashArray, j);
        if (iBinarySearch2 < 0) {
            return null;
        }
        if (this.hashArrayMapping == null) {
            if (propertyNamingStrategyArrValues == null) {
                propertyNamingStrategyArrValues = PropertyNamingStrategy.values();
            }
            short[] sArr = new short[this.hashArray.length];
            Arrays.fill(sArr, (short) -1);
            int i3 = 0;
            while (true) {
                FieldSerializer[] fieldSerializerArr2 = this.sortedGetters;
                if (i3 >= fieldSerializerArr2.length) {
                    break;
                }
                String str2 = fieldSerializerArr2[i3].fieldInfo.name;
                int iBinarySearch3 = Arrays.binarySearch(this.hashArray, TypeUtils.fnv1a_64(str2));
                if (iBinarySearch3 >= 0) {
                    sArr[iBinarySearch3] = (short) i3;
                }
                for (PropertyNamingStrategy propertyNamingStrategy2 : propertyNamingStrategyArrValues) {
                    String strTranslate2 = propertyNamingStrategy2.translate(str2);
                    if (!str2.equals(strTranslate2) && (iBinarySearch = Arrays.binarySearch(this.hashArray, TypeUtils.fnv1a_64(strTranslate2))) >= 0) {
                        sArr[iBinarySearch] = (short) i3;
                    }
                }
                i3++;
            }
            this.hashArrayMapping = sArr;
        }
        short s = this.hashArrayMapping[iBinarySearch2];
        if (s != -1) {
            return this.sortedGetters[s];
        }
        return null;
    }

    public List<Object> getFieldValues(Object obj) throws Exception {
        ArrayList arrayList = new ArrayList(this.sortedGetters.length);
        for (FieldSerializer fieldSerializer : this.sortedGetters) {
            arrayList.add(fieldSerializer.getPropertyValue(obj));
        }
        return arrayList;
    }

    public List<Object> getObjectFieldValues(Object obj) throws Exception {
        ArrayList arrayList = new ArrayList(this.sortedGetters.length);
        for (FieldSerializer fieldSerializer : this.sortedGetters) {
            Class<?> cls = fieldSerializer.fieldInfo.fieldClass;
            if (!cls.isPrimitive() && !cls.getName().startsWith("java.lang.")) {
                arrayList.add(fieldSerializer.getPropertyValue(obj));
            }
        }
        return arrayList;
    }

    public int getSize(Object obj) throws Exception {
        int i = 0;
        for (FieldSerializer fieldSerializer : this.sortedGetters) {
            if (fieldSerializer.getPropertyValueDirect(obj) != null) {
                i++;
            }
        }
        return i;
    }

    public Set<String> getFieldNames(Object obj) throws Exception {
        HashSet hashSet = new HashSet();
        for (FieldSerializer fieldSerializer : this.sortedGetters) {
            if (fieldSerializer.getPropertyValueDirect(obj) != null) {
                hashSet.add(fieldSerializer.fieldInfo.name);
            }
        }
        return hashSet;
    }

    public Map<String, Object> getFieldValuesMap(Object obj) throws Exception {
        LinkedHashMap linkedHashMap = new LinkedHashMap(this.sortedGetters.length);
        for (FieldSerializer fieldSerializer : this.sortedGetters) {
            boolean zIsEnabled = SerializerFeature.isEnabled(fieldSerializer.features, SerializerFeature.SkipTransientField);
            FieldInfo fieldInfo = fieldSerializer.fieldInfo;
            if (!zIsEnabled || fieldInfo == null || !fieldInfo.fieldTransient) {
                if (fieldSerializer.fieldInfo.unwrapped) {
                    Object json = JSON.toJSON(fieldSerializer.getPropertyValue(obj));
                    if (json instanceof Map) {
                        linkedHashMap.putAll((Map) json);
                    } else {
                        linkedHashMap.put(fieldSerializer.fieldInfo.name, fieldSerializer.getPropertyValue(obj));
                    }
                } else {
                    linkedHashMap.put(fieldSerializer.fieldInfo.name, fieldSerializer.getPropertyValue(obj));
                }
            }
        }
        return linkedHashMap;
    }

    protected BeanContext getBeanContext(int i) {
        return this.sortedGetters[i].fieldContext;
    }

    protected Type getFieldType(int i) {
        return this.sortedGetters[i].fieldInfo.fieldType;
    }

    protected char writeBefore(JSONSerializer jSONSerializer, Object obj, char c) {
        if (jSONSerializer.beforeFilters != null) {
            Iterator<BeforeFilter> it = jSONSerializer.beforeFilters.iterator();
            while (it.hasNext()) {
                c = it.next().writeBefore(jSONSerializer, obj, c);
            }
        }
        if (this.beforeFilters != null) {
            Iterator<BeforeFilter> it2 = this.beforeFilters.iterator();
            while (it2.hasNext()) {
                c = it2.next().writeBefore(jSONSerializer, obj, c);
            }
        }
        return c;
    }

    protected char writeAfter(JSONSerializer jSONSerializer, Object obj, char c) {
        if (jSONSerializer.afterFilters != null) {
            Iterator<AfterFilter> it = jSONSerializer.afterFilters.iterator();
            while (it.hasNext()) {
                c = it.next().writeAfter(jSONSerializer, obj, c);
            }
        }
        if (this.afterFilters != null) {
            Iterator<AfterFilter> it2 = this.afterFilters.iterator();
            while (it2.hasNext()) {
                c = it2.next().writeAfter(jSONSerializer, obj, c);
            }
        }
        return c;
    }

    protected boolean applyLabel(JSONSerializer jSONSerializer, String str) {
        if (jSONSerializer.labelFilters != null) {
            Iterator<LabelFilter> it = jSONSerializer.labelFilters.iterator();
            while (it.hasNext()) {
                if (!it.next().apply(str)) {
                    return false;
                }
            }
        }
        if (this.labelFilters == null) {
            return true;
        }
        Iterator<LabelFilter> it2 = this.labelFilters.iterator();
        while (it2.hasNext()) {
            if (!it2.next().apply(str)) {
                return false;
            }
        }
        return true;
    }
}
