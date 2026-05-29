package io.rong.rtlog.upload;

import android.text.TextUtils;
import io.rong.common.fwlog.FwLog;
import io.rong.common.rlog.RLog;
import io.rong.rtlog.RtFullListener;
import io.rong.rtslog.RtsLogConst;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Objects;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;

/* loaded from: classes3.dex */
class FullUploadLogTask extends PassiveUploadLogTask {
    private static final String TAG = "FullUploadLogTask";
    private long endTime;
    private String logCacheDir;
    private long startTime;

    @Override // io.rong.rtlog.upload.UploadLogTask
    protected void onUploadResponse(String response) {
    }

    public FullUploadLogTask(String version, String deviceId, String appKey, String url, String userId, String logId, long startTime, long endTime, String logCacheDir, boolean isCloudControl) {
        super(version, deviceId, appKey, url, userId, logId);
        this.startTime = startTime;
        this.endTime = endTime;
        this.logCacheDir = logCacheDir;
        this.isCloudControl = isCloudControl;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public File createNewLogFile() {
        File file = new File(this.logCacheDir, "f_" + System.currentTimeMillis() + "_log_cache");
        if (!((File) Objects.requireNonNull(file.getParentFile())).exists() && !file.getParentFile().mkdirs()) {
            RLog.d(TAG, "createNewLogFile mkdirs return false");
        }
        return file;
    }

    @Override // io.rong.rtlog.upload.PassiveUploadLogTask
    protected ArrayList<String> getLogFiles() throws IOException {
        int i;
        int i2;
        FileOutputStream fileOutputStream;
        final ArrayList<String> arrayList = new ArrayList<>();
        final CountDownLatch countDownLatch = new CountDownLatch(1);
        if (this.logCacheDir == null) {
            return null;
        }
        final AtomicReference atomicReference = new AtomicReference();
        final AtomicLong atomicLong = new AtomicLong(0L);
        final AtomicLong atomicLong2 = new AtomicLong(0L);
        try {
        } catch (IOException unused) {
            RLog.e(TAG, "IOException");
        }
        try {
            try {
                try {
                    File fileCreateNewLogFile = createNewLogFile();
                    try {
                        arrayList.add(fileCreateNewLogFile.getAbsolutePath());
                        atomicReference.set(new FileOutputStream(fileCreateNewLogFile));
                        i = 2;
                    } catch (InterruptedException e) {
                        e = e;
                        i = 2;
                        i2 = 3;
                    }
                } catch (InterruptedException e2) {
                    e = e2;
                    i2 = 3;
                    i = 2;
                }
            } catch (IOException e3) {
                e = e3;
                i = 2;
            }
            try {
                RtLogNativeProxy.setQueryFullLogListener(new RtFullListener() { // from class: io.rong.rtlog.upload.FullUploadLogTask.1
                    @Override // io.rong.rtlog.RtFullListener
                    public void notifyFull(String recordItem) throws IOException {
                        if (TextUtils.isEmpty(recordItem)) {
                            return;
                        }
                        byte[] bytes = (recordItem.trim() + "\r\n").getBytes();
                        try {
                            if (atomicLong.get() + bytes.length > 94371840) {
                                FileOutputStream fileOutputStream2 = (FileOutputStream) atomicReference.get();
                                fileOutputStream2.flush();
                                fileOutputStream2.close();
                                File fileCreateNewLogFile2 = FullUploadLogTask.this.createNewLogFile();
                                arrayList.add(fileCreateNewLogFile2.getAbsolutePath());
                                atomicReference.set(new FileOutputStream(fileCreateNewLogFile2));
                                atomicLong.set(0L);
                            }
                            ((FileOutputStream) atomicReference.get()).write(bytes);
                            atomicLong.addAndGet(bytes.length);
                        } catch (IOException e4) {
                            RLog.e(FullUploadLogTask.TAG, "getLogFile write log error", e4);
                            FwLog.write(2, 0, FwLog.LogTag.L_FullLog_S.getTag(), "logId|stacks", FullUploadLogTask.this.logId, "write buffer io exception");
                        }
                        atomicLong.getAndAdd(r7.length());
                    }

                    @Override // io.rong.rtlog.RtFullListener
                    public void notifyFullEnd(int result, long timestamp, int count) throws IOException {
                        RLog.d(FullUploadLogTask.TAG, "getLogFile NotifyFullEnd result:" + result);
                        atomicLong2.set(timestamp);
                        StringBuilder sb = new StringBuilder("no data,");
                        sb.append(result).append(RtsLogConst.COMMA).append(timestamp).append(RtsLogConst.COMMA).append(count);
                        if (atomicLong.get() == 0) {
                            try {
                                ((FileOutputStream) atomicReference.get()).write(sb.toString().getBytes());
                            } catch (IOException e4) {
                                RLog.e(FullUploadLogTask.TAG, "getLogFile write no data error", e4);
                            }
                        }
                        FwLog.write(3, 0, FwLog.LogTag.L_FullLog_R.getTag(), "logId|result|length", FullUploadLogTask.this.logId, Integer.valueOf(result), Long.valueOf(atomicLong.get()));
                        countDownLatch.countDown();
                    }
                });
                RtLogNativeProxy.queryFullLog(5, this.logId, this.startTime, this.endTime);
                countDownLatch.await();
                if (atomicReference.get() != null) {
                    ((FileOutputStream) atomicReference.get()).flush();
                    ((FileOutputStream) atomicReference.get()).close();
                }
                return arrayList;
            } catch (IOException e4) {
                e = e4;
                RLog.e(TAG, "getLogFile", e);
                String tag = FwLog.LogTag.L_FullLog_R.getTag();
                Object[] objArr = new Object[i];
                objArr[0] = this.logId;
                objArr[1] = "IOException.";
                FwLog.write(3, 0, tag, "logId|stacks", objArr);
                if (atomicReference.get() != null) {
                    fileOutputStream = (FileOutputStream) atomicReference.get();
                    fileOutputStream.close();
                }
                arrayList.add(MsgUidUploadLogTask.createNoDataFile(this.logCacheDir, -33, atomicLong2.get()));
                return arrayList;
            } catch (InterruptedException e5) {
                e = e5;
                i2 = 3;
                RLog.e(TAG, "getLogFile", e);
                Thread.currentThread().interrupt();
                String tag2 = FwLog.LogTag.L_FullLog_R.getTag();
                Object[] objArr2 = new Object[i];
                objArr2[0] = this.logId;
                objArr2[1] = "InterruptedException";
                FwLog.write(i2, 0, tag2, "logId|stacks", objArr2);
                if (atomicReference.get() != null) {
                    fileOutputStream = (FileOutputStream) atomicReference.get();
                    fileOutputStream.close();
                }
                arrayList.add(MsgUidUploadLogTask.createNoDataFile(this.logCacheDir, -33, atomicLong2.get()));
                return arrayList;
            }
        } finally {
            if (atomicReference.get() != null) {
                try {
                    ((FileOutputStream) atomicReference.get()).close();
                } catch (IOException unused2) {
                    RLog.e(TAG, "IOException");
                }
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:55:0x00d3 A[EXC_TOP_SPLITTER, PHI: r2
  0x00d3: PHI (r2v3 java.io.FileOutputStream) = (r2v2 java.io.FileOutputStream), (r2v5 java.io.FileOutputStream) binds: [B:46:0x00ff, B:39:0x00d1] A[DONT_GENERATE, DONT_INLINE], SYNTHETIC] */
    @Override // io.rong.rtlog.upload.PassiveUploadLogTask
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    protected String getLogFile() throws Throwable {
        int i;
        FileOutputStream fileOutputStream;
        final CountDownLatch countDownLatch = new CountDownLatch(1);
        FileOutputStream fileOutputStream2 = null;
        if (this.logCacheDir == null) {
            return null;
        }
        File file = new File(this.logCacheDir, "f_" + System.currentTimeMillis() + "_log_cache");
        if (!file.getParentFile().exists() && !file.getParentFile().mkdirs()) {
            RLog.d(TAG, "getLogFile mkdirs return false");
        }
        final AtomicLong atomicLong = new AtomicLong(0L);
        final AtomicLong atomicLong2 = new AtomicLong(0L);
        try {
            try {
                final FileOutputStream fileOutputStream3 = new FileOutputStream(file);
                try {
                    fileOutputStream = fileOutputStream3;
                    i = 0;
                    try {
                        RtLogNativeProxy.setQueryFullLogListener(new RtFullListener() { // from class: io.rong.rtlog.upload.FullUploadLogTask.2
                            @Override // io.rong.rtlog.RtFullListener
                            public void notifyFull(String recordItem) throws IOException {
                                if (TextUtils.isEmpty(recordItem)) {
                                    return;
                                }
                                try {
                                    fileOutputStream3.write((recordItem.trim() + "\r\n").getBytes());
                                } catch (IOException e) {
                                    RLog.e(FullUploadLogTask.TAG, "getLogFile write log error", e);
                                    FwLog.write(2, 0, FwLog.LogTag.L_FullLog_S.getTag(), "logId|stacks", FullUploadLogTask.this.logId, "write buffer io exception");
                                }
                                atomicLong.getAndAdd(r7.length());
                            }

                            @Override // io.rong.rtlog.RtFullListener
                            public void notifyFullEnd(int result, long timestamp, int count) throws IOException {
                                RLog.d(FullUploadLogTask.TAG, "getLogFile NotifyFullEnd result:" + result);
                                atomicLong2.set(timestamp);
                                StringBuilder sb = new StringBuilder("no data,");
                                sb.append(result).append(RtsLogConst.COMMA).append(timestamp).append(RtsLogConst.COMMA).append(count);
                                if (atomicLong.get() == 0) {
                                    try {
                                        fileOutputStream3.write(sb.toString().getBytes());
                                    } catch (IOException e) {
                                        RLog.e(FullUploadLogTask.TAG, "getLogFile write no data error", e);
                                    }
                                }
                                FwLog.write(3, 0, FwLog.LogTag.L_FullLog_R.getTag(), "logId|result|length", FullUploadLogTask.this.logId, Integer.valueOf(result), Long.valueOf(atomicLong.get()));
                                countDownLatch.countDown();
                            }
                        });
                        RtLogNativeProxy.queryFullLog(5, this.logId, this.startTime, this.endTime);
                        countDownLatch.await();
                        fileOutputStream.flush();
                        String absolutePath = file.getAbsolutePath();
                        try {
                            fileOutputStream.close();
                        } catch (IOException unused) {
                            RLog.e(TAG, "IOException");
                        }
                        return absolutePath;
                    } catch (IOException e) {
                        e = e;
                        fileOutputStream2 = fileOutputStream;
                        RLog.e(TAG, "getLogFile", e);
                        String tag = FwLog.LogTag.L_FullLog_R.getTag();
                        Object[] objArr = new Object[2];
                        objArr[i] = this.logId;
                        objArr[1] = "IOException.";
                        FwLog.write(3, i, tag, "logId|stacks", objArr);
                        if (fileOutputStream2 != null) {
                            try {
                                fileOutputStream2.close();
                            } catch (IOException unused2) {
                                RLog.e(TAG, "IOException");
                            }
                        }
                        return MsgUidUploadLogTask.createNoDataFile(this.logCacheDir, -33, atomicLong2.get());
                    } catch (InterruptedException e2) {
                        e = e2;
                        fileOutputStream2 = fileOutputStream;
                        RLog.e(TAG, "getLogFile", e);
                        Thread.currentThread().interrupt();
                        String tag2 = FwLog.LogTag.L_FullLog_R.getTag();
                        Object[] objArr2 = new Object[2];
                        objArr2[i] = this.logId;
                        objArr2[1] = "InterruptedException";
                        FwLog.write(3, i, tag2, "logId|stacks", objArr2);
                        if (fileOutputStream2 != null) {
                        }
                        return MsgUidUploadLogTask.createNoDataFile(this.logCacheDir, -33, atomicLong2.get());
                    } catch (Throwable th) {
                        th = th;
                        fileOutputStream2 = fileOutputStream;
                        if (fileOutputStream2 != null) {
                            try {
                                fileOutputStream2.close();
                            } catch (IOException unused3) {
                                RLog.e(TAG, "IOException");
                            }
                        }
                        throw th;
                    }
                } catch (IOException e3) {
                    e = e3;
                    fileOutputStream = fileOutputStream3;
                    i = 0;
                } catch (InterruptedException e4) {
                    e = e4;
                    fileOutputStream = fileOutputStream3;
                    i = 0;
                } catch (Throwable th2) {
                    th = th2;
                    fileOutputStream = fileOutputStream3;
                }
            } catch (Throwable th3) {
                th = th3;
            }
        } catch (IOException e5) {
            e = e5;
            i = 0;
        } catch (InterruptedException e6) {
            e = e6;
            i = 0;
        }
    }

    public boolean equals(Object obj) {
        if (obj instanceof FullUploadLogTask) {
            FullUploadLogTask fullUploadLogTask = (FullUploadLogTask) obj;
            if (fullUploadLogTask.getLogId() != null && fullUploadLogTask.getLogId().equals(getLogId())) {
                return true;
            }
        }
        return super.equals(obj);
    }

    public int hashCode() {
        return super.hashCode();
    }
}
