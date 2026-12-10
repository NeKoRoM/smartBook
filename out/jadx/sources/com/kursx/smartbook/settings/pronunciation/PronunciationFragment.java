package com.kursx.smartbook.settings.pronunciation;

import android.os.Bundle;
import android.view.View;
import android.widget.Toast;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.core.os.BundleKt;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentViewModelLazyKt;
import androidx.p504lifecycle.AbstractSavedStateViewModelFactory;
import androidx.p504lifecycle.HasDefaultViewModelProviderFactory;
import androidx.p504lifecycle.LifecycleOwner;
import androidx.p504lifecycle.LifecycleOwnerKt;
import androidx.p504lifecycle.SavedStateHandle;
import androidx.p504lifecycle.ViewModel;
import androidx.p504lifecycle.ViewModelProvider;
import androidx.p504lifecycle.ViewModelStore;
import androidx.p504lifecycle.ViewModelStoreOwner;
import androidx.p504lifecycle.viewmodel.CreationExtras;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.viewbinding.ViewBinding;
import by.kirich1409.viewbindingdelegate.FragmentViewBindings;
import by.kirich1409.viewbindingdelegate.ViewBindingProperty;
import by.kirich1409.viewbindingdelegate.internal.UtilsKt;
import com.json.C13474fc;
import com.json.C13832nb;
import com.kursx.smartbook.settings.HorizontalPaddingDecorator;
import com.kursx.smartbook.settings.R;
import com.kursx.smartbook.settings.adapter.SettingsAdapter;
import com.kursx.smartbook.settings.databinding.FragmentPronunciationBinding;
import com.kursx.smartbook.shared.DisplayManager;
import com.kursx.smartbook.shared.TTS;
import com.kursx.smartbook.shared.routing.Router;
import com.mbridge.msdk.MBridgeConstans;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import dagger.hilt.android.AndroidEntryPoint;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Metadata;
import kotlin.TuplesKt;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.reflect.KProperty;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;

/* JADX INFO: loaded from: classes5.dex */
@StabilityInferred
@Metadata(m150670d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\b\b\u0007\u0018\u0000 72\u00020\u0001:\u00018B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J!\u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0016¢\u0006\u0004\b\t\u0010\nR\"\u0010\u0012\u001a\u00020\u000b8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b\f\u0010\r\u001a\u0004\b\u000e\u0010\u000f\"\u0004\b\u0010\u0010\u0011R\"\u0010\u001a\u001a\u00020\u00138\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017\"\u0004\b\u0018\u0010\u0019R\"\u0010\"\u001a\u00020\u001b8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u001e\u0010\u001f\"\u0004\b \u0010!R\u001b\u0010(\u001a\u00020#8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b$\u0010%\u001a\u0004\b&\u0010'R\"\u00100\u001a\u00020)8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b*\u0010+\u001a\u0004\b,\u0010-\"\u0004\b.\u0010/R\u001b\u00106\u001a\u0002018BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b2\u00103\u001a\u0004\b4\u00105¨\u00069"}, m150671d2 = {"Lcom/kursx/smartbook/settings/pronunciation/PronunciationFragment;", "Landroidx/fragment/app/Fragment;", "<init>", "()V", "Landroid/view/View;", MBridgeConstans.DYNAMIC_VIEW_KEY_VIEW, "Landroid/os/Bundle;", "savedInstanceState", "", "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "Lcom/kursx/smartbook/shared/TTS;", "h", "Lcom/kursx/smartbook/shared/TTS;", "Z", "()Lcom/kursx/smartbook/shared/TTS;", "setTts", "(Lcom/kursx/smartbook/shared/TTS;)V", "tts", "Lcom/kursx/smartbook/shared/routing/Router;", "i", "Lcom/kursx/smartbook/shared/routing/Router;", "X", "()Lcom/kursx/smartbook/shared/routing/Router;", "setRouter", "(Lcom/kursx/smartbook/shared/routing/Router;)V", "router", "Lcom/kursx/smartbook/settings/adapter/SettingsAdapter;", "j", "Lcom/kursx/smartbook/settings/adapter/SettingsAdapter;", "Y", "()Lcom/kursx/smartbook/settings/adapter/SettingsAdapter;", "setSettingsAdapter", "(Lcom/kursx/smartbook/settings/adapter/SettingsAdapter;)V", "settingsAdapter", "Lcom/kursx/smartbook/settings/databinding/FragmentPronunciationBinding;", CampaignEx.JSON_KEY_AD_K, "Lby/kirich1409/viewbindingdelegate/ViewBindingProperty;", "V", "()Lcom/kursx/smartbook/settings/databinding/FragmentPronunciationBinding;", "binding", "Lcom/kursx/smartbook/settings/pronunciation/PronunciationSettingsViewModel$Factory;", "l", "Lcom/kursx/smartbook/settings/pronunciation/PronunciationSettingsViewModel$Factory;", "W", "()Lcom/kursx/smartbook/settings/pronunciation/PronunciationSettingsViewModel$Factory;", "setFactory", "(Lcom/kursx/smartbook/settings/pronunciation/PronunciationSettingsViewModel$Factory;)V", "factory", "Lcom/kursx/smartbook/settings/pronunciation/PronunciationSettingsViewModel;", "m", "Lkotlin/Lazy;", "a0", "()Lcom/kursx/smartbook/settings/pronunciation/PronunciationSettingsViewModel;", "viewModel", C13832nb.f102296q, "Companion", "settings_release"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
@AndroidEntryPoint
@SourceDebugExtension
public final class PronunciationFragment extends Hilt_PronunciationFragment {

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    public TTS tts;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    public Router router;

    /* JADX INFO: renamed from: j, reason: from kotlin metadata */
    public SettingsAdapter settingsAdapter;

    /* JADX INFO: renamed from: k, reason: from kotlin metadata */
    private final ViewBindingProperty binding;

    /* JADX INFO: renamed from: l, reason: from kotlin metadata */
    public PronunciationSettingsViewModel.Factory factory;

    /* JADX INFO: renamed from: m, reason: from kotlin metadata */
    private final Lazy viewModel;

    /* JADX INFO: renamed from: o */
    static final /* synthetic */ KProperty[] f116248o = {Reflection.m151775j(new PropertyReference1Impl(PronunciationFragment.class, "binding", "getBinding()Lcom/kursx/smartbook/settings/databinding/FragmentPronunciationBinding;", 0))};

    /* JADX INFO: renamed from: n, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: p */
    public static final int f116249p = 8;

    @Metadata(m150670d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, m150671d2 = {"Lcom/kursx/smartbook/settings/pronunciation/PronunciationFragment$Companion;", "", "<init>", "()V", "", C13474fc.c.f100190b, "Lcom/kursx/smartbook/settings/pronunciation/PronunciationFragment;", "a", "(Ljava/lang/String;)Lcom/kursx/smartbook/settings/pronunciation/PronunciationFragment;", "settings_release"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX INFO: renamed from: a */
        public final PronunciationFragment m107339a(String fileName) {
            PronunciationFragment pronunciationFragment = new PronunciationFragment();
            pronunciationFragment.setArguments(BundleKt.m27422b(TuplesKt.m150704a("FILE_NAME", fileName)));
            return pronunciationFragment;
        }
    }

    public PronunciationFragment() {
        super(R.layout.f115428o);
        this.binding = FragmentViewBindings.m42712e(this, new Function1<PronunciationFragment, FragmentPronunciationBinding>() { // from class: com.kursx.smartbook.settings.pronunciation.PronunciationFragment$special$$inlined$viewBindingFragment$default$1
            @Override // kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final ViewBinding invoke(Fragment fragment) {
                Intrinsics.m151744j(fragment, "fragment");
                return FragmentPronunciationBinding.m107215a(fragment.requireView());
            }
        }, UtilsKt.m42738a());
        Function0<ViewModelProvider.Factory> function0 = new Function0<ViewModelProvider.Factory>() { // from class: com.kursx.smartbook.settings.pronunciation.PronunciationFragment$special$$inlined$assistedViewModel$1
            @Override // kotlin.jvm.functions.Function0
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final ViewModelProvider.Factory invoke() {
                Fragment fragment = this;
                Bundle arguments = fragment.getArguments();
                final PronunciationFragment pronunciationFragment = this;
                return new AbstractSavedStateViewModelFactory(fragment, arguments) { // from class: com.kursx.smartbook.settings.pronunciation.PronunciationFragment$special$$inlined$assistedViewModel$1.1
                    @Override // androidx.p504lifecycle.AbstractSavedStateViewModelFactory
                    /* JADX INFO: renamed from: a */
                    protected ViewModel mo31282a(String key, Class modelClass, SavedStateHandle handle) {
                        Intrinsics.m151744j(key, "key");
                        Intrinsics.m151744j(modelClass, "modelClass");
                        Intrinsics.m151744j(handle, "handle");
                        PronunciationSettingsViewModel pronunciationSettingsViewModelMo99540a = pronunciationFragment.m107335W().mo99540a(handle);
                        Intrinsics.m151742h(pronunciationSettingsViewModelMo99540a, "null cannot be cast to non-null type T of com.kursx.smartbook.shared.extensions.FragmentExtensionsKt.assistedViewModel.<no name provided>.invoke.<no name provided>.create");
                        return pronunciationSettingsViewModelMo99540a;
                    }
                };
            }
        };
        final Function0<Fragment> function1 = new Function0<Fragment>() { // from class: com.kursx.smartbook.settings.pronunciation.PronunciationFragment$special$$inlined$assistedViewModel$2
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public final Fragment invoke() {
                return this;
            }
        };
        final Lazy lazyA = LazyKt.m150665a(LazyThreadSafetyMode.NONE, new Function0<ViewModelStoreOwner>() { // from class: com.kursx.smartbook.settings.pronunciation.PronunciationFragment$special$$inlined$assistedViewModel$3
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public final ViewModelStoreOwner invoke() {
                return (ViewModelStoreOwner) function1.invoke();
            }
        });
        final Function0 function2 = null;
        this.viewModel = FragmentViewModelLazyKt.m31182c(this, Reflection.m151767b(PronunciationSettingsViewModel.class), new Function0<ViewModelStore>() { // from class: com.kursx.smartbook.settings.pronunciation.PronunciationFragment$special$$inlined$assistedViewModel$4
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public final ViewModelStore invoke() {
                return FragmentViewModelLazyKt.m31184e(lazyA).getViewModelStore();
            }
        }, new Function0<CreationExtras>() { // from class: com.kursx.smartbook.settings.pronunciation.PronunciationFragment$special$$inlined$assistedViewModel$5
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public final CreationExtras invoke() {
                CreationExtras creationExtras;
                Function0 function3 = function2;
                if (function3 != null && (creationExtras = (CreationExtras) function3.invoke()) != null) {
                    return creationExtras;
                }
                ViewModelStoreOwner viewModelStoreOwnerM31184e = FragmentViewModelLazyKt.m31184e(lazyA);
                HasDefaultViewModelProviderFactory hasDefaultViewModelProviderFactory = viewModelStoreOwnerM31184e instanceof HasDefaultViewModelProviderFactory ? (HasDefaultViewModelProviderFactory) viewModelStoreOwnerM31184e : null;
                return hasDefaultViewModelProviderFactory != null ? hasDefaultViewModelProviderFactory.getDefaultViewModelCreationExtras() : CreationExtras.Empty.f38531b;
            }
        }, function0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: V */
    public final FragmentPronunciationBinding m107333V() {
        return (FragmentPronunciationBinding) this.binding.getValue(this, f116248o[0]);
    }

    /* JADX INFO: renamed from: a0 */
    private final PronunciationSettingsViewModel m107334a0() {
        return (PronunciationSettingsViewModel) this.viewModel.getValue();
    }

    /* JADX INFO: renamed from: W */
    public final PronunciationSettingsViewModel.Factory m107335W() {
        PronunciationSettingsViewModel.Factory factory = this.factory;
        if (factory != null) {
            return factory;
        }
        Intrinsics.m151734B("factory");
        return null;
    }

    /* JADX INFO: renamed from: X */
    public final Router m107336X() {
        Router router = this.router;
        if (router != null) {
            return router;
        }
        Intrinsics.m151734B("router");
        return null;
    }

    /* JADX INFO: renamed from: Y */
    public final SettingsAdapter m107337Y() {
        SettingsAdapter settingsAdapter = this.settingsAdapter;
        if (settingsAdapter != null) {
            return settingsAdapter;
        }
        Intrinsics.m151734B("settingsAdapter");
        return null;
    }

    /* JADX INFO: renamed from: Z */
    public final TTS m107338Z() {
        TTS tts = this.tts;
        if (tts != null) {
            return tts;
        }
        Intrinsics.m151734B("tts");
        return null;
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle savedInstanceState) {
        Intrinsics.m151744j(view, "view");
        if (m107338Z().m108536k().isEmpty()) {
            Toast.makeText(requireContext(), "Speech services not found", 1).show();
        }
        m107333V().f116066b.setLayoutManager(new LinearLayoutManager(requireContext()));
        m107333V().f116066b.setAdapter(m107337Y());
        m107333V().f116066b.addItemDecoration(new HorizontalPaddingDecorator(DisplayManager.f117298a.m108240b(16)));
        LifecycleOwner viewLifecycleOwner = getViewLifecycleOwner();
        Intrinsics.m151743i(viewLifecycleOwner, "getViewLifecycleOwner(...)");
        BuildersKt__Builders_commonKt.m158294d(LifecycleOwnerKt.m31350a(viewLifecycleOwner), EmptyCoroutineContext.f175698b, null, new C15470x7399338e(m107334a0().getEffects(), null, this), 2, null);
    }
}
