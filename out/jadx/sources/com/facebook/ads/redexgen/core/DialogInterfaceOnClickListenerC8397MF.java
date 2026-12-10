package com.facebook.ads.redexgen.core;

import android.content.DialogInterface;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.MF */
/* JADX INFO: loaded from: assets/audience_network.dex */
public class DialogInterfaceOnClickListenerC8397MF implements DialogInterface.OnClickListener {
    public final /* synthetic */ C8977Vd A00;

    public DialogInterfaceOnClickListenerC8397MF(C8977Vd c8977Vd) {
        this.A00 = c8977Vd;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public final void onClick(DialogInterface dialogInterface, int i3) {
        dialogInterface.cancel();
    }
}
