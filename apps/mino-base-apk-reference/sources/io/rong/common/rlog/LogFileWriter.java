package io.rong.common.rlog;

import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

/* loaded from: classes2.dex */
public class LogFileWriter {
    private static final String TAG = "LogFileWriter";
    private String mFilePath;
    private FileWriter mFileWriter;
    private IWriterListener mListener;
    private File mLogFile;
    private int openRetry;
    ExecutorService pool;
    private long timestamp;

    interface IWriterListener {
        void onFileCreate(long createTime);

        void onWriteFinish(long fileSize, String filePath);
    }

    interface IWriterOnStopListener {
        void onStopWrite(String filePath);
    }

    public LogFileWriter(String filePath) {
        this(filePath, null);
    }

    public LogFileWriter(String filePath, IWriterListener pListener) {
        this.openRetry = 0;
        this.timestamp = 0L;
        this.pool = Executors.newSingleThreadExecutor();
        this.mFilePath = filePath;
        this.mListener = pListener;
    }

    public void write(final String data) {
        this.pool.submit(new Runnable() { // from class: io.rong.common.rlog.LogFileWriter.1
            @Override // java.lang.Runnable
            public void run() {
                if (LogFileWriter.this.mFileWriter != null || LogFileWriter.this.open()) {
                    try {
                        LogFileWriter.this.mFileWriter.write(data);
                        LogFileWriter.this.mFileWriter.flush();
                        if (LogFileWriter.this.mListener != null) {
                            LogFileWriter.this.mListener.onWriteFinish(LogFileWriter.this.mLogFile.length(), LogFileWriter.this.mLogFile.getAbsolutePath());
                        }
                    } catch (Exception e) {
                        RLog.e("RongLog", "write file error " + LogFileWriter.this.mFilePath, e);
                    }
                }
            }
        });
    }

    public void stopWrite(final IWriterOnStopListener pListener) {
        this.pool.submit(new Runnable() { // from class: io.rong.common.rlog.LogFileWriter.2
            @Override // java.lang.Runnable
            public void run() {
                pListener.onStopWrite(LogFileWriter.this.mFilePath);
            }
        });
    }

    public boolean open() {
        IWriterListener iWriterListener;
        if (!validateOpen()) {
            return false;
        }
        try {
            File file = new File(this.mFilePath);
            this.mLogFile = file;
            if (!file.exists() && (iWriterListener = this.mListener) != null) {
                iWriterListener.onFileCreate(System.currentTimeMillis());
            }
            File parentFile = this.mLogFile.getParentFile();
            if (parentFile != null && !parentFile.exists() && !parentFile.mkdirs()) {
                RLog.e(TAG, "mkdirs failed");
            }
            this.mFileWriter = new FileWriter(this.mLogFile, true);
            this.openRetry = 0;
            this.timestamp = 0L;
            return true;
        } catch (IOException e) {
            RLog.e("RongLog", "open file error " + this.mFilePath, e);
            this.openRetry++;
            this.timestamp = System.currentTimeMillis();
            return false;
        }
    }

    public void close() {
        FileWriter fileWriter = this.mFileWriter;
        if (fileWriter != null) {
            try {
                fileWriter.close();
                this.mFileWriter = null;
            } catch (IOException e) {
                RLog.e("RongLog", "RLogFileProcessor close error", e);
            }
        }
    }

    private boolean validateOpen() {
        if (this.openRetry >= 3) {
            return false;
        }
        return this.timestamp == 0 || System.currentTimeMillis() - this.timestamp >= 5000;
    }
}
