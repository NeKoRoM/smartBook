package ru.yoomoney.sdk.auth.yandexAcquire.login;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentViewModelLazyKt;
import androidx.p504lifecycle.HasDefaultViewModelProviderFactory;
import androidx.p504lifecycle.LifecycleOwner;
import androidx.p504lifecycle.ViewModelProvider;
import androidx.p504lifecycle.ViewModelStore;
import androidx.p504lifecycle.ViewModelStoreOwner;
import androidx.p504lifecycle.viewmodel.CreationExtras;
import com.mbridge.msdk.MBridgeConstans;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.Reflection;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import ru.yoomoney.sdk.auth.C26106R;
import ru.yoomoney.sdk.auth.about.C26121a;
import ru.yoomoney.sdk.auth.base.BaseFragment;
import ru.yoomoney.sdk.auth.databinding.AuthYandexAcquireHasMigratedBinding;
import ru.yoomoney.sdk.auth.p464ui.PrimaryButtonView;
import ru.yoomoney.sdk.auth.router.ProcessMapper;
import ru.yoomoney.sdk.auth.router.Router;
import ru.yoomoney.sdk.auth.utils.CoreFragmentExtensions;
import ru.yoomoney.sdk.auth.utils.ResourceMapper;
import ru.yoomoney.sdk.gui.widget.TopBarDefault;
import ru.yoomoney.sdk.march.CodeKt;
import ru.yoomoney.sdk.march.RuntimeViewModel;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(m150670d1 = {"\u0000l\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0007\b\u0000\u0018\u00002\u00020\u0001B%\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t¢\u0006\u0002\u0010\nJ$\u0010$\u001a\u00020%2\u0006\u0010&\u001a\u00020'2\b\u0010(\u001a\u0004\u0018\u00010)2\b\u0010*\u001a\u0004\u0018\u00010+H\u0016J\b\u0010,\u001a\u00020-H\u0016J\u001a\u0010.\u001a\u00020-2\u0006\u0010/\u001a\u00020%2\b\u0010*\u001a\u0004\u0018\u00010+H\u0016J\u0010\u00100\u001a\u00020-2\u0006\u00101\u001a\u00020\u001eH\u0002J\u0010\u00102\u001a\u00020-2\u0006\u00103\u001a\u00020\u001cH\u0002R\u0010\u0010\u000b\u001a\u0004\u0018\u00010\fX\u0082\u000e¢\u0006\u0002\n\u0000R\u0014\u0010\r\u001a\u00020\f8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u000e\u0010\u000fR\u0014\u0010\u0006\u001a\u00020\u0007X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0014\u0010\b\u001a\u00020\tX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0014\u0010\u0004\u001a\u00020\u0005X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R\u0014\u0010\u0016\u001a\u00020\u00178VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0018\u0010\u0019R1\u0010\u001a\u001a\u0018\u0012\u0004\u0012\u00020\u001c\u0012\u0004\u0012\u00020\u001d\u0012\u0004\u0012\u00020\u001e0\u001bj\u0002`\u001f8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\"\u0010#\u001a\u0004\b \u0010!R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u00064"}, m150671d2 = {"Lru/yoomoney/sdk/auth/yandexAcquire/login/YandexAcquireLoginFragment;", "Lru/yoomoney/sdk/auth/base/BaseFragment;", "viewModelFactory", "Landroidx/lifecycle/ViewModelProvider$Factory;", "router", "Lru/yoomoney/sdk/auth/router/Router;", "processMapper", "Lru/yoomoney/sdk/auth/router/ProcessMapper;", "resourceMapper", "Lru/yoomoney/sdk/auth/utils/ResourceMapper;", "(Landroidx/lifecycle/ViewModelProvider$Factory;Lru/yoomoney/sdk/auth/router/Router;Lru/yoomoney/sdk/auth/router/ProcessMapper;Lru/yoomoney/sdk/auth/utils/ResourceMapper;)V", "_binding", "Lru/yoomoney/sdk/auth/databinding/AuthYandexAcquireHasMigratedBinding;", "binding", "getBinding", "()Lru/yoomoney/sdk/auth/databinding/AuthYandexAcquireHasMigratedBinding;", "getProcessMapper", "()Lru/yoomoney/sdk/auth/router/ProcessMapper;", "getResourceMapper", "()Lru/yoomoney/sdk/auth/utils/ResourceMapper;", "getRouter", "()Lru/yoomoney/sdk/auth/router/Router;", "topBar", "Lru/yoomoney/sdk/gui/widget/TopBarDefault;", "getTopBar", "()Lru/yoomoney/sdk/gui/widget/TopBarDefault;", "viewModel", "Lru/yoomoney/sdk/march/RuntimeViewModel;", "Lru/yoomoney/sdk/auth/yandexAcquire/login/YandexAcquireLogin$State;", "Lru/yoomoney/sdk/auth/yandexAcquire/login/YandexAcquireLogin$Action;", "Lru/yoomoney/sdk/auth/yandexAcquire/login/YandexAcquireLogin$Effect;", "Lru/yoomoney/sdk/auth/yandexAcquire/login/YandexAcquireLoginViewModel;", "getViewModel", "()Lru/yoomoney/sdk/march/RuntimeViewModel;", "viewModel$delegate", "Lkotlin/Lazy;", "onCreateView", "Landroid/view/View;", "inflater", "Landroid/view/LayoutInflater;", "container", "Landroid/view/ViewGroup;", "savedInstanceState", "Landroid/os/Bundle;", "onDestroyView", "", "onViewCreated", MBridgeConstans.DYNAMIC_VIEW_KEY_VIEW, "showEffect", "effect", "showState", "state", "auth_release"}, m150672k = 1, m150673mv = {1, 7, 1}, m150675xi = 48)
public final class YandexAcquireLoginFragment extends BaseFragment {

    @Nullable
    private AuthYandexAcquireHasMigratedBinding _binding;

    @NotNull
    private final ProcessMapper processMapper;

    @NotNull
    private final ResourceMapper resourceMapper;

    @NotNull
    private final Router router;

    /* JADX INFO: renamed from: viewModel$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy viewModel;

    @NotNull
    private final ViewModelProvider.Factory viewModelFactory;

    /* JADX INFO: renamed from: ru.yoomoney.sdk.auth.yandexAcquire.login.YandexAcquireLoginFragment$a */
    public /* synthetic */ class C26897a extends FunctionReferenceImpl implements Function1<YandexAcquireLogin.State, Unit> {
        public C26897a(Object obj) {
            super(1, obj, YandexAcquireLoginFragment.class, "showState", "showState(Lru/yoomoney/sdk/auth/yandexAcquire/login/YandexAcquireLogin$State;)V", 0);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Object obj) {
            YandexAcquireLogin.State p2 = (YandexAcquireLogin.State) obj;
            Intrinsics.m151744j(p2, "p0");
            ((YandexAcquireLoginFragment) this.receiver).showState(p2);
            return Unit.f175455a;
        }
    }

    /* JADX INFO: renamed from: ru.yoomoney.sdk.auth.yandexAcquire.login.YandexAcquireLoginFragment$b */
    /* JADX INFO: loaded from: classes13.dex */
    public /* synthetic */ class C26898b extends FunctionReferenceImpl implements Function1<YandexAcquireLogin.Effect, Unit> {
        public C26898b(Object obj) {
            super(1, obj, YandexAcquireLoginFragment.class, "showEffect", "showEffect(Lru/yoomoney/sdk/auth/yandexAcquire/login/YandexAcquireLogin$Effect;)V", 0);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Object obj) {
            YandexAcquireLogin.Effect p2 = (YandexAcquireLogin.Effect) obj;
            Intrinsics.m151744j(p2, "p0");
            ((YandexAcquireLoginFragment) this.receiver).showEffect(p2);
            return Unit.f175455a;
        }
    }

    /* JADX INFO: renamed from: ru.yoomoney.sdk.auth.yandexAcquire.login.YandexAcquireLoginFragment$c */
    /* JADX INFO: loaded from: classes12.dex */
    public static final class C26899c extends Lambda implements Function1<Throwable, Unit> {
        public C26899c() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Object obj) {
            Throwable it = (Throwable) obj;
            Intrinsics.m151744j(it, "it");
            ConstraintLayout constraintLayout = YandexAcquireLoginFragment.this.getBinding().parent;
            Intrinsics.m151743i(constraintLayout, "binding.parent");
            String string = YandexAcquireLoginFragment.this.getString(C26106R.string.auth_default_error);
            Intrinsics.m151743i(string, "getString(R.string.auth_default_error)");
            CoreFragmentExtensions.noticeError(constraintLayout, string);
            return Unit.f175455a;
        }
    }

    /* JADX INFO: renamed from: ru.yoomoney.sdk.auth.yandexAcquire.login.YandexAcquireLoginFragment$d */
    /* JADX INFO: loaded from: classes8.dex */
    public static final class C26900d extends Lambda implements Function0<ViewModelProvider.Factory> {
        public C26900d() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return YandexAcquireLoginFragment.this.viewModelFactory;
        }
    }

    public YandexAcquireLoginFragment(@NotNull ViewModelProvider.Factory viewModelFactory, @NotNull Router router, @NotNull ProcessMapper processMapper, @NotNull ResourceMapper resourceMapper) {
        Intrinsics.m151744j(viewModelFactory, "viewModelFactory");
        Intrinsics.m151744j(router, "router");
        Intrinsics.m151744j(processMapper, "processMapper");
        Intrinsics.m151744j(resourceMapper, "resourceMapper");
        this.viewModelFactory = viewModelFactory;
        this.router = router;
        this.processMapper = processMapper;
        this.resourceMapper = resourceMapper;
        C26900d c26900d = new C26900d();
        final Function0<Fragment> function0 = new Function0<Fragment>() { // from class: ru.yoomoney.sdk.auth.yandexAcquire.login.YandexAcquireLoginFragment$special$$inlined$viewModels$default$1
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            @NotNull
            public final Fragment invoke() {
                return this;
            }
        };
        final Lazy lazyA = LazyKt.m150665a(LazyThreadSafetyMode.NONE, new Function0<ViewModelStoreOwner>() { // from class: ru.yoomoney.sdk.auth.yandexAcquire.login.YandexAcquireLoginFragment$special$$inlined$viewModels$default$2
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            @NotNull
            public final ViewModelStoreOwner invoke() {
                return (ViewModelStoreOwner) function0.invoke();
            }
        });
        final Function0 function1 = null;
        this.viewModel = FragmentViewModelLazyKt.m31182c(this, Reflection.m151767b(RuntimeViewModel.class), new Function0<ViewModelStore>() { // from class: ru.yoomoney.sdk.auth.yandexAcquire.login.YandexAcquireLoginFragment$special$$inlined$viewModels$default$3
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            @NotNull
            public final ViewModelStore invoke() {
                return C26121a.m166004a(lazyA, "owner.viewModelStore");
            }
        }, new Function0<CreationExtras>() { // from class: ru.yoomoney.sdk.auth.yandexAcquire.login.YandexAcquireLoginFragment$special$$inlined$viewModels$default$4
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            @NotNull
            public final CreationExtras invoke() {
                CreationExtras creationExtras;
                Function0 function2 = function1;
                if (function2 != null && (creationExtras = (CreationExtras) function2.invoke()) != null) {
                    return creationExtras;
                }
                ViewModelStoreOwner viewModelStoreOwnerM31184e = FragmentViewModelLazyKt.m31184e(lazyA);
                HasDefaultViewModelProviderFactory hasDefaultViewModelProviderFactory = viewModelStoreOwnerM31184e instanceof HasDefaultViewModelProviderFactory ? (HasDefaultViewModelProviderFactory) viewModelStoreOwnerM31184e : null;
                CreationExtras defaultViewModelCreationExtras = hasDefaultViewModelProviderFactory != null ? hasDefaultViewModelProviderFactory.getDefaultViewModelCreationExtras() : null;
                return defaultViewModelCreationExtras == null ? CreationExtras.Empty.f38531b : defaultViewModelCreationExtras;
            }
        }, c26900d);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final AuthYandexAcquireHasMigratedBinding getBinding() {
        AuthYandexAcquireHasMigratedBinding authYandexAcquireHasMigratedBinding = this._binding;
        Intrinsics.m151741g(authYandexAcquireHasMigratedBinding);
        return authYandexAcquireHasMigratedBinding;
    }

    private final RuntimeViewModel<YandexAcquireLogin.State, YandexAcquireLogin.Action, YandexAcquireLogin.Effect> getViewModel() {
        return (RuntimeViewModel) this.viewModel.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: onViewCreated$lambda-0, reason: not valid java name */
    public static final void m168836onViewCreated$lambda0(YandexAcquireLoginFragment this$0, View view) {
        Intrinsics.m151744j(this$0, "this$0");
        this$0.getViewModel().m167267j(YandexAcquireLogin.Action.Confirm.INSTANCE);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void showEffect(YandexAcquireLogin.Effect effect) {
        if (effect instanceof YandexAcquireLogin.Effect.ShowNextStep) {
            BaseFragment.navigate$auth_release$default(this, ((YandexAcquireLogin.Effect.ShowNextStep) effect).getProcess(), null, 2, null);
        } else if (effect instanceof YandexAcquireLogin.Effect.ShowFailure) {
            ConstraintLayout constraintLayout = getBinding().parent;
            Intrinsics.m151743i(constraintLayout, "binding.parent");
            CoreFragmentExtensions.noticeError(constraintLayout, getResourceMapper().map(((YandexAcquireLogin.Effect.ShowFailure) effect).getFailure()));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void showState(YandexAcquireLogin.State state) {
        PrimaryButtonView primaryButtonView;
        boolean z2;
        if (Intrinsics.m151739e(state, YandexAcquireLogin.State.Content.INSTANCE)) {
            primaryButtonView = getBinding().action;
            z2 = false;
        } else {
            if (!Intrinsics.m151739e(state, YandexAcquireLogin.State.Progress.INSTANCE)) {
                return;
            }
            primaryButtonView = getBinding().action;
            z2 = true;
        }
        primaryButtonView.showProgress(z2);
    }

    @Override // ru.yoomoney.sdk.auth.base.BaseFragment
    @NotNull
    public ProcessMapper getProcessMapper() {
        return this.processMapper;
    }

    @Override // ru.yoomoney.sdk.auth.base.BaseFragment
    @NotNull
    public ResourceMapper getResourceMapper() {
        return this.resourceMapper;
    }

    @Override // ru.yoomoney.sdk.auth.base.BaseFragment
    @NotNull
    public Router getRouter() {
        return this.router;
    }

    @Override // ru.yoomoney.sdk.auth.base.BaseFragment
    @NotNull
    public TopBarDefault getTopBar() {
        ru.yoomoney.sdk.auth.p464ui.TopBarDefault topBarDefault = getBinding().appBar;
        Intrinsics.m151743i(topBarDefault, "binding.appBar");
        return topBarDefault;
    }

    @Override // androidx.fragment.app.Fragment
    @NotNull
    public View onCreateView(@NotNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        Intrinsics.m151744j(inflater, "inflater");
        this._binding = AuthYandexAcquireHasMigratedBinding.inflate(inflater, container, false);
        ConstraintLayout root = getBinding().getRoot();
        Intrinsics.m151743i(root, "binding.root");
        return root;
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroyView() {
        super.onDestroyView();
        this._binding = null;
    }

    @Override // ru.yoomoney.sdk.auth.base.BaseFragment, androidx.fragment.app.Fragment
    public void onViewCreated(@NotNull View view, @Nullable Bundle savedInstanceState) {
        Intrinsics.m151744j(view, "view");
        super.onViewCreated(view, savedInstanceState);
        getBinding().title.setText(getString(C26106R.string.auth_yandex_acquire_login_screen_title));
        getBinding().text.setText(getString(C26106R.string.auth_yandex_acquire_login_text));
        getBinding().action.setText(getString(C26106R.string.auth_yandex_acquire_login_ok));
        getBinding().action.setOnClickListener(new View.OnClickListener() { // from class: ru.yoomoney.sdk.auth.yandexAcquire.login.a
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                YandexAcquireLoginFragment.m168836onViewCreated$lambda0(this.f189626b, view2);
            }
        });
        RuntimeViewModel<YandexAcquireLogin.State, YandexAcquireLogin.Action, YandexAcquireLogin.Effect> viewModel = getViewModel();
        LifecycleOwner viewLifecycleOwner = getViewLifecycleOwner();
        Intrinsics.m151743i(viewLifecycleOwner, "viewLifecycleOwner");
        CodeKt.m167214j(viewModel, viewLifecycleOwner, new C26897a(this), new C26898b(this), new C26899c());
    }
}
