package com.mobile.auth.gatewayauth.utils;

import android.content.Context;
import android.text.TextUtils;
import com.ali.security.MinosSecurityLoad_714568ed00e79c533b6152d1225bd353;
import com.mobile.auth.gatewayauth.ExceptionProcessor;
import com.mobile.auth.gatewayauth.manager.SystemManager;
import com.mobile.auth.gatewayauth.manager.VendorSdkInfoManager;
import com.nirvana.tools.core.CryptUtil;
import com.nirvana.tools.core.ExecutorManager;
import java.io.UnsupportedEncodingException;

/* loaded from: classes2.dex */
public class TokenGenerator {
    private com.mobile.auth.o.a a;
    private SystemManager b;
    private VendorSdkInfoManager c;

    static {
        MinosSecurityLoad_714568ed00e79c533b6152d1225bd353.SLoad("pns-2.14.14-LogOnlineStandardCuumRelease_alijtca_plus");
    }

    public TokenGenerator(com.mobile.auth.o.a aVar, SystemManager systemManager, VendorSdkInfoManager vendorSdkInfoManager) {
        this.a = aVar;
        this.b = systemManager;
        this.c = vendorSdkInfoManager;
    }

    private native String assembleCustomizeToken(Context context, String str, String str2, String str3, String str4, String str5, String str6);

    private native String generateCsrf(String str);

    public String a(Context context, String str, String str2, String str3, boolean z, String str4, String str5, String str6, boolean z2, String str7, boolean z3, String str8) {
        try {
            return assembleToken(context, null, null, null, str, str2, str3, z, str4, str5, str6, z2, str7, z3, str8);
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

    /* JADX WARN: Removed duplicated region for block: B:19:0x005c  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x002e A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public String assembleToken(Context context, String str, String str2, String str3, String str4, String str5, String str6, boolean z, String str7, String str8, String str9, boolean z2, String str10, boolean z3, String str11) {
        String strG;
        boolean z4;
        int i;
        String strEncode;
        String strGenerateCsrf = "";
        if (z) {
            try {
                strGenerateCsrf = generateCsrf(str5);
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
        String str12 = strGenerateCsrf;
        if (z2) {
            strG = k.g(context, "rpk");
            if (!TextUtils.isEmpty(strG)) {
                z4 = true;
            }
            if (z4) {
                try {
                    strEncode = CryptUtil.Base64.encode(EncryptUtils.encryptToken(context, str, str2, str3, this.c.b(), str4, str5, str6, str12, true, str10, z3, str11).getBytes("UTF-8"));
                    return strEncode;
                } catch (UnsupportedEncodingException e) {
                    e = e;
                    i = 1;
                    com.mobile.auth.o.a aVar = this.a;
                    String[] strArr = new String[i];
                    strArr[0] = ExecutorManager.getErrorInfoFromException(e);
                    aVar.e(strArr);
                    return null;
                }
            }
            i = 1;
            try {
                strEncode = assembleCustomizeToken(context, str4, str5, str7, str8, str9, strG);
                return strEncode;
            } catch (UnsupportedEncodingException e2) {
                e = e2;
                com.mobile.auth.o.a aVar2 = this.a;
                String[] strArr2 = new String[i];
                strArr2[0] = ExecutorManager.getErrorInfoFromException(e);
                aVar2.e(strArr2);
                return null;
            }
        }
        strG = null;
        z4 = false;
        if (z4) {
        }
    }
}
