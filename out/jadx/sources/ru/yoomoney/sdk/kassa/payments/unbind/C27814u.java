package ru.yoomoney.sdk.kassa.payments.unbind;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewPropertyAnimator;
import android.widget.LinearLayout;
import android.widget.ViewAnimator;
import androidx.core.content.ContextCompat;
import androidx.core.os.BundleKt;
import androidx.core.widget.NestedScrollView;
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
import com.google.android.gms.drive.DriveFile;
import java.io.Serializable;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import ru.yoomoney.sdk.gui.widget.button.PrimaryButtonView;
import ru.yoomoney.sdk.kassa.payments.R;
import ru.yoomoney.sdk.kassa.payments.contract.SavePaymentMethodInfoActivity;
import ru.yoomoney.sdk.kassa.payments.databinding.C27169g;
import ru.yoomoney.sdk.kassa.payments.extensions.C27270k;
import ru.yoomoney.sdk.kassa.payments.metrics.InterfaceC27313f0;
import ru.yoomoney.sdk.kassa.payments.model.C27421y;
import ru.yoomoney.sdk.kassa.payments.model.LinkedCard;
import ru.yoomoney.sdk.kassa.payments.navigation.AbstractC27426d;
import ru.yoomoney.sdk.kassa.payments.navigation.InterfaceC27425c;
import ru.yoomoney.sdk.kassa.payments.p469di.C27181a;
import ru.yoomoney.sdk.kassa.payments.p469di.component.C27184a;
import ru.yoomoney.sdk.kassa.payments.p472ui.DialogTopBar;
import ru.yoomoney.sdk.kassa.payments.p472ui.SharedElementTransitionUtilsKt;
import ru.yoomoney.sdk.kassa.payments.p472ui.view.BankCardView;
import ru.yoomoney.sdk.kassa.payments.p472ui.view.InformerView;
import ru.yoomoney.sdk.march.CodeKt;
import ru.yoomoney.sdk.march.RuntimeViewModel;

/* JADX INFO: renamed from: ru.yoomoney.sdk.kassa.payments.unbind.u */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m150670d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0000\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, m150671d2 = {"Lru/yoomoney/sdk/kassa/payments/unbind/u;", "Landroidx/fragment/app/Fragment;", "<init>", "()V", "library_metricaRealRelease"}, m150672k = 1, m150673mv = {1, 8, 0})
@SourceDebugExtension
public final class C27814u extends Fragment {

    /* JADX INFO: renamed from: i */
    public static final /* synthetic */ int f193991i = 0;

    /* JADX INFO: renamed from: b */
    public ViewModelProvider.Factory f193992b;

    /* JADX INFO: renamed from: c */
    public InterfaceC27425c f193993c;

    /* JADX INFO: renamed from: d */
    public InterfaceC27313f0 f193994d;

    /* JADX INFO: renamed from: f */
    public ViewPropertyAnimator f193995f;

    /* JADX INFO: renamed from: g */
    public final Lazy f193996g = LazyKt.m150666b(new e(this, new f()));

    /* JADX INFO: renamed from: h */
    public C27169g f193997h;

    /* JADX INFO: renamed from: ru.yoomoney.sdk.kassa.payments.unbind.u$a */
    /* JADX INFO: loaded from: classes12.dex */
    public static final class a extends Lambda implements Function1<OnBackPressedCallback, Unit> {
        public a() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Object obj) {
            OnBackPressedCallback addCallback = (OnBackPressedCallback) obj;
            Intrinsics.m151744j(addCallback, "$this$addCallback");
            C27814u c27814u = C27814u.this;
            int i3 = C27814u.f193991i;
            c27814u.m167181R();
            return Unit.f175455a;
        }
    }

    /* JADX INFO: renamed from: ru.yoomoney.sdk.kassa.payments.unbind.u$b */
    /* JADX INFO: loaded from: classes10.dex */
    public /* synthetic */ class b extends FunctionReferenceImpl implements Function1<AbstractC27812s, Unit> {
        public b(Object obj) {
            super(1, obj, C27814u.class, "showState", "showState(Lru/yoomoney/sdk/kassa/payments/unbind/UnbindCard$State;)V", 0);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Object obj) {
            AbstractC27812s p2 = (AbstractC27812s) obj;
            Intrinsics.m151744j(p2, "p0");
            C27814u c27814u = (C27814u) this.receiver;
            int i3 = C27814u.f193991i;
            c27814u.getClass();
            if (!(p2 instanceof AbstractC27812s.c)) {
                if (p2 instanceof AbstractC27812s.a) {
                    AbstractC27812s.a aVar = (AbstractC27812s.a) p2;
                    ViewAnimator viewAnimator = c27814u.m167183V().f192317d;
                    Intrinsics.m151743i(viewAnimator, "binding.rootContainer");
                    ViewGroup.LayoutParams layoutParams = viewAnimator.getLayoutParams();
                    if (layoutParams == null) {
                        throw new NullPointerException("null cannot be cast to non-null type android.view.ViewGroup.LayoutParams");
                    }
                    layoutParams.height = -1;
                    viewAnimator.setLayoutParams(layoutParams);
                    ViewAnimator viewAnimator2 = c27814u.m167183V().f192317d;
                    Intrinsics.m151743i(viewAnimator2, "binding.rootContainer");
                    SharedElementTransitionUtilsKt.resumePostponedTransition(c27814u, viewAnimator2);
                    C27421y c27421y = aVar.f193985a;
                    String str = c27421y.f192817d + "••••••" + c27421y.f192816c;
                    String string = c27814u.getString(R.string.f191495X);
                    Intrinsics.m151743i(string, "getString(R.string.ym_linked_card)");
                    BankCardView bankCardView = c27814u.m167183V().f192315b;
                    bankCardView.setChangeCardAvailable(false);
                    bankCardView.showBankLogo(str);
                    bankCardView.setCardData(str, string);
                    bankCardView.hideAdditionalInfo();
                    c27814u.m167182S(c27421y.f192815b, false);
                    String str2 = c27421y.f192816c;
                    c27814u.m167183V().f192318e.setTitle("•••• " + str2);
                    c27814u.m167183V().f192318e.onBackButton(new C27815v(c27814u));
                    c27814u.m167183V().f192316c.setMessageText(c27814u.getString(R.string.f191494W));
                    c27814u.m167183V().f192316c.setActionText(c27814u.getString(R.string.f191492U));
                    InformerView informerView = c27814u.m167183V().f192316c;
                    Intrinsics.m151743i(informerView, "binding.informerView");
                    ViewGroup.LayoutParams layoutParams2 = informerView.getLayoutParams();
                    if (layoutParams2 == null) {
                        throw new NullPointerException("null cannot be cast to non-null type android.view.ViewGroup.LayoutParams");
                    }
                    layoutParams2.height = c27814u.getResources().getDimensionPixelSize(R.dimen.f191147f);
                    informerView.setLayoutParams(layoutParams2);
                    c27814u.m167183V().f192316c.setActionClickListener(c27814u.m167180Q(R.string.f191491T, R.string.f191490S, false));
                    c27814u.m167184W();
                } else if (p2 instanceof AbstractC27812s.d) {
                    c27814u.m167183V().f192319f.showProgress(true);
                } else if (p2 instanceof AbstractC27812s.b) {
                    AbstractC27812s.b bVar = (AbstractC27812s.b) p2;
                    ViewAnimator viewAnimator3 = c27814u.m167183V().f192317d;
                    Intrinsics.m151743i(viewAnimator3, "binding.rootContainer");
                    ViewGroup.LayoutParams layoutParams3 = viewAnimator3.getLayoutParams();
                    if (layoutParams3 == null) {
                        throw new NullPointerException("null cannot be cast to non-null type android.view.ViewGroup.LayoutParams");
                    }
                    layoutParams3.height = -1;
                    viewAnimator3.setLayoutParams(layoutParams3);
                    ViewAnimator viewAnimator4 = c27814u.m167183V().f192317d;
                    Intrinsics.m151743i(viewAnimator4, "binding.rootContainer");
                    SharedElementTransitionUtilsKt.resumePostponedTransition(c27814u, viewAnimator4);
                    LinkedCard linkedCard = bVar.f193986a;
                    String pan = linkedCard.getPan();
                    String string2 = c27814u.getString(R.string.f191497Z);
                    Intrinsics.m151743i(string2, "getString(R.string.ym_linked_wallet_card)");
                    BankCardView bankCardView2 = c27814u.m167183V().f192315b;
                    bankCardView2.setChangeCardAvailable(false);
                    bankCardView2.showBankLogo(pan);
                    bankCardView2.setCardData(pan, string2);
                    bankCardView2.hideAdditionalInfo();
                    c27814u.m167182S(linkedCard.getCardId(), true);
                    String strF1 = StringsKt.m158070F1(linkedCard.getPan(), 4);
                    c27814u.m167183V().f192318e.setTitle("•••• " + strF1);
                    c27814u.m167183V().f192318e.onBackButton(new C27815v(c27814u));
                    c27814u.m167183V().f192316c.setMessageText(c27814u.getString(R.string.f191493V));
                    c27814u.m167183V().f192316c.setActionText(c27814u.getString(R.string.f191492U));
                    InformerView informerView2 = c27814u.m167183V().f192316c;
                    Intrinsics.m151743i(informerView2, "binding.informerView");
                    ViewGroup.LayoutParams layoutParams4 = informerView2.getLayoutParams();
                    if (layoutParams4 == null) {
                        throw new NullPointerException("null cannot be cast to non-null type android.view.ViewGroup.LayoutParams");
                    }
                    layoutParams4.height = c27814u.getResources().getDimensionPixelSize(R.dimen.f191148g);
                    informerView2.setLayoutParams(layoutParams4);
                    c27814u.m167183V().f192316c.setActionClickListener(c27814u.m167180Q(R.string.f191489R, R.string.f191488Q, true));
                    c27814u.m167184W();
                }
            }
            return Unit.f175455a;
        }
    }

    /* JADX INFO: renamed from: ru.yoomoney.sdk.kassa.payments.unbind.u$c */
    /* JADX INFO: loaded from: classes9.dex */
    public /* synthetic */ class c extends FunctionReferenceImpl implements Function1<AbstractC27811r, Unit> {
        public c(Object obj) {
            super(1, obj, C27814u.class, "showEffect", "showEffect(Lru/yoomoney/sdk/kassa/payments/unbind/UnbindCard$Effect;)V", 0);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Object obj) {
            AbstractC27811r p2 = (AbstractC27811r) obj;
            Intrinsics.m151744j(p2, "p0");
            C27814u c27814u = (C27814u) this.receiver;
            int i3 = C27814u.f193991i;
            c27814u.getClass();
            if (p2 instanceof AbstractC27811r.a) {
                FragmentKt.m30875b(c27814u, "ru.yoomoney.sdk.kassa.payments.impl.paymentAuth.UNBIND_CARD_RESULT_KEY", BundleKt.m27422b(TuplesKt.m150704a("ru.yoomoney.sdk.kassa.payments.impl.paymentAuth.UNBIND_CARD_RESULT_EXTRA", new AbstractC27426d.l.a(((AbstractC27811r.a) p2).f193983a.f192816c))));
                c27814u.m167181R();
            } else if (p2 instanceof AbstractC27811r.b) {
                c27814u.m167183V().f192319f.showProgress(false);
                View view = c27814u.getView();
                if (view != null) {
                    String string = c27814u.getString(R.string.f191475G0, ((AbstractC27811r.b) p2).f193984a.f192816c);
                    Intrinsics.m151743i(string, "getString(R.string.ym_un…instrumentBankCard.last4)");
                    C27270k.m167009b(view, string, R.color.f191132d, R.color.f191130b);
                }
            }
            return Unit.f175455a;
        }
    }

    /* JADX INFO: renamed from: ru.yoomoney.sdk.kassa.payments.unbind.u$d */
    /* JADX INFO: loaded from: classes5.dex */
    public static final class d extends Lambda implements Function1<Throwable, Unit> {

        /* JADX INFO: renamed from: g */
        public static final d f193999g = new d();

        public d() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Object obj) {
            Throwable it = (Throwable) obj;
            Intrinsics.m151744j(it, "it");
            return Unit.f175455a;
        }
    }

    /* JADX INFO: renamed from: ru.yoomoney.sdk.kassa.payments.unbind.u$e */
    /* JADX INFO: loaded from: classes11.dex */
    @SourceDebugExtension
    public static final class e extends Lambda implements Function0<RuntimeViewModel<AbstractC27812s, AbstractC27810q, AbstractC27811r>> {

        /* JADX INFO: renamed from: g */
        public final /* synthetic */ Fragment f194000g;

        /* JADX INFO: renamed from: h */
        public final /* synthetic */ Function0 f194001h;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public e(Fragment fragment, f fVar) {
            super(0);
            this.f194000g = fragment;
            this.f194001h = fVar;
        }

        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            ViewModelStore viewModelStore = this.f194000g.getViewModelStore();
            Intrinsics.m151743i(viewModelStore, "this.viewModelStore");
            return new YooKassaViewModelProvider(viewModelStore, (ViewModelProvider.Factory) this.f194001h.invoke()).get("UNBIND_CARD", RuntimeViewModel.class);
        }
    }

    /* JADX INFO: renamed from: ru.yoomoney.sdk.kassa.payments.unbind.u$f */
    /* JADX INFO: loaded from: classes8.dex */
    public static final class f extends Lambda implements Function0<ViewModelProvider.Factory> {
        public f() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            ViewModelProvider.Factory factory = C27814u.this.f193992b;
            if (factory != null) {
                return factory;
            }
            Intrinsics.m151734B("viewModelFactory");
            return null;
        }
    }

    /* JADX INFO: renamed from: T */
    public static final void m167178T(C27814u this$0, String cardId, View view) {
        Intrinsics.m151744j(this$0, "this$0");
        Intrinsics.m151744j(cardId, "$cardId");
        ((RuntimeViewModel) this$0.f193996g.getValue()).m167267j(new AbstractC27810q.b(cardId));
    }

    /* JADX INFO: renamed from: U */
    public static final void m167179U(boolean z2, C27814u this$0, int i3, int i4, View view) {
        Intrinsics.m151744j(this$0, "this$0");
        if (z2) {
            InterfaceC27313f0 interfaceC27313f0 = this$0.f193994d;
            if (interfaceC27313f0 == null) {
                Intrinsics.m151734B("reporter");
                interfaceC27313f0 = null;
            }
            interfaceC27313f0.mo167020c("screenDetailsUnbindWalletCard", null);
        }
        Context contextRequireContext = this$0.requireContext();
        int i5 = SavePaymentMethodInfoActivity.f191996f;
        Context context = this$0.requireContext();
        Intrinsics.m151743i(context, "requireContext()");
        Intrinsics.m151744j(context, "context");
        Intent intent = new Intent(context, (Class<?>) SavePaymentMethodInfoActivity.class);
        intent.putExtra("ru.yoo.money.android.extra.SAVE_PAYMENT_INFO_TITLE", i3);
        intent.putExtra("ru.yoo.money.android.extra.SAVE_PAYMENT_INFO_TEXT", i4);
        intent.putExtra("ru.yoo.money.android.extra.ADDITIONAL_TEXT_RES", (Serializable) null);
        ContextCompat.startActivity(contextRequireContext, intent.setFlags(DriveFile.MODE_READ_ONLY), null);
    }

    /* JADX INFO: renamed from: Q */
    public final View.OnClickListener m167180Q(final int i3, final int i4, final boolean z2) {
        return new View.OnClickListener() { // from class: ru.yoomoney.sdk.kassa.payments.unbind.z
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                C27814u.m167179U(z2, this, i3, i4, view);
            }
        };
    }

    /* JADX INFO: renamed from: R */
    public final void m167181R() {
        getParentFragmentManager().m31009j1();
        InterfaceC27425c interfaceC27425c = this.f193993c;
        if (interfaceC27425c == null) {
            Intrinsics.m151734B("router");
            interfaceC27425c = null;
        }
        interfaceC27425c.mo167043b(new AbstractC27426d.e(null));
    }

    /* JADX INFO: renamed from: S */
    public final void m167182S(final String str, boolean z2) {
        m167183V().f192319f.setOnClickListener(new View.OnClickListener() { // from class: ru.yoomoney.sdk.kassa.payments.unbind.y
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                C27814u.m167178T(this.f194010b, str, view);
            }
        });
        PrimaryButtonView primaryButtonView = m167183V().f192319f;
        Intrinsics.m151743i(primaryButtonView, "binding.unbindCardButton");
        primaryButtonView.setVisibility(!z2 ? 0 : 8);
    }

    /* JADX INFO: renamed from: V */
    public final C27169g m167183V() {
        C27169g c27169g = this.f193997h;
        if (c27169g != null) {
            return c27169g;
        }
        throw new IllegalArgumentException("Required value was null.");
    }

    /* JADX INFO: renamed from: W */
    public final void m167184W() {
        int dimensionPixelSize = getResources().getDimensionPixelSize(R.dimen.f191156o);
        InformerView informerView = m167183V().f192316c;
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, -2);
        layoutParams.bottomMargin = dimensionPixelSize;
        layoutParams.setMarginStart(dimensionPixelSize);
        layoutParams.setMarginEnd(dimensionPixelSize);
        informerView.setLayoutParams(layoutParams);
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
        this.f193992b = c27184a.m166988a();
        this.f193993c = (InterfaceC27425c) c27184a.f192382d.f192424h.get();
        this.f193994d = (InterfaceC27313f0) c27184a.f192382d.f192429m.get();
        super.onAttach(context);
    }

    @Override // androidx.fragment.app.Fragment
    public final View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
        Intrinsics.m151744j(inflater, "inflater");
        View viewInflate = inflater.inflate(R.layout.f191411F, viewGroup, false);
        int i3 = R.id.f191346j;
        BankCardView bankCardView = (BankCardView) ViewBindings.m41259a(viewInflate, i3);
        if (bankCardView != null) {
            i3 = R.id.f191244E;
            if (((NestedScrollView) ViewBindings.m41259a(viewInflate, i3)) != null) {
                i3 = R.id.f191295V;
                InformerView informerView = (InformerView) ViewBindings.m41259a(viewInflate, i3);
                if (informerView != null) {
                    ViewAnimator viewAnimator = (ViewAnimator) viewInflate;
                    i3 = R.id.f191345i2;
                    DialogTopBar dialogTopBar = (DialogTopBar) ViewBindings.m41259a(viewInflate, i3);
                    if (dialogTopBar != null) {
                        i3 = R.id.f191353k2;
                        PrimaryButtonView primaryButtonView = (PrimaryButtonView) ViewBindings.m41259a(viewInflate, i3);
                        if (primaryButtonView != null) {
                            this.f193997h = new C27169g(viewAnimator, bankCardView, informerView, viewAnimator, dialogTopBar, primaryButtonView);
                            return m167183V().f192314a;
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(viewInflate.getResources().getResourceName(i3)));
    }

    @Override // androidx.fragment.app.Fragment
    public final void onDestroyView() {
        super.onDestroyView();
        ViewPropertyAnimator viewPropertyAnimator = this.f193995f;
        if (viewPropertyAnimator == null) {
            Intrinsics.m151734B("topBarAnimator");
            viewPropertyAnimator = null;
        }
        viewPropertyAnimator.cancel();
        this.f193997h = null;
    }

    @Override // androidx.fragment.app.Fragment
    public final void onViewCreated(View view, Bundle bundle) {
        Intrinsics.m151744j(view, "view");
        super.onViewCreated(view, bundle);
        ViewPropertyAnimator viewPropertyAnimatorAnimate = m167183V().f192318e.animate();
        Intrinsics.m151743i(viewPropertyAnimatorAnimate, "binding.topBar.animate()");
        this.f193995f = viewPropertyAnimatorAnimate;
        OnBackPressedDispatcher onBackPressedDispatcher = requireActivity().getOnBackPressedDispatcher();
        Intrinsics.m151743i(onBackPressedDispatcher, "requireActivity().onBackPressedDispatcher");
        OnBackPressedDispatcherKt.m331b(onBackPressedDispatcher, this, false, new a(), 2, null);
        RuntimeViewModel runtimeViewModel = (RuntimeViewModel) this.f193996g.getValue();
        LifecycleOwner viewLifecycleOwner = getViewLifecycleOwner();
        Intrinsics.m151743i(viewLifecycleOwner, "viewLifecycleOwner");
        CodeKt.m167214j(runtimeViewModel, viewLifecycleOwner, new b(this), new c(this), d.f193999g);
        Bundle arguments = getArguments();
        LinkedCard linkedCard = arguments != null ? (LinkedCard) arguments.getParcelable("ru.yoomoney.sdk.kassa.payments.unbind.PAYMENT_OPTION_LINKED_CARD") : null;
        Bundle arguments2 = getArguments();
        ((RuntimeViewModel) this.f193996g.getValue()).m167267j(new AbstractC27810q.a(linkedCard, arguments2 != null ? (C27421y) arguments2.getParcelable("ru.yoomoney.sdk.kassa.payments.unbind.PAYMENT_OPTION_INSTRUMENT") : null));
    }
}
