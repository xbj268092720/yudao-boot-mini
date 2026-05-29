package io.rong.common.rlog;

import io.rong.common.rlog.Compressor;
import io.rong.common.rlog.LogFileWriter;
import io.rong.common.rlog.RLogConfig;
import io.rong.common.rlog.RLogReporter;
import java.io.File;
import java.util.Iterator;
import java.util.TreeSet;

/* loaded from: classes2.dex */
public class RLogFileProcessor {
    private static final String TAG = "RLogFileProcessor";
    private RLogConfig mConfig;
    private LogFileWriter mLogFileWriter;
    private volatile boolean isUploading = false;
    int fileSize = 0;
    private RLogReporter mReporter = new RLogReporter();
    private Compressor mCompressor = new Compressor(new Compressor.ICompressListener() { // from class: io.rong.common.rlog.RLogFileProcessor.2
        @Override // io.rong.common.rlog.Compressor.ICompressListener
        public void onCompressFinish(boolean result, String sourceFile, String targetFile) {
            RLogFileProcessor.this.processCompressFinish(result, sourceFile, targetFile, false);
        }
    });

    private RLogFileProcessor(RLogConfig pConfig) {
        this.mConfig = pConfig;
        this.mLogFileWriter = new LogFileWriter(pConfig.getFilePath(), new LogFileWriter.IWriterListener() { // from class: io.rong.common.rlog.RLogFileProcessor.1
            @Override // io.rong.common.rlog.LogFileWriter.IWriterListener
            public void onWriteFinish(long fileSize, String filePath) {
                if (fileSize > RLogFileProcessor.this.mConfig.getFileMaxSize()) {
                    RLogFileProcessor.this.mLogFileWriter.close();
                    String str = RLogFileProcessor.this.mConfig.getStartTime() + "_" + System.currentTimeMillis();
                    String str2 = str + RLogConfig.LOG_SUFFIX;
                    File file = new File(filePath);
                    File file2 = new File(file.getParent(), str2);
                    if (file.renameTo(file2)) {
                        RLogFileProcessor.this.mCompressor.compress(file2.getAbsolutePath(), new File(file.getParent(), str + RLogConfig.ZIP_SUFFIX).getAbsolutePath());
                    }
                }
            }

            @Override // io.rong.common.rlog.LogFileWriter.IWriterListener
            public void onFileCreate(long createTime) {
                if (RLogFileProcessor.this.mConfig != null) {
                    RLogFileProcessor.this.mConfig.setStartTime(createTime);
                }
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void processCompressFinish(boolean result, String sourceFile, String targetFile, boolean needUpload) {
        RLogConfig.ZipConfig zipConfig;
        if (result) {
            if (!new File(sourceFile).delete()) {
                RLog.i(TAG, "processCompressFinish file is:" + sourceFile);
            }
            if (!this.isUploading && (zipConfig = this.mConfig.getZipConfig()) != null) {
                File file = new File(targetFile);
                zipConfig.setCurrentSize(zipConfig.getCurrentSize() + file.length());
                zipConfig.addFile(file);
                while (zipConfig.getCurrentSize() > this.mConfig.getZipMaxSize()) {
                    File filePollFirst = zipConfig.getZipFiles().pollFirst();
                    zipConfig.setCurrentSize(zipConfig.getCurrentSize() - filePollFirst.length());
                    if (!filePollFirst.delete()) {
                        RLog.i(TAG, "processCompressFinish file is:" + filePollFirst.getAbsolutePath());
                    }
                }
            }
        } else {
            if (!new File(sourceFile).delete()) {
                RLog.i(TAG, "processCompressFinish file is:" + sourceFile);
            }
            if (!new File(targetFile).delete()) {
                RLog.i(TAG, "processCompressFinish file is:" + targetFile);
            }
        }
        if (needUpload) {
            uploadLog();
        }
    }

    private void uploadLog() {
        RLogConfig.ZipConfig zipConfig;
        if (this.isUploading || (zipConfig = this.mConfig.getZipConfig()) == null) {
            return;
        }
        TreeSet<File> zipFiles = zipConfig.getZipFiles();
        this.fileSize = zipFiles.size();
        this.isUploading = true;
        Iterator<File> it = zipFiles.iterator();
        while (it.hasNext()) {
            File next = it.next();
            String[] strArrSplit = next.getName().substring(0, r3.length() - 3).split("_");
            this.mReporter.report(new RLogReporter.UploadConfig(this.mConfig.getUploadUrl(), next.getAbsolutePath(), strArrSplit[0], strArrSplit[1], this.mConfig.getSdkVersion(), this.mConfig.getAppKey(), this.mConfig.getUserId()), new RLogReporter.IUploadListener() { // from class: io.rong.common.rlog.RLogFileProcessor.3
                @Override // io.rong.common.rlog.RLogReporter.IUploadListener
                public void onUploadFinish(boolean result, String filePath) {
                    if (result && !new File(filePath).delete()) {
                        RLog.i(RLogFileProcessor.TAG, "uploadLog file is:" + filePath);
                    }
                    RLogFileProcessor rLogFileProcessor = RLogFileProcessor.this;
                    rLogFileProcessor.fileSize--;
                    if (RLogFileProcessor.this.fileSize == 0) {
                        RLogFileProcessor.this.mConfig.clearZipConfig();
                        RLogFileProcessor.this.mConfig.initZipConfig();
                        RLogFileProcessor.this.isUploading = false;
                    }
                }
            });
        }
    }

    public static RLogFileProcessor init(RLogConfig pConfig) {
        if (pConfig != null) {
            return new RLogFileProcessor(pConfig);
        }
        return null;
    }

    public void write(String log) {
        this.mLogFileWriter.write(log);
    }

    public void upload() {
        this.mLogFileWriter.stopWrite(new LogFileWriter.IWriterOnStopListener() { // from class: io.rong.common.rlog.RLogFileProcessor.4
            @Override // io.rong.common.rlog.LogFileWriter.IWriterOnStopListener
            public void onStopWrite(String filePath) {
                RLogFileProcessor.this.mLogFileWriter.close();
                String str = RLogFileProcessor.this.mConfig.getStartTime() + "_" + System.currentTimeMillis();
                String str2 = str + RLogConfig.LOG_SUFFIX;
                File file = new File(filePath);
                File file2 = new File(file.getParent(), str2);
                if (file.renameTo(file2)) {
                    RLogFileProcessor.this.mCompressor.compress(file2.getAbsolutePath(), new File(file.getParent(), str + RLogConfig.ZIP_SUFFIX).getAbsolutePath(), new Compressor.ICompressListener() { // from class: io.rong.common.rlog.RLogFileProcessor.4.1
                        @Override // io.rong.common.rlog.Compressor.ICompressListener
                        public void onCompressFinish(boolean result, String sourceFile, String targetFile) {
                            RLogFileProcessor.this.processCompressFinish(result, sourceFile, targetFile, true);
                        }
                    });
                }
            }
        });
    }
}
