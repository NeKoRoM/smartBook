package com.facebook.ads.redexgen.core;

import com.facebook.ads.VideoStartReason;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Es */
/* JADX INFO: loaded from: assets/audience_network.dex */
public class C7951Es extends AbstractC8799Sj {
    public final /* synthetic */ C74195h A00;

    public C7951Es(C74195h c74195h) {
        this.A00 = c74195h;
    }

    /* JADX INFO: Access modifiers changed from: private */
    @Override // com.facebook.ads.redexgen.core.AbstractC76068x
    /* JADX INFO: renamed from: A00, reason: merged with bridge method [inline-methods] */
    public final void A03(C76369R c76369r) {
        this.A00.A00.onCompleted();
        if (C8187Im.A1Z(this.A00.A00.getContext())) {
            this.A00.A00.play(VideoStartReason.AUTO_STARTED);
        }
    }
}
