package com.applovin.impl.mediation.debugger.p037ui.testmode;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.FrameLayout;
import android.widget.Switch;
import android.widget.TextView;
import androidx.annotation.NonNull;
import com.amazon.device.ads.AdError;
import com.amazon.device.ads.AdRegistration;
import com.amazon.device.ads.DTBAdResponse;
import com.applovin.impl.AbstractActivityC4910re;
import com.applovin.impl.AbstractC5325yp;
import com.applovin.impl.C4507je;
import com.applovin.impl.C4779o0;
import com.applovin.impl.C4816p0;
import com.applovin.impl.sdk.C5018j;
import com.applovin.impl.sdk.C5030n;
import com.applovin.impl.sdk.utils.StringUtils;
import com.applovin.mediation.MaxAd;
import com.applovin.mediation.MaxAdFormat;
import com.applovin.mediation.MaxAdRevenueListener;
import com.applovin.mediation.MaxAdViewAdListener;
import com.applovin.mediation.MaxError;
import com.applovin.mediation.MaxReward;
import com.applovin.mediation.MaxRewardedAdListener;
import com.applovin.mediation.ads.MaxAdView;
import com.applovin.mediation.ads.MaxAppOpenAd;
import com.applovin.mediation.ads.MaxInterstitialAd;
import com.applovin.mediation.ads.MaxRewardedAd;
import com.applovin.mediation.ads.MaxRewardedInterstitialAd;
import com.applovin.mediation.nativeAds.MaxNativeAdListener;
import com.applovin.mediation.nativeAds.MaxNativeAdLoader;
import com.applovin.mediation.nativeAds.MaxNativeAdView;
import com.applovin.sdk.AppLovinSdkUtils;
import com.applovin.sdk.C5388R;
import com.json.C13337bt;
import com.json.mediationsdk.metadata.C13781a;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: renamed from: com.applovin.impl.mediation.debugger.ui.testmode.a */
/* JADX INFO: loaded from: classes5.dex */
public abstract class AbstractActivityC4671a extends AbstractActivityC4910re implements MaxRewardedAdListener, MaxAdViewAdListener, AdControlButton.InterfaceC4669a, MaxAdRevenueListener, C4779o0.a {

    /* JADX INFO: renamed from: A */
    private Map f56563A;

    /* JADX INFO: renamed from: a */
    private C4507je f56564a;

    /* JADX INFO: renamed from: b */
    private C5018j f56565b;

    /* JADX INFO: renamed from: c */
    private MaxAdView f56566c;

    /* JADX INFO: renamed from: d */
    private MaxAdView f56567d;

    /* JADX INFO: renamed from: f */
    private MaxInterstitialAd f56568f;

    /* JADX INFO: renamed from: g */
    private MaxAppOpenAd f56569g;

    /* JADX INFO: renamed from: h */
    private MaxRewardedInterstitialAd f56570h;

    /* JADX INFO: renamed from: i */
    private MaxRewardedAd f56571i;

    /* JADX INFO: renamed from: j */
    private MaxAd f56572j;

    /* JADX INFO: renamed from: k */
    private MaxNativeAdLoader f56573k;

    /* JADX INFO: renamed from: l */
    private List f56574l;

    /* JADX INFO: renamed from: m */
    private String f56575m;

    /* JADX INFO: renamed from: n */
    private AdControlButton f56576n;

    /* JADX INFO: renamed from: o */
    private AdControlButton f56577o;

    /* JADX INFO: renamed from: p */
    private AdControlButton f56578p;

    /* JADX INFO: renamed from: q */
    private AdControlButton f56579q;

    /* JADX INFO: renamed from: r */
    private AdControlButton f56580r;

    /* JADX INFO: renamed from: s */
    private AdControlButton f56581s;

    /* JADX INFO: renamed from: t */
    private AdControlButton f56582t;

    /* JADX INFO: renamed from: u */
    private Button f56583u;

    /* JADX INFO: renamed from: v */
    private Button f56584v;

    /* JADX INFO: renamed from: w */
    private FrameLayout f56585w;

    /* JADX INFO: renamed from: x */
    private FrameLayout f56586x;

    /* JADX INFO: renamed from: y */
    private Switch f56587y;

    /* JADX INFO: renamed from: z */
    private Switch f56588z;

    /* JADX INFO: renamed from: com.applovin.impl.mediation.debugger.ui.testmode.a$a */
    /* JADX INFO: loaded from: classes9.dex */
    class a extends MaxNativeAdListener {
        a() {
        }

        @Override // com.applovin.mediation.nativeAds.MaxNativeAdListener
        public void onNativeAdClicked(MaxAd maxAd) {
            AbstractActivityC4671a.this.onAdClicked(maxAd);
        }

        @Override // com.applovin.mediation.nativeAds.MaxNativeAdListener
        public void onNativeAdLoadFailed(String str, MaxError maxError) {
            AbstractActivityC4671a.this.onAdLoadFailed(str, maxError);
        }

        @Override // com.applovin.mediation.nativeAds.MaxNativeAdListener
        public void onNativeAdLoaded(MaxNativeAdView maxNativeAdView, MaxAd maxAd) {
        }
    }

    /* JADX INFO: renamed from: a */
    private AdControlButton m49956a(String str) {
        if (str.equals("test_mode_banner") || str.equals("test_mode_leader")) {
            return this.f56576n;
        }
        if (str.equals("test_mode_mrec")) {
            return this.f56577o;
        }
        if (str.equals("test_mode_interstitial")) {
            return this.f56578p;
        }
        if (str.equals("test_mode_app_open")) {
            return this.f56579q;
        }
        if (str.equals("test_mode_rewarded_interstitial")) {
            return this.f56580r;
        }
        if (str.equals(this.f56575m)) {
            return this.f56581s;
        }
        if (str.equals("test_mode_native")) {
            return this.f56582t;
        }
        throw new IllegalArgumentException("Invalid test mode ad unit identifier provided " + str);
    }

    /* JADX INFO: renamed from: a */
    private void m49959a() {
        MaxAdFormat maxAdFormat;
        String str;
        boolean zIsTablet = AppLovinSdkUtils.isTablet(this);
        FrameLayout frameLayout = (FrameLayout) findViewById(C5388R.id.banner_ad_view_container);
        if (zIsTablet) {
            maxAdFormat = MaxAdFormat.LEADER;
            ((TextView) findViewById(C5388R.id.banner_label)).setText("Leader");
            str = "test_mode_leader";
        } else {
            maxAdFormat = MaxAdFormat.BANNER;
            str = "test_mode_banner";
        }
        if (!this.f56564a.m49042r().contains(maxAdFormat)) {
            findViewById(C5388R.id.banner_control_view).setVisibility(8);
            frameLayout.setVisibility(8);
            return;
        }
        MaxAdView maxAdView = new MaxAdView(str, maxAdFormat, this.f56565b.m52080q0(), this);
        this.f56566c = maxAdView;
        maxAdView.setExtraParameter("adaptive_banner", "false");
        this.f56566c.setExtraParameter("disable_auto_retries", C13781a.f101796g);
        this.f56566c.setExtraParameter("disable_precache", C13781a.f101796g);
        this.f56566c.setExtraParameter("allow_pause_auto_refresh_immediately", C13781a.f101796g);
        this.f56566c.stopAutoRefresh();
        this.f56566c.setListener(this);
        frameLayout.addView(this.f56566c, new FrameLayout.LayoutParams(AppLovinSdkUtils.dpToPx(this, maxAdFormat.getSize().getWidth()), AppLovinSdkUtils.dpToPx(this, maxAdFormat.getSize().getHeight())));
        AdControlButton adControlButton = (AdControlButton) findViewById(C5388R.id.banner_control_button);
        this.f56576n = adControlButton;
        adControlButton.setOnClickListener(this);
        this.f56576n.setFormat(maxAdFormat);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public /* synthetic */ void m49960a(View view) {
        this.f56585w.setVisibility(0);
        this.f56586x.setVisibility(8);
        this.f56583u.setBackgroundColor(-1);
        this.f56584v.setBackgroundColor(-3355444);
    }

    /* JADX INFO: renamed from: a */
    private void m49962a(MaxAdFormat maxAdFormat) {
        MaxAdFormat maxAdFormat2 = MaxAdFormat.BANNER;
        boolean z2 = false;
        boolean z3 = (maxAdFormat2 == maxAdFormat || MaxAdFormat.LEADER == maxAdFormat) && this.f56587y.isChecked();
        MaxAdFormat maxAdFormat3 = MaxAdFormat.MREC;
        if (maxAdFormat3 == maxAdFormat && this.f56588z.isChecked()) {
            z2 = true;
        }
        if (z3 || z2) {
            this.f56565b.m52070k0().m53590a(this.f56564a.m49047w());
        } else {
            this.f56565b.m52070k0().m53590a(getTestModeNetwork(maxAdFormat));
        }
        if (maxAdFormat2 == maxAdFormat || MaxAdFormat.LEADER == maxAdFormat) {
            this.f56566c.loadAd();
            return;
        }
        if (maxAdFormat3 == maxAdFormat) {
            this.f56567d.loadAd();
            this.f56583u.callOnClick();
            return;
        }
        if (MaxAdFormat.INTERSTITIAL == maxAdFormat) {
            this.f56568f.loadAd();
            return;
        }
        if (MaxAdFormat.APP_OPEN == maxAdFormat) {
            this.f56569g.loadAd();
            return;
        }
        if (MaxAdFormat.REWARDED_INTERSTITIAL == maxAdFormat) {
            this.f56570h.loadAd();
            return;
        }
        if (MaxAdFormat.REWARDED == maxAdFormat) {
            this.f56571i.loadAd();
        } else if (MaxAdFormat.NATIVE == maxAdFormat) {
            this.f56573k.loadAd();
            this.f56584v.callOnClick();
        }
    }

    /* JADX INFO: renamed from: b */
    private void m49964b() {
        List listM49042r = this.f56564a.m49042r();
        MaxAdFormat maxAdFormat = MaxAdFormat.INTERSTITIAL;
        if (!listM49042r.contains(maxAdFormat)) {
            findViewById(C5388R.id.interstitial_control_view).setVisibility(8);
            return;
        }
        MaxInterstitialAd maxInterstitialAd = new MaxInterstitialAd("test_mode_interstitial", this.f56565b.m52080q0(), this);
        this.f56568f = maxInterstitialAd;
        maxInterstitialAd.setExtraParameter("disable_auto_retries", C13781a.f101796g);
        this.f56568f.setListener(this);
        AdControlButton adControlButton = (AdControlButton) findViewById(C5388R.id.interstitial_control_button);
        this.f56578p = adControlButton;
        adControlButton.setOnClickListener(this);
        this.f56578p.setFormat(maxAdFormat);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: b */
    public /* synthetic */ void m49965b(View view) {
        this.f56586x.setVisibility(0);
        this.f56585w.setVisibility(8);
        this.f56584v.setBackgroundColor(-1);
        this.f56583u.setBackgroundColor(-3355444);
    }

    /* JADX INFO: renamed from: b */
    private void m49967b(MaxAdFormat maxAdFormat) {
        if (MaxAdFormat.INTERSTITIAL == maxAdFormat) {
            this.f56568f.showAd();
            return;
        }
        if (MaxAdFormat.APP_OPEN == maxAdFormat) {
            this.f56569g.showAd();
        } else if (MaxAdFormat.REWARDED_INTERSTITIAL == maxAdFormat) {
            this.f56570h.showAd();
        } else if (MaxAdFormat.REWARDED == maxAdFormat) {
            this.f56571i.showAd();
        }
    }

    /* JADX INFO: renamed from: c */
    private void m49969c() {
        this.f56585w = (FrameLayout) findViewById(C5388R.id.mrec_ad_view_container);
        List listM49042r = this.f56564a.m49042r();
        MaxAdFormat maxAdFormat = MaxAdFormat.MREC;
        if (!listM49042r.contains(maxAdFormat)) {
            findViewById(C5388R.id.mrec_control_view).setVisibility(8);
            this.f56585w.setVisibility(8);
            return;
        }
        MaxAdView maxAdView = new MaxAdView("test_mode_mrec", maxAdFormat, this.f56565b.m52080q0(), this);
        this.f56567d = maxAdView;
        maxAdView.setExtraParameter("disable_auto_retries", C13781a.f101796g);
        this.f56567d.setExtraParameter("disable_precache", C13781a.f101796g);
        this.f56567d.setExtraParameter("allow_pause_auto_refresh_immediately", C13781a.f101796g);
        this.f56567d.stopAutoRefresh();
        this.f56567d.setListener(this);
        this.f56585w.addView(this.f56567d, new FrameLayout.LayoutParams(-1, -1));
        AdControlButton adControlButton = (AdControlButton) findViewById(C5388R.id.mrec_control_button);
        this.f56577o = adControlButton;
        adControlButton.setOnClickListener(this);
        this.f56577o.setFormat(maxAdFormat);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: c */
    public /* synthetic */ void m49970c(View view) {
        this.f56566c.removeAllViews();
        this.f56576n.setControlState(AdControlButton.EnumC4670b.LOAD);
    }

    /* JADX INFO: renamed from: d */
    private void m49972d() {
        this.f56586x = (FrameLayout) findViewById(C5388R.id.native_ad_view_container);
        if (!this.f56564a.m49023H()) {
            findViewById(C5388R.id.native_control_view).setVisibility(8);
            this.f56586x.setVisibility(8);
            return;
        }
        MaxNativeAdLoader maxNativeAdLoader = new MaxNativeAdLoader("test_mode_native", this.f56565b.m52080q0(), this);
        this.f56573k = maxNativeAdLoader;
        maxNativeAdLoader.setExtraParameter("disable_auto_retries", C13781a.f101796g);
        this.f56573k.setNativeAdListener(new a());
        this.f56573k.setRevenueListener(this);
        AdControlButton adControlButton = (AdControlButton) findViewById(C5388R.id.native_control_button);
        this.f56582t = adControlButton;
        adControlButton.setOnClickListener(this);
        this.f56582t.setFormat(MaxAdFormat.NATIVE);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: d */
    public /* synthetic */ void m49973d(View view) {
        this.f56567d.removeAllViews();
        this.f56577o.setControlState(AdControlButton.EnumC4670b.LOAD);
    }

    /* JADX INFO: renamed from: e */
    private void m49975e() {
        List listM49042r = this.f56564a.m49042r();
        MaxAdFormat maxAdFormat = MaxAdFormat.REWARDED;
        if (!listM49042r.contains(maxAdFormat)) {
            findViewById(C5388R.id.rewarded_control_view).setVisibility(8);
            return;
        }
        String str = "test_mode_rewarded_" + this.f56564a.m49037m();
        this.f56575m = str;
        MaxRewardedAd maxRewardedAd = MaxRewardedAd.getInstance(str, this.f56565b.m52080q0(), this);
        this.f56571i = maxRewardedAd;
        maxRewardedAd.setExtraParameter("disable_auto_retries", C13781a.f101796g);
        this.f56571i.setListener(this);
        AdControlButton adControlButton = (AdControlButton) findViewById(C5388R.id.rewarded_control_button);
        this.f56581s = adControlButton;
        adControlButton.setOnClickListener(this);
        this.f56581s.setFormat(maxAdFormat);
    }

    @Override // com.applovin.impl.AbstractActivityC4910re
    protected C5018j getSdk() {
        return this.f56565b;
    }

    public String getTestModeNetwork(MaxAdFormat maxAdFormat) {
        return (this.f56564a.m49048x() == null || !this.f56564a.m49048x().containsKey(maxAdFormat)) ? this.f56564a.m49037m() : (String) this.f56564a.m49048x().get(maxAdFormat);
    }

    public void initialize(C4507je c4507je) {
        this.f56564a = c4507je;
        this.f56565b = c4507je.m49039o();
    }

    @Override // com.applovin.mediation.MaxAdListener
    public void onAdClicked(@NonNull MaxAd maxAd) {
        AbstractC5325yp.m54227a(C13337bt.f99459f, maxAd, this);
    }

    @Override // com.applovin.mediation.MaxAdViewAdListener
    public void onAdCollapsed(@NonNull MaxAd maxAd) {
        AbstractC5325yp.m54227a("onAdCollapsed", maxAd, this);
    }

    @Override // com.applovin.mediation.MaxAdListener
    public void onAdDisplayFailed(@NonNull MaxAd maxAd, @NonNull MaxError maxError) {
        m49956a(maxAd.getAdUnitId()).setControlState(AdControlButton.EnumC4670b.LOAD);
        AbstractC5325yp.m54229a("Failed to display " + maxAd.getFormat().getDisplayName(), "MAX Error\nCode: " + maxError.getCode() + "\nMessage: " + maxError.getMessage() + "\n\n" + maxAd.getNetworkName() + " Display Error\nCode: " + maxError.getMediatedNetworkErrorCode() + "\nMessage: " + maxError.getMediatedNetworkErrorMessage(), this);
    }

    @Override // com.applovin.mediation.MaxAdListener
    public void onAdDisplayed(@NonNull MaxAd maxAd) {
        AbstractC5325yp.m54227a("onAdDisplayed", maxAd, this);
    }

    @Override // com.applovin.mediation.MaxAdViewAdListener
    public void onAdExpanded(@NonNull MaxAd maxAd) {
        AbstractC5325yp.m54227a("onAdExpanded", maxAd, this);
    }

    @Override // com.applovin.mediation.MaxAdListener
    public void onAdHidden(@NonNull MaxAd maxAd) {
        AbstractC5325yp.m54227a("onAdHidden", maxAd, this);
    }

    @Override // com.applovin.impl.C4779o0.a
    public void onAdLoadFailed(AdError adError, MaxAdFormat maxAdFormat) {
        if (MaxAdFormat.BANNER == maxAdFormat || MaxAdFormat.LEADER == maxAdFormat) {
            this.f56566c.setLocalExtraParameter("amazon_ad_error", adError);
        } else if (MaxAdFormat.MREC == maxAdFormat) {
            this.f56567d.setLocalExtraParameter("amazon_ad_error", adError);
        } else if (MaxAdFormat.INTERSTITIAL == maxAdFormat) {
            this.f56568f.setLocalExtraParameter("amazon_ad_error", adError);
        } else if (MaxAdFormat.APP_OPEN == maxAdFormat) {
            this.f56569g.setLocalExtraParameter("amazon_ad_error", adError);
        } else if (MaxAdFormat.REWARDED_INTERSTITIAL == maxAdFormat) {
            this.f56570h.setLocalExtraParameter("amazon_ad_error", adError);
        } else if (MaxAdFormat.REWARDED == maxAdFormat) {
            this.f56571i.setLocalExtraParameter("amazon_ad_error", adError);
        } else if (MaxAdFormat.NATIVE == maxAdFormat) {
            this.f56573k.setLocalExtraParameter("amazon_ad_error", adError);
        }
        m49962a(maxAdFormat);
    }

    @Override // com.applovin.mediation.MaxAdListener
    public void onAdLoadFailed(@NonNull String str, @NonNull MaxError maxError) {
        AdControlButton adControlButtonM49956a = m49956a(str);
        adControlButtonM49956a.setControlState(AdControlButton.EnumC4670b.LOAD);
        AbstractC5325yp.m54222a(maxError, adControlButtonM49956a.getFormat().getLabel(), this);
    }

    @Override // com.applovin.mediation.MaxAdListener
    public void onAdLoaded(@NonNull MaxAd maxAd) {
    }

    @Override // com.applovin.impl.C4779o0.a
    public void onAdResponseLoaded(DTBAdResponse dTBAdResponse, MaxAdFormat maxAdFormat) {
        if (MaxAdFormat.BANNER == maxAdFormat || MaxAdFormat.LEADER == maxAdFormat) {
            this.f56566c.setLocalExtraParameter("amazon_ad_response", dTBAdResponse);
        } else if (MaxAdFormat.MREC == maxAdFormat) {
            this.f56567d.setLocalExtraParameter("amazon_ad_response", dTBAdResponse);
        } else if (MaxAdFormat.INTERSTITIAL == maxAdFormat) {
            this.f56568f.setLocalExtraParameter("amazon_ad_response", dTBAdResponse);
        } else if (MaxAdFormat.APP_OPEN == maxAdFormat) {
            this.f56569g.setLocalExtraParameter("amazon_ad_response", dTBAdResponse);
        } else if (MaxAdFormat.REWARDED_INTERSTITIAL == maxAdFormat) {
            this.f56570h.setLocalExtraParameter("amazon_ad_response", dTBAdResponse);
        } else if (MaxAdFormat.REWARDED == maxAdFormat) {
            this.f56571i.setLocalExtraParameter("amazon_ad_response", dTBAdResponse);
        } else if (MaxAdFormat.NATIVE == maxAdFormat) {
            this.f56573k.setLocalExtraParameter("amazon_ad_response", dTBAdResponse);
        }
        m49962a(maxAdFormat);
    }

    @Override // com.applovin.mediation.MaxAdRevenueListener
    public void onAdRevenuePaid(@NonNull MaxAd maxAd) {
        AbstractC5325yp.m54227a("onAdRevenuePaid", maxAd, this);
    }

    @Override // com.applovin.impl.mediation.debugger.p037ui.testmode.AdControlButton.InterfaceC4669a
    public void onClick(AdControlButton adControlButton) {
        MaxAdFormat format = adControlButton.getFormat();
        AdControlButton.EnumC4670b enumC4670b = AdControlButton.EnumC4670b.LOAD;
        if (enumC4670b != adControlButton.getControlState()) {
            if (AdControlButton.EnumC4670b.SHOW == adControlButton.getControlState()) {
                adControlButton.setControlState(enumC4670b);
                m49967b(format);
                return;
            }
            return;
        }
        adControlButton.setControlState(AdControlButton.EnumC4670b.LOADING);
        Map map = this.f56563A;
        if (map == null || map.get(format) == null) {
            m49962a(format);
        } else {
            ((C4779o0) this.f56563A.get(format)).m50337a();
        }
    }

    @Override // com.applovin.impl.AbstractActivityC4910re, android.app.Activity
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        if (this.f56564a == null) {
            C5030n.m52223h("MaxDebuggerMultiAdActivity", "Failed to initialize activity with a network model.");
            return;
        }
        setContentView(C5388R.layout.mediation_debugger_multi_ad_activity);
        setTitle(this.f56564a.m49031g() + " Test Ads");
        this.f56574l = this.f56565b.m52070k0().m53593b();
        m49959a();
        m49969c();
        m49964b();
        m49975e();
        m49972d();
        findViewById(C5388R.id.rewarded_interstitial_control_view).setVisibility(8);
        findViewById(C5388R.id.app_open_ad_control_view).setVisibility(8);
        this.f56583u = (Button) findViewById(C5388R.id.show_mrec_button);
        this.f56584v = (Button) findViewById(C5388R.id.show_native_button);
        if (this.f56564a.m49023H() && this.f56564a.m49042r().contains(MaxAdFormat.MREC)) {
            this.f56586x.setVisibility(8);
            this.f56583u.setBackgroundColor(-1);
            this.f56584v.setBackgroundColor(-3355444);
            this.f56583u.setOnClickListener(new View.OnClickListener() { // from class: com.applovin.impl.mediation.debugger.ui.testmode.b
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    this.f56590b.m49960a(view);
                }
            });
            this.f56584v.setOnClickListener(new View.OnClickListener() { // from class: com.applovin.impl.mediation.debugger.ui.testmode.c
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    this.f56591b.m49965b(view);
                }
            });
        } else {
            this.f56583u.setVisibility(8);
            this.f56584v.setVisibility(8);
        }
        this.f56587y = (Switch) findViewById(C5388R.id.native_banner_switch);
        this.f56588z = (Switch) findViewById(C5388R.id.native_mrec_switch);
        if (this.f56564a.m49024I()) {
            this.f56587y.setOnClickListener(new View.OnClickListener() { // from class: com.applovin.impl.mediation.debugger.ui.testmode.d
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    this.f56592b.m49970c(view);
                }
            });
            this.f56588z.setOnClickListener(new View.OnClickListener() { // from class: com.applovin.impl.mediation.debugger.ui.testmode.e
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    this.f56593b.m49973d(view);
                }
            });
        } else {
            this.f56587y.setVisibility(8);
            this.f56588z.setVisibility(8);
        }
        if (StringUtils.isValidString(this.f56564a.m49029e()) && this.f56564a.m49028d() != null && this.f56564a.m49028d().size() > 0) {
            AdRegistration.getInstance(this.f56564a.m49029e(), this);
            AdRegistration.enableTesting(true);
            AdRegistration.enableLogging(true);
            HashMap map = new HashMap(this.f56564a.m49028d().size());
            for (MaxAdFormat maxAdFormat : this.f56564a.m49028d().keySet()) {
                map.put(maxAdFormat, new C4779o0((C4816p0) this.f56564a.m49028d().get(maxAdFormat), maxAdFormat, this));
            }
            this.f56563A = map;
        }
        try {
            setRequestedOrientation(7);
        } catch (Throwable th) {
            C5030n.m52220c("AppLovinSdk", "Failed to set portrait orientation", th);
        }
    }

    @Override // com.applovin.impl.AbstractActivityC4910re, android.app.Activity
    protected void onDestroy() {
        super.onDestroy();
        this.f56565b.m52070k0().m53591a(this.f56574l);
        MaxAdView maxAdView = this.f56566c;
        if (maxAdView != null) {
            maxAdView.destroy();
        }
        MaxAdView maxAdView2 = this.f56567d;
        if (maxAdView2 != null) {
            maxAdView2.destroy();
        }
        MaxInterstitialAd maxInterstitialAd = this.f56568f;
        if (maxInterstitialAd != null) {
            maxInterstitialAd.destroy();
        }
        MaxRewardedAd maxRewardedAd = this.f56571i;
        if (maxRewardedAd != null) {
            maxRewardedAd.destroy();
        }
        MaxNativeAdLoader maxNativeAdLoader = this.f56573k;
        if (maxNativeAdLoader != null) {
            MaxAd maxAd = this.f56572j;
            if (maxAd != null) {
                maxNativeAdLoader.destroy(maxAd);
            }
            this.f56573k.destroy();
        }
    }

    @Override // com.applovin.mediation.MaxRewardedAdListener
    public void onUserRewarded(@NonNull MaxAd maxAd, @NonNull MaxReward maxReward) {
        AbstractC5325yp.m54227a("onUserRewarded", maxAd, this);
    }
}
