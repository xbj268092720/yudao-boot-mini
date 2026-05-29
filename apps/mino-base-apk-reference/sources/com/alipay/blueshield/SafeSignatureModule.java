package com.alipay.blueshield;

import android.content.Context;
import com.alipay.alipaysecuritysdk.modules.x.a0;
import com.alipay.alipaysecuritysdk.modules.x.z;
import com.alipay.edge.face.EdgeException;
import com.alipay.edge.impl.EdgeNativeImplBridge;
import java.io.UnsupportedEncodingException;
import java.util.HashMap;

/* loaded from: classes.dex */
public class SafeSignatureModule implements ISafeSignatureModule {
    private boolean verifyInternal(int i, String str, byte[] bArr, byte[] bArr2, byte[] bArr3) {
        int errorCode;
        boolean zBooleanValue;
        long jCurrentTimeMillis = System.currentTimeMillis();
        try {
            zBooleanValue = ((Boolean) EdgeNativeImplBridge.scpInvokeEvent(1980121219, Integer.valueOf(i), str, bArr, bArr2, bArr3)).booleanValue();
            errorCode = 0;
        } catch (EdgeException e) {
            z.a.e("SEC_SDK-ttm", "Verify sigantrue fail:" + e.getErrorCode());
            errorCode = e.getErrorCode();
            zBooleanValue = false;
        }
        long jCurrentTimeMillis2 = System.currentTimeMillis();
        if (TrustedTerminalUtils.shouldSample(errorCode)) {
            String strValueOf = String.valueOf(0);
            String strValueOf2 = String.valueOf(jCurrentTimeMillis2 - jCurrentTimeMillis);
            String strValueOf3 = String.valueOf(errorCode);
            HashMap map = new HashMap();
            map.put("cost", strValueOf2);
            map.put("error", strValueOf3);
            a0.c("SafeSignatureModule", "verify", strValueOf, map);
        }
        return zBooleanValue;
    }

    @Override // com.alipay.blueshield.ITrustedModule
    public int finitialize() {
        return 0;
    }

    @Override // com.alipay.blueshield.ITrustedModule
    public int initialize(Context context) {
        return 0;
    }

    @Override // com.alipay.blueshield.ISafeSignatureModule
    public byte[] sign(int i, String str, byte[] bArr) {
        return signInternal(i, str, null, bArr, false);
    }

    public byte[] signInternal(int i, String str, byte[] bArr, byte[] bArr2, boolean z) {
        int errorCode;
        byte[] bArr3;
        long jCurrentTimeMillis = System.currentTimeMillis();
        try {
            bArr3 = (byte[]) EdgeNativeImplBridge.scpInvokeEvent(-54889831, Integer.valueOf(i), str, bArr, bArr2, Boolean.valueOf(z));
            errorCode = 0;
        } catch (EdgeException e) {
            errorCode = e.getErrorCode();
            z.a.e("SEC_SDK-ttm", "Do sigantrue fail:" + errorCode);
            bArr3 = null;
        }
        long jCurrentTimeMillis2 = System.currentTimeMillis();
        if (TrustedTerminalUtils.shouldSample(errorCode)) {
            String strValueOf = String.valueOf(0);
            String strValueOf2 = String.valueOf(jCurrentTimeMillis2 - jCurrentTimeMillis);
            String strValueOf3 = String.valueOf(errorCode);
            HashMap map = new HashMap();
            map.put("cost", strValueOf2);
            map.put("error", strValueOf3);
            a0.c("SafeSignatureModule", "sign", strValueOf, map);
        }
        return bArr3;
    }

    @Override // com.alipay.blueshield.ISafeSignatureModule
    public String signString(int i, String str, String str2) {
        try {
            byte[] bArrSignInternal = signInternal(i, str, null, str2.getBytes("UTF-8"), true);
            if (bArrSignInternal != null) {
                return new String(bArrSignInternal);
            }
            return null;
        } catch (UnsupportedEncodingException e) {
            e.printStackTrace();
            return null;
        }
    }

    @Override // com.alipay.blueshield.ISafeSignatureModule
    public boolean verify(int i, String str, byte[] bArr, byte[] bArr2) {
        return verifyInternal(i, str, null, bArr, bArr2);
    }

    @Override // com.alipay.blueshield.ISafeSignatureModule
    @Deprecated
    public byte[] sign(int i, byte[] bArr, byte[] bArr2) {
        return signInternal(i, null, bArr, bArr2, false);
    }

    @Override // com.alipay.blueshield.ISafeSignatureModule
    @Deprecated
    public boolean verify(int i, byte[] bArr, byte[] bArr2, byte[] bArr3) {
        return verifyInternal(i, null, bArr, bArr2, bArr3);
    }

    @Override // com.alipay.blueshield.ISafeSignatureModule
    @Deprecated
    public String signString(int i, byte[] bArr, String str) {
        try {
            byte[] bArrSignInternal = signInternal(i, null, bArr, str.getBytes("UTF-8"), true);
            if (bArrSignInternal != null) {
                return new String(bArrSignInternal);
            }
            return null;
        } catch (UnsupportedEncodingException e) {
            e.printStackTrace();
            return null;
        }
    }
}
