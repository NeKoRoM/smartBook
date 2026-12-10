package com.kursx.smartbook.settings.booksettings;

import android.os.Bundle;
import android.view.View;
import androidx.compose.runtime.internal.StabilityInferred;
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
import androidx.view.OnBackPressedCallback;
import androidx.view.OnBackPressedDispatcher;
import androidx.viewbinding.ViewBinding;
import by.kirich1409.viewbindingdelegate.FragmentViewBindings;
import by.kirich1409.viewbindingdelegate.ViewBindingProperty;
import by.kirich1409.viewbindingdelegate.internal.UtilsKt;
import com.kursx.smartbook.server.EmphasisM;
import com.kursx.smartbook.settings.HorizontalPaddingDecorator;
import com.kursx.smartbook.settings.R;
import com.kursx.smartbook.settings.adapter.SettingsAdapter;
import com.kursx.smartbook.settings.databinding.FragmentBookSettingsBinding;
import com.kursx.smartbook.shared.DestinationActivity;
import com.kursx.smartbook.shared.DisplayManager;
import com.kursx.smartbook.shared.routing.Router;
import com.mbridge.msdk.MBridgeConstans;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import dagger.hilt.android.AndroidEntryPoint;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Metadata;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.reflect.KProperty;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;

/* JADX INFO: loaded from: classes9.dex */
@StabilityInferred
@Metadata(m150670d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0005\u0010\u0003J!\u0010\n\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\b\u0010\t\u001a\u0004\u0018\u00010\bH\u0016¢\u0006\u0004\b\n\u0010\u000bR\"\u0010\u0013\u001a\u00020\f8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b\r\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010\"\u0004\b\u0011\u0010\u0012R\"\u0010\u001b\u001a\u00020\u00148\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018\"\u0004\b\u0019\u0010\u001aR\"\u0010#\u001a\u00020\u001c8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b\u001d\u0010\u001e\u001a\u0004\b\u001f\u0010 \"\u0004\b!\u0010\"R\u001b\u0010)\u001a\u00020$8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b%\u0010&\u001a\u0004\b'\u0010(R\"\u00101\u001a\u00020*8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b+\u0010,\u001a\u0004\b-\u0010.\"\u0004\b/\u00100R\u001b\u00107\u001a\u0002028BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b3\u00104\u001a\u0004\b5\u00106¨\u00068"}, m150671d2 = {"Lcom/kursx/smartbook/settings/booksettings/BookSettingsFragment;", "Landroidx/fragment/app/Fragment;", "<init>", "()V", "", "X", "Landroid/view/View;", MBridgeConstans.DYNAMIC_VIEW_KEY_VIEW, "Landroid/os/Bundle;", "savedInstanceState", "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "Lcom/kursx/smartbook/shared/routing/Router;", "h", "Lcom/kursx/smartbook/shared/routing/Router;", "b0", "()Lcom/kursx/smartbook/shared/routing/Router;", "setRouter", "(Lcom/kursx/smartbook/shared/routing/Router;)V", "router", "Lcom/kursx/smartbook/server/EmphasisM;", "i", "Lcom/kursx/smartbook/server/EmphasisM;", "Z", "()Lcom/kursx/smartbook/server/EmphasisM;", "setEmphasisManager", "(Lcom/kursx/smartbook/server/EmphasisM;)V", "emphasisManager", "Lcom/kursx/smartbook/settings/adapter/SettingsAdapter;", "j", "Lcom/kursx/smartbook/settings/adapter/SettingsAdapter;", "c0", "()Lcom/kursx/smartbook/settings/adapter/SettingsAdapter;", "setSettingsAdapter", "(Lcom/kursx/smartbook/settings/adapter/SettingsAdapter;)V", "settingsAdapter", "Lcom/kursx/smartbook/settings/databinding/FragmentBookSettingsBinding;", CampaignEx.JSON_KEY_AD_K, "Lby/kirich1409/viewbindingdelegate/ViewBindingProperty;", "Y", "()Lcom/kursx/smartbook/settings/databinding/FragmentBookSettingsBinding;", "binding", "Lcom/kursx/smartbook/settings/booksettings/BookSettingsViewModel$Factory;", "l", "Lcom/kursx/smartbook/settings/booksettings/BookSettingsViewModel$Factory;", "a0", "()Lcom/kursx/smartbook/settings/booksettings/BookSettingsViewModel$Factory;", "setFactory", "(Lcom/kursx/smartbook/settings/booksettings/BookSettingsViewModel$Factory;)V", "factory", "Lcom/kursx/smartbook/settings/booksettings/BookSettingsViewModel;", "m", "Lkotlin/Lazy;", "d0", "()Lcom/kursx/smartbook/settings/booksettings/BookSettingsViewModel;", "viewModel", "settings_release"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
@AndroidEntryPoint
@SourceDebugExtension
public final class BookSettingsFragment extends Hilt_BookSettingsFragment {

    /* JADX INFO: renamed from: n */
    static final /* synthetic */ KProperty[] f115912n = {Reflection.m151775j(new PropertyReference1Impl(BookSettingsFragment.class, "binding", "getBinding()Lcom/kursx/smartbook/settings/databinding/FragmentBookSettingsBinding;", 0))};

    /* JADX INFO: renamed from: o */
    public static final int f115913o = 8;

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    public Router router;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    public EmphasisM emphasisManager;

    /* JADX INFO: renamed from: j, reason: from kotlin metadata */
    public SettingsAdapter settingsAdapter;

    /* JADX INFO: renamed from: k, reason: from kotlin metadata */
    private final ViewBindingProperty binding;

    /* JADX INFO: renamed from: l, reason: from kotlin metadata */
    public BookSettingsViewModel.Factory factory;

    /* JADX INFO: renamed from: m, reason: from kotlin metadata */
    private final Lazy viewModel;

    public BookSettingsFragment() {
        super(R.layout.f115415b);
        this.binding = FragmentViewBindings.m42712e(this, new Function1<BookSettingsFragment, FragmentBookSettingsBinding>() { // from class: com.kursx.smartbook.settings.booksettings.BookSettingsFragment$special$$inlined$viewBindingFragment$default$1
            @Override // kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final ViewBinding invoke(Fragment fragment) {
                Intrinsics.m151744j(fragment, "fragment");
                return FragmentBookSettingsBinding.m107193a(fragment.requireView());
            }
        }, UtilsKt.m42738a());
        Function0<ViewModelProvider.Factory> function0 = new Function0<ViewModelProvider.Factory>() { // from class: com.kursx.smartbook.settings.booksettings.BookSettingsFragment$special$$inlined$assistedViewModel$1
            @Override // kotlin.jvm.functions.Function0
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final ViewModelProvider.Factory invoke() {
                Fragment fragment = this;
                Bundle arguments = fragment.getArguments();
                final BookSettingsFragment bookSettingsFragment = this;
                return new AbstractSavedStateViewModelFactory(fragment, arguments) { // from class: com.kursx.smartbook.settings.booksettings.BookSettingsFragment$special$$inlined$assistedViewModel$1.1
                    @Override // androidx.p504lifecycle.AbstractSavedStateViewModelFactory
                    /* JADX INFO: renamed from: a */
                    protected ViewModel mo31282a(String key, Class modelClass, SavedStateHandle handle) {
                        Intrinsics.m151744j(key, "key");
                        Intrinsics.m151744j(modelClass, "modelClass");
                        Intrinsics.m151744j(handle, "handle");
                        BookSettingsViewModel bookSettingsViewModelMo99540a = bookSettingsFragment.m107113a0().mo99540a(handle);
                        Intrinsics.m151742h(bookSettingsViewModelMo99540a, "null cannot be cast to non-null type T of com.kursx.smartbook.shared.extensions.FragmentExtensionsKt.assistedViewModel.<no name provided>.invoke.<no name provided>.create");
                        return bookSettingsViewModelMo99540a;
                    }
                };
            }
        };
        final Function0<Fragment> function1 = new Function0<Fragment>() { // from class: com.kursx.smartbook.settings.booksettings.BookSettingsFragment$special$$inlined$assistedViewModel$2
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public final Fragment invoke() {
                return this;
            }
        };
        final Lazy lazyA = LazyKt.m150665a(LazyThreadSafetyMode.NONE, new Function0<ViewModelStoreOwner>() { // from class: com.kursx.smartbook.settings.booksettings.BookSettingsFragment$special$$inlined$assistedViewModel$3
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public final ViewModelStoreOwner invoke() {
                return (ViewModelStoreOwner) function1.invoke();
            }
        });
        final Function0 function2 = null;
        this.viewModel = FragmentViewModelLazyKt.m31182c(this, Reflection.m151767b(BookSettingsViewModel.class), new Function0<ViewModelStore>() { // from class: com.kursx.smartbook.settings.booksettings.BookSettingsFragment$special$$inlined$assistedViewModel$4
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public final ViewModelStore invoke() {
                return FragmentViewModelLazyKt.m31184e(lazyA).getViewModelStore();
            }
        }, new Function0<CreationExtras>() { // from class: com.kursx.smartbook.settings.booksettings.BookSettingsFragment$special$$inlined$assistedViewModel$5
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
    /* JADX INFO: renamed from: X */
    public final void m107108X() {
        requireActivity().finish();
        Router.DefaultImpls.m108934c(m107114b0(), DestinationActivity.Reader.f117286b, requireActivity().getIntent().getExtras(), true, false, null, 24, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: Y */
    public final FragmentBookSettingsBinding m107109Y() {
        return (FragmentBookSettingsBinding) this.binding.getValue(this, f115912n[0]);
    }

    /* JADX INFO: renamed from: d0 */
    private final BookSettingsViewModel m107110d0() {
        return (BookSettingsViewModel) this.viewModel.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: e0 */
    public static final void m107111e0(BookSettingsFragment bookSettingsFragment, View view) {
        bookSettingsFragment.m107108X();
    }

    /* JADX INFO: renamed from: Z */
    public final EmphasisM m107112Z() {
        EmphasisM emphasisM = this.emphasisManager;
        if (emphasisM != null) {
            return emphasisM;
        }
        Intrinsics.m151734B("emphasisManager");
        return null;
    }

    /* JADX INFO: renamed from: a0 */
    public final BookSettingsViewModel.Factory m107113a0() {
        BookSettingsViewModel.Factory factory = this.factory;
        if (factory != null) {
            return factory;
        }
        Intrinsics.m151734B("factory");
        return null;
    }

    /* JADX INFO: renamed from: b0 */
    public final Router m107114b0() {
        Router router = this.router;
        if (router != null) {
            return router;
        }
        Intrinsics.m151734B("router");
        return null;
    }

    /* JADX INFO: renamed from: c0 */
    public final SettingsAdapter m107115c0() {
        SettingsAdapter settingsAdapter = this.settingsAdapter;
        if (settingsAdapter != null) {
            return settingsAdapter;
        }
        Intrinsics.m151734B("settingsAdapter");
        return null;
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle savedInstanceState) {
        Intrinsics.m151744j(view, "view");
        m107109Y().f116023d.setTitle(com.kursx.smartbook.shared.R.string.f117522H);
        m107109Y().f116023d.setNavigationIcon(com.kursx.smartbook.res.R.drawable.f114243c);
        m107109Y().f116023d.setNavigationOnClickListener(new View.OnClickListener() { // from class: com.kursx.smartbook.settings.booksettings.a
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                BookSettingsFragment.m107111e0(this.f115987b, view2);
            }
        });
        OnBackPressedDispatcher onBackPressedDispatcher = requireActivity().getOnBackPressedDispatcher();
        LifecycleOwner viewLifecycleOwner = getViewLifecycleOwner();
        Intrinsics.m151743i(viewLifecycleOwner, "getViewLifecycleOwner(...)");
        onBackPressedDispatcher.m313i(viewLifecycleOwner, new OnBackPressedCallback() { // from class: com.kursx.smartbook.settings.booksettings.BookSettingsFragment$onViewCreated$2$1
            {
                super(true);
            }

            @Override // androidx.view.OnBackPressedCallback
            /* JADX INFO: renamed from: g */
            public void mo292g() {
                this.f115926d.m107108X();
            }
        });
        m107109Y().f116022c.setLayoutManager(new LinearLayoutManager(requireContext()));
        m107109Y().f116022c.setAdapter(m107115c0());
        m107109Y().f116022c.addItemDecoration(new HorizontalPaddingDecorator(DisplayManager.f117298a.m108240b(16)));
        LifecycleOwner viewLifecycleOwner2 = getViewLifecycleOwner();
        Intrinsics.m151743i(viewLifecycleOwner2, "getViewLifecycleOwner(...)");
        BuildersKt__Builders_commonKt.m158294d(LifecycleOwnerKt.m31350a(viewLifecycleOwner2), EmptyCoroutineContext.f175698b, null, new C15411x2617c3e5(m107110d0().getEffects(), null, this), 2, null);
    }
}
