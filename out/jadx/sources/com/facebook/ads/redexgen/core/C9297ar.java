package com.facebook.ads.redexgen.core;

import android.view.View;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.ar */
/* JADX INFO: loaded from: assets/audience_network.dex */
public class C9297ar extends AbstractC73484Y {
    public C9297ar(AbstractC73644o abstractC73644o) {
        super(abstractC73644o, null);
    }

    @Override // com.facebook.ads.redexgen.core.AbstractC73484Y
    public final int A06() {
        return this.A02.A0h();
    }

    @Override // com.facebook.ads.redexgen.core.AbstractC73484Y
    public final int A07() {
        return this.A02.A0h() - this.A02.A0f();
    }

    @Override // com.facebook.ads.redexgen.core.AbstractC73484Y
    public final int A08() {
        return this.A02.A0f();
    }

    @Override // com.facebook.ads.redexgen.core.AbstractC73484Y
    public final int A09() {
        return this.A02.A0i();
    }

    @Override // com.facebook.ads.redexgen.core.AbstractC73484Y
    public final int A0A() {
        return this.A02.A0e();
    }

    @Override // com.facebook.ads.redexgen.core.AbstractC73484Y
    public final int A0B() {
        return (this.A02.A0h() - this.A02.A0e()) - this.A02.A0f();
    }

    @Override // com.facebook.ads.redexgen.core.AbstractC73484Y
    public final int A0C(View view) {
        return this.A02.A0n(view) + ((C73654p) view.getLayoutParams()).rightMargin;
    }

    @Override // com.facebook.ads.redexgen.core.AbstractC73484Y
    public final int A0D(View view) {
        C73654p c73654p = (C73654p) view.getLayoutParams();
        return this.A02.A0m(view) + c73654p.leftMargin + c73654p.rightMargin;
    }

    @Override // com.facebook.ads.redexgen.core.AbstractC73484Y
    public final int A0E(View view) {
        C73654p c73654p = (C73654p) view.getLayoutParams();
        return this.A02.A0l(view) + c73654p.topMargin + c73654p.bottomMargin;
    }

    @Override // com.facebook.ads.redexgen.core.AbstractC73484Y
    public final int A0F(View view) {
        return this.A02.A0k(view) - ((C73654p) view.getLayoutParams()).leftMargin;
    }

    @Override // com.facebook.ads.redexgen.core.AbstractC73484Y
    public final int A0G(View view) {
        this.A02.A1E(view, true, this.A01);
        return this.A01.right;
    }

    @Override // com.facebook.ads.redexgen.core.AbstractC73484Y
    public final int A0H(View view) {
        this.A02.A1E(view, true, this.A01);
        return this.A01.left;
    }

    @Override // com.facebook.ads.redexgen.core.AbstractC73484Y
    public final void A0J(int i3) {
        this.A02.A0z(i3);
    }
}
