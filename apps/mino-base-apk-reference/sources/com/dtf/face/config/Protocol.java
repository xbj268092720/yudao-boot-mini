package com.dtf.face.config;

import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.annotation.JSONField;

/* loaded from: classes.dex */
public class Protocol {

    @JSONField(name = "content")
    public String content;

    @JSONField(name = "protocolContent")
    public ProtocolContent protocolContent;

    @JSONField(name = "sign")
    public String sign;

    public boolean isValid() {
        ProtocolContent protocolContent = this.protocolContent;
        if (protocolContent != null) {
            return protocolContent.isValid();
        }
        return false;
    }

    public void parse(String str) {
        ProtocolContent protocolContent = (ProtocolContent) JSON.parseObject(this.content, ProtocolContent.class);
        this.protocolContent = protocolContent;
        if (protocolContent != null) {
            protocolContent.parse(str);
            this.protocolContent.parseVoiceCfg(str);
            this.protocolContent.parseDTOSSConfig(str);
        }
    }

    public void parseExtParams(String str) {
        ProtocolContent protocolContent = this.protocolContent;
        if (protocolContent != null) {
            protocolContent.parseExtParams(str);
            this.protocolContent.mergeExtAlgConfig();
        }
    }
}
