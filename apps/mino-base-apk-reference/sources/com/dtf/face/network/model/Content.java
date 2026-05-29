package com.dtf.face.network.model;

import com.alibaba.fastjson.annotation.JSONField;

/* loaded from: classes.dex */
public class Content {

    @JSONField(name = "blob")
    public Blob blob;

    @JSONField(name = "meta")
    public Meta meta;

    public Content() {
    }

    public Content(Meta meta, Blob blob) {
        this.meta = meta;
        this.blob = blob;
    }
}
