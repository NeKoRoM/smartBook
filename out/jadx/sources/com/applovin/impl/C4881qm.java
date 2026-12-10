package com.applovin.impl;

import com.applovin.impl.sdk.C5018j;
import com.applovin.sdk.AppLovinAdLoadListener;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: renamed from: com.applovin.impl.qm */
/* JADX INFO: loaded from: classes10.dex */
public class C4881qm extends C4801om {

    /* JADX INFO: renamed from: k */
    private final C5225w f57580k;

    public C4881qm(C5225w c5225w, AppLovinAdLoadListener appLovinAdLoadListener, C5018j c5018j) {
        super(C4420h0.m48366a("adtoken_zone"), appLovinAdLoadListener, "TaskFetchTokenAd", c5018j);
        this.f57580k = c5225w;
    }

    @Override // com.applovin.impl.AbstractC4442hm
    /* JADX INFO: renamed from: h */
    protected Map mo48583h() {
        HashMap map = new HashMap(2);
        map.put("adtoken", this.f57580k.m53289b());
        map.put("adtoken_prefix", this.f57580k.m53291d());
        return map;
    }
}
