package com.renderheads.AVPro.Video;

import android.content.Context;
import androidx.media3.datasource.DataSource;
import androidx.media3.datasource.FileDataSource;
import androidx.media3.datasource.TransferListener;
import androidx.media3.datasource.cache.CacheDataSink;
import androidx.media3.datasource.cache.CacheDataSource;
import androidx.media3.datasource.cache.SimpleCache;

/* loaded from: classes2.dex */
public final class CacheDataSourceFactory implements DataSource.Factory {
    private final Context m_Context;
    private final DataSource.Factory m_DefaultDataSourceFactory;
    private final TransferListener m_Listener;
    private final long m_MaxCacheFileSize;
    private final SimpleCache m_SimpleCache;

    public CacheDataSourceFactory(Context context, SimpleCache simpleCache, long j, TransferListener transferListener, DataSource.Factory factory) {
        this.m_Context = context;
        this.m_MaxCacheFileSize = j;
        this.m_SimpleCache = simpleCache;
        this.m_Listener = transferListener;
        this.m_DefaultDataSourceFactory = factory;
    }

    public void Destroy() {
    }

    @Override // androidx.media3.datasource.DataSource.Factory
    public DataSource createDataSource() {
        CacheDataSource cacheDataSource = new CacheDataSource(this.m_SimpleCache, this.m_DefaultDataSourceFactory.createDataSource(), new FileDataSource(), new CacheDataSink(this.m_SimpleCache, this.m_MaxCacheFileSize), 3, null);
        TransferListener transferListener = this.m_Listener;
        if (transferListener != null) {
            cacheDataSource.addTransferListener(transferListener);
        }
        return cacheDataSource;
    }
}
