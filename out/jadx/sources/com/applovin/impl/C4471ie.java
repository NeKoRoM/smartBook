package com.applovin.impl;

import android.os.SystemClock;
import android.view.ViewGroup;
import com.applovin.impl.mediation.C4680g;
import com.applovin.impl.sdk.C5018j;
import com.applovin.impl.sdk.utils.BundleUtils;
import com.applovin.mediation.nativeAds.MaxNativeAd;
import com.applovin.mediation.nativeAds.MaxNativeAdView;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.applovin.impl.ie */
/* JADX INFO: loaded from: classes7.dex */
public class C4471ie extends AbstractC4618me implements InterfaceC4465i8 {

    /* JADX INFO: renamed from: v */
    private final AtomicBoolean f55209v;

    /* JADX INFO: renamed from: w */
    private final AtomicBoolean f55210w;

    public C4471ie(int i3, Map map, JSONObject jSONObject, JSONObject jSONObject2, C5018j c5018j) {
        super(i3, map, jSONObject, jSONObject2, null, c5018j);
        this.f55209v = new AtomicBoolean();
        this.f55210w = new AtomicBoolean();
    }

    private C4471ie(C4471ie c4471ie, C4680g c4680g) {
        super(c4471ie.m47975J(), c4471ie.m50529i(), c4471ie.m50504a(), c4471ie.m50526g(), c4680g, c4471ie.f57189a);
        this.f55209v = new AtomicBoolean();
        this.f55210w = new AtomicBoolean();
    }

    /* JADX INFO: renamed from: n0 */
    private long m48803n0() {
        long jM50499a = m50499a("ad_expiration_ms", -1L);
        return jM50499a < 0 ? m50509b("ad_expiration_ms", ((Long) this.f57189a.m52027a(AbstractC5166ue.f59611h7)).longValue()) : jM50499a;
    }

    @Override // com.applovin.impl.AbstractC4360fe
    /* JADX INFO: renamed from: a */
    public AbstractC4360fe mo47991a(C4680g c4680g) {
        return new C4471ie(this, c4680g);
    }

    /* JADX INFO: renamed from: a */
    public void m48804a(ViewGroup viewGroup) {
        this.f54432o.m50068a(viewGroup);
    }

    /* JADX INFO: renamed from: a */
    public void m48805a(MaxNativeAdView maxNativeAdView) {
        this.f54432o.m50072a(maxNativeAdView);
    }

    @Override // com.applovin.impl.InterfaceC4465i8
    public long getTimeToLiveMillis() {
        return m48803n0() - (SystemClock.elapsedRealtime() - m47976K());
    }

    /* JADX INFO: renamed from: o0 */
    public MaxNativeAdView m48806o0() {
        return this.f54432o.m50080f();
    }

    /* JADX INFO: renamed from: p0 */
    public ViewGroup m48807p0() {
        return this.f54432o.m50082h();
    }

    /* JADX INFO: renamed from: q0 */
    public AtomicBoolean m48808q0() {
        return this.f55209v;
    }

    /* JADX INFO: renamed from: r0 */
    public String m48809r0() {
        return BundleUtils.getString("template", "", m50531l());
    }

    /* JADX INFO: renamed from: s0 */
    public AtomicBoolean m48810s0() {
        return this.f55210w;
    }

    @Override // com.applovin.impl.InterfaceC4465i8
    public void setExpired() {
        MaxNativeAd nativeAd = getNativeAd();
        if (nativeAd != null) {
            nativeAd.setExpired();
        }
    }

    /* JADX INFO: renamed from: t0 */
    public boolean m48811t0() {
        return m50500a("inacc", (Boolean) this.f57189a.m52027a(AbstractC5166ue.f59629z7)).booleanValue();
    }

    /* JADX INFO: renamed from: u0 */
    public boolean m48812u0() {
        return this.f54432o == null;
    }
}
