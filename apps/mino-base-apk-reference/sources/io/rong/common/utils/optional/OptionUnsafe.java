package io.rong.common.utils.optional;

/* loaded from: classes2.dex */
public final class OptionUnsafe {
    OptionUnsafe() {
        throw new AssertionError("Must not create an instance");
    }

    public static <T> T getUnsafe(final Option<T> option) {
        return option.getUnsafe();
    }

    public static <T> T orThrowUnsafe(final Option<T> option, final RuntimeException exception) {
        if (option.isSome()) {
            return option.getUnsafe();
        }
        throw exception;
    }
}
