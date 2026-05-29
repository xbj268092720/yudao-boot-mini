package com.dtf.face.config;

import com.alibaba.fastjson.annotation.JSONField;

/* loaded from: classes.dex */
public class VoiceConfig {

    @JSONField(name = "navi")
    private NavigatePage navi = new NavigatePage();

    @JSONField(name = "coll")
    private VoiceColl coll = new VoiceColl();

    public VoiceColl getColl() {
        return this.coll;
    }

    public NavigatePage getNavi() {
        return this.navi;
    }

    public void setColl(VoiceColl voiceColl) {
        this.coll = voiceColl;
    }

    public void setNavi(NavigatePage navigatePage) {
        this.navi = navigatePage;
    }
}
