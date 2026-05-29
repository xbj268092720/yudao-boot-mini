package io.rong.rtlog;

/* loaded from: classes3.dex */
public abstract class RtCronListener {
    public abstract void notifyCron(String recordItem);

    public abstract void notifyCronEnd(int result, String firstTableName, String lastTableName, int lastRecordId);
}
