package com.facebook.ads.redexgen.core;

import android.view.View;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.TW */
/* JADX INFO: loaded from: assets/audience_network.dex */
public class C8847TW implements InterfaceC8585PH {
    public final /* synthetic */ C8846TV A00;

    public C8847TW(C8846TV c8846tv) {
        this.A00 = c8846tv;
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC8585PH
    public final void AE4(View view) {
        if (this.A00.A09) {
            this.A00.A07 = false;
        }
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC8585PH
    public final void AE6(View view) {
        AbstractC8901UO abstractC8901UO = (AbstractC8901UO) view;
        abstractC8901UO.A16();
        if (this.A00.A09) {
            this.A00.A07 = true;
        }
        if (this.A00.A04.A0Z() && ((Integer) abstractC8901UO.getTag(-1593835536)).intValue() == 0) {
            this.A00.A04.A0U();
        }
    }
}
