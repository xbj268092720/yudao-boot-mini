package com.dtf.face.network.model;

import com.alibaba.fastjson.annotation.JSONField;
import com.dtf.face.config.IConstValues;
import java.util.List;

/* loaded from: classes.dex */
public class BlobElem {

    @JSONField(name = "content")
    public String content;

    @JSONField(name = "docInfo")
    public DocInfo docInfo;

    @JSONField(name = "faceInfos")
    public List<FaceInfo> faceInfos;

    @JSONField(name = "idx")
    public int idx;

    @JSONField(name = "subType")
    public String subType;

    @JSONField(name = "type")
    public String type;

    @JSONField(name = IConstValues.VERSION)
    public String version;

    public BlobElem() {
    }

    public BlobElem(String str, String str2, int i, String str3, String str4, List<FaceInfo> list) {
        this.type = str;
        this.subType = str2;
        this.idx = i;
        this.version = str3;
        this.content = str4;
        this.faceInfos = list;
    }
}
