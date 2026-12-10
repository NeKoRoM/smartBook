package com.applovin.impl.sdk.p038ad;

import android.os.Bundle;
import com.applovin.impl.AbstractC4583lg;
import com.applovin.impl.C4420h0;
import com.applovin.impl.sdk.C5018j;
import com.applovin.sdk.AppLovinAd;
import com.applovin.sdk.AppLovinAdSize;
import com.applovin.sdk.AppLovinAdType;
import java.util.List;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.applovin.impl.sdk.ad.c */
/* JADX INFO: loaded from: classes5.dex */
public final class C4965c extends AppLovinAdImpl {

    /* JADX INFO: renamed from: f */
    private AppLovinAd f58175f;

    /* JADX INFO: renamed from: g */
    private final C4420h0 f58176g;

    public C4965c(C4420h0 c4420h0, C5018j c5018j) {
        super(new JSONObject(), new JSONObject(), c5018j);
        this.f58176g = c4420h0;
    }

    /* JADX INFO: renamed from: d */
    private AppLovinAd m51804d() {
        return (AppLovinAd) this.sdk.m52062h().m51872f(this.f58176g);
    }

    /* JADX INFO: renamed from: e */
    private String m51805e() {
        C4420h0 adZone = getAdZone();
        if (adZone == null || adZone.m48381i()) {
            return null;
        }
        return adZone.m48378e();
    }

    /* JADX INFO: renamed from: a */
    public void m51806a(AppLovinAd appLovinAd) {
        this.f58175f = appLovinAd;
    }

    /* JADX INFO: renamed from: c */
    public AppLovinAd m51807c() {
        AppLovinAd appLovinAd = this.f58175f;
        return appLovinAd != null ? appLovinAd : m51804d();
    }

    @Override // com.applovin.impl.sdk.p038ad.AppLovinAdImpl
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || C4965c.class != obj.getClass()) {
            return false;
        }
        AppLovinAd appLovinAdM51807c = m51807c();
        return appLovinAdM51807c != null ? appLovinAdM51807c.equals(obj) : super.equals(obj);
    }

    /* JADX INFO: renamed from: f */
    public AppLovinAd m51808f() {
        return this.f58175f;
    }

    @Override // com.applovin.impl.sdk.AppLovinAdBase, com.applovin.impl.InterfaceC4546kg
    public AbstractC4583lg getAdEventTracker() {
        return null;
    }

    @Override // com.applovin.impl.sdk.p038ad.AppLovinAdImpl, com.applovin.impl.sdk.AppLovinAdBase
    public long getAdIdNumber() {
        AppLovinAd appLovinAdM51807c = m51807c();
        if (appLovinAdM51807c instanceof AppLovinAdImpl) {
            return ((AppLovinAdImpl) appLovinAdM51807c).getAdIdNumber();
        }
        return 0L;
    }

    @Override // com.applovin.impl.sdk.p038ad.AppLovinAdImpl
    public C4420h0 getAdZone() {
        AppLovinAdImpl appLovinAdImpl = (AppLovinAdImpl) m51807c();
        return appLovinAdImpl != null ? appLovinAdImpl.getAdZone() : this.f58176g;
    }

    @Override // com.applovin.impl.sdk.AppLovinAdBase
    public long getCreatedAtMillis() {
        AppLovinAd appLovinAdM51807c = m51807c();
        if (appLovinAdM51807c instanceof AppLovinAdImpl) {
            return ((AppLovinAdImpl) appLovinAdM51807c).getCreatedAtMillis();
        }
        return 0L;
    }

    @Override // com.applovin.impl.sdk.array.ArrayDirectDownloadAd
    public Bundle getDirectDownloadParameters() {
        return new Bundle();
    }

    @Override // com.applovin.impl.sdk.array.ArrayDirectDownloadAd
    public String getDirectDownloadToken() {
        return null;
    }

    @Override // com.applovin.impl.sdk.AppLovinAdBase, com.applovin.impl.InterfaceC4546kg
    public String getOpenMeasurementContentUrl() {
        return null;
    }

    @Override // com.applovin.impl.sdk.AppLovinAdBase, com.applovin.impl.InterfaceC4546kg
    public String getOpenMeasurementCustomReferenceData() {
        return null;
    }

    @Override // com.applovin.impl.sdk.AppLovinAdBase, com.applovin.impl.InterfaceC4546kg
    public List getOpenMeasurementVerificationScriptResources() {
        return null;
    }

    @Override // com.applovin.impl.sdk.p038ad.AppLovinAdImpl
    public JSONObject getOriginalFullResponse() {
        AppLovinAd appLovinAdM51807c = m51807c();
        if (appLovinAdM51807c instanceof AppLovinAdImpl) {
            return ((AppLovinAdImpl) appLovinAdM51807c).getOriginalFullResponse();
        }
        return null;
    }

    @Override // com.applovin.impl.sdk.p038ad.AppLovinAdImpl, com.applovin.sdk.AppLovinAd
    public AppLovinAdSize getSize() {
        return getAdZone().m48379f();
    }

    @Override // com.applovin.impl.sdk.p038ad.AppLovinAdImpl, com.applovin.sdk.AppLovinAd
    public AppLovinAdType getType() {
        return getAdZone().m48380g();
    }

    @Override // com.applovin.impl.sdk.p038ad.AppLovinAdImpl, com.applovin.sdk.AppLovinAd
    public String getZoneId() {
        if (this.f58176g.m48381i()) {
            return null;
        }
        return this.f58176g.m48378e();
    }

    @Override // com.applovin.impl.sdk.p038ad.AppLovinAdImpl
    public int hashCode() {
        AppLovinAd appLovinAdM51807c = m51807c();
        return appLovinAdM51807c != null ? appLovinAdM51807c.hashCode() : super.hashCode();
    }

    @Override // com.applovin.impl.sdk.array.ArrayDirectDownloadAd
    public boolean isDirectDownloadEnabled() {
        return false;
    }

    @Override // com.applovin.impl.sdk.p038ad.AppLovinAdImpl
    public boolean isExpired() {
        AppLovinAdImpl appLovinAdImpl = (AppLovinAdImpl) m51807c();
        return appLovinAdImpl != null && appLovinAdImpl.isExpired();
    }

    @Override // com.applovin.impl.sdk.AppLovinAdBase, com.applovin.impl.InterfaceC4546kg
    public boolean isOpenMeasurementEnabled() {
        return false;
    }

    @Override // com.applovin.impl.sdk.p038ad.AppLovinAdImpl
    public boolean isVideoAd() {
        AppLovinAd appLovinAdM51807c = m51807c();
        return (appLovinAdM51807c instanceof AppLovinAdImpl) && ((AppLovinAdImpl) appLovinAdM51807c).isVideoAd();
    }

    @Override // com.applovin.impl.sdk.p038ad.AppLovinAdImpl
    public String toString() {
        return "AppLovinAd{ #" + getAdIdNumber() + ", adType=" + getType() + ", adSize=" + getSize() + ", zoneId='" + m51805e() + "'}";
    }
}
