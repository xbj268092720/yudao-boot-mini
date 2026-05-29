package baseverify;

import android.text.TextUtils;
import com.alipay.sdk.m.y.o;
import com.dtf.face.log.RecordConst;
import com.dtf.face.log.RecordService;
import com.dtf.face.network.APICallback;
import com.dtf.face.utils.ModelDownloadUtil;
import io.rong.imlib.stats.StatsDataManager;
import java.io.File;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;

/* loaded from: classes.dex */
public class f implements APICallback<File> {
    public final /* synthetic */ long a;
    public final /* synthetic */ e b;

    public f(e eVar, long j) {
        this.b = eVar;
        this.a = j;
    }

    public void a(boolean z, String str) {
        RecordService recordService = RecordService.getInstance();
        String[] strArr = new String[10];
        strArr[0] = "status";
        strArr[1] = "total";
        strArr[2] = o.c;
        strArr[3] = z ? "1" : "0";
        strArr[4] = "cost";
        strArr[5] = String.valueOf(System.currentTimeMillis() - this.a);
        strArr[6] = StatsDataManager.COUNT;
        strArr[7] = String.valueOf(this.b.d.get());
        strArr[8] = RecordConst.LOG_ERR_MSG;
        if (TextUtils.isEmpty(str)) {
            str = "NULL";
        }
        strArr[9] = str;
        recordService.recordEvent(4, "modelDownload", strArr);
        this.b.d.set(0);
        this.b.b.clear();
    }

    @Override // com.dtf.face.network.APICallback
    public void onError(String str, String str2, String str3) {
        CopyOnWriteArrayList<APICallback<String>> copyOnWriteArrayListRemove;
        a(false, str);
        synchronized (ModelDownloadUtil.class) {
            e eVar = this.b;
            copyOnWriteArrayListRemove = eVar.a.remove(eVar.f);
        }
        if (copyOnWriteArrayListRemove != null) {
            Iterator<APICallback<String>> it = copyOnWriteArrayListRemove.iterator();
            while (it.hasNext()) {
                it.next().onError(str, str2, str3);
            }
        }
    }

    @Override // com.dtf.face.network.APICallback
    public void onSuccess(File file) {
        CopyOnWriteArrayList<APICallback<String>> copyOnWriteArrayListRemove;
        a(true, "");
        synchronized (ModelDownloadUtil.class) {
            e eVar = this.b;
            copyOnWriteArrayListRemove = eVar.a.remove(eVar.f);
        }
        if (copyOnWriteArrayListRemove != null) {
            Iterator<APICallback<String>> it = copyOnWriteArrayListRemove.iterator();
            while (it.hasNext()) {
                it.next().onSuccess(com.alipay.sdk.m.k0.c.p);
            }
        }
    }
}
