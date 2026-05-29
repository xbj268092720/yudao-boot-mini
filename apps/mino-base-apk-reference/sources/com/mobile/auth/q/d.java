package com.mobile.auth.q;

import android.content.Context;
import android.text.TextUtils;
import com.mobile.auth.gatewayauth.Constant;
import com.mobile.auth.gatewayauth.ExceptionProcessor;
import com.mobile.auth.gatewayauth.ResultCode;
import com.mobile.auth.gatewayauth.manager.RequestCallback;
import com.mobile.auth.gatewayauth.manager.a;
import com.mobile.auth.gatewayauth.model.MonitorStruct;
import io.rong.push.common.PushConst;
import org.json.JSONObject;

/* loaded from: classes2.dex */
public class d extends com.mobile.auth.gatewayauth.manager.a {
    private a i;
    private volatile String j;
    private volatile boolean k;

    public d(Context context, com.mobile.auth.gatewayauth.manager.d dVar) {
        super(context, dVar, Constant.VENDOR_CMCC, null);
        this.k = false;
        this.i = a.a(this.d);
    }

    static /* synthetic */ com.mobile.auth.o.a a(d dVar) {
        try {
            return dVar.h;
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

    static /* synthetic */ void a(d dVar, RequestCallback requestCallback, String str, String str2, String str3, String str4, MonitorStruct monitorStruct, String str5) {
        try {
            dVar.a((RequestCallback<a.C0076a, com.mobile.auth.gatewayauth.manager.base.b>) requestCallback, str, str2, str3, str4, monitorStruct, str5);
        } catch (Throwable th) {
            try {
                ExceptionProcessor.processException(th);
            } catch (Throwable th2) {
                ExceptionProcessor.processException(th2);
            }
        }
    }

    static /* synthetic */ void a(d dVar, String str, String str2, String str3, boolean z, String str4, MonitorStruct monitorStruct) {
        try {
            dVar.a(str, str2, str3, z, str4, monitorStruct);
        } catch (Throwable th) {
            try {
                ExceptionProcessor.processException(th);
            } catch (Throwable th2) {
                ExceptionProcessor.processException(th2);
            }
        }
    }

    static /* synthetic */ String b(d dVar) {
        try {
            return dVar.j;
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

    static /* synthetic */ void b(d dVar, RequestCallback requestCallback, String str, String str2, String str3, String str4, MonitorStruct monitorStruct, String str5) {
        try {
            dVar.a((RequestCallback<a.C0076a, com.mobile.auth.gatewayauth.manager.base.b>) requestCallback, str, str2, str3, str4, monitorStruct, str5);
        } catch (Throwable th) {
            try {
                ExceptionProcessor.processException(th);
            } catch (Throwable th2) {
                ExceptionProcessor.processException(th2);
            }
        }
    }

    static /* synthetic */ void b(d dVar, String str, String str2, String str3, boolean z, String str4, MonitorStruct monitorStruct) {
        try {
            dVar.a(str, str2, str3, z, str4, monitorStruct);
        } catch (Throwable th) {
            try {
                ExceptionProcessor.processException(th);
            } catch (Throwable th2) {
                ExceptionProcessor.processException(th2);
            }
        }
    }

    static /* synthetic */ com.mobile.auth.o.a c(d dVar) {
        try {
            return dVar.h;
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

    static /* synthetic */ void c(d dVar, RequestCallback requestCallback, String str, String str2, String str3, String str4, MonitorStruct monitorStruct, String str5) {
        try {
            dVar.a((RequestCallback<a.C0076a, com.mobile.auth.gatewayauth.manager.base.b>) requestCallback, str, str2, str3, str4, monitorStruct, str5);
        } catch (Throwable th) {
            try {
                ExceptionProcessor.processException(th);
            } catch (Throwable th2) {
                ExceptionProcessor.processException(th2);
            }
        }
    }

    static /* synthetic */ void c(d dVar, String str, String str2, String str3, boolean z, String str4, MonitorStruct monitorStruct) {
        try {
            dVar.a(str, str2, str3, z, str4, monitorStruct);
        } catch (Throwable th) {
            try {
                ExceptionProcessor.processException(th);
            } catch (Throwable th2) {
                ExceptionProcessor.processException(th2);
            }
        }
    }

    static /* synthetic */ a d(d dVar) {
        try {
            return dVar.i;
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

    @Override // com.mobile.auth.gatewayauth.manager.a
    public void a(long j) {
        try {
            super.a(j);
            this.i.a(this.c);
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
            this.j = str;
        } catch (Throwable th) {
            try {
                ExceptionProcessor.processException(th);
            } catch (Throwable th2) {
                ExceptionProcessor.processException(th2);
            }
        }
    }

    @Override // com.mobile.auth.gatewayauth.manager.a
    public void a(String str, String str2) {
        try {
            super.a(str, str2);
            this.i.a(str);
            this.i.b(str2);
        } catch (Throwable th) {
            try {
                ExceptionProcessor.processException(th);
            } catch (Throwable th2) {
                ExceptionProcessor.processException(th2);
            }
        }
    }

    @Override // com.mobile.auth.gatewayauth.manager.a
    public void a(boolean z) {
        try {
            com.mobile.auth.e.a.a(z);
        } catch (Throwable th) {
            try {
                ExceptionProcessor.processException(th);
            } catch (Throwable th2) {
                ExceptionProcessor.processException(th2);
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:41:0x0084  */
    @Override // com.mobile.auth.gatewayauth.manager.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    protected String b(String str, String str2) {
        char c;
        try {
            if (TextUtils.isEmpty(str)) {
                return str;
            }
            try {
                Integer numValueOf = Integer.valueOf(Integer.parseInt(str));
                if (numValueOf.intValue() >= 10000) {
                    if (numValueOf.intValue() <= 40000) {
                        return str2;
                    }
                }
            } catch (Exception unused) {
            }
            switch (str.hashCode()) {
                case 1448695583:
                    if (!str.equals("102101")) {
                        c = 65535;
                        break;
                    } else {
                        c = 1;
                        break;
                    }
                case 1448695585:
                    if (str.equals("102103")) {
                        c = 2;
                        break;
                    }
                    break;
                case 1448696546:
                    if (str.equals("102203")) {
                        c = 0;
                        break;
                    }
                    break;
                case 1448699433:
                    if (str.equals("102507")) {
                        c = 5;
                        break;
                    }
                    break;
                case 1448725413:
                    if (str.equals("103119")) {
                        c = '\b';
                        break;
                    }
                    break;
                case 1477264254:
                    if (str.equals("200022")) {
                        c = 4;
                        break;
                    }
                    break;
                case 1477264255:
                    if (str.equals("200023")) {
                        c = 6;
                        break;
                    }
                    break;
                case 1477264256:
                    if (str.equals("200024")) {
                        c = 7;
                        break;
                    }
                    break;
                case 1477264259:
                    if (str.equals("200027")) {
                        c = 3;
                        break;
                    }
                    break;
                default:
                    c = 65535;
                    break;
            }
            switch (c) {
                case 0:
                    return "600025";
                case 1:
                case 2:
                case 3:
                case 4:
                    return Constant.CODE_ERROR_NO_MOBILE_NETWORK_FAIL;
                case 5:
                case 6:
                case 7:
                    return ResultCode.CODE_ERROR_FUNCTION_TIME_OUT;
                case '\b':
                    return ResultCode.CODE_ERROR_OPEATOR_APPID_ERROR;
                default:
                    return str2;
            }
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

    public void b(boolean z) {
        try {
            this.k = z;
        } catch (Throwable th) {
            try {
                ExceptionProcessor.processException(th);
            } catch (Throwable th2) {
                ExceptionProcessor.processException(th2);
            }
        }
    }

    @Override // com.mobile.auth.gatewayauth.manager.a
    public void c() {
        try {
            this.i.c();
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
            return this.i.d();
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

    @Override // com.mobile.auth.gatewayauth.manager.a
    public synchronized void d(final RequestCallback<a.C0076a, com.mobile.auth.gatewayauth.manager.base.b> requestCallback, a.b bVar) {
        final MonitorStruct monitorStruct;
        try {
            monitorStruct = new MonitorStruct();
            monitorStruct.putApiParam("timeout", String.valueOf(this.c));
            monitorStruct.setSessionId(bVar.c());
            monitorStruct.setRequestId(bVar.b());
            monitorStruct.setStartTime(System.currentTimeMillis());
            monitorStruct.setAction(Constant.ACTION_CMCC_LOGIN_CODE);
            monitorStruct.setVendorKey(Constant.VENDOR_CMCC);
            monitorStruct.setVendorSubKey(this.k ? Constant.VENDOR_CMCC_BJYD : Constant.VENDOR_CMCC_TYPE1);
            monitorStruct.setNetworkType(com.mobile.auth.gatewayauth.utils.c.a(this.d, true));
        } finally {
            return;
        }
        if (!TextUtils.isEmpty(this.a) && !TextUtils.isEmpty(this.b)) {
            this.i.a(new com.mobile.auth.e.b() { // from class: com.mobile.auth.q.d.1
                /* JADX WARN: Removed duplicated region for block: B:20:0x0055 A[Catch: all -> 0x00ef, TryCatch #1 {all -> 0x00ef, blocks: (B:3:0x0006, B:5:0x0011, B:6:0x0016, B:9:0x0024, B:18:0x0041, B:20:0x0055, B:24:0x007d, B:23:0x0079, B:25:0x0083, B:27:0x008e, B:31:0x00a6, B:32:0x00dd, B:11:0x002a, B:13:0x0030, B:14:0x0035, B:16:0x003b), top: B:42:0x0006 }] */
                /* JADX WARN: Removed duplicated region for block: B:27:0x008e A[Catch: all -> 0x00ef, TryCatch #1 {all -> 0x00ef, blocks: (B:3:0x0006, B:5:0x0011, B:6:0x0016, B:9:0x0024, B:18:0x0041, B:20:0x0055, B:24:0x007d, B:23:0x0079, B:25:0x0083, B:27:0x008e, B:31:0x00a6, B:32:0x00dd, B:11:0x002a, B:13:0x0030, B:14:0x0035, B:16:0x003b), top: B:42:0x0006 }] */
                /* JADX WARN: Removed duplicated region for block: B:32:0x00dd A[Catch: all -> 0x00ef, TRY_LEAVE, TryCatch #1 {all -> 0x00ef, blocks: (B:3:0x0006, B:5:0x0011, B:6:0x0016, B:9:0x0024, B:18:0x0041, B:20:0x0055, B:24:0x007d, B:23:0x0079, B:25:0x0083, B:27:0x008e, B:31:0x00a6, B:32:0x00dd, B:11:0x002a, B:13:0x0030, B:14:0x0035, B:16:0x003b), top: B:42:0x0006 }] */
                @Override // com.mobile.auth.e.b
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                */
                public void a(int i, JSONObject jSONObject) {
                    String str;
                    String strOptString;
                    String strOptString2;
                    try {
                        monitorStruct.setCarrierReturnTime(System.currentTimeMillis());
                        if (jSONObject == null) {
                            jSONObject = new JSONObject();
                        }
                        String strOptString3 = jSONObject.optString(PushConst.RESULT_CODE);
                        String string = "";
                        if (jSONObject.has("resultDesc")) {
                            strOptString = jSONObject.optString("resultDesc");
                        } else if (jSONObject.has("desc")) {
                            strOptString = jSONObject.optString("desc");
                        } else {
                            if (!jSONObject.has("resultString")) {
                                str = "";
                                String strOptString4 = jSONObject.optString("traceId");
                                strOptString2 = jSONObject.optString("securityphone");
                                boolean z = true;
                                if (!TextUtils.isEmpty("")) {
                                    com.mobile.auth.o.a aVarA = d.a(d.this);
                                    String[] strArr = new String[7];
                                    strArr[0] = "cmcc：";
                                    strArr[1] = "getLoginInfo:code=";
                                    strArr[2] = strOptString3;
                                    strArr[3] = ",msg=";
                                    strArr[4] = str;
                                    strArr[5] = ",json=";
                                    if (jSONObject != null) {
                                        string = jSONObject.toString();
                                    }
                                    strArr[6] = string;
                                    aVarA.a(strArr);
                                }
                                monitorStruct.setCarrierTraceId(strOptString4);
                                if (!TextUtils.isEmpty(strOptString2)) {
                                    d.a(d.this, requestCallback, strOptString3, str, jSONObject.toString(), Constant.VENDOR_CMCC, monitorStruct, ResultCode.CODE_GET_MASK_FAIL);
                                    return;
                                }
                                RequestCallback requestCallback2 = requestCallback;
                                a.C0076a.C0077a c0077aA = a.C0076a.a().a(strOptString2);
                                if (TextUtils.isEmpty(d.b(d.this))) {
                                    z = false;
                                }
                                requestCallback2.onSuccess(c0077aA.a(z).e(d.b(d.this)).c(Constant.CMCC_PROTOCOL).d(Constant.CMCC_PROTOCOL_URL).a());
                                monitorStruct.setPhoneNumber(strOptString2);
                                d.a(d.this, strOptString3, "", "", true, Constant.VENDOR_CMCC, monitorStruct);
                                return;
                            }
                            strOptString = jSONObject.optString("resultString");
                        }
                        str = strOptString;
                        String strOptString42 = jSONObject.optString("traceId");
                        strOptString2 = jSONObject.optString("securityphone");
                        boolean z2 = true;
                        if (!TextUtils.isEmpty("")) {
                        }
                        monitorStruct.setCarrierTraceId(strOptString42);
                        if (!TextUtils.isEmpty(strOptString2)) {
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
            return;
        }
        a(requestCallback, ResultCode.CODE_ERROR_ANALYZE_SDK_INFO, ResultCode.MSG_ERROR_ANALYZE_SDK_INFO, "", Constant.VENDOR_CMCC, monitorStruct, ResultCode.CODE_GET_MASK_FAIL);
    }

    @Override // com.mobile.auth.gatewayauth.manager.a
    public synchronized void e(final RequestCallback<a.C0076a, com.mobile.auth.gatewayauth.manager.base.b> requestCallback, a.b bVar) {
        try {
            final MonitorStruct monitorStruct = new MonitorStruct();
            monitorStruct.putApiParam("timeout", String.valueOf(this.c));
            monitorStruct.setSessionId(bVar.c());
            monitorStruct.setRequestId(bVar.b());
            monitorStruct.setStartTime(System.currentTimeMillis());
            monitorStruct.setAction(Constant.ACTION_CMCC_LOGIN_TOKEN);
            monitorStruct.setVendorKey(Constant.VENDOR_CMCC);
            monitorStruct.setVendorSubKey(this.k ? Constant.VENDOR_CMCC_BJYD : Constant.VENDOR_CMCC_TYPE1);
            monitorStruct.setNetworkType(com.mobile.auth.gatewayauth.utils.c.a(this.d, true));
            this.i.c(new com.mobile.auth.e.b() { // from class: com.mobile.auth.q.d.2
                /* JADX WARN: Removed duplicated region for block: B:20:0x005a A[Catch: all -> 0x0100, TryCatch #0 {all -> 0x0100, blocks: (B:3:0x0008, B:5:0x0013, B:6:0x0018, B:9:0x0026, B:18:0x0043, B:20:0x005a, B:24:0x0082, B:23:0x007e, B:25:0x0088, B:27:0x008e, B:31:0x00cc, B:32:0x00ee, B:11:0x002c, B:13:0x0032, B:14:0x0037, B:16:0x003d), top: B:40:0x0008 }] */
                /* JADX WARN: Removed duplicated region for block: B:27:0x008e A[Catch: all -> 0x0100, TryCatch #0 {all -> 0x0100, blocks: (B:3:0x0008, B:5:0x0013, B:6:0x0018, B:9:0x0026, B:18:0x0043, B:20:0x005a, B:24:0x0082, B:23:0x007e, B:25:0x0088, B:27:0x008e, B:31:0x00cc, B:32:0x00ee, B:11:0x002c, B:13:0x0032, B:14:0x0037, B:16:0x003d), top: B:40:0x0008 }] */
                /* JADX WARN: Removed duplicated region for block: B:32:0x00ee A[Catch: all -> 0x0100, TRY_LEAVE, TryCatch #0 {all -> 0x0100, blocks: (B:3:0x0008, B:5:0x0013, B:6:0x0018, B:9:0x0026, B:18:0x0043, B:20:0x005a, B:24:0x0082, B:23:0x007e, B:25:0x0088, B:27:0x008e, B:31:0x00cc, B:32:0x00ee, B:11:0x002c, B:13:0x0032, B:14:0x0037, B:16:0x003d), top: B:40:0x0008 }] */
                @Override // com.mobile.auth.e.b
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                */
                public void a(int i, JSONObject jSONObject) {
                    String str;
                    String strOptString;
                    String strOptString2;
                    try {
                        monitorStruct.setCarrierReturnTime(System.currentTimeMillis());
                        if (jSONObject == null) {
                            jSONObject = new JSONObject();
                        }
                        String strOptString3 = jSONObject.optString(PushConst.RESULT_CODE);
                        String string = "";
                        if (jSONObject.has("resultDesc")) {
                            strOptString = jSONObject.optString("resultDesc");
                        } else if (jSONObject.has("desc")) {
                            strOptString = jSONObject.optString("desc");
                        } else {
                            if (!jSONObject.has("resultString")) {
                                str = "";
                                String strOptString4 = jSONObject.optString("traceId");
                                strOptString2 = jSONObject.optString("token");
                                monitorStruct.setCarrierTraceId(strOptString4);
                                boolean z = true;
                                if (!TextUtils.isEmpty("")) {
                                    com.mobile.auth.o.a aVarC = d.c(d.this);
                                    String[] strArr = new String[7];
                                    strArr[0] = "cmcc：";
                                    strArr[1] = "getLoginToken:code=";
                                    strArr[2] = strOptString3;
                                    strArr[3] = ",msg=";
                                    strArr[4] = str;
                                    strArr[5] = ",json=";
                                    if (jSONObject != null) {
                                        string = jSONObject.toString();
                                    }
                                    strArr[6] = string;
                                    aVarC.a(strArr);
                                }
                                if (!TextUtils.isEmpty(strOptString2)) {
                                    d.b(d.this, requestCallback, strOptString3, str, jSONObject.toString(), Constant.VENDOR_CMCC, monitorStruct, ResultCode.CODE_GET_TOKEN_FAIL);
                                    return;
                                }
                                monitorStruct.setAccessCode(jSONObject.optString("token"));
                                d.d(d.this).a();
                                d.b(d.this, strOptString3, "", "", true, Constant.VENDOR_CMCC, monitorStruct);
                                RequestCallback requestCallback2 = requestCallback;
                                a.C0076a.C0077a c0077aB = a.C0076a.a().b(jSONObject.optString("token"));
                                if (TextUtils.isEmpty(d.b(d.this))) {
                                    z = false;
                                }
                                requestCallback2.onSuccess(c0077aB.a(z).e(d.b(d.this)).a(System.currentTimeMillis() + 120000).a());
                                return;
                            }
                            strOptString = jSONObject.optString("resultString");
                        }
                        str = strOptString;
                        String strOptString42 = jSONObject.optString("traceId");
                        strOptString2 = jSONObject.optString("token");
                        monitorStruct.setCarrierTraceId(strOptString42);
                        boolean z2 = true;
                        if (!TextUtils.isEmpty("")) {
                        }
                        if (!TextUtils.isEmpty(strOptString2)) {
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

    @Override // com.mobile.auth.gatewayauth.manager.a
    public synchronized void f(final RequestCallback<a.C0076a, com.mobile.auth.gatewayauth.manager.base.b> requestCallback, a.b bVar) {
        final MonitorStruct monitorStruct;
        try {
            monitorStruct = new MonitorStruct();
            monitorStruct.putApiParam("timeout", String.valueOf(this.c));
            monitorStruct.setSessionId(bVar.c());
            monitorStruct.setRequestId(bVar.b());
            monitorStruct.setStartTime(System.currentTimeMillis());
            monitorStruct.setAction(Constant.ACTION_CMCC_AUTH_TOKEN);
            monitorStruct.setVendorKey(Constant.VENDOR_CMCC);
            monitorStruct.setVendorSubKey(this.k ? Constant.VENDOR_CMCC_BJYD : Constant.VENDOR_CMCC_TYPE1);
            monitorStruct.setNetworkType(com.mobile.auth.gatewayauth.utils.c.a(this.d, true));
        } finally {
            return;
        }
        if (!TextUtils.isEmpty(this.a) && !TextUtils.isEmpty(this.b)) {
            this.i.b(new com.mobile.auth.e.b() { // from class: com.mobile.auth.q.d.3
                /* JADX WARN: Removed duplicated region for block: B:19:0x0053 A[Catch: all -> 0x00ba, TryCatch #0 {all -> 0x00ba, blocks: (B:3:0x0006, B:5:0x0011, B:6:0x0016, B:8:0x0024, B:17:0x0041, B:19:0x0053, B:23:0x0086, B:24:0x00a8, B:10:0x002a, B:12:0x0030, B:13:0x0035, B:15:0x003b), top: B:32:0x0006 }] */
                /* JADX WARN: Removed duplicated region for block: B:24:0x00a8 A[Catch: all -> 0x00ba, TRY_LEAVE, TryCatch #0 {all -> 0x00ba, blocks: (B:3:0x0006, B:5:0x0011, B:6:0x0016, B:8:0x0024, B:17:0x0041, B:19:0x0053, B:23:0x0086, B:24:0x00a8, B:10:0x002a, B:12:0x0030, B:13:0x0035, B:15:0x003b), top: B:32:0x0006 }] */
                @Override // com.mobile.auth.e.b
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                */
                public void a(int i, JSONObject jSONObject) {
                    String str;
                    String strOptString;
                    String strOptString2;
                    try {
                        monitorStruct.setCarrierReturnTime(System.currentTimeMillis());
                        if (jSONObject == null) {
                            jSONObject = new JSONObject();
                        }
                        String strOptString3 = jSONObject.optString(PushConst.RESULT_CODE);
                        if (jSONObject.has("resultDesc")) {
                            strOptString = jSONObject.optString("resultDesc");
                        } else if (jSONObject.has("desc")) {
                            strOptString = jSONObject.optString("desc");
                        } else {
                            if (!jSONObject.has("resultString")) {
                                str = "";
                                String strOptString4 = jSONObject.optString("traceId");
                                strOptString2 = jSONObject.optString("token");
                                if (!TextUtils.isEmpty(strOptString2)) {
                                    d.c(d.this, requestCallback, strOptString3, str, jSONObject.toString(), Constant.VENDOR_CMCC, monitorStruct, ResultCode.CODE_GET_TOKEN_FAIL);
                                    return;
                                }
                                monitorStruct.setCarrierTraceId(strOptString4);
                                monitorStruct.setAccessCode(strOptString2);
                                d.c(d.this, strOptString3, "", "", true, Constant.VENDOR_CMCC, monitorStruct);
                                requestCallback.onSuccess(a.C0076a.a().b(strOptString2).a(!TextUtils.isEmpty(d.b(d.this))).e(d.b(d.this)).a(System.currentTimeMillis() + 120000).a());
                                return;
                            }
                            strOptString = jSONObject.optString("resultString");
                        }
                        str = strOptString;
                        String strOptString42 = jSONObject.optString("traceId");
                        strOptString2 = jSONObject.optString("token");
                        if (!TextUtils.isEmpty(strOptString2)) {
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
            return;
        }
        a(requestCallback, ResultCode.CODE_ERROR_ANALYZE_SDK_INFO, ResultCode.MSG_ERROR_ANALYZE_SDK_INFO, "", Constant.VENDOR_CMCC, monitorStruct, ResultCode.CODE_GET_TOKEN_FAIL);
    }
}
