package com.dtf.face.network.model;

/* loaded from: classes.dex */
public class ZimOcrResponse extends ZimResponse {
    public String CertifyId;
    private String ExtParams;
    private String ExternInfo;
    private String OcrInfo;
    private String RetCode;
    private String RetCodeSub;
    private String RetMessageSub;
    public String extParams;
    private String ext_params;
    public String externInfo;
    private String extern_info;
    public String ocrInfo;
    private String ocr_info;
    public String retCode;
    public String retCodeSub;
    public String retMessageSub;
    private String ret_code;
    private String ret_code_sub;
    private String ret_message_sub;
    public String side;
    public String zimId;
    private String zim_id;

    public void fixParams() {
        String strFixParam = fixParam(this.retCodeSub, this.ret_code_sub);
        this.retCodeSub = strFixParam;
        this.retCodeSub = fixParam(strFixParam, this.RetCodeSub);
        String strFixParam2 = fixParam(this.retMessageSub, this.ret_message_sub);
        this.retMessageSub = strFixParam2;
        this.retMessageSub = fixParam(strFixParam2, this.RetMessageSub);
        String strFixParam3 = fixParam(this.retCode, this.ret_code);
        this.retCode = strFixParam3;
        this.retCode = fixParam(strFixParam3, this.RetCode);
        String strFixParam4 = fixParam(this.ocrInfo, this.ocr_info);
        this.ocrInfo = strFixParam4;
        this.ocrInfo = fixParam(strFixParam4, this.OcrInfo);
        String strFixParam5 = fixParam(this.zimId, this.zim_id);
        this.zimId = strFixParam5;
        this.zimId = fixParam(strFixParam5, this.CertifyId);
        String strFixParam6 = fixParam(this.externInfo, this.extern_info);
        this.externInfo = strFixParam6;
        this.externInfo = fixParam(strFixParam6, this.ExternInfo);
        String strFixParam7 = fixParam(this.extParams, this.ext_params);
        this.extParams = strFixParam7;
        this.extParams = fixParam(strFixParam7, this.ExtParams);
    }
}
