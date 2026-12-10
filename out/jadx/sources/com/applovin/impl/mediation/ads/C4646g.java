package com.applovin.impl.mediation.ads;

import com.applovin.mediation.MaxError;

/* JADX INFO: renamed from: com.applovin.impl.mediation.ads.g */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class C4646g implements MaxFullscreenAdImpl.InterfaceC4636e {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ MaxFullscreenAdImpl f56454a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ String f56455b;

    public /* synthetic */ C4646g(MaxFullscreenAdImpl maxFullscreenAdImpl, String str) {
        this.f56454a = maxFullscreenAdImpl;
        this.f56455b = str;
    }

    @Override // com.applovin.impl.mediation.ads.MaxFullscreenAdImpl.InterfaceC4636e
    /* JADX INFO: renamed from: a */
    public final void mo49875a() {
        this.f56454a.m49863c(this.f56455b);
    }

    @Override // com.applovin.impl.mediation.ads.MaxFullscreenAdImpl.InterfaceC4636e
    /* JADX INFO: renamed from: a */
    public /* synthetic */ void mo49876a(MaxError maxError) {
        AbstractC4658s.m49913a(this, maxError);
    }
}
