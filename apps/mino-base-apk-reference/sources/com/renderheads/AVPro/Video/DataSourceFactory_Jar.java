package com.renderheads.AVPro.Video;

import androidx.media3.datasource.DataSource;

/* loaded from: classes2.dex */
public class DataSourceFactory_Jar implements DataSource.Factory {
    private long m_FileOffset;
    private String m_Path;

    public DataSourceFactory_Jar(String str, long j) {
        this.m_Path = str;
        this.m_FileOffset = j;
    }

    @Override // androidx.media3.datasource.DataSource.Factory
    public DataSource createDataSource() {
        return new DataSource_Jar(this.m_Path, this.m_FileOffset);
    }
}
