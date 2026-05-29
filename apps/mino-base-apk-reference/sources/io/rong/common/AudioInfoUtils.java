package io.rong.common;

import android.content.Context;
import android.media.MediaExtractor;
import android.media.MediaFormat;
import android.net.Uri;
import java.util.HashMap;
import java.util.Map;

/* loaded from: classes2.dex */
public class AudioInfoUtils {
    public static final String KEY_CHANNELS = "channels";
    public static final String KEY_FORMAT = "format";
    public static final String KEY_SAMPLE_RATE = "sampleRate";
    private static final String TAG = "AudioInfoUtils";

    /* JADX WARN: Removed duplicated region for block: B:38:0x00a0  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static Map<String, String> getAudioInfo(Context context, Uri uri) throws Throwable {
        MediaExtractor mediaExtractor;
        MediaExtractor mediaExtractor2 = null;
        try {
            mediaExtractor = new MediaExtractor();
            try {
                try {
                    mediaExtractor.setDataSource(context, uri, (Map<String, String>) null);
                    for (int i = 0; i < mediaExtractor.getTrackCount(); i++) {
                        MediaFormat trackFormat = mediaExtractor.getTrackFormat(i);
                        String string = trackFormat.getString("mime");
                        if (string != null && string.startsWith("audio/")) {
                            HashMap map = new HashMap();
                            if (trackFormat.containsKey("channel-count")) {
                                map.put(KEY_CHANNELS, String.valueOf(trackFormat.getInteger("channel-count")));
                            } else {
                                map.put(KEY_CHANNELS, String.valueOf(0));
                            }
                            if (trackFormat.containsKey("sample-rate")) {
                                map.put(KEY_SAMPLE_RATE, String.valueOf(trackFormat.getInteger("sample-rate")));
                            } else {
                                map.put("KEY_SAMPLE_RATE", String.valueOf(0));
                            }
                            map.put(KEY_FORMAT, getFormatDescription(string));
                            mediaExtractor.release();
                            return map;
                        }
                    }
                } catch (Exception e) {
                    e = e;
                    io.rong.push.common.RLog.e(TAG, "error reading audio file: " + e);
                    if (mediaExtractor != null) {
                        mediaExtractor.release();
                    }
                    return null;
                }
            } catch (Throwable th) {
                th = th;
                mediaExtractor2 = mediaExtractor;
                if (mediaExtractor2 != null) {
                    mediaExtractor2.release();
                }
                throw th;
            }
        } catch (Exception e2) {
            e = e2;
            mediaExtractor = null;
        } catch (Throwable th2) {
            th = th2;
            if (mediaExtractor2 != null) {
            }
            throw th;
        }
        mediaExtractor.release();
        return null;
    }

    private static String getFormatDescription(String mime) {
        if (mime == null) {
            return "Unknown";
        }
        mime.hashCode();
        switch (mime) {
            case "audio/aac-adts":
            case "audio/mp4a-latm":
            case "audio/aac":
            case "audio/mp4":
                return "aac";
            default:
                return mime.replace("audio/unknown", "");
        }
    }
}
