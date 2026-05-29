package wishverify;

import android.animation.ValueAnimator;
import com.dtf.wish.widget.VoiceView;

/* loaded from: classes3.dex */
public class d0 implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ VoiceView a;

    public d0(VoiceView voiceView) {
        this.a = voiceView;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public void onAnimationUpdate(ValueAnimator valueAnimator) {
        this.a.m = ((Float) valueAnimator.getAnimatedValue()).floatValue();
        this.a.invalidate();
    }
}
