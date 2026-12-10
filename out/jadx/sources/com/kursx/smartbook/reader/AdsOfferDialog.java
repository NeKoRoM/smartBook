package com.kursx.smartbook.reader;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.CheckBox;
import android.widget.CompoundButton;
import android.widget.FrameLayout;
import androidx.fragment.app.FragmentActivity;
import com.json.C13467f5;
import com.json.C13832nb;
import com.kursx.smartbook.ads.Ads;
import com.kursx.smartbook.ads.banner.BannerAds;
import com.kursx.smartbook.ads.video.VideoAdsManager;
import com.kursx.smartbook.common.RemoteConfig;
import com.kursx.smartbook.prefs.Preferences;
import com.kursx.smartbook.prefs.SBKey;
import com.kursx.smartbook.shared.AnalyticsImpl;
import com.kursx.smartbook.shared.DestinationActivity;
import com.kursx.smartbook.shared.Product;
import com.kursx.smartbook.shared.RegionManagerImpl;
import com.kursx.smartbook.shared.extensions.ExtensionsKt;
import com.kursx.smartbook.shared.extensions.ViewExtensionsKt;
import com.kursx.smartbook.shared.routing.Router;
import com.kursx.smartbook.strings.StringRes;
import com.kursx.smartbook.strings.StringResKt;
import com.mbridge.msdk.MBridgeConstans;
import com.mbridge.msdk.foundation.entity.AbstractC16378b;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import dagger.hilt.android.AndroidEntryPoint;
import java.util.Calendar;
import java.util.Date;
import kotlin.Metadata;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(m150670d1 = {"\u0000X\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\b\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J!\u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0016¢\u0006\u0004\b\t\u0010\nR\"\u0010\u0012\u001a\u00020\u000b8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b\f\u0010\r\u001a\u0004\b\u000e\u0010\u000f\"\u0004\b\u0010\u0010\u0011R\"\u0010\u001a\u001a\u00020\u00138\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017\"\u0004\b\u0018\u0010\u0019R\"\u0010\"\u001a\u00020\u001b8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u001e\u0010\u001f\"\u0004\b \u0010!R\"\u0010*\u001a\u00020#8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b$\u0010%\u001a\u0004\b&\u0010'\"\u0004\b(\u0010)R\"\u00102\u001a\u00020+8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b,\u0010-\u001a\u0004\b.\u0010/\"\u0004\b0\u00101R\"\u0010:\u001a\u0002038\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b4\u00105\u001a\u0004\b6\u00107\"\u0004\b8\u00109R\"\u0010B\u001a\u00020;8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b<\u0010=\u001a\u0004\b>\u0010?\"\u0004\b@\u0010A¨\u0006C"}, m150671d2 = {"Lcom/kursx/smartbook/reader/AdsOfferDialog;", "Lcom/google/android/material/bottomsheet/BottomSheetDialogFragment;", "<init>", "()V", "Landroid/view/View;", MBridgeConstans.DYNAMIC_VIEW_KEY_VIEW, "Landroid/os/Bundle;", "savedInstanceState", "", "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "Lcom/kursx/smartbook/ads/video/VideoAdsManager;", "h", "Lcom/kursx/smartbook/ads/video/VideoAdsManager;", "j0", "()Lcom/kursx/smartbook/ads/video/VideoAdsManager;", "setVideoAdsManager", "(Lcom/kursx/smartbook/ads/video/VideoAdsManager;)V", "videoAdsManager", "Lcom/kursx/smartbook/prefs/Preferences;", "i", "Lcom/kursx/smartbook/prefs/Preferences;", "f0", "()Lcom/kursx/smartbook/prefs/Preferences;", "setPrefs", "(Lcom/kursx/smartbook/prefs/Preferences;)V", "prefs", "Lcom/kursx/smartbook/shared/routing/Router;", "j", "Lcom/kursx/smartbook/shared/routing/Router;", "i0", "()Lcom/kursx/smartbook/shared/routing/Router;", "setRouter", "(Lcom/kursx/smartbook/shared/routing/Router;)V", "router", "Lcom/kursx/smartbook/common/RemoteConfig;", CampaignEx.JSON_KEY_AD_K, "Lcom/kursx/smartbook/common/RemoteConfig;", "h0", "()Lcom/kursx/smartbook/common/RemoteConfig;", "setRemoteConfig", "(Lcom/kursx/smartbook/common/RemoteConfig;)V", "remoteConfig", "Lcom/kursx/smartbook/shared/RegionManagerImpl;", "l", "Lcom/kursx/smartbook/shared/RegionManagerImpl;", "g0", "()Lcom/kursx/smartbook/shared/RegionManagerImpl;", "setRegionManager", "(Lcom/kursx/smartbook/shared/RegionManagerImpl;)V", "regionManager", "Lcom/kursx/smartbook/shared/AnalyticsImpl;", "m", "Lcom/kursx/smartbook/shared/AnalyticsImpl;", "e0", "()Lcom/kursx/smartbook/shared/AnalyticsImpl;", "setAnalytics", "(Lcom/kursx/smartbook/shared/AnalyticsImpl;)V", "analytics", "Lcom/kursx/smartbook/ads/Ads;", C13832nb.f102296q, "Lcom/kursx/smartbook/ads/Ads;", "getAds", "()Lcom/kursx/smartbook/ads/Ads;", "setAds", "(Lcom/kursx/smartbook/ads/Ads;)V", AbstractC16378b.JSON_KEY_ADS, "reader_release"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
@AndroidEntryPoint
@SourceDebugExtension
public final class AdsOfferDialog extends Hilt_AdsOfferDialog {

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    public VideoAdsManager videoAdsManager;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    public Preferences prefs;

    /* JADX INFO: renamed from: j, reason: from kotlin metadata */
    public Router router;

    /* JADX INFO: renamed from: k, reason: from kotlin metadata */
    public RemoteConfig remoteConfig;

    /* JADX INFO: renamed from: l, reason: from kotlin metadata */
    public RegionManagerImpl regionManager;

    /* JADX INFO: renamed from: m, reason: from kotlin metadata */
    public AnalyticsImpl analytics;

    /* JADX INFO: renamed from: n, reason: from kotlin metadata */
    public Ads ads;

    public AdsOfferDialog() {
        super(com.kursx.smartbook.ads.R.layout.f105697a);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: k0 */
    public static final void m105000k0(AdsOfferDialog adsOfferDialog, CompoundButton compoundButton, boolean z2) {
        if (!z2) {
            adsOfferDialog.m105006f0().m104937I(SBKey.LAST_ADS_OFFER_DATE.f112608c);
            return;
        }
        adsOfferDialog.m105005e0().mo101014a("ADS_OFFER_CLICK", TuplesKt.m150704a("button", "checkBox"));
        Calendar calendar = Calendar.getInstance();
        calendar.add(1, 1);
        Preferences preferencesM105006f0 = adsOfferDialog.m105006f0();
        SBKey.LAST_ADS_OFFER_DATE last_ads_offer_date = SBKey.LAST_ADS_OFFER_DATE.f112608c;
        Date time = calendar.getTime();
        Intrinsics.m151743i(time, "getTime(...)");
        preferencesM105006f0.m104931C(last_ads_offer_date, ExtensionsKt.m108731c(time));
        adsOfferDialog.dismiss();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: l0 */
    public static final Unit m105001l0(AdsOfferDialog adsOfferDialog, View it) {
        Intrinsics.m151744j(it, "it");
        adsOfferDialog.dismiss();
        adsOfferDialog.m105005e0().mo101014a("ADS_OFFER_CLICK", TuplesKt.m150704a("button", CampaignEx.JSON_NATIVE_VIDEO_CLOSE));
        return Unit.f175455a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: m0 */
    public static final void m105002m0(final AdsOfferDialog adsOfferDialog, View view) {
        FragmentActivity fragmentActivityRequireActivity = adsOfferDialog.requireActivity();
        Intrinsics.m151742h(fragmentActivityRequireActivity, "null cannot be cast to non-null type com.kursx.smartbook.reader.ReaderActivity");
        final ReaderActivity readerActivity = (ReaderActivity) fragmentActivityRequireActivity;
        adsOfferDialog.m105010j0().m100123e(false, new Function0() { // from class: com.kursx.smartbook.reader.e
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return AdsOfferDialog.m105003n0(this.f113339b, readerActivity);
            }
        });
        adsOfferDialog.dismiss();
        adsOfferDialog.m105005e0().mo101014a("ADS_OFFER_CLICK", TuplesKt.m150704a("button", C13467f5.f100134u));
        AnalyticsImpl.m108162g(adsOfferDialog.m105005e0(), "SHOW_DISABLE_ADS_VIDEO", null, 2, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: n0 */
    public static final Unit m105003n0(AdsOfferDialog adsOfferDialog, ReaderActivity readerActivity) {
        Calendar calendar = Calendar.getInstance();
        calendar.add(6, 1);
        Date time = calendar.getTime();
        Intrinsics.m151743i(time, "getTime(...)");
        adsOfferDialog.m105006f0().m104931C(SBKey.ADS_DISABLED_TO.f112567c, ExtensionsKt.m108732d(time));
        View viewFindViewById = readerActivity.findViewById(com.kursx.smartbook.ads.R.id.f105692a);
        Intrinsics.m151743i(viewFindViewById, "findViewById(...)");
        FrameLayout frameLayout = (FrameLayout) viewFindViewById;
        ViewExtensionsKt.m108795p(frameLayout);
        BannerAds.m100091e(readerActivity.m105101U0(), frameLayout, false, 2, null);
        return Unit.f175455a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: o0 */
    public static final void m105004o0(AdsOfferDialog adsOfferDialog, View view) {
        Router.DefaultImpls.m108934c(adsOfferDialog.m105009i0(), new DestinationActivity.Store(Product.ADS), null, false, false, null, 30, null);
        adsOfferDialog.m105005e0().mo101014a("ADS_OFFER_CLICK", TuplesKt.m150704a("button", "store"));
    }

    /* JADX INFO: renamed from: e0 */
    public final AnalyticsImpl m105005e0() {
        AnalyticsImpl analyticsImpl = this.analytics;
        if (analyticsImpl != null) {
            return analyticsImpl;
        }
        Intrinsics.m151734B("analytics");
        return null;
    }

    /* JADX INFO: renamed from: f0 */
    public final Preferences m105006f0() {
        Preferences preferences = this.prefs;
        if (preferences != null) {
            return preferences;
        }
        Intrinsics.m151734B("prefs");
        return null;
    }

    /* JADX INFO: renamed from: g0 */
    public final RegionManagerImpl m105007g0() {
        RegionManagerImpl regionManagerImpl = this.regionManager;
        if (regionManagerImpl != null) {
            return regionManagerImpl;
        }
        Intrinsics.m151734B("regionManager");
        return null;
    }

    /* JADX INFO: renamed from: h0 */
    public final RemoteConfig m105008h0() {
        RemoteConfig remoteConfig = this.remoteConfig;
        if (remoteConfig != null) {
            return remoteConfig;
        }
        Intrinsics.m151734B("remoteConfig");
        return null;
    }

    /* JADX INFO: renamed from: i0 */
    public final Router m105009i0() {
        Router router = this.router;
        if (router != null) {
            return router;
        }
        Intrinsics.m151734B("router");
        return null;
    }

    /* JADX INFO: renamed from: j0 */
    public final VideoAdsManager m105010j0() {
        VideoAdsManager videoAdsManager = this.videoAdsManager;
        if (videoAdsManager != null) {
            return videoAdsManager;
        }
        Intrinsics.m151734B("videoAdsManager");
        return null;
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle savedInstanceState) {
        String strM104946g;
        Intrinsics.m151744j(view, "view");
        m105010j0().m100122d();
        Preferences preferencesM105006f0 = m105006f0();
        SBKey.LAST_ADS_OFFER_DATE last_ads_offer_date = SBKey.LAST_ADS_OFFER_DATE.f112608c;
        boolean zM151739e = Intrinsics.m151739e(Preferences.m104927l(preferencesM105006f0, last_ads_offer_date, null, 2, null), "");
        m105006f0().m104931C(last_ads_offer_date, ExtensionsKt.m108731c(new Date()));
        CheckBox checkBox = (CheckBox) view.findViewById(com.kursx.smartbook.ads.R.id.f105693b);
        Intrinsics.m151741g(checkBox);
        checkBox.setVisibility(!zM151739e ? 0 : 8);
        checkBox.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() { // from class: com.kursx.smartbook.reader.a
            @Override // android.widget.CompoundButton.OnCheckedChangeListener
            public final void onCheckedChanged(CompoundButton compoundButton, boolean z2) {
                AdsOfferDialog.m105000k0(this.f113016a, compoundButton, z2);
            }
        });
        ViewExtensionsKt.m108799t(view, com.kursx.smartbook.shared.R.id.f117423g, new Function1() { // from class: com.kursx.smartbook.reader.b
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return AdsOfferDialog.m105001l0(this.f113060b, (View) obj);
            }
        });
        View viewFindViewById = view.findViewById(com.kursx.smartbook.ads.R.id.f105695d);
        Intrinsics.m151743i(viewFindViewById, "findViewById(...)");
        Button button = (Button) viewFindViewById;
        View viewFindViewById2 = view.findViewById(com.kursx.smartbook.ads.R.id.f105696e);
        Intrinsics.m151743i(viewFindViewById2, "findViewById(...)");
        Button button2 = (Button) viewFindViewById2;
        button.setText(StringResKt.m109984b(StringRes.turn_off_ads_day, new Object[0]));
        button.setOnClickListener(new View.OnClickListener() { // from class: com.kursx.smartbook.reader.c
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                AdsOfferDialog.m105002m0(this.f113066b, view2);
            }
        });
        button2.setOnClickListener(new View.OnClickListener() { // from class: com.kursx.smartbook.reader.d
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                AdsOfferDialog.m105004o0(this.f113316b, view2);
            }
        });
        if (m105007g0().m108430j()) {
            strM104946g = m105008h0().mo101052b("yoo_subscription_month") + " ₽";
        } else {
            strM104946g = m105006f0().m104946g(Product.SUBSCRIPTION.mo108385b());
        }
        button2.setText(button2.getResources().getString(com.kursx.smartbook.shared.R.string.f117505F0, StringsKt.m157963J(strM104946g, ".00", "", false, 4, null)));
    }
}
