package com.mobile.auth.gatewayauth.network;

import android.content.Context;
import android.net.Network;
import com.ali.security.MinosSecurityLoad_714568ed00e79c533b6152d1225bd353;
import com.mobile.auth.gatewayauth.model.LimitConfig;
import com.mobile.auth.gatewayauth.model.popsdkconfig.ConfigData;
import com.mobile.auth.gatewayauth.model.popsdkconfig.SDKConfigRespone;
import com.mobile.auth.gatewayauth.model.popsdkconfig.UploadData;
import com.mobile.auth.w.e;
import com.nirvana.tools.jsoner.JsonType;
import java.io.IOException;

/* loaded from: classes2.dex */
public class RequestUtil {
    public static final String PUBLIC_SECKEY = "MIGfMA0GCSqGSIb3DQEBAQUAA4GNADCBiQKBgQCLShWjAtxJv3g2VPIYOOAv4rnVDdLkdseKm7+KOkCBLV9SKY5oqksFaXcLZ+nRnjnczhze5eGKhevwliUyag6x96GyXI2WagKIoB7Uwl2byl0xB5bNvYzf+x/DKHTSoGJshU6shXWXcjGFq+mUiPhM3WGZoqdY+vvqOWD+tga8XQIDAQAB";

    /* renamed from: com.mobile.auth.gatewayauth.network.RequestUtil$1, reason: invalid class name */
    static class AnonymousClass1 extends JsonType<SDKConfigRespone> {
        AnonymousClass1() {
        }
    }

    /* renamed from: com.mobile.auth.gatewayauth.network.RequestUtil$2, reason: invalid class name */
    static class AnonymousClass2 extends JsonType<UploadData> {
        AnonymousClass2() {
        }
    }

    /* renamed from: com.mobile.auth.gatewayauth.network.RequestUtil$3, reason: invalid class name */
    static class AnonymousClass3 extends JsonType<DispatchInfoRespone> {
        AnonymousClass3() {
        }
    }

    /* renamed from: com.mobile.auth.gatewayauth.network.RequestUtil$4, reason: invalid class name */
    static class AnonymousClass4 extends JsonType<DispatchInfoItem> {
        AnonymousClass4() {
        }
    }

    static {
        MinosSecurityLoad_714568ed00e79c533b6152d1225bd353.SLoad("pns-2.14.14-LogOnlineStandardCuumRelease_alijtca_plus");
    }

    private static native String assembleCustomizeToken(Context context, String str, String str2);

    private static native String assembleToken(Context context, String str, String str2, String str3);

    public static native String getCmOpeatorInfo(String str, String str2);

    public static native String getCmOpeatorMsg(Context context, String str, Network network);

    private static native LimitConfig getConfig(ConfigData configData);

    public static native e getPrivateKey(Context context, String str, String str2);

    public static native String getSDKConfigByPop(String str, String str2);

    public static native DispatchInfoRespone queryDispatchInfo(Context context, String str, String str2, String str3, int i);

    public static native String uploadUserTrackInfoByPop(String str, String str2) throws IOException;
}
