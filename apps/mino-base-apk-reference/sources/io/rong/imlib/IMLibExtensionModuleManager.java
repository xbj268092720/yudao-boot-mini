package io.rong.imlib;

import android.content.Context;
import io.rong.common.rlog.RLog;
import io.rong.imlib.IRongCoreListener;
import io.rong.imlib.model.HardwareResource;
import io.rong.imlib.model.Message;
import io.rong.imlib.model.MessageContent;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArrayList;

/* loaded from: classes2.dex */
public class IMLibExtensionModuleManager {
    private static final String TAG = "IMLibExtensionModuleManager";
    private static final String[] defaultModules = {"cn.rongcloud.rtc.RongRTCExtensionModule", "com.rongcloud.im.uikit.internal.core.extension.GlobalKitExtensionModule"};
    private List<Class<? extends MessageContent>> cmdMessageContentClazzList;
    private Map<String, IMLibExtensionModuleIPC> extensionIPCModules;
    private ConcurrentHashMap<IMLibExtensionModule, List<Class<? extends MessageContent>>> extensionModuleMessageContentMap;
    private Map<String, IMLibExtensionModule> extensionModules;
    private List<String> ipcModules;
    private List<Class<? extends MessageContent>> messageContentClazzList;

    private IMLibExtensionModuleManager() {
        init();
    }

    void init() {
        this.extensionModules = new ConcurrentHashMap(8);
        this.messageContentClazzList = new CopyOnWriteArrayList();
        this.cmdMessageContentClazzList = new CopyOnWriteArrayList();
        this.extensionModuleMessageContentMap = new ConcurrentHashMap<>();
        this.extensionIPCModules = new ConcurrentHashMap(8);
        this.ipcModules = new CopyOnWriteArrayList();
        initIPCModuleList();
    }

    private void initIPCModuleList() {
        this.ipcModules.add("io.rong.imlib.chatroom.base.ChatRoomExtensionIPCModule");
        this.ipcModules.add("io.rong.imlib.discussion.base.DiscussionExtensionIPCModule");
        this.ipcModules.add("io.rong.imlib.publicservice.base.PublicServiceExtensionIPCModule");
    }

    public static IMLibExtensionModuleManager getInstance() {
        return IMLibExtensionModuleManagerHolder.instance;
    }

    @Deprecated
    public void registerModulesByName(List<String> moduleNames) {
        if (moduleNames == null || moduleNames.isEmpty()) {
            return;
        }
        Iterator<String> it = moduleNames.iterator();
        while (it.hasNext()) {
            loadIMLibModuleByName(it.next());
        }
    }

    private void loadIMLibModuleByName(String moduleClazzName) {
        try {
            register((IMLibExtensionModule) Class.forName(moduleClazzName).getConstructor(new Class[0]).newInstance(new Object[0]));
        } catch (Exception e) {
            RLog.e(TAG, "loadIMLibModuleByName : " + e);
        }
    }

    public void register(IMLibExtensionModule module) {
        if (module == null) {
            return;
        }
        this.extensionModules.put(module.getClass().getName(), module);
        if (module.getMessageContentList() != null) {
            this.messageContentClazzList.addAll(module.getMessageContentList());
            this.extensionModuleMessageContentMap.put(module, module.getMessageContentList());
        }
        if (module.getCmdMessageContentList() != null) {
            this.cmdMessageContentClazzList.addAll(module.getCmdMessageContentList());
        }
    }

    public void registerIPC(IMLibExtensionModuleIPC module) {
        if (module == null || !this.ipcModules.contains(module.getClass().getName())) {
            return;
        }
        this.extensionIPCModules.put(module.getClass().getName(), module);
    }

    void loadAllIMLibExtensionModules() {
        loadDefaultModules();
    }

    private void loadDefaultModules() {
        for (String str : defaultModules) {
            loadIMLibModuleByName(str);
        }
    }

    public void onCreate(Context context, String appKey) {
        Context applicationContext = context.getApplicationContext();
        Iterator<Map.Entry<String, IMLibExtensionModule>> it = this.extensionModules.entrySet().iterator();
        while (it.hasNext()) {
            it.next().getValue().onCreate(applicationContext, appKey);
        }
    }

    void onConnected(String userId, String token) {
        Iterator<Map.Entry<String, IMLibExtensionModule>> it = this.extensionModules.entrySet().iterator();
        while (it.hasNext()) {
            it.next().getValue().onLogin(userId, token);
        }
    }

    public boolean onReceiveMessage(Message message, int left, boolean offline, int cmdLeft) {
        boolean zOnReceiveMessage = false;
        for (Map.Entry<IMLibExtensionModule, List<Class<? extends MessageContent>>> entry : this.extensionModuleMessageContentMap.entrySet()) {
            if (entry.getValue().contains(message.getContent().getClass()) && (zOnReceiveMessage = entry.getKey().onReceiveMessage(message, left, offline, cmdLeft))) {
                break;
            }
        }
        return zOnReceiveMessage;
    }

    public List<Class<? extends MessageContent>> getMessageContentList() {
        return this.messageContentClazzList;
    }

    public List<Class<? extends MessageContent>> getCmdMessageContentList() {
        return this.cmdMessageContentClazzList;
    }

    public void onConnectStatusChanged(IRongCoreListener.ConnectionStatusListener.ConnectionStatus status) {
        Iterator<Map.Entry<String, IMLibExtensionModule>> it = this.extensionModules.entrySet().iterator();
        while (it.hasNext()) {
            it.next().getValue().onConnectStatusChanged(status);
        }
    }

    public void onLogout() {
        Iterator<Map.Entry<String, IMLibExtensionModule>> it = this.extensionModules.entrySet().iterator();
        while (it.hasNext()) {
            it.next().getValue().onLogout();
        }
    }

    public void onDisconnect() {
        Iterator<Map.Entry<String, IMLibExtensionModule>> it = this.extensionModules.entrySet().iterator();
        while (it.hasNext()) {
            it.next().getValue().onDisconnect();
        }
    }

    public boolean onRequestHardwareResource(HardwareResource.ResourceType resourceType) {
        Iterator<Map.Entry<String, IMLibExtensionModule>> it = this.extensionModules.entrySet().iterator();
        boolean z = false;
        while (it.hasNext()) {
            IMLibExtensionModule value = it.next().getValue();
            boolean zOnRequestHardwareResource = value.onRequestHardwareResource(resourceType);
            if (zOnRequestHardwareResource) {
                RLog.i(TAG, "handledClass:" + value.getClass().getSimpleName());
                return zOnRequestHardwareResource;
            }
            z = zOnRequestHardwareResource;
        }
        return z;
    }

    public void onServiceConnected(Context context, IHandler stub, IRongCoreListener.OnReceiveMessageListener listener) {
        Iterator<Map.Entry<String, IMLibExtensionModule>> it = this.extensionModules.entrySet().iterator();
        while (it.hasNext()) {
            it.next().getValue().onServiceConnected(context, stub, listener);
        }
    }

    public void unRegisterInternal(IMLibExtensionModule module) {
        if (module == null) {
            return;
        }
        this.extensionModules.remove(module.getClass().getName());
        if (module.getMessageContentList() != null) {
            this.messageContentClazzList.removeAll(module.getMessageContentList());
        }
        if (module.getCmdMessageContentList() != null) {
            this.cmdMessageContentClazzList.removeAll(module.getCmdMessageContentList());
        }
    }

    public Map<String, IMLibExtensionModule> getExtensionModules() {
        return this.extensionModules;
    }

    public void setExtensionModules(Map<String, IMLibExtensionModule> extensionModules) {
        this.extensionModules = extensionModules;
    }

    public Map<String, IMLibExtensionModuleIPC> getExtensionIPCModules() {
        return this.extensionIPCModules;
    }

    private static class IMLibExtensionModuleManagerHolder {
        private static IMLibExtensionModuleManager instance = new IMLibExtensionModuleManager();

        private IMLibExtensionModuleManagerHolder() {
        }
    }
}
