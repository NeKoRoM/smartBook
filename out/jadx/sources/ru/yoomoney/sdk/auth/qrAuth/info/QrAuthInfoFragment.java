package ru.yoomoney.sdk.auth.qrAuth.info;

import android.annotation.SuppressLint;
import android.content.Context;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.appcompat.content.res.AppCompatResources;
import androidx.core.os.BundleKt;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentViewModelLazyKt;
import androidx.p504lifecycle.HasDefaultViewModelProviderFactory;
import androidx.p504lifecycle.LifecycleOwner;
import androidx.p504lifecycle.ViewModelProvider;
import androidx.p504lifecycle.ViewModelStore;
import androidx.p504lifecycle.ViewModelStoreOwner;
import androidx.p504lifecycle.viewmodel.CreationExtras;
import androidx.p507navigation.fragment.FragmentKt;
import androidx.view.OnBackPressedCallback;
import androidx.view.OnBackPressedDispatcher;
import androidx.view.OnBackPressedDispatcherKt;
import androidx.work.Data;
import androidx.work.OneTimeWorkRequest;
import androidx.work.WorkManager;
import androidx.work.WorkRequest;
import com.mbridge.msdk.MBridgeConstans;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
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
import ru.yoomoney.sdk.auth.YooMoneyAuth;
import ru.yoomoney.sdk.auth.about.C26121a;
import ru.yoomoney.sdk.auth.api.ApiClientKt;
import ru.yoomoney.sdk.auth.p464ui.ColorScheme;
import ru.yoomoney.sdk.auth.p464ui.EmptyStateLargeView;
import ru.yoomoney.sdk.auth.qrAuth.QrAuthDeclineWorker;
import ru.yoomoney.sdk.auth.qrAuth.QrAuthDeclineWorkerKt;
import ru.yoomoney.sdk.auth.utils.CoreFragmentExtensions;
import ru.yoomoney.sdk.auth.utils.ResourceMapper;
import ru.yoomoney.sdk.gui.utils.extensions.DrawableExtensions;
import ru.yoomoney.sdk.gui.widget.StateFlipViewGroup;
import ru.yoomoney.sdk.march.CodeKt;
import ru.yoomoney.sdk.march.RuntimeViewModel;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(m150670d1 = {"\u0000x\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\t\b\u0000\u0018\u00002\u00020\u0001B\u0015\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006J\b\u0010@\u001a\u00020AH\u0002J\u0012\u0010B\u001a\u00020A2\b\u0010C\u001a\u0004\u0018\u00010DH\u0016J\u001a\u0010E\u001a\u00020A2\u0006\u0010F\u001a\u00020\b2\b\u0010C\u001a\u0004\u0018\u00010DH\u0016J\b\u0010G\u001a\u00020AH\u0002J\b\u0010H\u001a\u00020AH\u0003J\u0010\u0010I\u001a\u00020A2\u0006\u0010J\u001a\u00020;H\u0002J\u0010\u0010K\u001a\u00020A2\u0006\u0010L\u001a\u000209H\u0002R\u001b\u0010\u0007\u001a\u00020\b8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u000b\u0010\f\u001a\u0004\b\t\u0010\nR\u001b\u0010\r\u001a\u00020\u000e8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0011\u0010\f\u001a\u0004\b\u000f\u0010\u0010R\u001b\u0010\u0012\u001a\u00020\u00138BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0016\u0010\f\u001a\u0004\b\u0014\u0010\u0015R\u001b\u0010\u0017\u001a\u00020\b8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0019\u0010\f\u001a\u0004\b\u0018\u0010\nR\u001b\u0010\u001a\u001a\u00020\u001b8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u001e\u0010\f\u001a\u0004\b\u001c\u0010\u001dR\u001b\u0010\u001f\u001a\u00020\u000e8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b!\u0010\f\u001a\u0004\b \u0010\u0010R\u001b\u0010\"\u001a\u00020\b8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b$\u0010\f\u001a\u0004\b#\u0010\nR\u001b\u0010%\u001a\u00020&8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b)\u0010\f\u001a\u0004\b'\u0010(R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u001b\u0010*\u001a\u00020+8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b.\u0010\f\u001a\u0004\b,\u0010-R\u001b\u0010/\u001a\u0002008BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b3\u0010\f\u001a\u0004\b1\u00102R\u001b\u00104\u001a\u0002008BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b6\u0010\f\u001a\u0004\b5\u00102R1\u00107\u001a\u0018\u0012\u0004\u0012\u000209\u0012\u0004\u0012\u00020:\u0012\u0004\u0012\u00020;08j\u0002`<8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b?\u0010\f\u001a\u0004\b=\u0010>R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006M"}, m150671d2 = {"Lru/yoomoney/sdk/auth/qrAuth/info/QrAuthInfoFragment;", "Landroidx/fragment/app/Fragment;", "viewModelFactory", "Landroidx/lifecycle/ViewModelProvider$Factory;", "resourceMapper", "Lru/yoomoney/sdk/auth/utils/ResourceMapper;", "(Landroidx/lifecycle/ViewModelProvider$Factory;Lru/yoomoney/sdk/auth/utils/ResourceMapper;)V", "acceptButton", "Landroid/view/View;", "getAcceptButton", "()Landroid/view/View;", "acceptButton$delegate", "Lkotlin/Lazy;", CampaignEx.JSON_NATIVE_VIDEO_CLOSE, "Landroid/widget/ImageView;", "getClose", "()Landroid/widget/ImageView;", "close$delegate", "config", "Lru/yoomoney/sdk/auth/Config;", "getConfig", "()Lru/yoomoney/sdk/auth/Config;", "config$delegate", "denyButton", "getDenyButton", "denyButton$delegate", "errorContainer", "Lru/yoomoney/sdk/auth/ui/EmptyStateLargeView;", "getErrorContainer", "()Lru/yoomoney/sdk/auth/ui/EmptyStateLargeView;", "errorContainer$delegate", "logo", "getLogo", "logo$delegate", "parent", "getParent", "parent$delegate", QrAuthDeclineWorkerKt.KEY_PROCESS_ID, "", "getProcessId", "()Ljava/lang/String;", "processId$delegate", "stateFlipper", "Lru/yoomoney/sdk/gui/widget/StateFlipViewGroup;", "getStateFlipper", "()Lru/yoomoney/sdk/gui/widget/StateFlipViewGroup;", "stateFlipper$delegate", "subtitle", "Landroid/widget/TextView;", "getSubtitle", "()Landroid/widget/TextView;", "subtitle$delegate", "title", "getTitle", "title$delegate", "viewModel", "Lru/yoomoney/sdk/march/RuntimeViewModel;", "Lru/yoomoney/sdk/auth/qrAuth/info/QrAuthInfoContract$State;", "Lru/yoomoney/sdk/auth/qrAuth/info/QrAuthInfoContract$Action;", "Lru/yoomoney/sdk/auth/qrAuth/info/QrAuthInfoContract$Effect;", "Lru/yoomoney/sdk/auth/qrAuth/info/QrAuthViewModel;", "getViewModel", "()Lru/yoomoney/sdk/march/RuntimeViewModel;", "viewModel$delegate", "enqueueDeclineWorker", "", "onCreate", "savedInstanceState", "Landroid/os/Bundle;", "onViewCreated", MBridgeConstans.DYNAMIC_VIEW_KEY_VIEW, "setUpClose", "setUpContent", "showEffect", "effect", "showState", "state", "auth_release"}, m150672k = 1, m150673mv = {1, 7, 1}, m150675xi = 48)
public final class QrAuthInfoFragment extends Fragment {

    /* JADX INFO: renamed from: acceptButton$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy acceptButton;

    /* JADX INFO: renamed from: close$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy close;

    /* JADX INFO: renamed from: config$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy config;

    /* JADX INFO: renamed from: denyButton$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy denyButton;

    /* JADX INFO: renamed from: errorContainer$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy errorContainer;

    /* JADX INFO: renamed from: logo$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy logo;

    /* JADX INFO: renamed from: parent$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy parent;

    /* JADX INFO: renamed from: processId$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy processId;

    @NotNull
    private final ResourceMapper resourceMapper;

    /* JADX INFO: renamed from: stateFlipper$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy stateFlipper;

    /* JADX INFO: renamed from: subtitle$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy subtitle;

    /* JADX INFO: renamed from: title$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy title;

    /* JADX INFO: renamed from: viewModel$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy viewModel;

    @NotNull
    private final ViewModelProvider.Factory viewModelFactory;

    /* JADX INFO: renamed from: ru.yoomoney.sdk.auth.qrAuth.info.QrAuthInfoFragment$a */
    /* JADX INFO: loaded from: classes13.dex */
    public static final class C26769a extends Lambda implements Function0<View> {
        public C26769a() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            View viewFindViewById = QrAuthInfoFragment.this.requireView().findViewById(C26106R.id.primaryAction);
            Intrinsics.m151742h(viewFindViewById, "null cannot be cast to non-null type android.view.View");
            return viewFindViewById;
        }
    }

    /* JADX INFO: renamed from: ru.yoomoney.sdk.auth.qrAuth.info.QrAuthInfoFragment$b */
    /* JADX INFO: loaded from: classes4.dex */
    public static final class C26770b extends Lambda implements Function0<ImageView> {
        public C26770b() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            View viewFindViewById = QrAuthInfoFragment.this.requireView().findViewById(C26106R.id.close);
            Intrinsics.m151742h(viewFindViewById, "null cannot be cast to non-null type android.widget.ImageView");
            return (ImageView) viewFindViewById;
        }
    }

    /* JADX INFO: renamed from: ru.yoomoney.sdk.auth.qrAuth.info.QrAuthInfoFragment$c */
    /* JADX INFO: loaded from: classes6.dex */
    public static final class C26771c extends Lambda implements Function0<Config> {
        public C26771c() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return QrAuthInfoFragmentArgs.fromBundle(QrAuthInfoFragment.this.requireArguments()).getConfig();
        }
    }

    /* JADX INFO: renamed from: ru.yoomoney.sdk.auth.qrAuth.info.QrAuthInfoFragment$d */
    /* JADX INFO: loaded from: classes12.dex */
    public static final class C26772d extends Lambda implements Function0<View> {
        public C26772d() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            View viewFindViewById = QrAuthInfoFragment.this.requireView().findViewById(C26106R.id.secondaryAction);
            Intrinsics.m151742h(viewFindViewById, "null cannot be cast to non-null type android.view.View");
            return viewFindViewById;
        }
    }

    /* JADX INFO: renamed from: ru.yoomoney.sdk.auth.qrAuth.info.QrAuthInfoFragment$e */
    /* JADX INFO: loaded from: classes13.dex */
    public static final class C26773e extends Lambda implements Function0<EmptyStateLargeView> {
        public C26773e() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            View viewFindViewById = QrAuthInfoFragment.this.requireView().findViewById(C26106R.id.error_container);
            Intrinsics.m151742h(viewFindViewById, "null cannot be cast to non-null type ru.yoomoney.sdk.auth.ui.EmptyStateLargeView");
            return (EmptyStateLargeView) viewFindViewById;
        }
    }

    /* JADX INFO: renamed from: ru.yoomoney.sdk.auth.qrAuth.info.QrAuthInfoFragment$f */
    /* JADX INFO: loaded from: classes14.dex */
    public static final class C26774f extends Lambda implements Function0<ImageView> {
        public C26774f() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            View viewFindViewById = QrAuthInfoFragment.this.requireView().findViewById(C26106R.id.logo);
            Intrinsics.m151742h(viewFindViewById, "null cannot be cast to non-null type android.widget.ImageView");
            return (ImageView) viewFindViewById;
        }
    }

    /* JADX INFO: renamed from: ru.yoomoney.sdk.auth.qrAuth.info.QrAuthInfoFragment$g */
    /* JADX INFO: loaded from: classes5.dex */
    public static final class C26775g extends Lambda implements Function1<OnBackPressedCallback, Unit> {
        public C26775g() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Object obj) {
            OnBackPressedCallback addCallback = (OnBackPressedCallback) obj;
            Intrinsics.m151744j(addCallback, "$this$addCallback");
            QrAuthInfoFragment.this.getViewModel().m167267j(QrAuthInfoContract.Action.Close.INSTANCE);
            return Unit.f175455a;
        }
    }

    /* JADX INFO: renamed from: ru.yoomoney.sdk.auth.qrAuth.info.QrAuthInfoFragment$h */
    /* JADX INFO: loaded from: classes.dex */
    public /* synthetic */ class C26776h extends FunctionReferenceImpl implements Function1<QrAuthInfoContract.State, Unit> {
        public C26776h(Object obj) {
            super(1, obj, QrAuthInfoFragment.class, "showState", "showState(Lru/yoomoney/sdk/auth/qrAuth/info/QrAuthInfoContract$State;)V", 0);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Object obj) {
            QrAuthInfoContract.State p2 = (QrAuthInfoContract.State) obj;
            Intrinsics.m151744j(p2, "p0");
            ((QrAuthInfoFragment) this.receiver).showState(p2);
            return Unit.f175455a;
        }
    }

    /* JADX INFO: renamed from: ru.yoomoney.sdk.auth.qrAuth.info.QrAuthInfoFragment$i */
    /* JADX INFO: loaded from: classes4.dex */
    public /* synthetic */ class C26777i extends FunctionReferenceImpl implements Function1<QrAuthInfoContract.Effect, Unit> {
        public C26777i(Object obj) {
            super(1, obj, QrAuthInfoFragment.class, "showEffect", "showEffect(Lru/yoomoney/sdk/auth/qrAuth/info/QrAuthInfoContract$Effect;)V", 0);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Object obj) throws Throwable {
            QrAuthInfoContract.Effect p2 = (QrAuthInfoContract.Effect) obj;
            Intrinsics.m151744j(p2, "p0");
            ((QrAuthInfoFragment) this.receiver).showEffect(p2);
            return Unit.f175455a;
        }
    }

    /* JADX INFO: renamed from: ru.yoomoney.sdk.auth.qrAuth.info.QrAuthInfoFragment$j */
    /* JADX INFO: loaded from: classes12.dex */
    public static final class C26778j extends Lambda implements Function1<Throwable, Unit> {
        public C26778j() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Object obj) {
            Throwable it = (Throwable) obj;
            Intrinsics.m151744j(it, "it");
            View parent = QrAuthInfoFragment.this.getParent();
            String string = QrAuthInfoFragment.this.getString(C26106R.string.auth_default_error);
            Intrinsics.m151743i(string, "getString(R.string.auth_default_error)");
            CoreFragmentExtensions.noticeError(parent, string);
            return Unit.f175455a;
        }
    }

    /* JADX INFO: renamed from: ru.yoomoney.sdk.auth.qrAuth.info.QrAuthInfoFragment$k */
    /* JADX INFO: loaded from: classes13.dex */
    public static final class C26779k extends Lambda implements Function0<View> {
        public C26779k() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            View viewFindViewById = QrAuthInfoFragment.this.requireView().findViewById(C26106R.id.parent);
            Intrinsics.m151742h(viewFindViewById, "null cannot be cast to non-null type android.view.View");
            return viewFindViewById;
        }
    }

    /* JADX INFO: renamed from: ru.yoomoney.sdk.auth.qrAuth.info.QrAuthInfoFragment$l */
    /* JADX INFO: loaded from: classes14.dex */
    public static final class C26780l extends Lambda implements Function0<String> {
        public C26780l() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return QrAuthInfoFragmentArgs.fromBundle(QrAuthInfoFragment.this.requireArguments()).getProcessId();
        }
    }

    /* JADX INFO: renamed from: ru.yoomoney.sdk.auth.qrAuth.info.QrAuthInfoFragment$m */
    /* JADX INFO: loaded from: classes5.dex */
    public static final class C26781m extends Lambda implements Function0<Unit> {
        public C26781m() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            RuntimeViewModel viewModel = QrAuthInfoFragment.this.getViewModel();
            String processId = QrAuthInfoFragment.this.getProcessId();
            Intrinsics.m151743i(processId, "processId");
            viewModel.m167267j(new QrAuthInfoContract.Action.LoadInfo(processId));
            return Unit.f175455a;
        }
    }

    /* JADX INFO: renamed from: ru.yoomoney.sdk.auth.qrAuth.info.QrAuthInfoFragment$n */
    /* JADX INFO: loaded from: classes6.dex */
    public static final class C26782n extends Lambda implements Function0<Unit> {
        public C26782n() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            RuntimeViewModel viewModel = QrAuthInfoFragment.this.getViewModel();
            String processId = QrAuthInfoFragment.this.getProcessId();
            Intrinsics.m151743i(processId, "processId");
            viewModel.m167267j(new QrAuthInfoContract.Action.Accept(processId));
            return Unit.f175455a;
        }
    }

    /* JADX INFO: renamed from: ru.yoomoney.sdk.auth.qrAuth.info.QrAuthInfoFragment$o */
    /* JADX INFO: loaded from: classes13.dex */
    public static final class C26783o extends Lambda implements Function0<StateFlipViewGroup> {
        public C26783o() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            View viewFindViewById = QrAuthInfoFragment.this.requireView().findViewById(C26106R.id.stateFlipper);
            Intrinsics.m151742h(viewFindViewById, "null cannot be cast to non-null type ru.yoomoney.sdk.gui.widget.StateFlipViewGroup");
            return (StateFlipViewGroup) viewFindViewById;
        }
    }

    /* JADX INFO: renamed from: ru.yoomoney.sdk.auth.qrAuth.info.QrAuthInfoFragment$p */
    /* JADX INFO: loaded from: classes4.dex */
    public static final class C26784p extends Lambda implements Function0<TextView> {
        public C26784p() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            View viewFindViewById = QrAuthInfoFragment.this.requireView().findViewById(C26106R.id.subtitle);
            Intrinsics.m151742h(viewFindViewById, "null cannot be cast to non-null type android.widget.TextView");
            return (TextView) viewFindViewById;
        }
    }

    /* JADX INFO: renamed from: ru.yoomoney.sdk.auth.qrAuth.info.QrAuthInfoFragment$q */
    /* JADX INFO: loaded from: classes7.dex */
    public static final class C26785q extends Lambda implements Function0<TextView> {
        public C26785q() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            View viewFindViewById = QrAuthInfoFragment.this.requireView().findViewById(C26106R.id.title);
            Intrinsics.m151742h(viewFindViewById, "null cannot be cast to non-null type android.widget.TextView");
            return (TextView) viewFindViewById;
        }
    }

    /* JADX INFO: renamed from: ru.yoomoney.sdk.auth.qrAuth.info.QrAuthInfoFragment$r */
    /* JADX INFO: loaded from: classes8.dex */
    public static final class C26786r extends Lambda implements Function0<ViewModelProvider.Factory> {
        public C26786r() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return QrAuthInfoFragment.this.viewModelFactory;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public QrAuthInfoFragment(@NotNull ViewModelProvider.Factory viewModelFactory, @NotNull ResourceMapper resourceMapper) {
        super(C26106R.layout.auth_qr_info);
        Intrinsics.m151744j(viewModelFactory, "viewModelFactory");
        Intrinsics.m151744j(resourceMapper, "resourceMapper");
        this.viewModelFactory = viewModelFactory;
        this.resourceMapper = resourceMapper;
        C26786r c26786r = new C26786r();
        final Function0<Fragment> function0 = new Function0<Fragment>() { // from class: ru.yoomoney.sdk.auth.qrAuth.info.QrAuthInfoFragment$special$$inlined$viewModels$default$1
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            @NotNull
            public final Fragment invoke() {
                return this;
            }
        };
        final Lazy lazyA = LazyKt.m150665a(LazyThreadSafetyMode.NONE, new Function0<ViewModelStoreOwner>() { // from class: ru.yoomoney.sdk.auth.qrAuth.info.QrAuthInfoFragment$special$$inlined$viewModels$default$2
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
        this.viewModel = FragmentViewModelLazyKt.m31182c(this, Reflection.m151767b(RuntimeViewModel.class), new Function0<ViewModelStore>() { // from class: ru.yoomoney.sdk.auth.qrAuth.info.QrAuthInfoFragment$special$$inlined$viewModels$default$3
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            @NotNull
            public final ViewModelStore invoke() {
                return C26121a.m166004a(lazyA, "owner.viewModelStore");
            }
        }, new Function0<CreationExtras>() { // from class: ru.yoomoney.sdk.auth.qrAuth.info.QrAuthInfoFragment$special$$inlined$viewModels$default$4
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
        }, c26786r);
        this.processId = LazyKt.m150666b(new C26780l());
        this.config = LazyKt.m150666b(new C26771c());
        this.parent = LazyKt.m150666b(new C26779k());
        this.stateFlipper = LazyKt.m150666b(new C26783o());
        this.logo = LazyKt.m150666b(new C26774f());
        this.title = LazyKt.m150666b(new C26785q());
        this.subtitle = LazyKt.m150666b(new C26784p());
        this.acceptButton = LazyKt.m150666b(new C26769a());
        this.denyButton = LazyKt.m150666b(new C26772d());
        this.errorContainer = LazyKt.m150666b(new C26773e());
        this.close = LazyKt.m150666b(new C26770b());
    }

    private final void enqueueDeclineWorker() throws Throwable {
        int i3 = 0;
        Pair pairM150704a = TuplesKt.m150704a(QrAuthDeclineWorkerKt.KEY_PROCESS_ID, getProcessId());
        Pair pairM150704a2 = TuplesKt.m150704a(QrAuthDeclineWorkerKt.KEY_APPLICATION_USER_AGENT, getConfig().getApplicationUserAgent());
        Pair pairM150704a3 = TuplesKt.m150704a("logoutToken", getConfig().getAccessToken());
        String apiHost = getConfig().getApiHost();
        if (apiHost == null) {
            apiHost = ApiClientKt.BASE_HOST;
        }
        Pair[] pairArr = {pairM150704a, pairM150704a2, pairM150704a3, TuplesKt.m150704a("logoutBaseURL", apiHost), TuplesKt.m150704a("isDebugMode", Boolean.valueOf(getConfig().isDebugMode()))};
        Data.Builder builder = new Data.Builder();
        while (i3 < 5) {
            Pair pair = pairArr[i3];
            i3++;
            builder.m41881b((String) pair.m150681e(), pair.m150682f());
        }
        Data dataM41880a = builder.m41880a();
        Intrinsics.m151743i(dataM41880a, "dataBuilder.build()");
        WorkRequest workRequestM41957b = ((OneTimeWorkRequest.Builder) new OneTimeWorkRequest.Builder(QrAuthDeclineWorker.class).m41964k(dataM41880a)).m41957b();
        Intrinsics.m151743i(workRequestM41957b, "OneTimeWorkRequestBuilde…ata)\n            .build()");
        WorkManager.m41938f(requireContext()).m41943d((OneTimeWorkRequest) workRequestM41957b);
    }

    private final View getAcceptButton() {
        return (View) this.acceptButton.getValue();
    }

    private final ImageView getClose() {
        return (ImageView) this.close.getValue();
    }

    private final Config getConfig() {
        return (Config) this.config.getValue();
    }

    private final View getDenyButton() {
        return (View) this.denyButton.getValue();
    }

    private final EmptyStateLargeView getErrorContainer() {
        return (EmptyStateLargeView) this.errorContainer.getValue();
    }

    private final ImageView getLogo() {
        return (ImageView) this.logo.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final View getParent() {
        return (View) this.parent.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final String getProcessId() {
        return (String) this.processId.getValue();
    }

    private final StateFlipViewGroup getStateFlipper() {
        return (StateFlipViewGroup) this.stateFlipper.getValue();
    }

    private final TextView getSubtitle() {
        return (TextView) this.subtitle.getValue();
    }

    private final TextView getTitle() {
        return (TextView) this.title.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final RuntimeViewModel<QrAuthInfoContract.State, QrAuthInfoContract.Action, QrAuthInfoContract.Effect> getViewModel() {
        return (RuntimeViewModel) this.viewModel.getValue();
    }

    private final void setUpClose() {
        Context contextRequireContext = requireContext();
        Intrinsics.m151743i(contextRequireContext, "requireContext()");
        ImageView close = getClose();
        Drawable drawableM875b = AppCompatResources.m875b(contextRequireContext, C26106R.drawable.ic_close);
        close.setImageDrawable(drawableM875b != null ? DrawableExtensions.m166259a(drawableM875b, ColorScheme.INSTANCE.getAccentColor(contextRequireContext)) : null);
        getClose().setOnClickListener(new View.OnClickListener() { // from class: ru.yoomoney.sdk.auth.qrAuth.info.a
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                QrAuthInfoFragment.m168820setUpClose$lambda2(this.f189497b, view);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: setUpClose$lambda-2, reason: not valid java name */
    public static final void m168820setUpClose$lambda2(QrAuthInfoFragment this$0, View view) {
        Intrinsics.m151744j(this$0, "this$0");
        this$0.getViewModel().m167267j(QrAuthInfoContract.Action.Close.INSTANCE);
    }

    @SuppressLint({"SetTextI18n"})
    private final void setUpContent() {
        getAcceptButton().setOnClickListener(new View.OnClickListener() { // from class: ru.yoomoney.sdk.auth.qrAuth.info.b
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                QrAuthInfoFragment.m168821setUpContent$lambda0(this.f189498b, view);
            }
        });
        getDenyButton().setOnClickListener(new View.OnClickListener() { // from class: ru.yoomoney.sdk.auth.qrAuth.info.c
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                QrAuthInfoFragment.m168822setUpContent$lambda1(this.f189499b, view);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: setUpContent$lambda-0, reason: not valid java name */
    public static final void m168821setUpContent$lambda0(QrAuthInfoFragment this$0, View view) {
        Intrinsics.m151744j(this$0, "this$0");
        RuntimeViewModel<QrAuthInfoContract.State, QrAuthInfoContract.Action, QrAuthInfoContract.Effect> viewModel = this$0.getViewModel();
        String processId = this$0.getProcessId();
        Intrinsics.m151743i(processId, "processId");
        viewModel.m167267j(new QrAuthInfoContract.Action.Accept(processId));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: setUpContent$lambda-1, reason: not valid java name */
    public static final void m168822setUpContent$lambda1(QrAuthInfoFragment this$0, View view) {
        Intrinsics.m151744j(this$0, "this$0");
        this$0.getViewModel().m167267j(QrAuthInfoContract.Action.Deny.INSTANCE);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void showEffect(QrAuthInfoContract.Effect effect) throws Throwable {
        if (Intrinsics.m151739e(effect, QrAuthInfoContract.Effect.CloseScreen.INSTANCE)) {
            enqueueDeclineWorker();
            FragmentActivity fragmentActivityRequireActivity = requireActivity();
            fragmentActivityRequireActivity.setResult(0);
            fragmentActivityRequireActivity.finish();
            return;
        }
        if (effect instanceof QrAuthInfoContract.Effect.ShowFailureScreen) {
            enqueueDeclineWorker();
            FragmentKt.m39021a(this).m38628R(C26106R.id.qrAuthFailureFragment, BundleKt.m27422b(TuplesKt.m150704a(YooMoneyAuth.KEY_FAILURE, ((QrAuthInfoContract.Effect.ShowFailureScreen) effect).getFailure())));
        } else if (Intrinsics.m151739e(effect, QrAuthInfoContract.Effect.ShowSuccessScreen.INSTANCE)) {
            FragmentKt.m39021a(this).m38628R(C26106R.id.qrAuthSuccessFragment, BundleKt.m27422b(TuplesKt.m150704a("config", getConfig())));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void showState(QrAuthInfoContract.State state) {
        EmptyStateLargeView errorContainer;
        Function0<Unit> c26782n;
        if (state instanceof QrAuthInfoContract.State.Loading) {
            getStateFlipper().m166353e();
            return;
        }
        if (state instanceof QrAuthInfoContract.State.Content) {
            QrAuthConfig qrAuthConfig = getConfig().getQrAuthConfig();
            if (qrAuthConfig != null) {
                getLogo().setImageDrawable(AppCompatResources.m875b(requireContext(), qrAuthConfig.getAuthQrInfoLogo()));
                getTitle().setText(qrAuthConfig.getAuthQrInfoTitle());
            } else {
                getLogo().setImageDrawable(AppCompatResources.m875b(requireContext(), C26106R.drawable.ic_yoo_logo_round));
                getTitle().setText(getString(C26106R.string.auth_qr_info_title));
            }
            getSubtitle().setText(getString(C26106R.string.auth_qr_info_subtitle, ((QrAuthInfoContract.State.Content) state).getInfo()));
            getStateFlipper().m166350b();
            return;
        }
        if (state instanceof QrAuthInfoContract.State.ErrorInfo) {
            getErrorContainer().setSubtitle(this.resourceMapper.map(((QrAuthInfoContract.State.ErrorInfo) state).getFailure()));
            errorContainer = getErrorContainer();
            c26782n = new C26781m();
        } else {
            if (!(state instanceof QrAuthInfoContract.State.ErrorAccept)) {
                return;
            }
            getErrorContainer().setSubtitle(this.resourceMapper.map(((QrAuthInfoContract.State.ErrorAccept) state).getFailure()));
            errorContainer = getErrorContainer();
            c26782n = new C26782n();
        }
        errorContainer.setActionListener(c26782n);
        getStateFlipper().m166352d();
    }

    @Override // androidx.fragment.app.Fragment
    public void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        OnBackPressedDispatcher onBackPressedDispatcher = requireActivity().getOnBackPressedDispatcher();
        Intrinsics.m151743i(onBackPressedDispatcher, "requireActivity().onBackPressedDispatcher");
        OnBackPressedDispatcherKt.m331b(onBackPressedDispatcher, this, false, new C26775g(), 2, null);
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(@NotNull View view, @Nullable Bundle savedInstanceState) {
        Intrinsics.m151744j(view, "view");
        super.onViewCreated(view, savedInstanceState);
        setUpContent();
        setUpClose();
        RuntimeViewModel<QrAuthInfoContract.State, QrAuthInfoContract.Action, QrAuthInfoContract.Effect> viewModel = getViewModel();
        LifecycleOwner viewLifecycleOwner = getViewLifecycleOwner();
        Intrinsics.m151743i(viewLifecycleOwner, "viewLifecycleOwner");
        CodeKt.m167214j(viewModel, viewLifecycleOwner, new C26776h(this), new C26777i(this), new C26778j());
        RuntimeViewModel<QrAuthInfoContract.State, QrAuthInfoContract.Action, QrAuthInfoContract.Effect> viewModel2 = getViewModel();
        String processId = getProcessId();
        Intrinsics.m151743i(processId, "processId");
        viewModel2.m167267j(new QrAuthInfoContract.Action.LoadInfo(processId));
    }
}
