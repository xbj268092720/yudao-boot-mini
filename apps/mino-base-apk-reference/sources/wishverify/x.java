package wishverify;

import android.media.MediaCodecInfo;

/* loaded from: classes3.dex */
public abstract class x extends t {
    public static int[] p = {2130708361};
    public final int q;
    public final int r;

    public x(v vVar, int i, int i2) {
        super(vVar);
        i = (i & 1) == 1 ? i - 1 : i;
        i2 = (i2 & 1) == 1 ? i2 - 1 : i2;
        this.q = i;
        this.r = i2;
    }

    public static final int a(MediaCodecInfo mediaCodecInfo, String str) {
        boolean z;
        try {
            Thread.currentThread().setPriority(10);
            MediaCodecInfo.CodecCapabilities capabilitiesForType = mediaCodecInfo.getCapabilitiesForType(str);
            Thread.currentThread().setPriority(5);
            int i = 0;
            int i2 = 0;
            while (true) {
                int[] iArr = capabilitiesForType.colorFormats;
                if (i2 >= iArr.length) {
                    break;
                }
                int i3 = iArr[i2];
                int length = p.length;
                int i4 = 0;
                while (true) {
                    if (i4 >= length) {
                        z = false;
                        break;
                    }
                    if (p[i4] == i3) {
                        z = true;
                        break;
                    }
                    i4++;
                }
                if (z) {
                    i = i3;
                    break;
                }
                i2++;
            }
            if (i == 0) {
                String str2 = "couldn't find a good color format for " + mediaCodecInfo.getName() + " / " + str;
            }
            return i;
        } catch (Throwable th) {
            Thread.currentThread().setPriority(5);
            throw th;
        }
    }

    public int a(int i) {
        int i2 = (int) (i * 0.25f * this.q * this.r);
        String.format("bitrate=%5.2f[Mbps]", Float.valueOf((i2 / 1024.0f) / 1024.0f));
        return i2;
    }

    @Override // wishverify.t
    public void j() {
        this.h.signalEndOfInputStream();
        this.e = true;
    }
}
