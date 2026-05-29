package io.rong.message;

import android.content.Context;
import io.rong.imlib.model.Message;
import io.rong.imlib.model.MessageContent;

/* loaded from: classes3.dex */
public abstract class MessageHandler<T extends MessageContent> {
    private Context context;
    protected IHandleMessageListener mHandleMessageListener;

    public abstract void decodeMessage(Message message, T content);

    public abstract void encodeMessage(Message message);

    public MessageHandler(Context context) {
        this.context = context;
    }

    public Context getContext() {
        return this.context;
    }

    @Deprecated
    public void setHandleMessageListener(IHandleMessageListener mHandleMessageListener) {
        this.mHandleMessageListener = mHandleMessageListener;
    }
}
