package com.alipay.alipaysecuritysdk.modules.x;

import com.alipay.alipaysecuritysdk.modules.x.k3;
import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

/* compiled from: ProtoField.java */
@Target({ElementType.FIELD})
@Retention(RetentionPolicy.RUNTIME)
/* loaded from: classes.dex */
public @interface n3 {
    k3.c label() default k3.c.OPTIONAL;

    boolean redacted() default false;

    int tag();

    k3.b type() default k3.b.MESSAGE;
}
