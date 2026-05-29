package com.alipay.blueshield;

import android.content.Context;
import androidx.media3.exoplayer.rtsp.SessionDescription;
import com.alipay.alipaysecuritysdk.common.encode.Base64Encode;
import com.alipay.alipaysecuritysdk.modules.x.a0;
import com.alipay.alipaysecuritysdk.modules.x.c3;
import com.alipay.alipaysecuritysdk.modules.x.y2;
import com.alipay.alipaysecuritysdk.modules.x.z;
import com.alipay.blueshield.IEvelopeCryptoModule;
import com.alipay.edge.face.EdgeException;
import com.alipay.edge.impl.EdgeNativeImplBridge;
import java.util.HashMap;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes.dex */
public class EvelopeCryptoModule implements IEvelopeCryptoModule {
    private static final String CRYPTO_DATA = "data";
    private static final String SESSION_IV = "iv";
    private static final String SESSION_KEY = "key";
    public c3 cryptoInstance = null;
    private int initStatus = -1;

    private IEvelopeCryptoModule.EvelopeCryptoResult doDecrypt(int i, int i2, String str, byte[] bArr, byte[] bArr2, byte[] bArr3, byte[] bArr4, byte[] bArr5) {
        JSONObject jSONObject;
        IEvelopeCryptoModule.EvelopeCryptoResult evelopeCryptoResult = new IEvelopeCryptoModule.EvelopeCryptoResult();
        long jCurrentTimeMillis = System.currentTimeMillis();
        try {
            try {
                jSONObject = new JSONObject((String) EdgeNativeImplBridge.scpInvokeEvent(607456952, Integer.valueOf(i), Integer.valueOf(i2), bArr, bArr2, bArr3, bArr4, str, bArr5));
            } catch (JSONException e) {
                e.printStackTrace();
                jSONObject = null;
            }
        } catch (EdgeException e2) {
            evelopeCryptoResult.errorCode = e2.getErrorCode();
        } catch (Exception e3) {
            e3.printStackTrace();
        }
        if (jSONObject == null) {
            return evelopeCryptoResult;
        }
        evelopeCryptoResult.cryptoData = Base64Encode.decode(jSONObject.optString("data"));
        evelopeCryptoResult.errorCode = 0;
        if (evelopeCryptoResult.errorCode != 0) {
            z.a.e("SEC_SDK-ttm", "Envelope decrypt fail:", new TrustedException(evelopeCryptoResult.errorCode));
        }
        long jCurrentTimeMillis2 = System.currentTimeMillis();
        if (TrustedTerminalUtils.shouldSample(evelopeCryptoResult.errorCode)) {
            String strValueOf = String.valueOf(this.initStatus);
            String strValueOf2 = String.valueOf(jCurrentTimeMillis2 - jCurrentTimeMillis);
            String strValueOf3 = String.valueOf(evelopeCryptoResult.errorCode);
            HashMap map = new HashMap();
            map.put("cost", strValueOf2);
            map.put("error", strValueOf3);
            map.put(SessionDescription.ATTR_LENGTH, String.valueOf(bArr5.length));
            a0.c("EvelopeCryptoModule", "decrypt", strValueOf, map);
        }
        return evelopeCryptoResult;
    }

    private IEvelopeCryptoModule.EvelopeCryptoResult doEncrypt(int i, int i2, String str, byte[] bArr, byte[] bArr2, byte[] bArr3, byte[] bArr4) {
        JSONObject jSONObject;
        IEvelopeCryptoModule.EvelopeCryptoResult evelopeCryptoResult = new IEvelopeCryptoModule.EvelopeCryptoResult();
        evelopeCryptoResult.errorCode = -1;
        long jCurrentTimeMillis = System.currentTimeMillis();
        try {
            try {
                jSONObject = new JSONObject((String) EdgeNativeImplBridge.scpInvokeEvent(-1995311534, Integer.valueOf(i), Integer.valueOf(i2), bArr, bArr2, bArr3, str, bArr4));
            } catch (JSONException e) {
                e.printStackTrace();
                jSONObject = null;
            }
        } catch (EdgeException e2) {
            evelopeCryptoResult.errorCode = e2.getErrorCode();
        } catch (Exception e3) {
            e3.printStackTrace();
        }
        if (jSONObject == null) {
            return evelopeCryptoResult;
        }
        String strOptString = jSONObject.optString("key");
        String strOptString2 = jSONObject.optString(SESSION_IV);
        String strOptString3 = jSONObject.optString("data");
        if (strOptString != null && strOptString.length() != 0) {
            evelopeCryptoResult.sessionKey = Base64Encode.decode(strOptString);
            if (strOptString2 != null && strOptString2.length() != 0) {
                evelopeCryptoResult.seesionIV = Base64Encode.decode(strOptString2);
                if (strOptString3 != null && strOptString3.length() != 0) {
                    evelopeCryptoResult.cryptoData = Base64Encode.decode(strOptString3);
                    evelopeCryptoResult.errorCode = 0;
                    if (evelopeCryptoResult.errorCode != 0) {
                        z.a.e("SEC_SDK-ttm", "Envelope encrypt fail:", new TrustedException(evelopeCryptoResult.errorCode));
                    }
                    long jCurrentTimeMillis2 = System.currentTimeMillis();
                    if (TrustedTerminalUtils.shouldSample(evelopeCryptoResult.errorCode)) {
                        String strValueOf = String.valueOf(this.initStatus);
                        String strValueOf2 = String.valueOf(jCurrentTimeMillis2 - jCurrentTimeMillis);
                        String strValueOf3 = String.valueOf(evelopeCryptoResult.errorCode);
                        HashMap map = new HashMap();
                        map.put("cost", strValueOf2);
                        map.put("error", strValueOf3);
                        map.put(SessionDescription.ATTR_LENGTH, String.valueOf(bArr4.length));
                        a0.c("EvelopeCryptoModule", "encrypt", strValueOf, map);
                    }
                    return evelopeCryptoResult;
                }
            }
        }
        return evelopeCryptoResult;
    }

    @Override // com.alipay.blueshield.IEvelopeCryptoModule
    public IEvelopeCryptoModule.EvelopeCryptoResult decrypt(IEvelopeCryptoModule.EvelopeCryptoParams evelopeCryptoParams, byte[] bArr) {
        return decrypt(evelopeCryptoParams, "", bArr);
    }

    @Override // com.alipay.blueshield.IEvelopeCryptoModule
    public IEvelopeCryptoModule.EvelopeCryptoResult encrypt(IEvelopeCryptoModule.EvelopeCryptoParams evelopeCryptoParams, byte[] bArr) {
        return encrypt(evelopeCryptoParams, "", bArr);
    }

    @Override // com.alipay.blueshield.ITrustedModule
    public int finitialize() {
        return 0;
    }

    @Override // com.alipay.blueshield.ITrustedModule
    public int initialize(Context context) {
        int errorCode;
        long jCurrentTimeMillis = System.currentTimeMillis();
        try {
            this.initStatus = ((Integer) EdgeNativeImplBridge.scpInvokeEvent(-1904161268, new Object[0])).intValue();
            errorCode = -1;
        } catch (EdgeException e) {
            errorCode = e.getErrorCode();
        }
        int i = this.initStatus != 0 ? errorCode : 0;
        c3 c3VarA = y2.b().a();
        this.cryptoInstance = c3VarA;
        if (c3VarA == null) {
            i = -2;
        }
        if (i != 0) {
            z.a.e("SEC_SDK-ttm", "Envelope crypto init fail:", new TrustedException(i));
        }
        long jCurrentTimeMillis2 = System.currentTimeMillis();
        if (TrustedTerminalUtils.shouldSample(i)) {
            String strValueOf = String.valueOf(this.initStatus);
            String strValueOf2 = String.valueOf(jCurrentTimeMillis2 - jCurrentTimeMillis);
            String strValueOf3 = String.valueOf(i);
            HashMap map = new HashMap();
            map.put("cost", strValueOf2);
            map.put("error", strValueOf3);
            a0.c("EvelopeCryptoModule", "initialize", strValueOf, map);
        }
        return i;
    }

    @Override // com.alipay.blueshield.IEvelopeCryptoModule
    public IEvelopeCryptoModule.EvelopeCryptoResult decrypt(IEvelopeCryptoModule.EvelopeCryptoParams evelopeCryptoParams, String str, byte[] bArr) {
        if (evelopeCryptoParams == null || bArr == null || bArr.length == 0) {
            return null;
        }
        return doDecrypt(evelopeCryptoParams.masterAlgo, evelopeCryptoParams.sessionAlgo, str, evelopeCryptoParams.masterKey, evelopeCryptoParams.sessionKey, evelopeCryptoParams.seesionIV, evelopeCryptoParams.sessionFactor, bArr);
    }

    @Override // com.alipay.blueshield.IEvelopeCryptoModule
    public IEvelopeCryptoModule.EvelopeCryptoResult encrypt(IEvelopeCryptoModule.EvelopeCryptoParams evelopeCryptoParams, String str, byte[] bArr) {
        if (evelopeCryptoParams == null || bArr == null || bArr.length == 0) {
            return null;
        }
        return doEncrypt(evelopeCryptoParams.masterAlgo, evelopeCryptoParams.sessionAlgo, str, evelopeCryptoParams.masterKey, evelopeCryptoParams.sessionKey, evelopeCryptoParams.seesionIV, bArr);
    }
}
