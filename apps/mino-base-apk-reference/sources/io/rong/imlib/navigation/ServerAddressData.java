package io.rong.imlib.navigation;

import io.rong.imlib.model.CmpData;

/* loaded from: classes3.dex */
public class ServerAddressData extends CmpData {
    public static final int PROTOCOL_HTTP = 11;
    public static final int WEIGHT_INNER_MAX = -1;
    public static final int WEIGHT_MANUAL_MIN = 101;
    public static final int WEIGHT_TOKEN_MIN = 201;

    public static ServerAddressData emptyData() {
        return new ServerAddressData("", 11, -1);
    }

    public ServerAddressData(String jsonString) {
    }

    public ServerAddressData(String addr, int protocol, int weight) {
        super(addr, protocol, weight);
    }

    public boolean equals(Object obj) {
        if (obj != null && (obj instanceof ServerAddressData)) {
            return ((ServerAddressData) obj).addr.equals(this.addr);
        }
        return false;
    }

    public int hashCode() {
        return super.hashCode();
    }
}
