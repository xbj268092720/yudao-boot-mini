package com.dtf.face.network.model;

import com.alibaba.fastjson.annotation.JSONField;
import com.dtf.face.utils.MiscUtil;

/* loaded from: classes.dex */
public class ZimValidateRes extends ZimResBase {

    @JSONField(name = "ResultObject")
    public ResultObject ResultObject;

    public static class ResultObject {

        @JSONField(name = "ExtParams")
        public String ExtParams;

        @JSONField(name = "HasNext")
        public boolean HasNext;

        @JSONField(name = "ProductRetCode")
        public String ProductRetCode;

        @JSONField(name = "RetCodeSub")
        public String RetCodeSub;

        @JSONField(name = "RetMessageSub")
        public String RetMessageSub;

        @JSONField(name = "ValidationRetCode")
        public String ValidationRetCode;
    }

    public String getExtParams() {
        return this.ResultObject.ExtParams;
    }

    public String getProductRetCode() {
        return this.ResultObject.ProductRetCode;
    }

    public String getRetCodeSub() {
        return this.ResultObject.RetCodeSub;
    }

    public String getRetMessageSub() {
        return this.ResultObject.RetMessageSub;
    }

    public String getValidationRetCode() {
        return this.ResultObject.ValidationRetCode;
    }

    public boolean isHasNext() {
        return this.ResultObject.HasNext;
    }

    public boolean isValid() {
        return this.ResultObject != null;
    }

    public String toString() {
        return MiscUtil.object2Json(this.ResultObject);
    }
}
