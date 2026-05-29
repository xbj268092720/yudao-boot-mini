package com.alipay.edge.face;

/* loaded from: classes.dex */
public class EdgeException extends Exception {
    private int mErrorCode;
    private String mErrorMessage;

    public EdgeException(int i) {
        this.mErrorMessage = "";
        this.mErrorCode = i;
    }

    public int getErrorCode() {
        return this.mErrorCode;
    }

    public String getErrorMessage() {
        return this.mErrorMessage;
    }

    public EdgeException(String str) {
        super(str);
        this.mErrorCode = 0;
        this.mErrorMessage = str;
    }

    public EdgeException(int i, String str) {
        super(str);
        this.mErrorCode = i;
        this.mErrorMessage = str;
    }
}
