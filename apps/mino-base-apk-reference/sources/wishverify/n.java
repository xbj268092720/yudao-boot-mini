package wishverify;

import com.dtf.face.log.RecordService;
import com.dtf.wish.evidence.EvidenceService;
import wishverify.v;

/* loaded from: classes3.dex */
public class n implements Runnable {
    public final /* synthetic */ EvidenceService a;

    public n(EvidenceService evidenceService) {
        this.a = evidenceService;
    }

    @Override // java.lang.Runnable
    public void run() {
        s sVar;
        u uVar = this.a.j;
        if (uVar != null) {
            synchronized (uVar) {
                if (!uVar.f) {
                    synchronized (uVar) {
                        uVar.f = true;
                        t tVar = uVar.h;
                        if (tVar != null) {
                            tVar.e();
                        }
                        t tVar2 = uVar.i;
                        if (tVar2 != null) {
                            tVar2.e();
                        }
                        if (uVar.l > 0) {
                            uVar.k += System.currentTimeMillis() - uVar.l;
                        }
                        RecordService.getInstance().recordEvent(2, "wishEvidence", "type", "pauseRecording");
                        v.a aVar = uVar.j;
                        if (aVar != null && (sVar = uVar.a) != null && sVar.m) {
                            ((EvidenceService) aVar).b(sVar.k, sVar.l, uVar.k, uVar.m, uVar.n);
                        }
                        uVar.o = false;
                        uVar.h.h();
                        uVar.i.h();
                        try {
                            if (uVar.e) {
                                try {
                                    uVar.b.stop();
                                    uVar.b.release();
                                } catch (Exception e) {
                                    RecordService.getInstance().recordEvent(2, "wishEvidence", "type", "endRecord", "exception", RecordService.getStackTraceString(e));
                                }
                            }
                            uVar.e = false;
                            t tVar3 = uVar.i;
                            if (tVar3 != null && (tVar3 instanceof r)) {
                                ((r) tVar3).m();
                            }
                        } catch (Exception e2) {
                            RecordService.getInstance().recordEvent(2, "wishEvidence", "type", "endRecord", "exception", RecordService.getStackTraceString(e2));
                        }
                        v.a aVar2 = uVar.j;
                        if (aVar2 != null) {
                            s sVar2 = uVar.a;
                            ((EvidenceService) aVar2).c(sVar2.k, sVar2.l, uVar.k, uVar.m, uVar.n);
                        }
                    }
                }
            }
        }
    }
}
