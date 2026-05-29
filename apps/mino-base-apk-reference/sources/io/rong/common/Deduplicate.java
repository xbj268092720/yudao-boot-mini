package io.rong.common;

/* loaded from: classes2.dex */
public interface Deduplicate<T> {
    default String key(T t) {
        return t.toString();
    }
}
