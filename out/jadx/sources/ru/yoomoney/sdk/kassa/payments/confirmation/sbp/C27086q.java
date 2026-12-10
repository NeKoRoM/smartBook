package ru.yoomoney.sdk.kassa.payments.confirmation.sbp;

import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ViewAnimator;
import androidx.fragment.app.Fragment;
import androidx.p504lifecycle.ViewModelProvider;
import androidx.p504lifecycle.ViewModelStore;
import androidx.p504lifecycle.YooKassaViewModelProvider;
import androidx.viewbinding.ViewBindings;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import ru.yoomoney.sdk.kassa.payments.R;
import ru.yoomoney.sdk.kassa.payments.confirmation.C27035a;
import ru.yoomoney.sdk.kassa.payments.databinding.C27175m;
import ru.yoomoney.sdk.kassa.payments.errorFormatter.InterfaceC27259b;
import ru.yoomoney.sdk.kassa.payments.extensions.C27269j;
import ru.yoomoney.sdk.kassa.payments.navigation.AbstractC27426d;
import ru.yoomoney.sdk.kassa.payments.navigation.InterfaceC27425c;
import ru.yoomoney.sdk.kassa.payments.p469di.C27181a;
import ru.yoomoney.sdk.kassa.payments.p469di.component.C27185b;
import ru.yoomoney.sdk.kassa.payments.p472ui.ViewExtensionsKt;
import ru.yoomoney.sdk.kassa.payments.p472ui.view.ErrorView;
import ru.yoomoney.sdk.kassa.payments.p472ui.view.LoadingView;
import ru.yoomoney.sdk.march.CodeKt;
import ru.yoomoney.sdk.march.RuntimeViewModel;

/* JADX INFO: renamed from: ru.yoomoney.sdk.kassa.payments.confirmation.sbp.q */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(m150670d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0000\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, m150671d2 = {"Lru/yoomoney/sdk/kassa/payments/confirmation/sbp/q;", "Landroidx/fragment/app/Fragment;", "<init>", "()V", "library_metricaRealRelease"}, m150672k = 1, m150673mv = {1, 8, 0})
@SourceDebugExtension
public final class C27086q extends Fragment {

    /* JADX INFO: renamed from: i */
    public static final /* synthetic */ int f191967i = 0;

    /* JADX INFO: renamed from: b */
    public C27035a.a f191968b;

    /* JADX INFO: renamed from: c */
    public InterfaceC27259b f191969c;

    /* JADX INFO: renamed from: f */
    public InterfaceC27425c f191971f;

    /* JADX INFO: renamed from: g */
    public C27175m f191972g;

    /* JADX INFO: renamed from: d */
    public final Lazy f191970d = LazyKt.m150666b(new f(this, new g()));

    /* JADX INFO: renamed from: h */
    public final Lazy f191973h = LazyKt.m150666b(new a());

    /* JADX INFO: renamed from: ru.yoomoney.sdk.kassa.payments.confirmation.sbp.q$a */
    /* JADX INFO: loaded from: classes9.dex */
    public static final class a extends Lambda implements Function0<String> {
        public a() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            Bundle arguments = C27086q.this.getArguments();
            String string = arguments != null ? arguments.getString("ru.yoomoney.sdk.kassa.payments.confirmation.CONFIRMATION_DATA") : null;
            if (string == null) {
                throw new IllegalArgumentException("Required value was null.");
            }
            Intrinsics.m151743i(string, "requireNotNull(\n        …A\n            )\n        )");
            return string;
        }
    }

    /* JADX INFO: renamed from: ru.yoomoney.sdk.kassa.payments.confirmation.sbp.q$b */
    /* JADX INFO: loaded from: classes.dex */
    public static final class b extends Lambda implements Function0<Unit> {
        public b() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            C27086q c27086q = C27086q.this;
            int i3 = C27086q.f191967i;
            ((RuntimeViewModel) c27086q.f191970d.getValue()).m167267j(new AbstractC27083n.a((String) c27086q.f191973h.getValue()));
            return Unit.f175455a;
        }
    }

    /* JADX INFO: renamed from: ru.yoomoney.sdk.kassa.payments.confirmation.sbp.q$c */
    /* JADX INFO: loaded from: classes14.dex */
    public /* synthetic */ class c extends FunctionReferenceImpl implements Function1<AbstractC27085p, Unit> {
        public c(Object obj) {
            super(1, obj, C27086q.class, "showState", "showState(Lru/yoomoney/sdk/kassa/payments/confirmation/sbp/SBPConfirmationContract$State;)V", 0);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Object obj) {
            AbstractC27085p p2 = (AbstractC27085p) obj;
            Intrinsics.m151744j(p2, "p0");
            C27086q c27086q = (C27086q) this.receiver;
            int i3 = C27086q.f191967i;
            c27086q.getClass();
            if (p2 instanceof AbstractC27085p.a) {
                ViewAnimator viewAnimator = c27086q.m166937Q().f192340d;
                Intrinsics.m151743i(viewAnimator, "binding.rootContainer");
                LoadingView loadingView = c27086q.m166937Q().f192339c;
                Intrinsics.m151743i(loadingView, "binding.loadingView");
                C27269j.m167007a(viewAnimator, loadingView);
            } else if (p2 instanceof AbstractC27085p.b) {
                c27086q.m166938R(((AbstractC27085p.b) p2).f191966a);
            }
            return Unit.f175455a;
        }
    }

    /* JADX INFO: renamed from: ru.yoomoney.sdk.kassa.payments.confirmation.sbp.q$d */
    /* JADX INFO: loaded from: classes3.dex */
    public /* synthetic */ class d extends FunctionReferenceImpl implements Function1<AbstractC27084o, Unit> {
        public d(Object obj) {
            super(1, obj, C27086q.class, "showEffect", "showEffect(Lru/yoomoney/sdk/kassa/payments/confirmation/sbp/SBPConfirmationContract$Effect;)V", 0);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Object obj) {
            AbstractC27084o p2 = (AbstractC27084o) obj;
            Intrinsics.m151744j(p2, "p0");
            C27086q c27086q = (C27086q) this.receiver;
            int i3 = C27086q.f191967i;
            c27086q.getClass();
            InterfaceC27425c interfaceC27425c = null;
            if (p2 instanceof AbstractC27084o.a) {
                InterfaceC27425c interfaceC27425c2 = c27086q.f191971f;
                if (interfaceC27425c2 != null) {
                    interfaceC27425c = interfaceC27425c2;
                } else {
                    Intrinsics.m151734B("router");
                }
                AbstractC27084o.a aVar = (AbstractC27084o.a) p2;
                interfaceC27425c.mo167043b(new AbstractC27426d.a(aVar.f191962a, aVar.f191963b));
            } else if (p2 instanceof AbstractC27084o.b) {
                InterfaceC27425c interfaceC27425c3 = c27086q.f191971f;
                if (interfaceC27425c3 != null) {
                    interfaceC27425c = interfaceC27425c3;
                } else {
                    Intrinsics.m151734B("router");
                }
                interfaceC27425c.mo167043b(AbstractC27426d.g.f192846a);
            }
            return Unit.f175455a;
        }
    }

    /* JADX INFO: renamed from: ru.yoomoney.sdk.kassa.payments.confirmation.sbp.q$e */
    /* JADX INFO: loaded from: classes4.dex */
    public /* synthetic */ class e extends FunctionReferenceImpl implements Function1<Throwable, Unit> {
        public e(Object obj) {
            super(1, obj, C27086q.class, "handleLoadingDataFailed", "handleLoadingDataFailed(Ljava/lang/Throwable;)V", 0);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Object obj) {
            Throwable p2 = (Throwable) obj;
            Intrinsics.m151744j(p2, "p0");
            C27086q c27086q = (C27086q) this.receiver;
            int i3 = C27086q.f191967i;
            c27086q.m166938R(p2);
            return Unit.f175455a;
        }
    }

    /* JADX INFO: renamed from: ru.yoomoney.sdk.kassa.payments.confirmation.sbp.q$f */
    /* JADX INFO: loaded from: classes11.dex */
    @SourceDebugExtension
    public static final class f extends Lambda implements Function0<RuntimeViewModel<AbstractC27085p, AbstractC27083n, AbstractC27084o>> {

        /* JADX INFO: renamed from: g */
        public final /* synthetic */ Fragment f191976g;

        /* JADX INFO: renamed from: h */
        public final /* synthetic */ Function0 f191977h;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public f(Fragment fragment, g gVar) {
            super(0);
            this.f191976g = fragment;
            this.f191977h = gVar;
        }

        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            ViewModelStore viewModelStore = this.f191976g.getViewModelStore();
            Intrinsics.m151743i(viewModelStore, "this.viewModelStore");
            return new YooKassaViewModelProvider(viewModelStore, (ViewModelProvider.Factory) this.f191977h.invoke()).get("PaymentDetails", RuntimeViewModel.class);
        }
    }

    /* JADX INFO: renamed from: ru.yoomoney.sdk.kassa.payments.confirmation.sbp.q$g */
    /* JADX INFO: loaded from: classes12.dex */
    public static final class g extends Lambda implements Function0<ViewModelProvider.Factory> {
        public g() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            C27035a.a aVar = C27086q.this.f191968b;
            if (aVar == null) {
                Intrinsics.m151734B("viewModelFactory");
                aVar = null;
            }
            return aVar.mo166927a((String) C27086q.this.f191973h.getValue());
        }
    }

    /* JADX INFO: renamed from: Q */
    public final C27175m m166937Q() {
        C27175m c27175m = this.f191972g;
        if (c27175m != null) {
            return c27175m;
        }
        throw new IllegalArgumentException("Required value was null.");
    }

    /* JADX INFO: renamed from: R */
    public final void m166938R(Throwable th) {
        ErrorView errorView = m166937Q().f192338b;
        InterfaceC27259b interfaceC27259b = this.f191969c;
        if (interfaceC27259b == null) {
            Intrinsics.m151734B("errorFormatter");
            interfaceC27259b = null;
        }
        errorView.setErrorText(interfaceC27259b.mo166994a(th));
        m166937Q().f192338b.setErrorButtonListener(new b());
        ViewAnimator viewAnimator = m166937Q().f192340d;
        Intrinsics.m151743i(viewAnimator, "binding.rootContainer");
        ErrorView errorView2 = m166937Q().f192338b;
        Intrinsics.m151743i(errorView2, "binding.errorView");
        C27269j.m167007a(viewAnimator, errorView2);
        LoadingView loadingView = m166937Q().f192339c;
        Intrinsics.m151743i(loadingView, "binding.loadingView");
        ViewGroup.LayoutParams layoutParams = loadingView.getLayoutParams();
        if (layoutParams == null) {
            throw new NullPointerException("null cannot be cast to non-null type android.view.ViewGroup.LayoutParams");
        }
        ViewAnimator viewAnimator2 = m166937Q().f192340d;
        Intrinsics.m151743i(viewAnimator2, "binding.rootContainer");
        layoutParams.height = ViewExtensionsKt.getViewHeight(viewAnimator2);
        loadingView.setLayoutParams(layoutParams);
    }

    @Override // androidx.fragment.app.Fragment
    public final void onAttach(Context context) {
        Intrinsics.m151744j(context, "context");
        Intrinsics.m151744j(this, "fragment");
        C27185b c27185b = C27181a.f192359c;
        if (c27185b == null) {
            Intrinsics.m151734B("confirmationSubcomponent");
            c27185b = null;
        }
        this.f191968b = (C27035a.a) c27185b.f192405c.get();
        this.f191969c = (InterfaceC27259b) c27185b.f192403a.f192427k.get();
        this.f191971f = (InterfaceC27425c) c27185b.f192403a.f192424h.get();
        super.onAttach(context);
    }

    @Override // androidx.fragment.app.Fragment
    public final View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
        Intrinsics.m151744j(inflater, "inflater");
        View viewInflate = inflater.inflate(R.layout.f191415J, viewGroup, false);
        int i3 = R.id.f191271N;
        ErrorView errorView = (ErrorView) ViewBindings.m41259a(viewInflate, i3);
        if (errorView != null) {
            i3 = R.id.f191304Y;
            LoadingView loadingView = (LoadingView) ViewBindings.m41259a(viewInflate, i3);
            if (loadingView != null) {
                ViewAnimator viewAnimator = (ViewAnimator) viewInflate;
                this.f191972g = new C27175m(viewAnimator, errorView, loadingView, viewAnimator);
                return m166937Q().f192337a;
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(viewInflate.getResources().getResourceName(i3)));
    }

    @Override // androidx.fragment.app.Fragment
    public final void onDestroyView() {
        super.onDestroyView();
        this.f191972g = null;
    }

    @Override // androidx.fragment.app.Fragment
    public final void onViewCreated(View view, Bundle bundle) {
        Intrinsics.m151744j(view, "view");
        super.onViewCreated(view, bundle);
        CodeKt.m167214j((RuntimeViewModel) this.f191970d.getValue(), this, new c(this), new d(this), new e(this));
    }
}
