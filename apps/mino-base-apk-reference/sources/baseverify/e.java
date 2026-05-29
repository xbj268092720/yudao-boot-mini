package baseverify;

import android.content.Context;
import android.text.TextUtils;
import android.util.Pair;
import androidx.media3.extractor.text.ttml.TtmlNode;
import com.alipay.sdk.m.y.o;
import com.dtf.face.log.RecordService;
import com.dtf.face.network.APICallback;
import com.dtf.face.thread.ThreadControl;
import com.dtf.face.utils.ClientConfigUtil;
import com.dtf.face.utils.DownloadUtil;
import com.dtf.face.utils.LocalPreferencesUtil;
import com.dtf.face.utils.ModelDownloadUtil;
import java.io.File;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.atomic.AtomicInteger;

/* loaded from: classes.dex */
public class e {
    public Map<String, CopyOnWriteArrayList<APICallback<String>>> a;
    public List<String> b;
    public List<String> c;
    public AtomicInteger d;
    public String e = "";
    public String f;
    public String g;

    public class a implements Runnable {
        public final /* synthetic */ Context a;
        public final /* synthetic */ List b;
        public final /* synthetic */ boolean c;
        public final /* synthetic */ APICallback d;

        public a(Context context, List list, boolean z, APICallback aPICallback) {
            this.a = context;
            this.b = list;
            this.c = z;
            this.d = aPICallback;
        }

        @Override // java.lang.Runnable
        public void run() {
            e eVar = e.this;
            Context context = this.a;
            List list = this.b;
            boolean z = this.c;
            APICallback<String> aPICallback = this.d;
            String str = eVar.f;
            String str2 = eVar.g;
            if (ModelDownloadUtil.chooseValidLocalModel(context, str, str2 != null && str2.contains(ModelDownloadUtil.FACE_HIGH_MODEL_SPLIT)) != null) {
                if (aPICallback != null) {
                    aPICallback.onSuccess(com.alipay.sdk.m.k0.c.p);
                    return;
                }
                return;
            }
            synchronized (ModelDownloadUtil.class) {
                eVar.a();
                String str3 = eVar.f;
                String str4 = eVar.g;
                if (ModelDownloadUtil.chooseValidLocalModel(context, str3, str4 != null && str4.contains(ModelDownloadUtil.FACE_HIGH_MODEL_SPLIT)) != null) {
                    if (aPICallback != null) {
                        aPICallback.onSuccess(com.alipay.sdk.m.k0.c.p);
                    }
                    return;
                }
                RecordService recordService = RecordService.getInstance();
                String[] strArr = new String[2];
                strArr[0] = "status";
                strArr[1] = z ? "preload" : "backup";
                recordService.recordEvent(4, "modelDownload", strArr);
                if (list != null) {
                    for (int i = 0; i < list.size(); i++) {
                        String str5 = (String) list.get(i);
                        String lowerCase = str5.toLowerCase();
                        if (!TextUtils.isEmpty(str5) && ((lowerCase.startsWith(com.alipay.sdk.m.n.a.s) || lowerCase.startsWith("www")) && !eVar.b.contains(str5) && !eVar.c.contains(str5) && !eVar.e.equals(str5))) {
                            eVar.b.add(str5);
                        }
                    }
                }
                if (eVar.a.get(eVar.f) != null) {
                    if (aPICallback != null) {
                        eVar.a.get(eVar.f).add(aPICallback);
                    }
                    return;
                }
                CopyOnWriteArrayList<APICallback<String>> copyOnWriteArrayList = new CopyOnWriteArrayList<>();
                if (aPICallback != null) {
                    copyOnWriteArrayList.add(aPICallback);
                }
                eVar.a.put(eVar.f, copyOnWriteArrayList);
                eVar.a(context, eVar.f, ModelDownloadUtil.getLocalStoreDir(context), eVar.g, new f(eVar, System.currentTimeMillis()));
            }
        }
    }

    public class b implements APICallback<Pair<File, String>> {
        public final /* synthetic */ long a;
        public final /* synthetic */ APICallback b;
        public final /* synthetic */ Context c;
        public final /* synthetic */ String d;
        public final /* synthetic */ String e;
        public final /* synthetic */ String f;

        public b(long j, APICallback aPICallback, Context context, String str, String str2, String str3) {
            this.a = j;
            this.b = aPICallback;
            this.c = context;
            this.d = str;
            this.e = str2;
            this.f = str3;
        }

        public void a(int i, String str, long j) {
            long j2 = j - this.a;
            RecordService recordService = RecordService.getInstance();
            String[] strArr = new String[10];
            strArr[0] = "status";
            strArr[1] = TtmlNode.END;
            strArr[2] = "url";
            strArr[3] = e.this.e;
            strArr[4] = o.c;
            strArr[5] = String.valueOf(i);
            strArr[6] = "msg";
            if (str == null) {
                str = "NULL";
            }
            strArr[7] = str;
            strArr[8] = "totalCost";
            strArr[9] = String.valueOf(j2);
            recordService.recordEvent(4, "modelDownload", strArr);
        }

        @Override // com.dtf.face.network.APICallback
        public void onError(String str, String str2, String str3) {
            a(str.equals(DownloadUtil.ERR_CODE_INVALID_MODEL) ? -1 : 0, str + "-" + str2 + "-" + str3, System.currentTimeMillis());
            e eVar = e.this;
            if (!eVar.c.contains(eVar.e)) {
                e eVar2 = e.this;
                eVar2.c.add(eVar2.e);
            }
            e eVar3 = e.this;
            eVar3.e = "";
            eVar3.a(this.c, this.d, this.e, this.f, this.b);
        }

        @Override // com.dtf.face.network.APICallback
        public void onSuccess(Pair<File, String> pair) {
            Pair<File, String> pair2 = pair;
            long jCurrentTimeMillis = System.currentTimeMillis();
            long j = jCurrentTimeMillis - this.a;
            if (pair2 == null) {
                onError(DownloadUtil.ERR_CODE_NULL_PARAMS, "Null file", null);
                return;
            }
            if (j <= 5) {
                if (ClientConfigUtil.needUploadInvalidModel()) {
                    ThreadControl.runOnMultiThread(new g(this, pair2));
                    return;
                } else {
                    ModelDownloadUtil.cleanModel(this.c, this.d);
                    onError(DownloadUtil.ERR_CODE_INVALID_MODEL, "Null file", null);
                    return;
                }
            }
            Object obj = pair2.second;
            String lowerCase = obj != null ? ((String) obj).toLowerCase() : "";
            if (lowerCase.startsWith(com.alipay.sdk.m.n.a.s) || lowerCase.startsWith("www")) {
                LocalPreferencesUtil.putString("faceModelURL", (String) pair2.second);
                APICallback aPICallback = this.b;
                if (aPICallback == null) {
                    onError(DownloadUtil.ERR_CODE_MD5_ERROR, "Rename MD5 error", null);
                    return;
                }
                aPICallback.onSuccess(pair2.first);
            } else {
                APICallback aPICallback2 = this.b;
                if (aPICallback2 != null) {
                    aPICallback2.onSuccess(pair2.first);
                }
            }
            a(1, null, jCurrentTimeMillis);
        }
    }

    public e(String str, String str2) {
        this.f = str;
        this.g = str2;
    }

    public void a(Context context, List<String> list, boolean z, APICallback<String> aPICallback) {
        ThreadControl.runOnSingleThread(new a(context, list, z, aPICallback));
    }

    public final synchronized void a() {
        if (this.b == null) {
            this.b = new CopyOnWriteArrayList();
        }
        if (this.d == null) {
            this.d = new AtomicInteger(0);
        }
        if (this.a == null) {
            this.a = new ConcurrentHashMap();
        }
        if (this.c == null) {
            this.c = new CopyOnWriteArrayList();
        }
    }

    public final void a(Context context, String str, String str2, String str3, APICallback<File> aPICallback) {
        if (this.b.size() == 0) {
            if (aPICallback != null) {
                aPICallback.onError(DownloadUtil.ERR_CODE_NO_URLS, RecordService.getInstance().getSessionId(), null);
            }
        } else {
            this.d.incrementAndGet();
            long jCurrentTimeMillis = System.currentTimeMillis();
            this.e = this.b.remove(0);
            RecordService.getInstance().recordEvent(4, "modelDownload", "status", TtmlNode.START, "url", this.e, "left", String.valueOf(this.b.size()));
            DownloadUtil.downloadFileAsync(this.e, str2, str3, str, 0, new b(jCurrentTimeMillis, aPICallback, context, str, str2, str3));
        }
    }
}
