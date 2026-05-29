package io.rong.imlib;

import android.content.Context;
import io.rong.imlib.IRongCoreListener;
import io.rong.imlib.model.HardwareResource;
import io.rong.imlib.model.Message;
import io.rong.imlib.model.MessageContent;
import java.io.Serializable;
import java.util.List;

/* loaded from: classes2.dex */
public interface IMLibExtensionModule extends Serializable {
    List<Class<? extends MessageContent>> getCmdMessageContentList();

    List<Class<? extends MessageContent>> getMessageContentList();

    void onConnectStatusChanged(IRongCoreListener.ConnectionStatusListener.ConnectionStatus status);

    void onCreate(Context context, String appKey);

    void onDestroy();

    void onDisconnect();

    void onLogin(String userId, String token);

    void onLogout();

    boolean onReceiveMessage(Message message, int left, boolean offline, int cmdLeft);

    boolean onRequestHardwareResource(HardwareResource.ResourceType resourceType);

    void onServiceConnected(Context context, IHandler stub, IRongCoreListener.OnReceiveMessageListener listener);
}
