package com.bytedance.sdk.component.adexpress.dynamic.dynamicview;

import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;

/* JADX INFO: renamed from: com.bytedance.sdk.component.adexpress.dynamic.dynamicview.qO */
/* JADX INFO: loaded from: classes8.dex */
public class C6041qO extends Drawable {
    private RectF AlY;

    /* JADX INFO: renamed from: Sg */
    private int f64329Sg;
    private Paint YFl;

    /* JADX INFO: renamed from: tN */
    private int f64330tN;

    public C6041qO(int i3, int i4) {
        this.f64330tN = i3;
        this.f64329Sg = i4;
        Paint paint = new Paint();
        this.YFl = paint;
        paint.setColor(0);
        this.YFl.setAntiAlias(true);
        this.YFl.setShadowLayer(i4, 0.0f, 0.0f, -16777216);
        this.YFl.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.DST_ATOP));
    }

    @Override // android.graphics.drawable.Drawable
    public void draw(Canvas canvas) {
        RectF rectF = this.AlY;
        int i3 = this.f64330tN;
        canvas.drawRoundRect(rectF, i3, i3, this.YFl);
    }

    @Override // android.graphics.drawable.Drawable
    public int getOpacity() {
        return -3;
    }

    @Override // android.graphics.drawable.Drawable
    public void setAlpha(int i3) {
        this.YFl.setAlpha(i3);
    }

    @Override // android.graphics.drawable.Drawable
    public void setBounds(int i3, int i4, int i5, int i6) {
        super.setBounds(i3, i4, i5, i6);
        int i7 = this.f64329Sg;
        this.AlY = new RectF(i3 + i7, i4 + i7, i5 - i7, i6 - i7);
    }

    @Override // android.graphics.drawable.Drawable
    public void setColorFilter(ColorFilter colorFilter) {
        this.YFl.setColorFilter(colorFilter);
    }
}
