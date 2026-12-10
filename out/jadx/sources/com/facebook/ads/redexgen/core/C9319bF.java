package com.facebook.ads.redexgen.core;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.bF */
/* JADX INFO: loaded from: assets/audience_network.dex */
public class C9319bF implements InterfaceC72372i {
    public final /* synthetic */ C7994Fb A00;

    public C9319bF(C7994Fb c7994Fb) {
        this.A00 = c7994Fb;
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC72372i
    public final void A5a(Canvas canvas, RectF rectF, float f3, Paint paint) {
        canvas.drawRoundRect(rectF, f3, f3, paint);
    }
}
