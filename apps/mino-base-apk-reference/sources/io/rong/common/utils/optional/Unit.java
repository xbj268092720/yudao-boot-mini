package io.rong.common.utils.optional;

import io.rong.common.utils.function.Action0;

/* loaded from: classes2.dex */
public enum Unit {
    DEFAULT;

    public static Unit from(final Action0 action) {
        action.call();
        return DEFAULT;
    }

    public static Unit asUnit(final Object ignored) {
        return DEFAULT;
    }
}
