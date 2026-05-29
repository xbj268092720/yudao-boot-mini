package io.rong.common.rlog;

import io.rong.common.dlog.LogZipper;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

/* loaded from: classes2.dex */
public class Compressor {
    private ICompressListener mListener;
    private ExecutorService pool = Executors.newSingleThreadExecutor();

    interface ICompressListener {
        void onCompressFinish(boolean result, String sourceFile, String targetFile);
    }

    public Compressor(ICompressListener pListener) {
        this.mListener = pListener;
    }

    public void compress(final String sourceFile, final String targetFile, final ICompressListener pListener) {
        this.pool.submit(new Runnable() { // from class: io.rong.common.rlog.Compressor.1
            @Override // java.lang.Runnable
            public void run() throws Throwable {
                boolean zGzipFile = LogZipper.gzipFile(sourceFile, targetFile);
                ICompressListener iCompressListener = pListener;
                if (iCompressListener != null) {
                    iCompressListener.onCompressFinish(zGzipFile, sourceFile, targetFile);
                }
            }
        });
    }

    public void compress(final String sourceFile, final String targetFile) {
        compress(sourceFile, targetFile, this.mListener);
    }
}
