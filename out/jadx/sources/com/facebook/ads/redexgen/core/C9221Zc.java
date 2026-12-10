package com.facebook.ads.redexgen.core;

import android.content.Context;
import android.view.View;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Zc */
/* JADX INFO: loaded from: assets/audience_network.dex */
public class C9221Zc implements InterfaceC8284KO {
    @Override // com.facebook.ads.redexgen.core.InterfaceC8284KO
    public final void AFg(Throwable th, Object obj) {
        if (obj instanceof InterfaceC75267e) {
            C9237Zs adContext = ((InterfaceC75267e) obj).A6G();
            if (adContext != null) {
                adContext.A0P(th);
                return;
            }
            return;
        }
        if (!(obj instanceof View)) {
            return;
        }
        Context context = ((View) obj).getContext();
        if (!(context instanceof C9237Zs)) {
            return;
        }
        ((C9237Zs) context).A0P(th);
    }
}
