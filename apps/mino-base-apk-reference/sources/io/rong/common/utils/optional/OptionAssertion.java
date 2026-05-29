package io.rong.common.utils.optional;

import io.rong.common.utils.function.Func1;
import java.util.Objects;

/* loaded from: classes2.dex */
public final class OptionAssertion<T> {
    private final Option<T> actual;

    OptionAssertion(final Option<T> actual) {
        checkNotNull(actual, "Option cannot be null");
        this.actual = actual;
    }

    public void assertIsNone() {
        if (!this.actual.isNone()) {
            throw fail("Option was not None");
        }
    }

    public OptionAssertion<T> assertIsSome() {
        if (this.actual.isSome()) {
            return this;
        }
        throw fail("Option was not Some");
    }

    public OptionAssertion<T> assertValue(final T expected) {
        checkNotNull(expected, "Expected value cannot be null: use assertNone instead");
        if (!this.actual.isSome()) {
            throw fail("Option was not Some");
        }
        if (matches(this.actual, equalsPredicate(expected))) {
            return this;
        }
        throw fail(String.format("Actual Option value: <%s> did not equal expected value: <%s>", OptionUnsafe.getUnsafe(this.actual), expected));
    }

    public OptionAssertion<T> assertValue(final Func1<T, Boolean> predicate) {
        checkNotNull(predicate, "Predicate function cannot be null");
        if (!this.actual.isSome()) {
            throw fail("Option was not Some");
        }
        if (matches(this.actual, predicate)) {
            return this;
        }
        throw fail(String.format("Actual Option value: <%s> did not match predicate", this.actual));
    }

    private static <T> Func1<T, Boolean> equalsPredicate(final T expected) {
        return new Func1<T, Boolean>() { // from class: io.rong.common.utils.optional.OptionAssertion.1
            @Override // io.rong.common.utils.function.Func1
            public /* bridge */ /* synthetic */ Boolean call(final Object t) {
                return call((AnonymousClass1) t);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // io.rong.common.utils.function.Func1
            public Boolean call(final T t) {
                return Boolean.valueOf(Objects.equals(t, expected));
            }
        };
    }

    private static <T> boolean matches(final Option<T> actual, final Func1<T, Boolean> predicate) {
        return actual.filter(predicate).isSome();
    }

    private AssertionError fail(final String message) {
        StringBuilder sb = new StringBuilder();
        sb.append(message);
        sb.append(" (Actual = ").append(this.actual.toString()).append(')');
        return new AssertionError(sb.toString());
    }

    private static <T> void checkNotNull(final T value, final String msg) {
        if (value == null) {
            throw new IllegalArgumentException(msg);
        }
    }
}
