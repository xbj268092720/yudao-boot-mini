package com.dtf.face.ui.toyger;

import android.app.Activity;
import android.content.Intent;
import com.dtf.face.api.IDTFragment;

/* loaded from: classes.dex */
public interface IPresenter {
    boolean isViewActive();

    void onActivityResult(int i, int i2, Intent intent);

    boolean onBackPressed();

    void onCreate(IDTFragment iDTFragment, Activity activity);

    void onDestroy();

    void onPause();

    void onResume();

    void onStart();

    void onStop();

    void onViewAttach(IDTFragment iDTFragment, Activity activity);
}
