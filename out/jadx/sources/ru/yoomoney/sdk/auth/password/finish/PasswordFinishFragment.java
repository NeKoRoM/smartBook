package ru.yoomoney.sdk.auth.password.finish;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.appcompat.app.ActionBar;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.content.res.AppCompatResources;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentViewModelLazyKt;
import androidx.p504lifecycle.HasDefaultViewModelProviderFactory;
import androidx.p504lifecycle.LifecycleOwner;
import androidx.p504lifecycle.ViewModelProvider;
import androidx.p504lifecycle.ViewModelStore;
import androidx.p504lifecycle.ViewModelStoreOwner;
import androidx.p504lifecycle.viewmodel.CreationExtras;
import com.json.mediationsdk.metadata.C13781a;
import com.mbridge.msdk.MBridgeConstans;
import com.mbridge.msdk.playercommon.exoplayer2.source.ExtractorMediaSource;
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
import okhttp3.internal.http2.Http2;
import okio.Segment;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import ru.yoomoney.sdk.auth.C26106R;
import ru.yoomoney.sdk.auth.Config;
import ru.yoomoney.sdk.auth.YooMoneyAuth;
import ru.yoomoney.sdk.auth.about.C26121a;
import ru.yoomoney.sdk.auth.api.ProcessType;
import ru.yoomoney.sdk.auth.base.BaseFragment;
import ru.yoomoney.sdk.auth.databinding.AuthPasswordFinishBinding;
import ru.yoomoney.sdk.auth.p464ui.EmptyStateLargeView;
import ru.yoomoney.sdk.auth.router.ProcessMapper;
import ru.yoomoney.sdk.auth.router.Router;
import ru.yoomoney.sdk.auth.utils.CoreFragmentExtensions;
import ru.yoomoney.sdk.auth.utils.ResourceMapper;
import ru.yoomoney.sdk.gui.widget.TopBarDefault;
import ru.yoomoney.sdk.march.CodeKt;
import ru.yoomoney.sdk.march.RuntimeViewModel;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(m150670d1 = {"\u0000\u008c\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\b\u0000\u0018\u00002\u00020\u0001B-\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\n\u001a\u00020\u000b¢\u0006\u0002\u0010\fJ\b\u0010+\u001a\u00020,H\u0014J\u0014\u0010-\u001a\u00020,2\n\b\u0002\u0010.\u001a\u0004\u0018\u00010/H\u0002J\"\u00100\u001a\u00020,2\u0006\u00101\u001a\u0002022\u0006\u00103\u001a\u0002022\b\u0010.\u001a\u0004\u0018\u00010/H\u0016J&\u00104\u001a\u0004\u0018\u0001052\u0006\u00106\u001a\u0002072\b\u00108\u001a\u0004\u0018\u0001092\b\u0010:\u001a\u0004\u0018\u00010;H\u0016J\b\u0010<\u001a\u00020,H\u0016J\u001a\u0010=\u001a\u00020,2\u0006\u0010>\u001a\u0002052\b\u0010:\u001a\u0004\u0018\u00010;H\u0016J\b\u0010?\u001a\u00020,H\u0002J\u0010\u0010@\u001a\u00020,2\u0006\u0010A\u001a\u00020&H\u0002J\u0010\u0010B\u001a\u00020,2\u0006\u0010C\u001a\u00020$H\u0002R\u0010\u0010\r\u001a\u0004\u0018\u00010\u000eX\u0082\u000e¢\u0006\u0002\n\u0000R\u0014\u0010\u000f\u001a\u00020\u000e8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u0010\u0010\u0011R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\b\u001a\u00020\tX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u001b\u0010\u0014\u001a\u00020\u00158BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u0016\u0010\u0017R\u0014\u0010\n\u001a\u00020\u000bX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u001bR\u0014\u0010\u0006\u001a\u00020\u0007X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u001dR\u0014\u0010\u001e\u001a\u00020\u001f8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b \u0010!R1\u0010\"\u001a\u0018\u0012\u0004\u0012\u00020$\u0012\u0004\u0012\u00020%\u0012\u0004\u0012\u00020&0#j\u0002`'8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b*\u0010\u0019\u001a\u0004\b(\u0010)R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006D"}, m150671d2 = {"Lru/yoomoney/sdk/auth/password/finish/PasswordFinishFragment;", "Lru/yoomoney/sdk/auth/base/BaseFragment;", "viewModelFactory", "Landroidx/lifecycle/ViewModelProvider$Factory;", "config", "Lru/yoomoney/sdk/auth/Config;", "router", "Lru/yoomoney/sdk/auth/router/Router;", "processMapper", "Lru/yoomoney/sdk/auth/router/ProcessMapper;", "resourceMapper", "Lru/yoomoney/sdk/auth/utils/ResourceMapper;", "(Landroidx/lifecycle/ViewModelProvider$Factory;Lru/yoomoney/sdk/auth/Config;Lru/yoomoney/sdk/auth/router/Router;Lru/yoomoney/sdk/auth/router/ProcessMapper;Lru/yoomoney/sdk/auth/utils/ResourceMapper;)V", "_binding", "Lru/yoomoney/sdk/auth/databinding/AuthPasswordFinishBinding;", "binding", "getBinding", "()Lru/yoomoney/sdk/auth/databinding/AuthPasswordFinishBinding;", "getProcessMapper", "()Lru/yoomoney/sdk/auth/router/ProcessMapper;", "processType", "Lru/yoomoney/sdk/auth/api/ProcessType;", "getProcessType", "()Lru/yoomoney/sdk/auth/api/ProcessType;", "processType$delegate", "Lkotlin/Lazy;", "getResourceMapper", "()Lru/yoomoney/sdk/auth/utils/ResourceMapper;", "getRouter", "()Lru/yoomoney/sdk/auth/router/Router;", "topBar", "Lru/yoomoney/sdk/gui/widget/TopBarDefault;", "getTopBar", "()Lru/yoomoney/sdk/gui/widget/TopBarDefault;", "viewModel", "Lru/yoomoney/sdk/march/RuntimeViewModel;", "Lru/yoomoney/sdk/auth/password/finish/PasswordFinish$State;", "Lru/yoomoney/sdk/auth/password/finish/PasswordFinish$Action;", "Lru/yoomoney/sdk/auth/password/finish/PasswordFinish$Effect;", "Lru/yoomoney/sdk/auth/password/finish/PasswordFinishViewModel;", "getViewModel", "()Lru/yoomoney/sdk/march/RuntimeViewModel;", "viewModel$delegate", "back", "", "finishProcess", "data", "Landroid/content/Intent;", "onActivityResult", "requestCode", "", "resultCode", "onCreateView", "Landroid/view/View;", "inflater", "Landroid/view/LayoutInflater;", "container", "Landroid/view/ViewGroup;", "savedInstanceState", "Landroid/os/Bundle;", "onDestroyView", "onViewCreated", MBridgeConstans.DYNAMIC_VIEW_KEY_VIEW, "setupIconClose", "showEffect", "effect", "showState", "state", "auth_release"}, m150672k = 1, m150673mv = {1, 7, 1}, m150675xi = 48)
public final class PasswordFinishFragment extends BaseFragment {

    @Nullable
    private AuthPasswordFinishBinding _binding;

    @NotNull
    private final Config config;

    @NotNull
    private final ProcessMapper processMapper;

    /* JADX INFO: renamed from: processType$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy processType;

    @NotNull
    private final ResourceMapper resourceMapper;

    @NotNull
    private final Router router;

    /* JADX INFO: renamed from: viewModel$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy viewModel;

    @NotNull
    private final ViewModelProvider.Factory viewModelFactory;

    /* JADX INFO: renamed from: ru.yoomoney.sdk.auth.password.finish.PasswordFinishFragment$a */
    /* JADX INFO: loaded from: classes7.dex */
    public /* synthetic */ class C26637a extends FunctionReferenceImpl implements Function1<PasswordFinish.State, Unit> {
        public C26637a(Object obj) {
            super(1, obj, PasswordFinishFragment.class, "showState", "showState(Lru/yoomoney/sdk/auth/password/finish/PasswordFinish$State;)V", 0);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Object obj) {
            PasswordFinish.State p2 = (PasswordFinish.State) obj;
            Intrinsics.m151744j(p2, "p0");
            ((PasswordFinishFragment) this.receiver).showState(p2);
            return Unit.f175455a;
        }
    }

    /* JADX INFO: renamed from: ru.yoomoney.sdk.auth.password.finish.PasswordFinishFragment$b */
    /* JADX INFO: loaded from: classes14.dex */
    public /* synthetic */ class C26638b extends FunctionReferenceImpl implements Function1<PasswordFinish.Effect, Unit> {
        public C26638b(Object obj) {
            super(1, obj, PasswordFinishFragment.class, "showEffect", "showEffect(Lru/yoomoney/sdk/auth/password/finish/PasswordFinish$Effect;)V", 0);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Object obj) {
            PasswordFinish.Effect p2 = (PasswordFinish.Effect) obj;
            Intrinsics.m151744j(p2, "p0");
            ((PasswordFinishFragment) this.receiver).showEffect(p2);
            return Unit.f175455a;
        }
    }

    /* JADX INFO: renamed from: ru.yoomoney.sdk.auth.password.finish.PasswordFinishFragment$c */
    /* JADX INFO: loaded from: classes4.dex */
    public static final class C26639c extends Lambda implements Function1<Throwable, Unit> {
        public C26639c() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Object obj) {
            Throwable it = (Throwable) obj;
            Intrinsics.m151744j(it, "it");
            ConstraintLayout constraintLayout = PasswordFinishFragment.this.getBinding().parent;
            Intrinsics.m151743i(constraintLayout, "binding.parent");
            String string = PasswordFinishFragment.this.getString(C26106R.string.auth_default_error);
            Intrinsics.m151743i(string, "getString(R.string.auth_default_error)");
            CoreFragmentExtensions.noticeError(constraintLayout, string);
            return Unit.f175455a;
        }
    }

    /* JADX INFO: renamed from: ru.yoomoney.sdk.auth.password.finish.PasswordFinishFragment$d */
    /* JADX INFO: loaded from: classes5.dex */
    public static final class C26640d extends Lambda implements Function0<ProcessType> {
        public C26640d() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            Bundle arguments = PasswordFinishFragment.this.getArguments();
            if (arguments == null) {
                throw new IllegalArgumentException("Required value was null.");
            }
            ProcessType processType = PasswordFinishFragmentArgs.fromBundle(arguments).getProcessType();
            Intrinsics.m151743i(processType, "fromBundle(requireNotNull(arguments)).processType");
            return processType;
        }
    }

    /* JADX INFO: renamed from: ru.yoomoney.sdk.auth.password.finish.PasswordFinishFragment$e */
    /* JADX INFO: loaded from: classes11.dex */
    public static final class C26641e extends Lambda implements Function0<ViewModelProvider.Factory> {
        public C26641e() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return PasswordFinishFragment.this.viewModelFactory;
        }
    }

    public PasswordFinishFragment(@NotNull ViewModelProvider.Factory viewModelFactory, @NotNull Config config, @NotNull Router router, @NotNull ProcessMapper processMapper, @NotNull ResourceMapper resourceMapper) {
        Intrinsics.m151744j(viewModelFactory, "viewModelFactory");
        Intrinsics.m151744j(config, "config");
        Intrinsics.m151744j(router, "router");
        Intrinsics.m151744j(processMapper, "processMapper");
        Intrinsics.m151744j(resourceMapper, "resourceMapper");
        this.viewModelFactory = viewModelFactory;
        this.config = config;
        this.router = router;
        this.processMapper = processMapper;
        this.resourceMapper = resourceMapper;
        C26641e c26641e = new C26641e();
        final Function0<Fragment> function0 = new Function0<Fragment>() { // from class: ru.yoomoney.sdk.auth.password.finish.PasswordFinishFragment$special$$inlined$viewModels$default$1
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            @NotNull
            public final Fragment invoke() {
                return this;
            }
        };
        final Lazy lazyA = LazyKt.m150665a(LazyThreadSafetyMode.NONE, new Function0<ViewModelStoreOwner>() { // from class: ru.yoomoney.sdk.auth.password.finish.PasswordFinishFragment$special$$inlined$viewModels$default$2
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
        this.viewModel = FragmentViewModelLazyKt.m31182c(this, Reflection.m151767b(RuntimeViewModel.class), new Function0<ViewModelStore>() { // from class: ru.yoomoney.sdk.auth.password.finish.PasswordFinishFragment$special$$inlined$viewModels$default$3
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            @NotNull
            public final ViewModelStore invoke() {
                return C26121a.m166004a(lazyA, "owner.viewModelStore");
            }
        }, new Function0<CreationExtras>() { // from class: ru.yoomoney.sdk.auth.password.finish.PasswordFinishFragment$special$$inlined$viewModels$default$4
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
        }, c26641e);
        this.processType = LazyKt.m150666b(new C26640d());
    }

    private final void finishProcess(Intent data) {
        FragmentActivity activity = getActivity();
        if (activity != null) {
            activity.setResult(100, data);
            activity.finish();
        }
    }

    public static /* synthetic */ void finishProcess$default(PasswordFinishFragment passwordFinishFragment, Intent intent, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            intent = null;
        }
        passwordFinishFragment.finishProcess(intent);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final AuthPasswordFinishBinding getBinding() {
        AuthPasswordFinishBinding authPasswordFinishBinding = this._binding;
        Intrinsics.m151741g(authPasswordFinishBinding);
        return authPasswordFinishBinding;
    }

    private final ProcessType getProcessType() {
        return (ProcessType) this.processType.getValue();
    }

    private final RuntimeViewModel<PasswordFinish.State, PasswordFinish.Action, PasswordFinish.Effect> getViewModel() {
        return (RuntimeViewModel) this.viewModel.getValue();
    }

    private final void setupIconClose() {
        ActionBar supportActionBar;
        FragmentActivity fragmentActivityRequireActivity = requireActivity();
        AppCompatActivity appCompatActivity = fragmentActivityRequireActivity instanceof AppCompatActivity ? (AppCompatActivity) fragmentActivityRequireActivity : null;
        if (appCompatActivity == null || (supportActionBar = appCompatActivity.getSupportActionBar()) == null) {
            return;
        }
        supportActionBar.mo521t(C26106R.drawable.ic_close_m);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void showEffect(PasswordFinish.Effect effect) {
        if (!Intrinsics.m151739e(effect, PasswordFinish.Effect.ShowLogin.INSTANCE)) {
            if (effect instanceof PasswordFinish.Effect.FinishWithResult) {
                finishProcess(((PasswordFinish.Effect.FinishWithResult) effect).getData());
            }
        } else {
            YooMoneyAuth yooMoneyAuth = YooMoneyAuth.INSTANCE;
            Context contextRequireContext = requireContext();
            Intrinsics.m151743i(contextRequireContext, "requireContext()");
            Config config = this.config;
            startActivityForResult(yooMoneyAuth.auth(contextRequireContext, config.copy((268435391 & 1) != 0 ? config.origin : null, (268435391 & 2) != 0 ? config.authCenterClientId : null, (268435391 & 4) != 0 ? config.authCenterClientSecret : null, (268435391 & 8) != 0 ? config.yandexClientId : null, (268435391 & 16) != 0 ? config.accessToken : null, (268435391 & 32) != 0 ? config.yandexPassportToken : null, (268435391 & 64) != 0 ? config.processType : Config.ProcessType.LOGIN, (268435391 & 128) != 0 ? config.phoneIdentifier : null, (268435391 & 256) != 0 ? config.themeScheme : null, (268435391 & 512) != 0 ? config.apiHost : null, (268435391 & 1024) != 0 ? config.isDebugMode : false, (268435391 & C13781a.f101803n) != 0 ? config.supportEmail : null, (268435391 & 4096) != 0 ? config.supportHelpUrl : null, (268435391 & Segment.SIZE) != 0 ? config.supportPhone : null, (268435391 & Http2.INITIAL_MAX_FRAME_SIZE) != 0 ? config.migrationBannerVisible : false, (268435391 & 32768) != 0 ? config.migrationBannerText : null, (268435391 & 65536) != 0 ? config.migrationBannerTextColor : null, (268435391 & 131072) != 0 ? config.migrationBannerButtonText : null, (268435391 & 262144) != 0 ? config.migrationBannerImageUrl : null, (268435391 & 524288) != 0 ? config.applicationUserAgent : null, (268435391 & ExtractorMediaSource.DEFAULT_LOADING_CHECK_INTERVAL_BYTES) != 0 ? config.remoteConfig : null, (268435391 & 2097152) != 0 ? config.showYooMoneyInfo : false, (268435391 & 4194304) != 0 ? config.prefilledData : null, (268435391 & 8388608) != 0 ? config.enableAutoEnrollment : false, (268435391 & 16777216) != 0 ? config.oauthParams : null, (268435391 & 33554432) != 0 ? config.qrAuthConfig : null, (268435391 & 67108864) != 0 ? config.identificationAccessible : false, (268435391 & 134217728) != 0 ? config.confirmationHelpActionVisible : false)), 1);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void showState(PasswordFinish.State state) {
        if (!(state instanceof PasswordFinish.State.Content)) {
            if (state instanceof PasswordFinish.State.Login) {
                ConstraintLayout constraintLayout = getBinding().parent;
                Intrinsics.m151743i(constraintLayout, "binding.parent");
                constraintLayout.setVisibility(8);
                return;
            }
            return;
        }
        ConstraintLayout constraintLayout2 = getBinding().parent;
        Intrinsics.m151743i(constraintLayout2, "binding.parent");
        constraintLayout2.setVisibility(0);
        EmptyStateLargeView emptyStateLargeView = getBinding().content;
        emptyStateLargeView.setTitle(getString(C26106R.string.auth_change_password_finish_title));
        emptyStateLargeView.setSubtitle(getString(C26106R.string.auth_change_password_finish_text));
        emptyStateLargeView.setIcon(AppCompatResources.m875b(requireContext(), C26106R.drawable.ic_apply_m));
        getBinding().button.setOnClickListener(new View.OnClickListener() { // from class: ru.yoomoney.sdk.auth.password.finish.a
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                PasswordFinishFragment.m168809showState$lambda1(this.f189263b, view);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: showState$lambda-1, reason: not valid java name */
    public static final void m168809showState$lambda1(PasswordFinishFragment this$0, View view) {
        Intrinsics.m151744j(this$0, "this$0");
        this$0.getViewModel().m167267j(PasswordFinish.Action.Login.INSTANCE);
    }

    @Override // ru.yoomoney.sdk.auth.base.BaseFragment
    public void back() {
        finishProcess$default(this, null, 1, null);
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
    public void onActivityResult(int requestCode, int resultCode, @Nullable Intent data) {
        RuntimeViewModel<PasswordFinish.State, PasswordFinish.Action, PasswordFinish.Effect> viewModel;
        Object closeWithResult;
        super.onActivityResult(requestCode, resultCode, data);
        if (requestCode != 1 || resultCode != -1) {
            viewModel = getViewModel();
            closeWithResult = PasswordFinish.Action.CancelLogin.INSTANCE;
        } else {
            if (data == null) {
                return;
            }
            viewModel = getViewModel();
            closeWithResult = new PasswordFinish.Action.CloseWithResult(data);
        }
        viewModel.m167267j(closeWithResult);
    }

    @Override // androidx.fragment.app.Fragment
    @Nullable
    public View onCreateView(@NotNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        Intrinsics.m151744j(inflater, "inflater");
        this._binding = AuthPasswordFinishBinding.inflate(inflater, container, false);
        return getBinding().getRoot();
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
        setupIconClose();
        RuntimeViewModel<PasswordFinish.State, PasswordFinish.Action, PasswordFinish.Effect> viewModel = getViewModel();
        LifecycleOwner viewLifecycleOwner = getViewLifecycleOwner();
        Intrinsics.m151743i(viewLifecycleOwner, "viewLifecycleOwner");
        CodeKt.m167214j(viewModel, viewLifecycleOwner, new C26637a(this), new C26638b(this), new C26639c());
        if (savedInstanceState == null) {
            getViewModel().m167267j(new PasswordFinish.Action.SendAnalyticsForScreen(getProcessType()));
        }
    }
}
