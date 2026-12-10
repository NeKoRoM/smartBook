package ru.yoomoney.sdk.auth.qrAuth.success;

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
import ru.yoomoney.sdk.auth.Config;
import ru.yoomoney.sdk.auth.QrAuthConfig;
import ru.yoomoney.sdk.auth.about.C26121a;
import ru.yoomoney.sdk.auth.p464ui.ColorScheme;
import ru.yoomoney.sdk.auth.p464ui.EmptyStateLargeView;
import ru.yoomoney.sdk.auth.utils.CoreFragmentExtensions;
import ru.yoomoney.sdk.gui.utils.extensions.DrawableExtensions;
import ru.yoomoney.sdk.march.CodeKt;
import ru.yoomoney.sdk.march.RuntimeViewModel;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(m150670d1 = {"\u0000X\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\b\u0000\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\u0012\u0010&\u001a\u00020'2\b\u0010(\u001a\u0004\u0018\u00010)H\u0016J\u001a\u0010*\u001a\u00020'2\u0006\u0010+\u001a\u00020\u00162\b\u0010(\u001a\u0004\u0018\u00010)H\u0016J\b\u0010,\u001a\u00020'H\u0002J\u0010\u0010-\u001a\u00020'2\u0006\u0010.\u001a\u00020!H\u0002J\u0010\u0010/\u001a\u00020'2\u0006\u00100\u001a\u00020\u001fH\u0002R\u001b\u0010\u0005\u001a\u00020\u00068BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\t\u0010\n\u001a\u0004\b\u0007\u0010\bR\u001b\u0010\u000b\u001a\u00020\f8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u000f\u0010\n\u001a\u0004\b\r\u0010\u000eR\u001b\u0010\u0010\u001a\u00020\u00118BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0014\u0010\n\u001a\u0004\b\u0012\u0010\u0013R\u001b\u0010\u0015\u001a\u00020\u00168BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0019\u0010\n\u001a\u0004\b\u0017\u0010\u0018R\u001b\u0010\u001a\u001a\u00020\u00168BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u001c\u0010\n\u001a\u0004\b\u001b\u0010\u0018R1\u0010\u001d\u001a\u0018\u0012\u0004\u0012\u00020\u001f\u0012\u0004\u0012\u00020 \u0012\u0004\u0012\u00020!0\u001ej\u0002`\"8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b%\u0010\n\u001a\u0004\b#\u0010$R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u00061"}, m150671d2 = {"Lru/yoomoney/sdk/auth/qrAuth/success/QrAuthSuccessFragment;", "Landroidx/fragment/app/Fragment;", "viewModelFactory", "Landroidx/lifecycle/ViewModelProvider$Factory;", "(Landroidx/lifecycle/ViewModelProvider$Factory;)V", CampaignEx.JSON_NATIVE_VIDEO_CLOSE, "Landroid/widget/ImageView;", "getClose", "()Landroid/widget/ImageView;", "close$delegate", "Lkotlin/Lazy;", "config", "Lru/yoomoney/sdk/auth/Config;", "getConfig", "()Lru/yoomoney/sdk/auth/Config;", "config$delegate", "content", "Lru/yoomoney/sdk/auth/ui/EmptyStateLargeView;", "getContent", "()Lru/yoomoney/sdk/auth/ui/EmptyStateLargeView;", "content$delegate", "parent", "Landroid/view/View;", "getParent", "()Landroid/view/View;", "parent$delegate", "primaryButton", "getPrimaryButton", "primaryButton$delegate", "viewModel", "Lru/yoomoney/sdk/march/RuntimeViewModel;", "Lru/yoomoney/sdk/auth/qrAuth/success/QrAuthSuccessContract$State;", "Lru/yoomoney/sdk/auth/qrAuth/success/QrAuthSuccessContract$Action;", "Lru/yoomoney/sdk/auth/qrAuth/success/QrAuthSuccessContract$Effect;", "Lru/yoomoney/sdk/auth/qrAuth/success/QrAuthViewModel;", "getViewModel", "()Lru/yoomoney/sdk/march/RuntimeViewModel;", "viewModel$delegate", "onCreate", "", "savedInstanceState", "Landroid/os/Bundle;", "onViewCreated", MBridgeConstans.DYNAMIC_VIEW_KEY_VIEW, "setUpClose", "showEffect", "effect", "showState", "state", "auth_release"}, m150672k = 1, m150673mv = {1, 7, 1}, m150675xi = 48)
public final class QrAuthSuccessFragment extends Fragment {

    /* JADX INFO: renamed from: close$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy close;

    /* JADX INFO: renamed from: config$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy config;

    /* JADX INFO: renamed from: content$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy content;

    /* JADX INFO: renamed from: parent$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy parent;

    /* JADX INFO: renamed from: primaryButton$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy primaryButton;

    /* JADX INFO: renamed from: viewModel$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy viewModel;

    @NotNull
    private final ViewModelProvider.Factory viewModelFactory;

    /* JADX INFO: renamed from: ru.yoomoney.sdk.auth.qrAuth.success.QrAuthSuccessFragment$a */
    /* JADX INFO: loaded from: classes4.dex */
    public static final class C26798a extends Lambda implements Function0<ImageView> {
        public C26798a() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            View viewFindViewById = QrAuthSuccessFragment.this.requireView().findViewById(C26106R.id.close);
            Intrinsics.m151742h(viewFindViewById, "null cannot be cast to non-null type android.widget.ImageView");
            return (ImageView) viewFindViewById;
        }
    }

    /* JADX INFO: renamed from: ru.yoomoney.sdk.auth.qrAuth.success.QrAuthSuccessFragment$b */
    /* JADX INFO: loaded from: classes9.dex */
    public static final class C26799b extends Lambda implements Function0<Config> {
        public C26799b() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return QrAuthSuccessFragmentArgs.fromBundle(QrAuthSuccessFragment.this.requireArguments()).getConfig();
        }
    }

    /* JADX INFO: renamed from: ru.yoomoney.sdk.auth.qrAuth.success.QrAuthSuccessFragment$c */
    /* JADX INFO: loaded from: classes13.dex */
    public static final class C26800c extends Lambda implements Function0<EmptyStateLargeView> {
        public C26800c() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            View viewFindViewById = QrAuthSuccessFragment.this.requireView().findViewById(C26106R.id.content);
            Intrinsics.m151742h(viewFindViewById, "null cannot be cast to non-null type ru.yoomoney.sdk.auth.ui.EmptyStateLargeView");
            return (EmptyStateLargeView) viewFindViewById;
        }
    }

    /* JADX INFO: renamed from: ru.yoomoney.sdk.auth.qrAuth.success.QrAuthSuccessFragment$d */
    /* JADX INFO: loaded from: classes6.dex */
    public static final class C26801d extends Lambda implements Function1<OnBackPressedCallback, Unit> {
        public C26801d() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Object obj) {
            OnBackPressedCallback addCallback = (OnBackPressedCallback) obj;
            Intrinsics.m151744j(addCallback, "$this$addCallback");
            QrAuthSuccessFragment.this.getViewModel().m167267j(QrAuthSuccessContract.Action.Close.INSTANCE);
            return Unit.f175455a;
        }
    }

    /* JADX INFO: renamed from: ru.yoomoney.sdk.auth.qrAuth.success.QrAuthSuccessFragment$e */
    /* JADX INFO: loaded from: classes7.dex */
    public /* synthetic */ class C26802e extends FunctionReferenceImpl implements Function1<QrAuthSuccessContract.State, Unit> {
        public C26802e(Object obj) {
            super(1, obj, QrAuthSuccessFragment.class, "showState", "showState(Lru/yoomoney/sdk/auth/qrAuth/success/QrAuthSuccessContract$State;)V", 0);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Object obj) {
            QrAuthSuccessContract.State p2 = (QrAuthSuccessContract.State) obj;
            Intrinsics.m151744j(p2, "p0");
            ((QrAuthSuccessFragment) this.receiver).showState(p2);
            return Unit.f175455a;
        }
    }

    /* JADX INFO: renamed from: ru.yoomoney.sdk.auth.qrAuth.success.QrAuthSuccessFragment$f */
    /* JADX INFO: loaded from: classes14.dex */
    public /* synthetic */ class C26803f extends FunctionReferenceImpl implements Function1<QrAuthSuccessContract.Effect, Unit> {
        public C26803f(Object obj) {
            super(1, obj, QrAuthSuccessFragment.class, "showEffect", "showEffect(Lru/yoomoney/sdk/auth/qrAuth/success/QrAuthSuccessContract$Effect;)V", 0);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Object obj) {
            QrAuthSuccessContract.Effect p2 = (QrAuthSuccessContract.Effect) obj;
            Intrinsics.m151744j(p2, "p0");
            ((QrAuthSuccessFragment) this.receiver).showEffect(p2);
            return Unit.f175455a;
        }
    }

    /* JADX INFO: renamed from: ru.yoomoney.sdk.auth.qrAuth.success.QrAuthSuccessFragment$g */
    public static final class C26804g extends Lambda implements Function1<Throwable, Unit> {
        public C26804g() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Object obj) {
            Throwable it = (Throwable) obj;
            Intrinsics.m151744j(it, "it");
            View parent = QrAuthSuccessFragment.this.getParent();
            String string = QrAuthSuccessFragment.this.getString(C26106R.string.auth_default_error);
            Intrinsics.m151743i(string, "getString(R.string.auth_default_error)");
            CoreFragmentExtensions.noticeError(parent, string);
            return Unit.f175455a;
        }
    }

    /* JADX INFO: renamed from: ru.yoomoney.sdk.auth.qrAuth.success.QrAuthSuccessFragment$h */
    /* JADX INFO: loaded from: classes4.dex */
    public static final class C26805h extends Lambda implements Function0<View> {
        public C26805h() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            View viewFindViewById = QrAuthSuccessFragment.this.requireView().findViewById(C26106R.id.parent);
            Intrinsics.m151742h(viewFindViewById, "null cannot be cast to non-null type android.view.View");
            return viewFindViewById;
        }
    }

    /* JADX INFO: renamed from: ru.yoomoney.sdk.auth.qrAuth.success.QrAuthSuccessFragment$i */
    /* JADX INFO: loaded from: classes8.dex */
    public static final class C26806i extends Lambda implements Function0<View> {
        public C26806i() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            View viewFindViewById = QrAuthSuccessFragment.this.requireView().findViewById(C26106R.id.primaryAction);
            Intrinsics.m151742h(viewFindViewById, "null cannot be cast to non-null type android.view.View");
            return viewFindViewById;
        }
    }

    /* JADX INFO: renamed from: ru.yoomoney.sdk.auth.qrAuth.success.QrAuthSuccessFragment$j */
    /* JADX INFO: loaded from: classes13.dex */
    public static final class C26807j extends Lambda implements Function0<ViewModelProvider.Factory> {
        public C26807j() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return QrAuthSuccessFragment.this.viewModelFactory;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public QrAuthSuccessFragment(@NotNull ViewModelProvider.Factory viewModelFactory) {
        super(C26106R.layout.auth_qr_success);
        Intrinsics.m151744j(viewModelFactory, "viewModelFactory");
        this.viewModelFactory = viewModelFactory;
        C26807j c26807j = new C26807j();
        final Function0<Fragment> function0 = new Function0<Fragment>() { // from class: ru.yoomoney.sdk.auth.qrAuth.success.QrAuthSuccessFragment$special$$inlined$viewModels$default$1
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            @NotNull
            public final Fragment invoke() {
                return this;
            }
        };
        final Lazy lazyA = LazyKt.m150665a(LazyThreadSafetyMode.NONE, new Function0<ViewModelStoreOwner>() { // from class: ru.yoomoney.sdk.auth.qrAuth.success.QrAuthSuccessFragment$special$$inlined$viewModels$default$2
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
        this.viewModel = FragmentViewModelLazyKt.m31182c(this, Reflection.m151767b(RuntimeViewModel.class), new Function0<ViewModelStore>() { // from class: ru.yoomoney.sdk.auth.qrAuth.success.QrAuthSuccessFragment$special$$inlined$viewModels$default$3
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            @NotNull
            public final ViewModelStore invoke() {
                return C26121a.m166004a(lazyA, "owner.viewModelStore");
            }
        }, new Function0<CreationExtras>() { // from class: ru.yoomoney.sdk.auth.qrAuth.success.QrAuthSuccessFragment$special$$inlined$viewModels$default$4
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
        }, c26807j);
        this.config = LazyKt.m150666b(new C26799b());
        this.parent = LazyKt.m150666b(new C26805h());
        this.primaryButton = LazyKt.m150666b(new C26806i());
        this.content = LazyKt.m150666b(new C26800c());
        this.close = LazyKt.m150666b(new C26798a());
    }

    private final ImageView getClose() {
        return (ImageView) this.close.getValue();
    }

    private final Config getConfig() {
        return (Config) this.config.getValue();
    }

    private final EmptyStateLargeView getContent() {
        return (EmptyStateLargeView) this.content.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final View getParent() {
        return (View) this.parent.getValue();
    }

    private final View getPrimaryButton() {
        return (View) this.primaryButton.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final RuntimeViewModel<QrAuthSuccessContract.State, QrAuthSuccessContract.Action, QrAuthSuccessContract.Effect> getViewModel() {
        return (RuntimeViewModel) this.viewModel.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: onViewCreated$lambda-0, reason: not valid java name */
    public static final void m168823onViewCreated$lambda0(QrAuthSuccessFragment this$0, View view) {
        Intrinsics.m151744j(this$0, "this$0");
        this$0.getViewModel().m167267j(QrAuthSuccessContract.Action.Close.INSTANCE);
    }

    private final void setUpClose() {
        Context contextRequireContext = requireContext();
        Intrinsics.m151743i(contextRequireContext, "requireContext()");
        ImageView close = getClose();
        Drawable drawableM875b = AppCompatResources.m875b(contextRequireContext, C26106R.drawable.ic_close);
        close.setImageDrawable(drawableM875b != null ? DrawableExtensions.m166259a(drawableM875b, ColorScheme.INSTANCE.getAccentColor(contextRequireContext)) : null);
        getClose().setOnClickListener(new View.OnClickListener() { // from class: ru.yoomoney.sdk.auth.qrAuth.success.b
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                QrAuthSuccessFragment.m168824setUpClose$lambda1(this.f189521b, view);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: setUpClose$lambda-1, reason: not valid java name */
    public static final void m168824setUpClose$lambda1(QrAuthSuccessFragment this$0, View view) {
        Intrinsics.m151744j(this$0, "this$0");
        this$0.getViewModel().m167267j(QrAuthSuccessContract.Action.Close.INSTANCE);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void showEffect(QrAuthSuccessContract.Effect effect) {
        if (Intrinsics.m151739e(effect, QrAuthSuccessContract.Effect.CloseScreen.INSTANCE)) {
            FragmentActivity fragmentActivityRequireActivity = requireActivity();
            fragmentActivityRequireActivity.setResult(-1);
            fragmentActivityRequireActivity.finish();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void showState(QrAuthSuccessContract.State state) {
    }

    @Override // androidx.fragment.app.Fragment
    public void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        OnBackPressedDispatcher onBackPressedDispatcher = requireActivity().getOnBackPressedDispatcher();
        Intrinsics.m151743i(onBackPressedDispatcher, "requireActivity().onBackPressedDispatcher");
        OnBackPressedDispatcherKt.m331b(onBackPressedDispatcher, this, false, new C26801d(), 2, null);
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(@NotNull View view, @Nullable Bundle savedInstanceState) {
        String string;
        Intrinsics.m151744j(view, "view");
        super.onViewCreated(view, savedInstanceState);
        EmptyStateLargeView content = getContent();
        QrAuthConfig qrAuthConfig = getConfig().getQrAuthConfig();
        if (qrAuthConfig == null || (string = qrAuthConfig.getAuthQrSuccessSubtitle()) == null) {
            string = getString(C26106R.string.auth_qr_success_subtitle);
        }
        content.setSubtitle(string);
        setUpClose();
        getPrimaryButton().setOnClickListener(new View.OnClickListener() { // from class: ru.yoomoney.sdk.auth.qrAuth.success.a
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                QrAuthSuccessFragment.m168823onViewCreated$lambda0(this.f189520b, view2);
            }
        });
        RuntimeViewModel<QrAuthSuccessContract.State, QrAuthSuccessContract.Action, QrAuthSuccessContract.Effect> viewModel = getViewModel();
        LifecycleOwner viewLifecycleOwner = getViewLifecycleOwner();
        Intrinsics.m151743i(viewLifecycleOwner, "viewLifecycleOwner");
        CodeKt.m167214j(viewModel, viewLifecycleOwner, new C26802e(this), new C26803f(this), new C26804g());
    }
}
