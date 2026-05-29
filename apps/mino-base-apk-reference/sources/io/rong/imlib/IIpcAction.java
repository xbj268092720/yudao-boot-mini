package io.rong.imlib;

import io.rong.imlib.IRongCoreEnum;

/* loaded from: classes2.dex */
interface IIpcAction {
    void onAction(IHandler iHandler) throws Exception;

    void onIpcError(IRongCoreEnum.CoreErrorCode errorCode);
}
