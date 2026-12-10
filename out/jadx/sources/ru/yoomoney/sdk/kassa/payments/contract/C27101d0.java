package ru.yoomoney.sdk.kassa.payments.contract;

import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.text.Editable;
import android.text.Spannable;
import android.text.SpannableStringBuilder;
import android.text.TextWatcher;
import android.text.method.LinkMovementMethod;
import android.text.style.StyleSpan;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewPropertyAnimator;
import android.view.ViewTreeObserver;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.widget.ViewAnimator;
import androidx.appcompat.widget.AppCompatEditText;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.widget.NestedScrollView;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentKt;
import androidx.fragment.app.FragmentManager;
import androidx.p504lifecycle.LifecycleOwner;
import androidx.p504lifecycle.ViewModelProvider;
import androidx.p504lifecycle.ViewModelStore;
import androidx.p504lifecycle.YooKassaViewModelProvider;
import androidx.view.OnBackPressedCallback;
import androidx.viewbinding.ViewBindings;
import com.squareup.picasso.Picasso;
import com.squareup.picasso.RequestCreator;
import java.io.IOException;
import java.io.Serializable;
import java.math.BigDecimal;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.Regex;
import kotlin.text.StringsKt;
import ru.tinkoff.decoro.MaskImpl;
import ru.tinkoff.decoro.parser.PhoneNumberUnderscoreSlotsParser;
import ru.tinkoff.decoro.watchers.MaskFormatWatcher;
import ru.yoomoney.sdk.gui.dialog.YmAlertDialog;
import ru.yoomoney.sdk.gui.utils.extensions.ViewExtensions;
import ru.yoomoney.sdk.gui.widget.button.PrimaryButtonView;
import ru.yoomoney.sdk.gui.widget.text.TextBodyView;
import ru.yoomoney.sdk.gui.widget.text.TextCaption1View;
import ru.yoomoney.sdk.kassa.payments.R;
import ru.yoomoney.sdk.kassa.payments.checkoutParameters.Amount;
import ru.yoomoney.sdk.kassa.payments.checkoutParameters.SavePaymentMethod;
import ru.yoomoney.sdk.kassa.payments.checkoutParameters.TestParameters;
import ru.yoomoney.sdk.kassa.payments.databinding.C27165c;
import ru.yoomoney.sdk.kassa.payments.databinding.C27171i;
import ru.yoomoney.sdk.kassa.payments.databinding.C27173k;
import ru.yoomoney.sdk.kassa.payments.databinding.C27176n;
import ru.yoomoney.sdk.kassa.payments.databinding.C27180r;
import ru.yoomoney.sdk.kassa.payments.errorFormatter.InterfaceC27259b;
import ru.yoomoney.sdk.kassa.payments.extensions.C27260a;
import ru.yoomoney.sdk.kassa.payments.extensions.C27262c;
import ru.yoomoney.sdk.kassa.payments.extensions.C27266g;
import ru.yoomoney.sdk.kassa.payments.extensions.C27269j;
import ru.yoomoney.sdk.kassa.payments.extensions.C27270k;
import ru.yoomoney.sdk.kassa.payments.metrics.InterfaceC27313f0;
import ru.yoomoney.sdk.kassa.payments.metrics.bankCard.AbstractC27294b;
import ru.yoomoney.sdk.kassa.payments.metrics.bankCard.InterfaceC27293a;
import ru.yoomoney.sdk.kassa.payments.model.AbstractC27367a0;
import ru.yoomoney.sdk.kassa.payments.model.BankCardPaymentOption;
import ru.yoomoney.sdk.kassa.payments.model.C27389l0;
import ru.yoomoney.sdk.kassa.payments.model.C27391m0;
import ru.yoomoney.sdk.kassa.payments.model.C27402n0;
import ru.yoomoney.sdk.kassa.payments.model.C27405p;
import ru.yoomoney.sdk.kassa.payments.model.C27413t;
import ru.yoomoney.sdk.kassa.payments.model.C27415u;
import ru.yoomoney.sdk.kassa.payments.model.C27421y;
import ru.yoomoney.sdk.kassa.payments.model.EnumC27378g;
import ru.yoomoney.sdk.kassa.payments.model.LinkedCard;
import ru.yoomoney.sdk.kassa.payments.model.PaymentIdCscConfirmation;
import ru.yoomoney.sdk.kassa.payments.model.SavePaymentMethodOptionTexts;
import ru.yoomoney.sdk.kassa.payments.model.Wallet;
import ru.yoomoney.sdk.kassa.payments.navigation.AbstractC27426d;
import ru.yoomoney.sdk.kassa.payments.navigation.InterfaceC27425c;
import ru.yoomoney.sdk.kassa.payments.p469di.C27181a;
import ru.yoomoney.sdk.kassa.payments.p469di.component.C27184a;
import ru.yoomoney.sdk.kassa.payments.p469di.component.C27186c;
import ru.yoomoney.sdk.kassa.payments.p472ui.CheckoutAlertDialog;
import ru.yoomoney.sdk.kassa.payments.p472ui.CheckoutTextInputView;
import ru.yoomoney.sdk.kassa.payments.p472ui.ContextExtensionsKt;
import ru.yoomoney.sdk.kassa.payments.p472ui.DialogTopBar;
import ru.yoomoney.sdk.kassa.payments.p472ui.SharedElementTransitionUtilsKt;
import ru.yoomoney.sdk.kassa.payments.p472ui.SwitchWithDescriptionView;
import ru.yoomoney.sdk.kassa.payments.p472ui.SwitchWithDescriptionViewKt;
import ru.yoomoney.sdk.kassa.payments.p472ui.ViewExtensionsKt;
import ru.yoomoney.sdk.kassa.payments.p472ui.color.InMemoryColorSchemeRepository;
import ru.yoomoney.sdk.kassa.payments.p472ui.view.BankCardView;
import ru.yoomoney.sdk.kassa.payments.p472ui.view.BankCardViewKt;
import ru.yoomoney.sdk.kassa.payments.p472ui.view.ErrorView;
import ru.yoomoney.sdk.kassa.payments.p472ui.view.LoadingView;
import ru.yoomoney.sdk.kassa.payments.p472ui.view.PicassoExtensionsKt;
import ru.yoomoney.sdk.kassa.payments.utils.C27868c;
import ru.yoomoney.sdk.kassa.payments.utils.C27875j;
import ru.yoomoney.sdk.kassa.payments.utils.C27877l;
import ru.yoomoney.sdk.kassa.payments.utils.C27878m;
import ru.yoomoney.sdk.march.CodeKt;
import ru.yoomoney.sdk.march.RuntimeViewModel;

/* JADX INFO: renamed from: ru.yoomoney.sdk.kassa.payments.contract.d0 */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m150670d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0000\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, m150671d2 = {"Lru/yoomoney/sdk/kassa/payments/contract/d0;", "Landroidx/fragment/app/Fragment;", "<init>", "()V", "library_metricaRealRelease"}, m150672k = 1, m150673mv = {1, 8, 0})
@SourceDebugExtension
public final class C27101d0 extends Fragment {

    /* JADX INFO: renamed from: n */
    public static final /* synthetic */ int f192037n = 0;

    /* JADX INFO: renamed from: b */
    public InterfaceC27259b f192038b;

    /* JADX INFO: renamed from: c */
    public C27140o0.a f192039c;

    /* JADX INFO: renamed from: d */
    public InterfaceC27425c f192040d;

    /* JADX INFO: renamed from: f */
    public TestParameters f192041f;

    /* JADX INFO: renamed from: g */
    public InterfaceC27313f0 f192042g;

    /* JADX INFO: renamed from: h */
    public final Lazy f192043h = LazyKt.m150666b(new q(this, new s()));

    /* JADX INFO: renamed from: i */
    public final Lazy f192044i = LazyKt.m150666b(new r());

    /* JADX INFO: renamed from: j */
    public final Lazy f192045j = LazyKt.m150666b(new g());

    /* JADX INFO: renamed from: k */
    public final Lazy f192046k = LazyKt.m150666b(new a());

    /* JADX INFO: renamed from: l */
    public final b f192047l = new b();

    /* JADX INFO: renamed from: m */
    public C27165c f192048m;

    /* JADX INFO: renamed from: ru.yoomoney.sdk.kassa.payments.contract.d0$a */
    /* JADX INFO: loaded from: classes8.dex */
    public static final class a extends Lambda implements Function0<String> {
        public a() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            Bundle arguments = C27101d0.this.getArguments();
            if (arguments != null) {
                return arguments.getString("INSTRUMENT_ID");
            }
            return null;
        }
    }

    /* JADX INFO: renamed from: ru.yoomoney.sdk.kassa.payments.contract.d0$b */
    /* JADX INFO: loaded from: classes10.dex */
    public static final class b extends OnBackPressedCallback {
        public b() {
            super(true);
        }

        @Override // androidx.view.OnBackPressedCallback
        /* JADX INFO: renamed from: g */
        public final void mo292g() {
            C27101d0 c27101d0 = C27101d0.this;
            int i3 = C27101d0.f192037n;
            FrameLayout frameLayout = c27101d0.m166956Q().f192274d;
            Intrinsics.m151743i(frameLayout, "binding.contentView");
            C27270k.m167008a(frameLayout);
            c27101d0.getParentFragmentManager().m31009j1();
            c27101d0.m166962d0().mo167043b(new AbstractC27426d.e(null));
        }
    }

    /* JADX INFO: renamed from: ru.yoomoney.sdk.kassa.payments.contract.d0$c */
    /* JADX INFO: loaded from: classes12.dex */
    public static final class c extends Lambda implements Function2<String, Bundle, Unit> {
        public c() {
            super(2);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            String key = (String) obj;
            Bundle bundle = (Bundle) obj2;
            Intrinsics.m151744j(key, "key");
            Intrinsics.m151744j(bundle, "bundle");
            Serializable serializable = bundle.getSerializable("ru.yoomoney.sdk.kassa.payments.impl.paymentAuth.TOKENIZE_RESULT_EXTRA");
            Intrinsics.m151742h(serializable, "null cannot be cast to non-null type ru.yoomoney.sdk.kassa.payments.navigation.Screen.Tokenize.TokenizeResult");
            if (((AbstractC27426d.i.a) serializable) == AbstractC27426d.i.a.CANCEL) {
                C27101d0 c27101d0 = C27101d0.this;
                int i3 = C27101d0.f192037n;
                c27101d0.m166964g0().m167267j(AbstractC27091a.i.f192005a);
            }
            return Unit.f175455a;
        }
    }

    /* JADX INFO: renamed from: ru.yoomoney.sdk.kassa.payments.contract.d0$d */
    /* JADX INFO: loaded from: classes14.dex */
    public /* synthetic */ class d extends FunctionReferenceImpl implements Function1<AbstractC27097c, Unit> {
        public d(Object obj) {
            super(1, obj, C27101d0.class, "showState", "showState(Lru/yoomoney/sdk/kassa/payments/contract/Contract$State;)V", 0);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Object obj) {
            AbstractC27097c p2 = (AbstractC27097c) obj;
            Intrinsics.m151744j(p2, "p0");
            C27101d0 c27101d0 = (C27101d0) this.receiver;
            int i3 = C27101d0.f192037n;
            c27101d0.getClass();
            boolean zIsTablet = ContextExtensionsKt.isTablet(c27101d0);
            C27135m0 c27135m0 = new C27135m0(p2, c27101d0);
            if (zIsTablet) {
                c27135m0.invoke();
            } else {
                ViewAnimator viewAnimator = c27101d0.m166956Q().f192284n;
                Intrinsics.m151743i(viewAnimator, "binding.rootContainer");
                SharedElementTransitionUtilsKt.changeViewWithAnimation(c27101d0, viewAnimator, c27135m0);
            }
            return Unit.f175455a;
        }
    }

    /* JADX INFO: renamed from: ru.yoomoney.sdk.kassa.payments.contract.d0$e */
    /* JADX INFO: loaded from: classes11.dex */
    public /* synthetic */ class e extends FunctionReferenceImpl implements Function1<AbstractC27094b, Unit> {
        public e(Object obj) {
            super(1, obj, C27101d0.class, "showEffect", "showEffect(Lru/yoomoney/sdk/kassa/payments/contract/Contract$Effect;)V", 0);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Object obj) {
            InterfaceC27425c interfaceC27425cM166962d0;
            AbstractC27426d eVar;
            AbstractC27094b p2 = (AbstractC27094b) obj;
            Intrinsics.m151744j(p2, "p0");
            C27101d0 c27101d0 = (C27101d0) this.receiver;
            int i3 = C27101d0.f192037n;
            c27101d0.getClass();
            if (p2 instanceof AbstractC27094b.c) {
                c27101d0.m166962d0().mo167043b(new AbstractC27426d.i(((AbstractC27094b.c) p2).f192012a));
            } else {
                if (Intrinsics.m151739e(p2, AbstractC27094b.b.f192011a)) {
                    c27101d0.getParentFragmentManager().m31009j1();
                    interfaceC27425cM166962d0 = c27101d0.m166962d0();
                    eVar = new AbstractC27426d.e(null);
                } else if (Intrinsics.m151739e(p2, AbstractC27094b.a.f192010a)) {
                    interfaceC27425cM166962d0 = c27101d0.m166962d0();
                    eVar = AbstractC27426d.j.f192851a;
                }
                interfaceC27425cM166962d0.mo167043b(eVar);
            }
            return Unit.f175455a;
        }
    }

    /* JADX INFO: renamed from: ru.yoomoney.sdk.kassa.payments.contract.d0$f */
    /* JADX INFO: loaded from: classes.dex */
    public static final class f extends Lambda implements Function1<Throwable, Unit> {
        public f() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Object obj) {
            Throwable it = (Throwable) obj;
            Intrinsics.m151744j(it, "it");
            C27101d0 c27101d0 = C27101d0.this;
            C27111e0 c27111e0 = new C27111e0(c27101d0);
            int i3 = C27101d0.f192037n;
            c27101d0.m166957R(it, c27111e0);
            return Unit.f175455a;
        }
    }

    /* JADX INFO: renamed from: ru.yoomoney.sdk.kassa.payments.contract.d0$g */
    /* JADX INFO: loaded from: classes7.dex */
    public static final class g extends Lambda implements Function0<Integer> {
        public g() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            Bundle arguments = C27101d0.this.getArguments();
            Integer numValueOf = arguments != null ? Integer.valueOf(arguments.getInt("PAYMENT_METHOD_ID")) : null;
            if (numValueOf != null) {
                return numValueOf;
            }
            throw new IllegalArgumentException("Required value was null.");
        }
    }

    /* JADX INFO: renamed from: ru.yoomoney.sdk.kassa.payments.contract.d0$h */
    /* JADX INFO: loaded from: classes13.dex */
    public static final class h implements YmAlertDialog.DialogListener {
        public h() {
        }

        @Override // ru.yoomoney.sdk.gui.dialog.YmAlertDialog.DialogListener
        public final void onDismiss() {
            YmAlertDialog.DialogListener.DefaultImpls.m166174a(this);
        }

        @Override // ru.yoomoney.sdk.gui.dialog.YmAlertDialog.DialogListener
        public final void onNegativeClick() {
            YmAlertDialog.DialogListener.DefaultImpls.m166175b(this);
        }

        @Override // ru.yoomoney.sdk.gui.dialog.YmAlertDialog.DialogListener
        public final void onPositiveClick() {
            C27101d0 c27101d0 = C27101d0.this;
            int i3 = C27101d0.f192037n;
            c27101d0.m166964g0().m167267j(AbstractC27091a.f.f192002a);
        }
    }

    /* JADX INFO: renamed from: ru.yoomoney.sdk.kassa.payments.contract.d0$i */
    /* JADX INFO: loaded from: classes4.dex */
    public static final class i extends Lambda implements Function1<C27415u, Unit> {
        public i() {
            super(1);
        }

        /* JADX INFO: renamed from: b */
        public static final void m166968b(C27101d0 this$0, C27415u cardInfo, View view) {
            Intrinsics.m151744j(this$0, "this$0");
            Intrinsics.m151744j(cardInfo, "$cardInfo");
            int i3 = C27101d0.f192037n;
            this$0.m166964g0().m167267j(new AbstractC27091a.h(cardInfo));
        }

        /* JADX INFO: renamed from: c */
        public final void m166969c(final C27415u cardInfo) {
            Intrinsics.m151744j(cardInfo, "cardInfo");
            C27101d0 c27101d0 = C27101d0.this;
            int i3 = C27101d0.f192037n;
            c27101d0.m166956Q().f192281k.setEnabled(true);
            PrimaryButtonView primaryButtonView = C27101d0.this.m166956Q().f192281k;
            final C27101d0 c27101d1 = C27101d0.this;
            primaryButtonView.setOnClickListener(new View.OnClickListener() { // from class: ru.yoomoney.sdk.kassa.payments.contract.k1
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    C27101d0.i.m166968b(c27101d1, cardInfo, view);
                }
            });
            View view = C27101d0.this.getView();
            if (view != null) {
                C27270k.m167008a(view);
            }
        }

        @Override // kotlin.jvm.functions.Function1
        public final /* bridge */ /* synthetic */ Object invoke(Object obj) {
            m166969c((C27415u) obj);
            return Unit.f175455a;
        }
    }

    /* JADX INFO: renamed from: ru.yoomoney.sdk.kassa.payments.contract.d0$j */
    public static final class j extends Lambda implements Function1<Intent, Unit> {
        public j() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Object obj) {
            Intent it = (Intent) obj;
            Intrinsics.m151744j(it, "it");
            C27101d0.this.startActivityForResult(it, 14269);
            return Unit.f175455a;
        }
    }

    /* JADX INFO: renamed from: ru.yoomoney.sdk.kassa.payments.contract.d0$k */
    /* JADX INFO: loaded from: classes8.dex */
    public static final class k extends Lambda implements Function0<Unit> {
        public k() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            C27101d0 c27101d0 = C27101d0.this;
            int i3 = C27101d0.f192037n;
            c27101d0.m166956Q().f192281k.setEnabled(false);
            return Unit.f175455a;
        }
    }

    /* JADX INFO: renamed from: ru.yoomoney.sdk.kassa.payments.contract.d0$l */
    /* JADX INFO: loaded from: classes9.dex */
    public static final class l extends Lambda implements Function1<Intent, Unit> {
        public l() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Object obj) {
            Intent it = (Intent) obj;
            Intrinsics.m151744j(it, "it");
            C27101d0.this.startActivityForResult(it, 14269);
            return Unit.f175455a;
        }
    }

    /* JADX INFO: renamed from: ru.yoomoney.sdk.kassa.payments.contract.d0$m */
    /* JADX INFO: loaded from: classes7.dex */
    public static final class m implements TextWatcher {
        public m() {
        }

        @Override // android.text.TextWatcher
        public final void afterTextChanged(Editable s2) {
            Intrinsics.m151744j(s2, "s");
            C27101d0 c27101d0 = C27101d0.this;
            int i3 = C27101d0.f192037n;
            c27101d0.m166956Q().f192282l.setError("");
            C27101d0.this.m166956Q().f192282l.setHint("");
            PrimaryButtonView primaryButtonView = C27101d0.this.m166956Q().f192281k;
            String string = s2.toString();
            Regex regex = C27262c.f192601a;
            Intrinsics.m151744j(string, "<this>");
            primaryButtonView.setEnabled(C27262c.f192601a.m157911i(string));
        }

        @Override // android.text.TextWatcher
        public final void beforeTextChanged(CharSequence s2, int i3, int i4, int i5) {
            Intrinsics.m151744j(s2, "s");
        }

        @Override // android.text.TextWatcher
        public final void onTextChanged(CharSequence s2, int i3, int i4, int i5) {
            Intrinsics.m151744j(s2, "s");
        }
    }

    /* JADX INFO: renamed from: ru.yoomoney.sdk.kassa.payments.contract.d0$n */
    /* JADX INFO: loaded from: classes12.dex */
    public static final class n extends Lambda implements Function1<Boolean, Unit> {
        public n() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Object obj) {
            boolean zBooleanValue = ((Boolean) obj).booleanValue();
            C27101d0 c27101d0 = C27101d0.this;
            int i3 = C27101d0.f192037n;
            c27101d0.m166964g0().m167267j(new AbstractC27091a.a(zBooleanValue));
            return Unit.f175455a;
        }
    }

    /* JADX INFO: renamed from: ru.yoomoney.sdk.kassa.payments.contract.d0$o */
    /* JADX INFO: loaded from: classes5.dex */
    public static final class o implements InterfaceC27293a {
        public o() {
        }

        @Override // ru.yoomoney.sdk.kassa.payments.metrics.bankCard.InterfaceC27293a
        /* JADX INFO: renamed from: a */
        public final void mo166970a(AbstractC27294b event) {
            Intrinsics.m151744j(event, "event");
            InterfaceC27313f0 interfaceC27313f0 = C27101d0.this.f192042g;
            if (interfaceC27313f0 == null) {
                Intrinsics.m151734B("reporter");
                interfaceC27313f0 = null;
            }
            interfaceC27313f0.mo167018a("actionBankCardForm", event.toString());
        }
    }

    /* JADX INFO: renamed from: ru.yoomoney.sdk.kassa.payments.contract.d0$p */
    /* JADX INFO: loaded from: classes10.dex */
    public static final class p extends Lambda implements Function1<View, Unit> {
        public p() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Object obj) {
            View it = (View) obj;
            Intrinsics.m151744j(it, "it");
            C27101d0 c27101d0 = C27101d0.this;
            int i3 = C27101d0.f192037n;
            FrameLayout frameLayout = c27101d0.m166956Q().f192274d;
            Intrinsics.m151743i(frameLayout, "binding.contentView");
            C27270k.m167008a(frameLayout);
            c27101d0.getParentFragmentManager().m31009j1();
            c27101d0.m166962d0().mo167043b(new AbstractC27426d.e(null));
            return Unit.f175455a;
        }
    }

    /* JADX INFO: renamed from: ru.yoomoney.sdk.kassa.payments.contract.d0$q */
    /* JADX INFO: loaded from: classes.dex */
    @SourceDebugExtension
    public static final class q extends Lambda implements Function0<RuntimeViewModel<AbstractC27097c, AbstractC27091a, AbstractC27094b>> {

        /* JADX INFO: renamed from: g */
        public final /* synthetic */ Fragment f192063g;

        /* JADX INFO: renamed from: h */
        public final /* synthetic */ Function0 f192064h;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public q(Fragment fragment, s sVar) {
            super(0);
            this.f192063g = fragment;
            this.f192064h = sVar;
        }

        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            ViewModelStore viewModelStore = this.f192063g.getViewModelStore();
            Intrinsics.m151743i(viewModelStore, "this.viewModelStore");
            return new YooKassaViewModelProvider(viewModelStore, (ViewModelProvider.Factory) this.f192064h.invoke()).get("CONTRACT", RuntimeViewModel.class);
        }
    }

    /* JADX INFO: renamed from: ru.yoomoney.sdk.kassa.payments.contract.d0$r */
    /* JADX INFO: loaded from: classes3.dex */
    public static final class r extends Lambda implements Function0<ViewPropertyAnimator> {
        public r() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            C27101d0 c27101d0 = C27101d0.this;
            int i3 = C27101d0.f192037n;
            return c27101d0.m166956Q().f192294x.animate();
        }
    }

    /* JADX INFO: renamed from: ru.yoomoney.sdk.kassa.payments.contract.d0$s */
    public static final class s extends Lambda implements Function0<ViewModelProvider.Factory> {
        public s() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            C27140o0.a aVar = C27101d0.this.f192039c;
            if (aVar == null) {
                Intrinsics.m151734B("viewModelFactory");
                aVar = null;
            }
            return aVar.mo166976a((String) C27101d0.this.f192046k.getValue(), ((Number) C27101d0.this.f192045j.getValue()).intValue());
        }
    }

    /* JADX INFO: renamed from: S */
    public static final void m166946S(Function0 action, View view) {
        Intrinsics.m151744j(action, "$action");
        action.invoke();
    }

    /* JADX INFO: renamed from: V */
    public static final void m166947V(C27101d0 this$0, float f3) {
        Intrinsics.m151744j(this$0, "this$0");
        try {
            Result.Companion companion = Result.INSTANCE;
            ViewPropertyAnimator viewPropertyAnimator = (ViewPropertyAnimator) this$0.f192044i.getValue();
            Unit unit = null;
            if (viewPropertyAnimator != null) {
                NestedScrollView nestedScrollView = this$0.m166956Q().f192275e;
                if ((nestedScrollView != null ? Integer.valueOf(nestedScrollView.getScrollY()) : null) == null) {
                    viewPropertyAnimator = null;
                }
                if (viewPropertyAnimator != null) {
                    if (this$0.m166956Q().f192275e.getScrollY() <= 0) {
                        f3 = 0.0f;
                    }
                    ViewPropertyAnimator viewPropertyAnimatorTranslationZ = viewPropertyAnimator.translationZ(f3);
                    if (viewPropertyAnimatorTranslationZ != null) {
                        viewPropertyAnimatorTranslationZ.start();
                        unit = Unit.f175455a;
                    }
                }
            }
            Result.m150685b(unit);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            Result.m150685b(ResultKt.m150694a(th));
        }
    }

    /* JADX INFO: renamed from: W */
    public static final void m166948W(C27101d0 this$0, View view) {
        Intrinsics.m151744j(this$0, "this$0");
        View view2 = this$0.getView();
        if (view2 != null) {
            C27270k.m167008a(view2);
        }
        ViewAnimator viewAnimator = this$0.m166956Q().f192284n;
        Intrinsics.m151743i(viewAnimator, "binding.rootContainer");
        LoadingView loadingView = this$0.m166956Q().f192280j;
        Intrinsics.m151743i(loadingView, "binding.loadingView");
        C27269j.m167007a(viewAnimator, loadingView);
        this$0.m166964g0().m167267j(new AbstractC27091a.h(C27389l0.f192765b));
    }

    /* JADX INFO: renamed from: X */
    public static final void m166949X(C27101d0 this$0, AbstractC27138n0.g contractInfo, Wallet wallet, View view) {
        Intrinsics.m151744j(this$0, "this$0");
        Intrinsics.m151744j(contractInfo, "$contractInfo");
        Intrinsics.m151744j(wallet, "$wallet");
        int i3 = R.string.f191503c0;
        String walletId = contractInfo.f192179b;
        if (walletId == null) {
            walletId = wallet.getWalletId();
        }
        YmAlertDialog.DialogContent dialogContent = new YmAlertDialog.DialogContent(this$0.getString(i3, walletId), null, this$0.getString(R.string.f191501b0), this$0.getString(R.string.f191499a0), true, false, 32, null);
        CheckoutAlertDialog.Companion companion = CheckoutAlertDialog.INSTANCE;
        FragmentManager childFragmentManager = this$0.getChildFragmentManager();
        Intrinsics.m151743i(childFragmentManager, "childFragmentManager");
        CheckoutAlertDialog checkoutAlertDialogCreate$default = CheckoutAlertDialog.Companion.create$default(companion, childFragmentManager, dialogContent, false, Float.valueOf(0.6f), 4, null);
        checkoutAlertDialogCreate$default.attachListener(this$0.new h());
        FragmentManager childFragmentManager2 = this$0.getChildFragmentManager();
        Intrinsics.m151743i(childFragmentManager2, "childFragmentManager");
        checkoutAlertDialogCreate$default.show(childFragmentManager2);
    }

    /* JADX INFO: renamed from: Y */
    public static final void m166950Y(C27101d0 this$0, C27421y instrumentBankCard, View view) {
        Intrinsics.m151744j(this$0, "this$0");
        Intrinsics.m151744j(instrumentBankCard, "$instrumentBankCard");
        this$0.m166964g0().m167267j(new AbstractC27091a.j(instrumentBankCard, null));
    }

    /* JADX INFO: renamed from: b0 */
    public static final boolean m166951b0(C27101d0 this$0, TextView textView, int i3, KeyEvent keyEvent) {
        Intrinsics.m151744j(this$0, "this$0");
        boolean z2 = i3 == 6;
        if (z2) {
            this$0.m166956Q().f192281k.performClick();
        }
        return z2;
    }

    /* JADX INFO: renamed from: c0 */
    public static boolean m166952c0(AbstractC27367a0 abstractC27367a0) {
        return !(abstractC27367a0 instanceof BankCardPaymentOption ? true : abstractC27367a0 instanceof LinkedCard ? true : abstractC27367a0 instanceof PaymentIdCscConfirmation);
    }

    /* JADX INFO: renamed from: e0 */
    public static final void m166953e0(C27101d0 this$0, View view) {
        Intrinsics.m151744j(this$0, "this$0");
        this$0.m166964g0().m167267j(new AbstractC27091a.h(C27391m0.f192771b));
    }

    /* JADX INFO: renamed from: h0 */
    public static final void m166954h0(C27101d0 this$0, View view) {
        Intrinsics.m151744j(this$0, "this$0");
        View view2 = this$0.getView();
        if (view2 != null) {
            C27270k.m167008a(view2);
        }
        CharSequence text = this$0.m166956Q().f192282l.getText();
        if (text != null) {
            Regex regex = C27262c.f192601a;
            Intrinsics.m151744j(text, "<this>");
            if (C27262c.f192601a.m157911i(text)) {
                this$0.m166964g0().m167267j(new AbstractC27091a.h(new C27402n0(text.toString())));
                return;
            }
        }
        this$0.m166956Q().f192282l.setError(" ");
    }

    /* JADX INFO: renamed from: j0 */
    public static final void m166955j0(C27101d0 this$0, View view) {
        Intrinsics.m151744j(this$0, "this$0");
        View view2 = this$0.getView();
        if (view2 != null) {
            C27270k.m167008a(view2);
        }
        this$0.m166964g0().m167267j(new AbstractC27091a.h(null));
    }

    /* JADX INFO: renamed from: Q */
    public final C27165c m166956Q() {
        C27165c c27165c = this.f192048m;
        if (c27165c != null) {
            return c27165c;
        }
        throw new IllegalArgumentException("Required value was null.");
    }

    /* JADX INFO: renamed from: R */
    public final void m166957R(Throwable th, final Function0 function0) {
        ErrorView errorView = m166956Q().f192276f;
        InterfaceC27259b interfaceC27259b = this.f192038b;
        if (interfaceC27259b == null) {
            Intrinsics.m151734B("errorFormatter");
            interfaceC27259b = null;
        }
        errorView.setErrorText(interfaceC27259b.mo166994a(th));
        m166956Q().f192276f.setErrorButtonListener(new View.OnClickListener() { // from class: ru.yoomoney.sdk.kassa.payments.contract.d1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                C27101d0.m166946S(function0, view);
            }
        });
        ViewAnimator viewAnimator = m166956Q().f192284n;
        Intrinsics.m151743i(viewAnimator, "binding.rootContainer");
        ErrorView errorView2 = m166956Q().f192276f;
        Intrinsics.m151743i(errorView2, "binding.errorView");
        C27269j.m167007a(viewAnimator, errorView2);
        LoadingView loadingView = m166956Q().f192280j;
        Intrinsics.m151743i(loadingView, "binding.loadingView");
        ViewGroup.LayoutParams layoutParams = loadingView.getLayoutParams();
        if (layoutParams == null) {
            throw new NullPointerException("null cannot be cast to non-null type android.view.ViewGroup.LayoutParams");
        }
        ViewAnimator viewAnimator2 = m166956Q().f192284n;
        Intrinsics.m151743i(viewAnimator2, "binding.rootContainer");
        layoutParams.height = ViewExtensionsKt.getViewHeight(viewAnimator2);
        loadingView.setLayoutParams(layoutParams);
    }

    /* JADX WARN: Code duplicated, block: B:159:0x05c6  */
    /* JADX WARN: Code duplicated, block: B:162:0x05fb  */
    /* JADX WARN: Code duplicated, block: B:165:0x0691  */
    /* JADX WARN: Code duplicated, block: B:167:0x06a4  */
    /* JADX WARN: Code duplicated, block: B:74:0x0223  */
    /* JADX WARN: Code duplicated, block: B:97:0x02be  */
    /* JADX WARN: Instruction removed from duplicated block: B:159:0x05c6, please report this as an issue */
    /* JADX INFO: renamed from: T */
    public final void m166958T(AbstractC27097c.a aVar) {
        Object aVar2;
        LinearLayout linearLayout;
        boolean z2;
        SpannableStringBuilder spannableStringBuilder;
        String str;
        LoadingView loadingView;
        ViewGroup.LayoutParams layoutParams;
        String str2;
        ViewAnimator viewAnimator = m166956Q().f192284n;
        Intrinsics.m151743i(viewAnimator, "binding.rootContainer");
        FrameLayout frameLayout = m166956Q().f192274d;
        Intrinsics.m151743i(frameLayout, "binding.contentView");
        C27269j.m167007a(viewAnimator, frameLayout);
        if (aVar.f192017c) {
            this.f192047l.m296k();
            ViewExtensions.m166275e(m166956Q().f192294x.getBackButton());
        } else {
            requireActivity().getOnBackPressedDispatcher().m313i(this, this.f192047l);
            m166956Q().f192294x.onBackButton(new p());
        }
        m166956Q().f192293w.setText(aVar.f192015a);
        m166956Q().f192290t.setText(aVar.f192016b);
        AbstractC27367a0 abstractC27367a0Mo166975a = aVar.f192021g.mo166975a();
        DialogTopBar dialogTopBar = m166956Q().f192294x;
        CharSequence title = abstractC27367a0Mo166975a.getTitle();
        if (title == null) {
            Context contextRequireContext = requireContext();
            Intrinsics.m151743i(contextRequireContext, "requireContext()");
            title = C27266g.m167002a(abstractC27367a0Mo166975a, contextRequireContext);
        }
        dialogTopBar.setTitle(title);
        TextView textView = m166956Q().f192291u;
        CharSequence charSequenceM166995a = C27260a.m166995a(abstractC27367a0Mo166975a.getCharge());
        Spannable spannableStringBuilder2 = charSequenceM166995a instanceof Spannable ? (Spannable) charSequenceM166995a : null;
        if (spannableStringBuilder2 == null) {
            spannableStringBuilder2 = new SpannableStringBuilder(charSequenceM166995a);
        }
        boolean z3 = true;
        spannableStringBuilder2.setSpan(new StyleSpan(1), 0, spannableStringBuilder2.length() - 2, 33);
        textView.setText(spannableStringBuilder2);
        C27405p fee = abstractC27367a0Mo166975a.getFee();
        Amount amount = fee != null ? fee.f192792b : null;
        CharSequence charSequenceM166995a2 = (amount == null || amount.getValue().compareTo(BigDecimal.ZERO) <= 0) ? null : C27260a.m166995a(amount);
        if (charSequenceM166995a2 != null) {
            LinearLayout linearLayout2 = m166956Q().f192277g;
            Intrinsics.m151743i(linearLayout2, "binding.feeLayout");
            C27270k.m167010c(linearLayout2, true);
            m166956Q().f192278h.setText(charSequenceM166995a2);
        } else {
            LinearLayout linearLayout3 = m166956Q().f192277g;
            Intrinsics.m151743i(linearLayout3, "binding.feeLayout");
            C27270k.m167010c(linearLayout3, false);
        }
        m166956Q().f192281k.setOnClickListener(new View.OnClickListener() { // from class: ru.yoomoney.sdk.kassa.payments.contract.b1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                C27101d0.m166955j0(this.f192014b, view);
            }
        });
        Intrinsics.m151744j(aVar, "<this>");
        boolean z4 = (!aVar.f192021g.mo166975a().getSavePaymentInstrument() || (str2 = aVar.f192024j) == null || StringsKt.m158041n0(str2)) ? false : true;
        boolean savePaymentMethodAllowed = aVar.f192021g.mo166975a().getSavePaymentMethodAllowed();
        AbstractC27138n0 abstractC27138n0 = aVar.f192021g;
        if (abstractC27138n0 instanceof AbstractC27138n0.g ? true : abstractC27138n0 instanceof AbstractC27138n0.h ? true : abstractC27138n0 instanceof AbstractC27138n0.a ? true : abstractC27138n0 instanceof AbstractC27138n0.d) {
            aVar2 = AbstractC27154v0.b.f192241a;
        } else if (abstractC27138n0 instanceof AbstractC27138n0.c) {
            SavePaymentMethod savePaymentMethod = aVar.f192020f;
            SavePaymentMethodOptionTexts savePaymentMethodOptionTexts = aVar.f192025k;
            int i3 = C27156w0.f192247a[savePaymentMethod.ordinal()];
            if (i3 != 1) {
                if (i3 != 2) {
                    if (i3 != 3) {
                        throw new NoWhenBranchMatchedException();
                    }
                    if (z4 && savePaymentMethodAllowed) {
                        aVar2 = new AbstractC27154v0.c(savePaymentMethodOptionTexts.getSwitchRecurrentOnBindOnTitle(), savePaymentMethodOptionTexts.getSwitchRecurrentOnBindOnSubtitle(), savePaymentMethodOptionTexts.getScreenRecurrentOnBindOnTitle(), savePaymentMethodOptionTexts.getScreenRecurrentOnBindOnText());
                    } else if (z4) {
                        aVar2 = new AbstractC27154v0.c(savePaymentMethodOptionTexts.getSwitchRecurrentOffBindOnTitle(), savePaymentMethodOptionTexts.getSwitchRecurrentOffBindOnSubtitle(), savePaymentMethodOptionTexts.getScreenRecurrentOffBindOnTitle(), savePaymentMethodOptionTexts.getScreenRecurrentOffBindOnText());
                    } else if (savePaymentMethodAllowed) {
                        aVar2 = new AbstractC27154v0.c(savePaymentMethodOptionTexts.getSwitchRecurrentOnBindOffTitle(), savePaymentMethodOptionTexts.getSwitchRecurrentOnBindOffSubtitle(), savePaymentMethodOptionTexts.getScreenRecurrentOnBindOffTitle(), savePaymentMethodOptionTexts.getScreenRecurrentOnBindOffText());
                    } else {
                        aVar2 = AbstractC27154v0.b.f192241a;
                    }
                } else if (z4) {
                    aVar2 = new AbstractC27154v0.c(savePaymentMethodOptionTexts.getSwitchRecurrentOffBindOnTitle(), savePaymentMethodOptionTexts.getSwitchRecurrentOffBindOnSubtitle(), savePaymentMethodOptionTexts.getScreenRecurrentOffBindOnTitle(), savePaymentMethodOptionTexts.getScreenRecurrentOffBindOnText());
                } else {
                    aVar2 = AbstractC27154v0.b.f192241a;
                }
            } else if (z4 && savePaymentMethodAllowed) {
                aVar2 = new AbstractC27154v0.a(savePaymentMethodOptionTexts.getMessageRecurrentOnBindOnTitle(), savePaymentMethodOptionTexts.getMessageRecurrentOnBindOnSubtitle(), savePaymentMethodOptionTexts.getScreenRecurrentOnBindOnTitle(), savePaymentMethodOptionTexts.getScreenRecurrentOnBindOnText());
            } else if (z4) {
                aVar2 = new AbstractC27154v0.a(savePaymentMethodOptionTexts.getMessageRecurrentOffBindOnTitle(), savePaymentMethodOptionTexts.getMessageRecurrentOffBindOnSubtitle(), savePaymentMethodOptionTexts.getScreenRecurrentOffBindOnTitle(), savePaymentMethodOptionTexts.getScreenRecurrentOffBindOnText());
            } else if (savePaymentMethodAllowed) {
                aVar2 = new AbstractC27154v0.a(savePaymentMethodOptionTexts.getMessageRecurrentOnBindOffTitle(), savePaymentMethodOptionTexts.getMessageRecurrentOnBindOffSubtitle(), savePaymentMethodOptionTexts.getScreenRecurrentOnBindOffTitle(), savePaymentMethodOptionTexts.getScreenRecurrentOnBindOffText());
            } else {
                aVar2 = AbstractC27154v0.b.f192241a;
            }
        } else if (abstractC27138n0 instanceof AbstractC27138n0.e) {
            SavePaymentMethod savePaymentMethod2 = aVar.f192020f;
            SavePaymentMethodOptionTexts savePaymentMethodOptionTexts2 = aVar.f192025k;
            int i4 = C27156w0.f192247a[savePaymentMethod2.ordinal()];
            if (i4 != 1) {
                aVar2 = (i4 == 3 && savePaymentMethodAllowed) ? new AbstractC27154v0.c(savePaymentMethodOptionTexts2.getSwitchRecurrentOnSBPTitle(), savePaymentMethodOptionTexts2.getSwitchRecurrentOnBindOffSubtitle(), savePaymentMethodOptionTexts2.getScreenRecurrentOnBindOffTitle(), savePaymentMethodOptionTexts2.getScreenRecurrentOnBindOffText()) : AbstractC27154v0.b.f192241a;
            } else {
                aVar2 = savePaymentMethodAllowed ? new AbstractC27154v0.a(savePaymentMethodOptionTexts2.getMessageRecurrentOnSBPTitle(), savePaymentMethodOptionTexts2.getMessageRecurrentOnBindOffSubtitle(), savePaymentMethodOptionTexts2.getScreenRecurrentOnSberpayTitle(), savePaymentMethodOptionTexts2.getScreenRecurrentOnSberpayText()) : AbstractC27154v0.b.f192241a;
            }
        } else if (abstractC27138n0 instanceof AbstractC27138n0.b) {
            SavePaymentMethod savePaymentMethod3 = aVar.f192020f;
            SavePaymentMethodOptionTexts savePaymentMethodOptionTexts3 = aVar.f192025k;
            int i5 = C27156w0.f192247a[savePaymentMethod3.ordinal()];
            if (i5 != 1) {
                if (i5 == 3 && savePaymentMethodAllowed) {
                    aVar2 = new AbstractC27154v0.c(savePaymentMethodOptionTexts3.getSwitchRecurrentOnBindOffTitle(), savePaymentMethodOptionTexts3.getSwitchRecurrentOnBindOffSubtitle(), savePaymentMethodOptionTexts3.getScreenRecurrentOnBindOffTitle(), savePaymentMethodOptionTexts3.getScreenRecurrentOnBindOffText());
                } else {
                    aVar2 = AbstractC27154v0.b.f192241a;
                }
            } else if (savePaymentMethodAllowed) {
                aVar2 = new AbstractC27154v0.a(savePaymentMethodOptionTexts3.getMessageRecurrentOnBindOffTitle(), savePaymentMethodOptionTexts3.getMessageRecurrentOnBindOffSubtitle(), savePaymentMethodOptionTexts3.getScreenRecurrentOnSberpayTitle(), savePaymentMethodOptionTexts3.getScreenRecurrentOnSberpayText());
            } else {
                aVar2 = AbstractC27154v0.b.f192241a;
            }
        } else {
            if (!(abstractC27138n0 instanceof AbstractC27138n0.f)) {
                throw new NoWhenBranchMatchedException();
            }
            SavePaymentMethod savePaymentMethod4 = aVar.f192020f;
            SavePaymentMethodOptionTexts savePaymentMethodOptionTexts4 = aVar.f192025k;
            int i6 = C27156w0.f192247a[savePaymentMethod4.ordinal()];
            if (i6 != 1) {
                aVar2 = (i6 == 3 && savePaymentMethodAllowed) ? new AbstractC27154v0.c(savePaymentMethodOptionTexts4.getSwitchRecurrentOnSberPayTitle(), savePaymentMethodOptionTexts4.getSwitchRecurrentOnBindOffSubtitle(), savePaymentMethodOptionTexts4.getScreenRecurrentOnBindOffTitle(), savePaymentMethodOptionTexts4.getScreenRecurrentOnBindOffText()) : AbstractC27154v0.b.f192241a;
            } else {
                aVar2 = savePaymentMethodAllowed ? new AbstractC27154v0.a(savePaymentMethodOptionTexts4.getMessageRecurrentOnSberPayTitle(), savePaymentMethodOptionTexts4.getMessageRecurrentOnBindOffSubtitle(), savePaymentMethodOptionTexts4.getScreenRecurrentOnSberpayTitle(), savePaymentMethodOptionTexts4.getScreenRecurrentOnSberpayText()) : AbstractC27154v0.b.f192241a;
            }
        }
        if (aVar2 instanceof AbstractC27154v0.c) {
            AbstractC27154v0.c cVar = (AbstractC27154v0.c) aVar2;
            boolean z5 = aVar.f192018d || aVar.f192019e;
            SwitchWithDescriptionView setUpSwitchSavePaymentMethodOption$lambda$13 = m166956Q().f192287q;
            setUpSwitchSavePaymentMethodOption$lambda$13.setTitle(cVar.f192242a);
            TextView textView2 = (TextView) setUpSwitchSavePaymentMethodOption$lambda$13.findViewById(R.id.f191256I);
            textView2.setMovementMethod(LinkMovementMethod.getInstance());
            textView2.setText(C27877l.m167201a(cVar.f192243b, new C27126j0(this, cVar)));
            Intrinsics.m151743i(setUpSwitchSavePaymentMethodOption$lambda$13, "setUpSwitchSavePaymentMethodOption$lambda$13");
            SwitchWithDescriptionViewKt.onCheckedChangedListener(setUpSwitchSavePaymentMethodOption$lambda$13, null);
            setUpSwitchSavePaymentMethodOption$lambda$13.setChecked(z5);
            SwitchWithDescriptionViewKt.onCheckedChangedListener(setUpSwitchSavePaymentMethodOption$lambda$13, new C27129k0(this));
            TextCaption1View textCaption1View = m166956Q().f192286p;
            Intrinsics.m151743i(textCaption1View, "binding.savePaymentMethodMessageTitle");
            C27270k.m167010c(textCaption1View, false);
            TextCaption1View textCaption1View2 = m166956Q().f192285o;
            Intrinsics.m151743i(textCaption1View2, "binding.savePaymentMethodMessageSubTitle");
            C27270k.m167010c(textCaption1View2, false);
            SwitchWithDescriptionView switchWithDescriptionView = m166956Q().f192287q;
            Intrinsics.m151743i(switchWithDescriptionView, "binding.savePaymentMethodSelection");
            C27270k.m167010c(switchWithDescriptionView, true);
        } else if (aVar2 instanceof AbstractC27154v0.a) {
            AbstractC27154v0.a aVar3 = (AbstractC27154v0.a) aVar2;
            m166956Q().f192286p.setText(aVar3.f192237a);
            TextCaption1View textCaption1View3 = m166956Q().f192285o;
            textCaption1View3.setText(C27877l.m167201a(aVar3.f192238b, new C27123i0(this, aVar3)));
            textCaption1View3.setMovementMethod(LinkMovementMethod.getInstance());
            TextCaption1View textCaption1View4 = m166956Q().f192286p;
            Intrinsics.m151743i(textCaption1View4, "binding.savePaymentMethodMessageTitle");
            C27270k.m167010c(textCaption1View4, true);
            TextCaption1View textCaption1View5 = m166956Q().f192285o;
            Intrinsics.m151743i(textCaption1View5, "binding.savePaymentMethodMessageSubTitle");
            C27270k.m167010c(textCaption1View5, true);
            SwitchWithDescriptionView switchWithDescriptionView2 = m166956Q().f192287q;
            Intrinsics.m151743i(switchWithDescriptionView2, "binding.savePaymentMethodSelection");
            C27270k.m167010c(switchWithDescriptionView2, false);
        } else if (aVar2 instanceof AbstractC27154v0.b) {
            TextCaption1View textCaption1View6 = m166956Q().f192286p;
            Intrinsics.m151743i(textCaption1View6, "binding.savePaymentMethodMessageTitle");
            C27270k.m167010c(textCaption1View6, false);
            TextCaption1View textCaption1View7 = m166956Q().f192285o;
            Intrinsics.m151743i(textCaption1View7, "binding.savePaymentMethodMessageSubTitle");
            C27270k.m167010c(textCaption1View7, false);
            SwitchWithDescriptionView switchWithDescriptionView3 = m166956Q().f192287q;
            Intrinsics.m151743i(switchWithDescriptionView3, "binding.savePaymentMethodSelection");
            C27270k.m167010c(switchWithDescriptionView3, false);
        }
        m166956Q().f192281k.setEnabled(m166952c0(aVar.f192021g.mo166975a()));
        LinearLayout linearLayout4 = m166956Q().f192292v;
        Intrinsics.m151743i(linearLayout4, "binding.switches");
        if ((aVar.f192022h instanceof C27413t) && aVar.f192020f == SavePaymentMethod.OFF) {
            z3 = false;
        }
        C27270k.m167010c(linearLayout4, z3);
        AbstractC27138n0 abstractC27138n1 = aVar.f192021g;
        if (!(abstractC27138n1 instanceof AbstractC27138n0.g)) {
            if (abstractC27138n1 instanceof AbstractC27138n0.h) {
                AbstractC27138n0.h hVar = (AbstractC27138n0.h) abstractC27138n1;
                boolean z6 = hVar.f192184b;
                SwitchWithDescriptionView switchWithDescriptionView4 = m166956Q().f192272b;
                Intrinsics.m151743i(switchWithDescriptionView4, "binding.allowWalletLinking");
                C27270k.m167010c(switchWithDescriptionView4, z6);
                m166956Q().f192272b.setTitle(getString(R.string.f191485N));
                m166956Q().f192272b.setDescription(m166956Q().f192272b.getContext().getString(R.string.f191464B));
                m166956Q().f192272b.setChecked(hVar.f192185c);
                String strJ = StringsKt.m157963J(hVar.f192183a.getPan(), "*", "•", false, 4, null);
                EnumC27378g brand = hVar.f192183a.getBrand();
                BankCardView setUpLinkedBankCardView$lambda$22 = m166956Q().f192273c;
                Intrinsics.m151743i(setUpLinkedBankCardView$lambda$22, "setUpLinkedBankCardView$lambda$22");
                C27878m.m167203b(setUpLinkedBankCardView$lambda$22);
                setUpLinkedBankCardView$lambda$22.presetBankCardInfo(strJ);
                m166956Q().f192273c.showBankLogo(C27868c.m167196b(strJ, brand));
                setUpLinkedBankCardView$lambda$22.setOnPresetBankCardReadyListener(new C27117g0(this));
                setUpLinkedBankCardView$lambda$22.setOnBankCardNotReadyListener(new C27120h0(this));
                linearLayout = m166956Q().f192292v;
                Intrinsics.m151743i(linearLayout, "binding.switches");
                z2 = hVar.f192184b;
            } else if (abstractC27138n1 instanceof AbstractC27138n0.d) {
                AbstractC27138n0.d dVar = (AbstractC27138n0.d) abstractC27138n1;
                String first = dVar.f192173a.getFirst();
                String last = dVar.f192173a.getLast();
                EnumC27378g brand2 = dVar.f192173a.getBrand();
                m166956Q().f192272b.setChecked(dVar.f192174b);
                String str3 = first + "••••••" + last;
                BankCardView setUpLinkedBankCardView$lambda$23 = m166956Q().f192273c;
                Intrinsics.m151743i(setUpLinkedBankCardView$lambda$23, "setUpLinkedBankCardView$lambda$22");
                C27878m.m167203b(setUpLinkedBankCardView$lambda$23);
                setUpLinkedBankCardView$lambda$23.presetBankCardInfo(str3);
                m166956Q().f192273c.showBankLogo(C27868c.m167196b(str3, brand2));
                setUpLinkedBankCardView$lambda$23.setOnPresetBankCardReadyListener(new C27117g0(this));
                setUpLinkedBankCardView$lambda$23.setOnBankCardNotReadyListener(new C27120h0(this));
            } else if (abstractC27138n1 instanceof AbstractC27138n0.b) {
                m166961a0(((AbstractC27138n0.b) abstractC27138n1).f192171b);
            } else if (abstractC27138n1 instanceof AbstractC27138n0.c) {
                m166961a0(null);
            } else if (abstractC27138n1 instanceof AbstractC27138n0.f) {
                m166959U(aVar, ((AbstractC27138n0.f) abstractC27138n1).f192177b);
            } else if (abstractC27138n1 instanceof AbstractC27138n0.a) {
                m166962d0().mo167043b(AbstractC27426d.c.f192836a);
            } else if (abstractC27138n1 instanceof AbstractC27138n0.e) {
                m166966k0();
            }
            TextView textView3 = m166956Q().f192279i;
            spannableStringBuilder = new SpannableStringBuilder();
            str = aVar.f192026l;
            if (str == null) {
                Context context = requireContext();
                Intrinsics.m151743i(context, "requireContext()");
                Intrinsics.m151744j(context, "context");
                str = context.getString(R.string.f191548z) + context.getString(R.string.f191462A);
            }
            spannableStringBuilder.append((CharSequence) C27877l.m167201a(str, new C27095b0(this)));
            if (aVar.f192023i) {
                spannableStringBuilder.append((CharSequence) "\n");
                Context context2 = requireContext();
                Intrinsics.m151743i(context2, "requireContext()");
                int i7 = R.string.f191529p0;
                int i8 = R.string.f191531q0;
                C27098c0 action = new C27098c0(this);
                Intrinsics.m151744j(context2, "context");
                Intrinsics.m151744j(action, "action");
                CharSequence firstMessagePart = context2.getText(i7);
                Intrinsics.m151743i(firstMessagePart, "context.getText(firstMessagePartRes)");
                CharSequence secondMessagePart = context2.getText(i8);
                Intrinsics.m151743i(secondMessagePart, "context.getText(secondMessagePartRes)");
                Intrinsics.m151744j(firstMessagePart, "firstMessagePart");
                Intrinsics.m151744j(secondMessagePart, "secondMessagePart");
                Intrinsics.m151744j(action, "action");
                StringBuilder sb = new StringBuilder();
                sb.append((Object) firstMessagePart);
                sb.append(' ');
                sb.append((Object) secondMessagePart);
                SpannableStringBuilder spannableStringBuilder3 = new SpannableStringBuilder(sb.toString());
                spannableStringBuilder3.setSpan(new C27875j(action), spannableStringBuilder3.length() - secondMessagePart.length(), spannableStringBuilder3.length(), 33);
                spannableStringBuilder.append((CharSequence) spannableStringBuilder3);
            }
            textView3.setText(spannableStringBuilder);
            textView3.setMovementMethod(LinkMovementMethod.getInstance());
            ViewAnimator viewAnimator2 = m166956Q().f192284n;
            Intrinsics.m151743i(viewAnimator2, "binding.rootContainer");
            SharedElementTransitionUtilsKt.resumePostponedTransition(this, viewAnimator2);
            loadingView = m166956Q().f192280j;
            Intrinsics.m151743i(loadingView, "binding.loadingView");
            layoutParams = loadingView.getLayoutParams();
            if (layoutParams != null) {
                throw new NullPointerException("null cannot be cast to non-null type android.view.ViewGroup.LayoutParams");
            }
            ViewAnimator viewAnimator3 = m166956Q().f192284n;
            Intrinsics.m151743i(viewAnimator3, "binding.rootContainer");
            layoutParams.height = ViewExtensionsKt.getViewHeight(viewAnimator3);
            loadingView.setLayoutParams(layoutParams);
        }
        AbstractC27138n0.g gVar = (AbstractC27138n0.g) abstractC27138n1;
        boolean z7 = gVar.f192181d;
        SwitchWithDescriptionView switchWithDescriptionView5 = m166956Q().f192272b;
        Intrinsics.m151743i(switchWithDescriptionView5, "binding.allowWalletLinking");
        C27270k.m167010c(switchWithDescriptionView5, z7);
        m166956Q().f192272b.setTitle(getString(R.string.f191485N));
        m166956Q().f192272b.setDescription(m166956Q().f192272b.getContext().getString(R.string.f191464B));
        m166960Z(gVar, gVar.f192178a);
        linearLayout = m166956Q().f192292v;
        Intrinsics.m151743i(linearLayout, "binding.switches");
        z2 = gVar.f192181d;
        C27270k.m167010c(linearLayout, z2);
        TextView textView4 = m166956Q().f192279i;
        spannableStringBuilder = new SpannableStringBuilder();
        str = aVar.f192026l;
        if (str == null) {
            Context context3 = requireContext();
            Intrinsics.m151743i(context3, "requireContext()");
            Intrinsics.m151744j(context3, "context");
            str = context3.getString(R.string.f191548z) + context3.getString(R.string.f191462A);
        }
        spannableStringBuilder.append((CharSequence) C27877l.m167201a(str, new C27095b0(this)));
        if (aVar.f192023i) {
            spannableStringBuilder.append((CharSequence) "\n");
            Context context4 = requireContext();
            Intrinsics.m151743i(context4, "requireContext()");
            int i9 = R.string.f191529p0;
            int i10 = R.string.f191531q0;
            C27098c0 action2 = new C27098c0(this);
            Intrinsics.m151744j(context4, "context");
            Intrinsics.m151744j(action2, "action");
            CharSequence firstMessagePart2 = context4.getText(i9);
            Intrinsics.m151743i(firstMessagePart2, "context.getText(firstMessagePartRes)");
            CharSequence secondMessagePart2 = context4.getText(i10);
            Intrinsics.m151743i(secondMessagePart2, "context.getText(secondMessagePartRes)");
            Intrinsics.m151744j(firstMessagePart2, "firstMessagePart");
            Intrinsics.m151744j(secondMessagePart2, "secondMessagePart");
            Intrinsics.m151744j(action2, "action");
            StringBuilder sb2 = new StringBuilder();
            sb2.append((Object) firstMessagePart2);
            sb2.append(' ');
            sb2.append((Object) secondMessagePart2);
            SpannableStringBuilder spannableStringBuilder4 = new SpannableStringBuilder(sb2.toString());
            spannableStringBuilder4.setSpan(new C27875j(action2), spannableStringBuilder4.length() - secondMessagePart2.length(), spannableStringBuilder4.length(), 33);
            spannableStringBuilder.append((CharSequence) spannableStringBuilder4);
        }
        textView4.setText(spannableStringBuilder);
        textView4.setMovementMethod(LinkMovementMethod.getInstance());
        ViewAnimator viewAnimator4 = m166956Q().f192284n;
        Intrinsics.m151743i(viewAnimator4, "binding.rootContainer");
        SharedElementTransitionUtilsKt.resumePostponedTransition(this, viewAnimator4);
        loadingView = m166956Q().f192280j;
        Intrinsics.m151743i(loadingView, "binding.loadingView");
        layoutParams = loadingView.getLayoutParams();
        if (layoutParams != null) {
            throw new NullPointerException("null cannot be cast to non-null type android.view.ViewGroup.LayoutParams");
        }
        ViewAnimator viewAnimator5 = m166956Q().f192284n;
        Intrinsics.m151743i(viewAnimator5, "binding.rootContainer");
        layoutParams.height = ViewExtensionsKt.getViewHeight(viewAnimator5);
        loadingView.setLayoutParams(layoutParams);
    }

    /* JADX INFO: renamed from: U */
    public final void m166959U(AbstractC27097c.a aVar, String str) {
        boolean zM157911i;
        if (str != null) {
            m166956Q().f192282l.setText(str);
        }
        if (aVar.f192022h instanceof C27413t) {
            ConstraintLayout constraintLayout = m166956Q().f192288r.f192332a;
            Intrinsics.m151743i(constraintLayout, "binding.sberPayView.root");
            C27878m.m167203b(constraintLayout);
            m166956Q().f192281k.setEnabled(true);
            m166956Q().f192281k.setOnClickListener(new View.OnClickListener() { // from class: ru.yoomoney.sdk.kassa.payments.contract.g1
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    C27101d0.m166953e0(this.f192129b, view);
                }
            });
            return;
        }
        PrimaryButtonView primaryButtonView = m166956Q().f192281k;
        CharSequence text = m166956Q().f192282l.getText();
        if (text != null) {
            Regex regex = C27262c.f192601a;
            Intrinsics.m151744j(text, "<this>");
            zM157911i = C27262c.f192601a.m157911i(text);
        } else {
            zM157911i = false;
        }
        primaryButtonView.setEnabled(zM157911i);
        LinearLayout linearLayout = m166956Q().f192283m;
        Intrinsics.m151743i(linearLayout, "binding.phoneInputContainer");
        C27878m.m167203b(linearLayout);
        m166956Q().f192281k.setOnClickListener(new View.OnClickListener() { // from class: ru.yoomoney.sdk.kassa.payments.contract.h1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                C27101d0.m166954h0(this.f192132b, view);
            }
        });
    }

    /* JADX INFO: renamed from: Z */
    public final void m166960Z(final AbstractC27138n0.g gVar, final Wallet wallet) {
        ConstraintLayout constraintLayout = m166956Q().f192295y.f192352a;
        Intrinsics.m151743i(constraintLayout, "binding.yooMoneyAccountView.root");
        C27878m.m167203b(constraintLayout);
        TextView textView = m166956Q().f192295y.f192355d;
        Intrinsics.m151743i(textView, "binding.yooMoneyAccountView.yooSubtitle");
        C27878m.m167203b(textView);
        TextView textView2 = m166956Q().f192295y.f192353b;
        Intrinsics.m151743i(textView2, "binding.yooMoneyAccountView.yooAction");
        C27878m.m167203b(textView2);
        TextView textView3 = m166956Q().f192295y.f192356e;
        String walletId = gVar.f192179b;
        if (walletId == null) {
            walletId = wallet.getWalletId();
        }
        textView3.setText(walletId);
        TextView textView4 = m166956Q().f192295y.f192355d;
        Amount balance = wallet.getBalance();
        Unit unit = null;
        textView4.setText(balance != null ? C27260a.m166995a(balance) : null);
        m166956Q().f192272b.setChecked(gVar.f192182e);
        String str = gVar.f192180c;
        if (str != null) {
            RequestCreator requestCreatorM119636g = Picasso.m119592h().m119600j(Uri.parse(str)).m119636g(R.drawable.f191226u0);
            Intrinsics.m151743i(requestCreatorM119636g, "get().load(Uri.parse(it)….drawable.ym_user_avatar)");
            PicassoExtensionsKt.cropToCircle(requestCreatorM119636g).m119633d(m166956Q().f192295y.f192354c);
            unit = Unit.f175455a;
        }
        if (unit == null) {
            m166956Q().f192295y.f192354c.setImageResource(R.drawable.f191226u0);
        }
        m166956Q().f192295y.f192353b.setOnClickListener(new View.OnClickListener() { // from class: ru.yoomoney.sdk.kassa.payments.contract.e1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                C27101d0.m166949X(this.f192116b, gVar, wallet, view);
            }
        });
    }

    /* JADX INFO: renamed from: a0 */
    public final void m166961a0(C27421y c27421y) {
        BankCardView setUpBankCardView$lambda$21 = m166956Q().f192273c;
        Intrinsics.m151743i(setUpBankCardView$lambda$21, "setUpBankCardView$lambda$21");
        C27878m.m167203b(setUpBankCardView$lambda$21);
        if (c27421y == null) {
            setUpBankCardView$lambda$21.setOnBankCardReadyListener(new i());
            setUpBankCardView$lambda$21.setOnBankCardScanListener(new j());
        } else if (c27421y.f192818f) {
            BankCardView bankCardView = m166956Q().f192273c;
            bankCardView.presetBankCardInfo(c27421y.f192820h);
            bankCardView.showBankLogo(C27868c.m167196b(c27421y.f192820h, c27421y.f192819g));
            bankCardView.setOnPresetBankCardReadyListener(new C27114f0(this, c27421y));
        } else {
            m166963f0(c27421y);
        }
        setUpBankCardView$lambda$21.setOnBankCardNotReadyListener(new k());
        setUpBankCardView$lambda$21.setOnBankCardScanListener(new l());
    }

    /* JADX INFO: renamed from: d0 */
    public final InterfaceC27425c m166962d0() {
        InterfaceC27425c interfaceC27425c = this.f192040d;
        if (interfaceC27425c != null) {
            return interfaceC27425c;
        }
        Intrinsics.m151734B("router");
        return null;
    }

    /* JADX INFO: renamed from: f0 */
    public final void m166963f0(final C27421y c27421y) {
        BankCardView bankCardView = m166956Q().f192273c;
        bankCardView.setCardData(c27421y.f192820h);
        bankCardView.setChangeCardAvailable(false);
        bankCardView.hideAdditionalInfo();
        bankCardView.showBankLogo(C27868c.m167196b(c27421y.f192820h, c27421y.f192819g));
        m166956Q().f192281k.setEnabled(true);
        m166956Q().f192281k.setOnClickListener(new View.OnClickListener() { // from class: ru.yoomoney.sdk.kassa.payments.contract.f1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                C27101d0.m166950Y(this.f192124b, c27421y, view);
            }
        });
    }

    /* JADX INFO: renamed from: g0 */
    public final RuntimeViewModel m166964g0() {
        return (RuntimeViewModel) this.f192043h.getValue();
    }

    /* JADX INFO: renamed from: i0 */
    public final void m166965i0() {
        final float dimension = requireContext().getResources().getDimension(ru.yoomoney.sdk.gui.gui.R.dimen.f189830i);
        m166956Q().f192275e.getViewTreeObserver().addOnScrollChangedListener(new ViewTreeObserver.OnScrollChangedListener() { // from class: ru.yoomoney.sdk.kassa.payments.contract.j1
            @Override // android.view.ViewTreeObserver.OnScrollChangedListener
            public final void onScrollChanged() {
                C27101d0.m166947V(this.f192145b, dimension);
            }
        });
    }

    /* JADX INFO: renamed from: k0 */
    public final void m166966k0() {
        ConstraintLayout constraintLayout = m166956Q().f192289s.f192341a;
        Intrinsics.m151743i(constraintLayout, "binding.sbpView.root");
        C27878m.m167203b(constraintLayout);
        m166956Q().f192281k.setOnClickListener(new View.OnClickListener() { // from class: ru.yoomoney.sdk.kassa.payments.contract.i1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                C27101d0.m166948W(this.f192138b, view);
            }
        });
    }

    /* JADX INFO: renamed from: l0 */
    public final void m166967l0() {
        if (ContextExtensionsKt.isTablet(this)) {
            ViewAnimator viewAnimator = m166956Q().f192284n;
            Intrinsics.m151743i(viewAnimator, "binding.rootContainer");
            ViewGroup.LayoutParams layoutParams = viewAnimator.getLayoutParams();
            if (layoutParams == null) {
                throw new NullPointerException("null cannot be cast to non-null type android.view.ViewGroup.LayoutParams");
            }
            layoutParams.height = getResources().getDimensionPixelSize(R.dimen.f191145d);
            viewAnimator.setLayoutParams(layoutParams);
        }
        AppCompatEditText editText = m166956Q().f192282l.getEditText();
        Intrinsics.m151744j(editText, "<this>");
        new MaskFormatWatcher(MaskImpl.m165910a(new PhoneNumberUnderscoreSlotsParser().mo165940a("+7 ___ ___-__-__"))).m165992e(editText);
        m166956Q().f192282l.getEditText().setOnEditorActionListener(new TextView.OnEditorActionListener() { // from class: ru.yoomoney.sdk.kassa.payments.contract.c1
            @Override // android.widget.TextView.OnEditorActionListener
            public final boolean onEditorAction(TextView textView, int i3, KeyEvent keyEvent) {
                return C27101d0.m166951b0(this.f192030b, textView, i3, keyEvent);
            }
        });
        m166956Q().f192282l.getEditText().addTextChangedListener(new m());
        SwitchWithDescriptionView switchWithDescriptionView = m166956Q().f192272b;
        Intrinsics.m151743i(switchWithDescriptionView, "binding.allowWalletLinking");
        SwitchWithDescriptionViewKt.onCheckedChangedListener(switchWithDescriptionView, new n());
        m166965i0();
        m166956Q().f192273c.setBankCardAnalyticsLogger(new o());
    }

    @Override // androidx.fragment.app.Fragment
    public final void onActivityResult(int i3, int i4, Intent intent) throws IOException {
        Bundle extras;
        String string;
        if (i3 != 14269 || i4 != -1 || intent == null || (extras = intent.getExtras()) == null) {
            return;
        }
        String string2 = extras.getString(BankCardViewKt.EXTRA_CARD_NUMBER);
        if (string2 != null) {
            Intrinsics.m151743i(string2, "getString(EXTRA_CARD_NUMBER)");
            StringBuilder sb = new StringBuilder();
            int length = string2.length();
            for (int i5 = 0; i5 < length; i5++) {
                char cCharAt = string2.charAt(i5);
                if (Character.isDigit(cCharAt)) {
                    sb.append(cCharAt);
                }
            }
            string = sb.toString();
            Intrinsics.m151743i(string, "filterTo(StringBuilder(), predicate).toString()");
        } else {
            string = null;
        }
        int i6 = extras.getInt(BankCardViewKt.EXTRA_EXPIRY_MONTH);
        Integer numValueOf = Integer.valueOf(i6);
        if (i6 <= 0) {
            numValueOf = null;
        }
        int i7 = extras.getInt(BankCardViewKt.EXTRA_EXPIRY_YEAR);
        Integer numValueOf2 = Integer.valueOf(i7);
        if (i7 <= 0) {
            numValueOf2 = null;
        }
        m166956Q().f192273c.setBankCardInfo(string, numValueOf2 != null ? Integer.valueOf(numValueOf2.intValue() % 100) : null, numValueOf);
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
        this.f192038b = (InterfaceC27259b) c27184a.f192382d.f192427k.get();
        this.f192039c = (C27140o0.a) c27184a.f192394p.get();
        this.f192040d = (InterfaceC27425c) c27184a.f192382d.f192424h.get();
        C27186c c27186c = c27184a.f192382d;
        this.f192041f = c27186c.f192418b;
        this.f192042g = (InterfaceC27313f0) c27186c.f192429m.get();
        super.onAttach(context);
    }

    /* JADX WARN: Code duplicated, block: B:76:0x0206 A[PHI: r1
      0x0206: PHI (r1v3 int) = 
      (r1v2 int)
      (r1v6 int)
      (r1v7 int)
      (r1v8 int)
      (r1v9 int)
      (r1v10 int)
      (r1v11 int)
      (r1v12 int)
      (r1v13 int)
      (r1v14 int)
      (r1v15 int)
      (r1v16 int)
      (r1v17 int)
      (r1v18 int)
      (r1v19 int)
      (r1v20 int)
      (r1v21 int)
     binds: [B:3:0x001b, B:5:0x0026, B:7:0x0031, B:9:0x003c, B:11:0x0047, B:13:0x0052, B:15:0x005d, B:17:0x0068, B:19:0x0073, B:21:0x007e, B:23:0x0086, B:25:0x0094, B:27:0x00a0, B:29:0x00b0, B:31:0x00bc, B:33:0x00c8, B:35:0x00d0] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // androidx.fragment.app.Fragment
    public final View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
        View viewM41259a;
        View viewM41259a2;
        View viewM41259a3;
        Intrinsics.m151744j(inflater, "inflater");
        View viewInflate = inflater.inflate(R.layout.f191406A, viewGroup, false);
        int i3 = R.id.f191326e;
        SwitchWithDescriptionView switchWithDescriptionView = (SwitchWithDescriptionView) ViewBindings.m41259a(viewInflate, i3);
        if (switchWithDescriptionView != null) {
            i3 = R.id.f191346j;
            BankCardView bankCardView = (BankCardView) ViewBindings.m41259a(viewInflate, i3);
            if (bankCardView != null) {
                i3 = R.id.f191238C;
                FrameLayout frameLayout = (FrameLayout) ViewBindings.m41259a(viewInflate, i3);
                if (frameLayout != null) {
                    i3 = R.id.f191244E;
                    NestedScrollView nestedScrollView = (NestedScrollView) ViewBindings.m41259a(viewInflate, i3);
                    if (nestedScrollView != null) {
                        i3 = R.id.f191271N;
                        ErrorView errorView = (ErrorView) ViewBindings.m41259a(viewInflate, i3);
                        if (errorView != null) {
                            i3 = R.id.f191280Q;
                            LinearLayout linearLayout = (LinearLayout) ViewBindings.m41259a(viewInflate, i3);
                            if (linearLayout != null) {
                                i3 = R.id.f191283R;
                                TextView textView = (TextView) ViewBindings.m41259a(viewInflate, i3);
                                if (textView != null) {
                                    i3 = R.id.f191301X;
                                    TextView textView2 = (TextView) ViewBindings.m41259a(viewInflate, i3);
                                    if (textView2 != null) {
                                        i3 = R.id.f191304Y;
                                        LoadingView loadingView = (LoadingView) ViewBindings.m41259a(viewInflate, i3);
                                        if (loadingView != null) {
                                            i3 = R.id.f191315b0;
                                            PrimaryButtonView primaryButtonView = (PrimaryButtonView) ViewBindings.m41259a(viewInflate, i3);
                                            if (primaryButtonView != null && (viewM41259a = ViewBindings.m41259a(viewInflate, (i3 = R.id.f191323d0))) != null) {
                                                C27171i.m166980a(viewM41259a);
                                                i3 = R.id.f191331f0;
                                                CheckoutTextInputView checkoutTextInputView = (CheckoutTextInputView) ViewBindings.m41259a(viewInflate, i3);
                                                if (checkoutTextInputView != null) {
                                                    i3 = R.id.f191335g0;
                                                    LinearLayout linearLayout2 = (LinearLayout) ViewBindings.m41259a(viewInflate, i3);
                                                    if (linearLayout2 != null) {
                                                        ViewAnimator viewAnimator = (ViewAnimator) viewInflate;
                                                        i3 = R.id.f191359m0;
                                                        TextCaption1View textCaption1View = (TextCaption1View) ViewBindings.m41259a(viewInflate, i3);
                                                        if (textCaption1View != null) {
                                                            i3 = R.id.f191363n0;
                                                            TextCaption1View textCaption1View2 = (TextCaption1View) ViewBindings.m41259a(viewInflate, i3);
                                                            if (textCaption1View2 != null) {
                                                                i3 = R.id.f191367o0;
                                                                SwitchWithDescriptionView switchWithDescriptionView2 = (SwitchWithDescriptionView) ViewBindings.m41259a(viewInflate, i3);
                                                                if (switchWithDescriptionView2 != null && (viewM41259a2 = ViewBindings.m41259a(viewInflate, (i3 = R.id.f191392v0))) != null) {
                                                                    int i4 = R.id.f191389u0;
                                                                    if (((ImageView) ViewBindings.m41259a(viewM41259a2, i4)) == null) {
                                                                        throw new NullPointerException("Missing required view with ID: ".concat(viewM41259a2.getResources().getResourceName(i4)));
                                                                    }
                                                                    C27173k c27173k = new C27173k((ConstraintLayout) viewM41259a2);
                                                                    int i5 = R.id.f191398x0;
                                                                    View viewM41259a4 = ViewBindings.m41259a(viewInflate, i5);
                                                                    if (viewM41259a4 != null) {
                                                                        int i6 = R.id.f191395w0;
                                                                        if (((ImageView) ViewBindings.m41259a(viewM41259a4, i6)) != null) {
                                                                            i6 = R.id.f191294U1;
                                                                            if (((TextView) ViewBindings.m41259a(viewM41259a4, i6)) != null) {
                                                                                C27176n c27176n = new C27176n((ConstraintLayout) viewM41259a4);
                                                                                int i7 = R.id.f191297V1;
                                                                                TextBodyView textBodyView = (TextBodyView) ViewBindings.m41259a(viewInflate, i7);
                                                                                if (textBodyView != null) {
                                                                                    i7 = R.id.f191303X1;
                                                                                    TextView textView3 = (TextView) ViewBindings.m41259a(viewInflate, i7);
                                                                                    if (textView3 != null) {
                                                                                        i7 = R.id.f191309Z1;
                                                                                        LinearLayout linearLayout3 = (LinearLayout) ViewBindings.m41259a(viewInflate, i7);
                                                                                        if (linearLayout3 != null) {
                                                                                            i7 = R.id.f191313a2;
                                                                                            if (((LinearLayout) ViewBindings.m41259a(viewInflate, i7)) != null) {
                                                                                                i7 = R.id.f191321c2;
                                                                                                TextView textView4 = (TextView) ViewBindings.m41259a(viewInflate, i7);
                                                                                                if (textView4 != null) {
                                                                                                    i7 = R.id.f191345i2;
                                                                                                    DialogTopBar dialogTopBar = (DialogTopBar) ViewBindings.m41259a(viewInflate, i7);
                                                                                                    if (dialogTopBar != null && (viewM41259a3 = ViewBindings.m41259a(viewInflate, (i7 = R.id.f191373p2))) != null) {
                                                                                                        int i8 = R.id.f191365n2;
                                                                                                        TextView textView5 = (TextView) ViewBindings.m41259a(viewM41259a3, i8);
                                                                                                        if (textView5 != null) {
                                                                                                            i8 = R.id.f191369o2;
                                                                                                            ImageView imageView = (ImageView) ViewBindings.m41259a(viewM41259a3, i8);
                                                                                                            if (imageView != null) {
                                                                                                                i8 = R.id.f191377q2;
                                                                                                                TextView textView6 = (TextView) ViewBindings.m41259a(viewM41259a3, i8);
                                                                                                                if (textView6 != null) {
                                                                                                                    i8 = R.id.f191381r2;
                                                                                                                    TextView textView7 = (TextView) ViewBindings.m41259a(viewM41259a3, i8);
                                                                                                                    if (textView7 != null) {
                                                                                                                        this.f192048m = new C27165c(viewAnimator, switchWithDescriptionView, bankCardView, frameLayout, nestedScrollView, errorView, linearLayout, textView, textView2, loadingView, primaryButtonView, checkoutTextInputView, linearLayout2, viewAnimator, textCaption1View, textCaption1View2, switchWithDescriptionView2, c27173k, c27176n, textBodyView, textView3, linearLayout3, textView4, dialogTopBar, new C27180r((ConstraintLayout) viewM41259a3, textView5, imageView, textView6, textView7));
                                                                                                                        PrimaryButtonView primaryButtonView2 = m166956Q().f192281k;
                                                                                                                        InMemoryColorSchemeRepository inMemoryColorSchemeRepository = InMemoryColorSchemeRepository.INSTANCE;
                                                                                                                        Context contextRequireContext = requireContext();
                                                                                                                        Intrinsics.m151743i(contextRequireContext, "requireContext()");
                                                                                                                        primaryButtonView2.setBackgroundTintList(inMemoryColorSchemeRepository.backgroundStateList(contextRequireContext));
                                                                                                                        return m166956Q().f192271a;
                                                                                                                    }
                                                                                                                }
                                                                                                            }
                                                                                                        }
                                                                                                        throw new NullPointerException("Missing required view with ID: ".concat(viewM41259a3.getResources().getResourceName(i8)));
                                                                                                    }
                                                                                                }
                                                                                            }
                                                                                        }
                                                                                    }
                                                                                }
                                                                                i3 = i7;
                                                                            }
                                                                        }
                                                                        throw new NullPointerException("Missing required view with ID: ".concat(viewM41259a4.getResources().getResourceName(i6)));
                                                                    }
                                                                    i3 = i5;
                                                                }
                                                            }
                                                        }
                                                    }
                                                }
                                            }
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
    public final void onDestroyView() {
        View view = getView();
        if (view != null) {
            C27270k.m167008a(view);
        }
        super.onDestroyView();
        ViewPropertyAnimator viewPropertyAnimator = (ViewPropertyAnimator) this.f192044i.getValue();
        if (viewPropertyAnimator != null) {
            viewPropertyAnimator.cancel();
        }
        this.f192048m = null;
    }

    @Override // androidx.fragment.app.Fragment
    public final void onViewCreated(View view, Bundle bundle) {
        Intrinsics.m151744j(view, "view");
        if (!ContextExtensionsKt.isTablet(this)) {
            postponeEnterTransition();
        }
        super.onViewCreated(view, bundle);
        m166967l0();
        FragmentKt.m30876c(this, "ru.yoomoney.sdk.kassa.payments.impl.paymentAuth.TOKENIZE_RESULT_KEY", new c());
        RuntimeViewModel runtimeViewModelM166964g0 = m166964g0();
        LifecycleOwner viewLifecycleOwner = getViewLifecycleOwner();
        Intrinsics.m151743i(viewLifecycleOwner, "viewLifecycleOwner");
        CodeKt.m167214j(runtimeViewModelM166964g0, viewLifecycleOwner, new d(this), new e(this), new f());
    }
}
