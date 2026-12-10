package com.bytedance.sdk.openadsdk.core.widget;

import android.annotation.SuppressLint;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.RectF;

/* JADX INFO: loaded from: classes11.dex */
@SuppressLint({"AppCompatCustomView"})
public class pDU extends com.bytedance.sdk.openadsdk.core.p176wN.AlY {

    /* JADX INFO: renamed from: Sg */
    private RectF f67133Sg;
    private Paint YFl;

    public pDU(Context context) {
        super(context);
        YFl();
    }

    private void YFl() {
        Paint paint = new Paint();
        this.YFl = paint;
        paint.setStyle(Paint.Style.FILL_AND_STROKE);
        this.YFl.setColor(Color.parseColor("#99333333"));
        this.YFl.setAntiAlias(true);
        this.YFl.setStrokeWidth(0.0f);
        this.f67133Sg = new RectF();
    }

    @Override // android.widget.ImageView, android.view.View
    protected void onDraw(Canvas canvas) {
        RectF rectF = this.f67133Sg;
        canvas.drawRoundRect(rectF, rectF.right / 2.0f, rectF.bottom / 2.0f, this.YFl);
        super.onDraw(canvas);
    }

    @Override // com.bytedance.sdk.openadsdk.core.p176wN.AlY, android.widget.ImageView, android.view.View
    protected void onMeasure(int i3, int i4) {
        super.onMeasure(i3, i4);
        if (this.f67133Sg.right == getMeasuredWidth() && this.f67133Sg.bottom == getMeasuredHeight()) {
            return;
        }
        this.f67133Sg.set(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight());
    }
}
