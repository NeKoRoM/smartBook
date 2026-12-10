package com.facebook.ads.redexgen.core;

import com.facebook.ads.AdError;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.c5 */
/* JADX INFO: loaded from: assets/audience_network.dex */
public class C9371c5 implements InterfaceC744264 {
    public final /* synthetic */ AbstractC9379cD A00;
    public final /* synthetic */ InterfaceC71731g A01;
    public final /* synthetic */ C71741h A02;
    public final /* synthetic */ C9237Zs A03;
    public final /* synthetic */ boolean A04;

    public C9371c5(C71741h c71741h, C9237Zs c9237Zs, boolean z2, AbstractC9379cD abstractC9379cD, InterfaceC71731g interfaceC71731g) {
        this.A02 = c71741h;
        this.A03 = c9237Zs;
        this.A04 = z2;
        this.A00 = abstractC9379cD;
        this.A01 = interfaceC71731g;
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC744264
    public final void ABB() {
        if (C8187Im.A1g(this.A03) && this.A04) {
            this.A02.A02.add(AbstractC8606Pc.A01(this.A03, this.A00, 1, new C9372c6(this)));
        } else {
            this.A01.AB5();
        }
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC744264
    public final void ABC() {
        this.A01.AB4(AdError.CACHE_ERROR);
    }
}
