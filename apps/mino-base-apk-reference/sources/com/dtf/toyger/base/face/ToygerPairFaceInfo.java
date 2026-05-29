package com.dtf.toyger.base.face;

import com.alibaba.fastjson.annotation.JSONField;
import faceverify.a0;
import java.util.List;

/* loaded from: classes.dex */
public class ToygerPairFaceInfo {

    @JSONField(name = "faceInfos")
    public List<ToygerFaceInfo> faceInfos;

    @JSONField(name = a0.KEY_RES_9_KEY)
    public String key;

    public ToygerPairFaceInfo() {
    }

    public ToygerPairFaceInfo(String str, List<ToygerFaceInfo> list) {
        this.key = str;
        this.faceInfos = list;
    }
}
