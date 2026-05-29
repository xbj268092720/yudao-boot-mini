package com.renderheads.AVPro.Video;

import androidx.media3.datasource.DataSource;

/* loaded from: classes2.dex */
public class DataSourceFactory_File implements DataSource.Factory {
    private long m_FileOffset;

    public DataSourceFactory_File(long j) {
        this.m_FileOffset = j;
    }

    @Override // androidx.media3.datasource.DataSource.Factory
    public DataSource createDataSource() {
        return new DataSource_File(this.m_FileOffset);
    }
}
