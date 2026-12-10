package com.applovin.impl.sdk;

import com.applovin.impl.C4420h0;
import com.applovin.impl.sdk.p038ad.AbstractC4963b;
import com.applovin.sdk.AppLovinAdLoadListener;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.applovin.impl.sdk.t */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class C5070t implements C5000d.a {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ AppLovinAdServiceImpl f58595a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ AppLovinAdLoadListener f58596b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ JSONObject f58597c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ C4420h0 f58598d;

    public /* synthetic */ C5070t(AppLovinAdServiceImpl appLovinAdServiceImpl, AppLovinAdLoadListener appLovinAdLoadListener, JSONObject jSONObject, C4420h0 c4420h0) {
        this.f58595a = appLovinAdServiceImpl;
        this.f58596b = appLovinAdLoadListener;
        this.f58597c = jSONObject;
        this.f58598d = c4420h0;
    }

    @Override // com.applovin.impl.sdk.C5000d.a
    /* JADX INFO: renamed from: a */
    public final void mo51864a(AbstractC4963b abstractC4963b) {
        this.f58595a.m51562a(this.f58596b, this.f58597c, this.f58598d, abstractC4963b);
    }
}
