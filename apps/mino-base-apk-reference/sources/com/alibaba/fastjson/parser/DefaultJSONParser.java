package com.alibaba.fastjson.parser;

import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONArray;
import com.alibaba.fastjson.JSONException;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.fastjson.JSONPath;
import com.alibaba.fastjson.JSONPathException;
import com.alibaba.fastjson.parser.deserializer.ExtraProcessable;
import com.alibaba.fastjson.parser.deserializer.ExtraProcessor;
import com.alibaba.fastjson.parser.deserializer.ExtraTypeProvider;
import com.alibaba.fastjson.parser.deserializer.FieldDeserializer;
import com.alibaba.fastjson.parser.deserializer.FieldTypeResolver;
import com.alibaba.fastjson.parser.deserializer.JavaBeanDeserializer;
import com.alibaba.fastjson.parser.deserializer.MapDeserializer;
import com.alibaba.fastjson.parser.deserializer.ObjectDeserializer;
import com.alibaba.fastjson.parser.deserializer.PropertyProcessable;
import com.alibaba.fastjson.parser.deserializer.ResolveFieldDeserializer;
import com.alibaba.fastjson.serializer.BeanContext;
import com.alibaba.fastjson.serializer.IntegerCodec;
import com.alibaba.fastjson.serializer.LongCodec;
import com.alibaba.fastjson.serializer.SerializeConfig;
import com.alibaba.fastjson.serializer.StringCodec;
import com.alibaba.fastjson.util.TypeUtils;
import java.io.Closeable;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.lang.reflect.TypeVariable;
import java.lang.reflect.WildcardType;
import java.math.BigDecimal;
import java.math.BigInteger;
import java.text.DateFormat;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Date;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.TreeSet;

/* loaded from: classes.dex */
public class DefaultJSONParser implements Closeable {
    public static final int NONE = 0;
    public static final int NeedToResolve = 1;
    public static final int TypeNameRedirect = 2;
    private static final Set<Class<?>> primitiveClasses;
    private String[] autoTypeAccept;
    private boolean autoTypeEnable;
    protected ParserConfig config;
    protected ParseContext context;
    private ParseContext[] contextArray;
    private int contextArrayIndex;
    private DateFormat dateFormat;
    private String dateFormatPattern;
    private List<ExtraProcessor> extraProcessors;
    private List<ExtraTypeProvider> extraTypeProviders;
    protected FieldTypeResolver fieldTypeResolver;
    public final Object input;
    protected transient BeanContext lastBeanContext;
    public final JSONLexer lexer;
    private int objectKeyLevel;
    public int resolveStatus;
    private List<ResolveTask> resolveTaskList;
    public final SymbolTable symbolTable;

    static {
        HashSet hashSet = new HashSet();
        primitiveClasses = hashSet;
        hashSet.addAll(Arrays.asList(Boolean.TYPE, Byte.TYPE, Short.TYPE, Integer.TYPE, Long.TYPE, Float.TYPE, Double.TYPE, Boolean.class, Byte.class, Short.class, Integer.class, Long.class, Float.class, Double.class, BigInteger.class, BigDecimal.class, String.class));
    }

    public String getDateFomartPattern() {
        return this.dateFormatPattern;
    }

    public DateFormat getDateFormat() {
        if (this.dateFormat == null) {
            SimpleDateFormat simpleDateFormat = new SimpleDateFormat(this.dateFormatPattern, this.lexer.getLocale());
            this.dateFormat = simpleDateFormat;
            simpleDateFormat.setTimeZone(this.lexer.getTimeZone());
        }
        return this.dateFormat;
    }

    public void setDateFormat(String str) {
        this.dateFormatPattern = str;
        this.dateFormat = null;
    }

    public void setDateFomrat(DateFormat dateFormat) {
        setDateFormat(dateFormat);
    }

    public void setDateFormat(DateFormat dateFormat) {
        this.dateFormat = dateFormat;
    }

    public DefaultJSONParser(String str) {
        this(str, ParserConfig.getGlobalInstance(), JSON.DEFAULT_PARSER_FEATURE);
    }

    public DefaultJSONParser(String str, ParserConfig parserConfig) {
        this(str, new JSONScanner(str, JSON.DEFAULT_PARSER_FEATURE), parserConfig);
    }

    public DefaultJSONParser(String str, ParserConfig parserConfig, int i) {
        this(str, new JSONScanner(str, i), parserConfig);
    }

    public DefaultJSONParser(char[] cArr, int i, ParserConfig parserConfig, int i2) {
        this(cArr, new JSONScanner(cArr, i, i2), parserConfig);
    }

    public DefaultJSONParser(JSONLexer jSONLexer) {
        this(jSONLexer, ParserConfig.getGlobalInstance());
    }

    public DefaultJSONParser(JSONLexer jSONLexer, ParserConfig parserConfig) {
        this((Object) null, jSONLexer, parserConfig);
    }

    public DefaultJSONParser(Object obj, JSONLexer jSONLexer, ParserConfig parserConfig) {
        this.dateFormatPattern = JSON.DEFFAULT_DATE_FORMAT;
        this.contextArrayIndex = 0;
        this.resolveStatus = 0;
        this.extraTypeProviders = null;
        this.extraProcessors = null;
        this.fieldTypeResolver = null;
        this.objectKeyLevel = 0;
        this.autoTypeAccept = null;
        this.lexer = jSONLexer;
        this.input = obj;
        this.config = parserConfig;
        this.symbolTable = parserConfig.symbolTable;
        char current = jSONLexer.getCurrent();
        if (current == '{') {
            jSONLexer.next();
            ((JSONLexerBase) jSONLexer).token = 12;
        } else if (current == '[') {
            jSONLexer.next();
            ((JSONLexerBase) jSONLexer).token = 14;
        } else {
            jSONLexer.nextToken();
        }
    }

    public SymbolTable getSymbolTable() {
        return this.symbolTable;
    }

    public String getInput() {
        Object obj = this.input;
        if (obj instanceof char[]) {
            return new String((char[]) this.input);
        }
        return obj.toString();
    }

    /* JADX WARN: Code restructure failed: missing block: B:149:0x02ad, code lost:
    
        r4.nextToken(16);
     */
    /* JADX WARN: Code restructure failed: missing block: B:150:0x02b8, code lost:
    
        if (r4.token() != 13) goto L172;
     */
    /* JADX WARN: Code restructure failed: missing block: B:151:0x02ba, code lost:
    
        r4.nextToken(16);
     */
    /* JADX WARN: Code restructure failed: missing block: B:153:0x02c5, code lost:
    
        if ((r17.config.getDeserializer(r7) instanceof com.alibaba.fastjson.parser.deserializer.JavaBeanDeserializer) == false) goto L155;
     */
    /* JADX WARN: Code restructure failed: missing block: B:154:0x02c7, code lost:
    
        r0 = com.alibaba.fastjson.util.TypeUtils.cast((java.lang.Object) r18, (java.lang.Class<java.lang.Object>) r7, r17.config);
     */
    /* JADX WARN: Code restructure failed: missing block: B:155:0x02ce, code lost:
    
        r0 = r12;
     */
    /* JADX WARN: Code restructure failed: missing block: B:156:0x02cf, code lost:
    
        if (r0 != null) goto L167;
     */
    /* JADX WARN: Code restructure failed: missing block: B:158:0x02d3, code lost:
    
        if (r7 != java.lang.Cloneable.class) goto L160;
     */
    /* JADX WARN: Code restructure failed: missing block: B:159:0x02d5, code lost:
    
        r0 = new java.util.HashMap();
     */
    /* JADX WARN: Code restructure failed: missing block: B:161:0x02e1, code lost:
    
        if ("java.util.Collections$EmptyMap".equals(r6) == false) goto L163;
     */
    /* JADX WARN: Code restructure failed: missing block: B:162:0x02e3, code lost:
    
        r0 = java.util.Collections.emptyMap();
     */
    /* JADX WARN: Code restructure failed: missing block: B:164:0x02ee, code lost:
    
        if ("java.util.Collections$UnmodifiableMap".equals(r6) == false) goto L166;
     */
    /* JADX WARN: Code restructure failed: missing block: B:165:0x02f0, code lost:
    
        r0 = java.util.Collections.unmodifiableMap(new java.util.HashMap());
     */
    /* JADX WARN: Code restructure failed: missing block: B:166:0x02fa, code lost:
    
        r0 = r7.newInstance();
     */
    /* JADX WARN: Code restructure failed: missing block: B:168:0x0301, code lost:
    
        return r0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:169:0x0302, code lost:
    
        r0 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:171:0x030a, code lost:
    
        throw new com.alibaba.fastjson.JSONException("create instance error", r0);
     */
    /* JADX WARN: Code restructure failed: missing block: B:172:0x030b, code lost:
    
        setResolveStatus(2);
        r3 = r17.context;
     */
    /* JADX WARN: Code restructure failed: missing block: B:173:0x0311, code lost:
    
        if (r3 == null) goto L180;
     */
    /* JADX WARN: Code restructure failed: missing block: B:174:0x0313, code lost:
    
        if (r19 == null) goto L180;
     */
    /* JADX WARN: Code restructure failed: missing block: B:176:0x0317, code lost:
    
        if ((r19 instanceof java.lang.Integer) != false) goto L180;
     */
    /* JADX WARN: Code restructure failed: missing block: B:178:0x031d, code lost:
    
        if ((r3.fieldName instanceof java.lang.Integer) != false) goto L180;
     */
    /* JADX WARN: Code restructure failed: missing block: B:179:0x031f, code lost:
    
        popContext();
     */
    /* JADX WARN: Code restructure failed: missing block: B:181:0x0326, code lost:
    
        if (r18.size() <= 0) goto L185;
     */
    /* JADX WARN: Code restructure failed: missing block: B:182:0x0328, code lost:
    
        r0 = com.alibaba.fastjson.util.TypeUtils.cast((java.lang.Object) r18, (java.lang.Class<java.lang.Object>) r7, r17.config);
        setResolveStatus(0);
        parseObject(r0);
     */
    /* JADX WARN: Code restructure failed: missing block: B:184:0x0338, code lost:
    
        return r0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:185:0x0339, code lost:
    
        r0 = r17.config.getDeserializer(r7);
        r3 = r0.getClass();
     */
    /* JADX WARN: Code restructure failed: missing block: B:186:0x0349, code lost:
    
        if (com.alibaba.fastjson.parser.deserializer.JavaBeanDeserializer.class.isAssignableFrom(r3) == false) goto L192;
     */
    /* JADX WARN: Code restructure failed: missing block: B:188:0x034d, code lost:
    
        if (r3 == com.alibaba.fastjson.parser.deserializer.JavaBeanDeserializer.class) goto L192;
     */
    /* JADX WARN: Code restructure failed: missing block: B:190:0x0351, code lost:
    
        if (r3 == com.alibaba.fastjson.parser.deserializer.ThrowableDeserializer.class) goto L192;
     */
    /* JADX WARN: Code restructure failed: missing block: B:191:0x0353, code lost:
    
        setResolveStatus(0);
     */
    /* JADX WARN: Code restructure failed: missing block: B:193:0x035a, code lost:
    
        if ((r0 instanceof com.alibaba.fastjson.parser.deserializer.MapDeserializer) == false) goto L195;
     */
    /* JADX WARN: Code restructure failed: missing block: B:194:0x035c, code lost:
    
        setResolveStatus(0);
     */
    /* JADX WARN: Code restructure failed: missing block: B:197:0x0367, code lost:
    
        return r0.deserialze(r17, r7, r19);
     */
    /* JADX WARN: Removed duplicated region for block: B:115:0x0225 A[Catch: all -> 0x06cb, TryCatch #0 {all -> 0x06cb, blocks: (B:24:0x0073, B:26:0x0077, B:29:0x0081, B:32:0x0094, B:36:0x00ad, B:115:0x0225, B:116:0x022b, B:118:0x0236, B:120:0x023e, B:124:0x0253, B:126:0x0261, B:148:0x02a7, B:149:0x02ad, B:151:0x02ba, B:152:0x02bd, B:154:0x02c7, B:159:0x02d5, B:160:0x02db, B:162:0x02e3, B:163:0x02e8, B:165:0x02f0, B:166:0x02fa, B:170:0x0303, B:171:0x030a, B:172:0x030b, B:175:0x0315, B:177:0x0319, B:179:0x031f, B:180:0x0322, B:182:0x0328, B:185:0x0339, B:191:0x0353, B:195:0x0360, B:192:0x0358, B:194:0x035c, B:127:0x0266, B:131:0x0272, B:135:0x027e, B:137:0x0284, B:142:0x0291, B:145:0x0297, B:202:0x0372, B:204:0x0378, B:206:0x0380, B:208:0x038a, B:210:0x039b, B:212:0x03a6, B:214:0x03ae, B:216:0x03b2, B:218:0x03b8, B:221:0x03bd, B:223:0x03c1, B:246:0x0427, B:248:0x042f, B:251:0x0438, B:252:0x0455, B:225:0x03c8, B:227:0x03d0, B:229:0x03d4, B:230:0x03d7, B:231:0x03e3, B:234:0x03ec, B:236:0x03f0, B:237:0x03f3, B:239:0x03f7, B:240:0x03fb, B:241:0x0407, B:243:0x0411, B:245:0x041e, B:253:0x0456, B:254:0x0476, B:257:0x047a, B:259:0x047e, B:261:0x0482, B:263:0x0488, B:264:0x048b, B:268:0x0493, B:274:0x04a3, B:276:0x04b2, B:278:0x04bd, B:279:0x04c5, B:280:0x04c8, B:292:0x04f4, B:294:0x04ff, B:298:0x050c, B:301:0x051c, B:302:0x0541, B:287:0x04d8, B:289:0x04e2, B:291:0x04f1, B:290:0x04e7, B:305:0x0546, B:307:0x0550, B:309:0x0558, B:310:0x055b, B:312:0x0566, B:313:0x056a, B:315:0x0575, B:318:0x057c, B:321:0x0589, B:322:0x058e, B:325:0x0593, B:327:0x0598, B:331:0x05a3, B:333:0x05ab, B:335:0x05c0, B:339:0x05df, B:341:0x05e7, B:344:0x05ed, B:346:0x05f3, B:348:0x05fb, B:351:0x060c, B:354:0x0614, B:356:0x0618, B:357:0x061f, B:359:0x0624, B:360:0x0627, B:362:0x062f, B:365:0x0639, B:368:0x0643, B:369:0x0648, B:370:0x064d, B:371:0x066a, B:336:0x05cb, B:337:0x05d2, B:372:0x066b, B:374:0x067d, B:377:0x0684, B:380:0x0691, B:381:0x06b6, B:39:0x00bf, B:40:0x00e1, B:43:0x00e6, B:45:0x00f1, B:47:0x00f5, B:49:0x00f9, B:51:0x00ff, B:52:0x0102, B:59:0x0111, B:61:0x0119, B:64:0x0129, B:65:0x0143, B:66:0x0144, B:67:0x0149, B:78:0x015e, B:79:0x0164, B:81:0x016b, B:83:0x0174, B:90:0x0186, B:93:0x018e, B:94:0x01a8, B:88:0x0181, B:82:0x0170, B:95:0x01a9, B:96:0x01c3, B:102:0x01cd, B:104:0x01d5, B:107:0x01e6, B:108:0x020a, B:109:0x020b, B:110:0x0210, B:111:0x0211, B:113:0x021b, B:382:0x06b7, B:383:0x06be, B:384:0x06bf, B:385:0x06c4, B:386:0x06c5, B:387:0x06ca), top: B:391:0x0073, inners: #1, #2 }] */
    /* JADX WARN: Removed duplicated region for block: B:148:0x02a7 A[Catch: all -> 0x06cb, TryCatch #0 {all -> 0x06cb, blocks: (B:24:0x0073, B:26:0x0077, B:29:0x0081, B:32:0x0094, B:36:0x00ad, B:115:0x0225, B:116:0x022b, B:118:0x0236, B:120:0x023e, B:124:0x0253, B:126:0x0261, B:148:0x02a7, B:149:0x02ad, B:151:0x02ba, B:152:0x02bd, B:154:0x02c7, B:159:0x02d5, B:160:0x02db, B:162:0x02e3, B:163:0x02e8, B:165:0x02f0, B:166:0x02fa, B:170:0x0303, B:171:0x030a, B:172:0x030b, B:175:0x0315, B:177:0x0319, B:179:0x031f, B:180:0x0322, B:182:0x0328, B:185:0x0339, B:191:0x0353, B:195:0x0360, B:192:0x0358, B:194:0x035c, B:127:0x0266, B:131:0x0272, B:135:0x027e, B:137:0x0284, B:142:0x0291, B:145:0x0297, B:202:0x0372, B:204:0x0378, B:206:0x0380, B:208:0x038a, B:210:0x039b, B:212:0x03a6, B:214:0x03ae, B:216:0x03b2, B:218:0x03b8, B:221:0x03bd, B:223:0x03c1, B:246:0x0427, B:248:0x042f, B:251:0x0438, B:252:0x0455, B:225:0x03c8, B:227:0x03d0, B:229:0x03d4, B:230:0x03d7, B:231:0x03e3, B:234:0x03ec, B:236:0x03f0, B:237:0x03f3, B:239:0x03f7, B:240:0x03fb, B:241:0x0407, B:243:0x0411, B:245:0x041e, B:253:0x0456, B:254:0x0476, B:257:0x047a, B:259:0x047e, B:261:0x0482, B:263:0x0488, B:264:0x048b, B:268:0x0493, B:274:0x04a3, B:276:0x04b2, B:278:0x04bd, B:279:0x04c5, B:280:0x04c8, B:292:0x04f4, B:294:0x04ff, B:298:0x050c, B:301:0x051c, B:302:0x0541, B:287:0x04d8, B:289:0x04e2, B:291:0x04f1, B:290:0x04e7, B:305:0x0546, B:307:0x0550, B:309:0x0558, B:310:0x055b, B:312:0x0566, B:313:0x056a, B:315:0x0575, B:318:0x057c, B:321:0x0589, B:322:0x058e, B:325:0x0593, B:327:0x0598, B:331:0x05a3, B:333:0x05ab, B:335:0x05c0, B:339:0x05df, B:341:0x05e7, B:344:0x05ed, B:346:0x05f3, B:348:0x05fb, B:351:0x060c, B:354:0x0614, B:356:0x0618, B:357:0x061f, B:359:0x0624, B:360:0x0627, B:362:0x062f, B:365:0x0639, B:368:0x0643, B:369:0x0648, B:370:0x064d, B:371:0x066a, B:336:0x05cb, B:337:0x05d2, B:372:0x066b, B:374:0x067d, B:377:0x0684, B:380:0x0691, B:381:0x06b6, B:39:0x00bf, B:40:0x00e1, B:43:0x00e6, B:45:0x00f1, B:47:0x00f5, B:49:0x00f9, B:51:0x00ff, B:52:0x0102, B:59:0x0111, B:61:0x0119, B:64:0x0129, B:65:0x0143, B:66:0x0144, B:67:0x0149, B:78:0x015e, B:79:0x0164, B:81:0x016b, B:83:0x0174, B:90:0x0186, B:93:0x018e, B:94:0x01a8, B:88:0x0181, B:82:0x0170, B:95:0x01a9, B:96:0x01c3, B:102:0x01cd, B:104:0x01d5, B:107:0x01e6, B:108:0x020a, B:109:0x020b, B:110:0x0210, B:111:0x0211, B:113:0x021b, B:382:0x06b7, B:383:0x06be, B:384:0x06bf, B:385:0x06c4, B:386:0x06c5, B:387:0x06ca), top: B:391:0x0073, inners: #1, #2 }] */
    /* JADX WARN: Removed duplicated region for block: B:198:0x0368  */
    /* JADX WARN: Removed duplicated region for block: B:244:0x041c  */
    /* JADX WARN: Removed duplicated region for block: B:257:0x047a A[Catch: all -> 0x06cb, TryCatch #0 {all -> 0x06cb, blocks: (B:24:0x0073, B:26:0x0077, B:29:0x0081, B:32:0x0094, B:36:0x00ad, B:115:0x0225, B:116:0x022b, B:118:0x0236, B:120:0x023e, B:124:0x0253, B:126:0x0261, B:148:0x02a7, B:149:0x02ad, B:151:0x02ba, B:152:0x02bd, B:154:0x02c7, B:159:0x02d5, B:160:0x02db, B:162:0x02e3, B:163:0x02e8, B:165:0x02f0, B:166:0x02fa, B:170:0x0303, B:171:0x030a, B:172:0x030b, B:175:0x0315, B:177:0x0319, B:179:0x031f, B:180:0x0322, B:182:0x0328, B:185:0x0339, B:191:0x0353, B:195:0x0360, B:192:0x0358, B:194:0x035c, B:127:0x0266, B:131:0x0272, B:135:0x027e, B:137:0x0284, B:142:0x0291, B:145:0x0297, B:202:0x0372, B:204:0x0378, B:206:0x0380, B:208:0x038a, B:210:0x039b, B:212:0x03a6, B:214:0x03ae, B:216:0x03b2, B:218:0x03b8, B:221:0x03bd, B:223:0x03c1, B:246:0x0427, B:248:0x042f, B:251:0x0438, B:252:0x0455, B:225:0x03c8, B:227:0x03d0, B:229:0x03d4, B:230:0x03d7, B:231:0x03e3, B:234:0x03ec, B:236:0x03f0, B:237:0x03f3, B:239:0x03f7, B:240:0x03fb, B:241:0x0407, B:243:0x0411, B:245:0x041e, B:253:0x0456, B:254:0x0476, B:257:0x047a, B:259:0x047e, B:261:0x0482, B:263:0x0488, B:264:0x048b, B:268:0x0493, B:274:0x04a3, B:276:0x04b2, B:278:0x04bd, B:279:0x04c5, B:280:0x04c8, B:292:0x04f4, B:294:0x04ff, B:298:0x050c, B:301:0x051c, B:302:0x0541, B:287:0x04d8, B:289:0x04e2, B:291:0x04f1, B:290:0x04e7, B:305:0x0546, B:307:0x0550, B:309:0x0558, B:310:0x055b, B:312:0x0566, B:313:0x056a, B:315:0x0575, B:318:0x057c, B:321:0x0589, B:322:0x058e, B:325:0x0593, B:327:0x0598, B:331:0x05a3, B:333:0x05ab, B:335:0x05c0, B:339:0x05df, B:341:0x05e7, B:344:0x05ed, B:346:0x05f3, B:348:0x05fb, B:351:0x060c, B:354:0x0614, B:356:0x0618, B:357:0x061f, B:359:0x0624, B:360:0x0627, B:362:0x062f, B:365:0x0639, B:368:0x0643, B:369:0x0648, B:370:0x064d, B:371:0x066a, B:336:0x05cb, B:337:0x05d2, B:372:0x066b, B:374:0x067d, B:377:0x0684, B:380:0x0691, B:381:0x06b6, B:39:0x00bf, B:40:0x00e1, B:43:0x00e6, B:45:0x00f1, B:47:0x00f5, B:49:0x00f9, B:51:0x00ff, B:52:0x0102, B:59:0x0111, B:61:0x0119, B:64:0x0129, B:65:0x0143, B:66:0x0144, B:67:0x0149, B:78:0x015e, B:79:0x0164, B:81:0x016b, B:83:0x0174, B:90:0x0186, B:93:0x018e, B:94:0x01a8, B:88:0x0181, B:82:0x0170, B:95:0x01a9, B:96:0x01c3, B:102:0x01cd, B:104:0x01d5, B:107:0x01e6, B:108:0x020a, B:109:0x020b, B:110:0x0210, B:111:0x0211, B:113:0x021b, B:382:0x06b7, B:383:0x06be, B:384:0x06bf, B:385:0x06c4, B:386:0x06c5, B:387:0x06ca), top: B:391:0x0073, inners: #1, #2 }] */
    /* JADX WARN: Removed duplicated region for block: B:274:0x04a3 A[Catch: all -> 0x06cb, TryCatch #0 {all -> 0x06cb, blocks: (B:24:0x0073, B:26:0x0077, B:29:0x0081, B:32:0x0094, B:36:0x00ad, B:115:0x0225, B:116:0x022b, B:118:0x0236, B:120:0x023e, B:124:0x0253, B:126:0x0261, B:148:0x02a7, B:149:0x02ad, B:151:0x02ba, B:152:0x02bd, B:154:0x02c7, B:159:0x02d5, B:160:0x02db, B:162:0x02e3, B:163:0x02e8, B:165:0x02f0, B:166:0x02fa, B:170:0x0303, B:171:0x030a, B:172:0x030b, B:175:0x0315, B:177:0x0319, B:179:0x031f, B:180:0x0322, B:182:0x0328, B:185:0x0339, B:191:0x0353, B:195:0x0360, B:192:0x0358, B:194:0x035c, B:127:0x0266, B:131:0x0272, B:135:0x027e, B:137:0x0284, B:142:0x0291, B:145:0x0297, B:202:0x0372, B:204:0x0378, B:206:0x0380, B:208:0x038a, B:210:0x039b, B:212:0x03a6, B:214:0x03ae, B:216:0x03b2, B:218:0x03b8, B:221:0x03bd, B:223:0x03c1, B:246:0x0427, B:248:0x042f, B:251:0x0438, B:252:0x0455, B:225:0x03c8, B:227:0x03d0, B:229:0x03d4, B:230:0x03d7, B:231:0x03e3, B:234:0x03ec, B:236:0x03f0, B:237:0x03f3, B:239:0x03f7, B:240:0x03fb, B:241:0x0407, B:243:0x0411, B:245:0x041e, B:253:0x0456, B:254:0x0476, B:257:0x047a, B:259:0x047e, B:261:0x0482, B:263:0x0488, B:264:0x048b, B:268:0x0493, B:274:0x04a3, B:276:0x04b2, B:278:0x04bd, B:279:0x04c5, B:280:0x04c8, B:292:0x04f4, B:294:0x04ff, B:298:0x050c, B:301:0x051c, B:302:0x0541, B:287:0x04d8, B:289:0x04e2, B:291:0x04f1, B:290:0x04e7, B:305:0x0546, B:307:0x0550, B:309:0x0558, B:310:0x055b, B:312:0x0566, B:313:0x056a, B:315:0x0575, B:318:0x057c, B:321:0x0589, B:322:0x058e, B:325:0x0593, B:327:0x0598, B:331:0x05a3, B:333:0x05ab, B:335:0x05c0, B:339:0x05df, B:341:0x05e7, B:344:0x05ed, B:346:0x05f3, B:348:0x05fb, B:351:0x060c, B:354:0x0614, B:356:0x0618, B:357:0x061f, B:359:0x0624, B:360:0x0627, B:362:0x062f, B:365:0x0639, B:368:0x0643, B:369:0x0648, B:370:0x064d, B:371:0x066a, B:336:0x05cb, B:337:0x05d2, B:372:0x066b, B:374:0x067d, B:377:0x0684, B:380:0x0691, B:381:0x06b6, B:39:0x00bf, B:40:0x00e1, B:43:0x00e6, B:45:0x00f1, B:47:0x00f5, B:49:0x00f9, B:51:0x00ff, B:52:0x0102, B:59:0x0111, B:61:0x0119, B:64:0x0129, B:65:0x0143, B:66:0x0144, B:67:0x0149, B:78:0x015e, B:79:0x0164, B:81:0x016b, B:83:0x0174, B:90:0x0186, B:93:0x018e, B:94:0x01a8, B:88:0x0181, B:82:0x0170, B:95:0x01a9, B:96:0x01c3, B:102:0x01cd, B:104:0x01d5, B:107:0x01e6, B:108:0x020a, B:109:0x020b, B:110:0x0210, B:111:0x0211, B:113:0x021b, B:382:0x06b7, B:383:0x06be, B:384:0x06bf, B:385:0x06c4, B:386:0x06c5, B:387:0x06ca), top: B:391:0x0073, inners: #1, #2 }] */
    /* JADX WARN: Removed duplicated region for block: B:281:0x04cc  */
    /* JADX WARN: Removed duplicated region for block: B:294:0x04ff A[Catch: all -> 0x06cb, TryCatch #0 {all -> 0x06cb, blocks: (B:24:0x0073, B:26:0x0077, B:29:0x0081, B:32:0x0094, B:36:0x00ad, B:115:0x0225, B:116:0x022b, B:118:0x0236, B:120:0x023e, B:124:0x0253, B:126:0x0261, B:148:0x02a7, B:149:0x02ad, B:151:0x02ba, B:152:0x02bd, B:154:0x02c7, B:159:0x02d5, B:160:0x02db, B:162:0x02e3, B:163:0x02e8, B:165:0x02f0, B:166:0x02fa, B:170:0x0303, B:171:0x030a, B:172:0x030b, B:175:0x0315, B:177:0x0319, B:179:0x031f, B:180:0x0322, B:182:0x0328, B:185:0x0339, B:191:0x0353, B:195:0x0360, B:192:0x0358, B:194:0x035c, B:127:0x0266, B:131:0x0272, B:135:0x027e, B:137:0x0284, B:142:0x0291, B:145:0x0297, B:202:0x0372, B:204:0x0378, B:206:0x0380, B:208:0x038a, B:210:0x039b, B:212:0x03a6, B:214:0x03ae, B:216:0x03b2, B:218:0x03b8, B:221:0x03bd, B:223:0x03c1, B:246:0x0427, B:248:0x042f, B:251:0x0438, B:252:0x0455, B:225:0x03c8, B:227:0x03d0, B:229:0x03d4, B:230:0x03d7, B:231:0x03e3, B:234:0x03ec, B:236:0x03f0, B:237:0x03f3, B:239:0x03f7, B:240:0x03fb, B:241:0x0407, B:243:0x0411, B:245:0x041e, B:253:0x0456, B:254:0x0476, B:257:0x047a, B:259:0x047e, B:261:0x0482, B:263:0x0488, B:264:0x048b, B:268:0x0493, B:274:0x04a3, B:276:0x04b2, B:278:0x04bd, B:279:0x04c5, B:280:0x04c8, B:292:0x04f4, B:294:0x04ff, B:298:0x050c, B:301:0x051c, B:302:0x0541, B:287:0x04d8, B:289:0x04e2, B:291:0x04f1, B:290:0x04e7, B:305:0x0546, B:307:0x0550, B:309:0x0558, B:310:0x055b, B:312:0x0566, B:313:0x056a, B:315:0x0575, B:318:0x057c, B:321:0x0589, B:322:0x058e, B:325:0x0593, B:327:0x0598, B:331:0x05a3, B:333:0x05ab, B:335:0x05c0, B:339:0x05df, B:341:0x05e7, B:344:0x05ed, B:346:0x05f3, B:348:0x05fb, B:351:0x060c, B:354:0x0614, B:356:0x0618, B:357:0x061f, B:359:0x0624, B:360:0x0627, B:362:0x062f, B:365:0x0639, B:368:0x0643, B:369:0x0648, B:370:0x064d, B:371:0x066a, B:336:0x05cb, B:337:0x05d2, B:372:0x066b, B:374:0x067d, B:377:0x0684, B:380:0x0691, B:381:0x06b6, B:39:0x00bf, B:40:0x00e1, B:43:0x00e6, B:45:0x00f1, B:47:0x00f5, B:49:0x00f9, B:51:0x00ff, B:52:0x0102, B:59:0x0111, B:61:0x0119, B:64:0x0129, B:65:0x0143, B:66:0x0144, B:67:0x0149, B:78:0x015e, B:79:0x0164, B:81:0x016b, B:83:0x0174, B:90:0x0186, B:93:0x018e, B:94:0x01a8, B:88:0x0181, B:82:0x0170, B:95:0x01a9, B:96:0x01c3, B:102:0x01cd, B:104:0x01d5, B:107:0x01e6, B:108:0x020a, B:109:0x020b, B:110:0x0210, B:111:0x0211, B:113:0x021b, B:382:0x06b7, B:383:0x06be, B:384:0x06bf, B:385:0x06c4, B:386:0x06c5, B:387:0x06ca), top: B:391:0x0073, inners: #1, #2 }] */
    /* JADX WARN: Removed duplicated region for block: B:349:0x0608  */
    /* JADX WARN: Removed duplicated region for block: B:351:0x060c A[Catch: all -> 0x06cb, TryCatch #0 {all -> 0x06cb, blocks: (B:24:0x0073, B:26:0x0077, B:29:0x0081, B:32:0x0094, B:36:0x00ad, B:115:0x0225, B:116:0x022b, B:118:0x0236, B:120:0x023e, B:124:0x0253, B:126:0x0261, B:148:0x02a7, B:149:0x02ad, B:151:0x02ba, B:152:0x02bd, B:154:0x02c7, B:159:0x02d5, B:160:0x02db, B:162:0x02e3, B:163:0x02e8, B:165:0x02f0, B:166:0x02fa, B:170:0x0303, B:171:0x030a, B:172:0x030b, B:175:0x0315, B:177:0x0319, B:179:0x031f, B:180:0x0322, B:182:0x0328, B:185:0x0339, B:191:0x0353, B:195:0x0360, B:192:0x0358, B:194:0x035c, B:127:0x0266, B:131:0x0272, B:135:0x027e, B:137:0x0284, B:142:0x0291, B:145:0x0297, B:202:0x0372, B:204:0x0378, B:206:0x0380, B:208:0x038a, B:210:0x039b, B:212:0x03a6, B:214:0x03ae, B:216:0x03b2, B:218:0x03b8, B:221:0x03bd, B:223:0x03c1, B:246:0x0427, B:248:0x042f, B:251:0x0438, B:252:0x0455, B:225:0x03c8, B:227:0x03d0, B:229:0x03d4, B:230:0x03d7, B:231:0x03e3, B:234:0x03ec, B:236:0x03f0, B:237:0x03f3, B:239:0x03f7, B:240:0x03fb, B:241:0x0407, B:243:0x0411, B:245:0x041e, B:253:0x0456, B:254:0x0476, B:257:0x047a, B:259:0x047e, B:261:0x0482, B:263:0x0488, B:264:0x048b, B:268:0x0493, B:274:0x04a3, B:276:0x04b2, B:278:0x04bd, B:279:0x04c5, B:280:0x04c8, B:292:0x04f4, B:294:0x04ff, B:298:0x050c, B:301:0x051c, B:302:0x0541, B:287:0x04d8, B:289:0x04e2, B:291:0x04f1, B:290:0x04e7, B:305:0x0546, B:307:0x0550, B:309:0x0558, B:310:0x055b, B:312:0x0566, B:313:0x056a, B:315:0x0575, B:318:0x057c, B:321:0x0589, B:322:0x058e, B:325:0x0593, B:327:0x0598, B:331:0x05a3, B:333:0x05ab, B:335:0x05c0, B:339:0x05df, B:341:0x05e7, B:344:0x05ed, B:346:0x05f3, B:348:0x05fb, B:351:0x060c, B:354:0x0614, B:356:0x0618, B:357:0x061f, B:359:0x0624, B:360:0x0627, B:362:0x062f, B:365:0x0639, B:368:0x0643, B:369:0x0648, B:370:0x064d, B:371:0x066a, B:336:0x05cb, B:337:0x05d2, B:372:0x066b, B:374:0x067d, B:377:0x0684, B:380:0x0691, B:381:0x06b6, B:39:0x00bf, B:40:0x00e1, B:43:0x00e6, B:45:0x00f1, B:47:0x00f5, B:49:0x00f9, B:51:0x00ff, B:52:0x0102, B:59:0x0111, B:61:0x0119, B:64:0x0129, B:65:0x0143, B:66:0x0144, B:67:0x0149, B:78:0x015e, B:79:0x0164, B:81:0x016b, B:83:0x0174, B:90:0x0186, B:93:0x018e, B:94:0x01a8, B:88:0x0181, B:82:0x0170, B:95:0x01a9, B:96:0x01c3, B:102:0x01cd, B:104:0x01d5, B:107:0x01e6, B:108:0x020a, B:109:0x020b, B:110:0x0210, B:111:0x0211, B:113:0x021b, B:382:0x06b7, B:383:0x06be, B:384:0x06bf, B:385:0x06c4, B:386:0x06c5, B:387:0x06ca), top: B:391:0x0073, inners: #1, #2 }] */
    /* JADX WARN: Removed duplicated region for block: B:356:0x0618 A[Catch: all -> 0x06cb, TryCatch #0 {all -> 0x06cb, blocks: (B:24:0x0073, B:26:0x0077, B:29:0x0081, B:32:0x0094, B:36:0x00ad, B:115:0x0225, B:116:0x022b, B:118:0x0236, B:120:0x023e, B:124:0x0253, B:126:0x0261, B:148:0x02a7, B:149:0x02ad, B:151:0x02ba, B:152:0x02bd, B:154:0x02c7, B:159:0x02d5, B:160:0x02db, B:162:0x02e3, B:163:0x02e8, B:165:0x02f0, B:166:0x02fa, B:170:0x0303, B:171:0x030a, B:172:0x030b, B:175:0x0315, B:177:0x0319, B:179:0x031f, B:180:0x0322, B:182:0x0328, B:185:0x0339, B:191:0x0353, B:195:0x0360, B:192:0x0358, B:194:0x035c, B:127:0x0266, B:131:0x0272, B:135:0x027e, B:137:0x0284, B:142:0x0291, B:145:0x0297, B:202:0x0372, B:204:0x0378, B:206:0x0380, B:208:0x038a, B:210:0x039b, B:212:0x03a6, B:214:0x03ae, B:216:0x03b2, B:218:0x03b8, B:221:0x03bd, B:223:0x03c1, B:246:0x0427, B:248:0x042f, B:251:0x0438, B:252:0x0455, B:225:0x03c8, B:227:0x03d0, B:229:0x03d4, B:230:0x03d7, B:231:0x03e3, B:234:0x03ec, B:236:0x03f0, B:237:0x03f3, B:239:0x03f7, B:240:0x03fb, B:241:0x0407, B:243:0x0411, B:245:0x041e, B:253:0x0456, B:254:0x0476, B:257:0x047a, B:259:0x047e, B:261:0x0482, B:263:0x0488, B:264:0x048b, B:268:0x0493, B:274:0x04a3, B:276:0x04b2, B:278:0x04bd, B:279:0x04c5, B:280:0x04c8, B:292:0x04f4, B:294:0x04ff, B:298:0x050c, B:301:0x051c, B:302:0x0541, B:287:0x04d8, B:289:0x04e2, B:291:0x04f1, B:290:0x04e7, B:305:0x0546, B:307:0x0550, B:309:0x0558, B:310:0x055b, B:312:0x0566, B:313:0x056a, B:315:0x0575, B:318:0x057c, B:321:0x0589, B:322:0x058e, B:325:0x0593, B:327:0x0598, B:331:0x05a3, B:333:0x05ab, B:335:0x05c0, B:339:0x05df, B:341:0x05e7, B:344:0x05ed, B:346:0x05f3, B:348:0x05fb, B:351:0x060c, B:354:0x0614, B:356:0x0618, B:357:0x061f, B:359:0x0624, B:360:0x0627, B:362:0x062f, B:365:0x0639, B:368:0x0643, B:369:0x0648, B:370:0x064d, B:371:0x066a, B:336:0x05cb, B:337:0x05d2, B:372:0x066b, B:374:0x067d, B:377:0x0684, B:380:0x0691, B:381:0x06b6, B:39:0x00bf, B:40:0x00e1, B:43:0x00e6, B:45:0x00f1, B:47:0x00f5, B:49:0x00f9, B:51:0x00ff, B:52:0x0102, B:59:0x0111, B:61:0x0119, B:64:0x0129, B:65:0x0143, B:66:0x0144, B:67:0x0149, B:78:0x015e, B:79:0x0164, B:81:0x016b, B:83:0x0174, B:90:0x0186, B:93:0x018e, B:94:0x01a8, B:88:0x0181, B:82:0x0170, B:95:0x01a9, B:96:0x01c3, B:102:0x01cd, B:104:0x01d5, B:107:0x01e6, B:108:0x020a, B:109:0x020b, B:110:0x0210, B:111:0x0211, B:113:0x021b, B:382:0x06b7, B:383:0x06be, B:384:0x06bf, B:385:0x06c4, B:386:0x06c5, B:387:0x06ca), top: B:391:0x0073, inners: #1, #2 }] */
    /* JADX WARN: Removed duplicated region for block: B:359:0x0624 A[Catch: all -> 0x06cb, TryCatch #0 {all -> 0x06cb, blocks: (B:24:0x0073, B:26:0x0077, B:29:0x0081, B:32:0x0094, B:36:0x00ad, B:115:0x0225, B:116:0x022b, B:118:0x0236, B:120:0x023e, B:124:0x0253, B:126:0x0261, B:148:0x02a7, B:149:0x02ad, B:151:0x02ba, B:152:0x02bd, B:154:0x02c7, B:159:0x02d5, B:160:0x02db, B:162:0x02e3, B:163:0x02e8, B:165:0x02f0, B:166:0x02fa, B:170:0x0303, B:171:0x030a, B:172:0x030b, B:175:0x0315, B:177:0x0319, B:179:0x031f, B:180:0x0322, B:182:0x0328, B:185:0x0339, B:191:0x0353, B:195:0x0360, B:192:0x0358, B:194:0x035c, B:127:0x0266, B:131:0x0272, B:135:0x027e, B:137:0x0284, B:142:0x0291, B:145:0x0297, B:202:0x0372, B:204:0x0378, B:206:0x0380, B:208:0x038a, B:210:0x039b, B:212:0x03a6, B:214:0x03ae, B:216:0x03b2, B:218:0x03b8, B:221:0x03bd, B:223:0x03c1, B:246:0x0427, B:248:0x042f, B:251:0x0438, B:252:0x0455, B:225:0x03c8, B:227:0x03d0, B:229:0x03d4, B:230:0x03d7, B:231:0x03e3, B:234:0x03ec, B:236:0x03f0, B:237:0x03f3, B:239:0x03f7, B:240:0x03fb, B:241:0x0407, B:243:0x0411, B:245:0x041e, B:253:0x0456, B:254:0x0476, B:257:0x047a, B:259:0x047e, B:261:0x0482, B:263:0x0488, B:264:0x048b, B:268:0x0493, B:274:0x04a3, B:276:0x04b2, B:278:0x04bd, B:279:0x04c5, B:280:0x04c8, B:292:0x04f4, B:294:0x04ff, B:298:0x050c, B:301:0x051c, B:302:0x0541, B:287:0x04d8, B:289:0x04e2, B:291:0x04f1, B:290:0x04e7, B:305:0x0546, B:307:0x0550, B:309:0x0558, B:310:0x055b, B:312:0x0566, B:313:0x056a, B:315:0x0575, B:318:0x057c, B:321:0x0589, B:322:0x058e, B:325:0x0593, B:327:0x0598, B:331:0x05a3, B:333:0x05ab, B:335:0x05c0, B:339:0x05df, B:341:0x05e7, B:344:0x05ed, B:346:0x05f3, B:348:0x05fb, B:351:0x060c, B:354:0x0614, B:356:0x0618, B:357:0x061f, B:359:0x0624, B:360:0x0627, B:362:0x062f, B:365:0x0639, B:368:0x0643, B:369:0x0648, B:370:0x064d, B:371:0x066a, B:336:0x05cb, B:337:0x05d2, B:372:0x066b, B:374:0x067d, B:377:0x0684, B:380:0x0691, B:381:0x06b6, B:39:0x00bf, B:40:0x00e1, B:43:0x00e6, B:45:0x00f1, B:47:0x00f5, B:49:0x00f9, B:51:0x00ff, B:52:0x0102, B:59:0x0111, B:61:0x0119, B:64:0x0129, B:65:0x0143, B:66:0x0144, B:67:0x0149, B:78:0x015e, B:79:0x0164, B:81:0x016b, B:83:0x0174, B:90:0x0186, B:93:0x018e, B:94:0x01a8, B:88:0x0181, B:82:0x0170, B:95:0x01a9, B:96:0x01c3, B:102:0x01cd, B:104:0x01d5, B:107:0x01e6, B:108:0x020a, B:109:0x020b, B:110:0x0210, B:111:0x0211, B:113:0x021b, B:382:0x06b7, B:383:0x06be, B:384:0x06bf, B:385:0x06c4, B:386:0x06c5, B:387:0x06ca), top: B:391:0x0073, inners: #1, #2 }] */
    /* JADX WARN: Removed duplicated region for block: B:365:0x0639 A[Catch: all -> 0x06cb, TRY_ENTER, TryCatch #0 {all -> 0x06cb, blocks: (B:24:0x0073, B:26:0x0077, B:29:0x0081, B:32:0x0094, B:36:0x00ad, B:115:0x0225, B:116:0x022b, B:118:0x0236, B:120:0x023e, B:124:0x0253, B:126:0x0261, B:148:0x02a7, B:149:0x02ad, B:151:0x02ba, B:152:0x02bd, B:154:0x02c7, B:159:0x02d5, B:160:0x02db, B:162:0x02e3, B:163:0x02e8, B:165:0x02f0, B:166:0x02fa, B:170:0x0303, B:171:0x030a, B:172:0x030b, B:175:0x0315, B:177:0x0319, B:179:0x031f, B:180:0x0322, B:182:0x0328, B:185:0x0339, B:191:0x0353, B:195:0x0360, B:192:0x0358, B:194:0x035c, B:127:0x0266, B:131:0x0272, B:135:0x027e, B:137:0x0284, B:142:0x0291, B:145:0x0297, B:202:0x0372, B:204:0x0378, B:206:0x0380, B:208:0x038a, B:210:0x039b, B:212:0x03a6, B:214:0x03ae, B:216:0x03b2, B:218:0x03b8, B:221:0x03bd, B:223:0x03c1, B:246:0x0427, B:248:0x042f, B:251:0x0438, B:252:0x0455, B:225:0x03c8, B:227:0x03d0, B:229:0x03d4, B:230:0x03d7, B:231:0x03e3, B:234:0x03ec, B:236:0x03f0, B:237:0x03f3, B:239:0x03f7, B:240:0x03fb, B:241:0x0407, B:243:0x0411, B:245:0x041e, B:253:0x0456, B:254:0x0476, B:257:0x047a, B:259:0x047e, B:261:0x0482, B:263:0x0488, B:264:0x048b, B:268:0x0493, B:274:0x04a3, B:276:0x04b2, B:278:0x04bd, B:279:0x04c5, B:280:0x04c8, B:292:0x04f4, B:294:0x04ff, B:298:0x050c, B:301:0x051c, B:302:0x0541, B:287:0x04d8, B:289:0x04e2, B:291:0x04f1, B:290:0x04e7, B:305:0x0546, B:307:0x0550, B:309:0x0558, B:310:0x055b, B:312:0x0566, B:313:0x056a, B:315:0x0575, B:318:0x057c, B:321:0x0589, B:322:0x058e, B:325:0x0593, B:327:0x0598, B:331:0x05a3, B:333:0x05ab, B:335:0x05c0, B:339:0x05df, B:341:0x05e7, B:344:0x05ed, B:346:0x05f3, B:348:0x05fb, B:351:0x060c, B:354:0x0614, B:356:0x0618, B:357:0x061f, B:359:0x0624, B:360:0x0627, B:362:0x062f, B:365:0x0639, B:368:0x0643, B:369:0x0648, B:370:0x064d, B:371:0x066a, B:336:0x05cb, B:337:0x05d2, B:372:0x066b, B:374:0x067d, B:377:0x0684, B:380:0x0691, B:381:0x06b6, B:39:0x00bf, B:40:0x00e1, B:43:0x00e6, B:45:0x00f1, B:47:0x00f5, B:49:0x00f9, B:51:0x00ff, B:52:0x0102, B:59:0x0111, B:61:0x0119, B:64:0x0129, B:65:0x0143, B:66:0x0144, B:67:0x0149, B:78:0x015e, B:79:0x0164, B:81:0x016b, B:83:0x0174, B:90:0x0186, B:93:0x018e, B:94:0x01a8, B:88:0x0181, B:82:0x0170, B:95:0x01a9, B:96:0x01c3, B:102:0x01cd, B:104:0x01d5, B:107:0x01e6, B:108:0x020a, B:109:0x020b, B:110:0x0210, B:111:0x0211, B:113:0x021b, B:382:0x06b7, B:383:0x06be, B:384:0x06bf, B:385:0x06c4, B:386:0x06c5, B:387:0x06ca), top: B:391:0x0073, inners: #1, #2 }] */
    /* JADX WARN: Removed duplicated region for block: B:405:0x02ad A[EDGE_INSN: B:405:0x02ad->B:149:0x02ad BREAK  A[LOOP:0: B:29:0x0081->B:421:0x0081], SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:412:0x0508 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:415:0x062f A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object parseObject(Map map, Object obj) {
        Object objScanSymbolUnQuoted;
        boolean z;
        char current;
        char c;
        Map<Object, Object> jSONObject;
        boolean z2;
        Object object;
        Object obj2;
        char current2;
        char c2;
        Object objFluentPut;
        Object obj3;
        Class<?> clsCheckAutoType;
        JSONLexer jSONLexer = this.lexer;
        if (jSONLexer.token() == 8) {
            jSONLexer.nextToken();
            return null;
        }
        if (jSONLexer.token() == 13) {
            jSONLexer.nextToken();
            return map;
        }
        if (jSONLexer.token() == 4 && jSONLexer.stringVal().length() == 0) {
            jSONLexer.nextToken();
            return map;
        }
        if (jSONLexer.token() != 12 && jSONLexer.token() != 16) {
            throw new JSONException("syntax error, expect {, actual " + jSONLexer.tokenName() + ", " + jSONLexer.info());
        }
        ParseContext parseContext = this.context;
        try {
            boolean z3 = map instanceof JSONObject;
            Map innerMap = z3 ? ((JSONObject) map).getInnerMap() : map;
            boolean z4 = false;
            while (true) {
                jSONLexer.skipWhitespace();
                char current3 = jSONLexer.getCurrent();
                if (jSONLexer.isEnabled(Feature.AllowArbitraryCommas)) {
                    while (current3 == ',') {
                        jSONLexer.next();
                        jSONLexer.skipWhitespace();
                        current3 = jSONLexer.getCurrent();
                    }
                }
                boolean z5 = true;
                if (current3 == '\"') {
                    objScanSymbolUnQuoted = jSONLexer.scanSymbol(this.symbolTable, '\"');
                    jSONLexer.skipWhitespace();
                    if (jSONLexer.getCurrent() != ':') {
                        throw new JSONException("expect ':' at " + jSONLexer.pos() + ", name " + objScanSymbolUnQuoted);
                    }
                } else {
                    if (current3 == '}') {
                        jSONLexer.next();
                        jSONLexer.resetStringPosition();
                        jSONLexer.nextToken();
                        if (!z4) {
                            ParseContext parseContext2 = this.context;
                            if (parseContext2 != null && obj == parseContext2.fieldName && map == this.context.object) {
                                parseContext = this.context;
                            } else {
                                ParseContext context = setContext(map, obj);
                                if (parseContext == null) {
                                    parseContext = context;
                                }
                            }
                        }
                        return map;
                    }
                    if (current3 == '\'') {
                        if (!jSONLexer.isEnabled(Feature.AllowSingleQuotes)) {
                            throw new JSONException("syntax error");
                        }
                        objScanSymbolUnQuoted = jSONLexer.scanSymbol(this.symbolTable, '\'');
                        jSONLexer.skipWhitespace();
                        if (jSONLexer.getCurrent() != ':') {
                            throw new JSONException("expect ':' at " + jSONLexer.pos());
                        }
                    } else {
                        if (current3 == 26) {
                            throw new JSONException("syntax error");
                        }
                        if (current3 == ',') {
                            throw new JSONException("syntax error");
                        }
                        if ((current3 < '0' || current3 > '9') && current3 != '-') {
                            if (current3 != '{' && current3 != '[') {
                                if (!jSONLexer.isEnabled(Feature.AllowUnQuotedFieldNames)) {
                                    throw new JSONException("syntax error");
                                }
                                objScanSymbolUnQuoted = jSONLexer.scanSymbolUnQuoted(this.symbolTable);
                                jSONLexer.skipWhitespace();
                                char current4 = jSONLexer.getCurrent();
                                if (current4 != ':') {
                                    throw new JSONException("expect ':' at " + jSONLexer.pos() + ", actual " + current4);
                                }
                            }
                            int i = this.objectKeyLevel;
                            this.objectKeyLevel = i + 1;
                            if (i > 512) {
                                throw new JSONException("object key level > 512");
                            }
                            jSONLexer.nextToken();
                            objScanSymbolUnQuoted = parse();
                            z = true;
                            if (!z) {
                                jSONLexer.next();
                                jSONLexer.skipWhitespace();
                            }
                            current = jSONLexer.getCurrent();
                            jSONLexer.resetStringPosition();
                            if (objScanSymbolUnQuoted != JSON.DEFAULT_TYPE_KEY && !jSONLexer.isEnabled(Feature.DisableSpecialKeyDetect)) {
                                String strScanSymbol = jSONLexer.scanSymbol(this.symbolTable, '\"');
                                if (!jSONLexer.isEnabled(Feature.IgnoreAutoType)) {
                                    if (map != null && map.getClass().getName().equals(strScanSymbol)) {
                                        clsCheckAutoType = map.getClass();
                                    } else if ("java.util.HashMap".equals(strScanSymbol)) {
                                        clsCheckAutoType = HashMap.class;
                                    } else if (!"java.util.LinkedHashMap".equals(strScanSymbol)) {
                                        for (int i2 = 0; i2 < strScanSymbol.length(); i2++) {
                                            char cCharAt = strScanSymbol.charAt(i2);
                                            if (cCharAt >= '0' && cCharAt <= '9') {
                                            }
                                            z5 = false;
                                        }
                                        if (z5) {
                                            obj3 = null;
                                            clsCheckAutoType = null;
                                        } else {
                                            obj3 = null;
                                            clsCheckAutoType = this.config.checkAutoType(strScanSymbol, null, jSONLexer.getFeatures());
                                        }
                                        if (clsCheckAutoType == null) {
                                            break;
                                        }
                                        innerMap.put(JSON.DEFAULT_TYPE_KEY, strScanSymbol);
                                    } else {
                                        clsCheckAutoType = LinkedHashMap.class;
                                    }
                                    obj3 = null;
                                    if (clsCheckAutoType == null) {
                                    }
                                }
                                c2 = 4;
                            } else if (objScanSymbolUnQuoted == "$ref" || parseContext == null || (!(map == null || map.size() == 0) || jSONLexer.isEnabled(Feature.DisableSpecialKeyDetect))) {
                                if (!z4) {
                                    ParseContext parseContext3 = this.context;
                                    if (parseContext3 != null && obj == parseContext3.fieldName && map == this.context.object) {
                                        parseContext = this.context;
                                    } else {
                                        ParseContext context2 = setContext(map, obj);
                                        if (parseContext == null) {
                                            parseContext = context2;
                                        }
                                        z4 = true;
                                    }
                                }
                                if (map.getClass() == JSONObject.class && objScanSymbolUnQuoted == null) {
                                    objScanSymbolUnQuoted = "null";
                                }
                                if (current != '\"') {
                                    jSONLexer.scanString();
                                    String strStringVal = jSONLexer.stringVal();
                                    Object obj4 = strStringVal;
                                    if (jSONLexer.isEnabled(Feature.AllowISO8601DateFormat)) {
                                        JSONScanner jSONScanner = new JSONScanner(strStringVal);
                                        Object time = strStringVal;
                                        if (jSONScanner.scanISO8601DateIfMatch()) {
                                            time = jSONScanner.getCalendar().getTime();
                                        }
                                        jSONScanner.close();
                                        obj4 = time;
                                    }
                                    innerMap.put(objScanSymbolUnQuoted, obj4);
                                    obj2 = obj4;
                                } else if ((current >= '0' && current <= '9') || current == '-') {
                                    jSONLexer.scanNumber();
                                    Number numberIntegerValue = jSONLexer.token() == 2 ? jSONLexer.integerValue() : jSONLexer.decimalValue(jSONLexer.isEnabled(Feature.UseBigDecimal));
                                    innerMap.put(objScanSymbolUnQuoted, numberIntegerValue);
                                    obj2 = numberIntegerValue;
                                } else if (current == '[') {
                                    jSONLexer.nextToken();
                                    Collection jSONArray = new JSONArray();
                                    if (obj != null) {
                                        obj.getClass();
                                    }
                                    if (obj == null) {
                                        setContext(parseContext);
                                    }
                                    parseArray(jSONArray, objScanSymbolUnQuoted);
                                    Object[] array = jSONArray;
                                    if (jSONLexer.isEnabled(Feature.UseObjectArray)) {
                                        array = jSONArray.toArray();
                                    }
                                    innerMap.put(objScanSymbolUnQuoted, array);
                                    if (jSONLexer.token() == 13) {
                                        jSONLexer.nextToken();
                                        return map;
                                    }
                                    if (jSONLexer.token() != 16) {
                                        throw new JSONException("syntax error");
                                    }
                                    c = '\r';
                                } else if (current == '{') {
                                    jSONLexer.nextToken();
                                    boolean z6 = obj != null && obj.getClass() == Integer.class;
                                    if (jSONLexer.isEnabled(Feature.CustomMapDeserializer)) {
                                        MapDeserializer mapDeserializer = (MapDeserializer) this.config.getDeserializer(Map.class);
                                        jSONObject = (jSONLexer.getFeatures() & Feature.OrderedField.mask) != 0 ? mapDeserializer.createMap(Map.class, jSONLexer.getFeatures()) : mapDeserializer.createMap(Map.class);
                                    } else {
                                        jSONObject = new JSONObject(jSONLexer.isEnabled(Feature.OrderedField));
                                    }
                                    ParseContext context3 = !z6 ? setContext(this.context, jSONObject, objScanSymbolUnQuoted) : null;
                                    if (this.fieldTypeResolver == null) {
                                        z2 = false;
                                        object = null;
                                        if (!z2) {
                                            object = parseObject(jSONObject, objScanSymbolUnQuoted);
                                        }
                                        if (context3 != null && jSONObject != object) {
                                            context3.object = map;
                                        }
                                        if (objScanSymbolUnQuoted != null) {
                                            checkMapResolve(map, objScanSymbolUnQuoted.toString());
                                        }
                                        innerMap.put(objScanSymbolUnQuoted, object);
                                        if (z6) {
                                            setContext(object, objScanSymbolUnQuoted);
                                        }
                                        if (jSONLexer.token() != 13) {
                                            jSONLexer.nextToken();
                                            setContext(parseContext);
                                            return map;
                                        }
                                        if (jSONLexer.token() != 16) {
                                            throw new JSONException("syntax error, " + jSONLexer.tokenName());
                                        }
                                        if (z6) {
                                            popContext();
                                        } else {
                                            setContext(parseContext);
                                        }
                                        c = '\r';
                                    } else {
                                        Type typeResolve = this.fieldTypeResolver.resolve(map, objScanSymbolUnQuoted != null ? objScanSymbolUnQuoted.toString() : null);
                                        if (typeResolve != null) {
                                            object = this.config.getDeserializer(typeResolve).deserialze(this, typeResolve, objScanSymbolUnQuoted);
                                            z2 = true;
                                        }
                                        if (!z2) {
                                        }
                                        if (context3 != null) {
                                            context3.object = map;
                                        }
                                        if (objScanSymbolUnQuoted != null) {
                                        }
                                        innerMap.put(objScanSymbolUnQuoted, object);
                                        if (z6) {
                                        }
                                        if (jSONLexer.token() != 13) {
                                        }
                                    }
                                } else {
                                    jSONLexer.nextToken();
                                    innerMap.put(objScanSymbolUnQuoted, parse());
                                    c = '\r';
                                    if (jSONLexer.token() == 13) {
                                        jSONLexer.nextToken();
                                        return map;
                                    }
                                    if (jSONLexer.token() != 16) {
                                        throw new JSONException("syntax error, position at " + jSONLexer.pos() + ", name " + objScanSymbolUnQuoted);
                                    }
                                }
                                jSONLexer.skipWhitespace();
                                current2 = jSONLexer.getCurrent();
                                if (current2 == ',') {
                                    if (current2 != '}') {
                                        throw new JSONException("syntax error, position at " + jSONLexer.pos() + ", name " + objScanSymbolUnQuoted);
                                    }
                                    jSONLexer.next();
                                    jSONLexer.resetStringPosition();
                                    jSONLexer.nextToken();
                                    setContext(obj2, objScanSymbolUnQuoted);
                                    return map;
                                }
                                jSONLexer.next();
                                c = '\r';
                            } else {
                                c2 = 4;
                                jSONLexer.nextToken(4);
                                if (jSONLexer.token() != 4) {
                                    throw new JSONException("illegal ref, " + JSONToken.name(jSONLexer.token()));
                                }
                                String strStringVal2 = jSONLexer.stringVal();
                                jSONLexer.nextToken(13);
                                if (jSONLexer.token() != 16) {
                                    if ("@".equals(strStringVal2)) {
                                        ParseContext parseContext4 = this.context;
                                        if (parseContext4 != null) {
                                            Object obj5 = parseContext4.object;
                                            objFluentPut = ((obj5 instanceof Object[]) || (obj5 instanceof Collection)) ? obj5 : parseContext4.parent != null ? parseContext4.parent.object : null;
                                        }
                                    } else if ("..".equals(strStringVal2)) {
                                        if (parseContext.object != null) {
                                            objFluentPut = parseContext.object;
                                        } else {
                                            addResolveTask(new ResolveTask(parseContext, strStringVal2));
                                            setResolveStatus(1);
                                        }
                                    } else if ("$".equals(strStringVal2)) {
                                        ParseContext parseContext5 = parseContext;
                                        while (parseContext5.parent != null) {
                                            parseContext5 = parseContext5.parent;
                                        }
                                        if (parseContext5.object != null) {
                                            objFluentPut = parseContext5.object;
                                        } else {
                                            addResolveTask(new ResolveTask(parseContext5, strStringVal2));
                                            setResolveStatus(1);
                                        }
                                    } else if (JSONPath.compile(strStringVal2).isRef()) {
                                        addResolveTask(new ResolveTask(parseContext, strStringVal2));
                                        setResolveStatus(1);
                                    } else {
                                        objFluentPut = new JSONObject().fluentPut("$ref", strStringVal2);
                                    }
                                    if (jSONLexer.token() != 13) {
                                        throw new JSONException("syntax error, " + jSONLexer.info());
                                    }
                                    jSONLexer.nextToken(16);
                                    return objFluentPut;
                                }
                                innerMap.put(objScanSymbolUnQuoted, strStringVal2);
                            }
                        } else {
                            jSONLexer.resetStringPosition();
                            jSONLexer.scanNumber();
                            try {
                                Object objIntegerValue = jSONLexer.token() == 2 ? jSONLexer.integerValue() : jSONLexer.decimalValue(true);
                                if (jSONLexer.isEnabled(Feature.NonStringKeyAsString) || z3) {
                                    objIntegerValue = objIntegerValue.toString();
                                }
                                objScanSymbolUnQuoted = objIntegerValue;
                                if (jSONLexer.getCurrent() != ':') {
                                    throw new JSONException("parse number key error" + jSONLexer.info());
                                }
                            } catch (NumberFormatException unused) {
                                throw new JSONException("parse number key error" + jSONLexer.info());
                            }
                        }
                    }
                }
                z = false;
                if (!z) {
                }
                current = jSONLexer.getCurrent();
                jSONLexer.resetStringPosition();
                if (objScanSymbolUnQuoted != JSON.DEFAULT_TYPE_KEY) {
                    if (objScanSymbolUnQuoted == "$ref") {
                    }
                    if (!z4) {
                    }
                    if (map.getClass() == JSONObject.class) {
                        objScanSymbolUnQuoted = "null";
                    }
                    if (current != '\"') {
                    }
                    jSONLexer.skipWhitespace();
                    current2 = jSONLexer.getCurrent();
                    if (current2 == ',') {
                    }
                }
            }
        } finally {
            setContext(parseContext);
        }
    }

    public ParserConfig getConfig() {
        return this.config;
    }

    public void setConfig(ParserConfig parserConfig) {
        this.config = parserConfig;
    }

    public <T> T parseObject(Class<T> cls) {
        return (T) parseObject(cls, (Object) null);
    }

    public <T> T parseObject(Type type) {
        return (T) parseObject(type, (Object) null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public <T> T parseObject(Type type, Object obj) {
        int i = this.lexer.token();
        if (i == 8) {
            this.lexer.nextToken();
            return (T) TypeUtils.optionalEmpty(type);
        }
        if (i == 4) {
            if (type == byte[].class) {
                T t = (T) this.lexer.bytesValue();
                this.lexer.nextToken();
                return t;
            }
            if (type == char[].class) {
                String strStringVal = this.lexer.stringVal();
                this.lexer.nextToken();
                return (T) strStringVal.toCharArray();
            }
        }
        ObjectDeserializer deserializer = this.config.getDeserializer(type);
        try {
            if (deserializer.getClass() == JavaBeanDeserializer.class) {
                if (this.lexer.token() != 12 && this.lexer.token() != 14) {
                    throw new JSONException("syntax error,expect start with { or [,but actually start with " + this.lexer.tokenName());
                }
                return (T) ((JavaBeanDeserializer) deserializer).deserialze(this, type, obj, 0);
            }
            return (T) deserializer.deserialze(this, type, obj);
        } catch (JSONException e) {
            throw e;
        } catch (Throwable th) {
            throw new JSONException(th.getMessage(), th);
        }
    }

    public <T> List<T> parseArray(Class<T> cls) {
        ArrayList arrayList = new ArrayList();
        parseArray((Class<?>) cls, (Collection) arrayList);
        return arrayList;
    }

    public void parseArray(Class<?> cls, Collection collection) {
        parseArray((Type) cls, collection);
    }

    public void parseArray(Type type, Collection collection) {
        parseArray(type, collection, null);
    }

    public void parseArray(Type type, Collection collection, Object obj) {
        ObjectDeserializer deserializer;
        int i = this.lexer.token();
        if (i == 21 || i == 22) {
            this.lexer.nextToken();
            i = this.lexer.token();
        }
        if (i != 14) {
            throw new JSONException("field " + obj + " expect '[', but " + JSONToken.name(i) + ", " + this.lexer.info());
        }
        if (Integer.TYPE == type) {
            deserializer = IntegerCodec.instance;
            this.lexer.nextToken(2);
        } else if (String.class == type) {
            deserializer = StringCodec.instance;
            this.lexer.nextToken(4);
        } else {
            deserializer = this.config.getDeserializer(type);
            this.lexer.nextToken(deserializer.getFastMatchToken());
        }
        ParseContext parseContext = this.context;
        setContext(collection, obj);
        int i2 = 0;
        while (true) {
            try {
                if (this.lexer.isEnabled(Feature.AllowArbitraryCommas)) {
                    while (this.lexer.token() == 16) {
                        this.lexer.nextToken();
                    }
                }
                if (this.lexer.token() != 15) {
                    Object objDeserialze = null;
                    if (Integer.TYPE == type) {
                        collection.add(IntegerCodec.instance.deserialze(this, null, null));
                    } else if (String.class == type) {
                        if (this.lexer.token() == 4) {
                            objDeserialze = this.lexer.stringVal();
                            this.lexer.nextToken(16);
                        } else {
                            Object obj2 = parse();
                            if (obj2 != null) {
                                objDeserialze = obj2.toString();
                            }
                        }
                        collection.add(objDeserialze);
                    } else {
                        if (this.lexer.token() == 8) {
                            this.lexer.nextToken();
                        } else {
                            objDeserialze = deserializer.deserialze(this, type, Integer.valueOf(i2));
                        }
                        collection.add(objDeserialze);
                        checkListResolve(collection);
                    }
                    if (this.lexer.token() == 16) {
                        this.lexer.nextToken(deserializer.getFastMatchToken());
                    }
                    i2++;
                } else {
                    setContext(parseContext);
                    this.lexer.nextToken(16);
                    return;
                }
            } catch (Throwable th) {
                setContext(parseContext);
                throw th;
            }
        }
    }

    public Object[] parseArray(Type[] typeArr) {
        Object objCast;
        Class<?> componentType;
        boolean zIsArray;
        Class cls;
        int i = 8;
        if (this.lexer.token() == 8) {
            this.lexer.nextToken(16);
            return null;
        }
        int i2 = 14;
        if (this.lexer.token() != 14) {
            throw new JSONException("syntax error : " + this.lexer.tokenName());
        }
        Object[] objArr = new Object[typeArr.length];
        if (typeArr.length == 0) {
            this.lexer.nextToken(15);
            if (this.lexer.token() != 15) {
                throw new JSONException("syntax error");
            }
            this.lexer.nextToken(16);
            return new Object[0];
        }
        this.lexer.nextToken(2);
        int i3 = 0;
        while (i3 < typeArr.length) {
            if (this.lexer.token() == i) {
                this.lexer.nextToken(16);
                objCast = null;
            } else {
                Type type = typeArr[i3];
                if (type == Integer.TYPE || type == Integer.class) {
                    if (this.lexer.token() == 2) {
                        objCast = Integer.valueOf(this.lexer.intValue());
                        this.lexer.nextToken(16);
                    } else {
                        objCast = TypeUtils.cast(parse(), type, this.config);
                    }
                } else if (type == String.class) {
                    if (this.lexer.token() == 4) {
                        objCast = this.lexer.stringVal();
                        this.lexer.nextToken(16);
                    } else {
                        objCast = TypeUtils.cast(parse(), type, this.config);
                    }
                } else {
                    if (i3 == typeArr.length - 1 && (type instanceof Class) && (((cls = (Class) type) != byte[].class && cls != char[].class) || this.lexer.token() != 4)) {
                        zIsArray = cls.isArray();
                        componentType = cls.getComponentType();
                    } else {
                        componentType = null;
                        zIsArray = false;
                    }
                    if (zIsArray && this.lexer.token() != i2) {
                        ArrayList arrayList = new ArrayList();
                        ObjectDeserializer deserializer = this.config.getDeserializer(componentType);
                        int fastMatchToken = deserializer.getFastMatchToken();
                        if (this.lexer.token() != 15) {
                            while (true) {
                                arrayList.add(deserializer.deserialze(this, type, null));
                                if (this.lexer.token() != 16) {
                                    break;
                                }
                                this.lexer.nextToken(fastMatchToken);
                            }
                            if (this.lexer.token() != 15) {
                                throw new JSONException("syntax error :" + JSONToken.name(this.lexer.token()));
                            }
                        }
                        objCast = TypeUtils.cast(arrayList, type, this.config);
                    } else {
                        objCast = this.config.getDeserializer(type).deserialze(this, type, Integer.valueOf(i3));
                    }
                }
            }
            objArr[i3] = objCast;
            if (this.lexer.token() == 15) {
                break;
            }
            if (this.lexer.token() != 16) {
                throw new JSONException("syntax error :" + JSONToken.name(this.lexer.token()));
            }
            if (i3 == typeArr.length - 1) {
                this.lexer.nextToken(15);
            } else {
                this.lexer.nextToken(2);
            }
            i3++;
            i = 8;
            i2 = 14;
        }
        if (this.lexer.token() != 15) {
            throw new JSONException("syntax error");
        }
        this.lexer.nextToken(16);
        return objArr;
    }

    public void parseObject(Object obj) {
        Object objDeserialze;
        Class<?> cls = obj.getClass();
        ObjectDeserializer deserializer = this.config.getDeserializer(cls);
        JavaBeanDeserializer javaBeanDeserializer = deserializer instanceof JavaBeanDeserializer ? (JavaBeanDeserializer) deserializer : null;
        if (this.lexer.token() != 12 && this.lexer.token() != 16) {
            throw new JSONException("syntax error, expect {, actual " + this.lexer.tokenName());
        }
        while (true) {
            String strScanSymbol = this.lexer.scanSymbol(this.symbolTable);
            if (strScanSymbol == null) {
                if (this.lexer.token() == 13) {
                    this.lexer.nextToken(16);
                    return;
                } else if (this.lexer.token() != 16 || !this.lexer.isEnabled(Feature.AllowArbitraryCommas)) {
                }
            }
            FieldDeserializer fieldDeserializer = javaBeanDeserializer != null ? javaBeanDeserializer.getFieldDeserializer(strScanSymbol) : null;
            if (fieldDeserializer == null) {
                if (!this.lexer.isEnabled(Feature.IgnoreNotMatch)) {
                    throw new JSONException("setter not found, class " + cls.getName() + ", property " + strScanSymbol);
                }
                this.lexer.nextTokenWithColon();
                parse();
                if (this.lexer.token() == 13) {
                    this.lexer.nextToken();
                    return;
                }
            } else {
                Class<?> cls2 = fieldDeserializer.fieldInfo.fieldClass;
                Type type = fieldDeserializer.fieldInfo.fieldType;
                if (cls2 == Integer.TYPE) {
                    this.lexer.nextTokenWithColon(2);
                    objDeserialze = IntegerCodec.instance.deserialze(this, type, null);
                } else if (cls2 == String.class) {
                    this.lexer.nextTokenWithColon(4);
                    objDeserialze = StringCodec.deserialze(this);
                } else if (cls2 == Long.TYPE) {
                    this.lexer.nextTokenWithColon(2);
                    objDeserialze = LongCodec.instance.deserialze(this, type, null);
                } else {
                    ObjectDeserializer deserializer2 = this.config.getDeserializer(cls2, type);
                    this.lexer.nextTokenWithColon(deserializer2.getFastMatchToken());
                    objDeserialze = deserializer2.deserialze(this, type, null);
                }
                fieldDeserializer.setValue(obj, objDeserialze);
                if (this.lexer.token() != 16 && this.lexer.token() == 13) {
                    this.lexer.nextToken(16);
                    return;
                }
            }
        }
    }

    public Object parseArrayWithType(Type type) {
        if (this.lexer.token() == 8) {
            this.lexer.nextToken();
            return null;
        }
        Type[] actualTypeArguments = ((ParameterizedType) type).getActualTypeArguments();
        if (actualTypeArguments.length != 1) {
            throw new JSONException("not support type " + type);
        }
        Type type2 = actualTypeArguments[0];
        if (type2 instanceof Class) {
            ArrayList arrayList = new ArrayList();
            parseArray((Class<?>) type2, (Collection) arrayList);
            return arrayList;
        }
        if (type2 instanceof WildcardType) {
            WildcardType wildcardType = (WildcardType) type2;
            Type type3 = wildcardType.getUpperBounds()[0];
            if (Object.class.equals(type3)) {
                if (wildcardType.getLowerBounds().length == 0) {
                    return parse();
                }
                throw new JSONException("not support type : " + type);
            }
            ArrayList arrayList2 = new ArrayList();
            parseArray((Class<?>) type3, (Collection) arrayList2);
            return arrayList2;
        }
        if (type2 instanceof TypeVariable) {
            TypeVariable typeVariable = (TypeVariable) type2;
            Type[] bounds = typeVariable.getBounds();
            if (bounds.length != 1) {
                throw new JSONException("not support : " + typeVariable);
            }
            Type type4 = bounds[0];
            if (type4 instanceof Class) {
                ArrayList arrayList3 = new ArrayList();
                parseArray((Class<?>) type4, (Collection) arrayList3);
                return arrayList3;
            }
        }
        if (type2 instanceof ParameterizedType) {
            ArrayList arrayList4 = new ArrayList();
            parseArray((ParameterizedType) type2, arrayList4);
            return arrayList4;
        }
        throw new JSONException("TODO : " + type);
    }

    public void acceptType(String str) {
        JSONLexer jSONLexer = this.lexer;
        jSONLexer.nextTokenWithColon();
        if (jSONLexer.token() != 4) {
            throw new JSONException("type not match error");
        }
        if (str.equals(jSONLexer.stringVal())) {
            jSONLexer.nextToken();
            if (jSONLexer.token() == 16) {
                jSONLexer.nextToken();
                return;
            }
            return;
        }
        throw new JSONException("type not match error");
    }

    public int getResolveStatus() {
        return this.resolveStatus;
    }

    public void setResolveStatus(int i) {
        this.resolveStatus = i;
    }

    public Object getObject(String str) {
        for (int i = 0; i < this.contextArrayIndex; i++) {
            if (str.equals(this.contextArray[i].toString())) {
                return this.contextArray[i].object;
            }
        }
        return null;
    }

    public void checkListResolve(Collection collection) {
        if (this.resolveStatus == 1) {
            if (collection instanceof List) {
                int size = collection.size() - 1;
                ResolveTask lastResolveTask = getLastResolveTask();
                lastResolveTask.fieldDeserializer = new ResolveFieldDeserializer(this, (List) collection, size);
                lastResolveTask.ownerContext = this.context;
                setResolveStatus(0);
                return;
            }
            ResolveTask lastResolveTask2 = getLastResolveTask();
            lastResolveTask2.fieldDeserializer = new ResolveFieldDeserializer(collection);
            lastResolveTask2.ownerContext = this.context;
            setResolveStatus(0);
        }
    }

    public void checkMapResolve(Map map, Object obj) {
        if (this.resolveStatus == 1) {
            ResolveFieldDeserializer resolveFieldDeserializer = new ResolveFieldDeserializer(map, obj);
            ResolveTask lastResolveTask = getLastResolveTask();
            lastResolveTask.fieldDeserializer = resolveFieldDeserializer;
            lastResolveTask.ownerContext = this.context;
            setResolveStatus(0);
        }
    }

    public Object parseObject(Map map) {
        return parseObject(map, (Object) null);
    }

    public JSONObject parseObject() {
        Object object = parseObject((Map) new JSONObject(this.lexer.isEnabled(Feature.OrderedField)));
        if (object instanceof JSONObject) {
            return (JSONObject) object;
        }
        if (object == null) {
            return null;
        }
        return new JSONObject((Map<String, Object>) object);
    }

    public final void parseArray(Collection collection) {
        parseArray(collection, (Object) null);
    }

    public final void parseArray(Collection collection, Object obj) {
        Object object;
        Number numberDecimalValue;
        JSONLexer jSONLexer = this.lexer;
        if (jSONLexer.token() == 21 || jSONLexer.token() == 22) {
            jSONLexer.nextToken();
        }
        if (jSONLexer.token() != 14) {
            throw new JSONException("syntax error, expect [, actual " + JSONToken.name(jSONLexer.token()) + ", pos " + jSONLexer.pos() + ", fieldName " + obj);
        }
        jSONLexer.nextToken(4);
        ParseContext parseContext = this.context;
        if (parseContext != null && parseContext.level > 512) {
            throw new JSONException("array level > 512");
        }
        ParseContext parseContext2 = this.context;
        setContext(collection, obj);
        int i = 0;
        while (true) {
            try {
                try {
                    if (jSONLexer.isEnabled(Feature.AllowArbitraryCommas)) {
                        while (jSONLexer.token() == 16) {
                            jSONLexer.nextToken();
                        }
                    }
                    int i2 = jSONLexer.token();
                    if (i2 == 2) {
                        Number numberIntegerValue = jSONLexer.integerValue();
                        jSONLexer.nextToken(16);
                        object = numberIntegerValue;
                    } else if (i2 == 3) {
                        if (jSONLexer.isEnabled(Feature.UseBigDecimal)) {
                            numberDecimalValue = jSONLexer.decimalValue(true);
                        } else {
                            numberDecimalValue = jSONLexer.decimalValue(false);
                        }
                        object = numberDecimalValue;
                        jSONLexer.nextToken(16);
                    } else if (i2 == 4) {
                        String strStringVal = jSONLexer.stringVal();
                        jSONLexer.nextToken(16);
                        object = strStringVal;
                        if (jSONLexer.isEnabled(Feature.AllowISO8601DateFormat)) {
                            JSONScanner jSONScanner = new JSONScanner(strStringVal);
                            Object time = strStringVal;
                            if (jSONScanner.scanISO8601DateIfMatch()) {
                                time = jSONScanner.getCalendar().getTime();
                            }
                            jSONScanner.close();
                            object = time;
                        }
                    } else if (i2 == 6) {
                        Boolean bool = Boolean.TRUE;
                        jSONLexer.nextToken(16);
                        object = bool;
                    } else if (i2 != 7) {
                        object = null;
                        object = null;
                        if (i2 == 8) {
                            jSONLexer.nextToken(4);
                        } else if (i2 == 12) {
                            object = parseObject(new JSONObject(jSONLexer.isEnabled(Feature.OrderedField)), Integer.valueOf(i));
                        } else {
                            if (i2 == 20) {
                                throw new JSONException("unclosed jsonArray");
                            }
                            if (i2 == 23) {
                                jSONLexer.nextToken(4);
                            } else if (i2 == 14) {
                                JSONArray jSONArray = new JSONArray();
                                parseArray(jSONArray, Integer.valueOf(i));
                                object = jSONArray;
                                if (jSONLexer.isEnabled(Feature.UseObjectArray)) {
                                    object = jSONArray.toArray();
                                }
                            } else {
                                if (i2 == 15) {
                                    jSONLexer.nextToken(16);
                                    return;
                                }
                                object = parse();
                            }
                        }
                    } else {
                        Boolean bool2 = Boolean.FALSE;
                        jSONLexer.nextToken(16);
                        object = bool2;
                    }
                    collection.add(object);
                    checkListResolve(collection);
                    if (jSONLexer.token() == 16) {
                        jSONLexer.nextToken(4);
                    }
                    i++;
                } catch (ClassCastException e) {
                    throw new JSONException("unkown error", e);
                }
            } finally {
                setContext(parseContext2);
            }
        }
    }

    public ParseContext getContext() {
        return this.context;
    }

    public ParseContext getOwnerContext() {
        return this.context.parent;
    }

    public List<ResolveTask> getResolveTaskList() {
        if (this.resolveTaskList == null) {
            this.resolveTaskList = new ArrayList(2);
        }
        return this.resolveTaskList;
    }

    public void addResolveTask(ResolveTask resolveTask) {
        if (this.resolveTaskList == null) {
            this.resolveTaskList = new ArrayList(2);
        }
        this.resolveTaskList.add(resolveTask);
    }

    public ResolveTask getLastResolveTask() {
        return this.resolveTaskList.get(r0.size() - 1);
    }

    public List<ExtraProcessor> getExtraProcessors() {
        if (this.extraProcessors == null) {
            this.extraProcessors = new ArrayList(2);
        }
        return this.extraProcessors;
    }

    public List<ExtraTypeProvider> getExtraTypeProviders() {
        if (this.extraTypeProviders == null) {
            this.extraTypeProviders = new ArrayList(2);
        }
        return this.extraTypeProviders;
    }

    public FieldTypeResolver getFieldTypeResolver() {
        return this.fieldTypeResolver;
    }

    public void setFieldTypeResolver(FieldTypeResolver fieldTypeResolver) {
        this.fieldTypeResolver = fieldTypeResolver;
    }

    public void setContext(ParseContext parseContext) {
        if (this.lexer.isEnabled(Feature.DisableCircularReferenceDetect)) {
            return;
        }
        this.context = parseContext;
    }

    public void popContext() {
        if (this.lexer.isEnabled(Feature.DisableCircularReferenceDetect)) {
            return;
        }
        this.context = this.context.parent;
        int i = this.contextArrayIndex;
        if (i <= 0) {
            return;
        }
        int i2 = i - 1;
        this.contextArrayIndex = i2;
        this.contextArray[i2] = null;
    }

    public ParseContext setContext(Object obj, Object obj2) {
        if (this.lexer.isEnabled(Feature.DisableCircularReferenceDetect)) {
            return null;
        }
        return setContext(this.context, obj, obj2);
    }

    public ParseContext setContext(ParseContext parseContext, Object obj, Object obj2) {
        if (this.lexer.isEnabled(Feature.DisableCircularReferenceDetect)) {
            return null;
        }
        ParseContext parseContext2 = new ParseContext(parseContext, obj, obj2);
        this.context = parseContext2;
        addContext(parseContext2);
        return this.context;
    }

    private void addContext(ParseContext parseContext) {
        int i = this.contextArrayIndex;
        this.contextArrayIndex = i + 1;
        ParseContext[] parseContextArr = this.contextArray;
        if (parseContextArr == null) {
            this.contextArray = new ParseContext[8];
        } else if (i >= parseContextArr.length) {
            ParseContext[] parseContextArr2 = new ParseContext[(parseContextArr.length * 3) / 2];
            System.arraycopy(parseContextArr, 0, parseContextArr2, 0, parseContextArr.length);
            this.contextArray = parseContextArr2;
        }
        this.contextArray[i] = parseContext;
    }

    public Object parse() {
        return parse(null);
    }

    public Object parseKey() {
        if (this.lexer.token() == 18) {
            String strStringVal = this.lexer.stringVal();
            this.lexer.nextToken(16);
            return strStringVal;
        }
        return parse(null);
    }

    public Object parse(Object obj) {
        Map jSONObject;
        JSONLexer jSONLexer = this.lexer;
        int i = jSONLexer.token();
        if (i == 2) {
            Number numberIntegerValue = jSONLexer.integerValue();
            jSONLexer.nextToken();
            return numberIntegerValue;
        }
        if (i == 3) {
            Number numberDecimalValue = jSONLexer.decimalValue(jSONLexer.isEnabled(Feature.UseBigDecimal));
            jSONLexer.nextToken();
            return numberDecimalValue;
        }
        if (i == 4) {
            String strStringVal = jSONLexer.stringVal();
            jSONLexer.nextToken(16);
            if (jSONLexer.isEnabled(Feature.AllowISO8601DateFormat)) {
                JSONScanner jSONScanner = new JSONScanner(strStringVal);
                try {
                    if (jSONScanner.scanISO8601DateIfMatch()) {
                        return jSONScanner.getCalendar().getTime();
                    }
                } finally {
                    jSONScanner.close();
                }
            }
            return strStringVal;
        }
        if (i == 12) {
            if (isEnabled(Feature.UseNativeJavaObject)) {
                jSONObject = jSONLexer.isEnabled(Feature.OrderedField) ? new HashMap() : new LinkedHashMap();
            } else {
                jSONObject = new JSONObject(jSONLexer.isEnabled(Feature.OrderedField));
            }
            return parseObject(jSONObject, obj);
        }
        if (i == 14) {
            Collection arrayList = isEnabled(Feature.UseNativeJavaObject) ? new ArrayList() : new JSONArray();
            parseArray(arrayList, obj);
            return jSONLexer.isEnabled(Feature.UseObjectArray) ? arrayList.toArray() : arrayList;
        }
        if (i == 18) {
            if ("NaN".equals(jSONLexer.stringVal())) {
                jSONLexer.nextToken();
                return null;
            }
            throw new JSONException("syntax error, " + jSONLexer.info());
        }
        if (i != 26) {
            switch (i) {
                case 6:
                    jSONLexer.nextToken();
                    return Boolean.TRUE;
                case 7:
                    jSONLexer.nextToken();
                    return Boolean.FALSE;
                case 8:
                    jSONLexer.nextToken();
                    return null;
                case 9:
                    jSONLexer.nextToken(18);
                    if (jSONLexer.token() != 18) {
                        throw new JSONException("syntax error");
                    }
                    jSONLexer.nextToken(10);
                    accept(10);
                    long jLongValue = jSONLexer.integerValue().longValue();
                    accept(2);
                    accept(11);
                    return new Date(jLongValue);
                default:
                    switch (i) {
                        case 20:
                            if (jSONLexer.isBlankInput()) {
                                return null;
                            }
                            throw new JSONException("unterminated json string, " + jSONLexer.info());
                        case 21:
                            jSONLexer.nextToken();
                            HashSet hashSet = new HashSet();
                            parseArray(hashSet, obj);
                            return hashSet;
                        case 22:
                            jSONLexer.nextToken();
                            TreeSet treeSet = new TreeSet();
                            parseArray(treeSet, obj);
                            return treeSet;
                        case 23:
                            jSONLexer.nextToken();
                            return null;
                        default:
                            throw new JSONException("syntax error, " + jSONLexer.info());
                    }
            }
        }
        byte[] bArrBytesValue = jSONLexer.bytesValue();
        jSONLexer.nextToken();
        return bArrBytesValue;
    }

    public void config(Feature feature, boolean z) {
        this.lexer.config(feature, z);
    }

    public boolean isEnabled(Feature feature) {
        return this.lexer.isEnabled(feature);
    }

    public JSONLexer getLexer() {
        return this.lexer;
    }

    public final void accept(int i) {
        JSONLexer jSONLexer = this.lexer;
        if (jSONLexer.token() == i) {
            jSONLexer.nextToken();
            return;
        }
        throw new JSONException("syntax error, expect " + JSONToken.name(i) + ", actual " + JSONToken.name(jSONLexer.token()));
    }

    public final void accept(int i, int i2) {
        JSONLexer jSONLexer = this.lexer;
        if (jSONLexer.token() == i) {
            jSONLexer.nextToken(i2);
        } else {
            throwException(i);
        }
    }

    public void throwException(int i) {
        throw new JSONException("syntax error, expect " + JSONToken.name(i) + ", actual " + JSONToken.name(this.lexer.token()));
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        JSONLexer jSONLexer = this.lexer;
        try {
            if (jSONLexer.isEnabled(Feature.AutoCloseSource) && jSONLexer.token() != 20) {
                throw new JSONException("not close json text, token : " + JSONToken.name(jSONLexer.token()));
            }
        } finally {
            jSONLexer.close();
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:15:0x0022, code lost:
    
        return null;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Object resolveReference(String str) {
        if (this.contextArray == null) {
            return null;
        }
        int i = 0;
        while (true) {
            ParseContext[] parseContextArr = this.contextArray;
            if (i >= parseContextArr.length || i >= this.contextArrayIndex) {
                break;
            }
            ParseContext parseContext = parseContextArr[i];
            if (parseContext.toString().equals(str)) {
                return parseContext.object;
            }
            i++;
        }
    }

    public void handleResovleTask(Object obj) {
        Object objEval;
        List<ResolveTask> list = this.resolveTaskList;
        if (list == null) {
            return;
        }
        int size = list.size();
        for (int i = 0; i < size; i++) {
            ResolveTask resolveTask = this.resolveTaskList.get(i);
            String str = resolveTask.referenceValue;
            Object obj2 = resolveTask.ownerContext != null ? resolveTask.ownerContext.object : null;
            if (str.startsWith("$")) {
                objEval = getObject(str);
                if (objEval == null) {
                    try {
                        JSONPath jSONPath = new JSONPath(str, SerializeConfig.getGlobalInstance(), this.config, true);
                        if (jSONPath.isRef()) {
                            objEval = jSONPath.eval(obj);
                        }
                    } catch (JSONPathException unused) {
                    }
                }
            } else {
                objEval = resolveTask.context.object;
            }
            FieldDeserializer fieldDeserializer = resolveTask.fieldDeserializer;
            if (fieldDeserializer != null) {
                if (objEval != null && objEval.getClass() == JSONObject.class && fieldDeserializer.fieldInfo != null && !Map.class.isAssignableFrom(fieldDeserializer.fieldInfo.fieldClass)) {
                    Object obj3 = this.contextArray[0].object;
                    JSONPath jSONPathCompile = JSONPath.compile(str);
                    if (jSONPathCompile.isRef()) {
                        objEval = jSONPathCompile.eval(obj3);
                    }
                }
                if (fieldDeserializer.getOwnerClass() != null && !fieldDeserializer.getOwnerClass().isInstance(obj2) && resolveTask.ownerContext.parent != null) {
                    ParseContext parseContext = resolveTask.ownerContext;
                    while (true) {
                        parseContext = parseContext.parent;
                        if (parseContext != null) {
                            if (fieldDeserializer.getOwnerClass().isInstance(parseContext.object)) {
                                obj2 = parseContext.object;
                                break;
                            }
                        } else {
                            break;
                        }
                    }
                }
                fieldDeserializer.setValue(obj2, objEval);
            }
        }
    }

    public static class ResolveTask {
        public final ParseContext context;
        public FieldDeserializer fieldDeserializer;
        public ParseContext ownerContext;
        public final String referenceValue;

        public ResolveTask(ParseContext parseContext, String str) {
            this.context = parseContext;
            this.referenceValue = str;
        }
    }

    public void parseExtra(Object obj, String str) {
        Object object;
        this.lexer.nextTokenWithColon();
        List<ExtraTypeProvider> list = this.extraTypeProviders;
        Type extraType = null;
        if (list != null) {
            Iterator<ExtraTypeProvider> it = list.iterator();
            while (it.hasNext()) {
                extraType = it.next().getExtraType(obj, str);
            }
        }
        if (extraType == null) {
            object = parse();
        } else {
            object = parseObject(extraType);
        }
        if (obj instanceof ExtraProcessable) {
            ((ExtraProcessable) obj).processExtra(str, object);
            return;
        }
        List<ExtraProcessor> list2 = this.extraProcessors;
        if (list2 != null) {
            Iterator<ExtraProcessor> it2 = list2.iterator();
            while (it2.hasNext()) {
                it2.next().processExtra(obj, str, object);
            }
        }
        if (this.resolveStatus == 1) {
            this.resolveStatus = 0;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:86:0x0242, code lost:
    
        return r11;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Object parse(PropertyProcessable propertyProcessable, Object obj) {
        String strScanSymbolUnQuoted;
        int i = 0;
        if (this.lexer.token() != 12) {
            String str = "syntax error, expect {, actual " + this.lexer.tokenName();
            if (obj instanceof String) {
                str = (str + ", fieldName ") + obj;
            }
            String str2 = (str + ", ") + this.lexer.info();
            JSONArray jSONArray = new JSONArray();
            parseArray(jSONArray, obj);
            if (jSONArray.size() == 1) {
                Object obj2 = jSONArray.get(0);
                if (obj2 instanceof JSONObject) {
                    return (JSONObject) obj2;
                }
            }
            throw new JSONException(str2);
        }
        ParseContext parseContext = this.context;
        while (true) {
            try {
                this.lexer.skipWhitespace();
                char current = this.lexer.getCurrent();
                if (this.lexer.isEnabled(Feature.AllowArbitraryCommas)) {
                    while (current == ',') {
                        this.lexer.next();
                        this.lexer.skipWhitespace();
                        current = this.lexer.getCurrent();
                    }
                }
                if (current == '\"') {
                    strScanSymbolUnQuoted = this.lexer.scanSymbol(this.symbolTable, '\"');
                    this.lexer.skipWhitespace();
                    if (this.lexer.getCurrent() != ':') {
                        throw new JSONException("expect ':' at " + this.lexer.pos());
                    }
                } else {
                    if (current == '}') {
                        this.lexer.next();
                        this.lexer.resetStringPosition();
                        this.lexer.nextToken(16);
                        return propertyProcessable;
                    }
                    if (current == '\'') {
                        if (!this.lexer.isEnabled(Feature.AllowSingleQuotes)) {
                            throw new JSONException("syntax error");
                        }
                        strScanSymbolUnQuoted = this.lexer.scanSymbol(this.symbolTable, '\'');
                        this.lexer.skipWhitespace();
                        if (this.lexer.getCurrent() != ':') {
                            throw new JSONException("expect ':' at " + this.lexer.pos());
                        }
                    } else {
                        if (!this.lexer.isEnabled(Feature.AllowUnQuotedFieldNames)) {
                            throw new JSONException("syntax error");
                        }
                        strScanSymbolUnQuoted = this.lexer.scanSymbolUnQuoted(this.symbolTable);
                        this.lexer.skipWhitespace();
                        char current2 = this.lexer.getCurrent();
                        if (current2 != ':') {
                            throw new JSONException("expect ':' at " + this.lexer.pos() + ", actual " + current2);
                        }
                    }
                }
                this.lexer.next();
                this.lexer.skipWhitespace();
                this.lexer.getCurrent();
                this.lexer.resetStringPosition();
                Object object = null;
                if (strScanSymbolUnQuoted != JSON.DEFAULT_TYPE_KEY || this.lexer.isEnabled(Feature.DisableSpecialKeyDetect)) {
                    this.lexer.nextToken();
                    if (i != 0) {
                        setContext(parseContext);
                    }
                    Type type = propertyProcessable.getType(strScanSymbolUnQuoted);
                    if (this.lexer.token() == 8) {
                        this.lexer.nextToken();
                    } else {
                        object = parseObject(type, strScanSymbolUnQuoted);
                    }
                    propertyProcessable.apply(strScanSymbolUnQuoted, object);
                    setContext(parseContext, object, strScanSymbolUnQuoted);
                    setContext(parseContext);
                    int i2 = this.lexer.token();
                    if (i2 == 20 || i2 == 15) {
                        break;
                    }
                    if (i2 == 13) {
                        this.lexer.nextToken();
                        return propertyProcessable;
                    }
                } else {
                    Class<?> clsCheckAutoType = this.config.checkAutoType(this.lexer.scanSymbol(this.symbolTable, '\"'), null, this.lexer.getFeatures());
                    if (!Map.class.isAssignableFrom(clsCheckAutoType)) {
                        ObjectDeserializer deserializer = this.config.getDeserializer(clsCheckAutoType);
                        this.lexer.nextToken(16);
                        setResolveStatus(2);
                        if (parseContext != null && !(obj instanceof Integer)) {
                            popContext();
                        }
                        return (Map) deserializer.deserialze(this, clsCheckAutoType, obj);
                    }
                    this.lexer.nextToken(16);
                    if (this.lexer.token() == 13) {
                        this.lexer.nextToken(16);
                        return propertyProcessable;
                    }
                }
                i++;
            } finally {
                setContext(parseContext);
            }
        }
    }
}
