package com.facebook.ads.redexgen.core;

import java.util.Set;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Ru */
/* JADX INFO: loaded from: assets/audience_network.dex */
public class C8748Ru {
    public C8752Ry A00;
    public Set<String> A01;
    public Set<String> A02;
    public boolean A03;
    public boolean A04 = true;

    public final C8748Ru A00(C8752Ry c8752Ry) {
        this.A00 = c8752Ry;
        return this;
    }

    public final C8748Ru A01(Set<String> pinnedCertificates) {
        this.A01 = pinnedCertificates;
        return this;
    }

    public final C8748Ru A02(Set<String> pinnedPublicKeys) {
        this.A02 = pinnedPublicKeys;
        return this;
    }

    public final C8748Ru A03(boolean z2) {
        this.A04 = z2;
        return this;
    }

    public final C8748Ru A04(boolean z2) {
        this.A03 = z2;
        return this;
    }

    public final C8749Rv A05() {
        return new C8749Rv(this.A00, this.A04, this.A02, this.A01, this.A03);
    }
}
