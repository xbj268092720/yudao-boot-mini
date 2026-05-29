package com.dtf.face.network.model;

/* loaded from: classes.dex */
public class ZimValidateResponse extends ZimResponse {
    private String ExtParams;
    private boolean HasNext;
    private String NextProtocol;
    private String ProductRetCode;
    private String RetCodeSub;
    private String RetMessageSub;
    private String ValidationRetCode;
    public String extParams;
    private String ext_params;
    public boolean hasNext = false;
    private boolean has_next = false;
    public String nextProtocol;
    private String next_protocol;
    public String productRetCode;
    private String product_ret_code;
    public String retCodeSub;
    public String retMessageSub;
    private String ret_code_sub;
    private String ret_message_sub;
    public String validationRetCode;
    private String validation_ret_code;

    public void fixParams() {
        String strFixParam = fixParam(this.validationRetCode, this.validation_ret_code);
        this.validationRetCode = strFixParam;
        this.validationRetCode = fixParam(strFixParam, this.ValidationRetCode);
        String strFixParam2 = fixParam(this.productRetCode, this.product_ret_code);
        this.productRetCode = strFixParam2;
        this.productRetCode = fixParam(strFixParam2, this.ProductRetCode);
        if (!this.hasNext && this.has_next) {
            this.hasNext = true;
        }
        if (!this.hasNext && this.HasNext) {
            this.hasNext = true;
        }
        String strFixParam3 = fixParam(this.nextProtocol, this.next_protocol);
        this.nextProtocol = strFixParam3;
        this.nextProtocol = fixParam(strFixParam3, this.NextProtocol);
        String strFixParam4 = fixParam(this.extParams, this.ext_params);
        this.extParams = strFixParam4;
        this.extParams = fixParam(strFixParam4, this.ExtParams);
        String strFixParam5 = fixParam(this.retCodeSub, this.ret_code_sub);
        this.retCodeSub = strFixParam5;
        this.retCodeSub = fixParam(strFixParam5, this.RetCodeSub);
        String strFixParam6 = fixParam(this.retMessageSub, this.ret_message_sub);
        this.retMessageSub = strFixParam6;
        this.retMessageSub = fixParam(strFixParam6, this.RetMessageSub);
    }
}
