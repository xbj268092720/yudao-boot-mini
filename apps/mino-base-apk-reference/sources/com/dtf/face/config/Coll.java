package com.dtf.face.config;

import com.alibaba.fastjson.annotation.JSONField;
import com.alibaba.fastjson.asm.Opcodes;

/* loaded from: classes.dex */
public class Coll {

    @JSONField(name = "captureFrameLimit")
    private int captureFrameLimit;

    @JSONField(name = "chameleon")
    public Chameleon chameleon;

    @JSONField(name = "docType")
    public String docType;

    @JSONField(name = "logUpload")
    public Integer logUpload;

    @JSONField(name = "multiLangVer")
    public String multiLangVer;

    @JSONField(name = "pageNo")
    public int pageNo;

    @JSONField(name = "retryLimit")
    public int retryLimit;

    @JSONField(name = "scanTimeout")
    public int scanTimeout;

    @JSONField(name = "uiType")
    public String uiType;

    @JSONField(name = "retry")
    public int retry = 3;

    @JSONField(name = "minangle")
    public float minangle = -0.6f;

    @JSONField(name = "maxangle")
    public float maxangle = 0.6f;

    @JSONField(name = "near")
    public float near = 0.5f;

    @JSONField(name = "far")
    public float far = 0.28f;

    @JSONField(name = "minlight")
    public int minlight = 50;

    @JSONField(name = "time")
    public int time = 20;

    @JSONField(name = "light")
    public int light = Opcodes.GETSTATIC;

    @JSONField(name = "imageIndex")
    public int imageIndex = 1;

    @JSONField(name = "mineDscore")
    public int mineDscore = 1;

    @JSONField(name = "mineVideo")
    public int mineVideo = 5;

    @JSONField(name = "topText")
    public String topText = "";

    @JSONField(name = "bottomText")
    public String bottomText = "";

    @JSONField(name = "topText_noface")
    public String topText_noface = "";

    @JSONField(name = "topText_light")
    public String topText_light = "";

    @JSONField(name = "topText_rectwidth")
    public String topText_rectwidth = "";

    @JSONField(name = "topText_integrity")
    public String topText_integrity = "";

    @JSONField(name = "topText_angle")
    public String topText_angle = "";

    @JSONField(name = "topText_blur")
    public String topText_blur = "";

    @JSONField(name = "topText_quality")
    public String topText_quality = "";

    @JSONField(name = "topText_blink")
    public String topText_blink = "";

    @JSONField(name = "topText_stay")
    public String topText_stay = "";

    @JSONField(name = "topText_max_rectwidth")
    public String topText_max_rectwidth = "";

    @JSONField(name = "uploadMonitorPic")
    public int uploadMonitorPic = 0;

    @JSONField(name = "uploadLivePic")
    public boolean uploadLivePic = false;

    @JSONField(name = "progressbar")
    public boolean progressbar = false;

    @JSONField(name = "uploadBestPic")
    public boolean uploadBestPic = true;

    @JSONField(name = "uploadPoseOkPic")
    public boolean uploadPoseOkPic = false;

    @JSONField(name = "uploadBigPic")
    public boolean uploadBigPic = true;

    @JSONField(name = "uploadDepthData")
    public boolean uploadDepthData = false;

    @JSONField(name = "authorization")
    public boolean authorization = false;

    @JSONField(name = "actionMode")
    public String[] actionMode = {"7"};

    @JSONField(name = "asyncUp")
    public boolean asyncUp = true;

    @JSONField(name = "encUp")
    public boolean encUp = true;

    @JSONField(name = "opType")
    public String opType = "";

    @JSONField(name = "docInputMode")
    public String docInputMode = "";

    @JSONField(name = "readImg")
    public String readImg = "";

    @JSONField(name = "docUIRatio")
    public float docUIRatio = 0.639f;

    @JSONField(name = "doVideoCapture")
    private boolean doVideoCapture = false;

    public int getCaptureFrameLimit() {
        return this.captureFrameLimit;
    }

    public boolean isAsyncUp() {
        return this.asyncUp;
    }

    public boolean isAuthorization() {
        return this.authorization;
    }

    public boolean isDoVideoCapture() {
        return this.doVideoCapture;
    }

    public boolean isEncUp() {
        return this.encUp;
    }

    public void setAsyncUp(boolean z) {
        this.asyncUp = z;
    }

    public void setAuthorization(boolean z) {
        this.authorization = z;
    }

    public void setCaptureFrameLimit(int i) {
        this.captureFrameLimit = i;
    }

    public void setDoVideoCapture(boolean z) {
        this.doVideoCapture = z;
    }

    public void setEncUp(boolean z) {
        this.encUp = z;
    }
}
