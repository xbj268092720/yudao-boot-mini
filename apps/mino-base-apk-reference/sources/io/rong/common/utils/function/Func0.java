package io.rong.common.utils.function;

import java.util.concurrent.Callable;

/* loaded from: classes2.dex */
public interface Func0<R> extends Function, Callable<R> {
    @Override // java.util.concurrent.Callable
    R call();
}
