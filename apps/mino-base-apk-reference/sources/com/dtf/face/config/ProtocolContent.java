package com.dtf.face.config;

import android.text.TextUtils;
import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.fastjson.annotation.JSONField;
import faceverify.g0;
import java.util.List;

/* loaded from: classes.dex */
public class ProtocolContent {
    public AndroidClientConfig androidClientConfig;

    @JSONField(name = "androidcfg")
    public String androidcfg;

    @JSONField(name = "androiddoccfg")
    public String androiddoccfg;

    @JSONField(name = "androidvoicecfg")
    public String androidvoicecfg;
    public AndroidDocConfig docConfig;
    public OSSConfig dtOSSConfig;

    @JSONField(name = "expireTime")
    public String expireTime;

    @JSONField(name = "sampleMode")
    public int sampleMode;

    @JSONField(name = "solucfg")
    public String solucfg;
    public SolutionConfig solutionConfig;

    @JSONField(name = "token")
    public String token;

    @JSONField(name = "type")
    public int type;

    public Object getCurrentProtocol() {
        List<String> list;
        SolutionConfig solutionConfig = this.solutionConfig;
        if (solutionConfig == null || (list = solutionConfig.order) == null || list.size() <= 0) {
            AndroidDocConfig androidDocConfig = this.docConfig;
            return androidDocConfig != null ? androidDocConfig : this.androidClientConfig;
        }
        SolutionConfig solutionConfig2 = this.solutionConfig;
        if (solutionConfig2.currentConfigBizIndex < solutionConfig2.order.size()) {
            SolutionConfig solutionConfig3 = this.solutionConfig;
            String str = solutionConfig3.order.get(solutionConfig3.currentConfigBizIndex);
            if (g0.BLOB_ELEM_TYPE_FACE.equals(str)) {
                return this.androidClientConfig;
            }
            if (g0.BLOB_ELEM_TYPE_DOC.equals(str)) {
                return this.docConfig;
            }
        }
        return null;
    }

    public String getCurrentProtocolName() {
        Object currentProtocol = getCurrentProtocol();
        if (currentProtocol == null) {
            return null;
        }
        if (currentProtocol instanceof AndroidClientConfig) {
            return g0.BLOB_ELEM_TYPE_FACE;
        }
        if (currentProtocol instanceof AndroidDocConfig) {
            return g0.BLOB_ELEM_TYPE_DOC;
        }
        return null;
    }

    public Object getNextProtocol() {
        List<String> list;
        SolutionConfig solutionConfig = this.solutionConfig;
        if (solutionConfig == null || (list = solutionConfig.order) == null || list.size() <= 0) {
            return null;
        }
        this.solutionConfig.currentConfigBizIndex++;
        return getCurrentProtocol();
    }

    public boolean hasMultiProtocol() {
        List<String> list;
        SolutionConfig solutionConfig = this.solutionConfig;
        return (solutionConfig == null || (list = solutionConfig.order) == null || list.size() <= 0) ? false : true;
    }

    public boolean hasNextProtocol() {
        List<String> list;
        SolutionConfig solutionConfig = this.solutionConfig;
        if (solutionConfig == null || (list = solutionConfig.order) == null || list.size() <= 0) {
            return false;
        }
        SolutionConfig solutionConfig2 = this.solutionConfig;
        return solutionConfig2.currentConfigBizIndex + 1 < solutionConfig2.order.size();
    }

    public boolean isValid() {
        return (this.androidClientConfig == null && this.docConfig == null) ? false : true;
    }

    public void mergeExtAlgConfig() {
        JSONObject jSONObject;
        JSONObject algorithm;
        AndroidClientConfig androidClientConfig = this.androidClientConfig;
        if (androidClientConfig == null || (jSONObject = androidClientConfig.clientExtParams) == null || (algorithm = androidClientConfig.getAlgorithm()) == null) {
            return;
        }
        for (String str : jSONObject.keySet()) {
            if (!TextUtils.isEmpty(str) && str.endsWith("_ALG_CONFIG")) {
                try {
                    JSONObject object = JSONObject.parseObject(jSONObject.getString(str));
                    for (String str2 : object.keySet()) {
                        if (algorithm.get(str2) == null || algorithm.get(str).getClass() == object.get(str).getClass()) {
                            algorithm.put(str2, object.get(str2));
                        }
                    }
                    this.androidClientConfig.setAlgorithm(algorithm);
                } catch (Throwable unused) {
                }
            }
        }
    }

    public void parse(String str) {
        this.androidClientConfig = (AndroidClientConfig) JSON.parseObject(this.androidcfg, AndroidClientConfig.class);
        SolutionConfig solutionConfig = (SolutionConfig) JSONObject.parseObject(this.solucfg, SolutionConfig.class);
        this.solutionConfig = solutionConfig;
        if (solutionConfig != null) {
            solutionConfig.fixValidConfig();
        }
        this.docConfig = (AndroidDocConfig) JSONObject.parseObject(this.androiddoccfg, AndroidDocConfig.class);
    }

    public void parseDTOSSConfig(String str) {
        Upload upload;
        AndroidClientConfig androidClientConfig = this.androidClientConfig;
        if (androidClientConfig == null || (upload = androidClientConfig.getUpload()) == null) {
            return;
        }
        OSSConfig oSSConfig = new OSSConfig();
        this.dtOSSConfig = oSSConfig;
        oSSConfig.OssEndPoint = upload.endpoint;
        oSSConfig.chameleonFileNamePrefix = upload.chameleonFileNamePrefix + str;
        if (TextUtils.isEmpty(upload.bucket)) {
            this.dtOSSConfig.BucketName = "emptyBucketName";
        } else {
            this.dtOSSConfig.BucketName = upload.bucket;
        }
        OSSConfig oSSConfig2 = this.dtOSSConfig;
        oSSConfig2.AccessKeyId = upload.accessKeyId;
        oSSConfig2.AccessKeySecret = upload.accessKeySecret;
        oSSConfig2.SecurityToken = upload.securityToken;
        StringBuilder sb = new StringBuilder();
        Object objValueOf = upload.collectFileNamePrefix;
        if (objValueOf == null) {
            objValueOf = Boolean.valueOf(upload.photinusVideo);
        }
        oSSConfig2.FileNamePrefix = sb.append(objValueOf).append(str).toString();
    }

    public void parseExtParams(String str) {
        AndroidClientConfig androidClientConfig;
        if (TextUtils.isEmpty(str) || (androidClientConfig = this.androidClientConfig) == null) {
            return;
        }
        androidClientConfig.clientExtParamStr = str;
        try {
            androidClientConfig.clientExtParams = JSON.parseObject(str).getJSONObject("wlclientcfg");
        } catch (Throwable unused) {
        }
    }

    public void parseVoiceCfg(String str) {
        if (TextUtils.isEmpty(this.androidvoicecfg)) {
            return;
        }
        VoiceConfig voiceConfig = (VoiceConfig) JSON.parseObject(this.androidvoicecfg, VoiceConfig.class);
        if (voiceConfig != null) {
            this.androidClientConfig.clientVoiceParamConfig = voiceConfig;
        }
        if (this.androidClientConfig == null || voiceConfig == null || voiceConfig.getNavi() == null || !voiceConfig.getNavi().isEnable()) {
            return;
        }
        this.androidClientConfig.setNavi(voiceConfig.getNavi());
    }
}
