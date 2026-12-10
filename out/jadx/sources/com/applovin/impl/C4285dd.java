package com.applovin.impl;

import android.content.Context;
import com.applovin.impl.mediation.C4666d;
import com.applovin.impl.mediation.ads.MaxNativeAdLoaderImpl;
import com.applovin.mediation.MaxAd;
import com.applovin.mediation.MaxAdRevenueListener;
import com.applovin.mediation.MaxError;
import com.applovin.mediation.nativeAds.MaxNativeAdListener;
import com.applovin.mediation.nativeAds.MaxNativeAdLoader;
import com.applovin.mediation.nativeAds.MaxNativeAdView;
import com.applovin.mediation.nativeAds.adPlacer.MaxAdPlacerSettings;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.Queue;

/* JADX INFO: renamed from: com.applovin.impl.dd */
/* JADX INFO: loaded from: classes4.dex */
public class C4285dd extends MaxNativeAdListener implements MaxAdRevenueListener {

    /* JADX INFO: renamed from: a */
    private final int f53951a;

    /* JADX INFO: renamed from: b */
    private final MaxNativeAdLoader f53952b;

    /* JADX INFO: renamed from: c */
    private final Queue f53953c = new LinkedList();

    /* JADX INFO: renamed from: d */
    private boolean f53954d = false;

    /* JADX INFO: renamed from: f */
    private final Object f53955f = new Object();

    /* JADX INFO: renamed from: g */
    private a f53956g;

    /* JADX INFO: renamed from: com.applovin.impl.dd$a */
    public interface a {
        void onAdRevenuePaid(MaxAd maxAd);

        void onNativeAdClicked(MaxAd maxAd);

        void onNativeAdLoadFailed(String str, MaxError maxError);

        void onNativeAdLoaded();
    }

    public C4285dd(MaxAdPlacerSettings maxAdPlacerSettings, Context context, a aVar) {
        this.f53951a = maxAdPlacerSettings.getMaxPreloadedAdCount();
        this.f53956g = aVar;
        MaxNativeAdLoader maxNativeAdLoader = new MaxNativeAdLoader(maxAdPlacerSettings.getAdUnitId(), context);
        this.f53952b = maxNativeAdLoader;
        maxNativeAdLoader.setNativeAdListener(this);
        maxNativeAdLoader.setRevenueListener(this);
        maxNativeAdLoader.setPlacement(maxAdPlacerSettings.getPlacement());
        maxNativeAdLoader.setLocalExtraParameter(MaxNativeAdLoaderImpl.KEY_EXTRA_PARAMETER_AD_REQUEST_TYPE, C4666d.b.NATIVE_AD_PLACER);
    }

    /* JADX INFO: renamed from: a */
    public void m47285a() {
        synchronized (this.f53955f) {
            try {
                Iterator it = this.f53953c.iterator();
                while (it.hasNext()) {
                    m47286a((MaxAd) it.next());
                }
                this.f53953c.clear();
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public void m47286a(MaxAd maxAd) {
        this.f53952b.destroy(maxAd);
    }

    /* JADX INFO: renamed from: a */
    public boolean m47287a(MaxNativeAdView maxNativeAdView, MaxAd maxAd) {
        return this.f53952b.render(maxNativeAdView, maxAd);
    }

    /* JADX INFO: renamed from: b */
    public MaxAd m47288b() {
        MaxAd maxAd;
        synchronized (this.f53955f) {
            maxAd = null;
            while (!this.f53953c.isEmpty() && (maxAd == null || maxAd.getNativeAd().isExpired())) {
                try {
                    maxAd = (MaxAd) this.f53953c.remove();
                } catch (Throwable th) {
                    throw th;
                }
            }
            m47291e();
        }
        return maxAd;
    }

    /* JADX INFO: renamed from: c */
    public void m47289c() {
        this.f53956g = null;
        m47285a();
        this.f53952b.destroy();
    }

    /* JADX INFO: renamed from: d */
    public boolean m47290d() {
        boolean z2;
        synchronized (this.f53955f) {
            z2 = !this.f53953c.isEmpty();
        }
        return z2;
    }

    /* JADX INFO: renamed from: e */
    public void m47291e() {
        synchronized (this.f53955f) {
            try {
                if (!this.f53954d && this.f53953c.size() < this.f53951a) {
                    this.f53954d = true;
                    this.f53952b.loadAd();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // com.applovin.mediation.MaxAdRevenueListener
    public void onAdRevenuePaid(MaxAd maxAd) {
        a aVar = this.f53956g;
        if (aVar != null) {
            aVar.onAdRevenuePaid(maxAd);
        }
    }

    @Override // com.applovin.mediation.nativeAds.MaxNativeAdListener
    public void onNativeAdClicked(MaxAd maxAd) {
        a aVar = this.f53956g;
        if (aVar != null) {
            aVar.onNativeAdClicked(maxAd);
        }
    }

    @Override // com.applovin.mediation.nativeAds.MaxNativeAdListener
    public void onNativeAdLoadFailed(String str, MaxError maxError) {
        a aVar = this.f53956g;
        if (aVar != null) {
            aVar.onNativeAdLoadFailed(str, maxError);
        }
    }

    @Override // com.applovin.mediation.nativeAds.MaxNativeAdListener
    public void onNativeAdLoaded(MaxNativeAdView maxNativeAdView, MaxAd maxAd) {
    }
}
