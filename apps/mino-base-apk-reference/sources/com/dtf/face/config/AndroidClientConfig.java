package com.dtf.face.config;

import com.alibaba.fastjson.JSONArray;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.fastjson.annotation.JSONField;
import com.alipay.blueshield.ITrustedSignatureModule;
import com.dtf.toyger.base.face.ToygerFaceAlgorithmConfig;
import faceverify.a0;
import java.util.ArrayList;
import java.util.HashMap;

/* loaded from: classes.dex */
public class AndroidClientConfig {

    @JSONField(name = a0.KEY_ALGORITHM_CONFIG)
    private JSONObject algorithm;
    public JSONObject clientExtParams;
    public VoiceConfig clientVoiceParamConfig;

    @JSONField(name = "simpleFlags")
    private JSONObject simpleFlags;

    @JSONField(name = "suitable")
    public HashMap<String, String> suitable;

    @JSONField(name = "token")
    public String token;

    @JSONField(name = a0.KEY_UPLOAD_CONFIG)
    private Upload upload;

    @JSONField(name = "sceneEnv")
    private SceneEnv sceneEnv = new SceneEnv();

    @JSONField(name = "navi")
    private NavigatePage navi = new NavigatePage();

    @JSONField(name = "coll")
    private Coll coll = new Coll();

    @JSONField(name = "faceTips")
    private FaceTips faceTips = new FaceTips();

    @JSONField(name = "sdkActionList")
    private ArrayList<SDKAction> sdkActionList = new ArrayList<>();

    @JSONField(name = "deviceSettings")
    private DeviceSetting[] deviceSettings = new DeviceSetting[0];

    @JSONField(name = ITrustedSignatureModule.SIGN_PARAM_KEY_SIGN_ENV)
    private int env = 0;

    @JSONField(name = "ui")
    private int ui = 991;

    @JSONField(name = "verifyMode")
    private String verifyMode = "normal";
    public String clientExtParamStr = "";

    public boolean enableQualityConfig() {
        String string;
        JSONObject jSONObject = this.algorithm;
        return (jSONObject == null || (string = jSONObject.getString("detect_combination")) == null || !string.contains(ToygerFaceAlgorithmConfig.ZFACE_QUALITY_DETECT)) ? false : true;
    }

    public JSONObject getAlgorithm() {
        return this.algorithm;
    }

    public VoiceConfig getAndroidVoiceConfig() {
        return this.clientVoiceParamConfig;
    }

    public JSONObject getCaptureConfig(int i) {
        JSONArray jSONArray;
        Upload upload = this.upload;
        if (upload == null || (jSONArray = upload.captureConfig) == null || jSONArray.size() == 0) {
            return new JSONObject();
        }
        JSONArray jSONArray2 = this.upload.captureConfig;
        return jSONArray2.getJSONObject(i % jSONArray2.size());
    }

    public Coll getColl() {
        return this.coll;
    }

    public DeviceSetting[] getDeviceSettings() {
        return this.deviceSettings;
    }

    public int getEnv() {
        return this.env;
    }

    public FaceTips getFaceTips() {
        return this.faceTips;
    }

    public NavigatePage getNavi() {
        return this.navi;
    }

    public SceneEnv getSceneEnv() {
        return this.sceneEnv;
    }

    public ArrayList<SDKAction> getSdkActionList() {
        return this.sdkActionList;
    }

    public JSONObject getSimpleFlags() {
        return this.simpleFlags;
    }

    public int getUi() {
        return this.ui;
    }

    public Upload getUpload() {
        return this.upload;
    }

    public String getVerifyMode() {
        return this.verifyMode;
    }

    public void setAlgorithm(JSONObject jSONObject) {
        this.algorithm = jSONObject;
    }

    public void setColl(Coll coll) {
        this.coll = coll;
    }

    public void setDeviceSettings(DeviceSetting[] deviceSettingArr) {
        this.deviceSettings = deviceSettingArr;
    }

    public void setEnv(int i) {
        this.env = i;
    }

    public void setFaceTips(FaceTips faceTips) {
        this.faceTips = faceTips;
    }

    public void setNavi(NavigatePage navigatePage) {
        this.navi = navigatePage;
    }

    public void setSceneEnv(SceneEnv sceneEnv) {
        this.sceneEnv = sceneEnv;
    }

    public void setSdkActionList(ArrayList<SDKAction> arrayList) {
        this.sdkActionList = arrayList;
    }

    public void setSimpleFlags(JSONObject jSONObject) {
        this.simpleFlags = jSONObject;
    }

    public void setUi(int i) {
        this.ui = i;
    }

    public void setUpload(Upload upload) {
        this.upload = upload;
    }

    public void setVerifyMode(String str) {
        this.verifyMode = str;
    }
}
