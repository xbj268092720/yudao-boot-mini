package wishverify;

import android.media.MediaMuxer;
import android.text.TextUtils;
import com.dtf.face.log.RecordService;
import com.dtf.voice.constant.SDKConstants;
import com.dtf.wish.evidence.EvidenceService;

/* loaded from: classes3.dex */
public class o implements Runnable {
    public final /* synthetic */ String a;
    public final /* synthetic */ String b;
    public final /* synthetic */ EvidenceService c;

    public o(EvidenceService evidenceService, String str, String str2) {
        this.c = evidenceService;
        this.a = str;
        this.b = str2;
    }

    /* JADX WARN: Removed duplicated region for block: B:59:0x0094 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void run() {
        EvidenceService evidenceService = this.c;
        u uVar = evidenceService.j;
        if (uVar == null) {
            s sVar = evidenceService.i;
            if (sVar != null) {
                sVar.k = this.a;
                sVar.l = this.b;
            }
            evidenceService.a();
            return;
        }
        String str = this.a;
        String str2 = this.b;
        synchronized (uVar) {
            if (uVar.f) {
                if (!TextUtils.isEmpty(str) && !TextUtils.isEmpty(str2)) {
                    s sVar2 = uVar.a;
                    sVar2.k = str;
                    sVar2.l = str2;
                    uVar.o = true;
                }
                uVar.k = 0L;
                uVar.l = 0L;
                uVar.m = 0;
                uVar.n = -1L;
                if (!uVar.o) {
                    synchronized (uVar) {
                        t tVar = uVar.h;
                        if (tVar != null) {
                            tVar.i();
                        }
                        t tVar2 = uVar.i;
                        if (tVar2 != null) {
                            tVar2.i();
                        }
                        uVar.f = false;
                        uVar.l = System.currentTimeMillis();
                        RecordService.getInstance().recordEvent(2, "wishEvidence", "type", "resumeRecording");
                    }
                    return;
                }
                try {
                    uVar.b = new MediaMuxer(uVar.a.k, 0);
                    for (int i = 0; i < uVar.p.size(); i++) {
                        uVar.r.put(uVar.q.get(uVar.p.get(i)), Integer.valueOf(uVar.b.addTrack(uVar.p.get(i))));
                    }
                    t tVar3 = uVar.i;
                    if (tVar3 != null && (tVar3 instanceof r)) {
                        ((r) tVar3).n();
                    }
                    uVar.b.start();
                    uVar.e = true;
                } catch (Throwable th) {
                    uVar.a(SDKConstants.ZCodeConstants.ZCODE_RECORDER_INIT_ERROR, RecordService.getStackTraceString(th));
                }
                synchronized (uVar) {
                }
            }
        }
    }
}
