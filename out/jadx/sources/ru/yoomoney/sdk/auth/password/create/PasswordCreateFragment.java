package ru.yoomoney.sdk.auth.password.create;

import android.content.Context;
import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;
import android.text.method.LinkMovementMethod;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.fragment.app.Fragment;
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
import org.threeten.p424bp.OffsetDateTime;
import ru.yoomoney.sdk.auth.C26106R;
import ru.yoomoney.sdk.auth.RemoteConfig;
import ru.yoomoney.sdk.auth.about.C26121a;
import ru.yoomoney.sdk.auth.api.ProcessType;
import ru.yoomoney.sdk.auth.api.model.ErrorPasswordRequirementsViolated;
import ru.yoomoney.sdk.auth.api.model.ProcessError;
import ru.yoomoney.sdk.auth.base.BaseFragment;
import ru.yoomoney.sdk.auth.databinding.AuthPasswordCreateBinding;
import ru.yoomoney.sdk.auth.p464ui.AlertDialog;
import ru.yoomoney.sdk.auth.p464ui.ColorScheme;
import ru.yoomoney.sdk.auth.p464ui.PasswordInputView;
import ru.yoomoney.sdk.auth.p464ui.ProgressBar;
import ru.yoomoney.sdk.auth.qrAuth.QrAuthDeclineWorkerKt;
import ru.yoomoney.sdk.auth.router.ProcessMapper;
import ru.yoomoney.sdk.auth.router.Router;
import ru.yoomoney.sdk.auth.utils.CoreFragmentExtensions;
import ru.yoomoney.sdk.auth.utils.ResourceMapper;
import ru.yoomoney.sdk.auth.utils.StringExtensionsKt;
import ru.yoomoney.sdk.gui.dialog.YmAlertDialog;
import ru.yoomoney.sdk.gui.utils.extensions.ViewExtensions;
import ru.yoomoney.sdk.gui.widget.TopBarDefault;
import ru.yoomoney.sdk.gui.widget.text.TextCaption2View;
import ru.yoomoney.sdk.march.CodeKt;
import ru.yoomoney.sdk.march.RuntimeViewModel;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(m150670d1 = {"\u0000¢\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0000\u0018\u00002\u00020\u0001B-\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\n\u001a\u00020\u000b¢\u0006\u0002\u0010\fJ&\u00109\u001a\u0004\u0018\u00010:2\u0006\u0010;\u001a\u00020<2\b\u0010=\u001a\u0004\u0018\u00010>2\b\u0010?\u001a\u0004\u0018\u00010@H\u0016J\b\u0010A\u001a\u00020BH\u0016J\u001a\u0010C\u001a\u00020B2\u0006\u0010D\u001a\u00020:2\b\u0010?\u001a\u0004\u0018\u00010@H\u0016J\b\u0010E\u001a\u00020BH\u0002J\u0010\u0010F\u001a\u00020B2\u0006\u0010G\u001a\u000204H\u0002J\u0010\u0010H\u001a\u00020B2\u0006\u0010I\u001a\u00020JH\u0002J\u0010\u0010K\u001a\u00020B2\u0006\u0010L\u001a\u00020MH\u0002J\b\u0010N\u001a\u00020BH\u0002J\u0010\u0010O\u001a\u00020B2\u0006\u0010L\u001a\u000202H\u0002J\u0018\u0010P\u001a\u00020B2\u0006\u0010Q\u001a\u00020\u00192\u0006\u0010R\u001a\u00020\u0019H\u0002R\u0010\u0010\r\u001a\u0004\u0018\u00010\u000eX\u0082\u000e¢\u0006\u0002\n\u0000R\u0014\u0010\u000f\u001a\u00020\u000e8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u0010\u0010\u0011R\u001b\u0010\u0012\u001a\u00020\u00138BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0014\u0010\u0015R\u001b\u0010\u0018\u001a\u00020\u00198BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u001b\u0010\u0017\u001a\u0004\b\u0018\u0010\u001aR\u001b\u0010\u001c\u001a\u00020\u001d8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b \u0010\u0017\u001a\u0004\b\u001e\u0010\u001fR\u0014\u0010\b\u001a\u00020\tX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b!\u0010\"R\u001b\u0010#\u001a\u00020$8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b'\u0010\u0017\u001a\u0004\b%\u0010&R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\n\u001a\u00020\u000bX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b(\u0010)R\u0014\u0010\u0006\u001a\u00020\u0007X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b*\u0010+R\u0014\u0010,\u001a\u00020-8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b.\u0010/R1\u00100\u001a\u0018\u0012\u0004\u0012\u000202\u0012\u0004\u0012\u000203\u0012\u0004\u0012\u00020401j\u0002`58BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b8\u0010\u0017\u001a\u0004\b6\u00107R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006S"}, m150671d2 = {"Lru/yoomoney/sdk/auth/password/create/PasswordCreateFragment;", "Lru/yoomoney/sdk/auth/base/BaseFragment;", "remoteConfig", "Lru/yoomoney/sdk/auth/RemoteConfig;", "viewModelFactory", "Landroidx/lifecycle/ViewModelProvider$Factory;", "router", "Lru/yoomoney/sdk/auth/router/Router;", "processMapper", "Lru/yoomoney/sdk/auth/router/ProcessMapper;", "resourceMapper", "Lru/yoomoney/sdk/auth/utils/ResourceMapper;", "(Lru/yoomoney/sdk/auth/RemoteConfig;Landroidx/lifecycle/ViewModelProvider$Factory;Lru/yoomoney/sdk/auth/router/Router;Lru/yoomoney/sdk/auth/router/ProcessMapper;Lru/yoomoney/sdk/auth/utils/ResourceMapper;)V", "_binding", "Lru/yoomoney/sdk/auth/databinding/AuthPasswordCreateBinding;", "binding", "getBinding", "()Lru/yoomoney/sdk/auth/databinding/AuthPasswordCreateBinding;", "expireAt", "Lorg/threeten/bp/OffsetDateTime;", "getExpireAt", "()Lorg/threeten/bp/OffsetDateTime;", "expireAt$delegate", "Lkotlin/Lazy;", "isEmailSet", "", "()Z", "isEmailSet$delegate", QrAuthDeclineWorkerKt.KEY_PROCESS_ID, "", "getProcessId", "()Ljava/lang/String;", "processId$delegate", "getProcessMapper", "()Lru/yoomoney/sdk/auth/router/ProcessMapper;", "processType", "Lru/yoomoney/sdk/auth/api/ProcessType;", "getProcessType", "()Lru/yoomoney/sdk/auth/api/ProcessType;", "processType$delegate", "getResourceMapper", "()Lru/yoomoney/sdk/auth/utils/ResourceMapper;", "getRouter", "()Lru/yoomoney/sdk/auth/router/Router;", "topBar", "Lru/yoomoney/sdk/gui/widget/TopBarDefault;", "getTopBar", "()Lru/yoomoney/sdk/gui/widget/TopBarDefault;", "viewModel", "Lru/yoomoney/sdk/march/RuntimeViewModel;", "Lru/yoomoney/sdk/auth/password/create/PasswordCreate$State;", "Lru/yoomoney/sdk/auth/password/create/PasswordCreate$Action;", "Lru/yoomoney/sdk/auth/password/create/PasswordCreate$Effect;", "Lru/yoomoney/sdk/auth/password/create/PasswordCreateViewModel;", "getViewModel", "()Lru/yoomoney/sdk/march/RuntimeViewModel;", "viewModel$delegate", "onCreateView", "Landroid/view/View;", "inflater", "Landroid/view/LayoutInflater;", "container", "Landroid/view/ViewGroup;", "savedInstanceState", "Landroid/os/Bundle;", "onDestroyView", "", "onViewCreated", MBridgeConstans.DYNAMIC_VIEW_KEY_VIEW, "setupViews", "showEffect", "effect", "showError", "error", "Lru/yoomoney/sdk/auth/api/model/ProcessError;", "showFillingPasswordState", "state", "Lru/yoomoney/sdk/auth/password/create/PasswordCreate$State$FillingPassword;", "showProgressState", "showState", "showValidations", "isValidFirstPassword", "isValidSecondPassword", "auth_release"}, m150672k = 1, m150673mv = {1, 7, 1}, m150675xi = 48)
public final class PasswordCreateFragment extends BaseFragment {

    @Nullable
    private AuthPasswordCreateBinding _binding;

    /* JADX INFO: renamed from: expireAt$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy expireAt;

    /* JADX INFO: renamed from: isEmailSet$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy isEmailSet;

    /* JADX INFO: renamed from: processId$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy processId;

    @NotNull
    private final ProcessMapper processMapper;

    /* JADX INFO: renamed from: processType$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy processType;

    @NotNull
    private final RemoteConfig remoteConfig;

    @NotNull
    private final ResourceMapper resourceMapper;

    @NotNull
    private final Router router;

    /* JADX INFO: renamed from: viewModel$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy viewModel;

    @NotNull
    private final ViewModelProvider.Factory viewModelFactory;

    /* JADX INFO: renamed from: ru.yoomoney.sdk.auth.password.create.PasswordCreateFragment$a */
    /* JADX INFO: loaded from: classes11.dex */
    public static final class C26589a extends Lambda implements Function0<OffsetDateTime> {
        public C26589a() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            OffsetDateTime expireAt = PasswordCreateFragmentArgs.fromBundle(PasswordCreateFragment.this.requireArguments()).getExpireAt();
            Intrinsics.m151743i(expireAt, "fromBundle(requireArguments()).expireAt");
            return expireAt;
        }
    }

    /* JADX INFO: renamed from: ru.yoomoney.sdk.auth.password.create.PasswordCreateFragment$b */
    /* JADX INFO: loaded from: classes12.dex */
    public static final class C26590b extends Lambda implements Function0<Boolean> {
        public C26590b() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            Bundle arguments = PasswordCreateFragment.this.getArguments();
            if (arguments != null) {
                return Boolean.valueOf(PasswordCreateFragmentArgs.fromBundle(arguments).getIsEmailSet());
            }
            throw new IllegalArgumentException("Required value was null.");
        }
    }

    /* JADX INFO: renamed from: ru.yoomoney.sdk.auth.password.create.PasswordCreateFragment$c */
    /* JADX INFO: loaded from: classes.dex */
    public /* synthetic */ class C26591c extends FunctionReferenceImpl implements Function1<PasswordCreate.State, Unit> {
        public C26591c(Object obj) {
            super(1, obj, PasswordCreateFragment.class, "showState", "showState(Lru/yoomoney/sdk/auth/password/create/PasswordCreate$State;)V", 0);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Object obj) {
            PasswordCreate.State p2 = (PasswordCreate.State) obj;
            Intrinsics.m151744j(p2, "p0");
            ((PasswordCreateFragment) this.receiver).showState(p2);
            return Unit.f175455a;
        }
    }

    /* JADX INFO: renamed from: ru.yoomoney.sdk.auth.password.create.PasswordCreateFragment$d */
    /* JADX INFO: loaded from: classes6.dex */
    public /* synthetic */ class C26592d extends FunctionReferenceImpl implements Function1<PasswordCreate.Effect, Unit> {
        public C26592d(Object obj) {
            super(1, obj, PasswordCreateFragment.class, "showEffect", "showEffect(Lru/yoomoney/sdk/auth/password/create/PasswordCreate$Effect;)V", 0);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Object obj) {
            PasswordCreate.Effect p2 = (PasswordCreate.Effect) obj;
            Intrinsics.m151744j(p2, "p0");
            ((PasswordCreateFragment) this.receiver).showEffect(p2);
            return Unit.f175455a;
        }
    }

    /* JADX INFO: renamed from: ru.yoomoney.sdk.auth.password.create.PasswordCreateFragment$e */
    /* JADX INFO: loaded from: classes.dex */
    public static final class C26593e extends Lambda implements Function1<Throwable, Unit> {
        public C26593e() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Object obj) {
            Throwable it = (Throwable) obj;
            Intrinsics.m151744j(it, "it");
            ConstraintLayout constraintLayout = PasswordCreateFragment.this.getBinding().parent;
            Intrinsics.m151743i(constraintLayout, "binding.parent");
            String string = PasswordCreateFragment.this.getString(C26106R.string.auth_default_error);
            Intrinsics.m151743i(string, "getString(R.string.auth_default_error)");
            CoreFragmentExtensions.noticeError(constraintLayout, string);
            return Unit.f175455a;
        }
    }

    /* JADX INFO: renamed from: ru.yoomoney.sdk.auth.password.create.PasswordCreateFragment$f */
    /* JADX INFO: loaded from: classes11.dex */
    public static final class C26594f extends Lambda implements Function0<String> {
        public C26594f() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            Bundle arguments = PasswordCreateFragment.this.getArguments();
            if (arguments == null) {
                throw new IllegalArgumentException("Required value was null.");
            }
            String processId = PasswordCreateFragmentArgs.fromBundle(arguments).getProcessId();
            Intrinsics.m151743i(processId, "fromBundle(requireNotNull(arguments)).processId");
            return processId;
        }
    }

    /* JADX INFO: renamed from: ru.yoomoney.sdk.auth.password.create.PasswordCreateFragment$g */
    /* JADX INFO: loaded from: classes12.dex */
    public static final class C26595g extends Lambda implements Function0<ProcessType> {
        public C26595g() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            Bundle arguments = PasswordCreateFragment.this.getArguments();
            if (arguments == null) {
                throw new IllegalArgumentException("Required value was null.");
            }
            ProcessType processType = PasswordCreateFragmentArgs.fromBundle(arguments).getProcessType();
            Intrinsics.m151743i(processType, "fromBundle(requireNotNull(arguments)).processType");
            return processType;
        }
    }

    /* JADX INFO: renamed from: ru.yoomoney.sdk.auth.password.create.PasswordCreateFragment$h */
    /* JADX INFO: loaded from: classes5.dex */
    public static final class C26596h extends Lambda implements Function1<Boolean, Unit> {
        public C26596h() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Object obj) {
            ((Boolean) obj).booleanValue();
            PasswordCreateFragment.this.getViewModel().m167267j(new PasswordCreate.Action.DisplayPassword(PasswordCreateFragment.this.getProcessType()));
            return Unit.f175455a;
        }
    }

    /* JADX INFO: renamed from: ru.yoomoney.sdk.auth.password.create.PasswordCreateFragment$i */
    /* JADX INFO: loaded from: classes7.dex */
    public static final class C26597i extends Lambda implements Function1<Boolean, Unit> {
        public C26597i() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Object obj) {
            ((Boolean) obj).booleanValue();
            PasswordCreateFragment.this.getViewModel().m167267j(new PasswordCreate.Action.DisplayPassword(PasswordCreateFragment.this.getProcessType()));
            return Unit.f175455a;
        }
    }

    /* JADX INFO: renamed from: ru.yoomoney.sdk.auth.password.create.PasswordCreateFragment$j */
    /* JADX INFO: loaded from: classes14.dex */
    public static final class C26598j extends Lambda implements Function0<ViewModelProvider.Factory> {
        public C26598j() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return PasswordCreateFragment.this.viewModelFactory;
        }
    }

    public PasswordCreateFragment(@NotNull RemoteConfig remoteConfig, @NotNull ViewModelProvider.Factory viewModelFactory, @NotNull Router router, @NotNull ProcessMapper processMapper, @NotNull ResourceMapper resourceMapper) {
        Intrinsics.m151744j(remoteConfig, "remoteConfig");
        Intrinsics.m151744j(viewModelFactory, "viewModelFactory");
        Intrinsics.m151744j(router, "router");
        Intrinsics.m151744j(processMapper, "processMapper");
        Intrinsics.m151744j(resourceMapper, "resourceMapper");
        this.remoteConfig = remoteConfig;
        this.viewModelFactory = viewModelFactory;
        this.router = router;
        this.processMapper = processMapper;
        this.resourceMapper = resourceMapper;
        C26598j c26598j = new C26598j();
        final Function0<Fragment> function0 = new Function0<Fragment>() { // from class: ru.yoomoney.sdk.auth.password.create.PasswordCreateFragment$special$$inlined$viewModels$default$1
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            @NotNull
            public final Fragment invoke() {
                return this;
            }
        };
        final Lazy lazyA = LazyKt.m150665a(LazyThreadSafetyMode.NONE, new Function0<ViewModelStoreOwner>() { // from class: ru.yoomoney.sdk.auth.password.create.PasswordCreateFragment$special$$inlined$viewModels$default$2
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
        this.viewModel = FragmentViewModelLazyKt.m31182c(this, Reflection.m151767b(RuntimeViewModel.class), new Function0<ViewModelStore>() { // from class: ru.yoomoney.sdk.auth.password.create.PasswordCreateFragment$special$$inlined$viewModels$default$3
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            @NotNull
            public final ViewModelStore invoke() {
                return C26121a.m166004a(lazyA, "owner.viewModelStore");
            }
        }, new Function0<CreationExtras>() { // from class: ru.yoomoney.sdk.auth.password.create.PasswordCreateFragment$special$$inlined$viewModels$default$4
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
        }, c26598j);
        this.processId = LazyKt.m150666b(new C26594f());
        this.processType = LazyKt.m150666b(new C26595g());
        this.expireAt = LazyKt.m150666b(new C26589a());
        this.isEmailSet = LazyKt.m150666b(new C26590b());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final AuthPasswordCreateBinding getBinding() {
        AuthPasswordCreateBinding authPasswordCreateBinding = this._binding;
        Intrinsics.m151741g(authPasswordCreateBinding);
        return authPasswordCreateBinding;
    }

    private final OffsetDateTime getExpireAt() {
        return (OffsetDateTime) this.expireAt.getValue();
    }

    private final String getProcessId() {
        return (String) this.processId.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final ProcessType getProcessType() {
        return (ProcessType) this.processType.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final RuntimeViewModel<PasswordCreate.State, PasswordCreate.Action, PasswordCreate.Effect> getViewModel() {
        return (RuntimeViewModel) this.viewModel.getValue();
    }

    private final boolean isEmailSet() {
        return ((Boolean) this.isEmailSet.getValue()).booleanValue();
    }

    private final void setupViews() {
        PasswordInputView passwordInputView = getBinding().passwordFirst;
        passwordInputView.getEditText().addTextChangedListener(new TextWatcher() { // from class: ru.yoomoney.sdk.auth.password.create.PasswordCreateFragment$setupViews$lambda-1$$inlined$addTextChangedListener$default$1
            @Override // android.text.TextWatcher
            public void afterTextChanged(@Nullable Editable s2) {
                this.this$0.getViewModel().m167267j(new PasswordCreate.Action.FirstPasswordChanged(String.valueOf(s2)));
            }

            @Override // android.text.TextWatcher
            public void beforeTextChanged(@Nullable CharSequence text, int start, int count, int after) {
            }

            @Override // android.text.TextWatcher
            public void onTextChanged(@Nullable CharSequence text, int start, int before, int count) {
            }
        });
        passwordInputView.setDisplayPasswordListener(new C26596h());
        PasswordInputView passwordInputView2 = getBinding().passwordSecond;
        passwordInputView2.getEditText().addTextChangedListener(new TextWatcher() { // from class: ru.yoomoney.sdk.auth.password.create.PasswordCreateFragment$setupViews$lambda-3$$inlined$addTextChangedListener$default$1
            @Override // android.text.TextWatcher
            public void afterTextChanged(@Nullable Editable s2) {
                this.this$0.getViewModel().m167267j(new PasswordCreate.Action.SecondPasswordChanged(String.valueOf(s2)));
            }

            @Override // android.text.TextWatcher
            public void beforeTextChanged(@Nullable CharSequence text, int start, int count, int after) {
            }

            @Override // android.text.TextWatcher
            public void onTextChanged(@Nullable CharSequence text, int start, int before, int count) {
            }
        });
        passwordInputView2.setDisplayPasswordListener(new C26597i());
        getBinding().action.setOnClickListener(new View.OnClickListener() { // from class: ru.yoomoney.sdk.auth.password.create.a
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                PasswordCreateFragment.m168806setupViews$lambda4(this.f189194b, view);
            }
        });
        TextCaption2View textCaption2View = getBinding().agreement;
        Intrinsics.m151743i(textCaption2View, "");
        textCaption2View.setVisibility((getProcessType() == ProcessType.CHANGE_PASSWORD || getProcessType() == ProcessType.PASSWORD_RECOVERY) ? 8 : 0);
        textCaption2View.setText(StringExtensionsKt.parseHtml(isEmailSet() ? this.remoteConfig.getUserWithEmailAgreementTitle() : this.remoteConfig.getUserAgreementTitle()));
        textCaption2View.setMovementMethod(LinkMovementMethod.getInstance());
        ColorScheme colorScheme = ColorScheme.INSTANCE;
        Context contextRequireContext = requireContext();
        Intrinsics.m151743i(contextRequireContext, "requireContext()");
        textCaption2View.setLinkTextColor(colorScheme.getAccentColor(contextRequireContext));
        Context contextRequireContext2 = requireContext();
        Intrinsics.m151743i(contextRequireContext2, "requireContext()");
        textCaption2View.setHighlightColor(colorScheme.getGhostFadeColor(contextRequireContext2));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: setupViews$lambda-4, reason: not valid java name */
    public static final void m168806setupViews$lambda4(PasswordCreateFragment this$0, View view) {
        Intrinsics.m151744j(this$0, "this$0");
        this$0.getViewModel().m167267j(new PasswordCreate.Action.Submit(this$0.getProcessType(), this$0.getProcessId(), this$0.getExpireAt()));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void showEffect(PasswordCreate.Effect effect) {
        if (effect instanceof PasswordCreate.Effect.ShowValidations) {
            PasswordCreate.Effect.ShowValidations showValidations = (PasswordCreate.Effect.ShowValidations) effect;
            showValidations(showValidations.isValidFirstPassword(), showValidations.isValidSecondPassword());
            return;
        }
        if (effect instanceof PasswordCreate.Effect.ShowNextStep) {
            BaseFragment.navigate$auth_release$default(this, ((PasswordCreate.Effect.ShowNextStep) effect).getProcess(), null, 2, null);
            return;
        }
        if (effect instanceof PasswordCreate.Effect.ShowFailure) {
            ConstraintLayout constraintLayout = getBinding().parent;
            Intrinsics.m151743i(constraintLayout, "binding.parent");
            CoreFragmentExtensions.noticeError(constraintLayout, getResourceMapper().map(((PasswordCreate.Effect.ShowFailure) effect).getFailure()));
            return;
        }
        if (effect instanceof PasswordCreate.Effect.ShowError) {
            showError(((PasswordCreate.Effect.ShowError) effect).getError());
            return;
        }
        if (!(effect instanceof PasswordCreate.Effect.ShowExpireDialog)) {
            if (effect instanceof PasswordCreate.Effect.ResetProcess) {
                FragmentKt.m39021a(this).m38627Q(getRouter().reset());
                return;
            }
            return;
        }
        YmAlertDialog.DialogContent dialogContent = new YmAlertDialog.DialogContent(getString(C26106R.string.auth_reset_process_dialog_title), getResourceMapper().resetProcessDialog(getProcessType()), getString(C26106R.string.auth_reset_process_dialog_action), null, false, false, 56, null);
        AlertDialog.Companion companion = AlertDialog.INSTANCE;
        FragmentManager childFragmentManager = getChildFragmentManager();
        Intrinsics.m151743i(childFragmentManager, "childFragmentManager");
        AlertDialog alertDialogCreate = companion.create(childFragmentManager, dialogContent);
        alertDialogCreate.attachListener(new YmAlertDialog.DialogListener() { // from class: ru.yoomoney.sdk.auth.password.create.PasswordCreateFragment$showEffect$1$1
            @Override // ru.yoomoney.sdk.gui.dialog.YmAlertDialog.DialogListener
            public void onDismiss() {
                YmAlertDialog.DialogListener.DefaultImpls.m166174a(this);
            }

            @Override // ru.yoomoney.sdk.gui.dialog.YmAlertDialog.DialogListener
            public void onNegativeClick() {
                YmAlertDialog.DialogListener.DefaultImpls.m166175b(this);
            }

            @Override // ru.yoomoney.sdk.gui.dialog.YmAlertDialog.DialogListener
            public void onPositiveClick() {
                this.this$0.getViewModel().m167267j(PasswordCreate.Action.RestartProcess.INSTANCE);
            }
        });
        FragmentManager childFragmentManager2 = getChildFragmentManager();
        Intrinsics.m151743i(childFragmentManager2, "childFragmentManager");
        alertDialogCreate.show(childFragmentManager2);
    }

    private final void showError(ProcessError error) {
        if (error instanceof ErrorPasswordRequirementsViolated) {
            ConstraintLayout constraintLayout = getBinding().parent;
            Intrinsics.m151743i(constraintLayout, "binding.parent");
            CoreFragmentExtensions.noticeError(constraintLayout, ((ErrorPasswordRequirementsViolated) error).getTitle());
        } else {
            ConstraintLayout constraintLayout2 = getBinding().parent;
            Intrinsics.m151743i(constraintLayout2, "binding.parent");
            String string = getString(C26106R.string.auth_default_error);
            Intrinsics.m151743i(string, "getString(R.string.auth_default_error)");
            CoreFragmentExtensions.noticeError(constraintLayout2, string);
        }
    }

    private final void showFillingPasswordState(PasswordCreate.State.FillingPassword state) {
        getBinding().passwordFirst.setEnabled(true);
        getBinding().passwordSecond.setEnabled(true);
        getBinding().passwordFirst.setError(null);
        getBinding().passwordSecond.setError(null);
        getBinding().validateLetters.setEnabled(state.isValidLetters());
        getBinding().validateLength.setEnabled(state.isValidLength());
        getBinding().validateNumbersContains.setEnabled(state.isValidNumbersContains());
        getBinding().action.setEnabled(true);
        ProgressBar progressBar = getBinding().progressBar;
        Intrinsics.m151743i(progressBar, "binding.progressBar");
        ViewExtensions.m166275e(progressBar);
    }

    private final void showProgressState() {
        ProgressBar progressBar = getBinding().progressBar;
        Intrinsics.m151743i(progressBar, "binding.progressBar");
        ViewExtensions.m166279i(progressBar);
        getBinding().action.setEnabled(false);
        getBinding().passwordFirst.setEnabled(false);
        getBinding().passwordSecond.setEnabled(false);
        getBinding().validateLetters.setEnabled(true);
        getBinding().validateLength.setEnabled(true);
        getBinding().validateNumbersContains.setEnabled(true);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void showState(PasswordCreate.State state) {
        if (state instanceof PasswordCreate.State.FillingPassword) {
            showFillingPasswordState((PasswordCreate.State.FillingPassword) state);
        } else if (state instanceof PasswordCreate.State.Progress) {
            showProgressState();
        }
    }

    private final void showValidations(boolean isValidFirstPassword, boolean isValidSecondPassword) {
        String string;
        PasswordInputView passwordInputView = getBinding().passwordFirst;
        String string2 = null;
        if (isValidFirstPassword) {
            string = null;
        } else {
            passwordInputView.requestFocus();
            getBinding().scroll.scrollTo(0, passwordInputView.getTop());
            string = getString(C26106R.string.auth_password_create_first_password_error);
        }
        passwordInputView.setError(string);
        PasswordInputView passwordInputView2 = getBinding().passwordSecond;
        if (!isValidSecondPassword) {
            CharSequence error = getBinding().passwordFirst.getError();
            if (error == null || error.length() == 0) {
                passwordInputView2.requestFocus();
                getBinding().scroll.scrollTo(0, passwordInputView2.getBottom());
            }
            CharSequence text = getBinding().passwordSecond.getText();
            string2 = getString((text == null || text.length() == 0) ? C26106R.string.auth_password_create_second_password_empty_error : C26106R.string.auth_password_create_second_password_equality_error);
        }
        passwordInputView2.setError(string2);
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
        this._binding = AuthPasswordCreateBinding.inflate(inflater, container, false);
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
        getBinding().appBar.setTitle(getString(getProcessType() == ProcessType.CHANGE_PASSWORD ? C26106R.string.auth_password_change_screen_title : C26106R.string.auth_password_create_screen_title));
        setupViews();
        RuntimeViewModel<PasswordCreate.State, PasswordCreate.Action, PasswordCreate.Effect> viewModel = getViewModel();
        LifecycleOwner viewLifecycleOwner = getViewLifecycleOwner();
        Intrinsics.m151743i(viewLifecycleOwner, "viewLifecycleOwner");
        CodeKt.m167214j(viewModel, viewLifecycleOwner, new C26591c(this), new C26592d(this), new C26593e());
        getViewModel().m167267j(new PasswordCreate.Action.SendAnalyticsForScreen(getProcessType()));
    }
}
