package com.bytedance.sdk.component.adexpress.p124vc;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.view.View;

/* JADX INFO: loaded from: classes14.dex */
public class NjR extends View {
    private Paint AlY;
    private Paint DSW;

    /* JADX INFO: renamed from: Sg */
    private int f64465Sg;
    private int YFl;
    private int qsH;

    /* JADX INFO: renamed from: tN */
    private final RectF f64466tN;

    /* JADX INFO: renamed from: vc */
    private int f64467vc;

    /* JADX INFO: renamed from: wN */
    private Paint f64468wN;

    public NjR(Context context) {
        super(context);
        this.f64466tN = new RectF();
        YFl();
    }

    private void YFl() {
        Paint paint = new Paint();
        this.AlY = paint;
        paint.setAntiAlias(true);
        Paint paint2 = new Paint();
        this.DSW = paint2;
        paint2.setAntiAlias(true);
        Paint paint3 = new Paint();
        this.f64468wN = paint3;
        paint3.setAntiAlias(true);
    }

    @Override // android.view.View
    protected void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        RectF rectF = this.f64466tN;
        int i3 = this.f64467vc;
        canvas.drawRoundRect(rectF, i3, i3, this.f64468wN);
        RectF rectF2 = this.f64466tN;
        int i4 = this.f64467vc;
        canvas.drawRoundRect(rectF2, i4, i4, this.AlY);
        int i5 = this.YFl;
        int i6 = this.f64465Sg;
        canvas.drawLine(i5 * 0.3f, i6 * 0.3f, i5 * 0.7f, i6 * 0.7f, this.DSW);
        int i7 = this.YFl;
        int i8 = this.f64465Sg;
        canvas.drawLine(i7 * 0.7f, i8 * 0.3f, i7 * 0.3f, i8 * 0.7f, this.DSW);
    }

    @Override // android.view.View
    protected void onSizeChanged(int i3, int i4, int i5, int i6) {
        super.onSizeChanged(i3, i4, i5, i6);
        this.YFl = i3;
        this.f64465Sg = i4;
        RectF rectF = this.f64466tN;
        int i7 = this.qsH;
        rectF.set(i7, i7, i3 - i7, i4 - i7);
    }

    public void setBgColor(int i3) {
        this.f64468wN.setStyle(Paint.Style.FILL);
        this.f64468wN.setColor(i3);
    }

    public void setDislikeColor(int i3) {
        this.DSW.setColor(i3);
    }

    public void setDislikeWidth(int i3) {
        this.DSW.setStrokeWidth(i3);
    }

    public void setRadius(int i3) {
        this.f64467vc = i3;
    }

    public void setStrokeColor(int i3) {
        this.AlY.setStyle(Paint.Style.STROKE);
        this.AlY.setColor(i3);
    }

    public void setStrokeWidth(int i3) {
        this.AlY.setStrokeWidth(i3);
        this.qsH = i3;
    }
}
