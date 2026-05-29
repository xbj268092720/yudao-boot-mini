package io.rong.imlib;

import io.rong.common.rlog.RLog;
import io.rong.imlib.relinker.ReLinker;

/* compiled from: D8$$SyntheticClass */
/* loaded from: classes2.dex */
public final /* synthetic */ class NativeObject$$ExternalSyntheticLambda0 implements ReLinker.Logger {
    @Override // io.rong.imlib.relinker.ReLinker.Logger
    public final void log(String str) {
        RLog.d(NativeObject.TAG, "load RongIMLib:" + str);
    }
}
