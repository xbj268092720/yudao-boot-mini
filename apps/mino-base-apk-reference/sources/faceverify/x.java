package faceverify;

import android.text.TextUtils;
import com.dtf.face.config.IConstValues;
import com.dtf.face.log.RecordService;
import com.dtf.face.ui.toyger.FaceShowElderlyFragment;
import com.dtf.face.utils.DownloadUtil;
import java.io.File;
import java.util.HashMap;
import java.util.Map;

/* loaded from: classes2.dex */
public final class x implements Runnable {
    public final /* synthetic */ HashMap a;

    public x(HashMap map) {
        this.a = map;
    }

    @Override // java.lang.Runnable
    public void run() {
        if (w.f) {
            return;
        }
        boolean unused = w.f = true;
        for (Map.Entry entry : this.a.entrySet()) {
            if (!TextUtils.equals((CharSequence) entry.getKey(), IConstValues.SUITABLE_TYPE_KEY) && !((String) entry.getKey()).startsWith("sigdtf")) {
                String str = (String) entry.getKey();
                if (!w.b.containsKey(entry.getKey()) && DownloadUtil.downloadFileSync((String) entry.getValue(), w.g.getAbsolutePath() + File.separator, str + FaceShowElderlyFragment.AUDIO_FORM, null, 3) && !w.a(str)) {
                    RecordService.getInstance().recordEvent(2, "suitableError", "msg", "md5 check fail", "fileName", str);
                }
            }
        }
    }
}
