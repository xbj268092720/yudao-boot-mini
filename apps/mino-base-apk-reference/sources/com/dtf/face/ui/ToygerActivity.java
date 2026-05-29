package com.dtf.face.ui;

import android.R;
import android.app.Fragment;
import android.app.FragmentManager;
import android.app.FragmentTransaction;
import android.content.Intent;
import android.content.res.Configuration;
import android.graphics.Point;
import android.os.Bundle;
import android.text.TextUtils;
import android.widget.FrameLayout;
import com.alipay.zoloz.toyger.blob.FaceDataFrameInfo;
import com.dtf.face.ToygerConfig;
import com.dtf.face.ToygerConst;
import com.dtf.face.ToygerPresenter;
import com.dtf.face.api.IDTFragment;
import com.dtf.face.api.IDTWish;
import com.dtf.face.camera.utils.DisplayUtil;
import com.dtf.face.config.OSSConfig;
import com.dtf.face.config.VoiceConfig;
import com.dtf.face.config.WishConfig;
import com.dtf.face.log.RecordConst;
import com.dtf.face.log.RecordService;
import com.dtf.face.ui.toyger.FaceShowElderlyFragment;
import com.dtf.face.ui.toyger.FaceShowFragment;
import com.dtf.face.ui.toyger.FaceShowPresenter;
import com.dtf.face.ui.toyger.IPresenter;
import com.dtf.face.ui.toyger.IWishPresenter;
import com.dtf.face.ui.toyger.NearFarFaceShowFragment;
import com.dtf.face.utils.MiscUtil;
import com.dtf.toyger.base.face.ToygerFaceService;

/* loaded from: classes.dex */
public class ToygerActivity extends FaceBaseActivity {
    public FrameLayout mContainerView;
    public Fragment mFragment;
    public IPresenter presenter;
    private Point screenSizeDp = new Point(0, 0);
    public boolean isMultiMode = false;
    public long onCreateTime = 0;

    /* JADX WARN: Multi-variable type inference failed */
    private IDTFragment initBizFragment() {
        Fragment fragment;
        Class fragmentClass = getFragmentClass();
        if (fragmentClass == null) {
            RecordService.getInstance().recordEvent(2, "ToygerActivityInit", "msg", "FragmentClz Null");
            return null;
        }
        try {
            String str = getClass().getSimpleName() + ":" + this.mContainerView.getId() + ":" + fragmentClass;
            FragmentManager fragmentManager = getFragmentManager();
            FragmentTransaction fragmentTransactionBeginTransaction = fragmentManager.beginTransaction();
            Fragment fragmentFindFragmentByTag = fragmentManager.findFragmentByTag(str);
            if (fragmentFindFragmentByTag != null) {
                if (fragmentFindFragmentByTag.getArguments() == null) {
                    try {
                        fragmentFindFragmentByTag.setArguments(getBizExtras(getIntent()));
                    } catch (Exception e) {
                        RecordService.getInstance().recordException(e);
                    }
                } else {
                    fragmentFindFragmentByTag.getArguments().putAll(getBizExtras(getIntent()));
                }
                fragmentTransactionBeginTransaction.attach(fragmentFindFragmentByTag);
                fragment = fragmentFindFragmentByTag;
            } else {
                Fragment fragment2 = (Fragment) fragmentClass.newInstance();
                fragment2.setArguments(getBizExtras(getIntent()));
                fragmentTransactionBeginTransaction.replace(this.mContainerView.getId(), fragment2, str);
                fragment = fragment2;
            }
            fragmentTransactionBeginTransaction.commitAllowingStateLoss();
            this.mFragment = fragment;
            return (IDTFragment) fragment;
        } catch (Exception e2) {
            RecordService.getInstance().recordEvent(2, "ToygerActivityInit", "msg", RecordService.getStackTraceString(e2));
            return null;
        }
    }

    private void initContainerView() {
        this.mContainerView = new FrameLayout(this);
        this.mContainerView.setLayoutParams(new FrameLayout.LayoutParams(-1, -1));
        this.mContainerView.setId(R.id.primary);
        setContentView(this.mContainerView);
    }

    private void sendResponseAndFinish(String str, String str2) {
        RecordService.getInstance().recordEvent(2, "ToygerActivityClose", RecordConst.LOG_ERR_CODE, str);
        ToygerPresenter.getInstance().a(str, str2);
        finish();
    }

    public Class getFragmentClass() {
        Class<? extends IDTFragment> uiCustomFragment = ToygerConfig.getInstance().getUiCustomFragment();
        if (uiCustomFragment != null && !Fragment.class.isAssignableFrom(uiCustomFragment)) {
            uiCustomFragment = null;
        }
        Class<? extends IDTFragment> cls = (uiCustomFragment == null || ToygerConfig.getInstance().getWishConfig() == null || IDTWish.class.isAssignableFrom(uiCustomFragment)) ? uiCustomFragment : null;
        if (cls == null) {
            return ToygerConfig.getInstance().getWishConfig() != null ? ToygerConfig.getInstance().getWishFragmentClz() : ToygerConfig.getInstance().isElemUI() ? ToygerConfig.getInstance().getElemeFragmentClz() : ToygerConfig.getInstance().isNeedNearFar() ? NearFarFaceShowFragment.class : TextUtils.equals(ToygerConfig.getInstance().getSuitableType(), "1") ? FaceShowElderlyFragment.class : FaceShowFragment.class;
        }
        return cls;
    }

    public void initBizPresenter() {
        IPresenter iPresenter = this.presenter;
        if (iPresenter == null || !(iPresenter instanceof IWishPresenter)) {
            return;
        }
        ((IWishPresenter) iPresenter).setWishControlCallback(new IWishPresenter.IWishControlCallback() { // from class: com.dtf.face.ui.ToygerActivity.1
            @Override // com.dtf.face.ui.toyger.IWishPresenter.IWishControlCallback
            public String getBizId() {
                return ToygerConfig.getInstance().getZimId();
            }

            @Override // com.dtf.face.ui.toyger.IWishPresenter.IWishControlCallback
            public OSSConfig getOSSConfig() {
                return ToygerConfig.getInstance().getAliyunOssConfig();
            }

            @Override // com.dtf.face.ui.toyger.IWishPresenter.IWishControlCallback
            public VoiceConfig getVoiceConfig() {
                if (ToygerConfig.getInstance().getAndroidClientConfig() != null) {
                    return ToygerConfig.getInstance().getAndroidClientConfig().getAndroidVoiceConfig();
                }
                return null;
            }

            @Override // com.dtf.face.ui.toyger.IWishPresenter.IWishControlCallback
            public WishConfig getWishConfig() {
                return ToygerConfig.getInstance().getWishConfig();
            }

            @Override // com.dtf.face.ui.toyger.IWishPresenter.IWishControlCallback
            public boolean hasCaptureHighQualityImage() {
                return !TextUtils.isEmpty(FaceDataFrameInfo.info_cache_bak);
            }

            @Override // com.dtf.face.ui.toyger.IWishPresenter.IWishControlCallback
            public void onWishComplete() {
                ToygerFaceService toygerFaceService = ToygerPresenter.getInstance().c;
                if (toygerFaceService != null) {
                    try {
                        toygerFaceService.updateNativeState(104, String.valueOf(true));
                    } catch (Exception unused) {
                    }
                }
            }

            @Override // com.dtf.face.ui.toyger.IWishPresenter.IWishControlCallback
            public void setCanHandleHighQualityImage(boolean z) {
                ToygerFaceService toygerFaceService = ToygerPresenter.getInstance().c;
                if (toygerFaceService != null) {
                    try {
                        toygerFaceService.updateNativeState(103, String.valueOf(z));
                    } catch (Exception unused) {
                    }
                }
            }
        });
    }

    @Override // android.app.Activity
    public void onActivityResult(int i, int i2, Intent intent) {
        IPresenter iPresenter = this.presenter;
        if (iPresenter != null) {
            iPresenter.onActivityResult(i, i2, intent);
        }
    }

    @Override // android.app.Activity
    public void onBackPressed() {
        IPresenter iPresenter = this.presenter;
        if (iPresenter == null || !iPresenter.onBackPressed()) {
            super.onBackPressed();
        }
    }

    @Override // android.app.Activity, android.content.ComponentCallbacks
    public void onConfigurationChanged(Configuration configuration) {
        Point point;
        int i;
        super.onConfigurationChanged(configuration);
        Point screenDp = DisplayUtil.getScreenDp(configuration);
        long jCurrentTimeMillis = System.currentTimeMillis() - this.onCreateTime;
        if (screenDp != null && (point = this.screenSizeDp) != null && (i = screenDp.x) != 0 && point.x != i && jCurrentTimeMillis > 500) {
            RecordService recordService = RecordService.getInstance();
            String[] strArr = new String[6];
            strArr[0] = "screenSize";
            strArr[1] = this.screenSizeDp.toString();
            strArr[2] = "newScreenSize";
            strArr[3] = screenDp.toString();
            strArr[4] = "newConfig";
            strArr[5] = configuration == null ? "null" : configuration.toString();
            recordService.recordEvent(2, "onConfigurationChanged", strArr);
            ToygerPresenter.getInstance().a(ToygerConst.ZcodeConstants.ZCODE_SCREEN_CHANGE, (String) null);
            finish();
        }
        this.screenSizeDp = screenDp;
    }

    @Override // com.dtf.face.ui.FaceBaseActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        initContainerView();
        initBizFragment();
        try {
            if (ToygerConfig.getInstance().getWishConfig() != null) {
                Class wishPresenterClz = ToygerConfig.getInstance().getWishPresenterClz();
                if (wishPresenterClz == null || !FaceShowPresenter.class.isAssignableFrom(wishPresenterClz)) {
                    throw new RuntimeException(wishPresenterClz != null ? wishPresenterClz.getCanonicalName() : "NullWish");
                }
                this.presenter = (IPresenter) wishPresenterClz.newInstance();
            } else {
                this.presenter = new FaceShowPresenter();
            }
            this.presenter = ToygerConfig.getInstance().getWishConfig() != null ? (IPresenter) ToygerConfig.getInstance().getWishPresenterClz().newInstance() : new FaceShowPresenter();
        } catch (Throwable th) {
            RecordService.getInstance().recordEvent(2, "ToygerActivityInit", "msg", RecordService.getStackTraceString(th));
        }
        if (isLanguageChange()) {
            RecordService.getInstance().recordEvent(2, "ToygerActivityInit", "msg", FaceBaseActivity.S_LANGUAGE);
            sendResponseAndFinish(ToygerConst.ZcodeConstants.ZCODE_USER_BACK, "");
            return;
        }
        if (this.mFragment == null || this.presenter == null) {
            sendResponseAndFinish("Z7001", "");
            return;
        }
        initBizPresenter();
        this.presenter.onCreate((IDTFragment) this.mFragment, this);
        if (getIntent().getStringExtra("comeFrom") == null) {
            RecordService.getInstance().recordEventCustomZimId("ab05c5fe1172477aa023e3046a6abbd2");
        }
        MiscUtil.setActivityScreenBrightness(this, 1.0f);
        this.isMultiMode = isInMultiWindowMode();
        Configuration configuration = ToygerConfig.getInstance().getContext().getResources().getConfiguration();
        this.screenSizeDp = DisplayUtil.getScreenDp(configuration);
        this.onCreateTime = System.currentTimeMillis();
        RecordService.getInstance().recordEvent(2, "configuration", "msg", configuration.toString(), "screenSizeDp", this.screenSizeDp.toString(), "isMultiMode", String.valueOf(this.isMultiMode));
    }

    @Override // com.dtf.face.ui.FaceBaseActivity, android.app.Activity
    public void onDestroy() {
        IPresenter iPresenter = this.presenter;
        if (iPresenter != null) {
            iPresenter.onDestroy();
        }
        super.onDestroy();
    }

    @Override // android.app.Activity
    public void onMultiWindowModeChanged(boolean z, Configuration configuration) {
        super.onMultiWindowModeChanged(z, configuration);
        RecordService.getInstance().recordEvent(2, "onMultiWindowModeChanged", "isInMultiWindowMode", String.valueOf(z), "newConfig", configuration.toString());
    }

    @Override // android.app.Activity
    public void onPause() {
        super.onPause();
        IPresenter iPresenter = this.presenter;
        if (iPresenter != null) {
            iPresenter.onPause();
        }
    }

    @Override // com.dtf.face.ui.FaceBaseActivity, android.app.Activity
    public void onResume() {
        super.onResume();
        IPresenter iPresenter = this.presenter;
        if (iPresenter != null) {
            iPresenter.onResume();
        }
    }

    @Override // android.app.Activity
    public void onStart() {
        super.onStart();
        IPresenter iPresenter = this.presenter;
        if (iPresenter != null) {
            iPresenter.onViewAttach((IDTFragment) this.mFragment, this);
            this.presenter.onStart();
        }
    }

    @Override // com.dtf.face.ui.FaceBaseActivity, android.app.Activity
    public void onStop() {
        super.onStop();
        IPresenter iPresenter = this.presenter;
        if (iPresenter != null) {
            iPresenter.onStop();
        }
    }
}
