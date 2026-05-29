package com.ypx.imagepicker.widget.cropimage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ObjectAnimator;
import android.animation.ValueAnimator;
import android.app.Activity;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PointF;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Region;
import android.graphics.drawable.AnimationDrawable;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.GestureDetector;
import android.view.MotionEvent;
import android.view.ScaleGestureDetector;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.DecelerateInterpolator;
import android.view.animation.Interpolator;
import android.widget.ImageView;
import android.widget.OverScroller;
import android.widget.Scroller;
import androidx.core.view.ViewCompat;
import com.ypx.imagepicker.utils.PBitmapUtils;
import com.ypx.imagepicker.widget.cropimage.RotateGestureDetector;

/* loaded from: classes2.dex */
public class CropImageView extends ImageView {
    private static final int ANIM_DURING = 340;
    private static final float MAX_SCALE = 2.5f;
    private static final int MIN_ROTATE = 35;
    private static int loadMaxSize;
    private int MAX_FLING_OVER_SCROLL;
    private int MAX_OVER_RESISTANCE;
    private int aspectX;
    private int aspectY;
    float baseScale;
    private boolean canRotate;
    private boolean canShowTouchLine;
    private ValueAnimator cropAnim;
    private int cropMargin;
    private Paint cropRectPaint;
    private Paint cropStrokePaint;
    private boolean hasDrawable;
    private boolean hasMultiTouch;
    private boolean hasOverTranslate;
    private boolean imgLargeHeight;
    private boolean imgLargeWidth;
    private boolean isBounceEnable;
    private boolean isCircle;
    private boolean isEnable;
    private boolean isKnowSize;
    private boolean isRotateEnable;
    private boolean isShowCropRect;
    private boolean isShowImageRectLine;
    private boolean isShowLine;
    private boolean isZoomUp;
    private Paint linePaint;
    private int mAnimDuring;
    private Matrix mAnimMatrix;
    private Matrix mBaseMatrix;
    private RectF mBaseRect;
    private View.OnClickListener mClickListener;
    private Runnable mClickRunnable;
    private RectF mClip;
    private RectF mCommonRect;
    private Runnable mCompleteCallBack;
    private RectF mCropRect;
    private float mDegrees;
    private GestureDetector mDetector;
    private GestureDetector.OnGestureListener mGestureListener;
    private RectF mImgRect;
    private View.OnLongClickListener mLongClick;
    private float mMaxScale;
    private int mMinRotate;
    private PointF mRotateCenter;
    private RotateGestureDetector mRotateDetector;
    private float mRotateFlag;
    private RotateGestureDetector.OnRotateListener mRotateListener;
    private float mScale;
    private PointF mScaleCenter;
    private ScaleGestureDetector mScaleDetector;
    private ScaleGestureDetector.OnScaleGestureListener mScaleListener;
    private ImageView.ScaleType mScaleType;
    private PointF mScreenCenter;
    private Matrix mSynthesisMatrix;
    private Matrix mTmpMatrix;
    private RectF mTmpRect;
    private Transform mTranslate;
    private int mTranslateX;
    private int mTranslateY;
    private Paint maskPaint;
    onImageLoadListener onImageLoadListener;
    private Bitmap originalBitmap;
    private Path path;
    private Info restoreInfo;
    private Rect viewDrawingRect;

    public interface ClipCalculate {
        float calculateTop();
    }

    public interface onImageLoadListener {
        void onImageLoaded(float f, float f2);
    }

    static /* synthetic */ float access$116(CropImageView cropImageView, float f) {
        float f2 = cropImageView.mRotateFlag + f;
        cropImageView.mRotateFlag = f2;
        return f2;
    }

    static /* synthetic */ int access$2012(CropImageView cropImageView, int i) {
        int i2 = cropImageView.mTranslateX + i;
        cropImageView.mTranslateX = i2;
        return i2;
    }

    static /* synthetic */ int access$2020(CropImageView cropImageView, int i) {
        int i2 = cropImageView.mTranslateX - i;
        cropImageView.mTranslateX = i2;
        return i2;
    }

    static /* synthetic */ int access$2024(CropImageView cropImageView, float f) {
        int i = (int) (cropImageView.mTranslateX - f);
        cropImageView.mTranslateX = i;
        return i;
    }

    static /* synthetic */ int access$2512(CropImageView cropImageView, int i) {
        int i2 = cropImageView.mTranslateY + i;
        cropImageView.mTranslateY = i2;
        return i2;
    }

    static /* synthetic */ int access$2520(CropImageView cropImageView, int i) {
        int i2 = cropImageView.mTranslateY - i;
        cropImageView.mTranslateY = i2;
        return i2;
    }

    static /* synthetic */ int access$2524(CropImageView cropImageView, float f) {
        int i = (int) (cropImageView.mTranslateY - f);
        cropImageView.mTranslateY = i;
        return i;
    }

    static /* synthetic */ float access$316(CropImageView cropImageView, float f) {
        float f2 = cropImageView.mDegrees + f;
        cropImageView.mDegrees = f2;
        return f2;
    }

    static /* synthetic */ float access$632(CropImageView cropImageView, float f) {
        float f2 = cropImageView.mScale * f;
        cropImageView.mScale = f2;
        return f2;
    }

    public CropImageView(Context context) {
        super(context);
        this.MAX_FLING_OVER_SCROLL = 0;
        this.MAX_OVER_RESISTANCE = 0;
        this.mBaseMatrix = new Matrix();
        this.mAnimMatrix = new Matrix();
        this.mSynthesisMatrix = new Matrix();
        this.mTmpMatrix = new Matrix();
        this.mScaleType = ImageView.ScaleType.CENTER_INSIDE;
        this.isEnable = false;
        this.isRotateEnable = false;
        this.mScale = 1.0f;
        this.mCropRect = new RectF();
        this.mBaseRect = new RectF();
        this.mImgRect = new RectF();
        this.mTmpRect = new RectF();
        this.mCommonRect = new RectF();
        this.mScreenCenter = new PointF();
        this.mScaleCenter = new PointF();
        this.mRotateCenter = new PointF();
        this.mTranslate = new Transform();
        this.isShowCropRect = true;
        this.aspectX = -1;
        this.aspectY = -1;
        this.cropMargin = 0;
        this.isShowLine = false;
        this.viewDrawingRect = new Rect();
        this.path = new Path();
        this.isShowImageRectLine = false;
        this.canShowTouchLine = true;
        this.isCircle = false;
        this.isBounceEnable = true;
        this.mRotateListener = new RotateGestureDetector.OnRotateListener() { // from class: com.ypx.imagepicker.widget.cropimage.CropImageView.2
            @Override // com.ypx.imagepicker.widget.cropimage.RotateGestureDetector.OnRotateListener
            public void onRotate(float f, float f2, float f3) {
                CropImageView.access$116(CropImageView.this, f);
                if (CropImageView.this.canRotate) {
                    CropImageView.access$316(CropImageView.this, f);
                    CropImageView.this.mAnimMatrix.postRotate(f, f2, f3);
                } else if (Math.abs(CropImageView.this.mRotateFlag) >= CropImageView.this.mMinRotate) {
                    CropImageView.this.canRotate = true;
                    CropImageView.this.mRotateFlag = 0.0f;
                }
            }
        };
        this.mScaleListener = new ScaleGestureDetector.OnScaleGestureListener() { // from class: com.ypx.imagepicker.widget.cropimage.CropImageView.3
            @Override // android.view.ScaleGestureDetector.OnScaleGestureListener
            public boolean onScaleBegin(ScaleGestureDetector scaleGestureDetector) {
                return true;
            }

            @Override // android.view.ScaleGestureDetector.OnScaleGestureListener
            public void onScaleEnd(ScaleGestureDetector scaleGestureDetector) {
            }

            @Override // android.view.ScaleGestureDetector.OnScaleGestureListener
            public boolean onScale(ScaleGestureDetector scaleGestureDetector) {
                float scaleFactor = scaleGestureDetector.getScaleFactor();
                if (Float.isNaN(scaleFactor) || Float.isInfinite(scaleFactor)) {
                    return false;
                }
                if (CropImageView.this.mScale > CropImageView.this.mMaxScale) {
                    return true;
                }
                CropImageView.access$632(CropImageView.this, scaleFactor);
                CropImageView.this.mScaleCenter.set(scaleGestureDetector.getFocusX(), scaleGestureDetector.getFocusY());
                CropImageView.this.mAnimMatrix.postScale(scaleFactor, scaleFactor, scaleGestureDetector.getFocusX(), scaleGestureDetector.getFocusY());
                CropImageView.this.executeTranslate();
                return true;
            }
        };
        this.mClickRunnable = new Runnable() { // from class: com.ypx.imagepicker.widget.cropimage.CropImageView.4
            @Override // java.lang.Runnable
            public void run() {
                if (CropImageView.this.mClickListener != null) {
                    CropImageView.this.mClickListener.onClick(CropImageView.this);
                }
            }
        };
        this.mGestureListener = new GestureDetector.SimpleOnGestureListener() { // from class: com.ypx.imagepicker.widget.cropimage.CropImageView.5
            @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
            public void onLongPress(MotionEvent motionEvent) {
                if (CropImageView.this.mLongClick != null) {
                    CropImageView.this.mLongClick.onLongClick(CropImageView.this);
                }
            }

            @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
            public boolean onDown(MotionEvent motionEvent) {
                CropImageView.this.hasOverTranslate = false;
                CropImageView.this.hasMultiTouch = false;
                CropImageView.this.canRotate = false;
                CropImageView cropImageView = CropImageView.this;
                cropImageView.removeCallbacks(cropImageView.mClickRunnable);
                return false;
            }

            @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
            public boolean onFling(MotionEvent motionEvent, MotionEvent motionEvent2, float f, float f2) {
                if (CropImageView.this.hasMultiTouch) {
                    return false;
                }
                if ((!CropImageView.this.imgLargeWidth && !CropImageView.this.imgLargeHeight) || CropImageView.this.mTranslate.isRunning) {
                    return false;
                }
                float f3 = (((float) Math.round(CropImageView.this.mImgRect.left)) >= CropImageView.this.mCropRect.left || ((float) Math.round(CropImageView.this.mImgRect.right)) <= CropImageView.this.mCropRect.right) ? 0.0f : f;
                float f4 = (((float) Math.round(CropImageView.this.mImgRect.top)) >= CropImageView.this.mCropRect.top || ((float) Math.round(CropImageView.this.mImgRect.bottom)) <= CropImageView.this.mCropRect.bottom) ? 0.0f : f2;
                if (CropImageView.this.canRotate || CropImageView.this.mDegrees % 90.0f != 0.0f) {
                    float f5 = ((int) (CropImageView.this.mDegrees / 90.0f)) * 90;
                    float f6 = CropImageView.this.mDegrees % 90.0f;
                    if (f6 > 45.0f) {
                        f5 += 90.0f;
                    } else if (f6 < -45.0f) {
                        f5 -= 90.0f;
                    }
                    CropImageView.this.mTranslate.withRotate((int) CropImageView.this.mDegrees, (int) f5);
                    CropImageView.this.mDegrees = f5;
                }
                CropImageView.this.mTranslate.withFling(f3, f4);
                return super.onFling(motionEvent, motionEvent2, f, f2);
            }

            @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
            public boolean onScroll(MotionEvent motionEvent, MotionEvent motionEvent2, float f, float f2) {
                if (CropImageView.this.mTranslate.isRunning) {
                    CropImageView.this.mTranslate.stop();
                }
                if (CropImageView.this.canScrollHorizontallySelf(f)) {
                    if (f < 0.0f && CropImageView.this.mImgRect.left - f > CropImageView.this.mCropRect.left) {
                        f = CropImageView.this.mImgRect.left;
                    }
                    if (f > 0.0f && CropImageView.this.mImgRect.right - f < CropImageView.this.mCropRect.right) {
                        f = CropImageView.this.mImgRect.right - CropImageView.this.mCropRect.right;
                    }
                    CropImageView.this.mAnimMatrix.postTranslate(-f, 0.0f);
                    CropImageView.access$2024(CropImageView.this, f);
                } else if (CropImageView.this.imgLargeWidth || CropImageView.this.hasMultiTouch || CropImageView.this.hasOverTranslate || !CropImageView.this.isBounceEnable) {
                    CropImageView.this.checkRect();
                    if (!CropImageView.this.hasMultiTouch || !CropImageView.this.isBounceEnable) {
                        if (f < 0.0f && CropImageView.this.mImgRect.left - f > CropImageView.this.mCommonRect.left) {
                            CropImageView cropImageView = CropImageView.this;
                            f = cropImageView.resistanceScrollByX(cropImageView.mImgRect.left - CropImageView.this.mCommonRect.left, f);
                        }
                        if (f > 0.0f && CropImageView.this.mImgRect.right - f < CropImageView.this.mCommonRect.right) {
                            CropImageView cropImageView2 = CropImageView.this;
                            f = cropImageView2.resistanceScrollByX(cropImageView2.mImgRect.right - CropImageView.this.mCommonRect.right, f);
                        }
                    }
                    CropImageView.access$2024(CropImageView.this, f);
                    CropImageView.this.mAnimMatrix.postTranslate(-f, 0.0f);
                    CropImageView.this.hasOverTranslate = true;
                }
                if (CropImageView.this.canScrollVerticallySelf(f2)) {
                    if (f2 < 0.0f && CropImageView.this.mImgRect.top - f2 > CropImageView.this.mCropRect.top) {
                        f2 = CropImageView.this.mImgRect.top;
                    }
                    if (f2 > 0.0f && CropImageView.this.mImgRect.bottom - f2 < CropImageView.this.mCropRect.bottom) {
                        f2 = CropImageView.this.mImgRect.bottom - CropImageView.this.mCropRect.bottom;
                    }
                    CropImageView.this.mAnimMatrix.postTranslate(0.0f, -f2);
                    CropImageView.access$2524(CropImageView.this, f2);
                } else if (CropImageView.this.imgLargeHeight || CropImageView.this.hasOverTranslate || CropImageView.this.hasMultiTouch || !CropImageView.this.isBounceEnable) {
                    CropImageView.this.checkRect();
                    if (!CropImageView.this.hasMultiTouch || !CropImageView.this.isBounceEnable) {
                        if (f2 < 0.0f && CropImageView.this.mImgRect.top - f2 > CropImageView.this.mCommonRect.top) {
                            CropImageView cropImageView3 = CropImageView.this;
                            f2 = cropImageView3.resistanceScrollByY(cropImageView3.mImgRect.top - CropImageView.this.mCommonRect.top, f2);
                        }
                        if (f2 > 0.0f && CropImageView.this.mImgRect.bottom - f2 < CropImageView.this.mCommonRect.bottom) {
                            CropImageView cropImageView4 = CropImageView.this;
                            f2 = cropImageView4.resistanceScrollByY(cropImageView4.mImgRect.bottom - CropImageView.this.mCommonRect.bottom, f2);
                        }
                    }
                    CropImageView.this.mAnimMatrix.postTranslate(0.0f, -f2);
                    CropImageView.access$2524(CropImageView.this, f2);
                    CropImageView.this.hasOverTranslate = true;
                }
                CropImageView.this.executeTranslate();
                return true;
            }

            @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
            public boolean onSingleTapUp(MotionEvent motionEvent) {
                CropImageView cropImageView = CropImageView.this;
                cropImageView.postDelayed(cropImageView.mClickRunnable, 250L);
                return false;
            }

            @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnDoubleTapListener
            public boolean onDoubleTap(MotionEvent motionEvent) {
                float f;
                CropImageView.this.mTranslate.stop();
                float fWidth = CropImageView.this.mImgRect.left + (CropImageView.this.mImgRect.width() / 2.0f);
                float fHeight = CropImageView.this.mImgRect.top + (CropImageView.this.mImgRect.height() / 2.0f);
                CropImageView.this.mScaleCenter.set(fWidth, fHeight);
                CropImageView.this.mRotateCenter.set(fWidth, fHeight);
                CropImageView.this.mTranslateX = 0;
                CropImageView.this.mTranslateY = 0;
                float f2 = 1.0f;
                if (CropImageView.this.mScale > 1.0f) {
                    f = CropImageView.this.mScale;
                } else {
                    float f3 = CropImageView.this.mScale;
                    f2 = CropImageView.this.mMaxScale;
                    CropImageView.this.mScaleCenter.set(motionEvent.getX(), motionEvent.getY());
                    f = f3;
                }
                CropImageView.this.mTmpMatrix.reset();
                CropImageView.this.mTmpMatrix.postTranslate(-CropImageView.this.mBaseRect.left, -CropImageView.this.mBaseRect.top);
                CropImageView.this.mTmpMatrix.postTranslate(CropImageView.this.mRotateCenter.x, CropImageView.this.mRotateCenter.y);
                CropImageView.this.mTmpMatrix.postTranslate((-CropImageView.this.mBaseRect.width()) / 2.0f, (-CropImageView.this.mBaseRect.height()) / 2.0f);
                CropImageView.this.mTmpMatrix.postRotate(CropImageView.this.mDegrees, CropImageView.this.mRotateCenter.x, CropImageView.this.mRotateCenter.y);
                CropImageView.this.mTmpMatrix.postScale(f2, f2, CropImageView.this.mScaleCenter.x, CropImageView.this.mScaleCenter.y);
                CropImageView.this.mTmpMatrix.postTranslate(CropImageView.this.mTranslateX, CropImageView.this.mTranslateY);
                CropImageView.this.mTmpMatrix.mapRect(CropImageView.this.mTmpRect, CropImageView.this.mBaseRect);
                CropImageView cropImageView = CropImageView.this;
                cropImageView.doTranslateReset(cropImageView.mTmpRect);
                CropImageView.this.isZoomUp = !r0.isZoomUp;
                CropImageView.this.mTranslate.withScale(f, f2);
                CropImageView.this.mTranslate.start();
                return false;
            }
        };
        init();
    }

    public CropImageView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.MAX_FLING_OVER_SCROLL = 0;
        this.MAX_OVER_RESISTANCE = 0;
        this.mBaseMatrix = new Matrix();
        this.mAnimMatrix = new Matrix();
        this.mSynthesisMatrix = new Matrix();
        this.mTmpMatrix = new Matrix();
        this.mScaleType = ImageView.ScaleType.CENTER_INSIDE;
        this.isEnable = false;
        this.isRotateEnable = false;
        this.mScale = 1.0f;
        this.mCropRect = new RectF();
        this.mBaseRect = new RectF();
        this.mImgRect = new RectF();
        this.mTmpRect = new RectF();
        this.mCommonRect = new RectF();
        this.mScreenCenter = new PointF();
        this.mScaleCenter = new PointF();
        this.mRotateCenter = new PointF();
        this.mTranslate = new Transform();
        this.isShowCropRect = true;
        this.aspectX = -1;
        this.aspectY = -1;
        this.cropMargin = 0;
        this.isShowLine = false;
        this.viewDrawingRect = new Rect();
        this.path = new Path();
        this.isShowImageRectLine = false;
        this.canShowTouchLine = true;
        this.isCircle = false;
        this.isBounceEnable = true;
        this.mRotateListener = new RotateGestureDetector.OnRotateListener() { // from class: com.ypx.imagepicker.widget.cropimage.CropImageView.2
            @Override // com.ypx.imagepicker.widget.cropimage.RotateGestureDetector.OnRotateListener
            public void onRotate(float f, float f2, float f3) {
                CropImageView.access$116(CropImageView.this, f);
                if (CropImageView.this.canRotate) {
                    CropImageView.access$316(CropImageView.this, f);
                    CropImageView.this.mAnimMatrix.postRotate(f, f2, f3);
                } else if (Math.abs(CropImageView.this.mRotateFlag) >= CropImageView.this.mMinRotate) {
                    CropImageView.this.canRotate = true;
                    CropImageView.this.mRotateFlag = 0.0f;
                }
            }
        };
        this.mScaleListener = new ScaleGestureDetector.OnScaleGestureListener() { // from class: com.ypx.imagepicker.widget.cropimage.CropImageView.3
            @Override // android.view.ScaleGestureDetector.OnScaleGestureListener
            public boolean onScaleBegin(ScaleGestureDetector scaleGestureDetector) {
                return true;
            }

            @Override // android.view.ScaleGestureDetector.OnScaleGestureListener
            public void onScaleEnd(ScaleGestureDetector scaleGestureDetector) {
            }

            @Override // android.view.ScaleGestureDetector.OnScaleGestureListener
            public boolean onScale(ScaleGestureDetector scaleGestureDetector) {
                float scaleFactor = scaleGestureDetector.getScaleFactor();
                if (Float.isNaN(scaleFactor) || Float.isInfinite(scaleFactor)) {
                    return false;
                }
                if (CropImageView.this.mScale > CropImageView.this.mMaxScale) {
                    return true;
                }
                CropImageView.access$632(CropImageView.this, scaleFactor);
                CropImageView.this.mScaleCenter.set(scaleGestureDetector.getFocusX(), scaleGestureDetector.getFocusY());
                CropImageView.this.mAnimMatrix.postScale(scaleFactor, scaleFactor, scaleGestureDetector.getFocusX(), scaleGestureDetector.getFocusY());
                CropImageView.this.executeTranslate();
                return true;
            }
        };
        this.mClickRunnable = new Runnable() { // from class: com.ypx.imagepicker.widget.cropimage.CropImageView.4
            @Override // java.lang.Runnable
            public void run() {
                if (CropImageView.this.mClickListener != null) {
                    CropImageView.this.mClickListener.onClick(CropImageView.this);
                }
            }
        };
        this.mGestureListener = new GestureDetector.SimpleOnGestureListener() { // from class: com.ypx.imagepicker.widget.cropimage.CropImageView.5
            @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
            public void onLongPress(MotionEvent motionEvent) {
                if (CropImageView.this.mLongClick != null) {
                    CropImageView.this.mLongClick.onLongClick(CropImageView.this);
                }
            }

            @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
            public boolean onDown(MotionEvent motionEvent) {
                CropImageView.this.hasOverTranslate = false;
                CropImageView.this.hasMultiTouch = false;
                CropImageView.this.canRotate = false;
                CropImageView cropImageView = CropImageView.this;
                cropImageView.removeCallbacks(cropImageView.mClickRunnable);
                return false;
            }

            @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
            public boolean onFling(MotionEvent motionEvent, MotionEvent motionEvent2, float f, float f2) {
                if (CropImageView.this.hasMultiTouch) {
                    return false;
                }
                if ((!CropImageView.this.imgLargeWidth && !CropImageView.this.imgLargeHeight) || CropImageView.this.mTranslate.isRunning) {
                    return false;
                }
                float f3 = (((float) Math.round(CropImageView.this.mImgRect.left)) >= CropImageView.this.mCropRect.left || ((float) Math.round(CropImageView.this.mImgRect.right)) <= CropImageView.this.mCropRect.right) ? 0.0f : f;
                float f4 = (((float) Math.round(CropImageView.this.mImgRect.top)) >= CropImageView.this.mCropRect.top || ((float) Math.round(CropImageView.this.mImgRect.bottom)) <= CropImageView.this.mCropRect.bottom) ? 0.0f : f2;
                if (CropImageView.this.canRotate || CropImageView.this.mDegrees % 90.0f != 0.0f) {
                    float f5 = ((int) (CropImageView.this.mDegrees / 90.0f)) * 90;
                    float f6 = CropImageView.this.mDegrees % 90.0f;
                    if (f6 > 45.0f) {
                        f5 += 90.0f;
                    } else if (f6 < -45.0f) {
                        f5 -= 90.0f;
                    }
                    CropImageView.this.mTranslate.withRotate((int) CropImageView.this.mDegrees, (int) f5);
                    CropImageView.this.mDegrees = f5;
                }
                CropImageView.this.mTranslate.withFling(f3, f4);
                return super.onFling(motionEvent, motionEvent2, f, f2);
            }

            @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
            public boolean onScroll(MotionEvent motionEvent, MotionEvent motionEvent2, float f, float f2) {
                if (CropImageView.this.mTranslate.isRunning) {
                    CropImageView.this.mTranslate.stop();
                }
                if (CropImageView.this.canScrollHorizontallySelf(f)) {
                    if (f < 0.0f && CropImageView.this.mImgRect.left - f > CropImageView.this.mCropRect.left) {
                        f = CropImageView.this.mImgRect.left;
                    }
                    if (f > 0.0f && CropImageView.this.mImgRect.right - f < CropImageView.this.mCropRect.right) {
                        f = CropImageView.this.mImgRect.right - CropImageView.this.mCropRect.right;
                    }
                    CropImageView.this.mAnimMatrix.postTranslate(-f, 0.0f);
                    CropImageView.access$2024(CropImageView.this, f);
                } else if (CropImageView.this.imgLargeWidth || CropImageView.this.hasMultiTouch || CropImageView.this.hasOverTranslate || !CropImageView.this.isBounceEnable) {
                    CropImageView.this.checkRect();
                    if (!CropImageView.this.hasMultiTouch || !CropImageView.this.isBounceEnable) {
                        if (f < 0.0f && CropImageView.this.mImgRect.left - f > CropImageView.this.mCommonRect.left) {
                            CropImageView cropImageView = CropImageView.this;
                            f = cropImageView.resistanceScrollByX(cropImageView.mImgRect.left - CropImageView.this.mCommonRect.left, f);
                        }
                        if (f > 0.0f && CropImageView.this.mImgRect.right - f < CropImageView.this.mCommonRect.right) {
                            CropImageView cropImageView2 = CropImageView.this;
                            f = cropImageView2.resistanceScrollByX(cropImageView2.mImgRect.right - CropImageView.this.mCommonRect.right, f);
                        }
                    }
                    CropImageView.access$2024(CropImageView.this, f);
                    CropImageView.this.mAnimMatrix.postTranslate(-f, 0.0f);
                    CropImageView.this.hasOverTranslate = true;
                }
                if (CropImageView.this.canScrollVerticallySelf(f2)) {
                    if (f2 < 0.0f && CropImageView.this.mImgRect.top - f2 > CropImageView.this.mCropRect.top) {
                        f2 = CropImageView.this.mImgRect.top;
                    }
                    if (f2 > 0.0f && CropImageView.this.mImgRect.bottom - f2 < CropImageView.this.mCropRect.bottom) {
                        f2 = CropImageView.this.mImgRect.bottom - CropImageView.this.mCropRect.bottom;
                    }
                    CropImageView.this.mAnimMatrix.postTranslate(0.0f, -f2);
                    CropImageView.access$2524(CropImageView.this, f2);
                } else if (CropImageView.this.imgLargeHeight || CropImageView.this.hasOverTranslate || CropImageView.this.hasMultiTouch || !CropImageView.this.isBounceEnable) {
                    CropImageView.this.checkRect();
                    if (!CropImageView.this.hasMultiTouch || !CropImageView.this.isBounceEnable) {
                        if (f2 < 0.0f && CropImageView.this.mImgRect.top - f2 > CropImageView.this.mCommonRect.top) {
                            CropImageView cropImageView3 = CropImageView.this;
                            f2 = cropImageView3.resistanceScrollByY(cropImageView3.mImgRect.top - CropImageView.this.mCommonRect.top, f2);
                        }
                        if (f2 > 0.0f && CropImageView.this.mImgRect.bottom - f2 < CropImageView.this.mCommonRect.bottom) {
                            CropImageView cropImageView4 = CropImageView.this;
                            f2 = cropImageView4.resistanceScrollByY(cropImageView4.mImgRect.bottom - CropImageView.this.mCommonRect.bottom, f2);
                        }
                    }
                    CropImageView.this.mAnimMatrix.postTranslate(0.0f, -f2);
                    CropImageView.access$2524(CropImageView.this, f2);
                    CropImageView.this.hasOverTranslate = true;
                }
                CropImageView.this.executeTranslate();
                return true;
            }

            @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
            public boolean onSingleTapUp(MotionEvent motionEvent) {
                CropImageView cropImageView = CropImageView.this;
                cropImageView.postDelayed(cropImageView.mClickRunnable, 250L);
                return false;
            }

            @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnDoubleTapListener
            public boolean onDoubleTap(MotionEvent motionEvent) {
                float f;
                CropImageView.this.mTranslate.stop();
                float fWidth = CropImageView.this.mImgRect.left + (CropImageView.this.mImgRect.width() / 2.0f);
                float fHeight = CropImageView.this.mImgRect.top + (CropImageView.this.mImgRect.height() / 2.0f);
                CropImageView.this.mScaleCenter.set(fWidth, fHeight);
                CropImageView.this.mRotateCenter.set(fWidth, fHeight);
                CropImageView.this.mTranslateX = 0;
                CropImageView.this.mTranslateY = 0;
                float f2 = 1.0f;
                if (CropImageView.this.mScale > 1.0f) {
                    f = CropImageView.this.mScale;
                } else {
                    float f3 = CropImageView.this.mScale;
                    f2 = CropImageView.this.mMaxScale;
                    CropImageView.this.mScaleCenter.set(motionEvent.getX(), motionEvent.getY());
                    f = f3;
                }
                CropImageView.this.mTmpMatrix.reset();
                CropImageView.this.mTmpMatrix.postTranslate(-CropImageView.this.mBaseRect.left, -CropImageView.this.mBaseRect.top);
                CropImageView.this.mTmpMatrix.postTranslate(CropImageView.this.mRotateCenter.x, CropImageView.this.mRotateCenter.y);
                CropImageView.this.mTmpMatrix.postTranslate((-CropImageView.this.mBaseRect.width()) / 2.0f, (-CropImageView.this.mBaseRect.height()) / 2.0f);
                CropImageView.this.mTmpMatrix.postRotate(CropImageView.this.mDegrees, CropImageView.this.mRotateCenter.x, CropImageView.this.mRotateCenter.y);
                CropImageView.this.mTmpMatrix.postScale(f2, f2, CropImageView.this.mScaleCenter.x, CropImageView.this.mScaleCenter.y);
                CropImageView.this.mTmpMatrix.postTranslate(CropImageView.this.mTranslateX, CropImageView.this.mTranslateY);
                CropImageView.this.mTmpMatrix.mapRect(CropImageView.this.mTmpRect, CropImageView.this.mBaseRect);
                CropImageView cropImageView = CropImageView.this;
                cropImageView.doTranslateReset(cropImageView.mTmpRect);
                CropImageView.this.isZoomUp = !r0.isZoomUp;
                CropImageView.this.mTranslate.withScale(f, f2);
                CropImageView.this.mTranslate.start();
                return false;
            }
        };
        init();
    }

    public CropImageView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.MAX_FLING_OVER_SCROLL = 0;
        this.MAX_OVER_RESISTANCE = 0;
        this.mBaseMatrix = new Matrix();
        this.mAnimMatrix = new Matrix();
        this.mSynthesisMatrix = new Matrix();
        this.mTmpMatrix = new Matrix();
        this.mScaleType = ImageView.ScaleType.CENTER_INSIDE;
        this.isEnable = false;
        this.isRotateEnable = false;
        this.mScale = 1.0f;
        this.mCropRect = new RectF();
        this.mBaseRect = new RectF();
        this.mImgRect = new RectF();
        this.mTmpRect = new RectF();
        this.mCommonRect = new RectF();
        this.mScreenCenter = new PointF();
        this.mScaleCenter = new PointF();
        this.mRotateCenter = new PointF();
        this.mTranslate = new Transform();
        this.isShowCropRect = true;
        this.aspectX = -1;
        this.aspectY = -1;
        this.cropMargin = 0;
        this.isShowLine = false;
        this.viewDrawingRect = new Rect();
        this.path = new Path();
        this.isShowImageRectLine = false;
        this.canShowTouchLine = true;
        this.isCircle = false;
        this.isBounceEnable = true;
        this.mRotateListener = new RotateGestureDetector.OnRotateListener() { // from class: com.ypx.imagepicker.widget.cropimage.CropImageView.2
            @Override // com.ypx.imagepicker.widget.cropimage.RotateGestureDetector.OnRotateListener
            public void onRotate(float f, float f2, float f3) {
                CropImageView.access$116(CropImageView.this, f);
                if (CropImageView.this.canRotate) {
                    CropImageView.access$316(CropImageView.this, f);
                    CropImageView.this.mAnimMatrix.postRotate(f, f2, f3);
                } else if (Math.abs(CropImageView.this.mRotateFlag) >= CropImageView.this.mMinRotate) {
                    CropImageView.this.canRotate = true;
                    CropImageView.this.mRotateFlag = 0.0f;
                }
            }
        };
        this.mScaleListener = new ScaleGestureDetector.OnScaleGestureListener() { // from class: com.ypx.imagepicker.widget.cropimage.CropImageView.3
            @Override // android.view.ScaleGestureDetector.OnScaleGestureListener
            public boolean onScaleBegin(ScaleGestureDetector scaleGestureDetector) {
                return true;
            }

            @Override // android.view.ScaleGestureDetector.OnScaleGestureListener
            public void onScaleEnd(ScaleGestureDetector scaleGestureDetector) {
            }

            @Override // android.view.ScaleGestureDetector.OnScaleGestureListener
            public boolean onScale(ScaleGestureDetector scaleGestureDetector) {
                float scaleFactor = scaleGestureDetector.getScaleFactor();
                if (Float.isNaN(scaleFactor) || Float.isInfinite(scaleFactor)) {
                    return false;
                }
                if (CropImageView.this.mScale > CropImageView.this.mMaxScale) {
                    return true;
                }
                CropImageView.access$632(CropImageView.this, scaleFactor);
                CropImageView.this.mScaleCenter.set(scaleGestureDetector.getFocusX(), scaleGestureDetector.getFocusY());
                CropImageView.this.mAnimMatrix.postScale(scaleFactor, scaleFactor, scaleGestureDetector.getFocusX(), scaleGestureDetector.getFocusY());
                CropImageView.this.executeTranslate();
                return true;
            }
        };
        this.mClickRunnable = new Runnable() { // from class: com.ypx.imagepicker.widget.cropimage.CropImageView.4
            @Override // java.lang.Runnable
            public void run() {
                if (CropImageView.this.mClickListener != null) {
                    CropImageView.this.mClickListener.onClick(CropImageView.this);
                }
            }
        };
        this.mGestureListener = new GestureDetector.SimpleOnGestureListener() { // from class: com.ypx.imagepicker.widget.cropimage.CropImageView.5
            @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
            public void onLongPress(MotionEvent motionEvent) {
                if (CropImageView.this.mLongClick != null) {
                    CropImageView.this.mLongClick.onLongClick(CropImageView.this);
                }
            }

            @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
            public boolean onDown(MotionEvent motionEvent) {
                CropImageView.this.hasOverTranslate = false;
                CropImageView.this.hasMultiTouch = false;
                CropImageView.this.canRotate = false;
                CropImageView cropImageView = CropImageView.this;
                cropImageView.removeCallbacks(cropImageView.mClickRunnable);
                return false;
            }

            @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
            public boolean onFling(MotionEvent motionEvent, MotionEvent motionEvent2, float f, float f2) {
                if (CropImageView.this.hasMultiTouch) {
                    return false;
                }
                if ((!CropImageView.this.imgLargeWidth && !CropImageView.this.imgLargeHeight) || CropImageView.this.mTranslate.isRunning) {
                    return false;
                }
                float f3 = (((float) Math.round(CropImageView.this.mImgRect.left)) >= CropImageView.this.mCropRect.left || ((float) Math.round(CropImageView.this.mImgRect.right)) <= CropImageView.this.mCropRect.right) ? 0.0f : f;
                float f4 = (((float) Math.round(CropImageView.this.mImgRect.top)) >= CropImageView.this.mCropRect.top || ((float) Math.round(CropImageView.this.mImgRect.bottom)) <= CropImageView.this.mCropRect.bottom) ? 0.0f : f2;
                if (CropImageView.this.canRotate || CropImageView.this.mDegrees % 90.0f != 0.0f) {
                    float f5 = ((int) (CropImageView.this.mDegrees / 90.0f)) * 90;
                    float f6 = CropImageView.this.mDegrees % 90.0f;
                    if (f6 > 45.0f) {
                        f5 += 90.0f;
                    } else if (f6 < -45.0f) {
                        f5 -= 90.0f;
                    }
                    CropImageView.this.mTranslate.withRotate((int) CropImageView.this.mDegrees, (int) f5);
                    CropImageView.this.mDegrees = f5;
                }
                CropImageView.this.mTranslate.withFling(f3, f4);
                return super.onFling(motionEvent, motionEvent2, f, f2);
            }

            @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
            public boolean onScroll(MotionEvent motionEvent, MotionEvent motionEvent2, float f, float f2) {
                if (CropImageView.this.mTranslate.isRunning) {
                    CropImageView.this.mTranslate.stop();
                }
                if (CropImageView.this.canScrollHorizontallySelf(f)) {
                    if (f < 0.0f && CropImageView.this.mImgRect.left - f > CropImageView.this.mCropRect.left) {
                        f = CropImageView.this.mImgRect.left;
                    }
                    if (f > 0.0f && CropImageView.this.mImgRect.right - f < CropImageView.this.mCropRect.right) {
                        f = CropImageView.this.mImgRect.right - CropImageView.this.mCropRect.right;
                    }
                    CropImageView.this.mAnimMatrix.postTranslate(-f, 0.0f);
                    CropImageView.access$2024(CropImageView.this, f);
                } else if (CropImageView.this.imgLargeWidth || CropImageView.this.hasMultiTouch || CropImageView.this.hasOverTranslate || !CropImageView.this.isBounceEnable) {
                    CropImageView.this.checkRect();
                    if (!CropImageView.this.hasMultiTouch || !CropImageView.this.isBounceEnable) {
                        if (f < 0.0f && CropImageView.this.mImgRect.left - f > CropImageView.this.mCommonRect.left) {
                            CropImageView cropImageView = CropImageView.this;
                            f = cropImageView.resistanceScrollByX(cropImageView.mImgRect.left - CropImageView.this.mCommonRect.left, f);
                        }
                        if (f > 0.0f && CropImageView.this.mImgRect.right - f < CropImageView.this.mCommonRect.right) {
                            CropImageView cropImageView2 = CropImageView.this;
                            f = cropImageView2.resistanceScrollByX(cropImageView2.mImgRect.right - CropImageView.this.mCommonRect.right, f);
                        }
                    }
                    CropImageView.access$2024(CropImageView.this, f);
                    CropImageView.this.mAnimMatrix.postTranslate(-f, 0.0f);
                    CropImageView.this.hasOverTranslate = true;
                }
                if (CropImageView.this.canScrollVerticallySelf(f2)) {
                    if (f2 < 0.0f && CropImageView.this.mImgRect.top - f2 > CropImageView.this.mCropRect.top) {
                        f2 = CropImageView.this.mImgRect.top;
                    }
                    if (f2 > 0.0f && CropImageView.this.mImgRect.bottom - f2 < CropImageView.this.mCropRect.bottom) {
                        f2 = CropImageView.this.mImgRect.bottom - CropImageView.this.mCropRect.bottom;
                    }
                    CropImageView.this.mAnimMatrix.postTranslate(0.0f, -f2);
                    CropImageView.access$2524(CropImageView.this, f2);
                } else if (CropImageView.this.imgLargeHeight || CropImageView.this.hasOverTranslate || CropImageView.this.hasMultiTouch || !CropImageView.this.isBounceEnable) {
                    CropImageView.this.checkRect();
                    if (!CropImageView.this.hasMultiTouch || !CropImageView.this.isBounceEnable) {
                        if (f2 < 0.0f && CropImageView.this.mImgRect.top - f2 > CropImageView.this.mCommonRect.top) {
                            CropImageView cropImageView3 = CropImageView.this;
                            f2 = cropImageView3.resistanceScrollByY(cropImageView3.mImgRect.top - CropImageView.this.mCommonRect.top, f2);
                        }
                        if (f2 > 0.0f && CropImageView.this.mImgRect.bottom - f2 < CropImageView.this.mCommonRect.bottom) {
                            CropImageView cropImageView4 = CropImageView.this;
                            f2 = cropImageView4.resistanceScrollByY(cropImageView4.mImgRect.bottom - CropImageView.this.mCommonRect.bottom, f2);
                        }
                    }
                    CropImageView.this.mAnimMatrix.postTranslate(0.0f, -f2);
                    CropImageView.access$2524(CropImageView.this, f2);
                    CropImageView.this.hasOverTranslate = true;
                }
                CropImageView.this.executeTranslate();
                return true;
            }

            @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
            public boolean onSingleTapUp(MotionEvent motionEvent) {
                CropImageView cropImageView = CropImageView.this;
                cropImageView.postDelayed(cropImageView.mClickRunnable, 250L);
                return false;
            }

            @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnDoubleTapListener
            public boolean onDoubleTap(MotionEvent motionEvent) {
                float f;
                CropImageView.this.mTranslate.stop();
                float fWidth = CropImageView.this.mImgRect.left + (CropImageView.this.mImgRect.width() / 2.0f);
                float fHeight = CropImageView.this.mImgRect.top + (CropImageView.this.mImgRect.height() / 2.0f);
                CropImageView.this.mScaleCenter.set(fWidth, fHeight);
                CropImageView.this.mRotateCenter.set(fWidth, fHeight);
                CropImageView.this.mTranslateX = 0;
                CropImageView.this.mTranslateY = 0;
                float f2 = 1.0f;
                if (CropImageView.this.mScale > 1.0f) {
                    f = CropImageView.this.mScale;
                } else {
                    float f3 = CropImageView.this.mScale;
                    f2 = CropImageView.this.mMaxScale;
                    CropImageView.this.mScaleCenter.set(motionEvent.getX(), motionEvent.getY());
                    f = f3;
                }
                CropImageView.this.mTmpMatrix.reset();
                CropImageView.this.mTmpMatrix.postTranslate(-CropImageView.this.mBaseRect.left, -CropImageView.this.mBaseRect.top);
                CropImageView.this.mTmpMatrix.postTranslate(CropImageView.this.mRotateCenter.x, CropImageView.this.mRotateCenter.y);
                CropImageView.this.mTmpMatrix.postTranslate((-CropImageView.this.mBaseRect.width()) / 2.0f, (-CropImageView.this.mBaseRect.height()) / 2.0f);
                CropImageView.this.mTmpMatrix.postRotate(CropImageView.this.mDegrees, CropImageView.this.mRotateCenter.x, CropImageView.this.mRotateCenter.y);
                CropImageView.this.mTmpMatrix.postScale(f2, f2, CropImageView.this.mScaleCenter.x, CropImageView.this.mScaleCenter.y);
                CropImageView.this.mTmpMatrix.postTranslate(CropImageView.this.mTranslateX, CropImageView.this.mTranslateY);
                CropImageView.this.mTmpMatrix.mapRect(CropImageView.this.mTmpRect, CropImageView.this.mBaseRect);
                CropImageView cropImageView = CropImageView.this;
                cropImageView.doTranslateReset(cropImageView.mTmpRect);
                CropImageView.this.isZoomUp = !r0.isZoomUp;
                CropImageView.this.mTranslate.withScale(f, f2);
                CropImageView.this.mTranslate.start();
                return false;
            }
        };
        init();
    }

    private void init() {
        super.setScaleType(ImageView.ScaleType.MATRIX);
        if (this.mScaleType == null) {
            this.mScaleType = ImageView.ScaleType.CENTER_CROP;
        }
        this.mRotateDetector = new RotateGestureDetector(this.mRotateListener);
        this.mDetector = new GestureDetector(getContext(), this.mGestureListener);
        this.mScaleDetector = new ScaleGestureDetector(getContext(), this.mScaleListener);
        float f = getResources().getDisplayMetrics().density;
        this.MAX_FLING_OVER_SCROLL = (int) (30.0f * f);
        this.MAX_OVER_RESISTANCE = (int) (f * 140.0f);
        this.mMinRotate = 35;
        this.mAnimDuring = ANIM_DURING;
        this.mMaxScale = MAX_SCALE;
        initCropLineRect();
        initCropRect();
    }

    @Override // android.view.View
    public void setOnClickListener(View.OnClickListener onClickListener) {
        super.setOnClickListener(onClickListener);
        this.mClickListener = onClickListener;
    }

    @Override // android.widget.ImageView
    public void setScaleType(ImageView.ScaleType scaleType) {
        if (scaleType == ImageView.ScaleType.MATRIX || scaleType == this.mScaleType) {
            return;
        }
        this.mScaleType = scaleType;
        initBase();
    }

    public ImageView.ScaleType getNewScaleType() {
        return this.mScaleType;
    }

    @Override // android.view.View
    public void setOnLongClickListener(View.OnLongClickListener onLongClickListener) {
        this.mLongClick = onLongClickListener;
    }

    public void setMaxScale(float f) {
        this.mMaxScale = f;
    }

    public void enable() {
        this.isEnable = true;
    }

    @Override // android.widget.ImageView
    public void setImageResource(int i) throws Resources.NotFoundException {
        Drawable drawable;
        try {
            drawable = getResources().getDrawable(i);
        } catch (Exception unused) {
            drawable = null;
        }
        setImageDrawable(drawable);
    }

    public Bitmap getOriginalBitmap() {
        return this.originalBitmap;
    }

    @Override // android.widget.ImageView
    public void setImageBitmap(Bitmap bitmap) {
        if (bitmap == null || bitmap.getWidth() == 0 || bitmap.getHeight() == 0) {
            return;
        }
        this.originalBitmap = bitmap;
        if (loadMaxSize == 0) {
            loadMaxSize = Math.max(bitmap.getWidth(), bitmap.getHeight());
        }
        float width = ((bitmap.getWidth() * 1.0f) / bitmap.getHeight()) * 1.0f;
        int width2 = bitmap.getWidth();
        int i = loadMaxSize;
        if (width2 > i) {
            bitmap = Bitmap.createScaledBitmap(bitmap, i, (int) (i / width), false);
        }
        int height = bitmap.getHeight();
        int i2 = loadMaxSize;
        if (height > i2) {
            bitmap = Bitmap.createScaledBitmap(bitmap, (int) (i2 * width), i2, false);
        }
        super.setImageBitmap(bitmap);
    }

    @Override // android.widget.ImageView
    public void setImageDrawable(Drawable drawable) {
        super.setImageDrawable(drawable);
        if (drawable == null) {
            this.hasDrawable = false;
            return;
        }
        if (hasSize(drawable)) {
            this.hasDrawable = true;
            if (this.originalBitmap == null) {
                if (drawable instanceof BitmapDrawable) {
                    this.originalBitmap = ((BitmapDrawable) drawable).getBitmap();
                } else if (drawable instanceof AnimationDrawable) {
                    Drawable frame = ((AnimationDrawable) drawable).getFrame(0);
                    if (frame instanceof BitmapDrawable) {
                        this.originalBitmap = ((BitmapDrawable) frame).getBitmap();
                    }
                }
            }
            onImageLoadListener onimageloadlistener = this.onImageLoadListener;
            if (onimageloadlistener != null) {
                onimageloadlistener.onImageLoaded(drawable.getIntrinsicWidth(), drawable.getIntrinsicHeight());
                this.onImageLoadListener = null;
            }
            Info info = this.restoreInfo;
            if (info != null) {
                this.mScaleType = info.getScaleType();
                this.mCropRect = this.restoreInfo.mWidgetRect;
                this.aspectX = (int) this.restoreInfo.mCropX;
                this.aspectY = (int) this.restoreInfo.mCropY;
                initBase();
                post(new Runnable() { // from class: com.ypx.imagepicker.widget.cropimage.CropImageView.1
                    @Override // java.lang.Runnable
                    public void run() {
                        CropImageView.this.restoreCrop();
                    }
                });
                return;
            }
            initBase();
        }
    }

    public void setRestoreInfo(Info info) {
        this.restoreInfo = info;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void restoreCrop() {
        Info info = this.restoreInfo;
        this.mTranslateX = 0;
        this.mTranslateY = 0;
        if (info == null || info.mImgRect == null) {
            return;
        }
        float fWidth = info.mImgRect.left + (info.mImgRect.width() / 2.0f);
        float fHeight = info.mImgRect.top + (info.mImgRect.height() / 2.0f);
        this.mScaleCenter.set(this.mImgRect.left + (this.mImgRect.width() / 2.0f), this.mImgRect.top + (this.mImgRect.height() / 2.0f));
        this.mRotateCenter.set(this.mScaleCenter);
        this.mAnimMatrix.postRotate(-this.mDegrees, this.mScaleCenter.x, this.mScaleCenter.y);
        this.mAnimMatrix.mapRect(this.mImgRect, this.mBaseRect);
        float fWidth2 = info.mImgRect.width() / this.mBaseRect.width();
        float fHeight2 = info.mImgRect.height() / this.mBaseRect.height();
        if (fWidth2 <= fHeight2) {
            fWidth2 = fHeight2;
        }
        this.mAnimMatrix.postRotate(this.mDegrees, this.mScaleCenter.x, this.mScaleCenter.y);
        this.mAnimMatrix.mapRect(this.mImgRect, this.mBaseRect);
        this.mDegrees %= 360.0f;
        this.mTranslate.withTranslate(0, 0, (int) (fWidth - this.mScaleCenter.x), (int) (fHeight - this.mScaleCenter.y));
        this.mTranslate.withScale(this.mScale, fWidth2);
        this.mTranslate.withRotate((int) this.mDegrees, (int) info.mDegrees, (this.mAnimDuring * 2) / 3);
        this.mTranslate.start();
        this.restoreInfo = null;
    }

    public void setOnImageLoadListener(onImageLoadListener onimageloadlistener) {
        this.onImageLoadListener = onimageloadlistener;
    }

    private boolean hasSize(Drawable drawable) {
        return (drawable.getIntrinsicHeight() > 0 && drawable.getIntrinsicWidth() > 0) || (drawable.getMinimumWidth() > 0 && drawable.getMinimumHeight() > 0) || (drawable.getBounds().width() > 0 && drawable.getBounds().height() > 0);
    }

    private static int getDrawableWidth(Drawable drawable) {
        int intrinsicWidth = drawable.getIntrinsicWidth();
        if (intrinsicWidth <= 0) {
            intrinsicWidth = drawable.getMinimumWidth();
        }
        return intrinsicWidth <= 0 ? drawable.getBounds().width() : intrinsicWidth;
    }

    private static int getDrawableHeight(Drawable drawable) {
        int intrinsicHeight = drawable.getIntrinsicHeight();
        if (intrinsicHeight <= 0) {
            intrinsicHeight = drawable.getMinimumHeight();
        }
        return intrinsicHeight <= 0 ? drawable.getBounds().height() : intrinsicHeight;
    }

    public void initBase() {
        if (this.hasDrawable && this.isKnowSize) {
            this.mBaseMatrix.reset();
            this.mAnimMatrix.reset();
            this.isZoomUp = false;
            Drawable drawable = getDrawable();
            int width = getWidth();
            int height = getHeight();
            int drawableWidth = getDrawableWidth(drawable);
            int drawableHeight = getDrawableHeight(drawable);
            float f = drawableWidth;
            float f2 = drawableHeight;
            this.mBaseRect.set(0.0f, 0.0f, f, f2);
            int i = (width - drawableWidth) / 2;
            int i2 = (height - drawableHeight) / 2;
            this.baseScale = Math.min(drawableWidth > width ? width / f : 1.0f, drawableHeight > height ? height / f2 : 1.0f);
            this.mBaseMatrix.reset();
            this.mBaseMatrix.postTranslate(i, i2);
            Matrix matrix = this.mBaseMatrix;
            float f3 = this.baseScale;
            matrix.postScale(f3, f3, this.mScreenCenter.x, this.mScreenCenter.y);
            this.mBaseMatrix.mapRect(this.mBaseRect);
            this.mScaleCenter.set(this.mScreenCenter);
            this.mRotateCenter.set(this.mScaleCenter);
            executeTranslate();
            switch (AnonymousClass10.$SwitchMap$android$widget$ImageView$ScaleType[this.mScaleType.ordinal()]) {
                case 1:
                    initCenter();
                    break;
                case 2:
                    initCenterCrop();
                    break;
                case 3:
                    initCenterInside();
                    break;
                case 4:
                    initFitCenter();
                    break;
                case 5:
                    initFitStart();
                    break;
                case 6:
                    initFitEnd();
                    break;
                case 7:
                    initFitXY();
                    break;
            }
        }
    }

    /* renamed from: com.ypx.imagepicker.widget.cropimage.CropImageView$10, reason: invalid class name */
    static /* synthetic */ class AnonymousClass10 {
        static final /* synthetic */ int[] $SwitchMap$android$widget$ImageView$ScaleType;

        static {
            int[] iArr = new int[ImageView.ScaleType.values().length];
            $SwitchMap$android$widget$ImageView$ScaleType = iArr;
            try {
                iArr[ImageView.ScaleType.CENTER.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                $SwitchMap$android$widget$ImageView$ScaleType[ImageView.ScaleType.CENTER_CROP.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                $SwitchMap$android$widget$ImageView$ScaleType[ImageView.ScaleType.CENTER_INSIDE.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                $SwitchMap$android$widget$ImageView$ScaleType[ImageView.ScaleType.FIT_CENTER.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                $SwitchMap$android$widget$ImageView$ScaleType[ImageView.ScaleType.FIT_START.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                $SwitchMap$android$widget$ImageView$ScaleType[ImageView.ScaleType.FIT_END.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                $SwitchMap$android$widget$ImageView$ScaleType[ImageView.ScaleType.FIT_XY.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
        }
    }

    private void initCenter() {
        this.mAnimMatrix.postScale(1.0f, 1.0f, this.mScreenCenter.x, this.mScreenCenter.y);
        executeTranslate();
        resetBase();
    }

    private void initCenterCrop() {
        float fMax = Math.max(this.mCropRect.width() / this.mImgRect.width(), this.mCropRect.height() / this.mImgRect.height());
        this.mScale = fMax;
        this.mAnimMatrix.postScale(fMax, fMax, this.mScreenCenter.x, this.mScreenCenter.y);
        executeTranslate();
        resetBase();
    }

    private void initCenterInside() {
        if (this.mCropRect.width() > this.mImgRect.width()) {
            initCenter();
        } else {
            initFitCenter();
        }
        float fWidth = this.mCropRect.width() / this.mImgRect.width();
        if (fWidth > this.mMaxScale) {
            this.mMaxScale = fWidth;
        }
    }

    private void initFitCenter() {
        float fWidth = this.mCropRect.width() / this.mImgRect.width();
        float fMin = Math.min(fWidth, this.mCropRect.height() / this.mImgRect.height());
        this.mScale = fMin;
        this.mAnimMatrix.postScale(fMin, fMin, this.mScreenCenter.x, this.mScreenCenter.y);
        executeTranslate();
        resetBase();
        if (fWidth > this.mMaxScale) {
            this.mMaxScale = fWidth;
        }
    }

    private void initFitStart() {
        initFitCenter();
        float f = -this.mImgRect.top;
        this.mAnimMatrix.postTranslate(0.0f, f);
        executeTranslate();
        resetBase();
        this.mTranslateY = (int) (this.mTranslateY + f);
    }

    private void initFitEnd() {
        initFitCenter();
        float f = this.mCropRect.bottom - this.mImgRect.bottom;
        this.mTranslateY = (int) (this.mTranslateY + f);
        this.mAnimMatrix.postTranslate(0.0f, f);
        executeTranslate();
        resetBase();
    }

    private void initFitXY() {
        this.mAnimMatrix.postScale(this.mCropRect.width() / this.mImgRect.width(), this.mCropRect.height() / this.mImgRect.height(), this.mScreenCenter.x, this.mScreenCenter.y);
        executeTranslate();
        resetBase();
    }

    private void resetBase() {
        Drawable drawable = getDrawable();
        this.mBaseRect.set(0.0f, 0.0f, getDrawableWidth(drawable), getDrawableHeight(drawable));
        this.mBaseMatrix.set(this.mSynthesisMatrix);
        this.mBaseMatrix.mapRect(this.mBaseRect);
        this.mScale = 1.0f;
        this.mTranslateX = 0;
        this.mTranslateY = 0;
        this.mAnimMatrix.reset();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void executeTranslate() {
        this.mSynthesisMatrix.set(this.mBaseMatrix);
        this.mSynthesisMatrix.postConcat(this.mAnimMatrix);
        setImageMatrix(this.mSynthesisMatrix);
        this.mAnimMatrix.mapRect(this.mImgRect, this.mBaseRect);
        this.imgLargeWidth = this.mImgRect.width() >= this.mCropRect.width();
        this.imgLargeHeight = this.mImgRect.height() >= this.mCropRect.height();
    }

    public void setCropRatio(int i, int i2) {
        this.aspectX = i;
        this.aspectY = i2;
        ValueAnimator valueAnimator = this.cropAnim;
        if (valueAnimator != null && valueAnimator.isRunning()) {
            this.cropAnim.cancel();
        }
        if (i <= 0 || i2 <= 0) {
            this.mCropRect.set(0.0f, 0.0f, getWidth(), getHeight());
            this.mScaleType = ImageView.ScaleType.CENTER_INSIDE;
            initBase();
            invalidate();
            return;
        }
        this.mScaleType = ImageView.ScaleType.CENTER_CROP;
        resetCropSize(getWidth(), getHeight());
    }

    public boolean isEditing() {
        return this.isShowLine;
    }

    public void setCropMargin(int i) {
        this.cropMargin = i;
    }

    public int getCropWidth() {
        return (int) this.mCropRect.width();
    }

    public int getCropHeight() {
        return (int) this.mCropRect.height();
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0029  */
    /* JADX WARN: Removed duplicated region for block: B:17:0x0045  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private void resetCropSize(int i, int i2) {
        int i3;
        float f;
        float f2 = i;
        float f3 = i2;
        int i4 = this.aspectY;
        float f4 = 0.0f;
        if (i4 != -1 && (i3 = this.aspectX) != -1) {
            float f5 = (i3 * 1.0f) / i4;
            float f6 = (f2 * 1.0f) / f3;
            if (i2 > i) {
                int i5 = this.cropMargin;
                f = ((f3 - (((i - (i5 * 2)) * 1.0f) / f5)) * 1.0f) / 2.0f;
                if (f5 < 1.0f) {
                    if (f5 >= 1.0f) {
                        f = 0.0f;
                    } else if (f5 > f6) {
                        f4 = i5;
                        f2 -= f4;
                        f3 -= f;
                    } else {
                        float f7 = i5;
                        f3 -= f7;
                        float f8 = (f2 - ((i2 - (i5 * 2)) * f5)) / 2.0f;
                        f2 -= f8;
                        f4 = f8;
                        f = f7;
                    }
                }
            }
            anim(f4, f, f2, f3);
            return;
        }
        this.mCropRect.set(0.0f, 0.0f, f2, f3);
        initBase();
    }

    @Override // android.view.View
    protected void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        this.isKnowSize = true;
        this.mScreenCenter.set(i / 2.0f, i2 / 2.0f);
        resetCropSize(i, i2);
        setImageDrawable(getDrawable());
    }

    public void setRotateEnable(boolean z) {
        this.isRotateEnable = z;
    }

    private void initCropRect() {
        Paint paint = new Paint();
        this.cropRectPaint = paint;
        paint.setStrokeWidth(dp(2.0f));
        this.cropRectPaint.setColor(-1);
        this.cropRectPaint.setAntiAlias(true);
        this.cropRectPaint.setStyle(Paint.Style.STROKE);
        this.cropRectPaint.setDither(true);
        initMaskPaint();
    }

    private void initCropLineRect() {
        Paint paint = new Paint();
        this.linePaint = paint;
        paint.setColor(-1);
        this.linePaint.setAntiAlias(true);
        this.linePaint.setStrokeWidth(dp(0.5f));
        this.linePaint.setStyle(Paint.Style.FILL);
        Paint paint2 = new Paint();
        this.cropStrokePaint = paint2;
        paint2.setColor(-1);
        this.cropStrokePaint.setAntiAlias(true);
        this.cropStrokePaint.setStrokeCap(Paint.Cap.ROUND);
        this.cropStrokePaint.setStrokeWidth(dp(4.0f));
        this.cropStrokePaint.setStyle(Paint.Style.STROKE);
    }

    private void initMaskPaint() {
        Paint paint = new Paint();
        this.maskPaint = paint;
        paint.setColor(Color.parseColor("#a0000000"));
        this.maskPaint.setAntiAlias(true);
        this.maskPaint.setStyle(Paint.Style.FILL);
    }

    private void drawStrokeLine(Canvas canvas) {
        int iDp = dp(30.0f);
        float f = this.mCropRect.left;
        float fDp = this.mCropRect.top + dp(1.0f);
        float fWidth = this.mCropRect.width();
        float fHeight = this.mCropRect.height() - dp(2.0f);
        float f2 = iDp;
        float f3 = f2 + f;
        canvas.drawLine(f, fDp, f3, fDp, this.cropStrokePaint);
        float f4 = fDp + f2;
        canvas.drawLine(f, fDp, f, f4, this.cropStrokePaint);
        float f5 = fDp + fHeight;
        float f6 = f5 - f2;
        canvas.drawLine(f, f5, f, f6, this.cropStrokePaint);
        canvas.drawLine(f, f5, f3, f5, this.cropStrokePaint);
        float f7 = f + fWidth;
        float f8 = f7 - f2;
        canvas.drawLine(f7, fDp, f8, fDp, this.cropStrokePaint);
        canvas.drawLine(f7, fDp, f7, f4, this.cropStrokePaint);
        canvas.drawLine(f7, f5, f8, f5, this.cropStrokePaint);
        canvas.drawLine(f7, f5, f7, f6, this.cropStrokePaint);
    }

    public void setCircle(boolean z) {
        this.isCircle = z;
        invalidate();
    }

    public void setShowImageRectLine(boolean z) {
        this.isShowImageRectLine = z;
        invalidate();
    }

    public void setCanShowTouchLine(boolean z) {
        this.canShowTouchLine = z;
        invalidate();
    }

    @Override // android.widget.ImageView, android.view.View
    protected void onDraw(Canvas canvas) {
        int iWidth;
        int iHeight;
        int i;
        int i2;
        try {
            super.onDraw(canvas);
            if (this.isShowLine && this.canShowTouchLine && !this.isCircle) {
                if (this.isShowImageRectLine) {
                    i = (int) (this.mImgRect.left > this.mCropRect.left ? this.mImgRect : this.mCropRect).left;
                    i2 = (int) (((float) ((int) this.mImgRect.top)) > this.mCropRect.top ? this.mImgRect : this.mCropRect).top;
                    iWidth = ((int) (this.mImgRect.right < this.mCropRect.right ? this.mImgRect : this.mCropRect).right) - i;
                    iHeight = ((int) (this.mImgRect.bottom < this.mCropRect.bottom ? this.mImgRect : this.mCropRect).bottom) - i2;
                } else {
                    iWidth = (int) this.mCropRect.width();
                    iHeight = (int) this.mCropRect.height();
                    i = (int) this.mCropRect.left;
                    i2 = (int) this.mCropRect.top;
                }
                int i3 = i;
                int i4 = iWidth;
                int i5 = iHeight;
                float f = i3;
                float f2 = f + (i4 / 3.0f);
                float f3 = i2;
                float f4 = i2 + i5;
                canvas.drawLine(f2, f3, f2, f4, this.linePaint);
                float f5 = f + ((i4 * 2) / 3.0f);
                canvas.drawLine(f5, f3, f5, f4, this.linePaint);
                float f6 = f3 + (i5 / 3.0f);
                float f7 = i3 + i4;
                canvas.drawLine(f, f6, f7, f6, this.linePaint);
                float f8 = f3 + ((i5 * 2) / 3.0f);
                canvas.drawLine(f, f8, f7, f8, this.linePaint);
            }
            if (!this.isShowCropRect || this.aspectY <= 0 || this.aspectX <= 0) {
                return;
            }
            getDrawingRect(this.viewDrawingRect);
            this.path.reset();
            if (this.isCircle) {
                this.path.addCircle(this.mCropRect.left + (this.mCropRect.width() / 2.0f), this.mCropRect.top + (this.mCropRect.height() / 2.0f), this.mCropRect.width() / 2.0f, Path.Direction.CW);
            } else {
                drawStrokeLine(canvas);
                this.path.addRect(this.mCropRect.left, this.mCropRect.top, this.mCropRect.right, this.mCropRect.bottom, Path.Direction.CW);
            }
            canvas.clipPath(this.path, Region.Op.DIFFERENCE);
            canvas.drawRect(this.viewDrawingRect, this.maskPaint);
            canvas.drawPath(this.path, this.cropRectPaint);
        } catch (Exception unused) {
            loadMaxSize = (int) (loadMaxSize * 0.8d);
            setImageBitmap(this.originalBitmap);
        }
    }

    @Override // android.view.View
    public void draw(Canvas canvas) {
        RectF rectF = this.mClip;
        if (rectF != null) {
            canvas.clipRect(rectF);
            this.mClip = null;
        }
        super.draw(canvas);
    }

    @Override // android.view.View
    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        if (this.isEnable) {
            int actionMasked = motionEvent.getActionMasked();
            if (motionEvent.getPointerCount() >= 2) {
                this.hasMultiTouch = true;
            }
            this.mDetector.onTouchEvent(motionEvent);
            if (this.isRotateEnable) {
                this.mRotateDetector.onTouchEvent(motionEvent);
            }
            this.mScaleDetector.onTouchEvent(motionEvent);
            if (actionMasked == 0) {
                this.isShowLine = true;
                invalidate();
            } else if (actionMasked == 1 || actionMasked == 3) {
                onUp();
                this.isShowLine = false;
                invalidate();
            }
            return true;
        }
        return super.dispatchTouchEvent(motionEvent);
    }

    private void onUp() {
        if (this.mTranslate.isRunning) {
            return;
        }
        if (this.canRotate || this.mDegrees % 90.0f != 0.0f) {
            float f = this.mDegrees;
            float f2 = ((int) (f / 90.0f)) * 90;
            float f3 = f % 90.0f;
            if (f3 > 45.0f) {
                f2 += 90.0f;
            } else if (f3 < -45.0f) {
                f2 -= 90.0f;
            }
            this.mTranslate.withRotate((int) f, (int) f2);
            this.mDegrees = f2;
        }
        if (this.isBounceEnable) {
            float fWidth = (this.mImgRect.left * 1.0f) + (this.mImgRect.width() / 2.0f);
            float fHeight = (this.mImgRect.top * 1.0f) + (this.mImgRect.height() / 2.0f);
            this.mRotateCenter.set(fWidth, fHeight);
            float f4 = this.mScale;
            if (f4 < 1.0f) {
                this.mTranslate.withScale(f4, 1.0f);
                this.mScale = 1.0f;
            } else {
                float f5 = this.mMaxScale;
                if (f4 > f5) {
                    this.mTranslate.withScale(f4, f5);
                    this.mScale = this.mMaxScale;
                }
            }
            this.mScaleCenter.set(fWidth, fHeight);
            this.mTranslateX = 0;
            this.mTranslateY = 0;
            this.mTmpMatrix.reset();
            this.mTmpMatrix.postTranslate(-this.mBaseRect.left, -this.mBaseRect.top);
            this.mTmpMatrix.postTranslate(fWidth - (this.mBaseRect.width() / 2.0f), fHeight - (this.mBaseRect.height() / 2.0f));
            Matrix matrix = this.mTmpMatrix;
            float f6 = this.mScale;
            matrix.postScale(f6, f6, this.mScaleCenter.x, this.mScaleCenter.y);
            this.mTmpMatrix.postRotate(this.mDegrees, fWidth, fHeight);
            this.mTmpMatrix.mapRect(this.mTmpRect, this.mBaseRect);
            doTranslateReset(this.mTmpRect);
            this.mTranslate.start();
        }
    }

    public void setBounceEnable(boolean z) {
        this.isBounceEnable = z;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void doTranslateReset(RectF rectF) {
        float f;
        float f2;
        int i;
        float f3;
        float f4;
        int iWidth = (int) this.mCropRect.width();
        int iHeight = (int) this.mCropRect.height();
        int i2 = 0;
        if (rectF.width() > iWidth) {
            if (rectF.left > this.mCropRect.left) {
                f = rectF.left;
                f2 = this.mCropRect.left;
            } else {
                if (rectF.right < this.mCropRect.right) {
                    f = rectF.right;
                    f2 = this.mCropRect.right;
                }
                i = 0;
            }
            i = (int) (f - f2);
        } else if (isImageCenterWidth(rectF)) {
            i = 0;
        } else if (this.aspectX > 0 && this.aspectY > 0) {
            f = rectF.left;
            f2 = this.mCropRect.left;
            i = (int) (f - f2);
        } else {
            i = -((int) (((this.mCropRect.width() - rectF.width()) / 2.0f) - rectF.left));
        }
        if (rectF.height() > iHeight) {
            if (rectF.top > this.mCropRect.top) {
                f3 = rectF.top;
                f4 = this.mCropRect.top;
            } else if (rectF.bottom < this.mCropRect.bottom) {
                f3 = rectF.bottom;
                f4 = this.mCropRect.bottom;
            }
            i2 = (int) (f3 - f4);
        } else if (!isImageCenterHeight(rectF)) {
            if (this.aspectX > 0 && this.aspectY > 0) {
                f3 = rectF.top;
                f4 = this.mCropRect.top;
                i2 = (int) (f3 - f4);
            } else {
                i2 = -((int) (((this.mCropRect.height() - rectF.height()) / 2.0f) - rectF.top));
            }
        }
        if (i == 0 && i2 == 0) {
            return;
        }
        if (!this.mTranslate.mFlingScroller.isFinished()) {
            this.mTranslate.mFlingScroller.abortAnimation();
        }
        this.mTranslate.withTranslate(this.mTranslateX, this.mTranslateY, -i, -i2);
    }

    private boolean isImageCenterHeight(RectF rectF) {
        return Math.abs(((float) Math.round(rectF.top)) - ((this.mCropRect.height() - rectF.height()) / 2.0f)) < 1.0f;
    }

    private boolean isImageCenterWidth(RectF rectF) {
        return Math.abs(((float) Math.round(rectF.left)) - ((this.mCropRect.width() - rectF.width()) / 2.0f)) < 1.0f;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public float resistanceScrollByX(float f, float f2) {
        return f2 * (Math.abs(Math.abs(f) - this.MAX_OVER_RESISTANCE) / this.MAX_OVER_RESISTANCE);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public float resistanceScrollByY(float f, float f2) {
        return f2 * (Math.abs(Math.abs(f) - this.MAX_OVER_RESISTANCE) / this.MAX_OVER_RESISTANCE);
    }

    private void mapRect(RectF rectF, RectF rectF2, RectF rectF3) {
        float f = rectF.left > rectF2.left ? rectF.left : rectF2.left;
        float f2 = rectF.right < rectF2.right ? rectF.right : rectF2.right;
        if (f > f2) {
            rectF3.set(0.0f, 0.0f, 0.0f, 0.0f);
            return;
        }
        float f3 = rectF.top > rectF2.top ? rectF.top : rectF2.top;
        float f4 = rectF.bottom < rectF2.bottom ? rectF.bottom : rectF2.bottom;
        if (f3 > f4) {
            rectF3.set(0.0f, 0.0f, 0.0f, 0.0f);
        } else {
            rectF3.set(f, f3, f2, f4);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void checkRect() {
        if (this.hasOverTranslate) {
            return;
        }
        mapRect(this.mCropRect, this.mImgRect, this.mCommonRect);
    }

    public boolean canScrollHorizontallySelf(float f) {
        if (this.mImgRect.width() <= this.mCropRect.width()) {
            return false;
        }
        if (f >= 0.0f || Math.round(this.mImgRect.left) - f < this.mCropRect.left) {
            return f <= 0.0f || ((float) Math.round(this.mImgRect.right)) - f > this.mCropRect.right;
        }
        return false;
    }

    public boolean canScrollVerticallySelf(float f) {
        if (this.mImgRect.height() <= this.mCropRect.height()) {
            return false;
        }
        if (f >= 0.0f || Math.round(this.mImgRect.top) - f < this.mCropRect.top) {
            return f <= 0.0f || ((float) Math.round(this.mImgRect.bottom)) - f > this.mCropRect.bottom;
        }
        return false;
    }

    @Override // android.view.View
    public boolean canScrollHorizontally(int i) {
        if (!this.isEnable) {
            return super.canScrollHorizontally(i);
        }
        if (this.hasMultiTouch) {
            return true;
        }
        return canScrollHorizontallySelf(i);
    }

    @Override // android.view.View
    public boolean canScrollVertically(int i) {
        if (!this.isEnable) {
            return super.canScrollVertically(i);
        }
        if (this.hasMultiTouch) {
            return true;
        }
        return canScrollVerticallySelf(i);
    }

    private class InterpolatorProxy implements Interpolator {
        private Interpolator mTarget;

        private InterpolatorProxy() {
            this.mTarget = new DecelerateInterpolator();
        }

        void setTargetInterpolator(Interpolator interpolator) {
            this.mTarget = interpolator;
        }

        @Override // android.animation.TimeInterpolator
        public float getInterpolation(float f) {
            Interpolator interpolator = this.mTarget;
            return interpolator != null ? interpolator.getInterpolation(f) : f;
        }
    }

    private class Transform implements Runnable {
        ClipCalculate C;
        boolean isRunning;
        RectF mClipRect = new RectF();
        Scroller mClipScroller;
        OverScroller mFlingScroller;
        InterpolatorProxy mInterpolatorProxy;
        int mLastFlingX;
        int mLastFlingY;
        int mLastTranslateX;
        int mLastTranslateY;
        Scroller mRotateScroller;
        Scroller mScaleScroller;
        OverScroller mTranslateScroller;

        Transform() {
            this.mInterpolatorProxy = new InterpolatorProxy();
            Context context = CropImageView.this.getContext();
            this.mTranslateScroller = new OverScroller(context, this.mInterpolatorProxy);
            this.mScaleScroller = new Scroller(context, this.mInterpolatorProxy);
            this.mFlingScroller = new OverScroller(context, this.mInterpolatorProxy);
            this.mClipScroller = new Scroller(context, this.mInterpolatorProxy);
            this.mRotateScroller = new Scroller(context, this.mInterpolatorProxy);
        }

        public void setInterpolator(Interpolator interpolator) {
            this.mInterpolatorProxy.setTargetInterpolator(interpolator);
        }

        void withTranslate(int i, int i2, int i3, int i4) {
            this.mLastTranslateX = 0;
            this.mLastTranslateY = 0;
            this.mTranslateScroller.startScroll(i, i2, i3, i4, CropImageView.this.mAnimDuring);
        }

        void withScale(float f, float f2) {
            this.mScaleScroller.startScroll((int) (f * 10000.0f), 0, (int) ((f2 - f) * 10000.0f), 0, CropImageView.this.mAnimDuring);
        }

        void withRotate(int i, int i2) {
            this.mRotateScroller.startScroll(i, 0, i2 - i, 0, CropImageView.this.mAnimDuring);
        }

        void withRotate(int i, int i2, int i3) {
            this.mRotateScroller.startScroll(i, 0, i2 - i, 0, i3);
        }

        void withFling(float f, float f2) {
            int i;
            int i2;
            int i3;
            int i4;
            this.mLastFlingX = f < 0.0f ? Integer.MAX_VALUE : 0;
            RectF rectF = CropImageView.this.mImgRect;
            int iAbs = (int) (f > 0.0f ? Math.abs(rectF.left) : rectF.right - CropImageView.this.mCropRect.right);
            if (f < 0.0f) {
                iAbs = Integer.MAX_VALUE - iAbs;
            }
            int i5 = f < 0.0f ? iAbs : 0;
            int i6 = f < 0.0f ? Integer.MAX_VALUE : iAbs;
            if (f < 0.0f) {
                iAbs = Integer.MAX_VALUE - i5;
            }
            this.mLastFlingY = f2 < 0.0f ? Integer.MAX_VALUE : 0;
            RectF rectF2 = CropImageView.this.mImgRect;
            int iAbs2 = (int) (f2 > 0.0f ? Math.abs(rectF2.top - CropImageView.this.mCropRect.top) : rectF2.bottom - CropImageView.this.mCropRect.bottom);
            if (f2 < 0.0f) {
                iAbs2 = Integer.MAX_VALUE - iAbs2;
            }
            int i7 = f2 < 0.0f ? iAbs2 : 0;
            int i8 = f2 < 0.0f ? Integer.MAX_VALUE : iAbs2;
            if (f2 < 0.0f) {
                iAbs2 = Integer.MAX_VALUE - i7;
            }
            if (f == 0.0f) {
                i = 0;
                i2 = 0;
            } else {
                i = i5;
                i2 = i6;
            }
            if (f2 == 0.0f) {
                i3 = 0;
                i4 = 0;
            } else {
                i3 = i7;
                i4 = i8;
            }
            this.mFlingScroller.fling(this.mLastFlingX, this.mLastFlingY, (int) f, (int) f2, i, i2, i3, i4, Math.abs(iAbs) < CropImageView.this.MAX_FLING_OVER_SCROLL * 2 ? 0 : CropImageView.this.MAX_FLING_OVER_SCROLL, Math.abs(iAbs2) >= CropImageView.this.MAX_FLING_OVER_SCROLL * 2 ? CropImageView.this.MAX_FLING_OVER_SCROLL : 0);
        }

        void start() {
            this.isRunning = true;
            postExecute();
        }

        void stop() {
            CropImageView.this.removeCallbacks(this);
            this.mTranslateScroller.abortAnimation();
            this.mScaleScroller.abortAnimation();
            this.mFlingScroller.abortAnimation();
            this.mRotateScroller.abortAnimation();
            this.isRunning = false;
        }

        @Override // java.lang.Runnable
        public void run() {
            boolean z;
            if (this.isRunning) {
                boolean z2 = true;
                boolean z3 = false;
                if (this.mScaleScroller.computeScrollOffset()) {
                    CropImageView.this.mScale = this.mScaleScroller.getCurrX() / 10000.0f;
                    z = false;
                } else {
                    z = true;
                }
                if (this.mTranslateScroller.computeScrollOffset()) {
                    int currX = this.mTranslateScroller.getCurrX() - this.mLastTranslateX;
                    int currY = this.mTranslateScroller.getCurrY() - this.mLastTranslateY;
                    CropImageView.access$2012(CropImageView.this, currX);
                    CropImageView.access$2512(CropImageView.this, currY);
                    this.mLastTranslateX = this.mTranslateScroller.getCurrX();
                    this.mLastTranslateY = this.mTranslateScroller.getCurrY();
                    z = false;
                }
                if (this.mFlingScroller.computeScrollOffset()) {
                    int currX2 = this.mFlingScroller.getCurrX() - this.mLastFlingX;
                    int currY2 = this.mFlingScroller.getCurrY() - this.mLastFlingY;
                    this.mLastFlingX = this.mFlingScroller.getCurrX();
                    this.mLastFlingY = this.mFlingScroller.getCurrY();
                    CropImageView.access$2012(CropImageView.this, currX2);
                    CropImageView.access$2512(CropImageView.this, currY2);
                    z = false;
                }
                if (this.mRotateScroller.computeScrollOffset()) {
                    CropImageView.this.mDegrees = this.mRotateScroller.getCurrX();
                    z = false;
                }
                if (this.mClipScroller.computeScrollOffset() || CropImageView.this.mClip != null) {
                    float currX3 = this.mClipScroller.getCurrX() / 10000.0f;
                    float currY3 = this.mClipScroller.getCurrY() / 10000.0f;
                    CropImageView.this.mTmpMatrix.setScale(currX3, currY3, (CropImageView.this.mImgRect.left + CropImageView.this.mImgRect.right) / 2.0f, this.C.calculateTop());
                    CropImageView.this.mTmpMatrix.mapRect(this.mClipRect, CropImageView.this.mImgRect);
                    if (currX3 == 1.0f) {
                        this.mClipRect.left = CropImageView.this.mCropRect.left;
                        this.mClipRect.right = CropImageView.this.mCropRect.right;
                    }
                    if (currY3 == 1.0f) {
                        this.mClipRect.top = CropImageView.this.mCropRect.top;
                        this.mClipRect.bottom = CropImageView.this.mCropRect.bottom;
                    }
                    CropImageView.this.mClip = this.mClipRect;
                }
                if (!z) {
                    applyAnim();
                    postExecute();
                } else {
                    this.isRunning = false;
                    if (CropImageView.this.aspectX > 0 && CropImageView.this.aspectY > 0) {
                        return;
                    }
                    if (CropImageView.this.imgLargeWidth) {
                        if (CropImageView.this.mImgRect.left > 0.0f) {
                            CropImageView cropImageView = CropImageView.this;
                            CropImageView.access$2024(cropImageView, cropImageView.mCropRect.left);
                        } else if (CropImageView.this.mImgRect.right < CropImageView.this.mCropRect.width()) {
                            CropImageView cropImageView2 = CropImageView.this;
                            CropImageView.access$2020(cropImageView2, (int) (cropImageView2.mCropRect.width() - CropImageView.this.mImgRect.right));
                        }
                        z3 = true;
                    }
                    if (!CropImageView.this.imgLargeHeight) {
                        z2 = z3;
                    } else if (CropImageView.this.mImgRect.top > 0.0f) {
                        CropImageView cropImageView3 = CropImageView.this;
                        CropImageView.access$2524(cropImageView3, cropImageView3.mCropRect.top);
                    } else if (CropImageView.this.mImgRect.bottom < CropImageView.this.mCropRect.height()) {
                        CropImageView cropImageView4 = CropImageView.this;
                        CropImageView.access$2520(cropImageView4, (int) (cropImageView4.mCropRect.height() - CropImageView.this.mImgRect.bottom));
                    }
                    if (z2) {
                        applyAnim();
                    }
                    CropImageView.this.invalidate();
                }
                if (CropImageView.this.mCompleteCallBack != null) {
                    CropImageView.this.mCompleteCallBack.run();
                    CropImageView.this.mCompleteCallBack = null;
                }
            }
        }

        private void applyAnim() {
            CropImageView.this.mAnimMatrix.reset();
            CropImageView.this.mAnimMatrix.postTranslate(-CropImageView.this.mBaseRect.left, -CropImageView.this.mBaseRect.top);
            CropImageView.this.mAnimMatrix.postTranslate(CropImageView.this.mRotateCenter.x, CropImageView.this.mRotateCenter.y);
            CropImageView.this.mAnimMatrix.postTranslate((-CropImageView.this.mBaseRect.width()) / 2.0f, (-CropImageView.this.mBaseRect.height()) / 2.0f);
            CropImageView.this.mAnimMatrix.postRotate(CropImageView.this.mDegrees, CropImageView.this.mRotateCenter.x, CropImageView.this.mRotateCenter.y);
            CropImageView.this.mAnimMatrix.postScale(CropImageView.this.mScale, CropImageView.this.mScale, CropImageView.this.mScaleCenter.x, CropImageView.this.mScaleCenter.y);
            CropImageView.this.mAnimMatrix.postTranslate(CropImageView.this.mTranslateX, CropImageView.this.mTranslateY);
            CropImageView.this.executeTranslate();
        }

        private void postExecute() {
            if (this.isRunning) {
                CropImageView.this.post(this);
            }
        }
    }

    public Info getInfo() {
        return new Info(this.mImgRect, this.mCropRect, this.mDegrees, this.mScaleType.name(), this.aspectX, this.aspectY, getTranslateX(), getTranslateY(), getScale());
    }

    public void rotate(float f) {
        this.mDegrees += f;
        this.mAnimMatrix.postRotate(f, (int) (this.mCropRect.left + (this.mCropRect.width() / 2.0f)), (int) (this.mCropRect.top + (this.mCropRect.height() / 2.0f)));
        executeTranslate();
    }

    public Bitmap generateCropBitmapFromView(int i) {
        ((Activity) getContext()).runOnUiThread(new Runnable() { // from class: com.ypx.imagepicker.widget.cropimage.CropImageView.6
            @Override // java.lang.Runnable
            public void run() {
                CropImageView.this.setShowImageRectLine(false);
                CropImageView.this.isShowCropRect = false;
                CropImageView.this.invalidate();
            }
        });
        Bitmap viewBitmap = PBitmapUtils.getViewBitmap(this);
        try {
            Bitmap bitmapCreateBitmap = Bitmap.createBitmap(viewBitmap, (int) this.mCropRect.left, (int) this.mCropRect.top, (int) this.mCropRect.width(), (int) this.mCropRect.height());
            return this.isCircle ? createCircleBitmap(bitmapCreateBitmap, i) : bitmapCreateBitmap;
        } catch (Exception unused) {
            return viewBitmap;
        }
    }

    public Bitmap generateCropBitmap() {
        float f;
        float f2;
        float f3;
        float f4;
        if (this.originalBitmap == null) {
            return null;
        }
        float fAbs = Math.abs(getTranslateX());
        float fAbs2 = Math.abs(getTranslateY());
        float f5 = this.mScale;
        float width = this.originalBitmap.getWidth();
        float height = this.originalBitmap.getHeight();
        float f6 = (width * 1.0f) / (height * 1.0f);
        float fWidth = this.mCropRect.width();
        float fHeight = this.mCropRect.height();
        float f7 = (fWidth * 1.0f) / (fHeight * 1.0f);
        if (f6 < f7) {
            f4 = width / f5;
            f3 = f4 / f7;
            float f8 = fWidth * f5 * 1.0f;
            f = (fAbs * width) / f8;
            f2 = (fAbs2 * width) / f8;
        } else {
            float f9 = height / f5;
            float f10 = fHeight * f5 * 1.0f;
            f = (fAbs * height) / f10;
            f2 = (fAbs2 * height) / f10;
            f3 = f9;
            f4 = f7 * f9;
        }
        if (f + f4 > width) {
            f = width - f4;
            if (f < 0.0f) {
                f = 0.0f;
            }
        }
        if (f2 + f3 > height) {
            f2 = height - f3;
            if (f2 < 0.0f) {
                f2 = 0.0f;
            }
        }
        try {
            Bitmap bitmapCreateBitmap = Bitmap.createBitmap(this.originalBitmap, (int) f, (int) f2, (int) f4, (int) f3);
            return this.isCircle ? createCircleBitmap(bitmapCreateBitmap, 0) : bitmapCreateBitmap;
        } catch (Exception unused) {
            return generateCropBitmapFromView(ViewCompat.MEASURED_STATE_MASK);
        }
    }

    public void setShowCropRect(boolean z) {
        this.isShowCropRect = z;
        invalidate();
    }

    private Bitmap createCircleBitmap(Bitmap bitmap, int i) {
        int width = bitmap.getWidth();
        Paint paint = new Paint();
        paint.setAntiAlias(true);
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(bitmap.getWidth(), bitmap.getHeight(), Bitmap.Config.ARGB_8888);
        Canvas canvas = new Canvas(bitmapCreateBitmap);
        if (i != 0) {
            paint.setColor(i);
        }
        float f = width / 2;
        canvas.drawCircle(f, f, f, paint);
        if (i == 0) {
            paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.SRC_IN));
        } else {
            paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.SRC_ATOP));
        }
        canvas.drawBitmap(bitmap, 0.0f, 0.0f, paint);
        return bitmapCreateBitmap;
    }

    public float getTranslateX() {
        return this.mImgRect.left - this.mCropRect.left;
    }

    public float getTranslateY() {
        return this.mImgRect.top - this.mCropRect.top;
    }

    public float getScale() {
        float f = this.mScale;
        if (f <= 1.0f) {
            return 1.0f;
        }
        return f;
    }

    public int dp(float f) {
        return (int) ((f * getContext().getResources().getDisplayMetrics().density) + 0.5d);
    }

    private void anim(final float f, final float f2, final float f3, final float f4) {
        final float f5 = this.mCropRect.left;
        final float f6 = this.mCropRect.top;
        final float f7 = this.mCropRect.right;
        final float f8 = this.mCropRect.bottom;
        if (f7 == 0.0f || f8 == 0.0f || (f5 == f && f8 == f4 && f7 == f3 && f6 == f2)) {
            this.mCropRect.set(f, f2, f3, f4);
            initBase();
            invalidate();
            return;
        }
        if (this.cropAnim == null) {
            ValueAnimator duration = ObjectAnimator.ofFloat(0.0f, 1.0f).setDuration(400L);
            this.cropAnim = duration;
            duration.setInterpolator(new DecelerateInterpolator());
        }
        this.cropAnim.removeAllUpdateListeners();
        this.cropAnim.removeAllListeners();
        this.cropAnim.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.ypx.imagepicker.widget.cropimage.CropImageView.7
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public void onAnimationUpdate(ValueAnimator valueAnimator) {
                float fFloatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                RectF rectF = CropImageView.this.mCropRect;
                float f9 = f;
                float f10 = f5;
                rectF.left = ((f9 - f10) * fFloatValue) + f10;
                RectF rectF2 = CropImageView.this.mCropRect;
                float f11 = f2;
                float f12 = f6;
                rectF2.top = ((f11 - f12) * fFloatValue) + f12;
                RectF rectF3 = CropImageView.this.mCropRect;
                float f13 = f3;
                float f14 = f7;
                rectF3.right = ((f13 - f14) * fFloatValue) + f14;
                RectF rectF4 = CropImageView.this.mCropRect;
                float f15 = f4;
                float f16 = f8;
                rectF4.bottom = ((f15 - f16) * fFloatValue) + f16;
                CropImageView.this.isShowLine = fFloatValue < 1.0f;
                CropImageView.this.initBase();
                CropImageView.this.invalidate();
            }
        });
        this.cropAnim.addListener(new AnimatorListenerAdapter() { // from class: com.ypx.imagepicker.widget.cropimage.CropImageView.8
            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public void onAnimationEnd(Animator animator) {
                super.onAnimationEnd(animator);
                CropImageView.this.initBase();
                CropImageView.this.invalidate();
            }
        });
        this.cropAnim.start();
    }

    public void changeSize(boolean z, final int i, final int i2) {
        if (z) {
            final int width = getWidth();
            final int height = getHeight();
            ValueAnimator duration = ValueAnimator.ofFloat(0.0f, 1.0f).setDuration(200L);
            duration.setInterpolator(new DecelerateInterpolator());
            duration.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.ypx.imagepicker.widget.cropimage.CropImageView.9
                @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                public void onAnimationUpdate(ValueAnimator valueAnimator) {
                    float fFloatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                    ViewGroup.LayoutParams layoutParams = CropImageView.this.getLayoutParams();
                    int i3 = i;
                    layoutParams.width = (int) (((i3 - r2) * fFloatValue) + width);
                    int i4 = i2;
                    layoutParams.height = (int) (((i4 - r2) * fFloatValue) + height);
                    CropImageView.this.setLayoutParams(layoutParams);
                    CropImageView cropImageView = CropImageView.this;
                    cropImageView.setImageDrawable(cropImageView.getDrawable());
                }
            });
            duration.start();
            return;
        }
        ViewGroup.LayoutParams layoutParams = getLayoutParams();
        layoutParams.width = i;
        layoutParams.height = i2;
        setLayoutParams(layoutParams);
    }
}
