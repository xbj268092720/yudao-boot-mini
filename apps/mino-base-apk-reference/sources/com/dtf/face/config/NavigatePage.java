package com.dtf.face.config;

import com.alibaba.fastjson.annotation.JSONField;

/* loaded from: classes.dex */
public class NavigatePage {
    public static final String DEFAULT_URL = "https://render.alipay.com/p/f/fd-j8l9yjja/index.html";

    @JSONField(name = "enable")
    private boolean enable = false;

    @JSONField(name = "url")
    private String url = DEFAULT_URL;

    @JSONField(name = "needRareCharUi")
    private boolean needRareCharUi = false;

    public String getUrl() {
        return this.url;
    }

    public boolean isEnable() {
        return this.enable;
    }

    public boolean isNeedRareCharUi() {
        return this.needRareCharUi;
    }

    public void setEnable(boolean z) {
        this.enable = z;
    }

    public void setNeedRareCharUi(boolean z) {
        this.needRareCharUi = z;
    }

    public void setUrl(String str) {
        this.url = str;
    }
}
