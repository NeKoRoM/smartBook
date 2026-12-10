package ru.yoomoney.sdk.auth.api.account.select;

import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.os.BundleKt;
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
import androidx.recyclerview.widget.RecyclerView;
import com.mbridge.msdk.MBridgeConstans;
import java.util.ArrayList;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Metadata;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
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
import ru.yoomoney.sdk.auth.about.C26121a;
import ru.yoomoney.sdk.auth.api.Process;
import ru.yoomoney.sdk.auth.api.ProcessType;
import ru.yoomoney.sdk.auth.api.account.select.adapter.AccountItem;
import ru.yoomoney.sdk.auth.api.account.select.adapter.HeaderItem;
import ru.yoomoney.sdk.auth.api.account.select.adapter.NewAccountItem;
import ru.yoomoney.sdk.auth.api.account.select.adapter.SelectAccountAdapter;
import ru.yoomoney.sdk.auth.api.model.Account;
import ru.yoomoney.sdk.auth.base.BaseFragment;
import ru.yoomoney.sdk.auth.databinding.AuthSelectAccountBinding;
import ru.yoomoney.sdk.auth.email.enter.EmailEnterFragmentArgs;
import ru.yoomoney.sdk.auth.p464ui.AlertDialog;
import ru.yoomoney.sdk.auth.qrAuth.QrAuthDeclineWorkerKt;
import ru.yoomoney.sdk.auth.router.ProcessMapper;
import ru.yoomoney.sdk.auth.router.Router;
import ru.yoomoney.sdk.auth.utils.CoreFragmentExtensions;
import ru.yoomoney.sdk.auth.utils.PaddingItemDecoration;
import ru.yoomoney.sdk.auth.utils.ResourceMapper;
import ru.yoomoney.sdk.gui.dialog.YmAlertDialog;
import ru.yoomoney.sdk.gui.widget.TopBarDefault;
import ru.yoomoney.sdk.gui.widget.text.TextTitle1View;
import ru.yoomoney.sdk.march.CodeKt;
import ru.yoomoney.sdk.march.RuntimeViewModel;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(m150670d1 = {"\u0000\u0096\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0007\b\u0000\u0018\u00002\u00020\u0001B%\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t¢\u0006\u0002\u0010\nJ$\u0010?\u001a\u00020@2\u0006\u0010A\u001a\u00020B2\b\u0010C\u001a\u0004\u0018\u00010D2\b\u0010E\u001a\u0004\u0018\u00010FH\u0016J\b\u0010G\u001a\u00020HH\u0016J\u001a\u0010I\u001a\u00020H2\u0006\u0010J\u001a\u00020@2\b\u0010E\u001a\u0004\u0018\u00010FH\u0016J\u0010\u0010K\u001a\u00020H2\u0006\u0010L\u001a\u00020:H\u0002J\u0010\u0010M\u001a\u00020H2\u0006\u0010N\u001a\u000208H\u0002R\u0010\u0010\u000b\u001a\u0004\u0018\u00010\fX\u0082\u000e¢\u0006\u0002\n\u0000R?\u0010\r\u001a&\u0012\f\u0012\n \u0010*\u0004\u0018\u00010\u000f0\u000f \u0010*\u0012\u0012\u000e\b\u0001\u0012\n \u0010*\u0004\u0018\u00010\u000f0\u000f0\u000e0\u000e8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0012R\u001b\u0010\u0015\u001a\u00020\u00168BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0019\u0010\u0014\u001a\u0004\b\u0017\u0010\u0018R\u0014\u0010\u001a\u001a\u00020\f8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u001b\u0010\u001cR\u001b\u0010\u001d\u001a\u00020\u001e8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b!\u0010\u0014\u001a\u0004\b\u001f\u0010 R\u001b\u0010\"\u001a\u00020#8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b&\u0010\u0014\u001a\u0004\b$\u0010%R\u0014\u0010\u0006\u001a\u00020\u0007X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b'\u0010(R\u001b\u0010)\u001a\u00020*8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b-\u0010\u0014\u001a\u0004\b+\u0010,R\u0014\u0010\b\u001a\u00020\tX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b.\u0010/R\u0014\u0010\u0004\u001a\u00020\u0005X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b0\u00101R\u0014\u00102\u001a\u0002038VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b4\u00105R1\u00106\u001a\u0018\u0012\u0004\u0012\u000208\u0012\u0004\u0012\u000209\u0012\u0004\u0012\u00020:07j\u0002`;8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b>\u0010\u0014\u001a\u0004\b<\u0010=R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006O"}, m150671d2 = {"Lru/yoomoney/sdk/auth/api/account/select/SelectAccountFragment;", "Lru/yoomoney/sdk/auth/base/BaseFragment;", "viewModelFactory", "Landroidx/lifecycle/ViewModelProvider$Factory;", "router", "Lru/yoomoney/sdk/auth/router/Router;", "processMapper", "Lru/yoomoney/sdk/auth/router/ProcessMapper;", "resourceMapper", "Lru/yoomoney/sdk/auth/utils/ResourceMapper;", "(Landroidx/lifecycle/ViewModelProvider$Factory;Lru/yoomoney/sdk/auth/router/Router;Lru/yoomoney/sdk/auth/router/ProcessMapper;Lru/yoomoney/sdk/auth/utils/ResourceMapper;)V", "_binding", "Lru/yoomoney/sdk/auth/databinding/AuthSelectAccountBinding;", "accounts", "", "Lru/yoomoney/sdk/auth/api/model/Account;", "kotlin.jvm.PlatformType", "getAccounts", "()[Lru/yoomoney/sdk/auth/api/model/Account;", "accounts$delegate", "Lkotlin/Lazy;", "adapter", "Lru/yoomoney/sdk/auth/api/account/select/adapter/SelectAccountAdapter;", "getAdapter", "()Lru/yoomoney/sdk/auth/api/account/select/adapter/SelectAccountAdapter;", "adapter$delegate", "binding", "getBinding", "()Lru/yoomoney/sdk/auth/databinding/AuthSelectAccountBinding;", "expireAt", "Lorg/threeten/bp/OffsetDateTime;", "getExpireAt", "()Lorg/threeten/bp/OffsetDateTime;", "expireAt$delegate", QrAuthDeclineWorkerKt.KEY_PROCESS_ID, "", "getProcessId", "()Ljava/lang/String;", "processId$delegate", "getProcessMapper", "()Lru/yoomoney/sdk/auth/router/ProcessMapper;", "processType", "Lru/yoomoney/sdk/auth/api/ProcessType;", "getProcessType", "()Lru/yoomoney/sdk/auth/api/ProcessType;", "processType$delegate", "getResourceMapper", "()Lru/yoomoney/sdk/auth/utils/ResourceMapper;", "getRouter", "()Lru/yoomoney/sdk/auth/router/Router;", "topBar", "Lru/yoomoney/sdk/gui/widget/TopBarDefault;", "getTopBar", "()Lru/yoomoney/sdk/gui/widget/TopBarDefault;", "viewModel", "Lru/yoomoney/sdk/march/RuntimeViewModel;", "Lru/yoomoney/sdk/auth/api/account/select/SelectAccount$State;", "Lru/yoomoney/sdk/auth/api/account/select/SelectAccount$Action;", "Lru/yoomoney/sdk/auth/api/account/select/SelectAccount$Effect;", "Lru/yoomoney/sdk/auth/api/account/select/SelectAccountViewModel;", "getViewModel", "()Lru/yoomoney/sdk/march/RuntimeViewModel;", "viewModel$delegate", "onCreateView", "Landroid/view/View;", "inflater", "Landroid/view/LayoutInflater;", "container", "Landroid/view/ViewGroup;", "savedInstanceState", "Landroid/os/Bundle;", "onDestroyView", "", "onViewCreated", MBridgeConstans.DYNAMIC_VIEW_KEY_VIEW, "showEffect", "effect", "showState", "state", "auth_release"}, m150672k = 1, m150673mv = {1, 7, 1}, m150675xi = 48)
public final class SelectAccountFragment extends BaseFragment {

    @Nullable
    private AuthSelectAccountBinding _binding;

    /* JADX INFO: renamed from: accounts$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy accounts;

    /* JADX INFO: renamed from: adapter$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy adapter;

    /* JADX INFO: renamed from: expireAt$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy expireAt;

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

    /* JADX INFO: renamed from: ru.yoomoney.sdk.auth.api.account.select.SelectAccountFragment$a */
    /* JADX INFO: loaded from: classes.dex */
    public static final class C26161a extends Lambda implements Function0<Account[]> {
        public C26161a() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            Bundle arguments = SelectAccountFragment.this.getArguments();
            if (arguments != null) {
                return SelectAccountFragmentArgs.fromBundle(arguments).getAccounts();
            }
            throw new IllegalArgumentException("Required value was null.");
        }
    }

    /* JADX INFO: renamed from: ru.yoomoney.sdk.auth.api.account.select.SelectAccountFragment$b */
    /* JADX INFO: loaded from: classes5.dex */
    public static final class C26162b extends Lambda implements Function0<SelectAccountAdapter> {
        public C26162b() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return new SelectAccountAdapter(new C26170a(SelectAccountFragment.this), new C26174b(SelectAccountFragment.this), new C26175c(SelectAccountFragment.this));
        }
    }

    /* JADX INFO: renamed from: ru.yoomoney.sdk.auth.api.account.select.SelectAccountFragment$c */
    /* JADX INFO: loaded from: classes11.dex */
    public static final class C26163c extends Lambda implements Function0<OffsetDateTime> {
        public C26163c() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            OffsetDateTime expireAt = EmailEnterFragmentArgs.fromBundle(SelectAccountFragment.this.requireArguments()).getExpireAt();
            Intrinsics.m151743i(expireAt, "fromBundle(\n            …ents()\n        ).expireAt");
            return expireAt;
        }
    }

    /* JADX INFO: renamed from: ru.yoomoney.sdk.auth.api.account.select.SelectAccountFragment$d */
    public /* synthetic */ class C26164d extends FunctionReferenceImpl implements Function1<SelectAccount.State, Unit> {
        public C26164d(Object obj) {
            super(1, obj, SelectAccountFragment.class, "showState", "showState(Lru/yoomoney/sdk/auth/api/account/select/SelectAccount$State;)V", 0);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Object obj) {
            SelectAccount.State p2 = (SelectAccount.State) obj;
            Intrinsics.m151744j(p2, "p0");
            ((SelectAccountFragment) this.receiver).showState(p2);
            return Unit.f175455a;
        }
    }

    /* JADX INFO: renamed from: ru.yoomoney.sdk.auth.api.account.select.SelectAccountFragment$e */
    /* JADX INFO: loaded from: classes4.dex */
    public /* synthetic */ class C26165e extends FunctionReferenceImpl implements Function1<SelectAccount.Effect, Unit> {
        public C26165e(Object obj) {
            super(1, obj, SelectAccountFragment.class, "showEffect", "showEffect(Lru/yoomoney/sdk/auth/api/account/select/SelectAccount$Effect;)V", 0);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Object obj) {
            SelectAccount.Effect p2 = (SelectAccount.Effect) obj;
            Intrinsics.m151744j(p2, "p0");
            ((SelectAccountFragment) this.receiver).showEffect(p2);
            return Unit.f175455a;
        }
    }

    /* JADX INFO: renamed from: ru.yoomoney.sdk.auth.api.account.select.SelectAccountFragment$f */
    /* JADX INFO: loaded from: classes7.dex */
    public static final class C26166f extends Lambda implements Function1<Throwable, Unit> {
        public C26166f() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Object obj) {
            Throwable it = (Throwable) obj;
            Intrinsics.m151744j(it, "it");
            ConstraintLayout constraintLayout = SelectAccountFragment.this.getBinding().parent;
            Intrinsics.m151743i(constraintLayout, "binding.parent");
            String string = SelectAccountFragment.this.getString(C26106R.string.auth_default_error);
            Intrinsics.m151743i(string, "getString(R.string.auth_default_error)");
            CoreFragmentExtensions.noticeError(constraintLayout, string);
            return Unit.f175455a;
        }
    }

    /* JADX INFO: renamed from: ru.yoomoney.sdk.auth.api.account.select.SelectAccountFragment$g */
    /* JADX INFO: loaded from: classes.dex */
    public static final class C26167g extends Lambda implements Function0<String> {
        public C26167g() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            Bundle arguments = SelectAccountFragment.this.getArguments();
            if (arguments == null) {
                throw new IllegalArgumentException("Required value was null.");
            }
            String processId = SelectAccountFragmentArgs.fromBundle(arguments).getProcessId();
            Intrinsics.m151743i(processId, "fromBundle(requireNotNull(arguments)).processId");
            return processId;
        }
    }

    /* JADX INFO: renamed from: ru.yoomoney.sdk.auth.api.account.select.SelectAccountFragment$h */
    /* JADX INFO: loaded from: classes6.dex */
    public static final class C26168h extends Lambda implements Function0<ProcessType> {
        public C26168h() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            Bundle arguments = SelectAccountFragment.this.getArguments();
            if (arguments == null) {
                throw new IllegalArgumentException("Required value was null.");
            }
            ProcessType processType = SelectAccountFragmentArgs.fromBundle(arguments).getProcessType();
            Intrinsics.m151743i(processType, "fromBundle(requireNotNull(arguments)).processType");
            return processType;
        }
    }

    /* JADX INFO: renamed from: ru.yoomoney.sdk.auth.api.account.select.SelectAccountFragment$i */
    /* JADX INFO: loaded from: classes10.dex */
    public static final class C26169i extends Lambda implements Function0<ViewModelProvider.Factory> {
        public C26169i() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return SelectAccountFragment.this.viewModelFactory;
        }
    }

    public SelectAccountFragment(@NotNull ViewModelProvider.Factory viewModelFactory, @NotNull Router router, @NotNull ProcessMapper processMapper, @NotNull ResourceMapper resourceMapper) {
        Intrinsics.m151744j(viewModelFactory, "viewModelFactory");
        Intrinsics.m151744j(router, "router");
        Intrinsics.m151744j(processMapper, "processMapper");
        Intrinsics.m151744j(resourceMapper, "resourceMapper");
        this.viewModelFactory = viewModelFactory;
        this.router = router;
        this.processMapper = processMapper;
        this.resourceMapper = resourceMapper;
        this.processId = LazyKt.m150666b(new C26167g());
        this.processType = LazyKt.m150666b(new C26168h());
        this.accounts = LazyKt.m150666b(new C26161a());
        this.expireAt = LazyKt.m150666b(new C26163c());
        C26169i c26169i = new C26169i();
        final Function0<Fragment> function0 = new Function0<Fragment>() { // from class: ru.yoomoney.sdk.auth.api.account.select.SelectAccountFragment$special$$inlined$viewModels$default$1
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            @NotNull
            public final Fragment invoke() {
                return this;
            }
        };
        final Lazy lazyA = LazyKt.m150665a(LazyThreadSafetyMode.NONE, new Function0<ViewModelStoreOwner>() { // from class: ru.yoomoney.sdk.auth.api.account.select.SelectAccountFragment$special$$inlined$viewModels$default$2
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
        this.viewModel = FragmentViewModelLazyKt.m31182c(this, Reflection.m151767b(RuntimeViewModel.class), new Function0<ViewModelStore>() { // from class: ru.yoomoney.sdk.auth.api.account.select.SelectAccountFragment$special$$inlined$viewModels$default$3
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            @NotNull
            public final ViewModelStore invoke() {
                return C26121a.m166004a(lazyA, "owner.viewModelStore");
            }
        }, new Function0<CreationExtras>() { // from class: ru.yoomoney.sdk.auth.api.account.select.SelectAccountFragment$special$$inlined$viewModels$default$4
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
        }, c26169i);
        this.adapter = LazyKt.m150666b(new C26162b());
    }

    private final Account[] getAccounts() {
        return (Account[]) this.accounts.getValue();
    }

    private final SelectAccountAdapter getAdapter() {
        return (SelectAccountAdapter) this.adapter.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final AuthSelectAccountBinding getBinding() {
        AuthSelectAccountBinding authSelectAccountBinding = this._binding;
        Intrinsics.m151741g(authSelectAccountBinding);
        return authSelectAccountBinding;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final OffsetDateTime getExpireAt() {
        return (OffsetDateTime) this.expireAt.getValue();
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
    public final RuntimeViewModel<SelectAccount.State, SelectAccount.Action, SelectAccount.Effect> getViewModel() {
        return (RuntimeViewModel) this.viewModel.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void showEffect(SelectAccount.Effect effect) {
        Process passwordRecoveryProcess;
        if (effect instanceof SelectAccount.Effect.ShowLoginStep) {
            passwordRecoveryProcess = ((SelectAccount.Effect.ShowLoginStep) effect).getLoginProcess();
        } else if (effect instanceof SelectAccount.Effect.ShowEnrollmentStep) {
            passwordRecoveryProcess = ((SelectAccount.Effect.ShowEnrollmentStep) effect).getEnrollmentProcess();
        } else {
            if (!(effect instanceof SelectAccount.Effect.ShowPasswordRecoveryStep)) {
                if (effect instanceof SelectAccount.Effect.ShowMigrationStep) {
                    SelectAccount.Effect.ShowMigrationStep showMigrationStep = (SelectAccount.Effect.ShowMigrationStep) effect;
                    FragmentKt.m39021a(this).m38629S(C26106R.id.hardMigrationFragment, BundleKt.m27422b(TuplesKt.m150704a("processType", showMigrationStep.getProcessType()), TuplesKt.m150704a(QrAuthDeclineWorkerKt.KEY_PROCESS_ID, showMigrationStep.getProcessId()), TuplesKt.m150704a("uid", showMigrationStep.getUid()), TuplesKt.m150704a("expireAt", showMigrationStep.getExpireAt())), getNavOptions());
                    return;
                }
                if (effect instanceof SelectAccount.Effect.ShowFailure) {
                    ConstraintLayout constraintLayout = getBinding().parent;
                    Intrinsics.m151743i(constraintLayout, "binding.parent");
                    CoreFragmentExtensions.noticeError(constraintLayout, getResourceMapper().map(((SelectAccount.Effect.ShowFailure) effect).getFailure()));
                    return;
                } else {
                    if (!(effect instanceof SelectAccount.Effect.ShowExpireDialog)) {
                        if (effect instanceof SelectAccount.Effect.ResetProcess) {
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
                    alertDialogCreate.attachListener(new YmAlertDialog.DialogListener() { // from class: ru.yoomoney.sdk.auth.api.account.select.SelectAccountFragment$showEffect$1$1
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
                            this.this$0.getViewModel().m167267j(SelectAccount.Action.RestartProcess.INSTANCE);
                        }
                    });
                    FragmentManager childFragmentManager2 = getChildFragmentManager();
                    Intrinsics.m151743i(childFragmentManager2, "childFragmentManager");
                    alertDialogCreate.show(childFragmentManager2);
                    return;
                }
            }
            passwordRecoveryProcess = ((SelectAccount.Effect.ShowPasswordRecoveryStep) effect).getPasswordRecoveryProcess();
        }
        BaseFragment.navigate$auth_release$default(this, passwordRecoveryProcess, null, 2, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void showState(SelectAccount.State state) {
        TextTitle1View textTitle1View;
        int i3;
        if (state instanceof SelectAccount.State.Content) {
            ArrayList arrayList = new ArrayList();
            if (getProcessType() == ProcessType.ENROLLMENT) {
                arrayList.add(NewAccountItem.INSTANCE);
                textTitle1View = getBinding().title;
                i3 = C26106R.string.auth_select_account_enrollment_screen_title;
            } else {
                textTitle1View = getBinding().title;
                i3 = C26106R.string.auth_select_account_login_screen_title;
            }
            textTitle1View.setText(getString(i3));
            Account[] accounts = getAccounts();
            Intrinsics.m151743i(accounts, "accounts");
            ArrayList<Account> arrayList2 = new ArrayList();
            for (Account account : accounts) {
                if (!Intrinsics.m151739e(account.getMigrationRequired(), Boolean.TRUE)) {
                    arrayList2.add(account);
                }
            }
            ArrayList arrayList3 = new ArrayList(CollectionsKt.m151055y(arrayList2, 10));
            for (Account it : arrayList2) {
                Intrinsics.m151743i(it, "it");
                arrayList3.add(new AccountItem(it));
            }
            if (!arrayList3.isEmpty()) {
                String string = getString(C26106R.string.auth_select_account_actives);
                Intrinsics.m151743i(string, "getString(R.string.auth_select_account_actives)");
                arrayList.add(new HeaderItem(string));
                arrayList.addAll(arrayList3);
            }
            Account[] accounts2 = getAccounts();
            Intrinsics.m151743i(accounts2, "accounts");
            ArrayList<Account> arrayList4 = new ArrayList();
            for (Account account2 : accounts2) {
                if (Intrinsics.m151739e(account2.getMigrationRequired(), Boolean.TRUE)) {
                    arrayList4.add(account2);
                }
            }
            ArrayList arrayList5 = new ArrayList(CollectionsKt.m151055y(arrayList4, 10));
            for (Account it2 : arrayList4) {
                Intrinsics.m151743i(it2, "it");
                arrayList5.add(new AccountItem(it2));
            }
            if (!arrayList5.isEmpty()) {
                String string2 = getString(C26106R.string.auth_select_account_need_migration);
                Intrinsics.m151743i(string2, "getString(R.string.auth_…t_account_need_migration)");
                arrayList.add(new HeaderItem(string2));
                arrayList.addAll(arrayList5);
            }
            getAdapter().submitList(arrayList);
        }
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
        this._binding = AuthSelectAccountBinding.inflate(inflater, container, false);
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
        getBinding().list.setAdapter(getAdapter());
        RecyclerView recyclerView = getBinding().list;
        int dimensionPixelSize = getResources().getDimensionPixelSize(C26106R.dimen.ym_space5XL);
        Context contextRequireContext = requireContext();
        Intrinsics.m151743i(contextRequireContext, "requireContext()");
        recyclerView.addItemDecoration(new PaddingItemDecoration(contextRequireContext, dimensionPixelSize, 0, 4, null));
        RuntimeViewModel<SelectAccount.State, SelectAccount.Action, SelectAccount.Effect> viewModel = getViewModel();
        LifecycleOwner viewLifecycleOwner = getViewLifecycleOwner();
        Intrinsics.m151743i(viewLifecycleOwner, "viewLifecycleOwner");
        CodeKt.m167214j(viewModel, viewLifecycleOwner, new C26164d(this), new C26165e(this), new C26166f());
        getViewModel().m167267j(new SelectAccount.Action.SendAnalyticsForScreen(getProcessType()));
    }
}
