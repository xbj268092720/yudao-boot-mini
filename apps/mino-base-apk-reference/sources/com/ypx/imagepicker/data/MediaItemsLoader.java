package com.ypx.imagepicker.data;

import android.content.Context;
import android.net.Uri;
import android.provider.MediaStore;
import androidx.loader.content.CursorLoader;
import com.android.vending.expansion.zipfile.APEZProvider;
import com.ypx.imagepicker.bean.ImageSet;
import com.ypx.imagepicker.bean.MimeType;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Set;

/* loaded from: classes2.dex */
public class MediaItemsLoader extends CursorLoader {
    private static final String ORDER_BY = "date_modified DESC";
    private static final Uri QUERY_URI = MediaStore.Files.getContentUri("external");
    private static final String[] PROJECTION = {APEZProvider.FILEID, "_data", "_display_name", "width", "height", "mime_type", "_size", "duration", "date_modified"};

    @Override // androidx.loader.content.Loader
    public void onContentChanged() {
    }

    private MediaItemsLoader(Context context, String str, String[] strArr) {
        super(context, QUERY_URI, PROJECTION, str, strArr, ORDER_BY);
    }

    static CursorLoader newInstance(Context context, ImageSet imageSet, Set<MimeType> set) {
        String[] strArr;
        String str;
        int i;
        ArrayList<String> mimeTypeList = MimeType.getMimeTypeList(set);
        String strSubstring = "";
        if (imageSet.isAllMedia() || imageSet.isAllVideo()) {
            strArr = new String[mimeTypeList.size()];
            str = "";
            i = 0;
        } else {
            strArr = new String[mimeTypeList.size() + 1];
            strArr[0] = imageSet.id;
            str = " bucket_id=? AND ";
            i = 1;
        }
        Iterator<String> it = mimeTypeList.iterator();
        while (it.hasNext()) {
            strArr[i] = it.next();
            strSubstring = String.format("%s =? OR %s", "mime_type", strSubstring);
            i++;
        }
        if (strSubstring.endsWith(" OR ")) {
            strSubstring = strSubstring.substring(0, strSubstring.length() - 4);
        }
        return new MediaItemsLoader(context, str + "(media_type=1 OR media_type=3) AND _size>0 AND (" + strSubstring + ")", strArr);
    }
}
