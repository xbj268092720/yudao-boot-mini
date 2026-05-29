package io.rong.rtlog;

/* loaded from: classes3.dex */
public abstract class RtFullListener {
    public abstract void notifyFull(String recordItem);

    public abstract void notifyFullEnd(int result, long timestamp, int count);
}
