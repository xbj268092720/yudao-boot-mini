package wishverify;

import android.hardware.display.VirtualDisplay;
import android.media.MediaCodec;
import android.media.MediaCodecInfo;
import android.media.MediaCodecList;
import android.media.MediaCrypto;
import android.media.MediaFormat;
import android.media.projection.MediaProjection;
import android.os.Handler;
import android.os.HandlerThread;
import android.view.Surface;
import androidx.media3.common.MimeTypes;
import java.io.IOException;
import wishverify.t;

/* loaded from: classes3.dex */
public class w extends x {
    public b A;
    public final VirtualDisplay.Callback B;
    public VirtualDisplay s;
    public MediaProjection t;
    public final int u;
    public final int v;
    public final int w;
    public final int x;
    public Surface y;
    public final Handler z;

    public class a extends VirtualDisplay.Callback {
        public a(w wVar) {
        }

        @Override // android.hardware.display.VirtualDisplay.Callback
        public void onPaused() {
        }

        @Override // android.hardware.display.VirtualDisplay.Callback
        public void onResumed() {
        }

        @Override // android.hardware.display.VirtualDisplay.Callback
        public void onStopped() {
        }
    }

    public final class b implements Runnable {
        public long a;

        public b() {
            this.a = w.this.w > 60 ? 16L : (long) (1000.0f / w.this.w);
        }

        @Override // java.lang.Runnable
        public void run() {
            while (w.this.b && !w.this.d) {
                if (w.this.l) {
                    w wVar = w.this;
                    if (wVar.f) {
                        synchronized (wVar.a) {
                            try {
                                w.this.a.wait();
                            } catch (Throwable unused) {
                            }
                        }
                    }
                }
                synchronized (w.this.a) {
                    try {
                        w.this.a.wait(this.a);
                    } catch (InterruptedException unused2) {
                        return;
                    }
                }
                w.this.b();
            }
        }
    }

    public w(v vVar, MediaProjection mediaProjection, int i, int i2, int i3, int i4, int i5, int i6) {
        super(vVar, i, i2);
        this.B = new a(this);
        this.t = mediaProjection;
        this.u = i3;
        int i7 = 45;
        if (i5 > 0 && i5 <= 45) {
            i7 = i5;
        }
        this.w = i7;
        this.v = i4 <= 0 ? a(i5) : i4;
        this.x = i6 <= 0 ? 10 : i6;
        this.A = new b();
        HandlerThread handlerThread = new HandlerThread("MediaScreenEncoder");
        handlerThread.start();
        this.z = new Handler(handlerThread.getLooper());
    }

    @Override // wishverify.t
    public String c() {
        return "MediaScreenEncoder";
    }

    @Override // wishverify.t
    public void f() throws IOException {
        MediaCodecInfo codecInfoAt;
        int i = this.w;
        int iA = this.v;
        int i2 = this.x;
        this.g = -1;
        this.e = false;
        this.f = false;
        int codecCount = MediaCodecList.getCodecCount();
        int i3 = 0;
        loop0: while (true) {
            if (i3 >= codecCount) {
                codecInfoAt = null;
                break;
            }
            codecInfoAt = MediaCodecList.getCodecInfoAt(i3);
            if (codecInfoAt.isEncoder()) {
                for (String str : codecInfoAt.getSupportedTypes()) {
                    if (str.equalsIgnoreCase(MimeTypes.VIDEO_H264) && codecInfoAt.getName().contains("google") && x.a(codecInfoAt, MimeTypes.VIDEO_H264) > 0) {
                        break loop0;
                    }
                }
            }
            i3++;
        }
        if (codecInfoAt == null) {
            int codecCount2 = MediaCodecList.getCodecCount();
            int i4 = 0;
            loop2: while (true) {
                if (i4 >= codecCount2) {
                    codecInfoAt = null;
                    break;
                }
                codecInfoAt = MediaCodecList.getCodecInfoAt(i4);
                if (codecInfoAt.isEncoder()) {
                    for (String str2 : codecInfoAt.getSupportedTypes()) {
                        if (str2.equalsIgnoreCase(MimeTypes.VIDEO_H264) && x.a(codecInfoAt, MimeTypes.VIDEO_H264) > 0) {
                            break loop2;
                        }
                    }
                }
                i4++;
            }
        }
        if (codecInfoAt == null) {
            throw new IllegalArgumentException("Unable to find an appropriate codec for video/avc");
        }
        MediaFormat mediaFormatCreateVideoFormat = MediaFormat.createVideoFormat(MimeTypes.VIDEO_H264, this.q, this.r);
        mediaFormatCreateVideoFormat.setInteger("color-format", 2130708361);
        if (iA <= 0) {
            iA = a(i);
        }
        mediaFormatCreateVideoFormat.setInteger("bitrate", iA);
        mediaFormatCreateVideoFormat.setInteger("frame-rate", i);
        mediaFormatCreateVideoFormat.setInteger("i-frame-interval", i2);
        MediaCodec mediaCodecCreateEncoderByType = MediaCodec.createEncoderByType(MimeTypes.VIDEO_H264);
        this.h = mediaCodecCreateEncoderByType;
        mediaCodecCreateEncoderByType.configure(mediaFormatCreateVideoFormat, (Surface) null, (MediaCrypto) null, 1);
        this.y = this.h.createInputSurface();
        this.h.start();
        this.s = this.t.createVirtualDisplay("display", this.q, this.r, this.u, 1, this.y, this.B, this.z);
        t.a aVar = this.k;
        if (aVar != null) {
            try {
                ((v) aVar).b(this);
            } catch (Exception unused) {
            }
        }
    }

    @Override // wishverify.t
    public void g() {
        this.z.getLooper().quit();
        super.g();
    }

    @Override // wishverify.t
    public void k() {
        super.k();
        new Thread(this.A, "ScreenCaptureThread").start();
    }

    @Override // wishverify.t
    public void l() {
        super.l();
        Surface surface = this.y;
        if (surface != null) {
            surface.release();
            this.y = null;
        }
        VirtualDisplay virtualDisplay = this.s;
        if (virtualDisplay != null) {
            virtualDisplay.release();
        }
        MediaProjection mediaProjection = this.t;
        if (mediaProjection != null) {
            mediaProjection.stop();
            this.t = null;
        }
    }
}
