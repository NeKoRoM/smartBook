package com.facebook.ads.redexgen.core;

import android.graphics.PointF;
import android.util.DisplayMetrics;
import android.view.View;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.CG */
/* JADX INFO: loaded from: assets/audience_network.dex */
public class C7808CG extends C9298as {
    public static String[] A01 = {"5vbH5h", "J", "C4GDfN5QjjsYSTm6MxZFmUsCMcA9wBBJ", "6VFwzkwOMMM2Di2Z85K5QmwqwgWhrd8W", "uhhUuQP5WsjWPtKrx", "v18Pv4VwePGedZr395LFzqQB6yfdWBSj", "eHjrumjSh1wPfIUStRl2rH8Zl9vSSm7d", "psLA63BrOeuZ89bQmrhMweOfIVNK7DGd"};
    public final /* synthetic */ C7805CD A00;

    /* JADX WARN: Failed to parse debug info
    java.lang.ArrayIndexOutOfBoundsException
     */
    @Override // com.facebook.ads.redexgen.core.C9298as
    public final int A0O(View view, int i3) {
        AbstractC73644o abstractC73644oA08 = A08();
        if (!abstractC73644oA08.A20()) {
            return 0;
        }
        C73654p c73654p = (C73654p) view.getLayoutParams();
        int iA0N = A0N(abstractC73644oA08.A0k(view) - c73654p.leftMargin, abstractC73644oA08.A0n(view) + c73654p.rightMargin, abstractC73644oA08.A0e(), abstractC73644oA08.A0h() - abstractC73644oA08.A0f(), i3) + this.A00.A02;
        if (A01[0].length() != 6) {
            throw new RuntimeException();
        }
        String[] strArr = A01;
        strArr[6] = "LE8phwfR0RxAHMOOl0X9IEx3wOgwcDNd";
        strArr[7] = "Bj9ROfqsKQjGAcpCTsOWpU0U4DTJlpud";
        return iA0N;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C7808CG(C7805CD c7805cd, C9237Zs c9237Zs) {
        super(c9237Zs);
        this.A00 = c7805cd;
    }

    @Override // com.facebook.ads.redexgen.core.C9298as
    public final float A0J(DisplayMetrics displayMetrics) {
        return this.A00.A00 / displayMetrics.densityDpi;
    }

    @Override // com.facebook.ads.redexgen.core.C9298as
    public final int A0K() {
        return -1;
    }

    @Override // com.facebook.ads.redexgen.core.C9298as
    public final PointF A0P(int i3) {
        return this.A00.A4k(i3);
    }
}
