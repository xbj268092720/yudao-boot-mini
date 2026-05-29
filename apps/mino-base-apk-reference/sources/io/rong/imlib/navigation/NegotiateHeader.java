package io.rong.imlib.navigation;

import com.alipay.alipaysecuritysdk.common.config.Constant;
import com.mobile.auth.BuildConfig;

/* loaded from: classes3.dex */
public enum NegotiateHeader {
    CONN("conn", "1,2"),
    RTC("rtc", "4"),
    LOG(BuildConfig.FLAVOR_type, "2"),
    ANDROID(Constant.SDK_OS, "12");

    private String name;
    private String value;

    NegotiateHeader(String name, String value) {
        this.name = name;
        this.value = value;
    }

    public String getValue() {
        return this.value;
    }

    public String getName() {
        return this.name;
    }
}
