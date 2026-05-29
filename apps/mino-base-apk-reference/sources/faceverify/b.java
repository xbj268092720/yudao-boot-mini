package faceverify;

import com.dtf.face.ToygerPresenter;
import com.dtf.face.log.RecordService;
import com.dtf.face.utils.ResourceUtil;

/* loaded from: classes2.dex */
public class b implements Runnable {
    public final /* synthetic */ ToygerPresenter a;

    public b(ToygerPresenter toygerPresenter) {
        this.a = toygerPresenter;
    }

    @Override // java.lang.Runnable
    public void run() {
        ToygerPresenter toygerPresenter = this.a;
        if (toygerPresenter.v && toygerPresenter.w.get() == 0) {
            ResourceUtil.cleanVerifyResource(ResourceUtil.CLEAN_ACTION_RELEASE);
        } else {
            RecordService.getInstance().recordEvent(2, "videoReleaseWait", "hasRelease", String.valueOf(this.a.v), "badCaseCount", String.valueOf(this.a.w.get()));
        }
    }
}
