package io.rong.imlib.enumtype;

import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;

/* loaded from: classes2.dex */
public class RongNetworkType {

    @Deprecated
    public static final int DEFAULT = 0;
    public static final int HTTP = 1;
    public static final int HTTPS = 2;

    @Retention(RetentionPolicy.SOURCE)
    public @interface Type {
    }
}
