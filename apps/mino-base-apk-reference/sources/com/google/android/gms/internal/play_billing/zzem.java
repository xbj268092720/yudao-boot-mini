package com.google.android.gms.internal.play_billing;

import com.alibaba.sdk.android.oss.signer.SignParameters;
import com.alipay.sdk.m.u0.b;
import com.alipay.sdk.m.y.l;
import faceverify.a0;
import java.lang.reflect.Method;
import java.lang.reflect.Modifier;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;

/* compiled from: com.android.billingclient:billing@@6.2.1 */
/* loaded from: classes2.dex */
final class zzem {
    private static final char[] zza;

    static {
        char[] cArr = new char[80];
        zza = cArr;
        Arrays.fill(cArr, ' ');
    }

    static String zza(zzek zzekVar, String str) throws SecurityException {
        StringBuilder sb = new StringBuilder();
        sb.append("# ");
        sb.append(str);
        zzd(zzekVar, sb, 0);
        return sb.toString();
    }

    static void zzb(StringBuilder sb, int i, String str, Object obj) throws SecurityException {
        if (obj instanceof List) {
            Iterator it = ((List) obj).iterator();
            while (it.hasNext()) {
                zzb(sb, i, str, it.next());
            }
            return;
        }
        if (obj instanceof Map) {
            Iterator it2 = ((Map) obj).entrySet().iterator();
            while (it2.hasNext()) {
                zzb(sb, i, str, (Map.Entry) it2.next());
            }
            return;
        }
        sb.append('\n');
        zzc(i, sb);
        if (!str.isEmpty()) {
            StringBuilder sb2 = new StringBuilder();
            sb2.append(Character.toLowerCase(str.charAt(0)));
            for (int i2 = 1; i2 < str.length(); i2++) {
                char cCharAt = str.charAt(i2);
                if (Character.isUpperCase(cCharAt)) {
                    sb2.append("_");
                }
                sb2.append(Character.toLowerCase(cCharAt));
            }
            str = sb2.toString();
        }
        sb.append(str);
        if (obj instanceof String) {
            sb.append(": \"");
            sb.append(zzfk.zza(new zzbz(((String) obj).getBytes(zzdl.zzb))));
            sb.append('\"');
            return;
        }
        if (obj instanceof zzcc) {
            sb.append(": \"");
            sb.append(zzfk.zza((zzcc) obj));
            sb.append('\"');
            return;
        }
        if (obj instanceof zzdd) {
            sb.append(" {");
            zzd((zzdd) obj, sb, i + 2);
            sb.append(SignParameters.NEW_LINE);
            zzc(i, sb);
            sb.append(l.d);
            return;
        }
        if (!(obj instanceof Map.Entry)) {
            sb.append(": ");
            sb.append(obj);
            return;
        }
        int i3 = i + 2;
        sb.append(" {");
        Map.Entry entry = (Map.Entry) obj;
        zzb(sb, i3, a0.KEY_RES_9_KEY, entry.getKey());
        zzb(sb, i3, b.d, entry.getValue());
        sb.append(SignParameters.NEW_LINE);
        zzc(i, sb);
        sb.append(l.d);
    }

    private static void zzc(int i, StringBuilder sb) {
        while (i > 0) {
            int i2 = 80;
            if (i <= 80) {
                i2 = i;
            }
            sb.append(zza, 0, i2);
            i -= i2;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:101:0x0203  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private static void zzd(zzek zzekVar, StringBuilder sb, int i) throws SecurityException {
        int i2;
        boolean zEquals;
        Method method;
        Method method2;
        HashSet hashSet = new HashSet();
        HashMap map = new HashMap();
        TreeMap treeMap = new TreeMap();
        Method[] declaredMethods = zzekVar.getClass().getDeclaredMethods();
        int length = declaredMethods.length;
        int i3 = 0;
        while (true) {
            i2 = 3;
            if (i3 >= length) {
                break;
            }
            Method method3 = declaredMethods[i3];
            if (!Modifier.isStatic(method3.getModifiers()) && method3.getName().length() >= 3) {
                if (method3.getName().startsWith("set")) {
                    hashSet.add(method3.getName());
                } else if (Modifier.isPublic(method3.getModifiers()) && method3.getParameterTypes().length == 0) {
                    if (method3.getName().startsWith("has")) {
                        map.put(method3.getName(), method3);
                    } else if (method3.getName().startsWith("get")) {
                        treeMap.put(method3.getName(), method3);
                    }
                }
            }
            i3++;
        }
        for (Map.Entry entry : treeMap.entrySet()) {
            String strSubstring = ((String) entry.getKey()).substring(i2);
            if (strSubstring.endsWith("List") && !strSubstring.endsWith("OrBuilderList") && !strSubstring.equals("List") && (method2 = (Method) entry.getValue()) != null && method2.getReturnType().equals(List.class)) {
                zzb(sb, i, strSubstring.substring(0, strSubstring.length() - 4), zzdd.zzp(method2, zzekVar, new Object[0]));
            } else if (strSubstring.endsWith("Map") && !strSubstring.equals("Map") && (method = (Method) entry.getValue()) != null && method.getReturnType().equals(Map.class) && !method.isAnnotationPresent(Deprecated.class) && Modifier.isPublic(method.getModifiers())) {
                zzb(sb, i, strSubstring.substring(0, strSubstring.length() - 3), zzdd.zzp(method, zzekVar, new Object[0]));
            } else if (hashSet.contains("set".concat(String.valueOf(strSubstring))) && (!strSubstring.endsWith("Bytes") || !treeMap.containsKey("get".concat(String.valueOf(strSubstring.substring(0, strSubstring.length() - 5)))))) {
                Method method4 = (Method) entry.getValue();
                Method method5 = (Method) map.get("has".concat(String.valueOf(strSubstring)));
                if (method4 != null) {
                    Object objZzp = zzdd.zzp(method4, zzekVar, new Object[0]);
                    if (method5 == null) {
                        if (objZzp instanceof Boolean) {
                            if (((Boolean) objZzp).booleanValue()) {
                                zzb(sb, i, strSubstring, objZzp);
                            }
                        } else if (objZzp instanceof Integer) {
                            if (((Integer) objZzp).intValue() != 0) {
                            }
                        } else if (objZzp instanceof Float) {
                            if (Float.floatToRawIntBits(((Float) objZzp).floatValue()) != 0) {
                            }
                        } else if (!(objZzp instanceof Double)) {
                            if (objZzp instanceof String) {
                                zEquals = objZzp.equals("");
                            } else if (objZzp instanceof zzcc) {
                                zEquals = objZzp.equals(zzcc.zzb);
                            } else if (objZzp instanceof zzek) {
                                if (objZzp != ((zzek) objZzp).zzf()) {
                                }
                            } else if (!(objZzp instanceof Enum) || ((Enum) objZzp).ordinal() != 0) {
                            }
                            if (!zEquals) {
                            }
                        } else if (Double.doubleToRawLongBits(((Double) objZzp).doubleValue()) != 0) {
                        }
                    } else if (((Boolean) zzdd.zzp(method5, zzekVar, new Object[0])).booleanValue()) {
                    }
                }
            }
            i2 = 3;
        }
        if (zzekVar instanceof zzda) {
            zzcu zzcuVar = ((zzda) zzekVar).zzb;
            throw null;
        }
        zzfn zzfnVar = ((zzdd) zzekVar).zzc;
        if (zzfnVar != null) {
            zzfnVar.zzi(sb, i);
        }
    }
}
