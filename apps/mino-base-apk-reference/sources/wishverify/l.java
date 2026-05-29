package wishverify;

import com.dtf.wish.evidence.EvidenceService;

/* loaded from: classes3.dex */
public class l implements Runnable {
    public final /* synthetic */ EvidenceService a;

    public l(EvidenceService evidenceService) {
        this.a = evidenceService;
    }

    @Override // java.lang.Runnable
    public void run() {
        u uVar = this.a.j;
        if (uVar != null) {
            uVar.b();
            this.a.j = null;
        }
    }
}
