package com.facebook.ads.redexgen.core;

import android.graphics.drawable.Drawable;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.bG */
/* JADX INFO: loaded from: assets/audience_network.dex */
public class C9320bG implements InterfaceC72342f {
    public Drawable A00;
    public final /* synthetic */ AbstractC72332e A01;

    public C9320bG(AbstractC72332e abstractC72332e) {
        this.A01 = abstractC72332e;
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC72342f
    public final Drawable A6h() {
        return this.A00;
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC72342f
    public final AbstractC72332e A6i() {
        return this.A01;
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC72342f
    public final boolean A89() {
        return this.A01.getPreventCornerOverlap();
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC72342f
    public final boolean A8e() {
        return this.A01.getUseCompatPadding();
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC72342f
    public final void AGK(Drawable drawable) {
        this.A00 = drawable;
        this.A01.setBackgroundDrawable(drawable);
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC72342f
    public final void AGX(int i3, int i4) {
        if (i3 > this.A01.A01) {
            super/*android.widget.FrameLayout*/.setMinimumWidth(i3);
        }
        if (i4 > this.A01.A00) {
            super/*android.widget.FrameLayout*/.setMinimumHeight(i4);
        }
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC72342f
    public final void AGe(int i3, int i4, int i5, int i6) {
        this.A01.A05.set(i3, i4, i5, i6);
        super/*android.widget.FrameLayout*/.setPadding(this.A01.A04.left + i3, this.A01.A04.top + i4, this.A01.A04.right + i5, this.A01.A04.bottom + i6);
    }
}
