package io.rong.common.fwlog;

/* loaded from: classes2.dex */
public interface IFwLogWriter {
    void write(final int level, final int type, final String tag, final String metaJson, final long timestamp, final boolean writeDb);
}
