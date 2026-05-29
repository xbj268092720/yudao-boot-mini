package faceverify;

import com.dtf.face.ToygerPresenter;
import java.util.concurrent.CopyOnWriteArrayList;

/* loaded from: classes2.dex */
public class d implements Runnable {
    public final /* synthetic */ ToygerPresenter a;

    public d(ToygerPresenter toygerPresenter) {
        this.a = toygerPresenter;
    }

    @Override // java.lang.Runnable
    public void run() {
        ToygerPresenter toygerPresenter = this.a;
        if (toygerPresenter.r == null) {
            toygerPresenter.r = new CopyOnWriteArrayList<>();
        }
        ToygerPresenter toygerPresenter2 = this.a;
        toygerPresenter2.r.addAll(toygerPresenter2.q);
        while (this.a.r.size() > Math.max(this.a.s, 0)) {
            this.a.r.remove(0);
        }
    }
}
