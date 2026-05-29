package com.dtf.face.network.model;

/* loaded from: classes.dex */
public class ZimInitResponse extends ZimResponse {
    public String CertifyId;
    public String ExtParams;
    public String Message;
    public String Protocol;
    public String RetCode;
    public String RetCodeSub;
    public String RetMessageSub;
    public String backupBucketName;
    public String backupOssEndPoint;
    public String extParams;
    public String ext_params;
    public String message;
    public String ossConfigBiz;
    public String protocol;
    public String retCode;
    public String retCodeSub;
    public String retMessageSub;
    public String ret_code;
    public String ret_code_sub;
    public String ret_message_sub;
    public String wishControlBiz;
    public String zimId;
    public String zim_id;

    public void fixParams() {
        String strFixParam = fixParam(this.retCode, this.ret_code);
        this.retCode = strFixParam;
        this.retCode = fixParam(strFixParam, this.RetCode);
        String strFixParam2 = fixParam(this.zimId, this.zim_id);
        this.zimId = strFixParam2;
        this.zimId = fixParam(strFixParam2, this.CertifyId);
        String strFixParam3 = fixParam(this.extParams, this.ext_params);
        this.extParams = strFixParam3;
        this.extParams = fixParam(strFixParam3, this.ExtParams);
        this.protocol = fixParam(this.protocol, this.Protocol);
        String strFixParam4 = fixParam(this.retCodeSub, this.ret_code_sub);
        this.retCodeSub = strFixParam4;
        this.retCodeSub = fixParam(strFixParam4, this.RetCodeSub);
        String strFixParam5 = fixParam(this.retMessageSub, this.ret_message_sub);
        this.retMessageSub = strFixParam5;
        this.retMessageSub = fixParam(strFixParam5, this.RetMessageSub);
    }
}
