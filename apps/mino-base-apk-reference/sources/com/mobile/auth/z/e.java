package com.mobile.auth.z;

import android.content.Context;
import com.alipay.alipaysecuritysdk.common.config.Constant;
import com.mobile.auth.gatewayauth.ExceptionProcessor;
import io.rong.push.common.PushConst;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import org.json.JSONObject;

/* loaded from: classes2.dex */
public class e {
    private static volatile e b;
    public Context a;
    private ExecutorService c = Executors.newSingleThreadExecutor();

    private e() {
    }

    public static e a() {
        try {
            if (b == null) {
                synchronized (e.class) {
                    if (b == null) {
                        b = new e();
                    }
                }
            }
            return b;
        } catch (Throwable th) {
            ExceptionProcessor.processException(th);
            return null;
        }
    }

    public static String a(Context context, String str, String str2) {
        try {
            return f.a(context, str, str2);
        } catch (Throwable th) {
            ExceptionProcessor.processException(th);
            return null;
        }
    }

    public static void a(int i, d dVar, String str) {
        try {
            t.e("type:" + i + "\nmsg:" + str);
            try {
                JSONObject jSONObject = new JSONObject();
                jSONObject.put(PushConst.RESULT_CODE, 1);
                jSONObject.put("resultMsg", str);
                jSONObject.put("resultData", "");
                jSONObject.put("seq", "");
                dVar.onResult(jSONObject.toString());
            } catch (Exception unused) {
                t.b();
            }
        } catch (Throwable th) {
            ExceptionProcessor.processException(th);
        }
    }

    public static void a(boolean z) {
        try {
            t.a(z);
        } catch (Throwable th) {
            ExceptionProcessor.processException(th);
        }
    }

    public static boolean a(Context context) {
        try {
            if (g.a(context)) {
                if (g.c(context)) {
                    return true;
                }
            }
            return false;
        } catch (Throwable th) {
            ExceptionProcessor.processException(th);
            return false;
        }
    }

    public static boolean a(Context context, String str, String str2, String str3) {
        try {
            return f.a(context, str, str2, str3);
        } catch (Throwable th) {
            ExceptionProcessor.processException(th);
            return false;
        }
    }

    public static String b() {
        try {
            return p.b();
        } catch (Throwable th) {
            ExceptionProcessor.processException(th);
            return null;
        }
    }

    public static void b(Context context) {
        try {
            g.b(context);
        } catch (Throwable th) {
            ExceptionProcessor.processException(th);
        }
    }

    public static boolean b(String str) {
        try {
            if (str.equalsIgnoreCase("ali.wosms.cn") || str.equalsIgnoreCase("m.zzx.cnklog.com") || str.equalsIgnoreCase("msv6.wosms.cn") || str.equalsIgnoreCase("test.wosms.cn")) {
                p.c = str;
                return true;
            }
            p.c = "msv6.wosms.cn";
            return false;
        } catch (Throwable th) {
            ExceptionProcessor.processException(th);
            return false;
        }
    }

    public static String c() {
        return "phoneinfo";
    }

    public static void c(Context context) {
        try {
            g.d(context);
        } catch (Throwable th) {
            ExceptionProcessor.processException(th);
        }
    }

    public static String d() {
        try {
            String str = p.c;
            if (((str == null || str.length() == 0 || str.trim().length() == 0 || "null".equals(str)) ? Boolean.TRUE : Boolean.FALSE).booleanValue()) {
                p.c = "msv6.wosms.cn";
            }
            return p.c;
        } catch (Throwable th) {
            ExceptionProcessor.processException(th);
            return null;
        }
    }

    public static boolean d(Context context) {
        try {
            int iB = v.b(context);
            return iB == 0 || iB == 1;
        } catch (Throwable th) {
            ExceptionProcessor.processException(th);
            return false;
        }
    }

    public static String e() {
        return "auth.wosms.cn";
    }

    public static void e(Context context) {
        try {
            f.a(context);
        } catch (Throwable th) {
            ExceptionProcessor.processException(th);
        }
    }

    public static void f() {
        try {
            n.a = false;
            n.b = false;
        } catch (Throwable th) {
            ExceptionProcessor.processException(th);
        }
    }

    public static void g() {
        try {
            q.a().b();
        } catch (Throwable th) {
            ExceptionProcessor.processException(th);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:27:0x0054  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final String a(String str) {
        char c;
        try {
            if (this.a == null) {
                return "sdk 未初始化, context 为空";
            }
            try {
                String lowerCase = str.toLowerCase();
                switch (lowerCase.hashCode()) {
                    case -903629273:
                        if (!lowerCase.equals("sha256")) {
                            c = 65535;
                            break;
                        } else {
                            c = 4;
                            break;
                        }
                    case 107902:
                        if (lowerCase.equals(Constant.IN_KEY_FACE_MD5)) {
                            c = 2;
                            break;
                        }
                        break;
                    case 3528965:
                        if (lowerCase.equals("sha1")) {
                            c = 3;
                            break;
                        }
                        break;
                    case 93029116:
                        if (lowerCase.equals("appid")) {
                            c = 0;
                            break;
                        }
                        break;
                    case 667683678:
                        if (lowerCase.equals("sdkversion")) {
                            c = 5;
                            break;
                        }
                        break;
                    case 909712337:
                        if (lowerCase.equals("packagename")) {
                            c = 1;
                            break;
                        }
                        break;
                    default:
                        c = 65535;
                        break;
                }
                if (c == 0) {
                    return u.c();
                }
                if (c == 1) {
                    return this.a.getApplicationContext().getPackageName();
                }
                if (c == 2 || c == 3 || c == 4) {
                    Context context = this.a;
                    return v.a(context, context.getPackageName(), str.toLowerCase());
                }
                if (c == 5) {
                    return p.b();
                }
                throw new Exception("no info");
            } catch (Exception e) {
                return "no info:" + e.toString();
            }
        } catch (Throwable th) {
            ExceptionProcessor.processException(th);
            return null;
        }
    }
}
