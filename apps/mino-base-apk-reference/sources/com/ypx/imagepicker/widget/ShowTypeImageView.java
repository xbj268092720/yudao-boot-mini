package com.ypx.imagepicker.widget;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.RectF;
import android.graphics.Typeface;
import android.graphics.drawable.BitmapDrawable;
import android.util.AttributeSet;
import android.util.DisplayMetrics;
import android.util.TypedValue;
import android.view.WindowManager;
import android.widget.ImageView;
import com.ypx.imagepicker.R;
import com.ypx.imagepicker.bean.ImageItem;

/* loaded from: classes2.dex */
public class ShowTypeImageView extends ImageView {
    static final /* synthetic */ boolean $assertionsDisabled = false;
    public static final int TYPE_GIF = 1;
    public static final int TYPE_IMAGECOUNT = 4;
    public static final int TYPE_LONG = 2;
    public static final int TYPE_NONE = 3;
    public static final int TYPE_VIDEO = 5;
    private String imageCountTip;
    protected int imageType;
    private boolean isSelect;
    private Paint mBitmapPaint;
    private Paint mCirclePaint;
    private Paint mMaskPaint;
    private Paint mSelectPaint;
    private Paint mTextPaint;
    private RectF rectF;
    private Bitmap videoBitmap;

    public ShowTypeImageView(Context context) {
        super(context);
        this.imageType = 3;
        this.imageCountTip = "";
        this.isSelect = false;
        init();
    }

    public ShowTypeImageView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.imageType = 3;
        this.imageCountTip = "";
        this.isSelect = false;
        init();
    }

    public ShowTypeImageView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.imageType = 3;
        this.imageCountTip = "";
        this.isSelect = false;
        init();
    }

    public void setType(int i) {
        this.imageType = i;
        invalidate();
    }

    public void setSelect(boolean z, int i) {
        this.isSelect = z;
        this.mSelectPaint.setColor(i);
        invalidate();
    }

    private void init() {
        Paint paint = new Paint();
        this.mCirclePaint = paint;
        paint.setAntiAlias(true);
        this.mCirclePaint.setColor(Color.parseColor("#ffffff"));
        this.mCirclePaint.setAlpha(200);
        Paint paint2 = new Paint();
        this.mMaskPaint = paint2;
        paint2.setAntiAlias(true);
        this.mMaskPaint.setColor(Color.parseColor("#40000000"));
        Paint paint3 = new Paint();
        this.mBitmapPaint = paint3;
        paint3.setAntiAlias(true);
        Paint paint4 = new Paint();
        this.mTextPaint = paint4;
        paint4.setAntiAlias(true);
        this.mTextPaint.setColor(Color.parseColor("#90000000"));
        this.mTextPaint.setTextSize(sp(12.0f));
        this.mTextPaint.setTypeface(Typeface.DEFAULT_BOLD);
        this.rectF = new RectF();
        Paint paint5 = new Paint();
        this.mSelectPaint = paint5;
        paint5.setAntiAlias(true);
        this.mSelectPaint.setStrokeWidth(dp(4.0f));
        this.mSelectPaint.setStyle(Paint.Style.STROKE);
        try {
            this.videoBitmap = ((BitmapDrawable) getResources().getDrawable(R.mipmap.picker_item_video)).getBitmap();
        } catch (Exception unused) {
        }
    }

    @Override // android.widget.ImageView, android.view.View
    protected void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        if (this.isSelect) {
            canvas.drawRect(0.0f, 0.0f, getWidth(), getHeight(), this.mSelectPaint);
        }
        if (this.imageType == 3) {
            return;
        }
        int width = getWidth();
        int height = getHeight();
        int i = this.imageType;
        if (i == 1) {
            canvas.drawCircle(width >> 1, height >> 1, width * 0.18f, this.mCirclePaint);
            canvas.drawText("GIF", r2 - dp(10.0f), r1 + dp(5.0f), this.mTextPaint);
            return;
        }
        if (i == 2) {
            this.rectF.left = width - dp(30.0f);
            this.rectF.top = height - dp(20.0f);
            this.rectF.right = dp(3.0f) + width;
            this.rectF.bottom = height;
            canvas.drawRoundRect(this.rectF, dp(3.0f), dp(3.0f), this.mCirclePaint);
            canvas.drawText("长图", width - dp(27.0f), height - dp(6.0f), this.mTextPaint);
            return;
        }
        if (i != 4) {
            if (i == 5 && this.videoBitmap != null) {
                canvas.drawRect(0.0f, 0.0f, width, height, this.mMaskPaint);
                canvas.drawBitmap(this.videoBitmap, (width - r2.getWidth()) >> 1, (height - this.videoBitmap.getHeight()) >> 1, this.mBitmapPaint);
                return;
            }
            return;
        }
        this.rectF.left = width - dp(30.0f);
        this.rectF.top = height - dp(20.0f);
        this.rectF.right = dp(3.0f) + width;
        this.rectF.bottom = height;
        canvas.drawRoundRect(this.rectF, dp(3.0f), dp(3.0f), this.mCirclePaint);
        canvas.drawText(this.imageCountTip, width - dp(27.0f), height - dp(6.0f), this.mTextPaint);
    }

    public int sp(float f) {
        return (int) ((f * getContext().getResources().getDisplayMetrics().scaledDensity) + 0.5f);
    }

    public void setImageCountTip(String str) {
        this.imageCountTip = str;
        this.imageType = 4;
        invalidate();
    }

    public void setTypeFromImage(ImageItem imageItem) {
        if (this.imageType == 4) {
            return;
        }
        if (imageItem.isVideo()) {
            setType(5);
            return;
        }
        if (imageItem.isGif()) {
            setType(1);
        } else if (imageItem.isLongImage()) {
            setType(2);
        } else {
            setType(3);
        }
    }

    public int getScreenHeight() {
        WindowManager windowManager = (WindowManager) getContext().getSystemService("window");
        DisplayMetrics displayMetrics = new DisplayMetrics();
        windowManager.getDefaultDisplay().getMetrics(displayMetrics);
        return displayMetrics.heightPixels;
    }

    public int dp(float f) {
        return (int) TypedValue.applyDimension(1, f, getResources().getDisplayMetrics());
    }
}
