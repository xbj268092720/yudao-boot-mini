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
public final class Some<T> extends Option<T> {
    private final T mValue;

    @Override // io.rong.common.utils.optional.Option
    public Option<T> ifNone(final Action0 action) {
        return this;
    }

    @Override // io.rong.common.utils.optional.Option
    public boolean isNone() {
        return false;
    }

    @Override // io.rong.common.utils.optional.Option
    public boolean isSome() {
        return true;
    }

    @Override // io.rong.common.utils.optional.Option
    public Option<T> orOption(final Func0<Option<T>> f) {
        return this;
    }

    Some(final T value) {
        this.mValue = value;
    }

    @Override // io.rong.common.utils.optional.Option
    public Option<T> ifSome(final Action1<T> action) {
        action.call(this.mValue);
        return this;
    }

    @Override // io.rong.common.utils.optional.Option
    public <OUT> Option<OUT> map(final Func1<T, OUT> f) {
        return ofObj(f.call(this.mValue));
    }

    @Override // io.rong.common.utils.optional.Option
    public <OUT> Option<OUT> flatMap(final Func1<T, Option<OUT>> f) {
        return f.call(this.mValue);
    }

    @Override // io.rong.common.utils.optional.Option
    public Option<T> filter(final Func1<T, Boolean> predicate) {
        return predicate.call(this.mValue).booleanValue() ? this : Option.none();
    }

    @Override // io.rong.common.utils.optional.Option
    public T orDefault(final Func0<T> def) {
        return this.mValue;
    }

    @Override // io.rong.common.utils.optional.Option
    T getUnsafe() {
        return this.mValue;
    }

    @Override // io.rong.common.utils.optional.Option
    public <OUT> Option<OUT> ofType(final Class<OUT> type) {
        return type.isInstance(this.mValue) ? ofObj(type.cast(this.mValue)) : Option.none();
    }

    @Override // io.rong.common.utils.optional.Option
    public <OUT> OUT match(final Func1<T, OUT> fSome, final Func0<OUT> fNone) {
        return fSome.call(this.mValue);
    }

    @Override // io.rong.common.utils.optional.Option
    public Unit matchAction(final Action1<T> fSome, final Action0 fNone) {
        return Unit.from(new Action0() { // from class: io.rong.common.utils.optional.Some.1
            /* JADX WARN: Multi-variable type inference failed */
            @Override // io.rong.common.utils.function.Action0
            public void call() {
                fSome.call(Some.this.mValue);
            }
        });
    }

    @Override // io.rong.common.utils.optional.Option
    public <OUT> OUT matchUnsafe(Func1<T, OUT> fSome, Func0<OUT> fNone) {
        return fSome.call(this.mValue);
    }

    @Override // io.rong.common.utils.optional.Option
    public <IN, OUT2> Option<OUT2> lift(Option<IN> option, final Func2<T, IN, OUT2> func2) {
        return (Option<OUT2>) option.map(new Func1<IN, OUT2>() { // from class: io.rong.common.utils.optional.Some.2
            @Override // io.rong.common.utils.function.Func1
            public OUT2 call(IN in) {
                return (OUT2) func2.call(Some.this.mValue, in);
            }
        });
    }

    @Override // io.rong.common.utils.optional.Option
    public <IN1, IN2, OUT> Option<OUT> lift(final Option<IN1> option1, final Option<IN2> option2, final Func3<T, IN1, IN2, OUT> f) {
        return option1.lift((Option) option2, (Func2<IN1, IN1, OUT>) new Func2<IN1, IN2, OUT>() { // from class: io.rong.common.utils.optional.Some.3
            @Override // io.rong.common.utils.function.Func2
            public OUT call(IN1 in1, IN2 in2) {
                return (OUT) f.call(Some.this.mValue, in1, in2);
            }
        });
    }

    @Override // io.rong.common.utils.optional.Option
    public <IN1, IN2, IN3, OUT> Option<OUT> lift(final Option<IN1> option1, final Option<IN2> option2, final Option<IN3> option3, final Func4<T, IN1, IN2, IN3, OUT> f) {
        return option1.lift(option2, option3, new Func3<IN1, IN2, IN3, OUT>() { // from class: io.rong.common.utils.optional.Some.4
            @Override // io.rong.common.utils.function.Func3
            public OUT call(IN1 in1, IN2 in2, IN3 in3) {
                return (OUT) f.call(Some.this.mValue, in1, in2, in3);
            }
        });
    }

    @Override // io.rong.common.utils.optional.Option
    public <IN, OUT> Option<OUT> lift(final List<Option<IN>> options, final FuncN<OUT> f) {
        if (options.size() == 1) {
            return ((Option) first(options)).map(new Func1<IN, OUT>() { // from class: io.rong.common.utils.optional.Some.5
                @Override // io.rong.common.utils.function.Func1
                public OUT call(IN in) {
                    return (OUT) f.call(in, Some.this.mValue);
                }
            });
        }
        return ((Option) first(options)).lift(tail(options), new FuncN<OUT>() { // from class: io.rong.common.utils.optional.Some.6
            @Override // io.rong.common.utils.function.FuncN
            public OUT call(Object... objArr) {
                return (OUT) f.call(Some.combine(Some.this.mValue, objArr));
            }
        });
    }

    private static <T> T first(final List<T> options) {
        return options.get(0);
    }

    private static <T> List<T> tail(final List<T> options) {
        return options.subList(1, options.size());
    }

    private static Object[] combine(final Object[] a, final Object[] b) {
        Object[] objArr = new Object[a.length + b.length];
        System.arraycopy(a, 0, objArr, 0, a.length);
        System.arraycopy(b, 0, objArr, a.length, b.length);
        return objArr;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static Object[] combine(final Object a, final Object[] b) {
        return combine(new Object[]{a}, b);
    }

    public int hashCode() {
        return this.mValue.hashCode();
    }

    public boolean equals(final Object o) {
        return ofObj(o).ofType(Some.class).filter(new Func1<Some, Boolean>() { // from class: io.rong.common.utils.optional.Some.7
            @Override // io.rong.common.utils.function.Func1
            public Boolean call(final Some some) {
                return Boolean.valueOf(some.getUnsafe().equals(Some.this.mValue));
            }
        }) != NONE;
    }

    public String toString() {
        return this.mValue.toString();
    }
}
