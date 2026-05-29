package wishverify;

import com.dtf.voice.api.VoiceResponse;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;

/* loaded from: classes3.dex */
public class y {
    public boolean c;
    public boolean d;
    public volatile boolean e = true;
    public volatile boolean f = false;
    public List<VoiceResponse> a = new CopyOnWriteArrayList();
    public long b = 0;

    /* JADX WARN: Removed duplicated region for block: B:8:0x000b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public synchronized boolean a() {
        boolean z;
        if (this.e) {
            z = this.f;
        }
        return z;
    }
}
