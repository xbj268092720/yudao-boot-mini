package com.alipay.alipaysecuritysdk.common.config;

/* loaded from: classes.dex */
public enum Locale {
    China("China"),
    FinTech("FinTech"),
    America("America"),
    Singapore("Singapore"),
    Indonesia("Indonesia"),
    Malaysia("Malaysia"),
    XingHui("XingHui"),
    DefaultSeaIpay("DefaultSeaIpay"),
    VietnamIpay("VietnamIpay"),
    IndonesiaIpay("IndonesiaIpay"),
    MalaysiaIpay("MalaysiaIpay"),
    SingaporeIpay("SingaporeIpay"),
    ThailandIpay("ThailandIpay"),
    PhilippinesIpay("PhilippinesIpay"),
    Ebuckler("Ebuckler"),
    TinyAppCloud("TinyAppCloud"),
    Custom("Custom");

    private String name;

    Locale(String str) {
        this.name = str;
    }

    public String getName() {
        return this.name;
    }

    public void setName(String str) {
        this.name = str;
    }
}
