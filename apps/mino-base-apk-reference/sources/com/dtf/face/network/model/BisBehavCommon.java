package com.dtf.face.network.model;

import com.alibaba.fastjson.annotation.JSONField;

/* loaded from: classes.dex */
public class BisBehavCommon {

    @JSONField(name = "invtp")
    public String invtp;

    @JSONField(name = "retry")
    public String retry;

    @JSONField(name = "tm")
    public String tm;

    public String getInvtp() {
        return this.invtp;
    }

    public String getRetry() {
        return this.retry;
    }

    public String getTm() {
        return this.tm;
    }

    public void setInvtp(String str) {
        this.invtp = str;
    }

    public void setRetry(String str) {
        this.retry = str;
    }

    public void setTm(String str) {
        this.tm = str;
    }
}
