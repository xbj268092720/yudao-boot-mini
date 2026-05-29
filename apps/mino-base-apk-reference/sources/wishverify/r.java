package wishverify;

import android.media.AudioRecord;
import android.media.MediaCodec;
import android.media.MediaCodecInfo;
import android.media.MediaCodecList;
import android.media.MediaCrypto;
import android.media.MediaFormat;
import android.os.Process;
import android.view.Surface;
import androidx.media3.common.MimeTypes;
import com.dtf.face.log.RecordService;
import com.dtf.voice.constant.SDKConstants;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import wishverify.t;

/* loaded from: classes3.dex */
public class r extends t {
    public static final int[] p = {1};
    public int q;
    public int r;
    public s s;
    public int t;
    public File u;
    public FileOutputStream v;
    public a w;

    public class a extends Thread {
        public a() {
        }

        /* JADX WARN: Removed duplicated region for block: B:123:0x0047 A[EDGE_INSN: B:123:0x0047->B:18:0x0047 BREAK  A[LOOP:0: B:7:0x0022->B:17:0x0044], SYNTHETIC] */
        /* JADX WARN: Removed duplicated region for block: B:17:0x0044 A[LOOP:0: B:7:0x0022->B:17:0x0044, LOOP_END] */
        /* JADX WARN: Removed duplicated region for block: B:80:0x0146  */
        @Override // java.lang.Thread, java.lang.Runnable
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public void run() throws SecurityException, IllegalArgumentException {
            int i;
            int i2;
            AudioRecord audioRecord;
            Process.setThreadPriority(-19);
            try {
                int minBufferSize = AudioRecord.getMinBufferSize(16000, 16, 2);
                int i3 = 1024;
                int i4 = 25600 < minBufferSize ? ((minBufferSize / 1024) + 1) * 1024 * 2 : 25600;
                AudioRecord audioRecord2 = null;
                for (int i5 : r.p) {
                    try {
                        audioRecord = new AudioRecord(i5, 16000, 16, 2, i4);
                    } catch (Exception unused) {
                    }
                    if (audioRecord.getState() != 1) {
                        audioRecord.release();
                        audioRecord2 = null;
                        if (audioRecord2 == null) {
                            break;
                        }
                    } else {
                        audioRecord2 = audioRecord;
                        if (audioRecord2 == null) {
                        }
                    }
                }
                if (audioRecord2 == null) {
                    v vVar = r.this.i.get();
                    if (vVar != null) {
                        vVar.a(SDKConstants.ZCodeConstants.ZCODE_RECORDER_INIT_ERROR, "failed to initialize AudioRecord");
                        return;
                    }
                    return;
                }
                try {
                    if (r.this.b) {
                        ByteBuffer byteBufferAllocate = ByteBuffer.allocate(2);
                        byteBufferAllocate.order(ByteOrder.LITTLE_ENDIAN);
                        ByteBuffer byteBufferAllocateDirect = ByteBuffer.allocateDirect(1024);
                        audioRecord2.startRecording();
                        if (audioRecord2.getRecordingState() != 3) {
                            v vVar2 = r.this.i.get();
                            if (vVar2 != null) {
                                vVar2.a(SDKConstants.ZCodeConstants.ZCODE_RECORDER_OCCUPY, "AudioRecord.RECORDSTATE_RECORDING");
                            }
                            return;
                        }
                        long jCurrentTimeMillis = System.currentTimeMillis();
                        boolean zA = false;
                        while (true) {
                            try {
                                if (!r.this.b || r.this.d) {
                                    break;
                                }
                                r rVar = r.this;
                                if (rVar.e) {
                                    break;
                                }
                                if (rVar.l) {
                                    r rVar2 = r.this;
                                    if (rVar2.f) {
                                        synchronized (rVar2.a) {
                                            try {
                                                r.this.a.wait();
                                                jCurrentTimeMillis = System.currentTimeMillis();
                                            } catch (Throwable unused2) {
                                            }
                                        }
                                    }
                                }
                                byteBufferAllocateDirect.clear();
                                int i6 = audioRecord2.read(byteBufferAllocateDirect, i3);
                                if (i6 > 0) {
                                    byteBufferAllocateDirect.position(i6);
                                    byteBufferAllocateDirect.flip();
                                    int iLimit = byteBufferAllocateDirect.limit() - byteBufferAllocateDirect.position();
                                    byte[] bArr = new byte[iLimit];
                                    for (int i7 = 0; i7 < iLimit; i7++) {
                                        bArr[i7] = byteBufferAllocateDirect.get();
                                    }
                                    if (!zA) {
                                        if (System.currentTimeMillis() - jCurrentTimeMillis > 800) {
                                            v vVar3 = r.this.i.get();
                                            if (vVar3 != null) {
                                                vVar3.a(SDKConstants.ZCodeConstants.ZCODE_RECORDER_OCCUPY, "CheckTimeReach");
                                            }
                                        } else if (System.currentTimeMillis() - jCurrentTimeMillis > 100) {
                                            zA = i.a(bArr);
                                        }
                                    }
                                    int iA = i.a(bArr, byteBufferAllocate);
                                    r rVar3 = r.this;
                                    if (rVar3.t < iA) {
                                        rVar3.t = iA;
                                        t.a aVar = rVar3.k;
                                        if (aVar != null) {
                                            v vVar4 = (v) aVar;
                                            if (iA > vVar4.m) {
                                                vVar4.m = iA;
                                            }
                                            if (vVar4.n > 0 || (i2 = vVar4.a.h) <= 0 || vVar4.m <= i2) {
                                                i = i6;
                                            } else {
                                                i = i6;
                                                vVar4.n = vVar4.k + (System.currentTimeMillis() - vVar4.l);
                                            }
                                            FileOutputStream fileOutputStream = r.this.v;
                                            if (fileOutputStream != null) {
                                                fileOutputStream.write(bArr);
                                            }
                                            r rVar4 = r.this;
                                            ByteBuffer byteBufferAllocate2 = ByteBuffer.allocate(iLimit);
                                            byteBufferAllocate2.put(bArr);
                                            byteBufferAllocate2.flip();
                                            rVar4.a(byteBufferAllocate2, i, r.this.d());
                                            r.this.b();
                                            i3 = 1024;
                                        }
                                    }
                                } else {
                                    continue;
                                }
                            } finally {
                                try {
                                    audioRecord2.stop();
                                    r.this.m();
                                    audioRecord2.release();
                                } catch (Throwable th) {
                                }
                            }
                        }
                        r.this.b();
                        audioRecord2.stop();
                    }
                    r.this.m();
                    audioRecord2.release();
                } finally {
                    r.this.m();
                    audioRecord2.release();
                }
            } catch (Exception e) {
                String str = "AudioThread#run " + RecordService.getStackTraceString(e);
                v vVar5 = r.this.i.get();
                if (vVar5 != null) {
                    vVar5.a(SDKConstants.ZCodeConstants.ZCODE_RECORDER_INIT_ERROR, str);
                }
            }
        }
    }

    public r(v vVar, s sVar) {
        super(vVar);
        this.q = 16;
        this.r = 1;
        this.t = 0;
        this.u = null;
        this.v = null;
        this.w = null;
        this.s = sVar;
        n();
    }

    @Override // wishverify.t
    public String c() {
        return "MediaAudioEncoder";
    }

    @Override // wishverify.t
    public void f() throws IOException {
        MediaCodecInfo codecInfoAt;
        this.g = -1;
        this.e = false;
        this.f = false;
        int codecCount = MediaCodecList.getCodecCount();
        int i = 0;
        loop0: while (true) {
            if (i >= codecCount) {
                codecInfoAt = null;
                break;
            }
            codecInfoAt = MediaCodecList.getCodecInfoAt(i);
            if (codecInfoAt.isEncoder()) {
                for (String str : codecInfoAt.getSupportedTypes()) {
                    if (str.equalsIgnoreCase(MimeTypes.AUDIO_AAC)) {
                        break loop0;
                    }
                }
            }
            i++;
        }
        if (codecInfoAt == null) {
            return;
        }
        s sVar = this.s;
        MediaFormat mediaFormatCreateAudioFormat = MediaFormat.createAudioFormat(MimeTypes.AUDIO_AAC, sVar.g, sVar.f);
        mediaFormatCreateAudioFormat.setInteger("aac-profile", 2);
        mediaFormatCreateAudioFormat.setInteger("channel-mask", this.s.f == 1 ? 16 : 12);
        mediaFormatCreateAudioFormat.setInteger("bitrate", 64000);
        mediaFormatCreateAudioFormat.setInteger("channel-count", this.s.f);
        MediaCodec mediaCodecCreateEncoderByType = MediaCodec.createEncoderByType(MimeTypes.AUDIO_AAC);
        this.h = mediaCodecCreateEncoderByType;
        mediaCodecCreateEncoderByType.configure(mediaFormatCreateAudioFormat, (Surface) null, (MediaCrypto) null, 1);
        this.h.start();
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
        this.w = null;
        super.g();
    }

    @Override // wishverify.t
    public void h() {
        super.h();
        this.t = 0;
    }

    @Override // wishverify.t
    public void k() {
        super.k();
        if (this.w == null) {
            a aVar = new a();
            this.w = aVar;
            aVar.start();
        }
    }

    public void m() throws IOException {
        FileOutputStream fileOutputStream = this.v;
        if (fileOutputStream != null) {
            try {
                fileOutputStream.close();
            } catch (IOException e) {
                String str = "MediaAudioEncoder#run " + RecordService.getStackTraceString(e);
                v vVar = this.i.get();
                if (vVar != null) {
                    vVar.a(SDKConstants.ZCodeConstants.ZCODE_RECORDER_INIT_ERROR, str);
                }
            } finally {
                this.v = null;
            }
        }
        File file = this.u;
        if (file != null) {
            i.a(file, 16000, this.r, this.q);
        }
    }

    public void n() {
        this.u = new File(this.s.l);
        try {
            this.v = new FileOutputStream(this.u);
        } catch (FileNotFoundException e) {
            RecordService.getInstance().recordException(e);
            this.v = null;
        }
    }
}
