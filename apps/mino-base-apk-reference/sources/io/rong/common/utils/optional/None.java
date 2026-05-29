package io.rong.common.utils.optional;

import io.rong.common.utils.function.Action0;
import io.rong.common.utils.function.Action1;
import io.rong.common.utils.function.Func0;
import io.rong.common.utils.function.Func1;
import io.rong.common.utils.function.Func2;
import io.rong.common.utils.function.Func3;
import io.rong.common.utils.function.Func4;
import io.rong.common.utils.function.FuncN;
import java.util.List;

/* loaded from: classes2.dex */
public final class None<T> extends Option<T> {
    public int hashCode() {
        return 0;
    }

    @Override // io.rong.common.utils.optional.Option
    public Option<T> ifSome(final Action1<T> action) {
        return this;
    }

    @Override // io.rong.common.utils.optional.Option
    public boolean isNone() {
        return true;
    }

    @Override // io.rong.common.utils.optional.Option
    public boolean isSome() {
        return false;
    }

    None() {
    }

    @Override // io.rong.common.utils.optional.Option
    public Option<T> ifNone(final Action0 action) {
        action.call();
        return this;
    }

    @Override // io.rong.common.utils.optional.Option
    public <OUT> Option<OUT> map(final Func1<T, OUT> f) {
        return none();
    }

    @Override // io.rong.common.utils.optional.Option
    public <OUT> Option<OUT> flatMap(final Func1<T, Option<OUT>> f) {
        return none();
    }

    @Override // io.rong.common.utils.optional.Option
    public Option<T> filter(final Func1<T, Boolean> predicate) {
        return none();
    }

    @Override // io.rong.common.utils.optional.Option
    public Option<T> orOption(final Func0<Option<T>> f) {
        return f.call();
    }

    @Override // io.rong.common.utils.optional.Option
    public T orDefault(final Func0<T> def) {
        return def.call();
    }

    @Override // io.rong.common.utils.optional.Option
    T getUnsafe() {
        throw new IllegalStateException();
    }

    @Override // io.rong.common.utils.optional.Option
    public <OUT> Option<OUT> ofType(Class<OUT> type) {
        return none();
    }

    @Override // io.rong.common.utils.optional.Option
    public <OUT> OUT match(Func1<T, OUT> fSome, Func0<OUT> fNone) {
        return fNone.call();
    }

    @Override // io.rong.common.utils.optional.Option
    public Unit matchAction(Action1<T> fSome, Action0 fNone) {
        return Unit.from(fNone);
    }

    @Override // io.rong.common.utils.optional.Option
    public <OUT> OUT matchUnsafe(Func1<T, OUT> fSome, Func0<OUT> fNone) {
        return fNone.call();
    }

    @Override // io.rong.common.utils.optional.Option
    public <IN, OUT> Option<OUT> lift(final Option<IN> optionB, final Func2<T, IN, OUT> f) {
        return none();
    }

    @Override // io.rong.common.utils.optional.Option
    public <IN1, IN2, OUT> Option<OUT> lift(Option<IN1> option1, Option<IN2> option2, Func3<T, IN1, IN2, OUT> f) {
        return none();
    }

    @Override // io.rong.common.utils.optional.Option
    public <IN1, IN2, IN3, OUT> Option<OUT> lift(Option<IN1> option1, Option<IN2> option2, Option<IN3> option3, Func4<T, IN1, IN2, IN3, OUT> f) {
        return none();
    }

    @Override // io.rong.common.utils.optional.Option
    public <IN, OUT> Option<OUT> lift(final List<Option<IN>> options, final FuncN<OUT> f) {
        return none();
    }

    public String toString() {
        return getClass().getSimpleName();
    }

    public boolean equals(final Object o) {
        return o instanceof None;
    }
}
