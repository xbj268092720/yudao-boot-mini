package com.eidlink.idocr.sdk.bean;

import java.io.Serializable;

/* loaded from: classes.dex */
public class BusinessDataRequest implements Serializable {
    public String picture1;
    public String picture2;
    public String reqid;
    public String result;
    public String resultInfo;
    public String result_detail;

    public String getPicture1() {
        return this.picture1;
    }

    public String getPicture2() {
        return this.picture2;
    }

    public String getReqid() {
        return this.reqid;
    }

    public String getResult() {
        return this.result;
    }

    public String getResultInfo() {
        return this.resultInfo;
    }

    public String getResult_detail() {
        return this.result_detail;
    }

    public void setPicture1(String str) {
        this.picture1 = str;
    }

    public void setPicture2(String str) {
        this.picture2 = str;
    }

    public void setReqid(String str) {
        this.reqid = str;
    }

    public void setResult(String str) {
        this.result = str;
    }

    public void setResultInfo(String str) {
        this.resultInfo = str;
    }

    public void setResult_detail(String str) {
        this.result_detail = str;
    }

    public String toString() {
        return "BusinessDataRequest{result='" + this.result + "', result_detail='" + this.result_detail + "', reqid='" + this.reqid + "', picture1='" + this.picture1 + "', picture2='" + this.picture2 + "', resultInfo='" + this.resultInfo + "'}";
    }
}
