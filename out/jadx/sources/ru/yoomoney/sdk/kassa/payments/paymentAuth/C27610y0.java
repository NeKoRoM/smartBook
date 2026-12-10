package ru.yoomoney.sdk.kassa.payments.paymentAuth;

import android.content.Context;
import android.os.Bundle;
import android.os.CountDownTimer;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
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
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import org.threeten.p424bp.Duration;
import ru.yoomoney.sdk.gui.utils.extensions.ViewExtensions;
import ru.yoomoney.sdk.gui.widget.ConfirmCodeInputView;
import ru.yoomoney.sdk.gui.widget.text.TextCaption2View;
import ru.yoomoney.sdk.gui.widget.text.TextTitle1View;
import ru.yoomoney.sdk.kassa.payments.R;
import ru.yoomoney.sdk.kassa.payments.checkoutParameters.Amount;
import ru.yoomoney.sdk.kassa.payments.databinding.C27166d;
import ru.yoomoney.sdk.kassa.payments.errorFormatter.InterfaceC27259b;
import ru.yoomoney.sdk.kassa.payments.extensions.C27269j;
import ru.yoomoney.sdk.kassa.payments.extensions.C27270k;
import ru.yoomoney.sdk.kassa.payments.model.AbstractC27374e;
import ru.yoomoney.sdk.kassa.payments.model.EnumC27372d;
import ru.yoomoney.sdk.kassa.payments.navigation.AbstractC27426d;
import ru.yoomoney.sdk.kassa.payments.navigation.InterfaceC27425c;
import ru.yoomoney.sdk.kassa.payments.p469di.C27181a;
import ru.yoomoney.sdk.kassa.payments.p469di.component.C27184a;
import ru.yoomoney.sdk.kassa.payments.p472ui.DialogTopBar;
import ru.yoomoney.sdk.kassa.payments.p472ui.FlatButtonView;
import ru.yoomoney.sdk.kassa.payments.p472ui.MainDialogFragment;
import ru.yoomoney.sdk.kassa.payments.p472ui.SharedElementTransitionUtilsKt;
import ru.yoomoney.sdk.kassa.payments.p472ui.view.ErrorView;
import ru.yoomoney.sdk.kassa.payments.p472ui.view.LoadingView;
import ru.yoomoney.sdk.march.CodeKt;
import ru.yoomoney.sdk.march.RuntimeViewModel;

/* JADX INFO: renamed from: ru.yoomoney.sdk.kassa.payments.paymentAuth.y0 */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m150670d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0000\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, m150671d2 = {"Lru/yoomoney/sdk/kassa/payments/paymentAuth/y0;", "Landroidx/fragment/app/Fragment;", "<init>", "()V", "library_metricaRealRelease"}, m150672k = 1, m150673mv = {1, 8, 0})
@SourceDebugExtension
public final class C27610y0 extends Fragment {

    /* JADX INFO: renamed from: k */
    public static final /* synthetic */ int f193418k = 0;

    /* JADX INFO: renamed from: b */
    public ViewModelProvider.Factory f193419b;

    /* JADX INFO: renamed from: c */
    public InterfaceC27425c f193420c;

    /* JADX INFO: renamed from: d */
    public InterfaceC27259b f193421d;

    /* JADX INFO: renamed from: f */
    public CountDownTimer f193422f;

    /* JADX INFO: renamed from: g */
    public final Lazy f193423g = LazyKt.m150666b(new g(this, new h()));

    /* JADX INFO: renamed from: h */
    public final Lazy f193424h = LazyKt.m150666b(new a());

    /* JADX INFO: renamed from: i */
    public final Lazy f193425i = LazyKt.m150666b(new b());

    /* JADX INFO: renamed from: j */
    public C27166d f193426j;

    /* JADX INFO: renamed from: ru.yoomoney.sdk.kassa.payments.paymentAuth.y0$a */
    /* JADX INFO: loaded from: classes3.dex */
    public static final class a extends Lambda implements Function0<Amount> {
        public a() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            Bundle arguments = C27610y0.this.getArguments();
            Amount amount = arguments != null ? (Amount) arguments.getParcelable("ru.yoomoney.sdk.kassa.payments.impl.paymentAuth.AMOUNT_KEY") : null;
            Amount amount2 = amount instanceof Amount ? amount : null;
            if (amount2 != null) {
                return amount2;
            }
            throw new IllegalStateException("AMOUNT_KEY should be passed");
        }
    }

    /* JADX INFO: renamed from: ru.yoomoney.sdk.kassa.payments.paymentAuth.y0$b */
    /* JADX INFO: loaded from: classes13.dex */
    public static final class b extends Lambda implements Function0<Boolean> {
        public b() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            Bundle arguments = C27610y0.this.getArguments();
            if (arguments != null) {
                return Boolean.valueOf(arguments.getBoolean("ru.yoomoney.sdk.kassa.payments.impl.paymentAuth.LINK_WALLET_KEY"));
            }
            throw new IllegalStateException("LINK_WALLET_KEY should be passed");
        }
    }

    /* JADX INFO: renamed from: ru.yoomoney.sdk.kassa.payments.paymentAuth.y0$c */
    /* JADX INFO: loaded from: classes14.dex */
    public static final class c extends Lambda implements Function1<OnBackPressedCallback, Unit> {
        public c() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Object obj) {
            OnBackPressedCallback addCallback = (OnBackPressedCallback) obj;
            Intrinsics.m151744j(addCallback, "$this$addCallback");
            C27610y0 c27610y0 = C27610y0.this;
            AbstractC27426d.d.a aVar = AbstractC27426d.d.a.CANCEL;
            int i3 = C27610y0.f193418k;
            c27610y0.m167105U(aVar);
            return Unit.f175455a;
        }
    }

    /* JADX INFO: renamed from: ru.yoomoney.sdk.kassa.payments.paymentAuth.y0$d */
    public /* synthetic */ class d extends FunctionReferenceImpl implements Function1<AbstractC27571k, Unit> {
        public d(Object obj) {
            super(1, obj, C27610y0.class, "showState", "showState(Lru/yoomoney/sdk/kassa/payments/paymentAuth/PaymentAuth$State;)V", 0);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Object obj) {
            int i3;
            AbstractC27571k p2 = (AbstractC27571k) obj;
            Intrinsics.m151744j(p2, "p0");
            C27610y0 c27610y0 = (C27610y0) this.receiver;
            int i4 = C27610y0.f193418k;
            c27610y0.getClass();
            if (p2 instanceof AbstractC27571k.d) {
                ViewAnimator viewAnimator = c27610y0.m167102Q().f192303h;
                Intrinsics.m151743i(viewAnimator, "binding.rootContainer");
                LoadingView loadingView = c27610y0.m167102Q().f192301f;
                Intrinsics.m151743i(loadingView, "binding.loadingView");
                C27269j.m167007a(viewAnimator, loadingView);
            } else if (p2 instanceof AbstractC27571k.f) {
                c27610y0.m167104S(((AbstractC27571k.f) p2).f193330a, new C27535c1(c27610y0));
            } else if (p2 instanceof AbstractC27571k.a) {
                c27610y0.m167106V((AbstractC27571k.a) p2);
            } else if (p2 instanceof AbstractC27571k.b) {
                AbstractC27571k.b bVar = (AbstractC27571k.b) p2;
                c27610y0.m167102Q().f192297b.setText("");
                c27610y0.m167103R(bVar.f193323a, bVar.f193324b);
                c27610y0.m167102Q().f192302g.showProgress(true);
                FrameLayout frameLayout = c27610y0.m167102Q().f192306k;
                Intrinsics.m151743i(frameLayout, "binding.touchInterceptor");
                ViewExtensions.m166279i(frameLayout);
                c27610y0.m167108Y();
            } else if (p2 instanceof AbstractC27571k.c) {
                AbstractC27571k.c cVar = (AbstractC27571k.c) p2;
                AbstractC27374e.e eVar = cVar.f193326b;
                String str = cVar.f193325a;
                C27166d c27166dM167102Q = c27610y0.m167102Q();
                ViewAnimator rootContainer = c27166dM167102Q.f192303h;
                Intrinsics.m151743i(rootContainer, "rootContainer");
                LinearLayout contentView = c27166dM167102Q.f192299d;
                Intrinsics.m151743i(contentView, "contentView");
                C27269j.m167007a(rootContainer, contentView);
                c27166dM167102Q.f192297b.setText(c27610y0.getString(R.string.f191511g0));
                c27166dM167102Q.f192298c.setOnValueChangedListener(null);
                TextTitle1View textTitle1View = c27166dM167102Q.f192304i;
                EnumC27372d enumC27372dM167030a = eVar.m167030a();
                Context context = c27610y0.requireContext();
                Intrinsics.m151743i(context, "requireContext()");
                Intrinsics.m151744j(enumC27372dM167030a, "<this>");
                Intrinsics.m151744j(context, "context");
                int iOrdinal = enumC27372dM167030a.ordinal();
                if (iOrdinal == 0) {
                    i3 = R.string.f191472F;
                } else if (iOrdinal == 1) {
                    i3 = R.string.f191474G;
                } else if (iOrdinal == 2) {
                    i3 = R.string.f191470E;
                } else {
                    if (iOrdinal != 3) {
                        throw new IllegalArgumentException("AuthType " + enumC27372dM167030a + " can not be used");
                    }
                    i3 = R.string.f191468D;
                }
                CharSequence text = context.getText(i3);
                Intrinsics.m151743i(text, "context.getText(when (th…this can not be used\")\n})");
                textTitle1View.setText(text);
                c27166dM167102Q.f192298c.setEnabled(false);
                c27166dM167102Q.f192298c.setMaxLength(eVar.f192728b);
                c27166dM167102Q.f192298c.setValue(str);
                c27166dM167102Q.f192298c.setFocusable(false);
                c27166dM167102Q.f192298c.setFocusableInTouchMode(false);
                ConfirmCodeInputView confirmCode = c27166dM167102Q.f192298c;
                Intrinsics.m151743i(confirmCode, "confirmCode");
                C27270k.m167008a(confirmCode);
                c27166dM167102Q.f192302g.showProgress(false);
                FrameLayout touchInterceptor = c27166dM167102Q.f192306k;
                Intrinsics.m151743i(touchInterceptor, "touchInterceptor");
                ViewExtensions.m166275e(touchInterceptor);
                c27610y0.m167108Y();
            } else if (p2 instanceof AbstractC27571k.e) {
                c27610y0.m167104S(((AbstractC27571k.e) p2).f193329b, new C27538d1(c27610y0, p2));
            }
            return Unit.f175455a;
        }
    }

    /* JADX INFO: renamed from: ru.yoomoney.sdk.kassa.payments.paymentAuth.y0$e */
    /* JADX INFO: loaded from: classes5.dex */
    public /* synthetic */ class e extends FunctionReferenceImpl implements Function1<AbstractC27568j, Unit> {
        public e(Object obj) {
            super(1, obj, C27610y0.class, "showEffect", "showEffect(Lru/yoomoney/sdk/kassa/payments/paymentAuth/PaymentAuth$Effect;)V", 0);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Object obj) {
            String string;
            Integer num;
            int i3;
            AbstractC27568j p2 = (AbstractC27568j) obj;
            Intrinsics.m151744j(p2, "p0");
            C27610y0 c27610y0 = (C27610y0) this.receiver;
            int i4 = C27610y0.f193418k;
            c27610y0.getClass();
            if (p2 instanceof AbstractC27568j.a) {
                TextCaption2View textCaption2View = c27610y0.m167102Q().f192297b;
                Intrinsics.m151743i(textCaption2View, "binding.codeConfirmError");
                ViewExtensions.m166279i(textCaption2View);
                AbstractC27568j.a aVar = (AbstractC27568j.a) p2;
                Integer num2 = aVar.f193318a;
                if (num2 == null || (num = aVar.f193319b) == null) {
                    string = c27610y0.getString(R.string.f191515i0);
                } else {
                    if (num.intValue() == num2.intValue() - 1) {
                        i3 = R.string.f191517j0;
                    } else if (num.intValue() == 0) {
                        i3 = R.string.f191511g0;
                    } else {
                        string = c27610y0.getString(R.string.f191519k0, aVar.f193319b);
                    }
                    string = c27610y0.getString(i3);
                }
                Intrinsics.m151743i(string, "if (effect.attemptsCount…wrong_code)\n            }");
                c27610y0.m167102Q().f192297b.setText(string);
            } else {
                if (!(p2 instanceof AbstractC27568j.b)) {
                    throw new NoWhenBranchMatchedException();
                }
                c27610y0.m167105U(AbstractC27426d.d.a.SUCCESS);
            }
            return Unit.f175455a;
        }
    }

    /* JADX INFO: renamed from: ru.yoomoney.sdk.kassa.payments.paymentAuth.y0$f */
    /* JADX INFO: loaded from: classes11.dex */
    public static final class f extends Lambda implements Function1<Throwable, Unit> {
        public f() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Object obj) {
            Throwable it = (Throwable) obj;
            Intrinsics.m151744j(it, "it");
            C27610y0 c27610y0 = C27610y0.this;
            C27612z0 c27612z0 = new C27612z0(c27610y0);
            int i3 = C27610y0.f193418k;
            c27610y0.m167104S(it, c27612z0);
            return Unit.f175455a;
        }
    }

    /* JADX INFO: renamed from: ru.yoomoney.sdk.kassa.payments.paymentAuth.y0$g */
    /* JADX INFO: loaded from: classes.dex */
    @SourceDebugExtension
    public static final class g extends Lambda implements Function0<RuntimeViewModel<AbstractC27571k, AbstractC27565i, AbstractC27568j>> {

        /* JADX INFO: renamed from: g */
        public final /* synthetic */ Fragment f193431g;

        /* JADX INFO: renamed from: h */
        public final /* synthetic */ Function0 f193432h;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public g(Fragment fragment, h hVar) {
            super(0);
            this.f193431g = fragment;
            this.f193432h = hVar;
        }

        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            ViewModelStore viewModelStore = this.f193431g.getViewModelStore();
            Intrinsics.m151743i(viewModelStore, "this.viewModelStore");
            return new YooKassaViewModelProvider(viewModelStore, (ViewModelProvider.Factory) this.f193432h.invoke()).get("PAYMENT_AUTH", RuntimeViewModel.class);
        }
    }

    /* JADX INFO: renamed from: ru.yoomoney.sdk.kassa.payments.paymentAuth.y0$h */
    /* JADX INFO: loaded from: classes3.dex */
    public static final class h extends Lambda implements Function0<ViewModelProvider.Factory> {
        public h() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            ViewModelProvider.Factory factory = C27610y0.this.f193419b;
            if (factory != null) {
                return factory;
            }
            Intrinsics.m151734B("viewModelFactory");
            return null;
        }
    }

    /* JADX INFO: renamed from: T */
    public static final void m167100T(Function0 action, View view) {
        Intrinsics.m151744j(action, "$action");
        action.invoke();
    }

    /* JADX INFO: renamed from: W */
    public static final void m167101W(C27610y0 this$0, View view) {
        Intrinsics.m151744j(this$0, "this$0");
        this$0.m167102Q().f192297b.setText("");
        this$0.m167107X().m167267j(new AbstractC27565i.h((Amount) this$0.f193424h.getValue(), ((Boolean) this$0.f193425i.getValue()).booleanValue()));
    }

    /* JADX INFO: renamed from: Q */
    public final C27166d m167102Q() {
        C27166d c27166d = this.f193426j;
        if (c27166d != null) {
            return c27166d;
        }
        throw new IllegalArgumentException("Required value was null.");
    }

    /* JADX INFO: renamed from: R */
    public final void m167103R(String str, AbstractC27374e.e eVar) {
        int i3;
        C27166d c27166dM167102Q = m167102Q();
        ViewAnimator rootContainer = c27166dM167102Q.f192303h;
        Intrinsics.m151743i(rootContainer, "rootContainer");
        LinearLayout contentView = c27166dM167102Q.f192299d;
        Intrinsics.m151743i(contentView, "contentView");
        C27269j.m167007a(rootContainer, contentView);
        TextTitle1View textTitle1View = c27166dM167102Q.f192304i;
        EnumC27372d enumC27372dM167030a = eVar.m167030a();
        Context context = requireContext();
        Intrinsics.m151743i(context, "requireContext()");
        Intrinsics.m151744j(enumC27372dM167030a, "<this>");
        Intrinsics.m151744j(context, "context");
        int iOrdinal = enumC27372dM167030a.ordinal();
        if (iOrdinal == 0) {
            i3 = R.string.f191472F;
        } else if (iOrdinal == 1) {
            i3 = R.string.f191474G;
        } else if (iOrdinal == 2) {
            i3 = R.string.f191470E;
        } else {
            if (iOrdinal != 3) {
                throw new IllegalArgumentException("AuthType " + enumC27372dM167030a + " can not be used");
            }
            i3 = R.string.f191468D;
        }
        CharSequence text = context.getText(i3);
        Intrinsics.m151743i(text, "context.getText(when (th…this can not be used\")\n})");
        textTitle1View.setText(text);
        c27166dM167102Q.f192298c.setEnabled(true);
        c27166dM167102Q.f192298c.setMaxLength(eVar.f192728b);
        c27166dM167102Q.f192298c.setFocusable(true);
        c27166dM167102Q.f192298c.setFocusableInTouchMode(true);
        c27166dM167102Q.f192298c.requestFocus();
        ConfirmCodeInputView confirmCode = c27166dM167102Q.f192298c;
        Intrinsics.m151743i(confirmCode, "confirmCode");
        C27270k.m167011d(confirmCode);
        if (str != null) {
            c27166dM167102Q.f192298c.setValue(str);
        }
        c27166dM167102Q.f192298c.setOnValueChangedListener(new C27532b1(c27166dM167102Q, eVar, this));
        m167108Y();
    }

    /* JADX INFO: renamed from: S */
    public final void m167104S(Throwable th, final Function0 function0) {
        ErrorView errorView = m167102Q().f192300e;
        InterfaceC27259b interfaceC27259b = this.f193421d;
        if (interfaceC27259b == null) {
            Intrinsics.m151734B("errorFormatter");
            interfaceC27259b = null;
        }
        errorView.setErrorText(interfaceC27259b.mo166994a(th));
        m167102Q().f192300e.setErrorButtonListener(new View.OnClickListener() { // from class: ru.yoomoney.sdk.kassa.payments.paymentAuth.t1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                C27610y0.m167100T(function0, view);
            }
        });
        ViewAnimator viewAnimator = m167102Q().f192303h;
        Intrinsics.m151743i(viewAnimator, "binding.rootContainer");
        ErrorView errorView2 = m167102Q().f192300e;
        Intrinsics.m151743i(errorView2, "binding.errorView");
        C27269j.m167007a(viewAnimator, errorView2);
        m167108Y();
    }

    /* JADX INFO: renamed from: U */
    public final void m167105U(AbstractC27426d.d.a aVar) {
        FragmentKt.m30875b(this, "ru.yoomoney.sdk.kassa.payments.impl.paymentAuth.PAYMENT_AUTH_RESULT_KEY", BundleKt.m27422b(TuplesKt.m150704a("ru.yoomoney.sdk.kassa.payments.impl.paymentAuth.PAYMENT_AUTH_RESULT_EXTRA", aVar)));
        getParentFragmentManager().m31009j1();
        ViewAnimator viewAnimator = m167102Q().f192303h;
        Intrinsics.m151743i(viewAnimator, "binding.rootContainer");
        C27270k.m167008a(viewAnimator);
    }

    /* JADX INFO: renamed from: V */
    public final void m167106V(AbstractC27571k.a aVar) {
        m167103R(null, aVar.f193322a);
        Duration durationOfSeconds = Duration.ofSeconds(aVar.f193322a.f192727a);
        Intrinsics.m151743i(durationOfSeconds, "ofSeconds(inputCode.data…SessionTimeLeft.toLong())");
        CountDownTimer countDownTimer = this.f193422f;
        if (countDownTimer != null) {
            countDownTimer.cancel();
        }
        m167102Q().f192302g.setEnabled(false);
        this.f193422f = new CountDownTimerC27555e1(this, durationOfSeconds.toMillis()).start();
        m167102Q().f192302g.showProgress(false);
        FrameLayout frameLayout = m167102Q().f192306k;
        Intrinsics.m151743i(frameLayout, "binding.touchInterceptor");
        ViewExtensions.m166275e(frameLayout);
        m167102Q().f192302g.setOnClickListener(new View.OnClickListener() { // from class: ru.yoomoney.sdk.kassa.payments.paymentAuth.s1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                C27610y0.m167101W(this.f193390b, view);
            }
        });
        m167108Y();
    }

    /* JADX INFO: renamed from: X */
    public final RuntimeViewModel m167107X() {
        return (RuntimeViewModel) this.f193423g.getValue();
    }

    /* JADX INFO: renamed from: Y */
    public final void m167108Y() {
        Context contextRequireContext = requireContext();
        Intrinsics.m151743i(contextRequireContext, "requireContext()");
        Intrinsics.m151744j(contextRequireContext, "<this>");
        if (contextRequireContext.getResources().getConfiguration().orientation == 2) {
            ViewAnimator viewAnimator = m167102Q().f192303h;
            Intrinsics.m151743i(viewAnimator, "binding.rootContainer");
            SharedElementTransitionUtilsKt.resumePostponedTransition(this, viewAnimator);
        }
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
        this.f193419b = c27184a.m166988a();
        this.f193420c = (InterfaceC27425c) c27184a.f192382d.f192424h.get();
        this.f193421d = (InterfaceC27259b) c27184a.f192382d.f192427k.get();
        super.onAttach(context);
    }

    @Override // androidx.fragment.app.Fragment
    public final View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
        Intrinsics.m151744j(inflater, "inflater");
        View viewInflate = getLayoutInflater().inflate(R.layout.f191408C, viewGroup, false);
        int i3 = R.id.f191394w;
        TextCaption2View textCaption2View = (TextCaption2View) ViewBindings.m41259a(viewInflate, i3);
        if (textCaption2View != null) {
            i3 = R.id.f191397x;
            ConfirmCodeInputView confirmCodeInputView = (ConfirmCodeInputView) ViewBindings.m41259a(viewInflate, i3);
            if (confirmCodeInputView != null) {
                i3 = R.id.f191238C;
                LinearLayout linearLayout = (LinearLayout) ViewBindings.m41259a(viewInflate, i3);
                if (linearLayout != null) {
                    i3 = R.id.f191271N;
                    ErrorView errorView = (ErrorView) ViewBindings.m41259a(viewInflate, i3);
                    if (errorView != null) {
                        i3 = R.id.f191304Y;
                        LoadingView loadingView = (LoadingView) ViewBindings.m41259a(viewInflate, i3);
                        if (loadingView != null) {
                            i3 = R.id.f191351k0;
                            FlatButtonView flatButtonView = (FlatButtonView) ViewBindings.m41259a(viewInflate, i3);
                            if (flatButtonView != null) {
                                ViewAnimator viewAnimator = (ViewAnimator) viewInflate;
                                i3 = R.id.f191325d2;
                                TextTitle1View textTitle1View = (TextTitle1View) ViewBindings.m41259a(viewInflate, i3);
                                if (textTitle1View != null) {
                                    i3 = R.id.f191345i2;
                                    DialogTopBar dialogTopBar = (DialogTopBar) ViewBindings.m41259a(viewInflate, i3);
                                    if (dialogTopBar != null) {
                                        i3 = R.id.f191349j2;
                                        FrameLayout frameLayout = (FrameLayout) ViewBindings.m41259a(viewInflate, i3);
                                        if (frameLayout != null) {
                                            this.f193426j = new C27166d(viewAnimator, textCaption2View, confirmCodeInputView, linearLayout, errorView, loadingView, flatButtonView, viewAnimator, textTitle1View, dialogTopBar, frameLayout);
                                            return m167102Q().f192296a;
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(viewInflate.getResources().getResourceName(i3)));
    }

    @Override // androidx.fragment.app.Fragment
    public final void onDestroy() {
        super.onDestroy();
        CountDownTimer countDownTimer = this.f193422f;
        if (countDownTimer != null) {
            countDownTimer.cancel();
        }
    }

    @Override // androidx.fragment.app.Fragment
    public final void onDestroyView() {
        super.onDestroyView();
        this.f193426j = null;
    }

    @Override // androidx.fragment.app.Fragment
    public final void onViewCreated(View view, Bundle bundle) {
        Intrinsics.m151744j(view, "view");
        super.onViewCreated(view, bundle);
        m167102Q().f192305j.setTitle(" ");
        m167102Q().f192305j.onBackButton(new C27529a1(this));
        OnBackPressedDispatcher onBackPressedDispatcher = requireActivity().getOnBackPressedDispatcher();
        Intrinsics.m151743i(onBackPressedDispatcher, "requireActivity().onBackPressedDispatcher");
        OnBackPressedDispatcherKt.m331b(onBackPressedDispatcher, this, false, new c(), 2, null);
        RuntimeViewModel runtimeViewModelM167107X = m167107X();
        LifecycleOwner viewLifecycleOwner = getViewLifecycleOwner();
        Intrinsics.m151743i(viewLifecycleOwner, "viewLifecycleOwner");
        CodeKt.m167214j(runtimeViewModelM167107X, viewLifecycleOwner, new d(this), new e(this), new f());
        m167107X().m167267j(new AbstractC27565i.h((Amount) this.f193424h.getValue(), ((Boolean) this.f193425i.getValue()).booleanValue()));
        if (bundle != null) {
            requireActivity().setResult(0);
            Fragment parentFragment = getParentFragment();
            MainDialogFragment mainDialogFragment = parentFragment instanceof MainDialogFragment ? (MainDialogFragment) parentFragment : null;
            if (mainDialogFragment != null) {
                mainDialogFragment.dismiss();
            }
        }
    }
}
