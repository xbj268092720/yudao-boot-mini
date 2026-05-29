package com.dtf.face.request;

import android.text.TextUtils;
import android.util.Pair;
import com.dtf.face.ToygerConfig;
import com.dtf.face.ToygerConst;
import com.dtf.face.config.OSSConfig;
import com.dtf.face.log.RecordConst;
import com.dtf.face.log.RecordService;
import com.dtf.face.network.APICallback;
import com.dtf.face.network.BizRequestProxy;
import com.dtf.face.network.callback.ZimValidateCallback;
import com.dtf.face.network.upload.FileUploadManager;
import com.dtf.face.thread.ThreadControl;
import io.rong.imlib.stats.StatsDataManager;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.CopyOnWriteArrayList;

/* loaded from: classes.dex */
public class VerifyTask {
    public static final int PRI_DOC = 2;
    public static final int PRI_FACE = -1;
    private static volatile List<VerifyTask> S_VERIFY_TASKS = new CopyOnWriteArrayList();
    private static final String TAG = "VerifyTask";
    private Runnable packRequestRunnable;
    public VerifyContent verifyContent;
    private Map<String, Object> verifyParams;
    private int priority = -1;
    private List<ZimValidateCallback> callbacks = new CopyOnWriteArrayList();
    private VerifyCallBack verifyCallback = new VerifyCallBack() { // from class: com.dtf.face.request.VerifyTask.3
        @Override // com.dtf.face.request.VerifyTask.VerifyCallBack
        public boolean onContentUploadFailed(VerifyTask verifyTask, List<Pair<Integer, String>> list) {
            boolean zOnContentUploadFailed = false;
            for (ZimValidateCallback zimValidateCallback : VerifyTask.this.callbacks) {
                if (zimValidateCallback instanceof VerifyCallBack) {
                    zOnContentUploadFailed = ((VerifyCallBack) zimValidateCallback).onContentUploadFailed(VerifyTask.this, list);
                }
            }
            return zOnContentUploadFailed;
        }

        @Override // com.dtf.face.request.VerifyTask.VerifyCallBack
        public void onContentUploadSuccess() {
            for (ZimValidateCallback zimValidateCallback : VerifyTask.this.callbacks) {
                if (zimValidateCallback instanceof VerifyCallBack) {
                    ((VerifyCallBack) zimValidateCallback).onContentUploadSuccess();
                }
            }
        }

        @Override // com.dtf.face.network.callback.ZimValidateCallback
        public void onError(String str, String str2) {
            Iterator it = VerifyTask.this.callbacks.iterator();
            while (it.hasNext()) {
                ((ZimValidateCallback) it.next()).onError(str, str2);
            }
        }

        @Override // com.dtf.face.request.VerifyTask.VerifyCallBack
        public boolean onExtraContentUploadFailed() {
            boolean zOnExtraContentUploadFailed = false;
            for (ZimValidateCallback zimValidateCallback : VerifyTask.this.callbacks) {
                if (zimValidateCallback instanceof VerifyCallBack) {
                    zOnExtraContentUploadFailed = ((VerifyCallBack) zimValidateCallback).onExtraContentUploadFailed();
                }
            }
            return zOnExtraContentUploadFailed;
        }

        @Override // com.dtf.face.request.VerifyTask.VerifyCallBack
        public void onExtraContentUploadSuccess() {
            for (ZimValidateCallback zimValidateCallback : VerifyTask.this.callbacks) {
                if (zimValidateCallback instanceof VerifyCallBack) {
                    ((VerifyCallBack) zimValidateCallback).onExtraContentUploadSuccess();
                }
            }
        }

        @Override // com.dtf.face.network.callback.ZimValidateCallback
        public void onNextVerify(int i, String str) {
            Iterator it = VerifyTask.this.callbacks.iterator();
            while (it.hasNext()) {
                ((ZimValidateCallback) it.next()).onNextVerify(i, str);
            }
        }

        @Override // com.dtf.face.network.callback.ZimValidateCallback
        public void onServerError(String str, String str2) {
            Iterator it = VerifyTask.this.callbacks.iterator();
            while (it.hasNext()) {
                ((ZimValidateCallback) it.next()).onServerError(str, str2);
            }
        }

        @Override // com.dtf.face.network.callback.ZimValidateCallback
        public void onSuccess() {
            Iterator it = VerifyTask.this.callbacks.iterator();
            while (it.hasNext()) {
                ((ZimValidateCallback) it.next()).onSuccess();
            }
        }

        @Override // com.dtf.face.network.callback.ZimValidateCallback
        public void onValidateFail(String str, String str2, String str3) {
            Iterator it = VerifyTask.this.callbacks.iterator();
            while (it.hasNext()) {
                ((ZimValidateCallback) it.next()).onValidateFail(str, str2, str3);
            }
        }
    };

    public static abstract class VerifyCallBack implements ZimValidateCallback {
        public boolean onContentUploadFailed(VerifyTask verifyTask, List<Pair<Integer, String>> list) {
            return false;
        }

        public void onContentUploadSuccess() {
        }

        public boolean onExtraContentUploadFailed() {
            return false;
        }

        public void onExtraContentUploadSuccess() {
        }
    }

    public static void addTask(VerifyTask verifyTask) {
        if (verifyTask == null) {
            return;
        }
        S_VERIFY_TASKS.add(verifyTask);
        if (S_VERIFY_TASKS.size() > 1) {
            Collections.sort(S_VERIFY_TASKS, new Comparator<VerifyTask>() { // from class: com.dtf.face.request.VerifyTask.1
                @Override // java.util.Comparator
                public int compare(VerifyTask verifyTask2, VerifyTask verifyTask3) {
                    return verifyTask3.getPriority() - verifyTask2.getPriority();
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public String getOSSErrorCode(int i) {
        return i == 0 ? ToygerConst.ZcodeConstants.ZCODE_FACE_IMAGE_ERROR : i == 2 ? ToygerConst.ZcodeConstants.ZCODE_NET_UPLOAD_PHOTINUS_VIDEO_ERROR : i == 1 ? ToygerConst.ZcodeConstants.ZCODE_NET_UPLOAD_PHOTINUS_META_ERROR : i == 5 ? ToygerConst.ZcodeConstants.ZCODE_NET_UPLOAD_VERIFY_VIDEO_ERROR : i == 6 ? ToygerConst.ZcodeConstants.ZCODE_NET_UPLOAD_VERIFY_AUDIO_ERROR : ToygerConst.ZcodeConstants.ZCODE_NETWORK_ERROR;
    }

    public static void release() {
        if (S_VERIFY_TASKS.size() > 0) {
            RecordService.getInstance().recordEvent(2, TAG, "leftTask", String.valueOf(S_VERIFY_TASKS.size()));
        }
        S_VERIFY_TASKS.clear();
    }

    public static boolean requestAll(final VerifyCallBack verifyCallBack) {
        if (S_VERIFY_TASKS.size() <= 0) {
            return false;
        }
        VerifyTask verifyTaskRemove = S_VERIFY_TASKS.remove(0);
        verifyTaskRemove.addCallBack(new VerifyCallBack() { // from class: com.dtf.face.request.VerifyTask.2
            @Override // com.dtf.face.request.VerifyTask.VerifyCallBack
            public boolean onContentUploadFailed(VerifyTask verifyTask, List<Pair<Integer, String>> list) {
                RecordService.getInstance().recordEvent(2, VerifyTask.TAG, "status", "onContentUploadFailed", "leftTask", String.valueOf(VerifyTask.S_VERIFY_TASKS.size()));
                VerifyCallBack verifyCallBack2 = verifyCallBack;
                return verifyCallBack2 != null ? verifyCallBack2.onContentUploadFailed(verifyTask, list) : super.onContentUploadFailed(verifyTask, list);
            }

            @Override // com.dtf.face.request.VerifyTask.VerifyCallBack
            public void onContentUploadSuccess() {
                RecordService.getInstance().recordEvent(2, VerifyTask.TAG, "status", "onContentUploadSuccess", "leftTask", String.valueOf(VerifyTask.S_VERIFY_TASKS.size()));
                VerifyCallBack verifyCallBack2 = verifyCallBack;
                if (verifyCallBack2 != null) {
                    verifyCallBack2.onExtraContentUploadSuccess();
                }
                super.onContentUploadSuccess();
            }

            @Override // com.dtf.face.network.callback.ZimValidateCallback
            public void onError(String str, String str2) {
                RecordService.getInstance().recordEvent(2, VerifyTask.TAG, "status", "onError", "leftTask", String.valueOf(VerifyTask.S_VERIFY_TASKS.size()));
                VerifyCallBack verifyCallBack2 = verifyCallBack;
                if (verifyCallBack2 != null) {
                    verifyCallBack2.onError(str, str2);
                }
                VerifyTask.release();
            }

            @Override // com.dtf.face.request.VerifyTask.VerifyCallBack
            public boolean onExtraContentUploadFailed() {
                RecordService.getInstance().recordEvent(2, VerifyTask.TAG, "status", "onExtraContentUploadFailed", "leftTask", String.valueOf(VerifyTask.S_VERIFY_TASKS.size()));
                VerifyCallBack verifyCallBack2 = verifyCallBack;
                return verifyCallBack2 != null ? verifyCallBack2.onExtraContentUploadFailed() : super.onExtraContentUploadFailed();
            }

            @Override // com.dtf.face.request.VerifyTask.VerifyCallBack
            public void onExtraContentUploadSuccess() {
                RecordService.getInstance().recordEvent(2, VerifyTask.TAG, "status", "onExtraContentUploadSuccess", "leftTask", String.valueOf(VerifyTask.S_VERIFY_TASKS.size()));
                VerifyCallBack verifyCallBack2 = verifyCallBack;
                if (verifyCallBack2 != null) {
                    verifyCallBack2.onExtraContentUploadSuccess();
                }
                super.onExtraContentUploadSuccess();
            }

            @Override // com.dtf.face.network.callback.ZimValidateCallback
            public void onNextVerify(int i, String str) {
                RecordService.getInstance().recordEvent(2, VerifyTask.TAG, "status", "onNextVerify", "leftTask", String.valueOf(VerifyTask.S_VERIFY_TASKS.size()));
                VerifyCallBack verifyCallBack2 = verifyCallBack;
                if (verifyCallBack2 != null) {
                    verifyCallBack2.onNextVerify(i, str);
                }
                VerifyTask.release();
            }

            @Override // com.dtf.face.network.callback.ZimValidateCallback
            public void onServerError(String str, String str2) {
                RecordService.getInstance().recordEvent(2, VerifyTask.TAG, "status", "onServerError", "leftTask", String.valueOf(VerifyTask.S_VERIFY_TASKS.size()));
                VerifyCallBack verifyCallBack2 = verifyCallBack;
                if (verifyCallBack2 != null) {
                    verifyCallBack2.onServerError(str, str2);
                }
                VerifyTask.release();
            }

            @Override // com.dtf.face.network.callback.ZimValidateCallback
            public void onSuccess() {
                RecordService.getInstance().recordEvent(2, VerifyTask.TAG, "status", "onSuccess", "leftTask", String.valueOf(VerifyTask.S_VERIFY_TASKS.size()));
                if (VerifyTask.S_VERIFY_TASKS.size() > 0) {
                    VerifyTask.requestAll(verifyCallBack);
                    return;
                }
                VerifyCallBack verifyCallBack2 = verifyCallBack;
                if (verifyCallBack2 != null) {
                    verifyCallBack2.onSuccess();
                }
                VerifyTask.release();
            }

            @Override // com.dtf.face.network.callback.ZimValidateCallback
            public void onValidateFail(String str, String str2, String str3) {
                RecordService.getInstance().recordEvent(2, VerifyTask.TAG, "status", "onValidateFail", "leftTask", String.valueOf(VerifyTask.S_VERIFY_TASKS.size()));
                VerifyCallBack verifyCallBack2 = verifyCallBack;
                if (verifyCallBack2 != null) {
                    verifyCallBack2.onValidateFail(str, str2, str3);
                }
                VerifyTask.release();
            }
        });
        verifyTaskRemove.request();
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void uploadOSSContent() {
        if (this.verifyContent == null) {
            RecordService.getInstance().recordEvent(2, TAG, RecordConst.LOG_ERR_MSG, "uploadOSSContentNull");
            return;
        }
        FileUploadManager.getInstance().release();
        if (this.verifyContent.getUploadContents() != null && this.verifyContent.getUploadContents().size() > 0) {
            Iterator<FileUploadManager.FileItem> it = this.verifyContent.getUploadContents().iterator();
            while (it.hasNext()) {
                FileUploadManager.getInstance().addUploadFile(it.next());
            }
        }
        if (this.verifyContent.isUploadExtraSameTime() && this.verifyContent.getExtraContents() != null && this.verifyContent.getExtraContents().size() > 0) {
            Iterator<FileUploadManager.FileItem> it2 = this.verifyContent.getExtraContents().iterator();
            while (it2.hasNext()) {
                FileUploadManager.getInstance().addUploadFile(it2.next());
            }
        }
        FileUploadManager.getInstance().startUploadFiles(new FileUploadManager.IUploadListener() { // from class: com.dtf.face.request.VerifyTask.5
            private String lastErrCode = ToygerConst.ZcodeConstants.ZCODE_FACE_IMAGE_ERROR;
            private List<Pair<Integer, String>> ossErrorFileNames = new ArrayList();
            private Set<String> errCodes = new HashSet();

            @Override // com.dtf.face.network.upload.FileUploadManager.IUploadListener
            public void onErrorMessage(String[] strArr) {
                if (strArr != null) {
                    RecordService.getInstance().recordEvent(2, "uploadFilesError", strArr);
                }
            }

            @Override // com.dtf.face.network.upload.FileUploadManager.IUploadListener
            public void onFinish(int i, int i2, String str, String[] strArr) {
                if (strArr != null) {
                    RecordService.getInstance().recordEvent(2, "uploadFilesForValidate", strArr);
                }
                if (TextUtils.isEmpty(str)) {
                    str = ToygerConfig.getInstance().getMainBucketName();
                }
                ToygerConfig.getInstance().setFinalBucket(str);
                if (i == i2) {
                    RecordService.getInstance().recordEvent(2, "ossUploadFileSuccess", StatsDataManager.COUNT, "" + i2);
                    VerifyTask.this.verifyCallback.onContentUploadSuccess();
                    VerifyTask.this.verifyContent.getValidateParams().setOssError(false);
                    if (VerifyTask.this.verifyParams != null) {
                        VerifyTask.this.verifyParams.put("ossErrorRetry", Boolean.FALSE);
                    }
                } else {
                    RecordService.getInstance().recordEvent(2, "ossUploadFileFailed", StatsDataManager.COUNT, "" + i2, "code", this.errCodes.toString());
                    if (VerifyTask.this.verifyCallback.onContentUploadFailed(VerifyTask.this, this.ossErrorFileNames)) {
                        VerifyTask.this.verifyCallback.onError(this.lastErrCode, null);
                        return;
                    } else if (this.errCodes.contains(ToygerConst.ZcodeConstants.ZCODE_FACE_IMAGE_ERROR)) {
                        VerifyTask.this.verifyContent.getValidateParams().setOssError(true);
                        if (VerifyTask.this.verifyParams != null) {
                            VerifyTask.this.verifyParams.put("ossErrorRetry", Boolean.TRUE);
                        }
                    }
                }
                VerifyTask.this.verifyServer();
            }

            @Override // com.dtf.face.network.upload.FileUploadManager.IUploadListener
            public boolean onUploadError(int i, String str, String str2, String str3) {
                this.lastErrCode = VerifyTask.this.getOSSErrorCode(i);
                this.ossErrorFileNames.add(new Pair<>(Integer.valueOf(i), "/" + str + "/" + str2));
                OSSConfig dtOssConfig = ToygerConfig.getInstance().getDtOssConfig();
                if (str2 == null || dtOssConfig == null || TextUtils.isEmpty(dtOssConfig.chameleonFileNamePrefix) || !str2.startsWith(dtOssConfig.chameleonFileNamePrefix)) {
                    this.errCodes.add(this.lastErrCode);
                } else {
                    this.lastErrCode = ToygerConst.ZcodeConstants.ZCODE_CHAMELEON_IMAGE_ERROR;
                    this.errCodes.add(ToygerConst.ZcodeConstants.ZCODE_CHAMELEON_IMAGE_ERROR);
                }
                RecordService.getInstance().recordEvent(4, "ossUploadFileError", "idx", "" + i, "fileName", str2, RecordConst.LOG_ERR_MSG, str3, RecordConst.LOG_ERR_CODE, this.lastErrCode);
                if (!"InvalidAccessKeyId".equalsIgnoreCase(str3)) {
                    return false;
                }
                VerifyTask.this.verifyCallback.onError(ToygerConst.ZcodeConstants.ZCODE_OSS_TOKEN_INVALID, str3);
                return true;
            }

            @Override // com.dtf.face.network.upload.FileUploadManager.IUploadListener
            public boolean onUploadSuccess(int i, String str, String str2) {
                return false;
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void verifyServer() {
        if (this.verifyParams == null) {
            RecordService.getInstance().recordEvent(2, TAG, "msg", "verifyNull");
            this.verifyCallback.onError(ToygerConst.ZcodeConstants.ZCODE_NET_VERIFY_ERROR, null);
            return;
        }
        Runnable runnable = this.packRequestRunnable;
        if (runnable != null) {
            runnable.run();
        }
        BizRequestProxy bizRequestProxy = BizRequestProxy.getInstance();
        Map<String, Object> map = this.verifyParams;
        bizRequestProxy.zimValidate(map, (APICallback) map.get("callback"));
    }

    public VerifyTask addCallBack(ZimValidateCallback zimValidateCallback) {
        this.callbacks.add(zimValidateCallback);
        return this;
    }

    public Runnable getPackRequestRunnable() {
        return this.packRequestRunnable;
    }

    public int getPriority() {
        return this.priority;
    }

    public Map<String, Object> getVerifyParams() {
        return this.verifyParams;
    }

    public void request() {
        VerifyContent verifyContent = this.verifyContent;
        if (verifyContent == null || verifyContent.getUploadContents() == null || this.verifyContent.getUploadContents().size() <= 0) {
            verifyServer();
        } else {
            ThreadControl.runOnSingleThread(new Runnable() { // from class: com.dtf.face.request.VerifyTask.4
                @Override // java.lang.Runnable
                public void run() {
                    VerifyTask.this.uploadOSSContent();
                }
            });
        }
    }

    public VerifyTask setPackRequestRunnable(Runnable runnable) {
        this.packRequestRunnable = runnable;
        return this;
    }

    public void setPriority(int i) {
        this.priority = i;
    }

    public VerifyTask setVerifyContent(VerifyContent verifyContent) {
        this.verifyContent = verifyContent;
        return this;
    }

    public VerifyTask setVerifyParams(Map<String, Object> map) {
        this.verifyParams = map;
        try {
            if (map.containsKey("zimValidateCallback")) {
                addCallBack((ZimValidateCallback) map.remove("zimValidateCallback"));
            }
        } catch (Throwable th) {
            RecordService.getInstance().recordException(th);
        }
        map.put("zimValidateCallback", this.verifyCallback);
        return this;
    }

    public void uploadOSSExtraContent() {
        if (this.verifyContent == null) {
            return;
        }
        FileUploadManager.getInstance().release();
        if (this.verifyContent.getExtraContents() != null && this.verifyContent.getExtraContents().size() > 0) {
            Iterator<FileUploadManager.FileItem> it = this.verifyContent.getExtraContents().iterator();
            while (it.hasNext()) {
                FileUploadManager.getInstance().addUploadFile(it.next());
            }
        }
        FileUploadManager.getInstance().startUploadFiles(new FileUploadManager.IUploadListener() { // from class: com.dtf.face.request.VerifyTask.6
            private String errCode = ToygerConst.ZcodeConstants.ZCODE_FACE_IMAGE_ERROR;

            @Override // com.dtf.face.network.upload.FileUploadManager.IUploadListener
            public void onErrorMessage(String[] strArr) {
                if (strArr != null) {
                    RecordService.getInstance().recordEvent(2, "uploadFilesError", strArr);
                }
            }

            @Override // com.dtf.face.network.upload.FileUploadManager.IUploadListener
            public void onFinish(int i, int i2, String str, String[] strArr) {
                if (i == i2) {
                    RecordService.getInstance().recordEvent(2, "ossUploadFileSuccess", StatsDataManager.COUNT, "" + i2);
                    VerifyTask.this.verifyCallback.onExtraContentUploadSuccess();
                } else {
                    RecordService.getInstance().recordEvent(2, "ossUploadFileFailed", StatsDataManager.COUNT, "" + i2, "code", this.errCode);
                    VerifyTask.this.verifyCallback.onExtraContentUploadFailed();
                }
            }

            @Override // com.dtf.face.network.upload.FileUploadManager.IUploadListener
            public boolean onUploadError(int i, String str, String str2, String str3) {
                this.errCode = VerifyTask.this.getOSSErrorCode(i);
                RecordService.getInstance().recordEvent(4, "ossUploadFileError", "idx", "" + i, "fileName", str2, RecordConst.LOG_ERR_MSG, str3, RecordConst.LOG_ERR_CODE, this.errCode);
                return false;
            }

            @Override // com.dtf.face.network.upload.FileUploadManager.IUploadListener
            public boolean onUploadSuccess(int i, String str, String str2) {
                return false;
            }
        });
    }
}
