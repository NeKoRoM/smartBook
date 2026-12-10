package com.applovin.impl.mediation.ads;

import com.applovin.mediation.MaxAd;
import com.applovin.mediation.MaxError;

/* JADX INFO: renamed from: com.applovin.impl.mediation.ads.n */
/* JADX INFO: loaded from: classes8.dex */
public final /* synthetic */ class C4653n implements MaxFullscreenAdImpl.InterfaceC4636e {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ MaxFullscreenAdImpl.C4634c f56474a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ MaxAd f56475b;

    public /* synthetic */ C4653n(MaxFullscreenAdImpl.C4634c c4634c, MaxAd maxAd) {
        this.f56474a = c4634c;
        this.f56475b = maxAd;
    }

    @Override // com.applovin.impl.mediation.ads.MaxFullscreenAdImpl.InterfaceC4636e
    /* JADX INFO: renamed from: a */
    public final void mo49875a() {
        this.f56474a.m49884b(this.f56475b);
    }

    @Override // com.applovin.impl.mediation.ads.MaxFullscreenAdImpl.InterfaceC4636e
    /* JADX INFO: renamed from: a */
    public /* synthetic */ void mo49876a(MaxError maxError) {
        AbstractC4658s.m49913a(this, maxError);
    }
}
