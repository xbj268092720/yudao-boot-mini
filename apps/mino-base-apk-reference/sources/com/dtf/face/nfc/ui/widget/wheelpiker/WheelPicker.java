package com.dtf.face.nfc.ui.widget.wheelpiker;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.Region;
import android.graphics.Typeface;
import android.os.Build;
import android.os.Handler;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.VelocityTracker;
import android.view.View;
import android.view.ViewConfiguration;
import android.widget.Scroller;
import com.dtf.face.nfc.R;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes.dex */
public class WheelPicker extends View implements IWheelPicker, Runnable {
    public static final int ALIGN_CENTER = 0;
    public static final int ALIGN_LEFT = 1;
    public static final int ALIGN_RIGHT = 2;
    private boolean hasIndicator;
    private boolean hasSameWidth;
    private boolean isClick;
    private boolean isCurved;
    private boolean isCyclic;
    private boolean isForceFinishScroll;
    private boolean isTouchTriggered;
    private int mCurrentItemPosition;
    private List mData;
    private int mDownPointY;
    private int mDrawnCenterX;
    private int mDrawnCenterY;
    private int mDrawnItemCount;
    private int mHalfDrawnItemCount;
    private int mHalfItemHeight;
    private int mHalfWheelHeight;
    private final Handler mHandler;
    private int mIndicatorColor;
    private int mIndicatorSize;
    private int mItemAlign;
    private int mItemHeight;
    private int mItemSpace;
    private int mItemTextColor;
    private int mItemTextSize;
    private int mLastPointY;
    private final Matrix mMatrixDepth;
    private final Matrix mMatrixRotate;
    private int mMaxFlingY;
    private String mMaxWidthText;
    private int mMaximumVelocity;
    private int mMinFlingY;
    private int mMinimumVelocity;
    private OnItemSelectedListener mOnItemSelectedListener;
    private final Paint mPaint;
    private final Rect mRectCurrentItem;
    private final Rect mRectDrawn;
    private final Rect mRectIndicatorFoot;
    private final Rect mRectIndicatorHead;
    private int mScrollOffsetY;
    private final Scroller mScroller;
    private int mSelectedItemPosition;
    private int mSelectedItemTextColor;
    private int mSelectedItemTextSize;
    private int mTextMaxHeight;
    private int mTextMaxWidth;
    private int mTextMaxWidthPosition;
    private int mTouchSlop;
    private VelocityTracker mTracker;
    private int mVisibleItemCount;
    private int mWheelCenterX;
    private int mWheelCenterY;

    public interface OnItemSelectedListener {
        void onItemSelected(WheelPicker picker, Object data, int position);
    }

    public WheelPicker(Context context) {
        this(context, null);
    }

    public WheelPicker(Context context, AttributeSet attrs) {
        super(context, attrs);
        this.mHandler = new Handler();
        this.mMinimumVelocity = 50;
        this.mMaximumVelocity = 8000;
        this.mTouchSlop = 8;
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attrs, R.styleable.DtfWheelPicker);
        int resourceId = typedArrayObtainStyledAttributes.getResourceId(R.styleable.DtfWheelPicker_dtf_wheel_data, 0);
        this.mData = Arrays.asList(getResources().getStringArray(resourceId == 0 ? R.array.DtfWheelArrayDefault : resourceId));
        this.mItemTextSize = typedArrayObtainStyledAttributes.getDimensionPixelSize(R.styleable.DtfWheelPicker_dtf_wheel_item_text_size, getResources().getDimensionPixelSize(R.dimen.DtfWheelItemTextSize));
        if (Build.MODEL.equals("MI 5s Plus")) {
            this.mSelectedItemTextSize = typedArrayObtainStyledAttributes.getDimensionPixelSize(R.styleable.DtfWheelPicker_dtf_wheel_item_text_size, getResources().getDimensionPixelSize(R.dimen.DtfWheelItemTextSize));
        } else {
            this.mSelectedItemTextSize = typedArrayObtainStyledAttributes.getDimensionPixelSize(R.styleable.DtfWheelPicker_dtf_wheel_selected_item_text_size, getResources().getDimensionPixelSize(R.dimen.DtfWheelSelectedItemTextSize));
        }
        this.mVisibleItemCount = typedArrayObtainStyledAttributes.getInt(R.styleable.DtfWheelPicker_dtf_wheel_visible_item_count, 7);
        this.mSelectedItemPosition = typedArrayObtainStyledAttributes.getInt(R.styleable.DtfWheelPicker_dtf_wheel_selected_item_position, 0);
        this.hasSameWidth = typedArrayObtainStyledAttributes.getBoolean(R.styleable.DtfWheelPicker_dtf_wheel_same_width, false);
        this.mTextMaxWidthPosition = typedArrayObtainStyledAttributes.getInt(R.styleable.DtfWheelPicker_dtf_wheel_maximum_width_text_position, -1);
        this.mMaxWidthText = typedArrayObtainStyledAttributes.getString(R.styleable.DtfWheelPicker_dtf_wheel_maximum_width_text);
        this.mSelectedItemTextColor = typedArrayObtainStyledAttributes.getColor(R.styleable.DtfWheelPicker_dtf_wheel_selected_item_text_color, -1);
        this.mItemTextColor = typedArrayObtainStyledAttributes.getColor(R.styleable.DtfWheelPicker_dtf_wheel_item_text_color, -7829368);
        this.mItemSpace = typedArrayObtainStyledAttributes.getDimensionPixelSize(R.styleable.DtfWheelPicker_dtf_wheel_item_space, getResources().getDimensionPixelSize(R.dimen.DtfWheelItemSpace));
        this.isCyclic = typedArrayObtainStyledAttributes.getBoolean(R.styleable.DtfWheelPicker_dtf_wheel_cyclic, false);
        this.hasIndicator = typedArrayObtainStyledAttributes.getBoolean(R.styleable.DtfWheelPicker_dtf_wheel_indicator, false);
        this.mIndicatorColor = typedArrayObtainStyledAttributes.getColor(R.styleable.DtfWheelPicker_dtf_wheel_indicator_color, -1166541);
        this.mIndicatorSize = typedArrayObtainStyledAttributes.getDimensionPixelSize(R.styleable.DtfWheelPicker_dtf_wheel_indicator_size, getResources().getDimensionPixelSize(R.dimen.DtfWheelIndicatorSize));
        this.isCurved = typedArrayObtainStyledAttributes.getBoolean(R.styleable.DtfWheelPicker_dtf_wheel_curved, false);
        this.mItemAlign = typedArrayObtainStyledAttributes.getInt(R.styleable.DtfWheelPicker_dtf_wheel_item_align, 0);
        String string = typedArrayObtainStyledAttributes.getString(R.styleable.DtfWheelPicker_dtf_wheel_font_path);
        typedArrayObtainStyledAttributes.recycle();
        updateVisibleItemCount();
        Paint paint = new Paint(69);
        this.mPaint = paint;
        paint.setTextSize(this.mItemTextSize);
        if (string != null) {
            setTypeface(Typeface.createFromAsset(context.getAssets(), string));
        }
        updateItemTextAlign();
        computeTextSize();
        this.mScroller = new Scroller(getContext());
        ViewConfiguration viewConfiguration = ViewConfiguration.get(getContext());
        this.mMinimumVelocity = viewConfiguration.getScaledMinimumFlingVelocity();
        this.mMaximumVelocity = viewConfiguration.getScaledMaximumFlingVelocity();
        this.mTouchSlop = viewConfiguration.getScaledTouchSlop();
        this.mRectDrawn = new Rect();
        this.mRectIndicatorHead = new Rect();
        this.mRectIndicatorFoot = new Rect();
        this.mRectCurrentItem = new Rect();
        this.mMatrixRotate = new Matrix();
        this.mMatrixDepth = new Matrix();
    }

    private void updateVisibleItemCount() {
        int i = this.mVisibleItemCount;
        if (i < 2) {
            throw new ArithmeticException("Wheel's visible item count can not be less than 2!");
        }
        if (i % 2 == 0) {
            this.mVisibleItemCount = i + 1;
        }
        int i2 = this.mVisibleItemCount + 2;
        this.mDrawnItemCount = i2;
        this.mHalfDrawnItemCount = i2 / 2;
    }

    private void computeTextSize() {
        this.mTextMaxHeight = 0;
        this.mTextMaxWidth = 0;
        if (this.hasSameWidth) {
            this.mTextMaxWidth = (int) this.mPaint.measureText(String.valueOf(this.mData.get(0)));
        } else if (isPosInRang(this.mTextMaxWidthPosition)) {
            this.mTextMaxWidth = (int) this.mPaint.measureText(String.valueOf(this.mData.get(this.mTextMaxWidthPosition)));
        } else if (!TextUtils.isEmpty(this.mMaxWidthText)) {
            this.mTextMaxWidth = (int) this.mPaint.measureText(this.mMaxWidthText);
        } else {
            Iterator it = this.mData.iterator();
            while (it.hasNext()) {
                this.mTextMaxWidth = Math.max(this.mTextMaxWidth, (int) this.mPaint.measureText(String.valueOf(it.next())));
            }
        }
        Paint.FontMetrics fontMetrics = this.mPaint.getFontMetrics();
        this.mTextMaxHeight = (int) (fontMetrics.bottom - fontMetrics.top);
    }

    private void updateItemTextAlign() {
        int i = this.mItemAlign;
        if (i == 1) {
            this.mPaint.setTextAlign(Paint.Align.LEFT);
        } else if (i == 2) {
            this.mPaint.setTextAlign(Paint.Align.RIGHT);
        } else {
            this.mPaint.setTextAlign(Paint.Align.CENTER);
        }
    }

    @Override // android.view.View
    protected void onMeasure(int widthMeasureSpec, int heightMeasureSpec) {
        int mode = View.MeasureSpec.getMode(widthMeasureSpec);
        int mode2 = View.MeasureSpec.getMode(heightMeasureSpec);
        int size = View.MeasureSpec.getSize(widthMeasureSpec);
        int size2 = View.MeasureSpec.getSize(heightMeasureSpec);
        int i = this.mTextMaxWidth;
        int i2 = this.mTextMaxHeight;
        int i3 = this.mVisibleItemCount;
        int i4 = (i2 * i3) + (this.mItemSpace * (i3 - 1));
        if (this.isCurved) {
            i4 = (int) ((i4 * 2) / 3.141592653589793d);
        }
        setMeasuredDimension(measureSize(mode, size, i + getPaddingLeft() + getPaddingRight()), measureSize(mode2, size2, i4 + getPaddingTop() + getPaddingBottom()));
    }

    private int measureSize(int mode, int sizeExpect, int sizeActual) {
        return mode == 1073741824 ? sizeExpect : mode == Integer.MIN_VALUE ? Math.min(sizeActual, sizeExpect) : sizeActual;
    }

    @Override // android.view.View
    protected void onSizeChanged(int w, int h, int oldW, int oldH) {
        this.mRectDrawn.set(getPaddingLeft(), getPaddingTop(), getWidth() - getPaddingRight(), getHeight() - getPaddingBottom());
        this.mWheelCenterX = this.mRectDrawn.centerX();
        this.mWheelCenterY = this.mRectDrawn.centerY();
        computeDrawnCenter();
        this.mHalfWheelHeight = this.mRectDrawn.height() / 2;
        int iHeight = this.mRectDrawn.height() / this.mVisibleItemCount;
        this.mItemHeight = iHeight;
        this.mHalfItemHeight = iHeight / 2;
        computeFlingLimitY();
        computeIndicatorRect();
        computeCurrentItemRect();
    }

    private void computeDrawnCenter() {
        int i = this.mItemAlign;
        if (i == 1) {
            this.mDrawnCenterX = this.mRectDrawn.left;
        } else if (i == 2) {
            this.mDrawnCenterX = this.mRectDrawn.right;
        } else {
            this.mDrawnCenterX = this.mWheelCenterX;
        }
        this.mDrawnCenterY = (int) (this.mWheelCenterY - ((this.mPaint.ascent() + this.mPaint.descent()) / 2.0f));
    }

    private void computeFlingLimitY() {
        int i = this.mSelectedItemPosition;
        int i2 = this.mItemHeight;
        int i3 = i * i2;
        this.mMinFlingY = this.isCyclic ? Integer.MIN_VALUE : ((-i2) * (this.mData.size() - 1)) + i3;
        if (this.isCyclic) {
            i3 = Integer.MAX_VALUE;
        }
        this.mMaxFlingY = i3;
    }

    private void computeIndicatorRect() {
        if (this.hasIndicator) {
            int i = this.mIndicatorSize / 2;
            int i2 = this.mWheelCenterY;
            int i3 = this.mHalfItemHeight;
            int i4 = i2 + i3;
            int i5 = i2 - i3;
            this.mRectIndicatorHead.set(this.mRectDrawn.left, i4 - i, this.mRectDrawn.right, i4 + i);
            this.mRectIndicatorFoot.set(this.mRectDrawn.left, i5 - i, this.mRectDrawn.right, i5 + i);
        }
    }

    private void computeCurrentItemRect() {
        if (this.mSelectedItemTextColor == -1) {
            return;
        }
        this.mRectCurrentItem.set(this.mRectDrawn.left, this.mWheelCenterY - this.mHalfItemHeight, this.mRectDrawn.right, this.mWheelCenterY + this.mHalfItemHeight);
    }

    @Override // android.view.View
    protected void onDraw(Canvas canvas) {
        String strValueOf;
        if (this.mData.size() == 0) {
            return;
        }
        int i = (-this.mScrollOffsetY) / this.mItemHeight;
        int i2 = this.mHalfDrawnItemCount;
        int i3 = i - i2;
        int i4 = this.mSelectedItemPosition + i3;
        int i5 = -i2;
        while (i4 < this.mSelectedItemPosition + i3 + this.mDrawnItemCount) {
            if (this.isCyclic) {
                int size = i4 % this.mData.size();
                if (size < 0) {
                    size += this.mData.size();
                }
                strValueOf = String.valueOf(this.mData.get(size));
            } else {
                strValueOf = isPosInRang(i4) ? String.valueOf(this.mData.get(i4)) : "";
            }
            this.mPaint.setColor(this.mItemTextColor);
            this.mPaint.setTextSize(this.mItemTextSize);
            this.mPaint.setStyle(Paint.Style.FILL);
            int i6 = this.mDrawnCenterY;
            int i7 = this.mItemHeight;
            int i8 = (i5 * i7) + i6 + (this.mScrollOffsetY % i7);
            int iComputeSpace = 0;
            if (this.isCurved) {
                float fAbs = (((i6 - Math.abs(i6 - i8)) - this.mRectDrawn.top) * 1.0f) / (this.mDrawnCenterY - this.mRectDrawn.top);
                int i9 = this.mDrawnCenterY;
                if (i8 > i9) {
                    iComputeSpace = 1;
                } else if (i8 < i9) {
                    iComputeSpace = -1;
                }
                float f = (-(1.0f - fAbs)) * 90.0f * iComputeSpace;
                if (f < -90.0f) {
                    f = -90.0f;
                }
                iComputeSpace = computeSpace((int) (f <= 90.0f ? f : 90.0f));
                int i10 = this.mWheelCenterX;
                int i11 = this.mItemAlign;
                if (i11 == 1) {
                    i10 = this.mRectDrawn.left;
                } else if (i11 == 2) {
                    i10 = this.mRectDrawn.right;
                }
                int i12 = this.mWheelCenterY - iComputeSpace;
                float f2 = -i10;
                float f3 = -i12;
                this.mMatrixRotate.preTranslate(f2, f3);
                float f4 = i10;
                float f5 = i12;
                this.mMatrixRotate.postTranslate(f4, f5);
                this.mMatrixDepth.preTranslate(f2, f3);
                this.mMatrixDepth.postTranslate(f4, f5);
                this.mMatrixRotate.postConcat(this.mMatrixDepth);
            }
            if (this.isCurved) {
                i8 = this.mDrawnCenterY - iComputeSpace;
            }
            if (this.mSelectedItemTextColor != -1) {
                canvas.save();
                if (this.isCurved) {
                    canvas.concat(this.mMatrixRotate);
                }
                canvas.clipRect(this.mRectCurrentItem, Region.Op.DIFFERENCE);
                float f6 = i8;
                canvas.drawText(strValueOf, this.mDrawnCenterX, f6, this.mPaint);
                canvas.restore();
                this.mPaint.setColor(this.mSelectedItemTextColor);
                this.mPaint.setTextSize(this.mSelectedItemTextSize);
                canvas.save();
                if (this.isCurved) {
                    canvas.concat(this.mMatrixRotate);
                }
                canvas.clipRect(this.mRectCurrentItem);
                canvas.drawText(strValueOf, this.mDrawnCenterX, f6, this.mPaint);
                canvas.restore();
            } else {
                canvas.save();
                canvas.clipRect(this.mRectDrawn);
                if (this.isCurved) {
                    canvas.concat(this.mMatrixRotate);
                }
                canvas.drawText(strValueOf, this.mDrawnCenterX, i8, this.mPaint);
                canvas.restore();
            }
            i4++;
            i5++;
        }
        if (this.hasIndicator) {
            this.mPaint.setColor(this.mIndicatorColor);
            this.mPaint.setStyle(Paint.Style.FILL);
            canvas.drawRect(this.mRectIndicatorHead, this.mPaint);
            canvas.drawRect(this.mRectIndicatorFoot, this.mPaint);
        }
    }

    private boolean isPosInRang(int position) {
        return position >= 0 && position < this.mData.size();
    }

    private int computeSpace(int degree) {
        return (int) (Math.sin(Math.toRadians(degree)) * this.mHalfWheelHeight);
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent event) {
        int action = event.getAction();
        if (action == 0) {
            this.isTouchTriggered = true;
            if (getParent() != null) {
                getParent().requestDisallowInterceptTouchEvent(true);
            }
            VelocityTracker velocityTracker = this.mTracker;
            if (velocityTracker == null) {
                this.mTracker = VelocityTracker.obtain();
            } else {
                velocityTracker.clear();
            }
            this.mTracker.addMovement(event);
            if (!this.mScroller.isFinished()) {
                this.mScroller.abortAnimation();
                this.isForceFinishScroll = true;
            }
            int y = (int) event.getY();
            this.mLastPointY = y;
            this.mDownPointY = y;
        } else if (action == 1) {
            if (getParent() != null) {
                getParent().requestDisallowInterceptTouchEvent(false);
            }
            if (!this.isClick || this.isForceFinishScroll) {
                this.mTracker.addMovement(event);
                this.mTracker.computeCurrentVelocity(1000, this.mMaximumVelocity);
                this.isForceFinishScroll = false;
                int yVelocity = (int) this.mTracker.getYVelocity();
                if (Math.abs(yVelocity) > this.mMinimumVelocity) {
                    this.mScroller.fling(0, this.mScrollOffsetY, 0, yVelocity, 0, 0, this.mMinFlingY, this.mMaxFlingY);
                    Scroller scroller = this.mScroller;
                    scroller.setFinalY(scroller.getFinalY() + computeDistanceToEndPoint(this.mScroller.getFinalY() % this.mItemHeight));
                } else {
                    Scroller scroller2 = this.mScroller;
                    int i = this.mScrollOffsetY;
                    scroller2.startScroll(0, i, 0, computeDistanceToEndPoint(i % this.mItemHeight));
                }
                if (!this.isCyclic) {
                    int finalY = this.mScroller.getFinalY();
                    int i2 = this.mMaxFlingY;
                    if (finalY > i2) {
                        this.mScroller.setFinalY(i2);
                    } else {
                        int finalY2 = this.mScroller.getFinalY();
                        int i3 = this.mMinFlingY;
                        if (finalY2 < i3) {
                            this.mScroller.setFinalY(i3);
                        }
                    }
                }
                this.mHandler.post(this);
                VelocityTracker velocityTracker2 = this.mTracker;
                if (velocityTracker2 != null) {
                    velocityTracker2.recycle();
                    this.mTracker = null;
                }
            }
        } else if (action != 2) {
            if (action == 3) {
                if (getParent() != null) {
                    getParent().requestDisallowInterceptTouchEvent(false);
                }
                VelocityTracker velocityTracker3 = this.mTracker;
                if (velocityTracker3 != null) {
                    velocityTracker3.recycle();
                    this.mTracker = null;
                }
            }
        } else if (Math.abs(this.mDownPointY - event.getY()) < this.mTouchSlop) {
            this.isClick = true;
        } else {
            this.isClick = false;
            this.mTracker.addMovement(event);
            float y2 = event.getY() - this.mLastPointY;
            if (Math.abs(y2) >= 1.0f) {
                this.mScrollOffsetY = (int) (this.mScrollOffsetY + y2);
                this.mLastPointY = (int) event.getY();
                invalidate();
            }
        }
        return true;
    }

    private int computeDistanceToEndPoint(int remainder) {
        int i;
        if (Math.abs(remainder) <= this.mHalfItemHeight) {
            return -remainder;
        }
        if (this.mScrollOffsetY < 0) {
            i = -this.mItemHeight;
        } else {
            i = this.mItemHeight;
        }
        return i - remainder;
    }

    @Override // java.lang.Runnable
    public void run() {
        List list = this.mData;
        if (list == null || list.size() == 0) {
            return;
        }
        if (this.mScroller.isFinished() && !this.isForceFinishScroll) {
            int i = this.mItemHeight;
            if (i == 0) {
                return;
            }
            int size = (((-this.mScrollOffsetY) / i) + this.mSelectedItemPosition) % this.mData.size();
            if (size < 0) {
                size += this.mData.size();
            }
            this.mCurrentItemPosition = size;
            OnItemSelectedListener onItemSelectedListener = this.mOnItemSelectedListener;
            if (onItemSelectedListener != null && this.isTouchTriggered) {
                onItemSelectedListener.onItemSelected(this, this.mData.get(size), size);
            }
        }
        if (this.mScroller.computeScrollOffset()) {
            this.mScrollOffsetY = this.mScroller.getCurrY();
            postInvalidate();
            this.mHandler.postDelayed(this, 16L);
        }
    }

    @Override // com.dtf.face.nfc.ui.widget.wheelpiker.IWheelPicker
    public int getVisibleItemCount() {
        return this.mVisibleItemCount;
    }

    @Override // com.dtf.face.nfc.ui.widget.wheelpiker.IWheelPicker
    public void setVisibleItemCount(int count) {
        this.mVisibleItemCount = count;
        updateVisibleItemCount();
        requestLayout();
    }

    @Override // com.dtf.face.nfc.ui.widget.wheelpiker.IWheelPicker
    public boolean isCyclic() {
        return this.isCyclic;
    }

    @Override // com.dtf.face.nfc.ui.widget.wheelpiker.IWheelPicker
    public void setCyclic(boolean isCyclic) {
        this.isCyclic = isCyclic;
        computeFlingLimitY();
        invalidate();
    }

    @Override // com.dtf.face.nfc.ui.widget.wheelpiker.IWheelPicker
    public void setOnItemSelectedListener(OnItemSelectedListener listener) {
        this.mOnItemSelectedListener = listener;
    }

    @Override // com.dtf.face.nfc.ui.widget.wheelpiker.IWheelPicker
    public void setSelectedItemPosition(int position) {
        setSelectedItemPosition(position, false);
    }

    public void setSelectedItemPosition(int position, final boolean animated) {
        this.isTouchTriggered = false;
        if (animated && this.mScroller.isFinished()) {
            int size = getData().size();
            int i = position - this.mCurrentItemPosition;
            if (i == 0) {
                return;
            }
            if (this.isCyclic && Math.abs(i) > size / 2) {
                if (i > 0) {
                    size = -size;
                }
                i += size;
            }
            Scroller scroller = this.mScroller;
            scroller.startScroll(0, scroller.getCurrY(), 0, (-i) * this.mItemHeight);
            this.mHandler.post(this);
            return;
        }
        if (!this.mScroller.isFinished()) {
            this.mScroller.abortAnimation();
        }
        int iMax = Math.max(Math.min(position, this.mData.size() - 1), 0);
        this.mSelectedItemPosition = iMax;
        this.mCurrentItemPosition = iMax;
        this.mScrollOffsetY = 0;
        computeFlingLimitY();
        requestLayout();
        invalidate();
    }

    @Override // com.dtf.face.nfc.ui.widget.wheelpiker.IWheelPicker
    public int getCurrentItemPosition() {
        return this.mCurrentItemPosition;
    }

    @Override // com.dtf.face.nfc.ui.widget.wheelpiker.IWheelPicker
    public List getData() {
        return this.mData;
    }

    public void setData(List data) {
        if (data == null) {
            throw new NullPointerException("WheelPicker's data can not be null!");
        }
        this.mData = data;
        if (this.mSelectedItemPosition > data.size() - 1 || this.mCurrentItemPosition > data.size() - 1) {
            int size = data.size() - 1;
            this.mCurrentItemPosition = size;
            this.mSelectedItemPosition = size;
        } else {
            this.mSelectedItemPosition = this.mCurrentItemPosition;
        }
        this.mScrollOffsetY = 0;
        computeTextSize();
        computeFlingLimitY();
        requestLayout();
        invalidate();
    }

    @Override // com.dtf.face.nfc.ui.widget.wheelpiker.IWheelPicker
    public void setSameWidth(boolean hasSameWidth) {
        this.hasSameWidth = hasSameWidth;
        computeTextSize();
        requestLayout();
        invalidate();
    }

    @Override // com.dtf.face.nfc.ui.widget.wheelpiker.IWheelPicker
    public void setMaximumWidthText(String text) {
        if (text == null) {
            throw new NullPointerException("Maximum width text can not be null!");
        }
        this.mMaxWidthText = text;
        computeTextSize();
        requestLayout();
        invalidate();
    }

    @Override // com.dtf.face.nfc.ui.widget.wheelpiker.IWheelPicker
    public int getSelectedItemTextColor() {
        return this.mSelectedItemTextColor;
    }

    @Override // com.dtf.face.nfc.ui.widget.wheelpiker.IWheelPicker
    public void setSelectedItemTextColor(int color) {
        this.mSelectedItemTextColor = color;
        computeCurrentItemRect();
        invalidate();
    }

    @Override // com.dtf.face.nfc.ui.widget.wheelpiker.IWheelPicker
    public int getItemTextColor() {
        return this.mItemTextColor;
    }

    @Override // com.dtf.face.nfc.ui.widget.wheelpiker.IWheelPicker
    public void setItemTextColor(int color) {
        this.mItemTextColor = color;
        invalidate();
    }

    @Override // com.dtf.face.nfc.ui.widget.wheelpiker.IWheelPicker
    public int getItemTextSize() {
        return this.mItemTextSize;
    }

    @Override // com.dtf.face.nfc.ui.widget.wheelpiker.IWheelPicker
    public void setItemTextSize(int size) {
        this.mItemTextSize = size;
        this.mPaint.setTextSize(size);
        computeTextSize();
        requestLayout();
        invalidate();
    }

    @Override // com.dtf.face.nfc.ui.widget.wheelpiker.IWheelPicker
    public int getItemSpace() {
        return this.mItemSpace;
    }

    @Override // com.dtf.face.nfc.ui.widget.wheelpiker.IWheelPicker
    public void setItemSpace(int space) {
        this.mItemSpace = space;
        requestLayout();
        invalidate();
    }

    @Override // com.dtf.face.nfc.ui.widget.wheelpiker.IWheelPicker
    public void setIndicator(boolean hasIndicator) {
        this.hasIndicator = hasIndicator;
        computeIndicatorRect();
        invalidate();
    }

    @Override // com.dtf.face.nfc.ui.widget.wheelpiker.IWheelPicker
    public boolean hasIndicator() {
        return this.hasIndicator;
    }

    @Override // com.dtf.face.nfc.ui.widget.wheelpiker.IWheelPicker
    public int getIndicatorSize() {
        return this.mIndicatorSize;
    }

    @Override // com.dtf.face.nfc.ui.widget.wheelpiker.IWheelPicker
    public void setIndicatorSize(int size) {
        this.mIndicatorSize = size;
        computeIndicatorRect();
        invalidate();
    }

    @Override // com.dtf.face.nfc.ui.widget.wheelpiker.IWheelPicker
    public void setIndicatorColor(int color) {
        this.mIndicatorColor = color;
        invalidate();
    }

    @Override // com.dtf.face.nfc.ui.widget.wheelpiker.IWheelPicker
    public boolean isCurved() {
        return this.isCurved;
    }

    @Override // com.dtf.face.nfc.ui.widget.wheelpiker.IWheelPicker
    public void setCurved(boolean isCurved) {
        this.isCurved = isCurved;
        requestLayout();
        invalidate();
    }

    @Override // com.dtf.face.nfc.ui.widget.wheelpiker.IWheelPicker
    public void setItemAlign(int align) {
        this.mItemAlign = align;
        updateItemTextAlign();
        computeDrawnCenter();
        invalidate();
    }

    @Override // com.dtf.face.nfc.ui.widget.wheelpiker.IWheelPicker
    public Typeface getTypeface() {
        Paint paint = this.mPaint;
        if (paint != null) {
            return paint.getTypeface();
        }
        return null;
    }

    @Override // com.dtf.face.nfc.ui.widget.wheelpiker.IWheelPicker
    public void setTypeface(Typeface tf) {
        Paint paint = this.mPaint;
        if (paint != null) {
            paint.setTypeface(tf);
        }
        computeTextSize();
        requestLayout();
        invalidate();
    }
}
