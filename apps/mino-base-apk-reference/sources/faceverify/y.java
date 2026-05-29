package faceverify;

import com.dtf.face.ui.toyger.FaceShowElderlyFragment;
import com.dtf.face.utils.DownloadUtil;
import java.io.File;

/* loaded from: classes2.dex */
public final class y implements Runnable {
    public final /* synthetic */ String a;
    public final /* synthetic */ String b;

    public y(String str, String str2) {
        this.a = str;
        this.b = str2;
    }

    @Override // java.lang.Runnable
    public void run() {
        String strValueOf = String.valueOf(this.a.hashCode());
        if (w.b.get(strValueOf) != null) {
            return;
        }
        w.b.put(strValueOf, 1);
        String str = this.b;
        StringBuilder sb = new StringBuilder();
        File file = w.g;
        if (DownloadUtil.downloadFileSync(str, sb.append(file.getAbsolutePath()).append(File.separator).toString(), this.a + FaceShowElderlyFragment.AUDIO_FORM, null, 0) && w.a(this.a)) {
            w.a(file.getAbsolutePath(), this.a, true);
        }
    }
}
