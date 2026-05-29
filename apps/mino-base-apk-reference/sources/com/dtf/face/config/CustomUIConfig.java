package com.dtf.face.config;

import com.alibaba.fastjson.JSONObject;

/* loaded from: classes.dex */
public class CustomUIConfig {
    private JSONObject docConfig;
    private String errMsg;
    private FaceConfig faceConfig;
    private GuideConfig guideConfig;
    private boolean isValid = true;
    private JSONObject nfcConfig;

    public JSONObject getDocConfig() {
        return this.docConfig;
    }

    public String getErrMsg() {
        return this.errMsg;
    }

    public FaceConfig getFaceConfig() {
        if (this.faceConfig == null) {
            this.faceConfig = new FaceConfig();
        }
        return this.faceConfig;
    }

    public GuideConfig getGuideConfig() {
        if (this.guideConfig == null) {
            this.guideConfig = new GuideConfig();
        }
        return this.guideConfig;
    }

    public GuideConfig getLoadingConfig() {
        return this.guideConfig;
    }

    public JSONObject getNfcConfig() {
        return this.nfcConfig;
    }

    public boolean isValid() {
        return this.isValid;
    }

    public void setDocConfig(JSONObject jSONObject) {
        this.docConfig = jSONObject;
    }

    public void setErrMsg(String str) {
        this.errMsg = str;
    }

    public void setFaceConfig(FaceConfig faceConfig) {
        this.faceConfig = faceConfig;
    }

    public void setGuideConfig(GuideConfig guideConfig) {
        this.guideConfig = guideConfig;
    }

    public void setLoadingConfig(GuideConfig guideConfig) {
        this.guideConfig = guideConfig;
    }

    public void setNfcConfig(JSONObject jSONObject) {
        this.nfcConfig = jSONObject;
    }

    public void setValid(boolean z) {
        this.isValid = z;
    }
}
