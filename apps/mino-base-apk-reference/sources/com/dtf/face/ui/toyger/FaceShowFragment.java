package com.dtf.face.ui.toyger;

import android.animation.AnimatorSet;
import android.app.Activity;
import android.app.Fragment;
import android.content.res.Configuration;
import android.graphics.Bitmap;
import android.graphics.Color;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.ViewStub;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.dtf.face.ToygerConfig;
import com.dtf.face.api.IDTFragment;
import com.dtf.face.api.IDTUICallBack;
import com.dtf.face.api.IDTUIListener;
import com.dtf.face.camera.utils.DisplayUtil;
import com.dtf.face.log.RecordConst;
import com.dtf.face.log.RecordService;
import com.dtf.face.ui.UICustomParams;
import com.dtf.face.ui.overlay.CommAlertOverlay;
import com.dtf.face.ui.widge.DtfWaveView;
import com.dtf.face.ui.widget.CircleHoleView;
import com.dtf.face.ui.widget.RoundProgressBar;
import com.dtf.face.utils.ClientConfigUtil;
import com.dtf.face.utils.CustomConfigUtil;
import com.dtf.face.utils.MobileUtil;
import com.dtf.face.utils.MultiLangUtils;
import com.dtf.face.utils.ResourceUtil;
import com.dtf.face.verify.R;
import faceverify.v;

/* loaded from: classes.dex */
public class FaceShowFragment extends Fragment implements IDTFragment {
    public IDTFragment.ICloseCallBack mCloseCallBack;
    public IDTFragment.IDTCallBack mDTCallBack;
    public View mRootView;
    public v mWaveHelper;
    public double cameraSurfaceViewRate = 0.6600000262260437d;
    public int confirmTxtColor = R.color.dtf_dialog_confirm_color;
    public int cancelTxtColor = R.color.dtf_dialog_cancel_color;
    public float previewW = 1.0f;
    public float previewH = 1.0f;
    public int waveColorFront = android.R.color.transparent;
    public int waveColorBehind = android.R.color.transparent;
    public int circleMarginTop = -1;

    public <T extends View> T findViewById(int i) {
        View view = this.mRootView;
        if (view != null) {
            return (T) view.findViewById(i);
        }
        return null;
    }

    public void fixImmersiveStyle() {
        View viewFindViewById;
        if (ToygerConfig.getInstance().isLand() || (viewFindViewById = findViewById(R.id.toyger_container)) == null) {
            return;
        }
        viewFindViewById.setPadding(0, DisplayUtil.getStatusBarHeightPx(getActivity()), 0, 0);
    }

    public CommAlertOverlay getAlertMessageView() {
        return (CommAlertOverlay) findViewById(R.id.message_box_overlay);
    }

    @Override // com.dtf.face.api.IDTFragment
    public FrameLayout getCameraContainer() {
        return (FrameLayout) findViewById(R.id.toyger_camera_container);
    }

    public View getCloseView() {
        return findViewById(R.id.close_toyger_btn);
    }

    public TextView getFaceMessageView() {
        return (TextView) findViewById(R.id.messageCode);
    }

    public RoundProgressBar getFaceProgressView() {
        return (RoundProgressBar) findViewById(R.id.scan_progress);
    }

    public int getLayoutID() {
        return R.layout.dtf_activity_toyger;
    }

    public TextView getLivenessMessageView() {
        return (TextView) findViewById(R.id.face_common_tips);
    }

    @Override // com.dtf.face.api.IDTFragment
    public FrameLayout getPhotinusContainer() {
        return (FrameLayout) findViewById(R.id.toyger_photinus_container);
    }

    public DtfWaveView getWaveView() {
        return (DtfWaveView) findViewById(R.id.waveLoadingView);
    }

    @Override // com.dtf.face.api.IDTUICallBack
    public boolean hasShowMessageBox() {
        CommAlertOverlay alertMessageView = getAlertMessageView();
        return alertMessageView != null && alertMessageView.getVisibility() == 0;
    }

    @Override // com.dtf.face.api.IDTUICallBack
    public void hideMessageBox() {
        CommAlertOverlay alertMessageView = getAlertMessageView();
        if (alertMessageView == null || alertMessageView.getVisibility() != 0) {
            return;
        }
        alertMessageView.setVisibility(8);
    }

    public void initClose() {
        View closeView = getCloseView();
        try {
            IDTUIListener uiCustomListener = ToygerConfig.getInstance().getUiCustomListener();
            if (uiCustomListener != null) {
                if (TextUtils.equals(ToygerConfig.getInstance().getSuitableType(), "1")) {
                    FrameLayout frameLayout = (FrameLayout) findViewById(R.id.close_toyger_btn);
                    if (frameLayout != null) {
                        DisplayUtil.setViewLeft(uiCustomListener.onIsPageScanCloseImageLeft(), frameLayout);
                    }
                    FrameLayout frameLayout2 = (FrameLayout) findViewById(R.id.btn_toyger_audio);
                    if (frameLayout2 != null) {
                        DisplayUtil.setViewLeft(!uiCustomListener.onIsPageScanCloseImageLeft(), frameLayout2);
                    }
                } else if (closeView != null && !uiCustomListener.onIsPageScanCloseImageLeft()) {
                    FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) closeView.getLayoutParams();
                    layoutParams.gravity = 5;
                    closeView.setLayoutParams(layoutParams);
                }
                View viewFindViewById = findViewById(R.id.close_toyger_icon);
                int iOnPageScanCloseImage = uiCustomListener.onPageScanCloseImage();
                if (viewFindViewById != null && iOnPageScanCloseImage > 0) {
                    if (viewFindViewById instanceof ImageView) {
                        ((ImageView) viewFindViewById).setImageResource(iOnPageScanCloseImage);
                    } else {
                        viewFindViewById.setBackgroundResource(iOnPageScanCloseImage);
                    }
                }
            }
        } catch (Throwable th) {
            RecordService.getInstance().recordException(th);
        }
        if (closeView != null) {
            closeView.setOnClickListener(new View.OnClickListener() { // from class: com.dtf.face.ui.toyger.FaceShowFragment.1
                @Override // android.view.View.OnClickListener
                public void onClick(View view) {
                    IDTFragment.ICloseCallBack iCloseCallBack = FaceShowFragment.this.mCloseCallBack;
                    if (iCloseCallBack != null) {
                        iCloseCallBack.onClose();
                    }
                }
            });
        }
    }

    public void initView() {
        TextView livenessMessageView;
        if (UICustomParams.APPLY_WAVE_LOADING) {
            int color = getResources().getColor(ResourceUtil.getResourceID("toyger_circle_progress_foreground"));
            this.waveColorFront = DisplayUtil.setAlphaToColor(color, 0.2f);
            this.waveColorBehind = DisplayUtil.setAlphaToColor(color, 0.1f);
        }
        if (!TextUtils.isEmpty(UICustomParams.TOP_TIP_TEXT) && (livenessMessageView = getLivenessMessageView()) != null) {
            livenessMessageView.setTextSize(1, ResourceUtil.getDimension(getActivity(), R.dimen.dtf_comm_normal_small2_font_size));
            livenessMessageView.setText(UICustomParams.TOP_TIP_TEXT);
        }
        TextView textView = (TextView) findViewById(R.id.process_loading_text);
        if (textView != null) {
            textView.setText(MultiLangUtils.getFaceLanguageValue(getActivity(), "processing", R.string.dtf_face_processing));
        }
        stopFaceScanProcess(true);
        initClose();
    }

    @Override // com.dtf.face.api.IDTFragment
    public boolean isActive() {
        return isAdded();
    }

    @Override // com.dtf.face.api.IDTUICallBack
    public boolean onBackPressed() {
        return false;
    }

    @Override // com.dtf.face.api.IDTFragmentCallBack
    public void onCameraPreviewBegin(int i) {
        LinearLayout linearLayout = (LinearLayout) findViewById(R.id.toyger_main_page);
        if (linearLayout != null) {
            linearLayout.setVisibility(0);
        }
        View closeView = getCloseView();
        if (closeView != null) {
            closeView.setVisibility(0);
        }
    }

    @Override // com.dtf.face.api.IDTFragmentCallBack
    public void onCameraPreviewEnd() {
        stopFaceScanProcess(true);
    }

    @Override // com.dtf.face.api.IDTFragmentCallBack
    public void onCameraSizeChanged(double d, double d2) {
        if (!ClientConfigUtil.needCloseUIUnited()) {
            onUIInit(d, d2);
            return;
        }
        if (DisplayUtil.isExpandedExceptionDevices() && !ToygerConfig.getInstance().isElemUI()) {
            onLandUIInit(d, d2);
            return;
        }
        Configuration configuration = ResourceUtil.getConfiguration(getActivity());
        boolean zCloseHuaWeiUIFix = ClientConfigUtil.closeHuaWeiUIFix();
        if (configuration == null || configuration.orientation != 2 || ToygerConfig.getInstance().isElemUI()) {
            double dMax = Math.max(d, d2);
            double dMin = Math.min(d, d2);
            if (!zCloseHuaWeiUIFix) {
                d = dMin;
            }
            if (!zCloseHuaWeiUIFix) {
                d2 = dMax;
            }
            onPortUIInit(d, d2);
            return;
        }
        double dMax2 = Math.max(d, d2);
        double dMin2 = Math.min(d, d2);
        if (!zCloseHuaWeiUIFix) {
            d = dMax2;
        }
        if (!zCloseHuaWeiUIFix) {
            d2 = dMin2;
        }
        onLandUIInit(d, d2);
    }

    @Override // android.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        View view = this.mRootView;
        if (view == null) {
            try {
                this.mRootView = layoutInflater.inflate(getLayoutID(), viewGroup, false);
            } catch (Throwable th) {
                RecordService.getInstance().recordEvent(2, "ToygerActivityInit", "msg", RecordService.getStackTraceString(th));
            }
            initView();
        } else {
            ViewParent parent = view.getParent();
            if (parent instanceof ViewGroup) {
                ((ViewGroup) parent).removeView(this.mRootView);
            }
        }
        fixImmersiveStyle();
        return this.mRootView;
    }

    @Override // com.dtf.face.api.IDTFragmentCallBack
    public void onFaceTipsUpdateFace(String str, String str2, Bundle bundle) {
        TextView faceMessageView = getFaceMessageView();
        if (faceMessageView != null && !TextUtils.isEmpty(str2)) {
            faceMessageView.setText(str2);
        }
        TextView livenessMessageView = getLivenessMessageView();
        if (livenessMessageView == null || TextUtils.isEmpty(str) || !TextUtils.isEmpty(UICustomParams.TOP_TIP_TEXT)) {
            return;
        }
        livenessMessageView.setText(str);
    }

    public void onLandUIInit(double d, double d2) {
        View viewFindViewById = findViewById(R.id.screen_main_frame);
        if (viewFindViewById != null) {
            int height = viewFindViewById.getHeight();
            double dimension = ResourceUtil.getDimension(getActivity(), R.dimen.margin_size_60);
            FrameLayout frameLayout = (FrameLayout) findViewById(R.id.toger_main_scan_frame);
            LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) frameLayout.getLayoutParams();
            int i = (int) (this.cameraSurfaceViewRate * (height - dimension));
            layoutParams.height = i;
            layoutParams.width = (int) ((i / (d2 * 1.0d)) * d);
            frameLayout.setLayoutParams(layoutParams);
            CircleHoleView circleHoleView = (CircleHoleView) findViewById(R.id.toyger_face_circle_hole_view);
            if (circleHoleView != null) {
                FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) circleHoleView.getLayoutParams();
                layoutParams2.width = layoutParams.width;
                layoutParams2.height = layoutParams.height;
                circleHoleView.setLayoutParams(layoutParams2);
                circleHoleView.setWidthAttr(layoutParams.height);
                circleHoleView.setHeightAttr(layoutParams.height);
                circleHoleView.invalidate();
            }
            DtfWaveView waveView = getWaveView();
            if (waveView != null) {
                waveView.setWaveColor(this.waveColorBehind, this.waveColorFront);
                ViewGroup.LayoutParams layoutParams3 = waveView.getLayoutParams();
                int i2 = layoutParams.height;
                layoutParams3.width = i2;
                layoutParams3.height = i2;
                waveView.setLayoutParams(layoutParams3);
            }
            TextView faceMessageView = getFaceMessageView();
            if (faceMessageView != null) {
                FrameLayout.LayoutParams layoutParams4 = (FrameLayout.LayoutParams) faceMessageView.getLayoutParams();
                layoutParams4.width = layoutParams.height;
                faceMessageView.setLayoutParams(layoutParams4);
            }
            RoundProgressBar faceProgressView = getFaceProgressView();
            if (faceProgressView != null) {
                FrameLayout.LayoutParams layoutParams5 = (FrameLayout.LayoutParams) faceProgressView.getLayoutParams();
                int i3 = layoutParams.height;
                layoutParams5.width = i3;
                layoutParams5.height = i3;
                faceProgressView.setLayoutParams(layoutParams5);
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x0038  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0058  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x006f  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x001f  */
    @Override // com.dtf.face.api.IDTUICallBack
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public boolean onMessageBoxShow(String str, String str2, String str3, String str4, String str5, final IDTUICallBack.MessageBoxCallBack messageBoxCallBack) {
        boolean z;
        boolean z2;
        boolean z3;
        boolean z4;
        CommAlertOverlay alertMessageView = getAlertMessageView();
        if (alertMessageView == null) {
            return false;
        }
        IDTUIListener uiCustomListener = ToygerConfig.getInstance().getUiCustomListener();
        if (uiCustomListener != null) {
            String strOnAlertTitle = uiCustomListener.onAlertTitle(str);
            if (TextUtils.isEmpty(strOnAlertTitle)) {
                z = false;
            } else {
                str = strOnAlertTitle;
                z = true;
            }
        }
        alertMessageView.setTitleText(str, z);
        if (TextUtils.isEmpty(str2)) {
            alertMessageView.setMessageText(str2, false);
        } else if (uiCustomListener != null) {
            String strOnAlertMessage = uiCustomListener.onAlertMessage(str2);
            if (TextUtils.isEmpty(strOnAlertMessage)) {
                z4 = false;
            } else {
                str2 = strOnAlertMessage;
                z4 = true;
            }
            alertMessageView.setMessageText(str2, z4);
        }
        if (TextUtils.isEmpty(str4)) {
            alertMessageView.setButtonType(false);
        } else {
            alertMessageView.setButtonType(true);
            if (uiCustomListener != null) {
                String strOnAlertCancelButton = uiCustomListener.onAlertCancelButton(str4);
                if (TextUtils.isEmpty(strOnAlertCancelButton)) {
                    z3 = false;
                } else {
                    str4 = strOnAlertCancelButton;
                    z3 = true;
                }
                alertMessageView.setCancelText(str4, z3);
            }
        }
        if (uiCustomListener != null) {
            String strOnAlertOKButton = uiCustomListener.onAlertOKButton(str3);
            if (TextUtils.isEmpty(strOnAlertOKButton)) {
                z2 = false;
            } else {
                str3 = strOnAlertOKButton;
                z2 = true;
            }
        }
        alertMessageView.setConfirmText(str3, z2);
        alertMessageView.setVisibility(0);
        alertMessageView.setCommAlertOverlayListener(new CommAlertOverlay.CommAlertOverlayListener() { // from class: com.dtf.face.ui.toyger.FaceShowFragment.2
            @Override // com.dtf.face.ui.overlay.CommAlertOverlay.CommAlertOverlayListener
            public void onCancel() {
                IDTUICallBack.MessageBoxCallBack messageBoxCallBack2 = messageBoxCallBack;
                if (messageBoxCallBack2 != null) {
                    messageBoxCallBack2.onCancel();
                }
            }

            @Override // com.dtf.face.ui.overlay.CommAlertOverlay.CommAlertOverlayListener
            public void onConfirm() {
                IDTUICallBack.MessageBoxCallBack messageBoxCallBack2 = messageBoxCallBack;
                if (messageBoxCallBack2 != null) {
                    messageBoxCallBack2.onOK();
                }
            }
        });
        CustomConfigUtil.applyDialogConfig(alertMessageView, CustomConfigUtil.getFaceDialogConfig(getActivity(), str5, this.confirmTxtColor, this.cancelTxtColor));
        return true;
    }

    @Override // com.dtf.face.api.IDTFragmentCallBack
    public void onPhotinusBegin() {
        TextView faceMessageView = getFaceMessageView();
        if (faceMessageView != null) {
            faceMessageView.setVisibility(4);
        }
    }

    @Override // com.dtf.face.api.IDTFragmentCallBack
    public void onPhotinusColorUpdate(int i) {
        CircleHoleView circleHoleView = (CircleHoleView) findViewById(R.id.toyger_face_circle_hole_view);
        if (circleHoleView != null) {
            circleHoleView.changeBackColor(i);
        }
    }

    @Override // com.dtf.face.api.IDTFragmentCallBack
    public void onPhotinusEnd() {
        CircleHoleView circleHoleView = (CircleHoleView) findViewById(R.id.toyger_face_circle_hole_view);
        if (circleHoleView != null) {
            circleHoleView.changeBackColor(-1);
        }
    }

    @Override // com.dtf.face.api.IDTFragmentCallBack
    public void onPhotinusInterrupt() {
        TextView faceMessageView = getFaceMessageView();
        if (faceMessageView != null) {
            faceMessageView.setVisibility(0);
        }
        CircleHoleView circleHoleView = (CircleHoleView) findViewById(R.id.toyger_face_circle_hole_view);
        if (circleHoleView != null) {
            circleHoleView.changeBackColor(-1);
        }
    }

    public void onPortUIInit(double d, double d2) {
        int i;
        float dimension = ResourceUtil.getDimension(getActivity(), R.dimen.dtf_toyger_circle_tips_margin_top);
        View viewFindViewById = findViewById(R.id.screen_main_frame);
        if (viewFindViewById != null) {
            int iWishUiFix = wishUiFix(viewFindViewById.getWidth(), viewFindViewById.getHeight());
            FrameLayout frameLayout = (FrameLayout) findViewById(R.id.toger_main_scan_frame);
            ViewGroup.LayoutParams layoutParams = frameLayout.getLayoutParams();
            int i2 = (int) (this.cameraSurfaceViewRate * iWishUiFix);
            layoutParams.width = i2;
            layoutParams.height = (int) ((i2 / (d * 1.0d)) * d2);
            frameLayout.setLayoutParams(layoutParams);
            int i3 = layoutParams.height;
            float f = i3;
            this.previewH = f;
            this.previewW = layoutParams.width;
            CircleHoleView circleHoleView = (CircleHoleView) findViewById(R.id.toyger_face_circle_hole_view);
            if (circleHoleView != null) {
                ViewGroup.LayoutParams layoutParams2 = circleHoleView.getLayoutParams();
                layoutParams2.width = layoutParams.width;
                layoutParams2.height = layoutParams.height;
                circleHoleView.setLayoutParams(layoutParams2);
                circleHoleView.setWidthAttr(layoutParams.width);
                circleHoleView.setHeightAttr(layoutParams.width);
                circleHoleView.invalidate();
            }
            DtfWaveView waveView = getWaveView();
            if (waveView != null && UICustomParams.APPLY_WAVE_LOADING) {
                waveView.setWaveColor(this.waveColorBehind, this.waveColorFront);
                ViewGroup.LayoutParams layoutParams3 = waveView.getLayoutParams();
                layoutParams3.width = layoutParams.width;
                layoutParams3.height = layoutParams.width;
                waveView.setLayoutParams(layoutParams3);
            }
            RoundProgressBar faceProgressView = getFaceProgressView();
            if (faceProgressView != null) {
                ViewGroup.LayoutParams layoutParams4 = faceProgressView.getLayoutParams();
                layoutParams4.width = layoutParams.width;
                i = layoutParams.width;
                layoutParams4.height = i;
                faceProgressView.setLayoutParams(layoutParams4);
            } else {
                i = 0;
            }
            TextView faceMessageView = getFaceMessageView();
            if (faceMessageView != null) {
                ViewGroup.LayoutParams layoutParams5 = faceMessageView.getLayoutParams();
                layoutParams5.width = layoutParams.width;
                faceMessageView.setLayoutParams(layoutParams5);
            }
            if (f < i + dimension) {
                RecordService.getInstance().recordEvent(2, "FaceUiException", "mainScanHeight", String.valueOf(i3), "progressHeight", String.valueOf(i), "circleMarginTop", String.valueOf(dimension));
            }
        }
    }

    @Override // com.dtf.face.api.IDTUICallBack
    public void onRetry(int i) {
        RoundProgressBar faceProgressView = getFaceProgressView();
        if (faceProgressView != null) {
            String str = UICustomParams.FACE_PROGRESS_COLOR;
            if (str != null) {
                faceProgressView.setGradientColor(Color.parseColor(str));
            }
            faceProgressView.setProgress(0);
        }
    }

    @Override // com.dtf.face.api.IDTUICallBack
    public void onTimeChanged(int i, int i2) {
        RoundProgressBar faceProgressView = getFaceProgressView();
        if (faceProgressView != null) {
            String str = UICustomParams.FACE_PROGRESS_COLOR;
            if (str != null) {
                faceProgressView.setGradientColor(Color.parseColor(str));
            }
            faceProgressView.setMax(i2);
            faceProgressView.setProgress(i2 - i);
        }
    }

    public void onUIInit(double d, double d2) {
        Activity activity = getActivity();
        if (activity == null) {
            RecordService.getInstance().recordEvent(4, "UIInitException", RecordConst.LOG_ERR_MSG, "activity is null");
            return;
        }
        int i = DisplayUtil.getScreenMetrics(activity).x;
        int i2 = DisplayUtil.getScreenMetrics(activity).y;
        if (d == 0.0d || d2 == 0.0d || i == 0 || i2 == 0) {
            RecordService.getInstance().recordEvent(4, "toygerPreviewSize", "previewWidth", String.valueOf(d), "previewHeight", String.valueOf(d2), "windowWidth", String.valueOf(i), "windowHeight", String.valueOf(i2));
            return;
        }
        int i3 = this.circleMarginTop;
        float dimension = i3 < 0 ? ResourceUtil.getDimension(activity, R.dimen.dtf_toyger_circle_tips_margin_top) : i3;
        float fDp2px = MobileUtil.dp2px(activity, 40.0f) + ResourceUtil.getDimension(activity, R.dimen.dtf_toyger_toger_main_scan_frame_margin_top) + dimension;
        int iWishUiFix = wishUiFix(i, i2);
        double d3 = d2 / d;
        float f = i2 - fDp2px;
        float f2 = f / iWishUiFix;
        FrameLayout cameraContainer = getCameraContainer();
        if (cameraContainer != null && cameraContainer.getLayoutParams() != null) {
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) cameraContainer.getLayoutParams();
            if (f2 > d3) {
                int i4 = (int) (this.cameraSurfaceViewRate * iWishUiFix * 1.0d);
                marginLayoutParams.width = i4;
                marginLayoutParams.height = (int) ((i4 / (d * 1.0d)) * d2);
            } else {
                int i5 = (int) f;
                marginLayoutParams.height = i5;
                marginLayoutParams.width = (int) ((i5 / (d2 * 1.0d)) * d);
            }
            this.previewW = marginLayoutParams.width;
            this.previewH = marginLayoutParams.height;
            marginLayoutParams.topMargin = (int) dimension;
            cameraContainer.setLayoutParams(marginLayoutParams);
        }
        FrameLayout frameLayout = (FrameLayout) findViewById(R.id.toger_main_scan_frame);
        if (frameLayout == null || frameLayout.getLayoutParams() == null) {
            return;
        }
        LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) frameLayout.getLayoutParams();
        float f3 = this.previewH;
        layoutParams.height = (int) (dimension + f3);
        float f4 = this.previewW;
        layoutParams.width = (int) f4;
        int iMin = (int) Math.min(f4, f3);
        frameLayout.setLayoutParams(layoutParams);
        CircleHoleView circleHoleView = (CircleHoleView) findViewById(R.id.toyger_face_circle_hole_view);
        if (circleHoleView != null && circleHoleView.getLayoutParams() != null) {
            FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) circleHoleView.getLayoutParams();
            layoutParams2.width = layoutParams.width;
            layoutParams2.height = layoutParams.height;
            circleHoleView.setLayoutParams(layoutParams2);
            float f5 = iMin;
            circleHoleView.setWidthAttr(f5);
            circleHoleView.setHeightAttr(f5);
            circleHoleView.invalidate();
        }
        TextView faceMessageView = getFaceMessageView();
        if (faceMessageView != null) {
            FrameLayout.LayoutParams layoutParams3 = (FrameLayout.LayoutParams) faceMessageView.getLayoutParams();
            layoutParams3.width = (int) this.previewW;
            faceMessageView.setLayoutParams(layoutParams3);
        }
        DtfWaveView waveView = getWaveView();
        if (waveView != null && UICustomParams.APPLY_WAVE_LOADING) {
            waveView.setWaveColor(this.waveColorBehind, this.waveColorFront);
            ViewGroup.LayoutParams layoutParams4 = waveView.getLayoutParams();
            layoutParams4.width = iMin;
            layoutParams4.height = iMin;
            waveView.setLayoutParams(layoutParams4);
        }
        RoundProgressBar faceProgressView = getFaceProgressView();
        if (faceProgressView != null) {
            FrameLayout.LayoutParams layoutParams5 = (FrameLayout.LayoutParams) faceProgressView.getLayoutParams();
            layoutParams5.width = iMin;
            layoutParams5.height = iMin;
            faceProgressView.setLayoutParams(layoutParams5);
        }
    }

    @Override // com.dtf.face.api.IDTFragment
    public void onUILoadSuccess() {
        ImageView imageView;
        View viewFindViewById = findViewById(R.id.screen_main_frame);
        if (viewFindViewById != null) {
            viewFindViewById.setBackgroundColor(CustomConfigUtil.faceConfig.getFaceBgColor(getActivity(), R.color.dtf_toyger_circle_background));
        }
        CircleHoleView circleHoleView = (CircleHoleView) findViewById(R.id.toyger_face_circle_hole_view);
        if (circleHoleView != null) {
            circleHoleView.changeBackColor(CustomConfigUtil.faceConfig.getFaceBgColor(getActivity(), R.color.dtf_toyger_circle_background));
        }
        FrameLayout frameLayout = (FrameLayout) findViewById(R.id.toyger_photinus_container);
        if (frameLayout != null) {
            frameLayout.setVisibility(0);
        }
        TextView livenessMessageView = getLivenessMessageView();
        if (livenessMessageView != null) {
            livenessMessageView.setTextColor(CustomConfigUtil.faceConfig.getFaceTitleColor(getActivity(), R.color.dtf_face_liveness_color));
        }
        TextView faceMessageView = getFaceMessageView();
        if (faceMessageView != null) {
            faceMessageView.setTextColor(CustomConfigUtil.faceConfig.getCircleTxtColor(getActivity(), R.color.dtf_face_message_code_color));
            try {
                faceMessageView.setBackgroundColor(CustomConfigUtil.faceConfig.getCircleTxtBgColor(getActivity()));
            } catch (Throwable unused) {
            }
        }
        RoundProgressBar faceProgressView = getFaceProgressView();
        if (faceProgressView != null) {
            faceProgressView.setStartColor(CustomConfigUtil.faceConfig.getFaceProgressStartColor(getActivity(), R.color.dtf_toyger_circle_progress_background));
            faceProgressView.setGradientColor(CustomConfigUtil.faceConfig.getFaceProgressEndColor(getActivity(), ResourceUtil.getResourceID("toyger_circle_progress_foreground")));
        }
        View viewFindViewById2 = findViewById(R.id.close_toyger_icon);
        Bitmap customFaceExitBitmap = CustomConfigUtil.getCustomFaceExitBitmap();
        if (customFaceExitBitmap != null && (viewFindViewById2 instanceof ImageView)) {
            ((ImageView) viewFindViewById2).setImageBitmap(customFaceExitBitmap);
        }
        View viewFindViewById3 = findViewById(R.id.loading_view);
        Bitmap faceSubmitIcon = CustomConfigUtil.getFaceSubmitIcon();
        if (faceSubmitIcon != null && (imageView = (ImageView) findViewById(R.id.iv_custom_icon)) != null) {
            imageView.setImageBitmap(faceSubmitIcon);
            imageView.setVisibility(0);
            viewFindViewById3.setVisibility(8);
        }
        TextView textView = (TextView) findViewById(R.id.process_loading_text);
        if (textView != null) {
            textView.setTextColor(CustomConfigUtil.faceConfig.getSubmitTextColor(getActivity(), R.color.dtf_face_submit_txt_color));
        }
        ViewStub viewStub = (ViewStub) findViewById(R.id.stub_notice);
        if (viewStub == null || !UICustomParams.NEED_FACE_NOTICE) {
            return;
        }
        if (CustomConfigUtil.getCustomFaceNoticeBitmap() == null && TextUtils.isEmpty(MultiLangUtils.getFaceLanguageValue(getActivity(), "verifyNotice", -1))) {
            return;
        }
        viewStub.inflate();
    }

    @Override // com.dtf.face.api.IDTUICallBack
    public void onVerifyBegin() {
        showFaceProcessView(false);
        startFaceUploadProcess();
    }

    @Override // com.dtf.face.api.IDTUICallBack
    public void onVerifyEnd() {
        stopFaceScanProcess(true);
        showFaceProcessView(false);
        stopFaceUploadProcess();
    }

    @Override // com.dtf.face.api.IDTFragment
    public void setCloseCallBack(IDTFragment.ICloseCallBack iCloseCallBack) {
        this.mCloseCallBack = iCloseCallBack;
    }

    @Override // com.dtf.face.api.IDTFragment
    public void setDTCallBack(IDTFragment.IDTCallBack iDTCallBack) {
        this.mDTCallBack = iDTCallBack;
    }

    public void showFaceProcessView(boolean z) {
        RoundProgressBar faceProgressView = getFaceProgressView();
        if (faceProgressView != null) {
            if (z) {
                faceProgressView.setVisibility(8);
            } else {
                faceProgressView.setVisibility(0);
            }
        }
    }

    public void startFaceUploadProcess() {
        if (UICustomParams.APPLY_WAVE_LOADING) {
            startWaveLoading();
        } else {
            LinearLayout linearLayout = (LinearLayout) findViewById(R.id.toyger_face_eye_loading_page);
            if (linearLayout != null) {
                if (linearLayout.getVisibility() == 0) {
                    return;
                } else {
                    linearLayout.setVisibility(0);
                }
            }
        }
        View closeView = getCloseView();
        if (closeView != null) {
            closeView.setEnabled(false);
        }
    }

    public void startWaveLoading() {
        DtfWaveView waveView = getWaveView();
        if (waveView == null || waveView.getVisibility() != 4) {
            return;
        }
        waveView.setVisibility(0);
        v vVar = new v(waveView);
        this.mWaveHelper = vVar;
        waveView.setShowWave(true);
        AnimatorSet animatorSet = vVar.b;
        if (animatorSet == null || animatorSet.isRunning()) {
            return;
        }
        vVar.b.start();
    }

    public void stopFaceScanProcess(boolean z) {
        RoundProgressBar faceProgressView = getFaceProgressView();
        if (faceProgressView != null) {
            faceProgressView.stopProcess();
            if (z) {
                faceProgressView.setProgress(0);
            }
        }
    }

    public void stopFaceUploadProcess() {
        if (UICustomParams.APPLY_WAVE_LOADING) {
            stopWaveLoading();
        } else {
            LinearLayout linearLayout = (LinearLayout) findViewById(R.id.toyger_face_eye_loading_page);
            if (linearLayout != null) {
                linearLayout.setVisibility(8);
            }
        }
        View closeView = getCloseView();
        if (closeView != null) {
            closeView.setEnabled(true);
        }
    }

    public void stopWaveLoading() {
        v vVar;
        AnimatorSet animatorSet;
        DtfWaveView waveView = getWaveView();
        if (waveView == null || waveView.getVisibility() != 0 || (vVar = this.mWaveHelper) == null || (animatorSet = vVar.b) == null || !animatorSet.isRunning()) {
            return;
        }
        vVar.b.pause();
    }

    public int wishUiFix(int i, int i2) {
        return i;
    }
}
