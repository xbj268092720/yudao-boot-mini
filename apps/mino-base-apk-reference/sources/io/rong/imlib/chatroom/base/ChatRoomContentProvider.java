package io.rong.imlib.chatroom.base;

import android.content.ContentProvider;
import android.content.ContentValues;
import android.database.Cursor;
import android.net.Uri;
import io.rong.common.rlog.RLog;
import io.rong.imlib.IMLibExtensionModuleManager;

/* loaded from: classes2.dex */
public class ChatRoomContentProvider extends ContentProvider {
    private static final String TAG = "ChatRoomContentProvider";

    @Override // android.content.ContentProvider
    public int delete(Uri uri, String selection, String[] selectionArgs) {
        return 0;
    }

    @Override // android.content.ContentProvider
    public String getType(Uri uri) {
        return null;
    }

    @Override // android.content.ContentProvider
    public Uri insert(Uri uri, ContentValues values) {
        return null;
    }

    @Override // android.content.ContentProvider
    public Cursor query(Uri uri, String[] projection, String selection, String[] selectionArgs, String sortOrder) {
        return null;
    }

    @Override // android.content.ContentProvider
    public int update(Uri uri, ContentValues values, String selection, String[] selectionArgs) {
        return 0;
    }

    @Override // android.content.ContentProvider
    public boolean onCreate() {
        RLog.i(TAG, "onCreate...");
        IMLibExtensionModuleManager.getInstance().register(ChatRoomExtensionModule.getInstance());
        IMLibExtensionModuleManager.getInstance().registerIPC(ChatRoomExtensionIPCModule.getInstance());
        return false;
    }
}
