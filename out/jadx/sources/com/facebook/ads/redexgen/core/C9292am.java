package com.facebook.ads.redexgen.core;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.am */
/* JADX INFO: loaded from: assets/audience_network.dex */
public class C9292am implements InterfaceC73584i {
    public final /* synthetic */ C7980FL A00;

    public C9292am(C7980FL c7980fl) {
        this.A00 = c7980fl;
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC73584i
    public final void AB9(AbstractC738256 abstractC738256) {
        abstractC738256.A0X(true);
        if (abstractC738256.A06 != null && abstractC738256.A07 == null) {
            abstractC738256.A06 = null;
        }
        abstractC738256.A07 = null;
        if (!abstractC738256.A0A() && !this.A00.A1v(abstractC738256.A0H) && abstractC738256.A0c()) {
            this.A00.removeDetachedView(abstractC738256.A0H, false);
        }
    }
}
