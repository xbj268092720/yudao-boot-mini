package com.dtf.face.network.model;

import com.alibaba.fastjson.annotation.JSONField;
import faceverify.a0;

/* loaded from: classes.dex */
public class ValidateContent {

    @JSONField(name = "bisToken")
    public String bisToken = "";

    @JSONField(name = "content")
    public String content = "";

    @JSONField(name = a0.KEY_CONTENT_SIG)
    public String contentSig = "";

    @JSONField(name = "behavLog")
    public String behavLog = "";

    @JSONField(name = "behavLogSig")
    public String behavLogSig = "";
}
