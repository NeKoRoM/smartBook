package com.facebook.ads.redexgen.core;

import android.content.DialogInterface;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Ve */
/* JADX INFO: loaded from: assets/audience_network.dex */
public class C8978Ve extends AbstractRunnableC8294KY {
    public final /* synthetic */ DialogInterface A00;
    public final /* synthetic */ DialogInterfaceOnClickListenerC8398MG A01;

    public C8978Ve(DialogInterfaceOnClickListenerC8398MG dialogInterfaceOnClickListenerC8398MG, DialogInterface dialogInterface) {
        this.A01 = dialogInterfaceOnClickListenerC8398MG;
        this.A00 = dialogInterface;
    }

    @Override // com.facebook.ads.redexgen.core.AbstractRunnableC8294KY
    public final void A06() {
        if (this.A01.A01.A02 != null) {
            this.A01.A01.A02.AES(AbstractC8275KE.A03(this.A01.A01.A00), new C8758S4().A05(this.A01.A01.A02(this.A01.A00.getText().toString())).A08());
        }
        this.A00.cancel();
    }
}
