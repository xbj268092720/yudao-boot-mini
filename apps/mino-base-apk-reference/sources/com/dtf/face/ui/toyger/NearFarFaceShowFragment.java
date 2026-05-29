package com.dtf.face.ui.toyger;

import android.animation.Animator;
import android.animation.AnimatorSet;
import android.animation.ValueAnimator;
import android.graphics.Color;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.alibaba.fastjson.JSONArray;
import com.alibaba.fastjson.JSONObject;
import com.dtf.face.ToygerConfig;
import com.dtf.face.ToygerConst;
import com.dtf.face.api.IDTFragment;
import com.dtf.face.camera.ICameraInterface;
import com.dtf.face.camera.utils.DisplayUtil;
import com.dtf.face.config.AndroidClientConfig;
import com.dtf.face.log.RecordConst;
import com.dtf.face.log.RecordService;
import com.dtf.face.ui.UICustomParams;
import com.dtf.face.ui.widge.DtfWaveView;
import com.dtf.face.ui.widget.NearFarHoleView;
import com.dtf.face.utils.ClientConfigUtil;
import com.dtf.face.utils.CustomConfigUtil;
import com.dtf.face.utils.ResourceUtil;
import com.dtf.face.verify.R;
import faceverify.v;
import java.util.HashMap;
import java.util.Map;

/* loaded from: classes.dex */
public class NearFarFaceShowFragment extends FaceShowFragment {
    private NearFarHoleView circleHoleView;
    private boolean closeUIUnited;
    private int mainScanHeight;
    private int mainScanWidth;
    public ValueAnimator maskValueAnimator;
    private int maxHoleWidth;
    private View viewToygerMainPage;
    private float defaultActionWidthRatio = 0.9f;
    public long nearFarAnimDuration = 800;
    public float nearFarCircleRatio = 1.285f;
    private float currentMaskAnimValue = 0.9f;

    public void applyUIUnit(double d, double d2) {
        this.circleMarginTop = 0;
        super.onCameraSizeChanged(d, d2);
        this.mainScanWidth = (int) this.previewW;
        this.mainScanHeight = (int) this.previewH;
        float fAreaToWidthRation = areaToWidthRation(0.5f);
        this.defaultActionWidthRatio = fAreaToWidthRation;
        this.currentMaskAnimValue = fAreaToWidthRation;
        initCircleHoleView(this.mainScanWidth, this.mainScanHeight);
        initNearFarUI();
        LinearLayout linearLayout = (LinearLayout) findViewById(R.id.toyger_face_eye_loading_page);
        NearFarHoleView circleHoleView = getCircleHoleView();
        this.circleHoleView = circleHoleView;
        if (linearLayout != null && circleHoleView != null) {
            float heightAttr = circleHoleView.getHeightAttr();
            int[] iArr = new int[2];
            this.circleHoleView.getLocationOnScreen(iArr);
            linearLayout.setPadding(linearLayout.getLeft(), Math.max(iArr[1], 0) + ((int) (heightAttr / 2.0f)), linearLayout.getRight(), linearLayout.getPaddingBottom());
        }
        IDTFragment.IDTCallBack iDTCallBack = this.mDTCallBack;
        if (iDTCallBack != null) {
            iDTCallBack.onFaceRegionChange(getFaceRegion(this.mainScanWidth, this.mainScanHeight));
        } else {
            RecordService.getInstance().recordEvent(3, "nearFarEx", RecordConst.LOG_ERR_MSG, "mDTCallBack is null");
        }
    }

    public float areaToWidthRation(float f) {
        return (float) (Math.sqrt(((this.mainScanWidth * this.mainScanHeight) * f) / this.nearFarCircleRatio) / this.maxHoleWidth);
    }

    public NearFarHoleView getCircleHoleView() {
        if (this.circleHoleView == null) {
            this.circleHoleView = (NearFarHoleView) findViewById(R.id.toyger_face_circle_hole_view);
        }
        return this.circleHoleView;
    }

    public Map<String, Object> getFaceRegion(int i, int i2) {
        JSONObject algorithm;
        JSONObject jSONObject;
        JSONArray jSONArray;
        HashMap map = new HashMap();
        JSONArray jSONArray2 = new JSONArray();
        AndroidClientConfig androidClientConfig = ToygerConfig.getInstance().getAndroidClientConfig();
        if (androidClientConfig != null && androidClientConfig.getAlgorithm() != null && (algorithm = androidClientConfig.getAlgorithm()) != null && (jSONObject = algorithm.getJSONObject("near_far")) != null && (jSONArray = jSONObject.getJSONArray("faceRegionTolerance")) != null && jSONArray.size() == 4) {
            jSONArray2 = jSONArray;
        }
        if (jSONArray2.size() < 4) {
            jSONArray2.add(Float.valueOf(0.0f));
            jSONArray2.add(Float.valueOf(0.0f));
            jSONArray2.add(Float.valueOf(0.0f));
            jSONArray2.add(Float.valueOf(0.0f));
        }
        JSONArray jSONArray3 = new JSONArray();
        float f = i;
        float f2 = this.currentMaskAnimValue;
        float f3 = (f - (f * f2)) / 2.0f;
        float f4 = f3 / f;
        float f5 = (f - f3) / f;
        float f6 = i2;
        float f7 = (f6 - (f2 * f6)) / 2.0f;
        jSONArray3.add(Float.valueOf(f4 - jSONArray2.getFloatValue(0)));
        jSONArray3.add(Float.valueOf((f7 / f6) - jSONArray2.getFloatValue(1)));
        jSONArray3.add(Float.valueOf(f5 + jSONArray2.getFloatValue(2)));
        jSONArray3.add(Float.valueOf(((f6 - f7) / f6) + jSONArray2.getFloatValue(3)));
        map.put(ICameraInterface.KEY_FACE_REGION, jSONArray3.toString());
        return map;
    }

    @Override // com.dtf.face.ui.toyger.FaceShowFragment
    public int getLayoutID() {
        return R.layout.dtf_activity_toyger_near_far;
    }

    public View getViewToygerMainPage() {
        if (this.viewToygerMainPage == null) {
            this.viewToygerMainPage = findViewById(R.id.toyger_main_page);
        }
        return this.viewToygerMainPage;
    }

    public void initCircleHoleView(int i, int i2) {
        int i3;
        NearFarHoleView circleHoleView = getCircleHoleView();
        this.circleHoleView = circleHoleView;
        if (circleHoleView != null) {
            this.circleHoleView.setLayoutParams(circleHoleView.getLayoutParams());
            ViewGroup.LayoutParams layoutParams = this.circleHoleView.getLayoutParams();
            layoutParams.width = i;
            layoutParams.height = i2;
            if (!this.closeUIUnited) {
                FrameLayout cameraContainer = getCameraContainer();
                if (cameraContainer != null) {
                    i3 = ((FrameLayout.LayoutParams) cameraContainer.getLayoutParams()).topMargin;
                } else {
                    RecordService.getInstance().recordEvent(3, "nearFarEx", RecordConst.LOG_ERR_MSG, "cameraContainer is null");
                    i3 = 0;
                }
                if (layoutParams instanceof FrameLayout.LayoutParams) {
                    ((FrameLayout.LayoutParams) layoutParams).topMargin = i3;
                }
            }
            this.circleHoleView.setLayoutParams(layoutParams);
        }
        int i4 = (int) (i * this.cameraSurfaceViewRate);
        this.maxHoleWidth = i4;
        float f = this.nearFarCircleRatio;
        if (((int) (i4 * f)) > i2) {
            this.maxHoleWidth = (int) (i2 / f);
        }
    }

    public void initNearFarUI() {
        int i = (int) (this.maxHoleWidth * this.defaultActionWidthRatio);
        float f = i;
        float f2 = this.nearFarCircleRatio;
        int i2 = (int) (f * f2);
        this.circleHoleView.setRatio(f2);
        this.circleHoleView.setWidthAttr(f);
        this.circleHoleView.setHeightAttr(i2);
        RecordService.getInstance().recordEvent(3, "nearFarUI", "maxHoleWidth", String.valueOf(i), "maxHoleHeight", String.valueOf(i2));
        this.circleHoleView.invalidate();
        int faceProgressStartColor = CustomConfigUtil.faceConfig.getFaceProgressStartColor(getActivity(), R.color.dtf_toyger_circle_progress_background);
        int faceProgressEndColor = CustomConfigUtil.faceConfig.getFaceProgressEndColor(getActivity(), ResourceUtil.getResourceID("toyger_circle_progress_foreground"));
        NearFarHoleView nearFarHoleView = this.circleHoleView;
        int iDip2px = DisplayUtil.dip2px(getActivity(), 7.0f);
        if (!TextUtils.isEmpty(UICustomParams.FACE_PROGRESS_COLOR)) {
            faceProgressEndColor = Color.parseColor(UICustomParams.FACE_PROGRESS_COLOR);
        }
        nearFarHoleView.setStokeStyle(iDip2px, faceProgressEndColor, faceProgressStartColor);
    }

    @Override // com.dtf.face.ui.toyger.FaceShowFragment, com.dtf.face.api.IDTFragmentCallBack
    public void onCameraPreviewBegin(int i) {
        FrameLayout cameraContainer;
        if (i != 1 || (cameraContainer = getCameraContainer()) == null) {
            return;
        }
        cameraContainer.setAlpha(1.0f);
    }

    @Override // com.dtf.face.ui.toyger.FaceShowFragment, com.dtf.face.api.IDTFragmentCallBack
    public void onCameraSizeChanged(double d, double d2) {
        if (!this.closeUIUnited) {
            applyUIUnit(d, d2);
            return;
        }
        FrameLayout cameraContainer = getCameraContainer();
        if (cameraContainer != null) {
            ViewGroup.LayoutParams layoutParams = cameraContainer.getLayoutParams();
            layoutParams.width = -1;
            layoutParams.height = -1;
            cameraContainer.setLayoutParams(layoutParams);
        } else {
            RecordService.getInstance().recordEvent(3, "nearFarEx", RecordConst.LOG_ERR_MSG, "cameraContainer is null");
        }
        super.onCameraSizeChanged(d, d2);
        View viewFindViewById = findViewById(R.id.toger_main_scan_frame);
        int i = DisplayUtil.getScreenMetrics(getActivity()).x;
        float fDip2px = DisplayUtil.getScreenMetrics(getActivity()).y - DisplayUtil.dip2px(ToygerConfig.getInstance().getContext(), 112.0f);
        ViewGroup.LayoutParams layoutParams2 = viewFindViewById.getLayoutParams();
        float f = fDip2px / i;
        float f2 = this.nearFarCircleRatio;
        if (f < f2) {
            int i2 = (int) fDip2px;
            layoutParams2.height = i2;
            layoutParams2.width = (int) (i2 / f2);
            viewFindViewById.setLayoutParams(layoutParams2);
        }
        int i3 = layoutParams2.width;
        this.mainScanWidth = i3;
        int i4 = (int) ((i3 / (1.0d * d)) * d2);
        this.mainScanHeight = i4;
        if (i4 > fDip2px) {
            int i5 = (int) fDip2px;
            this.mainScanHeight = i5;
            int i6 = (int) ((i5 / d2) * d);
            this.mainScanWidth = i6;
            layoutParams2.height = i5;
            layoutParams2.width = i6;
            viewFindViewById.setLayoutParams(layoutParams2);
        }
        float fAreaToWidthRation = areaToWidthRation(0.5f);
        this.defaultActionWidthRatio = fAreaToWidthRation;
        this.currentMaskAnimValue = fAreaToWidthRation;
        initCircleHoleView(this.mainScanWidth, this.mainScanHeight);
        initNearFarUI();
        LinearLayout linearLayout = (LinearLayout) findViewById(R.id.toyger_face_eye_loading_page);
        if (linearLayout != null) {
            float heightAttr = this.circleHoleView.getHeightAttr();
            int[] iArr = new int[2];
            this.circleHoleView.getLocationOnScreen(iArr);
            linearLayout.setPadding(linearLayout.getLeft(), Math.max(iArr[1], 0) + ((int) (heightAttr / 2.0f)), linearLayout.getRight(), linearLayout.getPaddingBottom());
        }
        IDTFragment.IDTCallBack iDTCallBack = this.mDTCallBack;
        if (iDTCallBack != null) {
            iDTCallBack.onFaceRegionChange(getFaceRegion(this.mainScanWidth, this.mainScanHeight));
        } else {
            RecordService.getInstance().recordEvent(3, "nearFarEx", RecordConst.LOG_ERR_MSG, "mDTCallBack is null");
        }
    }

    @Override // com.dtf.face.ui.toyger.FaceShowFragment, android.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        this.closeUIUnited = ClientConfigUtil.needCloseUIUnited();
        this.cameraSurfaceViewRate = 0.9d;
        return super.onCreateView(layoutInflater, viewGroup, bundle);
    }

    @Override // com.dtf.face.ui.toyger.FaceShowFragment, com.dtf.face.api.IDTFragmentCallBack
    public void onFaceTipsUpdateFace(String str, String str2, Bundle bundle) {
        TextView livenessMessageView = getLivenessMessageView();
        if (livenessMessageView != null && !TextUtils.isEmpty(str2) && TextUtils.isEmpty(UICustomParams.TOP_TIP_TEXT)) {
            livenessMessageView.setText(str2);
        }
        float f = bundle != null ? bundle.getFloat(ToygerConst.TOYGER_UI_TARGET_FACE_RATIO, 0.0f) : 0.0f;
        if (f > 0.0f) {
            startNearFarAnim(areaToWidthRation(f) + 0.02f);
        } else {
            startNearFarAnim(this.defaultActionWidthRatio);
        }
    }

    public void setCircleWidth(float f) {
        if (this.circleHoleView == null) {
            this.circleHoleView = (NearFarHoleView) findViewById(R.id.toyger_face_circle_hole_view);
        }
        this.circleHoleView.setWidthAttr(f);
        this.circleHoleView.invalidate();
    }

    public void startNearFarAnim(final float f) {
        View viewToygerMainPage = getViewToygerMainPage();
        this.viewToygerMainPage = viewToygerMainPage;
        if (viewToygerMainPage != null && viewToygerMainPage.getVisibility() == 4) {
            this.viewToygerMainPage.setVisibility(0);
        }
        if (this.currentMaskAnimValue == f) {
            return;
        }
        ValueAnimator valueAnimator = this.maskValueAnimator;
        if (valueAnimator == null || !valueAnimator.isRunning()) {
            ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(this.currentMaskAnimValue, f);
            this.maskValueAnimator = valueAnimatorOfFloat;
            valueAnimatorOfFloat.setDuration(this.nearFarAnimDuration);
            this.maskValueAnimator.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.dtf.face.ui.toyger.NearFarFaceShowFragment.1
                @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                public void onAnimationUpdate(ValueAnimator valueAnimator2) {
                    float fFloatValue = ((Float) valueAnimator2.getAnimatedValue()).floatValue();
                    NearFarFaceShowFragment.this.setCircleWidth(fFloatValue * r0.maxHoleWidth);
                }
            });
            this.maskValueAnimator.start();
            this.maskValueAnimator.addListener(new Animator.AnimatorListener() { // from class: com.dtf.face.ui.toyger.NearFarFaceShowFragment.2
                @Override // android.animation.Animator.AnimatorListener
                public void onAnimationCancel(Animator animator) {
                }

                @Override // android.animation.Animator.AnimatorListener
                public void onAnimationEnd(Animator animator) {
                    NearFarFaceShowFragment.this.currentMaskAnimValue = f;
                    NearFarFaceShowFragment nearFarFaceShowFragment = NearFarFaceShowFragment.this;
                    IDTFragment.IDTCallBack iDTCallBack = nearFarFaceShowFragment.mDTCallBack;
                    if (iDTCallBack != null) {
                        iDTCallBack.onFaceRegionChange(nearFarFaceShowFragment.getFaceRegion(nearFarFaceShowFragment.mainScanWidth, NearFarFaceShowFragment.this.mainScanHeight));
                    }
                    RecordService.getInstance().recordEvent(2, "nearFarAnimEnd", "currentMaskAnimValue", String.valueOf(NearFarFaceShowFragment.this.currentMaskAnimValue));
                }

                @Override // android.animation.Animator.AnimatorListener
                public void onAnimationRepeat(Animator animator) {
                }

                @Override // android.animation.Animator.AnimatorListener
                public void onAnimationStart(Animator animator) {
                    RecordService.getInstance().recordEvent(2, "nearFarAnimStart", "currentMaskAnimValue", String.valueOf(NearFarFaceShowFragment.this.currentMaskAnimValue), "endValue", String.valueOf(f));
                }
            });
        }
    }

    @Override // com.dtf.face.ui.toyger.FaceShowFragment
    public void startWaveLoading() {
        DtfWaveView waveView = getWaveView();
        if (waveView == null || this.circleHoleView == null) {
            return;
        }
        waveView.setShapeType(DtfWaveView.ShapeType.OVAL);
        waveView.setWaveColor(this.waveColorBehind, this.waveColorFront);
        if (waveView.getVisibility() == 4) {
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
    }
}
