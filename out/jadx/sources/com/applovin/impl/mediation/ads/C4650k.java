package com.applovin.impl.mediation.ads;

import com.applovin.mediation.MaxError;

/* JADX INFO: renamed from: com.applovin.impl.mediation.ads.k */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class C4650k implements MaxFullscreenAdImpl.InterfaceC4636e {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ MaxFullscreenAdImpl f56465a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ String f56466b;

    public /* synthetic */ C4650k(MaxFullscreenAdImpl maxFullscreenAdImpl, String str) {
        this.f56465a = maxFullscreenAdImpl;
        this.f56466b = str;
    }

    @Override // com.applovin.impl.mediation.ads.MaxFullscreenAdImpl.InterfaceC4636e
    /* JADX INFO: renamed from: a */
    public final void mo49875a() {
        this.f56465a.m49858b(this.f56466b);
    }

    @Override // com.applovin.impl.mediation.ads.MaxFullscreenAdImpl.InterfaceC4636e
    /* JADX INFO: renamed from: a */
    public /* synthetic */ void mo49876a(MaxError maxError) {
        AbstractC4658s.m49913a(this, maxError);
    }
}
