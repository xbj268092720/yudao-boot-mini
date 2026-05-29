package com.ypx.imagepicker.data;

import android.database.Cursor;
import android.net.Uri;
import android.os.Bundle;
import androidx.fragment.app.FragmentActivity;
import androidx.loader.app.LoaderManager;
import androidx.loader.content.Loader;
import com.android.vending.expansion.zipfile.APEZProvider;
import com.ypx.imagepicker.R;
import com.ypx.imagepicker.bean.ImageItem;
import com.ypx.imagepicker.bean.ImageSet;
import com.ypx.imagepicker.bean.MimeType;
import com.ypx.imagepicker.bean.selectconfig.BaseSelectConfig;
import com.ypx.imagepicker.utils.PBitmapUtils;
import com.ypx.imagepicker.utils.PDateUtil;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Set;

/* loaded from: classes2.dex */
public class MediaItemsDataSource implements LoaderManager.LoaderCallbacks<Cursor> {
    private static final int LOADER_ID = 2;
    private Cursor cursor;
    private WeakReference<FragmentActivity> mContext;
    private LoaderManager mLoaderManager;
    private MediaItemProvider mediaItemProvider;
    private MediaItemPreloadProvider preloadProvider;
    private ImageSet set;
    private Thread thread;
    private int preloadSize = 40;
    private Set<MimeType> mimeTypeSet = MimeType.ofAll();
    private Runnable runnable = new Runnable() { // from class: com.ypx.imagepicker.data.MediaItemsDataSource.1
        @Override // java.lang.Runnable
        public void run() {
            ImageSet imageSet;
            FragmentActivity fragmentActivity = (FragmentActivity) MediaItemsDataSource.this.mContext.get();
            ArrayList arrayList = new ArrayList();
            ArrayList<ImageItem> arrayList2 = new ArrayList<>();
            if (!fragmentActivity.isDestroyed() && !MediaItemsDataSource.this.cursor.isClosed() && MediaItemsDataSource.this.cursor.moveToFirst()) {
                do {
                    ImageItem imageItem = new ImageItem();
                    try {
                        MediaItemsDataSource mediaItemsDataSource = MediaItemsDataSource.this;
                        imageItem.id = mediaItemsDataSource.getLong(mediaItemsDataSource.cursor, APEZProvider.FILEID);
                        MediaItemsDataSource mediaItemsDataSource2 = MediaItemsDataSource.this;
                        imageItem.mimeType = mediaItemsDataSource2.getString(mediaItemsDataSource2.cursor, "mime_type");
                        MediaItemsDataSource mediaItemsDataSource3 = MediaItemsDataSource.this;
                        imageItem.displayName = mediaItemsDataSource3.getString(mediaItemsDataSource3.cursor, "_display_name");
                        try {
                            MediaItemsDataSource mediaItemsDataSource4 = MediaItemsDataSource.this;
                            imageItem.path = mediaItemsDataSource4.getString(mediaItemsDataSource4.cursor, "_data");
                        } catch (Exception unused) {
                        }
                        Uri uri = imageItem.getUri();
                        if (uri != null) {
                            imageItem.setUriPath(uri.toString());
                        }
                        if (imageItem.path == null || imageItem.path.length() == 0) {
                            imageItem.path = uri.toString();
                        }
                        MediaItemsDataSource mediaItemsDataSource5 = MediaItemsDataSource.this;
                        imageItem.width = mediaItemsDataSource5.getInt(mediaItemsDataSource5.cursor, "width");
                        MediaItemsDataSource mediaItemsDataSource6 = MediaItemsDataSource.this;
                        imageItem.height = mediaItemsDataSource6.getInt(mediaItemsDataSource6.cursor, "height");
                        imageItem.setVideo(MimeType.isVideo(imageItem.mimeType));
                        MediaItemsDataSource mediaItemsDataSource7 = MediaItemsDataSource.this;
                        imageItem.time = mediaItemsDataSource7.getLong(mediaItemsDataSource7.cursor, "date_modified");
                        imageItem.timeFormat = PDateUtil.getStrTime(fragmentActivity, imageItem.time);
                        if (imageItem.path != null && imageItem.path.length() != 0) {
                            if (imageItem.isVideo()) {
                                MediaItemsDataSource mediaItemsDataSource8 = MediaItemsDataSource.this;
                                imageItem.duration = mediaItemsDataSource8.getLong(mediaItemsDataSource8.cursor, "duration");
                                if (imageItem.duration != 0) {
                                    imageItem.durationFormat = PDateUtil.getVideoDuration(imageItem.duration);
                                    if (MediaItemsDataSource.this.set.isAllMedia()) {
                                        arrayList2.add(imageItem);
                                    }
                                }
                            } else if ((imageItem.width == 0 || imageItem.height == 0) && !imageItem.isUriPath()) {
                                int[] imageWidthHeight = PBitmapUtils.getImageWidthHeight(imageItem.path);
                                imageItem.width = imageWidthHeight[0];
                                imageItem.height = imageWidthHeight[1];
                            }
                            arrayList.add(imageItem);
                            if (MediaItemsDataSource.this.preloadProvider != null && arrayList.size() == MediaItemsDataSource.this.preloadSize) {
                                MediaItemsDataSource.this.notifyPreloadItem(fragmentActivity, arrayList);
                            }
                        }
                    } catch (Exception unused2) {
                    }
                    if (fragmentActivity.isDestroyed() || MediaItemsDataSource.this.cursor.isClosed()) {
                        break;
                    }
                } while (MediaItemsDataSource.this.cursor.moveToNext());
            }
            if (arrayList2.size() > 0) {
                imageSet = new ImageSet();
                imageSet.id = ImageSet.ID_ALL_VIDEO;
                imageSet.coverPath = arrayList2.get(0).path;
                imageSet.cover = arrayList2.get(0);
                imageSet.count = arrayList2.size();
                imageSet.imageItems = arrayList2;
                imageSet.name = fragmentActivity.getString(R.string.picker_str_folder_item_video);
            } else {
                imageSet = null;
            }
            MediaItemsDataSource.this.notifyMediaItem(fragmentActivity, arrayList, imageSet);
        }
    };

    public interface MediaItemPreloadProvider {
        void providerMediaItems(ArrayList<ImageItem> arrayList);
    }

    public interface MediaItemProvider {
        void providerMediaItems(ArrayList<ImageItem> arrayList, ImageSet imageSet);
    }

    @Override // androidx.loader.app.LoaderManager.LoaderCallbacks
    public void onLoaderReset(Loader<Cursor> loader) {
    }

    public MediaItemsDataSource setMimeTypeSet(BaseSelectConfig baseSelectConfig) {
        this.mimeTypeSet = baseSelectConfig.getMimeTypes();
        return this;
    }

    public MediaItemsDataSource setMimeTypeSet(Set<MimeType> set) {
        this.mimeTypeSet = set;
        return this;
    }

    public MediaItemsDataSource preloadSize(int i) {
        this.preloadSize = i;
        return this;
    }

    public void loadMediaItems(MediaItemProvider mediaItemProvider) {
        this.mediaItemProvider = mediaItemProvider;
        this.mLoaderManager.initLoader(2, null, this);
    }

    public static MediaItemsDataSource create(FragmentActivity fragmentActivity, ImageSet imageSet) {
        return new MediaItemsDataSource(fragmentActivity, imageSet);
    }

    private MediaItemsDataSource(FragmentActivity fragmentActivity, ImageSet imageSet) {
        this.set = imageSet;
        WeakReference<FragmentActivity> weakReference = new WeakReference<>(fragmentActivity);
        this.mContext = weakReference;
        this.mLoaderManager = LoaderManager.getInstance(weakReference.get());
    }

    @Override // androidx.loader.app.LoaderManager.LoaderCallbacks
    public Loader<Cursor> onCreateLoader(int i, Bundle bundle) {
        FragmentActivity fragmentActivity = this.mContext.get();
        if (fragmentActivity == null) {
            return null;
        }
        return MediaItemsLoader.newInstance(fragmentActivity, this.set, this.mimeTypeSet);
    }

    @Override // androidx.loader.app.LoaderManager.LoaderCallbacks
    public void onLoadFinished(Loader<Cursor> loader, Cursor cursor) {
        if (((this.mContext.get() == null) || (cursor == null)) || cursor.isClosed()) {
            return;
        }
        this.cursor = cursor;
        Thread thread = this.thread;
        if (thread == null || !thread.isAlive()) {
            Thread thread2 = new Thread(this.runnable);
            this.thread = thread2;
            thread2.start();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void notifyPreloadItem(final FragmentActivity fragmentActivity, final ArrayList<ImageItem> arrayList) {
        fragmentActivity.runOnUiThread(new Runnable() { // from class: com.ypx.imagepicker.data.MediaItemsDataSource.2
            @Override // java.lang.Runnable
            public void run() {
                if (fragmentActivity.isDestroyed()) {
                    return;
                }
                MediaItemsDataSource.this.preloadProvider.providerMediaItems(arrayList);
                MediaItemsDataSource.this.preloadProvider = null;
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void notifyMediaItem(final FragmentActivity fragmentActivity, final ArrayList<ImageItem> arrayList, final ImageSet imageSet) {
        fragmentActivity.runOnUiThread(new Runnable() { // from class: com.ypx.imagepicker.data.MediaItemsDataSource.3
            @Override // java.lang.Runnable
            public void run() {
                if (fragmentActivity.isDestroyed()) {
                    return;
                }
                if (MediaItemsDataSource.this.mediaItemProvider != null) {
                    MediaItemsDataSource.this.mediaItemProvider.providerMediaItems(arrayList, imageSet);
                }
                if (MediaItemsDataSource.this.mLoaderManager != null) {
                    MediaItemsDataSource.this.mLoaderManager.destroyLoader(2);
                }
            }
        });
    }

    public void setPreloadProvider(MediaItemPreloadProvider mediaItemPreloadProvider) {
        this.preloadProvider = mediaItemPreloadProvider;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public long getLong(Cursor cursor, String str) {
        int iHasColumn = hasColumn(cursor, str);
        if (iHasColumn != -1) {
            return cursor.getLong(iHasColumn);
        }
        return 0L;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public int getInt(Cursor cursor, String str) {
        int iHasColumn = hasColumn(cursor, str);
        if (iHasColumn != -1) {
            return cursor.getInt(iHasColumn);
        }
        return 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public String getString(Cursor cursor, String str) {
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
