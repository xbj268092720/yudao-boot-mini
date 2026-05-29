package io.rong.imlib.publicservice.base;

import android.content.ContentProvider;
import android.content.ContentValues;
import android.database.Cursor;
import android.net.Uri;
import io.rong.imlib.IMLibExtensionModuleManager;

/* loaded from: classes3.dex */
public class PublicServiceContentProvider extends ContentProvider {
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
        IMLibExtensionModuleManager.getInstance().register(PublicServiceExtensionModule.getInstance());
        IMLibExtensionModuleManager.getInstance().registerIPC(PublicServiceExtensionIPCModule.getInstance());
        return false;
    }
}
