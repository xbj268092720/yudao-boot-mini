package com.dtf.face.network.model;

import com.alibaba.fastjson.annotation.JSONField;
import com.dtf.toyger.base.face.ToygerFaceService;

/* loaded from: classes.dex */
public class BisBehavToken {

    @JSONField(name = "apdid")
    public String apdid;

    @JSONField(name = "appid")
    public String appid;

    @JSONField(name = "behid")
    @Deprecated
    public String behid;

    @JSONField(name = "bizid")
    public String bizid;

    @JSONField(name = "token")
    public String token;

    @JSONField(name = ToygerFaceService.KEY_TOYGER_UID)
    public String uid;

    @JSONField(name = "type")
    @Deprecated
    public int type = 0;

    @JSONField(name = "sampleMode")
    @Deprecated
    public int sampleMode = 0;

    @JSONField(name = "verifyid")
    public String verifyid = "";

    @JSONField(name = "vtoken")
    @Deprecated
    public String vtoken = "";

    @JSONField(name = "apdidToken")
    public String apdidToken = "";

    public String getApdid() {
        return this.apdid;
    }

    public String getApdidToken() {
        return this.apdidToken;
    }

    public String getAppid() {
        return this.appid;
    }

    public String getBehid() {
        return this.behid;
    }

    public String getBizid() {
        return this.bizid;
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

    public String getUid() {
        return this.uid;
    }

    public String getVerifyid() {
        return this.verifyid;
    }

    public String getVtoken() {
        return this.vtoken;
    }

    public void setApdid(String str) {
        this.apdid = str;
    }

    public void setApdidToken(String str) {
        this.apdidToken = str;
    }

    public void setAppid(String str) {
        this.appid = str;
    }

    public void setBehid(String str) {
        this.behid = str;
    }

    public void setBizid(String str) {
        this.bizid = str;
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

    public void setUid(String str) {
        this.uid = str;
    }

    public void setVerifyid(String str) {
        this.verifyid = str;
    }

    public void setVtoken(String str) {
        this.vtoken = str;
    }
}
