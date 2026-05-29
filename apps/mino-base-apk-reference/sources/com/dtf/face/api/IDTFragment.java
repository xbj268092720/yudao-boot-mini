package com.dtf.face.api;

import android.widget.FrameLayout;
import java.util.Map;

/* loaded from: classes.dex */
public interface IDTFragment extends IDTFragmentCallBack {

    public interface ICloseCallBack {
        void onBack();

        void onClose();
    }

    public interface IDTCallBack {
        void onElderAudioSwitch(boolean z);

        void onFaceRegionChange(Map<String, Object> map);
    }

    FrameLayout getCameraContainer();

    FrameLayout getPhotinusContainer();

    boolean isActive();

    void onUILoadSuccess();

    void setCloseCallBack(ICloseCallBack iCloseCallBack);

    void setDTCallBack(IDTCallBack iDTCallBack);
}
