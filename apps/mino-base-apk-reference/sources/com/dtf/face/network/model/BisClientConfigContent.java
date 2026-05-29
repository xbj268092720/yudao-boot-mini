package com.dtf.face.network.model;

import com.alibaba.fastjson.annotation.JSONField;

/* loaded from: classes.dex */
public class BisClientConfigContent {

    @JSONField(name = "androidcfg")
    private String androidcfg;

    @JSONField(name = "ioscfg")
    private String ioscfg;

    @JSONField(name = "sampleMode")
    private int sampleMode;

    @JSONField(name = "token")
    private String token;

    @JSONField(name = "type")
    private int type;

    public String getAndroidcfg() {
        return this.androidcfg;
    }

    public String getIoscfg() {
        return this.ioscfg;
    }

    public int getSampleMode() {
        return this.sampleMode;
    }

    public String getToken() {
        return this.token;
    }

    public int getType() {
        return this.type;
    }

    public void setAndroidcfg(String str) {
        this.androidcfg = str;
    }

    public void setIoscfg(String str) {
        this.ioscfg = str;
    }

    public void setSampleMode(int i) {
        this.sampleMode = i;
    }

    public void setToken(String str) {
        this.token = str;
    }

    public void setType(int i) {
        this.type = i;
    }
}
