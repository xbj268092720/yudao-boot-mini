package com.dtf.face.ui.toyger;

import android.graphics.Bitmap;
import android.media.SoundPool;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.dtf.face.ToygerConfig;
import com.dtf.face.api.IDTFragment;
import com.dtf.face.camera.utils.DisplayUtil;
import com.dtf.face.log.RecordService;
import com.dtf.face.ui.widget.iOSLoadingView;
import com.dtf.face.utils.CustomConfigUtil;
import com.dtf.face.utils.MultiLangUtils;
import com.dtf.face.utils.ResourceUtil;
import com.dtf.face.verify.R;
import faceverify.w;

/* loaded from: classes.dex */
public class FaceShowElderlyFragment extends FaceShowFragment {
    public static final String AUDIO_ASSTES_PATH = "dtf/audio/";
    public static final String AUDIO_FORM = ".mp3";
    public static final String DOWNLOAD_AUDIO_PATH = "dtf/face-audio/";
    public static final String MD5_KEY_PREFIX = "sig";
    private boolean isAudioOpen = true;
    private ImageView ivAudio;

    public View getCommonTip() {
        return findViewById(R.id.face_common_tips);
    }

    public View getExitButton() {
        return findViewById(R.id.btn_exit);
    }

    @Override // com.dtf.face.ui.toyger.FaceShowFragment
    public int getLayoutID() {
        return R.layout.dtf_activity_toyger_suitable;
    }

    public void initExitButton() {
        View exitButton = getExitButton();
        if (exitButton != null) {
            exitButton.setOnClickListener(new View.OnClickListener() { // from class: com.dtf.face.ui.toyger.FaceShowElderlyFragment.2
                @Override // android.view.View.OnClickListener
                public void onClick(View view) {
                    IDTFragment.ICloseCallBack iCloseCallBack = FaceShowElderlyFragment.this.mCloseCallBack;
                    if (iCloseCallBack != null) {
                        iCloseCallBack.onClose();
                    }
                }
            });
        }
    }

    @Override // com.dtf.face.ui.toyger.FaceShowFragment
    public void initView() {
        super.initView();
        w.a();
        this.cameraSurfaceViewRate = 0.7400000095367432d;
        initExitButton();
        ImageView imageView = (ImageView) findViewById(R.id.iv_toyger_audio_icon);
        this.ivAudio = imageView;
        if (imageView != null) {
            Bitmap audioOnBitmap = CustomConfigUtil.getAudioOnBitmap();
            if (audioOnBitmap == null) {
                this.ivAudio.setImageResource(ResourceUtil.getResourceID("dtf_audio_on"));
            } else {
                this.ivAudio.setImageBitmap(audioOnBitmap);
            }
        }
        findViewById(R.id.btn_toyger_audio).setOnClickListener(new View.OnClickListener() { // from class: com.dtf.face.ui.toyger.FaceShowElderlyFragment.1
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                FaceShowElderlyFragment faceShowElderlyFragment = FaceShowElderlyFragment.this;
                if (faceShowElderlyFragment.mDTCallBack != null) {
                    faceShowElderlyFragment.isAudioOpen = !faceShowElderlyFragment.isAudioOpen;
                    FaceShowElderlyFragment faceShowElderlyFragment2 = FaceShowElderlyFragment.this;
                    faceShowElderlyFragment2.mDTCallBack.onElderAudioSwitch(faceShowElderlyFragment2.isAudioOpen);
                }
                if (FaceShowElderlyFragment.this.ivAudio != null) {
                    if (FaceShowElderlyFragment.this.isAudioOpen) {
                        Bitmap audioOnBitmap2 = CustomConfigUtil.getAudioOnBitmap();
                        if (audioOnBitmap2 == null) {
                            FaceShowElderlyFragment.this.ivAudio.setImageResource(ResourceUtil.getResourceID("dtf_audio_on"));
                        } else {
                            FaceShowElderlyFragment.this.ivAudio.setImageBitmap(audioOnBitmap2);
                        }
                    } else {
                        Bitmap audioOffBitmap = CustomConfigUtil.getAudioOffBitmap();
                        if (audioOffBitmap == null) {
                            FaceShowElderlyFragment.this.ivAudio.setImageDrawable(FaceShowElderlyFragment.this.getResources().getDrawable(R.mipmap.dtf_audio_off));
                        } else {
                            FaceShowElderlyFragment.this.ivAudio.setImageBitmap(audioOffBitmap);
                        }
                    }
                    if (FaceShowElderlyFragment.this.isAudioOpen) {
                        return;
                    }
                    w.b();
                }
            }
        });
        iOSLoadingView iosloadingview = (iOSLoadingView) findViewById(R.id.loading_view);
        if (iosloadingview != null) {
            LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) iosloadingview.getLayoutParams();
            layoutParams.setMargins(layoutParams.getMarginStart(), DisplayUtil.dip2px(iosloadingview.getContext(), 41.0f), layoutParams.getMarginEnd(), 0);
        }
        TextView textView = (TextView) findViewById(R.id.txt_exit);
        if (textView != null) {
            textView.setText(MultiLangUtils.getFaceLanguageValue(ToygerConfig.getInstance().getContext(), "suitableExit", R.string.dtf_face_suitable_exit));
            textView.setTextColor(CustomConfigUtil.faceConfig.getSuitableExitTxtColor(ToygerConfig.getInstance().getContext(), R.color.dtf_toyger_circle_background));
            textView.setBackgroundColor(CustomConfigUtil.faceConfig.getSuitableExitBtnColor(ToygerConfig.getInstance().getContext(), ResourceUtil.getResourceID("toyger_circle_progress_foreground")));
            DisplayUtil.setViewRoundedCorner(textView, 4);
        }
        RecordService.getInstance().recordEvent(2, "suitable", new String[0]);
    }

    @Override // android.app.Fragment
    public void onDestroy() {
        super.onDestroy();
        SoundPool soundPool = w.a;
        if (soundPool != null) {
            soundPool.release();
        }
    }

    @Override // com.dtf.face.ui.toyger.FaceShowFragment
    public void onLandUIInit(double d, double d2) {
        super.onLandUIInit(d, d2);
        TextView livenessMessageView = getLivenessMessageView();
        if (livenessMessageView != null) {
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) livenessMessageView.getLayoutParams();
            layoutParams.setMargins(layoutParams.getMarginStart(), DisplayUtil.dip2px(livenessMessageView.getContext(), 30.0f), layoutParams.getMarginEnd(), 0);
            livenessMessageView.setLayoutParams(layoutParams);
        }
        View exitButton = getExitButton();
        if (exitButton != null) {
            exitButton.setVisibility(8);
        }
    }

    @Override // android.app.Fragment
    public void onPause() {
        super.onPause();
        w.b();
    }

    @Override // android.app.Fragment
    public void onStart() {
        super.onStart();
        IDTFragment.IDTCallBack iDTCallBack = this.mDTCallBack;
        if (iDTCallBack != null) {
            iDTCallBack.onElderAudioSwitch(this.isAudioOpen);
        }
    }

    @Override // com.dtf.face.ui.toyger.FaceShowFragment
    public void startFaceUploadProcess() {
        super.startFaceUploadProcess();
        View exitButton = getExitButton();
        if (exitButton != null) {
            exitButton.setEnabled(false);
        }
    }
}
