package com.renderheads.AVPro.Video;

import android.content.Context;
import android.content.res.AssetManager;
import android.net.Uri;
import androidx.media3.datasource.DataSource;
import androidx.media3.datasource.DataSpec;
import androidx.media3.datasource.TransferListener;
import java.io.EOFException;
import java.io.IOException;
import java.io.InputStream;

/* loaded from: classes2.dex */
public class DataSource_Asset implements DataSource {
    private long bytesRemaining;
    private InputStream inputStream;
    private final AssetManager m_AssetManager;
    private long m_FileOffset;
    private boolean opened;
    private Uri uri;

    public DataSource_Asset(long j, Context context) {
        this.m_AssetManager = context.getAssets();
        this.m_FileOffset = j;
    }

    @Override // androidx.media3.datasource.DataSource
    public void addTransferListener(TransferListener transferListener) {
    }

    @Override // androidx.media3.datasource.DataSource
    public void close() {
        this.uri = null;
        try {
            InputStream inputStream = this.inputStream;
            if (inputStream != null) {
                inputStream.close();
            }
            this.inputStream = null;
            if (!this.opened) {
                return;
            }
        } catch (IOException unused) {
            this.inputStream = null;
            if (!this.opened) {
                return;
            }
        } catch (Throwable th) {
            this.inputStream = null;
            if (this.opened) {
                this.opened = false;
            }
            throw th;
        }
        this.opened = false;
    }

    @Override // androidx.media3.datasource.DataSource
    public Uri getUri() {
        return this.uri;
    }

    @Override // androidx.media3.datasource.DataSource
    public long open(DataSpec dataSpec) throws IOException {
        InputStream inputStreamOpen;
        long j;
        try {
            Uri uri = dataSpec.uri;
            this.uri = uri;
            String path = uri.getPath();
            if (path.startsWith("/android_asset/")) {
                path = path.substring(15);
            } else if (path.startsWith("/")) {
                path = path.substring(1);
            }
            inputStreamOpen = this.m_AssetManager.open(path, 1);
            this.inputStream = inputStreamOpen;
            j = dataSpec.position + this.m_FileOffset;
        } catch (IOException unused) {
        }
        if (inputStreamOpen.skip(j) < j) {
            throw new EOFException();
        }
        long j2 = dataSpec.length;
        if (j2 != -1) {
            this.bytesRemaining = j2;
        } else {
            long jAvailable = this.inputStream.available();
            this.bytesRemaining = jAvailable;
            if (jAvailable == 2147483647L) {
                this.bytesRemaining = -1L;
            }
        }
        this.opened = true;
        return this.bytesRemaining;
    }

    @Override // androidx.media3.common.DataReader
    public int read(byte[] bArr, int i, int i2) throws IOException {
        int i3;
        if (i2 == 0) {
            return 0;
        }
        long j = this.bytesRemaining;
        if (j == 0) {
            return -1;
        }
        if (j != -1) {
            try {
                i2 = (int) Math.min(j, i2);
            } catch (IOException unused) {
                i3 = -1;
            }
        }
        i3 = this.inputStream.read(bArr, i, i2);
        if (i3 == -1) {
            if (this.bytesRemaining == -1) {
                return -1;
            }
            throw new EOFException();
        }
        long j2 = this.bytesRemaining;
        if (j2 != -1) {
            this.bytesRemaining = j2 - i3;
        }
        return i3;
    }
}
