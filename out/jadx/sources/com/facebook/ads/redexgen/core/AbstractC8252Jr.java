package com.facebook.ads.redexgen.core;

import com.facebook.ads.sync.SyncModifiableBundle;
import java.util.Map;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Jr */
/* JADX INFO: loaded from: assets/audience_network.dex */
public abstract class AbstractC8252Jr implements InterfaceC8787SX {
    public final C8260Jz A00;
    public final EnumC8792Sc A01;

    public AbstractC8252Jr(C8260Jz c8260Jz, EnumC8792Sc enumC8792Sc) {
        this.A00 = c8260Jz;
        this.A01 = enumC8792Sc;
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC8787SX
    public void A3v(Map<InterfaceC8769SF, EnumC8792Sc> map, Map<SyncModifiableBundle, EnumC8779SP> map2) {
        map.put(this.A00, this.A01);
    }
}
