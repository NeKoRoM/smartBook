package com.facebook.ads.redexgen.core;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.TG */
/* JADX INFO: loaded from: assets/audience_network.dex */
public class C8831TG implements InterfaceC8763S9 {
    public final /* synthetic */ C8668Qc A00;

    public C8831TG(C8668Qc c8668Qc) {
        this.A00 = c8668Qc;
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC8763S9
    public final void AEd() {
        if (this.A00.A02 != null) {
            this.A00.A02.A4P(this.A00.A03.A8K());
        }
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC8763S9
    public final void AEf(C8765SB c8765sb) {
        if (this.A00.A02 == null) {
            return;
        }
        if (c8765sb != null && c8765sb.A00()) {
            this.A00.A02.A4P(this.A00.A03.A8L());
        } else {
            this.A00.A02.A4P(this.A00.A03.A8K());
        }
    }
}
