package com.facebook.ads.redexgen.core;

import android.net.Uri;
import com.mbridge.msdk.playercommon.exoplayer2.C16907C;
import java.io.IOException;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.DQ */
/* JADX INFO: loaded from: assets/audience_network.dex */
public final class C7880DQ extends AbstractC9099Xb implements InterfaceC7949Eq {
    public long A00;
    public boolean A01;
    public final int A02;
    public final int A03;
    public final Uri A04;
    public final InterfaceC7792C0 A05;
    public final InterfaceC8077Gy A06;
    public final Object A07;
    public final String A08;

    public C7880DQ(Uri uri, InterfaceC8077Gy interfaceC8077Gy, InterfaceC7792C0 interfaceC7792C0, int i3, String str, int i4, Object obj) {
        this.A04 = uri;
        this.A06 = interfaceC8077Gy;
        this.A05 = interfaceC7792C0;
        this.A03 = i3;
        this.A08 = str;
        this.A02 = i4;
        this.A00 = C16907C.TIME_UNSET;
        this.A07 = obj;
    }

    private void A00(long j3, boolean z2) {
        this.A00 = j3;
        this.A01 = z2;
        A01(new C9090XS(this.A00, this.A01, false, this.A07), null);
    }

    @Override // com.facebook.ads.redexgen.core.AbstractC9099Xb
    public final void A02() {
    }

    @Override // com.facebook.ads.redexgen.core.AbstractC9099Xb
    public final void A03(InterfaceC9194ZB interfaceC9194ZB, boolean z2) {
        A00(this.A00, false);
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC7954Ev
    public final InterfaceC9092XU A56(C7952Et c7952Et, InterfaceC8070Gr interfaceC8070Gr) {
        AbstractC8120Hf.A03(c7952Et.A02 == 0);
        return new C7894Dg(this.A04, this.A06.A4t(), this.A05.A4x(), this.A03, A00(c7952Et), this, interfaceC8070Gr, this.A08, this.A02);
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC7954Ev
    public final void AAo() throws IOException {
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC7949Eq
    public final void ADc(long j3, boolean z2) {
        if (j3 == C16907C.TIME_UNSET) {
            j3 = this.A00;
        }
        if (this.A00 == j3 && this.A01 == z2) {
            return;
        }
        A00(j3, z2);
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC7954Ev
    public final void AF3(InterfaceC9092XU interfaceC9092XU) {
        ((C7894Dg) interfaceC9092XU).A0R();
    }
}
