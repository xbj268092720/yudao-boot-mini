package io.rong.imlib;

import io.rong.common.utils.optional.Option;

/* loaded from: classes2.dex */
interface ServiceProvider {
    void bindService();

    Option<IHandler> getOption();

    IHandler getService();
}
