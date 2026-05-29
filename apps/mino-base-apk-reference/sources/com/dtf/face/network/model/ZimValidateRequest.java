package com.dtf.face.network.model;

import com.alibaba.fastjson.annotation.JSONField;
import java.util.Map;

/* loaded from: classes.dex */
public class ZimValidateRequest {

    @JSONField(name = "bizData")
    public Map<String, String> bizData;

    @JSONField(name = "zimData")
    public String zimData;

    @JSONField(name = "zimId")
    public String zimId;
}
