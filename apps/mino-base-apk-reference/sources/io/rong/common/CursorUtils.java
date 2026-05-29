package io.rong.common;

import android.content.Context;
import android.database.Cursor;
import android.net.Uri;
import android.os.Bundle;
import android.os.CancellationSignal;

/* loaded from: classes2.dex */
public class CursorUtils {
    private static final String TAG = "CursorUtils";

    public static Cursor query(Context context, Uri uri, String[] projection, String selection, String[] selectionArgs, String sortOrder) {
        if (context == null) {
            return null;
        }
        try {
            return context.getContentResolver().query(uri, projection, selection, selectionArgs, sortOrder);
        } catch (Exception e) {
            RLog.e(TAG, "query error:" + e.getMessage());
            return null;
        }
    }

    public static Cursor query(Context context, Uri uri, String[] projection, Bundle queryArgs, CancellationSignal cancellationSignal) {
        if (context == null) {
            return null;
        }
        try {
            return context.getContentResolver().query(uri, projection, queryArgs, cancellationSignal);
        } catch (Exception e) {
            RLog.e(TAG, "query error:" + e.getMessage());
            return null;
        }
    }

    public static int delete(Context context, Uri uri, String where, String[] selectionArgs) {
        if (context == null) {
            return -1;
        }
        try {
            return context.getContentResolver().delete(uri, where, selectionArgs);
        } catch (Exception e) {
            RLog.e(TAG, "delete error:" + e.getMessage());
            return -1;
        }
    }
}
