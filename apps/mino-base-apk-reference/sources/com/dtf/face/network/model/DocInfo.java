package com.dtf.face.network.model;

import android.graphics.Rect;
import androidx.media3.extractor.text.ttml.TtmlNode;
import com.alibaba.fastjson.annotation.JSONField;

/* loaded from: classes.dex */
public class DocInfo {

    @JSONField(name = "docFieldInfo")
    public DocFieldInfo docFieldInfo;

    @JSONField(name = "docType")
    public String docType;

    @JSONField(name = "faceRect")
    public Rect faceRect;

    @JSONField(name = "pageNo")
    public int pageNo;

    @JSONField(name = TtmlNode.TAG_REGION)
    public Point[] region;
}
