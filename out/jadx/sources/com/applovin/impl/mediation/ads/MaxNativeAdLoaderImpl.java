package com.applovin.impl.mediation.ads;

import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.applovin.impl.AbstractC4358fc;
import com.applovin.impl.AbstractC4360fe;
import com.applovin.impl.AbstractC5166ue;
import com.applovin.impl.AbstractC5325yp;
import com.applovin.impl.AbstractC5340z3;
import com.applovin.impl.AbstractRunnableC5321yl;
import com.applovin.impl.C4471ie;
import com.applovin.impl.C4516jn;
import com.applovin.impl.C5137tm;
import com.applovin.impl.C5188v;
import com.applovin.impl.InterfaceC4465i8;
import com.applovin.impl.mediation.C4666d;
import com.applovin.impl.mediation.MaxErrorImpl;
import com.applovin.impl.sdk.C4958a;
import com.applovin.impl.sdk.C5018j;
import com.applovin.impl.sdk.C5030n;
import com.applovin.impl.sdk.utils.StringUtils;
import com.applovin.mediation.MaxAd;
import com.applovin.mediation.MaxAdFormat;
import com.applovin.mediation.MaxError;
import com.applovin.mediation.nativeAds.MaxNativeAd;
import com.applovin.mediation.nativeAds.MaxNativeAdListener;
import com.applovin.mediation.nativeAds.MaxNativeAdView;
import com.applovin.sdk.AppLovinSdkUtils;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* JADX INFO: loaded from: classes11.dex */
public class MaxNativeAdLoaderImpl extends AbstractC4640a implements C4958a.a, C5188v.b {
    public static final String KEY_EXTRA_PARAMETER_AD_REQUEST_TYPE = "ad_request_type";

    /* JADX INFO: renamed from: a */
    private final C4639c f56424a;

    /* JADX INFO: renamed from: b */
    private String f56425b;

    /* JADX INFO: renamed from: c */
    private String f56426c;

    /* JADX INFO: renamed from: d */
    private C4666d.b f56427d;

    /* JADX INFO: renamed from: e */
    private final Object f56428e;

    /* JADX INFO: renamed from: f */
    private MaxNativeAdListener f56429f;

    /* JADX INFO: renamed from: g */
    private final Map f56430g;

    /* JADX INFO: renamed from: h */
    private final Set f56431h;

    /* JADX INFO: renamed from: com.applovin.impl.mediation.ads.MaxNativeAdLoaderImpl$a */
    class RunnableC4637a implements Runnable {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ MaxNativeAd f56432a;

        /* JADX INFO: renamed from: b */
        final /* synthetic */ List f56433b;

        /* JADX INFO: renamed from: c */
        final /* synthetic */ ViewGroup f56434c;

        RunnableC4637a(MaxNativeAd maxNativeAd, List list, ViewGroup viewGroup) {
            this.f56432a = maxNativeAd;
            this.f56433b = list;
            this.f56434c = viewGroup;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (this.f56432a.prepareForInteraction(this.f56433b, this.f56434c)) {
                return;
            }
            C5030n.m52223h(MaxNativeAdLoaderImpl.this.tag, "Failed to prepare native ad for interaction...");
        }
    }

    /* JADX INFO: renamed from: com.applovin.impl.mediation.ads.MaxNativeAdLoaderImpl$b */
    /* JADX INFO: loaded from: classes8.dex */
    class RunnableC4638b implements Runnable {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ MaxNativeAdView f56436a;

        /* JADX INFO: renamed from: b */
        final /* synthetic */ C4471ie f56437b;

        /* JADX INFO: renamed from: c */
        final /* synthetic */ MaxNativeAd f56438c;

        RunnableC4638b(MaxNativeAdView maxNativeAdView, C4471ie c4471ie, MaxNativeAd maxNativeAd) {
            this.f56436a = maxNativeAdView;
            this.f56437b = c4471ie;
            this.f56438c = maxNativeAd;
        }

        @Override // java.lang.Runnable
        public void run() {
            C5030n c5030n = MaxNativeAdLoaderImpl.this.logger;
            if (C5030n.m52216a()) {
                MaxNativeAdLoaderImpl maxNativeAdLoaderImpl = MaxNativeAdLoaderImpl.this;
                maxNativeAdLoaderImpl.logger.m52227a(maxNativeAdLoaderImpl.tag, "Rendering native ad view: " + this.f56436a);
            }
            this.f56436a.render(this.f56437b, MaxNativeAdLoaderImpl.this.f56424a, MaxNativeAdLoaderImpl.this.sdk);
            this.f56438c.setNativeAdView(this.f56436a);
            if (this.f56438c.prepareForInteraction(this.f56436a.getClickableViews(), this.f56436a)) {
                return;
            }
            this.f56438c.prepareViewForInteraction(this.f56436a);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: com.applovin.impl.mediation.ads.MaxNativeAdLoaderImpl$c */
    /* JADX INFO: loaded from: classes5.dex */
    class C4639c implements AbstractC4640a.a {
        private C4639c() {
        }

        /* synthetic */ C4639c(MaxNativeAdLoaderImpl maxNativeAdLoaderImpl, RunnableC4637a runnableC4637a) {
            this();
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: a */
        public /* synthetic */ void m49906a(MaxAd maxAd) {
            C5030n c5030n = MaxNativeAdLoaderImpl.this.logger;
            if (C5030n.m52216a()) {
                MaxNativeAdLoaderImpl maxNativeAdLoaderImpl = MaxNativeAdLoaderImpl.this;
                maxNativeAdLoaderImpl.logger.m52227a(maxNativeAdLoaderImpl.tag, "Native ad loaded");
            }
            C4471ie c4471ie = (C4471ie) maxAd;
            c4471ie.m50527g(MaxNativeAdLoaderImpl.this.f56425b);
            c4471ie.m50525f(MaxNativeAdLoaderImpl.this.f56426c);
            MaxNativeAdLoaderImpl.this.sdk.m52089v().m53704d(c4471ie);
            synchronized (MaxNativeAdLoaderImpl.this.f56428e) {
                MaxNativeAdLoaderImpl.this.f56431h.add(c4471ie);
            }
            MaxNativeAdView maxNativeAdViewM49892a = MaxNativeAdLoaderImpl.this.m49892a(c4471ie.m47977M());
            if (maxNativeAdViewM49892a == null) {
                C5030n c5030n2 = MaxNativeAdLoaderImpl.this.logger;
                if (C5030n.m52216a()) {
                    MaxNativeAdLoaderImpl maxNativeAdLoaderImpl2 = MaxNativeAdLoaderImpl.this;
                    maxNativeAdLoaderImpl2.logger.m52227a(maxNativeAdLoaderImpl2.tag, "No custom view provided, checking template");
                }
                String strM48809r0 = c4471ie.m48809r0();
                if (StringUtils.isValidString(strM48809r0)) {
                    C5030n c5030n3 = MaxNativeAdLoaderImpl.this.logger;
                    if (C5030n.m52216a()) {
                        MaxNativeAdLoaderImpl maxNativeAdLoaderImpl3 = MaxNativeAdLoaderImpl.this;
                        maxNativeAdLoaderImpl3.logger.m52227a(maxNativeAdLoaderImpl3.tag, "Using template: " + strM48809r0 + "...");
                    }
                    maxNativeAdViewM49892a = new MaxNativeAdView(strM48809r0, C5018j.m51984m());
                }
            }
            if (maxNativeAdViewM49892a == null) {
                C5030n c5030n4 = MaxNativeAdLoaderImpl.this.logger;
                if (C5030n.m52216a()) {
                    MaxNativeAdLoaderImpl maxNativeAdLoaderImpl4 = MaxNativeAdLoaderImpl.this;
                    maxNativeAdLoaderImpl4.logger.m52227a(maxNativeAdLoaderImpl4.tag, "No native ad view to render. Returning the native ad to be rendered later.");
                }
                C5030n c5030n5 = MaxNativeAdLoaderImpl.this.logger;
                if (C5030n.m52216a()) {
                    MaxNativeAdLoaderImpl maxNativeAdLoaderImpl5 = MaxNativeAdLoaderImpl.this;
                    maxNativeAdLoaderImpl5.logger.m52227a(maxNativeAdLoaderImpl5.tag, "MaxNativeAdListener.onNativeAdLoaded(nativeAdView=null, nativeAd=" + maxAd + "), listener=" + MaxNativeAdLoaderImpl.this.f56429f);
                }
                AbstractC4358fc.m47854a(MaxNativeAdLoaderImpl.this.f56429f, (MaxNativeAdView) null, maxAd, true);
                MaxNativeAdLoaderImpl.this.m49893a(c4471ie);
                return;
            }
            m49907a(maxNativeAdViewM49892a);
            MaxNativeAdLoaderImpl.this.m49898a(maxNativeAdViewM49892a, c4471ie, c4471ie.getNativeAd());
            C5030n c5030n6 = MaxNativeAdLoaderImpl.this.logger;
            if (C5030n.m52216a()) {
                MaxNativeAdLoaderImpl maxNativeAdLoaderImpl6 = MaxNativeAdLoaderImpl.this;
                maxNativeAdLoaderImpl6.logger.m52227a(maxNativeAdLoaderImpl6.tag, "MaxNativeAdListener.onNativeAdLoaded(nativeAdView=" + maxNativeAdViewM49892a + ", nativeAd=" + maxAd + "), listener=" + MaxNativeAdLoaderImpl.this.f56429f);
            }
            AbstractC4358fc.m47854a(MaxNativeAdLoaderImpl.this.f56429f, maxNativeAdViewM49892a, maxAd, true);
            MaxNativeAdLoaderImpl.this.m49893a(c4471ie);
            MaxNativeAdLoaderImpl.this.m49897a(maxNativeAdViewM49892a);
        }

        /* JADX INFO: renamed from: a */
        private void m49907a(MaxNativeAdView maxNativeAdView) {
            C4471ie c4471ieM49911b;
            C4641b adViewTracker = maxNativeAdView.getAdViewTracker();
            if (adViewTracker == null || (c4471ieM49911b = adViewTracker.m49911b()) == null) {
                return;
            }
            C5030n c5030n = MaxNativeAdLoaderImpl.this.logger;
            if (C5030n.m52216a()) {
                MaxNativeAdLoaderImpl maxNativeAdLoaderImpl = MaxNativeAdLoaderImpl.this;
                maxNativeAdLoaderImpl.logger.m52227a(maxNativeAdLoaderImpl.tag, "Destroying previous ad");
            }
            MaxNativeAdLoaderImpl.this.destroy(c4471ieM49911b);
        }

        @Override // com.applovin.mediation.MaxAdListener
        public void onAdClicked(MaxAd maxAd) {
            C5030n c5030n = MaxNativeAdLoaderImpl.this.logger;
            if (C5030n.m52216a()) {
                MaxNativeAdLoaderImpl maxNativeAdLoaderImpl = MaxNativeAdLoaderImpl.this;
                maxNativeAdLoaderImpl.logger.m52227a(maxNativeAdLoaderImpl.tag, "MaxNativeAdListener.onNativeAdClicked(nativeAd=" + maxAd + "), listener=" + MaxNativeAdLoaderImpl.this.f56429f);
            }
            AbstractC4358fc.m47853a(MaxNativeAdLoaderImpl.this.f56429f, maxAd, true);
        }

        @Override // com.applovin.mediation.MaxAdListener
        public void onAdDisplayFailed(MaxAd maxAd, MaxError maxError) {
        }

        @Override // com.applovin.mediation.MaxAdListener
        public void onAdDisplayed(MaxAd maxAd) {
        }

        @Override // com.applovin.mediation.MaxAdListener
        public void onAdHidden(MaxAd maxAd) {
        }

        @Override // com.applovin.mediation.MaxAdListener
        public void onAdLoadFailed(String str, MaxError maxError) {
            MaxNativeAdLoaderImpl.this.m49892a(((MaxErrorImpl) maxError).getLoadTag());
            C5030n c5030n = MaxNativeAdLoaderImpl.this.logger;
            if (C5030n.m52216a()) {
                MaxNativeAdLoaderImpl maxNativeAdLoaderImpl = MaxNativeAdLoaderImpl.this;
                maxNativeAdLoaderImpl.logger.m52227a(maxNativeAdLoaderImpl.tag, "MaxNativeAdListener.onNativeAdLoadFailed(adUnitId=" + str + ", error=" + maxError + "), listener=" + MaxNativeAdLoaderImpl.this.f56429f);
            }
            AbstractC4358fc.m47855a(MaxNativeAdLoaderImpl.this.f56429f, str, maxError, true);
        }

        @Override // com.applovin.mediation.MaxAdListener
        public void onAdLoaded(MaxAd maxAd) {
        }

        @Override // com.applovin.mediation.MaxAdRequestListener
        public void onAdRequestStarted(String str) {
        }

        @Override // com.applovin.mediation.MaxAdRevenueListener
        public void onAdRevenuePaid(MaxAd maxAd) {
            C5030n c5030n = MaxNativeAdLoaderImpl.this.logger;
            if (C5030n.m52216a()) {
                MaxNativeAdLoaderImpl maxNativeAdLoaderImpl = MaxNativeAdLoaderImpl.this;
                maxNativeAdLoaderImpl.logger.m52227a(maxNativeAdLoaderImpl.tag, "MaxAdRevenueListener.onAdRevenuePaid(ad=" + maxAd + "), listener=" + MaxNativeAdLoaderImpl.this.revenueListener);
            }
            AbstractC4358fc.m47850a(MaxNativeAdLoaderImpl.this.revenueListener, maxAd, true);
        }
    }

    public MaxNativeAdLoaderImpl(String str, C5018j c5018j) {
        super(str, MaxAdFormat.NATIVE, "MaxNativeAdLoader", c5018j);
        this.f56424a = new C4639c(this, null);
        this.f56427d = C4666d.b.PUBLISHER_INITIATED;
        this.f56428e = new Object();
        this.f56430g = new HashMap();
        this.f56431h = new HashSet();
        c5018j.m52065i().m53077a(this);
        if (C5030n.m52216a()) {
            this.logger.m52227a(this.tag, "Created new MaxNativeAdLoader (" + this + ")");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public MaxNativeAdView m49892a(String str) {
        MaxNativeAdView maxNativeAdView;
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        synchronized (this.f56428e) {
            maxNativeAdView = (MaxNativeAdView) this.f56430g.remove(str);
        }
        return maxNativeAdView;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public void m49893a(C4471ie c4471ie) {
        if (c4471ie.m48808q0().get()) {
            return;
        }
        this.sdk.m52056f().m51610a(c4471ie, this);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public void m49897a(MaxNativeAdView maxNativeAdView) {
        C4641b adViewTracker = maxNativeAdView.getAdViewTracker();
        if (adViewTracker != null) {
            if (AbstractC5340z3.m54351e()) {
                if (maxNativeAdView.isAttachedToWindow()) {
                    adViewTracker.m49912c();
                }
            } else if (maxNativeAdView.getParent() != null) {
                adViewTracker.m49912c();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public void m49898a(MaxNativeAdView maxNativeAdView, C4471ie c4471ie, MaxNativeAd maxNativeAd) {
        c4471ie.m48805a(maxNativeAdView);
        m49908a((AbstractC4360fe) c4471ie);
        RunnableC4638b runnableC4638b = new RunnableC4638b(maxNativeAdView, c4471ie, maxNativeAd);
        if (maxNativeAd.shouldPrepareViewForInteractionOnMainThread()) {
            AppLovinSdkUtils.runOnUiThread(runnableC4638b);
        } else {
            this.sdk.m52066i0().m52699a((AbstractRunnableC5321yl) new C4516jn(this.sdk, "renderMaxNativeAd", runnableC4638b), C5137tm.b.MEDIATION);
        }
    }

    /* JADX INFO: renamed from: a */
    private void m49899a(String str, MaxNativeAdView maxNativeAdView) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        synchronized (this.f56428e) {
            this.f56430g.put(str, maxNativeAdView);
        }
    }

    @Override // com.applovin.impl.mediation.ads.AbstractC4640a
    public void destroy() {
        this.f56429f = null;
        this.sdk.m52065i().m53078b(this);
        synchronized (this.f56428e) {
            this.f56430g.clear();
            this.f56431h.clear();
        }
        super.destroy();
    }

    public void destroy(MaxAd maxAd) {
        C4641b adViewTracker;
        if (!(maxAd instanceof C4471ie)) {
            if (C5030n.m52216a()) {
                this.logger.m52227a(this.tag, "Destroy failed on non-native ad(" + maxAd + ")");
                return;
            }
            return;
        }
        C4471ie c4471ie = (C4471ie) maxAd;
        if (c4471ie.m48812u0()) {
            if (C5030n.m52216a()) {
                this.logger.m52227a(this.tag, "Native ad (" + c4471ie + ") has already been destroyed");
                return;
            }
            return;
        }
        synchronized (this.f56428e) {
            this.f56431h.remove(c4471ie);
        }
        MaxNativeAdView maxNativeAdViewM48806o0 = c4471ie.m48806o0();
        if (maxNativeAdViewM48806o0 != null && (adViewTracker = maxNativeAdViewM48806o0.getAdViewTracker()) != null && maxAd.equals(adViewTracker.m49911b())) {
            maxNativeAdViewM48806o0.recycle();
        }
        MaxNativeAd nativeAd = c4471ie.getNativeAd();
        if (nativeAd != null && nativeAd.getAdViewTracker() != null) {
            nativeAd.getAdViewTracker().m49910a();
        }
        this.sdk.m52056f().m51608a(c4471ie);
        this.sdk.m52011P().destroyAd(c4471ie);
        this.sdk.m52004J().m49937c(this.adUnitId, c4471ie.m47977M());
    }

    public String getPlacement() {
        return this.f56425b;
    }

    public void handleNativeAdViewRendered(MaxAd maxAd) {
        MaxNativeAd nativeAd = ((C4471ie) maxAd).getNativeAd();
        if (nativeAd == null) {
            if (C5030n.m52216a()) {
                this.logger.m52230b(this.tag, "Failed to handle native ad rendered. Could not retrieve MaxNativeAd. The ad may have already been destroyed.");
                return;
            }
            return;
        }
        C4641b adViewTracker = nativeAd.getAdViewTracker();
        if (adViewTracker != null) {
            adViewTracker.m49912c();
        } else if (C5030n.m52216a()) {
            this.logger.m52230b(this.tag, "Failed to handle native ad rendered. Could not retrieve tracker. Ad might not have been registered via MaxNativeAdLoader.a(...).");
        }
    }

    public void loadAd(@Nullable MaxNativeAdView maxNativeAdView) {
    }

    @Override // com.applovin.impl.sdk.C4958a.a
    public void onAdExpired(InterfaceC4465i8 interfaceC4465i8) {
        if (C5030n.m52216a()) {
            this.logger.m52227a(this.tag, "Ad expired for ad unit id " + getAdUnitId());
        }
        if (C5030n.m52216a()) {
            this.logger.m52227a(this.tag, "MaxNativeAdListener.onNativeAdExpired(nativeAd=" + interfaceC4465i8 + "), listener=" + this.f56429f);
        }
        AbstractC4358fc.m47886b(this.f56429f, (MaxAd) interfaceC4465i8, true);
    }

    @Override // com.applovin.impl.C5188v.b
    public void onCreativeIdGenerated(String str, String str2) {
        C4471ie c4471ie;
        Iterator it = this.f56431h.iterator();
        do {
            if (!it.hasNext()) {
                c4471ie = null;
                break;
            }
            c4471ie = (C4471ie) it.next();
        } while (!c4471ie.m47982R().equalsIgnoreCase(str));
        if (c4471ie != null) {
            c4471ie.m48002h(str2);
            AbstractC4358fc.m47885b(this.adReviewListener, str2, c4471ie);
            synchronized (this.f56428e) {
                this.f56431h.remove(c4471ie);
            }
        }
    }

    public void registerClickableViews(List<View> list, ViewGroup viewGroup, MaxAd maxAd) {
        C4471ie c4471ie = (C4471ie) maxAd;
        MaxNativeAd nativeAd = c4471ie.getNativeAd();
        if (nativeAd == null) {
            if (C5030n.m52216a()) {
                this.logger.m52230b(this.tag, "Failed to register native ad. Could not retrieve MaxNativeAd. The ad may have already been destroyed.");
                return;
            }
            return;
        }
        c4471ie.m48804a(viewGroup);
        this.sdk.m52089v().m53704d(c4471ie);
        m49908a((AbstractC4360fe) c4471ie);
        nativeAd.setClickableViews(list);
        nativeAd.setAdViewTracker(new C4641b(c4471ie, viewGroup, this.f56424a, this.sdk));
        RunnableC4637a runnableC4637a = new RunnableC4637a(nativeAd, list, viewGroup);
        if (nativeAd.shouldPrepareViewForInteractionOnMainThread()) {
            AppLovinSdkUtils.runOnUiThread(runnableC4637a);
        } else {
            this.sdk.m52066i0().m52699a((AbstractRunnableC5321yl) new C4516jn(this.sdk, "renderMaxNativeAd", runnableC4637a), C5137tm.b.MEDIATION);
        }
    }

    public boolean render(MaxNativeAdView maxNativeAdView, MaxAd maxAd) {
        if (!(maxAd instanceof C4471ie)) {
            C5030n.m52223h(this.tag, "Failed to render native ad. `ad` needs to be of type `MediatedNativeAd` to render.");
            return false;
        }
        if (maxNativeAdView == null) {
            C5030n.m52223h(this.tag, "Failed to render native ad. `adView` to render cannot be null.");
            return false;
        }
        C4471ie c4471ie = (C4471ie) maxAd;
        MaxNativeAd nativeAd = c4471ie.getNativeAd();
        if (nativeAd == null) {
            if (C5030n.m52216a()) {
                this.logger.m52230b(this.tag, "Failed to render native ad. Could not retrieve MaxNativeAd. The ad may have already been destroyed.");
            }
            return false;
        }
        if (nativeAd.isExpired() && !((Boolean) this.sdk.m52027a(AbstractC5166ue.f59612i7)).booleanValue()) {
            C5030n.m52223h(this.tag, "Cancelled rendering for expired native ad. Check if an ad is expired before displaying using `MaxAd.getNativeAd().isExpired()`");
            return false;
        }
        m49898a(maxNativeAdView, c4471ie, nativeAd);
        m49897a(maxNativeAdView);
        return true;
    }

    public void setCustomData(String str) {
        AbstractC5325yp.m54252b(str, this.tag);
        this.f56426c = str;
    }

    @Override // com.applovin.impl.mediation.ads.AbstractC4640a
    public void setLocalExtraParameter(String str, Object obj) {
        super.setLocalExtraParameter(str, obj);
        if (KEY_EXTRA_PARAMETER_AD_REQUEST_TYPE.equalsIgnoreCase(str) && (obj instanceof C4666d.b)) {
            this.f56427d = (C4666d.b) obj;
        }
    }

    public void setNativeAdListener(MaxNativeAdListener maxNativeAdListener) {
        if (C5030n.m52216a()) {
            this.logger.m52227a(this.tag, "Setting native ad listener: " + maxNativeAdListener);
        }
        this.f56429f = maxNativeAdListener;
    }

    public void setPlacement(String str) {
        this.f56425b = str;
    }

    @NonNull
    public String toString() {
        return "MaxNativeAdLoader{adUnitId='" + this.adUnitId + "', nativeAdListener=" + this.f56429f + ", revenueListener=" + this.revenueListener + '}';
    }
}
