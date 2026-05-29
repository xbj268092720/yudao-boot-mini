package io.rong.imlib.filetransfer.refactor;

/* loaded from: classes2.dex */
public class RCHttpException extends Exception {
    private static final String message = "http connect exception,response code:";

    public RCHttpException(int code) {
        super(message + code);
    }
}
