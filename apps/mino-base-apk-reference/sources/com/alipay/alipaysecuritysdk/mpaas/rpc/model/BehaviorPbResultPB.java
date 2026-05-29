package com.alipay.alipaysecuritysdk.mpaas.rpc.model;

import com.alipay.alipaysecuritysdk.modules.x.k3;
import com.alipay.alipaysecuritysdk.modules.x.n3;

/* loaded from: classes.dex */
public final class BehaviorPbResultPB extends k3 {
    public static final String DEFAULT_RESULTCODE = "";
    public static final Boolean DEFAULT_SUCCESS = Boolean.FALSE;
    public static final int TAG_CONF = 3;
    public static final int TAG_RESULTCODE = 2;
    public static final int TAG_SUCCESS = 1;

    @n3(tag = 3)
    public MapStringString conf;

    @n3(tag = 2, type = k3.b.STRING)
    public String resultCode;

    @n3(tag = 1, type = k3.b.BOOL)
    public Boolean success;

    public BehaviorPbResultPB(BehaviorPbResultPB behaviorPbResultPB) {
        super(behaviorPbResultPB);
        if (behaviorPbResultPB == null) {
            return;
        }
        this.success = behaviorPbResultPB.success;
        this.resultCode = behaviorPbResultPB.resultCode;
        this.conf = behaviorPbResultPB.conf;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof BehaviorPbResultPB)) {
            return false;
        }
        BehaviorPbResultPB behaviorPbResultPB = (BehaviorPbResultPB) obj;
        return equals(this.success, behaviorPbResultPB.success) && equals(this.resultCode, behaviorPbResultPB.resultCode) && equals(this.conf, behaviorPbResultPB.conf);
    }

    public BehaviorPbResultPB fillTagValue(int i, Object obj) {
        if (i == 1) {
            this.success = (Boolean) obj;
        } else if (i == 2) {
            this.resultCode = (String) obj;
        } else if (i == 3) {
            this.conf = (MapStringString) obj;
        }
        return this;
    }

    public int hashCode() {
        int i = this.hashCode;
        if (i != 0) {
            return i;
        }
        Boolean bool = this.success;
        int iHashCode = (bool != null ? bool.hashCode() : 0) * 37;
        String str = this.resultCode;
        int iHashCode2 = (iHashCode + (str != null ? str.hashCode() : 0)) * 37;
        MapStringString mapStringString = this.conf;
        int iHashCode3 = iHashCode2 + (mapStringString != null ? mapStringString.hashCode() : 0);
        this.hashCode = iHashCode3;
        return iHashCode3;
    }

    public BehaviorPbResultPB() {
    }
}
