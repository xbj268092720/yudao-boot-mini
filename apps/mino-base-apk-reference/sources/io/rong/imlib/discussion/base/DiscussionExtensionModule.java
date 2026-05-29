package io.rong.imlib.discussion.base;

import android.content.Context;
import io.rong.imlib.IHandler;
import io.rong.imlib.IMLibExtensionModule;
import io.rong.imlib.IRongCoreListener;
import io.rong.imlib.discussion.message.DiscussionNotificationMessage;
import io.rong.imlib.model.HardwareResource;
import io.rong.imlib.model.Message;
import io.rong.imlib.model.MessageContent;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* loaded from: classes2.dex */
class DiscussionExtensionModule implements IMLibExtensionModule {
    private static final String TAG = "DiscussionExtensionModuleManager";

    @Override // io.rong.imlib.IMLibExtensionModule
    public void onConnectStatusChanged(IRongCoreListener.ConnectionStatusListener.ConnectionStatus status) {
    }

    @Override // io.rong.imlib.IMLibExtensionModule
    public void onCreate(Context context, String appKey) {
    }

    @Override // io.rong.imlib.IMLibExtensionModule
    public void onDestroy() {
    }

    @Override // io.rong.imlib.IMLibExtensionModule
    public void onDisconnect() {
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
    public boolean onRequestHardwareResource(HardwareResource.ResourceType resourceType) {
        return false;
    }

    @Override // io.rong.imlib.IMLibExtensionModule
    public void onServiceConnected(Context context, IHandler stub, IRongCoreListener.OnReceiveMessageListener listener) {
    }

    private DiscussionExtensionModule() {
    }

    private static class SingletonHolder {
        static DiscussionExtensionModule sInstance = new DiscussionExtensionModule();

        private SingletonHolder() {
        }
    }

    public static DiscussionExtensionModule getInstance() {
        return SingletonHolder.sInstance;
    }

    @Override // io.rong.imlib.IMLibExtensionModule
    public List<Class<? extends MessageContent>> getMessageContentList() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(DiscussionNotificationMessage.class);
        return arrayList;
    }

    @Override // io.rong.imlib.IMLibExtensionModule
    public List<Class<? extends MessageContent>> getCmdMessageContentList() {
        return Collections.emptyList();
    }
}
