package io.rong.rtlog.upload;

import android.os.Handler;
import android.os.HandlerThread;
import com.alipay.sdk.m.y.l;
import io.rong.common.fwlog.FwLog;
import io.rong.common.rlog.RLog;
import io.rong.imlib.MessageTagInfo;
import io.rong.imlib.NativeClient;
import io.rong.imlib.model.Message;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes3.dex */
public class RecordMsgUidLogManager {
    public static final int MAX_COUNT = 40;
    private static final int MAX_DELAY_TIME = 300000;
    private static final String TAG = "RecordMsgUidLogManager";
    private final Handler recordHandler;
    private final Runnable timerTask = new Runnable() { // from class: io.rong.rtlog.upload.RecordMsgUidLogManager.1
        @Override // java.lang.Runnable
        public void run() {
            RecordMsgUidLogManager.this.writeAllLog();
        }
    };
    private final List<String> recv_Uids = new ArrayList();
    private final List<String> send_Uids = new ArrayList();

    public RecordMsgUidLogManager() {
        HandlerThread handlerThread = new HandlerThread("RecordMsgUID");
        handlerThread.start();
        this.recordHandler = new Handler(handlerThread.getLooper());
        resetTimer();
    }

    private void resetTimer() {
        this.recordHandler.removeCallbacks(this.timerTask);
        this.recordHandler.postDelayed(this.timerTask, 300000L);
    }

    public void recordMessageExcluded(final String uids, final int count, final int type) {
        this.recordHandler.post(new Runnable() { // from class: io.rong.rtlog.upload.RecordMsgUidLogManager.2
            @Override // java.lang.Runnable
            public void run() {
                RecordMsgUidLogManager.this.writeLog(uids, count, false, type);
            }
        });
    }

    public void setIsBackgroundMode(final boolean isBackground) {
        if (isBackground) {
            this.recordHandler.post(new Runnable() { // from class: io.rong.rtlog.upload.RecordMsgUidLogManager.3
                @Override // java.lang.Runnable
                public void run() {
                    RecordMsgUidLogManager.this.writeAllLog();
                }
            });
        }
    }

    public void recordReceiveMessage(Message msg) {
        if (isRecordMsg(msg)) {
            RLog.d(TAG, "[recordReceiveMessage] ==> uid:" + msg.getUId());
            onRecordMsgUid(this.recv_Uids, msg);
        }
    }

    public void recordSendMessage(Message msg) {
        if (isRecordMsg(msg)) {
            RLog.d(TAG, "[recordSendMessage] ==> uid:" + msg.getUId());
            onRecordMsgUid(this.send_Uids, msg);
        }
    }

    private boolean isRecordMsg(Message msg) {
        MessageTagInfo messageTagInfo;
        if (msg != null) {
            try {
                if (msg.getContent() == null || (messageTagInfo = NativeClient.getInstance().getMessageTagInfo(msg.getContent())) == null) {
                    return false;
                }
                return messageTagInfo.flag() != 16;
            } catch (Exception e) {
                RLog.e(TAG, "Exception : " + e.getMessage());
                return false;
            } catch (IncompatibleClassChangeError e2) {
                RLog.e(TAG, "IncompatibleClassChangeError : " + e2.getMessage());
            }
        }
        return false;
    }

    private void onRecordMsgUid(final List<String> list, final Message msg) {
        this.recordHandler.post(new Runnable() { // from class: io.rong.rtlog.upload.RecordMsgUidLogManager.4
            @Override // java.lang.Runnable
            public void run() {
                list.add(msg.getUId());
                RecordMsgUidLogManager.this.checkListSizeOrWrite(list);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void checkListSizeOrWrite(List<String> list) {
        if (list.size() >= 40) {
            writeLogForUidList(list);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void writeAllLog() {
        resetTimer();
        writeLogForUidList(this.recv_Uids);
        writeLogForUidList(this.send_Uids);
    }

    private void writeLogForUidList(List<String> uids) {
        if (uids.isEmpty()) {
            return;
        }
        boolean z = uids == this.send_Uids;
        int size = uids.size();
        StringBuilder sb = new StringBuilder();
        Iterator<String> it = uids.iterator();
        while (it.hasNext()) {
            sb.append(it.next()).append(l.b);
        }
        uids.clear();
        sb.deleteCharAt(sb.length() - 1);
        writeLog(sb.toString(), size, z, -1);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void writeLog(String uids, int count, boolean isSend, int type) {
        if (isSend) {
            FwLog.write(4, 0, FwLog.LogTag.L_SEND_MSG_S.getTag(), "uids|count", uids, Integer.valueOf(count));
        } else {
            FwLog.write(4, 0, FwLog.LogTag.L_RECV_MSG_S.getTag(), "uids|count|type", uids, Integer.valueOf(count), Integer.valueOf(type));
        }
    }
}
