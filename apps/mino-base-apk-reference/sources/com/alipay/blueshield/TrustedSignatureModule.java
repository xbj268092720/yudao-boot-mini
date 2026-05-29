package com.alipay.blueshield;

import android.content.Context;
import android.os.SystemClock;
import androidx.media3.common.PlaybackException;
import androidx.media3.exoplayer.rtsp.SessionDescription;
import com.alipay.alipaysecuritysdk.common.config.GlobalConfig;
import com.alipay.alipaysecuritysdk.modules.x.a0;
import com.alipay.alipaysecuritysdk.modules.x.b0;
import com.alipay.alipaysecuritysdk.modules.x.z;
import com.alipay.edge.face.EdgeException;
import com.alipay.edge.impl.EdgeNativeImplBridge;
import java.io.UnsupportedEncodingException;
import java.util.HashMap;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes.dex */
public class TrustedSignatureModule implements ITrustedSignatureModule {
    private static final int OPEN = 1;
    private Context context;
    private int signSwitch = 0;
    private String signSwitchStr = "0";
    private int colorSwitch = 0;
    private String colorSwitchStr = "0";
    private volatile int initStatus = 0;

    private void appendDeviceColor(HashMap<String, String> map) throws JSONException {
        if (1 != this.colorSwitch) {
            return;
        }
        try {
            String colorLabel = b0.b().h.getColorLabel(0, b0.b().c, null);
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("x", colorLabel);
            map.put(ITrustedSignatureModule.SIGN_RET_KEY_DJY_COLOR, jSONObject.toString());
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    private HashMap<String, String> compatSecurityGuardSign(int i, String str, String str2, String str3, int i2) throws EdgeException {
        return doTrustedSecurityGuardSign(i, str, str2, str3);
    }

    private HashMap<String, String> computeTrustedSign(int i, int i2, String str, String str2, String str3, String str4) throws EdgeException {
        HashMap<String, String> map = new HashMap<>();
        try {
            try {
                String str5 = (String) EdgeNativeImplBridge.scpInvokeEvent(-1278760675, Integer.valueOf(i), Integer.valueOf(i2), str, str2, str3, str4.getBytes("UTF-8"));
                String str6 = "sign blueshield: " + str5;
                try {
                    JSONObject jSONObject = new JSONObject(str5);
                    map.put(ITrustedSignatureModule.SIGN_RET_KEY_DJY_SIGN, jSONObject.getString(ITrustedSignatureModule.SIGN_RET_KEY_DJY_SIGN));
                    map.put(ITrustedSignatureModule.SIGN_RET_KEY_DJY_COLOR, jSONObject.getString(ITrustedSignatureModule.SIGN_RET_KEY_DJY_COLOR));
                    map.put(ITrustedSignatureModule.SIGN_RET_KEY_DJY_CA, jSONObject.optString(ITrustedSignatureModule.SIGN_RET_KEY_DJY_CA, ""));
                    if (jSONObject.has(ITrustedSignatureModule.SIGN_RET_KEY_DJY_CA_ERROR)) {
                        try {
                            a0.a("11", str, jSONObject.getString(ITrustedSignatureModule.SIGN_RET_KEY_DJY_CA_ERROR), PlaybackException.ERROR_CODE_DRM_SCHEME_UNSUPPORTED, null);
                        } catch (Throwable th) {
                            String str7 = "sign ca error: " + th;
                        }
                    }
                    return map;
                } catch (JSONException unused) {
                    throw new TrustedException(403);
                }
            } catch (EdgeException e) {
                throw new TrustedException(e.getErrorCode());
            }
        } catch (UnsupportedEncodingException unused2) {
            throw new TrustedException(401);
        }
    }

    private HashMap<String, String> doTrustedSecurityGuardSign(int i, String str, String str2, String str3) throws EdgeException {
        HashMap<String, String> map = new HashMap<>();
        try {
            try {
                map.put(ITrustedSignatureModule.SIGN_RET_KEY_DJY_SIGN, (String) EdgeNativeImplBridge.scpInvokeEvent(719963126, Integer.valueOf(i), str, str2, str3.getBytes("UTF-8")));
                return map;
            } catch (EdgeException e) {
                throw new TrustedException(e.getErrorCode());
            }
        } catch (UnsupportedEncodingException unused) {
            throw new TrustedException(401);
        }
    }

    @Override // com.alipay.blueshield.ITrustedModule
    public int finitialize() {
        return 0;
    }

    /* JADX WARN: Removed duplicated region for block: B:70:0x0164  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x017b  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x01bf  */
    @Override // com.alipay.blueshield.ITrustedSignatureModule
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public HashMap<String, String> getSign(HashMap<String, Object> map) throws JSONException {
        int i;
        int iIntValue;
        int length;
        HashMap<String, String> map2;
        int errorCode;
        int i2;
        boolean zShouldSample;
        Object obj;
        Object obj2;
        Object obj3;
        String str;
        long jElapsedRealtime;
        long jElapsedRealtime2 = SystemClock.elapsedRealtime();
        int iIntValue2 = -1;
        int i3 = 0;
        if (map != null && (obj = map.get(ITrustedSignatureModule.SIGN_PARAM_KEY_SIGN_TYPE)) != null && (obj2 = map.get("appKey")) != null && (obj3 = map.get("signData")) != null) {
            Object obj4 = map.get(ITrustedSignatureModule.SIGN_PARAM_KEY_SIGN_AUTHCODE);
            Object obj5 = map.get(ITrustedSignatureModule.SIGN_PARAM_KEY_SIGN_SWITCH);
            try {
                iIntValue = ((Integer) obj).intValue();
                try {
                    String str2 = (String) obj2;
                    String str3 = (String) obj3;
                    length = str3.length();
                    try {
                        iIntValue2 = obj5 != null ? ((Integer) obj5).intValue() : this.signSwitch;
                        i = iIntValue2;
                        if (obj4 != null) {
                            try {
                                str = (String) obj4;
                            } catch (Throwable unused) {
                            }
                        } else {
                            str = "";
                        }
                    } catch (Throwable unused2) {
                        i = iIntValue2;
                    }
                    if (iIntValue == 0 || iIntValue == 1) {
                        String str4 = "sign blushield type=" + (iIntValue == 0 ? "0" : "1") + " appKey=" + str2;
                        try {
                            map2 = compatSecurityGuardSign(iIntValue, str2, str, str3, i);
                            appendDeviceColor(map2);
                            i2 = i;
                            errorCode = 0;
                        } catch (EdgeException e) {
                            errorCode = e.getErrorCode();
                        }
                    } else {
                        if (iIntValue != 4) {
                            errorCode = 402;
                        } else {
                            try {
                                jElapsedRealtime = SystemClock.elapsedRealtime();
                            } catch (EdgeException e2) {
                                e = e2;
                                jElapsedRealtime = 0;
                            }
                            try {
                                if (this.initStatus == 0) {
                                    this.initStatus = ((Integer) EdgeNativeImplBridge.scpInvokeEvent(-2024760659, new Object[0])).intValue();
                                }
                                long jElapsedRealtime3 = SystemClock.elapsedRealtime();
                                Object obj6 = map.get(ITrustedSignatureModule.SIGN_PARAM_KEY_SIGN_ENV);
                                Object obj7 = map.get("api");
                                if (obj7 != null) {
                                    String str5 = (String) obj7;
                                    String str6 = "sign blushield type=4 appKey=" + str2 + " api=" + str5 + " cost=" + (jElapsedRealtime3 - jElapsedRealtime);
                                    try {
                                        map2 = computeTrustedSign(iIntValue, obj6 != null ? ((Integer) obj6).intValue() : 0, str5, str2, str, str3);
                                        i2 = i;
                                        errorCode = 0;
                                    } catch (EdgeException e3) {
                                        errorCode = e3.getErrorCode();
                                    }
                                }
                                iIntValue2 = iIntValue;
                                i3 = length;
                            } catch (EdgeException e4) {
                                e = e4;
                                errorCode = e.getErrorCode();
                                z.a.e("SEC_SDK-ttm", "sign blushield init failed：" + errorCode + " cost: " + (0 - jElapsedRealtime));
                                i2 = i;
                                map2 = null;
                                if (errorCode != 0) {
                                }
                                if (map2 == null) {
                                }
                                map2.put(ITrustedSignatureModule.SIGN_RET_KEY_DJY_ERROR, String.valueOf(errorCode));
                                map2.put(ITrustedSignatureModule.SIGN_RET_KEY_SG_SWITCH, String.valueOf(i2));
                                long jElapsedRealtime4 = SystemClock.elapsedRealtime() - jElapsedRealtime2;
                                StringBuilder sb = new StringBuilder(100);
                                sb.append("sign blushield signSwitch=");
                                sb.append(i2);
                                sb.append(" colorSwitch=");
                                sb.append(this.colorSwitchStr);
                                sb.append(" cost=");
                                sb.append(jElapsedRealtime4);
                                zShouldSample = TrustedTerminalUtils.shouldSample(errorCode);
                                if (zShouldSample) {
                                }
                                String str7 = "sign blushield sample=" + zShouldSample + " error=" + errorCode;
                                return map2;
                            }
                        }
                        i2 = i;
                        map2 = null;
                    }
                } catch (Throwable unused3) {
                    i = -1;
                    iIntValue2 = iIntValue;
                    i3 = 0;
                    iIntValue = iIntValue2;
                    length = i3;
                    map2 = null;
                    errorCode = 401;
                    i2 = i;
                    if (errorCode != 0) {
                    }
                    if (map2 == null) {
                    }
                    map2.put(ITrustedSignatureModule.SIGN_RET_KEY_DJY_ERROR, String.valueOf(errorCode));
                    map2.put(ITrustedSignatureModule.SIGN_RET_KEY_SG_SWITCH, String.valueOf(i2));
                    long jElapsedRealtime42 = SystemClock.elapsedRealtime() - jElapsedRealtime2;
                    StringBuilder sb2 = new StringBuilder(100);
                    sb2.append("sign blushield signSwitch=");
                    sb2.append(i2);
                    sb2.append(" colorSwitch=");
                    sb2.append(this.colorSwitchStr);
                    sb2.append(" cost=");
                    sb2.append(jElapsedRealtime42);
                    zShouldSample = TrustedTerminalUtils.shouldSample(errorCode);
                    if (zShouldSample) {
                    }
                    String str72 = "sign blushield sample=" + zShouldSample + " error=" + errorCode;
                    return map2;
                }
            } catch (Throwable unused4) {
                i = -1;
            }
            if (errorCode != 0) {
                z.a.e("SEC_SDK-ttm", "sign blushield get sign failed：" + errorCode);
            }
            if (map2 == null) {
                map2 = new HashMap<>();
            }
            map2.put(ITrustedSignatureModule.SIGN_RET_KEY_DJY_ERROR, String.valueOf(errorCode));
            map2.put(ITrustedSignatureModule.SIGN_RET_KEY_SG_SWITCH, String.valueOf(i2));
            long jElapsedRealtime422 = SystemClock.elapsedRealtime() - jElapsedRealtime2;
            StringBuilder sb22 = new StringBuilder(100);
            sb22.append("sign blushield signSwitch=");
            sb22.append(i2);
            sb22.append(" colorSwitch=");
            sb22.append(this.colorSwitchStr);
            sb22.append(" cost=");
            sb22.append(jElapsedRealtime422);
            zShouldSample = TrustedTerminalUtils.shouldSample(errorCode);
            if (zShouldSample) {
                String strValueOf = String.valueOf(this.initStatus);
                String strValueOf2 = String.valueOf(errorCode);
                HashMap map3 = new HashMap();
                map3.put("type", String.valueOf(iIntValue));
                map3.put(SessionDescription.ATTR_LENGTH, String.valueOf(length));
                map3.put("cost", String.valueOf(jElapsedRealtime422));
                map3.put("error", strValueOf2);
                map3.put("switch", String.valueOf(i2));
                map3.put("sign", map2.get(ITrustedSignatureModule.SIGN_RET_KEY_DJY_SIGN));
                map3.put("color", map2.get(ITrustedSignatureModule.SIGN_RET_KEY_DJY_COLOR));
                a0.c("TrustedSignatureModule", "getSign", strValueOf, map3);
            }
            String str722 = "sign blushield sample=" + zShouldSample + " error=" + errorCode;
            return map2;
        }
        i = -1;
        iIntValue = iIntValue2;
        length = i3;
        map2 = null;
        errorCode = 401;
        i2 = i;
        if (errorCode != 0) {
        }
        if (map2 == null) {
        }
        map2.put(ITrustedSignatureModule.SIGN_RET_KEY_DJY_ERROR, String.valueOf(errorCode));
        map2.put(ITrustedSignatureModule.SIGN_RET_KEY_SG_SWITCH, String.valueOf(i2));
        long jElapsedRealtime4222 = SystemClock.elapsedRealtime() - jElapsedRealtime2;
        StringBuilder sb222 = new StringBuilder(100);
        sb222.append("sign blushield signSwitch=");
        sb222.append(i2);
        sb222.append(" colorSwitch=");
        sb222.append(this.colorSwitchStr);
        sb222.append(" cost=");
        sb222.append(jElapsedRealtime4222);
        zShouldSample = TrustedTerminalUtils.shouldSample(errorCode);
        if (zShouldSample) {
        }
        String str7222 = "sign blushield sample=" + zShouldSample + " error=" + errorCode;
        return map2;
    }

    @Override // com.alipay.blueshield.ITrustedModule
    public int initialize(Context context) {
        this.context = context;
        this.signSwitchStr = GlobalConfig.getGlobalSwitch("edge_security_guard_sign_switch");
        this.colorSwitchStr = GlobalConfig.getGlobalSwitch("edge_security_guard_color_switch");
        try {
            this.signSwitch = Integer.parseInt(this.signSwitchStr);
        } catch (Throwable unused) {
            this.signSwitch = 0;
        }
        try {
            this.colorSwitch = Integer.parseInt(this.colorSwitchStr);
        } catch (Throwable unused2) {
            this.colorSwitch = 0;
        }
        return 0;
    }
}
