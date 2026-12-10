package com.facebook.ads.redexgen.core;

import com.facebook.ads.sync.SyncModifiableBundle;
import java.util.Map;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Js */
/* JADX INFO: loaded from: assets/audience_network.dex */
public abstract class AbstractC8253Js implements InterfaceC8787SX {
    public final EnumC8779SP A00;
    public final AbstractC750179 A01;

    public AbstractC8253Js(AbstractC750179 abstractC750179, EnumC8779SP enumC8779SP) {
        this.A01 = abstractC750179;
        this.A00 = enumC8779SP;
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC8787SX
    public void A3v(Map<InterfaceC8769SF, EnumC8792Sc> map, Map<SyncModifiableBundle, EnumC8779SP> map2) {
        map2.put(null, this.A00);
    }
}
