package io.rong.imlib.destruct;

import io.rong.common.rlog.RLog;
import io.rong.imlib.IRongCoreListener;
import io.rong.imlib.RongCoreClient;
import io.rong.imlib.model.Conversation;
import io.rong.imlib.model.Message;
import io.rong.message.DestructionCmdMessage;
import java.util.HashMap;
import java.util.Map;

/* loaded from: classes2.dex */
public class DestructionTaskManager {
    private static final String TAG = "DestructionTaskManager";
    private Map<String, DestructCountDownTimer> mCountDownTimers;

    private DestructionTaskManager() {
        this.mCountDownTimers = new HashMap();
    }

    public void BeginDestruct(Message pMessage, IRongCoreListener.DestructCountDownTimerListener pListener) {
        if (pMessage == null || pMessage.getContent() == null || pListener == null || pMessage.getConversationType() == null) {
            RLog.e(TAG, "BeginDestruct pMessage or content or pListener should not be null!");
            return;
        }
        if (!pMessage.getConversationType().equals(Conversation.ConversationType.PRIVATE) && !pMessage.getConversationType().equals(Conversation.ConversationType.ENCRYPTED)) {
            RLog.e(TAG, "BeginDestruct should be PRIVATE or ENCRYPTED!");
        } else if (pMessage.getContent().isDestruct() && pMessage.getMessageDirection() == Message.MessageDirection.RECEIVE) {
            startCountDown(pMessage, pListener);
            sendDestructingMsg(pMessage);
        }
    }

    public void messageStopDestruct(Message pMessage) {
        if (pMessage == null || pMessage.getContent() == null) {
            RLog.e(TAG, "messageStopDestruct pMessage or content should not be null!");
        } else if (pMessage.getContent().isDestruct() && pMessage.getMessageDirection() == Message.MessageDirection.RECEIVE) {
            cancelCountDown(pMessage.getUId());
            resetReadTime(pMessage);
        }
    }

    private static class DestructionTaskManagerHolder {
        private static DestructionTaskManager instance = new DestructionTaskManager();

        private DestructionTaskManagerHolder() {
        }
    }

    public static DestructionTaskManager getInstance() {
        return DestructionTaskManagerHolder.instance;
    }

    private void startCountDown(final Message pMessage, final IRongCoreListener.DestructCountDownTimerListener pListener) {
        long destructTime;
        DestructCountDownTimer destructCountDownTimer;
        if (this.mCountDownTimers.containsKey(pMessage.getUId())) {
            destructCountDownTimer = this.mCountDownTimers.get(pMessage.getUId());
        } else {
            if (pMessage.getReadTime() <= 0) {
                destructTime = pMessage.getContent().getDestructTime() * 1000;
            } else {
                long destructTime2 = (pMessage.getContent().getDestructTime() * 1000) - (System.currentTimeMillis() - pMessage.getReadTime());
                destructTime = destructTime2 > 0 ? destructTime2 : 0L;
            }
            DestructCountDownTimer destructCountDownTimer2 = new DestructCountDownTimer(pMessage.getUId(), new IRongCoreListener.DestructCountDownTimerListener() { // from class: io.rong.imlib.destruct.DestructionTaskManager.1
                @Override // io.rong.imlib.IRongCoreListener.DestructCountDownTimerListener
                public void onTick(long untilFinished, String messageId) {
                    pListener.onTick(untilFinished, messageId);
                    if (untilFinished <= 0) {
                        DestructionTaskManager.this.deleteMessage(pMessage);
                        DestructionTaskManager.this.mCountDownTimers.remove(messageId);
                    }
                }

                @Override // io.rong.imlib.IRongCoreListener.DestructCountDownTimerListener
                public void onStop(String messageId) {
                    pListener.onStop(messageId);
                    DestructionTaskManager.this.mCountDownTimers.remove(messageId);
                }
            }, destructTime);
            this.mCountDownTimers.put(pMessage.getUId(), destructCountDownTimer2);
            destructCountDownTimer = destructCountDownTimer2;
        }
        destructCountDownTimer.start();
    }

    private void cancelCountDown(String pMessageId) {
        if (this.mCountDownTimers.containsKey(pMessageId)) {
            DestructCountDownTimer destructCountDownTimer = this.mCountDownTimers.get(pMessageId);
            if (destructCountDownTimer != null) {
                destructCountDownTimer.cancel();
            }
            this.mCountDownTimers.remove(pMessageId);
        }
    }

    public void deleteMessage(final Message pMessage) {
        if (pMessage != null) {
            RongCoreClient.getInstance().deleteRemoteMessages(pMessage.getConversationType(), pMessage.getTargetId(), new Message[]{pMessage}, null);
            RongCoreClient.getInstance().deleteMessages(new int[]{pMessage.getMessageId()}, null);
        }
    }

    public void deleteMessages(Conversation.ConversationType pConversationType, String pTargetId, final Message[] pMessages) {
        if (pMessages == null || pMessages.length <= 0 || pConversationType == null || pTargetId == null) {
            return;
        }
        int[] iArr = new int[pMessages.length];
        for (int i = 0; i < pMessages.length; i++) {
            Message message = pMessages[i];
            if (message != null) {
                iArr[i] = message.getMessageId();
            }
        }
        RongCoreClient.getInstance().deleteMessages(iArr, null);
        RongCoreClient.getInstance().deleteRemoteMessages(pConversationType, pTargetId, pMessages, null);
    }

    private void sendDestructingMsg(Message message) {
        if (message.getReadTime() <= 0) {
            long jCurrentTimeMillis = System.currentTimeMillis();
            RongCoreClient.getInstance().setMessageReadTime(message.getMessageId(), jCurrentTimeMillis, null);
            message.setReadTime(jCurrentTimeMillis);
            DestructionCmdMessage destructionCmdMessage = new DestructionCmdMessage();
            destructionCmdMessage.addBurnMessageUId(message.getUId());
            MessageBufferPool.getInstance().putMessageInBuffer(Message.obtain(message.getTargetId(), message.getConversationType(), destructionCmdMessage));
        }
    }

    private void resetReadTime(Message pMessage) {
        RongCoreClient.getInstance().setMessageReadTime(pMessage.getMessageId(), 0L, null);
        pMessage.setReadTime(0L);
    }
}
