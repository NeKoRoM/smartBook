package com.applovin.impl.adview;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;

/* JADX INFO: renamed from: com.applovin.impl.adview.i */
/* JADX INFO: loaded from: classes3.dex */
public final class C4153i extends AbstractC4145e {

    /* JADX INFO: renamed from: c */
    private static final Paint f53022c = new Paint(1);

    /* JADX INFO: renamed from: d */
    private static final Paint f53023d = new Paint(1);

    public C4153i(Context context) {
        super(context);
        f53022c.setARGB(80, 0, 0, 0);
        Paint paint = f53023d;
        paint.setColor(-1);
        paint.setStyle(Paint.Style.STROKE);
    }

    @Override // com.applovin.impl.adview.AbstractC4145e
    /* JADX INFO: renamed from: a */
    public void mo45995a(int i3) {
        setViewScale(i3 / 30.0f);
    }

    protected float getCenter() {
        return getSize() / 2.0f;
    }

    protected float getCrossOffset() {
        return this.f53002a * 8.0f;
    }

    protected float getStrokeWidth() {
        return this.f53002a * 2.0f;
    }

    @Override // com.applovin.impl.adview.AbstractC4145e
    public AbstractC4145e.a getStyle() {
        return AbstractC4145e.a.WHITE_ON_TRANSPARENT;
    }

    @Override // android.view.View
    protected void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        float center = getCenter();
        canvas.drawCircle(center, center, center, f53022c);
        float crossOffset = getCrossOffset();
        float size = getSize() - crossOffset;
        Paint paint = f53023d;
        paint.setStrokeWidth(getStrokeWidth());
        canvas.drawLine(crossOffset, crossOffset, size, size, paint);
        canvas.drawLine(crossOffset, size, size, crossOffset, paint);
    }
}
