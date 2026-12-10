package com.kursx.smartbook.settings;

import android.app.Dialog;
import android.content.DialogInterface;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.view.Window;
import android.widget.Button;
import android.widget.FrameLayout;
import android.widget.ProgressBar;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.p504lifecycle.LifecycleOwner;
import androidx.p504lifecycle.LifecycleOwnerKt;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.viewbinding.ViewBinding;
import by.kirich1409.viewbindingdelegate.FragmentViewBindings;
import by.kirich1409.viewbindingdelegate.ViewBindingProperty;
import by.kirich1409.viewbindingdelegate.internal.UtilsKt;
import com.google.android.material.card.MaterialCardView;
import com.json.C13832nb;
import com.kursx.smartbook.ads.Ads;
import com.kursx.smartbook.ads.banner.BannerAds;
import com.kursx.smartbook.ads.video.VideoAdsManager;
import com.kursx.smartbook.common.Analytics;
import com.kursx.smartbook.common.RemoteConfig;
import com.kursx.smartbook.common.files.FilesManager;
import com.kursx.smartbook.prefs.KeyValue;
import com.kursx.smartbook.prefs.Preferences;
import com.kursx.smartbook.prefs.SBKey;
import com.kursx.smartbook.reader.ReaderActivity;
import com.kursx.smartbook.reader.controllers.ReaderViewController;
import com.kursx.smartbook.settings.adapter.SettingItem;
import com.kursx.smartbook.settings.adapter.SettingsAdapter;
import com.kursx.smartbook.settings.databinding.FragmentQuickSettingsBinding;
import com.kursx.smartbook.settings.p222vm.event.SettingsUiEvent;
import com.kursx.smartbook.shared.LanguageSpinnerAdapter;
import com.kursx.smartbook.shared.LanguageStorage;
import com.kursx.smartbook.shared.QuestionLinksImpl;
import com.kursx.smartbook.shared.UserBackgroundDrawer;
import com.kursx.smartbook.shared.extensions.ExtensionsKt;
import com.kursx.smartbook.shared.extensions.ViewExtensionsKt;
import com.kursx.smartbook.shared.preferences.Colors;
import com.kursx.smartbook.shared.routing.Router;
import com.kursx.smartbook.shared.view.DropDown;
import com.kursx.smartbook.strings.StringRes;
import com.kursx.smartbook.strings.StringResKt;
import com.mbridge.msdk.MBridgeConstans;
import com.mbridge.msdk.foundation.entity.AbstractC16378b;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode;
import dagger.hilt.android.AndroidEntryPoint;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Date;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.reflect.KProperty;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;

/* JADX INFO: loaded from: classes9.dex */
@StabilityInferred
@Metadata(m150670d1 = {"\u0000\u0090\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\t\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u0017\u0010\n\u001a\u00020\t2\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\f\u001a\u00020\tH\u0016¢\u0006\u0004\b\f\u0010\u0003J!\u0010\u0011\u001a\u00020\t2\u0006\u0010\u000e\u001a\u00020\r2\b\u0010\u0010\u001a\u0004\u0018\u00010\u000fH\u0016¢\u0006\u0004\b\u0011\u0010\u0012R\"\u0010\u001a\u001a\u00020\u00138\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017\"\u0004\b\u0018\u0010\u0019R\"\u0010\"\u001a\u00020\u001b8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u001e\u0010\u001f\"\u0004\b \u0010!R\"\u0010*\u001a\u00020#8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b$\u0010%\u001a\u0004\b&\u0010'\"\u0004\b(\u0010)R\"\u00102\u001a\u00020+8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b,\u0010-\u001a\u0004\b.\u0010/\"\u0004\b0\u00101R\"\u0010:\u001a\u0002038\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b4\u00105\u001a\u0004\b6\u00107\"\u0004\b8\u00109R\"\u0010B\u001a\u00020;8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b<\u0010=\u001a\u0004\b>\u0010?\"\u0004\b@\u0010AR\"\u0010J\u001a\u00020C8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\bD\u0010E\u001a\u0004\bF\u0010G\"\u0004\bH\u0010IR\"\u0010R\u001a\u00020K8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\bL\u0010M\u001a\u0004\bN\u0010O\"\u0004\bP\u0010QR\"\u0010Z\u001a\u00020S8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\bT\u0010U\u001a\u0004\bV\u0010W\"\u0004\bX\u0010YR\"\u0010b\u001a\u00020[8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b\\\u0010]\u001a\u0004\b^\u0010_\"\u0004\b`\u0010aR\"\u0010j\u001a\u00020c8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\bd\u0010e\u001a\u0004\bf\u0010g\"\u0004\bh\u0010iR\u001b\u0010p\u001a\u00020k8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bl\u0010m\u001a\u0004\bn\u0010oR\u0016\u0010s\u001a\u00020\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bq\u0010r¨\u0006t"}, m150671d2 = {"Lcom/kursx/smartbook/settings/QuickSettingsFragment;", "Lcom/google/android/material/bottomsheet/BottomSheetDialogFragment;", "<init>", "()V", "", "s0", "()Z", "Landroid/content/DialogInterface;", "dialog", "", "onDismiss", "(Landroid/content/DialogInterface;)V", "onStart", "Landroid/view/View;", MBridgeConstans.DYNAMIC_VIEW_KEY_VIEW, "Landroid/os/Bundle;", "savedInstanceState", "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "Lcom/kursx/smartbook/ads/Ads;", "h", "Lcom/kursx/smartbook/ads/Ads;", "g0", "()Lcom/kursx/smartbook/ads/Ads;", "setAds", "(Lcom/kursx/smartbook/ads/Ads;)V", AbstractC16378b.JSON_KEY_ADS, "Lcom/kursx/smartbook/common/RemoteConfig;", "i", "Lcom/kursx/smartbook/common/RemoteConfig;", "getRemoteConfig", "()Lcom/kursx/smartbook/common/RemoteConfig;", "setRemoteConfig", "(Lcom/kursx/smartbook/common/RemoteConfig;)V", "remoteConfig", "Lcom/kursx/smartbook/common/Analytics;", "j", "Lcom/kursx/smartbook/common/Analytics;", "h0", "()Lcom/kursx/smartbook/common/Analytics;", "setAnalytics", "(Lcom/kursx/smartbook/common/Analytics;)V", "analytics", "Lcom/kursx/smartbook/shared/LanguageStorage;", CampaignEx.JSON_KEY_AD_K, "Lcom/kursx/smartbook/shared/LanguageStorage;", "l0", "()Lcom/kursx/smartbook/shared/LanguageStorage;", "setLanguageStorage", "(Lcom/kursx/smartbook/shared/LanguageStorage;)V", "languageStorage", "Lcom/kursx/smartbook/ads/video/VideoAdsManager;", "l", "Lcom/kursx/smartbook/ads/video/VideoAdsManager;", "o0", "()Lcom/kursx/smartbook/ads/video/VideoAdsManager;", "setVideoAdsManager", "(Lcom/kursx/smartbook/ads/video/VideoAdsManager;)V", "videoAdsManager", "Lcom/kursx/smartbook/prefs/Preferences;", "m", "Lcom/kursx/smartbook/prefs/Preferences;", "m0", "()Lcom/kursx/smartbook/prefs/Preferences;", "setPrefs", "(Lcom/kursx/smartbook/prefs/Preferences;)V", "prefs", "Lcom/kursx/smartbook/common/files/FilesManager;", C13832nb.f102296q, "Lcom/kursx/smartbook/common/files/FilesManager;", "k0", "()Lcom/kursx/smartbook/common/files/FilesManager;", "setFilesManager", "(Lcom/kursx/smartbook/common/files/FilesManager;)V", "filesManager", "Lcom/kursx/smartbook/shared/preferences/Colors;", "o", "Lcom/kursx/smartbook/shared/preferences/Colors;", "j0", "()Lcom/kursx/smartbook/shared/preferences/Colors;", "setColors", "(Lcom/kursx/smartbook/shared/preferences/Colors;)V", "colors", "Lcom/kursx/smartbook/shared/routing/Router;", TtmlNode.TAG_P, "Lcom/kursx/smartbook/shared/routing/Router;", "n0", "()Lcom/kursx/smartbook/shared/routing/Router;", "setRouter", "(Lcom/kursx/smartbook/shared/routing/Router;)V", "router", "Lcom/kursx/smartbook/settings/adapter/SettingsAdapter;", CampaignEx.JSON_KEY_AD_Q, "Lcom/kursx/smartbook/settings/adapter/SettingsAdapter;", "f0", "()Lcom/kursx/smartbook/settings/adapter/SettingsAdapter;", "setAdapter", "(Lcom/kursx/smartbook/settings/adapter/SettingsAdapter;)V", "adapter", "Lcom/kursx/smartbook/shared/QuestionLinksImpl;", "r", "Lcom/kursx/smartbook/shared/QuestionLinksImpl;", "getQuestionLinks", "()Lcom/kursx/smartbook/shared/QuestionLinksImpl;", "setQuestionLinks", "(Lcom/kursx/smartbook/shared/QuestionLinksImpl;)V", "questionLinks", "Lcom/kursx/smartbook/settings/databinding/FragmentQuickSettingsBinding;", "s", "Lby/kirich1409/viewbindingdelegate/ViewBindingProperty;", "i0", "()Lcom/kursx/smartbook/settings/databinding/FragmentQuickSettingsBinding;", "binding", "t", "Z", "needRefresh", "settings_release"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
@AndroidEntryPoint
@SourceDebugExtension
public final class QuickSettingsFragment extends Hilt_QuickSettingsFragment {

    /* JADX INFO: renamed from: u */
    static final /* synthetic */ KProperty[] f115258u = {Reflection.m151775j(new PropertyReference1Impl(QuickSettingsFragment.class, "binding", "getBinding()Lcom/kursx/smartbook/settings/databinding/FragmentQuickSettingsBinding;", 0))};

    /* JADX INFO: renamed from: v */
    public static final int f115259v = 8;

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    public Ads ads;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    public RemoteConfig remoteConfig;

    /* JADX INFO: renamed from: j, reason: from kotlin metadata */
    public Analytics analytics;

    /* JADX INFO: renamed from: k, reason: from kotlin metadata */
    public LanguageStorage languageStorage;

    /* JADX INFO: renamed from: l, reason: from kotlin metadata */
    public VideoAdsManager videoAdsManager;

    /* JADX INFO: renamed from: m, reason: from kotlin metadata */
    public Preferences prefs;

    /* JADX INFO: renamed from: n, reason: from kotlin metadata */
    public FilesManager filesManager;

    /* JADX INFO: renamed from: o, reason: from kotlin metadata */
    public Colors colors;

    /* JADX INFO: renamed from: p, reason: from kotlin metadata */
    public Router router;

    /* JADX INFO: renamed from: q, reason: from kotlin metadata */
    public SettingsAdapter adapter;

    /* JADX INFO: renamed from: r, reason: from kotlin metadata */
    public QuestionLinksImpl questionLinks;

    /* JADX INFO: renamed from: s, reason: from kotlin metadata */
    private final ViewBindingProperty binding;

    /* JADX INFO: renamed from: t, reason: from kotlin metadata */
    private boolean needRefresh;

    public QuickSettingsFragment() {
        super(R.layout.f115431r);
        this.binding = FragmentViewBindings.m42712e(this, new Function1<QuickSettingsFragment, FragmentQuickSettingsBinding>() { // from class: com.kursx.smartbook.settings.QuickSettingsFragment$special$$inlined$viewBindingFragment$default$1
            @Override // kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final ViewBinding invoke(Fragment fragment) {
                Intrinsics.m151744j(fragment, "fragment");
                return FragmentQuickSettingsBinding.m107220a(fragment.requireView());
            }
        }, UtilsKt.m42738a());
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: i0 */
    public final FragmentQuickSettingsBinding m106668i0() {
        return (FragmentQuickSettingsBinding) this.binding.getValue(this, f115258u[0]);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: p0 */
    public static final Unit m106669p0(QuickSettingsFragment quickSettingsFragment, SettingsUiEvent event) {
        Intrinsics.m151744j(event, "event");
        if (event instanceof SettingsUiEvent.OpenLink) {
            Router.DefaultImpls.m108933b(quickSettingsFragment.m106681n0(), ((SettingsUiEvent.OpenLink) event).getLink(), null, 2, null);
        } else if (event instanceof SettingsUiEvent.BooleanPreferenceChanged) {
            SettingsUiEvent.BooleanPreferenceChanged booleanPreferenceChanged = (SettingsUiEvent.BooleanPreferenceChanged) event;
            quickSettingsFragment.m106680m0().m104932D(booleanPreferenceChanged.getSbKey(), booleanPreferenceChanged.getValue());
            quickSettingsFragment.needRefresh = true;
        } else if (event instanceof SettingsUiEvent.ItemChanged) {
            ArrayList data = quickSettingsFragment.m106674f0().getData();
            SettingsUiEvent.ItemChanged itemChanged = (SettingsUiEvent.ItemChanged) event;
            int i3 = itemChanged.getCom.ironsource.v8.h.L java.lang.String();
            Object obj = quickSettingsFragment.m106674f0().getData().get(itemChanged.getCom.ironsource.v8.h.L java.lang.String());
            Intrinsics.m151742h(obj, "null cannot be cast to non-null type com.kursx.smartbook.settings.adapter.SettingItem.ValueItem");
            data.set(i3, ((SettingItem.ValueItem) obj).mo106790a(itemChanged.getValue()));
            quickSettingsFragment.m106674f0().notifyItemChanged(itemChanged.getCom.ironsource.v8.h.L java.lang.String());
            quickSettingsFragment.needRefresh = true;
        } else if (event instanceof SettingsUiEvent.SwitchItemChanged) {
            SettingsUiEvent.SwitchItemChanged switchItemChanged = (SettingsUiEvent.SwitchItemChanged) event;
            Object obj2 = quickSettingsFragment.m106674f0().getData().get(switchItemChanged.getCom.ironsource.v8.h.L java.lang.String());
            Intrinsics.m151742h(obj2, "null cannot be cast to non-null type com.kursx.smartbook.settings.adapter.SettingItem.Switch");
            quickSettingsFragment.m106680m0().m104963z(((SettingItem.Switch) obj2).getKeyValue(), switchItemChanged.getChecked());
            ArrayList data2 = quickSettingsFragment.m106674f0().getData();
            int i4 = switchItemChanged.getCom.ironsource.v8.h.L java.lang.String();
            Object obj3 = quickSettingsFragment.m106674f0().getData().get(switchItemChanged.getCom.ironsource.v8.h.L java.lang.String());
            Intrinsics.m151742h(obj3, "null cannot be cast to non-null type com.kursx.smartbook.settings.adapter.SettingItem.ValueItem");
            data2.set(i4, ((SettingItem.ValueItem) obj3).mo106790a(Boolean.valueOf(switchItemChanged.getChecked())));
            quickSettingsFragment.m106674f0().notifyItemChanged(switchItemChanged.getCom.ironsource.v8.h.L java.lang.String());
            quickSettingsFragment.needRefresh = true;
        }
        return Unit.f175455a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: q0 */
    public static final Unit m106670q0(QuickSettingsFragment quickSettingsFragment, Ref.ObjectRef objectRef, String language) {
        Intrinsics.m151744j(language, "language");
        FragmentActivity fragmentActivityRequireActivity = quickSettingsFragment.requireActivity();
        Intrinsics.m151742h(fragmentActivityRequireActivity, "null cannot be cast to non-null type com.kursx.smartbook.reader.ReaderActivity");
        ReaderViewController viewController = ((ReaderActivity) fragmentActivityRequireActivity).getViewController();
        if (viewController != null) {
            viewController.m105330J((String) objectRef.f175969b);
        }
        objectRef.f175969b = language;
        return Unit.f175455a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: r0 */
    public static final void m106671r0(QuickSettingsFragment quickSettingsFragment, View view) {
        quickSettingsFragment.m106676h0().mo101014a("SHOW_DISABLE_ADS_VIDEO", new Pair[0]);
        if (quickSettingsFragment.m106672s0()) {
            return;
        }
        ProgressBar progress = quickSettingsFragment.m106668i0().f116074c;
        Intrinsics.m151743i(progress, "progress");
        ViewExtensionsKt.m108797r(progress);
        Button quickSettingsAds = quickSettingsFragment.m106668i0().f116075d;
        Intrinsics.m151743i(quickSettingsAds, "quickSettingsAds");
        ViewExtensionsKt.m108795p(quickSettingsAds);
        LifecycleOwner viewLifecycleOwner = quickSettingsFragment.getViewLifecycleOwner();
        Intrinsics.m151743i(viewLifecycleOwner, "getViewLifecycleOwner(...)");
        BuildersKt__Builders_commonKt.m158294d(LifecycleOwnerKt.m31350a(viewLifecycleOwner), EmptyCoroutineContext.f175698b, null, new C15359xf004a78(quickSettingsFragment.m106682o0().getVideoAvailable(), null, quickSettingsFragment), 2, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: s0 */
    public final boolean m106672s0() {
        FragmentActivity fragmentActivityRequireActivity = requireActivity();
        Intrinsics.m151742h(fragmentActivityRequireActivity, "null cannot be cast to non-null type com.kursx.smartbook.reader.ReaderActivity");
        final ReaderActivity readerActivity = (ReaderActivity) fragmentActivityRequireActivity;
        boolean zM100123e = m106682o0().m100123e(false, new Function0() { // from class: com.kursx.smartbook.settings.g
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return QuickSettingsFragment.m106673t0(this.f116157b, readerActivity);
            }
        });
        if (zM100123e) {
            dismiss();
        }
        return zM100123e;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: t0 */
    public static final Unit m106673t0(QuickSettingsFragment quickSettingsFragment, ReaderActivity readerActivity) {
        Calendar calendar = Calendar.getInstance();
        calendar.add(5, -1);
        Date time = calendar.getTime();
        Intrinsics.m151743i(time, "getTime(...)");
        String strM108731c = ExtensionsKt.m108731c(time);
        Preferences preferencesM106680m0 = quickSettingsFragment.m106680m0();
        SBKey.LAST_ADS_SHOW_DATE last_ads_show_date = SBKey.LAST_ADS_SHOW_DATE.f112609c;
        if (Intrinsics.m151739e(preferencesM106680m0.m104947h(last_ads_show_date, ""), strM108731c)) {
            quickSettingsFragment.m106680m0().m104931C(SBKey.LAST_ADS_OFFER_DATE.f112608c, ExtensionsKt.m108731c(new Date()));
        }
        quickSettingsFragment.m106680m0().m104931C(last_ads_show_date, ExtensionsKt.m108731c(new Date()));
        Calendar calendar2 = Calendar.getInstance();
        calendar2.add(6, 1);
        Date time2 = calendar2.getTime();
        Intrinsics.m151743i(time2, "getTime(...)");
        quickSettingsFragment.m106680m0().m104931C(SBKey.ADS_DISABLED_TO.f112567c, ExtensionsKt.m108732d(time2));
        View viewFindViewById = readerActivity.findViewById(com.kursx.smartbook.ads.R.id.f105692a);
        Intrinsics.m151743i(viewFindViewById, "findViewById(...)");
        FrameLayout frameLayout = (FrameLayout) viewFindViewById;
        ViewExtensionsKt.m108795p(frameLayout);
        BannerAds.m100091e(readerActivity.m105101U0(), frameLayout, false, 2, null);
        return Unit.f175455a;
    }

    /* JADX INFO: renamed from: f0 */
    public final SettingsAdapter m106674f0() {
        SettingsAdapter settingsAdapter = this.adapter;
        if (settingsAdapter != null) {
            return settingsAdapter;
        }
        Intrinsics.m151734B("adapter");
        return null;
    }

    /* JADX INFO: renamed from: g0 */
    public final Ads m106675g0() {
        Ads ads = this.ads;
        if (ads != null) {
            return ads;
        }
        Intrinsics.m151734B(AbstractC16378b.JSON_KEY_ADS);
        return null;
    }

    /* JADX INFO: renamed from: h0 */
    public final Analytics m106676h0() {
        Analytics analytics = this.analytics;
        if (analytics != null) {
            return analytics;
        }
        Intrinsics.m151734B("analytics");
        return null;
    }

    /* JADX INFO: renamed from: j0 */
    public final Colors m106677j0() {
        Colors colors = this.colors;
        if (colors != null) {
            return colors;
        }
        Intrinsics.m151734B("colors");
        return null;
    }

    /* JADX INFO: renamed from: k0 */
    public final FilesManager m106678k0() {
        FilesManager filesManager = this.filesManager;
        if (filesManager != null) {
            return filesManager;
        }
        Intrinsics.m151734B("filesManager");
        return null;
    }

    /* JADX INFO: renamed from: l0 */
    public final LanguageStorage m106679l0() {
        LanguageStorage languageStorage = this.languageStorage;
        if (languageStorage != null) {
            return languageStorage;
        }
        Intrinsics.m151734B("languageStorage");
        return null;
    }

    /* JADX INFO: renamed from: m0 */
    public final Preferences m106680m0() {
        Preferences preferences = this.prefs;
        if (preferences != null) {
            return preferences;
        }
        Intrinsics.m151734B("prefs");
        return null;
    }

    /* JADX INFO: renamed from: n0 */
    public final Router m106681n0() {
        Router router = this.router;
        if (router != null) {
            return router;
        }
        Intrinsics.m151734B("router");
        return null;
    }

    /* JADX INFO: renamed from: o0 */
    public final VideoAdsManager m106682o0() {
        VideoAdsManager videoAdsManager = this.videoAdsManager;
        if (videoAdsManager != null) {
            return videoAdsManager;
        }
        Intrinsics.m151734B("videoAdsManager");
        return null;
    }

    @Override // androidx.fragment.app.DialogFragment, android.content.DialogInterface.OnDismissListener
    public void onDismiss(DialogInterface dialog) {
        Intrinsics.m151744j(dialog, "dialog");
        super.onDismiss(dialog);
        if (this.needRefresh) {
            FragmentActivity fragmentActivityRequireActivity = requireActivity();
            fragmentActivityRequireActivity.finish();
            Router routerM106681n0 = m106681n0();
            Intent intentPutExtras = new Intent(fragmentActivityRequireActivity, (Class<?>) ReaderActivity.class).putExtras(fragmentActivityRequireActivity.getIntent());
            Intrinsics.m151743i(intentPutExtras, "putExtras(...)");
            Router.DefaultImpls.m108937f(routerM106681n0, intentPutExtras, false, 2, null);
        }
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onStart() {
        Window window;
        super.onStart();
        Dialog dialog = getDialog();
        if (dialog == null || (window = dialog.getWindow()) == null) {
            return;
        }
        window.clearFlags(2);
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle savedInstanceState) {
        Intrinsics.m151744j(view, "view");
        m106682o0().m100122d();
        UserBackgroundDrawer.f118037a.m108581b(view, m106678k0(), m106680m0(), m106677j0());
        Preferences preferencesM106680m0 = m106680m0();
        MaterialCardView root = m106668i0().getRoot();
        Intrinsics.m151743i(root, "getRoot(...)");
        new ThemeLayout(preferencesM106680m0, root, m106677j0());
        m106668i0().f116076e.setLayoutManager(new LinearLayoutManager(requireContext()));
        Function1 function1 = new Function1() { // from class: com.kursx.smartbook.settings.h
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return QuickSettingsFragment.m106669p0(this.f116159b, (SettingsUiEvent) obj);
            }
        };
        SettingsAdapter settingsAdapterM106674f0 = m106674f0();
        KeyValue.Companion companion = KeyValue.INSTANCE;
        settingsAdapterM106674f0.m106868y(CollectionsKt.m151036h(new SettingItem.Switch(companion.m104909i(), m106680m0().m104949j(companion.m104909i()), com.kursx.smartbook.shared.R.string.f117703b, 0, null, null, null, null, function1, 248, null), new SettingItem.Switch(companion.m104914n(), m106680m0().m104949j(companion.m104914n()), com.kursx.smartbook.shared.R.string.f117891v4, 0, null, null, null, null, function1, 248, null), new SettingItem.Switch(companion.m104920t(), m106680m0().m104949j(companion.m104920t()), com.kursx.smartbook.shared.R.string.f117912x7, 0, null, null, null, null, function1, 248, null)));
        m106668i0().f116076e.setAdapter(m106674f0());
        Button quickSettingsAds = m106668i0().f116075d;
        Intrinsics.m151743i(quickSettingsAds, "quickSettingsAds");
        quickSettingsAds.setVisibility(m106675g0().m100073f() ? 0 : 8);
        final Ref.ObjectRef objectRef = new Ref.ObjectRef();
        objectRef.f175969b = m106680m0().m104959v();
        LanguageSpinnerAdapter.Companion companion2 = LanguageSpinnerAdapter.INSTANCE;
        Router routerM106681n0 = m106681n0();
        Preferences preferencesM106680m1 = m106680m0();
        DropDown translationLanguage = m106668i0().f116078g;
        Intrinsics.m151743i(translationLanguage, "translationLanguage");
        companion2.m108331r(routerM106681n0, preferencesM106680m1, translationLanguage, m106679l0(), (48 & 16) != 0, (48 & 32) != 0 ? false : false, (48 & 64) != 0 ? null : new Function1() { // from class: com.kursx.smartbook.settings.i
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return QuickSettingsFragment.m106670q0(this.f116160b, objectRef, (String) obj);
            }
        });
        m106668i0().f116075d.setText(StringResKt.m109984b(StringRes.turn_off_ads_day, new Object[0]));
        m106668i0().f116075d.setOnClickListener(new View.OnClickListener() { // from class: com.kursx.smartbook.settings.j
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                QuickSettingsFragment.m106671r0(this.f116162b, view2);
            }
        });
        if (m106675g0().m100073f()) {
            return;
        }
        Button quickSettingsAds2 = m106668i0().f116075d;
        Intrinsics.m151743i(quickSettingsAds2, "quickSettingsAds");
        ViewExtensionsKt.m108795p(quickSettingsAds2);
    }
}
