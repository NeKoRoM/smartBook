package com.applovin.impl.adview;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;

/* JADX INFO: renamed from: com.applovin.impl.adview.j */
/* JADX INFO: loaded from: classes14.dex */
public final class C4155j extends AbstractC4145e {

    /* JADX INFO: renamed from: f */
    private static final Paint f53025f = new Paint(1);

    /* JADX INFO: renamed from: g */
    private static final Paint f53026g = new Paint(1);

    /* JADX INFO: renamed from: c */
    private final float[] f53027c;

    /* JADX INFO: renamed from: d */
    private Path f53028d;

    public C4155j(Context context) {
        super(context);
        this.f53027c = new float[]{30.0f, 30.0f, 50.0f, 50.0f, 30.0f, 70.0f, 55.0f, 30.0f, 75.0f, 50.0f, 55.0f, 70.0f};
        f53025f.setARGB(80, 0, 0, 0);
        Paint paint = f53026g;
        paint.setColor(-1);
        paint.setStyle(Paint.Style.STROKE);
    }

    /* JADX INFO: renamed from: a */
    private void m46018a() {
        int i3 = 0;
        while (true) {
            float[] fArr = this.f53027c;
            if (i3 >= fArr.length) {
                Path path = new Path();
                this.f53028d = path;
                float[] fArr2 = this.f53027c;
                path.moveTo(fArr2[0], fArr2[1]);
                Path path2 = this.f53028d;
                float[] fArr3 = this.f53027c;
                path2.lineTo(fArr3[2], fArr3[3]);
                Path path3 = this.f53028d;
                float[] fArr4 = this.f53027c;
                path3.lineTo(fArr4[4], fArr4[5]);
                Path path4 = this.f53028d;
                float[] fArr5 = this.f53027c;
                path4.moveTo(fArr5[6], fArr5[7]);
                Path path5 = this.f53028d;
                float[] fArr6 = this.f53027c;
                path5.lineTo(fArr6[8], fArr6[9]);
                Path path6 = this.f53028d;
                float[] fArr7 = this.f53027c;
                path6.lineTo(fArr7[10], fArr7[11]);
                return;
            }
            fArr[i3] = fArr[i3] * 0.3f * this.f53002a;
            i3++;
        }
    }

    @Override // com.applovin.impl.adview.AbstractC4145e
    /* JADX INFO: renamed from: a */
    public void mo45995a(int i3) {
        setViewScale(i3 / 30.0f);
        m46018a();
    }

    protected float getCenter() {
        return getSize() / 2.0f;
    }

    protected float getStrokeWidth() {
        return this.f53002a * 2.0f;
    }

    @Override // com.applovin.impl.adview.AbstractC4145e
    public AbstractC4145e.a getStyle() {
        return AbstractC4145e.a.TRANSPARENT_SKIP;
    }

    @Override // android.view.View
    protected void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        float center = getCenter();
        canvas.drawCircle(center, center, center, f53025f);
        Paint paint = f53026g;
        paint.setStrokeWidth(getStrokeWidth());
        canvas.drawPath(this.f53028d, paint);
    }
}
