package com.dtf.face.config;

import androidx.media3.extractor.text.ttml.TtmlNode;
import com.alibaba.fastjson.annotation.JSONField;
import faceverify.a0;
import java.util.List;

/* loaded from: classes.dex */
public class AndroidDocConfig {

    @JSONField(name = "coll")
    public Coll coll;

    @JSONField(name = "eidlink")
    private Eidlink eidlink;

    @JSONField(name = "fillback")
    private FillBack fillBack;

    @JSONField(name = "navi")
    public NavigatePage navi;

    @JSONField(name = "passportInfo")
    private PassportInfo passportInfo;

    @JSONField(name = "scanAlgorithm")
    public List<ScanAlgorithm> scanAlgorithm;

    @JSONField(name = "token")
    public String token;

    @JSONField(name = a0.KEY_UPLOAD_CONFIG)
    public Upload upload;

    public class Eidlink {

        @JSONField(name = "envCode")
        private String envCode = "";

        @JSONField(name = "port")
        private String port = "";

        @JSONField(name = "port2")
        private String port2 = "";

        @JSONField(name = "appid")
        private String appid = "";

        @JSONField(name = "ip")
        private String ip = "";

        public Eidlink() {
        }

        public String getAppid() {
            return this.appid;
        }

        public String getEnvCode() {
            return this.envCode;
        }

        public String getIp() {
            return this.ip;
        }

        public String getPort() {
            return this.port;
        }

        public String getPort2() {
            return this.port2;
        }

        public void setAppid(String str) {
            this.appid = str;
        }

        public void setEnvCode(String str) {
            this.envCode = str;
        }

        public void setIp(String str) {
            this.ip = str;
        }

        public void setPort(String str) {
            this.port = str;
        }

        public void setPort2(String str) {
            this.port2 = str;
        }
    }

    public class PassportInfo {

        @JSONField(name = "passportBirth")
        private String passportBirth;

        @JSONField(name = "passportExpire")
        private String passportExpire;

        @JSONField(name = "passportNo")
        private String passportNo = "";

        public PassportInfo() {
        }

        public String getPassportBirth() {
            return this.passportBirth;
        }

        public String getPassportExpire() {
            return this.passportExpire;
        }

        public String getPassportNo() {
            return this.passportNo;
        }

        public void setPassportBirth(String str) {
            this.passportBirth = str;
        }

        public void setPassportExpire(String str) {
            this.passportExpire = str;
        }

        public void setPassportNo(String str) {
            this.passportNo = str;
        }

        public String toString() {
            return "PassportInfo{passportNo='" + this.passportNo + "', passportBirth='" + this.passportBirth + "', passportExpire='" + this.passportExpire + "'}";
        }
    }

    public static class ScanAlgorithm {

        @JSONField(name = "boundaryThreshold")
        public float boundaryThreshold;

        @JSONField(name = "cameraMaxWidth")
        public int cameraMaxWidth;

        @JSONField(name = "faceROI")
        public FaceROI faceROI;

        @JSONField(name = "faceThreshold")
        public int faceThreshold;

        @JSONField(name = "flash")
        public int flash;

        @JSONField(name = "logLevel")
        public int logLevel;

        @JSONField(name = "plateType")
        public String plateType;

        @JSONField(name = "showDuration")
        public int showDuration;

        @JSONField(name = "stackTime")
        public int stackTime;

        @JSONField(name = "subType")
        public String subType;

        @JSONField(name = "thickness")
        public int thickness;

        @JSONField(name = "useFlash")
        public boolean useFlash;

        public static class FaceROI {

            @JSONField(name = "bottom")
            public float bottom;

            @JSONField(name = "left")
            public float left;

            @JSONField(name = TtmlNode.RIGHT)
            public float right;

            @JSONField(name = "top")
            public float top;
        }
    }

    public Coll getColl() {
        return this.coll;
    }

    public Eidlink getEidlink() {
        return this.eidlink;
    }

    public FillBack getFillBack() {
        return this.fillBack;
    }

    public NavigatePage getNavi() {
        return this.navi;
    }

    public PassportInfo getPassportInfo() {
        return this.passportInfo;
    }

    public void setColl(Coll coll) {
        this.coll = coll;
    }

    public void setEidlink(Eidlink eidlink) {
        this.eidlink = eidlink;
    }

    public void setFillBack(FillBack fillBack) {
        this.fillBack = fillBack;
    }

    public void setNavi(NavigatePage navigatePage) {
        this.navi = navigatePage;
    }

    public void setPassportInfo(PassportInfo passportInfo) {
        this.passportInfo = passportInfo;
    }
}
