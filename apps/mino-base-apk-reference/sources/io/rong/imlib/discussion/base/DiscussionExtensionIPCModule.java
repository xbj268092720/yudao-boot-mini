package io.rong.imlib.discussion.base;

import android.content.Context;
import android.os.IBinder;
import androidx.media3.extractor.text.ttml.TtmlNode;
import io.rong.imlib.IMLibExtensionModuleIPC;
import io.rong.imlib.IOperationCallback;
import io.rong.imlib.IResultCallback;
import io.rong.imlib.NativeObject;
import java.util.Collections;
import java.util.List;
import java.util.Map;

/* loaded from: classes2.dex */
class DiscussionExtensionIPCModule implements IMLibExtensionModuleIPC {
    private static final String TAG = "DiscussionExtensionModuleIPCManager";

    private static class SingletonHolder {
        static DiscussionExtensionIPCModule sInstance = new DiscussionExtensionIPCModule();

        private SingletonHolder() {
        }
    }

    public static DiscussionExtensionIPCModule getInstance() {
        return SingletonHolder.sInstance;
    }

    private DiscussionExtensionIPCModule() {
    }

    @Override // io.rong.imlib.IMLibExtensionModuleIPC
    public void onIPCProcessInit(Context context, NativeObject nativeObject) {
        DiscussionNativeClient.getInstance().init(nativeObject);
    }

    @Override // io.rong.imlib.IMLibExtensionModuleIPC
    public Map onMethodCall(String className, String methodKey, Map param, NativeObject nativeObject) {
        if (methodKey.equals(MethodKey.Method_GetDiscussion)) {
            DiscussionNativeClient.getInstance().getDiscussion((String) param.get(TtmlNode.ATTR_ID), IResultCallback.Stub.asInterface((IBinder) param.get("callback")), nativeObject);
        } else if (methodKey.equals(MethodKey.Method_CreateDiscussion)) {
            DiscussionNativeClient.getInstance().createDiscussion((String) param.get("name"), (List) param.get("userIds"), IResultCallback.Stub.asInterface((IBinder) param.get("callback")), nativeObject);
        } else if (methodKey.equals(MethodKey.Method_SetDiscussionName)) {
            DiscussionNativeClient.getInstance().setDiscussionName((String) param.get(TtmlNode.ATTR_ID), (String) param.get("name"), IOperationCallback.Stub.asInterface((IBinder) param.get("callback")), nativeObject);
        } else if (methodKey.equals(MethodKey.Method_AddMemberToDiscussion)) {
            DiscussionNativeClient.getInstance().addMemberToDiscussion((String) param.get(TtmlNode.ATTR_ID), (List) param.get("userIds"), IOperationCallback.Stub.asInterface((IBinder) param.get("callback")), nativeObject);
        } else if (methodKey.equals(MethodKey.Method_QuitDiscussion)) {
            DiscussionNativeClient.getInstance().quitDiscussion((String) param.get(TtmlNode.ATTR_ID), IOperationCallback.Stub.asInterface((IBinder) param.get("callback")), nativeObject);
        } else if (methodKey.equals(MethodKey.Method_RemoveDiscussionMember)) {
            DiscussionNativeClient.getInstance().removeDiscussionMember((String) param.get(TtmlNode.ATTR_ID), (String) param.get("userId"), IOperationCallback.Stub.asInterface((IBinder) param.get("callback")), nativeObject);
        } else if (methodKey.equals(MethodKey.Method_SetDiscussionInviteStatus)) {
            DiscussionNativeClient.getInstance().setDiscussionInviteStatus((String) param.get("targetId"), ((Integer) param.get("status")).intValue(), IOperationCallback.Stub.asInterface((IBinder) param.get("callback")), nativeObject);
        }
        return Collections.emptyMap();
    }
}
