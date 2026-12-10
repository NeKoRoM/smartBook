package com.applovin.impl.mediation.ads;

import android.app.Activity;
import com.applovin.mediation.MaxError;

/* JADX INFO: renamed from: com.applovin.impl.mediation.ads.l */
/* JADX INFO: loaded from: classes6.dex */
public final /* synthetic */ class C4651l implements MaxFullscreenAdImpl.InterfaceC4636e {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ MaxFullscreenAdImpl f56467a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ String f56468b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ String f56469c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ Activity f56470d;

    public /* synthetic */ C4651l(MaxFullscreenAdImpl maxFullscreenAdImpl, String str, String str2, Activity activity) {
        this.f56467a = maxFullscreenAdImpl;
        this.f56468b = str;
        this.f56469c = str2;
        this.f56470d = activity;
    }

    @Override // com.applovin.impl.mediation.ads.MaxFullscreenAdImpl.InterfaceC4636e
    /* JADX INFO: renamed from: a */
    public final void mo49875a() {
        this.f56467a.m49852a(this.f56468b, this.f56469c, this.f56470d);
    }

    @Override // com.applovin.impl.mediation.ads.MaxFullscreenAdImpl.InterfaceC4636e
    /* JADX INFO: renamed from: a */
    public /* synthetic */ void mo49876a(MaxError maxError) {
        AbstractC4658s.m49913a(this, maxError);
    }
}
