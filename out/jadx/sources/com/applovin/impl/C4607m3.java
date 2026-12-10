package com.applovin.impl;

import com.applovin.sdk.AppLovinSdkConfiguration;

/* JADX INFO: renamed from: com.applovin.impl.m3 */
/* JADX INFO: loaded from: classes3.dex */
public class C4607m3 {

    /* JADX INFO: renamed from: a */
    private final AppLovinSdkConfiguration.ConsentFlowUserGeography f56216a;

    public C4607m3(AppLovinSdkConfiguration.ConsentFlowUserGeography consentFlowUserGeography) {
        this.f56216a = consentFlowUserGeography;
    }

    /* JADX INFO: renamed from: a */
    public AppLovinSdkConfiguration.ConsentFlowUserGeography m49625a() {
        return this.f56216a;
    }

    /* JADX INFO: renamed from: a */
    protected boolean m49626a(Object obj) {
        return obj instanceof C4607m3;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof C4607m3)) {
            return false;
        }
        C4607m3 c4607m3 = (C4607m3) obj;
        if (!c4607m3.m49626a(this)) {
            return false;
        }
        AppLovinSdkConfiguration.ConsentFlowUserGeography consentFlowUserGeographyM49625a = m49625a();
        AppLovinSdkConfiguration.ConsentFlowUserGeography consentFlowUserGeographyM49625a2 = c4607m3.m49625a();
        return consentFlowUserGeographyM49625a != null ? consentFlowUserGeographyM49625a.equals(consentFlowUserGeographyM49625a2) : consentFlowUserGeographyM49625a2 == null;
    }

    public int hashCode() {
        AppLovinSdkConfiguration.ConsentFlowUserGeography consentFlowUserGeographyM49625a = m49625a();
        return (consentFlowUserGeographyM49625a == null ? 43 : consentFlowUserGeographyM49625a.hashCode()) + 59;
    }

    public String toString() {
        return "CmpAdapterParameters(debugUserGeography=" + m49625a() + ")";
    }
}
