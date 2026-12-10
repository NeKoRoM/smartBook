package com.bytedance.sdk.openadsdk.p149GA;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.view.View;

/* JADX INFO: renamed from: com.bytedance.sdk.openadsdk.GA.eT */
/* JADX INFO: loaded from: classes8.dex */
public class C6270eT extends View {

    /* JADX INFO: renamed from: Sg */
    private float f65221Sg;
    private final Paint YFl;

    /* JADX INFO: renamed from: tN */
    private float f65222tN;

    public C6270eT(Context context) {
        super(context);
        setBackgroundColor(Color.parseColor("#8A8A8A"));
        Paint paint = new Paint();
        this.YFl = paint;
        paint.setColor(-1);
        paint.setStyle(Paint.Style.FILL);
        paint.setStrokeCap(Paint.Cap.ROUND);
    }

    @Override // android.view.View
    protected void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        float f3 = this.f65222tN;
        if (f3 > 0.0f) {
            float f4 = this.f65221Sg;
            canvas.drawLine(0.0f, f4, f3, f4, this.YFl);
        }
    }

    @Override // android.view.View
    protected void onSizeChanged(int i3, int i4, int i5, int i6) {
        super.onSizeChanged(i3, i4, i5, i6);
        float f3 = i4;
        this.f65221Sg = (1.0f * f3) / 2.0f;
        this.YFl.setStrokeWidth(f3);
    }

    public void setProgress(float f3) {
        this.f65222tN = getWidth() * f3;
        invalidate();
    }
}
