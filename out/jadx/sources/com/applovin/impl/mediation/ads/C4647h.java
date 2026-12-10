package com.applovin.impl.mediation.ads;

import android.app.Activity;
import android.view.ViewGroup;
import androidx.p504lifecycle.Lifecycle;
import com.applovin.mediation.MaxError;

/* JADX INFO: renamed from: com.applovin.impl.mediation.ads.h */
/* JADX INFO: loaded from: classes12.dex */
public final /* synthetic */ class C4647h implements MaxFullscreenAdImpl.InterfaceC4636e {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ MaxFullscreenAdImpl f56456a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ String f56457b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ String f56458c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ Activity f56459d;

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ ViewGroup f56460e;

    /* JADX INFO: renamed from: f */
    public final /* synthetic */ Lifecycle f56461f;

    public /* synthetic */ C4647h(MaxFullscreenAdImpl maxFullscreenAdImpl, String str, String str2, Activity activity, ViewGroup viewGroup, Lifecycle lifecycle) {
        this.f56456a = maxFullscreenAdImpl;
        this.f56457b = str;
        this.f56458c = str2;
        this.f56459d = activity;
        this.f56460e = viewGroup;
        this.f56461f = lifecycle;
    }

    @Override // com.applovin.impl.mediation.ads.MaxFullscreenAdImpl.InterfaceC4636e
    /* JADX INFO: renamed from: a */
    public final void mo49875a() {
        this.f56456a.m49853a(this.f56457b, this.f56458c, this.f56459d, this.f56460e, this.f56461f);
    }

    @Override // com.applovin.impl.mediation.ads.MaxFullscreenAdImpl.InterfaceC4636e
    /* JADX INFO: renamed from: a */
    public /* synthetic */ void mo49876a(MaxError maxError) {
        AbstractC4658s.m49913a(this, maxError);
    }
}
