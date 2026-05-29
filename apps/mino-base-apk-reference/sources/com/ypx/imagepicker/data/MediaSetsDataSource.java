package com.ypx.imagepicker.data;

import android.database.Cursor;
import android.os.Bundle;
import androidx.fragment.app.FragmentActivity;
import androidx.loader.app.LoaderManager;
import androidx.loader.content.Loader;
import com.ypx.imagepicker.bean.ImageSet;
import com.ypx.imagepicker.bean.MimeType;
import com.ypx.imagepicker.bean.selectconfig.BaseSelectConfig;
import io.rong.imlib.stats.StatsDataManager;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Set;

/* loaded from: classes2.dex */
public class MediaSetsDataSource implements LoaderManager.LoaderCallbacks<Cursor> {
    private static final int LOADER_ID = 1;
    private boolean isLoadImage;
    private boolean isLoadVideo;
    private WeakReference<FragmentActivity> mContext;
    private LoaderManager mLoaderManager;
    private MediaSetProvider mediaSetProvider;
    private Set<MimeType> mimeTypeSet = MimeType.ofAll();

    public interface MediaSetProvider {
        void providerMediaSets(ArrayList<ImageSet> arrayList);
    }

    @Override // androidx.loader.app.LoaderManager.LoaderCallbacks
    public void onLoaderReset(Loader<Cursor> loader) {
    }

    public MediaSetsDataSource setMimeTypeSet(BaseSelectConfig baseSelectConfig) {
        this.isLoadImage = baseSelectConfig.isShowImage();
        this.isLoadVideo = baseSelectConfig.isShowVideo();
        this.mimeTypeSet = baseSelectConfig.getMimeTypes();
        return this;
    }

    public MediaSetsDataSource setMimeTypeSet(Set<MimeType> set) {
        this.mimeTypeSet = set;
        for (MimeType mimeType : set) {
            if (MimeType.ofVideo().contains(mimeType)) {
                this.isLoadVideo = true;
            }
            if (MimeType.ofImage().contains(mimeType)) {
                this.isLoadImage = true;
            }
        }
        return this;
    }

    public void loadMediaSets(MediaSetProvider mediaSetProvider) {
        this.mediaSetProvider = mediaSetProvider;
        this.mLoaderManager.initLoader(1, null, this);
    }

    public static MediaSetsDataSource create(FragmentActivity fragmentActivity) {
        return new MediaSetsDataSource(fragmentActivity);
    }

    private MediaSetsDataSource(FragmentActivity fragmentActivity) {
        WeakReference<FragmentActivity> weakReference = new WeakReference<>(fragmentActivity);
        this.mContext = weakReference;
        this.mLoaderManager = LoaderManager.getInstance(weakReference.get());
    }

    @Override // androidx.loader.app.LoaderManager.LoaderCallbacks
    public Loader<Cursor> onCreateLoader(int i, Bundle bundle) {
        return MediaSetsLoader.create(this.mContext.get(), this.mimeTypeSet, this.isLoadVideo, this.isLoadImage);
    }

    @Override // androidx.loader.app.LoaderManager.LoaderCallbacks
    public void onLoadFinished(Loader<Cursor> loader, Cursor cursor) {
        FragmentActivity fragmentActivity = this.mContext.get();
        if (fragmentActivity == null) {
            return;
        }
        ArrayList<ImageSet> arrayList = new ArrayList<>();
        if (!fragmentActivity.isDestroyed() && cursor.moveToFirst() && !cursor.isClosed()) {
            do {
                ImageSet imageSet = new ImageSet();
                imageSet.id = getString(cursor, "bucket_id");
                imageSet.name = getString(cursor, "bucket_display_name");
                imageSet.coverPath = getString(cursor, "uri");
                imageSet.count = getInt(cursor, StatsDataManager.COUNT);
                arrayList.add(imageSet);
                if (fragmentActivity.isDestroyed() || !cursor.moveToNext()) {
                    break;
                }
            } while (!cursor.isClosed());
        }
        MediaSetProvider mediaSetProvider = this.mediaSetProvider;
        if (mediaSetProvider != null) {
            mediaSetProvider.providerMediaSets(arrayList);
        }
        LoaderManager loaderManager = this.mLoaderManager;
        if (loaderManager != null) {
            loaderManager.destroyLoader(1);
        }
    }

    private int getInt(Cursor cursor, String str) {
        int iHasColumn = hasColumn(cursor, str);
        if (iHasColumn != -1) {
            return cursor.getInt(iHasColumn);
        }
        return 0;
    }

    private String getString(Cursor cursor, String str) {
        int iHasColumn = hasColumn(cursor, str);
        return iHasColumn != -1 ? cursor.getString(iHasColumn) : "";
    }

    private int hasColumn(Cursor cursor, String str) {
        if (cursor.isClosed()) {
            return -1;
        }
        try {
            return cursor.getColumnIndexOrThrow(str);
        } catch (Exception unused) {
            return -1;
        }
    }
}
