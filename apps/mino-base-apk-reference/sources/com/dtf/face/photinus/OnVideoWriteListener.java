package com.dtf.face.photinus;

import android.net.Uri;

/* loaded from: classes.dex */
public interface OnVideoWriteListener {
    void onVideoWriteError(String str);

    void onVideoWriteSuccess(Uri uri);
}
