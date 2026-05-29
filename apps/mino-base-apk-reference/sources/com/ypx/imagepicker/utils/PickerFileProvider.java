package com.ypx.imagepicker.utils;

import android.app.Activity;
import android.net.Uri;
import androidx.core.content.FileProvider;
import java.io.File;

/* loaded from: classes2.dex */
public class PickerFileProvider extends FileProvider {
    public static Uri getUriForFile(Activity activity, File file) {
        return getUriForFile(activity, activity.getApplication().getPackageName() + ".picker.fileprovider", file);
    }
}
