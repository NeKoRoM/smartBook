package com.facebook.ads.redexgen.core;

import java.io.Serializable;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.2R */
/* JADX INFO: loaded from: assets/audience_network.dex */
public final class C72202R implements Serializable {
    public C72192Q A00;
    public C72192Q A01;

    public C72202R() {
        this(0.5d, 0.5d);
    }

    public C72202R(double d3) {
        this(d3, 0.5d);
    }

    public C72202R(double d3, double d4) {
        this.A00 = new C72192Q(d3);
        this.A01 = new C72192Q(d4);
        A02();
    }

    public final C72192Q A00() {
        return this.A00;
    }

    public final C72192Q A01() {
        return this.A01;
    }

    public final void A02() {
        this.A00.A07();
        this.A01.A07();
    }

    public final void A03() {
        this.A00.A08();
        this.A01.A08();
    }

    public final void A04(double d3, double d4) {
        this.A00.A09(d3, d4);
    }

    public final void A05(double d3, double d4) {
        this.A01.A09(d3, d4);
    }
}
