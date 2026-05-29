package com.alipay.alipaysecuritysdk.modules.x;

import com.alipay.alipaysecuritysdk.common.config.Constant;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: PackHookPlugin.java */
/* loaded from: classes.dex */
public class a {
    public int a;
    public Map<String, List<String>> b = new HashMap();

    public a(int i) {
        this.a = 0;
        this.a = i;
    }

    public void a(String str, String str2) {
        if (this.b.containsKey(str)) {
            if (this.b.get(str).contains(str2)) {
                return;
            }
            this.b.get(str).add(str2);
        } else {
            ArrayList arrayList = new ArrayList();
            arrayList.add(str2);
            this.b.put(str, arrayList);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x007a A[Catch: JSONException -> 0x00fb, TryCatch #2 {JSONException -> 0x00fb, blocks: (B:8:0x0037, B:21:0x006d, B:23:0x007a, B:25:0x0080, B:27:0x008b, B:41:0x00d0, B:43:0x00d6, B:11:0x003f), top: B:55:0x0037 }] */
    /* JADX WARN: Removed duplicated region for block: B:24:0x007f  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x008b A[Catch: JSONException -> 0x00fb, TRY_LEAVE, TryCatch #2 {JSONException -> 0x00fb, blocks: (B:8:0x0037, B:21:0x006d, B:23:0x007a, B:25:0x0080, B:27:0x008b, B:41:0x00d0, B:43:0x00d6, B:11:0x003f), top: B:55:0x0037 }] */
    /* JADX WARN: Removed duplicated region for block: B:40:0x00cf  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x0094 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public JSONArray a() throws JSONException, NoSuchAlgorithmException, IOException {
        byte[] byteArray;
        String string;
        if (this.b.isEmpty()) {
            return null;
        }
        JSONArray jSONArray = new JSONArray();
        for (String str : this.b.keySet()) {
            JSONObject jSONObject = new JSONObject();
            JSONArray jSONArray2 = new JSONArray((Collection) this.b.get(str));
            try {
                if (!h.d(str) && new File(str).exists()) {
                    try {
                        FileInputStream fileInputStream = new FileInputStream(str);
                        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                        byte[] bArr = new byte[10240];
                        while (true) {
                            int i = fileInputStream.read(bArr);
                            if (i == -1) {
                                break;
                            }
                            byteArrayOutputStream.write(bArr, 0, i);
                        }
                        fileInputStream.close();
                        byteArray = byteArrayOutputStream.toByteArray();
                    } catch (Exception unused) {
                    }
                    File file = new File(str);
                    long length = !file.exists() ? file.length() : 0L;
                    File file2 = new File(str);
                    long jLastModified = file2.exists() ? file2.lastModified() / 1000 : 0L;
                    if (byteArray == null) {
                        if (byteArray.length != 0) {
                            MessageDigest messageDigest = MessageDigest.getInstance("MD5");
                            messageDigest.update(byteArray);
                            byte[] bArrDigest = messageDigest.digest();
                            StringBuilder sb = new StringBuilder();
                            for (int i2 = 0; i2 < 16; i2++) {
                                sb.append(String.format("%02x", Byte.valueOf(bArrDigest[i2])));
                            }
                            string = sb.toString();
                            String strA = h.a(byteArray);
                            jSONObject.put("kind", this.a);
                            jSONObject.put("plugin", str);
                            jSONObject.put("function", jSONArray2);
                            jSONObject.put(Constant.IN_KEY_FACE_MD5, string);
                            jSONObject.put("sha1", strA);
                            jSONObject.put("size", length);
                            jSONObject.put("mtime", jLastModified);
                        } else {
                            string = null;
                            String strA2 = h.a(byteArray);
                            jSONObject.put("kind", this.a);
                            jSONObject.put("plugin", str);
                            jSONObject.put("function", jSONArray2);
                            jSONObject.put(Constant.IN_KEY_FACE_MD5, string);
                            jSONObject.put("sha1", strA2);
                            jSONObject.put("size", length);
                            jSONObject.put("mtime", jLastModified);
                        }
                    } else {
                        string = null;
                        String strA22 = h.a(byteArray);
                        jSONObject.put("kind", this.a);
                        jSONObject.put("plugin", str);
                        jSONObject.put("function", jSONArray2);
                        jSONObject.put(Constant.IN_KEY_FACE_MD5, string);
                        jSONObject.put("sha1", strA22);
                        jSONObject.put("size", length);
                        jSONObject.put("mtime", jLastModified);
                    }
                } else {
                    byteArray = null;
                    File file3 = new File(str);
                    if (!file3.exists()) {
                    }
                    File file22 = new File(str);
                    if (file22.exists()) {
                    }
                    if (byteArray == null) {
                    }
                }
            } catch (JSONException unused2) {
            }
            jSONArray.put(jSONObject);
        }
        return jSONArray;
    }
}
