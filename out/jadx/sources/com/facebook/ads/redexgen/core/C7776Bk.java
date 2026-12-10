package com.facebook.ads.redexgen.core;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Bk */
/* JADX INFO: loaded from: assets/audience_network.dex */
public class C7776Bk extends AbstractC8671Qf {
    public final /* synthetic */ C7767BZ A00;

    public C7776Bk(C7767BZ c7767bz) {
        this.A00 = c7767bz;
    }

    /* JADX INFO: Access modifiers changed from: private */
    @Override // com.facebook.ads.redexgen.core.AbstractC76068x
    /* JADX INFO: renamed from: A00, reason: merged with bridge method [inline-methods] */
    public final void A03(C8688Qw c8688Qw) {
        if (this.A00.getVideoView() != null) {
            this.A00.A07.A0P().setVolume(this.A00.getVideoView().getVolume());
        }
    }
}
