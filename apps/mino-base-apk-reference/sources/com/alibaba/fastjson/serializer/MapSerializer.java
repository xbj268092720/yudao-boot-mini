package com.alibaba.fastjson.serializer;

import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONObject;
import java.io.IOException;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.util.Collection;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.SortedMap;
import java.util.TreeMap;

/* loaded from: classes.dex */
public class MapSerializer extends SerializeFilterable implements ObjectSerializer {
    public static MapSerializer instance = new MapSerializer();
    private static final int NON_STRINGKEY_AS_STRING = SerializerFeature.of(new SerializerFeature[]{SerializerFeature.BrowserCompatible, SerializerFeature.WriteNonStringKeyAsString, SerializerFeature.BrowserSecure});

    @Override // com.alibaba.fastjson.serializer.ObjectSerializer
    public void write(JSONSerializer jSONSerializer, Object obj, Object obj2, Type type, int i) throws IOException {
        write(jSONSerializer, obj, obj2, type, i, false);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:101:0x0155 A[Catch: all -> 0x0313, TryCatch #0 {all -> 0x0313, blocks: (B:28:0x0052, B:29:0x0055, B:31:0x0061, B:42:0x0080, B:44:0x0091, B:45:0x00a1, B:47:0x00a7, B:49:0x00b9, B:52:0x00c1, B:55:0x00c6, B:57:0x00d0, B:59:0x00d4, B:62:0x00df, B:65:0x00ed, B:67:0x00f1, B:70:0x00f9, B:73:0x00fe, B:75:0x0108, B:77:0x010c, B:80:0x0117, B:83:0x0121, B:85:0x0125, B:88:0x012d, B:91:0x0132, B:93:0x013c, B:95:0x0140, B:98:0x014b, B:101:0x0155, B:103:0x0159, B:106:0x0161, B:109:0x0166, B:111:0x0170, B:113:0x0174, B:116:0x0180, B:119:0x018b, B:121:0x018f, B:124:0x0197, B:127:0x019c, B:129:0x01a6, B:131:0x01aa, B:132:0x01b3, B:133:0x01b9, B:135:0x01bd, B:138:0x01c5, B:141:0x01ca, B:143:0x01d4, B:145:0x01d8, B:146:0x01e1, B:149:0x01ea, B:152:0x01ef, B:154:0x01f3, B:160:0x01fd, B:165:0x023d, B:169:0x024f, B:171:0x0255, B:173:0x025a, B:174:0x025d, B:176:0x0265, B:177:0x0268, B:190:0x0297, B:191:0x02a1, B:193:0x02a9, B:195:0x02b0, B:197:0x02ba, B:199:0x02be, B:201:0x02c2, B:203:0x02cd, B:205:0x02d3, B:206:0x02e1, B:179:0x026e, B:180:0x0271, B:182:0x0279, B:187:0x028d, B:188:0x0290, B:184:0x0281, B:186:0x0285, B:162:0x0222, B:37:0x0075), top: B:220:0x0052 }] */
    /* JADX WARN: Removed duplicated region for block: B:11:0x0022 A[PHI: r1
  0x0022: PHI (r1v66 java.util.Map<java.lang.String, java.lang.Object>) = 
  (r1v2 java.util.Map<java.lang.String, java.lang.Object>)
  (r1v2 java.util.Map<java.lang.String, java.lang.Object>)
  (r1v2 java.util.Map<java.lang.String, java.lang.Object>)
  (r1v1 java.util.Map<java.lang.String, java.lang.Object>)
 binds: [B:16:0x0030, B:18:0x0034, B:219:0x0022, B:9:0x001f] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:171:0x0255 A[Catch: all -> 0x0313, TryCatch #0 {all -> 0x0313, blocks: (B:28:0x0052, B:29:0x0055, B:31:0x0061, B:42:0x0080, B:44:0x0091, B:45:0x00a1, B:47:0x00a7, B:49:0x00b9, B:52:0x00c1, B:55:0x00c6, B:57:0x00d0, B:59:0x00d4, B:62:0x00df, B:65:0x00ed, B:67:0x00f1, B:70:0x00f9, B:73:0x00fe, B:75:0x0108, B:77:0x010c, B:80:0x0117, B:83:0x0121, B:85:0x0125, B:88:0x012d, B:91:0x0132, B:93:0x013c, B:95:0x0140, B:98:0x014b, B:101:0x0155, B:103:0x0159, B:106:0x0161, B:109:0x0166, B:111:0x0170, B:113:0x0174, B:116:0x0180, B:119:0x018b, B:121:0x018f, B:124:0x0197, B:127:0x019c, B:129:0x01a6, B:131:0x01aa, B:132:0x01b3, B:133:0x01b9, B:135:0x01bd, B:138:0x01c5, B:141:0x01ca, B:143:0x01d4, B:145:0x01d8, B:146:0x01e1, B:149:0x01ea, B:152:0x01ef, B:154:0x01f3, B:160:0x01fd, B:165:0x023d, B:169:0x024f, B:171:0x0255, B:173:0x025a, B:174:0x025d, B:176:0x0265, B:177:0x0268, B:190:0x0297, B:191:0x02a1, B:193:0x02a9, B:195:0x02b0, B:197:0x02ba, B:199:0x02be, B:201:0x02c2, B:203:0x02cd, B:205:0x02d3, B:206:0x02e1, B:179:0x026e, B:180:0x0271, B:182:0x0279, B:187:0x028d, B:188:0x0290, B:184:0x0281, B:186:0x0285, B:162:0x0222, B:37:0x0075), top: B:220:0x0052 }] */
    /* JADX WARN: Removed duplicated region for block: B:178:0x026c  */
    /* JADX WARN: Removed duplicated region for block: B:190:0x0297 A[Catch: all -> 0x0313, TryCatch #0 {all -> 0x0313, blocks: (B:28:0x0052, B:29:0x0055, B:31:0x0061, B:42:0x0080, B:44:0x0091, B:45:0x00a1, B:47:0x00a7, B:49:0x00b9, B:52:0x00c1, B:55:0x00c6, B:57:0x00d0, B:59:0x00d4, B:62:0x00df, B:65:0x00ed, B:67:0x00f1, B:70:0x00f9, B:73:0x00fe, B:75:0x0108, B:77:0x010c, B:80:0x0117, B:83:0x0121, B:85:0x0125, B:88:0x012d, B:91:0x0132, B:93:0x013c, B:95:0x0140, B:98:0x014b, B:101:0x0155, B:103:0x0159, B:106:0x0161, B:109:0x0166, B:111:0x0170, B:113:0x0174, B:116:0x0180, B:119:0x018b, B:121:0x018f, B:124:0x0197, B:127:0x019c, B:129:0x01a6, B:131:0x01aa, B:132:0x01b3, B:133:0x01b9, B:135:0x01bd, B:138:0x01c5, B:141:0x01ca, B:143:0x01d4, B:145:0x01d8, B:146:0x01e1, B:149:0x01ea, B:152:0x01ef, B:154:0x01f3, B:160:0x01fd, B:165:0x023d, B:169:0x024f, B:171:0x0255, B:173:0x025a, B:174:0x025d, B:176:0x0265, B:177:0x0268, B:190:0x0297, B:191:0x02a1, B:193:0x02a9, B:195:0x02b0, B:197:0x02ba, B:199:0x02be, B:201:0x02c2, B:203:0x02cd, B:205:0x02d3, B:206:0x02e1, B:179:0x026e, B:180:0x0271, B:182:0x0279, B:187:0x028d, B:188:0x0290, B:184:0x0281, B:186:0x0285, B:162:0x0222, B:37:0x0075), top: B:220:0x0052 }] */
    /* JADX WARN: Removed duplicated region for block: B:191:0x02a1 A[Catch: all -> 0x0313, TryCatch #0 {all -> 0x0313, blocks: (B:28:0x0052, B:29:0x0055, B:31:0x0061, B:42:0x0080, B:44:0x0091, B:45:0x00a1, B:47:0x00a7, B:49:0x00b9, B:52:0x00c1, B:55:0x00c6, B:57:0x00d0, B:59:0x00d4, B:62:0x00df, B:65:0x00ed, B:67:0x00f1, B:70:0x00f9, B:73:0x00fe, B:75:0x0108, B:77:0x010c, B:80:0x0117, B:83:0x0121, B:85:0x0125, B:88:0x012d, B:91:0x0132, B:93:0x013c, B:95:0x0140, B:98:0x014b, B:101:0x0155, B:103:0x0159, B:106:0x0161, B:109:0x0166, B:111:0x0170, B:113:0x0174, B:116:0x0180, B:119:0x018b, B:121:0x018f, B:124:0x0197, B:127:0x019c, B:129:0x01a6, B:131:0x01aa, B:132:0x01b3, B:133:0x01b9, B:135:0x01bd, B:138:0x01c5, B:141:0x01ca, B:143:0x01d4, B:145:0x01d8, B:146:0x01e1, B:149:0x01ea, B:152:0x01ef, B:154:0x01f3, B:160:0x01fd, B:165:0x023d, B:169:0x024f, B:171:0x0255, B:173:0x025a, B:174:0x025d, B:176:0x0265, B:177:0x0268, B:190:0x0297, B:191:0x02a1, B:193:0x02a9, B:195:0x02b0, B:197:0x02ba, B:199:0x02be, B:201:0x02c2, B:203:0x02cd, B:205:0x02d3, B:206:0x02e1, B:179:0x026e, B:180:0x0271, B:182:0x0279, B:187:0x028d, B:188:0x0290, B:184:0x0281, B:186:0x0285, B:162:0x0222, B:37:0x0075), top: B:220:0x0052 }] */
    /* JADX WARN: Removed duplicated region for block: B:204:0x02d1  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x0090  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x00ed A[Catch: all -> 0x0313, TryCatch #0 {all -> 0x0313, blocks: (B:28:0x0052, B:29:0x0055, B:31:0x0061, B:42:0x0080, B:44:0x0091, B:45:0x00a1, B:47:0x00a7, B:49:0x00b9, B:52:0x00c1, B:55:0x00c6, B:57:0x00d0, B:59:0x00d4, B:62:0x00df, B:65:0x00ed, B:67:0x00f1, B:70:0x00f9, B:73:0x00fe, B:75:0x0108, B:77:0x010c, B:80:0x0117, B:83:0x0121, B:85:0x0125, B:88:0x012d, B:91:0x0132, B:93:0x013c, B:95:0x0140, B:98:0x014b, B:101:0x0155, B:103:0x0159, B:106:0x0161, B:109:0x0166, B:111:0x0170, B:113:0x0174, B:116:0x0180, B:119:0x018b, B:121:0x018f, B:124:0x0197, B:127:0x019c, B:129:0x01a6, B:131:0x01aa, B:132:0x01b3, B:133:0x01b9, B:135:0x01bd, B:138:0x01c5, B:141:0x01ca, B:143:0x01d4, B:145:0x01d8, B:146:0x01e1, B:149:0x01ea, B:152:0x01ef, B:154:0x01f3, B:160:0x01fd, B:165:0x023d, B:169:0x024f, B:171:0x0255, B:173:0x025a, B:174:0x025d, B:176:0x0265, B:177:0x0268, B:190:0x0297, B:191:0x02a1, B:193:0x02a9, B:195:0x02b0, B:197:0x02ba, B:199:0x02be, B:201:0x02c2, B:203:0x02cd, B:205:0x02d3, B:206:0x02e1, B:179:0x026e, B:180:0x0271, B:182:0x0279, B:187:0x028d, B:188:0x0290, B:184:0x0281, B:186:0x0285, B:162:0x0222, B:37:0x0075), top: B:220:0x0052 }] */
    /* JADX WARN: Removed duplicated region for block: B:83:0x0121 A[Catch: all -> 0x0313, TryCatch #0 {all -> 0x0313, blocks: (B:28:0x0052, B:29:0x0055, B:31:0x0061, B:42:0x0080, B:44:0x0091, B:45:0x00a1, B:47:0x00a7, B:49:0x00b9, B:52:0x00c1, B:55:0x00c6, B:57:0x00d0, B:59:0x00d4, B:62:0x00df, B:65:0x00ed, B:67:0x00f1, B:70:0x00f9, B:73:0x00fe, B:75:0x0108, B:77:0x010c, B:80:0x0117, B:83:0x0121, B:85:0x0125, B:88:0x012d, B:91:0x0132, B:93:0x013c, B:95:0x0140, B:98:0x014b, B:101:0x0155, B:103:0x0159, B:106:0x0161, B:109:0x0166, B:111:0x0170, B:113:0x0174, B:116:0x0180, B:119:0x018b, B:121:0x018f, B:124:0x0197, B:127:0x019c, B:129:0x01a6, B:131:0x01aa, B:132:0x01b3, B:133:0x01b9, B:135:0x01bd, B:138:0x01c5, B:141:0x01ca, B:143:0x01d4, B:145:0x01d8, B:146:0x01e1, B:149:0x01ea, B:152:0x01ef, B:154:0x01f3, B:160:0x01fd, B:165:0x023d, B:169:0x024f, B:171:0x0255, B:173:0x025a, B:174:0x025d, B:176:0x0265, B:177:0x0268, B:190:0x0297, B:191:0x02a1, B:193:0x02a9, B:195:0x02b0, B:197:0x02ba, B:199:0x02be, B:201:0x02c2, B:203:0x02cd, B:205:0x02d3, B:206:0x02e1, B:179:0x026e, B:180:0x0271, B:182:0x0279, B:187:0x028d, B:188:0x0290, B:184:0x0281, B:186:0x0285, B:162:0x0222, B:37:0x0075), top: B:220:0x0052 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void write(JSONSerializer jSONSerializer, Object obj, Object obj2, Type type, int i, boolean z) throws IOException {
        Map<String, Object> treeMap;
        boolean z2;
        String str;
        Class<?> cls;
        boolean z3;
        Object objProcessValue;
        Object obj3;
        Class<?> cls2;
        Type type2;
        Object obj4 = obj;
        SerializeWriter serializeWriter = jSONSerializer.out;
        if (obj4 == null) {
            serializeWriter.writeNull();
            return;
        }
        Map<String, Object> innerMap = (Map) obj4;
        int i2 = SerializerFeature.MapSortField.mask;
        if ((serializeWriter.features & i2) != 0 || (i2 & i) != 0) {
            if (innerMap instanceof JSONObject) {
                innerMap = ((JSONObject) innerMap).getInnerMap();
            }
            if ((innerMap instanceof SortedMap) || (innerMap instanceof LinkedHashMap)) {
                treeMap = innerMap;
            } else {
                try {
                    treeMap = new TreeMap(innerMap);
                } catch (Exception unused) {
                }
            }
        }
        if (jSONSerializer.containsReference(obj)) {
            jSONSerializer.writeReference(obj);
            return;
        }
        SerialContext serialContext = jSONSerializer.context;
        boolean z4 = false;
        jSONSerializer.setContext(serialContext, obj4, obj2, 0);
        if (!z) {
            try {
                serializeWriter.write(123);
            } catch (Throwable th) {
                jSONSerializer.context = serialContext;
                throw th;
            }
        }
        jSONSerializer.incrementIndent();
        boolean z5 = true;
        if (serializeWriter.isEnabled(SerializerFeature.WriteClassName)) {
            String str2 = jSONSerializer.config.typeKey;
            Class<?> cls3 = treeMap.getClass();
            if (((cls3 == JSONObject.class || cls3 == HashMap.class || cls3 == LinkedHashMap.class) && treeMap.containsKey(str2)) == true) {
                z2 = true;
            } else {
                serializeWriter.writeFieldName(str2);
                serializeWriter.writeString(obj.getClass().getName());
                z2 = false;
            }
        }
        boolean z6 = z2;
        Class<?> cls4 = null;
        ObjectSerializer objectWriter = null;
        for (Map.Entry<String, Object> entry : treeMap.entrySet()) {
            Object value = entry.getValue();
            String key = entry.getKey();
            List<PropertyPreFilter> list = jSONSerializer.propertyPreFilters;
            if (list != null && list.size() > 0) {
                if (key == null || (key instanceof String)) {
                    if (!applyName(jSONSerializer, obj4, key)) {
                        cls = cls4;
                        z3 = z5;
                        z5 = z3;
                        cls4 = cls;
                        z4 = false;
                    }
                } else {
                    if ((key.getClass().isPrimitive() || (key instanceof Number)) && !applyName(jSONSerializer, obj4, JSON.toJSONString(key))) {
                    }
                    cls = cls4;
                    z3 = z5;
                    z5 = z3;
                    cls4 = cls;
                    z4 = false;
                }
            } else {
                List<PropertyPreFilter> list2 = this.propertyPreFilters;
                if (list2 != null && list2.size() > 0) {
                    if (key == null || (key instanceof String)) {
                        if (!applyName(jSONSerializer, obj4, key)) {
                        }
                        cls = cls4;
                        z3 = z5;
                        z5 = z3;
                        cls4 = cls;
                        z4 = false;
                    } else {
                        if ((key.getClass().isPrimitive() || (key instanceof Number)) && !applyName(jSONSerializer, obj4, JSON.toJSONString(key))) {
                        }
                        cls = cls4;
                        z3 = z5;
                        z5 = z3;
                        cls4 = cls;
                        z4 = false;
                    }
                } else {
                    List<PropertyFilter> list3 = jSONSerializer.propertyFilters;
                    if (list3 != null && list3.size() > 0) {
                        if (key == null || (key instanceof String)) {
                            if (!apply(jSONSerializer, obj4, key, value)) {
                            }
                            cls = cls4;
                            z3 = z5;
                            z5 = z3;
                            cls4 = cls;
                            z4 = false;
                        } else {
                            if ((key.getClass().isPrimitive() || (key instanceof Number)) && !apply(jSONSerializer, obj4, JSON.toJSONString(key), value)) {
                            }
                            cls = cls4;
                            z3 = z5;
                            z5 = z3;
                            cls4 = cls;
                            z4 = false;
                        }
                    } else {
                        List<PropertyFilter> list4 = this.propertyFilters;
                        if (list4 != null && list4.size() > 0) {
                            if (key == null || (key instanceof String)) {
                                if (!apply(jSONSerializer, obj4, key, value)) {
                                    cls = cls4;
                                    z3 = z5;
                                    z5 = z3;
                                    cls4 = cls;
                                    z4 = false;
                                }
                            } else if ((key.getClass().isPrimitive() || (key instanceof Number)) && !apply(jSONSerializer, obj4, JSON.toJSONString(key), value)) {
                                cls = cls4;
                                z3 = z5;
                                z5 = z3;
                                cls4 = cls;
                                z4 = false;
                            }
                        }
                        List<NameFilter> list5 = jSONSerializer.nameFilters;
                        if (list5 != null && list5.size() > 0) {
                            if (key == null || (key instanceof String)) {
                                key = processKey(jSONSerializer, obj4, key, value);
                            } else if (key.getClass().isPrimitive() || (key instanceof Number)) {
                                key = processKey(jSONSerializer, obj4, JSON.toJSONString(key), value);
                            }
                        }
                        List<NameFilter> list6 = this.nameFilters;
                        if (list6 != null && list6.size() > 0) {
                            if (key == null || (key instanceof String)) {
                                key = processKey(jSONSerializer, obj4, key, value);
                            } else if (key.getClass().isPrimitive() || (key instanceof Number)) {
                                key = processKey(jSONSerializer, obj4, JSON.toJSONString(key), value);
                            }
                        }
                        String str3 = key;
                        if (str3 == null || (str3 instanceof String)) {
                            str = str3;
                            cls = cls4;
                            z3 = z5;
                            objProcessValue = processValue(jSONSerializer, null, obj, str, value, i);
                        } else if (!(((str3 instanceof Map) || (str3 instanceof Collection)) ? z5 : z4)) {
                            str = str3;
                            cls = cls4;
                            z3 = z5;
                            objProcessValue = processValue(jSONSerializer, null, obj, JSON.toJSONString(str3), value, i);
                        } else {
                            str = str3;
                            cls = cls4;
                            z3 = z5;
                            obj3 = value;
                            if (obj3 == null || SerializerFeature.isEnabled(serializeWriter.features, i, SerializerFeature.WriteMapNullValue)) {
                                if (!(str instanceof String)) {
                                    String str4 = str;
                                    if (!z6) {
                                        serializeWriter.write(44);
                                    }
                                    if (serializeWriter.isEnabled(SerializerFeature.PrettyFormat)) {
                                        jSONSerializer.println();
                                    }
                                    serializeWriter.writeFieldName(str4, z3);
                                } else {
                                    if (!z6) {
                                        serializeWriter.write(44);
                                    }
                                    if ((serializeWriter.isEnabled(NON_STRINGKEY_AS_STRING) || SerializerFeature.isEnabled(i, SerializerFeature.WriteNonStringKeyAsString)) && !(str instanceof Enum)) {
                                        jSONSerializer.write(JSON.toJSONString(str));
                                    } else {
                                        jSONSerializer.write((Object) str);
                                    }
                                    serializeWriter.write(58);
                                }
                                if (obj3 != null) {
                                    serializeWriter.writeNull();
                                    z5 = z3 ? 1 : 0;
                                    cls4 = cls;
                                    z4 = false;
                                    z6 = false;
                                } else {
                                    Class<?> cls5 = obj3.getClass();
                                    Class<?> cls6 = cls;
                                    if (cls5 != cls6) {
                                        objectWriter = jSONSerializer.getObjectWriter(cls5);
                                        cls2 = cls5;
                                    } else {
                                        cls2 = cls6;
                                    }
                                    ObjectSerializer objectSerializer = objectWriter;
                                    if (SerializerFeature.isEnabled(i, SerializerFeature.WriteClassName) && (objectSerializer instanceof JavaBeanSerializer)) {
                                        if (type instanceof ParameterizedType) {
                                            Type[] actualTypeArguments = ((ParameterizedType) type).getActualTypeArguments();
                                            if (actualTypeArguments.length == 2) {
                                                type2 = actualTypeArguments[z3 ? 1 : 0];
                                            } else {
                                                type2 = null;
                                            }
                                            objectWriter = objectSerializer;
                                            ((JavaBeanSerializer) objectSerializer).writeNoneASM(jSONSerializer, obj3, str, type2, i);
                                        }
                                    } else {
                                        objectWriter = objectSerializer;
                                        objectWriter.write(jSONSerializer, obj3, str, null, i);
                                    }
                                    cls4 = cls2;
                                    z4 = false;
                                    z6 = false;
                                    z5 = z3 ? 1 : 0;
                                }
                            } else {
                                z5 = z3;
                                cls4 = cls;
                                z4 = false;
                            }
                        }
                        obj3 = objProcessValue;
                        if (obj3 == null) {
                        }
                        if (!(str instanceof String)) {
                        }
                        if (obj3 != null) {
                        }
                    }
                }
            }
            obj4 = obj;
        }
        jSONSerializer.context = serialContext;
        jSONSerializer.decrementIdent();
        if (serializeWriter.isEnabled(SerializerFeature.PrettyFormat) && treeMap.size() > 0) {
            jSONSerializer.println();
        }
        if (z) {
            return;
        }
        serializeWriter.write(125);
    }
}
