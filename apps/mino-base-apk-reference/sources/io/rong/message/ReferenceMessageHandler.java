package io.rong.message;

import android.content.Context;
import io.rong.imlib.NativeClient;
import io.rong.imlib.model.Message;
import io.rong.imlib.model.MessageContent;

/* loaded from: classes3.dex */
public class ReferenceMessageHandler extends MessageHandler<ReferenceMessage> {
    public ReferenceMessageHandler(Context context) {
        super(context);
    }

    @Override // io.rong.message.MessageHandler
    public void decodeMessage(Message message, ReferenceMessage model) {
        if (message == null || model == null || model.getReferenceContent() == null) {
            return;
        }
        MessageContent referenceContent = model.getReferenceContent();
        MessageHandler<? extends MessageContent> messageHandler = NativeClient.getInstance().getMessageHandler(model.getObjName());
        if (messageHandler == null) {
            return;
        }
        messageHandler.decodeMessage(message, referenceContent);
    }

    @Override // io.rong.message.MessageHandler
    public void encodeMessage(Message message) {
        if (message.getContent() instanceof ReferenceMessage) {
            ReferenceMessage referenceMessage = (ReferenceMessage) message.getContent();
            MessageHandler<? extends MessageContent> messageHandler = NativeClient.getInstance().getMessageHandler(referenceMessage.getObjName());
            if (messageHandler == null) {
                return;
            }
            if (messageHandler instanceof ReferenceMessageHandler) {
                encodeMessage(message, referenceMessage);
            } else {
                messageHandler.encodeMessage(message);
            }
        }
    }

    public void encodeMessage(Message message, ReferenceMessage model) {
        if (message == null || model == null) {
            return;
        }
        if (model.getReferenceContent() instanceof ReferenceMessage) {
            encodeMessage(message, (ReferenceMessage) model.getReferenceContent());
            return;
        }
        MessageHandler<? extends MessageContent> messageHandler = NativeClient.getInstance().getMessageHandler(model.getObjName());
        if (messageHandler == null) {
            return;
        }
        messageHandler.encodeMessage(message);
    }
}
