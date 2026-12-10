package com.kursx.smartbook.settings;

import android.content.Intent;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.view.View;
import android.widget.CompoundButton;
import androidx.appcompat.widget.SwitchCompat;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.content.ContextCompat;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentTransaction;
import androidx.p504lifecycle.LifecycleOwner;
import androidx.p504lifecycle.LifecycleOwnerKt;
import androidx.p507navigation.fragment.FragmentKt;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.view.OnBackPressedCallback;
import androidx.view.OnBackPressedDispatcher;
import androidx.view.result.ActivityResultCallback;
import androidx.view.result.ActivityResultLauncher;
import androidx.view.result.contract.ActivityResultContracts;
import androidx.viewbinding.ViewBinding;
import by.kirich1409.viewbindingdelegate.FragmentViewBindings;
import by.kirich1409.viewbindingdelegate.ViewBindingProperty;
import by.kirich1409.viewbindingdelegate.internal.UtilsKt;
import com.google.android.gms.common.Scopes;
import com.json.C13832nb;
import com.kursx.smartbook.auth.GoogleAuth;
import com.kursx.smartbook.auth.UserDialog;
import com.kursx.smartbook.common.UserDto;
import com.kursx.smartbook.p211db.repository.ReadingTimeRepository;
import com.kursx.smartbook.prefs.Preferences;
import com.kursx.smartbook.settings.databinding.FragmentSettingsBinding;
import com.kursx.smartbook.settings.subsettings.SubSettingItem;
import com.kursx.smartbook.settings.subsettings.SubSettingsAdapter;
import com.kursx.smartbook.shared.AnalyticsImpl;
import com.kursx.smartbook.shared.DestinationActivity;
import com.kursx.smartbook.shared.FirebaseRemoteConfig;
import com.kursx.smartbook.shared.LanguageSpinnerAdapter;
import com.kursx.smartbook.shared.LanguageStorage;
import com.kursx.smartbook.shared.LoggerKt;
import com.kursx.smartbook.shared.Profile;
import com.kursx.smartbook.shared.PurchasesChecker;
import com.kursx.smartbook.shared.RegionManagerImpl;
import com.kursx.smartbook.shared.UpdatesManager;
import com.kursx.smartbook.shared.extensions.ExtensionsKt;
import com.kursx.smartbook.shared.extensions.ViewExtensionsKt;
import com.kursx.smartbook.shared.routing.Router;
import com.kursx.smartbook.shared.view.DropDown;
import com.mbridge.msdk.MBridgeConstans;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode;
import dagger.hilt.android.AndroidEntryPoint;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.reflect.KProperty;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;

/* JADX INFO: loaded from: classes2.dex */
@StabilityInferred
@Metadata(m150670d1 = {"\u0000\u008c\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J!\u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0016¢\u0006\u0004\b\t\u0010\nR\"\u0010\u0012\u001a\u00020\u000b8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b\f\u0010\r\u001a\u0004\b\u000e\u0010\u000f\"\u0004\b\u0010\u0010\u0011R\"\u0010\u001a\u001a\u00020\u00138\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017\"\u0004\b\u0018\u0010\u0019R\"\u0010\"\u001a\u00020\u001b8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u001e\u0010\u001f\"\u0004\b \u0010!R\"\u0010*\u001a\u00020#8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b$\u0010%\u001a\u0004\b&\u0010'\"\u0004\b(\u0010)R\"\u00102\u001a\u00020+8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b,\u0010-\u001a\u0004\b.\u0010/\"\u0004\b0\u00101R\"\u0010:\u001a\u0002038\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b4\u00105\u001a\u0004\b6\u00107\"\u0004\b8\u00109R\"\u0010B\u001a\u00020;8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b<\u0010=\u001a\u0004\b>\u0010?\"\u0004\b@\u0010AR\"\u0010J\u001a\u00020C8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\bD\u0010E\u001a\u0004\bF\u0010G\"\u0004\bH\u0010IR\"\u0010R\u001a\u00020K8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\bL\u0010M\u001a\u0004\bN\u0010O\"\u0004\bP\u0010QR\"\u0010Z\u001a\u00020S8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\bT\u0010U\u001a\u0004\bV\u0010W\"\u0004\bX\u0010YR\"\u0010b\u001a\u00020[8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b\\\u0010]\u001a\u0004\b^\u0010_\"\u0004\b`\u0010aR\u001b\u0010h\u001a\u00020c8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bd\u0010e\u001a\u0004\bf\u0010gR\"\u0010n\u001a\u0010\u0012\f\u0012\n k*\u0004\u0018\u00010j0j0i8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bl\u0010m¨\u0006o"}, m150671d2 = {"Lcom/kursx/smartbook/settings/SettingsFragment;", "Landroidx/fragment/app/Fragment;", "<init>", "()V", "Landroid/view/View;", MBridgeConstans.DYNAMIC_VIEW_KEY_VIEW, "Landroid/os/Bundle;", "savedInstanceState", "", "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "Lcom/kursx/smartbook/prefs/Preferences;", "h", "Lcom/kursx/smartbook/prefs/Preferences;", "h0", "()Lcom/kursx/smartbook/prefs/Preferences;", "setPrefs", "(Lcom/kursx/smartbook/prefs/Preferences;)V", "prefs", "Lcom/kursx/smartbook/shared/LanguageStorage;", "i", "Lcom/kursx/smartbook/shared/LanguageStorage;", "g0", "()Lcom/kursx/smartbook/shared/LanguageStorage;", "setLanguageStorage", "(Lcom/kursx/smartbook/shared/LanguageStorage;)V", "languageStorage", "Lcom/kursx/smartbook/shared/FirebaseRemoteConfig;", "j", "Lcom/kursx/smartbook/shared/FirebaseRemoteConfig;", "getRemoteConfig", "()Lcom/kursx/smartbook/shared/FirebaseRemoteConfig;", "setRemoteConfig", "(Lcom/kursx/smartbook/shared/FirebaseRemoteConfig;)V", "remoteConfig", "Lcom/kursx/smartbook/shared/Profile;", CampaignEx.JSON_KEY_AD_K, "Lcom/kursx/smartbook/shared/Profile;", "i0", "()Lcom/kursx/smartbook/shared/Profile;", "setProfile", "(Lcom/kursx/smartbook/shared/Profile;)V", Scopes.PROFILE, "Lcom/kursx/smartbook/shared/routing/Router;", "l", "Lcom/kursx/smartbook/shared/routing/Router;", "k0", "()Lcom/kursx/smartbook/shared/routing/Router;", "setRouter", "(Lcom/kursx/smartbook/shared/routing/Router;)V", "router", "Lcom/kursx/smartbook/shared/UpdatesManager;", "m", "Lcom/kursx/smartbook/shared/UpdatesManager;", "getUpdatesManager", "()Lcom/kursx/smartbook/shared/UpdatesManager;", "setUpdatesManager", "(Lcom/kursx/smartbook/shared/UpdatesManager;)V", "updatesManager", "Lcom/kursx/smartbook/shared/PurchasesChecker;", C13832nb.f102296q, "Lcom/kursx/smartbook/shared/PurchasesChecker;", "getPurchasesChecker", "()Lcom/kursx/smartbook/shared/PurchasesChecker;", "setPurchasesChecker", "(Lcom/kursx/smartbook/shared/PurchasesChecker;)V", "purchasesChecker", "Lcom/kursx/smartbook/auth/UserDialog;", "o", "Lcom/kursx/smartbook/auth/UserDialog;", "l0", "()Lcom/kursx/smartbook/auth/UserDialog;", "setUserDialog", "(Lcom/kursx/smartbook/auth/UserDialog;)V", "userDialog", "Lcom/kursx/smartbook/shared/AnalyticsImpl;", TtmlNode.TAG_P, "Lcom/kursx/smartbook/shared/AnalyticsImpl;", "e0", "()Lcom/kursx/smartbook/shared/AnalyticsImpl;", "setAnalytics", "(Lcom/kursx/smartbook/shared/AnalyticsImpl;)V", "analytics", "Lcom/kursx/smartbook/shared/RegionManagerImpl;", CampaignEx.JSON_KEY_AD_Q, "Lcom/kursx/smartbook/shared/RegionManagerImpl;", "getRegionManager", "()Lcom/kursx/smartbook/shared/RegionManagerImpl;", "setRegionManager", "(Lcom/kursx/smartbook/shared/RegionManagerImpl;)V", "regionManager", "Lcom/kursx/smartbook/db/repository/ReadingTimeRepository;", "r", "Lcom/kursx/smartbook/db/repository/ReadingTimeRepository;", "j0", "()Lcom/kursx/smartbook/db/repository/ReadingTimeRepository;", "setReadingTimeRepository", "(Lcom/kursx/smartbook/db/repository/ReadingTimeRepository;)V", "readingTimeRepository", "Lcom/kursx/smartbook/settings/databinding/FragmentSettingsBinding;", "s", "Lby/kirich1409/viewbindingdelegate/ViewBindingProperty;", "f0", "()Lcom/kursx/smartbook/settings/databinding/FragmentSettingsBinding;", "binding", "Landroidx/activity/result/ActivityResultLauncher;", "", "kotlin.jvm.PlatformType", "t", "Landroidx/activity/result/ActivityResultLauncher;", "pushPermissionLauncher", "settings_release"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
@AndroidEntryPoint
@SourceDebugExtension
public final class SettingsFragment extends Hilt_SettingsFragment {

    /* JADX INFO: renamed from: u */
    static final /* synthetic */ KProperty[] f115474u = {Reflection.m151775j(new PropertyReference1Impl(SettingsFragment.class, "binding", "getBinding()Lcom/kursx/smartbook/settings/databinding/FragmentSettingsBinding;", 0))};

    /* JADX INFO: renamed from: v */
    public static final int f115475v = 8;

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    public Preferences prefs;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    public LanguageStorage languageStorage;

    /* JADX INFO: renamed from: j, reason: from kotlin metadata */
    public FirebaseRemoteConfig remoteConfig;

    /* JADX INFO: renamed from: k, reason: from kotlin metadata */
    public Profile profile;

    /* JADX INFO: renamed from: l, reason: from kotlin metadata */
    public Router router;

    /* JADX INFO: renamed from: m, reason: from kotlin metadata */
    public UpdatesManager updatesManager;

    /* JADX INFO: renamed from: n, reason: from kotlin metadata */
    public PurchasesChecker purchasesChecker;

    /* JADX INFO: renamed from: o, reason: from kotlin metadata */
    public UserDialog userDialog;

    /* JADX INFO: renamed from: p, reason: from kotlin metadata */
    public AnalyticsImpl analytics;

    /* JADX INFO: renamed from: q, reason: from kotlin metadata */
    public RegionManagerImpl regionManager;

    /* JADX INFO: renamed from: r, reason: from kotlin metadata */
    public ReadingTimeRepository readingTimeRepository;

    /* JADX INFO: renamed from: s, reason: from kotlin metadata */
    private final ViewBindingProperty binding;

    /* JADX INFO: renamed from: t, reason: from kotlin metadata */
    private final ActivityResultLauncher pushPermissionLauncher;

    public SettingsFragment() {
        super(R.layout.f115432s);
        this.binding = FragmentViewBindings.m42712e(this, new Function1<SettingsFragment, FragmentSettingsBinding>() { // from class: com.kursx.smartbook.settings.SettingsFragment$special$$inlined$viewBindingFragment$default$1
            @Override // kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final ViewBinding invoke(Fragment fragment) {
                Intrinsics.m151744j(fragment, "fragment");
                return FragmentSettingsBinding.m107222a(fragment.requireView());
            }
        }, UtilsKt.m42738a());
        ActivityResultLauncher activityResultLauncherRegisterForActivityResult = registerForActivityResult(new ActivityResultContracts.RequestPermission(), new ActivityResultCallback() { // from class: com.kursx.smartbook.settings.u
            @Override // androidx.view.result.ActivityResultCallback
            public final void onActivityResult(Object obj) {
                SettingsFragment.m106732u0(this.f117137b, (Boolean) obj);
            }
        });
        Intrinsics.m151743i(activityResultLauncherRegisterForActivityResult, "registerForActivityResult(...)");
        this.pushPermissionLauncher = activityResultLauncherRegisterForActivityResult;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: f0 */
    public final FragmentSettingsBinding m106723f0() {
        return (FragmentSettingsBinding) this.binding.getValue(this, f115474u[0]);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: m0 */
    public static final void m106724m0(SettingsFragment settingsFragment, View view) {
        FragmentKt.m39021a(settingsFragment).m38631X();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: n0 */
    public static final void m106725n0(SettingsFragment settingsFragment, CompoundButton compoundButton, boolean z2) {
        if (z2) {
            settingsFragment.pushPermissionLauncher.m420a("android.permission.POST_NOTIFICATIONS");
            return;
        }
        Intent intent = new Intent("android.settings.APPLICATION_DETAILS_SETTINGS");
        intent.setData(Uri.fromParts("package", settingsFragment.requireActivity().getPackageName(), null));
        settingsFragment.startActivity(intent);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: o0 */
    public static final Unit m106726o0(SettingsFragment settingsFragment) {
        Router.DefaultImpls.m108934c(settingsFragment.m106738k0(), DestinationActivity.InterfaceSettings.f117280b, null, false, false, null, 30, null);
        return Unit.f175455a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: p0 */
    public static final Unit m106727p0(SettingsFragment settingsFragment) {
        AnalyticsImpl.m108162g(settingsFragment.m106733e0(), "action_show_pronunciation", null, 2, null);
        try {
            FragmentKt.m39021a(settingsFragment).m38627Q(R.id.f115349d);
        } catch (IllegalArgumentException e3) {
            LoggerKt.m108356c(e3, null, 2, null);
        }
        return Unit.f175455a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: q0 */
    public static final Unit m106728q0(SettingsFragment settingsFragment) {
        AnalyticsImpl.m108162g(settingsFragment.m106733e0(), "action_show_translators", null, 2, null);
        try {
            FragmentKt.m39021a(settingsFragment).m38627Q(R.id.f115352e);
        } catch (IllegalArgumentException e3) {
            LoggerKt.m108356c(e3, null, 2, null);
        }
        return Unit.f175455a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: r0 */
    public static final Unit m106729r0(SettingsFragment settingsFragment) {
        AnalyticsImpl.m108162g(settingsFragment.m106733e0(), "action_show_advanced", null, 2, null);
        try {
            FragmentKt.m39021a(settingsFragment).m38627Q(R.id.f115343b);
        } catch (IllegalArgumentException e3) {
            LoggerKt.m108356c(e3, null, 2, null);
        }
        return Unit.f175455a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: s0 */
    public static final void m106730s0(final SettingsFragment settingsFragment, View view) {
        if (settingsFragment.m106736i0().getUser().getValue() == null) {
            Router.DefaultImpls.m108935d(settingsFragment.m106738k0(), new Router.BottomSheet.Authorization(false), null, 2, null);
            return;
        }
        UserDto userDto = (UserDto) settingsFragment.m106736i0().getUser().getValue();
        String email = userDto != null ? userDto.getEmail() : null;
        if (email != null && email.length() != 0) {
            UserDialog userDialogM106739l0 = settingsFragment.m106739l0();
            FragmentActivity fragmentActivityRequireActivity = settingsFragment.requireActivity();
            Intrinsics.m151743i(fragmentActivityRequireActivity, "requireActivity(...)");
            userDialogM106739l0.m100147c(fragmentActivityRequireActivity, new Function0() { // from class: com.kursx.smartbook.settings.v
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return SettingsFragment.m106731t0(this.f117138b);
                }
            });
            return;
        }
        GoogleAuth googleAuth = GoogleAuth.f105764a;
        FragmentActivity fragmentActivityRequireActivity2 = settingsFragment.requireActivity();
        Intrinsics.m151743i(fragmentActivityRequireActivity2, "requireActivity(...)");
        googleAuth.m100133c(fragmentActivityRequireActivity2);
        settingsFragment.m106736i0().m108395b();
        FragmentActivity fragmentActivityRequireActivity3 = settingsFragment.requireActivity();
        Intrinsics.m151743i(fragmentActivityRequireActivity3, "requireActivity(...)");
        BuildersKt__Builders_commonKt.m158294d(LifecycleOwnerKt.m31350a(fragmentActivityRequireActivity3), null, null, new SettingsFragment$onViewCreated$8$1(settingsFragment, null), 3, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: t0 */
    public static final Unit m106731t0(SettingsFragment settingsFragment) {
        FragmentActivity fragmentActivityRequireActivity = settingsFragment.requireActivity();
        Intrinsics.m151743i(fragmentActivityRequireActivity, "requireActivity(...)");
        BuildersKt__Builders_commonKt.m158294d(LifecycleOwnerKt.m31350a(fragmentActivityRequireActivity), null, null, new SettingsFragment$onViewCreated$8$2$1(settingsFragment, null), 3, null);
        return Unit.f175455a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: u0 */
    public static final void m106732u0(SettingsFragment settingsFragment, Boolean bool) {
        settingsFragment.m106723f0().f116083e.setChecked(bool.booleanValue());
    }

    /* JADX INFO: renamed from: e0 */
    public final AnalyticsImpl m106733e0() {
        AnalyticsImpl analyticsImpl = this.analytics;
        if (analyticsImpl != null) {
            return analyticsImpl;
        }
        Intrinsics.m151734B("analytics");
        return null;
    }

    /* JADX INFO: renamed from: g0 */
    public final LanguageStorage m106734g0() {
        LanguageStorage languageStorage = this.languageStorage;
        if (languageStorage != null) {
            return languageStorage;
        }
        Intrinsics.m151734B("languageStorage");
        return null;
    }

    /* JADX INFO: renamed from: h0 */
    public final Preferences m106735h0() {
        Preferences preferences = this.prefs;
        if (preferences != null) {
            return preferences;
        }
        Intrinsics.m151734B("prefs");
        return null;
    }

    /* JADX INFO: renamed from: i0 */
    public final Profile m106736i0() {
        Profile profile = this.profile;
        if (profile != null) {
            return profile;
        }
        Intrinsics.m151734B(Scopes.PROFILE);
        return null;
    }

    /* JADX INFO: renamed from: j0 */
    public final ReadingTimeRepository m106737j0() {
        ReadingTimeRepository readingTimeRepository = this.readingTimeRepository;
        if (readingTimeRepository != null) {
            return readingTimeRepository;
        }
        Intrinsics.m151734B("readingTimeRepository");
        return null;
    }

    /* JADX INFO: renamed from: k0 */
    public final Router m106738k0() {
        Router router = this.router;
        if (router != null) {
            return router;
        }
        Intrinsics.m151734B("router");
        return null;
    }

    /* JADX INFO: renamed from: l0 */
    public final UserDialog m106739l0() {
        UserDialog userDialog = this.userDialog;
        if (userDialog != null) {
            return userDialog;
        }
        Intrinsics.m151734B("userDialog");
        return null;
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle savedInstanceState) {
        Intrinsics.m151744j(view, "view");
        if (getActivity() instanceof BookSettingsActivity) {
            m106723f0().f116088j.setNavigationIcon(com.kursx.smartbook.res.R.drawable.f114243c);
            m106723f0().f116088j.setNavigationOnClickListener(new View.OnClickListener() { // from class: com.kursx.smartbook.settings.m
                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) {
                    SettingsFragment.m106724m0(this.f116222b, view2);
                }
            });
        }
        OnBackPressedDispatcher onBackPressedDispatcher = requireActivity().getOnBackPressedDispatcher();
        LifecycleOwner viewLifecycleOwner = getViewLifecycleOwner();
        Intrinsics.m151743i(viewLifecycleOwner, "getViewLifecycleOwner(...)");
        onBackPressedDispatcher.m313i(viewLifecycleOwner, new OnBackPressedCallback() { // from class: com.kursx.smartbook.settings.SettingsFragment$onViewCreated$2$1
            {
                super(true);
            }

            @Override // androidx.view.OnBackPressedCallback
            /* JADX INFO: renamed from: g */
            public void mo292g() {
                FragmentKt.m39021a(this.f115495d).m38631X();
            }
        });
        if (ExtensionsKt.m108735g()) {
            FragmentManager childFragmentManager = getChildFragmentManager();
            Intrinsics.m151743i(childFragmentManager, "getChildFragmentManager(...)");
            FragmentTransaction fragmentTransactionM31024q = childFragmentManager.m31024q();
            Intrinsics.m151743i(fragmentTransactionM31024q, "beginTransaction()");
            fragmentTransactionM31024q.m31132b(R.id.f115356f0, new PageModeFragment());
            fragmentTransactionM31024q.mo30758j();
        }
        Preferences preferencesM106735h0 = m106735h0();
        ConstraintLayout root = m106723f0().getRoot();
        Intrinsics.m151743i(root, "getRoot(...)");
        new ThemeLayout(preferencesM106735h0, ViewExtensionsKt.m108791l(root, R.id.f115325S0), null, 4, null);
        LanguageSpinnerAdapter.Companion companion = LanguageSpinnerAdapter.INSTANCE;
        Router routerM106738k0 = m106738k0();
        Preferences preferencesM106735h1 = m106735h0();
        View viewFindViewById = m106723f0().getRoot().findViewById(R.id.f115375l1);
        Intrinsics.m151743i(viewFindViewById, "findViewById(...)");
        companion.m108331r(routerM106738k0, preferencesM106735h1, (DropDown) viewFindViewById, m106734g0(), (48 & 16) != 0, (48 & 32) != 0 ? false : true, (48 & 64) != 0 ? null : null);
        View viewFindViewById2 = m106723f0().getRoot().findViewById(R.id.f115354e1);
        Intrinsics.m151743i(viewFindViewById2, "findViewById(...)");
        RecyclerView recyclerView = (RecyclerView) viewFindViewById2;
        recyclerView.setLayoutManager(new LinearLayoutManager(requireContext()));
        String string = getString(com.kursx.smartbook.shared.R.string.f117749f6);
        Intrinsics.m151743i(string, "getString(...)");
        SubSettingItem subSettingItem = new SubSettingItem(string, new Function0() { // from class: com.kursx.smartbook.settings.n
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return SettingsFragment.m106726o0(this.f116223b);
            }
        });
        String string2 = getString(com.kursx.smartbook.shared.R.string.f117785j6);
        Intrinsics.m151743i(string2, "getString(...)");
        SubSettingItem subSettingItem2 = new SubSettingItem(string2, new Function0() { // from class: com.kursx.smartbook.settings.o
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return SettingsFragment.m106727p0(this.f116224b);
            }
        });
        String string3 = getString(com.kursx.smartbook.shared.R.string.f117694a0);
        Intrinsics.m151743i(string3, "getString(...)");
        SubSettingItem subSettingItem3 = new SubSettingItem(string3, new Function0() { // from class: com.kursx.smartbook.settings.p
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return SettingsFragment.m106728q0(this.f116225b);
            }
        });
        String string4 = getString(com.kursx.smartbook.shared.R.string.f117640U0);
        Intrinsics.m151743i(string4, "getString(...)");
        recyclerView.setAdapter(new SubSettingsAdapter(CollectionsKt.m151036h(subSettingItem, subSettingItem2, subSettingItem3, new SubSettingItem(string4, new Function0() { // from class: com.kursx.smartbook.settings.q
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return SettingsFragment.m106729r0(this.f116356b);
            }
        }))));
        m106723f0().f116086h.setOnClickListener(new View.OnClickListener() { // from class: com.kursx.smartbook.settings.s
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                SettingsFragment.m106730s0(this.f116618b, view2);
            }
        });
        if (Build.VERSION.SDK_INT < 33 || ContextCompat.checkSelfPermission(requireContext(), "android.permission.POST_NOTIFICATIONS") == 0) {
            View notificationsLine = m106723f0().f116084f;
            Intrinsics.m151743i(notificationsLine, "notificationsLine");
            ViewExtensionsKt.m108795p(notificationsLine);
            SwitchCompat notifications = m106723f0().f116083e;
            Intrinsics.m151743i(notifications, "notifications");
            ViewExtensionsKt.m108795p(notifications);
        } else {
            m106723f0().f116083e.setChecked(false);
            m106723f0().f116083e.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() { // from class: com.kursx.smartbook.settings.t
                @Override // android.widget.CompoundButton.OnCheckedChangeListener
                public final void onCheckedChanged(CompoundButton compoundButton, boolean z2) {
                    SettingsFragment.m106725n0(this.f116626a, compoundButton, z2);
                }
            });
        }
        LifecycleOwner viewLifecycleOwner2 = getViewLifecycleOwner();
        Intrinsics.m151743i(viewLifecycleOwner2, "getViewLifecycleOwner(...)");
        BuildersKt__Builders_commonKt.m158294d(LifecycleOwnerKt.m31350a(viewLifecycleOwner2), EmptyCoroutineContext.f175698b, null, new C15363x2c527b1c(m106736i0().getUser(), null, this), 2, null);
    }
}
