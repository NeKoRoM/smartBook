package com.applovin.impl.mediation.ads;

import android.view.ViewGroup;
import com.applovin.impl.C4187ar;
import com.applovin.impl.C4224br;
import com.applovin.impl.C4471ie;
import com.applovin.impl.sdk.C5018j;
import com.applovin.impl.sdk.C5030n;

/* JADX INFO: renamed from: com.applovin.impl.mediation.ads.b */
/* JADX INFO: loaded from: classes.dex */
public class C4641b implements C4224br.a {

    /* JADX INFO: renamed from: a */
    private final C5018j f56441a;

    /* JADX INFO: renamed from: b */
    private final C4471ie f56442b;

    /* JADX INFO: renamed from: c */
    private final C4224br f56443c;

    /* JADX INFO: renamed from: d */
    private final C4187ar f56444d;

    /* JADX INFO: renamed from: e */
    private final AbstractC4640a.a f56445e;

    public C4641b(C4471ie c4471ie, ViewGroup viewGroup, AbstractC4640a.a aVar, C5018j c5018j) {
        this.f56441a = c5018j;
        this.f56442b = c4471ie;
        this.f56445e = aVar;
        this.f56444d = new C4187ar(viewGroup, c5018j);
        C4224br c4224br = new C4224br(viewGroup, c5018j, this);
        this.f56443c = c4224br;
        c4224br.m46736a(c4471ie);
        c5018j.m52003I();
        if (C5030n.m52216a()) {
            c5018j.m52003I().m52227a("MaxNativeAdView", "Created new MaxNativeAdView (" + this + ")");
        }
    }

    /* JADX INFO: renamed from: a */
    private void m49909a(long j3) {
        if (this.f56442b.m48810s0().compareAndSet(false, true)) {
            this.f56441a.m52003I();
            if (C5030n.m52216a()) {
                this.f56441a.m52003I().m52227a("MaxNativeAdView", "Scheduling viewability impression for ad...");
            }
            this.f56441a.m52011P().processViewabilityAdImpressionPostback(this.f56442b, j3, this.f56445e);
        }
    }

    /* JADX INFO: renamed from: a */
    public void m49910a() {
        this.f56443c.m46737b();
    }

    /* JADX INFO: renamed from: b */
    public C4471ie m49911b() {
        return this.f56442b;
    }

    /* JADX INFO: renamed from: c */
    public void m49912c() {
        this.f56441a.m52003I();
        if (C5030n.m52216a()) {
            this.f56441a.m52003I().m52227a("MaxNativeAdView", "Handling view attached to window");
        }
        if (this.f56442b.m48808q0().compareAndSet(false, true)) {
            this.f56441a.m52003I();
            if (C5030n.m52216a()) {
                this.f56441a.m52003I().m52227a("MaxNativeAdView", "Scheduling impression for ad manually...");
            }
            if (this.f56442b.getNativeAd().isExpired()) {
                C5030n.m52223h("MaxNativeAdView", "Attempting to display an expired native ad. Check if an ad is expired before displaying using `MaxAd.getNativeAd().isExpired()`");
            } else {
                this.f56441a.m52056f().m51608a(this.f56442b);
            }
            this.f56441a.m52011P().processRawAdImpression(this.f56442b, this.f56445e);
        }
    }

    @Override // com.applovin.impl.C4224br.a
    public void onLogVisibilityImpression() {
        m49909a(this.f56444d.m46316a(this.f56442b));
    }
}
