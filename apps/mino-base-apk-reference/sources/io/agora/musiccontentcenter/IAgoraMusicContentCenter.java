package io.agora.musiccontentcenter;

import io.agora.musiccontentcenter.internal.MusicContentCenterImpl;
import io.agora.rtc2.RtcEngine;

/* loaded from: classes2.dex */
public abstract class IAgoraMusicContentCenter {
    private static IAgoraMusicContentCenter mInstance;

    class MusicCacheStatusType {
        public static final int MUSIC_CACHE_STATUS_TYPE_CACHED = 0;
        public static final int MUSIC_CACHE_STATUS_TYPE_CACHING = 1;

        private MusicCacheStatusType() {
        }
    }

    class MusicContentCenterStateReason {
        public static final int MUSIC_CONTENT_CENTER_STATE_REASON_ERROR = 1;
        public static final int MUSIC_CONTENT_CENTER_STATE_REASON_GATEWAY = 2;
        public static final int MUSIC_CONTENT_CENTER_STATE_REASON_HTTP_INTERNAL = 7;
        public static final int MUSIC_CONTENT_CENTER_STATE_REASON_INTERNAL_DATA_PARSE = 4;
        public static final int MUSIC_CONTENT_CENTER_STATE_REASON_MUSIC_DECRYPTION = 6;
        public static final int MUSIC_CONTENT_CENTER_STATE_REASON_MUSIC_LOADING = 5;
        public static final int MUSIC_CONTENT_CENTER_STATE_REASON_OK = 0;
        public static final int MUSIC_CONTENT_CENTER_STATE_REASON_PERMISSION_AND_RESOURCE = 3;

        private MusicContentCenterStateReason() {
        }
    }

    class PreloadState {
        public static final int PRELOAD_STATE_COMPLETED = 0;
        public static final int PRELOAD_STATE_FAILED = 1;
        public static final int PRELOAD_STATE_PRELOADING = 2;
        public static final int PRELOAD_STATE_REMOVED = 3;

        private PreloadState() {
        }
    }

    public static synchronized IAgoraMusicContentCenter create(RtcEngine rtcEngine) {
        if (mInstance == null) {
            mInstance = new MusicContentCenterImpl(rtcEngine);
        }
        return mInstance;
    }

    public static synchronized void destroy() {
        IAgoraMusicContentCenter iAgoraMusicContentCenter = mInstance;
        if (iAgoraMusicContentCenter == null) {
            return;
        }
        iAgoraMusicContentCenter.doDestroy();
        mInstance = null;
    }

    public abstract IAgoraMusicPlayer createMusicPlayer();

    public abstract int destroyMusicPlayer(IAgoraMusicPlayer player);

    protected abstract void doDestroy();

    public abstract MusicCacheInfo[] getCaches();

    public abstract long getInternalSongCode(long songCode, String jsonOption);

    public abstract String getLyric(long songCode, int lyricType);

    public abstract String getMusicCharts();

    public String getMusicCollectionByMusicChartId(int musicChartId, int page, int pageSize) {
        return getMusicCollectionByMusicChartId(musicChartId, page, pageSize, null);
    }

    public abstract String getMusicCollectionByMusicChartId(int musicChartId, int page, int pageSize, String jsonOption);

    public abstract String getSongSimpleInfo(long songCode);

    public abstract int initialize(MusicContentCenterConfiguration configuration);

    public abstract int isPreloaded(long songCode);

    @Deprecated
    public abstract int preload(long songCode, String jsonOption);

    public abstract String preload(long songCode);

    public abstract int registerEventHandler(IMusicContentCenterEventHandler eventHandler);

    public abstract int removeCache(long songCode);

    public abstract int renewToken(String token);

    public String searchMusic(String keyword, int page, int pageSize) {
        return searchMusic(keyword, page, pageSize, null);
    }

    public abstract String searchMusic(String keyword, int page, int pageSize, String jsonOption);

    public abstract int unregisterEventHandler();
}
