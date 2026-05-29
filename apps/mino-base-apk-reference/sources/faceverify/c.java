package faceverify;

import android.os.Handler;
import com.dtf.face.ToygerConst;
import com.dtf.face.ToygerPresenter;
import com.dtf.face.camera.CameraData;
import java.util.concurrent.CopyOnWriteArrayList;

/* loaded from: classes2.dex */
public class c implements k {
    public final /* synthetic */ ToygerPresenter a;

    public c(ToygerPresenter toygerPresenter) {
        this.a = toygerPresenter;
    }

    @Override // faceverify.k
    public void a(String str, String str2) {
        ToygerPresenter toygerPresenter = this.a;
        CopyOnWriteArrayList<CameraData> copyOnWriteArrayList = toygerPresenter.r;
        if (copyOnWriteArrayList != null) {
            copyOnWriteArrayList.clear();
        }
        CopyOnWriteArrayList<CameraData> copyOnWriteArrayList2 = toygerPresenter.q;
        if (copyOnWriteArrayList2 != null) {
            copyOnWriteArrayList2.clear();
        }
        ToygerPresenter toygerPresenter2 = this.a;
        toygerPresenter2.f.i = str;
        synchronized (toygerPresenter2) {
            Handler handler = toygerPresenter2.g;
            if (handler != null) {
                handler.sendEmptyMessage(ToygerConst.TOYGER_UI_MSG_FACE_COMPLETE);
            }
        }
    }

    @Override // faceverify.k
    public void a() {
        ToygerPresenter toygerPresenter = this.a;
        toygerPresenter.f.i = null;
        synchronized (toygerPresenter) {
            Handler handler = toygerPresenter.g;
            if (handler != null) {
                handler.sendEmptyMessage(ToygerConst.TOYGER_UI_MSG_FACE_COMPLETE);
            }
        }
    }
}
