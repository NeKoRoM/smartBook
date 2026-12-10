package ru.yoomoney.sdk.kassa.payments.tokenize;

import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ViewAnimator;
import androidx.core.os.BundleKt;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentKt;
import androidx.p504lifecycle.LifecycleOwner;
import androidx.p504lifecycle.ViewModelProvider;
import androidx.p504lifecycle.ViewModelStore;
import androidx.p504lifecycle.YooKassaViewModelProvider;
import androidx.view.OnBackPressedCallback;
import androidx.view.OnBackPressedDispatcher;
import androidx.view.OnBackPressedDispatcherKt;
import androidx.viewbinding.ViewBindings;
import java.io.Serializable;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import ru.yoomoney.sdk.kassa.payments.R;
import ru.yoomoney.sdk.kassa.payments.databinding.C27168f;
import ru.yoomoney.sdk.kassa.payments.errorFormatter.InterfaceC27259b;
import ru.yoomoney.sdk.kassa.payments.extensions.C27269j;
import ru.yoomoney.sdk.kassa.payments.extensions.C27270k;
import ru.yoomoney.sdk.kassa.payments.navigation.AbstractC27426d;
import ru.yoomoney.sdk.kassa.payments.navigation.InterfaceC27425c;
import ru.yoomoney.sdk.kassa.payments.p469di.C27181a;
import ru.yoomoney.sdk.kassa.payments.p469di.component.C27184a;
import ru.yoomoney.sdk.kassa.payments.p472ui.ViewExtensionsKt;
import ru.yoomoney.sdk.kassa.payments.p472ui.view.ErrorView;
import ru.yoomoney.sdk.kassa.payments.p472ui.view.LoadingView;
import ru.yoomoney.sdk.kassa.payments.payment.tokenize.AbstractC27521c;
import ru.yoomoney.sdk.march.CodeKt;
import ru.yoomoney.sdk.march.RuntimeViewModel;

/* JADX INFO: renamed from: ru.yoomoney.sdk.kassa.payments.tokenize.w */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(m150670d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0000\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, m150671d2 = {"Lru/yoomoney/sdk/kassa/payments/tokenize/w;", "Landroidx/fragment/app/Fragment;", "<init>", "()V", "library_metricaRealRelease"}, m150672k = 1, m150673mv = {1, 8, 0})
@SourceDebugExtension
public final class C27760w extends Fragment {

    /* JADX INFO: renamed from: h */
    public static final /* synthetic */ int f193887h = 0;

    /* JADX INFO: renamed from: b */
    public ViewModelProvider.Factory f193888b;

    /* JADX INFO: renamed from: c */
    public InterfaceC27425c f193889c;

    /* JADX INFO: renamed from: d */
    public InterfaceC27259b f193890d;

    /* JADX INFO: renamed from: f */
    public final Lazy f193891f = LazyKt.m150666b(new f(this, new g()));

    /* JADX INFO: renamed from: g */
    public C27168f f193892g;

    /* JADX INFO: renamed from: ru.yoomoney.sdk.kassa.payments.tokenize.w$a */
    /* JADX INFO: loaded from: classes12.dex */
    public /* synthetic */ class a extends FunctionReferenceImpl implements Function1<AbstractC27733c, Unit> {
        public a(Object obj) {
            super(1, obj, C27760w.class, "showState", "showState(Lru/yoomoney/sdk/kassa/payments/tokenize/Tokenize$State;)V", 0);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Object obj) {
            AbstractC27733c p2 = (AbstractC27733c) obj;
            Intrinsics.m151744j(p2, "p0");
            C27760w c27760w = (C27760w) this.receiver;
            int i3 = C27760w.f193887h;
            c27760w.getClass();
            if (!(p2 instanceof AbstractC27733c.a)) {
                if (p2 instanceof AbstractC27733c.b) {
                    ViewAnimator viewAnimator = c27760w.m167157Q().f192313d;
                    Intrinsics.m151743i(viewAnimator, "binding.rootContainer");
                    LoadingView loadingView = c27760w.m167157Q().f192312c;
                    Intrinsics.m151743i(loadingView, "binding.loadingView");
                    C27269j.m167007a(viewAnimator, loadingView);
                } else {
                    if (!(p2 instanceof AbstractC27733c.c)) {
                        throw new NoWhenBranchMatchedException();
                    }
                    c27760w.m167158R(((AbstractC27733c.c) p2).f193808b, new C27762y(c27760w, p2));
                }
            }
            return Unit.f175455a;
        }
    }

    /* JADX INFO: renamed from: ru.yoomoney.sdk.kassa.payments.tokenize.w$b */
    /* JADX INFO: loaded from: classes5.dex */
    public /* synthetic */ class b extends FunctionReferenceImpl implements Function1<AbstractC27732b, Unit> {
        public b(Object obj) {
            super(1, obj, C27760w.class, "showEffect", "showEffect(Lru/yoomoney/sdk/kassa/payments/tokenize/Tokenize$Effect;)V", 0);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Object obj) {
            AbstractC27732b p2 = (AbstractC27732b) obj;
            Intrinsics.m151744j(p2, "p0");
            C27760w c27760w = (C27760w) this.receiver;
            int i3 = C27760w.f193887h;
            c27760w.getClass();
            InterfaceC27425c interfaceC27425c = null;
            if (p2 instanceof AbstractC27732b.b) {
                InterfaceC27425c interfaceC27425c2 = c27760w.f193889c;
                if (interfaceC27425c2 != null) {
                    interfaceC27425c = interfaceC27425c2;
                } else {
                    Intrinsics.m151734B("router");
                }
                AbstractC27732b.b bVar = (AbstractC27732b.b) p2;
                interfaceC27425c.mo167043b(new AbstractC27426d.d(bVar.f193801a, bVar.f193802b));
            } else if (p2 instanceof AbstractC27732b.c) {
                InterfaceC27425c interfaceC27425c3 = c27760w.f193889c;
                if (interfaceC27425c3 != null) {
                    interfaceC27425c = interfaceC27425c3;
                } else {
                    Intrinsics.m151734B("router");
                }
                interfaceC27425c.mo167043b(new AbstractC27426d.k(((AbstractC27732b.c) p2).f193803a));
            } else if (p2 instanceof AbstractC27732b.a) {
                FragmentKt.m30875b(c27760w, "ru.yoomoney.sdk.kassa.payments.impl.paymentAuth.TOKENIZE_RESULT_KEY", BundleKt.m27422b(TuplesKt.m150704a("ru.yoomoney.sdk.kassa.payments.impl.paymentAuth.TOKENIZE_RESULT_EXTRA", AbstractC27426d.i.a.CANCEL)));
                c27760w.getParentFragmentManager().m31009j1();
                ViewAnimator viewAnimator = c27760w.m167157Q().f192313d;
                Intrinsics.m151743i(viewAnimator, "binding.rootContainer");
                C27270k.m167008a(viewAnimator);
            }
            return Unit.f175455a;
        }
    }

    /* JADX INFO: renamed from: ru.yoomoney.sdk.kassa.payments.tokenize.w$c */
    /* JADX INFO: loaded from: classes7.dex */
    public static final class c extends Lambda implements Function1<Throwable, Unit> {

        /* JADX INFO: renamed from: h */
        public final /* synthetic */ AbstractC27521c f193894h;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(AbstractC27521c abstractC27521c) {
            super(1);
            this.f193894h = abstractC27521c;
        }

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Object obj) {
            Throwable error = (Throwable) obj;
            Intrinsics.m151744j(error, "error");
            C27760w c27760w = C27760w.this;
            C27761x c27761x = new C27761x(c27760w, this.f193894h);
            int i3 = C27760w.f193887h;
            c27760w.m167158R(error, c27761x);
            return Unit.f175455a;
        }
    }

    /* JADX INFO: renamed from: ru.yoomoney.sdk.kassa.payments.tokenize.w$d */
    /* JADX INFO: loaded from: classes4.dex */
    public static final class d extends Lambda implements Function1<OnBackPressedCallback, Unit> {
        public d() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Object obj) {
            OnBackPressedCallback addCallback = (OnBackPressedCallback) obj;
            Intrinsics.m151744j(addCallback, "$this$addCallback");
            C27760w c27760w = C27760w.this;
            int i3 = C27760w.f193887h;
            ViewAnimator viewAnimator = c27760w.m167157Q().f192313d;
            Intrinsics.m151743i(viewAnimator, "binding.rootContainer");
            C27270k.m167008a(viewAnimator);
            C27760w.this.getParentFragmentManager().m31009j1();
            C27760w c27760w2 = C27760w.this;
            c27760w2.getClass();
            FragmentKt.m30875b(c27760w2, "ru.yoomoney.sdk.kassa.payments.impl.paymentAuth.TOKENIZE_RESULT_KEY", BundleKt.m27422b(TuplesKt.m150704a("ru.yoomoney.sdk.kassa.payments.impl.paymentAuth.TOKENIZE_RESULT_EXTRA", AbstractC27426d.i.a.CANCEL)));
            c27760w2.getParentFragmentManager().m31009j1();
            ViewAnimator viewAnimator2 = c27760w2.m167157Q().f192313d;
            Intrinsics.m151743i(viewAnimator2, "binding.rootContainer");
            C27270k.m167008a(viewAnimator2);
            return Unit.f175455a;
        }
    }

    /* JADX INFO: renamed from: ru.yoomoney.sdk.kassa.payments.tokenize.w$e */
    /* JADX INFO: loaded from: classes13.dex */
    public static final class e extends Lambda implements Function2<String, Bundle, Unit> {
        public e() {
            super(2);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            RuntimeViewModel runtimeViewModelM167159S;
            Object obj3;
            Bundle bundle = (Bundle) obj2;
            Intrinsics.m151744j((String) obj, "<anonymous parameter 0>");
            Intrinsics.m151744j(bundle, "bundle");
            C27760w c27760w = C27760w.this;
            Serializable serializable = bundle.getSerializable("ru.yoomoney.sdk.kassa.payments.impl.paymentAuth.PAYMENT_AUTH_RESULT_EXTRA");
            Intrinsics.m151742h(serializable, "null cannot be cast to non-null type ru.yoomoney.sdk.kassa.payments.navigation.Screen.PaymentAuth.PaymentAuthResult");
            int i3 = C27760w.f193887h;
            c27760w.getClass();
            int iOrdinal = ((AbstractC27426d.d.a) serializable).ordinal();
            if (iOrdinal != 0) {
                if (iOrdinal == 1) {
                    runtimeViewModelM167159S = c27760w.m167159S();
                    obj3 = AbstractC27730a.a.f193784a;
                }
                return Unit.f175455a;
            }
            runtimeViewModelM167159S = c27760w.m167159S();
            obj3 = AbstractC27730a.c.f193786a;
            runtimeViewModelM167159S.m167267j(obj3);
            return Unit.f175455a;
        }
    }

    /* JADX INFO: renamed from: ru.yoomoney.sdk.kassa.payments.tokenize.w$f */
    /* JADX INFO: loaded from: classes11.dex */
    @SourceDebugExtension
    public static final class f extends Lambda implements Function0<RuntimeViewModel<AbstractC27733c, AbstractC27730a, AbstractC27732b>> {

        /* JADX INFO: renamed from: g */
        public final /* synthetic */ Fragment f193897g;

        /* JADX INFO: renamed from: h */
        public final /* synthetic */ Function0 f193898h;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public f(Fragment fragment, g gVar) {
            super(0);
            this.f193897g = fragment;
            this.f193898h = gVar;
        }

        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            ViewModelStore viewModelStore = this.f193897g.getViewModelStore();
            Intrinsics.m151743i(viewModelStore, "this.viewModelStore");
            return new YooKassaViewModelProvider(viewModelStore, (ViewModelProvider.Factory) this.f193898h.invoke()).get("TOKENIZE", RuntimeViewModel.class);
        }
    }

    /* JADX INFO: renamed from: ru.yoomoney.sdk.kassa.payments.tokenize.w$g */
    public static final class g extends Lambda implements Function0<ViewModelProvider.Factory> {
        public g() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            ViewModelProvider.Factory factory = C27760w.this.f193888b;
            if (factory != null) {
                return factory;
            }
            Intrinsics.m151734B("viewModelFactory");
            return null;
        }
    }

    /* JADX INFO: renamed from: Q */
    public final C27168f m167157Q() {
        C27168f c27168f = this.f193892g;
        if (c27168f != null) {
            return c27168f;
        }
        throw new IllegalArgumentException("Required value was null.");
    }

    /* JADX INFO: renamed from: R */
    public final void m167158R(Throwable th, Function0 function0) {
        ErrorView errorView = m167157Q().f192311b;
        InterfaceC27259b interfaceC27259b = this.f193890d;
        if (interfaceC27259b == null) {
            Intrinsics.m151734B("errorFormatter");
            interfaceC27259b = null;
        }
        errorView.setErrorText(interfaceC27259b.mo166994a(th));
        m167157Q().f192311b.setErrorButtonListener((Function0<Unit>) function0);
        ViewAnimator viewAnimator = m167157Q().f192313d;
        Intrinsics.m151743i(viewAnimator, "binding.rootContainer");
        ErrorView errorView2 = m167157Q().f192311b;
        Intrinsics.m151743i(errorView2, "binding.errorView");
        C27269j.m167007a(viewAnimator, errorView2);
        LoadingView loadingView = m167157Q().f192312c;
        Intrinsics.m151743i(loadingView, "binding.loadingView");
        ViewGroup.LayoutParams layoutParams = loadingView.getLayoutParams();
        if (layoutParams == null) {
            throw new NullPointerException("null cannot be cast to non-null type android.view.ViewGroup.LayoutParams");
        }
        ViewAnimator viewAnimator2 = m167157Q().f192313d;
        Intrinsics.m151743i(viewAnimator2, "binding.rootContainer");
        layoutParams.height = ViewExtensionsKt.getViewHeight(viewAnimator2);
        loadingView.setLayoutParams(layoutParams);
    }

    /* JADX INFO: renamed from: S */
    public final RuntimeViewModel m167159S() {
        return (RuntimeViewModel) this.f193891f.getValue();
    }

    @Override // androidx.fragment.app.Fragment
    public final void onAttach(Context context) {
        Intrinsics.m151744j(context, "context");
        Intrinsics.m151744j(this, "fragment");
        C27184a c27184a = C27181a.f192358b;
        if (c27184a == null) {
            Intrinsics.m151734B("checkoutComponent");
            c27184a = null;
        }
        this.f193888b = c27184a.m166988a();
        this.f193889c = (InterfaceC27425c) c27184a.f192382d.f192424h.get();
        this.f193890d = (InterfaceC27259b) c27184a.f192382d.f192427k.get();
        super.onAttach(context);
    }

    @Override // androidx.fragment.app.Fragment
    public final View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
        Intrinsics.m151744j(inflater, "inflater");
        View viewInflate = inflater.inflate(R.layout.f191410E, viewGroup, false);
        int i3 = R.id.f191271N;
        ErrorView errorView = (ErrorView) ViewBindings.m41259a(viewInflate, i3);
        if (errorView != null) {
            i3 = R.id.f191304Y;
            LoadingView loadingView = (LoadingView) ViewBindings.m41259a(viewInflate, i3);
            if (loadingView != null) {
                ViewAnimator viewAnimator = (ViewAnimator) viewInflate;
                this.f193892g = new C27168f(viewAnimator, errorView, loadingView, viewAnimator);
                return m167157Q().f192310a;
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(viewInflate.getResources().getResourceName(i3)));
    }

    @Override // androidx.fragment.app.Fragment
    public final void onDestroyView() {
        super.onDestroyView();
        this.f193892g = null;
    }

    @Override // androidx.fragment.app.Fragment
    public final void onViewCreated(View view, Bundle bundle) {
        Intrinsics.m151744j(view, "view");
        super.onViewCreated(view, bundle);
        Bundle arguments = getArguments();
        AbstractC27521c abstractC27521c = arguments != null ? (AbstractC27521c) arguments.getParcelable("tokenizeInputModel") : null;
        if (abstractC27521c == null) {
            throw new IllegalArgumentException("Required value was null.");
        }
        Intrinsics.m151743i(abstractC27521c, "requireNotNull(arguments…l>(\"tokenizeInputModel\"))");
        RuntimeViewModel runtimeViewModelM167159S = m167159S();
        LifecycleOwner viewLifecycleOwner = getViewLifecycleOwner();
        Intrinsics.m151743i(viewLifecycleOwner, "viewLifecycleOwner");
        CodeKt.m167214j(runtimeViewModelM167159S, viewLifecycleOwner, new a(this), new b(this), new c(abstractC27521c));
        OnBackPressedDispatcher onBackPressedDispatcher = requireActivity().getOnBackPressedDispatcher();
        Intrinsics.m151743i(onBackPressedDispatcher, "requireActivity().onBackPressedDispatcher");
        OnBackPressedDispatcherKt.m331b(onBackPressedDispatcher, this, false, new d(), 2, null);
        FragmentKt.m30876c(this, "ru.yoomoney.sdk.kassa.payments.impl.paymentAuth.PAYMENT_AUTH_RESULT_KEY", new e());
        m167159S().m167267j(new AbstractC27730a.d(abstractC27521c));
    }
}
