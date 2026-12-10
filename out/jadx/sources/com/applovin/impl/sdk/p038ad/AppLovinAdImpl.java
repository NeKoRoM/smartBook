package com.applovin.impl.sdk.p038ad;

import android.os.Bundle;
import androidx.annotation.NonNull;
import com.applovin.impl.C4420h0;
import com.applovin.impl.C5097sj;
import com.applovin.impl.C5136tl;
import com.applovin.impl.InterfaceC4465i8;
import com.applovin.impl.sdk.AppLovinAdBase;
import com.applovin.impl.sdk.C5018j;
import com.applovin.impl.sdk.C5030n;
import com.applovin.impl.sdk.utils.BundleUtils;
import com.applovin.sdk.AppLovinAd;
import com.applovin.sdk.AppLovinAdSize;
import com.applovin.sdk.AppLovinAdType;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes14.dex */
public abstract class AppLovinAdImpl extends AppLovinAdBase implements AppLovinAd, InterfaceC4465i8 {

    /* JADX INFO: renamed from: a */
    private final Bundle f58138a;

    /* JADX INFO: renamed from: b */
    private C4420h0 f58139b;

    /* JADX INFO: renamed from: c */
    private boolean f58140c;

    /* JADX INFO: renamed from: d */
    private C4965c f58141d;

    protected AppLovinAdImpl(JSONObject jSONObject, JSONObject jSONObject2, C5018j c5018j) {
        super(jSONObject, jSONObject2, c5018j);
        this.f58138a = new Bundle();
    }

    /* JADX INFO: renamed from: b */
    private long m51612b() {
        return getLongFromAdObject("ad_expiration_ms", ((Long) this.sdk.m52027a(C5097sj.f58929d1)).longValue());
    }

    public boolean canExpire() {
        return getSize() == AppLovinAdSize.INTERSTITIAL && m51612b() > 0;
    }

    public boolean equals(Object obj) {
        AppLovinAd appLovinAdM51807c;
        if ((obj instanceof C4965c) && (appLovinAdM51807c = ((C4965c) obj).m51807c()) != null) {
            obj = appLovinAdM51807c;
        }
        if (this == obj) {
            return true;
        }
        return obj != null && getClass() == obj.getClass() && getAdIdNumber() == ((AppLovinAdImpl) obj).getAdIdNumber();
    }

    @Override // com.applovin.impl.sdk.AppLovinAdBase
    public long getAdIdNumber() {
        return getLongFromAdObject("ad_id", -1L);
    }

    public C4420h0 getAdZone() {
        C4420h0 c4420h0 = this.f58139b;
        if (c4420h0 != null) {
            if (c4420h0.m48379f() != null && this.f58139b.m48380g() != null) {
                return this.f58139b;
            }
            if (getSize() == null && getType() == null) {
                return this.f58139b;
            }
        }
        C4420h0 c4420h0M48365a = C4420h0.m48365a(getSize(), getType(), getStringFromFullResponse("zone_id", null), getBooleanFromFullResponse("is_bidding", false), getBooleanFromFullResponse("is_direct_sold", false));
        this.f58139b = c4420h0M48365a;
        return c4420h0M48365a;
    }

    public C4965c getDummyAd() {
        return this.f58141d;
    }

    public Bundle getMAXAdValues() {
        return this.f58138a;
    }

    public abstract JSONObject getOriginalFullResponse();

    public String getRawFullResponse() {
        String string;
        C5136tl c5136tl = this.synchronizedFullResponse;
        if (c5136tl != null) {
            return c5136tl.toString();
        }
        synchronized (this.fullResponseLock) {
            string = this.fullResponse.toString();
        }
        return string;
    }

    @Override // com.applovin.sdk.AppLovinAd
    public AppLovinAdSize getSize() {
        return AppLovinAdSize.fromString(getStringFromFullResponse("ad_size", null));
    }

    @Override // com.applovin.impl.InterfaceC4465i8
    public long getTimeToLiveMillis() {
        if (!canExpire()) {
            return Long.MAX_VALUE;
        }
        return m51612b() - (System.currentTimeMillis() - getCreatedAtMillis());
    }

    @Override // com.applovin.sdk.AppLovinAd
    public AppLovinAdType getType() {
        return AppLovinAdType.fromString(getStringFromFullResponse("ad_type", null));
    }

    @Override // com.applovin.sdk.AppLovinAd
    public String getZoneId() {
        if (getAdZone().m48381i()) {
            return null;
        }
        return getStringFromFullResponse("zone_id", null);
    }

    public boolean hasShown() {
        return getBooleanFromAdObject("shown", Boolean.FALSE);
    }

    public boolean hasVideoUrl() {
        this.sdk.m52003I();
        if (!C5030n.m52216a()) {
            return false;
        }
        this.sdk.m52003I().m52230b("AppLovinAd", "Attempting to invoke hasVideoUrl() from base ad class");
        return false;
    }

    public int hashCode() {
        return (int) getAdIdNumber();
    }

    public boolean isExpired() {
        return this.f58140c;
    }

    public boolean isVideoAd() {
        return this.adObject.has("is_video_ad") ? getBooleanFromAdObject("is_video_ad", Boolean.FALSE) : hasVideoUrl();
    }

    public void setDummyAd(C4965c c4965c) {
        this.f58141d = c4965c;
    }

    @Override // com.applovin.impl.InterfaceC4465i8
    public void setExpired() {
        this.f58140c = true;
    }

    public void setHasShown(boolean z2) {
        try {
            C5136tl c5136tl = this.synchronizedAdObject;
            if (c5136tl != null) {
                c5136tl.m52677a("shown", (Object) Boolean.valueOf(z2));
                return;
            }
            synchronized (this.adObjectLock) {
                this.adObject.put("shown", z2);
            }
        } catch (Throwable unused) {
        }
    }

    public void setMaxAdValue(String str, Object obj) {
        BundleUtils.put(str, obj, this.f58138a);
    }

    @NonNull
    public String toString() {
        return "AppLovinAd{adIdNumber=" + getAdIdNumber() + ", zoneId=\"" + getZoneId() + "\"}";
    }
}
