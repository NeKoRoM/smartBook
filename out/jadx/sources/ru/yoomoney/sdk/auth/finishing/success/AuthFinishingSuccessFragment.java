package ru.yoomoney.sdk.auth.finishing.success;

import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.appcompat.content.res.AppCompatResources;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentViewModelLazyKt;
import androidx.p504lifecycle.HasDefaultViewModelProviderFactory;
import androidx.p504lifecycle.LifecycleOwner;
import androidx.p504lifecycle.ViewModelProvider;
import androidx.p504lifecycle.ViewModelStore;
import androidx.p504lifecycle.ViewModelStoreOwner;
import androidx.p504lifecycle.viewmodel.CreationExtras;
import androidx.p507navigation.fragment.FragmentKt;
import com.mbridge.msdk.MBridgeConstans;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.Reflection;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import ru.yoomoney.sdk.auth.C26106R;
import ru.yoomoney.sdk.auth.YooMoneyAuth;
import ru.yoomoney.sdk.auth.about.C26121a;
import ru.yoomoney.sdk.auth.api.ProcessType;
import ru.yoomoney.sdk.auth.api.account.socialAccount.model.BindSocialAccountResult;
import ru.yoomoney.sdk.auth.api.model.ApplicationInfo;
import ru.yoomoney.sdk.auth.api.model.Scope;
import ru.yoomoney.sdk.auth.base.BaseFragment;
import ru.yoomoney.sdk.auth.databinding.AuthFinishingSuccessBinding;
import ru.yoomoney.sdk.auth.p464ui.AlertDialog;
import ru.yoomoney.sdk.auth.qrAuth.QrAuthDeclineWorkerKt;
import ru.yoomoney.sdk.auth.router.ProcessMapper;
import ru.yoomoney.sdk.auth.router.Router;
import ru.yoomoney.sdk.auth.utils.CoreFragmentExtensions;
import ru.yoomoney.sdk.auth.utils.ResourceMapper;
import ru.yoomoney.sdk.gui.dialog.YmAlertDialog;
import ru.yoomoney.sdk.gui.widget.TopBarDefault;
import ru.yoomoney.sdk.gui.widget.state_screen.EmptyStateLargeView;
import ru.yoomoney.sdk.gui.widget.text.TextBodyView;
import ru.yoomoney.sdk.march.CodeKt;
import ru.yoomoney.sdk.march.RuntimeViewModel;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(m150670d1 = {"\u0000\u0098\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\b\u0000\u0018\u00002\u00020\u0001B%\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t¢\u0006\u0002\u0010\nJ\b\u0010;\u001a\u00020<H\u0002J&\u0010=\u001a\u0004\u0018\u00010>2\u0006\u0010?\u001a\u00020@2\b\u0010A\u001a\u0004\u0018\u00010B2\b\u0010C\u001a\u0004\u0018\u00010DH\u0016J\b\u0010E\u001a\u00020<H\u0016J\u0010\u0010F\u001a\u00020G2\u0006\u0010H\u001a\u00020IH\u0016J\u001a\u0010J\u001a\u00020<2\u0006\u0010K\u001a\u00020>2\b\u0010C\u001a\u0004\u0018\u00010DH\u0016J\u0010\u0010L\u001a\u00020<2\u0006\u0010\u0013\u001a\u00020\u0014H\u0002J\u0010\u0010M\u001a\u00020<2\u0006\u0010N\u001a\u000206H\u0002J\u0010\u0010O\u001a\u00020<2\u0006\u0010P\u001a\u000204H\u0002R\u0010\u0010\u000b\u001a\u0004\u0018\u00010\fX\u0082\u000e¢\u0006\u0002\n\u0000R\u001b\u0010\r\u001a\u00020\u000e8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u000f\u0010\u0010R\u001d\u0010\u0013\u001a\u0004\u0018\u00010\u00148BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0017\u0010\u0012\u001a\u0004\b\u0015\u0010\u0016R\u001d\u0010\u0018\u001a\u0004\u0018\u00010\u00198BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u001c\u0010\u0012\u001a\u0004\b\u001a\u0010\u001bR\u0014\u0010\u001d\u001a\u00020\f8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u001e\u0010\u001fR\u001b\u0010 \u001a\u00020\u000e8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\"\u0010\u0012\u001a\u0004\b!\u0010\u0010R\u0014\u0010\u0006\u001a\u00020\u0007X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b#\u0010$R\u001b\u0010%\u001a\u00020&8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b)\u0010\u0012\u001a\u0004\b'\u0010(R\u0014\u0010\b\u001a\u00020\tX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b*\u0010+R\u0014\u0010\u0004\u001a\u00020\u0005X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b,\u0010-R\u0014\u0010.\u001a\u00020/8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b0\u00101R1\u00102\u001a\u0018\u0012\u0004\u0012\u000204\u0012\u0004\u0012\u000205\u0012\u0004\u0012\u00020603j\u0002`78BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b:\u0010\u0012\u001a\u0004\b8\u00109R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006Q"}, m150671d2 = {"Lru/yoomoney/sdk/auth/finishing/success/AuthFinishingSuccessFragment;", "Lru/yoomoney/sdk/auth/base/BaseFragment;", "viewModelFactory", "Landroidx/lifecycle/ViewModelProvider$Factory;", "router", "Lru/yoomoney/sdk/auth/router/Router;", "processMapper", "Lru/yoomoney/sdk/auth/router/ProcessMapper;", "resourceMapper", "Lru/yoomoney/sdk/auth/utils/ResourceMapper;", "(Landroidx/lifecycle/ViewModelProvider$Factory;Lru/yoomoney/sdk/auth/router/Router;Lru/yoomoney/sdk/auth/router/ProcessMapper;Lru/yoomoney/sdk/auth/utils/ResourceMapper;)V", "_binding", "Lru/yoomoney/sdk/auth/databinding/AuthFinishingSuccessBinding;", YooMoneyAuth.KEY_ACCESS_TOKEN, "", "getAccessToken", "()Ljava/lang/String;", "accessToken$delegate", "Lkotlin/Lazy;", "applicationInfo", "Lru/yoomoney/sdk/auth/api/model/ApplicationInfo;", "getApplicationInfo", "()Lru/yoomoney/sdk/auth/api/model/ApplicationInfo;", "applicationInfo$delegate", "bindSocialAccountResult", "Lru/yoomoney/sdk/auth/api/account/socialAccount/model/BindSocialAccountResult;", "getBindSocialAccountResult", "()Lru/yoomoney/sdk/auth/api/account/socialAccount/model/BindSocialAccountResult;", "bindSocialAccountResult$delegate", "binding", "getBinding", "()Lru/yoomoney/sdk/auth/databinding/AuthFinishingSuccessBinding;", QrAuthDeclineWorkerKt.KEY_PROCESS_ID, "getProcessId", "processId$delegate", "getProcessMapper", "()Lru/yoomoney/sdk/auth/router/ProcessMapper;", "processType", "Lru/yoomoney/sdk/auth/api/ProcessType;", "getProcessType", "()Lru/yoomoney/sdk/auth/api/ProcessType;", "processType$delegate", "getResourceMapper", "()Lru/yoomoney/sdk/auth/utils/ResourceMapper;", "getRouter", "()Lru/yoomoney/sdk/auth/router/Router;", "topBar", "Lru/yoomoney/sdk/gui/widget/TopBarDefault;", "getTopBar", "()Lru/yoomoney/sdk/gui/widget/TopBarDefault;", "viewModel", "Lru/yoomoney/sdk/march/RuntimeViewModel;", "Lru/yoomoney/sdk/auth/finishing/success/AuthFinishingSuccess$State;", "Lru/yoomoney/sdk/auth/finishing/success/AuthFinishingSuccess$Action;", "Lru/yoomoney/sdk/auth/finishing/success/AuthFinishingSuccess$Effect;", "Lru/yoomoney/sdk/auth/finishing/success/AuthFinishingViewModel;", "getViewModel", "()Lru/yoomoney/sdk/march/RuntimeViewModel;", "viewModel$delegate", "initErrorView", "", "onCreateView", "Landroid/view/View;", "inflater", "Landroid/view/LayoutInflater;", "container", "Landroid/view/ViewGroup;", "savedInstanceState", "Landroid/os/Bundle;", "onDestroyView", "onOptionsItemSelected", "", "item", "Landroid/view/MenuItem;", "onViewCreated", MBridgeConstans.DYNAMIC_VIEW_KEY_VIEW, "setupContentView", "showEffect", "effect", "showState", "state", "auth_release"}, m150672k = 1, m150673mv = {1, 7, 1}, m150675xi = 48)
public final class AuthFinishingSuccessFragment extends BaseFragment {

    @Nullable
    private AuthFinishingSuccessBinding _binding;

    /* JADX INFO: renamed from: accessToken$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy accessToken;

    /* JADX INFO: renamed from: applicationInfo$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy applicationInfo;

    /* JADX INFO: renamed from: bindSocialAccountResult$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy bindSocialAccountResult;

    /* JADX INFO: renamed from: processId$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy processId;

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

    /* JADX INFO: renamed from: ru.yoomoney.sdk.auth.finishing.success.AuthFinishingSuccessFragment$a */
    /* JADX INFO: loaded from: classes9.dex */
    public static final class C26439a extends Lambda implements Function0<String> {
        public C26439a() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return AuthFinishingSuccessFragmentArgs.fromBundle(AuthFinishingSuccessFragment.this.requireArguments()).getAccessToken();
        }
    }

    /* JADX INFO: renamed from: ru.yoomoney.sdk.auth.finishing.success.AuthFinishingSuccessFragment$b */
    /* JADX INFO: loaded from: classes7.dex */
    public static final class C26440b extends Lambda implements Function0<ApplicationInfo> {
        public C26440b() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            Bundle arguments = AuthFinishingSuccessFragment.this.getArguments();
            if (arguments != null) {
                return AuthFinishingSuccessFragmentArgs.fromBundle(arguments).getApplicationInfo();
            }
            throw new IllegalArgumentException("Required value was null.");
        }
    }

    /* JADX INFO: renamed from: ru.yoomoney.sdk.auth.finishing.success.AuthFinishingSuccessFragment$c */
    /* JADX INFO: loaded from: classes11.dex */
    public static final class C26441c extends Lambda implements Function0<BindSocialAccountResult> {
        public C26441c() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            Bundle arguments = AuthFinishingSuccessFragment.this.getArguments();
            if (arguments != null) {
                return AuthFinishingSuccessFragmentArgs.fromBundle(arguments).getBindSocialAccountResult();
            }
            throw new IllegalArgumentException("Required value was null.");
        }
    }

    /* JADX INFO: renamed from: ru.yoomoney.sdk.auth.finishing.success.AuthFinishingSuccessFragment$d */
    /* JADX INFO: loaded from: classes4.dex */
    public /* synthetic */ class C26442d extends FunctionReferenceImpl implements Function1<AuthFinishingSuccess.State, Unit> {
        public C26442d(Object obj) {
            super(1, obj, AuthFinishingSuccessFragment.class, "showState", "showState(Lru/yoomoney/sdk/auth/finishing/success/AuthFinishingSuccess$State;)V", 0);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Object obj) {
            AuthFinishingSuccess.State p2 = (AuthFinishingSuccess.State) obj;
            Intrinsics.m151744j(p2, "p0");
            ((AuthFinishingSuccessFragment) this.receiver).showState(p2);
            return Unit.f175455a;
        }
    }

    /* JADX INFO: renamed from: ru.yoomoney.sdk.auth.finishing.success.AuthFinishingSuccessFragment$e */
    /* JADX INFO: loaded from: classes6.dex */
    public /* synthetic */ class C26443e extends FunctionReferenceImpl implements Function1<AuthFinishingSuccess.Effect, Unit> {
        public C26443e(Object obj) {
            super(1, obj, AuthFinishingSuccessFragment.class, "showEffect", "showEffect(Lru/yoomoney/sdk/auth/finishing/success/AuthFinishingSuccess$Effect;)V", 0);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Object obj) {
            AuthFinishingSuccess.Effect p2 = (AuthFinishingSuccess.Effect) obj;
            Intrinsics.m151744j(p2, "p0");
            ((AuthFinishingSuccessFragment) this.receiver).showEffect(p2);
            return Unit.f175455a;
        }
    }

    /* JADX INFO: renamed from: ru.yoomoney.sdk.auth.finishing.success.AuthFinishingSuccessFragment$f */
    /* JADX INFO: loaded from: classes13.dex */
    public static final class C26444f extends Lambda implements Function1<Throwable, Unit> {
        public C26444f() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Object obj) {
            Throwable it = (Throwable) obj;
            Intrinsics.m151744j(it, "it");
            FrameLayout frameLayout = AuthFinishingSuccessFragment.this.getBinding().root;
            Intrinsics.m151743i(frameLayout, "binding.root");
            String string = AuthFinishingSuccessFragment.this.getString(C26106R.string.auth_default_error);
            Intrinsics.m151743i(string, "getString(R.string.auth_default_error)");
            CoreFragmentExtensions.noticeError(frameLayout, string);
            return Unit.f175455a;
        }
    }

    /* JADX INFO: renamed from: ru.yoomoney.sdk.auth.finishing.success.AuthFinishingSuccessFragment$g */
    /* JADX INFO: loaded from: classes9.dex */
    public static final class C26445g extends Lambda implements Function0<String> {
        public C26445g() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            Bundle arguments = AuthFinishingSuccessFragment.this.getArguments();
            if (arguments == null) {
                throw new IllegalArgumentException("Required value was null.");
            }
            String processId = AuthFinishingSuccessFragmentArgs.fromBundle(arguments).getProcessId();
            Intrinsics.m151743i(processId, "fromBundle(\n            …ents)\n        ).processId");
            return processId;
        }
    }

    /* JADX INFO: renamed from: ru.yoomoney.sdk.auth.finishing.success.AuthFinishingSuccessFragment$h */
    public static final class C26446h extends Lambda implements Function0<ProcessType> {
        public C26446h() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            Bundle arguments = AuthFinishingSuccessFragment.this.getArguments();
            if (arguments == null) {
                throw new IllegalArgumentException("Required value was null.");
            }
            ProcessType processType = AuthFinishingSuccessFragmentArgs.fromBundle(arguments).getProcessType();
            Intrinsics.m151743i(processType, "fromBundle(\n            …ts)\n        ).processType");
            return processType;
        }
    }

    /* JADX INFO: renamed from: ru.yoomoney.sdk.auth.finishing.success.AuthFinishingSuccessFragment$i */
    /* JADX INFO: loaded from: classes14.dex */
    public static final class C26447i extends Lambda implements Function1<String, CharSequence> {

        /* JADX INFO: renamed from: a */
        public static final C26447i f188957a = new C26447i();

        public C26447i() {
            super(1);
        }

        @NotNull
        /* JADX INFO: renamed from: a */
        public static String m166050a(@NotNull String it) {
            Intrinsics.m151744j(it, "it");
            return "— " + it + "\n";
        }

        @Override // kotlin.jvm.functions.Function1
        public final /* bridge */ /* synthetic */ Object invoke(Object obj) {
            return m166050a((String) obj);
        }
    }

    /* JADX INFO: renamed from: ru.yoomoney.sdk.auth.finishing.success.AuthFinishingSuccessFragment$j */
    /* JADX INFO: loaded from: classes4.dex */
    public static final class C26448j extends Lambda implements Function0<Unit> {

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ AuthFinishingSuccess.State f188959b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C26448j(AuthFinishingSuccess.State state) {
            super(0);
            this.f188959b = state;
        }

        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            AuthFinishingSuccessFragment.this.getViewModel().m167267j(new AuthFinishingSuccess.Action.LoadAccount(AuthFinishingSuccessFragment.this.getProcessType(), ((AuthFinishingSuccess.State.ErrorAccount) this.f188959b).getAccessToken(), AuthFinishingSuccessFragment.this.getBindSocialAccountResult()));
            return Unit.f175455a;
        }
    }

    /* JADX INFO: renamed from: ru.yoomoney.sdk.auth.finishing.success.AuthFinishingSuccessFragment$k */
    /* JADX INFO: loaded from: classes5.dex */
    public static final class C26449k extends Lambda implements Function0<Unit> {
        public C26449k() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            AuthFinishingSuccessFragment.this.getViewModel().m167267j(new AuthFinishingSuccess.Action.LoadAcquire(AuthFinishingSuccessFragment.this.getProcessType(), AuthFinishingSuccessFragment.this.getProcessId()));
            return Unit.f175455a;
        }
    }

    /* JADX INFO: renamed from: ru.yoomoney.sdk.auth.finishing.success.AuthFinishingSuccessFragment$l */
    /* JADX INFO: loaded from: classes7.dex */
    public static final class C26450l extends Lambda implements Function0<ViewModelProvider.Factory> {
        public C26450l() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return AuthFinishingSuccessFragment.this.viewModelFactory;
        }
    }

    public AuthFinishingSuccessFragment(@NotNull ViewModelProvider.Factory viewModelFactory, @NotNull Router router, @NotNull ProcessMapper processMapper, @NotNull ResourceMapper resourceMapper) {
        Intrinsics.m151744j(viewModelFactory, "viewModelFactory");
        Intrinsics.m151744j(router, "router");
        Intrinsics.m151744j(processMapper, "processMapper");
        Intrinsics.m151744j(resourceMapper, "resourceMapper");
        this.viewModelFactory = viewModelFactory;
        this.router = router;
        this.processMapper = processMapper;
        this.resourceMapper = resourceMapper;
        this.accessToken = LazyKt.m150666b(new C26439a());
        this.processId = LazyKt.m150666b(new C26445g());
        this.processType = LazyKt.m150666b(new C26446h());
        this.bindSocialAccountResult = LazyKt.m150666b(new C26441c());
        this.applicationInfo = LazyKt.m150666b(new C26440b());
        C26450l c26450l = new C26450l();
        final Function0<Fragment> function0 = new Function0<Fragment>() { // from class: ru.yoomoney.sdk.auth.finishing.success.AuthFinishingSuccessFragment$special$$inlined$viewModels$default$1
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            @NotNull
            public final Fragment invoke() {
                return this;
            }
        };
        final Lazy lazyA = LazyKt.m150665a(LazyThreadSafetyMode.NONE, new Function0<ViewModelStoreOwner>() { // from class: ru.yoomoney.sdk.auth.finishing.success.AuthFinishingSuccessFragment$special$$inlined$viewModels$default$2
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
        this.viewModel = FragmentViewModelLazyKt.m31182c(this, Reflection.m151767b(RuntimeViewModel.class), new Function0<ViewModelStore>() { // from class: ru.yoomoney.sdk.auth.finishing.success.AuthFinishingSuccessFragment$special$$inlined$viewModels$default$3
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            @NotNull
            public final ViewModelStore invoke() {
                return C26121a.m166004a(lazyA, "owner.viewModelStore");
            }
        }, new Function0<CreationExtras>() { // from class: ru.yoomoney.sdk.auth.finishing.success.AuthFinishingSuccessFragment$special$$inlined$viewModels$default$4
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
        }, c26450l);
    }

    private final String getAccessToken() {
        return (String) this.accessToken.getValue();
    }

    private final ApplicationInfo getApplicationInfo() {
        return (ApplicationInfo) this.applicationInfo.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final BindSocialAccountResult getBindSocialAccountResult() {
        return (BindSocialAccountResult) this.bindSocialAccountResult.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final AuthFinishingSuccessBinding getBinding() {
        AuthFinishingSuccessBinding authFinishingSuccessBinding = this._binding;
        Intrinsics.m151741g(authFinishingSuccessBinding);
        return authFinishingSuccessBinding;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final String getProcessId() {
        return (String) this.processId.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final ProcessType getProcessType() {
        return (ProcessType) this.processType.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final RuntimeViewModel<AuthFinishingSuccess.State, AuthFinishingSuccess.Action, AuthFinishingSuccess.Effect> getViewModel() {
        return (RuntimeViewModel) this.viewModel.getValue();
    }

    private final void initErrorView() {
        EmptyStateLargeView emptyStateLargeView = getBinding().errorContainer;
        emptyStateLargeView.setIcon(AppCompatResources.m875b(requireContext(), C26106R.drawable.ic_close_m));
        emptyStateLargeView.setAction(getString(C26106R.string.auth_action_try_again));
    }

    private final void setupContentView(ApplicationInfo applicationInfo) {
        getTopBar().getToolbar().setNavigationIcon((Drawable) null);
        ConstraintLayout constraintLayout = getBinding().contentContainer;
        getBinding().title.setText(getString(C26106R.string.auth_allow_access_title));
        TextBodyView textBodyView = getBinding().subtitle;
        String string = getString(C26106R.string.auth_allow_access_subtitle, applicationInfo.getTitle());
        List<Scope> scopes = applicationInfo.getScopes();
        ArrayList arrayList = new ArrayList();
        Iterator<T> it = scopes.iterator();
        while (it.hasNext()) {
            CollectionsKt.m151060E(arrayList, ((Scope) it.next()).getTitles());
        }
        textBodyView.setText(string + CollectionsKt.m151091E0(arrayList, "", null, null, 0, null, C26447i.f188957a, 30, null));
        getBinding().primaryAction.setOnClickListener(new View.OnClickListener() { // from class: ru.yoomoney.sdk.auth.finishing.success.a
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                AuthFinishingSuccessFragment.m168787setupContentView$lambda5$lambda2(this.f188962b, view);
            }
        });
        getBinding().secondaryAction.setOnClickListener(new View.OnClickListener() { // from class: ru.yoomoney.sdk.auth.finishing.success.b
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                AuthFinishingSuccessFragment.m168788setupContentView$lambda5$lambda4(this.f188963b, view);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: setupContentView$lambda-5$lambda-2, reason: not valid java name */
    public static final void m168787setupContentView$lambda5$lambda2(AuthFinishingSuccessFragment this$0, View view) {
        Intrinsics.m151744j(this$0, "this$0");
        this$0.getViewModel().m167267j(new AuthFinishingSuccess.Action.LoadAcquire(this$0.getProcessType(), this$0.getProcessId()));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: setupContentView$lambda-5$lambda-4, reason: not valid java name */
    public static final void m168788setupContentView$lambda5$lambda4(final AuthFinishingSuccessFragment this$0, View view) {
        Intrinsics.m151744j(this$0, "this$0");
        YmAlertDialog.DialogContent dialogContent = new YmAlertDialog.DialogContent(this$0.getString(C26106R.string.auth_allow_access_dialog_title), this$0.getString(C26106R.string.auth_allow_access_dialog_message), this$0.getString(C26106R.string.auth_allow_access_dialog_negative_action), this$0.getString(C26106R.string.auth_allow_access_dialog_positive_action), true, false, 32, null);
        AlertDialog.Companion companion = AlertDialog.INSTANCE;
        FragmentManager childFragmentManager = this$0.getChildFragmentManager();
        Intrinsics.m151743i(childFragmentManager, "childFragmentManager");
        final AlertDialog alertDialogCreate = companion.create(childFragmentManager, dialogContent);
        alertDialogCreate.attachListener(new YmAlertDialog.DialogListener() { // from class: ru.yoomoney.sdk.auth.finishing.success.AuthFinishingSuccessFragment$setupContentView$1$4$1$1
            @Override // ru.yoomoney.sdk.gui.dialog.YmAlertDialog.DialogListener
            public void onDismiss() {
                YmAlertDialog.DialogListener.DefaultImpls.m166174a(this);
            }

            @Override // ru.yoomoney.sdk.gui.dialog.YmAlertDialog.DialogListener
            public void onNegativeClick() {
                this$0.getViewModel().m167267j(new AuthFinishingSuccess.Action.LoadAcquire(this$0.getProcessType(), this$0.getProcessId()));
            }

            @Override // ru.yoomoney.sdk.gui.dialog.YmAlertDialog.DialogListener
            public void onPositiveClick() {
                FragmentKt.m39021a(alertDialogCreate).m38627Q(this$0.getRouter().reset());
            }
        });
        FragmentManager childFragmentManager2 = this$0.getChildFragmentManager();
        Intrinsics.m151743i(childFragmentManager2, "childFragmentManager");
        alertDialogCreate.show(childFragmentManager2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void showEffect(AuthFinishingSuccess.Effect effect) {
        if (effect instanceof AuthFinishingSuccess.Effect.ShowNextStep) {
            BaseFragment.navigate$auth_release$default(this, ((AuthFinishingSuccess.Effect.ShowNextStep) effect).getProcess(), null, 2, null);
        } else if (effect instanceof AuthFinishingSuccess.Effect.Finish) {
            AuthFinishingSuccess.Effect.Finish finish = (AuthFinishingSuccess.Effect.Finish) effect;
            finishAuthWithResult$auth_release(finish.getAccessToken(), finish.getUserAccount(), getProcessType() == ProcessType.MIGRATION);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void showState(AuthFinishingSuccess.State state) {
        if (state instanceof AuthFinishingSuccess.State.Content) {
            setupContentView(((AuthFinishingSuccess.State.Content) state).getApplicationInfo());
            getBinding().stateFlipper.m166350b();
            return;
        }
        if (state instanceof AuthFinishingSuccess.State.Progress) {
            getBinding().stateFlipper.m166353e();
            return;
        }
        if (state instanceof AuthFinishingSuccess.State.ErrorAccount) {
            getBinding().errorContainer.setSubtitle(getResourceMapper().map(((AuthFinishingSuccess.State.ErrorAccount) state).getFailure()));
            getBinding().errorContainer.setActionListener(new C26448j(state));
        } else {
            if (!(state instanceof AuthFinishingSuccess.State.ErrorAcquire)) {
                return;
            }
            getBinding().errorContainer.setSubtitle(getResourceMapper().map(((AuthFinishingSuccess.State.ErrorAcquire) state).getFailure()));
            getBinding().errorContainer.setActionListener(new C26449k());
        }
        getBinding().stateFlipper.m166352d();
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
    @Nullable
    public View onCreateView(@NotNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        Intrinsics.m151744j(inflater, "inflater");
        this._binding = AuthFinishingSuccessBinding.inflate(inflater, container, false);
        return getBinding().root;
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroyView() {
        super.onDestroyView();
        this._binding = null;
    }

    @Override // ru.yoomoney.sdk.auth.base.BaseFragment, androidx.fragment.app.Fragment
    public boolean onOptionsItemSelected(@NotNull MenuItem item) {
        FragmentActivity activity;
        Intrinsics.m151744j(item, "item");
        if (item.getItemId() == 16908332 && (activity = getActivity()) != null) {
            activity.finish();
        }
        return super.onOptionsItemSelected(item);
    }

    @Override // ru.yoomoney.sdk.auth.base.BaseFragment, androidx.fragment.app.Fragment
    public void onViewCreated(@NotNull View view, @Nullable Bundle savedInstanceState) {
        Intrinsics.m151744j(view, "view");
        super.onViewCreated(view, savedInstanceState);
        initErrorView();
        RuntimeViewModel<AuthFinishingSuccess.State, AuthFinishingSuccess.Action, AuthFinishingSuccess.Effect> viewModel = getViewModel();
        LifecycleOwner viewLifecycleOwner = getViewLifecycleOwner();
        Intrinsics.m151743i(viewLifecycleOwner, "viewLifecycleOwner");
        CodeKt.m167214j(viewModel, viewLifecycleOwner, new C26442d(this), new C26443e(this), new C26444f());
        String accessToken = getAccessToken();
        Intrinsics.m151743i(accessToken, "accessToken");
        if (StringsKt.m158041n0(accessToken)) {
            ApplicationInfo applicationInfo = getApplicationInfo();
            getViewModel().m167267j(applicationInfo != null ? new AuthFinishingSuccess.Action.LoadAppInfo(applicationInfo) : new AuthFinishingSuccess.Action.LoadAcquire(getProcessType(), getProcessId()));
            return;
        }
        RuntimeViewModel<AuthFinishingSuccess.State, AuthFinishingSuccess.Action, AuthFinishingSuccess.Effect> viewModel2 = getViewModel();
        ProcessType processType = getProcessType();
        String accessToken2 = getAccessToken();
        Intrinsics.m151743i(accessToken2, "accessToken");
        viewModel2.m167267j(new AuthFinishingSuccess.Action.LoadAccount(processType, accessToken2, getBindSocialAccountResult()));
    }
}
