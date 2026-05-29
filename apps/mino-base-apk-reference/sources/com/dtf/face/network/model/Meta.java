package com.dtf.face.network.model;

import com.alibaba.fastjson.annotation.JSONField;
import faceverify.a0;
import java.util.Map;

/* loaded from: classes.dex */
public class Meta {

    @JSONField(name = "collectInfo")
    public Map<String, Object> collectInfo;

    @JSONField(name = a0.KEY_COLLECT_SIG)
    public String collectInfoSig;

    @JSONField(name = "score")
    public Map<String, Object> score;

    @JSONField(name = "serialize")
    public int serialize;

    @JSONField(name = "type")
    public String type;

    public Meta() {
    }

    public Meta(String str, Map<String, Object> map, Map<String, Object> map2, int i) {
        this.type = str;
        this.score = map;
        this.collectInfo = map2;
        this.serialize = i;
    }
}
