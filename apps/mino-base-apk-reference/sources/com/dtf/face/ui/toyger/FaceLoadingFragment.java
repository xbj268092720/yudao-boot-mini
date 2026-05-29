package com.dtf.face.ui.toyger;

import android.app.Fragment;
import android.content.Context;
import android.graphics.Bitmap;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.FrameLayout;
import android.widget.ImageView;
import com.dtf.face.ToygerConfig;
import com.dtf.face.api.IDTFragment;
import com.dtf.face.api.IDTLoadingFragment;
import com.dtf.face.api.IDTUIListener;
import com.dtf.face.baseverify.R;
import com.dtf.face.camera.utils.DisplayUtil;
import com.dtf.face.log.RecordService;
import com.dtf.face.ui.overlay.CommAlertOverlay;
import com.dtf.face.ui.widget.iOSLoadingView;
import com.dtf.face.utils.CustomConfigUtil;

/* loaded from: classes.dex */
public class FaceLoadingFragment extends Fragment implements IDTLoadingFragment {
    private ImageView ivTitleBack;
    private ImageView ivTitleClose;
    private iOSLoadingView loadingView;
    private CommAlertOverlay mCommAlertOverlay;
    private View mRootView;
    private FrameLayout mWebviewContainer;

    public <T extends View> T findViewById(int i) {
        View view = this.mRootView;
        if (view != null) {
            return (T) view.findViewById(i);
        }
        return null;
    }

    @Override // com.dtf.face.api.IDTLoadingFragment
    public FrameLayout getAuthorizationViewContainer() {
        if (this.mWebviewContainer == null) {
            this.mWebviewContainer = (FrameLayout) findViewById(R.id.fl_webview_container);
        }
        return this.mWebviewContainer;
    }

    public int getLayoutID() {
        return R.layout.dtf_fragment_face_loading;
    }

    public View getLoadingView() {
        if (this.loadingView == null) {
            this.loadingView = (iOSLoadingView) findViewById(R.id.iOSLoadingView);
        }
        return this.loadingView;
    }

    public View getMessageBox() {
        if (this.mCommAlertOverlay == null) {
            this.mCommAlertOverlay = (CommAlertOverlay) findViewById(R.id.message_box_overlay);
        }
        return this.mCommAlertOverlay;
    }

    @Override // com.dtf.face.api.IDTLoadingFragment
    public void hideAuthorizationView() {
        FrameLayout authorizationViewContainer = getAuthorizationViewContainer();
        if (authorizationViewContainer != null) {
            authorizationViewContainer.setVisibility(4);
        }
    }

    @Override // com.dtf.face.api.IDTLoadingFragment
    public void hideLoadingView() {
        View loadingView = getLoadingView();
        if (loadingView != null) {
            loadingView.setVisibility(4);
        }
        ImageView imageView = (ImageView) findViewById(R.id.title_close);
        this.ivTitleClose = imageView;
        if (imageView != null) {
            imageView.setVisibility(0);
        }
    }

    @Override // com.dtf.face.api.IDTLoadingFragment
    public void initTitleBar(boolean z) {
        if (z) {
            DisplayUtil.setViewLeft(false, this.ivTitleClose);
        }
        DisplayUtil.setVisibility(z ? 0 : 4, findViewById(R.id.title_back), findViewById(R.id.bar_title));
        DisplayUtil.setVisibility(0, this.ivTitleClose);
    }

    @Override // android.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        View view = this.mRootView;
        if (view == null) {
            try {
                this.mRootView = layoutInflater.inflate(getLayoutID(), viewGroup, false);
            } catch (Throwable th) {
                RecordService.getInstance().recordException(th);
            }
        } else {
            ViewParent parent = view.getParent();
            if (parent instanceof ViewGroup) {
                ((ViewGroup) parent).removeView(this.mRootView);
            }
        }
        return this.mRootView;
    }

    @Override // com.dtf.face.api.IDTLoadingFragment
    public void onUILoadSuccess() {
        Bitmap guideTitleBackBitmap;
        ImageView imageView = (ImageView) findViewById(R.id.title_back);
        this.ivTitleBack = imageView;
        if (imageView != null && (guideTitleBackBitmap = CustomConfigUtil.getGuideTitleBackBitmap()) != null) {
            this.ivTitleBack.setImageBitmap(guideTitleBackBitmap);
        }
        ImageView imageView2 = (ImageView) findViewById(R.id.title_close);
        this.ivTitleClose = imageView2;
        if (imageView2 != null) {
            Bitmap guideTitleCloseBitmap = CustomConfigUtil.getGuideTitleCloseBitmap();
            if (guideTitleCloseBitmap != null) {
                this.ivTitleClose.setImageBitmap(guideTitleCloseBitmap);
            }
            if (CustomConfigUtil.guideConfig.needTransparentLoading(ToygerConfig.getInstance().getContext())) {
                return;
            }
            this.ivTitleClose.setVisibility(0);
        }
    }

    public void resetExitPosition(boolean z) {
        IDTUIListener uiCustomListener = ToygerConfig.getInstance().getUiCustomListener();
        if (uiCustomListener == null) {
            DisplayUtil.setViewLeft(true, this.ivTitleClose);
            return;
        }
        if (uiCustomListener.onIsPageScanCloseImageLeft() && z) {
            this.ivTitleClose.setVisibility(4);
        }
        DisplayUtil.setViewLeft(uiCustomListener.onIsPageScanCloseImageLeft(), this.ivTitleClose);
    }

    @Override // com.dtf.face.api.IDTLoadingFragment
    public void setCloseCallBack(final IDTFragment.ICloseCallBack iCloseCallBack) {
        int statusBarHeight = DisplayUtil.getStatusBarHeight(ToygerConfig.getInstance().getContext());
        View viewFindViewById = findViewById(R.id.loading_title_bar);
        int i = statusBarHeight - 6;
        if (i > 0 && viewFindViewById != null) {
            viewFindViewById.setPadding(0, DisplayUtil.dip2px(ToygerConfig.getInstance().getContext(), i), 0, 0);
            View viewFindViewById2 = findViewById(R.id.fl_webview_container);
            if (viewFindViewById2 != null) {
                FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) viewFindViewById2.getLayoutParams();
                layoutParams.topMargin = DisplayUtil.dip2px(ToygerConfig.getInstance().getContext(), statusBarHeight + 40);
                viewFindViewById2.setLayoutParams(layoutParams);
            }
        }
        ImageView imageView = (ImageView) findViewById(R.id.title_back);
        this.ivTitleBack = imageView;
        if (imageView != null) {
            imageView.setOnClickListener(new View.OnClickListener() { // from class: com.dtf.face.ui.toyger.FaceLoadingFragment.2
                @Override // android.view.View.OnClickListener
                public void onClick(View view) {
                    iCloseCallBack.onBack();
                    FaceLoadingFragment.this.resetExitPosition(true);
                }
            });
            Bitmap guideTitleBackBitmap = CustomConfigUtil.getGuideTitleBackBitmap();
            if (guideTitleBackBitmap != null) {
                this.ivTitleBack.setImageBitmap(guideTitleBackBitmap);
            }
        }
        ImageView imageView2 = (ImageView) findViewById(R.id.title_close);
        this.ivTitleClose = imageView2;
        if (imageView2 != null) {
            imageView2.setOnClickListener(new View.OnClickListener() { // from class: com.dtf.face.ui.toyger.FaceLoadingFragment.3
                @Override // android.view.View.OnClickListener
                public void onClick(View view) {
                    iCloseCallBack.onClose();
                }
            });
            Bitmap guideTitleCloseBitmap = CustomConfigUtil.getGuideTitleCloseBitmap();
            if (guideTitleCloseBitmap != null) {
                this.ivTitleClose.setImageBitmap(guideTitleCloseBitmap);
            }
            resetExitPosition(false);
        }
    }

    @Override // com.dtf.face.api.IDTLoadingFragment
    public void showAuthorizationView() {
        Context context;
        FrameLayout authorizationViewContainer = getAuthorizationViewContainer();
        if (authorizationViewContainer != null) {
            authorizationViewContainer.setVisibility(0);
        }
        FrameLayout frameLayout = (FrameLayout) findViewById(R.id.loading_container);
        if (frameLayout == null || (context = ToygerConfig.getInstance().getContext()) == null) {
            return;
        }
        frameLayout.setBackgroundColor(context.getResources().getColor(android.R.color.white));
    }

    @Override // com.dtf.face.api.IDTLoadingFragment
    public void showLoadingView() {
        View loadingView = getLoadingView();
        if (loadingView != null) {
            loadingView.setVisibility(0);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x006a  */
    /* JADX WARN: Removed duplicated region for block: B:26:? A[RETURN, SYNTHETIC] */
    @Override // com.dtf.face.api.IDTLoadingFragment
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void showMessageBox(String str, String str2, String str3, String str4, String str5, final IDTLoadingFragment.IMessageBoxCB iMessageBoxCB) {
        showLoadingView();
        CommAlertOverlay commAlertOverlay = (CommAlertOverlay) findViewById(R.id.message_box_overlay);
        int i = R.color.dtf_dialog_confirm_color;
        int i2 = R.color.dtf_dialog_cancel_color;
        if (ToygerConfig.getInstance().isElemUI()) {
            int i3 = R.color.dtf_guide_permission_toast_bg;
            int i4 = R.color.dtf_dialog_msg_color;
            try {
                CommAlertOverlay commAlertOverlay2 = (CommAlertOverlay) Class.forName("com.dtf.elemeverify.ui.overlay.ElemeAlertOverlay").getDeclaredConstructor(Context.class, AttributeSet.class).newInstance(ToygerConfig.getInstance().getContext(), null);
                try {
                    ((FrameLayout) findViewById(R.id.loading_container)).addView(commAlertOverlay2);
                    i = i3;
                    i2 = i4;
                    commAlertOverlay = commAlertOverlay2;
                } catch (Throwable th) {
                    th = th;
                    commAlertOverlay = commAlertOverlay2;
                    RecordService.getInstance().recordException(th);
                    i = i3;
                    i2 = i4;
                    if (commAlertOverlay == null) {
                    }
                }
            } catch (Throwable th2) {
                th = th2;
            }
        }
        if (commAlertOverlay == null) {
            commAlertOverlay.setTitleText(str);
            commAlertOverlay.setMessageText(str2);
            if (TextUtils.isEmpty(str4)) {
                commAlertOverlay.setButtonType(false);
            } else {
                commAlertOverlay.setButtonType(true);
                commAlertOverlay.setCancelText(str4);
            }
            if (!TextUtils.isEmpty(str3)) {
                commAlertOverlay.setConfirmText(str3);
            }
            CustomConfigUtil.applyDialogConfig(commAlertOverlay, CustomConfigUtil.getGuideDialogConfig(commAlertOverlay.getContext(), str5, i, i2));
            commAlertOverlay.setVisibility(0);
            commAlertOverlay.setCommAlertOverlayListener(new CommAlertOverlay.CommAlertOverlayListener() { // from class: com.dtf.face.ui.toyger.FaceLoadingFragment.1
                @Override // com.dtf.face.ui.overlay.CommAlertOverlay.CommAlertOverlayListener
                public void onCancel() {
                    IDTLoadingFragment.IMessageBoxCB iMessageBoxCB2 = iMessageBoxCB;
                    if (iMessageBoxCB2 != null) {
                        iMessageBoxCB2.onCancel();
                    }
                }

                @Override // com.dtf.face.ui.overlay.CommAlertOverlay.CommAlertOverlayListener
                public void onConfirm() {
                    IDTLoadingFragment.IMessageBoxCB iMessageBoxCB2 = iMessageBoxCB;
                    if (iMessageBoxCB2 != null) {
                        iMessageBoxCB2.onOK();
                    }
                }
            });
        }
    }
}
