package io.rong.imlib.cs.base;

import android.content.Context;
import io.rong.imlib.IHandler;
import io.rong.imlib.IMLibExtensionModule;
import io.rong.imlib.IRongCoreListener;
import io.rong.imlib.cs.CustomServiceManager;
import io.rong.imlib.cs.message.CSChangeModeMessage;
import io.rong.imlib.cs.message.CSChangeModeResponseMessage;
import io.rong.imlib.cs.message.CSEvaluateMessage;
import io.rong.imlib.cs.message.CSHandShakeMessage;
import io.rong.imlib.cs.message.CSHandShakeResponseMessage;
import io.rong.imlib.cs.message.CSLeaveMessage;
import io.rong.imlib.cs.message.CSPullEvaluateMessage;
import io.rong.imlib.cs.message.CSPullLeaveMessage;
import io.rong.imlib.cs.message.CSSuspendMessage;
import io.rong.imlib.cs.message.CSTerminateMessage;
import io.rong.imlib.cs.message.CSUpdateMessage;
import io.rong.imlib.model.HardwareResource;
import io.rong.imlib.model.Message;
import io.rong.imlib.model.MessageContent;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes2.dex */
class CustomServiceExtensionModule implements IMLibExtensionModule {
    @Override // io.rong.imlib.IMLibExtensionModule
    public List<Class<? extends MessageContent>> getCmdMessageContentList() {
        return null;
    }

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

    private CustomServiceExtensionModule() {
    }

    private static class SingletonHolder {
        static CustomServiceExtensionModule sInstance = new CustomServiceExtensionModule();

        private SingletonHolder() {
        }
    }

    public static CustomServiceExtensionModule getInstance() {
        return SingletonHolder.sInstance;
    }

    @Override // io.rong.imlib.IMLibExtensionModule
    public List<Class<? extends MessageContent>> getMessageContentList() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(CSHandShakeMessage.class);
        arrayList.add(CSHandShakeResponseMessage.class);
        arrayList.add(CSChangeModeMessage.class);
        arrayList.add(CSChangeModeResponseMessage.class);
        arrayList.add(CSSuspendMessage.class);
        arrayList.add(CSTerminateMessage.class);
        arrayList.add(CSEvaluateMessage.class);
        arrayList.add(CSUpdateMessage.class);
        arrayList.add(CSPullEvaluateMessage.class);
        arrayList.add(CSPullLeaveMessage.class);
        arrayList.add(CSLeaveMessage.class);
        return arrayList;
    }

    @Override // io.rong.imlib.IMLibExtensionModule
    public void onServiceConnected(Context context, IHandler stub, IRongCoreListener.OnReceiveMessageListener listener) {
        CustomServiceManager.getInstance().init(context, listener, stub);
    }
}
