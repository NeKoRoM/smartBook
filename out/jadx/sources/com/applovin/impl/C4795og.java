package com.applovin.impl;

import android.webkit.WebView;
import com.applovin.impl.sdk.C5030n;
import com.applovin.impl.sdk.nativeAd.AppLovinNativeAdImpl;
import com.iab.omid.library.applovin.adsession.AdSessionConfiguration;
import com.iab.omid.library.applovin.adsession.AdSessionContext;
import com.iab.omid.library.applovin.adsession.CreativeType;
import com.iab.omid.library.applovin.adsession.ImpressionType;
import com.iab.omid.library.applovin.adsession.Owner;

/* JADX INFO: renamed from: com.applovin.impl.og */
/* JADX INFO: loaded from: classes3.dex */
public class C4795og extends AbstractC4583lg {
    public C4795og(AppLovinNativeAdImpl appLovinNativeAdImpl) {
        super(appLovinNativeAdImpl);
    }

    @Override // com.applovin.impl.AbstractC4583lg
    /* JADX INFO: renamed from: a */
    protected AdSessionConfiguration mo49557a() {
        try {
            return AdSessionConfiguration.createAdSessionConfiguration(CreativeType.NATIVE_DISPLAY, ImpressionType.BEGIN_TO_RENDER, Owner.NATIVE, Owner.NONE, false);
        } catch (Throwable th) {
            if (C5030n.m52216a()) {
                this.f56093c.m52228a(this.f56094d, "Failed to create ad session configuration", th);
            }
            return null;
        }
    }

    @Override // com.applovin.impl.AbstractC4583lg
    /* JADX INFO: renamed from: a */
    protected AdSessionContext mo49558a(WebView webView) {
        try {
            return AdSessionContext.createNativeAdSessionContext(this.f56092b.m52022V().m50689b(), this.f56092b.m52022V().m50687a(), this.f56091a.getOpenMeasurementVerificationScriptResources(), this.f56091a.getOpenMeasurementContentUrl(), this.f56091a.getOpenMeasurementCustomReferenceData());
        } catch (Throwable th) {
            if (C5030n.m52216a()) {
                this.f56093c.m52228a(this.f56094d, "Failed to create ad session context", th);
            }
            return null;
        }
    }
}
