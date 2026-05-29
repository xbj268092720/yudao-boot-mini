package com.twobigears.audio360;

/* loaded from: classes2.dex */
public class Audio360 {
    public static int getNumChannelsForMap(ChannelMap channelMap) {
        return Audio360JNI.getNumChannelsForMap(channelMap.swigValue());
    }

    public static AudioSettings getAudioSettings_default() {
        long jAudioSettings_default_get = Audio360JNI.AudioSettings_default_get();
        if (jAudioSettings_default_get == 0) {
            return null;
        }
        return new AudioSettings(jAudioSettings_default_get, false);
    }

    public static NetworkSettings getNetworkSettings_default() {
        long jNetworkSettings_default_get = Audio360JNI.NetworkSettings_default_get();
        if (jNetworkSettings_default_get == 0) {
            return null;
        }
        return new NetworkSettings(jNetworkSettings_default_get, false);
    }

    public static MemorySettings getMemorySettings_default() {
        long jMemorySettings_default_get = Audio360JNI.MemorySettings_default_get();
        if (jMemorySettings_default_get == 0) {
            return null;
        }
        return new MemorySettings(jMemorySettings_default_get, false);
    }

    public static EngineInitSettings getEngineInitSettings_default() {
        long jEngineInitSettings_default_get = Audio360JNI.EngineInitSettings_default_get();
        if (jEngineInitSettings_default_get == 0) {
            return null;
        }
        return new EngineInitSettings(jEngineInitSettings_default_get, false);
    }

    public static long getKMaxStrSize() {
        return Audio360JNI.kMaxStrSize_get();
    }

    public static long getIOSTREAM_OPERATION_FAIL() {
        return Audio360JNI.IOSTREAM_OPERATION_FAIL_get();
    }

    public static long getUninitializedHandle() {
        return Audio360JNI.uninitializedHandle_get();
    }

    public static AudioAssetHandle getInvalidAudioAssetHandle() {
        long jInvalidAudioAssetHandle_get = Audio360JNI.InvalidAudioAssetHandle_get();
        if (jInvalidAudioAssetHandle_get == 0) {
            return null;
        }
        return new AudioAssetHandle(jInvalidAudioAssetHandle_get, false);
    }
}
