package com.eidlink.idocr.sdk.listener;

import com.eidlink.idocr.sdk.bean.TravelFirstRequest;

/* loaded from: classes.dex */
public interface OnTravelFirstListener {
    void onReadTravelSuccess(TravelFirstRequest travelFirstRequest);

    void onTravelFailed(String str);
}
