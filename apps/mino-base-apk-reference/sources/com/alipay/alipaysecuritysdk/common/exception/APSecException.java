package com.alipay.alipaysecuritysdk.common.exception;

/* loaded from: classes.dex */
public class APSecException extends Exception {
    private int mErrorCode;
    private String mErrorMessage;

    public APSecException(int i) {
        this.mErrorMessage = "";
        this.mErrorCode = i;
    }

    public int getErrorCode() {
        return this.mErrorCode;
    }

    public String getErrorMessage() {
        return this.mErrorMessage;
    }

    @Override // java.lang.Throwable
    public String getMessage() {
        return "[" + this.mErrorCode + "]" + this.mErrorMessage;
    }

    public APSecException(String str) {
        super(str);
        this.mErrorCode = 0;
        this.mErrorMessage = str;
    }

    public APSecException(int i, String str) {
        super(str);
        this.mErrorCode = i;
        this.mErrorMessage = str;
    }

    public APSecException(APSecExceptionEnums aPSecExceptionEnums) {
        this.mErrorCode = 0;
        this.mErrorMessage = "";
        this.mErrorCode = aPSecExceptionEnums.getErrorCode();
        this.mErrorMessage = aPSecExceptionEnums.getErrorMsg();
    }
}
