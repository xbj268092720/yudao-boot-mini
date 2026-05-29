package io.rong.imlib.filetransfer.exception;

import io.rong.imlib.IRongCoreEnum;

/* loaded from: classes2.dex */
public class RongException extends Exception {
    private IRongCoreEnum.CoreErrorCode errorCode;

    public RongException(IRongCoreEnum.CoreErrorCode code) {
        this.errorCode = code;
    }

    public IRongCoreEnum.CoreErrorCode getErrorCode() {
        return this.errorCode;
    }
}
