package com.eidlink.idocr.e;

import com.eidlink.idocr.sdk.bean.EidlinkResult;
import org.json.JSONException;

/* compiled from: BaseManager.java */
/* loaded from: classes.dex */
public class l {
    @Deprecated
    public void onApdu() {
        f.d().a();
    }

    public void onCardStatus(int i) {
        f.d().b(i);
    }

    public void onFailed(int i) {
        f.d().c(i);
    }

    public void onSignSuccess(String str, String str2) throws JSONException {
        f.d().a(str, str2);
    }

    public void onStart() {
        f.d().c();
    }

    public void onSuccess(EidlinkResult eidlinkResult) {
        f.d().a(eidlinkResult);
    }

    public void onTravelSuccess(EidlinkResult eidlinkResult) {
        f.d().b(eidlinkResult);
    }

    public void onFailed(int i, String str) {
        f.d().a(i, str);
    }
}
