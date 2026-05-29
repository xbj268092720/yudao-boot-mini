package com.dtf.face.ocr.ui.widget;

import android.content.Context;
import android.graphics.Bitmap;
import android.util.AttributeSet;
import android.util.Log;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import com.dtf.face.api.IDTUIListener;
import com.dtf.face.log.RecordConst;
import com.dtf.face.log.RecordService;
import com.dtf.face.ocr.OCRCustomConfigUtil;
import com.dtf.face.ocr.R;
import com.dtf.face.ocr.api.IDTOCRContentFragment;
import com.dtf.face.ocr.verify.DTFOcrFacade;
import com.dtf.face.verify.IOcrResultCallback;
import ocrverify.k;

/* loaded from: classes.dex */
public class OCRTitleView extends k implements IDTOCRContentFragment.ITitleView {
    public View.OnClickListener b;

    public class a implements View.OnClickListener {
        public a() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            View.OnClickListener onClickListener = OCRTitleView.this.b;
            if (onClickListener != null) {
                onClickListener.onClick(null);
            }
        }
    }

    public OCRTitleView(Context context, AttributeSet attributeSet) {
        Bitmap oCRInfoExitIcon;
        super(context, attributeSet);
        FrameLayout frameLayout = (FrameLayout) findViewById(R.id.ocr_comm_back_button);
        frameLayout.setOnClickListener(new a());
        try {
            View viewFindViewById = findViewById(R.id.ocr_comm_back_icon);
            IOcrResultCallback iOcrResultCallback = DTFOcrFacade.ocrListener;
            IDTUIListener uiCustomListener = iOcrResultCallback != null ? iOcrResultCallback.getUiCustomListener() : null;
            if (uiCustomListener != null) {
                if (!uiCustomListener.onIsPageScanCloseImageLeft()) {
                    FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) frameLayout.getLayoutParams();
                    layoutParams.gravity = 5;
                    frameLayout.setLayoutParams(layoutParams);
                }
                int iOnPageScanCloseImage = uiCustomListener.onPageScanCloseImage();
                if (viewFindViewById != null && iOnPageScanCloseImage > 0) {
                    if (viewFindViewById instanceof ImageView) {
                        ((ImageView) viewFindViewById).setImageResource(iOnPageScanCloseImage);
                    } else {
                        viewFindViewById.setBackgroundResource(iOnPageScanCloseImage);
                    }
                }
            }
            if (viewFindViewById == null || (oCRInfoExitIcon = OCRCustomConfigUtil.getOCRInfoExitIcon()) == null || !(viewFindViewById instanceof ImageView)) {
                return;
            }
            ((ImageView) viewFindViewById).setImageBitmap(oCRInfoExitIcon);
        } catch (Exception e) {
            RecordService.getInstance().recordEvent(4, "ocrTitleInitEx", RecordConst.LOG_ERR_MSG, Log.getStackTraceString(e));
        }
    }

    @Override // ocrverify.k
    public int getLayoutID() {
        return R.layout.dtf_ocr_section_layout_action_bar;
    }

    @Override // android.view.View, com.dtf.face.ocr.api.IDTOCRContentFragment.ITitleView
    public void setOnClickListener(View.OnClickListener onClickListener) {
        this.b = onClickListener;
    }
}
