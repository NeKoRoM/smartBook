package com.facebook.ads.redexgen.core;

import android.content.Context;
import android.util.DisplayMetrics;
import android.view.View;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.FN */
/* JADX INFO: loaded from: assets/audience_network.dex */
public class C7982FN extends C9298as {
    public final /* synthetic */ C7981FM A00;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C7982FN(C7981FM c7981fm, Context context) {
        super(context);
        this.A00 = c7981fm;
    }

    @Override // com.facebook.ads.redexgen.core.C9298as, com.facebook.ads.redexgen.core.AbstractC737751
    public final void A0I(View view, C737953 c737953, C73754z c73754z) {
        int[] iArrA0H = this.A00.A0H(((AbstractC9284ad) this.A00).A00.getLayoutManager(), view);
        int time = iArrA0H[0];
        int dy = iArrA0H[1];
        int dx = A0M(Math.max(Math.abs(time), Math.abs(dy)));
        if (dx > 0) {
            c73754z.A04(time, dy, dx, ((C9298as) this).A04);
        }
    }

    @Override // com.facebook.ads.redexgen.core.C9298as
    public final float A0J(DisplayMetrics displayMetrics) {
        return 100.0f / displayMetrics.densityDpi;
    }

    @Override // com.facebook.ads.redexgen.core.C9298as
    public final int A0L(int i3) {
        return Math.min(100, super.A0L(i3));
    }
}
