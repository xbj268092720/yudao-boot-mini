package com.dtf.face.ui.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.RectF;
import android.graphics.SweepGradient;
import android.graphics.Typeface;
import android.os.Handler;
import android.os.Looper;
import android.util.AttributeSet;
import android.view.View;
import androidx.core.internal.view.SupportMenu;
import androidx.core.view.ViewCompat;
import com.dtf.face.baseverify.R;
import com.dtf.face.log.RecordService;
import com.dtf.face.utils.MobileUtil;

/* loaded from: classes.dex */
public class RoundProgressBar extends View {
    public static final int FILL = 1;
    public static final int STROKE = 0;
    public float backColorWidth;
    public int backgroundColor;
    private Context ctx;
    public int endAngle;
    private boolean isPausing;
    private Handler mMainHandle;
    public int mProgressAngle;
    private SweepGradient mRoundShader;
    private int mWidth;
    private int max;
    private int maxMiliSeconds;
    public Paint paint;
    private Runnable processRunnable;
    public int progress;
    public int radius;
    public int roundColor;
    private RoundProgressCallback roundProgressCallback;
    public int roundProgressColor;
    public boolean roundShader;
    public int roundShaderEndColor;
    public int roundShaderStartColor;
    public float roundWidth;
    public int secondProgressColor;
    public int startAngle;
    public int style;
    public int textColor;
    public boolean textIsDisplayable;
    public float textSize;

    public RoundProgressBar(Context context) {
        this(context, null);
        this.ctx = context;
    }

    private void paintStroke(Canvas canvas, RectF rectF) {
        this.paint.setStyle(Paint.Style.STROKE);
        this.paint.setColor(this.roundColor);
        canvas.drawArc(rectF, this.startAngle, this.endAngle - r0, false, this.paint);
        if (this.roundShader && this.roundShaderStartColor != 0 && this.roundShaderEndColor != 0 && this.mRoundShader == null) {
            float fCenterX = rectF.centerX();
            float fCenterY = rectF.centerY();
            this.mRoundShader = new SweepGradient(fCenterX, fCenterY, new int[]{this.roundShaderStartColor, this.roundShaderEndColor}, (float[]) null);
            Matrix matrix = new Matrix();
            matrix.setRotate(90.0f, fCenterX, fCenterY);
            this.mRoundShader.setLocalMatrix(matrix);
        }
        SweepGradient sweepGradient = this.mRoundShader;
        if (sweepGradient != null) {
            this.paint.setShader(sweepGradient);
        }
        this.paint.setColor(this.roundProgressColor);
        canvas.drawArc(rectF, this.startAngle, (this.progress * (this.endAngle - this.startAngle)) / getMax(), false, this.paint);
        this.paint.setShader(null);
    }

    public int getCricleColor() {
        return this.roundColor;
    }

    public int getCricleProgressColor() {
        return this.roundProgressColor;
    }

    public synchronized int getMax() {
        return this.max;
    }

    public synchronized int getProgress() {
        return this.progress;
    }

    public int getRadius() {
        return this.radius;
    }

    public float getRoundWidth() {
        return this.roundWidth;
    }

    public int getTextColor() {
        return this.textColor;
    }

    public float getTextSize() {
        return this.textSize;
    }

    public void initRoundProgressBarAttrs(Context context, AttributeSet attributeSet) {
        try {
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R.styleable.dtf_face_round_progressBar);
            if (typedArrayObtainStyledAttributes != null) {
                this.roundColor = typedArrayObtainStyledAttributes.getColor(R.styleable.dtf_face_round_progressBar_dtf_face_round_color, SupportMenu.CATEGORY_MASK);
                this.roundProgressColor = typedArrayObtainStyledAttributes.getColor(R.styleable.dtf_face_round_progressBar_dtf_face_round_progress_color, -16711936);
                this.secondProgressColor = typedArrayObtainStyledAttributes.getColor(R.styleable.dtf_face_round_progressBar_dtf_face_round_progress_color, -16711936);
                this.textColor = typedArrayObtainStyledAttributes.getColor(R.styleable.dtf_face_round_progressBar_dtf_face_text_color, -16711936);
                this.textSize = typedArrayObtainStyledAttributes.getDimension(R.styleable.dtf_face_round_progressBar_dtf_face_text_size, 15.0f);
                this.roundWidth = typedArrayObtainStyledAttributes.getDimension(R.styleable.dtf_face_round_progressBar_dtf_face_round_width, 5.0f);
                this.max = typedArrayObtainStyledAttributes.getInteger(R.styleable.dtf_face_round_progressBar_dtf_face_max, 100);
                this.textIsDisplayable = typedArrayObtainStyledAttributes.getBoolean(R.styleable.dtf_face_round_progressBar_dtf_face_text_is_displayable, true);
                this.style = typedArrayObtainStyledAttributes.getInt(R.styleable.dtf_face_round_progressBar_dtf_face_style, 0);
                this.roundShader = typedArrayObtainStyledAttributes.getBoolean(R.styleable.dtf_face_round_progressBar_dtf_face_progress_shader, false);
                this.backColorWidth = typedArrayObtainStyledAttributes.getDimension(R.styleable.dtf_face_round_progressBar_dtf_face_color_bg_width, 0.0f);
                this.roundShaderStartColor = typedArrayObtainStyledAttributes.getColor(R.styleable.dtf_face_round_progressBar_dtf_face_gradient_color_start, 0);
                this.roundShaderEndColor = typedArrayObtainStyledAttributes.getColor(R.styleable.dtf_face_round_progressBar_dtf_face_gradient_color_end, 0);
                this.startAngle = typedArrayObtainStyledAttributes.getInt(R.styleable.dtf_face_round_progressBar_dtf_face_start_angle, 0);
                this.endAngle = typedArrayObtainStyledAttributes.getInt(R.styleable.dtf_face_round_progressBar_dtf_face_end_angle, 360);
                this.backgroundColor = typedArrayObtainStyledAttributes.getColor(R.styleable.dtf_face_round_progressBar_dtf_face_background_color, -1);
                typedArrayObtainStyledAttributes.recycle();
            }
        } catch (Throwable th) {
            RecordService.getInstance().recordEvent(4, "FaceUiException", "msg", RecordService.getStackTraceString(th));
        }
        int i = this.roundColor;
        if (i == -65536 || i == 0) {
            this.roundColor = Color.parseColor("#dfe6eb");
            this.roundProgressColor = Color.parseColor("#FF6A00");
            this.secondProgressColor = Color.parseColor("#FF6A00");
            this.textColor = ViewCompat.MEASURED_STATE_MASK;
            this.roundWidth = MobileUtil.dp2px(getContext(), 5.0f);
            this.max = 100;
            this.textIsDisplayable = false;
            this.style = 0;
            this.roundShader = true;
            this.backColorWidth = 0.0f;
            this.roundShaderStartColor = Color.parseColor("#dfe6eb");
            this.roundShaderEndColor = Color.parseColor("#FF6A00");
            this.startAngle = -240;
            this.endAngle = 60;
            this.backgroundColor = -1;
        }
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        int width = getWidth() / 2;
        float f = width;
        this.radius = (int) (f - (this.roundWidth / 2.0f));
        this.paint.setColor(this.roundColor);
        this.paint.setStyle(Paint.Style.STROKE);
        this.paint.setStrokeWidth(this.roundWidth);
        this.paint.setAntiAlias(true);
        this.paint.setStrokeCap(Paint.Cap.ROUND);
        this.paint.setColor(this.backgroundColor);
        this.paint.setStrokeWidth(0.0f);
        this.paint.setColor(this.textColor);
        this.paint.setTextSize(this.textSize);
        this.paint.setTypeface(Typeface.DEFAULT_BOLD);
        int i = (int) ((this.progress / this.max) * 100.0f);
        float fMeasureText = this.paint.measureText(i + "%");
        this.paint.setShader(null);
        if (this.textIsDisplayable && i != 0 && this.style == 0) {
            canvas.drawText(i + "%", f - (fMeasureText / 2.0f), f + (this.textSize / 2.0f), this.paint);
        }
        this.paint.setStrokeWidth(this.roundWidth);
        int i2 = this.radius;
        float f2 = width - i2;
        float f3 = width + i2;
        RectF rectF = new RectF(f2, f2, f3, f3);
        this.paint.setColor(this.roundColor);
        int i3 = this.style;
        if (i3 == 0) {
            paintStroke(canvas, rectF);
            return;
        }
        if (i3 != 1) {
            return;
        }
        this.paint.setStyle(Paint.Style.FILL_AND_STROKE);
        if (this.progress != 0) {
            int i4 = this.startAngle;
            canvas.drawArc(rectF, i4 + 90, ((this.endAngle - i4) * r0) / this.max, true, this.paint);
        }
    }

    public void pauseProcess(boolean z) {
        this.isPausing = z;
    }

    @Override // android.view.View
    public void setBackgroundColor(int i) {
        this.backgroundColor = i;
        postInvalidate();
    }

    public void setCricleColor(int i) {
        this.roundColor = i;
    }

    public void setCricleProgressColor(int i) {
        this.roundProgressColor = i;
    }

    public void setGradientColor(int i) {
        this.roundShaderEndColor = i;
    }

    public synchronized void setMax(int i) {
        if (i < 0) {
            throw new IllegalArgumentException("max not less than 0");
        }
        this.max = i;
    }

    public synchronized void setProgress(int i) {
        if (i < 0) {
            throw new IllegalArgumentException("progress not less than 0");
        }
        int i2 = this.max;
        if (i > i2) {
            i = i2;
        }
        if (i <= i2) {
            this.progress = i;
            postInvalidate();
        }
    }

    public synchronized void setProgressAngle(int i) {
        this.mProgressAngle = i;
        postInvalidate();
    }

    public void setRoundColor(int i) {
        this.roundColor = i;
        postInvalidate();
    }

    public void setRoundProgressColor(int i) {
        this.roundProgressColor = i;
    }

    public void setRoundWidth(float f) {
        this.roundWidth = f;
    }

    public void setStartColor(int i) {
        this.roundShaderStartColor = i;
    }

    public void setTextColor(int i) {
        this.textColor = i;
    }

    public void setTextSize(float f) {
        this.textSize = f;
    }

    public void startProcess(int i, RoundProgressCallback roundProgressCallback) {
        this.roundProgressCallback = roundProgressCallback;
        setProgress(0);
        this.maxMiliSeconds = i;
        this.mMainHandle.post(this.processRunnable);
    }

    public void stopProcess() {
        this.mMainHandle.removeCallbacks(this.processRunnable);
    }

    public RoundProgressBar(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
        this.ctx = context;
    }

    public RoundProgressBar(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.isPausing = false;
        this.style = 0;
        this.radius = 0;
        this.maxMiliSeconds = -1;
        this.processRunnable = new Runnable() { // from class: com.dtf.face.ui.widget.RoundProgressBar.1
            @Override // java.lang.Runnable
            public void run() {
                if (RoundProgressBar.this.isPausing) {
                    RoundProgressBar.this.mMainHandle.postDelayed(this, RoundProgressBar.this.maxMiliSeconds / RoundProgressBar.this.getMax());
                    return;
                }
                int progress = RoundProgressBar.this.getProgress() + 1;
                if (RoundProgressBar.this.roundProgressCallback != null) {
                    RoundProgressBar.this.roundProgressCallback.onProgress(RoundProgressBar.this.progress);
                }
                if (progress >= RoundProgressBar.this.getMax()) {
                    progress = RoundProgressBar.this.getMax();
                }
                RoundProgressBar.this.setProgress(progress);
                if (progress < RoundProgressBar.this.getMax()) {
                    RoundProgressBar.this.mMainHandle.postDelayed(this, RoundProgressBar.this.maxMiliSeconds / RoundProgressBar.this.getMax());
                } else if (RoundProgressBar.this.roundProgressCallback != null) {
                    RoundProgressBar.this.roundProgressCallback.onFinish();
                    RoundProgressBar.this.stopProcess();
                }
            }
        };
        this.mProgressAngle = 0;
        this.paint = new Paint();
        this.mMainHandle = new Handler(Looper.getMainLooper());
        initRoundProgressBarAttrs(context, attributeSet);
    }
}
