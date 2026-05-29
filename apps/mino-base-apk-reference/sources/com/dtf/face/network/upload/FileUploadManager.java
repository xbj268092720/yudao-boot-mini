package com.dtf.face.network.upload;

import android.text.TextUtils;
import com.alipay.sdk.m.y.o;
import com.dtf.face.config.OSSConfig;
import com.dtf.face.log.RecordConst;
import com.dtf.face.network.APICallback;
import com.dtf.face.network.BizRequestProxy;
import com.dtf.face.thread.ThreadControl;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.atomic.AtomicInteger;

/* loaded from: classes.dex */
public class FileUploadManager {
    private static final int UPLOAD_TYPE_DT = 0;
    private static final int UPLOAD_TYPE_OPTIONAL = 2;
    private static final int UPLOAD_TYPE_REQUIRED = 1;
    private static FileUploadManager s_Instance = new FileUploadManager();
    private ArrayList<FileItem> uploadItems = new ArrayList<>();
    private ArrayList<FileItem> dtUploadItems = new ArrayList<>();
    private ArrayList<FileItem> optionalUploadItems = new ArrayList<>();
    private ArrayList<FileItem> requiredUploadItems = new ArrayList<>();
    private AtomicInteger availableIndex = new AtomicInteger(1000);
    private final Object fileLock = new Object();
    private int totalSuccess = 0;
    private List<String> failedRequiredFiles = new ArrayList();
    private List<String> failedOptionalFiles = new ArrayList();
    private boolean useBackup = false;
    public IGroupUploadListener iGroupUploadListener = new IGroupUploadListener() { // from class: com.dtf.face.network.upload.FileUploadManager.1
        @Override // com.dtf.face.network.upload.FileUploadManager.IGroupUploadListener
        public void onFinish(int i, int i2, int i3, IUploadListener iUploadListener) {
            if (i == 0) {
                FileUploadManager fileUploadManager = FileUploadManager.this;
                fileUploadManager.uploadGroupItems(1, fileUploadManager.iGroupUploadListener, iUploadListener);
                return;
            }
            if (i != 1) {
                FileUploadManager.this.exitAndCallBack(iUploadListener, "");
                return;
            }
            if (i2 == i3) {
                FileUploadManager fileUploadManager2 = FileUploadManager.this;
                fileUploadManager2.uploadGroupItems(2, fileUploadManager2.iGroupUploadListener, iUploadListener);
                return;
            }
            if (FileUploadManager.this.useBackup) {
                FileUploadManager fileUploadManager3 = FileUploadManager.this;
                fileUploadManager3.uploadGroupItems(2, fileUploadManager3.iGroupUploadListener, iUploadListener);
            } else if (FileUploadManager.this.replaceOssConfigWithBackup()) {
                FileUploadManager fileUploadManager4 = FileUploadManager.this;
                fileUploadManager4.uploadGroupItems(1, fileUploadManager4.iGroupUploadListener, iUploadListener);
            } else {
                iUploadListener.onErrorMessage(new String[]{RecordConst.LOG_ERR_MSG, "backup config is null"});
                FileUploadManager fileUploadManager5 = FileUploadManager.this;
                fileUploadManager5.uploadGroupItems(2, fileUploadManager5.iGroupUploadListener, iUploadListener);
            }
        }
    };

    public static class FileItem {
        public String bucketName;
        public byte[] fileContent;
        public int fileIdx;
        public String fileName;
        public boolean isRequired;
        public OSSConfig ossConfig;

        public FileItem(int i, String str, String str2, byte[] bArr, OSSConfig oSSConfig, boolean z) {
            this.fileIdx = i;
            this.bucketName = str;
            this.fileName = str2;
            this.fileContent = bArr;
            this.ossConfig = oSSConfig;
            this.isRequired = z;
        }
    }

    public interface IGroupUploadListener {
        void onFinish(int i, int i2, int i3, IUploadListener iUploadListener);
    }

    public interface IUploadListener {
        void onErrorMessage(String[] strArr);

        void onFinish(int i, int i2, String str, String[] strArr);

        boolean onUploadError(int i, String str, String str2, String str3);

        boolean onUploadSuccess(int i, String str, String str2);
    }

    public static FileUploadManager getInstance() {
        return s_Instance;
    }

    private void startUpload(final ArrayList<FileItem> arrayList, final IUploadListener iUploadListener) {
        synchronized (this.fileLock) {
            ThreadControl.runOnMultiThread(new Runnable() { // from class: com.dtf.face.network.upload.FileUploadManager.3
                @Override // java.lang.Runnable
                public void run() {
                    boolean zOnUploadError = false;
                    OSSConfig oSSConfig = ((FileItem) arrayList.get(0)).ossConfig;
                    final Object obj = new Object();
                    final HashMap map = new HashMap();
                    Iterator it = arrayList.iterator();
                    int i = 0;
                    while (it.hasNext()) {
                        FileItem fileItem = (FileItem) it.next();
                        map.clear();
                        map.put(o.c, Boolean.FALSE);
                        HashMap map2 = new HashMap();
                        map2.put("fileName", fileItem.fileName);
                        map2.put("fileContent", fileItem.fileContent);
                        map2.put("ossConfig", oSSConfig);
                        map2.put("callback", new APICallback<Map<String, Object>>() { // from class: com.dtf.face.network.upload.FileUploadManager.3.1
                            public void notifyContinue() {
                                synchronized (obj) {
                                    try {
                                        obj.notifyAll();
                                    } catch (Throwable unused) {
                                    }
                                }
                            }

                            @Override // com.dtf.face.network.APICallback
                            public void onError(String str, String str2, String str3) {
                                map.put(o.c, Boolean.FALSE);
                                if (!TextUtils.isEmpty(str2)) {
                                    map.put("msg", str2);
                                }
                                notifyContinue();
                            }

                            @Override // com.dtf.face.network.APICallback
                            public void onSuccess(Map<String, Object> map3) {
                                map.put(o.c, Boolean.TRUE);
                                notifyContinue();
                            }
                        });
                        BizRequestProxy.getInstance().zimFileUpload(map2, (APICallback) map2.get("callback"));
                        synchronized (obj) {
                            if (map.size() == 0) {
                                try {
                                    obj.wait(20000L);
                                } catch (Throwable unused) {
                                }
                            }
                        }
                        Object obj2 = map.get(o.c);
                        if (obj2 != null && (obj2 instanceof Boolean) && ((Boolean) obj2).booleanValue()) {
                            i++;
                            IUploadListener iUploadListener2 = iUploadListener;
                            if (iUploadListener2 != null) {
                                zOnUploadError = iUploadListener2.onUploadSuccess(fileItem.fileIdx, fileItem.bucketName, fileItem.fileName);
                            }
                        } else {
                            IUploadListener iUploadListener3 = iUploadListener;
                            if (iUploadListener3 != null) {
                                zOnUploadError = iUploadListener3.onUploadError(fileItem.fileIdx, fileItem.bucketName, fileItem.fileName, (String) map.get("msg"));
                            }
                        }
                    }
                    IUploadListener iUploadListener4 = iUploadListener;
                    if (iUploadListener4 == null || zOnUploadError) {
                        return;
                    }
                    iUploadListener4.onFinish(arrayList.size(), i, oSSConfig.BucketName, null);
                }
            });
        }
    }

    public void addUploadFile(int i, String str, String str2, byte[] bArr, OSSConfig oSSConfig, boolean z) {
        synchronized (this.fileLock) {
            this.uploadItems.add(new FileItem(i, str, str2, bArr, oSSConfig, z));
        }
        if (i > this.availableIndex.get()) {
            this.availableIndex.set(i + 1);
        }
    }

    public void exitAndCallBack(IUploadListener iUploadListener, String str) {
        String[] strArr = new String[10];
        strArr[0] = "optionalsCount";
        strArr[1] = String.valueOf(this.optionalUploadItems.size());
        strArr[2] = "requiredsCount";
        strArr[3] = String.valueOf(this.requiredUploadItems.size());
        strArr[4] = "failedRequiredFiles";
        strArr[5] = this.failedRequiredFiles.size() == 0 ? "null" : this.failedRequiredFiles.toString();
        strArr[6] = "failedOptionalFiles";
        strArr[7] = this.failedOptionalFiles.size() != 0 ? this.failedOptionalFiles.toString() : "null";
        strArr[8] = "useBackup";
        strArr[9] = this.useBackup ? "YES" : "NO";
        iUploadListener.onFinish(this.uploadItems.size(), this.totalSuccess, str, strArr);
    }

    public int generateUsableIndex() {
        return this.availableIndex.incrementAndGet();
    }

    public String getUploadFileName(int i) {
        synchronized (this.fileLock) {
            Iterator<FileItem> it = this.uploadItems.iterator();
            while (it.hasNext()) {
                FileItem next = it.next();
                if (next.fileIdx == i) {
                    return next.fileName;
                }
            }
            return "";
        }
    }

    public ArrayList<FileItem> getUploadItems() {
        return this.uploadItems;
    }

    public void init() {
        synchronized (this.fileLock) {
            this.uploadItems = new ArrayList<>();
            this.dtUploadItems = new ArrayList<>();
            this.requiredUploadItems = new ArrayList<>();
            this.optionalUploadItems = new ArrayList<>();
        }
    }

    public void release() {
        init();
    }

    public boolean replaceOssConfigWithBackup() {
        String str;
        String str2;
        if (this.requiredUploadItems.size() <= 0 || this.requiredUploadItems.get(0).ossConfig == null) {
            str = "";
            str2 = "";
        } else {
            str = this.requiredUploadItems.get(0).ossConfig.backupBucketName;
            str2 = this.requiredUploadItems.get(0).ossConfig.backupOssEndPoint;
        }
        if (TextUtils.isEmpty(str) || TextUtils.isEmpty(str2)) {
            return false;
        }
        if (this.requiredUploadItems.size() > 0 && this.requiredUploadItems.get(0).ossConfig != null) {
            this.requiredUploadItems.get(0).ossConfig.BucketName = str;
            this.requiredUploadItems.get(0).ossConfig.OssEndPoint = str2;
        }
        if (this.optionalUploadItems.size() > 0 && this.optionalUploadItems.get(0).ossConfig != null) {
            this.optionalUploadItems.get(0).ossConfig.BucketName = str;
            this.optionalUploadItems.get(0).ossConfig.OssEndPoint = str2;
        }
        this.useBackup = true;
        return true;
    }

    public void startUploadFiles(IUploadListener iUploadListener) {
        String str;
        this.totalSuccess = 0;
        this.useBackup = false;
        Iterator<FileItem> it = this.uploadItems.iterator();
        while (it.hasNext()) {
            FileItem next = it.next();
            OSSConfig oSSConfig = next.ossConfig;
            String str2 = next.fileName;
            if (str2 != null && (str = oSSConfig.chameleonFileNamePrefix) != null && str2.startsWith(str)) {
                this.dtUploadItems.add(next);
            } else if (next.isRequired) {
                this.requiredUploadItems.add(next);
            } else {
                this.optionalUploadItems.add(next);
            }
        }
        uploadGroupItems(0, this.iGroupUploadListener, iUploadListener);
    }

    public void uploadGroupItems(final int i, final IGroupUploadListener iGroupUploadListener, final IUploadListener iUploadListener) {
        ArrayList<FileItem> arrayList = this.optionalUploadItems;
        if (i == 0) {
            arrayList = this.dtUploadItems;
        } else if (i == 1) {
            arrayList = this.requiredUploadItems;
            this.failedRequiredFiles.clear();
        } else {
            this.failedOptionalFiles.clear();
        }
        if (arrayList == null || arrayList.size() == 0) {
            iGroupUploadListener.onFinish(i, 0, 0, iUploadListener);
        } else {
            startUpload(arrayList, new IUploadListener() { // from class: com.dtf.face.network.upload.FileUploadManager.2
                @Override // com.dtf.face.network.upload.FileUploadManager.IUploadListener
                public void onErrorMessage(String[] strArr) {
                }

                @Override // com.dtf.face.network.upload.FileUploadManager.IUploadListener
                public void onFinish(int i2, int i3, String str, String[] strArr) {
                    int i4 = i;
                    if (i4 == 2) {
                        FileUploadManager.this.totalSuccess += i3;
                        FileUploadManager.this.exitAndCallBack(iUploadListener, str);
                    } else {
                        if (i4 == 1) {
                            if (i2 == i3) {
                                FileUploadManager.this.totalSuccess += i3;
                            }
                            iGroupUploadListener.onFinish(i, i3, i2, iUploadListener);
                            return;
                        }
                        if (i4 == 0) {
                            FileUploadManager.this.totalSuccess += i3;
                            iGroupUploadListener.onFinish(i, i2, i3, iUploadListener);
                        }
                    }
                }

                @Override // com.dtf.face.network.upload.FileUploadManager.IUploadListener
                public boolean onUploadError(int i2, String str, String str2, String str3) {
                    int i3 = i;
                    if (i3 == 2) {
                        iUploadListener.onUploadError(i2, str, str2, str3);
                        FileUploadManager.this.failedOptionalFiles.add(str2);
                        return false;
                    }
                    if (i3 != 1) {
                        return false;
                    }
                    FileUploadManager.this.failedRequiredFiles.add(str2);
                    return false;
                }

                @Override // com.dtf.face.network.upload.FileUploadManager.IUploadListener
                public boolean onUploadSuccess(int i2, String str, String str2) {
                    if (i != 2) {
                        return false;
                    }
                    iUploadListener.onUploadSuccess(i2, str, str2);
                    return false;
                }
            });
        }
    }

    public void addUploadFile(FileItem fileItem) {
        if (fileItem == null) {
            return;
        }
        synchronized (this.fileLock) {
            this.uploadItems.add(fileItem);
        }
        if (fileItem.fileIdx > this.availableIndex.get()) {
            this.availableIndex.set(fileItem.fileIdx + 1);
        }
    }
}
