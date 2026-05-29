package com.ypx.imagepicker.data;

import android.content.ContentUris;
import android.content.Context;
import android.database.Cursor;
import android.database.MatrixCursor;
import android.database.MergeCursor;
import android.net.Uri;
import android.provider.MediaStore;
import android.util.LongSparseArray;
import androidx.loader.content.CursorLoader;
import com.android.vending.expansion.zipfile.APEZProvider;
import com.ypx.imagepicker.R;
import com.ypx.imagepicker.bean.ImageSet;
import com.ypx.imagepicker.bean.MimeType;
import io.rong.imlib.stats.StatsDataManager;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;

/* loaded from: classes2.dex */
public class MediaSetsLoader extends CursorLoader {
    private static final String[] COLUMNS = {APEZProvider.FILEID, "bucket_id", "bucket_display_name", "uri", StatsDataManager.COUNT};
    private static final String[] PROJECTION = {APEZProvider.FILEID, "bucket_id", "bucket_display_name", "mime_type"};
    private boolean isLoadImage;
    private boolean isLoadVideo;

    @Override // androidx.loader.content.Loader
    public void onContentChanged() {
    }

    private MediaSetsLoader(Context context, String str, String[] strArr, boolean z, boolean z2) {
        super(context, MediaStoreConstants.QUERY_URI, PROJECTION, str, strArr, "date_modified DESC");
        this.isLoadVideo = z;
        this.isLoadImage = z2;
    }

    public static CursorLoader create(Context context, Set<MimeType> set, boolean z, boolean z2) {
        ArrayList<String> mimeTypeList = MimeType.getMimeTypeList(set);
        String[] strArr = new String[mimeTypeList.size()];
        Iterator<String> it = mimeTypeList.iterator();
        String strSubstring = "";
        int i = 0;
        while (it.hasNext()) {
            strArr[i] = it.next();
            strSubstring = String.format("%s =? OR %s", "mime_type", strSubstring);
            i++;
        }
        if (strSubstring.endsWith(" OR ")) {
            strSubstring = strSubstring.substring(0, strSubstring.length() - 4);
        }
        return new MediaSetsLoader(context, "(media_type=3 OR media_type=1) AND _size>0 AND (" + strSubstring + ")", strArr, z, z2);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // androidx.loader.content.CursorLoader, androidx.loader.content.AsyncTaskLoader
    public Cursor loadInBackground() {
        int i;
        Uri uri;
        String string;
        String string2;
        char c;
        Cursor cursorLoadInBackground = super.loadInBackground();
        MatrixCursor matrixCursor = new MatrixCursor(COLUMNS);
        LongSparseArray longSparseArray = new LongSparseArray();
        if (cursorLoadInBackground != null) {
            while (cursorLoadInBackground.moveToNext()) {
                long j = cursorLoadInBackground.getLong(cursorLoadInBackground.getColumnIndex("bucket_id"));
                Long l = (Long) longSparseArray.get(j);
                long jLongValue = 1;
                if (l != null) {
                    jLongValue = 1 + l.longValue();
                }
                longSparseArray.put(j, Long.valueOf(jLongValue));
            }
        }
        MatrixCursor matrixCursor2 = new MatrixCursor(COLUMNS);
        if (cursorLoadInBackground == null || !cursorLoadInBackground.moveToFirst()) {
            i = 0;
            uri = null;
        } else {
            uri = getUri(cursorLoadInBackground);
            HashSet hashSet = new HashSet();
            i = 0;
            do {
                long j2 = cursorLoadInBackground.getLong(cursorLoadInBackground.getColumnIndex("bucket_id"));
                if (!hashSet.contains(Long.valueOf(j2))) {
                    long j3 = cursorLoadInBackground.getLong(cursorLoadInBackground.getColumnIndex(APEZProvider.FILEID));
                    String string3 = cursorLoadInBackground.getString(cursorLoadInBackground.getColumnIndex("bucket_display_name"));
                    Uri uri2 = getUri(cursorLoadInBackground);
                    long jLongValue2 = ((Long) longSparseArray.get(j2)).longValue();
                    matrixCursor2.addRow(new String[]{Long.toString(j3), Long.toString(j2), string3, uri2.toString(), String.valueOf(jLongValue2)});
                    hashSet.add(Long.valueOf(j2));
                    i = (int) (i + jLongValue2);
                }
            } while (cursorLoadInBackground.moveToNext());
        }
        boolean z = this.isLoadImage;
        if (z && this.isLoadVideo) {
            string = getContext().getString(R.string.picker_str_folder_item_all);
        } else if (z) {
            string = getContext().getString(R.string.picker_str_folder_item_image);
        } else {
            string = this.isLoadVideo ? getContext().getString(R.string.picker_str_folder_item_video) : "";
        }
        String[] strArr = new String[5];
        strArr[0] = ImageSet.ID_ALL_MEDIA;
        strArr[1] = ImageSet.ID_ALL_MEDIA;
        strArr[2] = string;
        if (uri == null) {
            c = 3;
            string2 = null;
        } else {
            string2 = uri.toString();
            c = 3;
        }
        strArr[c] = string2;
        strArr[4] = String.valueOf(i);
        matrixCursor.addRow(strArr);
        return new MergeCursor(new Cursor[]{matrixCursor, matrixCursor2});
    }

    private static Uri getUri(Cursor cursor) {
        Uri uri;
        long j = cursor.getLong(cursor.getColumnIndex(APEZProvider.FILEID));
        String string = cursor.getString(cursor.getColumnIndex("mime_type"));
        if (MimeType.isImage(string)) {
            uri = MediaStore.Images.Media.EXTERNAL_CONTENT_URI;
        } else if (MimeType.isVideo(string)) {
            uri = MediaStore.Video.Media.EXTERNAL_CONTENT_URI;
        } else {
            uri = MediaStoreConstants.QUERY_URI;
        }
        return ContentUris.withAppendedId(uri, j);
    }
}
