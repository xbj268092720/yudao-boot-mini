package com.dtf.face.network.model;

import com.alibaba.fastjson.annotation.JSONField;

/* loaded from: classes.dex */
public class OCRInfo {

    @JSONField(name = "cardHeight")
    public String cardHeight;

    @JSONField(name = "cardLeft")
    public String cardLeft;

    @JSONField(name = "cardTop")
    public String cardTop;

    @JSONField(name = "cardWidth")
    public String cardWidth;

    @JSONField(name = "certName")
    public String certName;

    @JSONField(name = "certNo")
    public String certNo;

    @JSONField(name = "endDate")
    public String endDate;
    public boolean isFront = true;

    @JSONField(name = "name")
    public String name;

    @JSONField(name = "nowDate")
    public String nowDate;

    @JSONField(name = "num")
    public String num;

    @JSONField(name = "startDate")
    public String startDate;
}
