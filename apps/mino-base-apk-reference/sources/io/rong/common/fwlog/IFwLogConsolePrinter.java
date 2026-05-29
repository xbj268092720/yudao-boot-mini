package io.rong.common.fwlog;

@Deprecated
/* loaded from: classes2.dex */
public interface IFwLogConsolePrinter {
    void printLog(final long timestamp, final int level, final String type, final String tag, final String metaJson, final int consolePrintLevel);
}
