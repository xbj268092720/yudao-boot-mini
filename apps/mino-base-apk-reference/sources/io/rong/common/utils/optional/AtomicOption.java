package io.rong.common.utils.optional;

import java.util.concurrent.atomic.AtomicReference;

/* loaded from: classes2.dex */
public final class AtomicOption<T> extends AtomicReference<Option<T>> {
    public AtomicOption() {
        super(Option.none());
    }

    public AtomicOption(final T value) {
        super(Option.ofObj(value));
    }

    public Option<T> getAndClear() {
        return getAndSet(Option.none());
    }

    public boolean setIfNone(final T value) {
        return compareAndSet(Option.none(), Option.ofObj(value));
    }
}
