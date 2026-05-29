package io.rong.rtlog.upload;

import android.content.Context;
import android.text.TextUtils;
import com.alipay.alipaysecuritysdk.common.config.Constant;
import com.alipay.sdk.m.n.a;
import com.alipay.sdk.m.y.l;
import io.rong.common.FileUtils;
import io.rong.common.fwlog.FwLog;
import io.rong.common.rlog.RLog;
import io.rong.common.utils.SessionUtils;
import io.rong.imlib.NativeClient;
import io.rong.imlib.NativeObject;
import io.rong.imlib.cloudcontroller.CloudController;
import io.rong.imlib.cloudcontroller.CloudInfoMessage;
import io.rong.imlib.common.NetUtils;
import io.rong.imlib.model.Conversation;
import io.rong.imlib.model.Message;
import io.rong.imlib.navigation.NavigationCacheHelper;
import io.rong.message.LogCmdMessage;
import io.rong.message.QueryContentMessage;
import io.rong.message.QueryUidMessage;
import java.io.File;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes3.dex */
public class RtLogUploadManager {
    private static final String FULL_UPLOAD_SENDER_USER_ID = "rongcloudsystem";
    private static final String TAG = "RtLogUploadManager";
    private Context context;
    private FullUploadTaskScheduleCenter fullUploadCenter;
    private boolean isInit;
    private long lastInBackgroundTimeMillis;
    private LimitAliveSingleTaskExecutor workExecutor;

    private RtLogUploadManager() {
        this.workExecutor = new LimitAliveSingleTaskExecutor();
        this.lastInBackgroundTimeMillis = -1L;
        this.isInit = false;
    }

    private static class SingletonHolder {
        private static final RtLogUploadManager instance = new RtLogUploadManager();

        private SingletonHolder() {
        }
    }

    public static RtLogUploadManager getInstance() {
        return SingletonHolder.instance;
    }

    public synchronized void init(final Context context, final String version, final String deviceId, final String appKey) {
        if (this.isInit) {
            return;
        }
        if (context != null) {
            this.isInit = true;
            this.workExecutor.execute(new Runnable() { // from class: io.rong.rtlog.upload.RtLogUploadManager.1
                @Override // java.lang.Runnable
                public void run() {
                    RtLogUploadManager.this.internalInit(context.getApplicationContext(), version, deviceId, appKey);
                }
            });
        }
    }

    public boolean handleReceivedMessage(Message message) {
        if (message.getContent() instanceof LogCmdMessage) {
            createFullUploadTask(message);
            return true;
        }
        if (message.getContent() instanceof QueryUidMessage) {
            recordAndUploadMsgUids(message);
            return true;
        }
        if (message.getContent() instanceof QueryContentMessage) {
            uploadMsgContent(message);
            return true;
        }
        if (!(message.getContent() instanceof CloudInfoMessage)) {
            return false;
        }
        CloudController.forceFetch();
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void internalInit(Context context, String version, String deviceId, String appKey) {
        this.context = context.getApplicationContext();
        RtLogCache rtLogCache = new RtLogCache(this.context, appKey);
        FullUploadTaskScheduleCenter fullUploadTaskScheduleCenter = this.fullUploadCenter;
        if (fullUploadTaskScheduleCenter != null) {
            fullUploadTaskScheduleCenter.endSchedule();
        }
        FullUploadTaskScheduleCenter fullUploadTaskScheduleCenter2 = new FullUploadTaskScheduleCenter(version, deviceId, appKey, rtLogCache, getUploadFileCacheDir(), SessionUtils.getSessionId());
        this.fullUploadCenter = fullUploadTaskScheduleCenter2;
        fullUploadTaskScheduleCenter2.loadCacheTaskAndStart();
        File file = new File(context.getFilesDir() + File.separator + appKey + File.separator + "rclog");
        if (!file.exists() && !file.mkdirs()) {
            RLog.e(TAG, "create log db directory failed. Write log will not available.");
            return;
        }
        FwLog.setDirectWriter(new RtFwLogWriter(context));
        TimingUploadTaskScheduleCenter.getInstance().init(context, version, deviceId, appKey, rtLogCache, getUploadFileCacheDir());
        TimingUploadTaskScheduleCenter.getInstance().setToBackgroundTime(this.lastInBackgroundTimeMillis);
    }

    public void startTimingUploadTask() {
        if (TimingUploadTaskScheduleCenter.getInstance().isInit()) {
            this.workExecutor.execute(new Runnable() { // from class: io.rong.rtlog.upload.RtLogUploadManager.2
                @Override // java.lang.Runnable
                public void run() {
                    TimingUploadTaskScheduleCenter.getInstance().startTask();
                }
            });
        } else {
            RLog.d(TAG, "startTimingUploadTask - timingUploadCenter is null, may not init.");
        }
    }

    public void setIsBackgroundMode(final boolean isBackground) {
        this.workExecutor.execute(new Runnable() { // from class: io.rong.rtlog.upload.RtLogUploadManager.3
            @Override // java.lang.Runnable
            public void run() {
                if (!isBackground) {
                    RtLogUploadManager.this.lastInBackgroundTimeMillis = -1L;
                } else {
                    RtLogUploadManager.this.lastInBackgroundTimeMillis = System.currentTimeMillis();
                }
                if (TimingUploadTaskScheduleCenter.getInstance().isInit()) {
                    TimingUploadTaskScheduleCenter.getInstance().setToBackgroundTime(RtLogUploadManager.this.lastInBackgroundTimeMillis);
                }
            }
        });
    }

    public void updateTimingUploadConfig(final String configJson) {
        if (TimingUploadTaskScheduleCenter.getInstance().isInit()) {
            this.workExecutor.execute(new Runnable() { // from class: io.rong.rtlog.upload.RtLogUploadManager.4
                @Override // java.lang.Runnable
                public void run() {
                    TimingUploadTaskScheduleCenter.getInstance().updateTimingUploadConfig(configJson);
                }
            });
        } else {
            RLog.d(TAG, "updateConfig - timingUploadCenter is null, may not init.");
        }
    }

    private void createFullUploadTask(final Message message) {
        this.workExecutor.execute(new Runnable() { // from class: io.rong.rtlog.upload.RtLogUploadManager.5
            @Override // java.lang.Runnable
            public void run() {
                if ((message.getContent() instanceof LogCmdMessage) && RtLogUploadManager.FULL_UPLOAD_SENDER_USER_ID.equals(message.getSenderUserId())) {
                    LogCmdMessage logCmdMessage = (LogCmdMessage) message.getContent();
                    String platform = logCmdMessage.getPlatform();
                    String packageName = logCmdMessage.getPackageName();
                    if (platform == null || !platform.toLowerCase().contains(Constant.SDK_OS)) {
                        return;
                    }
                    if (TextUtils.isEmpty(packageName) || RtLogUploadManager.this.context.getPackageName().equalsIgnoreCase(packageName)) {
                        String uploadUrl = RtLogUploadManager.this.getUploadUrl(logCmdMessage.getUri());
                        RtLogUploadManager rtLogUploadManager = RtLogUploadManager.this;
                        rtLogUploadManager.addFullUploadTask(uploadUrl, NavigationCacheHelper.getUserId(rtLogUploadManager.context), logCmdMessage.getLogId(), logCmdMessage.getStartTime(), logCmdMessage.getEndTime(), logCmdMessage.getCloudControl());
                    }
                }
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void addFullUploadTask(String uri, String userId, String logId, long startTime, long endTime, boolean isCloudControl) {
        FullUploadTaskScheduleCenter fullUploadTaskScheduleCenter = this.fullUploadCenter;
        if (fullUploadTaskScheduleCenter != null) {
            fullUploadTaskScheduleCenter.addTask(uri, userId, logId, startTime, endTime, isCloudControl);
        } else {
            RLog.d(TAG, "addFullUploadTask - fullUploadCenter is null, may not init.");
        }
    }

    private String getUploadFileCacheDir() {
        Context context = this.context;
        if (context != null) {
            File externalCacheDir = FileUtils.getExternalCacheDir(context);
            if (externalCacheDir != null) {
                return externalCacheDir.getAbsolutePath();
            }
            File cacheDir = this.context.getCacheDir();
            if (cacheDir != null) {
                return cacheDir.getAbsolutePath();
            }
            return null;
        }
        RLog.d(TAG, "getUploadFileCacheDir - context is null, may not init.");
        return null;
    }

    private void uploadMsgContent(final Message message) {
        this.workExecutor.execute(new Runnable() { // from class: io.rong.rtlog.upload.RtLogUploadManager.6
            @Override // java.lang.Runnable
            public void run() throws InterruptedException {
                if ((message.getContent() instanceof QueryContentMessage) && RtLogUploadManager.FULL_UPLOAD_SENDER_USER_ID.equals(message.getSenderUserId())) {
                    QueryContentMessage queryContentMessage = (QueryContentMessage) message.getContent();
                    if (TextUtils.isEmpty(queryContentMessage.getMsgUids())) {
                        return;
                    }
                    String[] strArrSplit = queryContentMessage.getMsgUids().replace("；", l.b).split(l.b);
                    if (strArrSplit.length == 0) {
                        return;
                    }
                    NativeObject.Message[] messageByUIds = NativeClient.getInstance().getMessageByUIds(strArrSplit);
                    long lastedMessageTimestamp = RtLogUploadManager.this.getLastedMessageTimestamp();
                    RtLogUploadManager.this.fullUploadCenter.addUploadMsgContentTask(RtLogUploadManager.this.getUploadUrl(queryContentMessage.getUri()), NavigationCacheHelper.getUserId(RtLogUploadManager.this.context), queryContentMessage.getLogId(), strArrSplit, messageByUIds, lastedMessageTimestamp);
                }
            }
        });
    }

    public long getLastedMessageTimestamp() throws InterruptedException {
        Conversation.ConversationType[] conversationTypeArrValues = Conversation.ConversationType.values();
        int[] iArr = new int[conversationTypeArrValues.length];
        for (int i = 0; i < conversationTypeArrValues.length; i++) {
            iArr[i] = conversationTypeArrValues[i].getValue();
        }
        List<Conversation> conversationList = NativeClient.getInstance().getConversationList(iArr);
        long jMax = 0;
        if (!conversationList.isEmpty()) {
            Iterator<Conversation> it = conversationList.iterator();
            while (it.hasNext()) {
                jMax = Math.max(jMax, it.next().getSentTime());
            }
        }
        return jMax;
    }

    private void recordAndUploadMsgUids(final Message message) {
        this.workExecutor.execute(new Runnable() { // from class: io.rong.rtlog.upload.RtLogUploadManager.7
            @Override // java.lang.Runnable
            public void run() throws InterruptedException {
                if ((message.getContent() instanceof QueryUidMessage) && RtLogUploadManager.FULL_UPLOAD_SENDER_USER_ID.equals(message.getSenderUserId())) {
                    QueryUidMessage queryUidMessage = (QueryUidMessage) message.getContent();
                    ArrayList arrayList = new ArrayList();
                    RtLogUploadManager.this.getMessageUid(arrayList, queryUidMessage.getTargetId(), queryUidMessage.getConversationType(), queryUidMessage.getChannelId(), queryUidMessage.getStartTime(), queryUidMessage.getEndTime());
                    RtLogUploadManager.this.recordMsgUids(arrayList);
                    RtLogUploadManager.this.fullUploadCenter.addUploadMsgUidTask(RtLogUploadManager.this.getUploadUrl(queryUidMessage.getUri()), NavigationCacheHelper.getUserId(RtLogUploadManager.this.context), queryUidMessage.getLogId(), arrayList, RtLogUploadManager.this.getLastedMessageTimestamp());
                }
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public String getUploadUrl(String uploadUrl) {
        if (TextUtils.isEmpty(uploadUrl) || uploadUrl.toLowerCase().startsWith(a.s)) {
            return uploadUrl;
        }
        return String.format(NetUtils.isHttpsEnable() ? "https://%s/" : "http://%s/", uploadUrl);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void recordMsgUids(List<NativeObject.MsgUidInfo> infoList) {
        if (infoList == null || infoList.isEmpty()) {
            return;
        }
        int i = 0;
        while (i < infoList.size()) {
            NativeObject.MsgUidInfo msgUidInfo = infoList.get(i);
            i++;
            FwLog.write(-1, 0, FwLog.LogTag.L_QUERY_MSG_UID_S.getTag(), "serial|uids|count", i + "-" + infoList.size(), msgUidInfo.getMsgUid(), Integer.valueOf(msgUidInfo.getCount()));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void getMessageUid(List<NativeObject.MsgUidInfo> list, String targetId, int conversationType, String channelId, long startTime, long endTime) {
        NativeObject.MsgUidInfo messageUid = NativeClient.getInstance().getMessageUid(targetId, conversationType, channelId, startTime, endTime, 40);
        if (messageUid == null || messageUid.getCount() == 0) {
            return;
        }
        list.add(messageUid);
        if (messageUid.getCount() < 40 || messageUid.getTimestamp() >= endTime) {
            return;
        }
        getMessageUid(list, targetId, conversationType, channelId, messageUid.getTimestamp(), endTime);
    }

    public void reset() {
        this.isInit = false;
    }

    public boolean isInit() {
        return this.isInit;
    }

    public void addUploadFullLogTaskByCloud(List<LogCmdMessage> logCmdMessageList) {
        if (logCmdMessageList == null || logCmdMessageList.isEmpty()) {
            return;
        }
        for (LogCmdMessage logCmdMessage : logCmdMessageList) {
            if (logCmdMessage != null) {
                Message messageObtain = Message.obtain("", Conversation.ConversationType.PRIVATE, logCmdMessage);
                messageObtain.setSenderUserId(FULL_UPLOAD_SENDER_USER_ID);
                handleReceivedMessage(messageObtain);
            }
        }
    }

    public void addUploadMessageContentTaskByCloud(String uploadUrl, String logId, String[] uidArray, NativeObject.Message[] msgArray, long timestamp) {
        if (TextUtils.isEmpty(uploadUrl) || TextUtils.isEmpty(logId)) {
            RLog.i(TAG, "addUploadMessageContentTaskByCloud error uploadUrl=" + uploadUrl + ",logId=" + logId);
        } else {
            this.fullUploadCenter.addUploadMsgContentTask(uploadUrl, getUserId(), logId, uidArray, msgArray, timestamp, true);
        }
    }

    public void addUploadMessageUidTaskByCloud(String uploadUrl, String logId, List<NativeObject.MsgUidInfo> infoList, long timestamp) {
        if (TextUtils.isEmpty(uploadUrl) || TextUtils.isEmpty(logId)) {
            RLog.i(TAG, "addUploadMessageUidTaskByCloud error uploadUrl=" + uploadUrl + ",logId=" + logId);
        } else {
            this.fullUploadCenter.addUploadMsgUidTask(uploadUrl, getUserId(), logId, infoList, timestamp, true);
        }
    }

    private String getUserId() {
        String userId = NavigationCacheHelper.getUserId(this.context);
        return TextUtils.isEmpty(userId) ? "" : userId;
    }
}
