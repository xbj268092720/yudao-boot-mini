package com.unity3d.player;

import android.text.TextUtils;
import java.util.Map;

/* loaded from: classes2.dex */
public class PayResult {
    private String memo;
    private String result;
    private String resultStatus;

    public PayResult(Map<String, String> map) {
        if (map == null) {
            return;
        }
        for (String str : map.keySet()) {
            if (TextUtils.equals(str, com.alipay.sdk.m.y.o.a)) {
                this.resultStatus = map.get(str);
            } else if (TextUtils.equals(str, com.alipay.sdk.m.y.o.c)) {
                this.result = map.get(str);
            } else if (TextUtils.equals(str, com.alipay.sdk.m.y.o.b)) {
                this.memo = map.get(str);
            }
        }
    }

    public String toString() {
        return "resultStatus={" + this.resultStatus + "};memo={" + this.memo + "};result={" + this.result + com.alipay.sdk.m.y.l.d;
    }

    public String getResultStatus() {
        return this.resultStatus;
    }

    public String getMemo() {
        return this.memo;
    }

    public String getResult() {
        return this.result;
    }
}
