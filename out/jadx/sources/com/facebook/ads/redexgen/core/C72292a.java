package com.facebook.ads.redexgen.core;

import android.view.View;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.2a */
/* JADX INFO: loaded from: assets/audience_network.dex */
public class C72292a extends C72723I {
    @Override // com.facebook.ads.redexgen.core.C7993Fa, com.facebook.ads.redexgen.core.C72823S
    public final void A0C(View view, int i3) {
        view.setImportantForAccessibility(i3);
    }

    @Override // com.facebook.ads.redexgen.core.C72823S
    public final boolean A0J(View view) {
        return view.isAttachedToWindow();
    }
}
