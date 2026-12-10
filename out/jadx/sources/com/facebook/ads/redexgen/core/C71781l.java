package com.facebook.ads.redexgen.core;

import android.view.View;
import android.view.WindowInsets;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.1l */
/* JADX INFO: loaded from: assets/audience_network.dex */
public class C71781l extends C72292a {
    @Override // com.facebook.ads.redexgen.core.C72823S
    public final C72993k A08(View view, C72993k c72993k) {
        WindowInsets result = (WindowInsets) C72993k.A01(c72993k);
        WindowInsets unwrapped = view.dispatchApplyWindowInsets(result);
        if (unwrapped != result) {
            result = new WindowInsets(unwrapped);
        }
        return C72993k.A00(result);
    }

    @Override // com.facebook.ads.redexgen.core.C72823S
    public final C72993k A09(View view, C72993k c72993k) {
        WindowInsets result = (WindowInsets) C72993k.A01(c72993k);
        WindowInsets unwrapped = view.onApplyWindowInsets(result);
        if (unwrapped != result) {
            result = new WindowInsets(unwrapped);
        }
        return C72993k.A00(result);
    }

    @Override // com.facebook.ads.redexgen.core.C72823S
    public final void A0B(View view) {
        view.stopNestedScroll();
    }

    @Override // com.facebook.ads.redexgen.core.C72823S
    public final void A0F(View view, final InterfaceC72673D interfaceC72673D) {
        if (interfaceC72673D == null) {
            view.setOnApplyWindowInsetsListener(null);
        } else {
            view.setOnApplyWindowInsetsListener(new View.OnApplyWindowInsetsListener() { // from class: com.facebook.ads.redexgen.X.3R
                @Override // android.view.View.OnApplyWindowInsetsListener
                public final WindowInsets onApplyWindowInsets(View view2, WindowInsets windowInsets) {
                    C72993k compatInsets = interfaceC72673D.ABA(view2, C72993k.A00(windowInsets));
                    return (WindowInsets) C72993k.A01(compatInsets);
                }
            });
        }
    }
}
