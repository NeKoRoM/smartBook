package com.facebook.ads.redexgen.core;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.bD */
/* JADX INFO: loaded from: assets/audience_network.dex */
public class C9317bD implements InterfaceC72372i {
    public final /* synthetic */ C9316bC A00;

    public C9317bD(C9316bC c9316bC) {
        this.A00 = c9316bC;
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC72372i
    public final void A5a(Canvas canvas, RectF rectF, float f3, Paint paint) {
        float f4 = f3 * 2.0f;
        float fWidth = (rectF.width() - f4) - 1.0f;
        float fHeight = (rectF.height() - f4) - 1.0f;
        Paint paint2 = paint;
        Canvas canvas2 = canvas;
        if (f3 >= 1.0f) {
            float f5 = f3 + 0.5f;
            this.A00.A00.set(-f5, -f5, f5, f5);
            int iSave = canvas2.save();
            canvas2.translate(rectF.left + f5, rectF.top + f5);
            canvas2.drawArc(this.A00.A00, 180.0f, 90.0f, true, paint2);
            canvas2.translate(fWidth, 0.0f);
            canvas2.rotate(90.0f);
            canvas2.drawArc(this.A00.A00, 180.0f, 90.0f, true, paint2);
            canvas2.translate(fHeight, 0.0f);
            canvas2.rotate(90.0f);
            canvas2.drawArc(this.A00.A00, 180.0f, 90.0f, true, paint2);
            canvas2.translate(fWidth, 0.0f);
            canvas2.rotate(90.0f);
            canvas2 = canvas2;
            canvas2.drawArc(this.A00.A00, 180.0f, 90.0f, true, paint2);
            canvas2.restoreToCount(iSave);
            float f6 = (rectF.left + f5) - 1.0f;
            float innerWidth = rectF.top;
            float innerHeight = (rectF.right - f5) + 1.0f;
            float roundedCornerRadius = rectF.top + f5;
            canvas2.drawRect(f6, innerWidth, innerHeight, roundedCornerRadius, paint2);
            float f7 = (rectF.left + f5) - 1.0f;
            float innerWidth2 = rectF.bottom - f5;
            float innerHeight2 = (rectF.right - f5) + 1.0f;
            float roundedCornerRadius2 = rectF.bottom;
            paint2 = paint2;
            canvas2.drawRect(f7, innerWidth2, innerHeight2, roundedCornerRadius2, paint2);
        }
        float f8 = rectF.left;
        float innerWidth3 = rectF.top + f3;
        float innerHeight3 = rectF.right;
        canvas2.drawRect(f8, innerWidth3, innerHeight3, rectF.bottom - f3, paint2);
    }
}
