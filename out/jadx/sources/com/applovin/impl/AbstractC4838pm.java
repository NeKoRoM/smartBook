package com.applovin.impl;

import com.applovin.impl.sdk.AppLovinError;
import com.applovin.impl.sdk.C5018j;
import com.applovin.impl.sdk.nativeAd.AppLovinNativeAdLoadListener;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.applovin.impl.pm */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC4838pm extends AbstractC4442hm {

    /* JADX INFO: renamed from: j */
    private final AppLovinNativeAdLoadListener f57379j;

    public AbstractC4838pm(C4420h0 c4420h0, String str, AppLovinNativeAdLoadListener appLovinNativeAdLoadListener, C5018j c5018j) {
        super(c4420h0, str, c5018j);
        this.f57379j = appLovinNativeAdLoadListener;
    }

    @Override // com.applovin.impl.AbstractC4442hm
    /* JADX INFO: renamed from: a */
    protected AbstractRunnableC5321yl mo48578a(JSONObject jSONObject) {
        return new C5322ym(jSONObject, this.f57379j, this.f60696a);
    }

    @Override // com.applovin.impl.AbstractC4442hm
    /* JADX INFO: renamed from: a */
    protected void mo48579a(int i3, String str) {
        super.mo48579a(i3, str);
        this.f57379j.onNativeAdLoadFailed(new AppLovinError(i3, str));
    }

    @Override // com.applovin.impl.AbstractC4442hm
    /* JADX INFO: renamed from: e */
    protected String mo48581e() {
        return AbstractC4313e4.m47471d(this.f60696a);
    }

    @Override // com.applovin.impl.AbstractC4442hm
    /* JADX INFO: renamed from: f */
    protected String mo48582f() {
        return AbstractC4313e4.m47472e(this.f60696a);
    }
}
