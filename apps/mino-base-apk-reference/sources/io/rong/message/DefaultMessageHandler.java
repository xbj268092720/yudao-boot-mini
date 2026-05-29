package io.rong.message;

import android.content.Context;
import io.rong.imlib.model.Message;
import io.rong.imlib.model.MessageContent;

/* loaded from: classes3.dex */
public class DefaultMessageHandler extends MessageHandler<MessageContent> {
    @Override // io.rong.message.MessageHandler
    public void decodeMessage(Message message, MessageContent content) {
    }

    @Override // io.rong.message.MessageHandler
    public void encodeMessage(Message message) {
    }

    public DefaultMessageHandler(Context context) {
        super(context);
    }
}
