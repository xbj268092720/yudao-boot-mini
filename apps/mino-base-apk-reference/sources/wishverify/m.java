package wishverify;

import com.dtf.face.log.RecordService;
import com.dtf.wish.evidence.EvidenceService;

/* loaded from: classes3.dex */
public class m implements Runnable {
    public final /* synthetic */ EvidenceService a;

    public m(EvidenceService evidenceService) {
        this.a = evidenceService;
    }

    @Override // java.lang.Runnable
    public void run() {
        String str = EvidenceService.a;
        synchronized (EvidenceService.b) {
            u uVar = this.a.j;
            if (uVar != null) {
                synchronized (uVar) {
                    uVar.g = true;
                    uVar.b();
                    RecordService.getInstance().recordEvent(2, "wishEvidence", "type", "cancelRecording");
                }
                this.a.j = null;
            }
        }
        this.a.stopSelf();
    }
}
