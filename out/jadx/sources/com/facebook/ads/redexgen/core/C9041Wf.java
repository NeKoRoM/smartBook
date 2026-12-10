package com.facebook.ads.redexgen.core;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Wf */
/* JADX INFO: loaded from: assets/audience_network.dex */
public final class C9041Wf implements InterfaceC9470dr<C8194It, C8199Iy> {
    public C9038Wc A00;

    public C9041Wf(C9038Wc c9038Wc) {
        this.A00 = c9038Wc;
    }

    /* JADX WARN: Generic types in debug info not equals: com.facebook.ads.redexgen.X.do != com.instagram.common.viewpoint.core.ViewpointData<com.facebook.ads.internal.impressionsecondchannel.model.Impression, com.facebook.ads.internal.impressionsecondchannel.state.ImpressionState> */
    @Override // com.facebook.ads.redexgen.core.InterfaceC9470dr
    public final void A5y(C9467do<C8194It, C8199Iy> c9467do, InterfaceC9456dd interfaceC9456dd) {
        switch (interfaceC9456dd.A8h(c9467do)) {
            case A02:
            case A04:
                this.A00.A02(c9467do, interfaceC9456dd);
                break;
        }
    }
}
