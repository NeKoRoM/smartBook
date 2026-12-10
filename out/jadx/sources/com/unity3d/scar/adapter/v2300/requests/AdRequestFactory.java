package com.unity3d.scar.adapter.v2300.requests;

import com.google.ads.mediation.admob.AdMobAdapter;
import com.google.android.gms.ads.AdRequest;
import com.unity3d.scar.adapter.common.requests.RequestExtras;

/* JADX INFO: loaded from: classes2.dex */
public class AdRequestFactory {

    /* JADX INFO: renamed from: a */
    private RequestExtras f131459a;

    public AdRequestFactory(RequestExtras requestExtras) {
        this.f131459a = requestExtras;
    }

    /* JADX INFO: renamed from: a */
    public AdRequest m119829a() {
        return m119831c().build();
    }

    /* JADX INFO: renamed from: b */
    public AdRequest m119830b(String str) {
        return m119831c().setAdString(str).build();
    }

    /* JADX INFO: renamed from: c */
    public AdRequest.Builder m119831c() {
        return new AdRequest.Builder().setRequestAgent(this.f131459a.m119764b()).addNetworkExtrasBundle(AdMobAdapter.class, this.f131459a.m119763a());
    }
}
