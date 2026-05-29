package com.mobile.auth.gatewayauth;

import android.content.Context;
import android.text.TextUtils;
import com.ali.security.MinosSecurityLoad_714568ed00e79c533b6152d1225bd353;
import com.mobile.auth.gatewayauth.manager.RequestCallback;
import com.mobile.auth.gatewayauth.manager.SystemManager;
import com.mobile.auth.gatewayauth.manager.TokenMaskManager;
import com.mobile.auth.gatewayauth.manager.VendorSdkInfoManager;
import com.mobile.auth.gatewayauth.manager.base.CacheKey;
import com.mobile.auth.gatewayauth.manager.compat.ResultCodeProcessor;
import com.mobile.auth.gatewayauth.model.ConfigRule;
import com.mobile.auth.gatewayauth.model.LoginPhoneInfo;
import com.mobile.auth.gatewayauth.model.MonitorStruct;
import com.mobile.auth.gatewayauth.model.TokenRet;
import com.mobile.auth.gatewayauth.model.UStruct;
import com.mobile.auth.gatewayauth.network.DispatchInfoItem;
import com.mobile.auth.gatewayauth.network.DispatchInfoRespone;
import com.mobile.auth.gatewayauth.network.PrivateKeyRespone;
import com.mobile.auth.gatewayauth.network.PrivateRespone;
import com.mobile.auth.gatewayauth.network.RequestState;
import com.mobile.auth.gatewayauth.network.RequestUtil;
import com.mobile.auth.gatewayauth.network.UTSharedPreferencesHelper;
import com.mobile.auth.gatewayauth.utils.EncryptUtils;
import com.mobile.auth.gatewayauth.utils.g;
import com.mobile.auth.gatewayauth.utils.security.PackageUtils;
import com.nirvana.tools.core.ComponentSdkCore;
import com.nirvana.tools.core.CryptUtil;
import com.nirvana.tools.core.ExecutorManager;
import com.nirvana.tools.jsoner.JSONUtils;
import com.nirvana.tools.jsoner.JsonType;
import com.nirvana.tools.logger.UaidTracker;
import java.lang.reflect.Field;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.Future;
import java.util.concurrent.TimeUnit;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes2.dex */
class PhoneNumberAuthHelperProxy {
    public static final int SERVICE_TYPE_AUTH = 1;
    public static final int SERVICE_TYPE_LOGIN = 2;
    protected static volatile PhoneNumberAuthHelperProxy a;
    private TokenResultListener b;
    private SystemManager c;
    private com.mobile.auth.gatewayauth.manager.b d;
    private VendorSdkInfoManager e;
    private TokenMaskManager f;
    private com.mobile.auth.gatewayauth.manager.d g;
    private com.mobile.auth.gatewayauth.manager.e h;
    private Future<?> i;
    private com.mobile.auth.o.a j;
    private String k;
    private final ResultCodeProcessor l = new com.mobile.auth.gatewayauth.manager.compat.a();
    private volatile String m;

    /* renamed from: com.mobile.auth.gatewayauth.PhoneNumberAuthHelperProxy$10, reason: invalid class name */
    class AnonymousClass10 implements RequestCallback<com.mobile.auth.gatewayauth.manager.base.b, com.mobile.auth.gatewayauth.manager.base.b> {
        final /* synthetic */ c a;
        final /* synthetic */ MonitorStruct b;
        final /* synthetic */ String c;
        final /* synthetic */ ResultCodeProcessor d;
        final /* synthetic */ TokenResultListener e;
        final /* synthetic */ String f;

        AnonymousClass10(c cVar, MonitorStruct monitorStruct, String str, ResultCodeProcessor resultCodeProcessor, TokenResultListener tokenResultListener, String str2) {
            this.a = cVar;
            this.b = monitorStruct;
            this.c = str;
            this.d = resultCodeProcessor;
            this.e = tokenResultListener;
            this.f = str2;
        }

        public void a(com.mobile.auth.gatewayauth.manager.base.b bVar) {
            try {
                if (this.a.d()) {
                    this.b.setCache(String.valueOf(bVar.e()));
                    PhoneNumberAuthHelperProxy.a(PhoneNumberAuthHelperProxy.this, true, this.c, this.d, this.b, bVar.d(), this.e, this.f);
                }
            } catch (Throwable th) {
                try {
                    ExceptionProcessor.processException(th);
                } catch (Throwable th2) {
                    ExceptionProcessor.processException(th2);
                }
            }
        }

        public void b(com.mobile.auth.gatewayauth.manager.base.b bVar) {
            try {
                if (this.a.d()) {
                    this.b.setCache("false");
                    this.b.setCarrierFailedResultData(bVar.d());
                    PhoneNumberAuthHelperProxy.b(PhoneNumberAuthHelperProxy.this, bVar.b(), bVar.c(), bVar.g(), this.c, this.e, this.d, this.b, this.f);
                }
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
                b(bVar);
            } catch (Throwable th) {
                try {
                    ExceptionProcessor.processException(th);
                } catch (Throwable th2) {
                    ExceptionProcessor.processException(th2);
                }
            }
        }

        @Override // com.mobile.auth.gatewayauth.manager.RequestCallback
        public /* synthetic */ void onSuccess(com.mobile.auth.gatewayauth.manager.base.b bVar) {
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

    /* renamed from: com.mobile.auth.gatewayauth.PhoneNumberAuthHelperProxy$15, reason: invalid class name */
    class AnonymousClass15 implements TokenResultListener {
        final /* synthetic */ PreLoginResultListener a;
        final /* synthetic */ String b;

        AnonymousClass15(PreLoginResultListener preLoginResultListener, String str) {
            this.a = preLoginResultListener;
            this.b = str;
        }

        @Override // com.mobile.auth.gatewayauth.TokenResultListener
        public void onTokenFailed(String str) {
            try {
                this.a.onTokenFailed(this.b, str);
            } catch (Throwable th) {
                try {
                    ExceptionProcessor.processException(th);
                } catch (Throwable th2) {
                    ExceptionProcessor.processException(th2);
                }
            }
        }

        @Override // com.mobile.auth.gatewayauth.TokenResultListener
        public void onTokenSuccess(String str) {
            try {
                this.a.onTokenSuccess(this.b);
            } catch (Throwable th) {
                try {
                    ExceptionProcessor.processException(th);
                } catch (Throwable th2) {
                    ExceptionProcessor.processException(th2);
                }
            }
        }
    }

    /* renamed from: com.mobile.auth.gatewayauth.PhoneNumberAuthHelperProxy$16, reason: invalid class name */
    class AnonymousClass16 implements Runnable {
        final /* synthetic */ String a;
        final /* synthetic */ TokenResultListener b;
        final /* synthetic */ MonitorStruct c;
        final /* synthetic */ String d;

        AnonymousClass16(String str, TokenResultListener tokenResultListener, MonitorStruct monitorStruct, String str2) {
            this.a = str;
            this.b = tokenResultListener;
            this.c = monitorStruct;
            this.d = str2;
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                PhoneNumberAuthHelperProxy.b(PhoneNumberAuthHelperProxy.this, ResultCode.CODE_ERROR_FUNCTION_TIME_OUT, "请求超时", com.mobile.auth.gatewayauth.utils.a.a(ResultCode.CODE_ERROR_FUNCTION_TIME_OUT, "请求超时"), this.a, this.b, PhoneNumberAuthHelperProxy.f(PhoneNumberAuthHelperProxy.this), this.c, this.d);
                PhoneNumberAuthHelperProxy.g(PhoneNumberAuthHelperProxy.this).e("justPreVerify errorCode = ", ResultCode.CODE_ERROR_FUNCTION_TIME_OUT, "; errorMsg = ", "请求超时", "; action = ", this.c.getAction());
            } catch (Throwable th) {
                try {
                    ExceptionProcessor.processException(th);
                } catch (Throwable th2) {
                    ExceptionProcessor.processException(th2);
                }
            }
        }
    }

    /* renamed from: com.mobile.auth.gatewayauth.PhoneNumberAuthHelperProxy$17, reason: invalid class name */
    class AnonymousClass17 implements RequestCallback<String, com.mobile.auth.gatewayauth.manager.base.b> {
        final /* synthetic */ c a;
        final /* synthetic */ MonitorStruct b;
        final /* synthetic */ String c;
        final /* synthetic */ TokenResultListener d;
        final /* synthetic */ String e;
        final /* synthetic */ String f;

        AnonymousClass17(c cVar, MonitorStruct monitorStruct, String str, TokenResultListener tokenResultListener, String str2, String str3) {
            this.a = cVar;
            this.b = monitorStruct;
            this.c = str;
            this.d = tokenResultListener;
            this.e = str2;
            this.f = str3;
        }

        public void a(com.mobile.auth.gatewayauth.manager.base.b bVar) {
            try {
                if (this.a.d()) {
                    this.b.setCache("false");
                    this.b.setCarrierFailedResultData(bVar.d());
                    PhoneNumberAuthHelperProxy.b(PhoneNumberAuthHelperProxy.this, bVar.b(), bVar.c(), bVar.g(), this.e, this.d, PhoneNumberAuthHelperProxy.f(PhoneNumberAuthHelperProxy.this), this.b, this.f);
                }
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
                if (this.a.d()) {
                    this.b.setCache(str);
                    this.b.setAuthSdkCode(PhoneNumberAuthHelperProxy.f(PhoneNumberAuthHelperProxy.this).convertCode(Constant.CODE_GET_TOKEN_SUCCESS));
                    PhoneNumberAuthHelperProxy.a(PhoneNumberAuthHelperProxy.this, true, false, "", this.c, this.b, this.d);
                }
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

    /* renamed from: com.mobile.auth.gatewayauth.PhoneNumberAuthHelperProxy$22, reason: invalid class name */
    class AnonymousClass22 implements Runnable {
        final /* synthetic */ RequestCallback a;

        AnonymousClass22(RequestCallback requestCallback) {
            this.a = requestCallback;
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                this.a.onError(com.mobile.auth.gatewayauth.manager.base.b.a(ResultCode.CODE_ERROR_FUNCTION_TIME_OUT, "请求超时"));
            } catch (Throwable th) {
                try {
                    ExceptionProcessor.processException(th);
                } catch (Throwable th2) {
                    ExceptionProcessor.processException(th2);
                }
            }
        }
    }

    /* renamed from: com.mobile.auth.gatewayauth.PhoneNumberAuthHelperProxy$24, reason: invalid class name */
    class AnonymousClass24 implements RequestCallback<com.mobile.auth.gatewayauth.manager.base.b, com.mobile.auth.gatewayauth.manager.base.b> {
        final /* synthetic */ c a;
        final /* synthetic */ MonitorStruct b;
        final /* synthetic */ ResultCodeProcessor c;
        final /* synthetic */ RequestCallback d;
        final /* synthetic */ String e;

        AnonymousClass24(c cVar, MonitorStruct monitorStruct, ResultCodeProcessor resultCodeProcessor, RequestCallback requestCallback, String str) {
            this.a = cVar;
            this.b = monitorStruct;
            this.c = resultCodeProcessor;
            this.d = requestCallback;
            this.e = str;
        }

        public void a(com.mobile.auth.gatewayauth.manager.base.b bVar) {
            try {
                if (this.a.d()) {
                    this.b.setCache(String.valueOf(bVar.e()));
                    LoginPhoneInfo loginPhoneInfoH = bVar.h();
                    this.b.setPhoneNumber(loginPhoneInfoH.getPhoneNumber());
                    PhoneNumberAuthHelperProxy.this.b(loginPhoneInfoH.getPhoneNumber());
                    this.b.setAuthSdkCode(this.c.convertCode(Constant.CODE_GET_TOKEN_SUCCESS));
                    this.d.onSuccess(loginPhoneInfoH);
                    JSONObject jSONObject = new JSONObject();
                    try {
                        try {
                            jSONObject.put("cacheVendorKey", this.e);
                            jSONObject.put("timeStamp", System.currentTimeMillis());
                            UTSharedPreferencesHelper.saveLastVendor(PhoneNumberAuthHelperProxy.a(PhoneNumberAuthHelperProxy.this).e(), PhoneNumberAuthHelperProxy.d(PhoneNumberAuthHelperProxy.this).b(), CryptUtil.encryptBy3DesAndBase64(jSONObject.toString(), PhoneNumberAuthHelperProxy.a(PhoneNumberAuthHelperProxy.this).a() + PhoneNumberAuthHelperProxy.a(PhoneNumberAuthHelperProxy.this).b()));
                        } catch (Exception e) {
                            e.printStackTrace();
                        }
                    } catch (JSONException e2) {
                        e2.printStackTrace();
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

        public void b(com.mobile.auth.gatewayauth.manager.base.b bVar) {
            try {
                if (this.a.d()) {
                    this.b.setCache("false");
                    this.b.setCarrierFailedResultData(bVar.d());
                    PhoneNumberAuthHelperProxy.g(PhoneNumberAuthHelperProxy.this).e("justGetLoginPhone failed!", bVar.i());
                    this.d.onError(bVar);
                }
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
                b(bVar);
            } catch (Throwable th) {
                try {
                    ExceptionProcessor.processException(th);
                } catch (Throwable th2) {
                    ExceptionProcessor.processException(th2);
                }
            }
        }

        @Override // com.mobile.auth.gatewayauth.manager.RequestCallback
        public /* synthetic */ void onSuccess(com.mobile.auth.gatewayauth.manager.base.b bVar) {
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

    /* renamed from: com.mobile.auth.gatewayauth.PhoneNumberAuthHelperProxy$7, reason: invalid class name */
    class AnonymousClass7 implements Runnable {
        final /* synthetic */ String a;
        final /* synthetic */ TokenResultListener b;
        final /* synthetic */ ResultCodeProcessor c;
        final /* synthetic */ MonitorStruct d;
        final /* synthetic */ String e;

        AnonymousClass7(String str, TokenResultListener tokenResultListener, ResultCodeProcessor resultCodeProcessor, MonitorStruct monitorStruct, String str2) {
            this.a = str;
            this.b = tokenResultListener;
            this.c = resultCodeProcessor;
            this.d = monitorStruct;
            this.e = str2;
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                PhoneNumberAuthHelperProxy.a(PhoneNumberAuthHelperProxy.this, ResultCode.CODE_ERROR_FUNCTION_TIME_OUT, "请求超时", com.mobile.auth.gatewayauth.utils.a.a(ResultCode.CODE_ERROR_FUNCTION_TIME_OUT, "请求超时"), this.a, this.b, this.c, this.d, this.e);
                PhoneNumberAuthHelperProxy.g(PhoneNumberAuthHelperProxy.this).e("justGetLoginToken Timeout!");
            } catch (Throwable th) {
                try {
                    ExceptionProcessor.processException(th);
                } catch (Throwable th2) {
                    ExceptionProcessor.processException(th2);
                }
            }
        }
    }

    /* renamed from: com.mobile.auth.gatewayauth.PhoneNumberAuthHelperProxy$8, reason: invalid class name */
    class AnonymousClass8 implements RequestCallback<com.mobile.auth.gatewayauth.manager.base.b, com.mobile.auth.gatewayauth.manager.base.b> {
        final /* synthetic */ c a;
        final /* synthetic */ MonitorStruct b;
        final /* synthetic */ String c;
        final /* synthetic */ TokenResultListener d;
        final /* synthetic */ ResultCodeProcessor e;
        final /* synthetic */ String f;

        AnonymousClass8(c cVar, MonitorStruct monitorStruct, String str, TokenResultListener tokenResultListener, ResultCodeProcessor resultCodeProcessor, String str2) {
            this.a = cVar;
            this.b = monitorStruct;
            this.c = str;
            this.d = tokenResultListener;
            this.e = resultCodeProcessor;
            this.f = str2;
        }

        public void a(com.mobile.auth.gatewayauth.manager.base.b bVar) {
            try {
                if (this.a.d()) {
                    this.b.setCache(String.valueOf(bVar.e()));
                    PhoneNumberAuthHelperProxy.a(PhoneNumberAuthHelperProxy.this, true, this.c, this.d, this.e, bVar.d(), this.b, this.f);
                }
            } catch (Throwable th) {
                try {
                    ExceptionProcessor.processException(th);
                } catch (Throwable th2) {
                    ExceptionProcessor.processException(th2);
                }
            }
        }

        public void b(com.mobile.auth.gatewayauth.manager.base.b bVar) {
            try {
                if (this.a.d()) {
                    this.b.setCache("false");
                    this.b.setCarrierFailedResultData(bVar.d());
                    PhoneNumberAuthHelperProxy.a(PhoneNumberAuthHelperProxy.this, bVar.b(), bVar.c(), bVar.g(), this.c, this.d, this.e, this.b, this.f);
                }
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
                b(bVar);
            } catch (Throwable th) {
                try {
                    ExceptionProcessor.processException(th);
                } catch (Throwable th2) {
                    ExceptionProcessor.processException(th2);
                }
            }
        }

        @Override // com.mobile.auth.gatewayauth.manager.RequestCallback
        public /* synthetic */ void onSuccess(com.mobile.auth.gatewayauth.manager.base.b bVar) {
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

    /* renamed from: com.mobile.auth.gatewayauth.PhoneNumberAuthHelperProxy$9, reason: invalid class name */
    class AnonymousClass9 implements Runnable {
        final /* synthetic */ String a;
        final /* synthetic */ TokenResultListener b;
        final /* synthetic */ ResultCodeProcessor c;
        final /* synthetic */ MonitorStruct d;
        final /* synthetic */ String e;

        AnonymousClass9(String str, TokenResultListener tokenResultListener, ResultCodeProcessor resultCodeProcessor, MonitorStruct monitorStruct, String str2) {
            this.a = str;
            this.b = tokenResultListener;
            this.c = resultCodeProcessor;
            this.d = monitorStruct;
            this.e = str2;
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                PhoneNumberAuthHelperProxy.b(PhoneNumberAuthHelperProxy.this, ResultCode.CODE_ERROR_FUNCTION_TIME_OUT, "请求超时", com.mobile.auth.gatewayauth.utils.a.a(ResultCode.CODE_ERROR_FUNCTION_TIME_OUT, "请求超时"), this.a, this.b, this.c, this.d, this.e);
                PhoneNumberAuthHelperProxy.g(PhoneNumberAuthHelperProxy.this).e("justGetToken Timeout!");
            } catch (Throwable th) {
                try {
                    ExceptionProcessor.processException(th);
                } catch (Throwable th2) {
                    ExceptionProcessor.processException(th2);
                }
            }
        }
    }

    static {
        MinosSecurityLoad_714568ed00e79c533b6152d1225bd353.SLoad("pns-2.14.14-LogOnlineStandardCuumRelease_alijtca_plus");
        a = null;
    }

    private PhoneNumberAuthHelperProxy(Context context, TokenResultListener tokenResultListener) {
        this.b = tokenResultListener;
        ComponentSdkCore.register(context.getApplicationContext());
        a(context.getApplicationContext());
    }

    static /* synthetic */ SystemManager a(PhoneNumberAuthHelperProxy phoneNumberAuthHelperProxy) {
        try {
            return phoneNumberAuthHelperProxy.c;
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

    private void a(Context context) {
        try {
            com.mobile.auth.gatewayauth.manager.d dVar = new com.mobile.auth.gatewayauth.manager.d(context);
            this.g = dVar;
            this.j = dVar.a();
            this.c = new SystemManager(context, this.j);
            this.e = new VendorSdkInfoManager(this.g, this.c);
            this.d = new com.mobile.auth.gatewayauth.manager.b(context, this.e, this.g);
            com.mobile.auth.gatewayauth.manager.e eVar = new com.mobile.auth.gatewayauth.manager.e(this.c, this.g);
            this.h = eVar;
            this.g.a(eVar);
            this.f = new TokenMaskManager(this.d, this.c, this.g, this.h, this.e);
            ExecutorManager.getInstance().scheduleFuture(new Runnable() { // from class: com.mobile.auth.gatewayauth.PhoneNumberAuthHelperProxy.1
                @Override // java.lang.Runnable
                public void run() {
                    try {
                        PhoneNumberAuthHelperProxy.a(PhoneNumberAuthHelperProxy.this).getSimCacheKey(false, null);
                    } catch (Throwable th) {
                        try {
                            ExceptionProcessor.processException(th);
                        } catch (Throwable th2) {
                            ExceptionProcessor.processException(th2);
                        }
                    }
                }
            });
            if (c(this.c.e())) {
                this.i = g();
            }
            e();
            UaidTracker.getInstance().setKey(EncryptUtils.getSecret5().substring(4, 10) + EncryptUtils.getSecret6().substring(1, 7), EncryptUtils.getSecret5().substring(15) + EncryptUtils.getSecret6().substring(38, 54), EncryptUtils.getSecret6().substring(70, 76) + EncryptUtils.getSecret6().substring(86, 92));
        } catch (Throwable th) {
            try {
                ExceptionProcessor.processException(th);
            } catch (Throwable th2) {
                ExceptionProcessor.processException(th2);
            }
        }
    }

    static /* synthetic */ void a(PhoneNumberAuthHelperProxy phoneNumberAuthHelperProxy, int i, ResultCodeProcessor resultCodeProcessor, boolean z, TokenResultListener tokenResultListener) {
        try {
            phoneNumberAuthHelperProxy.justGetToken(i, resultCodeProcessor, z, tokenResultListener);
        } catch (Throwable th) {
            try {
                ExceptionProcessor.processException(th);
            } catch (Throwable th2) {
                ExceptionProcessor.processException(th2);
            }
        }
    }

    static /* synthetic */ void a(PhoneNumberAuthHelperProxy phoneNumberAuthHelperProxy, long j, PreLoginResultListener preLoginResultListener) {
        try {
            phoneNumberAuthHelperProxy.justPreVerify(j, preLoginResultListener);
        } catch (Throwable th) {
            try {
                ExceptionProcessor.processException(th);
            } catch (Throwable th2) {
                ExceptionProcessor.processException(th2);
            }
        }
    }

    static /* synthetic */ void a(PhoneNumberAuthHelperProxy phoneNumberAuthHelperProxy, long j, PreLoginResultListener preLoginResultListener, ResultCodeProcessor resultCodeProcessor, boolean z, boolean z2) {
        try {
            phoneNumberAuthHelperProxy.justPreLogin(j, preLoginResultListener, resultCodeProcessor, z, z2);
        } catch (Throwable th) {
            try {
                ExceptionProcessor.processException(th);
            } catch (Throwable th2) {
                ExceptionProcessor.processException(th2);
            }
        }
    }

    static /* synthetic */ void a(PhoneNumberAuthHelperProxy phoneNumberAuthHelperProxy, long j, TokenResultListener tokenResultListener, ResultCodeProcessor resultCodeProcessor) {
        try {
            phoneNumberAuthHelperProxy.justGetLoginToken(j, tokenResultListener, resultCodeProcessor);
        } catch (Throwable th) {
            try {
                ExceptionProcessor.processException(th);
            } catch (Throwable th2) {
                ExceptionProcessor.processException(th2);
            }
        }
    }

    static /* synthetic */ void a(PhoneNumberAuthHelperProxy phoneNumberAuthHelperProxy, Context context) {
        try {
            phoneNumberAuthHelperProxy.d(context);
        } catch (Throwable th) {
            try {
                ExceptionProcessor.processException(th);
            } catch (Throwable th2) {
                ExceptionProcessor.processException(th2);
            }
        }
    }

    static /* synthetic */ void a(PhoneNumberAuthHelperProxy phoneNumberAuthHelperProxy, String str, String str2, String str3, String str4, TokenResultListener tokenResultListener, ResultCodeProcessor resultCodeProcessor, MonitorStruct monitorStruct, String str5) {
        try {
            phoneNumberAuthHelperProxy.a(str, str2, str3, str4, tokenResultListener, resultCodeProcessor, monitorStruct, str5);
        } catch (Throwable th) {
            try {
                ExceptionProcessor.processException(th);
            } catch (Throwable th2) {
                ExceptionProcessor.processException(th2);
            }
        }
    }

    static /* synthetic */ void a(PhoneNumberAuthHelperProxy phoneNumberAuthHelperProxy, boolean z, boolean z2, String str, String str2, MonitorStruct monitorStruct, TokenResultListener tokenResultListener) {
        try {
            phoneNumberAuthHelperProxy.a(z, z2, str, str2, monitorStruct, tokenResultListener);
        } catch (Throwable th) {
            try {
                ExceptionProcessor.processException(th);
            } catch (Throwable th2) {
                ExceptionProcessor.processException(th2);
            }
        }
    }

    private void a(String str, String str2, String str3, String str4, TokenResultListener tokenResultListener, ResultCodeProcessor resultCodeProcessor, MonitorStruct monitorStruct, String str5) {
        try {
            this.g.h();
            if (monitorStruct.getAction().equals(this.c.d(str4))) {
                a(false, false, str, str2, str3, str4, monitorStruct, tokenResultListener, resultCodeProcessor, str5);
            } else {
                a(false, true, str, str2, str3, str4, monitorStruct, tokenResultListener, resultCodeProcessor, str5);
            }
        } catch (Throwable th) {
            try {
                ExceptionProcessor.processException(th);
            } catch (Throwable th2) {
                ExceptionProcessor.processException(th2);
            }
        }
    }

    private void a(final String str, final boolean z, final MonitorStruct monitorStruct, final boolean z2) {
        try {
            ExecutorManager.getInstance().scheduleFuture(new Runnable() { // from class: com.mobile.auth.gatewayauth.PhoneNumberAuthHelperProxy.33
                @Override // java.lang.Runnable
                public void run() {
                    try {
                        if (monitorStruct != null) {
                            long jCurrentTimeMillis = System.currentTimeMillis();
                            monitorStruct.setSuccess(z);
                            monitorStruct.setEndTime(jCurrentTimeMillis);
                            if (!z) {
                                monitorStruct.setFailRet(str);
                            }
                            PhoneNumberAuthHelperProxy.g(PhoneNumberAuthHelperProxy.this).a(PhoneNumberAuthHelperProxy.e(PhoneNumberAuthHelperProxy.this).a(monitorStruct), monitorStruct.getUrgency());
                        }
                        if (z2) {
                            PhoneNumberAuthHelperProxy.g(PhoneNumberAuthHelperProxy.this).b();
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

    private void a(final boolean z, final String str, final TokenResultListener tokenResultListener) {
        try {
            ExecutorManager.getInstance().postMain(new ExecutorManager.SafeRunnable() { // from class: com.mobile.auth.gatewayauth.PhoneNumberAuthHelperProxy.32
                @Override // com.nirvana.tools.core.ExecutorManager.SafeRunnable
                protected void onException(Throwable th) {
                    try {
                        PhoneNumberAuthHelperProxy.g(PhoneNumberAuthHelperProxy.this).e("TokenResultListener callback exception!", ExecutorManager.getErrorInfoFromException(th));
                    } catch (Throwable th2) {
                        try {
                            ExceptionProcessor.processException(th2);
                        } catch (Throwable th3) {
                            ExceptionProcessor.processException(th3);
                        }
                    }
                }

                @Override // com.nirvana.tools.core.ExecutorManager.SafeRunnable
                protected void safeRun() {
                    try {
                        if (z) {
                            tokenResultListener.onTokenSuccess(str);
                        } else {
                            tokenResultListener.onTokenFailed(str);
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

    private void a(boolean z, boolean z2, String str, String str2, MonitorStruct monitorStruct, TokenResultListener tokenResultListener) {
        if (tokenResultListener != null) {
            try {
                a(z, str2, tokenResultListener);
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
        if (monitorStruct != null && !Constant.ACTION_SDK_LIFE_BODY_VERIFY.equals(monitorStruct.getAction())) {
            a(str, z, monitorStruct, z2);
        }
    }

    static /* synthetic */ boolean a(PhoneNumberAuthHelperProxy phoneNumberAuthHelperProxy, boolean z, String str, TokenResultListener tokenResultListener, ResultCodeProcessor resultCodeProcessor, String str2, MonitorStruct monitorStruct, String str3) {
        try {
            return phoneNumberAuthHelperProxy.a(z, str, tokenResultListener, resultCodeProcessor, str2, monitorStruct, str3);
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

    static /* synthetic */ boolean a(PhoneNumberAuthHelperProxy phoneNumberAuthHelperProxy, boolean z, String str, ResultCodeProcessor resultCodeProcessor, MonitorStruct monitorStruct, String str2, TokenResultListener tokenResultListener, String str3) {
        try {
            return phoneNumberAuthHelperProxy.a(z, str, resultCodeProcessor, monitorStruct, str2, tokenResultListener, str3);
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

    private boolean a(final String str, String str2, final String str3) {
        try {
            final long jCurrentTimeMillis = System.currentTimeMillis();
            boolean z = (str3 == null || str3.equals(str2)) ? false : true;
            final long jCurrentTimeMillis2 = System.currentTimeMillis();
            final boolean z2 = z;
            ExecutorManager.getInstance().scheduleFuture(new Runnable() { // from class: com.mobile.auth.gatewayauth.PhoneNumberAuthHelperProxy.35
                @Override // java.lang.Runnable
                public void run() {
                    try {
                        PhoneNumberAuthHelperProxy.g(PhoneNumberAuthHelperProxy.this).a(PhoneNumberAuthHelperProxy.e(PhoneNumberAuthHelperProxy.this).a(str3, Constant.ACTION_SDK_CROSS_CARRIER_CHANGE, UStruct.newUStruct().isCarrierChanged(String.valueOf(z2)).requestId(PhoneNumberAuthHelperProxy.e(PhoneNumberAuthHelperProxy.this).e()).sessionId(str).startTime(jCurrentTimeMillis).endTime(jCurrentTimeMillis2).build(), ""), 2);
                    } catch (Throwable th) {
                        try {
                            ExceptionProcessor.processException(th);
                        } catch (Throwable th2) {
                            ExceptionProcessor.processException(th2);
                        }
                    }
                }
            });
            return z;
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

    private boolean a(boolean z, String str, TokenResultListener tokenResultListener, ResultCodeProcessor resultCodeProcessor, String str2, MonitorStruct monitorStruct, String str3) {
        try {
            this.g.h();
            if (!TextUtils.isEmpty(str2)) {
                a(str2, str, monitorStruct, resultCodeProcessor, tokenResultListener);
                return true;
            }
            this.j.e("GetLoginToken from cache is null!");
            if (z) {
                monitorStruct.setAuthSdkCode(Constant.CODE_ERROR_UNKNOWN_FAIL);
                a(false, true, Constant.CODE_ERROR_UNKNOWN_FAIL, "未知异常", com.mobile.auth.gatewayauth.utils.a.a(Constant.CODE_ERROR_UNKNOWN_FAIL, "未知异常"), str, monitorStruct, tokenResultListener, resultCodeProcessor, str3);
            }
            return false;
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

    private boolean a(boolean z, String str, ResultCodeProcessor resultCodeProcessor, MonitorStruct monitorStruct, String str2, TokenResultListener tokenResultListener, String str3) {
        try {
            this.g.i();
            if (!TextUtils.isEmpty(str2)) {
                a(str2, str, monitorStruct, resultCodeProcessor, tokenResultListener);
                return true;
            }
            this.j.e("GetVerifyToken from cache is null!");
            if (z) {
                a(false, true, Constant.CODE_ERROR_UNKNOWN_FAIL, "未知异常", com.mobile.auth.gatewayauth.utils.a.a(Constant.CODE_ERROR_UNKNOWN_FAIL, "未知异常"), str, monitorStruct, tokenResultListener, resultCodeProcessor, str3);
            }
            return false;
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

    static /* synthetic */ com.mobile.auth.gatewayauth.manager.b b(PhoneNumberAuthHelperProxy phoneNumberAuthHelperProxy) {
        try {
            return phoneNumberAuthHelperProxy.d;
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

    static /* synthetic */ void b(PhoneNumberAuthHelperProxy phoneNumberAuthHelperProxy, String str, String str2, String str3, String str4, TokenResultListener tokenResultListener, ResultCodeProcessor resultCodeProcessor, MonitorStruct monitorStruct, String str5) {
        try {
            phoneNumberAuthHelperProxy.b(str, str2, str3, str4, tokenResultListener, resultCodeProcessor, monitorStruct, str5);
        } catch (Throwable th) {
            try {
                ExceptionProcessor.processException(th);
            } catch (Throwable th2) {
                ExceptionProcessor.processException(th2);
            }
        }
    }

    private void b(String str, String str2, String str3, String str4, TokenResultListener tokenResultListener, ResultCodeProcessor resultCodeProcessor, MonitorStruct monitorStruct, String str5) {
        try {
            this.g.i();
            if (monitorStruct.getAction().equals(this.c.e(str4))) {
                a(false, false, str, str2, str3, str4, monitorStruct, tokenResultListener, resultCodeProcessor, str5);
            } else {
                a(false, true, str, str2, str3, str4, monitorStruct, tokenResultListener, resultCodeProcessor, str5);
            }
        } catch (Throwable th) {
            try {
                ExceptionProcessor.processException(th);
            } catch (Throwable th2) {
                ExceptionProcessor.processException(th2);
            }
        }
    }

    private boolean b(final Context context) {
        try {
            String authSDKPrivateKey = UTSharedPreferencesHelper.readAuthSDKPrivateKey(context);
            if (TextUtils.isEmpty(authSDKPrivateKey)) {
                this.j.a("local pritekey is empty");
                RequestState.getInstance().setUseRequest(true);
                ExecutorManager.getInstance().scheduleFuture(new Runnable() { // from class: com.mobile.auth.gatewayauth.PhoneNumberAuthHelperProxy.12
                    @Override // java.lang.Runnable
                    public void run() {
                        try {
                            PhoneNumberAuthHelperProxy.a(PhoneNumberAuthHelperProxy.this, context);
                        } catch (Throwable th) {
                            try {
                                ExceptionProcessor.processException(th);
                            } catch (Throwable th2) {
                                ExceptionProcessor.processException(th2);
                            }
                        }
                    }
                });
                return false;
            }
            try {
                PrivateKeyRespone privateKeyRespone = (PrivateKeyRespone) JSONUtils.fromJson(new JSONObject(new String(com.mobile.auth.gatewayauth.utils.security.a.a(authSDKPrivateKey))), (JsonType) new JsonType<PrivateKeyRespone>() { // from class: com.mobile.auth.gatewayauth.PhoneNumberAuthHelperProxy.23
                }, (List<Field>) null);
                if (privateKeyRespone == null) {
                    this.j.a("parse local privatekey is empty");
                    RequestState.getInstance().setUseRequest(true);
                    ExecutorManager.getInstance().scheduleFuture(new Runnable() { // from class: com.mobile.auth.gatewayauth.PhoneNumberAuthHelperProxy.34
                        @Override // java.lang.Runnable
                        public void run() {
                            try {
                                PhoneNumberAuthHelperProxy.a(PhoneNumberAuthHelperProxy.this, context);
                            } catch (Throwable th) {
                                try {
                                    ExceptionProcessor.processException(th);
                                } catch (Throwable th2) {
                                    ExceptionProcessor.processException(th2);
                                }
                            }
                        }
                    });
                    return false;
                }
                RequestState.getInstance().setKeyRespone(privateKeyRespone);
                if (RequestState.getInstance().checkTokenValied(30)) {
                    return true;
                }
                this.j.a("local privatekey expired not enough");
                long expiredTime = privateKeyRespone.getExpiredTime();
                long jCurrentTimeMillis = System.currentTimeMillis();
                RequestState.getInstance().setUseRequest(true);
                ExecutorManager.getInstance().scheduleFuture(new Runnable() { // from class: com.mobile.auth.gatewayauth.PhoneNumberAuthHelperProxy.36
                    @Override // java.lang.Runnable
                    public void run() {
                        try {
                            PhoneNumberAuthHelperProxy.a(PhoneNumberAuthHelperProxy.this, context);
                        } catch (Throwable th) {
                            try {
                                ExceptionProcessor.processException(th);
                            } catch (Throwable th2) {
                                ExceptionProcessor.processException(th2);
                            }
                        }
                    }
                });
                if (expiredTime - jCurrentTimeMillis > 0) {
                    return true;
                }
                this.j.a("local privatekey has expired");
                return false;
            } catch (JSONException e) {
                e.printStackTrace();
                this.j.a("parse local privatekey error");
                RequestState.getInstance().setUseRequest(true);
                ExecutorManager.getInstance().scheduleFuture(new Runnable() { // from class: com.mobile.auth.gatewayauth.PhoneNumberAuthHelperProxy.37
                    @Override // java.lang.Runnable
                    public void run() {
                        try {
                            PhoneNumberAuthHelperProxy.a(PhoneNumberAuthHelperProxy.this, context);
                        } catch (Throwable th) {
                            try {
                                ExceptionProcessor.processException(th);
                            } catch (Throwable th2) {
                                ExceptionProcessor.processException(th2);
                            }
                        }
                    }
                });
                return false;
            }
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

    static /* synthetic */ void c(PhoneNumberAuthHelperProxy phoneNumberAuthHelperProxy) {
        try {
            phoneNumberAuthHelperProxy.f();
        } catch (Throwable th) {
            try {
                ExceptionProcessor.processException(th);
            } catch (Throwable th2) {
                ExceptionProcessor.processException(th2);
            }
        }
    }

    private boolean c(Context context) {
        try {
            String authSDKPrivateKey = UTSharedPreferencesHelper.readAuthSDKPrivateKey(context);
            if (!TextUtils.isEmpty(authSDKPrivateKey)) {
                try {
                    PrivateKeyRespone privateKeyRespone = (PrivateKeyRespone) JSONUtils.fromJson(new JSONObject(new String(com.mobile.auth.gatewayauth.utils.security.a.a(authSDKPrivateKey))), (JsonType) new JsonType<PrivateKeyRespone>() { // from class: com.mobile.auth.gatewayauth.PhoneNumberAuthHelperProxy.38
                    }, (List<Field>) null);
                    if (privateKeyRespone == null) {
                        return false;
                    }
                    RequestState.getInstance().setKeyRespone(privateKeyRespone);
                    return RequestState.getInstance().checkTokenValied(0);
                } catch (JSONException e) {
                    e.printStackTrace();
                    this.j.a("parse local privatekey error");
                }
            }
            return false;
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

    static /* synthetic */ VendorSdkInfoManager d(PhoneNumberAuthHelperProxy phoneNumberAuthHelperProxy) {
        try {
            return phoneNumberAuthHelperProxy.e;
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

    private void d(Context context) {
        try {
            com.mobile.auth.w.e privateKey = RequestUtil.getPrivateKey(context, this.e.b(), this.g.j());
            if (!privateKey.b() || TextUtils.isEmpty(privateKey.a())) {
                return;
            }
            try {
                PrivateRespone privateRespone = (PrivateRespone) JSONUtils.fromJson(new JSONObject(privateKey.a()), (JsonType) new JsonType<PrivateRespone>() { // from class: com.mobile.auth.gatewayauth.PhoneNumberAuthHelperProxy.39
                }, (List<Field>) null);
                if ("OK".equals(privateRespone.getCode())) {
                    PrivateKeyRespone data = privateRespone.getData();
                    if (data.getExpiredTime() <= System.currentTimeMillis()) {
                        return;
                    }
                    UTSharedPreferencesHelper.saveAuthSDKPrivateKey(context, com.mobile.auth.gatewayauth.utils.security.a.a(data.toJson().toString().getBytes()));
                    RequestState.getInstance().setKeyRespone(data);
                }
            } catch (JSONException e) {
                e.printStackTrace();
            }
        } catch (Throwable th) {
            try {
                ExceptionProcessor.processException(th);
            } catch (Throwable th2) {
                ExceptionProcessor.processException(th2);
            }
        }
    }

    static /* synthetic */ com.mobile.auth.gatewayauth.manager.d e(PhoneNumberAuthHelperProxy phoneNumberAuthHelperProxy) {
        try {
            return phoneNumberAuthHelperProxy.g;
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

    private static boolean e() {
        try {
            return Class.forName("com.nirvana.tools.logger.UaidTracker") != null;
        } catch (ClassNotFoundException unused) {
            return false;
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

    static /* synthetic */ ResultCodeProcessor f(PhoneNumberAuthHelperProxy phoneNumberAuthHelperProxy) {
        try {
            return phoneNumberAuthHelperProxy.l;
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

    private void f() {
        try {
            if (TextUtils.isEmpty(this.e.b()) || com.mobile.auth.gatewayauth.utils.d.a().g()) {
                return;
            }
            com.mobile.auth.gatewayauth.utils.d.a().g(true);
            MonitorStruct monitorStruct = new MonitorStruct();
            long jCurrentTimeMillis = System.currentTimeMillis();
            monitorStruct.setStartTime(jCurrentTimeMillis);
            monitorStruct.setAction(Constant.ACTION_SDK_VENDOTLIST_DISPATCH);
            DispatchInfoRespone dispatchInfoResponeQueryDispatchInfo = RequestUtil.queryDispatchInfo(this.c.e(), this.e.b(), this.g.j(), "1", 1000);
            monitorStruct.setRequestId(this.g.e());
            monitorStruct.setSessionId(this.g.c());
            monitorStruct.setUrgency(1);
            if (dispatchInfoResponeQueryDispatchInfo == null || !dispatchInfoResponeQueryDispatchInfo.isSuccess() || dispatchInfoResponeQueryDispatchInfo.getData() == null || dispatchInfoResponeQueryDispatchInfo.getItems() == null || dispatchInfoResponeQueryDispatchInfo.getItems().size() <= 0) {
                monitorStruct.setSuccess(false);
                com.mobile.auth.gatewayauth.utils.d.a().b(true);
                com.mobile.auth.gatewayauth.utils.d.a().c(false);
            } else {
                monitorStruct.setSuccess(true);
                JSONObject jSONObject = new JSONObject();
                try {
                    jSONObject.put("data", dispatchInfoResponeQueryDispatchInfo.getData());
                    jSONObject.put("requestid", dispatchInfoResponeQueryDispatchInfo.getRequestId());
                    jSONObject.put("time", System.currentTimeMillis());
                    UTSharedPreferencesHelper.saveDispatch(this.c.e(), this.e.b(), jSONObject.toString());
                } catch (JSONException e) {
                    e.printStackTrace();
                    com.mobile.auth.gatewayauth.utils.d.a().g(false);
                }
            }
            com.mobile.auth.gatewayauth.utils.d.a().g(false);
            this.e.b(false);
            long jCurrentTimeMillis2 = System.currentTimeMillis();
            monitorStruct.setEndTime(jCurrentTimeMillis2);
            monitorStruct.setWholeMS(jCurrentTimeMillis2 - jCurrentTimeMillis);
            this.j.a(this.g.a(monitorStruct), monitorStruct.getUrgency());
        } catch (Throwable th) {
            try {
                ExceptionProcessor.processException(th);
            } catch (Throwable th2) {
                ExceptionProcessor.processException(th2);
            }
        }
    }

    static /* synthetic */ com.mobile.auth.o.a g(PhoneNumberAuthHelperProxy phoneNumberAuthHelperProxy) {
        try {
            return phoneNumberAuthHelperProxy.j;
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

    private Future<?> g() {
        try {
            return ExecutorManager.getInstance().scheduleFuture(new Runnable() { // from class: com.mobile.auth.gatewayauth.PhoneNumberAuthHelperProxy.40
                @Override // java.lang.Runnable
                public void run() {
                    try {
                        final CountDownLatch countDownLatch = new CountDownLatch(1);
                        PhoneNumberAuthHelperProxy.b(PhoneNumberAuthHelperProxy.this).a(new RequestCallback<ConfigRule, Void>() { // from class: com.mobile.auth.gatewayauth.PhoneNumberAuthHelperProxy.40.1
                            public void a(ConfigRule configRule) {
                                try {
                                    countDownLatch.countDown();
                                } catch (Throwable th) {
                                    try {
                                        ExceptionProcessor.processException(th);
                                    } catch (Throwable th2) {
                                        ExceptionProcessor.processException(th2);
                                    }
                                }
                            }

                            public void a(Void r1) {
                                try {
                                    countDownLatch.countDown();
                                } catch (Throwable th) {
                                    try {
                                        ExceptionProcessor.processException(th);
                                    } catch (Throwable th2) {
                                        ExceptionProcessor.processException(th2);
                                    }
                                }
                            }

                            @Override // com.mobile.auth.gatewayauth.manager.RequestCallback
                            public /* synthetic */ void onError(Void r1) {
                                try {
                                    a(r1);
                                } catch (Throwable th) {
                                    try {
                                        ExceptionProcessor.processException(th);
                                    } catch (Throwable th2) {
                                        ExceptionProcessor.processException(th2);
                                    }
                                }
                            }

                            @Override // com.mobile.auth.gatewayauth.manager.RequestCallback
                            public /* synthetic */ void onSuccess(ConfigRule configRule) {
                                try {
                                    a(configRule);
                                } catch (Throwable th) {
                                    try {
                                        ExceptionProcessor.processException(th);
                                    } catch (Throwable th2) {
                                        ExceptionProcessor.processException(th2);
                                    }
                                }
                            }
                        });
                        try {
                            countDownLatch.await(3000L, TimeUnit.MILLISECONDS);
                        } catch (InterruptedException e) {
                            e.printStackTrace();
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
                return null;
            } catch (Throwable th2) {
                ExceptionProcessor.processException(th2);
                return null;
            }
        }
    }

    public static PhoneNumberAuthHelperProxy getInstance(Context context, TokenResultListener tokenResultListener) {
        try {
            if (a == null && context != null) {
                synchronized (PhoneNumberAuthHelperProxy.class) {
                    if (a == null) {
                        a = new PhoneNumberAuthHelperProxy(context, tokenResultListener);
                    }
                }
            }
            a.setAuthListener(tokenResultListener);
            return a;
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

    /*  JADX ERROR: JadxRuntimeException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxRuntimeException: Can't find top splitter block for handler:B:8:0x0009
        	at jadx.core.utils.BlockUtils.getTopSplitterForHandler(BlockUtils.java:1178)
        	at jadx.core.dex.visitors.regions.maker.ExcHandlersRegionMaker.collectHandlerRegions(ExcHandlersRegionMaker.java:53)
        	at jadx.core.dex.visitors.regions.maker.ExcHandlersRegionMaker.process(ExcHandlersRegionMaker.java:38)
        	at jadx.core.dex.visitors.regions.RegionMakerVisitor.visit(RegionMakerVisitor.java:27)
        */
    /* JADX WARN: Unreachable blocks removed: 7, instructions: 7 */
    public static java.lang.String getVersion() {
        /*
            java.lang.String r0 = "2.14.14"
            return r0
        L3:
            r0 = move-exception
            r1 = 0
            com.mobile.auth.gatewayauth.ExceptionProcessor.processException(r0)     // Catch: java.lang.Throwable -> L9
            return r1
        L9:
            r0 = move-exception
            com.mobile.auth.gatewayauth.ExceptionProcessor.processException(r0)
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.mobile.auth.gatewayauth.PhoneNumberAuthHelperProxy.getVersion():java.lang.String");
    }

    static /* synthetic */ com.mobile.auth.gatewayauth.manager.e h(PhoneNumberAuthHelperProxy phoneNumberAuthHelperProxy) {
        try {
            return phoneNumberAuthHelperProxy.h;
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

    private void h() {
        Context contextE;
        String strB;
        try {
            String dispatch = UTSharedPreferencesHelper.readDispatch(this.c.e(), this.e.b());
            if (TextUtils.isEmpty(dispatch)) {
                this.e.a((DispatchInfoItem) null);
                this.e.b((DispatchInfoItem) null);
                this.e.c(null);
                this.e.a(0L);
                this.h.a(this.e, false, true);
                com.mobile.auth.gatewayauth.utils.d.a().b(true);
                com.mobile.auth.gatewayauth.utils.d.a().c(false);
                f();
                return;
            }
            try {
                JSONObject jSONObject = new JSONObject(dispatch);
                if (System.currentTimeMillis() - jSONObject.optLong("time") >= 889032704) {
                    this.e.a((DispatchInfoItem) null);
                    this.e.b((DispatchInfoItem) null);
                    this.e.c(null);
                    this.e.a(0L);
                    com.mobile.auth.gatewayauth.utils.d.a().b(true);
                    com.mobile.auth.gatewayauth.utils.d.a().c(false);
                    UTSharedPreferencesHelper.saveDispatch(this.c.e(), this.e.b(), "");
                    this.h.a(this.e, false, true);
                    f();
                    return;
                }
                String strOptString = jSONObject.optString("data");
                if (TextUtils.isEmpty(strOptString)) {
                    com.mobile.auth.gatewayauth.utils.d.a().b(true);
                    com.mobile.auth.gatewayauth.utils.d.a().c(false);
                    UTSharedPreferencesHelper.saveDispatch(this.c.e(), this.e.b(), "");
                    return;
                }
                List jsonArray2JsonerList = JSONUtils.parseJsonArray2JsonerList(CryptUtil.decryptBy3DesAndBase64(strOptString, PackageUtils.getPackageName(this.c.e()) + PackageUtils.getSign(this.c.e())), new JsonType<DispatchInfoItem>() { // from class: com.mobile.auth.gatewayauth.PhoneNumberAuthHelperProxy.25
                });
                ArrayList arrayList = new ArrayList();
                ArrayList arrayList2 = new ArrayList();
                ArrayList arrayList3 = new ArrayList();
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                LinkedHashMap linkedHashMap2 = new LinkedHashMap();
                LinkedHashMap linkedHashMap3 = new LinkedHashMap();
                int iRandom = (int) (Math.random() * 100.0d);
                int i = 0;
                int i2 = 0;
                int i3 = 0;
                for (int i4 = 0; i4 < jsonArray2JsonerList.size(); i4++) {
                    DispatchInfoItem dispatchInfoItem = (DispatchInfoItem) jsonArray2JsonerList.get(i4);
                    int dispatchRatio = dispatchInfoItem.getDispatchRatio();
                    if (dispatchInfoItem.getOperator() == 1) {
                        int i5 = dispatchRatio + i;
                        if (i5 >= iRandom) {
                            int i6 = i5 - iRandom;
                            linkedHashMap3.put(Integer.valueOf(i6), dispatchInfoItem);
                            arrayList3.add(Integer.valueOf(i6));
                        }
                        i = i5;
                    } else if (dispatchInfoItem.getOperator() == 2) {
                        int i7 = dispatchRatio + i2;
                        if (i7 >= iRandom) {
                            int i8 = i7 - iRandom;
                            linkedHashMap2.put(Integer.valueOf(i8), dispatchInfoItem);
                            arrayList2.add(Integer.valueOf(i8));
                        }
                        i2 = i7;
                    } else if (dispatchInfoItem.getOperator() == 3) {
                        int i9 = dispatchRatio + i3;
                        if (i9 >= iRandom) {
                            int i10 = i9 - iRandom;
                            linkedHashMap.put(Integer.valueOf(i10), dispatchInfoItem);
                            arrayList.add(Integer.valueOf(i10));
                        }
                        i3 = i9;
                    }
                }
                if (!linkedHashMap3.isEmpty()) {
                    if (linkedHashMap3.size() > 1) {
                        Collections.sort(arrayList3, new Comparator<Integer>() { // from class: com.mobile.auth.gatewayauth.PhoneNumberAuthHelperProxy.26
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
                        });
                    }
                    DispatchInfoItem dispatchInfoItem2 = (DispatchInfoItem) linkedHashMap3.get(arrayList3.get(0));
                    this.e.a(dispatchInfoItem2);
                    this.j.a("dispatchinfo:", "本地存储移动调度信息移动随机到：" + dispatchInfoItem2.toJson());
                    this.e.a(System.currentTimeMillis());
                }
                if (!linkedHashMap2.isEmpty()) {
                    if (linkedHashMap2.size() > 1) {
                        Collections.sort(arrayList2, new Comparator<Integer>() { // from class: com.mobile.auth.gatewayauth.PhoneNumberAuthHelperProxy.27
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
                        });
                    }
                    this.e.b((DispatchInfoItem) linkedHashMap2.get(arrayList2.get(0)));
                    this.e.a(System.currentTimeMillis());
                }
                if (!linkedHashMap.isEmpty()) {
                    if (linkedHashMap.size() > 1) {
                        Collections.sort(arrayList, new Comparator<Integer>() { // from class: com.mobile.auth.gatewayauth.PhoneNumberAuthHelperProxy.28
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
                        });
                    }
                    this.e.c((DispatchInfoItem) linkedHashMap.get(arrayList.get(0)));
                    this.e.a(System.currentTimeMillis());
                }
                this.h.a(this.e, true, true);
            } catch (JSONException e) {
                e.printStackTrace();
                this.e.a((DispatchInfoItem) null);
                this.e.b((DispatchInfoItem) null);
                this.e.c(null);
                this.e.a(0L);
                this.h.a(this.e, false, true);
                com.mobile.auth.gatewayauth.utils.d.a().b(true);
                com.mobile.auth.gatewayauth.utils.d.a().c(false);
                contextE = this.c.e();
                strB = this.e.b();
                UTSharedPreferencesHelper.saveDispatch(contextE, strB, "");
            } catch (Exception e2) {
                e2.printStackTrace();
                this.e.a((DispatchInfoItem) null);
                this.e.b((DispatchInfoItem) null);
                this.e.c(null);
                this.e.a(0L);
                com.mobile.auth.gatewayauth.utils.d.a().b(true);
                com.mobile.auth.gatewayauth.utils.d.a().c(false);
                contextE = this.c.e();
                strB = this.e.b();
                UTSharedPreferencesHelper.saveDispatch(contextE, strB, "");
            }
        } catch (Throwable th) {
            try {
                ExceptionProcessor.processException(th);
            } catch (Throwable th2) {
                ExceptionProcessor.processException(th2);
            }
        }
    }

    static /* synthetic */ Future i(PhoneNumberAuthHelperProxy phoneNumberAuthHelperProxy) {
        try {
            return phoneNumberAuthHelperProxy.i;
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

    private native void justGetLoginPhone(MonitorStruct monitorStruct, String str, int i, ResultCodeProcessor resultCodeProcessor, boolean z, RequestCallback<LoginPhoneInfo, com.mobile.auth.gatewayauth.manager.base.b> requestCallback, String str2, String str3, int i2);

    private void justGetLoginPhoneWhenUserControllVendorKey(final MonitorStruct monitorStruct, String str, int i, final ResultCodeProcessor resultCodeProcessor, boolean z, final RequestCallback<LoginPhoneInfo, com.mobile.auth.gatewayauth.manager.base.b> requestCallback, String str2, String str3, int i2) {
        try {
            monitorStruct.setApiLevel(resultCodeProcessor.getApiLevel());
            monitorStruct.putApiParam("timeout", String.valueOf(i));
            monitorStruct.setSessionId(str3);
            monitorStruct.setRequestId(str2);
            monitorStruct.setAction(this.c.f(str));
            monitorStruct.setStartTime(System.currentTimeMillis());
            monitorStruct.setVendorKey(str);
            boolean z2 = true;
            monitorStruct.setUrgency(1);
            monitorStruct.setNetworkType(com.mobile.auth.gatewayauth.utils.c.a(this.c.e(), true));
            long j = i <= 0 ? 5000 : i;
            final c cVar = new c(j, new Runnable() { // from class: com.mobile.auth.gatewayauth.PhoneNumberAuthHelperProxy.20
                @Override // java.lang.Runnable
                public void run() {
                    try {
                        requestCallback.onError(com.mobile.auth.gatewayauth.manager.base.b.a(ResultCode.CODE_ERROR_FUNCTION_TIME_OUT, "请求超时"));
                    } catch (Throwable th) {
                        try {
                            ExceptionProcessor.processException(th);
                        } catch (Throwable th2) {
                            ExceptionProcessor.processException(th2);
                        }
                    }
                }
            });
            cVar.a();
            if (this.h.a(str) == null) {
                if (cVar.d()) {
                    requestCallback.onError(com.mobile.auth.gatewayauth.manager.base.b.a(Constant.CODE_ERROR_OPERATOR_UNKNOWN_FAIL, "无法判运营商"));
                }
                this.j.e("justGetLoginPhone errorCode = ", ResultCode.CODE_ERROR_OPERATOR_UNKNOWN_FAIL, "; errorMsg = ", "无法判运营商");
                return;
            }
            if (this.d.c()) {
                if (cVar.d()) {
                    requestCallback.onError(com.mobile.auth.gatewayauth.manager.base.b.a(Constant.CODE_ERROR_FUNCTION_DEMOTE, "系统维护，功能不可用"));
                }
                this.j.e("justGetLoginPhone errorCode = ", Constant.CODE_ERROR_FUNCTION_DEMOTE, "; errorMsg = ", "系统维护，功能不可用");
                return;
            }
            CacheKey simCacheKey = this.c.getSimCacheKey(!z, str);
            com.mobile.auth.gatewayauth.utils.e.a().a(str2, "cacheKey", System.currentTimeMillis());
            if (z && !this.e.a()) {
                if (cVar.d()) {
                    requestCallback.onError(com.mobile.auth.gatewayauth.manager.base.b.a(ResultCode.CODE_ERROR_ANALYZE_SDK_INFO, ResultCode.MSG_ERROR_ANALYZE_SDK_INFO));
                }
                this.j.e("justGetLoginPhone SceneCode = null");
                return;
            }
            this.k = str;
            this.h.a(str).a(j);
            TokenMaskManager tokenMaskManager = this.f;
            RequestCallback<com.mobile.auth.gatewayauth.manager.base.b, com.mobile.auth.gatewayauth.manager.base.b> requestCallback2 = new RequestCallback<com.mobile.auth.gatewayauth.manager.base.b, com.mobile.auth.gatewayauth.manager.base.b>() { // from class: com.mobile.auth.gatewayauth.PhoneNumberAuthHelperProxy.21
                public void a(com.mobile.auth.gatewayauth.manager.base.b bVar) {
                    try {
                        if (cVar.d()) {
                            monitorStruct.setCache(String.valueOf(bVar.e()));
                            LoginPhoneInfo loginPhoneInfoH = bVar.h();
                            monitorStruct.setPhoneNumber(loginPhoneInfoH.getPhoneNumber());
                            PhoneNumberAuthHelperProxy.this.b(loginPhoneInfoH.getPhoneNumber());
                            monitorStruct.setAuthSdkCode(resultCodeProcessor.convertCode(Constant.CODE_GET_TOKEN_SUCCESS));
                            requestCallback.onSuccess(loginPhoneInfoH);
                        }
                    } catch (Throwable th) {
                        try {
                            ExceptionProcessor.processException(th);
                        } catch (Throwable th2) {
                            ExceptionProcessor.processException(th2);
                        }
                    }
                }

                public void b(com.mobile.auth.gatewayauth.manager.base.b bVar) {
                    try {
                        if (cVar.d()) {
                            monitorStruct.setCache("false");
                            monitorStruct.setCarrierFailedResultData(bVar.d());
                            PhoneNumberAuthHelperProxy.g(PhoneNumberAuthHelperProxy.this).e("justGetLoginPhone failed!", bVar.i());
                            requestCallback.onError(bVar);
                        }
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
                        b(bVar);
                    } catch (Throwable th) {
                        try {
                            ExceptionProcessor.processException(th);
                        } catch (Throwable th2) {
                            ExceptionProcessor.processException(th2);
                        }
                    }
                }

                @Override // com.mobile.auth.gatewayauth.manager.RequestCallback
                public /* synthetic */ void onSuccess(com.mobile.auth.gatewayauth.manager.base.b bVar) {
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
            };
            VendorSdkInfoManager vendorSdkInfoManager = this.e;
            if (z) {
                z2 = false;
            }
            tokenMaskManager.updateMask(j, str, requestCallback2, simCacheKey, i2, vendorSdkInfoManager.a(z2), str2, str3);
        } catch (Throwable th) {
            try {
                ExceptionProcessor.processException(th);
            } catch (Throwable th2) {
                ExceptionProcessor.processException(th2);
            }
        }
    }

    private native void justGetLoginToken(long j, TokenResultListener tokenResultListener, ResultCodeProcessor resultCodeProcessor);

    private native void justGetToken(int i, ResultCodeProcessor resultCodeProcessor, boolean z, TokenResultListener tokenResultListener);

    private void justPreLogin(long j, final PreLoginResultListener preLoginResultListener, final ResultCodeProcessor resultCodeProcessor, boolean z, boolean z2) {
        int i;
        String str;
        String str2;
        try {
            final String strJ = this.g.j();
            String strF = this.g.f();
            long j2 = j <= 0 ? 5000L : j;
            final String strB = this.c.b(this.e.b());
            final String strC = this.c.c(strB);
            final MonitorStruct monitorStruct = new MonitorStruct();
            monitorStruct.setApiLevel(resultCodeProcessor.getApiLevel());
            monitorStruct.putApiParam("timeout", String.valueOf(j2));
            monitorStruct.setSessionId(strF);
            monitorStruct.setRequestId(strJ);
            monitorStruct.setStartTime(System.currentTimeMillis());
            monitorStruct.setVendorKey(strB);
            monitorStruct.setAction(this.c.d(strB));
            monitorStruct.setVendorSubKey(a(strB));
            monitorStruct.setUrgency(1);
            monitorStruct.setNetworkType(com.mobile.auth.gatewayauth.utils.c.a(this.c.e(), true));
            if (preLoginResultListener == null) {
                a(Constant.CODE_ERROR_UNKNOWN_FAIL, "PreLoginResultListener is null", com.mobile.auth.gatewayauth.utils.a.a(Constant.CODE_ERROR_UNKNOWN_FAIL, "PreLoginResultListener is null"), strB, (TokenResultListener) null, resultCodeProcessor, monitorStruct, strJ);
                this.j.e("accelerateLoginPage errorMsg = PreLoginResultListener is null");
                return;
            }
            final TokenResultListener tokenResultListener = new TokenResultListener() { // from class: com.mobile.auth.gatewayauth.PhoneNumberAuthHelperProxy.29
                @Override // com.mobile.auth.gatewayauth.TokenResultListener
                public void onTokenFailed(String str3) {
                    try {
                        preLoginResultListener.onTokenFailed(strC, str3);
                    } catch (Throwable th) {
                        try {
                            ExceptionProcessor.processException(th);
                        } catch (Throwable th2) {
                            ExceptionProcessor.processException(th2);
                        }
                    }
                }

                @Override // com.mobile.auth.gatewayauth.TokenResultListener
                public void onTokenSuccess(String str3) {
                    try {
                        preLoginResultListener.onTokenSuccess(strC);
                    } catch (Throwable th) {
                        try {
                            ExceptionProcessor.processException(th);
                        } catch (Throwable th2) {
                            ExceptionProcessor.processException(th2);
                        }
                    }
                }
            };
            final c cVar = new c(j2, new Runnable() { // from class: com.mobile.auth.gatewayauth.PhoneNumberAuthHelperProxy.30
                @Override // java.lang.Runnable
                public void run() {
                    try {
                        PhoneNumberAuthHelperProxy.a(PhoneNumberAuthHelperProxy.this, ResultCode.CODE_ERROR_FUNCTION_TIME_OUT, "请求超时", com.mobile.auth.gatewayauth.utils.a.a(ResultCode.CODE_ERROR_FUNCTION_TIME_OUT, "请求超时"), strB, tokenResultListener, resultCodeProcessor, monitorStruct, strJ);
                        PhoneNumberAuthHelperProxy.g(PhoneNumberAuthHelperProxy.this).e("justPreLogin errorCode = ", ResultCode.CODE_ERROR_FUNCTION_TIME_OUT, "; errorMsg = ", "请求超时", "; action = ", monitorStruct.getAction());
                    } catch (Throwable th) {
                        try {
                            ExceptionProcessor.processException(th);
                        } catch (Throwable th2) {
                            ExceptionProcessor.processException(th2);
                        }
                    }
                }
            });
            cVar.a();
            TokenRet tokenRetA = this.c.a(resultCodeProcessor, false, strB);
            if (tokenRetA != null && cVar.d()) {
                a(tokenRetA.getCode(), tokenRetA.getMsg(), com.mobile.auth.gatewayauth.utils.a.a(tokenRetA.getCode(), tokenRetA.getMsg()), strB, tokenResultListener, resultCodeProcessor, monitorStruct, strJ);
                this.j.e("justPreLogin errorCode = ", tokenRetA.getCode(), "; errorMsg = ", tokenRetA.getMsg(), "; action = ", monitorStruct.getAction());
                return;
            }
            if (z && !this.e.a()) {
                this.j.e("justGetToken SceneCode = null");
                if (cVar.d()) {
                    a(ResultCode.CODE_ERROR_ANALYZE_SDK_INFO, ResultCode.MSG_ERROR_ANALYZE_SDK_INFO, com.mobile.auth.gatewayauth.utils.a.a(ResultCode.CODE_ERROR_ANALYZE_SDK_INFO, ResultCode.MSG_ERROR_ANALYZE_SDK_INFO), strC, tokenResultListener, resultCodeProcessor, monitorStruct, strJ);
                    return;
                }
                return;
            }
            com.mobile.auth.gatewayauth.manager.a aVarA = this.h.a(strB);
            if (aVarA == null) {
                if (cVar.d()) {
                    str = "justPreLogin errorCode = ";
                    str2 = "; errorMsg = ";
                    a(ResultCode.CODE_ERROR_OPERATOR_UNKNOWN_FAIL, "无法判运营商", com.mobile.auth.gatewayauth.utils.a.a(ResultCode.CODE_ERROR_OPERATOR_UNKNOWN_FAIL, "无法判运营商"), strB, tokenResultListener, resultCodeProcessor, monitorStruct, strJ);
                } else {
                    str = "justPreLogin errorCode = ";
                    str2 = "; errorMsg = ";
                }
                this.j.e(str, ResultCode.CODE_ERROR_OPERATOR_UNKNOWN_FAIL, str2, "无法判运营商");
                return;
            }
            if (!this.d.c()) {
                if (!z2) {
                    aVarA.a(j2);
                    this.f.updateMask(j2, strB, new RequestCallback<com.mobile.auth.gatewayauth.manager.base.b, com.mobile.auth.gatewayauth.manager.base.b>() { // from class: com.mobile.auth.gatewayauth.PhoneNumberAuthHelperProxy.31
                        public void a(com.mobile.auth.gatewayauth.manager.base.b bVar) {
                            try {
                                if (cVar.d()) {
                                    monitorStruct.setCache(String.valueOf(bVar.e()));
                                    monitorStruct.setAuthSdkCode(resultCodeProcessor.convertCode(Constant.CODE_GET_TOKEN_SUCCESS));
                                    PhoneNumberAuthHelperProxy.a(PhoneNumberAuthHelperProxy.this, true, false, "", strC, monitorStruct, tokenResultListener);
                                }
                            } catch (Throwable th) {
                                try {
                                    ExceptionProcessor.processException(th);
                                } catch (Throwable th2) {
                                    ExceptionProcessor.processException(th2);
                                }
                            }
                        }

                        public void b(com.mobile.auth.gatewayauth.manager.base.b bVar) {
                            try {
                                if (cVar.d()) {
                                    monitorStruct.setCache("false");
                                    monitorStruct.setCarrierFailedResultData(bVar.d());
                                    PhoneNumberAuthHelperProxy.a(PhoneNumberAuthHelperProxy.this, bVar.b(), bVar.c(), bVar.g(), strB, tokenResultListener, resultCodeProcessor, monitorStruct, strJ);
                                }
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
                                b(bVar);
                            } catch (Throwable th) {
                                try {
                                    ExceptionProcessor.processException(th);
                                } catch (Throwable th2) {
                                    ExceptionProcessor.processException(th2);
                                }
                            }
                        }

                        @Override // com.mobile.auth.gatewayauth.manager.RequestCallback
                        public /* synthetic */ void onSuccess(com.mobile.auth.gatewayauth.manager.base.b bVar) {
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
                    }, this.c.getSimCacheKey(!z, strB), 6, this.e.a(!z), strJ, strF);
                    return;
                } else {
                    if (cVar.d()) {
                        a(ResultCode.CODE_ERROR_CALL_PRE_LOGIN_IN_AUTH_PAGE, ResultCode.MSG_ERROR_CALL_PRE_LOGIN_IN_AUTH_PAGE, com.mobile.auth.gatewayauth.utils.a.a(ResultCode.CODE_ERROR_CALL_PRE_LOGIN_IN_AUTH_PAGE, ResultCode.MSG_ERROR_CALL_PRE_LOGIN_IN_AUTH_PAGE), strB, tokenResultListener, resultCodeProcessor, monitorStruct, strJ);
                    }
                    this.j.e("Auth page has been showing!");
                    return;
                }
            }
            if (cVar.d()) {
                i = 6;
                a(Constant.CODE_ERROR_FUNCTION_DEMOTE, "系统维护，功能不可用", com.mobile.auth.gatewayauth.utils.a.a(Constant.CODE_ERROR_FUNCTION_DEMOTE, "系统维护，功能不可用"), strB, tokenResultListener, resultCodeProcessor, monitorStruct, strJ);
            } else {
                i = 6;
            }
            com.mobile.auth.o.a aVar = this.j;
            String[] strArr = new String[i];
            strArr[0] = "justPreLogin errorCode = ";
            strArr[1] = Constant.CODE_ERROR_FUNCTION_DEMOTE;
            strArr[2] = "; errorMsg = ";
            strArr[3] = "系统维护，功能不可用";
            strArr[4] = "; action = ";
            strArr[5] = monitorStruct.getAction();
            aVar.e(strArr);
        } catch (Throwable th) {
            try {
                ExceptionProcessor.processException(th);
            } catch (Throwable th2) {
                ExceptionProcessor.processException(th2);
            }
        }
    }

    private native void justPreVerify(long j, PreLoginResultListener preLoginResultListener);

    protected SystemManager a() {
        try {
            return this.c;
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

    /* JADX WARN: Removed duplicated region for block: B:22:0x003f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public String a(String str) {
        char c;
        try {
            if ("unknown".equalsIgnoreCase(str)) {
                return "";
            }
            int iHashCode = str.hashCode();
            if (iHashCode != -1350608857) {
                if (iHashCode != 95009260) {
                    c = (iHashCode == 880617272 && str.equals(Constant.VENDOR_CMCC)) ? (char) 0 : (char) 65535;
                } else if (str.equals(Constant.VENDOR_CUCC)) {
                    c = 1;
                }
            } else if (str.equals(Constant.VENDOR_CTCC)) {
                c = 2;
            }
            return c != 0 ? c != 1 ? c != 2 ? "" : this.e.f() == null ? Constant.VENDOR_CTCC_TYPE1 : this.e.f().getSupplierSdkType() : this.e.e() == null ? Constant.VENDOR_CUCC_TYPE1 : this.e.e().getSupplierSdkType() : this.e.d() == null ? Constant.VENDOR_CMCC_TYPE1 : this.e.d().getSupplierSdkType();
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

    void a(final long j, final TokenResultListener tokenResultListener, final ResultCodeProcessor resultCodeProcessor) {
        try {
            ExecutorManager.getInstance().scheduleFuture(new g.a(tokenResultListener) { // from class: com.mobile.auth.gatewayauth.PhoneNumberAuthHelperProxy.6
                @Override // com.mobile.auth.gatewayauth.utils.g.a
                protected void a() {
                    try {
                        PhoneNumberAuthHelperProxy.a(PhoneNumberAuthHelperProxy.this, j, tokenResultListener, resultCodeProcessor);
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

    protected void a(String str, String str2, MonitorStruct monitorStruct, ResultCodeProcessor resultCodeProcessor, TokenResultListener tokenResultListener) {
        if (tokenResultListener == null) {
            return;
        }
        try {
            TokenRet tokenRetConvertErrorInfo = resultCodeProcessor.convertErrorInfo(Constant.CODE_GET_TOKEN_SUCCESS, "获取token成功", str2);
            tokenRetConvertErrorInfo.setToken(str);
            tokenRetConvertErrorInfo.setRequestId(monitorStruct.getRequestId());
            monitorStruct.setPerformanceTrace(com.mobile.auth.gatewayauth.utils.e.a().a(monitorStruct.getRequestId()));
            monitorStruct.setAccessCode(str);
            monitorStruct.setAuthSdkCode(tokenRetConvertErrorInfo.getCode());
            a(true, true, "", tokenRetConvertErrorInfo.toJsonString(), monitorStruct, tokenResultListener);
        } catch (Throwable th) {
            try {
                ExceptionProcessor.processException(th);
            } catch (Throwable th2) {
                ExceptionProcessor.processException(th2);
            }
        }
    }

    protected void a(boolean z, boolean z2, String str, String str2, String str3, String str4, MonitorStruct monitorStruct, TokenResultListener tokenResultListener, ResultCodeProcessor resultCodeProcessor, String str5) {
        try {
            TokenRet tokenRetConvertErrorInfo = resultCodeProcessor.convertErrorInfo(str, str2, str4);
            if (monitorStruct != null) {
                monitorStruct.setPerformanceTrace(com.mobile.auth.gatewayauth.utils.e.a().a(str5));
                monitorStruct.setAuthSdkCode(tokenRetConvertErrorInfo.getCode());
                tokenRetConvertErrorInfo.setCarrierFailedResultData(monitorStruct.getCarrierFailedResultData());
            }
            tokenRetConvertErrorInfo.setRequestId(str5);
            a(z, z2, str3, tokenRetConvertErrorInfo.toJsonString(), monitorStruct, tokenResultListener);
        } catch (Throwable th) {
            try {
                ExceptionProcessor.processException(th);
            } catch (Throwable th2) {
                ExceptionProcessor.processException(th2);
            }
        }
    }

    public void accelerateLoginPage(final int i, final PreLoginResultListener preLoginResultListener, final boolean z) {
        try {
            ExecutorManager.getInstance().scheduleFuture(new g.a(this.b) { // from class: com.mobile.auth.gatewayauth.PhoneNumberAuthHelperProxy.11
                @Override // com.mobile.auth.gatewayauth.utils.g.a
                protected void a() {
                    try {
                        PhoneNumberAuthHelperProxy phoneNumberAuthHelperProxy = PhoneNumberAuthHelperProxy.this;
                        PhoneNumberAuthHelperProxy.a(phoneNumberAuthHelperProxy, i, preLoginResultListener, PhoneNumberAuthHelperProxy.f(phoneNumberAuthHelperProxy), true, z);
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

    public void accelerateVerify(final int i, final PreLoginResultListener preLoginResultListener) {
        try {
            ExecutorManager.getInstance().scheduleFuture(new g.a(new TokenResultListener() { // from class: com.mobile.auth.gatewayauth.PhoneNumberAuthHelperProxy.13
                @Override // com.mobile.auth.gatewayauth.TokenResultListener
                public void onTokenFailed(String str) {
                    try {
                        PreLoginResultListener preLoginResultListener2 = preLoginResultListener;
                        if (preLoginResultListener2 != null) {
                            preLoginResultListener2.onTokenFailed("", str);
                        }
                    } catch (Throwable th) {
                        try {
                            ExceptionProcessor.processException(th);
                        } catch (Throwable th2) {
                            ExceptionProcessor.processException(th2);
                        }
                    }
                }

                @Override // com.mobile.auth.gatewayauth.TokenResultListener
                public void onTokenSuccess(String str) {
                }
            }) { // from class: com.mobile.auth.gatewayauth.PhoneNumberAuthHelperProxy.14
                @Override // com.mobile.auth.gatewayauth.utils.g.a
                protected void a() {
                    try {
                        PhoneNumberAuthHelperProxy.a(PhoneNumberAuthHelperProxy.this, i, preLoginResultListener);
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

    protected com.mobile.auth.gatewayauth.manager.d b() {
        try {
            return this.g;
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

    public synchronized void b(String str) {
        try {
            this.m = str;
        } catch (Throwable th) {
            try {
                ExceptionProcessor.processException(th);
            } catch (Throwable th2) {
                ExceptionProcessor.processException(th2);
            }
        }
    }

    protected com.mobile.auth.o.a c() {
        try {
            return this.j;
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

    public void checkEnvAvailable(final int i, final TokenResultListener tokenResultListener) {
        try {
            ExecutorManager.getInstance().scheduleFuture(new g.a() { // from class: com.mobile.auth.gatewayauth.PhoneNumberAuthHelperProxy.4
                /* JADX WARN: Removed duplicated region for block: B:73:0x02b1 A[Catch: all -> 0x030a, TryCatch #5 {all -> 0x030a, blocks: (B:3:0x0006, B:9:0x003e, B:11:0x0049, B:17:0x00a3, B:19:0x00ae, B:28:0x0103, B:30:0x010e, B:35:0x015e, B:37:0x0169, B:48:0x01cc, B:50:0x01d7, B:62:0x026c, B:71:0x02a6, B:73:0x02b1, B:55:0x0221, B:57:0x022c, B:74:0x02d8, B:76:0x02e3, B:77:0x0309), top: B:87:0x0006 }] */
                /* JADX WARN: Removed duplicated region for block: B:98:? A[RETURN, SYNTHETIC] */
                @Override // com.mobile.auth.gatewayauth.utils.g.a
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                */
                protected void a() {
                    int i2;
                    TokenRet tokenRetConvertErrorInfo;
                    try {
                        String strB = PhoneNumberAuthHelperProxy.a(PhoneNumberAuthHelperProxy.this).b(PhoneNumberAuthHelperProxy.d(PhoneNumberAuthHelperProxy.this).b());
                        String strJ = PhoneNumberAuthHelperProxy.e(PhoneNumberAuthHelperProxy.this).j();
                        TokenRet tokenRet = null;
                        try {
                            try {
                                int i3 = i;
                                if (i3 != 1 && i3 != 2) {
                                    TokenRet tokenRetConvertErrorInfo2 = PhoneNumberAuthHelperProxy.f(PhoneNumberAuthHelperProxy.this).convertErrorInfo("600025", ResultCode.MSG_ERROR_INVALID_PARAM, strB);
                                    PhoneNumberAuthHelperProxy.g(PhoneNumberAuthHelperProxy.this).c();
                                    if (tokenRetConvertErrorInfo2 != null) {
                                        PhoneNumberAuthHelperProxy.this.a(false, false, tokenRetConvertErrorInfo2.getCode(), tokenRetConvertErrorInfo2.getMsg(), com.mobile.auth.gatewayauth.utils.a.a(tokenRetConvertErrorInfo2.getCode(), tokenRetConvertErrorInfo2.getMsg()), strB, null, tokenResultListener, PhoneNumberAuthHelperProxy.f(PhoneNumberAuthHelperProxy.this), strJ);
                                        return;
                                    }
                                    return;
                                }
                                TokenRet tokenRetA = PhoneNumberAuthHelperProxy.a(PhoneNumberAuthHelperProxy.this).a(PhoneNumberAuthHelperProxy.f(PhoneNumberAuthHelperProxy.this), true, strB);
                                if (tokenRetA == null) {
                                    if (!PhoneNumberAuthHelperProxy.d(PhoneNumberAuthHelperProxy.this).a()) {
                                        TokenRet tokenRetConvertErrorInfo3 = PhoneNumberAuthHelperProxy.f(PhoneNumberAuthHelperProxy.this).convertErrorInfo(ResultCode.CODE_ERROR_ANALYZE_SDK_INFO, ResultCode.MSG_ERROR_ANALYZE_SDK_INFO, strB);
                                        PhoneNumberAuthHelperProxy.g(PhoneNumberAuthHelperProxy.this).e("checkEnvAvailable errorCode = ", ResultCode.CODE_ERROR_ANALYZE_SDK_INFO, "; errorMsg = ", ResultCode.MSG_ERROR_ANALYZE_SDK_INFO);
                                        PhoneNumberAuthHelperProxy.g(PhoneNumberAuthHelperProxy.this).c();
                                        if (tokenRetConvertErrorInfo3 != null) {
                                            PhoneNumberAuthHelperProxy.this.a(false, false, tokenRetConvertErrorInfo3.getCode(), tokenRetConvertErrorInfo3.getMsg(), com.mobile.auth.gatewayauth.utils.a.a(tokenRetConvertErrorInfo3.getCode(), tokenRetConvertErrorInfo3.getMsg()), strB, null, tokenResultListener, PhoneNumberAuthHelperProxy.f(PhoneNumberAuthHelperProxy.this), strJ);
                                            return;
                                        }
                                        return;
                                    }
                                    if (PhoneNumberAuthHelperProxy.h(PhoneNumberAuthHelperProxy.this).a(strB) == null) {
                                        TokenRet tokenRetConvertErrorInfo4 = PhoneNumberAuthHelperProxy.f(PhoneNumberAuthHelperProxy.this).convertErrorInfo(ResultCode.CODE_ERROR_OPERATOR_UNKNOWN_FAIL, "无法判运营商", strB);
                                        PhoneNumberAuthHelperProxy.g(PhoneNumberAuthHelperProxy.this).e("checkEnvAvailable failed! Unsupported Vendor!");
                                        PhoneNumberAuthHelperProxy.g(PhoneNumberAuthHelperProxy.this).c();
                                        if (tokenRetConvertErrorInfo4 != null) {
                                            PhoneNumberAuthHelperProxy.this.a(false, false, tokenRetConvertErrorInfo4.getCode(), tokenRetConvertErrorInfo4.getMsg(), com.mobile.auth.gatewayauth.utils.a.a(tokenRetConvertErrorInfo4.getCode(), tokenRetConvertErrorInfo4.getMsg()), strB, null, tokenResultListener, PhoneNumberAuthHelperProxy.f(PhoneNumberAuthHelperProxy.this), strJ);
                                            return;
                                        }
                                        return;
                                    }
                                    if (PhoneNumberAuthHelperProxy.i(PhoneNumberAuthHelperProxy.this) != null) {
                                        PhoneNumberAuthHelperProxy.i(PhoneNumberAuthHelperProxy.this).get();
                                    }
                                    if (i == 1) {
                                        if (PhoneNumberAuthHelperProxy.b(PhoneNumberAuthHelperProxy.this).b()) {
                                            TokenRet tokenRetConvertErrorInfo5 = PhoneNumberAuthHelperProxy.f(PhoneNumberAuthHelperProxy.this).convertErrorInfo(ResultCode.CODE_ERROR_FUNCTION_DEMOTE, "系统维护，功能不可用", strB);
                                            PhoneNumberAuthHelperProxy.g(PhoneNumberAuthHelperProxy.this).e("checkEnvAvailable errorCode = ", ResultCode.CODE_ERROR_FUNCTION_DEMOTE, "; errorMsg = ", "系统维护，功能不可用");
                                            PhoneNumberAuthHelperProxy.g(PhoneNumberAuthHelperProxy.this).c();
                                            if (tokenRetConvertErrorInfo5 != null) {
                                                PhoneNumberAuthHelperProxy.this.a(false, false, tokenRetConvertErrorInfo5.getCode(), tokenRetConvertErrorInfo5.getMsg(), com.mobile.auth.gatewayauth.utils.a.a(tokenRetConvertErrorInfo5.getCode(), tokenRetConvertErrorInfo5.getMsg()), strB, null, tokenResultListener, PhoneNumberAuthHelperProxy.f(PhoneNumberAuthHelperProxy.this), strJ);
                                                return;
                                            }
                                            return;
                                        }
                                    } else if (PhoneNumberAuthHelperProxy.b(PhoneNumberAuthHelperProxy.this).c()) {
                                        TokenRet tokenRetConvertErrorInfo6 = PhoneNumberAuthHelperProxy.f(PhoneNumberAuthHelperProxy.this).convertErrorInfo(ResultCode.CODE_ERROR_FUNCTION_DEMOTE, "系统维护，功能不可用", strB);
                                        PhoneNumberAuthHelperProxy.g(PhoneNumberAuthHelperProxy.this).e("checkEnvAvailable errorCode = ", ResultCode.CODE_ERROR_FUNCTION_DEMOTE, "; errorMsg = ", "系统维护，功能不可用");
                                        PhoneNumberAuthHelperProxy.g(PhoneNumberAuthHelperProxy.this).c();
                                        if (tokenRetConvertErrorInfo6 != null) {
                                            PhoneNumberAuthHelperProxy.this.a(false, false, tokenRetConvertErrorInfo6.getCode(), tokenRetConvertErrorInfo6.getMsg(), com.mobile.auth.gatewayauth.utils.a.a(tokenRetConvertErrorInfo6.getCode(), tokenRetConvertErrorInfo6.getMsg()), strB, null, tokenResultListener, PhoneNumberAuthHelperProxy.f(PhoneNumberAuthHelperProxy.this), strJ);
                                            return;
                                        }
                                        return;
                                    }
                                    PhoneNumberAuthHelperProxy phoneNumberAuthHelperProxy = PhoneNumberAuthHelperProxy.this;
                                    i2 = 2;
                                    try {
                                        phoneNumberAuthHelperProxy.a(true, false, ResultCode.CODE_ERROR_ENV_CHECK_SUCCESS, ResultCode.MSG_ERROR_ENV_CHECK_SUCCESS, "", strB, null, tokenResultListener, PhoneNumberAuthHelperProxy.f(phoneNumberAuthHelperProxy), strJ);
                                        PhoneNumberAuthHelperProxy.g(PhoneNumberAuthHelperProxy.this).c();
                                        return;
                                    } catch (Exception e) {
                                        e = e;
                                        e.printStackTrace();
                                        tokenRetConvertErrorInfo = PhoneNumberAuthHelperProxy.f(PhoneNumberAuthHelperProxy.this).convertErrorInfo(ResultCode.CODE_ERROR_UNKNOWN_FAIL, ExecutorManager.getErrorInfoFromException(e), strB);
                                        com.mobile.auth.o.a aVarG = PhoneNumberAuthHelperProxy.g(PhoneNumberAuthHelperProxy.this);
                                        String[] strArr = new String[i2];
                                        strArr[0] = "checkEnvAvailable exception:";
                                        strArr[1] = tokenRetConvertErrorInfo.toJsonString();
                                        aVarG.e(strArr);
                                        PhoneNumberAuthHelperProxy.g(PhoneNumberAuthHelperProxy.this).c();
                                        if (tokenRetConvertErrorInfo == null) {
                                            PhoneNumberAuthHelperProxy.this.a(false, false, tokenRetConvertErrorInfo.getCode(), tokenRetConvertErrorInfo.getMsg(), com.mobile.auth.gatewayauth.utils.a.a(tokenRetConvertErrorInfo.getCode(), tokenRetConvertErrorInfo.getMsg()), strB, null, tokenResultListener, PhoneNumberAuthHelperProxy.f(PhoneNumberAuthHelperProxy.this), strJ);
                                            return;
                                        }
                                        return;
                                    }
                                }
                                try {
                                    PhoneNumberAuthHelperProxy.g(PhoneNumberAuthHelperProxy.this).e("checkEnvAvailable errorCode = ", tokenRetA.getCode(), "; errorMsg = ", tokenRetA.getMsg());
                                    PhoneNumberAuthHelperProxy.g(PhoneNumberAuthHelperProxy.this).c();
                                    if (tokenRetA != null) {
                                        PhoneNumberAuthHelperProxy.this.a(false, false, tokenRetA.getCode(), tokenRetA.getMsg(), com.mobile.auth.gatewayauth.utils.a.a(tokenRetA.getCode(), tokenRetA.getMsg()), strB, null, tokenResultListener, PhoneNumberAuthHelperProxy.f(PhoneNumberAuthHelperProxy.this), strJ);
                                    }
                                } catch (Exception e2) {
                                    e = e2;
                                    i2 = 2;
                                    e.printStackTrace();
                                    tokenRetConvertErrorInfo = PhoneNumberAuthHelperProxy.f(PhoneNumberAuthHelperProxy.this).convertErrorInfo(ResultCode.CODE_ERROR_UNKNOWN_FAIL, ExecutorManager.getErrorInfoFromException(e), strB);
                                    com.mobile.auth.o.a aVarG2 = PhoneNumberAuthHelperProxy.g(PhoneNumberAuthHelperProxy.this);
                                    String[] strArr2 = new String[i2];
                                    strArr2[0] = "checkEnvAvailable exception:";
                                    strArr2[1] = tokenRetConvertErrorInfo.toJsonString();
                                    aVarG2.e(strArr2);
                                    PhoneNumberAuthHelperProxy.g(PhoneNumberAuthHelperProxy.this).c();
                                    if (tokenRetConvertErrorInfo == null) {
                                    }
                                } catch (Throwable th) {
                                    th = th;
                                    tokenRet = tokenRetA;
                                    PhoneNumberAuthHelperProxy.g(PhoneNumberAuthHelperProxy.this).c();
                                    if (tokenRet != null) {
                                        PhoneNumberAuthHelperProxy.this.a(false, false, tokenRet.getCode(), tokenRet.getMsg(), com.mobile.auth.gatewayauth.utils.a.a(tokenRet.getCode(), tokenRet.getMsg()), strB, null, tokenResultListener, PhoneNumberAuthHelperProxy.f(PhoneNumberAuthHelperProxy.this), strJ);
                                    }
                                    throw th;
                                }
                            } catch (Exception e3) {
                                e = e3;
                            }
                        } catch (Throwable th2) {
                            th = th2;
                        }
                    } catch (Throwable th3) {
                        try {
                            ExceptionProcessor.processException(th3);
                        } catch (Throwable th4) {
                            ExceptionProcessor.processException(th4);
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

    /* JADX WARN: Removed duplicated region for block: B:55:0x021d  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x0255  */
    @Deprecated
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public boolean checkEnvAvailable() throws Throwable {
        char c;
        int i;
        TokenRet tokenRetA;
        try {
            String strB = this.c.b(this.e.b());
            String strJ = this.g.j();
            TokenRet tokenRet = null;
            try {
                tokenRetA = this.c.a(this.l, true, strB);
                if (tokenRetA != null) {
                    if (tokenRetA == null) {
                        a(true, false, "", "", "", "", null, null, this.l, strJ);
                        return false;
                    }
                    a(false, false, tokenRetA.getCode(), tokenRetA.getMsg(), com.mobile.auth.gatewayauth.utils.a.a(tokenRetA.getCode(), tokenRetA.getMsg()), strB, null, null, this.l, strJ);
                    this.j.e("checkEnvAvailable code = ", tokenRetA.getCode(), "; msg = ", tokenRetA.getMsg());
                    return false;
                }
                c = 1;
                i = 4;
                try {
                    if (!this.e.a()) {
                        TokenRet tokenRetConvertErrorInfo = this.l.convertErrorInfo(ResultCode.CODE_ERROR_ANALYZE_SDK_INFO, ResultCode.MSG_ERROR_ANALYZE_SDK_INFO, strB);
                        this.j.e("checkEnvAvailable failed! Has no sceneCode!");
                        if (tokenRetConvertErrorInfo == null) {
                            a(true, false, "", "", "", "", null, null, this.l, strJ);
                            return false;
                        }
                        a(false, false, tokenRetConvertErrorInfo.getCode(), tokenRetConvertErrorInfo.getMsg(), com.mobile.auth.gatewayauth.utils.a.a(tokenRetConvertErrorInfo.getCode(), tokenRetConvertErrorInfo.getMsg()), strB, null, null, this.l, strJ);
                        this.j.e("checkEnvAvailable code = ", tokenRetConvertErrorInfo.getCode(), "; msg = ", tokenRetConvertErrorInfo.getMsg());
                        return false;
                    }
                    if (this.h.a(strB) != null) {
                        if (tokenRetA != null) {
                            a(false, false, tokenRetA.getCode(), tokenRetA.getMsg(), com.mobile.auth.gatewayauth.utils.a.a(tokenRetA.getCode(), tokenRetA.getMsg()), strB, null, null, this.l, strJ);
                            this.j.e("checkEnvAvailable code = ", tokenRetA.getCode(), "; msg = ", tokenRetA.getMsg());
                        } else {
                            a(true, false, "", "", "", "", null, null, this.l, strJ);
                        }
                        return true;
                    }
                    TokenRet tokenRetConvertErrorInfo2 = this.l.convertErrorInfo(ResultCode.CODE_ERROR_OPERATOR_UNKNOWN_FAIL, "无法判运营商", strB);
                    this.j.e("checkEnvAvailable failed! Unsupported Vendor!");
                    if (tokenRetConvertErrorInfo2 == null) {
                        a(true, false, "", "", "", "", null, null, this.l, strJ);
                        return false;
                    }
                    a(false, false, tokenRetConvertErrorInfo2.getCode(), tokenRetConvertErrorInfo2.getMsg(), com.mobile.auth.gatewayauth.utils.a.a(tokenRetConvertErrorInfo2.getCode(), tokenRetConvertErrorInfo2.getMsg()), strB, null, null, this.l, strJ);
                    this.j.e("checkEnvAvailable code = ", tokenRetConvertErrorInfo2.getCode(), "; msg = ", tokenRetConvertErrorInfo2.getMsg());
                    return false;
                } catch (Exception e) {
                    e = e;
                    tokenRet = tokenRetA;
                    try {
                        e.printStackTrace();
                        TokenRet tokenRetConvertErrorInfo3 = this.l.convertErrorInfo(ResultCode.CODE_ERROR_UNKNOWN_FAIL, ExecutorManager.getErrorInfoFromException(e), strB);
                        if (tokenRetConvertErrorInfo3 == null) {
                            a(true, false, "", "", "", "", null, null, this.l, strJ);
                            return false;
                        }
                        a(false, false, tokenRetConvertErrorInfo3.getCode(), tokenRetConvertErrorInfo3.getMsg(), com.mobile.auth.gatewayauth.utils.a.a(tokenRetConvertErrorInfo3.getCode(), tokenRetConvertErrorInfo3.getMsg()), strB, null, null, this.l, strJ);
                        com.mobile.auth.o.a aVar = this.j;
                        String[] strArr = new String[i];
                        strArr[0] = "checkEnvAvailable code = ";
                        strArr[c] = tokenRetConvertErrorInfo3.getCode();
                        strArr[2] = "; msg = ";
                        strArr[3] = tokenRetConvertErrorInfo3.getMsg();
                        aVar.e(strArr);
                        return false;
                    } catch (Throwable th) {
                        th = th;
                        tokenRetA = tokenRet;
                        if (tokenRetA != null) {
                            a(false, false, tokenRetA.getCode(), tokenRetA.getMsg(), com.mobile.auth.gatewayauth.utils.a.a(tokenRetA.getCode(), tokenRetA.getMsg()), strB, null, null, this.l, strJ);
                            com.mobile.auth.o.a aVar2 = this.j;
                            String[] strArr2 = new String[i];
                            strArr2[0] = "checkEnvAvailable code = ";
                            strArr2[c] = tokenRetA.getCode();
                            strArr2[2] = "; msg = ";
                            strArr2[3] = tokenRetA.getMsg();
                            aVar2.e(strArr2);
                        } else {
                            a(true, false, "", "", "", "", null, null, this.l, strJ);
                        }
                        throw th;
                    }
                } catch (Throwable th2) {
                    th = th2;
                    if (tokenRetA != null) {
                    }
                    throw th;
                }
            } catch (Exception e2) {
                e = e2;
                c = 1;
                i = 4;
            } catch (Throwable th3) {
                th = th3;
                c = 1;
                i = 4;
                tokenRetA = tokenRet;
                if (tokenRetA != null) {
                }
                throw th;
            }
        } catch (Throwable th4) {
            try {
                ExceptionProcessor.processException(th4);
                return false;
            } catch (Throwable th5) {
                ExceptionProcessor.processException(th5);
                return false;
            }
        }
    }

    public void clearPreInfo() {
        try {
            this.f.a();
        } catch (Throwable th) {
            try {
                ExceptionProcessor.processException(th);
            } catch (Throwable th2) {
                ExceptionProcessor.processException(th2);
            }
        }
    }

    protected String d() {
        try {
            return this.e.b();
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

    public String getCurrentCarrierName() {
        try {
            return this.c.d();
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

    public String getLoginMaskPhone(int i, final String str, final OnLoginPhoneListener onLoginPhoneListener, final boolean z, boolean z2, final String str2) {
        try {
            final MonitorStruct monitorStruct = new MonitorStruct();
            String strF = this.g.f();
            monitorStruct.setStartTime(System.currentTimeMillis());
            justGetLoginPhone(monitorStruct, str, i, this.l, z2, new RequestCallback<LoginPhoneInfo, com.mobile.auth.gatewayauth.manager.base.b>() { // from class: com.mobile.auth.gatewayauth.PhoneNumberAuthHelperProxy.18
                public void a(com.mobile.auth.gatewayauth.manager.base.b bVar) {
                    try {
                        PhoneNumberAuthHelperProxy.e(PhoneNumberAuthHelperProxy.this).h();
                        PhoneNumberAuthHelperProxy.this.a(false, z, bVar.b(), bVar.c(), bVar.g(), str, monitorStruct, new TokenResultListener() { // from class: com.mobile.auth.gatewayauth.PhoneNumberAuthHelperProxy.18.3
                            @Override // com.mobile.auth.gatewayauth.TokenResultListener
                            public void onTokenFailed(String str3) {
                                try {
                                    onLoginPhoneListener.onGetFailed(str3);
                                } catch (Throwable th) {
                                    try {
                                        ExceptionProcessor.processException(th);
                                    } catch (Throwable th2) {
                                        ExceptionProcessor.processException(th2);
                                    }
                                }
                            }

                            @Override // com.mobile.auth.gatewayauth.TokenResultListener
                            public void onTokenSuccess(String str3) {
                            }
                        }, PhoneNumberAuthHelperProxy.f(PhoneNumberAuthHelperProxy.this), str2);
                    } catch (Throwable th) {
                        try {
                            ExceptionProcessor.processException(th);
                        } catch (Throwable th2) {
                            ExceptionProcessor.processException(th2);
                        }
                    }
                }

                public void a(final LoginPhoneInfo loginPhoneInfo) {
                    try {
                        loginPhoneInfo.setVendor(PhoneNumberAuthHelperProxy.a(PhoneNumberAuthHelperProxy.this).c(str));
                        if (com.mobile.auth.gatewayauth.utils.c.e(PhoneNumberAuthHelperProxy.a(PhoneNumberAuthHelperProxy.this).e())) {
                            PhoneNumberAuthHelperProxy phoneNumberAuthHelperProxy = PhoneNumberAuthHelperProxy.this;
                            phoneNumberAuthHelperProxy.a(true, z, "600000", "获取掩码成功", "", str, monitorStruct, null, PhoneNumberAuthHelperProxy.f(phoneNumberAuthHelperProxy), str2);
                            ExecutorManager.getInstance().postMain(new ExecutorManager.SafeRunnable() { // from class: com.mobile.auth.gatewayauth.PhoneNumberAuthHelperProxy.18.1
                                @Override // com.nirvana.tools.core.ExecutorManager.SafeRunnable
                                protected void onException(Throwable th) {
                                }

                                @Override // com.nirvana.tools.core.ExecutorManager.SafeRunnable
                                protected void safeRun() {
                                    try {
                                        onLoginPhoneListener.onGetLoginPhone(loginPhoneInfo);
                                    } catch (Throwable th) {
                                        try {
                                            ExceptionProcessor.processException(th);
                                        } catch (Throwable th2) {
                                            ExceptionProcessor.processException(th2);
                                        }
                                    }
                                }
                            });
                        } else {
                            PhoneNumberAuthHelperProxy.this.a(false, z, ResultCode.CODE_ERROR_NO_MOBILE_NETWORK_FAIL, ResultCode.MSG_ERROR_NO_MOBILE_NETWORK_FAIL, "", str, monitorStruct, new TokenResultListener() { // from class: com.mobile.auth.gatewayauth.PhoneNumberAuthHelperProxy.18.2
                                @Override // com.mobile.auth.gatewayauth.TokenResultListener
                                public void onTokenFailed(String str3) {
                                    try {
                                        onLoginPhoneListener.onGetFailed(str3);
                                    } catch (Throwable th) {
                                        try {
                                            ExceptionProcessor.processException(th);
                                        } catch (Throwable th2) {
                                            ExceptionProcessor.processException(th2);
                                        }
                                    }
                                }

                                @Override // com.mobile.auth.gatewayauth.TokenResultListener
                                public void onTokenSuccess(String str3) {
                                }
                            }, PhoneNumberAuthHelperProxy.f(PhoneNumberAuthHelperProxy.this), str2);
                        }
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
                public /* synthetic */ void onSuccess(LoginPhoneInfo loginPhoneInfo) {
                    try {
                        a(loginPhoneInfo);
                    } catch (Throwable th) {
                        try {
                            ExceptionProcessor.processException(th);
                        } catch (Throwable th2) {
                            ExceptionProcessor.processException(th2);
                        }
                    }
                }
            }, str2, strF, 6);
            return str2;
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

    public String getLoginMaskPhoneWhenUserControllVendorKey(int i, final String str, final OnLoginPhoneListener onLoginPhoneListener, final boolean z, boolean z2, final String str2) {
        try {
            final MonitorStruct monitorStruct = new MonitorStruct();
            String strF = this.g.f();
            monitorStruct.setStartTime(System.currentTimeMillis());
            justGetLoginPhoneWhenUserControllVendorKey(monitorStruct, str, i, this.l, z2, new RequestCallback<LoginPhoneInfo, com.mobile.auth.gatewayauth.manager.base.b>() { // from class: com.mobile.auth.gatewayauth.PhoneNumberAuthHelperProxy.19
                public void a(com.mobile.auth.gatewayauth.manager.base.b bVar) {
                    try {
                        PhoneNumberAuthHelperProxy.e(PhoneNumberAuthHelperProxy.this).h();
                        PhoneNumberAuthHelperProxy.this.a(false, z, bVar.b(), bVar.c(), bVar.g(), str, monitorStruct, new TokenResultListener() { // from class: com.mobile.auth.gatewayauth.PhoneNumberAuthHelperProxy.19.3
                            @Override // com.mobile.auth.gatewayauth.TokenResultListener
                            public void onTokenFailed(String str3) {
                                try {
                                    onLoginPhoneListener.onGetFailed(str3);
                                } catch (Throwable th) {
                                    try {
                                        ExceptionProcessor.processException(th);
                                    } catch (Throwable th2) {
                                        ExceptionProcessor.processException(th2);
                                    }
                                }
                            }

                            @Override // com.mobile.auth.gatewayauth.TokenResultListener
                            public void onTokenSuccess(String str3) {
                            }
                        }, PhoneNumberAuthHelperProxy.f(PhoneNumberAuthHelperProxy.this), str2);
                    } catch (Throwable th) {
                        try {
                            ExceptionProcessor.processException(th);
                        } catch (Throwable th2) {
                            ExceptionProcessor.processException(th2);
                        }
                    }
                }

                public void a(final LoginPhoneInfo loginPhoneInfo) {
                    try {
                        loginPhoneInfo.setVendor(PhoneNumberAuthHelperProxy.a(PhoneNumberAuthHelperProxy.this).c(str));
                        if (com.mobile.auth.gatewayauth.utils.c.e(PhoneNumberAuthHelperProxy.a(PhoneNumberAuthHelperProxy.this).e())) {
                            PhoneNumberAuthHelperProxy phoneNumberAuthHelperProxy = PhoneNumberAuthHelperProxy.this;
                            phoneNumberAuthHelperProxy.a(true, z, "600000", "获取掩码成功", "", str, monitorStruct, null, PhoneNumberAuthHelperProxy.f(phoneNumberAuthHelperProxy), str2);
                            ExecutorManager.getInstance().postMain(new ExecutorManager.SafeRunnable() { // from class: com.mobile.auth.gatewayauth.PhoneNumberAuthHelperProxy.19.1
                                @Override // com.nirvana.tools.core.ExecutorManager.SafeRunnable
                                protected void onException(Throwable th) {
                                }

                                @Override // com.nirvana.tools.core.ExecutorManager.SafeRunnable
                                protected void safeRun() {
                                    try {
                                        onLoginPhoneListener.onGetLoginPhone(loginPhoneInfo);
                                    } catch (Throwable th) {
                                        try {
                                            ExceptionProcessor.processException(th);
                                        } catch (Throwable th2) {
                                            ExceptionProcessor.processException(th2);
                                        }
                                    }
                                }
                            });
                        } else {
                            PhoneNumberAuthHelperProxy.this.a(false, z, ResultCode.CODE_ERROR_NO_MOBILE_NETWORK_FAIL, ResultCode.MSG_ERROR_NO_MOBILE_NETWORK_FAIL, "", str, monitorStruct, new TokenResultListener() { // from class: com.mobile.auth.gatewayauth.PhoneNumberAuthHelperProxy.19.2
                                @Override // com.mobile.auth.gatewayauth.TokenResultListener
                                public void onTokenFailed(String str3) {
                                    try {
                                        onLoginPhoneListener.onGetFailed(str3);
                                    } catch (Throwable th) {
                                        try {
                                            ExceptionProcessor.processException(th);
                                        } catch (Throwable th2) {
                                            ExceptionProcessor.processException(th2);
                                        }
                                    }
                                }

                                @Override // com.mobile.auth.gatewayauth.TokenResultListener
                                public void onTokenSuccess(String str3) {
                                }
                            }, PhoneNumberAuthHelperProxy.f(PhoneNumberAuthHelperProxy.this), str2);
                        }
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
                public /* synthetic */ void onSuccess(LoginPhoneInfo loginPhoneInfo) {
                    try {
                        a(loginPhoneInfo);
                    } catch (Throwable th) {
                        try {
                            ExceptionProcessor.processException(th);
                        } catch (Throwable th2) {
                            ExceptionProcessor.processException(th2);
                        }
                    }
                }
            }, str2, strF, 6);
            return str2;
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

    public PnsReporter getReporter() {
        try {
            return this.g.b();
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

    public void getVerifyToken(final int i, final TokenResultListener tokenResultListener) {
        try {
            ExecutorManager.getInstance().scheduleFuture(new g.a(tokenResultListener) { // from class: com.mobile.auth.gatewayauth.PhoneNumberAuthHelperProxy.5
                @Override // com.mobile.auth.gatewayauth.utils.g.a
                protected void a() {
                    try {
                        PhoneNumberAuthHelperProxy phoneNumberAuthHelperProxy = PhoneNumberAuthHelperProxy.this;
                        PhoneNumberAuthHelperProxy.a(phoneNumberAuthHelperProxy, i, PhoneNumberAuthHelperProxy.f(phoneNumberAuthHelperProxy), true, tokenResultListener);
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

    public void prohibitUseUtdid() {
        try {
            com.mobile.auth.gatewayauth.manager.d dVar = this.g;
            if (dVar != null) {
                dVar.n();
            }
        } catch (Throwable th) {
            try {
                ExceptionProcessor.processException(th);
            } catch (Throwable th2) {
                ExceptionProcessor.processException(th2);
            }
        }
    }

    public void setAuthListener(TokenResultListener tokenResultListener) {
        try {
            this.b = tokenResultListener;
        } catch (Throwable th) {
            try {
                ExceptionProcessor.processException(th);
            } catch (Throwable th2) {
                ExceptionProcessor.processException(th2);
            }
        }
    }

    public void setAuthSDKInfo(String str) {
        try {
            this.j.a("setAuthSDKInfo secretInfo = ", str);
            this.c.a(str);
            this.e.setLocalVendorSdkInfo(str);
            this.e.a((DispatchInfoItem) null);
            this.e.b((DispatchInfoItem) null);
            this.e.c(null);
            this.e.a(0L);
            ExecutorManager.getInstance().scheduleFuture(new Runnable() { // from class: com.mobile.auth.gatewayauth.PhoneNumberAuthHelperProxy.2
                @Override // java.lang.Runnable
                public void run() {
                    try {
                        PhoneNumberAuthHelperProxy.c(PhoneNumberAuthHelperProxy.this);
                    } catch (Throwable th) {
                        try {
                            ExceptionProcessor.processException(th);
                        } catch (Throwable th2) {
                            ExceptionProcessor.processException(th2);
                        }
                    }
                }
            });
            if (!this.h.a(this.e, false, true)) {
                this.j.e("VendorSdkFactor update local VendorConfig failed!");
                return;
            }
            if (b(this.c.e())) {
                if (RequestState.getInstance().checkTokenValied(1)) {
                    this.j.e();
                } else {
                    if (RequestState.getInstance().isUseRequest() || RequestState.getInstance().checkTokenValied(1)) {
                        return;
                    }
                    ExecutorManager.getInstance().scheduleFuture(new Runnable() { // from class: com.mobile.auth.gatewayauth.PhoneNumberAuthHelperProxy.3
                        @Override // java.lang.Runnable
                        public void run() {
                            try {
                                PhoneNumberAuthHelperProxy phoneNumberAuthHelperProxy = PhoneNumberAuthHelperProxy.this;
                                PhoneNumberAuthHelperProxy.a(phoneNumberAuthHelperProxy, PhoneNumberAuthHelperProxy.a(phoneNumberAuthHelperProxy).e());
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
