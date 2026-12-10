package com.applovin.impl;

import com.applovin.impl.sdk.AppLovinError;
import com.applovin.impl.sdk.C5018j;
import com.applovin.sdk.AppLovinAdLoadListener;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.applovin.impl.om */
/* JADX INFO: loaded from: classes5.dex */
public class C4801om extends AbstractC4442hm {

    /* JADX INFO: renamed from: j */
    private final AppLovinAdLoadListener f57277j;

    public C4801om(C4420h0 c4420h0, AppLovinAdLoadListener appLovinAdLoadListener, C5018j c5018j) {
        this(c4420h0, appLovinAdLoadListener, "TaskFetchNextAd", c5018j);
    }

    public C4801om(C4420h0 c4420h0, AppLovinAdLoadListener appLovinAdLoadListener, String str, C5018j c5018j) {
        super(c4420h0, str, c5018j);
        this.f57277j = appLovinAdLoadListener;
    }

    @Override // com.applovin.impl.AbstractC4442hm
    /* JADX INFO: renamed from: a */
    protected AbstractRunnableC5321yl mo48578a(JSONObject jSONObject) {
        return new C5174um(jSONObject, this.f54979h, this.f57277j, this.f60696a);
    }

    @Override // com.applovin.impl.AbstractC4442hm
    /* JADX INFO: renamed from: a */
    protected void mo48579a(int i3, String str) {
        super.mo48579a(i3, str);
        AppLovinAdLoadListener appLovinAdLoadListener = this.f57277j;
        if (!(appLovinAdLoadListener instanceof InterfaceC4870qb)) {
            appLovinAdLoadListener.failedToReceiveAd(i3);
        } else {
            ((InterfaceC4870qb) this.f57277j).failedToReceiveAdV2(new AppLovinError(i3, str));
        }
    }

    @Override // com.applovin.impl.AbstractC4442hm
    /* JADX INFO: renamed from: e */
    protected String mo48581e() {
        return AbstractC4313e4.m47456a(this.f60696a);
    }

    @Override // com.applovin.impl.AbstractC4442hm
    /* JADX INFO: renamed from: f */
    protected String mo48582f() {
        return AbstractC4313e4.m47466b(this.f60696a);
    }
}
