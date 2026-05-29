package com.dtf.face.ocr.ui.Fragment;

import android.animation.Animator;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.content.res.Configuration;
import android.graphics.Bitmap;
import android.graphics.Point;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.os.Looper;
import android.util.DisplayMetrics;
import android.view.LayoutInflater;
import android.view.SurfaceView;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.AccelerateInterpolator;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.dtf.face.ToygerConfig;
import com.dtf.face.api.IDTUICallBack;
import com.dtf.face.api.IDTUIListener;
import com.dtf.face.camera.ICamCallback;
import com.dtf.face.camera.utils.DisplayUtil;
import com.dtf.face.log.RecordConst;
import com.dtf.face.log.RecordService;
import com.dtf.face.ocr.OCRConst;
import com.dtf.face.ocr.OCRCustomConfigUtil;
import com.dtf.face.ocr.R;
import com.dtf.face.ocr.api.IDTOCRTakePhotoFragment;
import com.dtf.face.ocr.ui.OCRActivity;
import com.dtf.face.ocr.ui.OCRUIUtil;
import com.dtf.face.ocr.ui.widget.RectMaskView;
import com.dtf.face.utils.MultiLangUtils;
import com.dtf.face.utils.ResourceUtil;

/* loaded from: classes.dex */
public class OCRTakePhotoFragment extends OCRBaseFragment implements IDTOCRTakePhotoFragment {
    private View btnClose;
    private View btnConfirmPhoto;
    private View btnFlash;
    private View btnRetake;
    private View btnTakePhoto;
    private IDTOCRTakePhotoFragment.ITakePhotoCallback iOCRTakePhotoCallback;
    private ImageView ivTakenPhoto;
    public OCRConst.OCRStage stage;
    private SurfaceView surfaceView;
    private Bitmap takenPicture;
    private View viewMask;
    private View viewPhotoRect;
    private RectF rectCrop = null;
    private boolean isFlashOpen = false;
    private double takePhotoAlpha = 0.800000011920929d;
    private Point screenSizeDp = new Point(0, 0);

    private void adjustPictureViews(int i, int i2) {
        ImageView ivTakenPhoto = getIvTakenPhoto();
        this.ivTakenPhoto = ivTakenPhoto;
        if (ivTakenPhoto != null) {
            ViewGroup.LayoutParams layoutParams = ivTakenPhoto.getLayoutParams();
            layoutParams.width = i;
            layoutParams.height = i2;
            this.ivTakenPhoto.setLayoutParams(layoutParams);
        }
        View mask = getMask();
        this.viewMask = mask;
        if (mask != null) {
            ViewGroup.LayoutParams layoutParams2 = mask.getLayoutParams();
            layoutParams2.width = i;
            layoutParams2.height = i2;
            this.viewMask.setLayoutParams(layoutParams2);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void enableTakePhotoButtons(boolean z) {
        View btnTakePhoto = getBtnTakePhoto();
        this.btnTakePhoto = btnTakePhoto;
        if (btnTakePhoto != null) {
            btnTakePhoto.setEnabled(z);
        }
        View viewFindViewById = findViewById(R.id.ocr_take_photo_retry);
        this.btnRetake = viewFindViewById;
        if (viewFindViewById != null) {
            viewFindViewById.setEnabled(z);
        }
        View btnConfirm = getBtnConfirm();
        this.btnConfirmPhoto = btnConfirm;
        if (btnConfirm != null) {
            btnConfirm.setEnabled(z);
        }
    }

    private RectF getCropRect() {
        View view = this.viewMask;
        if (view == null || !(view instanceof RectMaskView)) {
            return this.rectCrop;
        }
        RectMaskView rectMaskView = (RectMaskView) view;
        int width = rectMaskView.getWidth();
        int height = rectMaskView.getHeight();
        int rectLeft = (int) rectMaskView.getRectLeft();
        int rectTop = (int) rectMaskView.getRectTop();
        int rectWidth = (int) rectMaskView.getRectWidth();
        int rectHeigth = (int) rectMaskView.getRectHeigth();
        RectF rectF = new RectF();
        float f = width;
        float f2 = rectLeft / f;
        rectF.left = f2;
        float f3 = height;
        float f4 = rectTop / f3;
        rectF.top = f4;
        rectF.right = f2 + (rectWidth / f);
        rectF.bottom = f4 + (rectHeigth / f3);
        return rectF;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void showTakenPicture(boolean z, Bitmap bitmap) {
        this.btnTakePhoto = getBtnTakePhoto();
        View viewFindViewById = findViewById(R.id.ocr_take_photo_button_retry_confirm);
        this.viewPhotoRect = getPhotoRect();
        View mask = getMask();
        this.viewMask = mask;
        RectMaskView rectMaskView = (mask == null || !(mask instanceof RectMaskView)) ? null : (RectMaskView) mask;
        ImageView ivTakenPhoto = getIvTakenPhoto();
        this.ivTakenPhoto = ivTakenPhoto;
        if (z) {
            if (ivTakenPhoto != null) {
                ivTakenPhoto.setImageBitmap(bitmap);
            }
            DisplayUtil.setVisibility(4, this.btnTakePhoto, this.viewPhotoRect);
            DisplayUtil.setVisibility(0, viewFindViewById, this.ivTakenPhoto);
        } else {
            DisplayUtil.setVisibility(4, ivTakenPhoto, viewFindViewById);
            DisplayUtil.setVisibility(0, this.btnTakePhoto, this.viewPhotoRect);
        }
        if (rectMaskView != null) {
            rectMaskView.setAlpha(z ? 1.0f : (float) this.takePhotoAlpha);
        }
    }

    public void fixImmersiveStyle() {
        getOCRActivity().fixStatusBar(false, false);
        int statusBarHeightPx = DisplayUtil.getStatusBarHeightPx(ToygerConfig.getInstance().getContext());
        View viewFindViewById = findViewById(R.id.rl_title_bar);
        LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) viewFindViewById.getLayoutParams();
        layoutParams.topMargin = statusBarHeightPx;
        viewFindViewById.setLayoutParams(layoutParams);
        View viewFindViewById2 = findViewById(R.id.rl_title_click);
        FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) viewFindViewById2.getLayoutParams();
        layoutParams2.topMargin = statusBarHeightPx;
        viewFindViewById2.setLayoutParams(layoutParams2);
    }

    public View getBtnClose() {
        if (this.btnClose == null) {
            this.btnClose = findViewById(R.id.ocr_take_photo_close);
        }
        return this.btnClose;
    }

    public View getBtnConfirm() {
        if (this.btnConfirmPhoto == null) {
            this.btnConfirmPhoto = findViewById(R.id.ocr_take_photo_confirm);
        }
        return this.btnConfirmPhoto;
    }

    public View getBtnFlash() {
        if (this.btnFlash == null) {
            this.btnFlash = findViewById(R.id.ocr_take_photo_shark);
        }
        return this.btnFlash;
    }

    public View getBtnRetake() {
        if (this.btnRetake == null) {
            this.btnRetake = findViewById(R.id.ocr_take_photo_retry);
        }
        return this.btnRetake;
    }

    public View getBtnTakePhoto() {
        if (this.btnTakePhoto == null) {
            this.btnTakePhoto = findViewById(R.id.ocr_do_take_picture);
        }
        return this.btnTakePhoto;
    }

    public ImageView getIvTakenPhoto() {
        if (this.ivTakenPhoto == null) {
            this.ivTakenPhoto = (ImageView) findViewById(R.id.ocr_taken_picture_img);
        }
        return this.ivTakenPhoto;
    }

    @Override // com.dtf.face.ocr.ui.Fragment.OCRBaseFragment
    public int getLayoutID() {
        return R.layout.dtf_fragment_ocr_take_photo;
    }

    public View getMask() {
        if (this.viewMask == null) {
            this.viewMask = findViewById(R.id.ocr_take_photo_rect_mask);
        }
        return this.viewMask;
    }

    public View getPhotoRect() {
        if (this.viewPhotoRect == null) {
            this.viewPhotoRect = findViewById(R.id.ocr_photo_rect);
        }
        return this.viewPhotoRect;
    }

    public void initRectMaskUI(double d, double d2, float f) {
        int height;
        int width;
        int i;
        int height2;
        View viewFindViewById = findViewById(R.id.take_photo_screen_frame);
        int top = 0;
        if (viewFindViewById != null) {
            width = viewFindViewById.getWidth();
            height = viewFindViewById.getHeight();
            double d3 = d2 / d;
            double d4 = height;
            double d5 = width;
            if (d3 < d4 / d5) {
                width = (int) (d4 / d3);
            } else {
                height = (int) (d5 * d3);
            }
        } else {
            height = 0;
            width = 0;
        }
        SurfaceView surfaceView = this.surfaceView;
        if (surfaceView != null) {
            ViewGroup.LayoutParams layoutParams = surfaceView.getLayoutParams();
            layoutParams.width = width;
            layoutParams.height = height;
            this.surfaceView.setLayoutParams(layoutParams);
        }
        adjustPictureViews(width, height);
        View view = this.viewPhotoRect;
        if (view != null) {
            int width2 = view.getWidth();
            height2 = this.viewPhotoRect.getHeight();
            i = width2;
            top = this.viewPhotoRect.getTop();
        } else {
            i = 0;
            height2 = 0;
        }
        int dimension = (int) ToygerConfig.getInstance().getContext().getResources().getDimension(R.dimen.dtf_comm_margin_size_30);
        int dimension2 = (int) (top + ToygerConfig.getInstance().getContext().getResources().getDimension(R.dimen.dtf_comm_margin_size_30));
        View mask = getMask();
        this.viewMask = mask;
        if (mask == null || !(mask instanceof RectMaskView)) {
            return;
        }
        RectMaskView rectMaskView = (RectMaskView) mask;
        rectMaskView.setRectTop(dimension2);
        if (ToygerConfig.getInstance().isLand()) {
            dimension = (int) (f * 0.5d * 0.5d);
        }
        rectMaskView.setRectLeft(dimension);
        if (ToygerConfig.getInstance().isLand()) {
            i = (int) (f * 0.5d);
        }
        rectMaskView.setRectWidth(i);
        rectMaskView.setRectHeight(height2);
        rectMaskView.setRectRoundCx(1);
        this.viewMask.setAlpha((float) this.takePhotoAlpha);
        rectMaskView.invalidate();
    }

    @Override // com.dtf.face.ocr.ui.Fragment.OCRBaseFragment
    public void initView() {
        super.initView();
        this.takePhotoAlpha = OCRCustomConfigUtil.getDocConfig().getTakePhotoCoverAlpha();
        this.viewPhotoRect = getPhotoRect();
        View btnTakePhoto = getBtnTakePhoto();
        this.btnTakePhoto = btnTakePhoto;
        if (btnTakePhoto != null) {
            btnTakePhoto.setOnClickListener(new View.OnClickListener() { // from class: com.dtf.face.ocr.ui.Fragment.OCRTakePhotoFragment.1
                @Override // android.view.View.OnClickListener
                public void onClick(View view) {
                    if (OCRTakePhotoFragment.this.iOCRTakePhotoCallback != null) {
                        OCRTakePhotoFragment.this.btnTakePhoto.setEnabled(false);
                        OCRTakePhotoFragment.this.iOCRTakePhotoCallback.onClickTakePhoto();
                    }
                }
            });
            Drawable oCRTakePhotoIcon = OCRCustomConfigUtil.getOCRTakePhotoIcon();
            if (oCRTakePhotoIcon != null) {
                OCRUIUtil.setViewDrawable(this.btnTakePhoto, oCRTakePhotoIcon);
            }
        }
        View btnConfirm = getBtnConfirm();
        this.btnConfirmPhoto = btnConfirm;
        if (btnConfirm != null) {
            btnConfirm.setOnClickListener(new View.OnClickListener() { // from class: com.dtf.face.ocr.ui.Fragment.OCRTakePhotoFragment.2
                @Override // android.view.View.OnClickListener
                public void onClick(View view) {
                    if (OCRTakePhotoFragment.this.iOCRTakePhotoCallback != null) {
                        OCRTakePhotoFragment.this.enableTakePhotoButtons(false);
                        OCRTakePhotoFragment.this.iOCRTakePhotoCallback.onClickConfirmPhoto(OCRTakePhotoFragment.this.takenPicture, OCRTakePhotoFragment.this.rectCrop);
                        OCRTakePhotoFragment.this.iOCRTakePhotoCallback.onClickClose();
                    }
                }
            });
            Drawable oCRConfirmIcon = OCRCustomConfigUtil.getOCRConfirmIcon();
            if (oCRConfirmIcon != null) {
                OCRUIUtil.setViewDrawable(this.btnConfirmPhoto, oCRConfirmIcon);
            } else {
                int resourceID = ResourceUtil.getResourceID("ocr_take_photo_confirm");
                if (resourceID != -1) {
                    View view = this.btnConfirmPhoto;
                    if (view instanceof ImageView) {
                        ((ImageView) view).setImageResource(resourceID);
                    } else {
                        this.btnConfirmPhoto.setBackground(ToygerConfig.getInstance().getContext().getDrawable(ResourceUtil.getResourceID("ocr_take_photo_confirm")));
                    }
                }
            }
        }
        View btnRetake = getBtnRetake();
        this.btnRetake = btnRetake;
        if (btnRetake != null) {
            btnRetake.setOnClickListener(new View.OnClickListener() { // from class: com.dtf.face.ocr.ui.Fragment.OCRTakePhotoFragment.3
                @Override // android.view.View.OnClickListener
                public void onClick(View view2) {
                    if (OCRTakePhotoFragment.this.iOCRTakePhotoCallback != null) {
                        OCRTakePhotoFragment.this.iOCRTakePhotoCallback.reTakePhoto();
                    }
                    OCRTakePhotoFragment.this.btnRetake.setEnabled(false);
                    OCRTakePhotoFragment.this.showTakenPicture(false, null);
                    OCRTakePhotoFragment.this.enableTakePhotoButtons(true);
                }
            });
            Drawable oCRRetakeTakeIcon = OCRCustomConfigUtil.getOCRRetakeTakeIcon();
            if (oCRRetakeTakeIcon != null) {
                OCRUIUtil.setViewDrawable(this.btnRetake, oCRRetakeTakeIcon);
            }
        }
        View btnClose = getBtnClose();
        this.btnClose = btnClose;
        if (btnClose != null) {
            btnClose.setOnClickListener(new View.OnClickListener() { // from class: com.dtf.face.ocr.ui.Fragment.OCRTakePhotoFragment.4
                @Override // android.view.View.OnClickListener
                public void onClick(View view2) {
                    OCRTakePhotoFragment.this.onBackPressed();
                }
            });
            OCRUIUtil.setViewDrawable(this.btnClose, OCRCustomConfigUtil.getOCRTakePhotoExitIcon());
        }
        View btnFlash = getBtnFlash();
        this.btnFlash = btnFlash;
        if (btnFlash != null) {
            final Drawable oCRFlashOffIcon = OCRCustomConfigUtil.getOCRFlashOffIcon();
            final View viewFindViewById = findViewById(R.id.ocr_close_shark_img);
            if (viewFindViewById != null) {
                OCRUIUtil.setViewDrawable(viewFindViewById, oCRFlashOffIcon, R.mipmap.dtf_ocr_close_shark);
            }
            this.btnFlash.setOnClickListener(new View.OnClickListener() { // from class: com.dtf.face.ocr.ui.Fragment.OCRTakePhotoFragment.5
                @Override // android.view.View.OnClickListener
                public void onClick(View view2) {
                    if (OCRTakePhotoFragment.this.iOCRTakePhotoCallback != null) {
                        OCRTakePhotoFragment.this.iOCRTakePhotoCallback.switchFlash(!OCRTakePhotoFragment.this.isFlashOpen, new ICamCallback<Boolean>() { // from class: com.dtf.face.ocr.ui.Fragment.OCRTakePhotoFragment.5.1
                            @Override // com.dtf.face.camera.ICamCallback
                            public void onResult(Boolean bool) {
                                if (bool == null) {
                                    RecordService.getInstance().recordEvent(3, "ocrTakePhotoSwitchFlash", RecordConst.LOG_ERR_MSG, "dataIsNull");
                                } else {
                                    OCRTakePhotoFragment.this.isFlashOpen = bool.booleanValue();
                                }
                            }
                        });
                    }
                    if (viewFindViewById != null) {
                        Drawable oCRFlashOnIcon = OCRCustomConfigUtil.getOCRFlashOnIcon();
                        if (OCRTakePhotoFragment.this.isFlashOpen) {
                            OCRUIUtil.setViewDrawable(viewFindViewById, oCRFlashOnIcon, R.mipmap.dtf_ocr_open_shark);
                        } else {
                            OCRUIUtil.setViewDrawable(viewFindViewById, oCRFlashOffIcon, R.mipmap.dtf_ocr_close_shark);
                        }
                    }
                }
            });
        }
        IDTUIListener uiCustomListener = ToygerConfig.getInstance().getUiCustomListener();
        if (uiCustomListener != null) {
            boolean zOnIsPageScanCloseImageLeft = uiCustomListener.onIsPageScanCloseImageLeft();
            DisplayUtil.setViewLeft(zOnIsPageScanCloseImageLeft, this.btnClose, findViewById(R.id.ocr_close_icon));
            DisplayUtil.setViewLeft(!zOnIsPageScanCloseImageLeft, this.btnFlash, findViewById(R.id.ocr_close_shark_img));
        }
        setTakePhotoTips();
    }

    public boolean isFront() {
        if (this.stage == null) {
            IDTOCRTakePhotoFragment.ITakePhotoCallback iTakePhotoCallback = this.iOCRTakePhotoCallback;
            this.stage = iTakePhotoCallback != null ? iTakePhotoCallback.getStage() : OCRConst.OCRStage.DTFOCRVerifyFront;
        }
        return OCRConst.OCRStage.DTFOCRVerifyFront == this.stage;
    }

    @Override // com.dtf.face.api.IDTBaseOCRUICallBack
    public boolean onBackPressed() {
        IDTOCRTakePhotoFragment.ITakePhotoCallback iTakePhotoCallback = this.iOCRTakePhotoCallback;
        if (iTakePhotoCallback == null) {
            return true;
        }
        iTakePhotoCallback.onClickClose();
        return true;
    }

    @Override // android.app.Fragment, android.content.ComponentCallbacks
    public void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        Point screenDp = DisplayUtil.getScreenDp(configuration);
        int i = screenDp.x;
        if (i != 0 && this.screenSizeDp.x != i) {
            RecordService.getInstance().recordEvent(2, "ocrScreenSizeChanged", "screenSize", this.screenSizeDp.toString(), "newScreenSize", screenDp.toString());
            IDTOCRTakePhotoFragment.ITakePhotoCallback iTakePhotoCallback = this.iOCRTakePhotoCallback;
            if (iTakePhotoCallback != null) {
                iTakePhotoCallback.onClickClose();
            }
        }
        this.screenSizeDp = screenDp;
    }

    @Override // android.app.Fragment
    public Animator onCreateAnimator(int i, boolean z, int i2) {
        AnimatorSet animatorSet = new AnimatorSet();
        if (z) {
            getActivity().getWindowManager().getDefaultDisplay().getMetrics(new DisplayMetrics());
            ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(getView(), "translationX", r4.widthPixels, 0.0f);
            animatorSet.setInterpolator(new AccelerateInterpolator());
            animatorSet.setDuration(250L);
            animatorSet.play(objectAnimatorOfFloat);
        }
        return animatorSet;
    }

    @Override // com.dtf.face.ocr.ui.Fragment.OCRBaseFragment, android.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        super.onCreateView(layoutInflater, viewGroup, bundle);
        fixImmersiveStyle();
        this.screenSizeDp = DisplayUtil.getScreenDp(null);
        if (this.iOCRTakePhotoCallback != null) {
            FrameLayout frameLayout = (FrameLayout) findViewById(R.id.preview_container);
            SurfaceView surfaceView = this.iOCRTakePhotoCallback.getSurfaceView();
            this.surfaceView = surfaceView;
            if (frameLayout != null && surfaceView != null) {
                frameLayout.addView(surfaceView);
            }
        }
        return this.mRootView;
    }

    @Override // android.app.Fragment
    public void onDestroy() {
        try {
            super.onDestroy();
        } catch (Throwable th) {
            RecordService.getInstance().recordException(th);
        }
    }

    @Override // com.dtf.face.api.IDTBaseOCRUICallBack
    public boolean onMessageBoxShow(String str, String str2, String str3, String str4, String str5, IDTUICallBack.MessageBoxCallBack messageBoxCallBack) {
        return false;
    }

    @Override // com.dtf.face.ocr.api.IDTOCRTakePhotoFragment
    public void onSurfaceChanged(final double d, final double d2) {
        View view = this.mRootView;
        if (view != null) {
            view.post(new Runnable() { // from class: com.dtf.face.ocr.ui.Fragment.OCRTakePhotoFragment.6
                @Override // java.lang.Runnable
                public void run() {
                    final float f = DisplayUtil.getScreenMetrics(ToygerConfig.getInstance().getContext()).x;
                    if (!ToygerConfig.getInstance().isLand()) {
                        OCRTakePhotoFragment.this.initRectMaskUI((int) d, (int) d2, f);
                        return;
                    }
                    OCRTakePhotoFragment oCRTakePhotoFragment = OCRTakePhotoFragment.this;
                    oCRTakePhotoFragment.viewPhotoRect = oCRTakePhotoFragment.getPhotoRect();
                    ViewGroup.LayoutParams layoutParams = OCRTakePhotoFragment.this.viewPhotoRect.getLayoutParams();
                    layoutParams.width = (int) (f * 0.5d);
                    OCRTakePhotoFragment.this.viewPhotoRect.setLayoutParams(layoutParams);
                    OCRTakePhotoFragment.this.viewPhotoRect.post(new Runnable() { // from class: com.dtf.face.ocr.ui.Fragment.OCRTakePhotoFragment.6.1
                        @Override // java.lang.Runnable
                        public void run() {
                            OCRTakePhotoFragment.this.initRectMaskUI((int) d, (int) d2, f);
                        }
                    });
                }
            });
        }
    }

    @Override // com.dtf.face.api.IDTBaseOCRUICallBack
    public void onVerifyBegin() {
    }

    @Override // com.dtf.face.api.IDTBaseOCRUICallBack
    public void onVerifyEnd() {
    }

    @Override // com.dtf.face.ocr.api.IDTOCRTakePhotoFragment
    public void setOCRCallback(IDTOCRTakePhotoFragment.ITakePhotoCallback iTakePhotoCallback) {
        this.iOCRTakePhotoCallback = iTakePhotoCallback;
    }

    public void setTakePhotoTips() {
        Context context;
        int i;
        String str;
        TextView textView = (TextView) findViewById(R.id.ocr_take_photo_rect_frame_tips);
        if (textView != null) {
            textView.setTextColor(OCRCustomConfigUtil.getDocConfig().getTakePhotoTipColor(ToygerConfig.getInstance().getContext(), R.color.dtf_ocr_white));
            if (isFront()) {
                context = ToygerConfig.getInstance().getContext();
                i = R.string.dtf_ocr_take_photo_front_tips;
                str = "takeFrontTips";
            } else {
                context = ToygerConfig.getInstance().getContext();
                i = R.string.dtf_ocr_take_photo_back_tips;
                str = "takeBackTips";
            }
            textView.setText(MultiLangUtils.getDocLanguageValue(context, i, str));
        }
    }

    @Override // com.dtf.face.ocr.api.IDTOCRTakePhotoFragment
    public void setTakenPicture(final Bitmap bitmap) {
        if (Looper.myLooper() == Looper.getMainLooper()) {
            this.takenPicture = bitmap;
            showTakenPicture(true, bitmap);
            this.rectCrop = getCropRect();
        } else {
            OCRActivity oCRActivity = this.mOCRActivity;
            if (oCRActivity != null) {
                oCRActivity.runOnUiThread(new Runnable() { // from class: com.dtf.face.ocr.ui.Fragment.OCRTakePhotoFragment.7
                    @Override // java.lang.Runnable
                    public void run() {
                        OCRTakePhotoFragment.this.setTakenPicture(bitmap);
                    }
                });
            } else {
                RecordService.getInstance().recordEvent(4, "ocrTakePhoto", RecordConst.LOG_ERR_MSG, "mOCRActivityIsNull");
            }
        }
    }
}
