package com.kursx.smartbook.home.onboarding;

import android.content.Context;
import android.os.Bundle;
import android.view.View;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.p504lifecycle.LifecycleCoroutineScope;
import androidx.p504lifecycle.LifecycleOwnerKt;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.StaggeredGridLayoutManager;
import androidx.viewbinding.ViewBinding;
import by.kirich1409.viewbindingdelegate.FragmentViewBindings;
import by.kirich1409.viewbindingdelegate.ViewBindingProperty;
import by.kirich1409.viewbindingdelegate.internal.UtilsKt;
import com.json.C13832nb;
import com.kursx.smartbook.common.RegionManager;
import com.kursx.smartbook.entities.CheckableItem;
import com.kursx.smartbook.home.R;
import com.kursx.smartbook.home.databinding.FragmentOnboardingBinding;
import com.kursx.smartbook.onboarding.SharedMethodsKt;
import com.kursx.smartbook.onboarding.SharedMethods_androidKt;
import com.kursx.smartbook.prefs.Preferences;
import com.kursx.smartbook.prefs.SBKey;
import com.kursx.smartbook.shared.AnalyticsImpl;
import com.kursx.smartbook.shared.CheckableLanguagesAdapter;
import com.kursx.smartbook.shared.FirebaseRemoteConfig;
import com.kursx.smartbook.shared.LanguageSpinnerAdapter;
import com.kursx.smartbook.shared.LanguageStorage;
import com.kursx.smartbook.shared.SoftKeysPanel;
import com.kursx.smartbook.shared.extensions.ActivityExtensionsKt;
import com.kursx.smartbook.shared.routing.Router;
import com.kursx.smartbook.shared.view.DropDown;
import com.mbridge.msdk.MBridgeConstans;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode;
import dagger.hilt.android.AndroidEntryPoint;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.reflect.KProperty;

/* JADX INFO: loaded from: classes10.dex */
@Metadata(m150670d1 = {"\u0000t\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u001d\u0010\b\u001a\u00020\u00072\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004H\u0002¢\u0006\u0004\b\b\u0010\tJ!\u0010\u000e\u001a\u00020\u00072\u0006\u0010\u000b\u001a\u00020\n2\b\u0010\r\u001a\u0004\u0018\u00010\fH\u0016¢\u0006\u0004\b\u000e\u0010\u000fR\u001b\u0010\u0015\u001a\u00020\u00108BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014R\"\u0010\u001d\u001a\u00020\u00168\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0019\u0010\u001a\"\u0004\b\u001b\u0010\u001cR\"\u0010%\u001a\u00020\u001e8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b\u001f\u0010 \u001a\u0004\b!\u0010\"\"\u0004\b#\u0010$R\"\u0010-\u001a\u00020&8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b'\u0010(\u001a\u0004\b)\u0010*\"\u0004\b+\u0010,R\"\u00105\u001a\u00020.8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b/\u00100\u001a\u0004\b1\u00102\"\u0004\b3\u00104R\"\u0010=\u001a\u0002068\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b7\u00108\u001a\u0004\b9\u0010:\"\u0004\b;\u0010<R\"\u0010E\u001a\u00020>8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b?\u0010@\u001a\u0004\bA\u0010B\"\u0004\bC\u0010DR\"\u0010M\u001a\u00020F8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\bG\u0010H\u001a\u0004\bI\u0010J\"\u0004\bK\u0010LR\u001b\u0010S\u001a\u00020N8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bO\u0010P\u001a\u0004\bQ\u0010R¨\u0006T"}, m150671d2 = {"Lcom/kursx/smartbook/home/onboarding/OldOnboardingFragment;", "Landroidx/fragment/app/Fragment;", "<init>", "()V", "", "", "list", "", "z0", "(Ljava/util/List;)V", "Landroid/view/View;", MBridgeConstans.DYNAMIC_VIEW_KEY_VIEW, "Landroid/os/Bundle;", "savedInstanceState", "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "Lcom/kursx/smartbook/home/databinding/FragmentOnboardingBinding;", "h", "Lby/kirich1409/viewbindingdelegate/ViewBindingProperty;", "i0", "()Lcom/kursx/smartbook/home/databinding/FragmentOnboardingBinding;", "binding", "Lcom/kursx/smartbook/shared/LanguageStorage;", "i", "Lcom/kursx/smartbook/shared/LanguageStorage;", "k0", "()Lcom/kursx/smartbook/shared/LanguageStorage;", "setLanguageStorage", "(Lcom/kursx/smartbook/shared/LanguageStorage;)V", "languageStorage", "Lcom/kursx/smartbook/prefs/Preferences;", "j", "Lcom/kursx/smartbook/prefs/Preferences;", "l0", "()Lcom/kursx/smartbook/prefs/Preferences;", "setPrefs", "(Lcom/kursx/smartbook/prefs/Preferences;)V", "prefs", "Lcom/kursx/smartbook/shared/AnalyticsImpl;", CampaignEx.JSON_KEY_AD_K, "Lcom/kursx/smartbook/shared/AnalyticsImpl;", "h0", "()Lcom/kursx/smartbook/shared/AnalyticsImpl;", "setAnalytics", "(Lcom/kursx/smartbook/shared/AnalyticsImpl;)V", "analytics", "Lcom/kursx/smartbook/shared/routing/Router;", "l", "Lcom/kursx/smartbook/shared/routing/Router;", "n0", "()Lcom/kursx/smartbook/shared/routing/Router;", "setRouter", "(Lcom/kursx/smartbook/shared/routing/Router;)V", "router", "Lcom/kursx/smartbook/common/RegionManager;", "m", "Lcom/kursx/smartbook/common/RegionManager;", "m0", "()Lcom/kursx/smartbook/common/RegionManager;", "setRegionManager", "(Lcom/kursx/smartbook/common/RegionManager;)V", "regionManager", "Lcom/kursx/smartbook/home/onboarding/OnboardingViewModel$Factory;", C13832nb.f102296q, "Lcom/kursx/smartbook/home/onboarding/OnboardingViewModel$Factory;", "j0", "()Lcom/kursx/smartbook/home/onboarding/OnboardingViewModel$Factory;", "setFactory", "(Lcom/kursx/smartbook/home/onboarding/OnboardingViewModel$Factory;)V", "factory", "Lcom/kursx/smartbook/shared/FirebaseRemoteConfig;", "o", "Lcom/kursx/smartbook/shared/FirebaseRemoteConfig;", "getRemoteConfig", "()Lcom/kursx/smartbook/shared/FirebaseRemoteConfig;", "setRemoteConfig", "(Lcom/kursx/smartbook/shared/FirebaseRemoteConfig;)V", "remoteConfig", "Lcom/kursx/smartbook/home/onboarding/OnboardingViewModel;", TtmlNode.TAG_P, "Lkotlin/Lazy;", "o0", "()Lcom/kursx/smartbook/home/onboarding/OnboardingViewModel;", "viewModel", "home_release"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
@AndroidEntryPoint
@SourceDebugExtension
public final class OldOnboardingFragment extends Hilt_OldOnboardingFragment {

    /* JADX INFO: renamed from: q */
    static final /* synthetic */ KProperty[] f110033q = {Reflection.m151775j(new PropertyReference1Impl(OldOnboardingFragment.class, "binding", "getBinding()Lcom/kursx/smartbook/home/databinding/FragmentOnboardingBinding;", 0))};

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    private final ViewBindingProperty binding;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    public LanguageStorage languageStorage;

    /* JADX INFO: renamed from: j, reason: from kotlin metadata */
    public Preferences prefs;

    /* JADX INFO: renamed from: k, reason: from kotlin metadata */
    public AnalyticsImpl analytics;

    /* JADX INFO: renamed from: l, reason: from kotlin metadata */
    public Router router;

    /* JADX INFO: renamed from: m, reason: from kotlin metadata */
    public RegionManager regionManager;

    /* JADX INFO: renamed from: n, reason: from kotlin metadata */
    public OnboardingViewModel.Factory factory;

    /* JADX INFO: renamed from: o, reason: from kotlin metadata */
    public FirebaseRemoteConfig remoteConfig;

    /* JADX INFO: renamed from: p, reason: from kotlin metadata */
    private final Lazy viewModel;

    public OldOnboardingFragment() {
        super(R.layout.f109771b);
        this.binding = FragmentViewBindings.m42712e(this, new Function1<OldOnboardingFragment, FragmentOnboardingBinding>() { // from class: com.kursx.smartbook.home.onboarding.OldOnboardingFragment$special$$inlined$viewBindingFragment$default$1
            @Override // kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final ViewBinding invoke(Fragment fragment) {
                Intrinsics.m151744j(fragment, "fragment");
                return FragmentOnboardingBinding.m103247a(fragment.requireView());
            }
        }, UtilsKt.m42738a());
        this.viewModel = LazyKt.m150666b(new Function0() { // from class: com.kursx.smartbook.home.onboarding.l
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return OldOnboardingFragment.m103278B0(this.f110083b);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: A0 */
    public static final Unit m103277A0(OldOnboardingFragment oldOnboardingFragment, Result result) {
        Router.DefaultImpls.m108936e(oldOnboardingFragment.m103310n0(), Router.DestinationFragment.MainHost, null, 2, null);
        return Unit.f175455a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: B0 */
    public static final OnboardingViewModel m103278B0(OldOnboardingFragment oldOnboardingFragment) {
        return oldOnboardingFragment.m103306j0().mo99723a();
    }

    /* JADX INFO: renamed from: i0 */
    private final FragmentOnboardingBinding m103292i0() {
        return (FragmentOnboardingBinding) this.binding.getValue(this, f110033q[0]);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: o0 */
    public final OnboardingViewModel m103293o0() {
        return (OnboardingViewModel) this.viewModel.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: p0 */
    public static final void m103294p0(OldOnboardingFragment oldOnboardingFragment, View view) {
        oldOnboardingFragment.m103304z0(oldOnboardingFragment.m103308l0().m104955q(SBKey.PREFERRED_LANGUAGES.f112642c, ""));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: q0 */
    public static final void m103295q0(final OldOnboardingFragment oldOnboardingFragment, final List list, View view) {
        oldOnboardingFragment.m103310n0().mo104097b(false, new Function1() { // from class: com.kursx.smartbook.home.onboarding.b
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return OldOnboardingFragment.m103296r0(this.f110069b, list, (String) obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: r0 */
    public static final Unit m103296r0(OldOnboardingFragment oldOnboardingFragment, List list, String language) {
        Object next;
        Intrinsics.m151744j(language, "language");
        if (oldOnboardingFragment.isAdded()) {
            Iterator it = list.iterator();
            do {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
            } while (!Intrinsics.m151739e(((CheckableItem) next).getValue(), language));
            CheckableItem checkableItem = (CheckableItem) next;
            if (checkableItem == null) {
                list.add(new CheckableItem(language, true));
                RecyclerView.Adapter adapter = oldOnboardingFragment.m103292i0().f109947e.getAdapter();
                if (adapter != null) {
                    adapter.notifyItemInserted(list.size() - 1);
                }
            } else {
                checkableItem.m102601e(true);
                RecyclerView.Adapter adapter2 = oldOnboardingFragment.m103292i0().f109947e.getAdapter();
                if (adapter2 != null) {
                    adapter2.notifyItemChanged(list.indexOf(checkableItem));
                }
            }
        }
        return Unit.f175455a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: s0 */
    public static final Unit m103297s0(OldOnboardingFragment oldOnboardingFragment, int i3) {
        ConstraintLayout root = oldOnboardingFragment.m103292i0().getRoot();
        Intrinsics.m151743i(root, "getRoot(...)");
        root.setPadding(root.getPaddingLeft(), root.getPaddingTop(), root.getPaddingRight(), i3);
        return Unit.f175455a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: t0 */
    public static final Unit m103298t0(OldOnboardingFragment oldOnboardingFragment, int i3) {
        ConstraintLayout root = oldOnboardingFragment.m103292i0().getRoot();
        Intrinsics.m151743i(root, "getRoot(...)");
        root.setPadding(root.getPaddingLeft(), i3, root.getPaddingRight(), root.getPaddingBottom());
        return Unit.f175455a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: u0 */
    public static final Unit m103299u0(OldOnboardingFragment oldOnboardingFragment, int i3) {
        ConstraintLayout root = oldOnboardingFragment.m103292i0().getRoot();
        Intrinsics.m151743i(root, "getRoot(...)");
        root.setPadding(root.getPaddingLeft(), root.getPaddingTop(), i3, root.getPaddingBottom());
        return Unit.f175455a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: v0 */
    public static final Unit m103300v0(OldOnboardingFragment oldOnboardingFragment, int i3) {
        ConstraintLayout root = oldOnboardingFragment.m103292i0().getRoot();
        Intrinsics.m151743i(root, "getRoot(...)");
        root.setPadding(i3, root.getPaddingTop(), root.getPaddingRight(), root.getPaddingBottom());
        return Unit.f175455a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: w0 */
    public static final Unit m103301w0(OldOnboardingFragment oldOnboardingFragment, List list, String it) {
        Intrinsics.m151744j(it, "it");
        if (oldOnboardingFragment.isAdded()) {
            TextView warning = oldOnboardingFragment.m103292i0().f109950h;
            Intrinsics.m151743i(warning, "warning");
            ArrayList arrayList = new ArrayList();
            for (Object obj : list) {
                if (((CheckableItem) obj).getChecked()) {
                    arrayList.add(obj);
                }
            }
            warning.setVisibility(arrayList.size() == 1 && Intrinsics.m151739e(((CheckableItem) CollectionsKt.m151148u0(arrayList)).getValue(), oldOnboardingFragment.m103308l0().m104959v()) ? 0 : 8);
        }
        return Unit.f175455a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: x0 */
    public static final Unit m103302x0(OldOnboardingFragment oldOnboardingFragment, List list, CheckableItem it) {
        Intrinsics.m151744j(it, "it");
        TextView warning = oldOnboardingFragment.m103292i0().f109950h;
        Intrinsics.m151743i(warning, "warning");
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            if (((CheckableItem) obj).getChecked()) {
                arrayList.add(obj);
            }
        }
        warning.setVisibility(arrayList.size() == 1 && Intrinsics.m151739e(((CheckableItem) CollectionsKt.m151148u0(arrayList)).getValue(), oldOnboardingFragment.m103308l0().m104959v()) ? 0 : 8);
        return Unit.f175455a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: y0 */
    public static final void m103303y0(OldOnboardingFragment oldOnboardingFragment, List list, View view) {
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            if (((CheckableItem) obj).getChecked()) {
                arrayList.add(obj);
            }
        }
        ArrayList arrayList2 = new ArrayList(CollectionsKt.m151055y(arrayList, 10));
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            arrayList2.add(((CheckableItem) it.next()).getValue());
        }
        oldOnboardingFragment.m103304z0(arrayList2);
    }

    /* JADX INFO: renamed from: z0 */
    private final void m103304z0(List list) {
        FragmentActivity fragmentActivityRequireActivity = requireActivity();
        Intrinsics.m151743i(fragmentActivityRequireActivity, "requireActivity(...)");
        LifecycleCoroutineScope lifecycleCoroutineScopeM31350a = LifecycleOwnerKt.m31350a(fragmentActivityRequireActivity);
        OldOnboardingFragment$startProcessing$1 oldOnboardingFragment$startProcessing$1 = new OldOnboardingFragment$startProcessing$1(this, list, null);
        Function1 function1 = new Function1() { // from class: com.kursx.smartbook.home.onboarding.c
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return OldOnboardingFragment.m103277A0(this.f110071b, (Result) obj);
            }
        };
        Context contextRequireContext = requireContext();
        Intrinsics.m151743i(contextRequireContext, "requireContext(...)");
        ActivityExtensionsKt.m108696c(lifecycleCoroutineScopeM31350a, oldOnboardingFragment$startProcessing$1, function1, contextRequireContext, true);
    }

    /* JADX INFO: renamed from: h0 */
    public final AnalyticsImpl m103305h0() {
        AnalyticsImpl analyticsImpl = this.analytics;
        if (analyticsImpl != null) {
            return analyticsImpl;
        }
        Intrinsics.m151734B("analytics");
        return null;
    }

    /* JADX INFO: renamed from: j0 */
    public final OnboardingViewModel.Factory m103306j0() {
        OnboardingViewModel.Factory factory = this.factory;
        if (factory != null) {
            return factory;
        }
        Intrinsics.m151734B("factory");
        return null;
    }

    /* JADX INFO: renamed from: k0 */
    public final LanguageStorage m103307k0() {
        LanguageStorage languageStorage = this.languageStorage;
        if (languageStorage != null) {
            return languageStorage;
        }
        Intrinsics.m151734B("languageStorage");
        return null;
    }

    /* JADX INFO: renamed from: l0 */
    public final Preferences m103308l0() {
        Preferences preferences = this.prefs;
        if (preferences != null) {
            return preferences;
        }
        Intrinsics.m151734B("prefs");
        return null;
    }

    /* JADX INFO: renamed from: m0 */
    public final RegionManager m103309m0() {
        RegionManager regionManager = this.regionManager;
        if (regionManager != null) {
            return regionManager;
        }
        Intrinsics.m151734B("regionManager");
        return null;
    }

    /* JADX INFO: renamed from: n0 */
    public final Router m103310n0() {
        Router router = this.router;
        if (router != null) {
            return router;
        }
        Intrinsics.m151734B("router");
        return null;
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle savedInstanceState) {
        Intrinsics.m151744j(view, "view");
        m103305h0().mo101015b("OldOnboardingFragment");
        String string = getString(com.kursx.smartbook.shared.R.string.f117907x2);
        Intrinsics.m151743i(string, "getString(...)");
        SharedMethods_androidKt.m104605d(string, m103308l0(), m103309m0(), m103307k0());
        final List listM104601a = SharedMethodsKt.m104601a(m103308l0());
        LanguageSpinnerAdapter.Companion companion = LanguageSpinnerAdapter.INSTANCE;
        Router routerM103310n0 = m103310n0();
        Preferences preferencesM103308l0 = m103308l0();
        DropDown translationLanguage = m103292i0().f109949g;
        Intrinsics.m151743i(translationLanguage, "translationLanguage");
        companion.m108331r(routerM103310n0, preferencesM103308l0, translationLanguage, m103307k0(), (48 & 16) != 0, (48 & 32) != 0 ? false : false, (48 & 64) != 0 ? null : new Function1() { // from class: com.kursx.smartbook.home.onboarding.a
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return OldOnboardingFragment.m103301w0(this.f110067b, listM104601a, (String) obj);
            }
        });
        m103292i0().f109947e.setLayoutManager(new StaggeredGridLayoutManager(2, 1));
        m103292i0().f109947e.setAdapter(new CheckableLanguagesAdapter(listM104601a, m103307k0(), new Function1() { // from class: com.kursx.smartbook.home.onboarding.d
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return OldOnboardingFragment.m103302x0(this.f110072b, listM104601a, (CheckableItem) obj);
            }
        }));
        m103292i0().f109946d.setOnClickListener(new View.OnClickListener() { // from class: com.kursx.smartbook.home.onboarding.e
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                OldOnboardingFragment.m103303y0(this.f110074b, listM104601a, view2);
            }
        });
        m103292i0().f109948f.setOnClickListener(new View.OnClickListener() { // from class: com.kursx.smartbook.home.onboarding.f
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                OldOnboardingFragment.m103294p0(this.f110076b, view2);
            }
        });
        m103292i0().f109944b.setOnClickListener(new View.OnClickListener() { // from class: com.kursx.smartbook.home.onboarding.g
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                OldOnboardingFragment.m103295q0(this.f110077b, listM104601a, view2);
            }
        });
        SoftKeysPanel softKeysPanel = SoftKeysPanel.f117961a;
        FragmentActivity fragmentActivityRequireActivity = requireActivity();
        Intrinsics.m151743i(fragmentActivityRequireActivity, "requireActivity(...)");
        softKeysPanel.m108478n(fragmentActivityRequireActivity, new Function1() { // from class: com.kursx.smartbook.home.onboarding.h
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return OldOnboardingFragment.m103297s0(this.f110079b, ((Integer) obj).intValue());
            }
        }, new Function1() { // from class: com.kursx.smartbook.home.onboarding.i
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return OldOnboardingFragment.m103298t0(this.f110080b, ((Integer) obj).intValue());
            }
        }, new Function1() { // from class: com.kursx.smartbook.home.onboarding.j
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return OldOnboardingFragment.m103299u0(this.f110081b, ((Integer) obj).intValue());
            }
        }, new Function1() { // from class: com.kursx.smartbook.home.onboarding.k
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return OldOnboardingFragment.m103300v0(this.f110082b, ((Integer) obj).intValue());
            }
        });
    }
}
