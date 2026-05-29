package com.dtf.wish.widget;

import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.widget.TextView;
import com.dtf.face.log.RecordService;

/* loaded from: classes.dex */
public class WishRecordView extends TextView {
    public a a;
    public boolean b;

    public interface a {
        void onEndRecord();

        void onStartRecord();
    }

    public WishRecordView(Context context) {
        super(context);
    }

    public WishRecordView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    public WishRecordView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
    }

    @Override // android.view.View
    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        if (this.a == null) {
            return super.dispatchTouchEvent(motionEvent);
        }
        if (motionEvent.getAction() == 0) {
            if (this.b) {
                RecordService.getInstance().recordEvent(4, "wishEvidence", "type", "touchStatusWrong");
            }
            this.b = true;
            this.a.onStartRecord();
        } else if (motionEvent.getAction() == 1 || motionEvent.getAction() == 3) {
            this.b = false;
            this.a.onEndRecord();
        }
        return true;
    }

    public void setRecordCallBack(a aVar) {
        this.a = aVar;
    }
}
