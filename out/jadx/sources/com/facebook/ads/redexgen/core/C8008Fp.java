package com.facebook.ads.redexgen.core;

import android.view.ViewGroup;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Fp */
/* JADX INFO: loaded from: assets/audience_network.dex */
public final class C8008Fp extends AbstractC9380cE {
    public final C9237Zs A00;
    public final C8233JW A01;

    public C8008Fp(C9237Zs c9237Zs, C72663C c72663c, List<C9007W7> list, C8233JW c8233jw) {
        super(c72663c, list, c9237Zs);
        this.A00 = c9237Zs;
        this.A01 = c8233jw == null ? new C8233JW() : c8233jw;
    }

    /* JADX INFO: Access modifiers changed from: private */
    @Override // com.facebook.ads.redexgen.core.AbstractC73524c
    /* JADX INFO: renamed from: A01, reason: merged with bridge method [inline-methods] */
    public final C8970VW A0C(ViewGroup viewGroup, int i3) {
        return new C8970VW(new C8415MX(this.A00, this.A01));
    }

    @Override // com.facebook.ads.redexgen.core.AbstractC73524c
    /* JADX INFO: renamed from: A0H */
    public final void A0D(C8970VW c8970vw, int i3) {
        super.A0D(c8970vw, i3);
        C8415MX c8415mx = (C8415MX) c8970vw.A0j();
        A0F(c8415mx.getImageCardView(), i3);
        if (((AbstractC9380cE) this).A01.get(i3) != null) {
            c8415mx.setTitle(((AbstractC9380cE) this).A01.get(i3).getAdHeadline());
            c8415mx.setSubtitle(((AbstractC9380cE) this).A01.get(i3).getAdLinkDescription());
            c8415mx.setButtonText(((AbstractC9380cE) this).A01.get(i3).getAdCallToAction());
        }
        C9007W7 c9007w7 = ((AbstractC9380cE) this).A01.get(i3);
        ArrayList arrayList = new ArrayList();
        arrayList.add(c8415mx);
        c9007w7.A1O(c8415mx, c8415mx, arrayList);
    }
}
