package com.mobile.auth.gatewayauth.manager;

import android.text.TextUtils;
import android.util.LruCache;
import com.ali.security.MinosSecurityLoad_714568ed00e79c533b6152d1225bd353;
import com.mobile.auth.gatewayauth.Constant;
import com.mobile.auth.gatewayauth.ExceptionProcessor;
import com.mobile.auth.gatewayauth.ResultCode;
import com.mobile.auth.gatewayauth.manager.a;
import com.mobile.auth.gatewayauth.manager.base.Cache;
import com.mobile.auth.gatewayauth.manager.base.CacheKey;
import com.mobile.auth.gatewayauth.model.LoginPhoneInfo;
import com.mobile.auth.gatewayauth.network.DispatchInfoItem;
import com.mobile.auth.gatewayauth.network.UTSharedPreferencesHelper;
import com.mobile.auth.gatewayauth.utils.TokenGenerator;
import com.mobile.auth.gatewayauth.utils.g;
import com.nirvana.tools.cache.CacheHandler;
import com.nirvana.tools.cache.CacheManager;
import com.nirvana.tools.core.ExecutorManager;
import com.nirvana.tools.jsoner.JSONUtils;
import com.nirvana.tools.jsoner.JsonType;
import com.nirvana.tools.requestqueue.Callback;
import com.nirvana.tools.requestqueue.Response;
import com.nirvana.tools.requestqueue.strategy.ThreadStrategy;
import java.lang.reflect.Field;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import org.json.JSONObject;

/* loaded from: classes2.dex */
public class TokenMaskManager {
    private b a;
    private SystemManager b;
    private d c;
    private VendorSdkInfoManager d;
    private e e;
    private TokenGenerator f;
    private com.mobile.auth.o.a g;
    private volatile Map<String, LoginPhoneInfo> h = new ConcurrentHashMap();
    private volatile Cache<LoginPhoneInfo> i = null;
    private volatile LruCache<String, Cache<String>> j = new LruCache<>(10);
    private volatile LruCache<String, Cache<String>> k = new LruCache<>(10);
    private CacheHandler l;
    private CacheHandler m;
    private CacheHandler n;
    private CacheHandler o;
    private CacheManager p;

    /* renamed from: com.mobile.auth.gatewayauth.manager.TokenMaskManager$10, reason: invalid class name */
    class AnonymousClass10 implements Runnable {
        AnonymousClass10() {
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                TokenMaskManager.i(TokenMaskManager.this).save(TokenMaskManager.h(TokenMaskManager.this).encryptContent(TokenMaskManager.g(TokenMaskManager.this).toJson().toString()));
            } catch (Throwable th) {
                try {
                    ExceptionProcessor.processException(th);
                } catch (Throwable th2) {
                    ExceptionProcessor.processException(th2);
                }
            }
        }
    }

    /* renamed from: com.mobile.auth.gatewayauth.manager.TokenMaskManager$11, reason: invalid class name */
    class AnonymousClass11 implements Runnable {
        final /* synthetic */ JSONObject a;

        AnonymousClass11(JSONObject jSONObject) {
            this.a = jSONObject;
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                TokenMaskManager.j(TokenMaskManager.this).save(TokenMaskManager.h(TokenMaskManager.this).encryptContent(this.a.toString()));
            } catch (Throwable th) {
                try {
                    ExceptionProcessor.processException(th);
                } catch (Throwable th2) {
                    ExceptionProcessor.processException(th2);
                }
            }
        }
    }

    /* renamed from: com.mobile.auth.gatewayauth.manager.TokenMaskManager$12, reason: invalid class name */
    class AnonymousClass12 implements RequestCallback<String, com.mobile.auth.gatewayauth.manager.base.b> {
        AnonymousClass12() {
        }

        public void a(com.mobile.auth.gatewayauth.manager.base.b bVar) {
            try {
                com.mobile.auth.o.a aVarD = TokenMaskManager.d(TokenMaskManager.this);
                String[] strArr = new String[2];
                strArr[0] = "Update LoginToken failed when update mask!";
                strArr[1] = bVar == null ? "" : bVar.toString();
                aVarD.e(strArr);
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
                TokenMaskManager.d(TokenMaskManager.this).a("Update LoginToken success when update mask!");
            } catch (Throwable th) {
                try {
                    ExceptionProcessor.processException(th);
                } catch (Throwable th2) {
                    ExceptionProcessor.processException(th2);
                }
            }
        }

        @Override // com.mobile.auth.gatewayauth.manager.RequestCallback
        public /* synthetic */ void onError(com.mobile.auth.gatewayauth.manager.base.b bVar) {
            try {
                a(bVar);
            } catch (Throwable th) {
                try {
                    ExceptionProcessor.processException(th);
                } catch (Throwable th2) {
                    ExceptionProcessor.processException(th2);
                }
            }
        }

        @Override // com.mobile.auth.gatewayauth.manager.RequestCallback
        public /* synthetic */ void onSuccess(String str) {
            try {
                a(str);
            } catch (Throwable th) {
                try {
                    ExceptionProcessor.processException(th);
                } catch (Throwable th2) {
                    ExceptionProcessor.processException(th2);
                }
            }
        }
    }

    /* renamed from: com.mobile.auth.gatewayauth.manager.TokenMaskManager$13, reason: invalid class name */
    class AnonymousClass13 implements RequestCallback<com.mobile.auth.v.b, com.mobile.auth.gatewayauth.manager.base.b> {
        final /* synthetic */ CacheKey a;
        final /* synthetic */ String b;
        final /* synthetic */ RequestCallback c;
        final /* synthetic */ String d;
        final /* synthetic */ CacheKey e;
        final /* synthetic */ long f;
        final /* synthetic */ int g;
        final /* synthetic */ String h;
        final /* synthetic */ String i;

        AnonymousClass13(CacheKey cacheKey, String str, RequestCallback requestCallback, String str2, CacheKey cacheKey2, long j, int i, String str3, String str4) {
            this.a = cacheKey;
            this.b = str;
            this.c = requestCallback;
            this.d = str2;
            this.e = cacheKey2;
            this.f = j;
            this.g = i;
            this.h = str3;
            this.i = str4;
        }

        public void a(com.mobile.auth.gatewayauth.manager.base.b bVar) {
            if (bVar == null) {
                try {
                    bVar = com.mobile.auth.gatewayauth.manager.base.b.a(ResultCode.CODE_ERROR_UNKNOWN_FAIL, "未知异常");
                } catch (Throwable th) {
                    try {
                        ExceptionProcessor.processException(th);
                        return;
                    } catch (Throwable th2) {
                        ExceptionProcessor.processException(th2);
                        return;
                    }
                }
            }
            if (Constant.VENDOR_NTCM.equals(this.b)) {
                ExecutorManager.getInstance().postMain(new Runnable() { // from class: com.mobile.auth.gatewayauth.manager.TokenMaskManager.13.1
                    @Override // java.lang.Runnable
                    public void run() {
                        try {
                            TokenMaskManager.e(TokenMaskManager.this).a((DispatchInfoItem) null);
                            TokenMaskManager.f(TokenMaskManager.this).a(false);
                            TokenMaskManager.this.updateMask(AnonymousClass13.this.f, Constant.VENDOR_CMCC, AnonymousClass13.this.c, AnonymousClass13.this.a, AnonymousClass13.this.g, AnonymousClass13.this.d, AnonymousClass13.this.h, AnonymousClass13.this.i);
                        } catch (Throwable th3) {
                            try {
                                ExceptionProcessor.processException(th3);
                            } catch (Throwable th4) {
                                ExceptionProcessor.processException(th4);
                            }
                        }
                    }
                });
            } else {
                this.c.onError(bVar);
            }
        }

        public void a(com.mobile.auth.v.b bVar) {
            try {
                LoginPhoneInfo loginPhoneInfoH = bVar.b().h();
                TokenMaskManager.a(TokenMaskManager.this, this.a, loginPhoneInfoH, this.b);
                this.c.onSuccess(com.mobile.auth.gatewayauth.manager.base.b.a().a(false).a(loginPhoneInfoH).a());
                bVar.b().a(Math.min(System.currentTimeMillis() + 86400000, bVar.b().f()));
                if (TextUtils.isEmpty(bVar.b().d())) {
                    return;
                }
                TokenMaskManager.a(TokenMaskManager.this, this.d, this.b, this.e, bVar.b().d(), bVar.b().f(), loginPhoneInfoH);
            } catch (Throwable th) {
                try {
                    ExceptionProcessor.processException(th);
                } catch (Throwable th2) {
                    ExceptionProcessor.processException(th2);
                }
            }
        }

        @Override // com.mobile.auth.gatewayauth.manager.RequestCallback
        public /* synthetic */ void onError(com.mobile.auth.gatewayauth.manager.base.b bVar) {
            try {
                a(bVar);
            } catch (Throwable th) {
                try {
                    ExceptionProcessor.processException(th);
                } catch (Throwable th2) {
                    ExceptionProcessor.processException(th2);
                }
            }
        }

        @Override // com.mobile.auth.gatewayauth.manager.RequestCallback
        public /* synthetic */ void onSuccess(com.mobile.auth.v.b bVar) {
            try {
                a(bVar);
            } catch (Throwable th) {
                try {
                    ExceptionProcessor.processException(th);
                } catch (Throwable th2) {
                    ExceptionProcessor.processException(th2);
                }
            }
        }
    }

    /* renamed from: com.mobile.auth.gatewayauth.manager.TokenMaskManager$14, reason: invalid class name */
    class AnonymousClass14 extends Callback<com.mobile.auth.v.b> {
        final /* synthetic */ RequestCallback a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass14(ThreadStrategy threadStrategy, long j, RequestCallback requestCallback) {
            super(threadStrategy, j);
            this.a = requestCallback;
        }

        public void a(com.mobile.auth.v.b bVar) {
            try {
                if (bVar.a()) {
                    this.a.onSuccess(bVar);
                    return;
                }
                com.mobile.auth.gatewayauth.manager.base.b bVarB = bVar.b();
                if (bVarB == null) {
                    bVarB = com.mobile.auth.gatewayauth.manager.base.b.a(ResultCode.CODE_ERROR_UNKNOWN_FAIL, "未知异常");
                }
                this.a.onError(bVarB);
            } catch (Throwable th) {
                try {
                    ExceptionProcessor.processException(th);
                } catch (Throwable th2) {
                    ExceptionProcessor.processException(th2);
                }
            }
        }

        @Override // com.nirvana.tools.requestqueue.Callback
        public /* synthetic */ void onResult(Response response) {
            try {
                a((com.mobile.auth.v.b) response);
            } catch (Throwable th) {
                try {
                    ExceptionProcessor.processException(th);
                } catch (Throwable th2) {
                    ExceptionProcessor.processException(th2);
                }
            }
        }
    }

    /* renamed from: com.mobile.auth.gatewayauth.manager.TokenMaskManager$15, reason: invalid class name */
    class AnonymousClass15 extends com.mobile.auth.p.b {
        final /* synthetic */ String a;
        final /* synthetic */ String b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass15(e eVar, String str, long j, String str2, String str3, String str4) {
            super(eVar, str, j, str2);
            this.a = str3;
            this.b = str4;
        }

        @Override // com.mobile.auth.p.b
        public void a(RequestCallback requestCallback, a aVar) {
            try {
                aVar.a((RequestCallback<a.C0076a, com.mobile.auth.gatewayauth.manager.base.b>) requestCallback, a.b.a().a(this.a).b(this.b).a());
            } catch (Throwable th) {
                try {
                    ExceptionProcessor.processException(th);
                } catch (Throwable th2) {
                    ExceptionProcessor.processException(th2);
                }
            }
        }
    }

    /* renamed from: com.mobile.auth.gatewayauth.manager.TokenMaskManager$16, reason: invalid class name */
    class AnonymousClass16 extends Callback<com.mobile.auth.v.b> {
        final /* synthetic */ String a;
        final /* synthetic */ LoginPhoneInfo b;
        final /* synthetic */ String c;
        final /* synthetic */ CacheKey d;
        final /* synthetic */ RequestCallback e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass16(ThreadStrategy threadStrategy, long j, String str, LoginPhoneInfo loginPhoneInfo, String str2, CacheKey cacheKey, RequestCallback requestCallback) {
            super(threadStrategy, j);
            this.a = str;
            this.b = loginPhoneInfo;
            this.c = str2;
            this.d = cacheKey;
            this.e = requestCallback;
        }

        public void a(com.mobile.auth.v.b bVar) {
            try {
                TokenMaskManager.d(TokenMaskManager.this).a("Update LoginToken from network!");
                if (!bVar.a()) {
                    com.mobile.auth.gatewayauth.manager.base.b bVarB = bVar.b();
                    if (bVarB == null) {
                        bVarB = com.mobile.auth.gatewayauth.manager.base.b.a(ResultCode.CODE_ERROR_UNKNOWN_FAIL, "未知异常");
                    }
                    this.e.onError(bVarB);
                    return;
                }
                bVar.b().a(Math.min(System.currentTimeMillis() + 86400000, bVar.b().f()));
                if (Constant.VENDOR_CTCC.equals(this.a)) {
                    this.b.setChannelCode(bVar.c().h());
                    this.b.setDispatchFlag(!TextUtils.isEmpty(bVar.c().h()));
                    TokenMaskManager.a(TokenMaskManager.this, this.c, this.a, this.d, bVar.b().d(), bVar.b().f(), this.b);
                } else {
                    TokenMaskManager.a(TokenMaskManager.this, this.c, this.a, this.d, bVar.b().d(), bVar.b().f(), this.b);
                }
                this.e.onSuccess("false");
            } catch (Throwable th) {
                try {
                    ExceptionProcessor.processException(th);
                } catch (Throwable th2) {
                    ExceptionProcessor.processException(th2);
                }
            }
        }

        @Override // com.nirvana.tools.requestqueue.Callback
        public /* synthetic */ void onResult(Response response) {
            try {
                a((com.mobile.auth.v.b) response);
            } catch (Throwable th) {
                try {
                    ExceptionProcessor.processException(th);
                } catch (Throwable th2) {
                    ExceptionProcessor.processException(th2);
                }
            }
        }
    }

    /* renamed from: com.mobile.auth.gatewayauth.manager.TokenMaskManager$17, reason: invalid class name */
    class AnonymousClass17 extends com.mobile.auth.p.b {
        final /* synthetic */ String a;
        final /* synthetic */ String b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass17(e eVar, String str, long j, String str2, String str3, String str4) {
            super(eVar, str, j, str2);
            this.a = str3;
            this.b = str4;
        }

        @Override // com.mobile.auth.p.b
        public void a(RequestCallback requestCallback, a aVar) {
            try {
                aVar.b((RequestCallback<a.C0076a, com.mobile.auth.gatewayauth.manager.base.b>) requestCallback, a.b.a().a(this.a).b(this.b).a());
            } catch (Throwable th) {
                try {
                    ExceptionProcessor.processException(th);
                } catch (Throwable th2) {
                    ExceptionProcessor.processException(th2);
                }
            }
        }
    }

    /* renamed from: com.mobile.auth.gatewayauth.manager.TokenMaskManager$18, reason: invalid class name */
    class AnonymousClass18 extends Callback<com.mobile.auth.v.b> {
        final /* synthetic */ String a;
        final /* synthetic */ RequestCallback b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass18(ThreadStrategy threadStrategy, long j, String str, RequestCallback requestCallback) {
            super(threadStrategy, j);
            this.a = str;
            this.b = requestCallback;
        }

        public void a(com.mobile.auth.v.b bVar) {
            try {
                TokenMaskManager.d(TokenMaskManager.this).a("Update LoginToken from network!");
                if (bVar.a()) {
                    bVar.b().a(TokenMaskManager.a(TokenMaskManager.this, bVar.b().d(), this.a, true, bVar.b().h()));
                    this.b.onSuccess(bVar.b());
                } else {
                    com.mobile.auth.gatewayauth.manager.base.b bVarB = bVar.b();
                    if (bVarB == null) {
                        bVarB = com.mobile.auth.gatewayauth.manager.base.b.a(ResultCode.CODE_ERROR_UNKNOWN_FAIL, "未知异常");
                    }
                    this.b.onError(bVarB);
                }
            } catch (Throwable th) {
                try {
                    ExceptionProcessor.processException(th);
                } catch (Throwable th2) {
                    ExceptionProcessor.processException(th2);
                }
            }
        }

        @Override // com.nirvana.tools.requestqueue.Callback
        public /* synthetic */ void onResult(Response response) {
            try {
                a((com.mobile.auth.v.b) response);
            } catch (Throwable th) {
                try {
                    ExceptionProcessor.processException(th);
                } catch (Throwable th2) {
                    ExceptionProcessor.processException(th2);
                }
            }
        }
    }

    /* renamed from: com.mobile.auth.gatewayauth.manager.TokenMaskManager$19, reason: invalid class name */
    class AnonymousClass19 extends com.mobile.auth.p.b {
        final /* synthetic */ String a;
        final /* synthetic */ String b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass19(e eVar, String str, long j, String str2, String str3, String str4) {
            super(eVar, str, j, str2);
            this.a = str3;
            this.b = str4;
        }

        @Override // com.mobile.auth.p.b
        public void a(RequestCallback requestCallback, a aVar) {
            try {
                aVar.b((RequestCallback<a.C0076a, com.mobile.auth.gatewayauth.manager.base.b>) requestCallback, a.b.a().a(this.a).b(this.b).a());
            } catch (Throwable th) {
                try {
                    ExceptionProcessor.processException(th);
                } catch (Throwable th2) {
                    ExceptionProcessor.processException(th2);
                }
            }
        }
    }

    /* renamed from: com.mobile.auth.gatewayauth.manager.TokenMaskManager$2, reason: invalid class name */
    class AnonymousClass2 implements Comparator<Integer> {
        AnonymousClass2() {
        }

        public int a(Integer num, Integer num2) {
            try {
                return num.intValue() < num2.intValue() ? -1 : 1;
            } catch (Throwable th) {
                try {
                    ExceptionProcessor.processException(th);
                    return -1;
                } catch (Throwable th2) {
                    ExceptionProcessor.processException(th2);
                    return -1;
                }
            }
        }

        @Override // java.util.Comparator
        public /* synthetic */ int compare(Integer num, Integer num2) {
            try {
                return a(num, num2);
            } catch (Throwable th) {
                try {
                    ExceptionProcessor.processException(th);
                    return -1;
                } catch (Throwable th2) {
                    ExceptionProcessor.processException(th2);
                    return -1;
                }
            }
        }
    }

    /* renamed from: com.mobile.auth.gatewayauth.manager.TokenMaskManager$3, reason: invalid class name */
    class AnonymousClass3 implements Comparator<Integer> {
        AnonymousClass3() {
        }

        public int a(Integer num, Integer num2) {
            try {
                return num.intValue() < num2.intValue() ? -1 : 1;
            } catch (Throwable th) {
                try {
                    ExceptionProcessor.processException(th);
                    return -1;
                } catch (Throwable th2) {
                    ExceptionProcessor.processException(th2);
                    return -1;
                }
            }
        }

        @Override // java.util.Comparator
        public /* synthetic */ int compare(Integer num, Integer num2) {
            try {
                return a(num, num2);
            } catch (Throwable th) {
                try {
                    ExceptionProcessor.processException(th);
                    return -1;
                } catch (Throwable th2) {
                    ExceptionProcessor.processException(th2);
                    return -1;
                }
            }
        }
    }

    /* renamed from: com.mobile.auth.gatewayauth.manager.TokenMaskManager$4, reason: invalid class name */
    class AnonymousClass4 implements Comparator<Integer> {
        AnonymousClass4() {
        }

        public int a(Integer num, Integer num2) {
            try {
                return num.intValue() < num2.intValue() ? -1 : 1;
            } catch (Throwable th) {
                try {
                    ExceptionProcessor.processException(th);
                    return -1;
                } catch (Throwable th2) {
                    ExceptionProcessor.processException(th2);
                    return -1;
                }
            }
        }

        @Override // java.util.Comparator
        public /* synthetic */ int compare(Integer num, Integer num2) {
            try {
                return a(num, num2);
            } catch (Throwable th) {
                try {
                    ExceptionProcessor.processException(th);
                    return -1;
                } catch (Throwable th2) {
                    ExceptionProcessor.processException(th2);
                    return -1;
                }
            }
        }
    }

    /* renamed from: com.mobile.auth.gatewayauth.manager.TokenMaskManager$5, reason: invalid class name */
    class AnonymousClass5 extends Callback<com.mobile.auth.v.c> {
        final /* synthetic */ String a;
        final /* synthetic */ RequestCallback b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass5(ThreadStrategy threadStrategy, long j, String str, RequestCallback requestCallback) {
            super(threadStrategy, j);
            this.a = str;
            this.b = requestCallback;
        }

        public void a(com.mobile.auth.v.c cVar) {
            try {
                TokenMaskManager.d(TokenMaskManager.this).a("Update VerifyToken from network!");
                if (cVar.a()) {
                    cVar.b().a(TokenMaskManager.a(TokenMaskManager.this, cVar.b().d(), this.a, false, cVar.b().h()));
                    this.b.onSuccess(cVar.b());
                } else {
                    com.mobile.auth.gatewayauth.manager.base.b bVarB = cVar.b();
                    if (bVarB == null) {
                        bVarB = com.mobile.auth.gatewayauth.manager.base.b.a(ResultCode.CODE_ERROR_UNKNOWN_FAIL, "未知异常");
                    }
                    this.b.onError(bVarB);
                }
            } catch (Throwable th) {
                try {
                    ExceptionProcessor.processException(th);
                } catch (Throwable th2) {
                    ExceptionProcessor.processException(th2);
                }
            }
        }

        @Override // com.nirvana.tools.requestqueue.Callback
        public /* synthetic */ void onResult(Response response) {
            try {
                a((com.mobile.auth.v.c) response);
            } catch (Throwable th) {
                try {
                    ExceptionProcessor.processException(th);
                } catch (Throwable th2) {
                    ExceptionProcessor.processException(th2);
                }
            }
        }
    }

    /* renamed from: com.mobile.auth.gatewayauth.manager.TokenMaskManager$6, reason: invalid class name */
    class AnonymousClass6 extends Callback<com.mobile.auth.v.c> {
        final /* synthetic */ String a;
        final /* synthetic */ String b;
        final /* synthetic */ CacheKey c;
        final /* synthetic */ RequestCallback d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass6(ThreadStrategy threadStrategy, long j, String str, String str2, CacheKey cacheKey, RequestCallback requestCallback) {
            super(threadStrategy, j);
            this.a = str;
            this.b = str2;
            this.c = cacheKey;
            this.d = requestCallback;
        }

        public void a(com.mobile.auth.v.c cVar) {
            try {
                TokenMaskManager.d(TokenMaskManager.this).a("Update VerifyToken from network!");
                if (cVar.a()) {
                    cVar.b().a(Math.min(System.currentTimeMillis() + 86400000, cVar.b().f()));
                    TokenMaskManager.b(TokenMaskManager.this, this.a, this.b, this.c, cVar.b().d(), cVar.b().f(), cVar.b().h());
                    this.d.onSuccess("false");
                } else {
                    com.mobile.auth.gatewayauth.manager.base.b bVarB = cVar.b();
                    if (bVarB == null) {
                        bVarB = com.mobile.auth.gatewayauth.manager.base.b.a(ResultCode.CODE_ERROR_UNKNOWN_FAIL, "未知异常");
                    }
                    this.d.onError(bVarB);
                }
            } catch (Throwable th) {
                try {
                    ExceptionProcessor.processException(th);
                } catch (Throwable th2) {
                    ExceptionProcessor.processException(th2);
                }
            }
        }

        @Override // com.nirvana.tools.requestqueue.Callback
        public /* synthetic */ void onResult(Response response) {
            try {
                a((com.mobile.auth.v.c) response);
            } catch (Throwable th) {
                try {
                    ExceptionProcessor.processException(th);
                } catch (Throwable th2) {
                    ExceptionProcessor.processException(th2);
                }
            }
        }
    }

    /* renamed from: com.mobile.auth.gatewayauth.manager.TokenMaskManager$8, reason: invalid class name */
    class AnonymousClass8 extends JsonType<String> {
        AnonymousClass8() {
        }
    }

    /* renamed from: com.mobile.auth.gatewayauth.manager.TokenMaskManager$9, reason: invalid class name */
    class AnonymousClass9 extends JsonType<String> {
        AnonymousClass9() {
        }
    }

    static {
        MinosSecurityLoad_714568ed00e79c533b6152d1225bd353.SLoad("pns-2.14.14-LogOnlineStandardCuumRelease_alijtca_plus");
    }

    public TokenMaskManager(b bVar, SystemManager systemManager, d dVar, e eVar, VendorSdkInfoManager vendorSdkInfoManager) {
        this.a = bVar;
        this.b = systemManager;
        this.c = dVar;
        this.g = dVar.a();
        this.d = vendorSdkInfoManager;
        this.e = eVar;
        this.f = new TokenGenerator(this.g, this.b, this.d);
        this.p = CacheManager.getInstance(this.b.e());
        b();
        g.a(new Runnable() { // from class: com.mobile.auth.gatewayauth.manager.TokenMaskManager.1
            @Override // java.lang.Runnable
            public void run() {
                try {
                    TokenMaskManager.a(TokenMaskManager.this);
                    TokenMaskManager.b(TokenMaskManager.this);
                    TokenMaskManager.c(TokenMaskManager.this);
                } catch (Throwable th) {
                    try {
                        ExceptionProcessor.processException(th);
                    } catch (Throwable th2) {
                        ExceptionProcessor.processException(th2);
                    }
                }
            }
        });
    }

    static /* synthetic */ String a(TokenMaskManager tokenMaskManager, String str, String str2, boolean z, LoginPhoneInfo loginPhoneInfo) {
        try {
            return tokenMaskManager.a(str, str2, z, loginPhoneInfo);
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

    private native String a(String str, CacheKey cacheKey, long j);

    private native String a(String str, String str2, CacheKey cacheKey, long j);

    private native String a(String str, String str2, boolean z, LoginPhoneInfo loginPhoneInfo);

    static /* synthetic */ void a(TokenMaskManager tokenMaskManager) {
        try {
            tokenMaskManager.c();
        } catch (Throwable th) {
            try {
                ExceptionProcessor.processException(th);
            } catch (Throwable th2) {
                ExceptionProcessor.processException(th2);
            }
        }
    }

    static /* synthetic */ void a(TokenMaskManager tokenMaskManager, CacheKey cacheKey, LoginPhoneInfo loginPhoneInfo, String str) {
        try {
            tokenMaskManager.a(cacheKey, loginPhoneInfo, str);
        } catch (Throwable th) {
            try {
                ExceptionProcessor.processException(th);
            } catch (Throwable th2) {
                ExceptionProcessor.processException(th2);
            }
        }
    }

    static /* synthetic */ void a(TokenMaskManager tokenMaskManager, String str, String str2, CacheKey cacheKey, String str3, long j, LoginPhoneInfo loginPhoneInfo) {
        try {
            tokenMaskManager.b(str, str2, cacheKey, str3, j, loginPhoneInfo);
        } catch (Throwable th) {
            try {
                ExceptionProcessor.processException(th);
            } catch (Throwable th2) {
                ExceptionProcessor.processException(th2);
            }
        }
    }

    private native synchronized void a(CacheKey cacheKey, LoginPhoneInfo loginPhoneInfo, String str);

    private native void a(String str, int i);

    private native synchronized void a(String str, String str2, CacheKey cacheKey, String str3, long j, LoginPhoneInfo loginPhoneInfo);

    private native boolean a(CacheKey cacheKey);

    private native boolean a(String str, String str2, long j);

    private native synchronized boolean a(String str, String str2, LruCache<String, Cache<String>> lruCache, long j);

    private native void b();

    static /* synthetic */ void b(TokenMaskManager tokenMaskManager) {
        try {
            tokenMaskManager.d();
        } catch (Throwable th) {
            try {
                ExceptionProcessor.processException(th);
            } catch (Throwable th2) {
                ExceptionProcessor.processException(th2);
            }
        }
    }

    static /* synthetic */ void b(TokenMaskManager tokenMaskManager, String str, String str2, CacheKey cacheKey, String str3, long j, LoginPhoneInfo loginPhoneInfo) {
        try {
            tokenMaskManager.a(str, str2, cacheKey, str3, j, loginPhoneInfo);
        } catch (Throwable th) {
            try {
                ExceptionProcessor.processException(th);
            } catch (Throwable th2) {
                ExceptionProcessor.processException(th2);
            }
        }
    }

    private native synchronized void b(String str, String str2, CacheKey cacheKey, String str3, long j, LoginPhoneInfo loginPhoneInfo);

    private native boolean b(String str, String str2, long j);

    /* JADX WARN: Multi-variable type inference failed */
    private synchronized void c() {
        try {
            try {
                String strDecryptContent = this.b.decryptContent(this.n.load());
                if (!TextUtils.isEmpty(strDecryptContent)) {
                    JSONObject jSONObject = new JSONObject(strDecryptContent);
                    Iterator<String> itKeys = jSONObject.keys();
                    if (jSONObject.length() > 0) {
                        this.h = new ConcurrentHashMap(jSONObject.length());
                    }
                    while (itKeys != null && itKeys.hasNext()) {
                        String next = itKeys.next();
                        this.h.put(next, JSONUtils.fromJson(jSONObject.optJSONObject(next), new LoginPhoneInfo(), (List<Field>) null));
                    }
                }
                String strDecryptContent2 = this.b.decryptContent(this.o.load());
                Cache<LoginPhoneInfo> cacheFromJson = TextUtils.isEmpty(strDecryptContent2) ? null : Cache.fromJson(new JSONObject(strDecryptContent2), new JsonType<LoginPhoneInfo>() { // from class: com.mobile.auth.gatewayauth.manager.TokenMaskManager.7
                });
                if (cacheFromJson != null) {
                    this.i = cacheFromJson;
                } else {
                    UTSharedPreferencesHelper.putAppInfo(this.b.e(), UTSharedPreferencesHelper.MASK_LOCAL_IP_KEY, "");
                }
            } catch (Exception e) {
                this.g.e("loadMaskFromDisk error!", ExecutorManager.getErrorInfoFromException(e));
            }
        } catch (Throwable th) {
            try {
                ExceptionProcessor.processException(th);
            } catch (Throwable th2) {
                ExceptionProcessor.processException(th2);
            }
        }
    }

    static /* synthetic */ void c(TokenMaskManager tokenMaskManager) {
        try {
            tokenMaskManager.e();
        } catch (Throwable th) {
            try {
                ExceptionProcessor.processException(th);
            } catch (Throwable th2) {
                ExceptionProcessor.processException(th2);
            }
        }
    }

    static /* synthetic */ com.mobile.auth.o.a d(TokenMaskManager tokenMaskManager) {
        try {
            return tokenMaskManager.g;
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

    private native synchronized void d();

    static /* synthetic */ VendorSdkInfoManager e(TokenMaskManager tokenMaskManager) {
        try {
            return tokenMaskManager.d;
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

    private native synchronized void e();

    static /* synthetic */ e f(TokenMaskManager tokenMaskManager) {
        try {
            return tokenMaskManager.e;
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

    private native synchronized void f();

    static /* synthetic */ Cache g(TokenMaskManager tokenMaskManager) {
        try {
            return tokenMaskManager.i;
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

    private native synchronized void g();

    static /* synthetic */ SystemManager h(TokenMaskManager tokenMaskManager) {
        try {
            return tokenMaskManager.b;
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

    private native synchronized void h();

    static /* synthetic */ CacheHandler i(TokenMaskManager tokenMaskManager) {
        try {
            return tokenMaskManager.o;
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

    static /* synthetic */ CacheHandler j(TokenMaskManager tokenMaskManager) {
        try {
            return tokenMaskManager.n;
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

    private native synchronized String popToken(String str, CacheKey cacheKey, CacheHandler cacheHandler, LruCache<String, Cache<String>> lruCache, long j);

    private native void requestMask(long j, String str, RequestCallback<com.mobile.auth.v.b, com.mobile.auth.gatewayauth.manager.base.b> requestCallback, CacheKey cacheKey, String str2, int i, String str3, String str4);

    public native LoginPhoneInfo a(CacheKey cacheKey, String str);

    public native synchronized void a();

    public native void a(long j, String str, RequestCallback<com.mobile.auth.gatewayauth.manager.base.b, com.mobile.auth.gatewayauth.manager.base.b> requestCallback, CacheKey cacheKey, long j2, String str2, String str3, String str4);

    public native void a(long j, String str, RequestCallback<com.mobile.auth.gatewayauth.manager.base.b, com.mobile.auth.gatewayauth.manager.base.b> requestCallback, CacheKey cacheKey, String str2, long j2, int i, String str3, String str4);

    public native void a(long j, String str, RequestCallback<String, com.mobile.auth.gatewayauth.manager.base.b> requestCallback, CacheKey cacheKey, String str2, long j2, int i, String str3, String str4, LoginPhoneInfo loginPhoneInfo);

    public native void b(long j, String str, RequestCallback<String, com.mobile.auth.gatewayauth.manager.base.b> requestCallback, CacheKey cacheKey, long j2, String str2, String str3, String str4);

    public native void updateMask(long j, String str, RequestCallback<com.mobile.auth.gatewayauth.manager.base.b, com.mobile.auth.gatewayauth.manager.base.b> requestCallback, CacheKey cacheKey, int i, String str2, String str3, String str4);
}
