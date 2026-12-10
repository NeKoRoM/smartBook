package com.facebook.ads.redexgen.core;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.VG */
/* JADX INFO: loaded from: assets/audience_network.dex */
public class C8955VG implements InterfaceC8533OR {
    public final /* synthetic */ C8949VA A00;

    public C8955VG(C8949VA c8949va) {
        this.A00 = c8949va;
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC8533OR
    public final void AB7() {
        if (this.A00.A0V()) {
            this.A00.A0L();
            this.A00.A0a.setToolbarActionMessage("");
            this.A00.A0a.setToolbarActionMode(0);
        }
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC8533OR
    public final void ACc() {
        this.A00.A0F = false;
        this.A00.A0O.A07();
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC8533OR
    public final void ACd() {
        this.A00.A0F = true;
        this.A00.A0O.A06();
    }
}
