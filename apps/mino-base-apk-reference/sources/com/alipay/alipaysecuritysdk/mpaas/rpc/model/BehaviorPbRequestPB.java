package com.alipay.alipaysecuritysdk.mpaas.rpc.model;

import com.alipay.alipaysecuritysdk.modules.x.k3;
import com.alipay.alipaysecuritysdk.modules.x.n3;

/* loaded from: classes.dex */
public final class BehaviorPbRequestPB extends k3 {
    public static final String DEFAULT_APDID = "";
    public static final String DEFAULT_APDIDTOKEN = "";
    public static final String DEFAULT_APPNAME = "";
    public static final String DEFAULT_APPVERSION = "";
    public static final String DEFAULT_BRAND = "";
    public static final String DEFAULT_FEATURES = "";
    public static final String DEFAULT_MODEL = "";
    public static final String DEFAULT_OSTYPE = "";
    public static final String DEFAULT_OSVERSION = "";
    public static final String DEFAULT_SDKVERSION = "";
    public static final String DEFAULT_USERID = "";
    public static final int TAG_APDID = 9;
    public static final int TAG_APDIDTOKEN = 8;
    public static final int TAG_APPNAME = 1;
    public static final int TAG_APPVERSION = 2;
    public static final int TAG_BRAND = 6;
    public static final int TAG_FEATURES = 11;
    public static final int TAG_MODEL = 7;
    public static final int TAG_OSTYPE = 4;
    public static final int TAG_OSVERSION = 5;
    public static final int TAG_SDKVERSION = 3;
    public static final int TAG_USERID = 10;

    @n3(tag = 9, type = k3.b.STRING)
    public String apdid;

    @n3(tag = 8, type = k3.b.STRING)
    public String apdidToken;

    @n3(tag = 1, type = k3.b.STRING)
    public String appName;

    @n3(tag = 2, type = k3.b.STRING)
    public String appVersion;

    @n3(tag = 6, type = k3.b.STRING)
    public String brand;

    @n3(tag = 11, type = k3.b.STRING)
    public String features;

    @n3(tag = 7, type = k3.b.STRING)
    public String model;

    @n3(tag = 4, type = k3.b.STRING)
    public String osType;

    @n3(tag = 5, type = k3.b.STRING)
    public String osVersion;

    @n3(tag = 3, type = k3.b.STRING)
    public String sdkVersion;

    @n3(tag = 10, type = k3.b.STRING)
    public String userId;

    public BehaviorPbRequestPB(BehaviorPbRequestPB behaviorPbRequestPB) {
        super(behaviorPbRequestPB);
        if (behaviorPbRequestPB == null) {
            return;
        }
        this.appName = behaviorPbRequestPB.appName;
        this.appVersion = behaviorPbRequestPB.appVersion;
        this.sdkVersion = behaviorPbRequestPB.sdkVersion;
        this.osType = behaviorPbRequestPB.osType;
        this.osVersion = behaviorPbRequestPB.osVersion;
        this.brand = behaviorPbRequestPB.brand;
        this.model = behaviorPbRequestPB.model;
        this.apdidToken = behaviorPbRequestPB.apdidToken;
        this.apdid = behaviorPbRequestPB.apdid;
        this.userId = behaviorPbRequestPB.userId;
        this.features = behaviorPbRequestPB.features;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof BehaviorPbRequestPB)) {
            return false;
        }
        BehaviorPbRequestPB behaviorPbRequestPB = (BehaviorPbRequestPB) obj;
        return equals(this.appName, behaviorPbRequestPB.appName) && equals(this.appVersion, behaviorPbRequestPB.appVersion) && equals(this.sdkVersion, behaviorPbRequestPB.sdkVersion) && equals(this.osType, behaviorPbRequestPB.osType) && equals(this.osVersion, behaviorPbRequestPB.osVersion) && equals(this.brand, behaviorPbRequestPB.brand) && equals(this.model, behaviorPbRequestPB.model) && equals(this.apdidToken, behaviorPbRequestPB.apdidToken) && equals(this.apdid, behaviorPbRequestPB.apdid) && equals(this.userId, behaviorPbRequestPB.userId) && equals(this.features, behaviorPbRequestPB.features);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    public BehaviorPbRequestPB fillTagValue(int i, Object obj) {
        switch (i) {
            case 1:
                this.appName = (String) obj;
                return this;
            case 2:
                this.appVersion = (String) obj;
                return this;
            case 3:
                this.sdkVersion = (String) obj;
                return this;
            case 4:
                this.osType = (String) obj;
                return this;
            case 5:
                this.osVersion = (String) obj;
                return this;
            case 6:
                this.brand = (String) obj;
                return this;
            case 7:
                this.model = (String) obj;
                return this;
            case 8:
                this.apdidToken = (String) obj;
                return this;
            case 9:
                this.apdid = (String) obj;
                return this;
            case 10:
                this.userId = (String) obj;
                return this;
            case 11:
                this.features = (String) obj;
                return this;
            default:
                return this;
        }
    }

    public int hashCode() {
        int i = this.hashCode;
        if (i != 0) {
            return i;
        }
        String str = this.appName;
        int iHashCode = (str != null ? str.hashCode() : 0) * 37;
        String str2 = this.appVersion;
        int iHashCode2 = (iHashCode + (str2 != null ? str2.hashCode() : 0)) * 37;
        String str3 = this.sdkVersion;
        int iHashCode3 = (iHashCode2 + (str3 != null ? str3.hashCode() : 0)) * 37;
        String str4 = this.osType;
        int iHashCode4 = (iHashCode3 + (str4 != null ? str4.hashCode() : 0)) * 37;
        String str5 = this.osVersion;
        int iHashCode5 = (iHashCode4 + (str5 != null ? str5.hashCode() : 0)) * 37;
        String str6 = this.brand;
        int iHashCode6 = (iHashCode5 + (str6 != null ? str6.hashCode() : 0)) * 37;
        String str7 = this.model;
        int iHashCode7 = (iHashCode6 + (str7 != null ? str7.hashCode() : 0)) * 37;
        String str8 = this.apdidToken;
        int iHashCode8 = (iHashCode7 + (str8 != null ? str8.hashCode() : 0)) * 37;
        String str9 = this.apdid;
        int iHashCode9 = (iHashCode8 + (str9 != null ? str9.hashCode() : 0)) * 37;
        String str10 = this.userId;
        int iHashCode10 = (iHashCode9 + (str10 != null ? str10.hashCode() : 0)) * 37;
        String str11 = this.features;
        int iHashCode11 = iHashCode10 + (str11 != null ? str11.hashCode() : 0);
        this.hashCode = iHashCode11;
        return iHashCode11;
    }

    public BehaviorPbRequestPB() {
    }
}
