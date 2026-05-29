package com.dtf.face.network.model;

import com.alibaba.fastjson.annotation.JSONField;

/* loaded from: classes.dex */
public class Blob {

    @JSONField(name = "blobElem")
    public BlobElem[] blobElem;

    @JSONField(name = "blobVersion")
    public String blobVersion;
}
