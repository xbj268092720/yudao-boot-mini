package com.ypx.imagepicker.widget;

import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;

/* loaded from: classes2.dex */
public class TouchRecyclerView extends RecyclerView {
    private onDragScrollListener dragScrollListener;
    float firstY;
    float lastY;
    private View touchView;

    public interface onDragScrollListener {
        void onScrollDown(int i);

        void onScrollOverTop(int i);

        void onScrollUp();
    }

    public TouchRecyclerView(Context context) {
        super(context);
        this.firstY = 0.0f;
        this.lastY = 0.0f;
    }

    public TouchRecyclerView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.firstY = 0.0f;
        this.lastY = 0.0f;
    }

    public TouchRecyclerView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.firstY = 0.0f;
        this.lastY = 0.0f;
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x004e  */
    @Override // android.view.ViewGroup, android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        int action = motionEvent.getAction();
        if (action == 0) {
            this.lastY = motionEvent.getY();
        } else if (action == 1) {
            this.lastY = 0.0f;
            onDragScrollListener ondragscrolllistener = this.dragScrollListener;
            if (ondragscrolllistener != null) {
                ondragscrolllistener.onScrollUp();
            }
        } else if (action == 2) {
            float y = motionEvent.getY();
            float f = this.lastY;
            if (y < f) {
                if (isTouchPointInView(this.touchView, motionEvent.getX(), motionEvent.getY()) && this.dragScrollListener != null) {
                    float f2 = this.lastY;
                    this.dragScrollListener.onScrollOverTop(Math.abs(((int) (y - f2)) + ((int) (f2 - getPaddingTop()))));
                }
            } else {
                onDragScrollListener ondragscrolllistener2 = this.dragScrollListener;
                if (ondragscrolllistener2 != null) {
                    ondragscrolllistener2.onScrollDown((int) (y - f));
                }
            }
        } else if (action == 3) {
        }
        return super.dispatchTouchEvent(motionEvent);
    }

    public void setTouchView(View view) {
        this.touchView = view;
    }

    private boolean isTouchPointInView(View view, float f, float f2) {
        if (view == null) {
            return false;
        }
        int[] iArr = new int[2];
        view.getLocationOnScreen(iArr);
        int i = iArr[0];
        int i2 = iArr[1];
        return f2 >= ((float) i2) && f2 <= ((float) (view.getMeasuredHeight() + i2)) && f >= ((float) i) && f <= ((float) (view.getMeasuredWidth() + i));
    }

    public void setDragScrollListener(onDragScrollListener ondragscrolllistener) {
        this.dragScrollListener = ondragscrolllistener;
    }
}
