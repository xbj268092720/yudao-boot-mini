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
import java.util.concurrent.Callable;

/* loaded from: classes2.dex */
public abstract class Option<T> {
    public static final None NONE = new None();

    public abstract Option<T> filter(final Func1<T, Boolean> predicate);

    public abstract <OUT> Option<OUT> flatMap(final Func1<T, Option<OUT>> selector);

    abstract T getUnsafe();

    public Option<T> id() {
        return this;
    }

    public abstract Option<T> ifNone(final Action0 action);

    public abstract Option<T> ifSome(final Action1<T> action);

    public abstract boolean isNone();

    public abstract boolean isSome();

    public abstract <IN1, OUT> Option<OUT> lift(final Option<IN1> option1, final Func2<T, IN1, OUT> f);

    public abstract <IN1, IN2, OUT> Option<OUT> lift(final Option<IN1> option1, final Option<IN2> option2, final Func3<T, IN1, IN2, OUT> f);

    public abstract <IN1, IN2, IN3, OUT> Option<OUT> lift(final Option<IN1> option1, final Option<IN2> option2, final Option<IN3> option3, final Func4<T, IN1, IN2, IN3, OUT> f);

    public abstract <IN, OUT> Option<OUT> lift(final List<Option<IN>> options, final FuncN<OUT> f);

    public abstract <OUT> Option<OUT> map(final Func1<T, OUT> selector);

    public abstract <OUT> OUT match(final Func1<T, OUT> fSome, final Func0<OUT> fNone);

    public abstract Unit matchAction(final Action1<T> fSome, final Action0 fNone);

    public abstract <OUT> OUT matchUnsafe(final Func1<T, OUT> fSome, final Func0<OUT> fNone);

    public abstract <OUT> Option<OUT> ofType(final Class<OUT> type);

    public abstract T orDefault(final Func0<T> def);

    public abstract Option<T> orOption(final Func0<Option<T>> f);

    public static <T> Option<T> none() {
        return NONE;
    }

    public static <IN> Option<IN> ofObj(final IN value) {
        return value == null ? NONE : new Some(value);
    }

    public static <OUT> Option<OUT> tryAsOption(final Callable<OUT> c) {
        try {
            return ofObj(c.call());
        } catch (Exception unused) {
            return none();
        }
    }

    public Option<T> log(final Action1<String> logging) {
        return log("", logging);
    }

    public Option<T> log(String tag, final Action1<String> logging) {
        logging.call(tag.isEmpty() ? toString() : String.format("%s: %s", tag, this));
        return this;
    }

    public OptionAssertion<T> test() {
        return new OptionAssertion<>(this);
    }
}
