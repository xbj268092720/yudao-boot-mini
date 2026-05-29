package io.rong.imlib;

import android.content.Context;
import io.rong.imlib.IRongCoreListener;
import io.rong.imlib.model.Message;
import io.rong.imlib.model.MessageContent;
import java.util.Collections;
import java.util.List;

/* loaded from: classes2.dex */
public abstract class AbstractIMLibExtensionModule implements IMLibExtensionModule {
    @Override // io.rong.imlib.IMLibExtensionModule
    public void onConnectStatusChanged(IRongCoreListener.ConnectionStatusListener.ConnectionStatus status) {
    }

    @Override // io.rong.imlib.IMLibExtensionModule
    public void onCreate(Context context, String appKey) {
    }

    @Override // io.rong.imlib.IMLibExtensionModule
    public void onLogin(String userId, String token) {
    }

    @Override // io.rong.imlib.IMLibExtensionModule
    public void onLogout() {
    }

    @Override // io.rong.imlib.IMLibExtensionModule
    public boolean onReceiveMessage(Message message, int left, boolean offline, int cmdLeft) {
        return false;
    }

    @Override // io.rong.imlib.IMLibExtensionModule
    public List<Class<? extends MessageContent>> getMessageContentList() {
        return Collections.emptyList();
    }

    @Override // io.rong.imlib.IMLibExtensionModule
    public List<Class<? extends MessageContent>> getCmdMessageContentList() {
        return Collections.emptyList();
    }
}
