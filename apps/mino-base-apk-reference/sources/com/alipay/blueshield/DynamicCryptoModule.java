package com.alipay.blueshield;

import android.content.Context;
import androidx.media3.exoplayer.rtsp.SessionDescription;
import com.alipay.alipaysecuritysdk.modules.x.a0;
import com.alipay.alipaysecuritysdk.modules.x.c3;
import com.alipay.alipaysecuritysdk.modules.x.y2;
import com.alipay.alipaysecuritysdk.modules.x.z;
import java.util.HashMap;

/* loaded from: classes.dex */
public class DynamicCryptoModule implements IDynamicCryptoModule {
    public c3 cryptoInstance = null;

    @Override // com.alipay.blueshield.IDynamicCryptoModule
    public byte[] decrypt(byte[] bArr) {
        if (this.cryptoInstance == null || bArr == null) {
            return null;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        byte[] bArrA = this.cryptoInstance.a(bArr);
        long jCurrentTimeMillis2 = System.currentTimeMillis();
        if (TrustedTerminalUtils.shouldSample(0)) {
            String strValueOf = String.valueOf(0);
            String strValueOf2 = String.valueOf(jCurrentTimeMillis2 - jCurrentTimeMillis);
            String strValueOf3 = String.valueOf(0);
            HashMap map = new HashMap();
            map.put("cost", strValueOf2);
            map.put("error", strValueOf3);
            map.put(SessionDescription.ATTR_LENGTH, String.valueOf(bArr.length));
            a0.c("DynamicCryptoModule", "decrypt", strValueOf, map);
        }
        return bArrA;
    }

    @Override // com.alipay.blueshield.IDynamicCryptoModule
    public byte[] encrypt(byte[] bArr) {
        if (this.cryptoInstance == null || bArr == null) {
            return null;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        byte[] bArrB = this.cryptoInstance.b(bArr);
        long jCurrentTimeMillis2 = System.currentTimeMillis();
        if (TrustedTerminalUtils.shouldSample(0)) {
            String strValueOf = String.valueOf(0);
            String strValueOf2 = String.valueOf(jCurrentTimeMillis2 - jCurrentTimeMillis);
            String strValueOf3 = String.valueOf(0);
            HashMap map = new HashMap();
            map.put("cost", strValueOf2);
            map.put("error", strValueOf3);
            map.put(SessionDescription.ATTR_LENGTH, String.valueOf(bArr.length));
            a0.c("DynamicCryptoModule", "encrypt", strValueOf, map);
        }
        return bArrB;
    }

    @Override // com.alipay.blueshield.ITrustedModule
    public int finitialize() {
        c3 c3Var = this.cryptoInstance;
        if (c3Var == null) {
            return 0;
        }
        c3Var.a();
        return 0;
    }

    @Override // com.alipay.blueshield.ITrustedModule
    public int initialize(Context context) {
        long jCurrentTimeMillis = System.currentTimeMillis();
        c3 c3VarA = y2.b().a();
        this.cryptoInstance = c3VarA;
        int i = c3VarA != null ? 0 : -1;
        if (i != 0) {
            z.a.e("SEC_SDK-ttm", "Dynamic crypto init fail:", new TrustedException(i));
        }
        long jCurrentTimeMillis2 = System.currentTimeMillis();
        if (TrustedTerminalUtils.shouldSample(i)) {
            String strValueOf = String.valueOf(i);
            String strValueOf2 = String.valueOf(jCurrentTimeMillis2 - jCurrentTimeMillis);
            String strValueOf3 = String.valueOf(i);
            HashMap map = new HashMap();
            map.put("cost", strValueOf2);
            map.put("error", strValueOf3);
            a0.c("DynamicCryptoModule", "initialize", strValueOf, map);
        }
        return i;
    }
}
