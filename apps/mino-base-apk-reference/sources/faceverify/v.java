package faceverify;

import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.view.animation.DecelerateInterpolator;
import android.view.animation.LinearInterpolator;
import com.dtf.face.ui.widge.DtfWaveView;
import java.util.ArrayList;

/* loaded from: classes2.dex */
public class v {
    public DtfWaveView a;
    public AnimatorSet b;

    public v(DtfWaveView dtfWaveView) {
        this.a = dtfWaveView;
        a();
    }

    public final void a() {
        if (this.a != null) {
            ArrayList arrayList = new ArrayList();
            ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(this.a, "waveShiftRatio", 0.0f, 1.0f);
            objectAnimatorOfFloat.setRepeatCount(-1);
            objectAnimatorOfFloat.setDuration(1000L);
            objectAnimatorOfFloat.setInterpolator(new LinearInterpolator());
            arrayList.add(objectAnimatorOfFloat);
            ObjectAnimator objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(this.a, "waterLevelRatio", 0.0f, 0.6f);
            objectAnimatorOfFloat2.setDuration(10000L);
            objectAnimatorOfFloat2.setInterpolator(new DecelerateInterpolator());
            arrayList.add(objectAnimatorOfFloat2);
            ObjectAnimator objectAnimatorOfFloat3 = ObjectAnimator.ofFloat(this.a, "amplitudeRatio", 0.03f, 0.03f);
            objectAnimatorOfFloat3.setRepeatCount(-1);
            objectAnimatorOfFloat3.setRepeatMode(2);
            objectAnimatorOfFloat3.setDuration(5000L);
            objectAnimatorOfFloat3.setInterpolator(new LinearInterpolator());
            arrayList.add(objectAnimatorOfFloat3);
            AnimatorSet animatorSet = new AnimatorSet();
            this.b = animatorSet;
            animatorSet.playTogether(arrayList);
        }
    }
}
