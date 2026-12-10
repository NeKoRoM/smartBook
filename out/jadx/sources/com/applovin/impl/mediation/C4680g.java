package com.applovin.impl.mediation;

import android.app.Activity;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.SystemClock;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import androidx.p504lifecycle.Lifecycle;
import com.applovin.impl.AbstractC4360fe;
import com.applovin.impl.AbstractC5166ue;
import com.applovin.impl.AbstractRunnableC5321yl;
import com.applovin.impl.C4434he;
import com.applovin.impl.C4516jn;
import com.applovin.impl.C4793oe;
import com.applovin.impl.C5097sj;
import com.applovin.impl.C5137tm;
import com.applovin.impl.C5356zj;
import com.applovin.impl.sdk.C5018j;
import com.applovin.impl.sdk.C5030n;
import com.applovin.impl.sdk.utils.CollectionUtils;
import com.applovin.mediation.MaxAdFormat;
import com.applovin.mediation.MaxAdListener;
import com.applovin.mediation.MaxError;
import com.applovin.mediation.MaxReward;
import com.applovin.mediation.adapter.MaxAdViewAdapter;
import com.applovin.mediation.adapter.MaxAdapter;
import com.applovin.mediation.adapter.MaxAdapterError;
import com.applovin.mediation.adapter.MaxAppOpenAdapter;
import com.applovin.mediation.adapter.MaxInterstitialAdViewAdapter;
import com.applovin.mediation.adapter.MaxInterstitialAdapter;
import com.applovin.mediation.adapter.MaxRewardedAdViewAdapter;
import com.applovin.mediation.adapter.MaxRewardedAdapter;
import com.applovin.mediation.adapter.MaxRewardedInterstitialAdapter;
import com.applovin.mediation.adapter.MaxSignalProvider;
import com.applovin.mediation.adapter.listeners.MaxAdViewAdapterListener;
import com.applovin.mediation.adapter.listeners.MaxAppOpenAdapterListener;
import com.applovin.mediation.adapter.listeners.MaxInterstitialAdapterListener;
import com.applovin.mediation.adapter.listeners.MaxNativeAdAdapterListener;
import com.applovin.mediation.adapter.listeners.MaxRewardedAdapterListener;
import com.applovin.mediation.adapter.listeners.MaxRewardedInterstitialAdapterListener;
import com.applovin.mediation.adapter.listeners.MaxSignalCollectionListener;
import com.applovin.mediation.adapter.parameters.MaxAdapterInitializationParameters;
import com.applovin.mediation.adapter.parameters.MaxAdapterResponseParameters;
import com.applovin.mediation.adapter.parameters.MaxAdapterSignalCollectionParameters;
import com.applovin.mediation.adapters.MediationAdapterBase;
import com.applovin.mediation.nativeAds.MaxNativeAd;
import com.applovin.mediation.nativeAds.MaxNativeAdView;
import com.applovin.sdk.AppLovinSdkUtils;
import com.json.mediationsdk.metadata.C13781a;
import com.unity3d.services.ads.gmascar.bridges.mobileads.MobileAdsBridgeBase;
import io.appmetrica.analytics.coreutils.internal.StringUtils;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: renamed from: com.applovin.impl.mediation.g */
/* JADX INFO: loaded from: classes8.dex */
public class C4680g {

    /* JADX INFO: renamed from: b */
    private final C5018j f56623b;

    /* JADX INFO: renamed from: c */
    private final C5030n f56624c;

    /* JADX INFO: renamed from: d */
    private final String f56625d;

    /* JADX INFO: renamed from: e */
    private final C4793oe f56626e;

    /* JADX INFO: renamed from: f */
    private final String f56627f;

    /* JADX INFO: renamed from: g */
    private MaxAdapter f56628g;

    /* JADX INFO: renamed from: h */
    private String f56629h;

    /* JADX INFO: renamed from: i */
    private AbstractC4360fe f56630i;

    /* JADX INFO: renamed from: j */
    private View f56631j;

    /* JADX INFO: renamed from: k */
    private MaxNativeAd f56632k;

    /* JADX INFO: renamed from: l */
    private MaxNativeAdView f56633l;

    /* JADX INFO: renamed from: m */
    private ViewGroup f56634m;

    /* JADX INFO: renamed from: o */
    private MaxAdapterResponseParameters f56636o;

    /* JADX INFO: renamed from: s */
    private final boolean f56640s;

    /* JADX INFO: renamed from: a */
    private final Handler f56622a = new Handler(Looper.getMainLooper());

    /* JADX INFO: renamed from: n */
    private final d f56635n = new d(this, null);

    /* JADX INFO: renamed from: p */
    private final AtomicBoolean f56637p = new AtomicBoolean(true);

    /* JADX INFO: renamed from: q */
    private final AtomicBoolean f56638q = new AtomicBoolean(false);

    /* JADX INFO: renamed from: r */
    private final AtomicBoolean f56639r = new AtomicBoolean(false);

    /* JADX INFO: renamed from: com.applovin.impl.mediation.g$a */
    /* JADX INFO: loaded from: classes6.dex */
    class a implements MaxSignalCollectionListener {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ C5356zj f56641a;

        /* JADX INFO: renamed from: b */
        final /* synthetic */ f f56642b;

        a(C5356zj c5356zj, f fVar) {
            this.f56641a = c5356zj;
            this.f56642b = fVar;
        }

        @Override // com.applovin.mediation.adapter.listeners.MaxSignalCollectionListener
        public void onSignalCollected(String str) {
            if (this.f56641a.m54492x() && TextUtils.isEmpty(str)) {
                C4680g.this.m50017a(new MaxErrorImpl("Signal is not a valid string"), this.f56642b);
            } else {
                C4680g.this.m50024a(str, this.f56642b);
            }
        }

        @Override // com.applovin.mediation.adapter.listeners.MaxSignalCollectionListener
        public void onSignalCollectionFailed(String str) {
            C4680g.this.m50017a(new MaxErrorImpl(str), this.f56642b);
        }
    }

    /* JADX INFO: renamed from: com.applovin.impl.mediation.g$b */
    class b implements Runnable {
        b() {
        }

        @Override // java.lang.Runnable
        public void run() {
            MaxAdapter maxAdapter = C4680g.this.f56628g;
            if (maxAdapter != null) {
                C4680g.this.f56628g = null;
                maxAdapter.onDestroy();
            } else {
                C5030n unused = C4680g.this.f56624c;
                if (C5030n.m52216a()) {
                    C4680g.this.f56624c.m52234k("MediationAdapterWrapper", "Mediation adapter '" + C4680g.this.f56627f + "' is already destroyed");
                }
            }
            C4680g.this.f56631j = null;
            C4680g.this.f56632k = null;
            C4680g.this.f56633l = null;
            C4680g.this.f56634m = null;
        }
    }

    /* JADX INFO: renamed from: com.applovin.impl.mediation.g$c */
    /* JADX INFO: loaded from: classes3.dex */
    public interface c {
        /* JADX INFO: renamed from: a */
        void mo49789a(MaxError maxError);

        void onSignalCollected(String str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: com.applovin.impl.mediation.g$d */
    /* JADX INFO: loaded from: classes10.dex */
    class d implements MaxInterstitialAdapterListener, MaxAppOpenAdapterListener, MaxRewardedAdapterListener, MaxRewardedInterstitialAdapterListener, MaxAdViewAdapterListener, MaxNativeAdAdapterListener {

        /* JADX INFO: renamed from: a */
        private MediationServiceImpl.C4624d f56645a;

        private d() {
        }

        /* synthetic */ d(C4680g c4680g, a aVar) {
            this();
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: a */
        public /* synthetic */ void m50087a() {
            this.f56645a.onAdCollapsed(C4680g.this.f56630i);
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: a */
        public /* synthetic */ void m50088a(Bundle bundle) {
            this.f56645a.m49793a(C4680g.this.f56630i, bundle);
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: a */
        public /* synthetic */ void m50089a(C4434he c4434he, MaxReward maxReward, Bundle bundle) {
            this.f56645a.m49795a(c4434he, maxReward, bundle);
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: a */
        public void m50090a(MediationServiceImpl.C4624d c4624d) {
            if (c4624d == null) {
                throw new IllegalArgumentException("No listener specified");
            }
            this.f56645a = c4624d;
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: a */
        public /* synthetic */ void m50095a(MaxError maxError) {
            if (C4680g.this.f56638q.compareAndSet(false, true)) {
                this.f56645a.onAdLoadFailed(C4680g.this.f56629h, maxError);
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: a */
        public /* synthetic */ void m50096a(MaxError maxError, Bundle bundle) {
            this.f56645a.m49794a(C4680g.this.f56630i, maxError, bundle);
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: a */
        public /* synthetic */ void m50097a(Runnable runnable, MaxAdListener maxAdListener, String str) {
            try {
                runnable.run();
            } catch (Throwable th) {
                C5030n.m52220c("MediationAdapterWrapper", "Failed to forward call (" + str + ") to " + (maxAdListener != null ? maxAdListener.getClass().getName() : null), th);
                C4680g.this.f56623b.m51997D().m49518a("MediationAdapterWrapper", str, th, CollectionUtils.hashMap("adapter_class", C4680g.this.f56626e.m50511b()));
            }
        }

        /* JADX INFO: renamed from: a */
        private void m50098a(String str, final Bundle bundle) {
            if (!C4680g.this.f56630i.m48007w().get()) {
                if (((Boolean) C4680g.this.f56623b.m52027a(AbstractC5166ue.f59584K7)).booleanValue()) {
                    m50099a(str, this.f56645a, new Runnable() { // from class: com.applovin.impl.mediation.z0
                        @Override // java.lang.Runnable
                        public final void run() {
                            this.f56777b.m50116h(bundle);
                        }
                    });
                    return;
                } else {
                    if (C4680g.this.f56630i.m48005u().compareAndSet(false, true)) {
                        m50099a(str, this.f56645a, new Runnable() { // from class: com.applovin.impl.mediation.a1
                            @Override // java.lang.Runnable
                            public final void run() {
                                this.f56364b.m50118i(bundle);
                            }
                        });
                        return;
                    }
                    return;
                }
            }
            C5030n unused = C4680g.this.f56624c;
            if (C5030n.m52216a()) {
                C4680g.this.f56624c.m52230b("MediationAdapterWrapper", C4680g.this.f56627f + ": blocking ad displayed callback for " + C4680g.this.f56630i + " since onAdHidden() has been called");
            }
            C4680g.this.f56623b.m52079q().m51919a(C4680g.this.f56630i, str);
        }

        /* JADX INFO: renamed from: a */
        private void m50099a(final String str, final MaxAdListener maxAdListener, final Runnable runnable) {
            C4680g.this.f56622a.post(new Runnable() { // from class: com.applovin.impl.mediation.b1
                @Override // java.lang.Runnable
                public final void run() {
                    this.f56494b.m50097a(runnable, maxAdListener, str);
                }
            });
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: a */
        public void m50100a(String str, final MaxError maxError) {
            if (!C4680g.this.f56630i.m48007w().get()) {
                m50099a(str, this.f56645a, new Runnable() { // from class: com.applovin.impl.mediation.o0
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.f56725b.m50095a(maxError);
                    }
                });
                return;
            }
            C5030n unused = C4680g.this.f56624c;
            if (C5030n.m52216a()) {
                C4680g.this.f56624c.m52230b("MediationAdapterWrapper", C4680g.this.f56627f + ": blocking ad load failed callback for " + C4680g.this.f56630i + " since onAdHidden() has been called");
            }
            C4680g.this.f56623b.m52079q().m51919a(C4680g.this.f56630i, str);
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: a */
        public void m50101a(String str, final MaxError maxError, final Bundle bundle) {
            if (!C4680g.this.f56630i.m48007w().get()) {
                m50099a(str, this.f56645a, new Runnable() { // from class: com.applovin.impl.mediation.t0
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.f56744b.m50096a(maxError, bundle);
                    }
                });
                return;
            }
            C5030n unused = C4680g.this.f56624c;
            if (C5030n.m52216a()) {
                C4680g.this.f56624c.m52230b("MediationAdapterWrapper", C4680g.this.f56627f + ": blocking ad display failed callback for " + C4680g.this.f56630i + " since onAdHidden() has been called");
            }
            C4680g.this.f56623b.m52079q().m51919a(C4680g.this.f56630i, str);
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: b */
        public /* synthetic */ void m50102b(Bundle bundle) {
            this.f56645a.m49798d(C4680g.this.f56630i, bundle);
        }

        /* JADX INFO: renamed from: b */
        private void m50104b(String str, final Bundle bundle) {
            if (C4680g.this.f56630i.m48007w().compareAndSet(false, true)) {
                m50099a(str, this.f56645a, new Runnable() { // from class: com.applovin.impl.mediation.q0
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.f56733b.m50120j(bundle);
                    }
                });
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: c */
        public /* synthetic */ void m50105c(Bundle bundle) {
            this.f56645a.m49793a(C4680g.this.f56630i, bundle);
        }

        /* JADX INFO: renamed from: c */
        private void m50107c(String str, final Bundle bundle) {
            if (!C4680g.this.f56630i.m48007w().get()) {
                C4680g.this.f56639r.set(true);
                m50099a(str, this.f56645a, new Runnable() { // from class: com.applovin.impl.mediation.y0
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.f56772b.m50122k(bundle);
                    }
                });
                return;
            }
            C5030n unused = C4680g.this.f56624c;
            if (C5030n.m52216a()) {
                C4680g.this.f56624c.m52230b("MediationAdapterWrapper", C4680g.this.f56627f + ": blocking ad loaded callback for " + C4680g.this.f56630i + " since onAdHidden() has been called");
            }
            C4680g.this.f56623b.m52079q().m51919a(C4680g.this.f56630i, str);
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: d */
        public /* synthetic */ void m50108d(Bundle bundle) {
            this.f56645a.m49793a(C4680g.this.f56630i, bundle);
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: e */
        public /* synthetic */ void m50110e(Bundle bundle) {
            this.f56645a.m49793a(C4680g.this.f56630i, bundle);
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: f */
        public /* synthetic */ void m50112f(Bundle bundle) {
            this.f56645a.m49793a(C4680g.this.f56630i, bundle);
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: g */
        public /* synthetic */ void m50114g(Bundle bundle) {
            this.f56645a.m49793a(C4680g.this.f56630i, bundle);
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: h */
        public /* synthetic */ void m50116h(Bundle bundle) {
            this.f56645a.m49797c(C4680g.this.f56630i, bundle);
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: i */
        public /* synthetic */ void m50118i(Bundle bundle) {
            this.f56645a.m49797c(C4680g.this.f56630i, bundle);
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: j */
        public /* synthetic */ void m50120j(Bundle bundle) {
            this.f56645a.m49799e(C4680g.this.f56630i, bundle);
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: k */
        public /* synthetic */ void m50122k(Bundle bundle) {
            if (C4680g.this.f56638q.compareAndSet(false, true)) {
                this.f56645a.m49800f(C4680g.this.f56630i, bundle);
            }
        }

        @Override // com.applovin.mediation.adapter.listeners.MaxAdViewAdapterListener
        public void onAdViewAdClicked() {
            onAdViewAdClicked(null);
        }

        @Override // com.applovin.mediation.adapter.listeners.MaxAdViewAdapterListener
        public void onAdViewAdClicked(final Bundle bundle) {
            C5030n unused = C4680g.this.f56624c;
            if (C5030n.m52216a()) {
                C4680g.this.f56624c.m52231d("MediationAdapterWrapper", C4680g.this.f56627f + ": adview ad clicked with extra info: " + bundle);
            }
            m50099a("onAdViewAdClicked", this.f56645a, new Runnable() { // from class: com.applovin.impl.mediation.p0
                @Override // java.lang.Runnable
                public final void run() {
                    this.f56729b.m50088a(bundle);
                }
            });
        }

        @Override // com.applovin.mediation.adapter.listeners.MaxAdViewAdapterListener
        public void onAdViewAdCollapsed() {
            onAdViewAdCollapsed(null);
        }

        @Override // com.applovin.mediation.adapter.listeners.MaxAdViewAdapterListener
        public void onAdViewAdCollapsed(Bundle bundle) {
            C5030n unused = C4680g.this.f56624c;
            if (C5030n.m52216a()) {
                C4680g.this.f56624c.m52231d("MediationAdapterWrapper", C4680g.this.f56627f + ": adview ad collapsed");
            }
            m50099a("onAdViewAdCollapsed", this.f56645a, new Runnable() { // from class: com.applovin.impl.mediation.s0
                @Override // java.lang.Runnable
                public final void run() {
                    this.f56742b.m50087a();
                }
            });
        }

        @Override // com.applovin.mediation.adapter.listeners.MaxAdViewAdapterListener
        public void onAdViewAdDisplayFailed(MaxAdapterError maxAdapterError) {
            onAdViewAdDisplayFailed(maxAdapterError, null);
        }

        @Override // com.applovin.mediation.adapter.listeners.MaxAdViewAdapterListener
        public void onAdViewAdDisplayFailed(MaxAdapterError maxAdapterError, Bundle bundle) {
            C5030n unused = C4680g.this.f56624c;
            if (C5030n.m52216a()) {
                C4680g.this.f56624c.m52234k("MediationAdapterWrapper", C4680g.this.f56627f + ": adview ad failed to display with error: " + maxAdapterError);
            }
            m50101a("onAdViewAdDisplayFailed", maxAdapterError, bundle);
        }

        @Override // com.applovin.mediation.adapter.listeners.MaxAdViewAdapterListener
        public void onAdViewAdDisplayed() {
            onAdViewAdDisplayed(null);
        }

        @Override // com.applovin.mediation.adapter.listeners.MaxAdViewAdapterListener
        public void onAdViewAdDisplayed(Bundle bundle) {
            if (C4680g.this.f56630i.m47989Y()) {
                return;
            }
            C5030n unused = C4680g.this.f56624c;
            if (C5030n.m52216a()) {
                C4680g.this.f56624c.m52231d("MediationAdapterWrapper", C4680g.this.f56627f + ": adview ad displayed with extra info: " + bundle);
            }
            m50098a("onAdViewAdDisplayed", bundle);
        }

        @Override // com.applovin.mediation.adapter.listeners.MaxAdViewAdapterListener
        public void onAdViewAdExpanded() {
            onAdViewAdExpanded(null);
        }

        @Override // com.applovin.mediation.adapter.listeners.MaxAdViewAdapterListener
        public void onAdViewAdExpanded(final Bundle bundle) {
            C5030n unused = C4680g.this.f56624c;
            if (C5030n.m52216a()) {
                C4680g.this.f56624c.m52231d("MediationAdapterWrapper", C4680g.this.f56627f + ": adview ad expanded");
            }
            m50099a("onAdViewAdExpanded", this.f56645a, new Runnable() { // from class: com.applovin.impl.mediation.u0
                @Override // java.lang.Runnable
                public final void run() {
                    this.f56750b.m50102b(bundle);
                }
            });
        }

        @Override // com.applovin.mediation.adapter.listeners.MaxAdViewAdapterListener
        public void onAdViewAdHidden() {
            onAdViewAdHidden(null);
        }

        @Override // com.applovin.mediation.adapter.listeners.MaxAdViewAdapterListener
        public void onAdViewAdHidden(Bundle bundle) {
            C5030n unused = C4680g.this.f56624c;
            if (C5030n.m52216a()) {
                C4680g.this.f56624c.m52231d("MediationAdapterWrapper", C4680g.this.f56627f + ": adview ad hidden with extra info: " + bundle);
            }
            m50104b("onAdViewAdHidden", bundle);
        }

        @Override // com.applovin.mediation.adapter.listeners.MaxAdViewAdapterListener
        public void onAdViewAdLoadFailed(MaxAdapterError maxAdapterError) {
            C5030n unused = C4680g.this.f56624c;
            if (C5030n.m52216a()) {
                C4680g.this.f56624c.m52234k("MediationAdapterWrapper", C4680g.this.f56627f + ": adview ad ad failed to load with error: " + maxAdapterError);
            }
            m50100a("onAdViewAdLoadFailed", maxAdapterError);
        }

        @Override // com.applovin.mediation.adapter.listeners.MaxAdViewAdapterListener
        public void onAdViewAdLoaded(View view) {
        }

        @Override // com.applovin.mediation.adapter.listeners.MaxAdViewAdapterListener
        public void onAdViewAdLoaded(View view, Bundle bundle) {
        }

        @Override // com.applovin.mediation.adapter.listeners.MaxAppOpenAdapterListener
        public void onAppOpenAdClicked() {
            onAppOpenAdClicked(null);
        }

        @Override // com.applovin.mediation.adapter.listeners.MaxAppOpenAdapterListener
        public void onAppOpenAdClicked(final Bundle bundle) {
            C5030n unused = C4680g.this.f56624c;
            if (C5030n.m52216a()) {
                C4680g.this.f56624c.m52231d("MediationAdapterWrapper", C4680g.this.f56627f + ": app open ad clicked with extra info: " + bundle);
            }
            m50099a("onAppOpenAdClicked", this.f56645a, new Runnable() { // from class: com.applovin.impl.mediation.n0
                @Override // java.lang.Runnable
                public final void run() {
                    this.f56716b.m50105c(bundle);
                }
            });
        }

        @Override // com.applovin.mediation.adapter.listeners.MaxAppOpenAdapterListener
        public void onAppOpenAdDisplayFailed(MaxAdapterError maxAdapterError) {
            onAppOpenAdDisplayFailed(maxAdapterError, null);
        }

        @Override // com.applovin.mediation.adapter.listeners.MaxAppOpenAdapterListener
        public void onAppOpenAdDisplayFailed(MaxAdapterError maxAdapterError, Bundle bundle) {
            C5030n unused = C4680g.this.f56624c;
            if (C5030n.m52216a()) {
                C4680g.this.f56624c.m52234k("MediationAdapterWrapper", C4680g.this.f56627f + ": app open ad display failed with error: " + maxAdapterError);
            }
            m50101a("onAppOpenAdDisplayFailed", maxAdapterError, bundle);
        }

        @Override // com.applovin.mediation.adapter.listeners.MaxAppOpenAdapterListener
        public void onAppOpenAdDisplayed() {
            onAppOpenAdDisplayed(null);
        }

        @Override // com.applovin.mediation.adapter.listeners.MaxAppOpenAdapterListener
        public void onAppOpenAdDisplayed(Bundle bundle) {
            C5030n unused = C4680g.this.f56624c;
            if (C5030n.m52216a()) {
                C4680g.this.f56624c.m52231d("MediationAdapterWrapper", C4680g.this.f56627f + ": app open ad displayed with extra info: " + bundle);
            }
            m50098a("onAppOpenAdDisplayed", bundle);
        }

        @Override // com.applovin.mediation.adapter.listeners.MaxAppOpenAdapterListener
        public void onAppOpenAdHidden() {
            onAppOpenAdHidden(null);
        }

        @Override // com.applovin.mediation.adapter.listeners.MaxAppOpenAdapterListener
        public void onAppOpenAdHidden(Bundle bundle) {
            C5030n unused = C4680g.this.f56624c;
            if (C5030n.m52216a()) {
                C4680g.this.f56624c.m52231d("MediationAdapterWrapper", C4680g.this.f56627f + ": app open ad hidden with extra info: " + bundle);
            }
            m50104b("onAppOpenAdHidden", bundle);
        }

        @Override // com.applovin.mediation.adapter.listeners.MaxAppOpenAdapterListener
        public void onAppOpenAdLoadFailed(MaxAdapterError maxAdapterError) {
            C5030n unused = C4680g.this.f56624c;
            if (C5030n.m52216a()) {
                C4680g.this.f56624c.m52234k("MediationAdapterWrapper", C4680g.this.f56627f + ": app open ad failed to load with error: " + maxAdapterError);
            }
            m50100a("onAppOpenAdLoadFailed", maxAdapterError);
        }

        @Override // com.applovin.mediation.adapter.listeners.MaxAppOpenAdapterListener
        public void onAppOpenAdLoaded() {
        }

        @Override // com.applovin.mediation.adapter.listeners.MaxAppOpenAdapterListener
        public void onAppOpenAdLoaded(Bundle bundle) {
        }

        @Override // com.applovin.mediation.adapter.listeners.MaxInterstitialAdapterListener
        public void onInterstitialAdClicked() {
            onInterstitialAdClicked(null);
        }

        @Override // com.applovin.mediation.adapter.listeners.MaxInterstitialAdapterListener
        public void onInterstitialAdClicked(final Bundle bundle) {
            C5030n unused = C4680g.this.f56624c;
            if (C5030n.m52216a()) {
                C4680g.this.f56624c.m52231d("MediationAdapterWrapper", C4680g.this.f56627f + ": interstitial ad clicked with extra info: " + bundle);
            }
            m50099a("onInterstitialAdClicked", this.f56645a, new Runnable() { // from class: com.applovin.impl.mediation.c1
                @Override // java.lang.Runnable
                public final void run() {
                    this.f56504b.m50108d(bundle);
                }
            });
        }

        @Override // com.applovin.mediation.adapter.listeners.MaxInterstitialAdapterListener
        public void onInterstitialAdDisplayFailed(MaxAdapterError maxAdapterError) {
            onInterstitialAdDisplayFailed(maxAdapterError, null);
        }

        @Override // com.applovin.mediation.adapter.listeners.MaxInterstitialAdapterListener
        public void onInterstitialAdDisplayFailed(MaxAdapterError maxAdapterError, Bundle bundle) {
            C5030n unused = C4680g.this.f56624c;
            if (C5030n.m52216a()) {
                C4680g.this.f56624c.m52234k("MediationAdapterWrapper", C4680g.this.f56627f + ": interstitial ad failed to display with error " + maxAdapterError);
            }
            m50101a("onInterstitialAdDisplayFailed", maxAdapterError, bundle);
        }

        @Override // com.applovin.mediation.adapter.listeners.MaxInterstitialAdapterListener
        public void onInterstitialAdDisplayed() {
            onInterstitialAdDisplayed(null);
        }

        @Override // com.applovin.mediation.adapter.listeners.MaxInterstitialAdapterListener
        public void onInterstitialAdDisplayed(Bundle bundle) {
            C5030n unused = C4680g.this.f56624c;
            if (C5030n.m52216a()) {
                C4680g.this.f56624c.m52231d("MediationAdapterWrapper", C4680g.this.f56627f + ": interstitial ad displayed with extra info: " + bundle);
            }
            m50098a("onInterstitialAdDisplayed", bundle);
        }

        @Override // com.applovin.mediation.adapter.listeners.MaxInterstitialAdapterListener
        public void onInterstitialAdHidden() {
            onInterstitialAdHidden(null);
        }

        @Override // com.applovin.mediation.adapter.listeners.MaxInterstitialAdapterListener
        public void onInterstitialAdHidden(Bundle bundle) {
            C5030n unused = C4680g.this.f56624c;
            if (C5030n.m52216a()) {
                C4680g.this.f56624c.m52231d("MediationAdapterWrapper", C4680g.this.f56627f + ": interstitial ad hidden with extra info " + bundle);
            }
            m50104b("onInterstitialAdHidden", bundle);
        }

        @Override // com.applovin.mediation.adapter.listeners.MaxInterstitialAdapterListener
        public void onInterstitialAdLoadFailed(MaxAdapterError maxAdapterError) {
            C5030n unused = C4680g.this.f56624c;
            if (C5030n.m52216a()) {
                C4680g.this.f56624c.m52234k("MediationAdapterWrapper", C4680g.this.f56627f + ": interstitial ad failed to load with error " + maxAdapterError);
            }
            m50100a("onInterstitialAdLoadFailed", maxAdapterError);
        }

        @Override // com.applovin.mediation.adapter.listeners.MaxInterstitialAdapterListener
        public void onInterstitialAdLoaded() {
        }

        @Override // com.applovin.mediation.adapter.listeners.MaxInterstitialAdapterListener
        public void onInterstitialAdLoaded(Bundle bundle) {
        }

        @Override // com.applovin.mediation.adapter.listeners.MaxNativeAdAdapterListener
        public void onNativeAdClicked() {
            onNativeAdClicked(null);
        }

        @Override // com.applovin.mediation.adapter.listeners.MaxNativeAdAdapterListener
        public void onNativeAdClicked(final Bundle bundle) {
            C5030n unused = C4680g.this.f56624c;
            if (C5030n.m52216a()) {
                C4680g.this.f56624c.m52231d("MediationAdapterWrapper", C4680g.this.f56627f + ": native ad clicked");
            }
            m50099a("onNativeAdClicked", this.f56645a, new Runnable() { // from class: com.applovin.impl.mediation.w0
                @Override // java.lang.Runnable
                public final void run() {
                    this.f56760b.m50110e(bundle);
                }
            });
        }

        @Override // com.applovin.mediation.adapter.listeners.MaxNativeAdAdapterListener
        public void onNativeAdDisplayed(Bundle bundle) {
            if (C4680g.this.f56630i.m47989Y()) {
                return;
            }
            C5030n unused = C4680g.this.f56624c;
            if (C5030n.m52216a()) {
                C4680g.this.f56624c.m52231d("MediationAdapterWrapper", C4680g.this.f56627f + ": native ad displayed with extra info: " + bundle);
            }
            m50098a("onNativeAdDisplayed", bundle);
        }

        @Override // com.applovin.mediation.adapter.listeners.MaxNativeAdAdapterListener
        public void onNativeAdLoadFailed(MaxAdapterError maxAdapterError) {
            C5030n unused = C4680g.this.f56624c;
            if (C5030n.m52216a()) {
                C4680g.this.f56624c.m52234k("MediationAdapterWrapper", C4680g.this.f56627f + ": native ad ad failed to load with error: " + maxAdapterError);
            }
            m50100a("onNativeAdLoadFailed", maxAdapterError);
        }

        @Override // com.applovin.mediation.adapter.listeners.MaxNativeAdAdapterListener
        public void onNativeAdLoaded(MaxNativeAd maxNativeAd, Bundle bundle) {
        }

        @Override // com.applovin.mediation.adapter.listeners.MaxRewardedAdapterListener
        public void onRewardedAdClicked() {
            onRewardedAdClicked(null);
        }

        @Override // com.applovin.mediation.adapter.listeners.MaxRewardedAdapterListener
        public void onRewardedAdClicked(final Bundle bundle) {
            C5030n unused = C4680g.this.f56624c;
            if (C5030n.m52216a()) {
                C4680g.this.f56624c.m52231d("MediationAdapterWrapper", C4680g.this.f56627f + ": rewarded ad clicked with extra info: " + bundle);
            }
            m50099a("onRewardedAdClicked", this.f56645a, new Runnable() { // from class: com.applovin.impl.mediation.r0
                @Override // java.lang.Runnable
                public final void run() {
                    this.f56737b.m50112f(bundle);
                }
            });
        }

        @Override // com.applovin.mediation.adapter.listeners.MaxRewardedAdapterListener
        public void onRewardedAdDisplayFailed(MaxAdapterError maxAdapterError) {
            onRewardedAdDisplayFailed(maxAdapterError, null);
        }

        @Override // com.applovin.mediation.adapter.listeners.MaxRewardedAdapterListener
        public void onRewardedAdDisplayFailed(MaxAdapterError maxAdapterError, Bundle bundle) {
            C5030n unused = C4680g.this.f56624c;
            if (C5030n.m52216a()) {
                C4680g.this.f56624c.m52234k("MediationAdapterWrapper", C4680g.this.f56627f + ": rewarded ad display failed with error: " + maxAdapterError);
            }
            m50101a("onRewardedAdDisplayFailed", maxAdapterError, bundle);
        }

        @Override // com.applovin.mediation.adapter.listeners.MaxRewardedAdapterListener
        public void onRewardedAdDisplayed() {
            onRewardedAdDisplayed(null);
        }

        @Override // com.applovin.mediation.adapter.listeners.MaxRewardedAdapterListener
        public void onRewardedAdDisplayed(Bundle bundle) {
            C5030n unused = C4680g.this.f56624c;
            if (C5030n.m52216a()) {
                C4680g.this.f56624c.m52231d("MediationAdapterWrapper", C4680g.this.f56627f + ": rewarded ad displayed with extra info: " + bundle);
            }
            m50098a("onRewardedAdDisplayed", bundle);
        }

        @Override // com.applovin.mediation.adapter.listeners.MaxRewardedAdapterListener
        public void onRewardedAdHidden() {
            onRewardedAdHidden(null);
        }

        @Override // com.applovin.mediation.adapter.listeners.MaxRewardedAdapterListener
        public void onRewardedAdHidden(Bundle bundle) {
            C5030n unused = C4680g.this.f56624c;
            if (C5030n.m52216a()) {
                C4680g.this.f56624c.m52231d("MediationAdapterWrapper", C4680g.this.f56627f + ": rewarded ad hidden with extra info: " + bundle);
            }
            m50104b("onRewardedAdHidden", bundle);
        }

        @Override // com.applovin.mediation.adapter.listeners.MaxRewardedAdapterListener
        public void onRewardedAdLoadFailed(MaxAdapterError maxAdapterError) {
            C5030n unused = C4680g.this.f56624c;
            if (C5030n.m52216a()) {
                C4680g.this.f56624c.m52234k("MediationAdapterWrapper", C4680g.this.f56627f + ": rewarded ad failed to load with error: " + maxAdapterError);
            }
            m50100a("onRewardedAdLoadFailed", maxAdapterError);
        }

        @Override // com.applovin.mediation.adapter.listeners.MaxRewardedAdapterListener
        public void onRewardedAdLoaded() {
        }

        @Override // com.applovin.mediation.adapter.listeners.MaxRewardedAdapterListener
        public void onRewardedAdLoaded(Bundle bundle) {
        }

        @Override // com.applovin.mediation.adapter.listeners.MaxRewardedInterstitialAdapterListener
        public void onRewardedInterstitialAdClicked() {
            onRewardedInterstitialAdClicked(null);
        }

        @Override // com.applovin.mediation.adapter.listeners.MaxRewardedInterstitialAdapterListener
        public void onRewardedInterstitialAdClicked(final Bundle bundle) {
            C5030n unused = C4680g.this.f56624c;
            if (C5030n.m52216a()) {
                C4680g.this.f56624c.m52231d("MediationAdapterWrapper", C4680g.this.f56627f + ": rewarded interstitial ad clicked with extra info: " + bundle);
            }
            m50099a("onRewardedInterstitialAdClicked", this.f56645a, new Runnable() { // from class: com.applovin.impl.mediation.v0
                @Override // java.lang.Runnable
                public final void run() {
                    this.f56755b.m50114g(bundle);
                }
            });
        }

        @Override // com.applovin.mediation.adapter.listeners.MaxRewardedInterstitialAdapterListener
        public void onRewardedInterstitialAdDisplayFailed(MaxAdapterError maxAdapterError) {
            onRewardedInterstitialAdDisplayFailed(maxAdapterError, null);
        }

        @Override // com.applovin.mediation.adapter.listeners.MaxRewardedInterstitialAdapterListener
        public void onRewardedInterstitialAdDisplayFailed(MaxAdapterError maxAdapterError, Bundle bundle) {
            C5030n unused = C4680g.this.f56624c;
            if (C5030n.m52216a()) {
                C4680g.this.f56624c.m52234k("MediationAdapterWrapper", C4680g.this.f56627f + ": rewarded interstitial ad display failed with error: " + maxAdapterError);
            }
            m50101a("onRewardedInterstitialAdDisplayFailed", maxAdapterError, bundle);
        }

        @Override // com.applovin.mediation.adapter.listeners.MaxRewardedInterstitialAdapterListener
        public void onRewardedInterstitialAdDisplayed() {
            onRewardedInterstitialAdDisplayed(null);
        }

        @Override // com.applovin.mediation.adapter.listeners.MaxRewardedInterstitialAdapterListener
        public void onRewardedInterstitialAdDisplayed(Bundle bundle) {
            C5030n unused = C4680g.this.f56624c;
            if (C5030n.m52216a()) {
                C4680g.this.f56624c.m52231d("MediationAdapterWrapper", C4680g.this.f56627f + ": rewarded interstitial ad displayed with extra info: " + bundle);
            }
            m50098a("onRewardedInterstitialAdDisplayed", bundle);
        }

        @Override // com.applovin.mediation.adapter.listeners.MaxRewardedInterstitialAdapterListener
        public void onRewardedInterstitialAdHidden() {
            onRewardedInterstitialAdHidden(null);
        }

        @Override // com.applovin.mediation.adapter.listeners.MaxRewardedInterstitialAdapterListener
        public void onRewardedInterstitialAdHidden(Bundle bundle) {
            C5030n unused = C4680g.this.f56624c;
            if (C5030n.m52216a()) {
                C4680g.this.f56624c.m52231d("MediationAdapterWrapper", C4680g.this.f56627f + ": rewarded interstitial ad hidden with extra info: " + bundle);
            }
            m50104b("onRewardedInterstitialAdHidden", bundle);
        }

        @Override // com.applovin.mediation.adapter.listeners.MaxRewardedInterstitialAdapterListener
        public void onRewardedInterstitialAdLoadFailed(MaxAdapterError maxAdapterError) {
            C5030n unused = C4680g.this.f56624c;
            if (C5030n.m52216a()) {
                C4680g.this.f56624c.m52234k("MediationAdapterWrapper", C4680g.this.f56627f + ": rewarded ad failed to load with error: " + maxAdapterError);
            }
            m50100a("onRewardedInterstitialAdLoadFailed", maxAdapterError);
        }

        @Override // com.applovin.mediation.adapter.listeners.MaxRewardedInterstitialAdapterListener
        public void onRewardedInterstitialAdLoaded() {
        }

        @Override // com.applovin.mediation.adapter.listeners.MaxRewardedInterstitialAdapterListener
        public void onRewardedInterstitialAdLoaded(Bundle bundle) {
        }

        @Override // com.applovin.mediation.adapter.listeners.MaxRewardedAdapterListener, com.applovin.mediation.adapter.listeners.MaxRewardedInterstitialAdapterListener
        public void onUserRewarded(MaxReward maxReward) {
            onUserRewarded(maxReward, null);
        }

        @Override // com.applovin.mediation.adapter.listeners.MaxRewardedAdapterListener, com.applovin.mediation.adapter.listeners.MaxRewardedInterstitialAdapterListener
        public void onUserRewarded(final MaxReward maxReward, final Bundle bundle) {
            if (C4680g.this.f56630i instanceof C4434he) {
                final C4434he c4434he = (C4434he) C4680g.this.f56630i;
                if (c4434he.m48526p0().compareAndSet(false, true)) {
                    C5030n unused = C4680g.this.f56624c;
                    if (C5030n.m52216a()) {
                        C4680g.this.f56624c.m52231d("MediationAdapterWrapper", C4680g.this.f56627f + ": user was rewarded: " + maxReward);
                    }
                    m50099a("onUserRewarded", this.f56645a, new Runnable() { // from class: com.applovin.impl.mediation.x0
                        @Override // java.lang.Runnable
                        public final void run() {
                            this.f56765b.m50089a(c4434he, maxReward, bundle);
                        }
                    });
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: com.applovin.impl.mediation.g$e */
    /* JADX INFO: loaded from: classes13.dex */
    static class e implements MaxAdapter.OnCompletionListener {

        /* JADX INFO: renamed from: a */
        private final C5018j f56647a;

        /* JADX INFO: renamed from: b */
        private final C4793oe f56648b;

        /* JADX INFO: renamed from: c */
        private final long f56649c;

        /* JADX INFO: renamed from: d */
        private final MaxAdapter.OnCompletionListener f56650d;

        public e(C5018j c5018j, C4793oe c4793oe, long j3, MaxAdapter.OnCompletionListener onCompletionListener) {
            this.f56647a = c5018j;
            this.f56648b = c4793oe;
            this.f56649c = j3;
            this.f56650d = onCompletionListener;
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: a */
        public /* synthetic */ void m50130a(MaxAdapter.InitializationStatus initializationStatus, String str) {
            this.f56647a.m52005K().m49985a(this.f56648b, SystemClock.elapsedRealtime() - this.f56649c, initializationStatus, str);
            MaxAdapter.OnCompletionListener onCompletionListener = this.f56650d;
            if (onCompletionListener != null) {
                onCompletionListener.onCompletion(initializationStatus, str);
            }
        }

        @Override // com.applovin.mediation.adapter.MaxAdapter.OnCompletionListener
        public void onCompletion(final MaxAdapter.InitializationStatus initializationStatus, final String str) {
            AppLovinSdkUtils.runOnUiThreadDelayed(new Runnable() { // from class: com.applovin.impl.mediation.d1
                @Override // java.lang.Runnable
                public final void run() {
                    this.f56550b.m50130a(initializationStatus, str);
                }
            }, this.f56648b.m50528h());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: com.applovin.impl.mediation.g$f */
    /* JADX INFO: loaded from: classes3.dex */
    static class f {

        /* JADX INFO: renamed from: a */
        private final C5356zj f56651a;

        /* JADX INFO: renamed from: b */
        private final c f56652b;

        /* JADX INFO: renamed from: c */
        private final AtomicBoolean f56653c = new AtomicBoolean();

        f(C5356zj c5356zj, c cVar) {
            this.f56651a = c5356zj;
            this.f56652b = cVar;
        }
    }

    /* JADX INFO: renamed from: com.applovin.impl.mediation.g$g */
    /* JADX INFO: loaded from: classes12.dex */
    private class g extends AbstractRunnableC5321yl {

        /* JADX INFO: renamed from: h */
        private final WeakReference f56654h;

        private g() {
            super("TaskTimeoutMediatedAd", C4680g.this.f56623b);
            this.f56654h = new WeakReference(C4680g.this.f56635n);
        }

        /* synthetic */ g(C4680g c4680g, a aVar) {
            this();
        }

        /* JADX INFO: renamed from: b */
        private void m50134b(AbstractC4360fe abstractC4360fe) {
            if (abstractC4360fe != null) {
                this.f60696a.m52014R().m54152a(abstractC4360fe);
            }
        }

        @Override // java.lang.Runnable
        public void run() {
            if (C4680g.this.f56638q.get()) {
                return;
            }
            if (C4680g.this.f56630i.m47990Z()) {
                if (C5030n.m52216a()) {
                    this.f60698c.m52227a(this.f60697b, C4680g.this.f56627f + " is timing out, considering JS Tag ad loaded: " + C4680g.this.f56630i);
                }
                m50134b(C4680g.this.f56630i);
                return;
            }
            if (C5030n.m52216a()) {
                this.f60698c.m52230b(this.f60697b, C4680g.this.f56627f + " is timing out " + C4680g.this.f56630i + "...");
            }
            m50134b(C4680g.this.f56630i);
            MaxErrorImpl maxErrorImpl = new MaxErrorImpl(-5101, "Adapter timed out");
            d dVar = (d) this.f56654h.get();
            if (dVar != null) {
                dVar.m50100a(this.f60697b, maxErrorImpl);
            }
        }
    }

    /* JADX INFO: renamed from: com.applovin.impl.mediation.g$h */
    /* JADX INFO: loaded from: classes3.dex */
    private class h extends AbstractRunnableC5321yl {

        /* JADX INFO: renamed from: h */
        private final f f56656h;

        private h(f fVar) {
            super("TaskTimeoutSignalCollection", C4680g.this.f56623b);
            this.f56656h = fVar;
        }

        /* synthetic */ h(C4680g c4680g, f fVar, a aVar) {
            this(fVar);
        }

        @Override // java.lang.Runnable
        public void run() {
            if (this.f56656h.f56653c.get()) {
                return;
            }
            if (C5030n.m52216a()) {
                this.f60698c.m52230b(this.f60697b, C4680g.this.f56627f + " is timing out " + this.f56656h.f56651a + "...");
            }
            C4680g.this.m50017a(new MaxErrorImpl(MaxAdapterError.ERROR_CODE_SIGNAL_COLLECTION_TIMEOUT, "The adapter (" + C4680g.this.f56627f + ") timed out"), this.f56656h);
        }
    }

    C4680g(C4793oe c4793oe, MaxAdapter maxAdapter, boolean z2, C5018j c5018j) {
        if (c4793oe == null) {
            throw new IllegalArgumentException("No adapter name specified");
        }
        if (maxAdapter == null) {
            throw new IllegalArgumentException("No adapter specified");
        }
        if (c5018j == null) {
            throw new IllegalArgumentException("No sdk specified");
        }
        this.f56625d = c4793oe.m50515c();
        this.f56628g = maxAdapter;
        this.f56623b = c5018j;
        this.f56624c = c5018j.m52003I();
        this.f56626e = c4793oe;
        this.f56627f = maxAdapter.getClass().getSimpleName();
        this.f56640s = z2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public /* synthetic */ void m50006a(Activity activity) {
        ((MaxAppOpenAdapter) this.f56628g).showAppOpenAd(this.f56636o, activity, this.f56635n);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public /* synthetic */ void m50007a(ViewGroup viewGroup, Lifecycle lifecycle, Activity activity) {
        ((MaxInterstitialAdViewAdapter) this.f56628g).showInterstitialAd(this.f56636o, viewGroup, lifecycle, activity, this.f56635n);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public /* synthetic */ void m50008a(AbstractC4360fe abstractC4360fe, Activity activity) {
        this.f56623b.m51998E().m46843a((C4434he) abstractC4360fe, activity, this.f56635n);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public /* synthetic */ void m50009a(AbstractC4360fe abstractC4360fe, Runnable runnable) {
        m50013a(this.f56626e, abstractC4360fe);
        try {
            runnable.run();
        } catch (Throwable th) {
            String str = "Failed to start loading ad for " + this.f56625d + " due to: " + th;
            C5030n.m52223h("MediationAdapterWrapper", str);
            this.f56635n.m50100a("load_ad", new MaxErrorImpl(-1, str));
            this.f56623b.m51997D().m49518a("MediationAdapterWrapper", "load_ad", th, CollectionUtils.hashMap("adapter_class", this.f56626e.m50511b()));
            m50023a("load_ad");
            this.f56623b.m52006L().m49996a(this.f56626e.m50511b(), "load_ad", this.f56630i);
        }
    }

    /* JADX INFO: renamed from: a */
    private void m50013a(C4793oe c4793oe, AbstractC4360fe abstractC4360fe) {
        m50015a(new g(this, null), c4793oe, abstractC4360fe);
    }

    /* JADX INFO: renamed from: a */
    private void m50014a(C4793oe c4793oe, f fVar) {
        m50015a(new h(this, fVar, null), c4793oe, (AbstractC4360fe) null);
    }

    /* JADX INFO: renamed from: a */
    private void m50015a(AbstractRunnableC5321yl abstractRunnableC5321yl, C4793oe c4793oe, AbstractC4360fe abstractC4360fe) {
        long jM50532m = c4793oe.m50532m();
        if (jM50532m <= 0) {
            if (C5030n.m52216a()) {
                C5030n c5030n = this.f56624c;
                StringBuilder sb = new StringBuilder();
                sb.append("Non-positive timeout set for ");
                if (abstractC4360fe != null) {
                    c4793oe = abstractC4360fe;
                }
                sb.append(c4793oe);
                sb.append(", not scheduling a timeout");
                c5030n.m52227a("MediationAdapterWrapper", sb.toString());
                return;
            }
            return;
        }
        if (C5030n.m52216a()) {
            C5030n c5030n2 = this.f56624c;
            StringBuilder sb2 = new StringBuilder();
            sb2.append("Setting timeout ");
            sb2.append(jM50532m);
            sb2.append("ms for ");
            if (abstractC4360fe != null) {
                c4793oe = abstractC4360fe;
            }
            sb2.append(c4793oe);
            c5030n2.m52227a("MediationAdapterWrapper", sb2.toString());
        }
        this.f56623b.m52066i0().m52700a(abstractRunnableC5321yl, C5137tm.b.TIMEOUT, jM50532m);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public /* synthetic */ void m50016a(C5356zj c5356zj, f fVar, MaxSignalProvider maxSignalProvider, MaxAdapterSignalCollectionParameters maxAdapterSignalCollectionParameters, Activity activity) {
        m50014a(c5356zj, fVar);
        try {
            maxSignalProvider.collectSignal(maxAdapterSignalCollectionParameters, activity, new a(c5356zj, fVar));
        } catch (Throwable th) {
            MaxErrorImpl maxErrorImpl = new MaxErrorImpl("Failed signal collection for " + this.f56625d + " due to: " + th);
            C5030n.m52223h("MediationAdapterWrapper", maxErrorImpl.getMessage());
            m50017a(maxErrorImpl, fVar);
            this.f56623b.m51997D().m49518a("MediationAdapterWrapper", "collect_signal", th, CollectionUtils.hashMap("adapter_class", this.f56626e.m50511b()));
            m50023a("collect_signal");
            this.f56623b.m52006L().m49996a(this.f56626e.m50511b(), "collect_signal", this.f56630i);
        }
        if (!fVar.f56653c.get() && c5356zj.m50532m() == 0) {
            if (C5030n.m52216a()) {
                this.f56624c.m52227a("MediationAdapterWrapper", "Failing signal collection " + c5356zj + " since it has 0 timeout");
            }
            m50017a(new MaxErrorImpl(MaxAdapterError.ERROR_CODE_SIGNAL_COLLECTION_TIMEOUT, "The adapter (" + this.f56627f + ") has 0 timeout"), fVar);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public void m50017a(MaxError maxError, f fVar) {
        if (!fVar.f56653c.compareAndSet(false, true) || fVar.f56652b == null) {
            return;
        }
        fVar.f56652b.mo49789a(maxError);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public /* synthetic */ void m50018a(MaxAdapter.OnCompletionListener onCompletionListener, MaxAdapterInitializationParameters maxAdapterInitializationParameters, Activity activity) {
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        if (C5030n.m52216a()) {
            this.f56624c.m52227a("MediationAdapterWrapper", "Initializing " + this.f56627f + " on thread: " + Thread.currentThread() + " with 'run_on_ui_thread' value: " + this.f56626e.m50537r());
        }
        this.f56628g.initialize(maxAdapterInitializationParameters, activity, new e(this.f56623b, this.f56626e, jElapsedRealtime, onCompletionListener));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public /* synthetic */ void m50019a(MaxAdapterResponseParameters maxAdapterResponseParameters, Activity activity) {
        ((MaxInterstitialAdapter) this.f56628g).loadInterstitialAd(maxAdapterResponseParameters, activity, this.f56635n);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public /* synthetic */ void m50020a(MaxAdapterResponseParameters maxAdapterResponseParameters, MaxAdFormat maxAdFormat, Activity activity) {
        ((MaxAdViewAdapter) this.f56628g).loadAdViewAd(maxAdapterResponseParameters, maxAdFormat, activity, this.f56635n);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public /* synthetic */ void m50021a(Runnable runnable) {
        try {
            runnable.run();
        } catch (Throwable th) {
            String str = "Failed to start displaying ad for " + this.f56625d + " due to: " + th;
            C5030n.m52223h("MediationAdapterWrapper", str);
            this.f56635n.m50101a("show_ad", new MaxErrorImpl(-1, str), (Bundle) null);
            this.f56623b.m51997D().m49518a("MediationAdapterWrapper", "show_ad", th, CollectionUtils.hashMap("adapter_class", this.f56626e.m50511b()));
            m50023a("show_ad");
            this.f56623b.m52006L().m49996a(this.f56626e.m50511b(), "show_ad", this.f56630i);
        }
    }

    /* JADX INFO: renamed from: a */
    private void m50022a(final Runnable runnable, AbstractC4360fe abstractC4360fe) {
        m50025a("show_ad", abstractC4360fe.getFormat(), new Runnable() { // from class: com.applovin.impl.mediation.c0
            @Override // java.lang.Runnable
            public final void run() {
                this.f56502b.m50021a(runnable);
            }
        });
    }

    /* JADX INFO: renamed from: a */
    private void m50023a(String str) {
        if (C5030n.m52216a()) {
            this.f56624c.m52231d("MediationAdapterWrapper", "Marking " + this.f56627f + " as disabled due to: " + str);
        }
        this.f56637p.set(false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public void m50024a(String str, f fVar) {
        if (!fVar.f56653c.compareAndSet(false, true) || fVar.f56652b == null) {
            return;
        }
        fVar.f56652b.onSignalCollected(str);
    }

    /* JADX INFO: renamed from: a */
    private void m50025a(final String str, MaxAdFormat maxAdFormat, final Runnable runnable) {
        Runnable runnable2 = new Runnable() { // from class: com.applovin.impl.mediation.j0
            @Override // java.lang.Runnable
            public final void run() {
                this.f56687b.m50026a(str, runnable);
            }
        };
        if (m50027a(str, maxAdFormat)) {
            this.f56622a.post(runnable2);
            return;
        }
        C4516jn c4516jn = new C4516jn(this.f56623b, str + StringUtils.PROCESS_POSTFIX_DELIMITER + this.f56626e.m50515c(), runnable2);
        if (((Boolean) this.f56623b.m52027a(C5097sj.f58912b0)).booleanValue()) {
            this.f56623b.m52066i0().m52698a(c4516jn, this.f56626e);
        } else {
            this.f56623b.m52066i0().m52697a(c4516jn);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public /* synthetic */ void m50026a(String str, Runnable runnable) {
        try {
            if (C5030n.m52216a()) {
                this.f56624c.m52227a("MediationAdapterWrapper", this.f56627f + ": running " + str + "...");
            }
            runnable.run();
            if (C5030n.m52216a()) {
                this.f56624c.m52227a("MediationAdapterWrapper", this.f56627f + ": finished " + str + "");
            }
        } catch (Throwable th) {
            C5030n.m52220c("MediationAdapterWrapper", "Failed operation " + str + " for " + this.f56625d, th);
            StringBuilder sb = new StringBuilder();
            sb.append("fail_");
            sb.append(str);
            m50023a(sb.toString());
            if (!str.equals("destroy")) {
                this.f56623b.m52006L().m49996a(this.f56626e.m50511b(), str, this.f56630i);
            }
            HashMap<String, String> mapHashMap = CollectionUtils.hashMap("is_wrapper", C13781a.f101796g);
            CollectionUtils.putStringIfValid("adapter_class", this.f56626e.m50511b(), mapHashMap);
            this.f56623b.m51997D().m49518a("MediationAdapterWrapper", str, th, mapHashMap);
        }
    }

    /* JADX INFO: renamed from: a */
    private boolean m50027a(String str, MaxAdFormat maxAdFormat) {
        Boolean boolShouldShowAdsOnUiThread;
        MaxAdapter maxAdapter = this.f56628g;
        if (maxAdapter == null) {
            return this.f56626e.m50537r();
        }
        if (MobileAdsBridgeBase.initializeMethodName.equals(str)) {
            Boolean boolShouldInitializeOnUiThread = maxAdapter.shouldInitializeOnUiThread();
            if (boolShouldInitializeOnUiThread != null) {
                return boolShouldInitializeOnUiThread.booleanValue();
            }
        } else if ("collect_signal".equals(str)) {
            Boolean boolShouldCollectSignalsOnUiThread = maxAdapter.shouldCollectSignalsOnUiThread();
            if (boolShouldCollectSignalsOnUiThread != null) {
                return boolShouldCollectSignalsOnUiThread.booleanValue();
            }
        } else if ("load_ad".equals(str) && maxAdFormat != null) {
            Boolean boolShouldLoadAdsOnUiThread = maxAdapter.shouldLoadAdsOnUiThread(maxAdFormat);
            if (boolShouldLoadAdsOnUiThread != null) {
                return boolShouldLoadAdsOnUiThread.booleanValue();
            }
        } else if ("show_ad".equals(str) && maxAdFormat != null && (boolShouldShowAdsOnUiThread = maxAdapter.shouldShowAdsOnUiThread(maxAdFormat)) != null) {
            return boolShouldShowAdsOnUiThread.booleanValue();
        }
        return this.f56626e.m50537r();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: b */
    public /* synthetic */ void m50029b(Activity activity) {
        ((MaxRewardedAdapter) this.f56628g).showRewardedAd(this.f56636o, activity, this.f56635n);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: b */
    public /* synthetic */ void m50030b(ViewGroup viewGroup, Lifecycle lifecycle, Activity activity) {
        ((MaxRewardedAdViewAdapter) this.f56628g).showRewardedAd(this.f56636o, viewGroup, lifecycle, activity, this.f56635n);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: b */
    public /* synthetic */ void m50032b(MaxAdapterResponseParameters maxAdapterResponseParameters, Activity activity) {
        ((MaxAppOpenAdapter) this.f56628g).loadAppOpenAd(maxAdapterResponseParameters, activity, this.f56635n);
    }

    /* JADX INFO: renamed from: b */
    private void m50033b(String str, Runnable runnable) {
        m50025a(str, (MaxAdFormat) null, runnable);
    }

    /* JADX INFO: renamed from: b */
    private boolean m50034b(AbstractC4360fe abstractC4360fe, Activity activity) {
        if (abstractC4360fe == null) {
            throw new IllegalArgumentException("No mediated ad specified");
        }
        if (abstractC4360fe.m47966A() == null) {
            C5030n.m52223h("MediationAdapterWrapper", "Adapter has been garbage collected");
            this.f56635n.m50101a("ad_show", new MaxErrorImpl(-1, "Adapter has been garbage collected"), (Bundle) null);
            return false;
        }
        if (abstractC4360fe.m47966A() != this) {
            throw new IllegalArgumentException("Mediated ad belongs to a different adapter");
        }
        if (activity == null && MaxAdFormat.APP_OPEN != abstractC4360fe.getFormat()) {
            throw new IllegalArgumentException("No activity specified");
        }
        if (this.f56637p.get()) {
            if (m50084j()) {
                return true;
            }
            throw new IllegalStateException("Mediation adapter '" + this.f56627f + "' does not have an ad loaded. Please load an ad first");
        }
        String str = "Mediation adapter '" + this.f56627f + "' is disabled. Showing ads with this adapter is disabled.";
        C5030n.m52223h("MediationAdapterWrapper", str);
        this.f56635n.m50101a("ad_show", new MaxErrorImpl(-1, str), (Bundle) null);
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: c */
    public /* synthetic */ void m50036c(Activity activity) {
        ((MaxRewardedInterstitialAdapter) this.f56628g).showRewardedInterstitialAd(this.f56636o, activity, this.f56635n);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: c */
    public /* synthetic */ void m50038c(MaxAdapterResponseParameters maxAdapterResponseParameters, Activity activity) {
        ((MaxRewardedAdapter) this.f56628g).loadRewardedAd(maxAdapterResponseParameters, activity, this.f56635n);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: d */
    public /* synthetic */ void m50040d(Activity activity) {
        ((MaxInterstitialAdapter) this.f56628g).showInterstitialAd(this.f56636o, activity, this.f56635n);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: d */
    public /* synthetic */ void m50042d(MaxAdapterResponseParameters maxAdapterResponseParameters, Activity activity) {
        ((MaxRewardedInterstitialAdapter) this.f56628g).loadRewardedInterstitialAd(maxAdapterResponseParameters, activity, this.f56635n);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: e */
    public /* synthetic */ void m50045e(MaxAdapterResponseParameters maxAdapterResponseParameters, Activity activity) {
        ((MediationAdapterBase) this.f56628g).loadNativeAd(maxAdapterResponseParameters, activity, this.f56635n);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: l */
    public /* synthetic */ void m50053l() {
        m50023a("destroy");
        b bVar = new b();
        if (((Boolean) this.f56623b.m52027a(AbstractC5166ue.f59588M7)).booleanValue()) {
            AppLovinSdkUtils.runOnUiThread(bVar);
        } else {
            bVar.run();
        }
    }

    /* JADX INFO: renamed from: a */
    void m50067a() {
        if (this.f56640s) {
            return;
        }
        m50033b("destroy", new Runnable() { // from class: com.applovin.impl.mediation.m0
            @Override // java.lang.Runnable
            public final void run() {
                this.f56712b.m50053l();
            }
        });
    }

    /* JADX INFO: renamed from: a */
    public void m50068a(ViewGroup viewGroup) {
        this.f56634m = viewGroup;
    }

    /* JADX INFO: renamed from: a */
    public void m50069a(AbstractC4360fe abstractC4360fe, final ViewGroup viewGroup, final Lifecycle lifecycle, final Activity activity) {
        Runnable runnable;
        if (m50034b(abstractC4360fe, activity)) {
            if (abstractC4360fe.getFormat() == MaxAdFormat.INTERSTITIAL) {
                runnable = new Runnable() { // from class: com.applovin.impl.mediation.k0
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.f56697b.m50007a(viewGroup, lifecycle, activity);
                    }
                };
            } else {
                if (abstractC4360fe.getFormat() != MaxAdFormat.REWARDED) {
                    throw new IllegalStateException("Failed to show " + abstractC4360fe + ": " + abstractC4360fe.getFormat() + " is not a supported ad format");
                }
                runnable = new Runnable() { // from class: com.applovin.impl.mediation.l0
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.f56704b.m50030b(viewGroup, lifecycle, activity);
                    }
                };
            }
            m50022a(runnable, abstractC4360fe);
        }
    }

    /* JADX INFO: renamed from: a */
    void m50070a(final MaxAdapterInitializationParameters maxAdapterInitializationParameters, final Activity activity, final MaxAdapter.OnCompletionListener onCompletionListener) {
        m50033b(MobileAdsBridgeBase.initializeMethodName, new Runnable() { // from class: com.applovin.impl.mediation.d0
            @Override // java.lang.Runnable
            public final void run() {
                this.f56546b.m50018a(onCompletionListener, maxAdapterInitializationParameters, activity);
            }
        });
    }

    /* JADX INFO: renamed from: a */
    void m50071a(final MaxAdapterSignalCollectionParameters maxAdapterSignalCollectionParameters, final C5356zj c5356zj, final Activity activity, c cVar) {
        if (cVar == null) {
            throw new IllegalArgumentException("No callback specified");
        }
        if (!this.f56637p.get()) {
            C5030n.m52223h("MediationAdapterWrapper", "Mediation adapter '" + this.f56627f + "' is disabled. Signal collection ads with this adapter is disabled.");
            cVar.mo49789a(new MaxErrorImpl("The adapter (" + this.f56627f + ") is disabled"));
            return;
        }
        final f fVar = new f(c5356zj, cVar);
        MaxAdapter maxAdapter = this.f56628g;
        if (maxAdapter instanceof MaxSignalProvider) {
            final MaxSignalProvider maxSignalProvider = (MaxSignalProvider) maxAdapter;
            m50033b("collect_signal", new Runnable() { // from class: com.applovin.impl.mediation.i0
                @Override // java.lang.Runnable
                public final void run() {
                    this.f56674b.m50016a(c5356zj, fVar, maxSignalProvider, maxAdapterSignalCollectionParameters, activity);
                }
            });
            return;
        }
        m50017a(new MaxErrorImpl(MaxAdapterError.ERROR_CODE_SIGNAL_COLLECTION_NOT_SUPPORTED, "The adapter (" + this.f56627f + ") does not support signal collection"), fVar);
    }

    /* JADX INFO: renamed from: a */
    public void m50072a(MaxNativeAdView maxNativeAdView) {
        this.f56633l = maxNativeAdView;
    }

    /* JADX INFO: renamed from: a */
    void m50073a(String str, AbstractC4360fe abstractC4360fe) {
        this.f56629h = str;
        this.f56630i = abstractC4360fe;
    }

    /* JADX INFO: renamed from: a */
    public void m50074a(String str, final MaxAdapterResponseParameters maxAdapterResponseParameters, final AbstractC4360fe abstractC4360fe, final Activity activity, MediationServiceImpl.C4624d c4624d) {
        final Runnable runnable;
        if (abstractC4360fe == null) {
            throw new IllegalArgumentException("No mediated ad specified");
        }
        if (!this.f56637p.get()) {
            String str2 = "Mediation adapter '" + this.f56627f + "' was disabled due to earlier failures. Loading ads with this adapter is disabled.";
            C5030n.m52223h("MediationAdapterWrapper", str2);
            c4624d.onAdLoadFailed(str, new MaxErrorImpl(-1, str2));
            return;
        }
        this.f56636o = maxAdapterResponseParameters;
        this.f56635n.m50090a(c4624d);
        final MaxAdFormat maxAdFormatM47974I = abstractC4360fe.m47989Y() ? abstractC4360fe.m47974I() : abstractC4360fe.getFormat();
        if (maxAdFormatM47974I == MaxAdFormat.INTERSTITIAL) {
            runnable = new Runnable() { // from class: com.applovin.impl.mediation.v
                @Override // java.lang.Runnable
                public final void run() {
                    this.f56752b.m50019a(maxAdapterResponseParameters, activity);
                }
            };
        } else if (maxAdFormatM47974I == MaxAdFormat.APP_OPEN) {
            runnable = new Runnable() { // from class: com.applovin.impl.mediation.w
                @Override // java.lang.Runnable
                public final void run() {
                    this.f56757b.m50032b(maxAdapterResponseParameters, activity);
                }
            };
        } else if (maxAdFormatM47974I == MaxAdFormat.REWARDED) {
            runnable = new Runnable() { // from class: com.applovin.impl.mediation.x
                @Override // java.lang.Runnable
                public final void run() {
                    this.f56762b.m50038c(maxAdapterResponseParameters, activity);
                }
            };
        } else if (maxAdFormatM47974I == MaxAdFormat.REWARDED_INTERSTITIAL) {
            runnable = new Runnable() { // from class: com.applovin.impl.mediation.y
                @Override // java.lang.Runnable
                public final void run() {
                    this.f56769b.m50042d(maxAdapterResponseParameters, activity);
                }
            };
        } else if (maxAdFormatM47974I == MaxAdFormat.NATIVE) {
            runnable = new Runnable() { // from class: com.applovin.impl.mediation.z
                @Override // java.lang.Runnable
                public final void run() {
                    this.f56774b.m50045e(maxAdapterResponseParameters, activity);
                }
            };
        } else {
            if (!maxAdFormatM47974I.isAdViewAd()) {
                throw new IllegalStateException("Failed to load " + abstractC4360fe + ": " + abstractC4360fe.getFormat() + " (" + abstractC4360fe.m47974I() + ") is not a supported ad format");
            }
            runnable = new Runnable() { // from class: com.applovin.impl.mediation.a0
                @Override // java.lang.Runnable
                public final void run() {
                    this.f56360b.m50020a(maxAdapterResponseParameters, maxAdFormatM47974I, activity);
                }
            };
        }
        m50025a("load_ad", maxAdFormatM47974I, new Runnable() { // from class: com.applovin.impl.mediation.b0
            @Override // java.lang.Runnable
            public final void run() {
                this.f56491b.m50009a(abstractC4360fe, runnable);
            }
        });
    }

    /* JADX INFO: renamed from: b */
    public String m50075b() {
        MaxAdapter maxAdapter = this.f56628g;
        if (maxAdapter == null) {
            return null;
        }
        try {
            return maxAdapter.getAdapterVersion();
        } catch (Throwable th) {
            C5030n.m52220c("MediationAdapterWrapper", "Failed to get adapter version for " + this.f56625d, th);
            this.f56623b.m51997D().m49518a("MediationAdapterWrapper", "adapter_version", th, CollectionUtils.hashMap("adapter_class", this.f56626e.m50511b()));
            m50023a("adapter_version");
            this.f56623b.m52006L().m49996a(this.f56626e.m50511b(), "adapter_version", this.f56630i);
            return null;
        }
    }

    /* JADX INFO: renamed from: c */
    public MediationServiceImpl.C4624d m50076c() {
        return this.f56635n.f56645a;
    }

    /* JADX INFO: renamed from: c */
    public void m50077c(final AbstractC4360fe abstractC4360fe, final Activity activity) {
        Runnable runnable;
        if (m50034b(abstractC4360fe, activity)) {
            if (abstractC4360fe.m47989Y()) {
                runnable = new Runnable() { // from class: com.applovin.impl.mediation.u
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.f56747b.m50008a(abstractC4360fe, activity);
                    }
                };
            } else if (abstractC4360fe.getFormat() == MaxAdFormat.INTERSTITIAL) {
                runnable = new Runnable() { // from class: com.applovin.impl.mediation.e0
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.f56606b.m50040d(activity);
                    }
                };
            } else if (abstractC4360fe.getFormat() == MaxAdFormat.APP_OPEN) {
                runnable = new Runnable() { // from class: com.applovin.impl.mediation.f0
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.f56620b.m50006a(activity);
                    }
                };
            } else if (abstractC4360fe.getFormat() == MaxAdFormat.REWARDED) {
                runnable = new Runnable() { // from class: com.applovin.impl.mediation.g0
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.f56658b.m50029b(activity);
                    }
                };
            } else {
                if (abstractC4360fe.getFormat() != MaxAdFormat.REWARDED_INTERSTITIAL) {
                    throw new IllegalStateException("Failed to show " + abstractC4360fe + ": " + abstractC4360fe.getFormat() + " is not a supported ad format");
                }
                runnable = new Runnable() { // from class: com.applovin.impl.mediation.h0
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.f56665b.m50036c(activity);
                    }
                };
            }
            m50022a(runnable, abstractC4360fe);
        }
    }

    /* JADX INFO: renamed from: d */
    public View m50078d() {
        return this.f56631j;
    }

    /* JADX INFO: renamed from: e */
    public MaxNativeAd m50079e() {
        return this.f56632k;
    }

    /* JADX INFO: renamed from: f */
    public MaxNativeAdView m50080f() {
        return this.f56633l;
    }

    /* JADX INFO: renamed from: g */
    public String m50081g() {
        return this.f56625d;
    }

    /* JADX INFO: renamed from: h */
    public ViewGroup m50082h() {
        return this.f56634m;
    }

    /* JADX INFO: renamed from: i */
    public String m50083i() {
        MaxAdapter maxAdapter = this.f56628g;
        if (maxAdapter == null) {
            return null;
        }
        try {
            return maxAdapter.getSdkVersion();
        } catch (Throwable th) {
            C5030n.m52220c("MediationAdapterWrapper", "Failed to get adapter's SDK version for " + this.f56625d, th);
            this.f56623b.m51997D().m49518a("MediationAdapterWrapper", "sdk_version", th, CollectionUtils.hashMap("adapter_class", this.f56626e.m50511b()));
            m50023a("sdk_version");
            this.f56623b.m52006L().m49996a(this.f56626e.m50511b(), "sdk_version", this.f56630i);
            return null;
        }
    }

    /* JADX INFO: renamed from: j */
    public boolean m50084j() {
        return this.f56638q.get() && this.f56639r.get();
    }

    /* JADX INFO: renamed from: k */
    public boolean m50085k() {
        return this.f56637p.get();
    }

    public String toString() {
        return "MediationAdapterWrapper{adapterTag='" + this.f56627f + "'}";
    }
}
