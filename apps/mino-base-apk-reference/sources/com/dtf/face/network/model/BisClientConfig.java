package com.dtf.face.network.model;

import com.alibaba.fastjson.annotation.JSONField;

/* loaded from: classes.dex */
public class BisClientConfig {

    @JSONField(name = "content")
    private String content;

    @JSONField(name = "sign")
    private String sign = "";

    public String getContent() {
        return this.content;
    }

    public String getSign() {
        return this.sign;
    }

    public void setContent(String str) {
        this.content = str;
    }

    public void setSign(String str) {
        this.sign = str;
    }
}
