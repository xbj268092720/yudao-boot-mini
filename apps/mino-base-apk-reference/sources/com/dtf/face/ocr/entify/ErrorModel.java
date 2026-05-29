package com.dtf.face.ocr.entify;

import com.dtf.face.api.IDTUICallBack;

/* loaded from: classes.dex */
public class ErrorModel {
    public String cancelTip;
    public String errCode;
    public String message;
    public IDTUICallBack.MessageBoxCallBack messageBoxCallBack;
    public String passTip;
    public String source;
    public String title;

    public ErrorModel() {
    }

    public ErrorModel(String str) {
        this.errCode = str;
    }
}
