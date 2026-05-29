package com.dtf.face.verify;

import android.content.Context;
import java.util.Map;

/* loaded from: classes.dex */
public interface IFlowCheck {
    String getCurrentFlow();

    boolean gotoNextFlow(Context context, String str, String str2, Map<String, Object> map);
}
