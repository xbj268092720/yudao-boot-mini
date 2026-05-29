package io.rong.imlib.discussion.base;

import android.os.RemoteException;
import androidx.media3.extractor.text.ttml.TtmlNode;
import io.rong.imlib.IOperationCallback;
import io.rong.imlib.IResultCallback;
import io.rong.imlib.RongCoreClient;
import java.util.HashMap;
import java.util.List;

/* loaded from: classes2.dex */
class DiscussionHelper {
    DiscussionHelper() {
    }

    private static class SingletonHolder {
        static DiscussionHelper sInstance = new DiscussionHelper();

        private SingletonHolder() {
        }
    }

    public static DiscussionHelper getInstance() {
        return SingletonHolder.sInstance;
    }

    public void getDiscussion(String id, final IResultCallback callback) throws RemoteException {
        HashMap map = new HashMap();
        map.put(TtmlNode.ATTR_ID, id);
        map.put("callback", callback);
        RongCoreClient.getInstance().doMethod(DiscussionExtensionIPCModule.class.getName(), MethodKey.Method_GetDiscussion, map);
    }

    public void createDiscussion(final String name, final List<String> userIds, final IResultCallback callback) throws RemoteException {
        HashMap map = new HashMap();
        map.put("name", name);
        map.put("userIds", userIds);
        map.put("callback", callback);
        RongCoreClient.getInstance().doMethod(DiscussionExtensionIPCModule.class.getName(), MethodKey.Method_CreateDiscussion, map);
    }

    public void setDiscussionName(String id, String name, final IOperationCallback callback) throws RemoteException {
        HashMap map = new HashMap();
        map.put(TtmlNode.ATTR_ID, id);
        map.put("name", name);
        map.put("callback", callback);
        RongCoreClient.getInstance().doMethod(DiscussionExtensionIPCModule.class.getName(), MethodKey.Method_SetDiscussionName, map);
    }

    public void addMemberToDiscussion(String id, List<String> userIds, final IOperationCallback callback) throws RemoteException {
        HashMap map = new HashMap();
        map.put(TtmlNode.ATTR_ID, id);
        map.put("userIds", userIds);
        map.put("callback", callback);
        RongCoreClient.getInstance().doMethod(DiscussionExtensionIPCModule.class.getName(), MethodKey.Method_AddMemberToDiscussion, map);
    }

    public void quitDiscussion(String id, final IOperationCallback callback) throws RemoteException {
        HashMap map = new HashMap();
        map.put(TtmlNode.ATTR_ID, id);
        map.put("callback", callback);
        RongCoreClient.getInstance().doMethod(DiscussionExtensionIPCModule.class.getName(), MethodKey.Method_QuitDiscussion, map);
    }

    public void removeDiscussionMember(String id, String userId, final IOperationCallback callback) throws RemoteException {
        HashMap map = new HashMap();
        map.put(TtmlNode.ATTR_ID, id);
        map.put("userId", userId);
        map.put("callback", callback);
        RongCoreClient.getInstance().doMethod(DiscussionExtensionIPCModule.class.getName(), MethodKey.Method_RemoveDiscussionMember, map);
    }

    public void setDiscussionInviteStatus(String targetId, int status, final IOperationCallback callback) throws RemoteException {
        HashMap map = new HashMap();
        map.put("targetId", targetId);
        map.put("status", Integer.valueOf(status));
        map.put("callback", callback);
        RongCoreClient.getInstance().doMethod(DiscussionExtensionIPCModule.class.getName(), MethodKey.Method_SetDiscussionInviteStatus, map);
    }
}
