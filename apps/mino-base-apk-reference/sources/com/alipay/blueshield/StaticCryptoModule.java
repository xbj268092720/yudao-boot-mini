package com.alipay.blueshield;

import android.content.Context;
import com.alipay.alipaysecuritysdk.common.config.GlobalConfig;
import com.alipay.alipaysecuritysdk.modules.x.a0;
import com.alipay.alipaysecuritysdk.modules.x.z;
import com.alipay.edge.face.EdgeException;
import com.alipay.edge.impl.EdgeNativeImplBridge;
import java.io.UnsupportedEncodingException;
import java.util.HashMap;

/* loaded from: classes.dex */
public class StaticCryptoModule implements IStaticCryptoModule {
    private Context context;
    private int cryptoSwitch = 0;

    private byte[] doDecrypt(int i, int i2, String str, byte[] bArr, String str2) throws EdgeException {
        return doTrustedStaticCrypto(1, i, i2, str, bArr, str2);
    }

    private byte[] doEncrypt(int i, int i2, String str, byte[] bArr, String str2) throws EdgeException {
        return doTrustedStaticCrypto(2, i, i2, str, bArr, str2);
    }

    private byte[] doTrustedStaticCrypto(int i, int i2, int i3, String str, byte[] bArr, String str2) throws EdgeException {
        try {
            return (byte[]) EdgeNativeImplBridge.scpInvokeEvent(-637368573, Integer.valueOf(i), Integer.valueOf(i2), Integer.valueOf(i3), str, bArr);
        } catch (EdgeException e) {
            if (e.getErrorCode() != 0) {
                z.a.e("SEC_SDK-ttm", "Static crypto fail:", new TrustedException(e.getErrorCode()));
            }
            throw e;
        }
    }

    @Override // com.alipay.blueshield.IStaticCryptoModule
    public byte[] decrypt(int i, String str, byte[] bArr, String str2) {
        int errorCode;
        byte[] bArrDoDecrypt;
        long jCurrentTimeMillis = System.currentTimeMillis();
        try {
            bArrDoDecrypt = doDecrypt(i, 0, str, bArr, str2);
            errorCode = 0;
        } catch (EdgeException e) {
            errorCode = e.getErrorCode();
            z.a.e("SEC_SDK-ttm", "Static crypto fail:" + e.getErrorCode());
            bArrDoDecrypt = null;
        }
        long jCurrentTimeMillis2 = System.currentTimeMillis();
        if (TrustedTerminalUtils.shouldSample(errorCode)) {
            String strValueOf = String.valueOf(0);
            String strValueOf2 = String.valueOf(jCurrentTimeMillis2 - jCurrentTimeMillis);
            String strValueOf3 = String.valueOf(errorCode);
            HashMap map = new HashMap();
            map.put("cost", strValueOf2);
            map.put("error", strValueOf3);
            map.put("switch", String.valueOf(this.cryptoSwitch));
            a0.c("StaticCryptoModule", "decrypt", strValueOf, map);
        }
        return bArrDoDecrypt;
    }

    @Override // com.alipay.blueshield.IStaticCryptoModule
    public byte[] decryptBase64(int i, String str, byte[] bArr, String str2) {
        int errorCode;
        byte[] bArrDoDecrypt;
        long jCurrentTimeMillis = System.currentTimeMillis();
        try {
            bArrDoDecrypt = doDecrypt(i, 1, str, bArr, str2);
            errorCode = 0;
        } catch (EdgeException e) {
            errorCode = e.getErrorCode();
            z.a.e("SEC_SDK-ttm", "Static crypto fail:" + e.getErrorCode());
            bArrDoDecrypt = null;
        }
        long jCurrentTimeMillis2 = System.currentTimeMillis();
        if (TrustedTerminalUtils.shouldSample(errorCode)) {
            String strValueOf = String.valueOf(0);
            String strValueOf2 = String.valueOf(jCurrentTimeMillis2 - jCurrentTimeMillis);
            String strValueOf3 = String.valueOf(errorCode);
            HashMap map = new HashMap();
            map.put("cost", strValueOf2);
            map.put("error", strValueOf3);
            map.put("switch", String.valueOf(this.cryptoSwitch));
            a0.c("StaticCryptoModule", "decryptBase64", strValueOf, map);
        }
        return bArrDoDecrypt;
    }

    @Override // com.alipay.blueshield.IStaticCryptoModule
    public String decryptStringBase64(int i, String str, String str2, String str3) {
        int i2;
        long jCurrentTimeMillis = System.currentTimeMillis();
        try {
            byte[] bArrDoDecrypt = doDecrypt(i, 1, str, str2.getBytes("UTF-8"), str3);
            str = bArrDoDecrypt != null ? new String(bArrDoDecrypt) : null;
            i2 = 0;
        } catch (EdgeException e) {
            int errorCode = e.getErrorCode();
            z.a.e("SEC_SDK-ttm", "Static crypto fail:" + e.getErrorCode());
            i2 = errorCode;
        } catch (UnsupportedEncodingException e2) {
            e2.printStackTrace();
            i2 = 301;
        }
        long jCurrentTimeMillis2 = System.currentTimeMillis();
        if (TrustedTerminalUtils.shouldSample(i2)) {
            String strValueOf = String.valueOf(0);
            String strValueOf2 = String.valueOf(jCurrentTimeMillis2 - jCurrentTimeMillis);
            String strValueOf3 = String.valueOf(i2);
            HashMap map = new HashMap();
            map.put("cost", strValueOf2);
            map.put("error", strValueOf3);
            map.put("switch", String.valueOf(this.cryptoSwitch));
            a0.c("StaticCryptoModule", "decryptStringBase64", strValueOf, map);
        }
        return str;
    }

    @Override // com.alipay.blueshield.IStaticCryptoModule
    public byte[] encrypt(int i, String str, byte[] bArr, String str2) {
        int errorCode;
        byte[] bArrDoEncrypt;
        long jCurrentTimeMillis = System.currentTimeMillis();
        try {
            bArrDoEncrypt = doEncrypt(i, 0, str, bArr, str2);
            errorCode = 0;
        } catch (EdgeException e) {
            errorCode = e.getErrorCode();
            z.a.e("SEC_SDK-ttm", "Static crypto fail:" + e.getErrorCode());
            bArrDoEncrypt = null;
        }
        long jCurrentTimeMillis2 = System.currentTimeMillis();
        if (TrustedTerminalUtils.shouldSample(errorCode)) {
            String strValueOf = String.valueOf(0);
            String strValueOf2 = String.valueOf(jCurrentTimeMillis2 - jCurrentTimeMillis);
            String strValueOf3 = String.valueOf(errorCode);
            HashMap map = new HashMap();
            map.put("cost", strValueOf2);
            map.put("error", strValueOf3);
            map.put("switch", String.valueOf(this.cryptoSwitch));
            a0.c("StaticCryptoModule", "encrypt", strValueOf, map);
        }
        return bArrDoEncrypt;
    }

    @Override // com.alipay.blueshield.IStaticCryptoModule
    public byte[] encryptBase64(int i, String str, byte[] bArr, String str2) {
        int errorCode;
        byte[] bArrDoEncrypt;
        long jCurrentTimeMillis = System.currentTimeMillis();
        try {
            bArrDoEncrypt = doEncrypt(i, 1, str, bArr, str2);
            errorCode = 0;
        } catch (EdgeException e) {
            errorCode = e.getErrorCode();
            z.a.e("SEC_SDK-ttm", "Static crypto fail:" + e.getErrorCode());
            bArrDoEncrypt = null;
        }
        long jCurrentTimeMillis2 = System.currentTimeMillis();
        if (TrustedTerminalUtils.shouldSample(errorCode)) {
            String strValueOf = String.valueOf(0);
            String strValueOf2 = String.valueOf(jCurrentTimeMillis2 - jCurrentTimeMillis);
            String strValueOf3 = String.valueOf(errorCode);
            HashMap map = new HashMap();
            map.put("cost", strValueOf2);
            map.put("error", strValueOf3);
            map.put("switch", String.valueOf(this.cryptoSwitch));
            a0.c("StaticCryptoModule", "encryptBase64", strValueOf, map);
        }
        return bArrDoEncrypt;
    }

    @Override // com.alipay.blueshield.IStaticCryptoModule
    public String encryptStringBase64(int i, String str, String str2, String str3) {
        int i2;
        long jCurrentTimeMillis = System.currentTimeMillis();
        try {
            byte[] bArrDoEncrypt = doEncrypt(i, 1, str, str2.getBytes("UTF-8"), str3);
            str = bArrDoEncrypt != null ? new String(bArrDoEncrypt) : null;
            i2 = 0;
        } catch (EdgeException e) {
            int errorCode = e.getErrorCode();
            z.a.e("SEC_SDK-ttm", "Static crypto fail:" + e.getErrorCode());
            i2 = errorCode;
        } catch (UnsupportedEncodingException e2) {
            e2.printStackTrace();
            i2 = 301;
        }
        long jCurrentTimeMillis2 = System.currentTimeMillis();
        if (TrustedTerminalUtils.shouldSample(i2)) {
            String strValueOf = String.valueOf(0);
            String strValueOf2 = String.valueOf(jCurrentTimeMillis2 - jCurrentTimeMillis);
            String strValueOf3 = String.valueOf(i2);
            HashMap map = new HashMap();
            map.put("cost", strValueOf2);
            map.put("error", strValueOf3);
            map.put("switch", String.valueOf(this.cryptoSwitch));
            a0.c("StaticCryptoModule", "encryptStringBase64", strValueOf, map);
        }
        return str;
    }

    @Override // com.alipay.blueshield.ITrustedModule
    public int finitialize() {
        return 0;
    }

    @Override // com.alipay.blueshield.ITrustedModule
    public int initialize(Context context) {
        this.context = context;
        try {
            this.cryptoSwitch = Integer.parseInt(GlobalConfig.getGlobalSwitch("edge_security_guard_crypto_switch"));
        } catch (Throwable unused) {
            this.cryptoSwitch = 0;
        }
        return 0;
    }
}
