package com.bytedance.sdk.component.adexpress.dynamic.dynamicview;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.drawable.GradientDrawable;
import com.bytedance.component.sdk.annotation.ColorInt;

/* JADX INFO: renamed from: com.bytedance.sdk.component.adexpress.dynamic.dynamicview.Sg */
/* JADX INFO: loaded from: classes11.dex */
public class C6031Sg extends GradientDrawable {

    /* JADX INFO: renamed from: Sg */
    private final Paint f64315Sg;
    protected Path YFl;

    public C6031Sg() {
        this.YFl = new Path();
        Paint paint = new Paint(1);
        this.f64315Sg = paint;
        paint.setColor(-1);
    }

    public C6031Sg(GradientDrawable.Orientation orientation, @ColorInt int[] iArr) {
        super(orientation, iArr);
        this.YFl = new Path();
        Paint paint = new Paint(1);
        this.f64315Sg = paint;
        paint.setColor(-1);
    }

    public void YFl(int i3, int i4, int i5, int i6) {
        this.YFl.addRect(i3, i4, i5, i6, Path.Direction.CW);
        invalidateSelf();
    }

    protected void YFl(Canvas canvas) {
        super.draw(canvas);
    }

    @Override // android.graphics.drawable.GradientDrawable, android.graphics.drawable.Drawable
    public void draw(Canvas canvas) {
        Path path = this.YFl;
        if (path == null || path.isEmpty()) {
            YFl(canvas);
            return;
        }
        int iSaveLayer = canvas.saveLayer(0.0f, 0.0f, canvas.getWidth(), canvas.getHeight(), this.f64315Sg, 31);
        YFl(canvas);
        this.f64315Sg.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.CLEAR));
        canvas.drawPath(this.YFl, this.f64315Sg);
        this.f64315Sg.setXfermode(null);
        canvas.restoreToCount(iSaveLayer);
    }
}
