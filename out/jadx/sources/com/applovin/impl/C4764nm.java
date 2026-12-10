package com.applovin.impl;

import com.applovin.impl.sdk.C5018j;
import com.applovin.impl.sdk.nativeAd.AppLovinNativeAdLoadListener;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: renamed from: com.applovin.impl.nm */
/* JADX INFO: loaded from: classes4.dex */
public class C4764nm extends AbstractC4838pm {

    /* JADX INFO: renamed from: k */
    private final C5225w f56980k;

    public C4764nm(C5225w c5225w, AppLovinNativeAdLoadListener appLovinNativeAdLoadListener, C5018j c5018j) {
        super(C4420h0.m48366a("adtoken_zone"), "TaskFetchNativeTokenAd", appLovinNativeAdLoadListener, c5018j);
        this.f56980k = c5225w;
    }

    @Override // com.applovin.impl.AbstractC4442hm
    /* JADX INFO: renamed from: h */
    protected Map mo48583h() {
        HashMap map = new HashMap(2);
        map.put("adtoken", this.f56980k.m53289b());
        map.put("adtoken_prefix", this.f56980k.m53291d());
        return map;
    }
}
