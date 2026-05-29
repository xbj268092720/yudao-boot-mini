package io.rong.imlib.publicservice.base;

import android.net.Uri;
import android.os.RemoteException;
import io.rong.common.fwlog.FwLogUtil;
import io.rong.common.rlog.RLog;
import io.rong.imlib.IOperationCallback;
import io.rong.imlib.IResultCallback;
import io.rong.imlib.IRongCoreEnum;
import io.rong.imlib.NativeClient;
import io.rong.imlib.NativeObject;
import io.rong.imlib.model.Conversation;
import io.rong.imlib.model.RemoteModelWrap;
import io.rong.imlib.publicservice.model.PublicServiceProfile;
import io.rong.imlib.publicservice.model.PublicServiceProfileList;
import java.util.ArrayList;

/* loaded from: classes3.dex */
class PublicServiceNativeClient {
    private static final String TAG = "PublicServiceNativeClient";

    PublicServiceNativeClient() {
    }

    private static class NativeClientHolder {
        private static final PublicServiceNativeClient client = new PublicServiceNativeClient();

        private NativeClientHolder() {
        }
    }

    public static PublicServiceNativeClient getInstance() {
        return NativeClientHolder.client;
    }

    public void searchPublicService(final String keyWords, final int businessType, int searchType, final IResultCallback callback, NativeObject nativeObject) {
        try {
            if (nativeObject == null) {
                throw new RuntimeException("NativeClient has not been initialized yet!");
            }
            if (keyWords == null) {
                throw new IllegalArgumentException("Keywords parameter is null。");
            }
            nativeObject.SearchAccount(keyWords, businessType, searchType, new NativeObject.AccountInfoListener() { // from class: io.rong.imlib.publicservice.base.PublicServiceNativeClient.1
                @Override // io.rong.imlib.NativeObject.AccountInfoListener
                public void onReceived(NativeObject.AccountInfo[] info) {
                    ArrayList arrayList = new ArrayList();
                    for (NativeObject.AccountInfo accountInfo : info) {
                        PublicServiceProfile publicServiceProfile = new PublicServiceProfile();
                        publicServiceProfile.setTargetId(new String(accountInfo.getAccountId()));
                        publicServiceProfile.setName(new String(accountInfo.getAccountName()));
                        publicServiceProfile.setPublicServiceType(Conversation.ConversationType.setValue(accountInfo.getAccountType()));
                        publicServiceProfile.setPortraitUri(Uri.parse(new String(accountInfo.getAccountUri())));
                        String str = new String(accountInfo.getExtra());
                        RLog.i(PublicServiceNativeClient.TAG, "getPublicAccountInfoList extra:".concat(str));
                        publicServiceProfile.setExtra(str);
                        arrayList.add(publicServiceProfile);
                    }
                    PublicServiceProfileList publicServiceProfileList = new PublicServiceProfileList((ArrayList<PublicServiceProfile>) arrayList);
                    if (callback != null) {
                        try {
                            callback.onComplete(new RemoteModelWrap(publicServiceProfileList));
                        } catch (RemoteException e) {
                            FwLogUtil.handleRemoteException(e, NativeClient.getApplicationContext());
                        }
                    }
                }

                @Override // io.rong.imlib.NativeObject.AccountInfoListener
                public void OnError(int status) {
                    IResultCallback iResultCallback = callback;
                    if (iResultCallback != null) {
                        try {
                            iResultCallback.onFailure(status);
                        } catch (RemoteException e) {
                            FwLogUtil.handleRemoteException(e, NativeClient.getApplicationContext());
                        }
                    }
                }
            });
        } catch (RuntimeException e) {
            FwLogUtil.handleRuntimeException(e, NativeClient.getApplicationContext());
        }
    }

    public void subscribePublicService(String targetId, int categoryId, boolean subscribe, final IOperationCallback callback, NativeObject nativeObject) {
        try {
            if (nativeObject == null) {
                throw new RuntimeException("NativeClient has not been initialized yet!");
            }
            nativeObject.SubscribeAccount(targetId, categoryId, subscribe, new NativeObject.PublishAckListener() { // from class: io.rong.imlib.publicservice.base.PublicServiceNativeClient.2
                @Override // io.rong.imlib.NativeObject.PublishAckListener
                public void operationComplete(int code, String msgUId, long timestamp) {
                    IOperationCallback iOperationCallback = callback;
                    if (iOperationCallback == null) {
                        return;
                    }
                    try {
                        if (code == 0) {
                            iOperationCallback.onComplete();
                        } else {
                            iOperationCallback.onFailure(code);
                        }
                    } catch (RemoteException e) {
                        FwLogUtil.handleRemoteException(e, NativeClient.getApplicationContext());
                    }
                }
            });
        } catch (RuntimeException e) {
            FwLogUtil.handleRuntimeException(e, NativeClient.getApplicationContext());
        }
    }

    public void getPublicServiceProfile(String targetId, int categoryId, final IResultCallback callback, NativeObject nativeObject) {
        try {
        } catch (RuntimeException e) {
            FwLogUtil.handleRuntimeException(e, NativeClient.getApplicationContext());
        }
        if (nativeObject == null) {
            throw new RuntimeException("RongCoreClient has not been initialized!");
        }
        if (targetId == null) {
            throw new IllegalArgumentException("targetId Parameter exception。");
        }
        if (callback != null) {
            PublicServiceProfile publicServiceProfile = new PublicServiceProfile();
            NativeObject.UserInfo userInfoGetUserInfoExSync = nativeObject.GetUserInfoExSync(targetId, categoryId);
            if (userInfoGetUserInfoExSync != null) {
                publicServiceProfile.setTargetId(targetId);
                publicServiceProfile.setName(userInfoGetUserInfoExSync.getUserName());
                if (userInfoGetUserInfoExSync.getUrl() != null) {
                    publicServiceProfile.setPortraitUri(Uri.parse(userInfoGetUserInfoExSync.getUrl()));
                }
                publicServiceProfile.setPublicServiceType(Conversation.ConversationType.setValue(userInfoGetUserInfoExSync.getCategoryId()));
                publicServiceProfile.setExtra(userInfoGetUserInfoExSync.getAccountExtra());
                try {
                    callback.onComplete(new RemoteModelWrap(publicServiceProfile));
                    return;
                } catch (RemoteException e2) {
                    FwLogUtil.handleRemoteException(e2, NativeClient.getApplicationContext());
                    return;
                }
            }
            try {
                callback.onFailure(IRongCoreEnum.CoreErrorCode.RC_PUBLIC_SERVICE_PROFILE_NOT_EXIST.getValue());
            } catch (RemoteException e3) {
                FwLogUtil.handleRemoteException(e3, NativeClient.getApplicationContext());
            }
            RLog.e(TAG, "Public service info is null");
            return;
            FwLogUtil.handleRuntimeException(e, NativeClient.getApplicationContext());
        }
    }

    public void getPublicServiceList(final IResultCallback callback, NativeObject nativeObject) {
        try {
        } catch (RuntimeException e) {
            FwLogUtil.handleRuntimeException(e, NativeClient.getApplicationContext());
        }
        if (nativeObject == null) {
            throw new RuntimeException("RongCoreClient has not been initialized!");
        }
        if (callback != null) {
            NativeObject.AccountInfo[] accountInfoArrLoadAccountInfo = nativeObject.LoadAccountInfo();
            if (accountInfoArrLoadAccountInfo != null && accountInfoArrLoadAccountInfo.length > 0) {
                ArrayList arrayList = new ArrayList();
                for (NativeObject.AccountInfo accountInfo : accountInfoArrLoadAccountInfo) {
                    PublicServiceProfile publicServiceProfile = new PublicServiceProfile();
                    publicServiceProfile.setTargetId(new String(accountInfo.getAccountId()));
                    publicServiceProfile.setName(new String(accountInfo.getAccountName()));
                    publicServiceProfile.setPublicServiceType(Conversation.ConversationType.setValue(accountInfo.getAccountType()));
                    publicServiceProfile.setPortraitUri(Uri.parse(new String(accountInfo.getAccountUri())));
                    publicServiceProfile.setExtra(new String(accountInfo.getExtra()));
                    arrayList.add(publicServiceProfile);
                }
                try {
                    callback.onComplete(new RemoteModelWrap(new PublicServiceProfileList((ArrayList<PublicServiceProfile>) arrayList)));
                    return;
                } catch (RemoteException e2) {
                    FwLogUtil.handleRemoteException(e2, NativeClient.getApplicationContext());
                    return;
                }
            }
            RLog.e(TAG, "Public service list is empty");
            try {
                callback.onComplete(new RemoteModelWrap(new PublicServiceProfileList((ArrayList<PublicServiceProfile>) new ArrayList())));
                return;
            } catch (RemoteException e3) {
                FwLogUtil.handleRemoteException(e3, NativeClient.getApplicationContext());
                return;
            }
            FwLogUtil.handleRuntimeException(e, NativeClient.getApplicationContext());
        }
    }
}
