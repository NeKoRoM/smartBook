package com.bytedance.sdk.openadsdk.core.widget;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.RectF;
import android.util.AttributeSet;
import androidx.annotation.Nullable;

/* JADX INFO: renamed from: com.bytedance.sdk.openadsdk.core.widget.EH */
/* JADX INFO: loaded from: classes10.dex */
public class C6827EH extends com.bytedance.sdk.openadsdk.core.p176wN.qsH {

    /* JADX INFO: renamed from: Sg */
    private RectF f67068Sg;
    private Paint YFl;

    /* JADX INFO: renamed from: tN */
    private int f67069tN;

    public C6827EH(Context context) {
        this(context, null);
    }

    public C6827EH(Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public C6827EH(Context context, @Nullable AttributeSet attributeSet, int i3) {
        super(context, attributeSet, i3);
        this.f67069tN = 0;
        YFl();
    }

    private void YFl() {
        setTextColor(-1);
        Paint paint = new Paint();
        this.YFl = paint;
        paint.setStyle(Paint.Style.FILL_AND_STROKE);
        this.YFl.setColor(Color.parseColor("#99333333"));
        this.YFl.setAntiAlias(true);
        this.YFl.setStrokeWidth(0.0f);
        this.f67068Sg = new RectF();
    }

    @Override // android.widget.TextView, android.view.View
    protected void onDraw(Canvas canvas) {
        RectF rectF = this.f67068Sg;
        float f3 = rectF.bottom;
        canvas.drawRoundRect(rectF, f3 / 2.0f, f3 / 2.0f, this.YFl);
        canvas.translate((this.f67068Sg.right / 2.0f) - (getPaint().measureText(getText().toString()) / 2.0f), 0.0f);
        super.onDraw(canvas);
    }

    @Override // com.bytedance.sdk.openadsdk.core.p176wN.qsH, android.widget.TextView, android.view.View
    protected void onMeasure(int i3, int i4) {
        super.onMeasure(i3, i4);
        int measuredWidth = getMeasuredWidth();
        int measuredHeight = getMeasuredHeight();
        if (measuredWidth <= 0 || measuredHeight <= 0) {
            this.f67068Sg.set(0.0f, 0.0f, 0.0f, 0.0f);
            return;
        }
        int iMeasureText = (int) getPaint().measureText("00");
        this.f67069tN = iMeasureText;
        if (measuredWidth < iMeasureText) {
            measuredWidth = iMeasureText;
        }
        int i5 = measuredWidth + ((measuredHeight / 2) * 2);
        setMeasuredDimension(i5, measuredHeight);
        this.f67068Sg.set(0.0f, 0.0f, i5, measuredHeight);
    }
}
