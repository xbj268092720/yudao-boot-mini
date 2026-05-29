package androidx.media3.datasource.cronet;

import androidx.media3.datasource.DefaultHttpDataSource;
import androidx.media3.datasource.HttpDataSource;
import androidx.media3.datasource.TransferListener;
import java.util.concurrent.Executor;
import org.chromium.net.CronetEngine;

@Deprecated
/* loaded from: classes.dex */
public final class CronetDataSourceFactory extends HttpDataSource.BaseFactory {
    public static final int DEFAULT_CONNECT_TIMEOUT_MILLIS = 8000;
    public static final int DEFAULT_READ_TIMEOUT_MILLIS = 8000;
    private final int connectTimeoutMs;
    private final CronetEngineWrapper cronetEngineWrapper;
    private final Executor executor;
    private final HttpDataSource.Factory fallbackFactory;
    private final int readTimeoutMs;
    private final boolean resetTimeoutOnRedirects;
    private final TransferListener transferListener;

    public CronetDataSourceFactory(CronetEngineWrapper cronetEngineWrapper, Executor executor, HttpDataSource.Factory factory) {
        this(cronetEngineWrapper, executor, (TransferListener) null, 8000, 8000, false, factory);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public CronetDataSourceFactory(CronetEngineWrapper cronetEngineWrapper, Executor executor) {
        this(cronetEngineWrapper, executor, (String) null);
    }

    public CronetDataSourceFactory(CronetEngineWrapper cronetEngineWrapper, Executor executor, String str) {
        this(cronetEngineWrapper, executor, (TransferListener) null, 8000, 8000, false, (HttpDataSource.Factory) new DefaultHttpDataSource.Factory().setUserAgent(str));
    }

    public CronetDataSourceFactory(CronetEngineWrapper cronetEngineWrapper, Executor executor, int i, int i2, boolean z, String str) {
        this(cronetEngineWrapper, executor, (TransferListener) null, i, i2, z, new DefaultHttpDataSource.Factory().setUserAgent(str).setConnectTimeoutMs(i).setReadTimeoutMs(i2));
    }

    public CronetDataSourceFactory(CronetEngineWrapper cronetEngineWrapper, Executor executor, int i, int i2, boolean z, HttpDataSource.Factory factory) {
        this(cronetEngineWrapper, executor, (TransferListener) null, i, i2, z, factory);
    }

    public CronetDataSourceFactory(CronetEngineWrapper cronetEngineWrapper, Executor executor, TransferListener transferListener, HttpDataSource.Factory factory) {
        this(cronetEngineWrapper, executor, transferListener, 8000, 8000, false, factory);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public CronetDataSourceFactory(CronetEngineWrapper cronetEngineWrapper, Executor executor, TransferListener transferListener) {
        this(cronetEngineWrapper, executor, transferListener, (String) null);
    }

    public CronetDataSourceFactory(CronetEngineWrapper cronetEngineWrapper, Executor executor, TransferListener transferListener, String str) {
        this(cronetEngineWrapper, executor, transferListener, 8000, 8000, false, (HttpDataSource.Factory) new DefaultHttpDataSource.Factory().setUserAgent(str).setTransferListener(transferListener));
    }

    public CronetDataSourceFactory(CronetEngineWrapper cronetEngineWrapper, Executor executor, TransferListener transferListener, int i, int i2, boolean z, String str) {
        this(cronetEngineWrapper, executor, transferListener, i, i2, z, new DefaultHttpDataSource.Factory().setUserAgent(str).setTransferListener(transferListener).setConnectTimeoutMs(i).setReadTimeoutMs(i2));
    }

    public CronetDataSourceFactory(CronetEngineWrapper cronetEngineWrapper, Executor executor, TransferListener transferListener, int i, int i2, boolean z, HttpDataSource.Factory factory) {
        this.cronetEngineWrapper = cronetEngineWrapper;
        this.executor = executor;
        this.transferListener = transferListener;
        this.connectTimeoutMs = i;
        this.readTimeoutMs = i2;
        this.resetTimeoutOnRedirects = z;
        this.fallbackFactory = factory;
    }

    @Override // androidx.media3.datasource.HttpDataSource.BaseFactory
    protected HttpDataSource createDataSourceInternal(HttpDataSource.RequestProperties requestProperties) {
        CronetEngine cronetEngine = this.cronetEngineWrapper.getCronetEngine();
        if (cronetEngine == null) {
            return this.fallbackFactory.createDataSource();
        }
        CronetDataSource cronetDataSource = new CronetDataSource(cronetEngine, this.executor, 3, this.connectTimeoutMs, this.readTimeoutMs, this.resetTimeoutOnRedirects, false, null, requestProperties, null, false);
        TransferListener transferListener = this.transferListener;
        if (transferListener != null) {
            cronetDataSource.addTransferListener(transferListener);
        }
        return cronetDataSource;
    }
}
