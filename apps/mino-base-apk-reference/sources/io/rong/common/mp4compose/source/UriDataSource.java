package io.rong.common.mp4compose.source;

import android.content.Context;
import android.media.MediaExtractor;
import android.media.MediaMetadataRetriever;
import android.net.Uri;
import io.rong.common.FileUtils;
import java.io.IOException;
import java.util.Map;

/* loaded from: classes2.dex */
public class UriDataSource implements DataSource {
    private Context context;
    private Uri srcUri;

    public UriDataSource(Uri uri, Context context) {
        this.srcUri = uri;
        this.context = context;
    }

    @Override // io.rong.common.mp4compose.source.DataSource
    public void setMediaMetadataRetrieverDataSource(MediaMetadataRetriever retriever) throws SecurityException, IllegalArgumentException {
        if (FileUtils.uriStartWithContent(this.srcUri)) {
            retriever.setDataSource(this.context, this.srcUri);
        } else if (FileUtils.uriStartWithFile(this.srcUri)) {
            retriever.setDataSource(this.srcUri.toString().substring(7));
        } else {
            retriever.setDataSource(this.srcUri.toString());
        }
    }

    @Override // io.rong.common.mp4compose.source.DataSource
    public void setMediaExtractorDataSource(MediaExtractor extractor) throws IOException {
        if (FileUtils.uriStartWithContent(this.srcUri)) {
            extractor.setDataSource(this.context, this.srcUri, (Map<String, String>) null);
        } else if (FileUtils.uriStartWithFile(this.srcUri)) {
            extractor.setDataSource(this.srcUri.toString().substring(7));
        } else {
            extractor.setDataSource(this.srcUri.toString());
        }
    }
}
