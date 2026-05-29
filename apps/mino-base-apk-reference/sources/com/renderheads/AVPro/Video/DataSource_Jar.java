package com.renderheads.AVPro.Video;

import android.net.Uri;
import androidx.media3.datasource.AssetDataSource;
import androidx.media3.datasource.DataSource;
import androidx.media3.datasource.DataSpec;
import androidx.media3.datasource.TransferListener;
import java.io.IOException;
import java.io.InputStream;
import java.util.zip.ZipEntry;
import java.util.zip.ZipFile;

/* loaded from: classes2.dex */
public class DataSource_Jar implements DataSource {
    private static final String[] extensions = {"obb!/", "apk!/"};
    private long m_FileOffset;
    private String m_Path;
    private Uri m_Uri;
    private InputStream m_File = null;
    private ZipFile m_ZipFile = null;

    public DataSource_Jar(String str, long j) {
        this.m_Path = str;
        this.m_FileOffset = j;
        this.m_Uri = Uri.parse(str);
    }

    @Override // androidx.media3.datasource.DataSource
    public void addTransferListener(TransferListener transferListener) {
    }

    @Override // androidx.media3.datasource.DataSource
    public void close() throws IOException {
        InputStream inputStream = this.m_File;
        if (inputStream != null) {
            try {
                inputStream.close();
            } catch (IOException e) {
                System.err.println(e.getMessage());
            }
        }
        ZipFile zipFile = this.m_ZipFile;
        if (zipFile != null) {
            try {
                zipFile.close();
            } catch (IOException e2) {
                System.err.println(e2.getMessage());
            }
        }
        this.m_ZipFile = null;
        this.m_File = null;
    }

    @Override // androidx.media3.datasource.DataSource
    public Uri getUri() {
        return this.m_Uri;
    }

    @Override // androidx.media3.datasource.DataSource
    public long open(DataSpec dataSpec) throws AssetDataSource.AssetDataSourceException {
        if (this.m_Uri == null) {
            return 0L;
        }
        int i = 0;
        while (true) {
            String[] strArr = extensions;
            if (i >= strArr.length) {
                return 0L;
            }
            String str = strArr[i];
            int iLastIndexOf = this.m_Path.lastIndexOf(str);
            if (iLastIndexOf >= 0) {
                String strSubstring = this.m_Path.substring(11, (str.length() + iLastIndexOf) - 2);
                String strSubstring2 = this.m_Path.substring(str.length() + iLastIndexOf);
                try {
                    ZipFile zipFile = new ZipFile(strSubstring);
                    this.m_ZipFile = zipFile;
                    ZipEntry entry = zipFile.getEntry(strSubstring2);
                    if (entry == null) {
                        throw new AssetDataSource.AssetDataSourceException(new IOException("Unable to locate file " + strSubstring2 + " in zip " + strSubstring));
                    }
                    this.m_File = this.m_ZipFile.getInputStream(entry);
                    long size = entry.getSize();
                    long j = this.m_FileOffset;
                    long j2 = size - j;
                    long j3 = dataSpec.position + j;
                    if (this.m_File.skip(j3) < j3) {
                        throw new AssetDataSource.AssetDataSourceException(new IOException("End of file reached"));
                    }
                    if (this.m_File != null) {
                        long j4 = dataSpec.length;
                        return j4 == -1 ? j2 : j4;
                    }
                } catch (IOException e) {
                    throw new AssetDataSource.AssetDataSourceException(e);
                }
            }
            i++;
        }
    }

    @Override // androidx.media3.common.DataReader
    public int read(byte[] bArr, int i, int i2) {
        if (this.m_File == null) {
            return 0;
        }
        return this.m_File.read(bArr, i, Math.min(i2, r0.available()));
    }
}
