package io.rong.common.dlog;

@Deprecated
/* loaded from: classes2.dex */
public interface IRealTimeLogListener {
    void OnLogGenerated(RealTimeLogInfo logInfo);

    void OnLogUpload(String data);
}
