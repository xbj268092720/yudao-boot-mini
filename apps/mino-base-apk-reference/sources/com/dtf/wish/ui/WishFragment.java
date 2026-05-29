package com.dtf.wish.ui;

import android.animation.ValueAnimator;
import android.app.Activity;
import android.text.Html;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.dtf.face.ToygerConfig;
import com.dtf.face.camera.utils.DisplayUtil;
import com.dtf.face.ui.overlay.CommAlertOverlay;
import com.dtf.face.ui.toyger.FaceShowFragment;
import com.dtf.wish.R;
import com.dtf.wish.api.IDTWishFragment;
import com.dtf.wish.widget.RecordingProgress;
import com.dtf.wish.widget.VoiceView;
import com.dtf.wish.widget.WishRecordView;
import com.dtf.wish.widget.WishStepLayout;
import java.util.ArrayList;
import java.util.List;
import wishverify.c0;
import wishverify.d0;
import wishverify.e0;
import wishverify.i;

/* loaded from: classes.dex */
public class WishFragment extends FaceShowFragment implements IDTWishFragment {
    public IDTWishFragment.Item currentItem;
    public int currentWishIndex;
    public List<IDTWishFragment.Item> currentWishItems;
    public IDTWishFragment.WishMode currentWishMode;
    public TextView mReadCode;
    public TextView mReadText;
    public WishRecordView mRecordingBtn;
    public RecordingProgress mRecordingProgress;
    public TextView mTopTitle;
    public LinearLayout mVoiceRegisterLayout;
    public TextView mWishTipTitle;
    public TextView mWishTipsText;
    public WishStepLayout stepView;
    public WishRecordView.a touchListener = new WishRecordView.a() { // from class: com.dtf.wish.ui.WishFragment.1
        @Override // com.dtf.wish.widget.WishRecordView.a
        public void onEndRecord() {
            if (WishFragment.this.wishCallBack.endRecordWish()) {
                WishFragment.this.changeUIToWait();
            }
        }

        @Override // com.dtf.wish.widget.WishRecordView.a
        public void onStartRecord() {
            if (!WishFragment.this.hasShowMessageBox() && WishFragment.this.wishCallBack.startRecordWish()) {
                WishFragment.this.changeUIToRecord();
            }
        }
    };
    public TextView voiceTipsView;
    public VoiceView voiceView;
    public IDTWishFragment.IWishCallBack wishCallBack;
    public List<IDTWishFragment.Wish> wishes;

    public void changeUIToRecord() {
        String resString = getResString(R.string.dtf_wish_recording);
        this.mWishTipTitle.setText(resString);
        this.mRecordingBtn.setText(resString);
        this.voiceView.setVisibility(0);
        VoiceView voiceView = this.voiceView;
        if (!voiceView.p) {
            voiceView.p = true;
            c0 c0Var = voiceView.q;
            if (c0Var == c0.UP_DOWN) {
                voiceView.l.setDuration(voiceView.g);
                voiceView.l.setRepeatMode(1);
                voiceView.l.setRepeatCount(-1);
                voiceView.l.addUpdateListener(new d0(voiceView));
                voiceView.l.start();
            } else if (c0Var == c0.LEFT_RIGHT) {
                e0 e0Var = new e0(voiceView);
                voiceView.o = e0Var;
                voiceView.n.post(e0Var);
            }
        }
        this.voiceTipsView.setText(R.string.dtf_wish_voice_record_tips);
        this.wishCallBack.startRecordWish();
    }

    public void changeUIToWait() {
        this.voiceTipsView.setText(R.string.dtf_wish_voice_quiet_tips);
        this.mRecordingBtn.setText(getResString(R.string.dtf_wish_hold_record));
        VoiceView voiceView = this.voiceView;
        voiceView.p = false;
        Runnable runnable = voiceView.o;
        if (runnable != null) {
            voiceView.n.removeCallbacks(runnable);
        }
        voiceView.l.cancel();
        this.voiceView.setVisibility(8);
        this.mWishTipTitle.setText(getResString(R.string.dtf_wish_record_tips));
    }

    @Override // com.dtf.face.ui.toyger.FaceShowFragment
    public int getLayoutID() {
        return R.layout.dtf_layout_wish;
    }

    public String getResString(int i) {
        return this.mRootView.getContext().getString(i);
    }

    @Override // com.dtf.face.ui.toyger.FaceShowFragment
    public void initView() {
        super.initView();
        this.mTopTitle = (TextView) findViewById(R.id.top_bar_title);
        this.mWishTipTitle = (TextView) findViewById(R.id.wish_tip_title);
        this.mWishTipsText = (TextView) findViewById(R.id.wish_tip_text_view);
        this.mReadText = (TextView) findViewById(R.id.read_text);
        this.voiceView = (VoiceView) findViewById(R.id.voice_view);
        this.voiceTipsView = (TextView) findViewById(R.id.voice_tips_view);
        VoiceView voiceView = this.voiceView;
        voiceView.a(18);
        voiceView.a(12);
        voiceView.a(4);
        voiceView.a(4);
        voiceView.a(18);
        voiceView.a(30);
        voiceView.a(40);
        voiceView.a(30);
        voiceView.a(18);
        voiceView.a(4);
        voiceView.a(4);
        voiceView.a(12);
        voiceView.a(18);
        WishRecordView wishRecordView = (WishRecordView) findViewById(R.id.recording_btn);
        this.mRecordingBtn = wishRecordView;
        wishRecordView.setRecordCallBack(this.touchListener);
        this.mRecordingProgress = (RecordingProgress) findViewById(R.id.recording_progress);
        this.stepView = (WishStepLayout) findViewById(R.id.step_view);
        ValueAnimator valueAnimator = this.mRecordingProgress.b;
        if (valueAnimator != null) {
            valueAnimator.start();
        }
        this.mVoiceRegisterLayout = (LinearLayout) findViewById(R.id.voice_register_layout);
        this.mReadCode = (TextView) findViewById(R.id.read_code);
        if (getActivity() != null) {
            ((CommAlertOverlay) findViewById(R.id.message_box_overlay)).updateStyle(20, 18, 20, 20);
        }
    }

    @Override // com.dtf.face.ui.toyger.FaceShowFragment, com.dtf.face.api.IDTFragmentCallBack
    public void onCameraSizeChanged(double d, double d2) {
        View viewFindViewById;
        super.onCameraSizeChanged(d, d2);
        View viewFindViewById2 = findViewById(R.id.toyger_face_circle_hole_view);
        if (viewFindViewById2 == null || (viewFindViewById = findViewById(R.id.wish_tip_container)) == null) {
            return;
        }
        ((FrameLayout.LayoutParams) viewFindViewById.getLayoutParams()).topMargin = (viewFindViewById2.getWidth() > viewFindViewById2.getHeight() ? viewFindViewById2.getHeight() : viewFindViewById2.getWidth()) + DisplayUtil.dip2px(viewFindViewById.getContext(), 15.0f);
    }

    @Override // android.app.Fragment
    public void onDestroy() {
        ValueAnimator valueAnimator;
        super.onDestroy();
        RecordingProgress recordingProgress = this.mRecordingProgress;
        if (recordingProgress == null || (valueAnimator = recordingProgress.b) == null) {
            return;
        }
        valueAnimator.cancel();
    }

    @Override // com.dtf.face.ui.toyger.FaceShowFragment, com.dtf.face.api.IDTUICallBack
    public void onRetry(int i) {
        super.onRetry(i);
    }

    @Override // com.dtf.face.ui.toyger.FaceShowFragment, com.dtf.face.api.IDTUICallBack
    public void onTimeChanged(int i, int i2) {
        updateWishItemTimeTips(i - 1, true);
    }

    @Override // com.dtf.face.ui.toyger.FaceShowFragment, com.dtf.face.api.IDTFragment
    public void onUILoadSuccess() {
        super.onUILoadSuccess();
    }

    @Override // com.dtf.face.ui.toyger.FaceShowFragment, com.dtf.face.api.IDTUICallBack
    public void onVerifyBegin() {
        super.onVerifyBegin();
        RecordingProgress recordingProgress = this.mRecordingProgress;
        if (recordingProgress != null) {
            recordingProgress.setVisibility(4);
            ValueAnimator valueAnimator = this.mRecordingProgress.b;
            if (valueAnimator != null) {
                valueAnimator.cancel();
            }
        }
    }

    @Override // com.dtf.face.ui.toyger.FaceShowFragment, com.dtf.face.api.IDTUICallBack
    public void onVerifyEnd() {
        super.onVerifyEnd();
    }

    @Override // com.dtf.wish.api.IDTWishFragment
    public void onWishContentUpdate(IDTWishFragment.WishContent wishContent) {
        this.wishes = wishContent.getWishes();
    }

    @Override // com.dtf.wish.api.IDTWishFragment
    public void onWishItemCompleted(int i) {
        if (i < this.currentWishItems.size()) {
            this.stepView.a();
        }
    }

    @Override // com.dtf.wish.api.IDTWishFragment
    public void onWishItemReset() {
        IDTWishFragment.Item item = this.currentItem;
        if (item != null) {
            updateWishItem(item);
        }
        changeUIToWait();
    }

    @Override // com.dtf.wish.api.IDTWishFragment
    public void onWishItemVerify(int i) {
        if (i < 0 || this.currentWishItems.get(i) == null) {
            return;
        }
        IDTWishFragment.Item item = this.currentWishItems.get(i);
        this.currentItem = item;
        updateWishItem(item);
    }

    @Override // com.dtf.wish.api.IDTWishFragment
    public void onWishStatusDisable() {
        this.mRecordingBtn.setEnabled(false);
    }

    @Override // com.dtf.wish.api.IDTWishFragment
    public void onWishStatusEnable() {
        this.mRecordingBtn.setEnabled(true);
    }

    @Override // com.dtf.wish.api.IDTWishFragment
    public void onWishVerify(int i) {
        String string;
        int i2;
        int i3;
        if (i >= 0) {
            this.currentWishIndex = i;
            IDTWishFragment.Wish wish = this.wishes.get(i);
            if (wish != null) {
                this.currentWishMode = wish.getWishMode();
                this.mTopTitle.setText(wish.getWishTitle());
                this.currentWishItems = wish.getContent();
                ArrayList arrayList = new ArrayList();
                for (int i4 = 0; i4 < this.currentWishItems.size(); i4++) {
                    IDTWishFragment.Item item = this.currentWishItems.get(i4);
                    if (i4 == 0) {
                        this.currentItem = item;
                        ToygerConfig.getInstance().setMultifactorCurrent(String.valueOf(1));
                    }
                    StringBuilder sb = new StringBuilder();
                    Activity activity = getActivity();
                    IDTWishFragment.WishMode wishMode = this.currentWishMode;
                    String string2 = "";
                    if (activity == null) {
                        string = "";
                    } else {
                        int iOrdinal = wishMode.ordinal();
                        if (iOrdinal == 0) {
                            i3 = R.string.dtf_wish_follow_mode_tips;
                        } else if (iOrdinal != 1) {
                            if (iOrdinal == 2 || iOrdinal == 3) {
                                i3 = R.string.dtf_wish_code_mode_tips;
                            }
                            string = "";
                        } else {
                            i3 = R.string.dtf_wish_qa_mode_tips;
                        }
                        string = activity.getString(i3);
                    }
                    StringBuilder sbAppend = sb.append(string);
                    Activity activity2 = getActivity();
                    if (activity2 != null) {
                        if (i4 == 0) {
                            i2 = R.string.dtf_wish_step_num_one_text;
                        } else if (i4 == 1) {
                            i2 = R.string.dtf_wish_step_num_two_text;
                        } else if (i4 == 2) {
                            i2 = R.string.dtf_wish_step_num_three_text;
                        }
                        string2 = activity2.getString(i2);
                    }
                    arrayList.add(sbAppend.append(string2).toString());
                }
                this.stepView.setStepTitles(arrayList);
                IDTWishFragment.Item item2 = this.currentItem;
                if (item2 != null) {
                    updateWishItem(item2);
                }
            }
        }
    }

    @Override // com.dtf.wish.api.IDTWishFragment
    public void setWishTriggerCallBack(IDTWishFragment.IWishCallBack iWishCallBack) {
        this.wishCallBack = iWishCallBack;
    }

    public void updateWishItem(IDTWishFragment.Item item) {
        TextView textView;
        if (item != null) {
            updateWishItemTimeTips(item.getTime(), false);
            String question = item.getQuestion();
            String answerType = item.getAnswerType();
            if (answerType != null) {
                String strA = i.a(answerType);
                if (question.contains(answerType)) {
                    this.mReadText.setText(Html.fromHtml(question.replace(answerType, strA)));
                    return;
                }
            }
            if (IDTWishFragment.WishMode.REGISTER_MODE == this.currentWishMode) {
                this.mVoiceRegisterLayout.setVisibility(0);
                this.mReadText.setVisibility(8);
                textView = this.mReadCode;
            } else {
                this.mVoiceRegisterLayout.setVisibility(8);
                this.mReadText.setVisibility(0);
                textView = this.mReadText;
            }
            textView.setText(question);
            this.mWishTipTitle.setText(getResString(R.string.dtf_wish_record_tips));
        }
    }

    public void updateWishItemTimeTips(int i, boolean z) {
        String strReplace = this.currentItem.getAnswerTitle().replace("%时间%", z ? i.a(Integer.toString(i)) : String.valueOf(i));
        if (this.currentItem.getAnswerType() != null) {
            String answerType = this.currentItem.getAnswerType();
            strReplace = strReplace.replace(answerType, i.a(answerType));
        }
        this.mWishTipsText.setText(Html.fromHtml(strReplace));
    }

    @Override // com.dtf.face.ui.toyger.FaceShowFragment
    public int wishUiFix(int i, int i2) {
        return ((float) (i2 / i)) < 1.8f ? (int) (i2 / 1.8f) : i;
    }
}
