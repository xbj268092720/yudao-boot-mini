package io.rong.imlib.publicservice.base;

import android.os.RemoteException;
import io.rong.imlib.IOperationCallback;
import io.rong.imlib.IResultCallback;
import io.rong.imlib.RongCoreClient;
import java.util.HashMap;

/* loaded from: classes3.dex */
class PublicServiceHelper {
    PublicServiceHelper() {
    }

    private static class SingletonHolder {
        static PublicServiceHelper sInstance = new PublicServiceHelper();

        private SingletonHolder() {
        }
    }

    public static PublicServiceHelper getInstance() {
        return SingletonHolder.sInstance;
    }

    public void searchPublicService(final String keyWords, final int businessType, int searchType, final IResultCallback callback) throws RemoteException {
        HashMap map = new HashMap();
        map.put("keyWords", keyWords);
        map.put("businessType", Integer.valueOf(businessType));
        map.put("searchType", Integer.valueOf(searchType));
        map.put("callback", callback);
        RongCoreClient.getInstance().doMethod(PublicServiceExtensionIPCModule.class.getName(), MethodKey.Method_SearchPublicService, map);
    }

    public void subscribePublicService(String targetId, int categoryId, boolean subscribe, final IOperationCallback callback) throws RemoteException {
        HashMap map = new HashMap();
        map.put("targetId", targetId);
        map.put("categoryId", Integer.valueOf(categoryId));
        map.put("subscribe", Boolean.valueOf(subscribe));
        map.put("callback", callback);
        RongCoreClient.getInstance().doMethod(PublicServiceExtensionIPCModule.class.getName(), MethodKey.Method_SubscribePublicService, map);
    }

    public void getPublicServiceProfile(String targetId, int conversationType, final IResultCallback callback) throws RemoteException {
        HashMap map = new HashMap();
        map.put("targetId", targetId);
        map.put("conversationType", Integer.valueOf(conversationType));
        map.put("callback", callback);
        RongCoreClient.getInstance().doMethod(PublicServiceExtensionIPCModule.class.getName(), MethodKey.Method_GetPublicServiceProfile, map);
    }

    public void getPublicServiceList(final IResultCallback callback) throws RemoteException {
        HashMap map = new HashMap();
        map.put("callback", callback);
        RongCoreClient.getInstance().doMethod(PublicServiceExtensionIPCModule.class.getName(), MethodKey.Method_GetPublicServiceList, map);
    }
}
