package io.rong.imlib.navigation;

import io.rong.imlib.common.DeviceUtils;

/* loaded from: classes3.dex */
public enum NegotiateConnectionType {
    CONN_RTMP(1),
    CONN_TLS(2),
    CONN_RPP(3),
    CONN_QUIC(4);

    private int type;

    NegotiateConnectionType(int type) {
        this.type = type;
    }

    public int getType() {
        return this.type;
    }

    public static boolean canSupportQuic() {
        return DeviceUtils.isBuildVersionFromAndroidL();
    }
}
