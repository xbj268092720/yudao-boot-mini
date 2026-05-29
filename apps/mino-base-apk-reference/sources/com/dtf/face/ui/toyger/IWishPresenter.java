package com.dtf.face.ui.toyger;

import com.dtf.face.config.OSSConfig;
import com.dtf.face.config.VoiceConfig;
import com.dtf.face.config.WishConfig;

/* loaded from: classes.dex */
public interface IWishPresenter {

    public interface IWishControlCallback {
        String getBizId();

        OSSConfig getOSSConfig();

        VoiceConfig getVoiceConfig();

        WishConfig getWishConfig();

        boolean hasCaptureHighQualityImage();

        void onWishComplete();

        void setCanHandleHighQualityImage(boolean z);
    }

    void setWishControlCallback(IWishControlCallback iWishControlCallback);
}
