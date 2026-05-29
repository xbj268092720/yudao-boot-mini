package com.dtf.face.api;

/* loaded from: classes.dex */
public interface IDTUICallBack {

    public interface MessageBoxCallBack {
        void onCancel();

        void onOK();
    }

    boolean hasShowMessageBox();

    void hideMessageBox();

    boolean onBackPressed();

    boolean onMessageBoxShow(String str, String str2, String str3, String str4, String str5, MessageBoxCallBack messageBoxCallBack);

    void onRetry(int i);

    void onTimeChanged(int i, int i2);

    void onVerifyBegin();

    void onVerifyEnd();
}
