package com.facebook.ads.redexgen.core;

import android.graphics.drawable.Drawable;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.aD */
/* JADX INFO: loaded from: assets/audience_network.dex */
public class C9258aD extends AbstractRunnableC8294KY {
    public final /* synthetic */ Drawable A00;
    public final /* synthetic */ C74305s A01;
    public final /* synthetic */ C9007W7 A02;

    public C9258aD(C74305s c74305s, C9007W7 c9007w7, Drawable drawable) {
        this.A01 = c74305s;
        this.A02 = c9007w7;
        this.A00 = drawable;
    }

    @Override // com.facebook.ads.redexgen.core.AbstractRunnableC8294KY
    public final void A06() {
        this.A02.A1J(this.A00);
    }
}
