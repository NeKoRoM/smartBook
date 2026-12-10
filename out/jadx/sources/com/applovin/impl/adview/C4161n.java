package com.applovin.impl.adview;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;

/* JADX INFO: renamed from: com.applovin.impl.adview.n */
/* JADX INFO: loaded from: classes7.dex */
public final class C4161n extends AbstractC4145e {

    /* JADX INFO: renamed from: c */
    private static final Paint f53035c = new Paint(1);

    /* JADX INFO: renamed from: d */
    private static final Paint f53036d = new Paint(1);

    /* JADX INFO: renamed from: f */
    private static final Paint f53037f = new Paint(1);

    public C4161n(Context context) {
        super(context);
        f53035c.setColor(-1);
        f53036d.setColor(-16777216);
        Paint paint = f53037f;
        paint.setColor(-1);
        paint.setStyle(Paint.Style.STROKE);
    }

    protected float getCenter() {
        return getSize() / 2.0f;
    }

    protected float getCrossOffset() {
        return this.f53002a * 10.0f;
    }

    protected float getInnerCircleOffset() {
        return this.f53002a * 2.0f;
    }

    protected float getInnerCircleRadius() {
        return getCenter() - getInnerCircleOffset();
    }

    protected float getStrokeWidth() {
        return this.f53002a * 3.0f;
    }

    @Override // com.applovin.impl.adview.AbstractC4145e
    public AbstractC4145e.a getStyle() {
        return AbstractC4145e.a.WHITE_ON_BLACK;
    }

    @Override // android.view.View
    protected void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        float center = getCenter();
        canvas.drawCircle(center, center, center, f53035c);
        canvas.drawCircle(center, center, getInnerCircleRadius(), f53036d);
        float crossOffset = getCrossOffset();
        float size = getSize() - crossOffset;
        Paint paint = f53037f;
        paint.setStrokeWidth(getStrokeWidth());
        canvas.drawLine(crossOffset, crossOffset, size, size, paint);
        canvas.drawLine(crossOffset, size, size, crossOffset, paint);
    }
}
