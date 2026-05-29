package com.alipay.alipaysecuritysdk.modules.x;

import android.content.Context;
import android.content.SharedPreferences;
import android.content.pm.PackageInfo;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.net.Uri;
import android.text.TextUtils;
import androidx.media3.extractor.text.ttml.TtmlNode;
import com.alibaba.fastjson.JSON;
import com.alipay.alipaysecuritysdk.api.service.MdapService;
import com.alipay.alipaysecuritysdk.api.service.RPCService;
import com.alipay.alipaysecuritysdk.api.service.ServiceManager;
import com.alipay.alipaysecuritysdk.api.service.model.DeviceConfigRequest;
import com.alipay.alipaysecuritysdk.api.service.model.DeviceConfigResult;
import com.alipay.alipaysecuritysdk.api.service.model.DeviceRpcRequest;
import com.alipay.alipaysecuritysdk.api.service.model.DeviceRpcResponse;
import com.alipay.alipaysecuritysdk.common.config.Configuration;
import com.alipay.alipaysecuritysdk.common.config.GlobalConfig;
import com.alipay.alipaysecuritysdk.common.encode.Base64Encode;
import java.io.ByteArrayInputStream;
import java.io.File;
import java.io.UnsupportedEncodingException;
import java.lang.reflect.Method;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.net.URLEncoder;
import java.nio.ByteBuffer;
import java.nio.charset.StandardCharsets;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.security.cert.CertificateFactory;
import java.security.cert.X509Certificate;
import java.text.SimpleDateFormat;
import java.util.Arrays;
import java.util.Calendar;
import java.util.Collection;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;
import javax.crypto.Cipher;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.IvParameterSpec;
import javax.crypto.spec.PBEKeySpec;
import javax.crypto.spec.SecretKeySpec;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: RushTimeTool.java */
/* loaded from: classes.dex */
public class h {
    public static final Object a(String str, Type type) throws Exception {
        List<t1> list = p1.a;
        if (str == null || str.length() == 0) {
            return null;
        }
        String strTrim = str.trim();
        return (strTrim.startsWith("[") && strTrim.endsWith("]")) ? p1.a(new h1(new k1(strTrim)), type) : (strTrim.startsWith("{") && strTrim.endsWith(com.alipay.sdk.m.y.l.d)) ? p1.a(new j1(new k1(strTrim)), type) : p1.a(strTrim, type);
    }

    public static String b(Context context) {
        try {
            return (String) Class.forName("com.ut.device.UTDevice").getMethod("getUtdid", Context.class).invoke(null, context);
        } catch (Exception e) {
            z.a.e("SEC_SDK-apdid", "utdid error.", e);
            return "";
        }
    }

    public static String b(String str) {
        return str == null ? "" : str;
    }

    public static boolean c(Context context, String str) {
        return context.getPackageManager().checkPermission(str, context.getPackageName()) == 0;
    }

    public static boolean d(String str) {
        if (str != null) {
            try {
                int length = str.length();
                if (length != 0) {
                    for (int i = 0; i < length; i++) {
                        if (!Character.isWhitespace(str.charAt(i))) {
                            return false;
                        }
                    }
                }
            } catch (Throwable th) {
                z.a.e("SEC_SDK-tool", th);
            }
        }
        return true;
    }

    public static boolean e(String str) {
        return !d(str);
    }

    public static boolean f(String str) {
        byte[] bytes = str.getBytes();
        int length = bytes.length;
        int i = 0;
        while (true) {
            boolean z = true;
            if (i >= length) {
                return true;
            }
            byte b = bytes[i];
            if ((b < 0 || b > 31) && b < Byte.MAX_VALUE) {
                z = false;
            }
            if (z) {
                return false;
            }
            i++;
        }
    }

    public static String g(String str) {
        try {
            return a(str.getBytes("UTF-8"));
        } catch (Exception e) {
            z.a.e("SEC_SDK-tool", e);
            return null;
        }
    }

    public static String c(String str) {
        return "APSecuritySDKDeepSec" + str;
    }

    public static String c() {
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < 58; i += 4) {
            sb.append("idnjfhncnsfuobcnt847y929o449u474w7j3h22aoddc98euk#%&&)*&^%#".charAt(i));
        }
        return sb.toString();
    }

    public static JSONArray b(List<Map<String, String>> list) throws JSONException {
        JSONArray jSONArray = new JSONArray();
        if (list != null && list.size() > 0) {
            for (int size = list.size() - 1; size >= 0; size--) {
                Map<String, String> map = list.get(size);
                JSONObject jSONObject = new JSONObject();
                for (Map.Entry<String, String> entry : map.entrySet()) {
                    jSONObject.put(entry.getKey(), entry.getValue());
                }
                jSONArray.put(jSONObject);
            }
        }
        return jSONArray;
    }

    public static String d() {
        Context context = b0.b().b;
        if (context == null) {
            return "";
        }
        String str = context.getApplicationContext().getFilesDir() + "/sc_edge";
        File file = new File(str);
        if (!file.exists()) {
            file.mkdirs();
        }
        return new File(str).exists() ? str : "";
    }

    public static boolean c(Context context) {
        NetworkInfo[] allNetworkInfo = ((ConnectivityManager) context.getSystemService("connectivity")).getAllNetworkInfo();
        if (allNetworkInfo == null) {
            return false;
        }
        for (NetworkInfo networkInfo : allNetworkInfo) {
            if (networkInfo != null && networkInfo.isAvailable() && networkInfo.isConnectedOrConnecting()) {
                return true;
            }
        }
        return false;
    }

    public static byte[] b(Context context, String str) {
        byte[] byteArray;
        try {
            if (d(str)) {
                byteArray = null;
            } else {
                try {
                    for (PackageInfo packageInfo : context.getPackageManager().getInstalledPackages(64)) {
                        if (str.equals(packageInfo.packageName)) {
                            byteArray = packageInfo.signatures[0].toByteArray();
                            break;
                        }
                    }
                } catch (Exception e) {
                    z.a.e("SEC_SDK-tool", e);
                }
                byteArray = null;
            }
            if (byteArray == null) {
                return null;
            }
            return ((X509Certificate) CertificateFactory.getInstance("X.509").generateCertificate(new ByteArrayInputStream(byteArray))).getPublicKey().getEncoded();
        } catch (Exception e2) {
            z.a.e("SEC_SDK-tool", e2);
            return null;
        }
    }

    public static boolean c(String str, String str2) {
        if (str == null) {
            return str2 == null;
        }
        return str.equals(str2);
    }

    public static String b() {
        String[] strArr = {"edge_detect_use_dvm", "edge_device_color_native", "edge_device_color_degrade", "edge_vlc_multi_key_switch", "edge_multi_lua_switch", "edge_auto_lua_switch", "edge_lua_async_call", "edge_vlc_op_distinct_call", "edge_lua_uplog", "dtx_service_sdk_switch", "dtx_service_degrade_switch", "edge_cache_enable_new", "edge_lua_collect_atomic_data", "edge_lua_native_switch", "edge_storage_switch", "edge_storage_max_limit", "edge_buleshield_sign_switch", "edge_buleshield_si_pkg_name", "edge_buleshield_si_pkg_hash"};
        HashMap map = new HashMap();
        for (int i = 0; i < 19; i++) {
            String str = strArr[i];
            map.put(str, b(GlobalConfig.getGlobalSwitch(str)));
        }
        return JSON.toJSONString(map);
    }

    public static String b(String str, String str2) {
        if (!d(str) && !d(str2)) {
            try {
                byte[] bArrB = b(a(str), str2.getBytes(), a());
                if (bArrB == null) {
                    return "";
                }
                StringBuffer stringBuffer = new StringBuffer(bArrB.length * 2);
                for (byte b : bArrB) {
                    stringBuffer.append("0123456789ABCDEF".charAt((b >> 4) & 15)).append("0123456789ABCDEF".charAt(b & 15));
                }
                return stringBuffer.toString();
            } catch (Exception e) {
                z.a.e("SEC_SDK-tool", "Encrypt by new method ", e);
            }
        }
        return null;
    }

    public static String a(Object obj) throws Exception {
        List<u1> list = q1.a;
        if (obj == null) {
            return null;
        }
        Object objA = q1.a(obj);
        if (a(objA.getClass())) {
            return j1.b(objA.toString());
        }
        if (Collection.class.isAssignableFrom(objA.getClass())) {
            return new h1((List) objA).toString();
        }
        if (Map.class.isAssignableFrom(objA.getClass())) {
            return new j1((Map) objA).toString();
        }
        throw new IllegalArgumentException("Unsupported Class : " + objA.getClass());
    }

    public static void b(Context context, String str, String str2, String str3) {
        SharedPreferences.Editor editorEdit;
        if (str3 == null || (editorEdit = context.getSharedPreferences(c(str), 0).edit()) == null) {
            return;
        }
        editorEdit.putString(str2, str3);
        try {
            editorEdit.apply();
        } catch (Throwable th) {
            z.a.e("SEC_SDK-apdid", th);
        }
    }

    public static String b(Map<String, String> map) {
        TreeMap treeMap = new TreeMap(new q0());
        treeMap.putAll(map);
        StringBuilder sb = new StringBuilder();
        for (Map.Entry entry : treeMap.entrySet()) {
            sb.append(Uri.encode((String) entry.getKey()));
            sb.append("=");
            sb.append(Uri.encode((String) entry.getValue()));
            if (!((String) entry.getKey()).equals(treeMap.lastKey())) {
                sb.append(com.alipay.sdk.m.w.a.p);
            }
        }
        return sb.toString();
    }

    public static byte[] b(PBEKeySpec pBEKeySpec, byte[] bArr, byte[] bArr2) throws Exception {
        SecretKeySpec secretKeySpec = new SecretKeySpec(SecretKeyFactory.getInstance("PBKDF2WithHmacSHA1").generateSecret(pBEKeySpec).getEncoded(), "AES");
        Cipher cipher = Cipher.getInstance("AES/CBC/PKCS5Padding");
        cipher.init(1, secretKeySpec, new IvParameterSpec(bArr2));
        byte[] salt = pBEKeySpec.getSalt();
        ByteBuffer byteBufferAllocate = ByteBuffer.allocate(salt.length + cipher.getOutputSize(bArr.length));
        byteBufferAllocate.put(salt);
        cipher.doFinal(ByteBuffer.wrap(bArr), byteBufferAllocate);
        return byteBufferAllocate.array();
    }

    public static String a(Map<String, String> map) throws UnsupportedEncodingException {
        StringBuilder sb = new StringBuilder();
        for (Map.Entry<String, String> entry : map.entrySet()) {
            if (entry != null) {
                if (sb.length() > 0) {
                    sb.append(com.alipay.sdk.m.w.a.p);
                }
                if (!TextUtils.isEmpty(entry.getKey()) && !TextUtils.isEmpty(entry.getValue())) {
                    sb.append(URLEncoder.encode(entry.getKey(), StandardCharsets.UTF_8.name()) + "=" + URLEncoder.encode(entry.getValue(), StandardCharsets.UTF_8.name()));
                }
            }
        }
        return sb.toString();
    }

    public static boolean a(Class<?> cls) {
        return cls.isPrimitive() || cls.equals(String.class) || cls.equals(Integer.class) || cls.equals(Long.class) || cls.equals(Double.class) || cls.equals(Float.class) || cls.equals(Boolean.class) || cls.equals(Short.class) || cls.equals(Character.class) || cls.equals(Byte.class) || cls.equals(Void.class);
    }

    public static int a(String str, int i) {
        if (str == null) {
            return i;
        }
        try {
            return Integer.parseInt(str);
        } catch (NumberFormatException unused) {
            return i;
        }
    }

    public static DeviceRpcResponse a(Context context, String str, DeviceRpcRequest deviceRpcRequest) {
        Configuration configuration = GlobalConfig.getConfiguration(str);
        RPCService rPCService = (RPCService) ServiceManager.getService(str, ServiceManager.TYPE_SERVICE_RPC);
        rPCService.initDataReportService(context, configuration.gateway, configuration.headers);
        try {
            DeviceRpcResponse deviceRpcResponseUpdateStaticData = rPCService.updateStaticData(deviceRpcRequest);
            String str2 = "rpc response " + str + " , " + deviceRpcResponseUpdateStaticData.toString();
            return deviceRpcResponseUpdateStaticData;
        } catch (Exception e) {
            z.a.e("SEC_SDK-apdid", "send device data error", e);
            return null;
        }
    }

    public static boolean a(z2 z2Var) {
        try {
            int iIntValue = ((Integer) GlobalConfig.getGlobalSwitch("stee_control_config", TtmlNode.TEXT_EMPHASIS_MARK_OPEN, 0)).intValue();
            String str = "soft-tee get config open " + iIntValue;
            if (iIntValue != 0) {
                return !com.alibaba.fastjson.JSONObject.parseObject(GlobalConfig.getGlobalSwitch("stee_control_config")).getJSONArray("disable_list").contains(Integer.valueOf(z2Var.value));
            }
            return false;
        } catch (Throwable unused) {
            return false;
        }
    }

    public static DeviceConfigResult a(Context context, String str, DeviceConfigRequest deviceConfigRequest) {
        Configuration configuration = GlobalConfig.getConfiguration(str);
        RPCService rPCService = (RPCService) ServiceManager.getService(str, ServiceManager.TYPE_SERVICE_RPC);
        rPCService.initConfigReportService(context, configuration.gateway, configuration.headers);
        try {
            return rPCService.updateSecInfoData(deviceConfigRequest);
        } catch (Exception e) {
            z.a.e("SEC_SDK-config", "send config data error", e);
            return null;
        }
    }

    public static boolean a(List<String> list) {
        SimpleDateFormat simpleDateFormat = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
        simpleDateFormat.setLenient(false);
        int iRandom = (int) (Math.random() * 24.0d * 60.0d * 60.0d);
        try {
            for (String str : list) {
                String str2 = "peakTime " + str;
                if (str != null) {
                    String[] strArrSplit = str.split(com.alipay.sdk.m.w.a.p);
                    if (strArrSplit.length == 2) {
                        Date date = new Date();
                        Date date2 = simpleDateFormat.parse(strArrSplit[0] + " 00:00:00");
                        Date date3 = simpleDateFormat.parse(strArrSplit[1] + " 23:59:59");
                        String str3 = "startTime:" + simpleDateFormat.format(date2) + " -> " + simpleDateFormat.format(date3);
                        Calendar calendar = Calendar.getInstance();
                        calendar.setTime(date3);
                        calendar.add(13, iRandom);
                        Date time = calendar.getTime();
                        String str4 = "delayTime = " + simpleDateFormat.format(time);
                        if (date.after(date2) && date.before(time)) {
                            return true;
                        }
                    }
                }
            }
        } catch (Throwable th) {
            z.a.e("SEC_SDK-tool", "unexpected error happened while judge whether now is in rush hour.", th);
        }
        return false;
    }

    public static void a(String str, String str2, Map<String, String> map) {
        double dIntValue = ((Integer) GlobalConfig.getGlobalSwitch("stee_control_config", "log_limit", 0)).intValue();
        synchronized (a0.class) {
            MdapService mdapService = a0.a;
            try {
                a0.a(x.UC_SOFT_TEE_MONITOR, dIntValue, map, str, str2);
            } catch (Throwable unused) {
            }
        }
    }

    public static String a(byte[] bArr) throws NoSuchAlgorithmException {
        if (bArr == null || bArr.length == 0) {
            return "";
        }
        try {
            MessageDigest messageDigest = MessageDigest.getInstance("SHA1");
            messageDigest.update(bArr);
            byte[] bArrDigest = messageDigest.digest();
            StringBuilder sb = new StringBuilder();
            for (byte b : bArrDigest) {
                sb.append(String.format("%02x", Byte.valueOf(b)));
            }
            return sb.toString();
        } catch (Exception e) {
            z.a.e("SEC_SDK-tool", e);
            return null;
        }
    }

    public static Class<?> a(Type type) {
        if (type instanceof Class) {
            return (Class) type;
        }
        if (type instanceof ParameterizedType) {
            return a(((ParameterizedType) type).getRawType());
        }
        throw new IllegalArgumentException("TODO");
    }

    public static void a(DeviceRpcRequest deviceRpcRequest) {
        String colorInfo = null;
        try {
            colorInfo = b0.b().e.getColorInfo(0, b0.b().c, b(deviceRpcRequest.getDataMap()), null);
        } catch (Exception e) {
            z.a.e("SEC_SDK-apdid", "signRequest error", e);
        }
        deviceRpcRequest.getDataMap().put("bizData", b(colorInfo));
    }

    public static String a(String str, String str2) {
        if (!d(str) && !d(str2)) {
            try {
                PBEKeySpec pBEKeySpecA = a(str);
                int length = str2.length() / 2;
                byte[] bArr = new byte[length];
                for (int i = 0; i < length; i++) {
                    int i2 = i * 2;
                    bArr[i] = Integer.valueOf(str2.substring(i2, i2 + 2), 16).byteValue();
                }
                byte[] bArrA = a(pBEKeySpecA, bArr, a());
                if (bArrA == null) {
                    z.a.e("SEC_SDK-tool", "decrypt data failed, return data is null");
                    return null;
                }
                String str3 = new String(bArrA);
                if (f(str3)) {
                    return str3;
                }
            } catch (Exception e) {
                z.a.e("SEC_SDK-tool", "Decrypt by new method ", e);
            }
        }
        return null;
    }

    public static String a(Context context, String str, String str2, String str3) {
        return context.getSharedPreferences(c(str), 0).getString(str2, str3);
    }

    public static String a(Context context) {
        try {
            return context.getPackageManager().getPackageInfo(context.getPackageName(), 16).versionName;
        } catch (Exception e) {
            z.a.e("SEC_SDK-tool", e);
            return "0.0.0";
        }
    }

    public static PBEKeySpec a(String str) throws Exception {
        Class<?> cls = Class.forName(new String(Base64Encode.decode("amF2YS5zZWN1cml0eS5TZWN1cmVSYW5kb20=")));
        Object objNewInstance = cls.newInstance();
        byte[] bArr = new byte[16];
        Method method = cls.getMethod("nextBytes", bArr.getClass());
        method.setAccessible(true);
        method.invoke(objNewInstance, bArr);
        return new PBEKeySpec(str.toCharArray(), bArr, 10, 128);
    }

    public static byte[] a() {
        try {
            StringBuilder sb = new StringBuilder();
            for (int i = 0; i < 48; i += 2) {
                sb.append("AsAgAtA5A6AdAgABABACADAfAsAdAfAsAgAaAgA3A5A6=8=0".charAt(i));
            }
            return Base64Encode.decode(sb.toString());
        } catch (Exception e) {
            z.a.e("SEC_SDK-tool", e);
            return null;
        }
    }

    public static Map<String, ?> a(Context context, String str) {
        try {
            return context.getSharedPreferences(str, 0).getAll();
        } catch (Exception e) {
            z.a.e("SEC_SDK-store", e);
            return null;
        }
    }

    public static byte[] a(PBEKeySpec pBEKeySpec, byte[] bArr, byte[] bArr2) throws Exception {
        if (bArr.length <= 16) {
            return null;
        }
        SecretKeySpec secretKeySpec = new SecretKeySpec(SecretKeyFactory.getInstance("PBKDF2WithHmacSHA1").generateSecret(new PBEKeySpec(pBEKeySpec.getPassword(), Arrays.copyOf(bArr, 16), 10, 128)).getEncoded(), "AES");
        Cipher cipher = Cipher.getInstance("AES/CBC/PKCS5Padding");
        cipher.init(2, secretKeySpec, new IvParameterSpec(bArr2));
        return cipher.doFinal(bArr, 16, bArr.length - 16);
    }

    public static String a(Map<String, String> map, String str) {
        String str2;
        return (map == null || (str2 = map.get(str)) == null) ? "" : str2;
    }
}
