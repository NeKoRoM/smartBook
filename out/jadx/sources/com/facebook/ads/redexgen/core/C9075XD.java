package com.facebook.ads.redexgen.core;

import com.facebook.ads.internal.exoplayer2.thirdparty.source.TrackGroup;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.XD */
/* JADX INFO: loaded from: assets/audience_network.dex */
public final class C9075XD implements InterfaceC8063Gk {
    public final float A00;
    public final float A01;
    public final int A02;
    public final int A03;
    public final int A04;
    public final long A05;
    public final InterfaceC8073Gu A06;
    public final InterfaceC8123Hi A07;

    public C9075XD(InterfaceC8073Gu interfaceC8073Gu) {
        this(interfaceC8073Gu, 10000, 25000, 25000, 0.75f, 0.75f, 2000L, InterfaceC8123Hi.A00);
    }

    public C9075XD(InterfaceC8073Gu interfaceC8073Gu, int i3, int i4, int i5, float f3, float f4, long j3, InterfaceC8123Hi interfaceC8123Hi) {
        this.A06 = interfaceC8073Gu;
        this.A03 = i3;
        this.A02 = i4;
        this.A04 = i5;
        this.A00 = f3;
        this.A01 = f4;
        this.A05 = j3;
        this.A07 = interfaceC8123Hi;
    }

    /* JADX INFO: Access modifiers changed from: private */
    @Override // com.facebook.ads.redexgen.core.InterfaceC8063Gk
    /* JADX INFO: renamed from: A00, reason: merged with bridge method [inline-methods] */
    public final C7856D2 A5A(TrackGroup trackGroup, int... iArr) {
        return new C7856D2(trackGroup, iArr, this.A06, this.A03, this.A02, this.A04, this.A00, this.A01, this.A05, this.A07);
    }
}
