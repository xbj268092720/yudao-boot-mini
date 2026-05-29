package com.dtf.face.config;

import com.alibaba.fastjson.annotation.JSONField;
import java.util.Map;

/* loaded from: classes.dex */
public class SDKAction {

    @JSONField(name = "actionName")
    public String actionName;

    @JSONField(name = "actionOrder")
    public int actionOrder;

    @JSONField(name = "actionParam")
    public Map<String, String> actionParam;
}
