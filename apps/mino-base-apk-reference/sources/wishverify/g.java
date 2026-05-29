package wishverify;

import java.io.File;

/* loaded from: classes3.dex */
public interface g {
    void onError(a aVar);

    void onFinishRecord(String str, File file, long j);

    void onRecordProgress(long j, int i);

    void onStartRecord();

    void onStopRecord();
}
