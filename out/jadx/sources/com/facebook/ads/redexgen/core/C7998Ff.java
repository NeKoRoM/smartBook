package com.facebook.ads.redexgen.core;

import com.mbridge.msdk.playercommon.exoplayer2.DefaultRenderersFactory;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Ff */
/* JADX INFO: loaded from: assets/audience_network.dex */
public final class C7998Ff extends AbstractC8980Vg<C9354bo> {
    public C7998Ff(C9354bo c9354bo) {
        super(c9354bo);
    }

    @Override // com.facebook.ads.redexgen.core.AbstractRunnableC8294KY
    public final void A06() {
        C9354bo c9354boA07 = A07();
        if (c9354boA07 == null) {
            return;
        }
        if (C8402MK.A02(c9354boA07.A08)) {
            c9354boA07.A07();
        } else {
            c9354boA07.A05.postDelayed(c9354boA07.A0C, DefaultRenderersFactory.DEFAULT_ALLOWED_VIDEO_JOINING_TIME_MS);
        }
    }
}
