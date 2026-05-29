package com.dtf.face.network.model;

import android.graphics.Rect;
import com.alibaba.fastjson.annotation.JSONField;
import java.util.List;

/* loaded from: classes.dex */
public class FaceInfo {

    @JSONField(name = "confidence")
    public float confidence;

    @JSONField(name = "feaVersion")
    public String feaVersion;

    @JSONField(name = "feature")
    public String feature;

    @JSONField(name = "points")
    public List<android.graphics.Point> points;

    @JSONField(name = "quality")
    public float quality;

    @JSONField(name = "rect")
    public Rect rect;

    public FaceInfo() {
    }

    public FaceInfo(Rect rect, List<android.graphics.Point> list, float f, float f2, String str, String str2) {
        this.rect = rect;
        this.points = list;
        this.confidence = f;
        this.quality = f2;
        this.feature = str;
        this.feaVersion = str2;
    }
}
