package wishverify;

import android.media.MediaCodec;
import android.media.MediaFormat;
import android.media.MediaMuxer;
import com.dtf.face.log.RecordService;
import com.dtf.voice.api.VoiceResponse;
import com.dtf.wish.evidence.EvidenceService;
import java.nio.ByteBuffer;
import wishverify.j;
import wishverify.t;

/* loaded from: classes3.dex */
public class v implements t.a {
    public s a;
    public MediaMuxer b;
    public volatile boolean f;
    public volatile boolean g;
    public t h;
    public t i;
    public a j;
    public long k = 0;
    public long l = 0;
    public int m = 0;
    public long n = -1;
    public int d = 0;
    public int c = 0;
    public boolean e = false;

    public interface a {
    }

    public v(s sVar) {
        this.b = new MediaMuxer(sVar.a(), 0);
        this.a = sVar;
    }

    public synchronized int a(MediaFormat mediaFormat) {
        if (this.e) {
            throw new IllegalStateException("muxer already started");
        }
        return this.b.addTrack(mediaFormat);
    }

    public synchronized void a() {
        int i = this.d - 1;
        this.d = i;
        if (this.c > 0 && i <= 0) {
            if (this.e) {
                this.b.stop();
                this.b.release();
            }
            this.e = false;
            if (this.j != null) {
                if (this.g) {
                    EvidenceService evidenceService = (EvidenceService) this.j;
                    if (evidenceService.k != null) {
                        VoiceResponse voiceResponse = new VoiceResponse();
                        voiceResponse.code = 1001;
                        voiceResponse.reason = "Z7001";
                        ((j.a) evidenceService.k).a(voiceResponse);
                    }
                } else {
                    a aVar = this.j;
                    s sVar = this.a;
                    ((EvidenceService) aVar).c(sVar.k, sVar.l, this.k, this.m, this.n);
                    p pVar = ((EvidenceService) this.j).k;
                    if (pVar != null) {
                        j.a aVar2 = (j.a) pVar;
                        RecordService.getInstance().recordEvent(2, "wishEvidence", "type", "IEvidenceCallBack.onStop");
                        j jVar = j.this;
                        if (jVar.b != null) {
                            aVar2.b.unbindService(jVar.c);
                            j.this.b = null;
                        }
                        aVar2.a.f = true;
                    }
                }
            }
            RecordService.getInstance().recordEvent(2, "wishEvidence", "type", "onStop");
        }
    }

    public synchronized void a(int i, ByteBuffer byteBuffer, MediaCodec.BufferInfo bufferInfo) {
        if (this.d > 0) {
            this.b.writeSampleData(i, byteBuffer, bufferInfo);
        }
    }

    public void a(String str, String str2) {
        a aVar = this.j;
        if (aVar != null) {
            ((EvidenceService) aVar).a(str, str2);
        } else {
            RecordService.getInstance().recordEvent(2, "wishEvidence", "type", "onError", "exception", str + " " + str2);
        }
    }

    public void a(t tVar) {
        if (tVar instanceof x) {
            if (this.h != null) {
                throw new IllegalArgumentException("Video encoder already added.");
            }
            this.h = tVar;
        } else {
            if (!(tVar instanceof r)) {
                throw new IllegalArgumentException("unsupported encoder");
            }
            if (this.i != null) {
                throw new IllegalArgumentException("Video encoder already added.");
            }
            this.i = tVar;
        }
        this.c = (this.h != null ? 1 : 0) + (this.i == null ? 0 : 1);
    }

    public synchronized void b() {
        s sVar = this.a;
        if (sVar != null && sVar.m && !this.g) {
            a aVar = this.j;
            s sVar2 = this.a;
            ((EvidenceService) aVar).b(sVar2.k, sVar2.l, this.l > 0 ? this.k + (System.currentTimeMillis() - this.l) : 0L, this.m, this.n);
        }
        t tVar = this.h;
        if (tVar != null) {
            tVar.l();
        }
        this.h = null;
        t tVar2 = this.i;
        if (tVar2 != null) {
            tVar2.l();
        }
        this.i = null;
        RecordService.getInstance().recordEvent(2, "wishEvidence", "type", "stopRecording");
    }

    public void b(t tVar) {
        RecordService.getInstance().recordEvent(2, "wishEvidence", "type", "onPrepared", "encoder", tVar.c());
    }

    public void c(t tVar) {
        RecordService.getInstance().recordEvent(2, "wishEvidence", "type", "onStopped", "encoder", tVar.c());
        if (this.l > 0) {
            this.k += System.currentTimeMillis() - this.l;
            this.l = System.currentTimeMillis();
        }
    }
}
