package io.rong.imlib.listener;

import io.rong.imlib.IRongCoreListener;
import io.rong.imlib.model.Message;
import io.rong.imlib.model.ReceivedProfile;

/* loaded from: classes.dex */
public abstract class OnReceiveMessageWrapperListener extends IRongCoreListener.OnReceiveMessageWrapperListener {
    public abstract void onReceivedMessage(Message message, ReceivedProfile profile);

    @Override // io.rong.imlib.IRongCoreListener.OnReceiveMessageWrapperListener
    public boolean onReceived(Message message, int left, boolean hasPackage, boolean offline) {
        onReceivedMessage(message, new ReceivedProfile(left, hasPackage, offline));
        return false;
    }
}
