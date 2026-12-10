package ru.yoomoney.sdk.auth.yandexAcquire.enrollment;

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
import com.mbridge.msdk.MBridgeConstans;
import java.io.UnsupportedEncodingException;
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
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import ru.yoomoney.sdk.auth.C26106R;
import ru.yoomoney.sdk.auth.Config;
import ru.yoomoney.sdk.auth.about.C26121a;
import ru.yoomoney.sdk.auth.base.BaseFragment;
import ru.yoomoney.sdk.auth.databinding.AuthYandexAcquireNotRegisteredBinding;
import ru.yoomoney.sdk.auth.p464ui.PrimaryButtonView;
import ru.yoomoney.sdk.auth.router.ProcessMapper;
import ru.yoomoney.sdk.auth.router.Router;
import ru.yoomoney.sdk.auth.utils.CoreFragmentExtensions;
import ru.yoomoney.sdk.auth.utils.PhoneUtilsKt;
import ru.yoomoney.sdk.auth.utils.ResourceMapper;
import ru.yoomoney.sdk.gui.widget.TopBarDefault;
import ru.yoomoney.sdk.gui.widgetV2.dialog.YmBottomSheetDialog;
import ru.yoomoney.sdk.march.CodeKt;
import ru.yoomoney.sdk.march.RuntimeViewModel;

/* JADX INFO: loaded from: classes10.dex */
@Metadata(m150670d1 = {"\u0000\u0084\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\b\u0000\u0018\u00002\u00020\u00012\u00020\u0002B-\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\u0006\u0010\t\u001a\u00020\n\u0012\u0006\u0010\u000b\u001a\u00020\f¢\u0006\u0002\u0010\rJ\b\u0010,\u001a\u00020\u0014H\u0002J\u0010\u0010-\u001a\u00020.2\u0006\u0010/\u001a\u000200H\u0016J$\u00101\u001a\u0002022\u0006\u00103\u001a\u0002042\b\u00105\u001a\u0004\u0018\u0001062\b\u00107\u001a\u0004\u0018\u000108H\u0016J\b\u00109\u001a\u00020.H\u0016J\u001a\u0010:\u001a\u00020.2\u0006\u0010;\u001a\u0002022\b\u00107\u001a\u0004\u0018\u000108H\u0016J\b\u0010<\u001a\u00020.H\u0002J\u0010\u0010=\u001a\u00020.2\u0006\u0010>\u001a\u00020'H\u0002J\u0010\u0010?\u001a\u00020.2\u0006\u0010@\u001a\u00020%H\u0002R\u0010\u0010\u000e\u001a\u0004\u0018\u00010\u000fX\u0082\u000e¢\u0006\u0002\n\u0000R\u0014\u0010\u0010\u001a\u00020\u000f8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u0011\u0010\u0012R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u001b\u0010\u0013\u001a\u00020\u00148BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0015\u0010\u0016R\u0014\u0010\t\u001a\u00020\nX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u001aR\u0014\u0010\u000b\u001a\u00020\fX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u001cR\u0014\u0010\u0007\u001a\u00020\bX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u001eR\u0014\u0010\u001f\u001a\u00020 8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b!\u0010\"R1\u0010#\u001a\u0018\u0012\u0004\u0012\u00020%\u0012\u0004\u0012\u00020&\u0012\u0004\u0012\u00020'0$j\u0002`(8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b+\u0010\u0018\u001a\u0004\b)\u0010*R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006A"}, m150671d2 = {"Lru/yoomoney/sdk/auth/yandexAcquire/enrollment/YandexAcquireEnrollmentFragment;", "Lru/yoomoney/sdk/auth/base/BaseFragment;", "Lru/yoomoney/sdk/gui/widgetV2/dialog/YmBottomSheetDialog$DialogListener;", "viewModelFactory", "Landroidx/lifecycle/ViewModelProvider$Factory;", "config", "Lru/yoomoney/sdk/auth/Config;", "router", "Lru/yoomoney/sdk/auth/router/Router;", "processMapper", "Lru/yoomoney/sdk/auth/router/ProcessMapper;", "resourceMapper", "Lru/yoomoney/sdk/auth/utils/ResourceMapper;", "(Landroidx/lifecycle/ViewModelProvider$Factory;Lru/yoomoney/sdk/auth/Config;Lru/yoomoney/sdk/auth/router/Router;Lru/yoomoney/sdk/auth/router/ProcessMapper;Lru/yoomoney/sdk/auth/utils/ResourceMapper;)V", "_binding", "Lru/yoomoney/sdk/auth/databinding/AuthYandexAcquireNotRegisteredBinding;", "binding", "getBinding", "()Lru/yoomoney/sdk/auth/databinding/AuthYandexAcquireNotRegisteredBinding;", "contactsDialogContent", "Lru/yoomoney/sdk/gui/widgetV2/dialog/YmBottomSheetDialog$Content;", "getContactsDialogContent", "()Lru/yoomoney/sdk/gui/widgetV2/dialog/YmBottomSheetDialog$Content;", "contactsDialogContent$delegate", "Lkotlin/Lazy;", "getProcessMapper", "()Lru/yoomoney/sdk/auth/router/ProcessMapper;", "getResourceMapper", "()Lru/yoomoney/sdk/auth/utils/ResourceMapper;", "getRouter", "()Lru/yoomoney/sdk/auth/router/Router;", "topBar", "Lru/yoomoney/sdk/gui/widget/TopBarDefault;", "getTopBar", "()Lru/yoomoney/sdk/gui/widget/TopBarDefault;", "viewModel", "Lru/yoomoney/sdk/march/RuntimeViewModel;", "Lru/yoomoney/sdk/auth/yandexAcquire/enrollment/YandexAcquireEnrollment$State;", "Lru/yoomoney/sdk/auth/yandexAcquire/enrollment/YandexAcquireEnrollment$Action;", "Lru/yoomoney/sdk/auth/yandexAcquire/enrollment/YandexAcquireEnrollment$Effect;", "Lru/yoomoney/sdk/auth/yandexAcquire/enrollment/YandexAcquireEnrollmentViewModel;", "getViewModel", "()Lru/yoomoney/sdk/march/RuntimeViewModel;", "viewModel$delegate", "getContactsContent", "itemClick", "", "itemId", "", "onCreateView", "Landroid/view/View;", "inflater", "Landroid/view/LayoutInflater;", "container", "Landroid/view/ViewGroup;", "savedInstanceState", "Landroid/os/Bundle;", "onDestroyView", "onViewCreated", MBridgeConstans.DYNAMIC_VIEW_KEY_VIEW, "setupViews", "showEffect", "effect", "showState", "state", "auth_release"}, m150672k = 1, m150673mv = {1, 7, 1}, m150675xi = 48)
public final class YandexAcquireEnrollmentFragment extends BaseFragment implements YmBottomSheetDialog.DialogListener {

    @Nullable
    private AuthYandexAcquireNotRegisteredBinding _binding;

    @NotNull
    private final Config config;

    /* JADX INFO: renamed from: contactsDialogContent$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy contactsDialogContent;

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

    /* JADX INFO: renamed from: ru.yoomoney.sdk.auth.yandexAcquire.enrollment.YandexAcquireEnrollmentFragment$a */
    /* JADX INFO: loaded from: classes4.dex */
    public static final class C26880a extends Lambda implements Function0<YmBottomSheetDialog.Content> {
        public C26880a() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return YandexAcquireEnrollmentFragment.this.getContactsContent();
        }
    }

    /* JADX INFO: renamed from: ru.yoomoney.sdk.auth.yandexAcquire.enrollment.YandexAcquireEnrollmentFragment$b */
    /* JADX INFO: loaded from: classes11.dex */
    public /* synthetic */ class C26881b extends FunctionReferenceImpl implements Function1<YandexAcquireEnrollment.State, Unit> {
        public C26881b(Object obj) {
            super(1, obj, YandexAcquireEnrollmentFragment.class, "showState", "showState(Lru/yoomoney/sdk/auth/yandexAcquire/enrollment/YandexAcquireEnrollment$State;)V", 0);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Object obj) {
            YandexAcquireEnrollment.State p2 = (YandexAcquireEnrollment.State) obj;
            Intrinsics.m151744j(p2, "p0");
            ((YandexAcquireEnrollmentFragment) this.receiver).showState(p2);
            return Unit.f175455a;
        }
    }

    /* JADX INFO: renamed from: ru.yoomoney.sdk.auth.yandexAcquire.enrollment.YandexAcquireEnrollmentFragment$c */
    /* JADX INFO: loaded from: classes.dex */
    public /* synthetic */ class C26882c extends FunctionReferenceImpl implements Function1<YandexAcquireEnrollment.Effect, Unit> {
        public C26882c(Object obj) {
            super(1, obj, YandexAcquireEnrollmentFragment.class, "showEffect", "showEffect(Lru/yoomoney/sdk/auth/yandexAcquire/enrollment/YandexAcquireEnrollment$Effect;)V", 0);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Object obj) throws UnsupportedEncodingException {
            YandexAcquireEnrollment.Effect p2 = (YandexAcquireEnrollment.Effect) obj;
            Intrinsics.m151744j(p2, "p0");
            ((YandexAcquireEnrollmentFragment) this.receiver).showEffect(p2);
            return Unit.f175455a;
        }
    }

    /* JADX INFO: renamed from: ru.yoomoney.sdk.auth.yandexAcquire.enrollment.YandexAcquireEnrollmentFragment$d */
    /* JADX INFO: loaded from: classes3.dex */
    public static final class C26883d extends Lambda implements Function1<Throwable, Unit> {
        public C26883d() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Object obj) {
            Throwable it = (Throwable) obj;
            Intrinsics.m151744j(it, "it");
            ConstraintLayout constraintLayout = YandexAcquireEnrollmentFragment.this.getBinding().parent;
            Intrinsics.m151743i(constraintLayout, "binding.parent");
            String string = YandexAcquireEnrollmentFragment.this.getString(C26106R.string.auth_default_error);
            Intrinsics.m151743i(string, "getString(R.string.auth_default_error)");
            CoreFragmentExtensions.noticeError(constraintLayout, string);
            return Unit.f175455a;
        }
    }

    /* JADX INFO: renamed from: ru.yoomoney.sdk.auth.yandexAcquire.enrollment.YandexAcquireEnrollmentFragment$e */
    /* JADX INFO: loaded from: classes8.dex */
    public static final class C26884e extends Lambda implements Function0<ViewModelProvider.Factory> {
        public C26884e() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return YandexAcquireEnrollmentFragment.this.viewModelFactory;
        }
    }

    public YandexAcquireEnrollmentFragment(@NotNull ViewModelProvider.Factory viewModelFactory, @NotNull Config config, @NotNull Router router, @NotNull ProcessMapper processMapper, @NotNull ResourceMapper resourceMapper) {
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
        C26884e c26884e = new C26884e();
        final Function0<Fragment> function0 = new Function0<Fragment>() { // from class: ru.yoomoney.sdk.auth.yandexAcquire.enrollment.YandexAcquireEnrollmentFragment$special$$inlined$viewModels$default$1
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            @NotNull
            public final Fragment invoke() {
                return this;
            }
        };
        final Lazy lazyA = LazyKt.m150665a(LazyThreadSafetyMode.NONE, new Function0<ViewModelStoreOwner>() { // from class: ru.yoomoney.sdk.auth.yandexAcquire.enrollment.YandexAcquireEnrollmentFragment$special$$inlined$viewModels$default$2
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
        this.viewModel = FragmentViewModelLazyKt.m31182c(this, Reflection.m151767b(RuntimeViewModel.class), new Function0<ViewModelStore>() { // from class: ru.yoomoney.sdk.auth.yandexAcquire.enrollment.YandexAcquireEnrollmentFragment$special$$inlined$viewModels$default$3
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            @NotNull
            public final ViewModelStore invoke() {
                return C26121a.m166004a(lazyA, "owner.viewModelStore");
            }
        }, new Function0<CreationExtras>() { // from class: ru.yoomoney.sdk.auth.yandexAcquire.enrollment.YandexAcquireEnrollmentFragment$special$$inlined$viewModels$default$4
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
        }, c26884e);
        this.contactsDialogContent = LazyKt.m150666b(new C26880a());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final AuthYandexAcquireNotRegisteredBinding getBinding() {
        AuthYandexAcquireNotRegisteredBinding authYandexAcquireNotRegisteredBinding = this._binding;
        Intrinsics.m151741g(authYandexAcquireNotRegisteredBinding);
        return authYandexAcquireNotRegisteredBinding;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final YmBottomSheetDialog.Content getContactsContent() {
        String string = getString(C26106R.string.auth_yandex_acquire_registration_support);
        Intrinsics.m151743i(string, "getString(R.string.auth_…ire_registration_support)");
        YmBottomSheetDialog.ContentItem.Headline headline = new YmBottomSheetDialog.ContentItem.Headline(string);
        String string2 = getString(C26106R.string.auth_contact_dialog_email);
        Intrinsics.m151743i(string2, "getString(R.string.auth_contact_dialog_email)");
        YmBottomSheetDialog.ContentItem.MenuItem menuItem = new YmBottomSheetDialog.ContentItem.MenuItem(0, string2, null, null, false, false, 60, null);
        String string3 = getString(C26106R.string.auth_contact_dialog_phone, PhoneUtilsKt.formatAndMaskNumber$default(this.config.getSupportPhone(), null, 2, null));
        Intrinsics.m151743i(string3, "getString(\n             …ne)\n                    )");
        return new YmBottomSheetDialog.Content(CollectionsKt.m151045q(headline, menuItem, new YmBottomSheetDialog.ContentItem.MenuItem(1, string3, null, null, false, false, 60, null)));
    }

    private final YmBottomSheetDialog.Content getContactsDialogContent() {
        return (YmBottomSheetDialog.Content) this.contactsDialogContent.getValue();
    }

    private final RuntimeViewModel<YandexAcquireEnrollment.State, YandexAcquireEnrollment.Action, YandexAcquireEnrollment.Effect> getViewModel() {
        return (RuntimeViewModel) this.viewModel.getValue();
    }

    private final void setupViews() {
        getBinding().faq.setOnClickListener(new View.OnClickListener() { // from class: ru.yoomoney.sdk.auth.yandexAcquire.enrollment.a
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                YandexAcquireEnrollmentFragment.m168833setupViews$lambda0(this.f189615b, view);
            }
        });
        getBinding().contacts.setOnClickListener(new View.OnClickListener() { // from class: ru.yoomoney.sdk.auth.yandexAcquire.enrollment.b
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                YandexAcquireEnrollmentFragment.m168834setupViews$lambda1(this.f189616b, view);
            }
        });
        getBinding().actionButton.setOnClickListener(new View.OnClickListener() { // from class: ru.yoomoney.sdk.auth.yandexAcquire.enrollment.c
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                YandexAcquireEnrollmentFragment.m168835setupViews$lambda2(this.f189617b, view);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: setupViews$lambda-0, reason: not valid java name */
    public static final void m168833setupViews$lambda0(YandexAcquireEnrollmentFragment this$0, View view) {
        Intrinsics.m151744j(this$0, "this$0");
        this$0.getViewModel().m167267j(YandexAcquireEnrollment.Action.OpenFaq.INSTANCE);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: setupViews$lambda-1, reason: not valid java name */
    public static final void m168834setupViews$lambda1(YandexAcquireEnrollmentFragment this$0, View view) {
        Intrinsics.m151744j(this$0, "this$0");
        this$0.getViewModel().m167267j(YandexAcquireEnrollment.Action.OpenContacts.INSTANCE);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: setupViews$lambda-2, reason: not valid java name */
    public static final void m168835setupViews$lambda2(YandexAcquireEnrollmentFragment this$0, View view) {
        Intrinsics.m151744j(this$0, "this$0");
        this$0.getViewModel().m167267j(YandexAcquireEnrollment.Action.Confirm.INSTANCE);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void showEffect(YandexAcquireEnrollment.Effect effect) throws UnsupportedEncodingException {
        if (effect instanceof YandexAcquireEnrollment.Effect.ShowFailure) {
            ConstraintLayout constraintLayout = getBinding().parent;
            Intrinsics.m151743i(constraintLayout, "binding.parent");
            CoreFragmentExtensions.noticeError(constraintLayout, getResourceMapper().map(((YandexAcquireEnrollment.Effect.ShowFailure) effect).getFailure()));
            return;
        }
        if (effect instanceof YandexAcquireEnrollment.Effect.ShowNextStep) {
            BaseFragment.navigate$auth_release$default(this, ((YandexAcquireEnrollment.Effect.ShowNextStep) effect).getProcess(), null, 2, null);
            return;
        }
        if (Intrinsics.m151739e(effect, YandexAcquireEnrollment.Effect.ShowContactsDialog.INSTANCE)) {
            YmBottomSheetDialog.Companion companion = YmBottomSheetDialog.INSTANCE;
            FragmentManager childFragmentManager = getChildFragmentManager();
            Intrinsics.m151743i(childFragmentManager, "childFragmentManager");
            YmBottomSheetDialog ymBottomSheetDialogM166590a = companion.m166590a(childFragmentManager, getContactsDialogContent());
            FragmentManager childFragmentManager2 = getChildFragmentManager();
            Intrinsics.m151743i(childFragmentManager2, "childFragmentManager");
            ymBottomSheetDialogM166590a.show(childFragmentManager2);
            return;
        }
        if (Intrinsics.m151739e(effect, YandexAcquireEnrollment.Effect.ShowFAQ.INSTANCE)) {
            ConstraintLayout constraintLayout2 = getBinding().parent;
            Intrinsics.m151743i(constraintLayout2, "binding.parent");
            CoreFragmentExtensions.openLinkInBrowser(this, constraintLayout2, this.config.getSupportHelpUrl());
        } else if (Intrinsics.m151739e(effect, YandexAcquireEnrollment.Effect.CallPhone.INSTANCE)) {
            CoreFragmentExtensions.callPhone(this, this.config.getSupportPhone());
        } else if (Intrinsics.m151739e(effect, YandexAcquireEnrollment.Effect.SendEmail.INSTANCE)) {
            CoreFragmentExtensions.sendEmail$default(this, this.config.getSupportEmail(), null, null, 6, null);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void showState(YandexAcquireEnrollment.State state) {
        PrimaryButtonView primaryButtonView;
        boolean z2;
        if (Intrinsics.m151739e(state, YandexAcquireEnrollment.State.Content.INSTANCE)) {
            primaryButtonView = getBinding().actionButton;
            z2 = false;
        } else {
            if (!Intrinsics.m151739e(state, YandexAcquireEnrollment.State.Progress.INSTANCE)) {
                return;
            }
            primaryButtonView = getBinding().actionButton;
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

    @Override // ru.yoomoney.sdk.gui.widgetV2.dialog.YmBottomSheetDialog.DialogListener
    public void handleDialogClose() {
        YmBottomSheetDialog.DialogListener.DefaultImpls.m166612a(this);
    }

    @Override // ru.yoomoney.sdk.gui.widgetV2.dialog.YmBottomSheetDialog.DialogListener
    public void itemClick(@NotNull Object itemId) {
        RuntimeViewModel<YandexAcquireEnrollment.State, YandexAcquireEnrollment.Action, YandexAcquireEnrollment.Effect> viewModel;
        Object obj;
        Intrinsics.m151744j(itemId, "itemId");
        int iIntValue = ((Integer) itemId).intValue();
        if (iIntValue == 0) {
            viewModel = getViewModel();
            obj = YandexAcquireEnrollment.Action.OpenEmail.INSTANCE;
        } else {
            if (iIntValue != 1) {
                return;
            }
            viewModel = getViewModel();
            obj = YandexAcquireEnrollment.Action.OpenPhone.INSTANCE;
        }
        viewModel.m167267j(obj);
    }

    @Override // androidx.fragment.app.Fragment
    @NotNull
    public View onCreateView(@NotNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        Intrinsics.m151744j(inflater, "inflater");
        this._binding = AuthYandexAcquireNotRegisteredBinding.inflate(inflater, container, false);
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
        setupViews();
        RuntimeViewModel<YandexAcquireEnrollment.State, YandexAcquireEnrollment.Action, YandexAcquireEnrollment.Effect> viewModel = getViewModel();
        LifecycleOwner viewLifecycleOwner = getViewLifecycleOwner();
        Intrinsics.m151743i(viewLifecycleOwner, "viewLifecycleOwner");
        CodeKt.m167214j(viewModel, viewLifecycleOwner, new C26881b(this), new C26882c(this), new C26883d());
    }
}
