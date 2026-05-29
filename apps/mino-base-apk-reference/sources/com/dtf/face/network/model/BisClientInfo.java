package com.dtf.face.network.model;

import com.alibaba.fastjson.annotation.JSONField;
import com.alipay.alipaysecuritysdk.common.model.DynamicModel;

/* loaded from: classes.dex */
public class BisClientInfo {

    @JSONField(name = "clientVer")
    public String clientVer;

    @JSONField(name = "model")
    public String model;

    @JSONField(name = DynamicModel.KEY_DYNAMIC_OS)
    public String os;

    @JSONField(name = "osVer")
    public String osVer;

    public String getClientVer() {
        return this.clientVer;
    }

    public String getModel() {
        return this.model;
    }

    public String getOs() {
        return this.os;
    }

    public String getOsVer() {
        return this.osVer;
    }

    public void setClientVer(String str) {
        this.clientVer = str;
    }

    public void setModel(String str) {
        this.model = str;
    }

    public void setOs(String str) {
        this.os = str;
    }

    public void setOsVer(String str) {
        this.osVer = str;
    }
}
