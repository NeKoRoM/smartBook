package ru.yoomoney.sdk.auth.phone.select;

import android.content.Context;
import android.os.Bundle;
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
import java.util.ArrayList;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.ArraysKt;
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
import ru.yoomoney.sdk.auth.api.ProcessType;
import ru.yoomoney.sdk.auth.api.model.Failure;
import ru.yoomoney.sdk.auth.api.model.Suggestion;
import ru.yoomoney.sdk.auth.base.BaseFragment;
import ru.yoomoney.sdk.auth.databinding.AuthPhoneSelectBinding;
import ru.yoomoney.sdk.auth.p464ui.AlertDialog;
import ru.yoomoney.sdk.auth.p464ui.ColorScheme;
import ru.yoomoney.sdk.auth.qrAuth.QrAuthDeclineWorkerKt;
import ru.yoomoney.sdk.auth.router.ProcessMapper;
import ru.yoomoney.sdk.auth.router.Router;
import ru.yoomoney.sdk.auth.utils.CoreFragmentExtensions;
import ru.yoomoney.sdk.auth.utils.ResourceMapper;
import ru.yoomoney.sdk.gui.dialog.YmAlertDialog;
import ru.yoomoney.sdk.gui.utils.extensions.ViewExtensions;
import ru.yoomoney.sdk.gui.widget.TopBarDefault;
import ru.yoomoney.sdk.gui.widget.text.TextCaption1View;
import ru.yoomoney.sdk.gui.widgetV2.dialog.YmBottomSheetDialog;
import ru.yoomoney.sdk.march.CodeKt;
import ru.yoomoney.sdk.march.RuntimeViewModel;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(m150670d1 = {"\u0000\u009c\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\b\u0000\u0018\u00002\u00020\u00012\u00020\u0002B%\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\u0006\u0010\t\u001a\u00020\n¢\u0006\u0002\u0010\u000bJ\b\u0010:\u001a\u00020;H\u0016J\u0010\u0010<\u001a\u00020;2\u0006\u0010=\u001a\u00020>H\u0016J&\u0010?\u001a\u0004\u0018\u00010@2\u0006\u0010A\u001a\u00020B2\b\u0010C\u001a\u0004\u0018\u00010D2\b\u0010E\u001a\u0004\u0018\u00010FH\u0016J\b\u0010G\u001a\u00020;H\u0016J\u001a\u0010H\u001a\u00020;2\u0006\u0010I\u001a\u00020@2\b\u0010E\u001a\u0004\u0018\u00010FH\u0016J\b\u0010J\u001a\u00020;H\u0002J\u0010\u0010K\u001a\u00020;2\u0006\u0010L\u001a\u000205H\u0002J\u0010\u0010M\u001a\u00020;2\u0006\u0010N\u001a\u000203H\u0002R\u0010\u0010\f\u001a\u0004\u0018\u00010\rX\u0082\u000e¢\u0006\u0002\n\u0000R\u0014\u0010\u000e\u001a\u00020\r8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u000f\u0010\u0010R\u001b\u0010\u0011\u001a\u00020\u00128BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0013\u0010\u0014R\u001b\u0010\u0017\u001a\u00020\u00188BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u001b\u0010\u0016\u001a\u0004\b\u0019\u0010\u001aR\u0014\u0010\u0007\u001a\u00020\bX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u001dR\u001b\u0010\u001e\u001a\u00020\u001f8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\"\u0010\u0016\u001a\u0004\b \u0010!R\u0014\u0010\t\u001a\u00020\nX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b#\u0010$R\u0014\u0010\u0005\u001a\u00020\u0006X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b%\u0010&R!\u0010'\u001a\b\u0012\u0004\u0012\u00020)0(8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b,\u0010\u0016\u001a\u0004\b*\u0010+R\u0014\u0010-\u001a\u00020.8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b/\u00100R1\u00101\u001a\u0018\u0012\u0004\u0012\u000203\u0012\u0004\u0012\u000204\u0012\u0004\u0012\u00020502j\u0002`68BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b9\u0010\u0016\u001a\u0004\b7\u00108R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006O"}, m150671d2 = {"Lru/yoomoney/sdk/auth/phone/select/PhoneSelectFragment;", "Lru/yoomoney/sdk/auth/base/BaseFragment;", "Lru/yoomoney/sdk/gui/widgetV2/dialog/YmBottomSheetDialog$DialogListener;", "viewModelFactory", "Landroidx/lifecycle/ViewModelProvider$Factory;", "router", "Lru/yoomoney/sdk/auth/router/Router;", "processMapper", "Lru/yoomoney/sdk/auth/router/ProcessMapper;", "resourceMapper", "Lru/yoomoney/sdk/auth/utils/ResourceMapper;", "(Landroidx/lifecycle/ViewModelProvider$Factory;Lru/yoomoney/sdk/auth/router/Router;Lru/yoomoney/sdk/auth/router/ProcessMapper;Lru/yoomoney/sdk/auth/utils/ResourceMapper;)V", "_binding", "Lru/yoomoney/sdk/auth/databinding/AuthPhoneSelectBinding;", "binding", "getBinding", "()Lru/yoomoney/sdk/auth/databinding/AuthPhoneSelectBinding;", "expireAt", "Lorg/threeten/bp/OffsetDateTime;", "getExpireAt", "()Lorg/threeten/bp/OffsetDateTime;", "expireAt$delegate", "Lkotlin/Lazy;", QrAuthDeclineWorkerKt.KEY_PROCESS_ID, "", "getProcessId", "()Ljava/lang/String;", "processId$delegate", "getProcessMapper", "()Lru/yoomoney/sdk/auth/router/ProcessMapper;", "processType", "Lru/yoomoney/sdk/auth/api/ProcessType;", "getProcessType", "()Lru/yoomoney/sdk/auth/api/ProcessType;", "processType$delegate", "getResourceMapper", "()Lru/yoomoney/sdk/auth/utils/ResourceMapper;", "getRouter", "()Lru/yoomoney/sdk/auth/router/Router;", "suggestions", "", "Lru/yoomoney/sdk/auth/api/model/Suggestion;", "getSuggestions", "()Ljava/util/List;", "suggestions$delegate", "topBar", "Lru/yoomoney/sdk/gui/widget/TopBarDefault;", "getTopBar", "()Lru/yoomoney/sdk/gui/widget/TopBarDefault;", "viewModel", "Lru/yoomoney/sdk/march/RuntimeViewModel;", "Lru/yoomoney/sdk/auth/phone/select/PhoneSelect$State;", "Lru/yoomoney/sdk/auth/phone/select/PhoneSelect$Action;", "Lru/yoomoney/sdk/auth/phone/select/PhoneSelect$Effect;", "Lru/yoomoney/sdk/auth/phone/select/PhoneSelectViewModel;", "getViewModel", "()Lru/yoomoney/sdk/march/RuntimeViewModel;", "viewModel$delegate", "handleDialogClose", "", "itemClick", "itemId", "", "onCreateView", "Landroid/view/View;", "inflater", "Landroid/view/LayoutInflater;", "container", "Landroid/view/ViewGroup;", "savedInstanceState", "Landroid/os/Bundle;", "onDestroyView", "onViewCreated", MBridgeConstans.DYNAMIC_VIEW_KEY_VIEW, "setupViews", "showEffect", "effect", "showState", "state", "auth_release"}, m150672k = 1, m150673mv = {1, 7, 1}, m150675xi = 48)
public final class PhoneSelectFragment extends BaseFragment implements YmBottomSheetDialog.DialogListener {

    @Nullable
    private AuthPhoneSelectBinding _binding;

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

    /* JADX INFO: renamed from: suggestions$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy suggestions;

    /* JADX INFO: renamed from: viewModel$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy viewModel;

    @NotNull
    private final ViewModelProvider.Factory viewModelFactory;

    /* JADX INFO: renamed from: ru.yoomoney.sdk.auth.phone.select.PhoneSelectFragment$a */
    /* JADX INFO: loaded from: classes.dex */
    public static final class C26736a extends Lambda implements Function0<OffsetDateTime> {
        public C26736a() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            OffsetDateTime expireAt = PhoneSelectFragmentArgs.fromBundle(PhoneSelectFragment.this.requireArguments()).getExpireAt();
            Intrinsics.m151743i(expireAt, "fromBundle(requireArguments()).expireAt");
            return expireAt;
        }
    }

    /* JADX INFO: renamed from: ru.yoomoney.sdk.auth.phone.select.PhoneSelectFragment$b */
    /* JADX INFO: loaded from: classes6.dex */
    public /* synthetic */ class C26737b extends FunctionReferenceImpl implements Function1<PhoneSelect.State, Unit> {
        public C26737b(Object obj) {
            super(1, obj, PhoneSelectFragment.class, "showState", "showState(Lru/yoomoney/sdk/auth/phone/select/PhoneSelect$State;)V", 0);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Object obj) {
            PhoneSelect.State p2 = (PhoneSelect.State) obj;
            Intrinsics.m151744j(p2, "p0");
            ((PhoneSelectFragment) this.receiver).showState(p2);
            return Unit.f175455a;
        }
    }

    /* JADX INFO: renamed from: ru.yoomoney.sdk.auth.phone.select.PhoneSelectFragment$c */
    /* JADX INFO: loaded from: classes9.dex */
    public /* synthetic */ class C26738c extends FunctionReferenceImpl implements Function1<PhoneSelect.Effect, Unit> {
        public C26738c(Object obj) {
            super(1, obj, PhoneSelectFragment.class, "showEffect", "showEffect(Lru/yoomoney/sdk/auth/phone/select/PhoneSelect$Effect;)V", 0);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Object obj) {
            PhoneSelect.Effect p2 = (PhoneSelect.Effect) obj;
            Intrinsics.m151744j(p2, "p0");
            ((PhoneSelectFragment) this.receiver).showEffect(p2);
            return Unit.f175455a;
        }
    }

    /* JADX INFO: renamed from: ru.yoomoney.sdk.auth.phone.select.PhoneSelectFragment$d */
    /* JADX INFO: loaded from: classes13.dex */
    public static final class C26739d extends Lambda implements Function1<Throwable, Unit> {
        public C26739d() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Object obj) {
            Throwable it = (Throwable) obj;
            Intrinsics.m151744j(it, "it");
            ConstraintLayout constraintLayout = PhoneSelectFragment.this.getBinding().parent;
            Intrinsics.m151743i(constraintLayout, "binding.parent");
            String string = PhoneSelectFragment.this.getString(C26106R.string.auth_default_error);
            Intrinsics.m151743i(string, "getString(R.string.auth_default_error)");
            CoreFragmentExtensions.noticeError(constraintLayout, string);
            return Unit.f175455a;
        }
    }

    /* JADX INFO: renamed from: ru.yoomoney.sdk.auth.phone.select.PhoneSelectFragment$e */
    /* JADX INFO: loaded from: classes14.dex */
    public static final class C26740e extends Lambda implements Function0<String> {
        public C26740e() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            String processId = PhoneSelectFragmentArgs.fromBundle(PhoneSelectFragment.this.requireArguments()).getProcessId();
            Intrinsics.m151743i(processId, "fromBundle(requireArguments()).processId");
            return processId;
        }
    }

    /* JADX INFO: renamed from: ru.yoomoney.sdk.auth.phone.select.PhoneSelectFragment$f */
    /* JADX INFO: loaded from: classes8.dex */
    public static final class C26741f extends Lambda implements Function0<ProcessType> {
        public C26741f() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            ProcessType processType = PhoneSelectFragmentArgs.fromBundle(PhoneSelectFragment.this.requireArguments()).getProcessType();
            Intrinsics.m151743i(processType, "fromBundle(requireArguments()).processType");
            return processType;
        }
    }

    /* JADX INFO: renamed from: ru.yoomoney.sdk.auth.phone.select.PhoneSelectFragment$g */
    /* JADX INFO: loaded from: classes.dex */
    public static final class C26742g extends Lambda implements Function0<List<? extends Suggestion>> {
        public C26742g() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            Suggestion[] suggestions = PhoneSelectFragmentArgs.fromBundle(PhoneSelectFragment.this.requireArguments()).getSuggestions();
            Intrinsics.m151743i(suggestions, "fromBundle(requireArguments()).suggestions");
            return ArraysKt.m151013y1(suggestions);
        }
    }

    /* JADX INFO: renamed from: ru.yoomoney.sdk.auth.phone.select.PhoneSelectFragment$h */
    /* JADX INFO: loaded from: classes4.dex */
    public static final class C26743h extends Lambda implements Function0<ViewModelProvider.Factory> {
        public C26743h() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return PhoneSelectFragment.this.viewModelFactory;
        }
    }

    public PhoneSelectFragment(@NotNull ViewModelProvider.Factory viewModelFactory, @NotNull Router router, @NotNull ProcessMapper processMapper, @NotNull ResourceMapper resourceMapper) {
        Intrinsics.m151744j(viewModelFactory, "viewModelFactory");
        Intrinsics.m151744j(router, "router");
        Intrinsics.m151744j(processMapper, "processMapper");
        Intrinsics.m151744j(resourceMapper, "resourceMapper");
        this.viewModelFactory = viewModelFactory;
        this.router = router;
        this.processMapper = processMapper;
        this.resourceMapper = resourceMapper;
        C26743h c26743h = new C26743h();
        final Function0<Fragment> function0 = new Function0<Fragment>() { // from class: ru.yoomoney.sdk.auth.phone.select.PhoneSelectFragment$special$$inlined$viewModels$default$1
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            @NotNull
            public final Fragment invoke() {
                return this;
            }
        };
        final Lazy lazyA = LazyKt.m150665a(LazyThreadSafetyMode.NONE, new Function0<ViewModelStoreOwner>() { // from class: ru.yoomoney.sdk.auth.phone.select.PhoneSelectFragment$special$$inlined$viewModels$default$2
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
        this.viewModel = FragmentViewModelLazyKt.m31182c(this, Reflection.m151767b(RuntimeViewModel.class), new Function0<ViewModelStore>() { // from class: ru.yoomoney.sdk.auth.phone.select.PhoneSelectFragment$special$$inlined$viewModels$default$3
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            @NotNull
            public final ViewModelStore invoke() {
                return C26121a.m166004a(lazyA, "owner.viewModelStore");
            }
        }, new Function0<CreationExtras>() { // from class: ru.yoomoney.sdk.auth.phone.select.PhoneSelectFragment$special$$inlined$viewModels$default$4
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
        }, c26743h);
        this.suggestions = LazyKt.m150666b(new C26742g());
        this.processId = LazyKt.m150666b(new C26740e());
        this.processType = LazyKt.m150666b(new C26741f());
        this.expireAt = LazyKt.m150666b(new C26736a());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final AuthPhoneSelectBinding getBinding() {
        AuthPhoneSelectBinding authPhoneSelectBinding = this._binding;
        Intrinsics.m151741g(authPhoneSelectBinding);
        return authPhoneSelectBinding;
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

    private final List<Suggestion> getSuggestions() {
        return (List) this.suggestions.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final RuntimeViewModel<PhoneSelect.State, PhoneSelect.Action, PhoneSelect.Effect> getViewModel() {
        return (RuntimeViewModel) this.viewModel.getValue();
    }

    private final void setupViews() {
        getBinding().select.setOnClickListener(new View.OnClickListener() { // from class: ru.yoomoney.sdk.auth.phone.select.a
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                PhoneSelectFragment.m168817setupViews$lambda0(this.f189446b, view);
            }
        });
        getBinding().action.setOnClickListener(new View.OnClickListener() { // from class: ru.yoomoney.sdk.auth.phone.select.b
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                PhoneSelectFragment.m168818setupViews$lambda1(this.f189447b, view);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: setupViews$lambda-0, reason: not valid java name */
    public static final void m168817setupViews$lambda0(PhoneSelectFragment this$0, View view) {
        Intrinsics.m151744j(this$0, "this$0");
        this$0.getViewModel().m167267j(PhoneSelect.Action.OpenSuggestions.INSTANCE);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: setupViews$lambda-1, reason: not valid java name */
    public static final void m168818setupViews$lambda1(PhoneSelectFragment this$0, View view) {
        Intrinsics.m151744j(this$0, "this$0");
        this$0.getViewModel().m167267j(new PhoneSelect.Action.Submit(this$0.getProcessId(), this$0.getExpireAt()));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void showEffect(PhoneSelect.Effect effect) {
        if (effect instanceof PhoneSelect.Effect.ShowNextStep) {
            BaseFragment.navigate$auth_release$default(this, ((PhoneSelect.Effect.ShowNextStep) effect).getProcess(), null, 2, null);
            return;
        }
        if (effect instanceof PhoneSelect.Effect.ShowFailure) {
            ConstraintLayout constraintLayout = getBinding().parent;
            Intrinsics.m151743i(constraintLayout, "binding.parent");
            CoreFragmentExtensions.noticeError(constraintLayout, getResourceMapper().map(((PhoneSelect.Effect.ShowFailure) effect).getFailure()));
        } else {
            if (!(effect instanceof PhoneSelect.Effect.ShowExpireDialog)) {
                if (effect instanceof PhoneSelect.Effect.ResetProcess) {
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
            alertDialogCreate.attachListener(new YmAlertDialog.DialogListener() { // from class: ru.yoomoney.sdk.auth.phone.select.PhoneSelectFragment$showEffect$1$1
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
                    this.this$0.getViewModel().m167267j(PhoneSelect.Action.RestartProcess.INSTANCE);
                }
            });
            FragmentManager childFragmentManager2 = getChildFragmentManager();
            Intrinsics.m151743i(childFragmentManager2, "childFragmentManager");
            alertDialogCreate.show(childFragmentManager2);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void showState(PhoneSelect.State state) {
        YmBottomSheetDialog.RightElement.Icon icon;
        Unit unit = null;
        if (state instanceof PhoneSelect.State.Content) {
            PhoneSelect.State.Content content = (PhoneSelect.State.Content) state;
            getBinding().select.setValue(content.getSelected().getTitle());
            getBinding().select.setEnabled(true);
            getBinding().action.showProgress(false);
            Failure error = content.getError();
            if (error != null) {
                TextCaption1View textCaption1View = getBinding().error;
                Intrinsics.m151743i(textCaption1View, "binding.error");
                ViewExtensions.m166279i(textCaption1View);
                getBinding().error.setText(getResourceMapper().map(error));
                unit = Unit.f175455a;
            }
            if (unit == null) {
                TextCaption1View textCaption1View2 = getBinding().error;
                Intrinsics.m151743i(textCaption1View2, "binding.error");
                ViewExtensions.m166275e(textCaption1View2);
                return;
            }
            return;
        }
        if (!(state instanceof PhoneSelect.State.Suggestions)) {
            if (state instanceof PhoneSelect.State.Progress) {
                TextCaption1View textCaption1View3 = getBinding().error;
                Intrinsics.m151743i(textCaption1View3, "binding.error");
                ViewExtensions.m166275e(textCaption1View3);
                getBinding().action.showProgress(true);
                getBinding().select.setEnabled(false);
                return;
            }
            return;
        }
        getBinding().select.setEnabled(true);
        getBinding().action.showProgress(false);
        PhoneSelect.State.Suggestions suggestions = (PhoneSelect.State.Suggestions) state;
        List<Suggestion> suggestions2 = suggestions.getSuggestions();
        ArrayList arrayList = new ArrayList(CollectionsKt.m151055y(suggestions2, 10));
        for (Suggestion suggestion : suggestions2) {
            String title = suggestion.getTitle();
            if (Intrinsics.m151739e(suggestions.getSelected().getId(), suggestion.getId())) {
                int i3 = C26106R.drawable.ic_apply_m;
                ColorScheme colorScheme = ColorScheme.INSTANCE;
                Context contextRequireContext = requireContext();
                Intrinsics.m151743i(contextRequireContext, "requireContext()");
                icon = new YmBottomSheetDialog.RightElement.Icon(i3, Integer.valueOf(colorScheme.getAccentColor(contextRequireContext)));
            } else {
                icon = null;
            }
            arrayList.add(new YmBottomSheetDialog.ContentItem.MenuItem(suggestion, title, null, icon, false, false, 52, null));
        }
        YmBottomSheetDialog.Content content2 = new YmBottomSheetDialog.Content(arrayList);
        YmBottomSheetDialog.Companion companion = YmBottomSheetDialog.INSTANCE;
        FragmentManager childFragmentManager = getChildFragmentManager();
        Intrinsics.m151743i(childFragmentManager, "childFragmentManager");
        YmBottomSheetDialog ymBottomSheetDialogM166590a = companion.m166590a(childFragmentManager, content2);
        FragmentManager childFragmentManager2 = getChildFragmentManager();
        Intrinsics.m151743i(childFragmentManager2, "childFragmentManager");
        ymBottomSheetDialogM166590a.show(childFragmentManager2);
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

    @Override // ru.yoomoney.sdk.gui.widgetV2.dialog.YmBottomSheetDialog.DialogListener
    public void handleDialogClose() {
        getViewModel().m167267j(PhoneSelect.Action.DialogClosed.INSTANCE);
    }

    @Override // ru.yoomoney.sdk.gui.widgetV2.dialog.YmBottomSheetDialog.DialogListener
    public void itemClick(@NotNull Object itemId) {
        Intrinsics.m151744j(itemId, "itemId");
        getViewModel().m167267j(new PhoneSelect.Action.SelectPhone((Suggestion) itemId));
    }

    @Override // androidx.fragment.app.Fragment
    @Nullable
    public View onCreateView(@NotNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        Intrinsics.m151744j(inflater, "inflater");
        this._binding = AuthPhoneSelectBinding.inflate(inflater, container, false);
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
        getViewModel().m167267j(new PhoneSelect.Action.InitData(getSuggestions()));
        RuntimeViewModel<PhoneSelect.State, PhoneSelect.Action, PhoneSelect.Effect> viewModel = getViewModel();
        LifecycleOwner viewLifecycleOwner = getViewLifecycleOwner();
        Intrinsics.m151743i(viewLifecycleOwner, "viewLifecycleOwner");
        CodeKt.m167214j(viewModel, viewLifecycleOwner, new C26737b(this), new C26738c(this), new C26739d());
    }
}
