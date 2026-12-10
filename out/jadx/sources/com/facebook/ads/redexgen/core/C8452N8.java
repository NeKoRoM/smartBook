package com.facebook.ads.redexgen.core;

import android.view.View;
import android.view.ViewGroup;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.N8 */
/* JADX INFO: loaded from: assets/audience_network.dex */
public final class C8452N8 extends View {
    public InterfaceC8451N7 A00;

    public C8452N8(C9237Zs c9237Zs, InterfaceC8451N7 interfaceC8451N7) {
        super(c9237Zs);
        this.A00 = interfaceC8451N7;
        setLayoutParams(new ViewGroup.LayoutParams(0, 0));
    }

    @Override // android.view.View
    public final void onWindowVisibilityChanged(int i3) {
        InterfaceC8451N7 interfaceC8451N7 = this.A00;
    }
}
