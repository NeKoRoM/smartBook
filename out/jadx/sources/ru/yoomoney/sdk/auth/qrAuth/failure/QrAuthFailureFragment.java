package ru.yoomoney.sdk.auth.qrAuth.failure;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.view.View;
import android.widget.ImageView;
import androidx.appcompat.content.res.AppCompatResources;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentViewModelLazyKt;
import androidx.p504lifecycle.HasDefaultViewModelProviderFactory;
import androidx.p504lifecycle.LifecycleOwner;
import androidx.p504lifecycle.ViewModelProvider;
import androidx.p504lifecycle.ViewModelStore;
import androidx.p504lifecycle.ViewModelStoreOwner;
import androidx.p504lifecycle.viewmodel.CreationExtras;
import androidx.view.OnBackPressedCallback;
import androidx.view.OnBackPressedDispatcher;
import androidx.view.OnBackPressedDispatcherKt;
import com.mbridge.msdk.MBridgeConstans;
import com.mbridge.msdk.foundation.entity.CampaignEx;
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
import ru.yoomoney.sdk.auth.YooMoneyAuth;
import ru.yoomoney.sdk.auth.about.C26121a;
import ru.yoomoney.sdk.auth.api.model.Failure;
import ru.yoomoney.sdk.auth.api.model.RulesViolationFailure;
import ru.yoomoney.sdk.auth.p464ui.ColorScheme;
import ru.yoomoney.sdk.auth.p464ui.EmptyStateLargeView;
import ru.yoomoney.sdk.auth.utils.CoreFragmentExtensions;
import ru.yoomoney.sdk.gui.utils.extensions.DrawableExtensions;
import ru.yoomoney.sdk.march.CodeKt;
import ru.yoomoney.sdk.march.RuntimeViewModel;

/* JADX INFO: loaded from: classes10.dex */
@Metadata(m150670d1 = {"\u0000`\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\b\u0000\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\u0012\u0010#\u001a\u00020$2\b\u0010\u0010\u001a\u0004\u0018\u00010\u0011H\u0002J\u0012\u0010%\u001a\u00020$2\b\u0010\u0010\u001a\u0004\u0018\u00010\u0011H\u0002J\u0012\u0010&\u001a\u00020'2\b\u0010(\u001a\u0004\u0018\u00010)H\u0016J\u001a\u0010*\u001a\u00020'2\u0006\u0010+\u001a\u00020\u00162\b\u0010(\u001a\u0004\u0018\u00010)H\u0016J\b\u0010,\u001a\u00020'H\u0002J\u0012\u0010-\u001a\u00020'2\b\u0010\u0010\u001a\u0004\u0018\u00010\u0011H\u0002J\u0010\u0010.\u001a\u00020'2\u0006\u0010/\u001a\u00020\u001eH\u0002J\u0010\u00100\u001a\u00020'2\u0006\u00101\u001a\u00020\u001cH\u0002R\u001b\u0010\u0005\u001a\u00020\u00068BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\t\u0010\n\u001a\u0004\b\u0007\u0010\bR\u001b\u0010\u000b\u001a\u00020\f8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u000f\u0010\n\u001a\u0004\b\r\u0010\u000eR\u001d\u0010\u0010\u001a\u0004\u0018\u00010\u00118BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0014\u0010\n\u001a\u0004\b\u0012\u0010\u0013R\u001b\u0010\u0015\u001a\u00020\u00168BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0019\u0010\n\u001a\u0004\b\u0017\u0010\u0018R1\u0010\u001a\u001a\u0018\u0012\u0004\u0012\u00020\u001c\u0012\u0004\u0012\u00020\u001d\u0012\u0004\u0012\u00020\u001e0\u001bj\u0002`\u001f8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\"\u0010\n\u001a\u0004\b \u0010!R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u00062"}, m150671d2 = {"Lru/yoomoney/sdk/auth/qrAuth/failure/QrAuthFailureFragment;", "Landroidx/fragment/app/Fragment;", "viewModelFactory", "Landroidx/lifecycle/ViewModelProvider$Factory;", "(Landroidx/lifecycle/ViewModelProvider$Factory;)V", CampaignEx.JSON_NATIVE_VIDEO_CLOSE, "Landroid/widget/ImageView;", "getClose", "()Landroid/widget/ImageView;", "close$delegate", "Lkotlin/Lazy;", "errorContainer", "Lru/yoomoney/sdk/auth/ui/EmptyStateLargeView;", "getErrorContainer", "()Lru/yoomoney/sdk/auth/ui/EmptyStateLargeView;", "errorContainer$delegate", YooMoneyAuth.KEY_FAILURE, "Lru/yoomoney/sdk/auth/api/model/Failure;", "getFailure", "()Lru/yoomoney/sdk/auth/api/model/Failure;", "failure$delegate", "parent", "Landroid/view/View;", "getParent", "()Landroid/view/View;", "parent$delegate", "viewModel", "Lru/yoomoney/sdk/march/RuntimeViewModel;", "Lru/yoomoney/sdk/auth/qrAuth/failure/QrAuthFailureContract$State;", "Lru/yoomoney/sdk/auth/qrAuth/failure/QrAuthFailureContract$Action;", "Lru/yoomoney/sdk/auth/qrAuth/failure/QrAuthFailureContract$Effect;", "Lru/yoomoney/sdk/auth/qrAuth/failure/QrAuthViewModel;", "getViewModel", "()Lru/yoomoney/sdk/march/RuntimeViewModel;", "viewModel$delegate", "mapFailureSubtitle", "", "mapFailureTitle", "onCreate", "", "savedInstanceState", "Landroid/os/Bundle;", "onViewCreated", MBridgeConstans.DYNAMIC_VIEW_KEY_VIEW, "setUpClose", "setUpError", "showEffect", "effect", "showState", "state", "auth_release"}, m150672k = 1, m150673mv = {1, 7, 1}, m150675xi = 48)
public final class QrAuthFailureFragment extends Fragment {

    /* JADX INFO: renamed from: close$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy close;

    /* JADX INFO: renamed from: errorContainer$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy errorContainer;

    /* JADX INFO: renamed from: failure$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy failure;

    /* JADX INFO: renamed from: parent$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy parent;

    /* JADX INFO: renamed from: viewModel$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy viewModel;

    @NotNull
    private final ViewModelProvider.Factory viewModelFactory;

    /* JADX INFO: renamed from: ru.yoomoney.sdk.auth.qrAuth.failure.QrAuthFailureFragment$a */
    /* JADX INFO: loaded from: classes4.dex */
    public static final class C26756a extends Lambda implements Function0<ImageView> {
        public C26756a() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            View viewFindViewById = QrAuthFailureFragment.this.requireView().findViewById(C26106R.id.close);
            Intrinsics.m151742h(viewFindViewById, "null cannot be cast to non-null type android.widget.ImageView");
            return (ImageView) viewFindViewById;
        }
    }

    /* JADX INFO: renamed from: ru.yoomoney.sdk.auth.qrAuth.failure.QrAuthFailureFragment$b */
    /* JADX INFO: loaded from: classes7.dex */
    public static final class C26757b extends Lambda implements Function0<EmptyStateLargeView> {
        public C26757b() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            View viewFindViewById = QrAuthFailureFragment.this.requireView().findViewById(C26106R.id.error_container);
            Intrinsics.m151742h(viewFindViewById, "null cannot be cast to non-null type ru.yoomoney.sdk.auth.ui.EmptyStateLargeView");
            return (EmptyStateLargeView) viewFindViewById;
        }
    }

    /* JADX INFO: renamed from: ru.yoomoney.sdk.auth.qrAuth.failure.QrAuthFailureFragment$c */
    /* JADX INFO: loaded from: classes8.dex */
    public static final class C26758c extends Lambda implements Function0<Failure> {
        public C26758c() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            Bundle arguments = QrAuthFailureFragment.this.getArguments();
            if (arguments != null) {
                return QrAuthFailureFragmentArgs.fromBundle(arguments).getFailure();
            }
            throw new IllegalArgumentException("Required value was null.");
        }
    }

    /* JADX INFO: renamed from: ru.yoomoney.sdk.auth.qrAuth.failure.QrAuthFailureFragment$d */
    /* JADX INFO: loaded from: classes9.dex */
    public static final class C26759d extends Lambda implements Function1<OnBackPressedCallback, Unit> {
        public C26759d() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Object obj) {
            OnBackPressedCallback addCallback = (OnBackPressedCallback) obj;
            Intrinsics.m151744j(addCallback, "$this$addCallback");
            QrAuthFailureFragment.this.getViewModel().m167267j(QrAuthFailureContract.Action.Close.INSTANCE);
            return Unit.f175455a;
        }
    }

    /* JADX INFO: renamed from: ru.yoomoney.sdk.auth.qrAuth.failure.QrAuthFailureFragment$e */
    /* JADX INFO: loaded from: classes14.dex */
    public /* synthetic */ class C26760e extends FunctionReferenceImpl implements Function1<QrAuthFailureContract.State, Unit> {
        public C26760e(Object obj) {
            super(1, obj, QrAuthFailureFragment.class, "showState", "showState(Lru/yoomoney/sdk/auth/qrAuth/failure/QrAuthFailureContract$State;)V", 0);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Object obj) {
            QrAuthFailureContract.State p2 = (QrAuthFailureContract.State) obj;
            Intrinsics.m151744j(p2, "p0");
            ((QrAuthFailureFragment) this.receiver).showState(p2);
            return Unit.f175455a;
        }
    }

    /* JADX INFO: renamed from: ru.yoomoney.sdk.auth.qrAuth.failure.QrAuthFailureFragment$f */
    public /* synthetic */ class C26761f extends FunctionReferenceImpl implements Function1<QrAuthFailureContract.Effect, Unit> {
        public C26761f(Object obj) {
            super(1, obj, QrAuthFailureFragment.class, "showEffect", "showEffect(Lru/yoomoney/sdk/auth/qrAuth/failure/QrAuthFailureContract$Effect;)V", 0);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Object obj) {
            QrAuthFailureContract.Effect p2 = (QrAuthFailureContract.Effect) obj;
            Intrinsics.m151744j(p2, "p0");
            ((QrAuthFailureFragment) this.receiver).showEffect(p2);
            return Unit.f175455a;
        }
    }

    /* JADX INFO: renamed from: ru.yoomoney.sdk.auth.qrAuth.failure.QrAuthFailureFragment$g */
    /* JADX INFO: loaded from: classes13.dex */
    public static final class C26762g extends Lambda implements Function1<Throwable, Unit> {
        public C26762g() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Object obj) {
            Throwable it = (Throwable) obj;
            Intrinsics.m151744j(it, "it");
            View parent = QrAuthFailureFragment.this.getParent();
            String string = QrAuthFailureFragment.this.getString(C26106R.string.auth_default_error);
            Intrinsics.m151743i(string, "getString(R.string.auth_default_error)");
            CoreFragmentExtensions.noticeError(parent, string);
            return Unit.f175455a;
        }
    }

    /* JADX INFO: renamed from: ru.yoomoney.sdk.auth.qrAuth.failure.QrAuthFailureFragment$h */
    /* JADX INFO: loaded from: classes4.dex */
    public static final class C26763h extends Lambda implements Function0<View> {
        public C26763h() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            View viewFindViewById = QrAuthFailureFragment.this.requireView().findViewById(C26106R.id.parent);
            Intrinsics.m151742h(viewFindViewById, "null cannot be cast to non-null type android.view.View");
            return viewFindViewById;
        }
    }

    /* JADX INFO: renamed from: ru.yoomoney.sdk.auth.qrAuth.failure.QrAuthFailureFragment$i */
    /* JADX INFO: loaded from: classes11.dex */
    public static final class C26764i extends Lambda implements Function0<Unit> {
        public C26764i() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            QrAuthFailureFragment.this.getViewModel().m167267j(QrAuthFailureContract.Action.RetryScan.INSTANCE);
            return Unit.f175455a;
        }
    }

    /* JADX INFO: renamed from: ru.yoomoney.sdk.auth.qrAuth.failure.QrAuthFailureFragment$j */
    /* JADX INFO: loaded from: classes7.dex */
    public static final class C26765j extends Lambda implements Function0<ViewModelProvider.Factory> {
        public C26765j() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return QrAuthFailureFragment.this.viewModelFactory;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public QrAuthFailureFragment(@NotNull ViewModelProvider.Factory viewModelFactory) {
        super(C26106R.layout.auth_qr_failure);
        Intrinsics.m151744j(viewModelFactory, "viewModelFactory");
        this.viewModelFactory = viewModelFactory;
        C26765j c26765j = new C26765j();
        final Function0<Fragment> function0 = new Function0<Fragment>() { // from class: ru.yoomoney.sdk.auth.qrAuth.failure.QrAuthFailureFragment$special$$inlined$viewModels$default$1
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            @NotNull
            public final Fragment invoke() {
                return this;
            }
        };
        final Lazy lazyA = LazyKt.m150665a(LazyThreadSafetyMode.NONE, new Function0<ViewModelStoreOwner>() { // from class: ru.yoomoney.sdk.auth.qrAuth.failure.QrAuthFailureFragment$special$$inlined$viewModels$default$2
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
        this.viewModel = FragmentViewModelLazyKt.m31182c(this, Reflection.m151767b(RuntimeViewModel.class), new Function0<ViewModelStore>() { // from class: ru.yoomoney.sdk.auth.qrAuth.failure.QrAuthFailureFragment$special$$inlined$viewModels$default$3
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            @NotNull
            public final ViewModelStore invoke() {
                return C26121a.m166004a(lazyA, "owner.viewModelStore");
            }
        }, new Function0<CreationExtras>() { // from class: ru.yoomoney.sdk.auth.qrAuth.failure.QrAuthFailureFragment$special$$inlined$viewModels$default$4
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
        }, c26765j);
        this.failure = LazyKt.m150666b(new C26758c());
        this.parent = LazyKt.m150666b(new C26763h());
        this.errorContainer = LazyKt.m150666b(new C26757b());
        this.close = LazyKt.m150666b(new C26756a());
    }

    private final ImageView getClose() {
        return (ImageView) this.close.getValue();
    }

    private final EmptyStateLargeView getErrorContainer() {
        return (EmptyStateLargeView) this.errorContainer.getValue();
    }

    private final Failure getFailure() {
        return (Failure) this.failure.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final View getParent() {
        return (View) this.parent.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final RuntimeViewModel<QrAuthFailureContract.State, QrAuthFailureContract.Action, QrAuthFailureContract.Effect> getViewModel() {
        return (RuntimeViewModel) this.viewModel.getValue();
    }

    private final String mapFailureSubtitle(Failure failure) {
        String string;
        String str;
        if (failure == null || (failure instanceof RulesViolationFailure)) {
            string = getString(C26106R.string.auth_qr_failure_subtitle_refresh);
            str = "getString(R.string.auth_…failure_subtitle_refresh)";
        } else {
            string = getString(C26106R.string.auth_qr_failure_subtitle_fail);
            str = "getString(R.string.auth_qr_failure_subtitle_fail)";
        }
        Intrinsics.m151743i(string, str);
        return string;
    }

    private final String mapFailureTitle(Failure failure) {
        String string;
        String str;
        if (failure == null) {
            string = getString(C26106R.string.auth_qr_failure_title_canceled);
            str = "getString(R.string.auth_qr_failure_title_canceled)";
        } else if (failure instanceof RulesViolationFailure) {
            string = getString(C26106R.string.auth_qr_failure_title_time_out);
            str = "getString(R.string.auth_qr_failure_title_time_out)";
        } else {
            string = getString(C26106R.string.auth_qr_failure_title_fail);
            str = "getString(R.string.auth_qr_failure_title_fail)";
        }
        Intrinsics.m151743i(string, str);
        return string;
    }

    private final void setUpClose() {
        Context contextRequireContext = requireContext();
        Intrinsics.m151743i(contextRequireContext, "requireContext()");
        ImageView close = getClose();
        Drawable drawableM875b = AppCompatResources.m875b(contextRequireContext, C26106R.drawable.ic_close);
        close.setImageDrawable(drawableM875b != null ? DrawableExtensions.m166259a(drawableM875b, ColorScheme.INSTANCE.getAccentColor(contextRequireContext)) : null);
        getClose().setOnClickListener(new View.OnClickListener() { // from class: ru.yoomoney.sdk.auth.qrAuth.failure.a
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                QrAuthFailureFragment.m168819setUpClose$lambda2(this.f189480b, view);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: setUpClose$lambda-2, reason: not valid java name */
    public static final void m168819setUpClose$lambda2(QrAuthFailureFragment this$0, View view) {
        Intrinsics.m151744j(this$0, "this$0");
        this$0.getViewModel().m167267j(QrAuthFailureContract.Action.Close.INSTANCE);
    }

    private final void setUpError(Failure failure) {
        EmptyStateLargeView errorContainer = getErrorContainer();
        errorContainer.setTitle(mapFailureTitle(failure));
        errorContainer.setSubtitle(mapFailureSubtitle(failure));
        errorContainer.setActionListener(new C26764i());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void showEffect(QrAuthFailureContract.Effect effect) {
        FragmentActivity fragmentActivityRequireActivity;
        int i3;
        if (Intrinsics.m151739e(effect, QrAuthFailureContract.Effect.CloseScreen.INSTANCE)) {
            fragmentActivityRequireActivity = requireActivity();
            i3 = 0;
        } else {
            if (!Intrinsics.m151739e(effect, QrAuthFailureContract.Effect.ShowScanScreen.INSTANCE)) {
                return;
            }
            fragmentActivityRequireActivity = requireActivity();
            i3 = 200;
        }
        fragmentActivityRequireActivity.setResult(i3);
        fragmentActivityRequireActivity.finish();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void showState(QrAuthFailureContract.State state) {
        if (state instanceof QrAuthFailureContract.State.Content) {
            setUpError(getFailure());
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        OnBackPressedDispatcher onBackPressedDispatcher = requireActivity().getOnBackPressedDispatcher();
        Intrinsics.m151743i(onBackPressedDispatcher, "requireActivity().onBackPressedDispatcher");
        OnBackPressedDispatcherKt.m331b(onBackPressedDispatcher, this, false, new C26759d(), 2, null);
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(@NotNull View view, @Nullable Bundle savedInstanceState) {
        Intrinsics.m151744j(view, "view");
        super.onViewCreated(view, savedInstanceState);
        setUpClose();
        RuntimeViewModel<QrAuthFailureContract.State, QrAuthFailureContract.Action, QrAuthFailureContract.Effect> viewModel = getViewModel();
        LifecycleOwner viewLifecycleOwner = getViewLifecycleOwner();
        Intrinsics.m151743i(viewLifecycleOwner, "viewLifecycleOwner");
        CodeKt.m167214j(viewModel, viewLifecycleOwner, new C26760e(this), new C26761f(this), new C26762g());
    }
}
