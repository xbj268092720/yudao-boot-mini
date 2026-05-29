package com.renderheads.AVPro.Video;

import android.app.Activity;
import android.app.ActivityManager;
import android.content.Context;
import android.content.pm.ConfigurationInfo;
import android.content.pm.FeatureInfo;
import android.view.Surface;
import androidx.core.internal.view.SupportMenu;
import androidx.media3.extractor.WavUtil;
import java.io.UnsupportedEncodingException;
import java.nio.ByteBuffer;
import java.nio.CharBuffer;
import java.nio.charset.StandardCharsets;
import java.security.InvalidAlgorithmParameterException;
import java.security.InvalidKeyException;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.security.ProviderException;
import java.security.spec.InvalidKeySpecException;
import java.util.HashMap;
import java.util.Map;
import java.util.Random;
import javax.crypto.BadPaddingException;
import javax.crypto.Cipher;
import javax.crypto.IllegalBlockSizeException;
import javax.crypto.NoSuchPaddingException;
import javax.crypto.SecretKeyFactory;
import javax.crypto.ShortBufferException;
import javax.crypto.spec.IvParameterSpec;
import javax.crypto.spec.PBEKeySpec;
import javax.crypto.spec.SecretKeySpec;

/* loaded from: classes2.dex */
public class Manager {
    public static final int EXOPLAYER = 2;
    public static final int MEDIAPLAYER = 1;
    private static Map<Integer, Player_Base> s_Players = new HashMap();
    private static Random s_PlayerIndexRandom = new Random();
    private static Random s_Random = new Random();
    private static Context s_Context = null;
    private static Manager s_Interface = null;
    private static double[] m_aDefaultStateValues = new double[9];
    private static double[] m_aDefaultAssetInfo = new double[8];
    private static double[] m_aDefaultCachedMediaStatusValues = new double[2];

    static {
        System.loadLibrary("AVProVideo2Native");
        nativeInit();
    }

    public Manager() {
        if (s_Interface == null) {
            s_Interface = this;
        }
    }

    public static native void AudioCaptureBuffer_Destroy(int i);

    public static native int AudioCaptureBuffer_GetSpaceUsed(int i);

    public static native void AudioCaptureBuffer_Initialise(int i, int i2);

    public static native boolean AudioCaptureBuffer_OfferBytes(int i, float[] fArr, int i2);

    public static native int AudioCaptureBuffer_Poll(float[] fArr, int i);

    public static native void AudioCaptureBuffer_Reset(int i);

    public static Cipher CreateCryptor(int i, byte[] bArr, byte[] bArr2) throws NoSuchPaddingException, NoSuchAlgorithmException, InvalidKeyException, InvalidAlgorithmParameterException {
        if (i != 2) {
            AVPLog.Debug("Only decrypt mode is supported currently", new Object[0]);
            return null;
        }
        try {
            Cipher cipher = Cipher.getInstance("AES/CBC/PKCS5Padding");
            try {
                cipher.init(i, new SecretKeySpec(bArr, "AES"), new IvParameterSpec(bArr2));
                return cipher;
            } catch (Exception e) {
                AVPLog.Error("Failed to initialise cipher, exception: {0}", e.getLocalizedMessage());
                return null;
            }
        } catch (Exception e2) {
            AVPLog.Error("Failed to create cipher, exception: {0}", e2.getLocalizedMessage());
            return null;
        }
    }

    public static native Surface CreateSurface(int i, int i2, int i3);

    public static void Deinitialise() {
        s_Interface = null;
    }

    public static void DestroyPlayer(int i) {
        Player_Base player_BaseGetAVProClassForPlayerIndex = GetAVProClassForPlayerIndex(i);
        if (player_BaseGetAVProClassForPlayerIndex != null) {
            player_BaseGetAVProClassForPlayerIndex.Deinitialise();
            RemovePlayer(i);
            nativeDestroy(i);
        }
    }

    public static int FinaliseCryptor(Cipher cipher, ByteBuffer byteBuffer) throws BadPaddingException, IllegalBlockSizeException {
        try {
            byte[] bArrDoFinal = cipher.doFinal();
            byteBuffer.put(bArrDoFinal);
            return bArrDoFinal.length;
        } catch (Exception e) {
            AVPLog.Error("Failed to finalise, error: {0}", e.getLocalizedMessage());
            return -1;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static Player_Base GetAVProClassForPlayerIndex(int i) {
        Map<Integer, Player_Base> map = s_Players;
        if (map == null || !map.containsKey(Integer.valueOf(i))) {
            return null;
        }
        return s_Players.get(Integer.valueOf(i));
    }

    public static native int GetTextureFrameCount(int i);

    public static int KeyDerivationPBKDF(ByteBuffer byteBuffer, ByteBuffer byteBuffer2, int i, ByteBuffer byteBuffer3) throws NoSuchAlgorithmException {
        try {
            SecretKeyFactory secretKeyFactory = SecretKeyFactory.getInstance("PBKDF2WithHmacSHA256");
            CharBuffer charBufferDecode = StandardCharsets.UTF_8.decode(byteBuffer);
            char[] cArr = new char[byteBuffer.capacity()];
            charBufferDecode.get(cArr);
            byte[] bArr = new byte[byteBuffer2.capacity()];
            byteBuffer2.get(bArr);
            try {
                byte[] encoded = secretKeyFactory.generateSecret(new PBEKeySpec(cArr, bArr, i, byteBuffer3.capacity() * 8)).getEncoded();
                byteBuffer3.put(encoded);
                return encoded.length;
            } catch (InvalidKeySpecException e) {
                AVPLog.Error("KeyDerivationPBKDF: invalid key spec, error: {0}", e.getLocalizedMessage());
                return -1;
            }
        } catch (NoSuchAlgorithmException e2) {
            AVPLog.Error("No such algorithm {0}, error: {1}", "PBKDF2WithHmacSHA256", e2.getLocalizedMessage());
            return -1;
        }
    }

    public static int MakePlayer(int i, boolean z, int i2, int i3, int i4, int i5, boolean z2, int i6, int i7, int i8, int i9, int i10, double d, double d2, boolean z3, boolean z4) {
        Player_Base player_MediaPlayer;
        Map<Integer, Player_Base> map;
        Integer num;
        int i11 = 0;
        int i12 = 0;
        boolean z5 = true;
        while (z5 && i11 < 10000) {
            int iNextInt = s_PlayerIndexRandom.nextInt(WavUtil.TYPE_WAVE_FORMAT_EXTENSIBLE) + 1;
            boolean zContainsKey = s_Players.containsKey(Integer.valueOf(iNextInt));
            if (!zContainsKey) {
                i12 = iNextInt;
            }
            i11++;
            z5 = zContainsKey;
        }
        AVPLog.Debug("[AVProVideo] : MakePlayer: index is " + i12, new Object[0]);
        if (i12 < 1) {
            AVPLog.Error("[AVProVideo] : MakePlayer: FAILED to find available player index", new Object[0]);
            return i12;
        }
        if (i != 1) {
            if (i == 2) {
                player_MediaPlayer = new Player_ExoPlayer(i12, s_Random, true);
                player_MediaPlayer.SetShowPosterFrame(false);
                player_MediaPlayer.Initialise(s_Context, z, i2, i3, i4, i5, z2, i6, i7, i8, i9, i10, (float) d, (float) d2, z4);
                map = s_Players;
                num = new Integer(i12);
            }
            return i12;
        }
        player_MediaPlayer = new Player_MediaPlayer(i12, s_Random, true);
        player_MediaPlayer.Initialise(s_Context, z, i2, i3, i4, i5, z2, i6, i7, i8, i9, i10, (float) d, (float) d2, z4);
        map = s_Players;
        num = new Integer(i12);
        map.put(num, player_MediaPlayer);
        return i12;
    }

    public static void Player_AddMediaToCache(int i, String str, String str2, double d, int i2, int i3) {
        AVPLog.Debug("[AVProVideo] : Player_AddMediaToCache", new Object[0]);
        Player_Base player_BaseGetAVProClassForPlayerIndex = GetAVProClassForPlayerIndex(i);
        if (player_BaseGetAVProClassForPlayerIndex != null) {
            player_BaseGetAVProClassForPlayerIndex.AddMediaToCache(str, str2, d, i2, i3);
        }
    }

    public static void Player_CancelDownloadOfMediaToCache(int i, String str) {
        AVPLog.Debug("[AVProVideo] : Player_CancelDownloadOfMediaToCache", new Object[0]);
        Player_Base player_BaseGetAVProClassForPlayerIndex = GetAVProClassForPlayerIndex(i);
        if (player_BaseGetAVProClassForPlayerIndex != null) {
            player_BaseGetAVProClassForPlayerIndex.CancelDownloadOfMediaToCache(str);
        }
    }

    public static void Player_CloseVideo(int i) {
        AVPLog.Debug("[AVProVideo] : Player_CloseVideo", new Object[0]);
        Player_Base player_BaseGetAVProClassForPlayerIndex = GetAVProClassForPlayerIndex(i);
        if (player_BaseGetAVProClassForPlayerIndex != null) {
            player_BaseGetAVProClassForPlayerIndex.CloseVideo();
        }
    }

    public static double[] Player_GetAssetInfo(int i) {
        AVPLog.Debug("[AVProVideo] : Player_GetAssetInfo", new Object[0]);
        Player_Base player_BaseGetAVProClassForPlayerIndex = GetAVProClassForPlayerIndex(i);
        return player_BaseGetAVProClassForPlayerIndex != null ? player_BaseGetAVProClassForPlayerIndex.GetAssetInfo() : m_aDefaultAssetInfo;
    }

    public static Object[] Player_GetAudioTrackInfo(int i, int i2) {
        AVPLog.Debug("[AVProVideo] : Player_GetAudioTrackInfo", new Object[0]);
        Player_Base player_BaseGetAVProClassForPlayerIndex = GetAVProClassForPlayerIndex(i);
        if (player_BaseGetAVProClassForPlayerIndex != null) {
            return player_BaseGetAVProClassForPlayerIndex.GetAudioTrackInfoNew(i2);
        }
        return null;
    }

    public static double[] Player_GetBufferedTimeRanges(int i) {
        Player_Base player_BaseGetAVProClassForPlayerIndex = GetAVProClassForPlayerIndex(i);
        if (player_BaseGetAVProClassForPlayerIndex != null) {
            return player_BaseGetAVProClassForPlayerIndex.GetBufferedTimeRanges();
        }
        return null;
    }

    public static double[] Player_GetCachedMediaStatus(int i, String str) {
        Player_Base player_BaseGetAVProClassForPlayerIndex = GetAVProClassForPlayerIndex(i);
        return player_BaseGetAVProClassForPlayerIndex != null ? player_BaseGetAVProClassForPlayerIndex.GetCachedMediaStatus(str) : m_aDefaultCachedMediaStatusValues;
    }

    public static byte[] Player_GetCurrentTextCueAsByteArray(int i) {
        Player_Base player_BaseGetAVProClassForPlayerIndex = GetAVProClassForPlayerIndex(i);
        if (player_BaseGetAVProClassForPlayerIndex != null) {
            try {
                return player_BaseGetAVProClassForPlayerIndex.GetCurrentTextCue().getBytes("UTF-16LE");
            } catch (UnsupportedEncodingException e) {
                AVPLog.Debug("[AVProVideo] : GetCurrentTextCueAsByteArray : getBytes has thrown an exception : {0}", e.toString());
            }
        }
        return null;
    }

    public static double[] Player_GetSeekableTimeRanges(int i) {
        Player_Base player_BaseGetAVProClassForPlayerIndex = GetAVProClassForPlayerIndex(i);
        if (player_BaseGetAVProClassForPlayerIndex != null) {
            return player_BaseGetAVProClassForPlayerIndex.GetSeekableTimeRanges();
        }
        return null;
    }

    public static double[] Player_GetState(int i) {
        Player_Base player_BaseGetAVProClassForPlayerIndex = GetAVProClassForPlayerIndex(i);
        return player_BaseGetAVProClassForPlayerIndex != null ? player_BaseGetAVProClassForPlayerIndex.GetCurrentStateValues() : m_aDefaultStateValues;
    }

    public static Object[] Player_GetTextTrackInfo(int i, int i2) {
        AVPLog.Debug("[AVProVideo] : Player_GetTextTrackInfo", new Object[0]);
        Player_Base player_BaseGetAVProClassForPlayerIndex = GetAVProClassForPlayerIndex(i);
        if (player_BaseGetAVProClassForPlayerIndex != null) {
            return player_BaseGetAVProClassForPlayerIndex.GetTextTrackInfoNew(i2);
        }
        return null;
    }

    public static int Player_GetVideoDimensions(int i) {
        Player_Base player_BaseGetAVProClassForPlayerIndex = GetAVProClassForPlayerIndex(i);
        if (player_BaseGetAVProClassForPlayerIndex != null) {
            return player_BaseGetAVProClassForPlayerIndex.GetVideoDimensions();
        }
        return 0;
    }

    public static Object[] Player_GetVideoTrackInfo(int i, int i2) {
        AVPLog.Verbose("[AVProVideo] : Player_GetVideoTrackInfo", new Object[0]);
        Player_Base player_BaseGetAVProClassForPlayerIndex = GetAVProClassForPlayerIndex(i);
        if (player_BaseGetAVProClassForPlayerIndex != null) {
            return player_BaseGetAVProClassForPlayerIndex.GetVideoTrackInfoNew(i2);
        }
        return null;
    }

    public static boolean Player_OpenURL(int i, String str, String str2, int i2, int i3) {
        AVPLog.Debug("[AVProVideo] : Player_OpenURL : playerIndex = {0} : url = {1} : header = {2}", Integer.valueOf(i), str, str2);
        Player_Base player_BaseGetAVProClassForPlayerIndex = GetAVProClassForPlayerIndex(i);
        if (player_BaseGetAVProClassForPlayerIndex == null) {
            return false;
        }
        player_BaseGetAVProClassForPlayerIndex.SetSetting_FileOffset(i2);
        player_BaseGetAVProClassForPlayerIndex.SetSetting_ForcedFileFormat(i3);
        return player_BaseGetAVProClassForPlayerIndex.OpenVideoFromFile(str, str2);
    }

    public static void Player_RemoveMediaFromCache(int i, String str) {
        AVPLog.Debug("[AVProVideo] : Player_RemoveMediaFromCache", new Object[0]);
        Player_Base player_BaseGetAVProClassForPlayerIndex = GetAVProClassForPlayerIndex(i);
        if (player_BaseGetAVProClassForPlayerIndex != null) {
            player_BaseGetAVProClassForPlayerIndex.RemoveMediaFromCache(str);
        }
    }

    public static void Player_ResetAudioFocus(int i) {
        Player_Base player_BaseGetAVProClassForPlayerIndex = GetAVProClassForPlayerIndex(i);
        if (player_BaseGetAVProClassForPlayerIndex != null) {
            player_BaseGetAVProClassForPlayerIndex.SetFocusProps(0.0f, 90.0f);
            player_BaseGetAVProClassForPlayerIndex.SetFocusEnabled(false);
            player_BaseGetAVProClassForPlayerIndex.SetFocusRotation(0.0f, 0.0f, 0.0f, 1.0f);
        }
    }

    public static void Player_Seek(int i, double d, double d2, double d3) {
        Player_Base player_BaseGetAVProClassForPlayerIndex = GetAVProClassForPlayerIndex(i);
        if (player_BaseGetAVProClassForPlayerIndex != null) {
            long j = (long) (d2 * 1000000.0d);
            if (j < 0) {
                j = Long.MAX_VALUE;
            }
            long j2 = (long) (d3 * 1000000.0d);
            player_BaseGetAVProClassForPlayerIndex.SeekWithTolerances(d, j, j2 >= 0 ? j2 : Long.MAX_VALUE);
        }
    }

    public static void Player_SetAudioFocusEnabled(int i, boolean z) {
        Player_Base player_BaseGetAVProClassForPlayerIndex = GetAVProClassForPlayerIndex(i);
        if (player_BaseGetAVProClassForPlayerIndex != null) {
            player_BaseGetAVProClassForPlayerIndex.SetFocusEnabled(z);
        }
    }

    public static void Player_SetAudioFocusProperties(int i, double d, double d2) {
        Player_Base player_BaseGetAVProClassForPlayerIndex = GetAVProClassForPlayerIndex(i);
        if (player_BaseGetAVProClassForPlayerIndex != null) {
            player_BaseGetAVProClassForPlayerIndex.SetFocusProps((float) d, (float) d2);
        }
    }

    public static void Player_SetAudioFocusRotation(int i, double d, double d2, double d3, double d4) {
        Player_Base player_BaseGetAVProClassForPlayerIndex = GetAVProClassForPlayerIndex(i);
        if (player_BaseGetAVProClassForPlayerIndex != null) {
            player_BaseGetAVProClassForPlayerIndex.SetFocusRotation((float) d, (float) d2, (float) d3, (float) d4);
        }
    }

    public static void Player_SetDecryptionKey(int i, byte[] bArr, int i2) {
        AVPLog.Debug("[AVProVideo] : Player_SetDecryptionKey : playerIndex = {0} : token = {1} : length = {2}", Integer.valueOf(i), bArr, Integer.valueOf(i2));
        Player_Base player_BaseGetAVProClassForPlayerIndex = GetAVProClassForPlayerIndex(i);
        if (player_BaseGetAVProClassForPlayerIndex != null) {
            player_BaseGetAVProClassForPlayerIndex.SetOverrideDecryptionKey(bArr);
        }
    }

    public static void Player_SetFlags(int i, int i2) {
        AVPLog.Debug("Player_SetFlags - playerIndex: {0}, flags: {1}", new Object[0]);
        Player_Base player_BaseGetAVProClassForPlayerIndex = GetAVProClassForPlayerIndex(i);
        if (player_BaseGetAVProClassForPlayerIndex != null) {
            player_BaseGetAVProClassForPlayerIndex.SetLooping((i2 & 1) != 0);
            player_BaseGetAVProClassForPlayerIndex.MuteAudio((i2 & 2) != 0);
        }
    }

    public static void Player_SetHeadRotation(int i, double d, double d2, double d3, double d4) {
        Player_Base player_BaseGetAVProClassForPlayerIndex = GetAVProClassForPlayerIndex(i);
        if (player_BaseGetAVProClassForPlayerIndex != null) {
            player_BaseGetAVProClassForPlayerIndex.SetHeadRotation((float) d, (float) d2, (float) d3, (float) d4);
        }
    }

    public static void Player_SetKeyServerAuthToken(int i, String str) {
        AVPLog.Debug("[AVProVideo] : Player_SetKeyServerAuthToken : playerIndex = {0} : token = {1}", Integer.valueOf(i), str);
        Player_Base player_BaseGetAVProClassForPlayerIndex = GetAVProClassForPlayerIndex(i);
        if (player_BaseGetAVProClassForPlayerIndex != null) {
            player_BaseGetAVProClassForPlayerIndex.SetKeyServerAuthToken(str);
        }
    }

    public static void Player_SetPlayerSettings(int i, boolean z, int i2, int i3, int i4, boolean z2, boolean z3) {
        AVPLog.Debug("[AVProVideo] : Player_SetPlayerSettings", new Object[0]);
        Player_Base player_BaseGetAVProClassForPlayerIndex = GetAVProClassForPlayerIndex(i);
        if (player_BaseGetAVProClassForPlayerIndex != null) {
            player_BaseGetAVProClassForPlayerIndex.SetSetting_AudioSubsystem(i2);
            player_BaseGetAVProClassForPlayerIndex.SetSetting_Audio360ChannelIndex(i3);
            player_BaseGetAVProClassForPlayerIndex.SetSetting_Audio360LatencyMS(i4);
            player_BaseGetAVProClassForPlayerIndex.SetSetting_ForceRtpTCP(z2);
            player_BaseGetAVProClassForPlayerIndex.SetSetting_ForceEnableMediaCodecAsynchronousQueueing(z3);
        }
    }

    public static void Player_SetPositionTrackingEnabled(int i, boolean z) {
        Player_Base player_BaseGetAVProClassForPlayerIndex = GetAVProClassForPlayerIndex(i);
        if (player_BaseGetAVProClassForPlayerIndex != null) {
            player_BaseGetAVProClassForPlayerIndex.SetPositionTrackingEnabled(z);
        }
    }

    public static void Player_SetRate(int i, float f) {
        AVPLog.Debug("[AVProVideo] : Player_SetRate : playerIndex = {0} : rate = {1}", Integer.valueOf(i), Float.valueOf(f));
        Player_Base player_BaseGetAVProClassForPlayerIndex = GetAVProClassForPlayerIndex(i);
        if (player_BaseGetAVProClassForPlayerIndex != null) {
            if (f == 0.0f) {
                if (!player_BaseGetAVProClassForPlayerIndex.IsPaused()) {
                    player_BaseGetAVProClassForPlayerIndex.Pause();
                }
            } else if (!player_BaseGetAVProClassForPlayerIndex.IsPlaying()) {
                player_BaseGetAVProClassForPlayerIndex.Play();
            }
            player_BaseGetAVProClassForPlayerIndex.SetPlaybackRate(f);
        }
    }

    public static boolean Player_SetTrack(int i, int i2, int i3) {
        AVPLog.Debug("[AVProVideo] : Player_SetTrack : playerIndex = {0} : type = {1} : index = {2}", Integer.valueOf(i), Integer.valueOf(i2), Integer.valueOf(i3));
        Player_Base player_BaseGetAVProClassForPlayerIndex = GetAVProClassForPlayerIndex(i);
        if (player_BaseGetAVProClassForPlayerIndex == null) {
            return false;
        }
        if (i2 == 0) {
            player_BaseGetAVProClassForPlayerIndex.SetVideoTrack(i3);
        } else if (i2 == 1) {
            player_BaseGetAVProClassForPlayerIndex.SetAudioTrack(i3);
        } else {
            if (i2 != 2) {
                return false;
            }
            player_BaseGetAVProClassForPlayerIndex.SetTextTrack(i3);
        }
        return true;
    }

    public static void Player_SetVolume(int i, float f) {
        Player_Base player_BaseGetAVProClassForPlayerIndex = GetAVProClassForPlayerIndex(i);
        if (player_BaseGetAVProClassForPlayerIndex != null) {
            player_BaseGetAVProClassForPlayerIndex.SetVolume(f);
        }
    }

    public static void Player_Update(final int i) {
        ((Activity) s_Context).runOnUiThread(new Runnable() { // from class: com.renderheads.AVPro.Video.Manager.1
            @Override // java.lang.Runnable
            public final void run() {
                Player_Base player_BaseGetAVProClassForPlayerIndex = Manager.GetAVProClassForPlayerIndex(i);
                if (player_BaseGetAVProClassForPlayerIndex != null) {
                    player_BaseGetAVProClassForPlayerIndex.Update();
                }
            }
        });
    }

    private static void RemovePlayer(int i) {
        AVPLog.Debug("[AVProVideo] : RemovePlayer : playerIndex = " + i, new Object[0]);
        if (s_Players.containsKey(Integer.valueOf(i))) {
            s_Players.remove(Integer.valueOf(i));
        }
    }

    public static void RenderPlayer(int i) {
        Player_Base player_BaseGetAVProClassForPlayerIndex;
        if (s_Interface == null || (player_BaseGetAVProClassForPlayerIndex = GetAVProClassForPlayerIndex(i)) == null) {
            return;
        }
        player_BaseGetAVProClassForPlayerIndex.Render();
    }

    public static byte[] SHA256(byte[] bArr) throws NoSuchAlgorithmException {
        try {
            MessageDigest messageDigest = MessageDigest.getInstance("SHA-256");
            messageDigest.update(bArr);
            return messageDigest.digest();
        } catch (NoSuchAlgorithmException e) {
            AVPLog.Error("SHA256: no such algorithm, exception: {0}", e.getLocalizedMessage());
            return null;
        }
    }

    public static void SetContext(Context context) {
        s_Context = context;
    }

    public static int UpdateCryptor(Cipher cipher, ByteBuffer byteBuffer, ByteBuffer byteBuffer2) {
        try {
            return cipher.update(byteBuffer, byteBuffer2);
        } catch (ProviderException e) {
            AVPLog.Error("error: {0}", e.getLocalizedMessage());
            AVPLog.Error("cause: {0}", e.getCause());
            return -1;
        } catch (ShortBufferException e2) {
            AVPLog.Error("outBuf is not large enough, error: {0}", e2);
            return -1;
        } catch (Exception e3) {
            AVPLog.Error("An unknown exception occurred, error: {0}", e3);
            return -1;
        }
    }

    public static void WaitForNewFramePlayer(int i) {
        Player_Base player_BaseGetAVProClassForPlayerIndex = GetAVProClassForPlayerIndex(i);
        if (player_BaseGetAVProClassForPlayerIndex != null) {
            player_BaseGetAVProClassForPlayerIndex.WaitForNewFrame();
        }
    }

    public static boolean _CanPlay(int i) {
        Player_Base player_BaseGetAVProClassForPlayerIndex = GetAVProClassForPlayerIndex(i);
        if (player_BaseGetAVProClassForPlayerIndex != null) {
            return player_BaseGetAVProClassForPlayerIndex.CanPlay();
        }
        return false;
    }

    public static int _GetCurrentAudioTrackNumChannels(int i) {
        Player_Base player_BaseGetAVProClassForPlayerIndex = GetAVProClassForPlayerIndex(i);
        if (player_BaseGetAVProClassForPlayerIndex != null) {
            return player_BaseGetAVProClassForPlayerIndex.GetCurrentAudioTrackNumChannels();
        }
        return 0;
    }

    public static int _GetCurrentVideoTrackBitrate(int i) {
        Player_Base player_BaseGetAVProClassForPlayerIndex = GetAVProClassForPlayerIndex(i);
        if (player_BaseGetAVProClassForPlayerIndex != null) {
            return player_BaseGetAVProClassForPlayerIndex.GetCurrentVideoTrackBitrate();
        }
        return 0;
    }

    public static double _GetDuration(int i) {
        Player_Base player_BaseGetAVProClassForPlayerIndex = GetAVProClassForPlayerIndex(i);
        if (player_BaseGetAVProClassForPlayerIndex != null) {
            return player_BaseGetAVProClassForPlayerIndex.GetDurationS();
        }
        return 0.0d;
    }

    public static int _GetFrameCount(int i) {
        Player_Base player_BaseGetAVProClassForPlayerIndex = GetAVProClassForPlayerIndex(i);
        if (player_BaseGetAVProClassForPlayerIndex != null) {
            return player_BaseGetAVProClassForPlayerIndex.GetFrameCount();
        }
        return 0;
    }

    public static int _GetHeight(int i) {
        Player_Base player_BaseGetAVProClassForPlayerIndex = GetAVProClassForPlayerIndex(i);
        if (player_BaseGetAVProClassForPlayerIndex != null) {
            return player_BaseGetAVProClassForPlayerIndex.GetHeight();
        }
        return 0;
    }

    public static int _GetLastErrorCode(int i) {
        Player_Base player_BaseGetAVProClassForPlayerIndex = GetAVProClassForPlayerIndex(i);
        if (player_BaseGetAVProClassForPlayerIndex != null) {
            return player_BaseGetAVProClassForPlayerIndex.GetLastErrorCode();
        }
        return 0;
    }

    public static float _GetVideoDisplayRate(int i) {
        Player_Base player_BaseGetAVProClassForPlayerIndex = GetAVProClassForPlayerIndex(i);
        if (player_BaseGetAVProClassForPlayerIndex != null) {
            return player_BaseGetAVProClassForPlayerIndex.GetDisplayRate();
        }
        return 0.0f;
    }

    public static int _GetWidth(int i) {
        Player_Base player_BaseGetAVProClassForPlayerIndex = GetAVProClassForPlayerIndex(i);
        if (player_BaseGetAVProClassForPlayerIndex != null) {
            return player_BaseGetAVProClassForPlayerIndex.GetWidth();
        }
        return 0;
    }

    public static float[] _GrabAudio(int i, int i2, int i3) {
        Player_Base player_BaseGetAVProClassForPlayerIndex = GetAVProClassForPlayerIndex(i);
        if (player_BaseGetAVProClassForPlayerIndex != null) {
            return player_BaseGetAVProClassForPlayerIndex.GrabAudio(i2, i3);
        }
        return null;
    }

    public static boolean _IsPaused(int i) {
        Player_Base player_BaseGetAVProClassForPlayerIndex = GetAVProClassForPlayerIndex(i);
        if (player_BaseGetAVProClassForPlayerIndex != null) {
            return player_BaseGetAVProClassForPlayerIndex.IsPaused();
        }
        return false;
    }

    public static boolean _IsPlaying(int i) {
        Player_Base player_BaseGetAVProClassForPlayerIndex = GetAVProClassForPlayerIndex(i);
        if (player_BaseGetAVProClassForPlayerIndex != null) {
            return player_BaseGetAVProClassForPlayerIndex.IsPlaying();
        }
        return false;
    }

    public static void _Update(int i) {
        Player_Base player_BaseGetAVProClassForPlayerIndex = GetAVProClassForPlayerIndex(i);
        if (player_BaseGetAVProClassForPlayerIndex != null) {
            player_BaseGetAVProClassForPlayerIndex.Update();
        }
    }

    private static int getGlVersionFromDeviceConfig(Context context) {
        ActivityManager activityManager;
        ConfigurationInfo deviceConfigurationInfo;
        if (context != null && (activityManager = (ActivityManager) context.getSystemService("activity")) != null && (deviceConfigurationInfo = activityManager.getDeviceConfigurationInfo()) != null) {
            int i = deviceConfigurationInfo.reqGlEsVersion;
            if (i >= 196608) {
                return 3;
            }
            if (i >= 131072) {
                return 2;
            }
        }
        return 1;
    }

    private static int getMajorVersion(int i) {
        return (i & SupportMenu.CATEGORY_MASK) >> 16;
    }

    private static int getVersionFromPackageManager(Context context) {
        FeatureInfo[] systemAvailableFeatures;
        if (context != null && (systemAvailableFeatures = context.getPackageManager().getSystemAvailableFeatures()) != null && systemAvailableFeatures.length > 0) {
            for (FeatureInfo featureInfo : systemAvailableFeatures) {
                if (featureInfo.name == null) {
                    int i = featureInfo.reqGlEsVersion;
                    if (i != 0) {
                        return getMajorVersion(i);
                    }
                    return 1;
                }
            }
        }
        return 1;
    }

    private static native void nativeDestroy(int i);

    private static native void nativeInit();

    public void SetPlayerSurface(int i, Surface surface) {
        Player_Base player_BaseGetAVProClassForPlayerIndex = GetAVProClassForPlayerIndex(i);
        if (player_BaseGetAVProClassForPlayerIndex == null) {
            AVPLog.Error("Failed to get player with id: {0}", Integer.valueOf(i));
        } else {
            player_BaseGetAVProClassForPlayerIndex.SetSurface(surface);
        }
    }
}
