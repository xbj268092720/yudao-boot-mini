package faceverify;

import android.graphics.PointF;
import com.dtf.toyger.base.ToygerAttr;
import faceverify.c0;
import java.util.Map;

/* loaded from: classes2.dex */
public interface b0<State extends c0, Attr extends ToygerAttr> {
    PointF onAlignDepthPoint(PointF pointF);

    boolean onEvent(int i, Map<String, Object> map);
}
