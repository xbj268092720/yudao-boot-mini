package wishverify;

import com.dtf.wish.widget.VoiceView;

/* loaded from: classes3.dex */
public class e0 implements Runnable {
    public final /* synthetic */ VoiceView a;

    public e0(VoiceView voiceView) {
        this.a = voiceView;
    }

    @Override // java.lang.Runnable
    public void run() {
        this.a.a.addFirst(this.a.a.pollLast());
        this.a.invalidate();
        VoiceView voiceView = this.a;
        voiceView.n.postDelayed(this, voiceView.g);
    }
}
