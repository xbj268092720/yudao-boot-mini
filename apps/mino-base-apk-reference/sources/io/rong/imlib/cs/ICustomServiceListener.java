package io.rong.imlib.cs;

import io.rong.imlib.cs.model.CSGroupItem;
import io.rong.imlib.cs.model.CustomServiceMode;
import java.util.List;

/* loaded from: classes2.dex */
public interface ICustomServiceListener {
    void onError(int code, String msg);

    void onModeChanged(CustomServiceMode mode);

    void onPullEvaluation(String dialogId);

    void onQuit(String msg);

    void onSelectGroup(List<CSGroupItem> groups);

    void onSuccess(CustomServiceConfig config);
}
