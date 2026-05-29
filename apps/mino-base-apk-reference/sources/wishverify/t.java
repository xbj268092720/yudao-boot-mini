package wishverify;

import android.media.MediaCodec;
import com.dtf.face.log.RecordService;
import com.dtf.wish.evidence.EvidenceService;
import java.lang.ref.WeakReference;
import java.nio.ByteBuffer;
import wishverify.j;
import wishverify.v;

/* loaded from: classes3.dex */
public abstract class t implements Runnable {
    public final Object a;
    public volatile boolean b;
    public int c;
    public volatile boolean d;
    public boolean e;
    public boolean f;
    public int g;
    public MediaCodec h;
    public final WeakReference<v> i;
    public MediaCodec.BufferInfo j;
    public final a k;
    public volatile boolean l;
    public long m;
    public long n;
    public long o;

    public interface a {
    }

    public t(v vVar) {
        Object obj = new Object();
        this.a = obj;
        this.n = 0L;
        this.o = 0L;
        if (vVar == null) {
            throw new NullPointerException("MediaMuxerWrapper is null");
        }
        this.i = new WeakReference<>(vVar);
        vVar.a(this);
        this.k = vVar;
        synchronized (obj) {
            this.j = new MediaCodec.BufferInfo();
            new Thread(this, getClass().getSimpleName()).start();
            try {
                obj.wait();
            } catch (InterruptedException unused) {
            }
        }
    }

    public void a() {
        boolean z;
        boolean z2;
        p pVar;
        MediaCodec mediaCodec = this.h;
        if (mediaCodec == null) {
            return;
        }
        ByteBuffer[] outputBuffers = mediaCodec.getOutputBuffers();
        v vVar = this.i.get();
        if (vVar == null) {
            return;
        }
        int i = 0;
        while (this.b) {
            int iDequeueOutputBuffer = this.h.dequeueOutputBuffer(this.j, 10000L);
            if (iDequeueOutputBuffer == -1) {
                if (!this.e && (i = i + 1) > 5) {
                    return;
                }
            } else if (iDequeueOutputBuffer == -3) {
                outputBuffers = this.h.getOutputBuffers();
            } else if (iDequeueOutputBuffer == -2) {
                if (this.f) {
                    throw new RuntimeException("format changed twice");
                }
                this.g = vVar.a(this.h.getOutputFormat());
                this.f = true;
                synchronized (vVar) {
                    int i2 = vVar.d + 1;
                    vVar.d = i2;
                    int i3 = vVar.c;
                    if (i3 > 0 && i2 == i3) {
                        vVar.b.start();
                        vVar.e = true;
                        vVar.notifyAll();
                        v.a aVar = vVar.j;
                        if (aVar != null && (pVar = ((EvidenceService) aVar).k) != null) {
                            RecordService.getInstance().recordEvent(2, "wishEvidence", "type", "IEvidenceCallBack.onStart");
                            ((j.a) pVar).a.f = false;
                        }
                        if (vVar.l <= 0) {
                            vVar.l = System.currentTimeMillis();
                        }
                        RecordService.getInstance().recordEvent(2, "wishEvidence", "type", "onStart");
                    }
                    z = vVar.e;
                }
                if (z) {
                    continue;
                } else {
                    synchronized (vVar) {
                        while (true) {
                            synchronized (vVar) {
                                z2 = vVar.e;
                            }
                        }
                    }
                    if (!z2) {
                        try {
                            vVar.wait(100L);
                        } catch (InterruptedException unused) {
                            return;
                        }
                    }
                }
            } else if (iDequeueOutputBuffer >= 0) {
                ByteBuffer byteBuffer = outputBuffers[iDequeueOutputBuffer];
                if (byteBuffer == null) {
                    throw new RuntimeException("encoderOutputBuffer " + iDequeueOutputBuffer + " was null");
                }
                MediaCodec.BufferInfo bufferInfo = this.j;
                if ((2 & bufferInfo.flags) != 0) {
                    bufferInfo.size = 0;
                }
                if (bufferInfo.size != 0) {
                    if (!this.f) {
                        throw new RuntimeException("drain:muxer hasn't started");
                    }
                    if (!this.l) {
                        this.j.presentationTimeUs = d();
                        vVar.a(this.g, byteBuffer, this.j);
                        this.n = this.j.presentationTimeUs;
                    }
                    i = 0;
                }
                this.h.releaseOutputBuffer(iDequeueOutputBuffer, false);
                if ((this.j.flags & 4) != 0) {
                    this.b = false;
                    return;
                }
            } else {
                continue;
            }
        }
    }

    public void a(ByteBuffer byteBuffer, int i, long j) throws MediaCodec.CryptoException {
        MediaCodec mediaCodec;
        int i2;
        int i3;
        int i4;
        if (this.b) {
            ByteBuffer[] inputBuffers = this.h.getInputBuffers();
            while (this.b) {
                int iDequeueInputBuffer = this.h.dequeueInputBuffer(10000L);
                if (iDequeueInputBuffer >= 0) {
                    ByteBuffer byteBuffer2 = inputBuffers[iDequeueInputBuffer];
                    byteBuffer2.clear();
                    if (byteBuffer != null) {
                        byteBuffer2.put(byteBuffer);
                    }
                    if (i <= 0) {
                        this.e = true;
                        mediaCodec = this.h;
                        i2 = 0;
                        i4 = 0;
                        i3 = 4;
                    } else {
                        mediaCodec = this.h;
                        i2 = 0;
                        i3 = 0;
                        i4 = i;
                    }
                    mediaCodec.queueInputBuffer(iDequeueInputBuffer, i2, i4, j, i3);
                    return;
                }
                if (iDequeueInputBuffer == -1 && this.l) {
                    return;
                }
            }
        }
    }

    public boolean b() {
        synchronized (this.a) {
            if (this.b && !this.d) {
                this.c++;
                this.a.notifyAll();
                return true;
            }
            return false;
        }
    }

    public abstract String c();

    public long d() {
        long j;
        long j2;
        synchronized (this.a) {
            long jNanoTime = System.nanoTime() / 1000;
            j = this.o;
            j2 = jNanoTime - j;
        }
        long j3 = this.n;
        if (j2 >= j3) {
            return j2;
        }
        long j4 = j3 - j2;
        this.o = j - j4;
        return j2 + j4;
    }

    public void e() {
        synchronized (this.a) {
            if (this.b && !this.d) {
                this.l = true;
                this.m = System.nanoTime() / 1000;
                this.a.notifyAll();
            }
        }
    }

    public abstract void f();

    public void g() {
        try {
            ((v) this.k).c(this);
        } catch (Exception unused) {
        }
        this.b = false;
        MediaCodec mediaCodec = this.h;
        if (mediaCodec != null) {
            try {
                mediaCodec.stop();
                this.h.release();
                this.h = null;
            } catch (Exception unused2) {
            }
        }
        if (this.f) {
            WeakReference<v> weakReference = this.i;
            v vVar = weakReference != null ? weakReference.get() : null;
            if (vVar != null) {
                try {
                    vVar.a();
                } catch (Exception unused3) {
                }
            }
        }
        this.j = null;
    }

    public void h() {
        if (this.l) {
            this.n = 0L;
            this.o = 0L;
            this.c = 0;
            this.m = 0L;
        }
    }

    public void i() {
        synchronized (this.a) {
            if (this.b && !this.d) {
                if (this.m != 0) {
                    this.o += (System.nanoTime() / 1000) - this.m;
                    this.m = 0L;
                }
                this.l = false;
                this.a.notifyAll();
            }
        }
    }

    public void j() throws MediaCodec.CryptoException {
        a(null, 0, d());
    }

    public void k() {
        synchronized (this.a) {
            this.b = true;
            this.d = false;
            this.l = false;
            this.a.notifyAll();
        }
    }

    public void l() {
        synchronized (this.a) {
            if (this.b && !this.d) {
                this.d = true;
                this.a.notifyAll();
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:51:0x0047 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void run() throws MediaCodec.CryptoException {
        boolean z;
        boolean z2;
        synchronized (this.a) {
            this.d = false;
            this.c = 0;
            this.a.notify();
        }
        while (true) {
            synchronized (this.a) {
                z = this.d;
                int i = this.c;
                z2 = i > 0;
                if (z2) {
                    this.c = i - 1;
                }
            }
            if (z) {
                break;
            }
            if (z2) {
                a();
            } else {
                synchronized (this.a) {
                    try {
                        try {
                            this.a.wait();
                        } catch (InterruptedException unused) {
                        }
                    } finally {
                    }
                }
            }
            synchronized (this.a) {
                this.d = true;
                this.b = false;
            }
            return;
        }
        a();
        j();
        a();
        g();
        synchronized (this.a) {
        }
    }
}
