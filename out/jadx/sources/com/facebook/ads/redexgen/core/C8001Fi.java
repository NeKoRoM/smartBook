package com.facebook.ads.redexgen.core;

import com.facebook.ads.CacheFlag;
import java.util.EnumSet;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Fi */
/* JADX INFO: loaded from: assets/audience_network.dex */
public final class C8001Fi extends AbstractC9360bu {
    public C8001Fi(C9237Zs c9237Zs, C71861t c71861t) {
        super(c9237Zs, c71861t);
    }

    private C9358bs A00(Runnable runnable) {
        return new C9358bs(this, runnable);
    }

    @Override // com.facebook.ads.redexgen.core.AbstractC9360bu
    public final AbstractC71451E A0H() {
        C9401cZ successfullyLoadedAdapter = (C9401cZ) this.A01;
        if (successfullyLoadedAdapter != null) {
            return successfullyLoadedAdapter.A09();
        }
        return null;
    }

    @Override // com.facebook.ads.redexgen.core.AbstractC9360bu
    public final void A0O() {
        C9401cZ interstitialAdapter = (C9401cZ) this.A01;
        interstitialAdapter.A0B();
    }

    @Override // com.facebook.ads.redexgen.core.AbstractC9360bu
    public final void A0Q(InterfaceC71200p interfaceC71200p, C75808W c75808w, C75788U c75788u, C71871u c71871u) {
        C9401cZ c9401cZ = (C9401cZ) interfaceC71200p;
        C9359bt c9359bt = new C9359bt(this, c71871u, c9401cZ);
        A0G().postDelayed(c9359bt, c75808w.A05().A05());
        EnumSet<CacheFlag> enumSet = this.A08.A0B;
        if (enumSet == null) {
            enumSet = CacheFlag.ALL;
        }
        c9401cZ.A0A(this.A0B, A00(c9359bt), c71871u, enumSet, this.A08.A04, this.A08.A05, this.A08.A02);
    }
}
