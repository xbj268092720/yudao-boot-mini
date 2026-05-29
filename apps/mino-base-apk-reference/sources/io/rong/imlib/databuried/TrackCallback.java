package io.rong.imlib.databuried;

import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

@Target({ElementType.PARAMETER})
@Retention(RetentionPolicy.CLASS)
/* loaded from: classes2.dex */
public @interface TrackCallback {
    boolean nNull() default false;
}
