package com.dtf.face.network.model;

import com.alibaba.fastjson.annotation.JSONField;

/* loaded from: classes.dex */
public class ZimOcrIdentifyRes extends ZimResBase {
    public ResultObjectInfo ResultObject;

    public static class ResultObjectInfo {

        @JSONField(name = "OcrInfo")
        public OCRInfo OcrInfo;

        @JSONField(name = "RetCode")
        public String RetCode;

        @JSONField(name = "RetCodeSub")
        public String RetCodeSub;

        @JSONField(name = "RetMessageSub")
        public String RetMessageSub;
    }

    public boolean isValid() {
        ResultObjectInfo resultObjectInfo = this.ResultObject;
        return (resultObjectInfo == null || resultObjectInfo.OcrInfo == null) ? false : true;
    }
}
