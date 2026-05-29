package io.rong.message;

import android.net.Uri;
import io.rong.imlib.model.MessageContent;

/* loaded from: classes3.dex */
public abstract class MediaMessageContent extends MessageContent {
    private Uri mLocalPath;
    private Uri mMediaUrl;
    private String mName;

    public Uri getLocalPath() {
        return this.mLocalPath;
    }

    public Uri getMediaUrl() {
        return this.mMediaUrl;
    }

    public void setMediaUrl(Uri mMediaUrl) {
        this.mMediaUrl = mMediaUrl;
    }

    public void setLocalPath(Uri mLocalPath) {
        this.mLocalPath = mLocalPath;
    }

    public String getName() {
        return this.mName;
    }

    public void setName(String name) {
        this.mName = name;
    }
}
