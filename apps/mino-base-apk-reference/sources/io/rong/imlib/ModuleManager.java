package io.rong.imlib;

import android.content.Context;
import io.rong.common.fwlog.FwLog;
import io.rong.common.rlog.RLog;
import io.rong.imlib.IRongCoreListener;
import io.rong.imlib.model.Message;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;

@Deprecated
/* loaded from: classes2.dex */
public class ModuleManager {
    private static final String TAG = "ModuleManager";
    private static Object rongCallClientInstance;
    private static IRongCoreListener.OnReceiveMessageListener sListener;
    private static CopyOnWriteArrayList<MessageRouter> messageRouters = new CopyOnWriteArrayList<>();
    private static CopyOnWriteArrayList<ConnectivityStateChangedListener> connectivityStateChangedListeners = new CopyOnWriteArrayList<>();

    public interface ConnectivityStateChangedListener {
        void onChanged(IRongCoreListener.ConnectionStatusListener.ConnectionStatus state);
    }

    public interface MessageRouter {
        boolean onReceived(Message msg, int left, boolean offline, int cmdLeft);
    }

    static void init(String appKey, Context context, IHandler stub, IRongCoreListener.OnReceiveMessageListener listener) {
        RLog.i(TAG, "init");
        sListener = listener;
        try {
            rongCallClientInstance = Class.forName("io.rong.calllib.RongCallClient").getConstructor(String.class, Context.class, IHandler.class).newInstance(appKey, context, stub);
        } catch (Exception e) {
            RLog.i(TAG, "Can not find RongCallClient module.");
            FwLog.write(4, 0, FwLog.LogTag.BIND_SERVICE_S.getTag(), "init failed", e.getMessage());
        }
        ReadReceiptV2Manager.getInstance().init(context, listener, stub);
    }

    static void unInit() throws IllegalAccessException, NoSuchMethodException, SecurityException, IllegalArgumentException, InvocationTargetException {
        if (rongCallClientInstance != null) {
            try {
                Method method = Class.forName("io.rong.calllib.RongCallClient").getMethod("unInit", null);
                method.setAccessible(true);
                method.invoke(rongCallClientInstance, null);
            } catch (ClassNotFoundException e) {
                RLog.e(TAG, "unInit ClassNotFoundException", e);
            } catch (IllegalAccessException e2) {
                RLog.e(TAG, "unInit IllegalAccessException", e2);
            } catch (NoSuchMethodException e3) {
                RLog.e(TAG, "unInit NoSuchMethodException", e3);
            } catch (InvocationTargetException e4) {
                RLog.e(TAG, "unInit InvocationTargetException", e4);
            }
        }
    }

    static boolean routeMessage(Message message, int left, boolean offline, int cmdLeft) {
        Iterator<MessageRouter> it = messageRouters.iterator();
        while (it.hasNext()) {
            if (it.next().onReceived(message, left, offline, cmdLeft)) {
                return true;
            }
        }
        return false;
    }

    static void connectivityChanged(IRongCoreListener.ConnectionStatusListener.ConnectionStatus state) {
        Iterator<ConnectivityStateChangedListener> it = connectivityStateChangedListeners.iterator();
        while (it.hasNext()) {
            it.next().onChanged(state);
        }
    }

    public static void addConnectivityStateChangedListener(ConnectivityStateChangedListener listener) {
        connectivityStateChangedListeners.add(listener);
    }

    public static void addMessageRouter(MessageRouter listener) {
        messageRouters.add(listener);
    }

    public static void removeMessageRouter(MessageRouter router) {
        messageRouters.remove(router);
    }

    public static void removeConnectivityStateChangedListener(ConnectivityStateChangedListener listener) {
        connectivityStateChangedListeners.remove(listener);
    }

    public static IRongCoreListener.OnReceiveMessageListener getListener() {
        return sListener;
    }
}
