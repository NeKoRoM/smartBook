package com.facebook.ads.redexgen.core;

import android.graphics.drawable.Drawable;
import android.widget.ImageView;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.aE */
/* JADX INFO: loaded from: assets/audience_network.dex */
public class C9259aE implements InterfaceC74285q {
    public final /* synthetic */ ImageView A00;
    public final /* synthetic */ C74305s A01;
    public final /* synthetic */ C9007W7 A02;

    public C9259aE(C74305s c74305s, ImageView imageView, C9007W7 c9007w7) {
        this.A01 = c74305s;
        this.A00 = imageView;
        this.A02 = c9007w7;
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC74285q
    public final void AC9(Drawable drawable) {
        C9007W7.A0e(drawable, this.A00);
        this.A02.A1J(drawable);
    }
}
