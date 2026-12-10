package com.bytedance.sdk.component.adexpress.dynamic.dynamicview;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;

/* JADX INFO: loaded from: classes8.dex */
public class YFl extends C6031Sg {

    /* JADX INFO: renamed from: tN */
    private final Bitmap f64318tN;

    /* JADX INFO: renamed from: Sg */
    private final Rect f64317Sg = new Rect();
    private final Paint AlY = new Paint(1);

    public YFl(Bitmap bitmap, C6031Sg c6031Sg) {
        this.f64318tN = bitmap;
        if (c6031Sg != null) {
            this.YFl = c6031Sg.YFl;
        }
    }

    @Override // com.bytedance.sdk.component.adexpress.dynamic.dynamicview.C6031Sg
    protected void YFl(Canvas canvas) {
        canvas.drawBitmap(this.f64318tN, this.f64317Sg, getBounds(), this.AlY);
    }

    @Override // android.graphics.drawable.GradientDrawable, android.graphics.drawable.Drawable
    protected void onBoundsChange(Rect rect) {
        super.onBoundsChange(rect);
        int iHeight = rect.height();
        int iWidth = rect.width();
        int width = this.f64318tN.getWidth();
        int height = this.f64318tN.getHeight();
        this.f64317Sg.set(0, 0, width, height);
        if (height >= iHeight && width >= iWidth) {
            if (width > iWidth) {
                Rect rect2 = this.f64317Sg;
                int i3 = (width - iWidth) / 2;
                rect2.left = i3;
                rect2.right = i3 + iWidth;
            }
            if (height > iHeight) {
                Rect rect3 = this.f64317Sg;
                int i4 = (height - iHeight) / 2;
                rect3.top = i4;
                rect3.bottom = i4 + iHeight;
                return;
            }
            return;
        }
        float f3 = iHeight;
        float f4 = f3 * 1.0f;
        float f5 = height;
        float f6 = f4 / f5;
        float f7 = iWidth;
        float f8 = 1.0f * f7;
        float f9 = width;
        if (Math.max(f6, f8 / f9) > f6) {
            int i5 = (int) ((f4 / f7) * f9);
            Rect rect4 = this.f64317Sg;
            int i6 = (height - i5) / 2;
            rect4.top = i6;
            rect4.bottom = i6 + i5;
            return;
        }
        int i7 = (int) ((f8 / f3) * f5);
        Rect rect5 = this.f64317Sg;
        int i8 = (width - i7) / 2;
        rect5.left = i8;
        rect5.right = i8 + i7;
    }
}
