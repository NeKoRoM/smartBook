package com.applovin.impl.mediation.ads;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.RelativeLayout;
import com.applovin.impl.AbstractC4309e0;
import com.applovin.impl.AbstractC4358fc;
import com.applovin.impl.AbstractC4360fe;
import com.applovin.impl.AbstractC5166ue;
import com.applovin.impl.AbstractC5325yp;
import com.applovin.impl.AbstractC5340z3;
import com.applovin.impl.AbstractC5363zq;
import com.applovin.impl.AbstractRunnableC5321yl;
import com.applovin.impl.C4187ar;
import com.applovin.impl.C4224br;
import com.applovin.impl.C4397ge;
import com.applovin.impl.C4516jn;
import com.applovin.impl.C4540ka;
import com.applovin.impl.C5137tm;
import com.applovin.impl.C5188v;
import com.applovin.impl.mediation.C4666d;
import com.applovin.impl.mediation.MaxErrorImpl;
import com.applovin.impl.sdk.C5006f;
import com.applovin.impl.sdk.C5018j;
import com.applovin.impl.sdk.C5030n;
import com.applovin.impl.sdk.utils.CollectionUtils;
import com.applovin.impl.sdk.utils.StringUtils;
import com.applovin.mediation.MaxAd;
import com.applovin.mediation.MaxAdFormat;
import com.applovin.mediation.MaxAdListener;
import com.applovin.mediation.MaxAdRevenueListener;
import com.applovin.mediation.MaxAdViewAdListener;
import com.applovin.mediation.MaxError;
import com.applovin.mediation.ads.MaxAdView;
import com.applovin.sdk.AppLovinSdkUtils;
import java.util.Locale;
import java.util.Map;
import java.util.UUID;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: classes4.dex */
public class MaxAdViewImpl extends AbstractC4640a implements C5006f.a, C4224br.a, C5188v.b {

    /* JADX INFO: renamed from: A */
    private boolean f56366A;

    /* JADX INFO: renamed from: a */
    private final Context f56367a;

    /* JADX INFO: renamed from: b */
    private final MaxAdView f56368b;

    /* JADX INFO: renamed from: c */
    private final String f56369c;

    /* JADX INFO: renamed from: d */
    private final View f56370d;

    /* JADX INFO: renamed from: e */
    private long f56371e;

    /* JADX INFO: renamed from: f */
    private C4397ge f56372f;

    /* JADX INFO: renamed from: g */
    private String f56373g;

    /* JADX INFO: renamed from: h */
    private String f56374h;

    /* JADX INFO: renamed from: i */
    private final C4629b f56375i;

    /* JADX INFO: renamed from: j */
    private final C4631d f56376j;

    /* JADX INFO: renamed from: k */
    private final C5006f f56377k;

    /* JADX INFO: renamed from: l */
    private final C4187ar f56378l;

    /* JADX INFO: renamed from: m */
    private final C4224br f56379m;

    /* JADX INFO: renamed from: n */
    private final Object f56380n;

    /* JADX INFO: renamed from: o */
    private final Object f56381o;

    /* JADX INFO: renamed from: p */
    private C4397ge f56382p;

    /* JADX INFO: renamed from: q */
    private boolean f56383q;

    /* JADX INFO: renamed from: r */
    private boolean f56384r;

    /* JADX INFO: renamed from: s */
    private final AtomicBoolean f56385s;

    /* JADX INFO: renamed from: t */
    private boolean f56386t;

    /* JADX INFO: renamed from: u */
    private boolean f56387u;

    /* JADX INFO: renamed from: v */
    private boolean f56388v;

    /* JADX INFO: renamed from: w */
    private boolean f56389w;

    /* JADX INFO: renamed from: x */
    private boolean f56390x;

    /* JADX INFO: renamed from: y */
    private boolean f56391y;

    /* JADX INFO: renamed from: z */
    private boolean f56392z;

    /* JADX INFO: renamed from: com.applovin.impl.mediation.ads.MaxAdViewImpl$b */
    /* JADX INFO: loaded from: classes3.dex */
    private class C4629b extends AbstractC4630c {
        private C4629b() {
            super();
        }

        @Override // com.applovin.mediation.MaxAdListener
        public void onAdLoadFailed(String str, MaxError maxError) {
            C5030n c5030n = MaxAdViewImpl.this.logger;
            if (C5030n.m52216a()) {
                MaxAdViewImpl maxAdViewImpl = MaxAdViewImpl.this;
                maxAdViewImpl.logger.m52227a(maxAdViewImpl.tag, "MaxAdListener.onAdLoadFailed(adUnitId=" + str + ", error=" + maxError + "), listener=" + MaxAdViewImpl.this.adListener);
            }
            AbstractC4358fc.m47846a(MaxAdViewImpl.this.adListener, str, maxError, true);
            MaxAdViewImpl.this.m49815a(maxError);
        }

        @Override // com.applovin.mediation.MaxAdListener
        public void onAdLoaded(MaxAd maxAd) {
        }
    }

    /* JADX INFO: renamed from: com.applovin.impl.mediation.ads.MaxAdViewImpl$c */
    /* JADX INFO: loaded from: classes6.dex */
    private abstract class AbstractC4630c implements MaxAdListener, MaxAdViewAdListener, MaxAdRevenueListener, AbstractC4640a.a {

        /* JADX INFO: renamed from: a */
        private boolean f56394a;

        private AbstractC4630c() {
        }

        @Override // com.applovin.mediation.MaxAdListener
        public void onAdClicked(MaxAd maxAd) {
            if (maxAd.equals(MaxAdViewImpl.this.f56382p)) {
                C5030n c5030n = MaxAdViewImpl.this.logger;
                if (C5030n.m52216a()) {
                    MaxAdViewImpl maxAdViewImpl = MaxAdViewImpl.this;
                    maxAdViewImpl.logger.m52227a(maxAdViewImpl.tag, "MaxAdListener.onAdClicked(ad=" + maxAd + "), listener=" + MaxAdViewImpl.this.adListener);
                }
                AbstractC4358fc.m47844a(MaxAdViewImpl.this.adListener, maxAd, true);
            }
        }

        @Override // com.applovin.mediation.MaxAdViewAdListener
        public void onAdCollapsed(MaxAd maxAd) {
            if (maxAd.equals(MaxAdViewImpl.this.f56382p)) {
                if ((MaxAdViewImpl.this.f56382p.m48269t0() || MaxAdViewImpl.this.f56391y) && this.f56394a) {
                    this.f56394a = false;
                    MaxAdViewImpl.this.startAutoRefresh();
                }
                C5030n c5030n = MaxAdViewImpl.this.logger;
                if (C5030n.m52216a()) {
                    MaxAdViewImpl maxAdViewImpl = MaxAdViewImpl.this;
                    maxAdViewImpl.logger.m52227a(maxAdViewImpl.tag, "MaxAdViewAdListener.onAdCollapsed(ad=" + maxAd + "), listener=" + MaxAdViewImpl.this.adListener);
                }
                AbstractC4358fc.m47884b(MaxAdViewImpl.this.adListener, maxAd, true);
            }
        }

        @Override // com.applovin.mediation.MaxAdListener
        public void onAdDisplayFailed(MaxAd maxAd, MaxError maxError) {
            if (maxAd.equals(MaxAdViewImpl.this.f56382p)) {
                C5030n c5030n = MaxAdViewImpl.this.logger;
                if (C5030n.m52216a()) {
                    MaxAdViewImpl maxAdViewImpl = MaxAdViewImpl.this;
                    maxAdViewImpl.logger.m52227a(maxAdViewImpl.tag, "MaxAdListener.onAdDisplayFailed(ad=" + maxAd + ", error=" + maxError + "), listener=" + MaxAdViewImpl.this.adListener);
                }
                AbstractC4358fc.m47841a(MaxAdViewImpl.this.adListener, maxAd, maxError, true);
            }
        }

        @Override // com.applovin.mediation.MaxAdListener
        public void onAdDisplayed(MaxAd maxAd) {
            if (maxAd.equals(MaxAdViewImpl.this.f56382p)) {
                C5030n c5030n = MaxAdViewImpl.this.logger;
                if (C5030n.m52216a()) {
                    MaxAdViewImpl maxAdViewImpl = MaxAdViewImpl.this;
                    maxAdViewImpl.logger.m52227a(maxAdViewImpl.tag, "MaxAdListener.onAdDisplayed(ad=" + maxAd + "), listener=" + MaxAdViewImpl.this.adListener);
                }
                AbstractC4358fc.m47905c(MaxAdViewImpl.this.adListener, maxAd, true);
            }
        }

        @Override // com.applovin.mediation.MaxAdViewAdListener
        public void onAdExpanded(MaxAd maxAd) {
            if (maxAd.equals(MaxAdViewImpl.this.f56382p)) {
                if ((MaxAdViewImpl.this.f56382p.m48269t0() || MaxAdViewImpl.this.f56391y) && !MaxAdViewImpl.this.f56377k.m51885g()) {
                    this.f56394a = true;
                    MaxAdViewImpl.this.stopAutoRefresh();
                }
                C5030n c5030n = MaxAdViewImpl.this.logger;
                if (C5030n.m52216a()) {
                    MaxAdViewImpl maxAdViewImpl = MaxAdViewImpl.this;
                    maxAdViewImpl.logger.m52227a(maxAdViewImpl.tag, "MaxAdViewAdListener.onAdExpanded(ad=" + maxAd + "), listener=" + MaxAdViewImpl.this.adListener);
                }
                AbstractC4358fc.m47914d(MaxAdViewImpl.this.adListener, maxAd, true);
            }
        }

        @Override // com.applovin.mediation.MaxAdListener
        public void onAdHidden(MaxAd maxAd) {
            if (maxAd.equals(MaxAdViewImpl.this.f56382p)) {
                C5030n c5030n = MaxAdViewImpl.this.logger;
                if (C5030n.m52216a()) {
                    MaxAdViewImpl maxAdViewImpl = MaxAdViewImpl.this;
                    maxAdViewImpl.logger.m52227a(maxAdViewImpl.tag, "MaxAdListener.onAdHidden(ad=" + maxAd + "), listener=" + MaxAdViewImpl.this.adListener);
                }
                AbstractC4358fc.m47922e(MaxAdViewImpl.this.adListener, maxAd, true);
            }
        }

        @Override // com.applovin.mediation.MaxAdRequestListener
        public void onAdRequestStarted(String str) {
            C5030n c5030n = MaxAdViewImpl.this.logger;
            if (C5030n.m52216a()) {
                MaxAdViewImpl maxAdViewImpl = MaxAdViewImpl.this;
                maxAdViewImpl.logger.m52227a(maxAdViewImpl.tag, "MaxAdRequestListener.onAdRequestStarted(adUnitId=" + str + "), listener=" + MaxAdViewImpl.this.requestListener);
            }
            AbstractC4358fc.m47848a(MaxAdViewImpl.this.requestListener, str, true);
        }

        @Override // com.applovin.mediation.MaxAdRevenueListener
        public void onAdRevenuePaid(MaxAd maxAd) {
            C5030n c5030n = MaxAdViewImpl.this.logger;
            if (C5030n.m52216a()) {
                MaxAdViewImpl maxAdViewImpl = MaxAdViewImpl.this;
                maxAdViewImpl.logger.m52227a(maxAdViewImpl.tag, "MaxAdRevenueListener.onAdRevenuePaid(ad=" + maxAd + "), listener=" + MaxAdViewImpl.this.revenueListener);
            }
            AbstractC4358fc.m47850a(MaxAdViewImpl.this.revenueListener, maxAd, true);
        }
    }

    /* JADX INFO: renamed from: com.applovin.impl.mediation.ads.MaxAdViewImpl$d */
    /* JADX INFO: loaded from: classes11.dex */
    private class C4631d extends AbstractC4630c {
        private C4631d() {
            super();
        }

        @Override // com.applovin.mediation.MaxAdListener
        public void onAdLoadFailed(String str, MaxError maxError) {
            C5030n c5030n = MaxAdViewImpl.this.logger;
            if (C5030n.m52216a()) {
                MaxAdViewImpl maxAdViewImpl = MaxAdViewImpl.this;
                maxAdViewImpl.logger.m52227a(maxAdViewImpl.tag, "Failed to precache ad for refresh with error code: " + maxError.getCode());
            }
            MaxAdViewImpl.this.m49815a(maxError);
        }

        @Override // com.applovin.mediation.MaxAdListener
        public void onAdLoaded(MaxAd maxAd) {
        }
    }

    public MaxAdViewImpl(String str, MaxAdFormat maxAdFormat, MaxAdView maxAdView, View view, C5018j c5018j, Context context) {
        super(str, maxAdFormat, "MaxAdView", c5018j);
        this.f56369c = UUID.randomUUID().toString().toLowerCase(Locale.US);
        this.f56371e = Long.MAX_VALUE;
        this.f56380n = new Object();
        this.f56381o = new Object();
        this.f56382p = null;
        this.f56385s = new AtomicBoolean();
        this.f56387u = false;
        if (context == null) {
            throw new IllegalArgumentException("No context specified");
        }
        this.f56367a = context.getApplicationContext();
        this.f56368b = maxAdView;
        this.f56370d = view;
        this.f56375i = new C4629b();
        this.f56376j = new C4631d();
        this.f56377k = new C5006f(c5018j, this);
        this.f56378l = new C4187ar(maxAdView, c5018j);
        this.f56379m = new C4224br(maxAdView, c5018j, this);
        c5018j.m52065i().m53077a(this);
        if (C5030n.m52216a()) {
            this.logger.m52227a(this.tag, "Created new MaxAdView (" + this + ")");
        }
    }

    /* JADX INFO: renamed from: a */
    private void m49805a(long j3) {
        if (!AbstractC5325yp.m54234a(j3, ((Long) this.sdk.m52027a(AbstractC5166ue.f59605b7)).longValue()) || this.f56392z) {
            if (C5030n.m52216a()) {
                this.logger.m52227a(this.tag, "No undesired viewability flags matched or forcing precache - scheduling viewability");
            }
            this.f56383q = false;
            m49830d();
            return;
        }
        if (C5030n.m52216a()) {
            this.logger.m52227a(this.tag, "Undesired flags matched - current: " + Long.toBinaryString(j3) + ", undesired: " + Long.toBinaryString(j3));
        }
        if (C5030n.m52216a()) {
            this.logger.m52227a(this.tag, "Waiting for refresh timer to manually fire request");
        }
        this.f56383q = true;
    }

    /* JADX INFO: renamed from: a */
    private void m49806a(View view, C4397ge c4397ge) {
        int iM48267r0 = c4397ge.m48267r0();
        int iM48265p0 = c4397ge.m48265p0();
        int iDpToPx = iM48267r0 == -1 ? -1 : AppLovinSdkUtils.dpToPx(view.getContext(), iM48267r0);
        int iDpToPx2 = iM48265p0 != -1 ? AppLovinSdkUtils.dpToPx(view.getContext(), iM48265p0) : -1;
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        if (layoutParams == null) {
            layoutParams = new RelativeLayout.LayoutParams(iDpToPx, iDpToPx2);
        } else {
            layoutParams.width = iDpToPx;
            layoutParams.height = iDpToPx2;
        }
        if (layoutParams instanceof RelativeLayout.LayoutParams) {
            if (C5030n.m52216a()) {
                this.logger.m52227a(this.tag, "Pinning ad view to MAX ad view with width: " + iDpToPx + " and height: " + iDpToPx2 + ".");
            }
            RelativeLayout.LayoutParams layoutParams2 = (RelativeLayout.LayoutParams) layoutParams;
            for (int i3 : AbstractC5363zq.m54541a(this.f56368b.getGravity(), 10, 14)) {
                layoutParams2.addRule(i3);
            }
        }
        view.setLayoutParams(layoutParams);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public /* synthetic */ void m49807a(C4397ge c4397ge) {
        long jM46316a = this.f56378l.m46316a(c4397ge);
        if (!c4397ge.m49744m0()) {
            m49808a(c4397ge, jM46316a);
        }
        m49805a(jM46316a);
    }

    /* JADX INFO: renamed from: a */
    private void m49808a(C4397ge c4397ge, long j3) {
        if (C5030n.m52216a()) {
            this.logger.m52227a(this.tag, "Scheduling viewability impression for ad...");
        }
        this.sdk.m52011P().processViewabilityAdImpressionPostback(c4397ge, j3, this.f56375i);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public /* synthetic */ void m49812a(AbstractC4640a.a aVar, C4666d.b bVar) {
        C4397ge c4397ge = this.f56382p;
        if (c4397ge != null) {
            long jM46316a = this.f56378l.m46316a(c4397ge);
            this.extraParameters.put("visible_ad_ad_unit_id", this.f56382p.getAdUnitId());
            this.extraParameters.put("viewability_flags", Long.valueOf(jM46316a));
        } else {
            this.extraParameters.remove("visible_ad_ad_unit_id");
            this.extraParameters.remove("viewability_flags");
        }
        int iPxToDp = AppLovinSdkUtils.pxToDp(this.f56368b.getContext(), this.f56368b.getWidth());
        int iPxToDp2 = AppLovinSdkUtils.pxToDp(this.f56368b.getContext(), this.f56368b.getHeight());
        this.extraParameters.put("viewport_width", Integer.valueOf(iPxToDp));
        this.extraParameters.put("viewport_height", Integer.valueOf(iPxToDp2));
        this.extraParameters.put("auto_refresh_stopped", Boolean.valueOf(this.f56377k.m51885g() || this.f56384r));
        this.extraParameters.put("auto_retries_disabled", Boolean.valueOf(this.f56389w));
        if (C5030n.m52216a()) {
            this.logger.m52227a(this.tag, "Loading " + this.adFormat.getLabel().toLowerCase(Locale.ENGLISH) + " ad for '" + this.adUnitId + "' and notifying " + aVar + "...");
        }
        this.sdk.m52011P().loadAd(this.adUnitId, this.f56369c, this.adFormat, bVar, this.localExtraParameters, this.extraParameters, this.f56367a, aVar);
    }

    /* JADX INFO: renamed from: a */
    private void m49813a(final C4666d.b bVar, final AbstractC4640a.a aVar) {
        if (!m49817a()) {
            AppLovinSdkUtils.runOnUiThread(true, new Runnable() { // from class: com.applovin.impl.mediation.ads.d
                @Override // java.lang.Runnable
                public final void run() {
                    this.f56448b.m49812a(aVar, bVar);
                }
            });
            return;
        }
        boolean zM54263c = AbstractC5325yp.m54263c(this.sdk);
        this.sdk.m51997D().m49510a(C4540ka.f55754V, "attemptingToLoadDestroyedAdView", (Map) CollectionUtils.hashMap("details", "debug=" + zM54263c));
        if (!zM54263c) {
            C5030n.m52223h(this.tag, "Failed to load new ad - this instance is already destroyed");
            return;
        }
        throw new IllegalStateException("Failed to load new ad - this instance is already destroyed for ad unit ID: " + this.adUnitId);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public void m49814a(MaxAd maxAd) {
        this.f56386t = false;
        if (!this.f56385s.compareAndSet(true, false)) {
            if (C5030n.m52216a()) {
                this.logger.m52227a(this.tag, "Saving precache ad...");
            }
            C4397ge c4397ge = (C4397ge) maxAd;
            this.f56372f = c4397ge;
            c4397ge.m50527g(this.f56373g);
            this.f56372f.m50525f(this.f56374h);
            return;
        }
        if (C5030n.m52216a()) {
            this.logger.m52227a(this.tag, "Rendering precache request ad: " + maxAd.getAdUnitId() + "...");
        }
        this.f56375i.onAdLoaded(maxAd);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public void m49815a(MaxError maxError) {
        if (m49817a()) {
            if (C5030n.m52216a()) {
                this.logger.m52227a(this.tag, "Ad load failure with ad unit ID '" + this.adUnitId + "' occured after MaxAdView was destroyed.");
                return;
            }
            return;
        }
        if (this.sdk.m52049c(AbstractC5166ue.f59594Q6).contains(String.valueOf(maxError.getCode()))) {
            this.sdk.m52003I();
            if (C5030n.m52216a()) {
                this.sdk.m52003I().m52227a(this.tag, "Ignoring banner ad refresh for error code " + maxError.getCode());
                return;
            }
            return;
        }
        if (!this.f56384r && !this.f56377k.m51885g()) {
            this.f56383q = true;
            this.f56386t = false;
            long jLongValue = ((Long) this.sdk.m52027a(AbstractC5166ue.f59593P6)).longValue();
            if (jLongValue >= 0) {
                this.sdk.m52003I();
                if (C5030n.m52216a()) {
                    this.sdk.m52003I().m52227a(this.tag, "Scheduling failed banner ad refresh " + jLongValue + " milliseconds from now for '" + this.adUnitId + "'...");
                }
                this.f56377k.m51881a(jLongValue);
                return;
            }
            return;
        }
        if (this.f56386t) {
            if (C5030n.m52216a()) {
                this.logger.m52227a(this.tag, "Refresh precache failed when auto-refresh is stopped");
            }
            this.f56386t = false;
        }
        if (this.f56385s.get()) {
            if (C5030n.m52216a()) {
                this.logger.m52227a(this.tag, "Refresh precache failed - MaxAdListener.onAdLoadFailed(adUnitId=" + this.adUnitId + ", error=" + maxError + "), listener=" + this.adListener);
            }
            AbstractC4358fc.m47846a(this.adListener, this.adUnitId, maxError, true);
        }
    }

    /* JADX INFO: renamed from: a */
    private void m49816a(String str, String str2) {
        if ("allow_pause_auto_refresh_immediately".equalsIgnoreCase(str)) {
            if (C5030n.m52216a()) {
                this.logger.m52227a(this.tag, "Updated allow immediate auto-refresh pause and ad load to: " + str2);
            }
            this.f56388v = Boolean.parseBoolean(str2);
            return;
        }
        if ("disable_auto_retries".equalsIgnoreCase(str)) {
            if (C5030n.m52216a()) {
                this.logger.m52227a(this.tag, "Updated disable auto-retries to: " + str2);
            }
            this.f56389w = Boolean.parseBoolean(str2);
            return;
        }
        if ("disable_precache".equalsIgnoreCase(str)) {
            if (C5030n.m52216a()) {
                this.logger.m52227a(this.tag, "Updated precached disabled to: " + str2);
            }
            this.f56390x = Boolean.parseBoolean(str2);
            return;
        }
        if ("should_stop_auto_refresh_on_ad_expand".equals(str)) {
            if (C5030n.m52216a()) {
                this.logger.m52227a(this.tag, "Updated should stop auto-refresh on ad expand to: " + str2);
            }
            this.f56391y = Boolean.parseBoolean(str2);
            return;
        }
        if ("force_precache".equals(str)) {
            if (C5030n.m52216a()) {
                this.logger.m52227a(this.tag, "Updated force precache to: " + str2);
            }
            this.f56392z = Boolean.parseBoolean(str2);
            return;
        }
        if ("adaptive_banner".equalsIgnoreCase(str)) {
            if (C5030n.m52216a()) {
                this.logger.m52227a(this.tag, "Updated is adaptive banner to: " + str2);
            }
            this.f56366A = Boolean.parseBoolean(str2);
            setLocalExtraParameter(str, str2);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public boolean m49817a() {
        boolean z2;
        synchronized (this.f56380n) {
            z2 = this.f56387u;
        }
        return z2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: b */
    public /* synthetic */ void m49820b(final C4397ge c4397ge) {
        View viewM48009y = c4397ge.m48009y();
        String str = viewM48009y == null ? "MaxAdView does not have a loaded ad view" : null;
        MaxAdView maxAdView = this.f56368b;
        if (maxAdView == null) {
            str = "MaxAdView does not have a parent view";
        }
        if (str != null) {
            if (C5030n.m52216a()) {
                this.logger.m52230b(this.tag, str);
            }
            MaxErrorImpl maxErrorImpl = new MaxErrorImpl(-1, str);
            if (C5030n.m52216a()) {
                this.logger.m52227a(this.tag, "MaxAdListener.onAdDisplayFailed(ad=" + c4397ge + ", error=" + maxErrorImpl + "), listener=" + this.adListener);
            }
            AbstractC4358fc.m47841a(this.adListener, (MaxAd) c4397ge, (MaxError) maxErrorImpl, true);
            this.sdk.m52011P().processAdDisplayErrorPostbackForUserError(maxErrorImpl, c4397ge);
            return;
        }
        m49838g();
        m49908a((AbstractC4360fe) c4397ge);
        if (c4397ge.m49744m0()) {
            this.f56379m.m46736a(c4397ge);
        }
        maxAdView.setDescendantFocusability(393216);
        if (c4397ge.m48264o0() != Long.MAX_VALUE) {
            this.f56370d.setBackgroundColor((int) c4397ge.m48264o0());
        } else {
            long j3 = this.f56371e;
            if (j3 != Long.MAX_VALUE) {
                this.f56370d.setBackgroundColor((int) j3);
            } else {
                this.f56370d.setBackgroundColor(0);
            }
        }
        maxAdView.addView(viewM48009y);
        m49806a(viewM48009y, c4397ge);
        this.sdk.m52089v().m53704d(c4397ge);
        m49826c(c4397ge);
        synchronized (this.f56380n) {
            this.f56382p = c4397ge;
        }
        if (C5030n.m52216a()) {
            this.logger.m52227a(this.tag, "Scheduling impression for ad manually...");
        }
        this.sdk.m52011P().processRawAdImpression(c4397ge, this.f56375i);
        if (StringUtils.isValidString(this.f56382p.getAdReviewCreativeId())) {
            AbstractC4358fc.m47852a(this.adReviewListener, this.f56382p.getAdReviewCreativeId(), (MaxAd) this.f56382p, true);
        }
        AppLovinSdkUtils.runOnUiThreadDelayed(new Runnable() { // from class: com.applovin.impl.mediation.ads.c
            @Override // java.lang.Runnable
            public final void run() {
                this.f56446b.m49807a(c4397ge);
            }
        }, c4397ge.m48266q0());
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: b */
    public void m49823b(MaxAd maxAd) {
        boolean zCompareAndSet;
        this.f56386t = false;
        synchronized (this.f56381o) {
            try {
                zCompareAndSet = this.f56385s.compareAndSet(true, false);
                if (!zCompareAndSet) {
                    if (C5030n.m52216a()) {
                        this.logger.m52227a(this.tag, "Saving precache ad...");
                    }
                    C4397ge c4397ge = (C4397ge) maxAd;
                    this.f56372f = c4397ge;
                    c4397ge.m50527g(this.f56373g);
                    this.f56372f.m50525f(this.f56374h);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        if (zCompareAndSet) {
            if (C5030n.m52216a()) {
                this.logger.m52227a(this.tag, "Rendering precache request ad: " + maxAd.getAdUnitId() + "...");
            }
            this.f56375i.onAdLoaded(maxAd);
        }
    }

    /* JADX INFO: renamed from: b */
    private boolean m49824b() {
        if (this.f56390x) {
            return false;
        }
        return ((Boolean) this.sdk.m52027a(AbstractC5166ue.f59606c7)).booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: c */
    public /* synthetic */ void m49825c() {
        if (C5030n.m52216a()) {
            this.logger.m52227a(this.tag, "Loading ad for precache request...");
        }
        m49813a(C4666d.b.SEQUENTIAL_OR_PRECACHE, this.f56376j);
    }

    /* JADX INFO: renamed from: c */
    private void m49826c(C4397ge c4397ge) {
        int height = this.f56368b.getHeight();
        int width = this.f56368b.getWidth();
        if (height > 0 || width > 0) {
            int iPxToDp = AppLovinSdkUtils.pxToDp(this.f56367a, height);
            int iPxToDp2 = AppLovinSdkUtils.pxToDp(this.f56367a, width);
            MaxAdFormat format = c4397ge.getFormat();
            int height2 = (this.f56366A ? format.getAdaptiveSize(iPxToDp2, this.f56368b.getContext()) : format.getSize()).getHeight();
            int iMin = Math.min(format.getSize().getWidth(), AbstractC5340z3.m54346b(this.f56367a).x);
            if (iPxToDp < height2 || iPxToDp2 < iMin) {
                StringBuilder sb = new StringBuilder();
                sb.append("\n**************************************************\n`MaxAdView` size ");
                sb.append(iPxToDp2);
                sb.append("x");
                sb.append(iPxToDp);
                sb.append(" dp smaller than required ");
                sb.append(this.f56366A ? "adaptive " : "");
                sb.append("size: ");
                sb.append(iMin);
                sb.append("x");
                sb.append(height2);
                sb.append(" dp\nSome mediated networks (e.g. Google Ad Manager) may not render correctly\n**************************************************\n");
                String string = sb.toString();
                if (C5030n.m52216a()) {
                    this.logger.m52230b("AppLovinSdk", string);
                }
            }
        }
    }

    /* JADX INFO: renamed from: d */
    private void m49830d() {
        if (m49824b()) {
            if (C5030n.m52216a()) {
                this.logger.m52227a(this.tag, "Scheduling refresh precache request now");
            }
            this.f56386t = true;
            this.sdk.m52066i0().m52699a((AbstractRunnableC5321yl) new C4516jn(this.sdk, "loadMaxAdForPrecacheRequest", new Runnable() { // from class: com.applovin.impl.mediation.ads.f
                @Override // java.lang.Runnable
                public final void run() {
                    this.f56453b.m49825c();
                }
            }), C5137tm.b.MEDIATION);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: d */
    public void m49831d(final C4397ge c4397ge) {
        AppLovinSdkUtils.runOnUiThread(new Runnable() { // from class: com.applovin.impl.mediation.ads.e
            @Override // java.lang.Runnable
            public final void run() {
                this.f56451b.m49820b(c4397ge);
            }
        });
    }

    /* JADX INFO: renamed from: e */
    private void m49833e() {
        this.f56385s.set(false);
        if (this.f56372f != null) {
            m49839h();
            return;
        }
        if (!m49824b()) {
            if (C5030n.m52216a()) {
                this.logger.m52227a(this.tag, "Refreshing ad from network...");
            }
            loadAd(C4666d.b.REFRESH);
        } else if (this.f56383q) {
            if (C5030n.m52216a()) {
                this.logger.m52227a(this.tag, "Refreshing ad from network due to viewability requirements not met for refresh request...");
            }
            loadAd(C4666d.b.REFRESH);
        } else {
            if (C5030n.m52216a()) {
                this.logger.m52230b(this.tag, "Ignoring attempt to refresh ad - either still waiting for precache or did not attempt request due to visibility requirement not met");
            }
            this.f56385s.set(true);
        }
    }

    /* JADX INFO: renamed from: f */
    private void m49836f() {
        boolean z2;
        boolean z3;
        synchronized (this.f56381o) {
            try {
                z2 = false;
                this.f56385s.set(false);
                z3 = this.f56372f != null;
                if (!z3) {
                    if (m49824b()) {
                        if (!this.f56383q) {
                            if (C5030n.m52216a()) {
                                this.logger.m52230b(this.tag, "Ignoring attempt to refresh ad - either still waiting for precache or did not attempt request due to visibility requirement not met");
                            }
                            this.f56385s.set(true);
                        } else if (C5030n.m52216a()) {
                            this.logger.m52227a(this.tag, "Refreshing ad from network due to viewability requirements not met for refresh request...");
                        }
                    } else if (C5030n.m52216a()) {
                        this.logger.m52227a(this.tag, "Refreshing ad from network...");
                    }
                    z2 = true;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        if (z3) {
            m49839h();
        } else if (z2) {
            loadAd(C4666d.b.REFRESH);
        }
    }

    /* JADX INFO: renamed from: g */
    private void m49838g() {
        C4397ge c4397ge;
        MaxAdView maxAdView = this.f56368b;
        if (maxAdView != null) {
            AbstractC4309e0.m47408a(maxAdView, this.f56370d);
        }
        this.f56379m.m46737b();
        synchronized (this.f56380n) {
            c4397ge = this.f56382p;
        }
        if (c4397ge != null) {
            this.sdk.m52011P().destroyAd(c4397ge);
        }
    }

    /* JADX INFO: renamed from: h */
    private void m49839h() {
        if (C5030n.m52216a()) {
            this.logger.m52227a(this.tag, "Rendering for cached ad: " + this.f56372f + "...");
        }
        this.f56375i.onAdLoaded(this.f56372f);
        this.f56372f = null;
    }

    @Override // com.applovin.impl.mediation.ads.AbstractC4640a
    public void destroy() {
        m49838g();
        if (this.f56372f != null) {
            this.sdk.m52011P().destroyAd(this.f56372f);
        }
        synchronized (this.f56380n) {
            this.f56387u = true;
        }
        this.f56377k.m51880a();
        this.sdk.m52065i().m53078b(this);
        this.sdk.m52004J().m49937c(this.adUnitId, this.f56369c);
        super.destroy();
    }

    public MaxAdFormat getAdFormat() {
        return this.adFormat;
    }

    public String getPlacement() {
        return this.f56373g;
    }

    public void loadAd() {
    }

    public void loadAd(C4666d.b bVar) {
    }

    @Override // com.applovin.impl.sdk.C5006f.a
    public void onAdRefresh() {
        if (((Boolean) this.sdk.m52027a(AbstractC5166ue.f59601X6)).booleanValue()) {
            m49836f();
        } else {
            m49833e();
        }
    }

    @Override // com.applovin.impl.C5188v.b
    public void onCreativeIdGenerated(String str, String str2) {
        C4397ge c4397ge = this.f56382p;
        if (c4397ge != null && c4397ge.m47982R().equalsIgnoreCase(str)) {
            this.f56382p.m48002h(str2);
            AbstractC4358fc.m47885b(this.adReviewListener, str2, this.f56382p);
            return;
        }
        C4397ge c4397ge2 = this.f56372f;
        if (c4397ge2 == null || !c4397ge2.m47982R().equalsIgnoreCase(str)) {
            return;
        }
        this.f56372f.m48002h(str2);
    }

    @Override // com.applovin.impl.C4224br.a
    public void onLogVisibilityImpression() {
        m49808a(this.f56382p, this.f56378l.m46316a(this.f56382p));
    }

    public void onWindowVisibilityChanged(int i3) {
        if (((Boolean) this.sdk.m52027a(AbstractC5166ue.f59598U6)).booleanValue() && this.f56377k.m51886h()) {
            if (AbstractC5363zq.m54544b(i3)) {
                if (C5030n.m52216a()) {
                    this.logger.m52227a(this.tag, "Ad view visible");
                }
                this.f56377k.m51884d();
            } else {
                if (C5030n.m52216a()) {
                    this.logger.m52227a(this.tag, "Ad view hidden");
                }
                this.f56377k.m51883c();
            }
        }
    }

    public void setCustomData(String str) {
        if (this.f56382p != null && C5030n.m52216a()) {
            this.logger.m52234k(this.tag, "Setting custom data (" + str + ") for Ad Unit ID (" + this.adUnitId + ") after an ad has been loaded already.");
        }
        AbstractC5325yp.m54252b(str, this.tag);
        this.f56374h = str;
    }

    @Override // com.applovin.impl.mediation.ads.AbstractC4640a
    public void setExtraParameter(String str, String str2) {
        super.setExtraParameter(str, str2);
        m49816a(str, str2);
    }

    public void setPlacement(String str) {
        if (this.f56382p != null && C5030n.m52216a()) {
            this.logger.m52234k(this.tag, "Setting placement (" + str + ") for Ad Unit ID (" + this.adUnitId + ") after an ad has been loaded already.");
        }
        this.f56373g = str;
    }

    public void setPublisherBackgroundColor(int i3) {
        this.f56371e = i3;
    }

    public void startAutoRefresh() {
        this.f56384r = false;
        if (!this.f56377k.m51885g()) {
            if (C5030n.m52216a()) {
                this.logger.m52227a(this.tag, "Ignoring call to startAutoRefresh() - ad refresh is not paused");
                return;
            }
            return;
        }
        this.f56377k.m51888m();
        if (C5030n.m52216a()) {
            this.logger.m52227a(this.tag, "Resumed auto-refresh with remaining time: " + this.f56377k.m51882b() + "ms");
        }
    }

    public void stopAutoRefresh() {
        if (this.f56382p == null) {
            if (this.f56388v || ((Boolean) this.sdk.m52027a(AbstractC5166ue.f59600W6)).booleanValue()) {
                this.f56384r = true;
                return;
            } else {
                C5030n.m52225j(this.tag, "Stopping auto-refresh has no effect until after the first ad has been loaded.");
                return;
            }
        }
        if (C5030n.m52216a()) {
            this.logger.m52227a(this.tag, "Pausing auto-refresh with remaining time: " + this.f56377k.m51882b() + "ms");
        }
        this.f56377k.m51887j();
    }

    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("MaxAdView{adUnitId='");
        sb.append(this.adUnitId);
        sb.append('\'');
        sb.append(", adListener=");
        Object obj = this.adListener;
        if (obj == this.f56368b) {
            obj = "this";
        }
        sb.append(obj);
        sb.append(", isDestroyed=");
        sb.append(m49817a());
        sb.append('}');
        return sb.toString();
    }
}
