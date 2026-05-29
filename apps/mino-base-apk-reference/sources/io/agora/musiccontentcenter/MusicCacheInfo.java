package io.agora.musiccontentcenter;

/* loaded from: classes2.dex */
public class MusicCacheInfo {
    public long songCode;
    public int status;

    public MusicCacheInfo() {
    }

    public MusicCacheInfo(long songCode, int status) {
        this.songCode = songCode;
        this.status = status;
    }

    public long getSongCode() {
        return this.songCode;
    }

    public int getStatus() {
        return this.status;
    }

    public String toString() {
        return "MusicCacheInfo{songCode=" + this.songCode + ", status=" + this.status + '}';
    }
}
