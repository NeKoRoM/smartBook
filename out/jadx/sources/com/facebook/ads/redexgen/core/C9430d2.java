package com.facebook.ads.redexgen.core;

import java.io.File;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.d2 */
/* JADX INFO: loaded from: assets/audience_network.dex */
public final class C9430d2 implements InterfaceC707303<File> {
    @Override // com.facebook.ads.redexgen.core.InterfaceC707303
    public final C707202<File> A3i(File file, InterfaceC70910L interfaceC70910L) {
        if (file.exists()) {
            return new C707202<>(true, file);
        }
        return new C707202<>(false, null);
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC707303
    public final void A4q(File file, InterfaceC70910L interfaceC70910L) {
    }
}
