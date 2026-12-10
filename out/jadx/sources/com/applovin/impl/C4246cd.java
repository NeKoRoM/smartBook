package com.applovin.impl;

import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import com.applovin.impl.sdk.C5018j;
import com.applovin.impl.sdk.C5030n;
import com.applovin.mediation.adapter.MaxAdapterError;
import com.applovin.mediation.adapter.listeners.MaxAdapterListener;
import com.applovin.mediation.adapter.listeners.MaxAppOpenAdapterListener;
import com.applovin.mediation.adapter.listeners.MaxInterstitialAdapterListener;
import com.applovin.mediation.hybridAds.MaxHybridMRecAdActivity;
import com.applovin.mediation.hybridAds.MaxHybridNativeAdActivity;

/* JADX INFO: renamed from: com.applovin.impl.cd */
/* JADX INFO: loaded from: classes6.dex */
public class C4246cd {

    /* JADX INFO: renamed from: a */
    private final C5018j f53609a;

    /* JADX INFO: renamed from: com.applovin.impl.cd$a */
    /* JADX INFO: loaded from: classes2.dex */
    private static class a extends AbstractC4815p {

        /* JADX INFO: renamed from: a */
        private final C4434he f53610a;

        /* JADX INFO: renamed from: b */
        private final C5018j f53611b;

        /* JADX INFO: renamed from: c */
        private final MaxAdapterListener f53612c;

        public a(C4434he c4434he, C5018j c5018j, MaxAdapterListener maxAdapterListener) {
            this.f53610a = c4434he;
            this.f53611b = c5018j;
            this.f53612c = maxAdapterListener;
        }

        @Override // com.applovin.impl.AbstractC4815p, android.app.Application.ActivityLifecycleCallbacks
        public void onActivityCreated(Activity activity, Bundle bundle) {
            if (activity instanceof MaxHybridMRecAdActivity) {
                ((MaxHybridMRecAdActivity) activity).m54560a(this.f53610a.m47973H(), this.f53610a.m48009y(), this.f53611b, this.f53612c);
            }
        }

        @Override // com.applovin.impl.AbstractC4815p, android.app.Application.ActivityLifecycleCallbacks
        public void onActivityDestroyed(Activity activity) {
            if ((activity instanceof MaxHybridMRecAdActivity) && !activity.isChangingConfigurations() && this.f53610a.m48007w().get()) {
                this.f53611b.m52054e().m50755b(this);
            }
        }
    }

    /* JADX INFO: renamed from: com.applovin.impl.cd$b */
    /* JADX INFO: loaded from: classes10.dex */
    private static class b extends AbstractC4815p {

        /* JADX INFO: renamed from: a */
        private final C4434he f53613a;

        /* JADX INFO: renamed from: b */
        private final C5018j f53614b;

        /* JADX INFO: renamed from: c */
        private final MaxAdapterListener f53615c;

        public b(C4434he c4434he, C5018j c5018j, MaxAdapterListener maxAdapterListener) {
            this.f53613a = c4434he;
            this.f53614b = c5018j;
            this.f53615c = maxAdapterListener;
        }

        @Override // com.applovin.impl.AbstractC4815p, android.app.Application.ActivityLifecycleCallbacks
        public void onActivityCreated(Activity activity, Bundle bundle) {
            if (activity instanceof MaxHybridNativeAdActivity) {
                ((MaxHybridNativeAdActivity) activity).m54562a(this.f53613a.m47973H(), this.f53613a.getNativeAd(), this.f53614b, this.f53615c);
            }
        }

        @Override // com.applovin.impl.AbstractC4815p, android.app.Application.ActivityLifecycleCallbacks
        public void onActivityDestroyed(Activity activity) {
            if ((activity instanceof MaxHybridNativeAdActivity) && !activity.isChangingConfigurations() && this.f53613a.m48007w().get()) {
                this.f53614b.m52054e().m50755b(this);
            }
        }
    }

    public C4246cd(C5018j c5018j) {
        this.f53609a = c5018j;
    }

    /* JADX INFO: renamed from: a */
    public void m46843a(C4434he c4434he, Activity activity, MaxAdapterListener maxAdapterListener) {
        AbstractC5325yp.m54250b();
        if (activity == null) {
            activity = this.f53609a.m52054e().m50754b();
        }
        if (c4434he.getNativeAd() != null) {
            this.f53609a.m52003I();
            if (C5030n.m52216a()) {
                this.f53609a.m52003I().m52227a("MaxHybridAdService", "Showing fullscreen native ad...");
            }
            this.f53609a.m52054e().m50753a(new b(c4434he, this.f53609a, maxAdapterListener));
            activity.startActivity(new Intent(activity, (Class<?>) MaxHybridNativeAdActivity.class));
            return;
        }
        if (c4434he.m48009y() != null) {
            this.f53609a.m52003I();
            if (C5030n.m52216a()) {
                this.f53609a.m52003I().m52227a("MaxHybridAdService", "Showing fullscreen MREC ad...");
            }
            this.f53609a.m52054e().m50753a(new a(c4434he, this.f53609a, maxAdapterListener));
            activity.startActivity(new Intent(activity, (Class<?>) MaxHybridMRecAdActivity.class));
            return;
        }
        if (maxAdapterListener instanceof MaxInterstitialAdapterListener) {
            ((MaxInterstitialAdapterListener) maxAdapterListener).onInterstitialAdDisplayFailed(MaxAdapterError.AD_DISPLAY_FAILED);
        } else {
            if (!(maxAdapterListener instanceof MaxAppOpenAdapterListener)) {
                throw new IllegalStateException("Failed to display hybrid ad: neither native nor adview ad");
            }
            ((MaxAppOpenAdapterListener) maxAdapterListener).onAppOpenAdDisplayFailed(MaxAdapterError.AD_DISPLAY_FAILED);
        }
    }
}
