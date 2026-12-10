package com.facebook.ads.redexgen.core;

import android.graphics.Paint;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.RC */
/* JADX INFO: loaded from: assets/audience_network.dex */
public class C8704RC extends Paint {
    public final /* synthetic */ C8705RD A00;
    public final /* synthetic */ boolean A01;

    public C8704RC(C8705RD c8705rd, boolean z2) {
        this.A00 = c8705rd;
        this.A01 = z2;
        setStyle(Paint.Style.FILL_AND_STROKE);
        setStrokeCap(Paint.Cap.ROUND);
        setStrokeWidth(3.0f);
        setAntiAlias(true);
        setColor(this.A01 ? -1 : -10066330);
    }
}
