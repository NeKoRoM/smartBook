package com.facebook.ads.redexgen.core;

import android.view.ViewGroup;
import java.util.List;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Fo */
/* JADX INFO: loaded from: assets/audience_network.dex */
public final class C8007Fo extends AbstractC9380cE {
    public final C9237Zs A00;

    public C8007Fo(C72663C c72663c, List<C9007W7> list, C9237Zs c9237Zs) {
        super(c72663c, list, c9237Zs);
        this.A00 = c9237Zs;
    }

    /* JADX INFO: Access modifiers changed from: private */
    @Override // com.facebook.ads.redexgen.core.AbstractC73524c
    /* JADX INFO: renamed from: A01, reason: merged with bridge method [inline-methods] */
    public final C8970VW A0C(ViewGroup viewGroup, int i3) {
        return new C8970VW(new C8420Mc(this.A00));
    }

    @Override // com.facebook.ads.redexgen.core.AbstractC73524c
    /* JADX INFO: renamed from: A0H, reason: merged with bridge method [inline-methods] */
    public final void A0D(C8970VW c8970vw, int i3) {
        super.A0D(c8970vw, i3);
        C8420Mc c8420Mc = (C8420Mc) c8970vw.A0j();
        C8443Mz imageView = (C8443Mz) c8420Mc.getImageCardView();
        imageView.setImageDrawable(null);
        A0F(imageView, i3);
        C9007W7 childAd = ((AbstractC9380cE) this).A01.get(i3);
        childAd.A11().A0K(this.A00);
        childAd.A1N(c8420Mc, c8420Mc);
    }
}
