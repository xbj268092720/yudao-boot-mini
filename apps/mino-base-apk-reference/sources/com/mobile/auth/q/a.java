package com.mobile.auth.q;

import android.content.Context;
import android.os.Handler;
import android.text.TextUtils;
import com.mobile.auth.gatewayauth.ExceptionProcessor;
import com.mobile.auth.l.h;
import com.mobile.auth.l.n;
import com.mobile.auth.l.q;
import io.rong.push.common.PushConst;
import java.lang.reflect.Field;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes2.dex */
public class a {
    private static volatile a b;
    private com.mobile.auth.e.a a;
    private Context c;
    private com.mobile.auth.e.c d;
    private com.cmic.sso.sdk.a e;
    private String f = "";
    private Handler g;
    private String h;
    private String i;

    /* renamed from: com.mobile.auth.q.a$a, reason: collision with other inner class name */
    private class RunnableC0080a implements Runnable {
        private com.cmic.sso.sdk.a b;
        private volatile boolean c = false;

        RunnableC0080a(com.cmic.sso.sdk.a aVar) {
            this.b = aVar;
        }

        private synchronized boolean a() {
            boolean z;
            try {
                z = this.c;
                this.c = true;
            } catch (Throwable th) {
                try {
                    ExceptionProcessor.processException(th);
                    return false;
                } catch (Throwable th2) {
                    ExceptionProcessor.processException(th2);
                    return false;
                }
            }
            return !z;
        }

        static /* synthetic */ boolean a(RunnableC0080a runnableC0080a) {
            try {
                return runnableC0080a.a();
            } catch (Throwable th) {
                try {
                    ExceptionProcessor.processException(th);
                    return false;
                } catch (Throwable th2) {
                    ExceptionProcessor.processException(th2);
                    return false;
                }
            }
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                if (a()) {
                    JSONObject jSONObject = new JSONObject();
                    try {
                        jSONObject.put(PushConst.RESULT_CODE, "200023");
                        jSONObject.put("resultString", "登录超时");
                    } catch (JSONException e) {
                        e.printStackTrace();
                    }
                    a.a(a.this).a("200023", "登录超时", this.b, jSONObject);
                }
            } catch (Throwable th) {
                try {
                    ExceptionProcessor.processException(th);
                } catch (Throwable th2) {
                    ExceptionProcessor.processException(th2);
                }
            }
        }
    }

    public a(Context context) {
        this.a = com.mobile.auth.e.a.a(context);
        this.c = context.getApplicationContext();
        this.g = new Handler(this.c.getMainLooper());
    }

    static /* synthetic */ com.mobile.auth.e.a a(a aVar) {
        try {
            return aVar.a;
        } catch (Throwable th) {
            try {
                ExceptionProcessor.processException(th);
                return null;
            } catch (Throwable th2) {
                ExceptionProcessor.processException(th2);
                return null;
            }
        }
    }

    public static a a(Context context) {
        try {
            if (b == null) {
                synchronized (a.class) {
                    if (b == null) {
                        b = new a(context);
                    }
                }
            }
            return b;
        } catch (Throwable th) {
            try {
                ExceptionProcessor.processException(th);
                return null;
            } catch (Throwable th2) {
                ExceptionProcessor.processException(th2);
                return null;
            }
        }
    }

    static /* synthetic */ String a(a aVar, String str) {
        try {
            aVar.f = str;
            return str;
        } catch (Throwable th) {
            try {
                ExceptionProcessor.processException(th);
                return null;
            } catch (Throwable th2) {
                ExceptionProcessor.processException(th2);
                return null;
            }
        }
    }

    private void a(com.mobile.auth.e.c cVar, com.cmic.sso.sdk.a aVar, com.mobile.auth.e.d dVar) {
        Method declaredMethod = null;
        try {
            try {
                try {
                    try {
                        declaredMethod = com.mobile.auth.e.c.class.getDeclaredMethod("a", com.cmic.sso.sdk.a.class, com.mobile.auth.e.d.class);
                        declaredMethod.setAccessible(true);
                        declaredMethod.invoke(cVar, aVar, dVar);
                    } catch (Throwable th) {
                        declaredMethod.setAccessible(false);
                        throw th;
                    }
                } catch (IllegalAccessException e) {
                    e.printStackTrace();
                }
            } catch (NoSuchMethodException e2) {
                e2.printStackTrace();
            } catch (InvocationTargetException e3) {
                e3.printStackTrace();
            }
            declaredMethod.setAccessible(false);
        } catch (Throwable th2) {
            try {
                ExceptionProcessor.processException(th2);
            } catch (Throwable th3) {
                ExceptionProcessor.processException(th3);
            }
        }
    }

    static /* synthetic */ void a(a aVar, String str, com.cmic.sso.sdk.a aVar2, c cVar) {
        try {
            aVar.a(str, aVar2, cVar);
        } catch (Throwable th) {
            try {
                ExceptionProcessor.processException(th);
            } catch (Throwable th2) {
                ExceptionProcessor.processException(th2);
            }
        }
    }

    private void a(String str, com.cmic.sso.sdk.a aVar, final c cVar) {
        try {
            final RunnableC0080a runnableC0080a = new RunnableC0080a(aVar);
            this.g.postDelayed(runnableC0080a, b());
            aVar.b("authTypeInput", str);
            a(e(), aVar, new com.mobile.auth.e.d() { // from class: com.mobile.auth.q.a.3
                @Override // com.mobile.auth.e.d
                public void a(String str2, String str3, com.cmic.sso.sdk.a aVar2, JSONObject jSONObject) {
                    try {
                        if (RunnableC0080a.a(runnableC0080a)) {
                            a.f(a.this).removeCallbacks(runnableC0080a);
                            cVar.a().put("securityphone", aVar2.b("securityphone", ""));
                            if (1 != aVar2.c("logintype") || !"显示登录取号成功".equals(str3) || com.mobile.auth.l.e.a(aVar2.b("traceId"))) {
                                a.a(a.this).a(str2, str3, aVar2, jSONObject);
                                return;
                            }
                            String strB = aVar2.b("traceId");
                            a.a(a.this, strB);
                            com.mobile.auth.l.e.a(strB, aVar2);
                            JSONObject jSONObject2 = new JSONObject();
                            try {
                                jSONObject2.put(PushConst.RESULT_CODE, str2);
                                jSONObject2.put("authType", aVar2.b("authType", ""));
                                jSONObject2.put("authTypeDes", aVar2.b("authTypeDes", ""));
                                jSONObject2.put("openId", aVar2.b("openId", ""));
                                jSONObject2.put("token", aVar2.b("token", ""));
                                jSONObject2.put("traceId", aVar2.b("traceId", ""));
                            } catch (JSONException e) {
                                e.printStackTrace();
                            }
                            com.mobile.auth.e.b bVarC = com.mobile.auth.l.e.c(strB);
                            if (bVarC != null) {
                                bVarC.a(aVar2.c("SDKRequestCode"), jSONObject2);
                            }
                        }
                    } catch (Throwable th) {
                        try {
                            ExceptionProcessor.processException(th);
                        } catch (Throwable th2) {
                            ExceptionProcessor.processException(th2);
                        }
                    }
                }
            });
        } catch (Throwable th) {
            try {
                ExceptionProcessor.processException(th);
            } catch (Throwable th2) {
                ExceptionProcessor.processException(th2);
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x005f A[Catch: all -> 0x006a, PHI: r2
  0x005f: PHI (r2v4 java.lang.reflect.Method) = (r2v2 java.lang.reflect.Method), (r2v3 java.lang.reflect.Method), (r2v5 java.lang.reflect.Method) binds: [B:15:0x005d, B:20:0x0067, B:12:0x0058] A[DONT_GENERATE, DONT_INLINE], TRY_ENTER, TRY_LEAVE, TryCatch #3 {all -> 0x006a, blocks: (B:5:0x004c, B:26:0x006f, B:27:0x0072, B:16:0x005f, B:3:0x0002, B:10:0x0053, B:14:0x005a, B:19:0x0064), top: B:37:0x0002, inners: #0 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private boolean a(com.mobile.auth.e.a aVar, com.cmic.sso.sdk.a aVar2, String str, String str2, String str3, int i, com.mobile.auth.e.b bVar) {
        Method declaredMethod = null;
        try {
            try {
                try {
                    try {
                        try {
                            declaredMethod = com.mobile.auth.e.e.class.getDeclaredMethod("a", com.cmic.sso.sdk.a.class, String.class, String.class, String.class, Integer.TYPE, com.mobile.auth.e.b.class);
                            declaredMethod.setAccessible(true);
                            boolean zBooleanValue = ((Boolean) declaredMethod.invoke(aVar, aVar2, str, str2, str3, Integer.valueOf(i), bVar)).booleanValue();
                            if (declaredMethod != null) {
                                declaredMethod.setAccessible(false);
                            }
                            return zBooleanValue;
                        } catch (Throwable th) {
                            if (declaredMethod != null) {
                                declaredMethod.setAccessible(false);
                            }
                            throw th;
                        }
                    } catch (InvocationTargetException e) {
                        e.printStackTrace();
                        if (declaredMethod != null) {
                            declaredMethod.setAccessible(false);
                        }
                        return false;
                    }
                } catch (NoSuchMethodException e2) {
                    e2.printStackTrace();
                    if (declaredMethod != null) {
                        declaredMethod.setAccessible(false);
                    }
                    return false;
                }
            } catch (IllegalAccessException e3) {
                e3.printStackTrace();
                if (declaredMethod != null) {
                }
                return false;
            }
        } catch (Throwable th2) {
            try {
                ExceptionProcessor.processException(th2);
                return false;
            } catch (Throwable th3) {
                ExceptionProcessor.processException(th3);
                return false;
            }
        }
    }

    static /* synthetic */ boolean a(a aVar, com.mobile.auth.e.a aVar2, com.cmic.sso.sdk.a aVar3, String str, String str2, String str3, int i, com.mobile.auth.e.b bVar) {
        try {
            return aVar.a(aVar2, aVar3, str, str2, str3, i, bVar);
        } catch (Throwable th) {
            try {
                ExceptionProcessor.processException(th);
                return false;
            } catch (Throwable th2) {
                ExceptionProcessor.processException(th2);
                return false;
            }
        }
    }

    static /* synthetic */ com.cmic.sso.sdk.a b(a aVar) {
        try {
            return aVar.e;
        } catch (Throwable th) {
            try {
                ExceptionProcessor.processException(th);
                return null;
            } catch (Throwable th2) {
                ExceptionProcessor.processException(th2);
                return null;
            }
        }
    }

    static /* synthetic */ String c(a aVar) {
        try {
            return aVar.h;
        } catch (Throwable th) {
            try {
                ExceptionProcessor.processException(th);
                return null;
            } catch (Throwable th2) {
                ExceptionProcessor.processException(th2);
                return null;
            }
        }
    }

    static /* synthetic */ String d(a aVar) {
        try {
            return aVar.i;
        } catch (Throwable th) {
            try {
                ExceptionProcessor.processException(th);
                return null;
            } catch (Throwable th2) {
                ExceptionProcessor.processException(th2);
                return null;
            }
        }
    }

    static /* synthetic */ Context e(a aVar) {
        try {
            return aVar.c;
        } catch (Throwable th) {
            try {
                ExceptionProcessor.processException(th);
                return null;
            } catch (Throwable th2) {
                ExceptionProcessor.processException(th2);
                return null;
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x001e A[Catch: all -> 0x0043, PHI: r2
  0x001e: PHI (r2v8 java.lang.reflect.Field) = (r2v5 java.lang.reflect.Field), (r2v6 java.lang.reflect.Field), (r2v10 java.lang.reflect.Field) binds: [B:26:0x0036, B:22:0x0030, B:9:0x001c] A[DONT_GENERATE, DONT_INLINE], TRY_ENTER, TRY_LEAVE, TryCatch #0 {all -> 0x0043, blocks: (B:3:0x0001, B:10:0x001e, B:30:0x003c, B:31:0x003f, B:32:0x0040), top: B:40:0x0001 }] */
    /* JADX WARN: Removed duplicated region for block: B:30:0x003c A[Catch: all -> 0x0043, TRY_ENTER, TryCatch #0 {all -> 0x0043, blocks: (B:3:0x0001, B:10:0x001e, B:30:0x003c, B:31:0x003f, B:32:0x0040), top: B:40:0x0001 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private com.mobile.auth.e.c e() {
        Field declaredField;
        try {
            if (this.d == null) {
                try {
                    try {
                        declaredField = com.mobile.auth.e.e.class.getDeclaredField("a");
                        try {
                            declaredField.setAccessible(true);
                            this.d = (com.mobile.auth.e.c) declaredField.get(this.a);
                        } catch (IllegalAccessException e) {
                            e = e;
                            e.printStackTrace();
                            if (declaredField != null) {
                                declaredField.setAccessible(false);
                            }
                            return this.d;
                        } catch (NoSuchFieldException e2) {
                            e = e2;
                            e.printStackTrace();
                            if (declaredField != null) {
                            }
                            return this.d;
                        }
                    } catch (Throwable th) {
                        th = th;
                        if (declaredField != null) {
                            declaredField.setAccessible(false);
                        }
                        throw th;
                    }
                } catch (IllegalAccessException e3) {
                    e = e3;
                    declaredField = null;
                } catch (NoSuchFieldException e4) {
                    e = e4;
                    declaredField = null;
                } catch (Throwable th2) {
                    th = th2;
                    declaredField = null;
                    if (declaredField != null) {
                    }
                    throw th;
                }
                if (declaredField != null) {
                    declaredField.setAccessible(false);
                }
            }
            return this.d;
        } catch (Throwable th3) {
            try {
                ExceptionProcessor.processException(th3);
                return null;
            } catch (Throwable th4) {
                ExceptionProcessor.processException(th4);
                return null;
            }
        }
    }

    static /* synthetic */ Handler f(a aVar) {
        try {
            return aVar.g;
        } catch (Throwable th) {
            try {
                ExceptionProcessor.processException(th);
                return null;
            } catch (Throwable th2) {
                ExceptionProcessor.processException(th2);
                return null;
            }
        }
    }

    public void a() {
        try {
            this.a.a();
        } catch (Throwable th) {
            try {
                ExceptionProcessor.processException(th);
            } catch (Throwable th2) {
                ExceptionProcessor.processException(th2);
            }
        }
    }

    public void a(long j) {
        try {
            this.a.a(j);
        } catch (Throwable th) {
            try {
                ExceptionProcessor.processException(th);
            } catch (Throwable th2) {
                ExceptionProcessor.processException(th2);
            }
        }
    }

    public void a(com.mobile.auth.e.b bVar) {
        try {
            final c cVar = new c(bVar);
            this.e = new com.cmic.sso.sdk.a(64);
            String strC = q.c();
            this.e.a(new com.cmic.sso.sdk.d.b());
            this.e.a("traceId", strC);
            com.mobile.auth.l.c.a("traceId", strC);
            com.mobile.auth.l.e.a(strC, cVar);
            this.e.a("SDKRequestCode", -1);
            n.a(new n.a(this.c, this.e) { // from class: com.mobile.auth.q.a.1
                @Override // com.mobile.auth.l.n.a
                protected void a() {
                    try {
                        a aVar = a.this;
                        if (a.a(aVar, a.a(aVar), a.b(a.this), a.c(a.this), a.d(a.this), "preGetMobile", 3, cVar)) {
                            a.a(a.this, String.valueOf(3), a.b(a.this), cVar);
                        }
                    } catch (Throwable th) {
                        try {
                            ExceptionProcessor.processException(th);
                        } catch (Throwable th2) {
                            ExceptionProcessor.processException(th2);
                        }
                    }
                }
            });
        } catch (Throwable th) {
            try {
                ExceptionProcessor.processException(th);
            } catch (Throwable th2) {
                ExceptionProcessor.processException(th2);
            }
        }
    }

    public void a(String str) {
        try {
            this.h = str;
        } catch (Throwable th) {
            try {
                ExceptionProcessor.processException(th);
            } catch (Throwable th2) {
                ExceptionProcessor.processException(th2);
            }
        }
    }

    public long b() {
        try {
            return this.a.b();
        } catch (Throwable th) {
            try {
                ExceptionProcessor.processException(th);
                return -1L;
            } catch (Throwable th2) {
                ExceptionProcessor.processException(th2);
                return -1L;
            }
        }
    }

    public void b(com.mobile.auth.e.b bVar) {
        try {
            this.a.a(this.h, this.i, new c(bVar));
        } catch (Throwable th) {
            try {
                ExceptionProcessor.processException(th);
            } catch (Throwable th2) {
                ExceptionProcessor.processException(th2);
            }
        }
    }

    public void b(String str) {
        try {
            this.i = str;
        } catch (Throwable th) {
            try {
                ExceptionProcessor.processException(th);
            } catch (Throwable th2) {
                ExceptionProcessor.processException(th2);
            }
        }
    }

    public void c() {
        try {
            this.a.c();
        } catch (Throwable th) {
            try {
                ExceptionProcessor.processException(th);
            } catch (Throwable th2) {
                ExceptionProcessor.processException(th2);
            }
        }
    }

    public void c(com.mobile.auth.e.b bVar) {
        try {
            final c cVar = new c(bVar);
            this.e = new com.cmic.sso.sdk.a(64);
            String strC = q.c();
            this.e.a(new com.cmic.sso.sdk.d.b());
            this.e.a("traceId", strC);
            com.mobile.auth.l.c.a("traceId", strC);
            com.mobile.auth.l.e.a(strC, cVar);
            this.e.a("SDKRequestCode", -1);
            n.a(new n.a(this.c, this.e) { // from class: com.mobile.auth.q.a.2
                @Override // com.mobile.auth.l.n.a
                protected void a() {
                    try {
                        a aVar = a.this;
                        if (a.a(aVar, a.a(aVar), a.b(a.this), a.c(a.this), a.d(a.this), "loginAuth", 1, cVar)) {
                            String strA = h.a(a.e(a.this));
                            if (!TextUtils.isEmpty(strA)) {
                                a.b(a.this).a("phonescrip", strA);
                            }
                            h.a(true, false);
                            a.a(a.this, String.valueOf(3), a.b(a.this), cVar);
                        }
                    } catch (Throwable th) {
                        try {
                            ExceptionProcessor.processException(th);
                        } catch (Throwable th2) {
                            ExceptionProcessor.processException(th2);
                        }
                    }
                }
            });
        } catch (Throwable th) {
            try {
                ExceptionProcessor.processException(th);
            } catch (Throwable th2) {
                ExceptionProcessor.processException(th2);
            }
        }
    }

    public String d() {
        try {
            return this.h;
        } catch (Throwable th) {
            try {
                ExceptionProcessor.processException(th);
                return null;
            } catch (Throwable th2) {
                ExceptionProcessor.processException(th2);
                return null;
            }
        }
    }
}
