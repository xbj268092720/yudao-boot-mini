package io.rong.imlib.params;

import io.rong.imlib.model.MessageContent;

/* loaded from: classes3.dex */
public class ModifyMessageParams {
    private MessageContent messageContent;
    private String messageUId;

    public ModifyMessageParams(String messageUId, MessageContent messageContent) {
        this.messageUId = messageUId;
        this.messageContent = messageContent;
    }

    public String getMessageUId() {
        return this.messageUId;
    }

    public MessageContent getMessageContent() {
        return this.messageContent;
    }

    public void setMessageContent(MessageContent messageContent) {
        this.messageContent = messageContent;
    }

    public void setMessageUId(String messageUId) {
        this.messageUId = messageUId;
    }

    public String toString() {
        return "ModifyMessageParams{messageUid='" + this.messageUId + "', messageContent=" + this.messageContent + '}';
    }
}
