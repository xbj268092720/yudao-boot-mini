package com.renderheads.AVPro.Video;

import android.content.Context;
import android.content.res.AssetFileDescriptor;
import android.media.MediaExtractor;
import android.media.MediaFormat;
import android.media.MediaPlayer;
import android.media.PlaybackParams;
import android.net.Uri;
import android.os.Build;
import android.util.Log;
import android.view.Surface;
import com.android.vending.expansion.zipfile.ZipResourceFile;
import com.renderheads.AVPro.Video.Player_Base;
import java.io.FileDescriptor;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.UnsupportedEncodingException;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.Random;
import org.json.JSONObject;

/* loaded from: classes2.dex */
public class Player_MediaPlayer extends Player_Base implements MediaPlayer.OnPreparedListener, MediaPlayer.OnVideoSizeChangedListener, MediaPlayer.OnInfoListener, MediaPlayer.OnErrorListener, MediaPlayer.OnCompletionListener, MediaPlayer.OnBufferingUpdateListener, MediaPlayer.OnSeekCompleteListener {
    private long m_FirstTimeStamp;
    private MediaExtractor m_MediaExtractor;
    private MediaPlayer m_MediaPlayer;
    private MediaPlayer.TrackInfo[] m_aTrackInfo;
    private boolean m_bGotFirstTimeStamp;

    public Player_MediaPlayer(int i, Random random, boolean z) {
        super(i, random, z);
        this.m_FirstTimeStamp = 0L;
        this.m_bGotFirstTimeStamp = false;
        this.m_aTrackInfo = null;
    }

    private static Map<String, String> GetJsonAsMap(String str) {
        HashMap map = new HashMap();
        try {
            JSONObject jSONObject = new JSONObject(str);
            Iterator<String> itKeys = jSONObject.keys();
            while (itKeys.hasNext()) {
                String next = itKeys.next();
                map.put(next, jSONObject.getString(next));
            }
            return map;
        } catch (Exception e) {
            throw new RuntimeException("Couldn't parse json:" + str, e);
        }
    }

    private MediaPlayer.TrackInfo GetTrackInfo(int i, int i2) {
        MediaPlayer.TrackInfo[] trackInfoArr = this.m_aTrackInfo;
        if (trackInfoArr == null) {
            return null;
        }
        int i3 = 0;
        for (MediaPlayer.TrackInfo trackInfo : trackInfoArr) {
            if (trackInfo != null && trackInfo.getTrackType() == i) {
                if (i3 == i2) {
                    return trackInfo;
                }
                i3++;
            }
        }
        return null;
    }

    private void ResetPlaybackFrameRate() {
        this.m_DisplayRate_FrameRate = 0.0f;
        this.m_DisplayRate_NumberFrames = 0L;
        this.m_DisplayRate_LastSystemTimeMS = System.nanoTime();
    }

    private void UpdateGetDuration() {
        if (this.m_MediaPlayer != null) {
            this.m_DurationMs = r0.getDuration();
        }
        AVPLog.Debug("Video duration is: " + this.m_DurationMs + "ms", new Object[0]);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setMediaPlayerDataSourceFromZip(String str, String str2, long j) throws Throwable {
        if (this.m_MediaPlayer == null) {
            return;
        }
        FileInputStream fileInputStream = null;
        try {
            ZipResourceFile zipResourceFile = new ZipResourceFile(str);
            FileInputStream fileInputStream2 = new FileInputStream(str);
            try {
                FileDescriptor fd = fileInputStream2.getFD();
                ZipResourceFile.ZipEntryRO zipEntryROZipFindFile = zipFindFile(zipResourceFile, str2);
                this.m_MediaPlayer.setDataSource(fd, zipEntryROZipFindFile.mOffset + j, zipEntryROZipFindFile.mUncompressedLength - j);
                MediaExtractor mediaExtractor = this.m_MediaExtractor;
                if (mediaExtractor != null) {
                    try {
                        mediaExtractor.setDataSource(fd, zipEntryROZipFindFile.mOffset + j, zipEntryROZipFindFile.mUncompressedLength - j);
                    } catch (IOException unused) {
                        this.m_MediaExtractor.release();
                        this.m_MediaExtractor = null;
                    }
                }
                fileInputStream2.close();
            } catch (Throwable th) {
                th = th;
                fileInputStream = fileInputStream2;
                if (fileInputStream != null) {
                    fileInputStream.close();
                }
                throw th;
            }
        } catch (Throwable th2) {
            th = th2;
        }
    }

    private static ZipResourceFile.ZipEntryRO zipFindFile(ZipResourceFile zipResourceFile, String str) {
        for (ZipResourceFile.ZipEntryRO zipEntryRO : zipResourceFile.getAllEntries()) {
            if (zipEntryRO.mFileName.equals(str)) {
                return zipEntryRO;
            }
        }
        throw new RuntimeException(String.format("File \"%s\"not found in zip", str));
    }

    @Override // com.renderheads.AVPro.Video.Player_Base
    public void AddMediaToCache(String str, String str2, double d, int i, int i2) {
    }

    @Override // com.renderheads.AVPro.Video.Player_Base
    public void AddMediaToCache(String str, String str2, double d, int i, int i2, double d2, int i3, int i4) {
    }

    @Override // com.renderheads.AVPro.Video.Player_Base
    public boolean CanPlay() {
        int i = this.m_VideoState;
        return i == 6 || i == 7 || i == 5 || i == 8;
    }

    @Override // com.renderheads.AVPro.Video.Player_Base
    public void CancelDownloadOfMediaToCache(String str) {
    }

    @Override // com.renderheads.AVPro.Video.Player_Base
    public void CloseVideoOnPlayer() throws IllegalStateException {
        AVPLog.Debug("CloseVideoOnPlayer() CALLED | m_VideoState = " + this.m_VideoState, new Object[0]);
        if (this.m_VideoState >= 3) {
            _pause();
            _stop();
        }
        MediaExtractor mediaExtractor = this.m_MediaExtractor;
        if (mediaExtractor != null) {
            mediaExtractor.release();
            this.m_MediaExtractor = null;
        }
        this.m_aTrackInfo = null;
        this.m_FirstTimeStamp = 0L;
        this.m_bGotFirstTimeStamp = false;
        if (this.m_MediaPlayer == null) {
            this.m_iCurrentOpenCloseCommand.set(-1);
        } else {
            this.m_VideoState = -1;
            new Thread(new Runnable() { // from class: com.renderheads.AVPro.Video.Player_MediaPlayer.1
                @Override // java.lang.Runnable
                public final void run() {
                    if (Player_MediaPlayer.this.m_MediaPlayer != null) {
                        Player_MediaPlayer.this.m_MediaPlayer.reset();
                    }
                    Player_MediaPlayer.this.m_iCurrentOpenCloseCommand.set(-1);
                }
            }).start();
        }
    }

    @Override // com.renderheads.AVPro.Video.Player_Base
    public void DeinitializeVideoPlayer() throws IllegalStateException {
        MediaPlayer mediaPlayer = this.m_MediaPlayer;
        if (mediaPlayer != null) {
            mediaPlayer.setSurface(null);
            this.m_MediaPlayer.stop();
            this.m_MediaPlayer.reset();
            this.m_MediaPlayer.release();
            this.m_MediaPlayer = null;
        }
    }

    @Override // com.renderheads.AVPro.Video.Player_Base
    public int GetAudioBufferedSampleCount() {
        return 0;
    }

    @Override // com.renderheads.AVPro.Video.Player_Base
    public float GetBufferingProgressPercent() {
        return this.m_fBufferingProgressPercent;
    }

    @Override // com.renderheads.AVPro.Video.Player_Base
    public double[] GetCachedMediaStatus(String str) {
        double[] dArr = this.m_aCachedStatusReturn;
        dArr[1] = 0.0d;
        dArr[0] = 0.0d;
        return dArr;
    }

    @Override // com.renderheads.AVPro.Video.Player_Base
    public double GetCurrentAbsoluteTimestamp() {
        return 0.0d;
    }

    @Override // com.renderheads.AVPro.Video.Player_Base
    public double GetCurrentTimeS() {
        int i;
        MediaPlayer mediaPlayer = this.m_MediaPlayer;
        if (mediaPlayer == null || (i = this.m_VideoState) < 3 || i > 8) {
            return 0.0d;
        }
        long currentPosition = mediaPlayer.getCurrentPosition();
        long j = this.m_DurationMs;
        if (currentPosition > j && j > 0) {
            currentPosition = j;
        }
        return currentPosition * 0.001d;
    }

    @Override // com.renderheads.AVPro.Video.Player_Base
    public float[] GrabAudio(int i, int i2) {
        return null;
    }

    @Override // com.renderheads.AVPro.Video.Player_Base
    public boolean InitialisePlayer(boolean z, int i, int i2, int i3, int i4, boolean z2, int i5, int i6, int i7, int i8, double d, float f, float f2, boolean z3) {
        this.m_MediaPlayer = new MediaPlayer();
        this.m_aTrackInfo = null;
        this.m_iAudioSubsystem = i;
        return true;
    }

    @Override // com.renderheads.AVPro.Video.Player_Base
    public void InternalUpdateAudioTrackInfoNew(int i) throws UnsupportedEncodingException {
        MediaFormat format;
        if (i >= 0) {
            Player_Base.TrackInfoForReturn[] trackInfoForReturnArr = this.m_aAudioTrackInfo;
            if (i >= trackInfoForReturnArr.length) {
                return;
            }
            byte[] bytes = null;
            trackInfoForReturnArr[i].m_aPart1[0] = null;
            trackInfoForReturnArr[i].m_aPart1[1] = null;
            double[] dArr = trackInfoForReturnArr[i].m_aPart2;
            dArr[0] = 0.0d;
            dArr[1] = 0.0d;
            dArr[2] = 0.0d;
            dArr[3] = 0.0d;
            MediaPlayer.TrackInfo trackInfoGetTrackInfo = GetTrackInfo(2, i);
            if (trackInfoGetTrackInfo != null && (format = trackInfoGetTrackInfo.getFormat()) != null) {
                try {
                    byte[][] bArr = this.m_aAudioTrackInfo[i].m_aPart1;
                    if (trackInfoGetTrackInfo.getLanguage() != null) {
                        bytes = trackInfoGetTrackInfo.getLanguage().getBytes("UTF-16LE");
                    }
                    bArr[1] = bytes;
                } catch (UnsupportedEncodingException e) {
                    AVPLog.Debug("[AVProVideo] : InternalUpdateAudioTrackInfoNew : getBytes has thrown an exception : {0}", e.toString());
                }
                double[] dArr2 = this.m_aAudioTrackInfo[i].m_aPart2;
                dArr2[0] = 1.0d;
                dArr2[1] = format.getInteger("bitrate");
                this.m_aAudioTrackInfo[i].m_aPart2[2] = format.getInteger("sample-rate");
                this.m_aAudioTrackInfo[i].m_aPart2[3] = format.getInteger("channel-count");
            }
            AVPLog.Debug("InternalUpdateAudioTrackInfoNew: uid = " + i + " | estimatedDataRate = " + this.m_aAudioTrackInfo[i].m_aPart2[1] + " | sampleRate = " + this.m_aAudioTrackInfo[i].m_aPart2[2] + " | channelCount = " + this.m_aAudioTrackInfo[i].m_aPart2[3], new Object[0]);
        }
    }

    @Override // com.renderheads.AVPro.Video.Player_Base
    public void InternalUpdateTextTrackInfoNew(int i) throws UnsupportedEncodingException {
        MediaFormat format;
        if (i >= 0) {
            Player_Base.TrackInfoForReturn[] trackInfoForReturnArr = this.m_aTextTrackInfo;
            if (i >= trackInfoForReturnArr.length) {
                return;
            }
            byte[] bytes = null;
            trackInfoForReturnArr[i].m_aPart1[0] = null;
            trackInfoForReturnArr[i].m_aPart1[1] = null;
            double[] dArr = trackInfoForReturnArr[i].m_aPart2;
            dArr[0] = 0.0d;
            dArr[1] = 0.0d;
            MediaPlayer.TrackInfo trackInfoGetTrackInfo = GetTrackInfo(3, i);
            if (trackInfoGetTrackInfo != null && (format = trackInfoGetTrackInfo.getFormat()) != null) {
                try {
                    byte[][] bArr = this.m_aTextTrackInfo[i].m_aPart1;
                    if (trackInfoGetTrackInfo.getLanguage() != null) {
                        bytes = trackInfoGetTrackInfo.getLanguage().getBytes("UTF-16LE");
                    }
                    bArr[1] = bytes;
                } catch (UnsupportedEncodingException e) {
                    AVPLog.Debug("InternalUpdateTextTrackInfoNew : getBytes has thrown an exception : {0}", e.toString());
                }
                double[] dArr2 = this.m_aTextTrackInfo[i].m_aPart2;
                dArr2[0] = 1.0d;
                dArr2[1] = format.getInteger("bitrate");
            }
            AVPLog.Debug("InternalUpdateTextTrackInfoNew: uid = " + i + " | estimatedDataRate = " + this.m_aTextTrackInfo[i].m_aPart2[1], new Object[0]);
        }
    }

    @Override // com.renderheads.AVPro.Video.Player_Base
    public void InternalUpdateVideoTrackInfoNew(int i) throws UnsupportedEncodingException {
        if (i >= 0) {
            Player_Base.TrackInfoForReturn[] trackInfoForReturnArr = this.m_aVideoTrackInfo;
            if (i >= trackInfoForReturnArr.length) {
                return;
            }
            byte[] bytes = null;
            trackInfoForReturnArr[i].m_aPart1[0] = null;
            trackInfoForReturnArr[i].m_aPart1[1] = null;
            double[] dArr = trackInfoForReturnArr[i].m_aPart2;
            dArr[0] = 0.0d;
            dArr[1] = 0.0d;
            dArr[2] = GetWidth();
            this.m_aVideoTrackInfo[i].m_aPart2[3] = GetHeight();
            double[] dArr2 = this.m_aVideoTrackInfo[i].m_aPart2;
            dArr2[4] = 0.0d;
            dArr2[5] = 0.0d;
            MediaPlayer.TrackInfo trackInfoGetTrackInfo = GetTrackInfo(1, i);
            if ((trackInfoGetTrackInfo != null ? trackInfoGetTrackInfo.getFormat() : null) != null) {
                try {
                    byte[][] bArr = this.m_aVideoTrackInfo[i].m_aPart1;
                    if (trackInfoGetTrackInfo.getLanguage() != null) {
                        bytes = trackInfoGetTrackInfo.getLanguage().getBytes("UTF-16LE");
                    }
                    bArr[1] = bytes;
                } catch (UnsupportedEncodingException e) {
                    AVPLog.Error("InternalUpdateVideoTrackInfoNew: Error getting video track name for track id = " + i + " | " + e.toString(), new Object[0]);
                }
                double[] dArr3 = this.m_aVideoTrackInfo[i].m_aPart2;
                dArr3[0] = 1.0d;
                dArr3[2] = r5.getInteger("width");
                this.m_aVideoTrackInfo[i].m_aPart2[3] = r5.getInteger("height");
                this.m_aVideoTrackInfo[i].m_aPart2[4] = r5.getFloat("frame-rate");
                this.m_aVideoTrackInfo[i].m_aPart2[5] = r5.getInteger("rotation-degrees");
            }
            AVPLog.Debug("InternalUpdateVideoTrackInfoNew: uid = " + i + " | width = " + this.m_aVideoTrackInfo[i].m_aPart2[2] + " | height = " + this.m_aVideoTrackInfo[i].m_aPart2[3] + " | framerate = " + this.m_aVideoTrackInfo[i].m_aPart2[4] + " | rotation = " + this.m_aVideoTrackInfo[i].m_aPart2[5], new Object[0]);
        }
    }

    @Override // com.renderheads.AVPro.Video.Player_Base
    public boolean IsFinished() {
        return this.m_VideoState == 8;
    }

    @Override // com.renderheads.AVPro.Video.Player_Base
    public boolean IsMediaCachingSupported() {
        return false;
    }

    @Override // com.renderheads.AVPro.Video.Player_Base
    public boolean IsPaused() {
        return this.m_VideoState == 7;
    }

    @Override // com.renderheads.AVPro.Video.Player_Base
    public boolean IsPlaying() {
        return this.m_VideoState == 5;
    }

    @Override // com.renderheads.AVPro.Video.Player_Base
    public boolean IsSeeking() {
        int i = this.m_VideoState;
        return i == 2 || i == 4;
    }

    @Override // com.renderheads.AVPro.Video.Player_Base
    public boolean OpenVideoFromFileInternal(final String str, final long j, final String str2, int i, int i2, int i3, int i4, boolean z, boolean z2, boolean z3) {
        AVPLog.Debug("OpenVideoFromFileInternal: filepath = " + str, new Object[0]);
        if (this.m_MediaPlayer != null) {
            new Thread(new Runnable() { // from class: com.renderheads.AVPro.Video.Player_MediaPlayer.2
                /* JADX WARN: Removed duplicated region for block: B:56:0x01df  */
                /* JADX WARN: Removed duplicated region for block: B:96:? A[Catch: IOException -> 0x01e1, SYNTHETIC, TRY_LEAVE, TryCatch #6 {IOException -> 0x01e1, blocks: (B:29:0x012a, B:50:0x01d4, B:43:0x0176, B:57:0x01e0), top: B:86:0x012a, outer: #3 }] */
                @Override // java.lang.Runnable
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                */
                public final void run() throws Throwable {
                    int i5;
                    FileInputStream fileInputStream;
                    AVPLog.Debug("OpenVideoFromFileInternal: top of opening thread", new Object[0]);
                    Player_MediaPlayer.this.m_aTrackInfo = null;
                    Player_MediaPlayer.this.m_FirstTimeStamp = 0L;
                    Player_MediaPlayer.this.m_bGotFirstTimeStamp = false;
                    try {
                        String lowerCase = str.toLowerCase();
                        if (lowerCase.startsWith("http://") || lowerCase.startsWith("https://") || lowerCase.startsWith("rtmp://") || lowerCase.startsWith("rtsp://")) {
                            String str3 = str2;
                            if (str3 == null || str3.isEmpty()) {
                                Player_MediaPlayer.this.m_MediaPlayer.setDataSource(str);
                                AVPLog.Debug("Playing remote file via URI", new Object[0]);
                            } else {
                                MediaPlayer mediaPlayer = Player_MediaPlayer.this.m_MediaPlayer;
                                Context context = Player_MediaPlayer.this.m_Context;
                                Uri uri = Uri.parse(str);
                                Player_MediaPlayer player_MediaPlayer = Player_MediaPlayer.this;
                                mediaPlayer.setDataSource(context, uri, player_MediaPlayer.GetStringAsMap(str2, player_MediaPlayer.m_KeyServerAuthToken));
                                AVPLog.Debug("Playing remote file via URI with header", new Object[0]);
                            }
                            Player_MediaPlayer.this.m_bIsStream = true;
                        } else {
                            String strSubstring = str;
                            if (strSubstring.startsWith("file:/")) {
                                strSubstring = str.substring(6);
                            }
                            try {
                                int iLastIndexOf = strSubstring.lastIndexOf(".obb!/");
                                if (iLastIndexOf <= -1) {
                                    throw new IOException("Not an obb file");
                                }
                                int i6 = iLastIndexOf + 6;
                                String strSubstring2 = strSubstring.substring(11, iLastIndexOf + 4);
                                String strSubstring3 = strSubstring.substring(i6);
                                AVPLog.Debug("setMediaPlayerDataSourceFromZip: zipPathName: " + strSubstring2, new Object[0]);
                                AVPLog.Debug("setMediaPlayerDataSourceFromZip: zipFileName: " + strSubstring3, new Object[0]);
                                Player_MediaPlayer.this.setMediaPlayerDataSourceFromZip(strSubstring2, strSubstring3, j);
                                AVPLog.Debug("Playing via setMediaPlayerDataSourceFromZip method", new Object[0]);
                            } catch (IOException unused) {
                                AVPLog.Debug("Failed to play via obb/zip method", new Object[0]);
                                try {
                                    AssetFileDescriptor assetFileDescriptorOpenFd = Player_MediaPlayer.this.m_Context.getAssets().openFd(strSubstring.substring(strSubstring.lastIndexOf("/assets/") + 8));
                                    if (assetFileDescriptorOpenFd != null) {
                                        Player_MediaPlayer.this.m_MediaPlayer.setDataSource(assetFileDescriptorOpenFd.getFileDescriptor(), assetFileDescriptorOpenFd.getStartOffset() + j, assetFileDescriptorOpenFd.getLength() - j);
                                        Player_MediaPlayer.this.m_MediaExtractor = new MediaExtractor();
                                        try {
                                            Player_MediaPlayer.this.m_MediaExtractor.setDataSource(assetFileDescriptorOpenFd.getFileDescriptor(), assetFileDescriptorOpenFd.getStartOffset() + j, assetFileDescriptorOpenFd.getLength() - j);
                                        } catch (IOException unused2) {
                                            Player_MediaPlayer.this.m_MediaExtractor.release();
                                            Player_MediaPlayer.this.m_MediaExtractor = null;
                                        }
                                    }
                                } catch (IOException unused3) {
                                    AVPLog.Debug("Failed to play via AssetManager method", new Object[0]);
                                    try {
                                        if (j == 0) {
                                            try {
                                                fileInputStream = new FileInputStream(strSubstring);
                                                FileDescriptor fd = fileInputStream.getFD();
                                                Player_MediaPlayer.this.m_MediaPlayer.setDataSource(fd);
                                                AVPLog.Debug("Playing with NO offset via file descriptor method", new Object[0]);
                                                Player_MediaPlayer.this.m_MediaExtractor = new MediaExtractor();
                                                try {
                                                    Player_MediaPlayer.this.m_MediaExtractor.setDataSource(fd);
                                                } catch (IOException unused4) {
                                                    Player_MediaPlayer.this.m_MediaExtractor.release();
                                                    Player_MediaPlayer.this.m_MediaExtractor = null;
                                                }
                                                fileInputStream.close();
                                            } catch (Throwable th) {
                                                th = th;
                                            }
                                        } else {
                                            try {
                                                fileInputStream = new FileInputStream(strSubstring);
                                                try {
                                                    FileDescriptor fd2 = fileInputStream.getFD();
                                                    Player_MediaPlayer.this.m_MediaPlayer.setDataSource(fd2, j, fileInputStream.getChannel().size() - j);
                                                    AVPLog.Debug("Playing with offset via file descriptor method", new Object[0]);
                                                    Player_MediaPlayer.this.m_MediaExtractor = new MediaExtractor();
                                                    try {
                                                        Player_MediaPlayer.this.m_MediaExtractor.setDataSource(fd2, j, fileInputStream.getChannel().size() - j);
                                                    } catch (IOException unused5) {
                                                        Player_MediaPlayer.this.m_MediaExtractor.release();
                                                        Player_MediaPlayer.this.m_MediaExtractor = null;
                                                    }
                                                    fileInputStream.close();
                                                } catch (Throwable th2) {
                                                    th = th2;
                                                    if (fileInputStream == null) {
                                                        fileInputStream.close();
                                                    }
                                                }
                                            } finally {
                                                th = th;
                                                if (fileInputStream == null) {
                                                }
                                            }
                                        }
                                    } catch (IOException unused6) {
                                        AVPLog.Debug("Failed to play via File method", new Object[0]);
                                        Uri uri2 = Uri.parse("file:/" + strSubstring);
                                        Player_MediaPlayer.this.m_MediaPlayer.setDataSource(Player_MediaPlayer.this.m_Context, uri2);
                                        AVPLog.Debug("Playing via URI method", new Object[0]);
                                        Player_MediaPlayer.this.m_MediaExtractor = new MediaExtractor();
                                        try {
                                            Player_MediaPlayer.this.m_MediaExtractor.setDataSource(Player_MediaPlayer.this.m_Context, uri2, (Map<String, String>) null);
                                        } catch (IOException unused7) {
                                            Player_MediaPlayer.this.m_MediaExtractor.release();
                                            Player_MediaPlayer.this.m_MediaExtractor = null;
                                        }
                                    }
                                }
                            }
                        }
                        Player_MediaPlayer.this.m_MediaPlayer.setOnPreparedListener(this);
                        Player_MediaPlayer.this.m_MediaPlayer.setOnVideoSizeChangedListener(this);
                        Player_MediaPlayer.this.m_MediaPlayer.setOnErrorListener(this);
                        Player_MediaPlayer.this.m_MediaPlayer.setOnCompletionListener(this);
                        Player_MediaPlayer.this.m_MediaPlayer.setOnBufferingUpdateListener(this);
                        Player_MediaPlayer.this.m_MediaPlayer.setOnInfoListener(this);
                        Player_MediaPlayer.this.m_MediaPlayer.setLooping(Player_MediaPlayer.this.m_bLooping);
                        Player_MediaPlayer player_MediaPlayer2 = Player_MediaPlayer.this;
                        player_MediaPlayer2.m_VideoState = 2;
                        player_MediaPlayer2.m_bIsBuffering = true;
                        AVPLog.Debug("Setting m_bIsBuffering = true in OPEN", new Object[0]);
                        Player_MediaPlayer.this.m_MediaPlayer.prepareAsync();
                        i5 = 0;
                    } catch (IOException e) {
                        i5 = 0;
                        AVPLog.Debug("Failed to open video file: " + e, new Object[0]);
                        Player_MediaPlayer.this.m_iLastError = 100;
                    }
                    Player_MediaPlayer.this.m_iCurrentOpenCloseCommand.set(-1);
                    AVPLog.Debug("OpenVideoFromFileInternal: bottom of opening thread", new Object[i5]);
                    return;
                    if (fileInputStream == null) {
                        throw th;
                    }
                    fileInputStream.close();
                }
            }).start();
            return true;
        }
        this.m_iCurrentOpenCloseCommand.set(-1);
        return true;
    }

    @Override // com.renderheads.AVPro.Video.Player_Base
    public void PauseDownloadOfMediaToCache(String str) {
    }

    @Override // com.renderheads.AVPro.Video.Player_Base
    public void PlayerRenderUpdate() {
        super.PlayerRenderUpdate();
    }

    @Override // com.renderheads.AVPro.Video.Player_Base
    public void PlayerRendererSetup() {
        super.PlayerRendererSetup();
    }

    @Override // com.renderheads.AVPro.Video.Player_Base
    public void RemoveMediaFromCache(String str) {
    }

    @Override // com.renderheads.AVPro.Video.Player_Base
    public void ResumeDownloadOfMediaToCache(String str) {
    }

    @Override // com.renderheads.AVPro.Video.Player_Base
    public void SetFocusEnabled(boolean z) {
    }

    @Override // com.renderheads.AVPro.Video.Player_Base
    public void SetFocusProps(float f, float f2) {
    }

    @Override // com.renderheads.AVPro.Video.Player_Base
    public void SetFocusRotation(float f, float f2, float f3, float f4) {
    }

    @Override // com.renderheads.AVPro.Video.Player_Base
    public void SetHeadRotation(float f, float f2, float f3, float f4) {
    }

    @Override // com.renderheads.AVPro.Video.Player_Base
    public void SetLooping(boolean z) {
        this.m_bLooping = z;
        if (this.m_MediaPlayer != null && this.m_VideoState >= 3) {
            UpdateLooping();
        } else {
            RemoveDuplicateCommand(Player_Base.VideoCommand_SetLooping);
            AddVideoCommandInt(Player_Base.VideoCommand_SetLooping, 0);
        }
    }

    @Override // com.renderheads.AVPro.Video.Player_Base
    public void SetPlayerSurface(Surface surface) {
        MediaPlayer mediaPlayer = this.m_MediaPlayer;
        if (mediaPlayer == null) {
            AVPLog.Debug("Failed to set player surface, no player", new Object[0]);
        } else {
            mediaPlayer.setSurface(surface);
            this.m_bVideo_RenderSurfaceCreated.set(true);
        }
    }

    @Override // com.renderheads.AVPro.Video.Player_Base
    public void SetPositionTrackingEnabled(boolean z) {
    }

    @Override // com.renderheads.AVPro.Video.Player_Base
    public boolean SetPreferredVideoResolutionAndBitrate(int i, int i2, int i3) {
        return false;
    }

    @Override // com.renderheads.AVPro.Video.Player_Base
    public long UpdateAPITextureTimestampNS() {
        MediaPlayer mediaPlayer = this.m_MediaPlayer;
        if (mediaPlayer != null) {
            return mediaPlayer.getTimestamp().getAnchorMediaTimeUs() * 1000;
        }
        return 0L;
    }

    @Override // com.renderheads.AVPro.Video.Player_Base
    public void UpdateAudioVolumes() {
        float f;
        float f2 = 0.0f;
        if (this.m_AudioMuted) {
            f = 0.0f;
        } else {
            float fMax = Math.max(Math.min(Math.abs(this.m_AudioPan - 1.0f), 1.0f), 0.0f);
            float fMax2 = Math.max(Math.min(this.m_AudioPan + 1.0f, 1.0f), 0.0f);
            float f3 = this.m_AudioVolume;
            float f4 = fMax * f3;
            float f5 = fMax2 * f3;
            if (f4 > 1.0f) {
                f4 = 1.0f;
            }
            f = f5 <= 1.0f ? f5 : 1.0f;
            f2 = f4;
        }
        MediaPlayer mediaPlayer = this.m_MediaPlayer;
        if (mediaPlayer != null) {
            mediaPlayer.setVolume(f2, f);
        }
    }

    @Override // com.renderheads.AVPro.Video.Player_Base
    public void UpdateLooping() {
        MediaPlayer mediaPlayer = this.m_MediaPlayer;
        if (mediaPlayer != null) {
            mediaPlayer.setLooping(this.m_bLooping);
        }
    }

    @Override // com.renderheads.AVPro.Video.Player_Base
    public void UpdateVideoMetadata() {
    }

    @Override // com.renderheads.AVPro.Video.Player_Base
    public double[] _GetBufferedTimeRanges() {
        double[] dArr = this.m_aGetBufferedTimeRangesResult;
        dArr[0] = 0.0d;
        dArr[1] = 0.0d;
        return dArr;
    }

    @Override // com.renderheads.AVPro.Video.Player_Base
    public String _GetCurrentTextCue() {
        return "";
    }

    @Override // com.renderheads.AVPro.Video.Player_Base
    public double[] _GetSeekableTimeRanges() {
        double[] dArr = this.m_aGetSeekableTimeRangesResult;
        dArr[0] = 0.0d;
        dArr[1] = 0.0d;
        return dArr;
    }

    @Override // com.renderheads.AVPro.Video.Player_Base
    public boolean _SetAudioTrack(int i) throws IllegalStateException {
        MediaPlayer.TrackInfo[] trackInfoArr;
        if (this.m_MediaPlayer != null && (trackInfoArr = this.m_aTrackInfo) != null && i != this.m_iCurrentAudioTrackIndex) {
            for (MediaPlayer.TrackInfo trackInfo : trackInfoArr) {
                if (trackInfo != null) {
                    trackInfo.getTrackType();
                }
            }
            if (this.m_iCurrentAudioTrackIndex > -1 && i < 0) {
                MediaPlayer.TrackInfo[] trackInfoArr2 = this.m_aTrackInfo;
                int length = trackInfoArr2.length;
                int i2 = 0;
                int i3 = 0;
                int i4 = 0;
                while (true) {
                    if (i2 >= length) {
                        break;
                    }
                    MediaPlayer.TrackInfo trackInfo2 = trackInfoArr2[i2];
                    if (trackInfo2 != null && trackInfo2.getTrackType() == 2) {
                        if (i3 == this.m_iCurrentAudioTrackIndex) {
                            this.m_MediaPlayer.deselectTrack(i4);
                            this.m_iCurrentAudioTrackIndex = -1;
                            this.m_iCurrentAudioTrack_NumChannels = 0;
                            AVPLog.Debug("Deselecting Audio track", new Object[0]);
                            break;
                        }
                        i3++;
                    }
                    i4++;
                    i2++;
                }
            }
            if (i > -1 && i < this.m_iNumberAudioTracks) {
                int i5 = 0;
                int i6 = 0;
                for (MediaPlayer.TrackInfo trackInfo3 : this.m_aTrackInfo) {
                    if (trackInfo3 != null && trackInfo3.getTrackType() == 2) {
                        if (i5 == i) {
                            this.m_MediaPlayer.selectTrack(i6);
                            this.m_iCurrentAudioTrackIndex = i;
                            MediaFormat format = trackInfo3.getFormat();
                            if (format != null) {
                                this.m_iCurrentAudioTrack_NumChannels = format.getInteger("channel-count");
                            }
                            AVPLog.Debug("Selecting Audio track: " + this.m_iCurrentAudioTrackIndex + " | num channels = " + this.m_iCurrentAudioTrack_NumChannels, new Object[0]);
                            return true;
                        }
                        i5++;
                    }
                    i6++;
                }
            }
        }
        return false;
    }

    @Override // com.renderheads.AVPro.Video.Player_Base
    public boolean _SetTextTrack(int i) throws IllegalStateException {
        MediaPlayer.TrackInfo[] trackInfoArr;
        int i2;
        if (this.m_MediaPlayer == null || (trackInfoArr = this.m_aTrackInfo) == null || i == (i2 = this.m_iCurrentTextTrackIndex)) {
            return false;
        }
        if (i2 > -1 && i < 0) {
            int length = trackInfoArr.length;
            int i3 = 0;
            int i4 = 0;
            int i5 = 0;
            while (true) {
                if (i3 >= length) {
                    break;
                }
                MediaPlayer.TrackInfo trackInfo = trackInfoArr[i3];
                if (trackInfo != null && trackInfo.getTrackType() == 4) {
                    if (i4 == this.m_iCurrentTextTrackIndex) {
                        this.m_MediaPlayer.deselectTrack(i5);
                        this.m_iCurrentTextTrackIndex = -1;
                        break;
                    }
                    i4++;
                }
                i5++;
                i3++;
            }
        }
        if (i <= -1 || i >= this.m_iNumberTextTracks) {
            return false;
        }
        int i6 = 0;
        int i7 = 0;
        for (MediaPlayer.TrackInfo trackInfo2 : this.m_aTrackInfo) {
            if (trackInfo2 != null && trackInfo2.getTrackType() == 4) {
                if (i6 == i) {
                    this.m_MediaPlayer.selectTrack(i7);
                    this.m_iCurrentTextTrackIndex = i;
                    return true;
                }
                i6++;
            }
            i7++;
        }
        return false;
    }

    @Override // com.renderheads.AVPro.Video.Player_Base
    public boolean _SetVideoTrack(int i) throws IllegalStateException {
        MediaPlayer.TrackInfo[] trackInfoArr;
        if (this.m_MediaPlayer != null && (trackInfoArr = this.m_aTrackInfo) != null && i != this.m_iCurrentVideoTrackIndex && i > -1 && i < this.m_iNumberVideoTracks && trackInfoArr != null) {
            int i2 = 0;
            int i3 = 0;
            for (MediaPlayer.TrackInfo trackInfo : trackInfoArr) {
                if (trackInfo != null && trackInfo.getTrackType() == 1) {
                    if (i2 == i) {
                        this.m_MediaPlayer.selectTrack(i3);
                        this.m_iCurrentVideoTrackIndex = i;
                        return true;
                    }
                    i2++;
                }
                i3++;
            }
        }
        return false;
    }

    @Override // com.renderheads.AVPro.Video.Player_Base
    public void _pause() throws IllegalStateException {
        AVPLog.Debug("_pause called | m_VideoState = " + this.m_VideoState, new Object[0]);
        int i = this.m_VideoState;
        if (i <= 4 || i == 6 || i == 8) {
            return;
        }
        MediaPlayer mediaPlayer = this.m_MediaPlayer;
        if (mediaPlayer != null) {
            mediaPlayer.pause();
        }
        ResetPlaybackFrameRate();
        this.m_VideoState = 7;
    }

    @Override // com.renderheads.AVPro.Video.Player_Base
    public void _play() throws IllegalStateException {
        AVPLog.Debug("_play called", new Object[0]);
        MediaPlayer mediaPlayer = this.m_MediaPlayer;
        if (mediaPlayer != null) {
            mediaPlayer.start();
        }
        ResetPlaybackFrameRate();
        this.m_VideoState = 5;
    }

    @Override // com.renderheads.AVPro.Video.Player_Base
    public void _seek(long j) {
        MediaPlayer mediaPlayer = this.m_MediaPlayer;
        if (mediaPlayer != null) {
            this.m_bIsSeeking = true;
            this.m_bFinishedSeeking = false;
            mediaPlayer.seekTo(j, 3);
        }
    }

    @Override // com.renderheads.AVPro.Video.Player_Base
    public void _seekFast(long j) {
        MediaPlayer mediaPlayer = this.m_MediaPlayer;
        if (mediaPlayer != null) {
            this.m_bIsSeeking = true;
            this.m_bFinishedSeeking = false;
            mediaPlayer.seekTo(j, 0);
        }
    }

    @Override // com.renderheads.AVPro.Video.Player_Base
    public void _seekWithTolerances(long j, long j2, long j3) {
        if (j2 == Long.MAX_VALUE && j3 == Long.MAX_VALUE) {
            AVPLog.Debug("Seeking (FAST) to " + j + "ms | toleranceBeforeUs = " + j2 + "ms | toleranceAfterUs = " + j3 + "ms", new Object[0]);
            _seekFast(j);
        } else {
            AVPLog.Debug("Seeking (ACCURATE) to " + j + "ms | toleranceBeforeUs = " + j2 + "ms | toleranceAfterUs = " + j3 + "ms", new Object[0]);
            _seek(j);
        }
    }

    @Override // com.renderheads.AVPro.Video.Player_Base
    public void _setPlaybackRate(float f) throws IllegalStateException {
        if (this.m_MediaPlayer == null || this.m_VideoState < 3) {
            return;
        }
        if (f < 0.01f) {
            boolean zIsPaused = IsPaused();
            this.m_bPlaybackRateSetPaused = zIsPaused;
            if (!zIsPaused) {
                _pause();
            }
            this.m_fPlaybackRate = 0.0f;
        } else {
            try {
                boolean zIsPlaying = IsPlaying();
                this.m_bPlaybackRateSetPaused = false;
                PlaybackParams playbackParams = new PlaybackParams();
                playbackParams.setSpeed(f);
                this.m_MediaPlayer.setPlaybackParams(playbackParams);
                this.m_fPlaybackRate = f;
                _play();
                if (!zIsPlaying) {
                    _pause();
                }
            } catch (Exception e) {
                AVPLog.Debug("_setPlaybackRate: exception = " + e.toString(), new Object[0]);
            }
        }
        AVPLog.Debug("_setPlaybackRate: m_fPlaybackRate = " + this.m_fPlaybackRate, new Object[0]);
    }

    @Override // com.renderheads.AVPro.Video.Player_Base
    public void _stop() throws IllegalStateException {
        AVPLog.Debug("_stop called", new Object[0]);
        int i = this.m_VideoState;
        if (i <= 4 || i >= 6) {
            return;
        }
        MediaPlayer mediaPlayer = this.m_MediaPlayer;
        if (mediaPlayer != null) {
            mediaPlayer.stop();
        }
        ResetPlaybackFrameRate();
        this.m_VideoState = 6;
    }

    @Override // android.media.MediaPlayer.OnBufferingUpdateListener
    public void onBufferingUpdate(MediaPlayer mediaPlayer, int i) {
        AVPLog.Verbose("onBufferingUpdate : percent = " + i, new Object[0]);
        this.m_fBufferingProgressPercent = i;
    }

    @Override // android.media.MediaPlayer.OnCompletionListener
    public void onCompletion(MediaPlayer mediaPlayer) {
        int i;
        if (this.m_bLooping || (i = this.m_VideoState) < 3 || i >= 8) {
            return;
        }
        this.m_VideoState = 8;
    }

    @Override // android.media.MediaPlayer.OnErrorListener
    public boolean onError(MediaPlayer mediaPlayer, int i, int i2) {
        int i3;
        AVPLog.Debug("onError what(" + i + "), extra(" + i2 + ")", new Object[0]);
        int i4 = this.m_VideoState;
        if (i4 == 1 || i4 == 2 || i4 == 4) {
            i3 = 100;
        } else {
            if (i4 != 5) {
                return false;
            }
            i3 = 200;
        }
        this.m_iLastError = i3;
        return true;
    }

    @Override // android.media.MediaPlayer.OnInfoListener
    public boolean onInfo(MediaPlayer mediaPlayer, int i, int i2) {
        AVPLog.Debug("onInfo called : what = " + i, new Object[0]);
        if (i == 701) {
            this.m_bIsBuffering = true;
            AVPLog.Debug("Setting m_bIsBuffering = true in onInfo", new Object[0]);
        } else if (i == 702) {
            this.m_bIsBuffering = false;
            AVPLog.Debug("Setting m_bIsBuffering = false in onInfo", new Object[0]);
        } else if (i == 801) {
            AVPLog.Debug("MEDIA_INFO_NOT_SEEKABLE is true", new Object[0]);
        }
        return false;
    }

    /* JADX WARN: Removed duplicated region for block: B:55:0x017b  */
    @Override // android.media.MediaPlayer.OnPreparedListener
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void onPrepared(MediaPlayer mediaPlayer) throws IllegalStateException, UnsupportedEncodingException {
        int i;
        int i2;
        int i3;
        int i4;
        int i5;
        boolean z;
        int i6;
        MediaExtractor mediaExtractor;
        int i7 = 0;
        AVPLog.Debug("onPrepared called", new Object[0]);
        int i8 = 3;
        this.m_VideoState = 3;
        AVPLog.Debug("Setting m_bIsBuffering = false in onPrepared", new Object[0]);
        this.m_bIsBuffering = false;
        UpdateGetDuration();
        boolean z2 = true;
        if (this.m_bIsStream) {
            this.m_bSourceHasAudio = true;
            i = 1;
        } else {
            i = 0;
        }
        MediaPlayer mediaPlayer2 = this.m_MediaPlayer;
        if (mediaPlayer2 != null) {
            MediaPlayer.TrackInfo[] trackInfo = mediaPlayer2.getTrackInfo();
            this.m_aTrackInfo = trackInfo;
            int i9 = 2;
            int i10 = -1;
            if (trackInfo != null) {
                AVPLog.Debug("Source has " + this.m_aTrackInfo.length + " tracks", new Object[0]);
                MediaPlayer.TrackInfo[] trackInfoArr = this.m_aTrackInfo;
                if (trackInfoArr.length > 0) {
                    int length = trackInfoArr.length;
                    int i11 = 0;
                    int i12 = 0;
                    i3 = 0;
                    i4 = 0;
                    i5 = 0;
                    int i13 = 0;
                    int i14 = -1;
                    int i15 = 0;
                    while (i12 < length) {
                        MediaPlayer.TrackInfo trackInfo2 = trackInfoArr[i12];
                        if (trackInfo2 != null) {
                            AVPLog.Debug("TrackInfo for track " + i11 + " : " + trackInfo2.getTrackType(), new Object[i7]);
                            int trackType = trackInfo2.getTrackType();
                            if (trackType != z2) {
                                if (trackType == i9) {
                                    MediaFormat format = trackInfo2.getFormat();
                                    if (format != null && format.getInteger("is-default") == z2) {
                                        i13 = i15;
                                    }
                                    i15++;
                                } else if (trackType == i8) {
                                    this.m_bSourceHasTimedText = z2;
                                } else if (trackType != 4) {
                                    Log.i("AVProVideo", "Unhandled track of type: " + trackInfo2.getTrackType());
                                } else {
                                    MediaFormat format2 = trackInfo2.getFormat();
                                    if (format2 != null && format2.getInteger("is-default") == z2) {
                                        i14 = i4;
                                    }
                                    i4++;
                                }
                                i6 = length;
                            } else {
                                MediaFormat format3 = trackInfo2.getFormat();
                                if (format3 != null) {
                                    if (this.m_fSourceVideoFrameRate == 0.0f) {
                                        this.m_fSourceVideoFrameRate = format3.getInteger("frame-rate");
                                        i6 = length;
                                        AVPLog.Debug("Source video frame rate: " + this.m_fSourceVideoFrameRate, new Object[0]);
                                    } else {
                                        i6 = length;
                                    }
                                    if (format3.getInteger("is-default") == 1) {
                                        i5 = i3;
                                    }
                                } else {
                                    i6 = length;
                                }
                                if (this.m_fSourceVideoFrameRate == 0.0f && (mediaExtractor = this.m_MediaExtractor) != null) {
                                    this.m_fSourceVideoFrameRate = mediaExtractor.getTrackFormat(i11).getInteger("frame-rate");
                                    AVPLog.Debug("Source video frame rate: " + this.m_fSourceVideoFrameRate, new Object[0]);
                                    this.m_MediaExtractor.release();
                                    this.m_MediaExtractor = null;
                                }
                                AVPLog.Debug("TrackInfo for VIDEO : m_fSourceVideoFrameRate = " + this.m_fSourceVideoFrameRate + " | Build.VERSION.SDK_INT = " + Build.VERSION.SDK_INT, new Object[0]);
                                i3++;
                            }
                        } else {
                            i6 = length;
                        }
                        i11++;
                        i12++;
                        length = i6;
                        i7 = 0;
                        i8 = 3;
                        z2 = true;
                        i9 = 2;
                    }
                    i = i15;
                    i10 = i14;
                    i2 = i13;
                } else {
                    i2 = 0;
                    i3 = 0;
                    i4 = 0;
                    i5 = 0;
                }
                if (this.m_bSourceHasVideo && i3 == 0) {
                    this.m_iCurrentVideoTrackIndex = 0;
                    i3 = 1;
                    i5 = 0;
                }
                if (this.m_iNumberVideoTracks != i3) {
                    this.m_iNumberVideoTracks = i3;
                    this.m_aVideoTrackInfo = null;
                    if (i3 > 0) {
                        this.m_aVideoTrackInfo = new Player_Base.TrackInfoForReturn[i3];
                        int i16 = 0;
                        while (true) {
                            Player_Base.TrackInfoForReturn[] trackInfoForReturnArr = this.m_aVideoTrackInfo;
                            if (i16 >= trackInfoForReturnArr.length) {
                                break;
                            }
                            trackInfoForReturnArr[i16] = new Player_Base.TrackInfoForReturn(6);
                            i16++;
                        }
                        for (int i17 = 0; i17 < this.m_aVideoTrackInfo.length; i17++) {
                            InternalUpdateVideoTrackInfoNew(i17);
                        }
                    }
                    this.m_bVideoTracksDirty = true;
                }
                if (this.m_iNumberAudioTracks != i) {
                    this.m_iNumberAudioTracks = i;
                    this.m_aAudioTrackInfo = null;
                    if (i > 0) {
                        this.m_aAudioTrackInfo = new Player_Base.TrackInfoForReturn[i];
                        int i18 = 0;
                        while (true) {
                            Player_Base.TrackInfoForReturn[] trackInfoForReturnArr2 = this.m_aAudioTrackInfo;
                            if (i18 >= trackInfoForReturnArr2.length) {
                                break;
                            }
                            trackInfoForReturnArr2[i18] = new Player_Base.TrackInfoForReturn(4);
                            i18++;
                        }
                        for (int i19 = 0; i19 < this.m_aAudioTrackInfo.length; i19++) {
                            InternalUpdateAudioTrackInfoNew(i19);
                        }
                    }
                    this.m_bAudioTracksDirty = true;
                }
                if (this.m_iNumberTextTracks != i4) {
                    this.m_iNumberTextTracks = i4;
                    this.m_aTextTrackInfo = null;
                    if (i4 > 0) {
                        this.m_aTextTrackInfo = new Player_Base.TrackInfoForReturn[i4];
                        int i20 = 0;
                        while (true) {
                            Player_Base.TrackInfoForReturn[] trackInfoForReturnArr3 = this.m_aTextTrackInfo;
                            if (i20 >= trackInfoForReturnArr3.length) {
                                break;
                            }
                            trackInfoForReturnArr3[i20] = new Player_Base.TrackInfoForReturn(2);
                            i20++;
                        }
                        for (int i21 = 0; i21 < this.m_aTextTrackInfo.length; i21++) {
                            InternalUpdateTextTrackInfoNew(i21);
                        }
                    }
                    z = true;
                    this.m_bTextTracksDirty = true;
                } else {
                    z = true;
                }
                if (i3 > 0) {
                    _SetVideoTrack(i5);
                    this.m_bSourceHasVideo = z;
                    this.m_iDefaultVideoTrackIndex = i5;
                }
                if (i > 0) {
                    _SetAudioTrack(i2);
                    this.m_bSourceHasAudio = z;
                    this.m_iDefaultAudioTrackIndex = i2;
                }
                if (i4 > 0) {
                    _SetTextTrack(i10);
                    this.m_bSourceHasSubtitles = z;
                    this.m_iDefaultTextTrackIndex = i10;
                }
                AVPLog.Debug("Total number of video tracks in source: " + this.m_iNumberVideoTracks + " | current index = " + this.m_iCurrentVideoTrackIndex, new Object[0]);
                AVPLog.Debug("Total number of audio tracks in source: " + this.m_iNumberAudioTracks + " | current index = " + this.m_iCurrentAudioTrackIndex + " | num channels = " + this.m_iCurrentAudioTrack_NumChannels, new Object[0]);
                AVPLog.Debug("Total number of text tracks in source: " + this.m_iNumberTextTracks + " | current index = " + this.m_iCurrentTextTrackIndex, new Object[0]);
            }
        }
        if (this.m_bIsStream || this.m_iNumberAudioTracks > 0 || this.m_bVideo_RenderSurfaceCreated.get()) {
            this.m_bVideo_AcceptCommands.set(true);
            int i22 = this.m_VideoState;
            if (i22 != 5 && i22 != 4) {
                this.m_VideoState = 6;
            }
        }
        if (!this.m_bIsStream || this.m_Width > 0) {
            Seek(0.0d);
        }
    }

    public void onRenderersError(Exception exc) {
        AVPLog.Debug("ERROR - onRenderersError: " + exc, new Object[0]);
    }

    @Override // android.media.MediaPlayer.OnSeekCompleteListener
    public void onSeekComplete(MediaPlayer mediaPlayer) {
        AVPLog.Debug("onSeekComplete fired", new Object[0]);
        this.m_bFinishedSeeking = this.m_bIsSeeking;
        this.m_bIsSeeking = false;
    }

    @Override // android.media.MediaPlayer.OnVideoSizeChangedListener
    public void onVideoSizeChanged(MediaPlayer mediaPlayer, int i, int i2) {
        if (this.m_Width == i && this.m_Height == i2) {
            AVPLog.Debug("onVideoSizeChanged : Same as current size", new Object[0]);
            return;
        }
        AVPLog.Debug("onVideoSizeChanged : New size: " + i + " x " + i2, new Object[0]);
        this.m_bSourceHasVideo = true;
        SignalResolutionChange(i, i2);
        this.m_Width = i;
        this.m_Height = i2;
    }
}
