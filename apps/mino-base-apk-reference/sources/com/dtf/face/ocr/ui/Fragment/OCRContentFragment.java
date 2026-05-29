package com.dtf.face.ocr.ui.Fragment;

import android.animation.Animator;
import android.animation.ObjectAnimator;
import android.app.Fragment;
import android.app.FragmentManager;
import android.app.FragmentTransaction;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.RectF;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import android.util.DisplayMetrics;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.DecelerateInterpolator;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.Toast;
import com.dtf.face.ToygerConfig;
import com.dtf.face.ToygerConst;
import com.dtf.face.api.IDTUICallBack;
import com.dtf.face.api.IDTUIListener;
import com.dtf.face.camera.utils.DisplayUtil;
import com.dtf.face.log.RecordConst;
import com.dtf.face.log.RecordService;
import com.dtf.face.network.model.OCRInfo;
import com.dtf.face.ocr.ITakePhotoPresenter;
import com.dtf.face.ocr.OCRConst;
import com.dtf.face.ocr.OCRCustomConfigUtil;
import com.dtf.face.ocr.R;
import com.dtf.face.ocr.api.IDTOCRContentFragment;
import com.dtf.face.ocr.api.IDTOCRTakePhotoFragment;
import com.dtf.face.ocr.api.IOCRCallback;
import com.dtf.face.ocr.entify.ErrorModel;
import com.dtf.face.ocr.ui.OCRActivity;
import com.dtf.face.ocr.ui.overlay.OcrCommonOverlay;
import com.dtf.face.ocr.ui.overlay.OcrLoadingOverlay;
import com.dtf.face.ocr.ui.overlay.OcrPhotoRequiredOverlay;
import com.dtf.face.ocr.ui.widget.PhotoSourceChooseOverlay;
import com.dtf.face.ocr.verify.DTFOcrFacade;
import com.dtf.face.utils.ClientConfigUtil;
import com.dtf.face.utils.CustomConfigUtil;
import com.dtf.face.utils.MiscUtil;
import com.dtf.face.utils.MultiLangUtils;
import com.dtf.face.verify.IOcrResultCallback;
import ocrverify.j;

/* loaded from: classes.dex */
public class OCRContentFragment extends OCRBaseFragment implements IDTOCRContentFragment {
    private View bottomView;
    private View commonDialog;
    private IDTOCRContentFragment.IBottomBtnView iBottomBtnView;
    private IDTOCRContentFragment.ICardPhotoView iCardPhotoView;
    private IDTOCRContentFragment.IGuideStageView iGuideStageView;
    private IOCRCallback iOCRCallback;
    private IDTOCRContentFragment.IInfoView iOCRInfoView;
    private View infoView;
    private View livenessGuide;
    private View loadingView;
    private View ocrContainer;
    private Fragment ocrTakePhotoFragment;
    private View photoSourceChooseOverlay;
    private int screenWidth;
    private FrameLayout takePhotoFragmentContainer;
    private View takeRequiredDialog;
    private final long minDoubleClickInterval = 1000;
    private long lastBottomClickTime = -1;
    private long imageClickTime = -1;
    private Bitmap bitmapCrop = null;
    private Handler handler = null;
    private final Runnable closeTakePhotoRunnable = new Runnable() { // from class: com.dtf.face.ocr.ui.Fragment.OCRContentFragment.6
        @Override // java.lang.Runnable
        public void run() {
            OCRContentFragment.this.closeTakePhotoFragment();
        }
    };

    private void applyUIConfig() {
        View container = getContainer();
        this.ocrContainer = container;
        if (container != null) {
            container.setBackgroundColor(OCRCustomConfigUtil.getDocConfig().getInfoPageBgColor(ToygerConfig.getInstance().getContext(), R.color.dtf_ocr_white));
        }
        View viewFindViewById = findViewById(R.id.view_divider);
        if (viewFindViewById != null) {
            viewFindViewById.setBackgroundColor(OCRCustomConfigUtil.getDocConfig().getInfoDividerColor(ToygerConfig.getInstance().getContext(), R.color.dtf_ocr_background_gray));
        }
    }

    private FrameLayout getTakePhotoFragmentContainer() {
        if (this.takePhotoFragmentContainer == null) {
            this.takePhotoFragmentContainer = (FrameLayout) findViewById(R.id.fl_ocr_take_photo_container);
        }
        return this.takePhotoFragmentContainer;
    }

    private void updateStateUI(OCRConst.OCRStage oCRStage) {
        IDTOCRContentFragment.IGuideStageView iGuideStageView = this.iGuideStageView;
        if (iGuideStageView != null) {
            iGuideStageView.setStage(oCRStage);
        }
        IDTOCRContentFragment.ICardPhotoView iCardPhotoView = this.iCardPhotoView;
        if (iCardPhotoView != null) {
            iCardPhotoView.setCardPhoto(isFront(), null);
        }
        if (OCRConst.OCRStage.DTFOCRVerifyBack == oCRStage) {
            View infoView = getInfoView();
            this.infoView = infoView;
            DisplayUtil.setVisibility(4, infoView);
            IDTOCRContentFragment.IBottomBtnView iBottomBtnView = this.iBottomBtnView;
            if (iBottomBtnView != null) {
                iBottomBtnView.setTxtAndEnable(MultiLangUtils.getDocLanguageValue(ToygerConfig.getInstance().getContext(), R.string.dtf_ocr_next_step, "nextTxt"), false);
                return;
            }
            return;
        }
        if (OCRConst.OCRStage.DTFOCRVerifyTransition == oCRStage) {
            View livenessGuide = getLivenessGuide();
            this.livenessGuide = livenessGuide;
            DisplayUtil.setVisibility(0, livenessGuide);
            DisplayUtil.setVisibility(8, findViewById(R.id.ll_ocr_guide));
            setLoadingVisibility(0, true);
        }
    }

    public void closeTakePhotoFragment() {
        FragmentManager fragmentManager;
        FragmentTransaction fragmentTransactionBeginTransaction;
        try {
            Fragment fragment = this.ocrTakePhotoFragment;
            if (fragment != null && fragment.isAdded() && !this.ocrTakePhotoFragment.isDetached() && !this.ocrTakePhotoFragment.isRemoving() && (fragmentManager = getFragmentManager()) != null && (fragmentTransactionBeginTransaction = fragmentManager.beginTransaction()) != null) {
                fragmentTransactionBeginTransaction.remove(this.ocrTakePhotoFragment);
                fragmentTransactionBeginTransaction.commit();
            }
            this.ocrTakePhotoFragment = null;
            FrameLayout frameLayout = this.takePhotoFragmentContainer;
            if (frameLayout != null) {
                DisplayUtil.setVisibility(4, frameLayout);
                this.takePhotoFragmentContainer.setTranslationX(0.0f);
            }
        } catch (Throwable th) {
            RecordService.getInstance().recordException(th);
        }
    }

    @Override // com.dtf.face.ocr.api.IDTOCRContentFragment
    public void finishTakePhotoPage() {
        getOCRActivity().fixStatusBar(true, true);
        if (this.ocrTakePhotoFragment != null) {
            this.takePhotoFragmentContainer = getTakePhotoFragmentContainer();
            Looper mainLooper = Looper.getMainLooper();
            if (mainLooper != null) {
                this.handler = new Handler(mainLooper);
            }
            ObjectAnimator duration = ObjectAnimator.ofFloat(this.takePhotoFragmentContainer, "translationX", 0.0f, this.screenWidth).setDuration(250L);
            duration.addListener(new Animator.AnimatorListener() { // from class: com.dtf.face.ocr.ui.Fragment.OCRContentFragment.5
                @Override // android.animation.Animator.AnimatorListener
                public void onAnimationCancel(Animator animator) {
                }

                @Override // android.animation.Animator.AnimatorListener
                public void onAnimationEnd(Animator animator) {
                    if (OCRContentFragment.this.handler != null) {
                        OCRContentFragment.this.handler.removeCallbacksAndMessages(null);
                    }
                    OCRContentFragment.this.closeTakePhotoFragment();
                }

                @Override // android.animation.Animator.AnimatorListener
                public void onAnimationRepeat(Animator animator) {
                }

                @Override // android.animation.Animator.AnimatorListener
                public void onAnimationStart(Animator animator) {
                }
            });
            duration.start();
            Handler handler = this.handler;
            if (handler != null) {
                handler.postDelayed(this.closeTakePhotoRunnable, 500L);
            }
        }
    }

    public View getBottomBtnView() {
        if (this.bottomView == null) {
            this.bottomView = findViewById(R.id.view_ocr_bottom);
        }
        return this.bottomView;
    }

    public View getCardPhotoView() {
        return findViewById(R.id.view_photo);
    }

    public View getCommonDialog() {
        View viewFindViewById = findViewById(R.id.common_overlay);
        this.commonDialog = viewFindViewById;
        return viewFindViewById;
    }

    public View getContainer() {
        if (this.ocrContainer == null) {
            this.ocrContainer = findViewById(R.id.ocr_container);
        }
        return this.ocrContainer;
    }

    public Fragment getFragment() {
        int i = R.id.fl_ocr_take_photo_container;
        Class fragmentClass = getFragmentClass();
        Fragment fragmentFindFragmentByTag = null;
        if (fragmentClass == null) {
            RecordService.getInstance().recordEvent(4, "OCRActivityInit", "msg", "OCRTakePhotoFragmentClz Null");
            return null;
        }
        try {
            String str = getClass().getSimpleName() + ":" + i + ":" + fragmentClass;
            FragmentManager fragmentManager = getFragmentManager();
            FragmentTransaction fragmentTransactionBeginTransaction = fragmentManager.beginTransaction();
            fragmentFindFragmentByTag = fragmentManager.findFragmentByTag(str);
            if (fragmentFindFragmentByTag != null) {
                fragmentTransactionBeginTransaction.attach(fragmentFindFragmentByTag);
            } else {
                Fragment fragment = (Fragment) fragmentClass.newInstance();
                try {
                    if (fragment instanceof IDTOCRTakePhotoFragment) {
                        fragmentTransactionBeginTransaction.replace(i, fragment, str);
                    } else {
                        RecordService.getInstance().recordEvent(4, "invalidOCRTakePhotoFragment", RecordConst.LOG_ERR_MSG, fragment.getClass().getName());
                        getOCRActivity().invalidFragmentExit();
                    }
                    fragmentFindFragmentByTag = fragment;
                } catch (Throwable th) {
                    th = th;
                    fragmentFindFragmentByTag = fragment;
                    RecordService.getInstance().recordEvent(2, "OCRActivityInit", "msg", RecordService.getStackTraceString(th));
                    return fragmentFindFragmentByTag;
                }
            }
            fragmentTransactionBeginTransaction.commitAllowingStateLoss();
        } catch (Throwable th2) {
            th = th2;
        }
        return fragmentFindFragmentByTag;
    }

    public Class getFragmentClass() {
        Class<? extends Fragment> ocrTakePhotoFragment = OCRCustomConfigUtil.getInstance().getOcrTakePhotoFragment();
        if (ocrTakePhotoFragment != null && !Fragment.class.isAssignableFrom(ocrTakePhotoFragment)) {
            ocrTakePhotoFragment = null;
        }
        return ocrTakePhotoFragment == null ? OCRTakePhotoFragment.class : ocrTakePhotoFragment;
    }

    public View getInfoView() {
        if (this.infoView == null) {
            this.infoView = findViewById(R.id.view_ocr_info);
        }
        return this.infoView;
    }

    @Override // com.dtf.face.ocr.ui.Fragment.OCRBaseFragment
    public int getLayoutID() {
        return R.layout.dtf_fragment_ocr_content;
    }

    public View getLivenessGuide() {
        if (this.livenessGuide == null) {
            this.livenessGuide = findViewById(R.id.view_liveness_guide);
        }
        return this.livenessGuide;
    }

    public View getLoadingView() {
        if (this.loadingView == null) {
            this.loadingView = findViewById(R.id.view_loading);
        }
        return this.loadingView;
    }

    public View getPhotoSourceChooseView() {
        if (this.photoSourceChooseOverlay == null) {
            this.photoSourceChooseOverlay = findViewById(R.id.view_photo_source_choose);
        }
        return this.photoSourceChooseOverlay;
    }

    public View getStageView() {
        return findViewById(R.id.view_stage);
    }

    public View getTakeRequiredDialog() {
        if (this.takeRequiredDialog == null) {
            this.takeRequiredDialog = findViewById(R.id.view_require_overlay);
        }
        View view = this.takeRequiredDialog;
        if (view instanceof OcrPhotoRequiredOverlay) {
            ((OcrPhotoRequiredOverlay) view).setOnClickListener(new IDTUICallBack.MessageBoxCallBack() { // from class: com.dtf.face.ocr.ui.Fragment.OCRContentFragment.7
                @Override // com.dtf.face.api.IDTUICallBack.MessageBoxCallBack
                public void onCancel() {
                }

                @Override // com.dtf.face.api.IDTUICallBack.MessageBoxCallBack
                public void onOK() {
                    if (ClientConfigUtil.isOCRSourceAlbumEnable()) {
                        OCRContentFragment.this.photoSourceChooseOverlay.setVisibility(0);
                    } else {
                        OCRContentFragment.this.showTakePhotoFragment();
                    }
                }
            });
        }
        return this.takeRequiredDialog;
    }

    public View getTitleView() {
        return findViewById(R.id.view_title);
    }

    @Override // com.dtf.face.ocr.api.IDTOCRContentFragment
    public void hideLoading() {
        setLoadingVisibility(4, false);
    }

    public boolean isFront() {
        IOCRCallback iOCRCallback = this.iOCRCallback;
        return iOCRCallback == null || OCRConst.OCRStage.DTFOCRVerifyFront == iOCRCallback.getCurrentStage();
    }

    @Override // com.dtf.face.api.IDTBaseOCRUICallBack
    public boolean onBackPressed() {
        View view = this.photoSourceChooseOverlay;
        if (view != null && view.getVisibility() == 0) {
            this.photoSourceChooseOverlay.setVisibility(8);
            return true;
        }
        if (this.ocrTakePhotoFragment != null) {
            finishTakePhotoPage();
            return true;
        }
        onMessageBoxShow(MultiLangUtils.getDocLanguageValue(ToygerConfig.getInstance().getContext(), R.string.dtf_ocr_exit_title, "dialogExitTitle"), MultiLangUtils.getDocLanguageValue(ToygerConfig.getInstance().getContext(), -1, "dialogExitMsg"), MultiLangUtils.getDocLanguageValue(ToygerConfig.getInstance().getContext(), R.string.dtf_ocr_exit_sure, "dialogExitConfirm"), MultiLangUtils.getDocLanguageValue(ToygerConfig.getInstance().getContext(), R.string.dtf_ocr_exit_cancel, "dialogExitCancel"), ToygerConst.ZcodeConstants.ZCODE_USER_BACK, new IDTUICallBack.MessageBoxCallBack() { // from class: com.dtf.face.ocr.ui.Fragment.OCRContentFragment.8
            @Override // com.dtf.face.api.IDTUICallBack.MessageBoxCallBack
            public void onCancel() {
                DisplayUtil.setVisibility(4, OCRContentFragment.this.commonDialog);
            }

            @Override // com.dtf.face.api.IDTUICallBack.MessageBoxCallBack
            public void onOK() {
                if (OCRContentFragment.this.iOCRCallback != null) {
                    OCRContentFragment.this.iOCRCallback.onExit();
                }
            }
        });
        return true;
    }

    public void onClickNext() {
        IDTOCRContentFragment.IInfoView iInfoView;
        OCRInfo info;
        IOCRCallback iOCRCallback;
        Context context;
        Context context2;
        int i;
        String str;
        if (isFront() && (iInfoView = this.iOCRInfoView) != null && (info = iInfoView.getInfo()) != null && (iOCRCallback = this.iOCRCallback) != null) {
            String strUpdateOcrInfo = iOCRCallback.updateOcrInfo(info);
            strUpdateOcrInfo.hashCode();
            strUpdateOcrInfo.hashCode();
            switch (strUpdateOcrInfo) {
                case "ocr_cert_name_empty":
                    context = ToygerConfig.getInstance().getContext();
                    context2 = ToygerConfig.getInstance().getContext();
                    i = R.string.dtf_ocr_empty_cert_name;
                    str = "emptyCertName";
                    break;
                case "ocr_cert_name_invalid":
                    context = ToygerConfig.getInstance().getContext();
                    context2 = ToygerConfig.getInstance().getContext();
                    i = R.string.dtf_ocr_invalid_cert_name;
                    str = "invalidCertName";
                    break;
                case "ocr_cert_no_invalid":
                    context = ToygerConfig.getInstance().getContext();
                    context2 = ToygerConfig.getInstance().getContext();
                    i = R.string.dtf_ocr_invalid_cert_no;
                    str = "invalidCertNo";
                    break;
                case "ocr_cert_no_invalid_empty":
                    context = ToygerConfig.getInstance().getContext();
                    context2 = ToygerConfig.getInstance().getContext();
                    i = R.string.dtf_ocr_empty_cert_no;
                    str = "emptyCertNo";
                    break;
            }
            Toast.makeText(context, MultiLangUtils.getDocLanguageValue(context2, i, str), 0).show();
            return;
        }
        ErrorModel errorModel = new ErrorModel();
        IOCRCallback iOCRCallback2 = this.iOCRCallback;
        if (iOCRCallback2 != null) {
            OCRConst.OCRStage oCRStageNextStage = iOCRCallback2.nextStage(errorModel);
            if (TextUtils.isEmpty(errorModel.errCode)) {
                updateStateUI(oCRStageNextStage);
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.dtf.face.ocr.ui.Fragment.OCRBaseFragment, android.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        this.mRootView = super.onCreateView(layoutInflater, viewGroup, bundle);
        getOCRActivity().fixStatusBar(true, true);
        this.screenWidth = DisplayUtil.getScreenMetrics(ToygerConfig.getInstance().getContext()).x;
        KeyEvent.Callback titleView = getTitleView();
        if (titleView instanceof IDTOCRContentFragment.ITitleView) {
            ((IDTOCRContentFragment.ITitleView) titleView).setOnClickListener(new View.OnClickListener() { // from class: com.dtf.face.ocr.ui.Fragment.OCRContentFragment.1
                @Override // android.view.View.OnClickListener
                public void onClick(View view) {
                    OCRContentFragment.this.onBackPressed();
                }
            });
        }
        KeyEvent.Callback stageView = getStageView();
        if (stageView instanceof IDTOCRContentFragment.IGuideStageView) {
            this.iGuideStageView = (IDTOCRContentFragment.IGuideStageView) stageView;
        }
        KeyEvent.Callback cardPhotoView = getCardPhotoView();
        if (cardPhotoView != null && (cardPhotoView instanceof IDTOCRContentFragment.ICardPhotoView)) {
            IDTOCRContentFragment.ICardPhotoView iCardPhotoView = (IDTOCRContentFragment.ICardPhotoView) cardPhotoView;
            this.iCardPhotoView = iCardPhotoView;
            iCardPhotoView.setOnClickListener(new IDTOCRContentFragment.ICardPhotoView.IClickListener() { // from class: com.dtf.face.ocr.ui.Fragment.OCRContentFragment.2
                @Override // com.dtf.face.ocr.api.IDTOCRContentFragment.ICardPhotoView.IClickListener
                public void onCardClick() {
                    if (System.currentTimeMillis() - OCRContentFragment.this.imageClickTime > 1000) {
                        OCRContentFragment.this.imageClickTime = System.currentTimeMillis();
                        if (ClientConfigUtil.isOCRSourceAlbumEnable()) {
                            if (OCRContentFragment.this.photoSourceChooseOverlay != null) {
                                if (!(OCRContentFragment.this.photoSourceChooseOverlay instanceof PhotoSourceChooseOverlay)) {
                                    OCRContentFragment.this.photoSourceChooseOverlay.setVisibility(0);
                                    return;
                                }
                                PhotoSourceChooseOverlay photoSourceChooseOverlay = (PhotoSourceChooseOverlay) OCRContentFragment.this.photoSourceChooseOverlay;
                                OCRActivity oCRActivity = OCRContentFragment.this.mOCRActivity;
                                photoSourceChooseOverlay.setVisibility(0);
                                LinearLayout linearLayout = (LinearLayout) photoSourceChooseOverlay.findViewById(R.id.ll_container);
                                if (linearLayout != null) {
                                    try {
                                        oCRActivity.getWindowManager().getDefaultDisplay().getMetrics(new DisplayMetrics());
                                        int height = linearLayout.getHeight();
                                        if (height == 0) {
                                            height = DisplayUtil.dip2px(oCRActivity, 164.0f);
                                        }
                                        float f = height;
                                        linearLayout.setTranslationY(f);
                                        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(linearLayout, "translationY", f, 0.0f);
                                        objectAnimatorOfFloat.setDuration(300L);
                                        objectAnimatorOfFloat.setInterpolator(new DecelerateInterpolator());
                                        objectAnimatorOfFloat.start();
                                        return;
                                    } catch (Throwable th) {
                                        RecordService.getInstance().recordException(th);
                                        linearLayout.setVisibility(0);
                                        return;
                                    }
                                }
                                return;
                            }
                            RecordService.getInstance().recordEvent(4, "ocrSourceEx", RecordConst.LOG_ERR_MSG, "photoSourceChooseOverlayIsNull");
                        }
                        if (OCRContentFragment.this.iOCRCallback == null || !OCRContentFragment.this.iOCRCallback.checkPermission()) {
                            return;
                        }
                        OCRContentFragment.this.showTakePhotoFragment();
                    }
                }

                @Override // com.dtf.face.ocr.api.IDTOCRContentFragment.ICardPhotoView.IClickListener
                public void onRequireClick() {
                    OCRContentFragment.this.showRequireDialog();
                }
            });
        }
        View infoView = getInfoView();
        this.infoView = infoView;
        if (infoView != 0) {
            if (infoView instanceof IDTOCRContentFragment.IInfoView) {
                this.iOCRInfoView = (IDTOCRContentFragment.IInfoView) infoView;
            }
            DisplayUtil.setVisibility(4, infoView);
        }
        View bottomBtnView = getBottomBtnView();
        this.bottomView = bottomBtnView;
        if (bottomBtnView != 0 && (bottomBtnView instanceof IDTOCRContentFragment.IBottomBtnView)) {
            IDTOCRContentFragment.IBottomBtnView iBottomBtnView = (IDTOCRContentFragment.IBottomBtnView) bottomBtnView;
            this.iBottomBtnView = iBottomBtnView;
            iBottomBtnView.setOnClickListener(new View.OnClickListener() { // from class: com.dtf.face.ocr.ui.Fragment.OCRContentFragment.3
                @Override // android.view.View.OnClickListener
                public void onClick(View view) {
                    if (System.currentTimeMillis() - OCRContentFragment.this.lastBottomClickTime > 1000) {
                        OCRContentFragment.this.lastBottomClickTime = System.currentTimeMillis();
                        OCRContentFragment.this.onClickNext();
                    }
                }
            });
            this.iBottomBtnView.setTxtAndEnable(MultiLangUtils.getDocLanguageValue(ToygerConfig.getInstance().getContext(), R.string.dtf_ocr_next_step, "nextTxt"), false);
        }
        this.takeRequiredDialog = getTakeRequiredDialog();
        this.commonDialog = getCommonDialog();
        View photoSourceChooseView = getPhotoSourceChooseView();
        this.photoSourceChooseOverlay = photoSourceChooseView;
        if (photoSourceChooseView != 0 && (photoSourceChooseView instanceof IDTOCRContentFragment.IPhotoSourceChooseView)) {
            ((IDTOCRContentFragment.IPhotoSourceChooseView) photoSourceChooseView).setPhotoSourceChooseClickListener(new IDTOCRContentFragment.IPhotoSourceChooseView.PhotoSourceChooseClickListener() { // from class: com.dtf.face.ocr.ui.Fragment.OCRContentFragment.4
                @Override // com.dtf.face.ocr.api.IDTOCRContentFragment.IPhotoSourceChooseView.PhotoSourceChooseClickListener
                public void onChoosePhotoFromAlbum() {
                    if (OCRContentFragment.this.iOCRCallback != null) {
                        OCRContentFragment.this.iOCRCallback.choosePhoto();
                    }
                }

                @Override // com.dtf.face.ocr.api.IDTOCRContentFragment.IPhotoSourceChooseView.PhotoSourceChooseClickListener
                public void onTakePhotoClick() {
                    if (OCRContentFragment.this.iOCRCallback == null || !OCRContentFragment.this.iOCRCallback.checkPermission()) {
                        return;
                    }
                    OCRContentFragment.this.showTakePhotoFragment();
                }
            });
        }
        OCRConst.OCRStage currentStage = OCRConst.OCRStage.DTFOCRVerifyFront;
        IOCRCallback iOCRCallback = this.iOCRCallback;
        if (iOCRCallback != null) {
            currentStage = iOCRCallback.getCurrentStage();
        }
        updateStateUI(currentStage);
        applyUIConfig();
        onUILoadSuccess();
        return this.mRootView;
    }

    @Override // android.app.Fragment
    public void onDestroyView() {
        super.onDestroyView();
        Handler handler = this.handler;
        if (handler != null) {
            handler.removeCallbacksAndMessages(null);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:56:0x0152  */
    @Override // com.dtf.face.ocr.api.IDTOCRContentFragment
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void onIdentityResult(OCRInfo oCRInfo, ErrorModel errorModel) {
        RectF rectF;
        Bitmap bitmap;
        int i;
        IOCRCallback iOCRCallback = this.iOCRCallback;
        boolean z = iOCRCallback == null || !OCRConst.OCRStage.DTFOCRVerifyBack.equals(iOCRCallback.getCurrentStage());
        String str = "nextTxt";
        if (errorModel != null && !OCRConst.RECOGNIZED_SUCCESS.equals(errorModel.errCode)) {
            if (ToygerConst.ZcodeConstants.ZCODE_OCR_IDENTITY_MAX_COUNT.equals(errorModel.errCode)) {
                onMessageBoxShow(errorModel.title, errorModel.message, errorModel.passTip, errorModel.cancelTip, errorModel.errCode, errorModel.messageBoxCallBack);
                return;
            }
            showIdentifyErrDialog(errorModel.source);
            IDTOCRContentFragment.ICardPhotoView iCardPhotoView = this.iCardPhotoView;
            if (iCardPhotoView != null) {
                iCardPhotoView.setCardPhoto(z, null);
            }
            if (z) {
                DisplayUtil.setVisibility(4, this.infoView);
            }
            IDTOCRContentFragment.IBottomBtnView iBottomBtnView = this.iBottomBtnView;
            if (iBottomBtnView != null) {
                iBottomBtnView.setTxtAndEnable(MultiLangUtils.getDocLanguageValue(ToygerConfig.getInstance().getContext(), R.string.dtf_ocr_next_step, "nextTxt"), false);
                return;
            }
            return;
        }
        if (z) {
            IDTOCRContentFragment.IInfoView iInfoView = this.iOCRInfoView;
            if (iInfoView == null || oCRInfo == null) {
                RecordService recordService = RecordService.getInstance();
                String[] strArr = new String[4];
                strArr[0] = RecordConst.LOG_ERR_MSG;
                strArr[1] = this.iBottomBtnView == null ? "iBottomBtnViewIsNull" : "OcrInfoIsNull";
                strArr[2] = "isFront";
                strArr[3] = String.valueOf(true);
                recordService.recordEvent(3, "ocrContentEx", strArr);
            } else {
                iInfoView.setInfo(oCRInfo.name, oCRInfo.num);
                DisplayUtil.setVisibility(0, this.infoView);
            }
        }
        IDTOCRContentFragment.IBottomBtnView iBottomBtnView2 = this.iBottomBtnView;
        if (iBottomBtnView2 != null) {
            Context context = ToygerConfig.getInstance().getContext();
            if (z) {
                i = R.string.dtf_action_id_info_sure;
                str = "confirmTxt";
            } else {
                i = R.string.dtf_ocr_next_step;
            }
            iBottomBtnView2.setTxtAndEnable(MultiLangUtils.getDocLanguageValue(context, i, str), true);
        } else {
            RecordService.getInstance().recordEvent(3, "ocrContentEx", RecordConst.LOG_ERR_MSG, "iBottomBtnViewIsNull", "isFront", String.valueOf(false));
        }
        if (oCRInfo != null) {
            try {
            } catch (Throwable th) {
                RecordService.getInstance().recordException(th);
            }
            if (TextUtils.isEmpty(oCRInfo.cardLeft) || TextUtils.isEmpty(oCRInfo.cardTop) || TextUtils.isEmpty(oCRInfo.cardWidth) || TextUtils.isEmpty(oCRInfo.cardHeight)) {
                rectF = null;
            } else {
                float width = this.bitmapCrop.getWidth();
                float height = this.bitmapCrop.getHeight();
                rectF = new RectF(Float.parseFloat(oCRInfo.cardLeft) / width, Float.parseFloat(oCRInfo.cardTop) / height, (Float.parseFloat(oCRInfo.cardLeft) + Float.parseFloat(oCRInfo.cardWidth)) / width, (Float.parseFloat(oCRInfo.cardTop) + Float.parseFloat(oCRInfo.cardHeight)) / height);
            }
        }
        if (rectF != null) {
            this.bitmapCrop = MiscUtil.cropBitmap(this.bitmapCrop, rectF);
        }
        IDTOCRContentFragment.ICardPhotoView iCardPhotoView2 = this.iCardPhotoView;
        if (iCardPhotoView2 == null || (bitmap = this.bitmapCrop) == null) {
            return;
        }
        iCardPhotoView2.setCardPhoto(z, bitmap);
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x0040  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x0053  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x0076  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x0099  */
    @Override // com.dtf.face.api.IDTBaseOCRUICallBack
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public boolean onMessageBoxShow(String str, String str2, String str3, String str4, String str5, IDTUICallBack.MessageBoxCallBack messageBoxCallBack) {
        boolean z;
        boolean z2;
        boolean z3;
        boolean z4;
        OcrCommonOverlay ocrCommonOverlay = (OcrCommonOverlay) this.commonDialog;
        CustomConfigUtil.applyDialogConfig(ocrCommonOverlay, OCRCustomConfigUtil.getDocDialogConfig(ToygerConfig.getInstance().getContext(), str5));
        if (ocrCommonOverlay == null) {
            return false;
        }
        ocrCommonOverlay.setButtonType(str4 != null);
        ocrCommonOverlay.setCommAlertOverlayListener(new j(ocrCommonOverlay, messageBoxCallBack));
        IOcrResultCallback iOcrResultCallback = DTFOcrFacade.ocrListener;
        IDTUIListener uiCustomListener = iOcrResultCallback != null ? iOcrResultCallback.getUiCustomListener() : null;
        if (uiCustomListener != null) {
            String strOnAlertTitle = uiCustomListener.onAlertTitle(str);
            if (TextUtils.isEmpty(strOnAlertTitle)) {
                z = false;
            } else {
                str = strOnAlertTitle;
                z = true;
            }
        }
        ocrCommonOverlay.setTitleText(str, z);
        if (uiCustomListener != null) {
            String strOnAlertMessage = uiCustomListener.onAlertMessage(str2);
            if (TextUtils.isEmpty(strOnAlertMessage)) {
                z2 = false;
            } else {
                str2 = strOnAlertMessage;
                z2 = true;
            }
        }
        ocrCommonOverlay.setMessageText(str2, z2);
        if (uiCustomListener != null) {
            String strOnAlertCancelButton = uiCustomListener.onAlertCancelButton(MultiLangUtils.getDocLanguageValue(ToygerConfig.getInstance().getContext(), R.string.dtf_ocr_exit_cancel, "dialogExitCancel"));
            if (TextUtils.isEmpty(strOnAlertCancelButton)) {
                z3 = false;
            } else {
                str4 = strOnAlertCancelButton;
                z3 = true;
            }
        }
        ocrCommonOverlay.setCancelText(str4, z3);
        if (uiCustomListener != null) {
            String strOnAlertOKButton = uiCustomListener.onAlertOKButton(MultiLangUtils.getDocLanguageValue(ToygerConfig.getInstance().getContext(), R.string.dtf_ocr_exit_sure, "dialogExitConfirm"));
            if (TextUtils.isEmpty(strOnAlertOKButton)) {
                z4 = false;
            } else {
                str3 = strOnAlertOKButton;
                z4 = true;
            }
        }
        ocrCommonOverlay.setConfirmText(str3, z4);
        DisplayUtil.setVisibility(0, ocrCommonOverlay);
        return true;
    }

    @Override // com.dtf.face.ocr.api.IDTOCRContentFragment
    public void onPermissionGranted() {
        showTakePhotoFragment();
    }

    @Override // com.dtf.face.ocr.api.IDTOCRContentFragment
    public void onPhotoTakenCompleted(Bitmap bitmap, RectF rectF, String str) {
        this.bitmapCrop = bitmap;
        if (rectF != null) {
            this.bitmapCrop = MiscUtil.cropBitmap(bitmap, rectF);
        }
        IOCRCallback iOCRCallback = this.iOCRCallback;
        if (iOCRCallback != null) {
            iOCRCallback.startOCRIdentify(this.bitmapCrop, str);
        }
    }

    public void onUILoadSuccess() {
    }

    @Override // com.dtf.face.api.IDTBaseOCRUICallBack
    public void onVerifyBegin() {
    }

    @Override // com.dtf.face.api.IDTBaseOCRUICallBack
    public void onVerifyEnd() {
    }

    public void setLoadingVisibility(int i, boolean z) {
        DisplayUtil.setVisibility(i, getLoadingView());
        if (z) {
            View view = this.loadingView;
            if (view instanceof OcrLoadingOverlay) {
                ((OcrLoadingOverlay) view).setLoadingText(MultiLangUtils.getDocLanguageValue(ToygerConfig.getInstance().getContext(), R.string.dtf_ocr_face_guid_loading, "livenessLoadingMsg"));
            }
        }
    }

    @Override // com.dtf.face.ocr.api.IDTOCRContentFragment
    public void setOCRCallback(IOCRCallback iOCRCallback) {
        this.iOCRCallback = iOCRCallback;
    }

    public void showIdentifyErrDialog(String str) {
        View view = this.takeRequiredDialog;
        if (view != null) {
            if (view instanceof OcrPhotoRequiredOverlay) {
                ((OcrPhotoRequiredOverlay) view).a(true, str);
            }
            DisplayUtil.setVisibility(0, this.takeRequiredDialog);
        }
    }

    @Override // com.dtf.face.ocr.api.IDTOCRContentFragment
    public void showLoading() {
        setLoadingVisibility(0, false);
    }

    public void showRequireDialog() {
        View view = this.takeRequiredDialog;
        if (view != null) {
            if (view instanceof OcrPhotoRequiredOverlay) {
                ((OcrPhotoRequiredOverlay) view).a(false, OCRConst.SOURCE_PHOTO);
            }
            DisplayUtil.setVisibility(0, this.takeRequiredDialog);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void showTakePhotoFragment() {
        ITakePhotoPresenter oCRTakePhotoPresenter = this.iOCRCallback.getOCRTakePhotoPresenter();
        Fragment fragment = getFragment();
        if (fragment == 0 || !(fragment instanceof IDTOCRTakePhotoFragment)) {
            return;
        }
        FrameLayout takePhotoFragmentContainer = getTakePhotoFragmentContainer();
        this.takePhotoFragmentContainer = takePhotoFragmentContainer;
        DisplayUtil.setVisibility(0, takePhotoFragmentContainer);
        this.ocrTakePhotoFragment = fragment;
        oCRTakePhotoPresenter.newFragment(getOCRActivity(), (IDTOCRTakePhotoFragment) fragment);
        oCRTakePhotoPresenter.setOCRCallBack(this.iOCRCallback);
    }
}
