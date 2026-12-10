package com.unity3d.scar.adapter.v2100.requests;

import com.google.ads.mediation.admob.AdMobAdapter;
import com.google.android.gms.ads.AdRequest;
import com.unity3d.scar.adapter.common.requests.RequestExtras;

/* JADX INFO: loaded from: classes2.dex */
public class AdRequestFactory {

    /* JADX INFO: renamed from: a */
    private RequestExtras f131414a;

    public AdRequestFactory(RequestExtras requestExtras) {
        this.f131414a = requestExtras;
    }

    /* JADX INFO: renamed from: a */
    public AdRequest m119806a() {
        return m119808c().build();
    }

    /* JADX INFO: renamed from: b */
    public AdRequest m119807b(String str) {
        return m119808c().setAdString(str).build();
    }

    /* JADX INFO: renamed from: c */
    public AdRequest.Builder m119808c() {
        return new AdRequest.Builder().setRequestAgent(this.f131414a.m119764b()).addNetworkExtrasBundle(AdMobAdapter.class, this.f131414a.m119763a());
    }
}
