package io.rong.common.mp4compose.logger;

/* loaded from: classes2.dex */
public interface Logger {
    void debug(String tag, String message);

    void error(String tag, String message, Throwable error);

    void warning(String tag, String message);
}
