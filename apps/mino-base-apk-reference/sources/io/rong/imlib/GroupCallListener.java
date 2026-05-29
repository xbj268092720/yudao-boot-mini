package io.rong.imlib;

import io.rong.imlib.IRongCoreEnum;
import java.util.Map;

/* loaded from: classes2.dex */
public class GroupCallListener {

    public interface GroupCallSignalCallBack {
        void onError(IRongCoreEnum.CoreErrorCode code);

        void onSuccess(String key, String signalInfo);
    }

    public interface GroupCallSignalListener {
        void onCallSignalReceived(Map<String, String> map);
    }
}
