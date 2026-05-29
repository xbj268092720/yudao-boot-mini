package io.rong.imlib;

import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;

@Retention(RetentionPolicy.RUNTIME)
/* loaded from: classes2.dex */
public @interface DestructionTag {
    public static final int FLAG_COUNT_DOWN_WHEN_CLICK = 0;
    public static final int FLAG_COUNT_DOWN_WHEN_VISIBLE = 1;

    int destructionFlag() default 1;

    public enum DestructionType {
        FLAG_COUNT_DOWN_WHEN_CLICK(0),
        FLAG_COUNT_DOWN_WHEN_VISIBLE(1);

        private int flag;

        DestructionType(int flag) {
            this.flag = flag;
        }
    }
}
