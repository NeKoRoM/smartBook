package ru.yoomoney.sdk.auth.api.migration.hardMigration;

import android.content.Context;
import android.os.Bundle;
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
import ru.yoomoney.sdk.auth.base.BaseFragment;
import ru.yoomoney.sdk.auth.databinding.AuthHardMigrationBinding;
import ru.yoomoney.sdk.auth.p464ui.AlertDialog;
import ru.yoomoney.sdk.auth.p464ui.ColorScheme;
import ru.yoomoney.sdk.auth.qrAuth.QrAuthDeclineWorkerKt;
import ru.yoomoney.sdk.auth.router.ProcessMapper;
import ru.yoomoney.sdk.auth.router.Router;
import ru.yoomoney.sdk.auth.utils.CoreFragmentExtensions;
import ru.yoomoney.sdk.auth.utils.ResourceMapper;
import ru.yoomoney.sdk.auth.utils.StringExtensionsKt;
import ru.yoomoney.sdk.gui.dialog.YmAlertDialog;
import ru.yoomoney.sdk.gui.widget.TopBarDefault;
import ru.yoomoney.sdk.gui.widget.text.TextCaption2View;
import ru.yoomoney.sdk.march.CodeKt;
import ru.yoomoney.sdk.march.RuntimeViewModel;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(m150670d1 = {"\u0000\u008a\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\b\u0000\u0018\u00002\u00020\u0001B-\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\n\u001a\u00020\u000b¢\u0006\u0002\u0010\fJ\b\u00108\u001a\u000209H\u0014J&\u0010:\u001a\u0004\u0018\u00010;2\u0006\u0010<\u001a\u00020=2\b\u0010>\u001a\u0004\u0018\u00010?2\b\u0010@\u001a\u0004\u0018\u00010AH\u0016J\b\u0010B\u001a\u000209H\u0016J\u001a\u0010C\u001a\u0002092\u0006\u0010D\u001a\u00020;2\b\u0010@\u001a\u0004\u0018\u00010AH\u0016J\b\u0010E\u001a\u000209H\u0002J\u0010\u0010F\u001a\u0002092\u0006\u0010G\u001a\u000203H\u0002J\u0010\u0010H\u001a\u0002092\u0006\u0010I\u001a\u000201H\u0002R\u0010\u0010\r\u001a\u0004\u0018\u00010\u000eX\u0082\u000e¢\u0006\u0002\n\u0000R\u0014\u0010\u000f\u001a\u00020\u000e8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u0010\u0010\u0011R\u001b\u0010\u0012\u001a\u00020\u00138BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0014\u0010\u0015R\u001b\u0010\u0018\u001a\u00020\u00198BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u001c\u0010\u0017\u001a\u0004\b\u001a\u0010\u001bR\u0014\u0010\b\u001a\u00020\tX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u001eR\u001b\u0010\u001f\u001a\u00020 8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b#\u0010\u0017\u001a\u0004\b!\u0010\"R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\n\u001a\u00020\u000bX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b$\u0010%R\u0014\u0010\u0006\u001a\u00020\u0007X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b&\u0010'R\u0014\u0010(\u001a\u00020)8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b*\u0010+R\u001b\u0010,\u001a\u00020\u00198BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b.\u0010\u0017\u001a\u0004\b-\u0010\u001bR1\u0010/\u001a\u0018\u0012\u0004\u0012\u000201\u0012\u0004\u0012\u000202\u0012\u0004\u0012\u00020300j\u0002`48BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b7\u0010\u0017\u001a\u0004\b5\u00106R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006J"}, m150671d2 = {"Lru/yoomoney/sdk/auth/api/migration/hardMigration/HardMigrationFragment;", "Lru/yoomoney/sdk/auth/base/BaseFragment;", "viewModelFactory", "Landroidx/lifecycle/ViewModelProvider$Factory;", "remoteConfig", "Lru/yoomoney/sdk/auth/RemoteConfig;", "router", "Lru/yoomoney/sdk/auth/router/Router;", "processMapper", "Lru/yoomoney/sdk/auth/router/ProcessMapper;", "resourceMapper", "Lru/yoomoney/sdk/auth/utils/ResourceMapper;", "(Landroidx/lifecycle/ViewModelProvider$Factory;Lru/yoomoney/sdk/auth/RemoteConfig;Lru/yoomoney/sdk/auth/router/Router;Lru/yoomoney/sdk/auth/router/ProcessMapper;Lru/yoomoney/sdk/auth/utils/ResourceMapper;)V", "_binding", "Lru/yoomoney/sdk/auth/databinding/AuthHardMigrationBinding;", "binding", "getBinding", "()Lru/yoomoney/sdk/auth/databinding/AuthHardMigrationBinding;", "expireAt", "Lorg/threeten/bp/OffsetDateTime;", "getExpireAt", "()Lorg/threeten/bp/OffsetDateTime;", "expireAt$delegate", "Lkotlin/Lazy;", QrAuthDeclineWorkerKt.KEY_PROCESS_ID, "", "getProcessId", "()Ljava/lang/String;", "processId$delegate", "getProcessMapper", "()Lru/yoomoney/sdk/auth/router/ProcessMapper;", "processType", "Lru/yoomoney/sdk/auth/api/ProcessType;", "getProcessType", "()Lru/yoomoney/sdk/auth/api/ProcessType;", "processType$delegate", "getResourceMapper", "()Lru/yoomoney/sdk/auth/utils/ResourceMapper;", "getRouter", "()Lru/yoomoney/sdk/auth/router/Router;", "topBar", "Lru/yoomoney/sdk/gui/widget/TopBarDefault;", "getTopBar", "()Lru/yoomoney/sdk/gui/widget/TopBarDefault;", "uid", "getUid", "uid$delegate", "viewModel", "Lru/yoomoney/sdk/march/RuntimeViewModel;", "Lru/yoomoney/sdk/auth/api/migration/hardMigration/HardMigration$State;", "Lru/yoomoney/sdk/auth/api/migration/hardMigration/HardMigration$Action;", "Lru/yoomoney/sdk/auth/api/migration/hardMigration/HardMigration$Effect;", "Lru/yoomoney/sdk/auth/api/migration/hardMigration/HardMigrationViewModel;", "getViewModel", "()Lru/yoomoney/sdk/march/RuntimeViewModel;", "viewModel$delegate", "back", "", "onCreateView", "Landroid/view/View;", "inflater", "Landroid/view/LayoutInflater;", "container", "Landroid/view/ViewGroup;", "savedInstanceState", "Landroid/os/Bundle;", "onDestroyView", "onViewCreated", MBridgeConstans.DYNAMIC_VIEW_KEY_VIEW, "setupViews", "showEffect", "effect", "showState", "state", "auth_release"}, m150672k = 1, m150673mv = {1, 7, 1}, m150675xi = 48)
public final class HardMigrationFragment extends BaseFragment {

    @Nullable
    private AuthHardMigrationBinding _binding;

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
    private final RemoteConfig remoteConfig;

    @NotNull
    private final ResourceMapper resourceMapper;

    @NotNull
    private final Router router;

    /* JADX INFO: renamed from: uid$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy uid;

    /* JADX INFO: renamed from: viewModel$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy viewModel;

    @NotNull
    private final ViewModelProvider.Factory viewModelFactory;

    /* JADX INFO: renamed from: ru.yoomoney.sdk.auth.api.migration.hardMigration.HardMigrationFragment$a */
    /* JADX INFO: loaded from: classes10.dex */
    public static final class C26263a extends Lambda implements Function0<OffsetDateTime> {
        public C26263a() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            OffsetDateTime expireAt = HardMigrationFragmentArgs.fromBundle(HardMigrationFragment.this.requireArguments()).getExpireAt();
            Intrinsics.m151743i(expireAt, "fromBundle(requireArguments()).expireAt");
            return expireAt;
        }
    }

    /* JADX INFO: renamed from: ru.yoomoney.sdk.auth.api.migration.hardMigration.HardMigrationFragment$b */
    /* JADX INFO: loaded from: classes5.dex */
    public /* synthetic */ class C26264b extends FunctionReferenceImpl implements Function1<HardMigration.State, Unit> {
        public C26264b(Object obj) {
            super(1, obj, HardMigrationFragment.class, "showState", "showState(Lru/yoomoney/sdk/auth/api/migration/hardMigration/HardMigration$State;)V", 0);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Object obj) {
            HardMigration.State p2 = (HardMigration.State) obj;
            Intrinsics.m151744j(p2, "p0");
            ((HardMigrationFragment) this.receiver).showState(p2);
            return Unit.f175455a;
        }
    }

    /* JADX INFO: renamed from: ru.yoomoney.sdk.auth.api.migration.hardMigration.HardMigrationFragment$c */
    /* JADX INFO: loaded from: classes7.dex */
    public /* synthetic */ class C26265c extends FunctionReferenceImpl implements Function1<HardMigration.Effect, Unit> {
        public C26265c(Object obj) {
            super(1, obj, HardMigrationFragment.class, "showEffect", "showEffect(Lru/yoomoney/sdk/auth/api/migration/hardMigration/HardMigration$Effect;)V", 0);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Object obj) {
            HardMigration.Effect p2 = (HardMigration.Effect) obj;
            Intrinsics.m151744j(p2, "p0");
            ((HardMigrationFragment) this.receiver).showEffect(p2);
            return Unit.f175455a;
        }
    }

    /* JADX INFO: renamed from: ru.yoomoney.sdk.auth.api.migration.hardMigration.HardMigrationFragment$d */
    /* JADX INFO: loaded from: classes12.dex */
    public static final class C26266d extends Lambda implements Function1<Throwable, Unit> {
        public C26266d() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Object obj) {
            Throwable it = (Throwable) obj;
            Intrinsics.m151744j(it, "it");
            ConstraintLayout constraintLayout = HardMigrationFragment.this.getBinding().parent;
            Intrinsics.m151743i(constraintLayout, "binding.parent");
            String string = HardMigrationFragment.this.getString(C26106R.string.auth_default_error);
            Intrinsics.m151743i(string, "getString(R.string.auth_default_error)");
            CoreFragmentExtensions.noticeError(constraintLayout, string);
            return Unit.f175455a;
        }
    }

    /* JADX INFO: renamed from: ru.yoomoney.sdk.auth.api.migration.hardMigration.HardMigrationFragment$e */
    /* JADX INFO: loaded from: classes11.dex */
    public static final class C26267e extends Lambda implements Function0<String> {
        public C26267e() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            Bundle arguments = HardMigrationFragment.this.getArguments();
            if (arguments == null) {
                throw new IllegalArgumentException("Required value was null.");
            }
            String processId = HardMigrationFragmentArgs.fromBundle(arguments).getProcessId();
            Intrinsics.m151743i(processId, "fromBundle(\n            …ents)\n        ).processId");
            return processId;
        }
    }

    /* JADX INFO: renamed from: ru.yoomoney.sdk.auth.api.migration.hardMigration.HardMigrationFragment$f */
    /* JADX INFO: loaded from: classes10.dex */
    public static final class C26268f extends Lambda implements Function0<ProcessType> {
        public C26268f() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            Bundle arguments = HardMigrationFragment.this.getArguments();
            if (arguments == null) {
                throw new IllegalArgumentException("Required value was null.");
            }
            ProcessType processType = HardMigrationFragmentArgs.fromBundle(arguments).getProcessType();
            Intrinsics.m151743i(processType, "fromBundle(\n            …ts)\n        ).processType");
            return processType;
        }
    }

    /* JADX INFO: renamed from: ru.yoomoney.sdk.auth.api.migration.hardMigration.HardMigrationFragment$g */
    /* JADX INFO: loaded from: classes13.dex */
    public static final class C26269g extends Lambda implements Function0<String> {
        public C26269g() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            String uid = HardMigrationFragmentArgs.fromBundle(HardMigrationFragment.this.requireArguments()).getUid();
            Intrinsics.m151743i(uid, "fromBundle(requireArguments()).uid");
            return uid;
        }
    }

    /* JADX INFO: renamed from: ru.yoomoney.sdk.auth.api.migration.hardMigration.HardMigrationFragment$h */
    /* JADX INFO: loaded from: classes5.dex */
    public static final class C26270h extends Lambda implements Function0<ViewModelProvider.Factory> {
        public C26270h() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return HardMigrationFragment.this.viewModelFactory;
        }
    }

    public HardMigrationFragment(@NotNull ViewModelProvider.Factory viewModelFactory, @NotNull RemoteConfig remoteConfig, @NotNull Router router, @NotNull ProcessMapper processMapper, @NotNull ResourceMapper resourceMapper) {
        Intrinsics.m151744j(viewModelFactory, "viewModelFactory");
        Intrinsics.m151744j(remoteConfig, "remoteConfig");
        Intrinsics.m151744j(router, "router");
        Intrinsics.m151744j(processMapper, "processMapper");
        Intrinsics.m151744j(resourceMapper, "resourceMapper");
        this.viewModelFactory = viewModelFactory;
        this.remoteConfig = remoteConfig;
        this.router = router;
        this.processMapper = processMapper;
        this.resourceMapper = resourceMapper;
        C26270h c26270h = new C26270h();
        final Function0<Fragment> function0 = new Function0<Fragment>() { // from class: ru.yoomoney.sdk.auth.api.migration.hardMigration.HardMigrationFragment$special$$inlined$viewModels$default$1
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            @NotNull
            public final Fragment invoke() {
                return this;
            }
        };
        final Lazy lazyA = LazyKt.m150665a(LazyThreadSafetyMode.NONE, new Function0<ViewModelStoreOwner>() { // from class: ru.yoomoney.sdk.auth.api.migration.hardMigration.HardMigrationFragment$special$$inlined$viewModels$default$2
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
        this.viewModel = FragmentViewModelLazyKt.m31182c(this, Reflection.m151767b(RuntimeViewModel.class), new Function0<ViewModelStore>() { // from class: ru.yoomoney.sdk.auth.api.migration.hardMigration.HardMigrationFragment$special$$inlined$viewModels$default$3
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            @NotNull
            public final ViewModelStore invoke() {
                return C26121a.m166004a(lazyA, "owner.viewModelStore");
            }
        }, new Function0<CreationExtras>() { // from class: ru.yoomoney.sdk.auth.api.migration.hardMigration.HardMigrationFragment$special$$inlined$viewModels$default$4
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
        }, c26270h);
        this.processId = LazyKt.m150666b(new C26267e());
        this.processType = LazyKt.m150666b(new C26268f());
        this.expireAt = LazyKt.m150666b(new C26263a());
        this.uid = LazyKt.m150666b(new C26269g());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final AuthHardMigrationBinding getBinding() {
        AuthHardMigrationBinding authHardMigrationBinding = this._binding;
        Intrinsics.m151741g(authHardMigrationBinding);
        return authHardMigrationBinding;
    }

    private final OffsetDateTime getExpireAt() {
        return (OffsetDateTime) this.expireAt.getValue();
    }

    private final String getProcessId() {
        return (String) this.processId.getValue();
    }

    private final ProcessType getProcessType() {
        return (ProcessType) this.processType.getValue();
    }

    private final String getUid() {
        return (String) this.uid.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final RuntimeViewModel<HardMigration.State, HardMigration.Action, HardMigration.Effect> getViewModel() {
        return (RuntimeViewModel) this.viewModel.getValue();
    }

    private final void setupViews() {
        String hardMigrationScreenTitle = this.remoteConfig.getHardMigrationScreenTitle();
        if (hardMigrationScreenTitle != null) {
            getBinding().title.setText(hardMigrationScreenTitle);
        }
        String hardMigrationScreenSubtitle = this.remoteConfig.getHardMigrationScreenSubtitle();
        if (hardMigrationScreenSubtitle != null) {
            getBinding().text.setText(hardMigrationScreenSubtitle);
        }
        getBinding().action.setOnClickListener(new View.OnClickListener() { // from class: ru.yoomoney.sdk.auth.api.migration.hardMigration.a
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                HardMigrationFragment.m168772setupViews$lambda2(this.f188660b, view);
            }
        });
        TextCaption2View textCaption2View = getBinding().actionSubtitle;
        String hardMigrationScreenButtonSubtitle = this.remoteConfig.getHardMigrationScreenButtonSubtitle();
        textCaption2View.setText(hardMigrationScreenButtonSubtitle != null ? StringExtensionsKt.parseHtml(hardMigrationScreenButtonSubtitle) : null);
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
    /* JADX INFO: renamed from: setupViews$lambda-2, reason: not valid java name */
    public static final void m168772setupViews$lambda2(HardMigrationFragment this$0, View view) {
        Intrinsics.m151744j(this$0, "this$0");
        this$0.getViewModel().m167267j(new HardMigration.Action.Confirm(this$0.getUid(), this$0.getProcessType(), this$0.getProcessId(), this$0.getExpireAt()));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void showEffect(HardMigration.Effect effect) {
        if (effect instanceof HardMigration.Effect.ShowNextStep) {
            BaseFragment.navigate$auth_release$default(this, ((HardMigration.Effect.ShowNextStep) effect).getMigrationProcess(), null, 2, null);
            return;
        }
        if (effect instanceof HardMigration.Effect.ShowFailure) {
            ConstraintLayout constraintLayout = getBinding().parent;
            Intrinsics.m151743i(constraintLayout, "binding.parent");
            CoreFragmentExtensions.noticeError(constraintLayout, getResourceMapper().map(((HardMigration.Effect.ShowFailure) effect).getFailure()));
        } else {
            if (!(effect instanceof HardMigration.Effect.ShowExpireDialog)) {
                if (effect instanceof HardMigration.Effect.ResetProcess) {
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
            alertDialogCreate.attachListener(new YmAlertDialog.DialogListener() { // from class: ru.yoomoney.sdk.auth.api.migration.hardMigration.HardMigrationFragment$showEffect$1$1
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
                    this.this$0.getViewModel().m167267j(HardMigration.Action.RestartProcess.INSTANCE);
                }
            });
            FragmentManager childFragmentManager2 = getChildFragmentManager();
            Intrinsics.m151743i(childFragmentManager2, "childFragmentManager");
            alertDialogCreate.show(childFragmentManager2);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void showState(HardMigration.State state) {
        if (state instanceof HardMigration.State.Content) {
            getBinding().action.showProgress(((HardMigration.State.Content) state).isLoading());
        }
    }

    @Override // ru.yoomoney.sdk.auth.base.BaseFragment
    public void back() {
        FragmentKt.m39021a(this).m38631X();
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
        this._binding = AuthHardMigrationBinding.inflate(inflater, container, false);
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
        setupViews();
        RuntimeViewModel<HardMigration.State, HardMigration.Action, HardMigration.Effect> viewModel = getViewModel();
        LifecycleOwner viewLifecycleOwner = getViewLifecycleOwner();
        Intrinsics.m151743i(viewLifecycleOwner, "viewLifecycleOwner");
        CodeKt.m167214j(viewModel, viewLifecycleOwner, new C26264b(this), new C26265c(this), new C26266d());
    }
}
