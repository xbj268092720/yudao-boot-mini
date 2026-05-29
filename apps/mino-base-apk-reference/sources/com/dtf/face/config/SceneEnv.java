package com.dtf.face.config;

import com.alibaba.fastjson.annotation.JSONField;

/* loaded from: classes.dex */
public class SceneEnv {

    @JSONField(name = "sceneCode")
    public String sceneCode = "";

    @JSONField(name = "sceneType")
    public String sceneType = "normal";

    @JSONField(name = "sysTime")
    public String sysTime;
}
