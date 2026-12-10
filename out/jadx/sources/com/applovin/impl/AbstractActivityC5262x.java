package com.applovin.impl;

import android.app.Activity;
import android.content.DialogInterface;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.LayerDrawable;
import android.graphics.drawable.ShapeDrawable;
import android.graphics.drawable.shapes.RectShape;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ListAdapter;
import android.widget.ListView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.amazon.device.ads.AdError;
import com.amazon.device.ads.DTBAdResponse;
import com.applovin.impl.mediation.debugger.p037ui.testmode.AdControlButton;
import com.applovin.impl.sdk.C5018j;
import com.applovin.mediation.MaxAd;
import com.applovin.mediation.MaxAdFormat;
import com.applovin.mediation.MaxAdRevenueListener;
import com.applovin.mediation.MaxAdViewAdListener;
import com.applovin.mediation.MaxDebuggerAdUnitDetailActivity;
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
import java.util.List;

/* JADX INFO: renamed from: com.applovin.impl.x */
/* JADX INFO: loaded from: classes5.dex */
public abstract class AbstractActivityC5262x extends AbstractActivityC4910re implements AdControlButton.InterfaceC4669a, MaxRewardedAdListener, MaxAdViewAdListener, MaxAdRevenueListener, C4779o0.a {

    /* JADX INFO: renamed from: a */
    private C5018j f60173a;

    /* JADX INFO: renamed from: b */
    private C5336z f60174b;

    /* JADX INFO: renamed from: c */
    private C4484ir f60175c;

    /* JADX INFO: renamed from: d */
    private C5299y f60176d;

    /* JADX INFO: renamed from: f */
    private MaxAdView f60177f;

    /* JADX INFO: renamed from: g */
    private MaxInterstitialAd f60178g;

    /* JADX INFO: renamed from: h */
    private MaxAppOpenAd f60179h;

    /* JADX INFO: renamed from: i */
    private MaxRewardedInterstitialAd f60180i;

    /* JADX INFO: renamed from: j */
    private MaxRewardedAd f60181j;

    /* JADX INFO: renamed from: k */
    private MaxNativeAdView f60182k;

    /* JADX INFO: renamed from: l */
    private MaxNativeAdLoader f60183l;

    /* JADX INFO: renamed from: m */
    private MaxAd f60184m;

    /* JADX INFO: renamed from: n */
    private DialogC4272d0 f60185n;

    /* JADX INFO: renamed from: o */
    private List f60186o;

    /* JADX INFO: renamed from: p */
    private ListView f60187p;

    /* JADX INFO: renamed from: q */
    private View f60188q;

    /* JADX INFO: renamed from: r */
    private AdControlButton f60189r;

    /* JADX INFO: renamed from: s */
    private TextView f60190s;

    /* JADX INFO: renamed from: t */
    private C4779o0 f60191t;

    /* JADX INFO: renamed from: com.applovin.impl.x$a */
    /* JADX INFO: loaded from: classes9.dex */
    class a extends MaxNativeAdListener {
        a() {
        }

        @Override // com.applovin.mediation.nativeAds.MaxNativeAdListener
        public void onNativeAdClicked(MaxAd maxAd) {
            AbstractActivityC5262x.this.onAdClicked(maxAd);
        }

        @Override // com.applovin.mediation.nativeAds.MaxNativeAdListener
        public void onNativeAdLoadFailed(String str, MaxError maxError) {
            AbstractActivityC5262x.this.onAdLoadFailed(str, maxError);
        }

        @Override // com.applovin.mediation.nativeAds.MaxNativeAdListener
        public void onNativeAdLoaded(MaxNativeAdView maxNativeAdView, MaxAd maxAd) {
        }
    }

    /* JADX INFO: renamed from: a */
    private String m53639a() {
        if (this.f60173a.m52070k0().m53594c()) {
            return "Not supported while Test Mode is enabled";
        }
        return this.f60176d.m54046j() != this.f60174b.m54298f() ? "This waterfall is not targeted for the current device" : "Tap to load an ad";
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public /* synthetic */ void m53640a(DialogInterface dialogInterface) {
        this.f60185n = null;
    }

    /* JADX INFO: renamed from: a */
    private void m53641a(ViewGroup viewGroup, AppLovinSdkUtils.Size size) {
        if (this.f60185n != null) {
            return;
        }
        DialogC4272d0 dialogC4272d0 = new DialogC4272d0(viewGroup, size, this);
        this.f60185n = dialogC4272d0;
        dialogC4272d0.setOnDismissListener(new DialogInterface.OnDismissListener() { // from class: com.applovin.impl.x80
            @Override // android.content.DialogInterface.OnDismissListener
            public final void onDismiss(DialogInterface dialogInterface) {
                this.f60292b.m53640a(dialogInterface);
            }
        });
        this.f60185n.show();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public static /* synthetic */ void m53642a(C4245cc c4245cc, C5336z c5336z, C4119a0 c4119a0, C5018j c5018j, MaxDebuggerAdUnitDetailActivity maxDebuggerAdUnitDetailActivity) {
        maxDebuggerAdUnitDetailActivity.initialize(c5336z, c4119a0, ((C5299y.b) c4245cc).m54049v(), c5018j);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public /* synthetic */ void m53643a(final C5018j c5018j, final C5336z c5336z, final C4119a0 c4119a0, C4541kb c4541kb, final C4245cc c4245cc) {
        if (c4245cc instanceof C5299y.b) {
            AbstractC4895r.m50934a(this, MaxDebuggerAdUnitDetailActivity.class, c5018j.m52054e(), new AbstractC4895r.b() { // from class: com.applovin.impl.w80
                @Override // com.applovin.impl.AbstractC4895r.b
                /* JADX INFO: renamed from: a */
                public final void mo49144a(Activity activity) {
                    AbstractActivityC5262x.m53642a(c4245cc, c5336z, c4119a0, c5018j, (MaxDebuggerAdUnitDetailActivity) activity);
                }
            });
        }
    }

    /* JADX INFO: renamed from: a */
    private void m53645a(MaxAdFormat maxAdFormat) {
        if (this.f60175c != null) {
            this.f60173a.m52070k0().m53591a(this.f60175c.m48876b().m48799b());
        }
        if (maxAdFormat.isAdViewAd()) {
            this.f60177f.setPlacement("[Mediation Debugger Live Ad]");
            this.f60177f.loadAd();
            return;
        }
        if (MaxAdFormat.INTERSTITIAL == this.f60174b.m54293a()) {
            this.f60178g.loadAd();
            return;
        }
        if (MaxAdFormat.APP_OPEN == this.f60174b.m54293a()) {
            this.f60179h.loadAd();
            return;
        }
        if (MaxAdFormat.REWARDED_INTERSTITIAL == this.f60174b.m54293a()) {
            this.f60180i.loadAd();
            return;
        }
        if (MaxAdFormat.REWARDED == this.f60174b.m54293a()) {
            this.f60181j.loadAd();
        } else if (MaxAdFormat.NATIVE != this.f60174b.m54293a()) {
            AbstractC5325yp.m54225a("Live ads currently unavailable for ad format", this);
        } else {
            this.f60183l.setPlacement("[Mediation Debugger Live Ad]");
            this.f60183l.loadAd();
        }
    }

    /* JADX INFO: renamed from: b */
    private void m53647b() {
        String strM54295c = this.f60174b.m54295c();
        if (this.f60174b.m54293a().isAdViewAd()) {
            MaxAdView maxAdView = new MaxAdView(strM54295c, this.f60174b.m54293a(), this.f60173a.m52080q0(), this);
            this.f60177f = maxAdView;
            maxAdView.setExtraParameter("adaptive_banner", "false");
            this.f60177f.setExtraParameter("disable_auto_retries", C13781a.f101796g);
            this.f60177f.setExtraParameter("disable_precache", C13781a.f101796g);
            this.f60177f.setExtraParameter("allow_pause_auto_refresh_immediately", C13781a.f101796g);
            this.f60177f.stopAutoRefresh();
            this.f60177f.setListener(this);
            return;
        }
        if (MaxAdFormat.INTERSTITIAL == this.f60174b.m54293a()) {
            MaxInterstitialAd maxInterstitialAd = new MaxInterstitialAd(strM54295c, this.f60173a.m52080q0(), this);
            this.f60178g = maxInterstitialAd;
            maxInterstitialAd.setExtraParameter("disable_auto_retries", C13781a.f101796g);
            this.f60178g.setListener(this);
            return;
        }
        if (MaxAdFormat.APP_OPEN == this.f60174b.m54293a()) {
            MaxAppOpenAd maxAppOpenAd = new MaxAppOpenAd(strM54295c, this.f60173a.m52080q0());
            this.f60179h = maxAppOpenAd;
            maxAppOpenAd.setExtraParameter("disable_auto_retries", C13781a.f101796g);
            this.f60179h.setListener(this);
            return;
        }
        if (MaxAdFormat.REWARDED_INTERSTITIAL == this.f60174b.m54293a()) {
            MaxRewardedInterstitialAd maxRewardedInterstitialAd = new MaxRewardedInterstitialAd(strM54295c, this.f60173a.m52080q0(), this);
            this.f60180i = maxRewardedInterstitialAd;
            maxRewardedInterstitialAd.setExtraParameter("disable_auto_retries", C13781a.f101796g);
            this.f60180i.setListener(this);
            return;
        }
        if (MaxAdFormat.REWARDED == this.f60174b.m54293a()) {
            MaxRewardedAd maxRewardedAd = MaxRewardedAd.getInstance(strM54295c, this.f60173a.m52080q0(), this);
            this.f60181j = maxRewardedAd;
            maxRewardedAd.setExtraParameter("disable_auto_retries", C13781a.f101796g);
            this.f60181j.setListener(this);
            return;
        }
        if (MaxAdFormat.NATIVE == this.f60174b.m54293a()) {
            MaxNativeAdLoader maxNativeAdLoader = new MaxNativeAdLoader(strM54295c, this.f60173a.m52080q0(), this);
            this.f60183l = maxNativeAdLoader;
            maxNativeAdLoader.setExtraParameter("disable_auto_retries", C13781a.f101796g);
            this.f60183l.setNativeAdListener(new a());
            this.f60183l.setRevenueListener(this);
        }
    }

    /* JADX INFO: renamed from: b */
    private void m53649b(MaxAdFormat maxAdFormat) {
        if (maxAdFormat.isAdViewAd()) {
            m53641a(this.f60177f, maxAdFormat.getSize());
            return;
        }
        if (MaxAdFormat.INTERSTITIAL == this.f60174b.m54293a()) {
            this.f60178g.showAd("[Mediation Debugger Live Ad]");
            return;
        }
        if (MaxAdFormat.APP_OPEN == this.f60174b.m54293a()) {
            this.f60179h.showAd("[Mediation Debugger Live Ad]");
            return;
        }
        if (MaxAdFormat.REWARDED_INTERSTITIAL == this.f60174b.m54293a()) {
            this.f60180i.showAd("[Mediation Debugger Live Ad]");
        } else if (MaxAdFormat.REWARDED == this.f60174b.m54293a()) {
            this.f60181j.showAd("[Mediation Debugger Live Ad]");
        } else if (MaxAdFormat.NATIVE == this.f60174b.m54293a()) {
            m53641a(this.f60182k, MaxAdFormat.MREC.getSize());
        }
    }

    @Override // com.applovin.impl.AbstractActivityC4910re
    protected C5018j getSdk() {
        return this.f60173a;
    }

    public void initialize(final C5336z c5336z, @Nullable final C4119a0 c4119a0, @Nullable C4484ir c4484ir, final C5018j c5018j) {
        List listM52640a;
        this.f60173a = c5018j;
        this.f60174b = c5336z;
        this.f60175c = c4484ir;
        this.f60186o = c5018j.m52070k0().m53593b();
        C5299y c5299y = new C5299y(c5336z, c4119a0, c4484ir, this);
        this.f60176d = c5299y;
        c5299y.m47281a(new AbstractViewOnClickListenerC4284dc.a() { // from class: com.applovin.impl.v80
            @Override // com.applovin.impl.AbstractViewOnClickListenerC4284dc.a
            /* JADX INFO: renamed from: a */
            public final void mo47284a(C4541kb c4541kb, C4245cc c4245cc) {
                this.f59820a.m53643a(c5018j, c5336z, c4119a0, c4541kb, c4245cc);
            }
        });
        m53647b();
        if (c5336z.m54298f().m45729f()) {
            if ((c4484ir != null && !c4484ir.m48876b().m48801d().m49018C()) || (listM52640a = c5018j.m52008M().m52640a(c5336z.m54295c())) == null || listM52640a.isEmpty()) {
                return;
            }
            this.f60191t = new C4779o0(listM52640a, c5336z.m54293a(), this);
        }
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
    public void onAdDisplayFailed(MaxAd maxAd, MaxError maxError) {
        this.f60189r.setControlState(AdControlButton.EnumC4670b.LOAD);
        this.f60190s.setText("");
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
        if (maxAdFormat.isAdViewAd()) {
            this.f60177f.setLocalExtraParameter("amazon_ad_error", adError);
        } else if (MaxAdFormat.INTERSTITIAL == maxAdFormat) {
            this.f60178g.setLocalExtraParameter("amazon_ad_error", adError);
        } else if (MaxAdFormat.APP_OPEN == maxAdFormat) {
            this.f60179h.setLocalExtraParameter("amazon_ad_error", adError);
        } else if (MaxAdFormat.REWARDED_INTERSTITIAL == maxAdFormat) {
            this.f60180i.setLocalExtraParameter("amazon_ad_error", adError);
        } else if (MaxAdFormat.REWARDED == maxAdFormat) {
            this.f60181j.setLocalExtraParameter("amazon_ad_error", adError);
        } else if (MaxAdFormat.NATIVE == maxAdFormat) {
            this.f60183l.setLocalExtraParameter("amazon_ad_error", adError);
        }
        m53645a(maxAdFormat);
    }

    @Override // com.applovin.mediation.MaxAdListener
    public void onAdLoadFailed(@NonNull String str, @NonNull MaxError maxError) {
        this.f60189r.setControlState(AdControlButton.EnumC4670b.LOAD);
        this.f60190s.setText("");
        if (204 == maxError.getCode()) {
            AbstractC5325yp.m54229a("No Fill", "No fills often happen in live environments. Please make sure to use the Mediation Debugger test mode before you go live.", this);
            return;
        }
        AbstractC5325yp.m54229a("", "Failed to load with error code: " + maxError.getCode(), this);
    }

    @Override // com.applovin.mediation.MaxAdListener
    public void onAdLoaded(@NonNull MaxAd maxAd) {
    }

    @Override // com.applovin.impl.C4779o0.a
    public void onAdResponseLoaded(DTBAdResponse dTBAdResponse, MaxAdFormat maxAdFormat) {
        if (maxAdFormat.isAdViewAd()) {
            this.f60177f.setLocalExtraParameter("amazon_ad_response", dTBAdResponse);
        } else if (MaxAdFormat.INTERSTITIAL == maxAdFormat) {
            this.f60178g.setLocalExtraParameter("amazon_ad_response", dTBAdResponse);
        } else if (MaxAdFormat.APP_OPEN == maxAdFormat) {
            this.f60179h.setLocalExtraParameter("amazon_ad_response", dTBAdResponse);
        } else if (MaxAdFormat.REWARDED_INTERSTITIAL == maxAdFormat) {
            this.f60180i.setLocalExtraParameter("amazon_ad_response", dTBAdResponse);
        } else if (MaxAdFormat.REWARDED == maxAdFormat) {
            this.f60181j.setLocalExtraParameter("amazon_ad_response", dTBAdResponse);
        } else if (MaxAdFormat.NATIVE == maxAdFormat) {
            this.f60183l.setLocalExtraParameter("amazon_ad_response", dTBAdResponse);
        }
        m53645a(maxAdFormat);
    }

    @Override // com.applovin.mediation.MaxAdRevenueListener
    public void onAdRevenuePaid(@NonNull MaxAd maxAd) {
        AbstractC5325yp.m54227a("onAdRevenuePaid", maxAd, this);
    }

    @Override // com.applovin.impl.mediation.debugger.p037ui.testmode.AdControlButton.InterfaceC4669a
    public void onClick(AdControlButton adControlButton) {
        if (this.f60173a.m52070k0().m53594c()) {
            AbstractC5325yp.m54229a("Not Supported", "Ad loads are not supported while Test Mode is enabled. Please restart the app.", this);
            return;
        }
        if (this.f60176d.m54046j() != this.f60174b.m54298f()) {
            AbstractC5325yp.m54229a("Not Supported", "You cannot load an ad from this waterfall because it does not target the current device. To load an ad, please select the targeted waterfall.", this);
            return;
        }
        MaxAdFormat maxAdFormatM54293a = this.f60174b.m54293a();
        AdControlButton.EnumC4670b enumC4670b = AdControlButton.EnumC4670b.LOAD;
        if (enumC4670b == adControlButton.getControlState()) {
            adControlButton.setControlState(AdControlButton.EnumC4670b.LOADING);
            C4779o0 c4779o0 = this.f60191t;
            if (c4779o0 != null) {
                c4779o0.m50337a();
                return;
            } else {
                m53645a(maxAdFormatM54293a);
                return;
            }
        }
        if (AdControlButton.EnumC4670b.SHOW == adControlButton.getControlState()) {
            if (!maxAdFormatM54293a.isAdViewAd() && maxAdFormatM54293a != MaxAdFormat.NATIVE) {
                adControlButton.setControlState(enumC4670b);
            }
            m53649b(maxAdFormatM54293a);
        }
    }

    @Override // com.applovin.impl.AbstractActivityC4910re, android.app.Activity
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(C5388R.layout.mediation_debugger_ad_unit_detail_activity);
        setTitle(this.f60176d.m54047k());
        this.f60187p = (ListView) findViewById(C5388R.id.listView);
        this.f60188q = findViewById(C5388R.id.ad_presenter_view);
        this.f60189r = (AdControlButton) findViewById(C5388R.id.ad_control_button);
        this.f60190s = (TextView) findViewById(C5388R.id.status_textview);
        this.f60187p.setAdapter((ListAdapter) this.f60176d);
        this.f60190s.setText(m53639a());
        this.f60190s.setTypeface(Typeface.DEFAULT_BOLD);
        this.f60189r.setOnClickListener(this);
        ShapeDrawable shapeDrawable = new ShapeDrawable();
        shapeDrawable.setPadding(0, 10, 0, 0);
        shapeDrawable.getPaint().setColor(-1);
        shapeDrawable.getPaint().setShadowLayer(10, 0.0f, -10, 855638016);
        shapeDrawable.setShape(new RectShape());
        LayerDrawable layerDrawable = new LayerDrawable(new Drawable[]{shapeDrawable});
        layerDrawable.setLayerInset(0, 0, 10, 0, 0);
        this.f60188q.setBackground(layerDrawable);
    }

    @Override // com.applovin.impl.AbstractActivityC4910re, android.app.Activity
    protected void onDestroy() {
        super.onDestroy();
        if (this.f60175c != null) {
            this.f60173a.m52070k0().m53591a(this.f60186o);
        }
        MaxAdView maxAdView = this.f60177f;
        if (maxAdView != null) {
            maxAdView.destroy();
        }
        MaxInterstitialAd maxInterstitialAd = this.f60178g;
        if (maxInterstitialAd != null) {
            maxInterstitialAd.destroy();
        }
        MaxAppOpenAd maxAppOpenAd = this.f60179h;
        if (maxAppOpenAd != null) {
            maxAppOpenAd.destroy();
        }
        MaxRewardedInterstitialAd maxRewardedInterstitialAd = this.f60180i;
        if (maxRewardedInterstitialAd != null) {
            maxRewardedInterstitialAd.destroy();
        }
        MaxRewardedAd maxRewardedAd = this.f60181j;
        if (maxRewardedAd != null) {
            maxRewardedAd.destroy();
        }
        MaxNativeAdLoader maxNativeAdLoader = this.f60183l;
        if (maxNativeAdLoader != null) {
            MaxAd maxAd = this.f60184m;
            if (maxAd != null) {
                maxNativeAdLoader.destroy(maxAd);
            }
            this.f60183l.destroy();
        }
    }

    @Override // com.applovin.mediation.MaxRewardedAdListener
    public void onUserRewarded(@NonNull MaxAd maxAd, @NonNull MaxReward maxReward) {
        AbstractC5325yp.m54227a("onUserRewarded", maxAd, this);
    }
}
