package com.facebook.ads.redexgen.core;

import com.facebook.ads.AdError;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.c3 */
/* JADX INFO: loaded from: assets/audience_network.dex */
public class C9369c3 implements InterfaceC74706X {
    public final /* synthetic */ AbstractC9379cD A00;
    public final /* synthetic */ InterfaceC71731g A01;
    public final /* synthetic */ C71741h A02;
    public final /* synthetic */ C9237Zs A03;
    public final /* synthetic */ boolean A04;

    public C9369c3(C71741h c71741h, C9237Zs c9237Zs, boolean z2, AbstractC9379cD abstractC9379cD, InterfaceC71731g interfaceC71731g) {
        this.A02 = c71741h;
        this.A03 = c9237Zs;
        this.A04 = z2;
        this.A00 = abstractC9379cD;
        this.A01 = interfaceC71731g;
    }

    private void A00(boolean z2) {
        if (z2) {
            if (C8187Im.A1g(this.A03) && this.A04) {
                this.A02.A02.add(AbstractC8606Pc.A01(this.A03, this.A00, 1, new C9370c4(this)));
                return;
            } else {
                this.A01.AB5();
                return;
            }
        }
        this.A01.AB4(AdError.CACHE_ERROR);
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC74706X
    public final void ABT() {
        A00(false);
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC74706X
    public final void ABc() {
        A00(true);
    }
}
