package io.rong.common.dlog;

import java.util.Vector;

@Deprecated
/* loaded from: classes2.dex */
public abstract class LogThresholdCallback {
    void onSize(long size) {
    }

    void onTimeout(Vector<String> lruLog, String startTime, String endTime) {
    }
}
