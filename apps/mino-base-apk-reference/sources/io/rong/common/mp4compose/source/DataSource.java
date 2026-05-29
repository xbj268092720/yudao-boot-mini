package io.rong.common.mp4compose.source;

import android.media.MediaExtractor;
import android.media.MediaMetadataRetriever;
import java.io.IOException;

/* loaded from: classes2.dex */
public interface DataSource {
    void setMediaExtractorDataSource(MediaExtractor extractor) throws IOException;

    void setMediaMetadataRetrieverDataSource(MediaMetadataRetriever retriever) throws SecurityException, IllegalArgumentException;
}
