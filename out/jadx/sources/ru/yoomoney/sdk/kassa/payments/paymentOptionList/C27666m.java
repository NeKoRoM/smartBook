package ru.yoomoney.sdk.kassa.payments.paymentOptionList;

import android.content.Context;
import android.content.DialogInterface;
import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.InsetDrawable;
import android.net.Uri;
import android.os.Bundle;
import android.os.Parcelable;
import android.text.Spannable;
import android.text.SpannableStringBuilder;
import android.text.style.TextAppearanceSpan;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.content.res.AppCompatResources;
import androidx.core.content.ContextCompat;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentKt;
import androidx.fragment.app.FragmentManager;
import androidx.p504lifecycle.LifecycleOwner;
import androidx.p504lifecycle.ViewModelProvider;
import androidx.p504lifecycle.ViewModelStore;
import androidx.p504lifecycle.YooKassaViewModelProvider;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.viewbinding.ViewBindings;
import com.squareup.picasso.Picasso;
import dagger.internal.Preconditions;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import ru.yoomoney.sdk.gui.dialog.YmAlertDialog;
import ru.yoomoney.sdk.kassa.payments.R;
import ru.yoomoney.sdk.kassa.payments.checkoutParameters.Amount;
import ru.yoomoney.sdk.kassa.payments.checkoutParameters.UiParameters;
import ru.yoomoney.sdk.kassa.payments.databinding.C27167e;
import ru.yoomoney.sdk.kassa.payments.errorFormatter.InterfaceC27259b;
import ru.yoomoney.sdk.kassa.payments.extensions.C27260a;
import ru.yoomoney.sdk.kassa.payments.extensions.C27266g;
import ru.yoomoney.sdk.kassa.payments.extensions.C27270k;
import ru.yoomoney.sdk.kassa.payments.model.AbstractC27367a0;
import ru.yoomoney.sdk.kassa.payments.model.AbstractWallet;
import ru.yoomoney.sdk.kassa.payments.model.BankCardPaymentOption;
import ru.yoomoney.sdk.kassa.payments.model.C27421y;
import ru.yoomoney.sdk.kassa.payments.model.LinkedCard;
import ru.yoomoney.sdk.kassa.payments.model.PaymentIdCscConfirmation;
import ru.yoomoney.sdk.kassa.payments.model.SBP;
import ru.yoomoney.sdk.kassa.payments.model.SberBank;
import ru.yoomoney.sdk.kassa.payments.model.Wallet;
import ru.yoomoney.sdk.kassa.payments.navigation.AbstractC27426d;
import ru.yoomoney.sdk.kassa.payments.navigation.InterfaceC27425c;
import ru.yoomoney.sdk.kassa.payments.p469di.C27181a;
import ru.yoomoney.sdk.kassa.payments.p469di.C27182b;
import ru.yoomoney.sdk.kassa.payments.p469di.component.C27184a;
import ru.yoomoney.sdk.kassa.payments.p469di.component.C27186c;
import ru.yoomoney.sdk.kassa.payments.p469di.module.C27217i0;
import ru.yoomoney.sdk.kassa.payments.p472ui.CheckoutAlertDialog;
import ru.yoomoney.sdk.kassa.payments.p472ui.ContextExtensionsKt;
import ru.yoomoney.sdk.kassa.payments.p472ui.DialogTopBar;
import ru.yoomoney.sdk.kassa.payments.p472ui.SharedElementTransitionUtilsKt;
import ru.yoomoney.sdk.kassa.payments.p472ui.ViewExtensionsKt;
import ru.yoomoney.sdk.kassa.payments.p472ui.swipe.SwipeConfig;
import ru.yoomoney.sdk.kassa.payments.p472ui.swipe.SwipeItemHelper;
import ru.yoomoney.sdk.kassa.payments.p472ui.view.ErrorView;
import ru.yoomoney.sdk.kassa.payments.p472ui.view.LoadingView;
import ru.yoomoney.sdk.kassa.payments.utils.C27868c;
import ru.yoomoney.sdk.march.CodeKt;
import ru.yoomoney.sdk.march.RuntimeViewModel;

/* JADX INFO: renamed from: ru.yoomoney.sdk.kassa.payments.paymentOptionList.m */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m150670d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0000\u0018\u00002\u00020\u00012\u00020\u0002B\u0007¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, m150671d2 = {"Lru/yoomoney/sdk/kassa/payments/paymentOptionList/m;", "Landroidx/fragment/app/Fragment;", "Lru/yoomoney/sdk/kassa/payments/paymentOptionList/s$a;", "<init>", "()V", "library_metricaRealRelease"}, m150672k = 1, m150673mv = {1, 8, 0})
@SourceDebugExtension
public final class C27666m extends Fragment implements C27690s.a {

    /* JADX INFO: renamed from: n */
    public static final /* synthetic */ int f193633n = 0;

    /* JADX INFO: renamed from: b */
    public UiParameters f193634b;

    /* JADX INFO: renamed from: c */
    public InterfaceC27259b f193635c;

    /* JADX INFO: renamed from: f */
    public C27182b.a f193637f;

    /* JADX INFO: renamed from: h */
    public InterfaceC27425c f193639h;

    /* JADX INFO: renamed from: i */
    public RecyclerView f193640i;

    /* JADX INFO: renamed from: j */
    public LoadingView f193641j;

    /* JADX INFO: renamed from: k */
    public ErrorView f193642k;

    /* JADX INFO: renamed from: m */
    public C27167e f193644m;

    /* JADX INFO: renamed from: d */
    public final Lazy f193636d = LazyKt.m150666b(new f());

    /* JADX INFO: renamed from: g */
    public final Lazy f193638g = LazyKt.m150666b(new g(this, new i()));

    /* JADX INFO: renamed from: l */
    public final Lazy f193643l = LazyKt.m150666b(new h());

    /* JADX INFO: renamed from: ru.yoomoney.sdk.kassa.payments.paymentOptionList.m$a */
    /* JADX INFO: loaded from: classes13.dex */
    public static final class a extends Lambda implements Function2<String, Bundle, Unit> {
        public a() {
            super(2);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            Object obj3;
            Bundle bundle = (Bundle) obj2;
            Intrinsics.m151744j((String) obj, "<anonymous parameter 0>");
            Intrinsics.m151744j(bundle, "bundle");
            Serializable serializable = bundle.getSerializable("ru.yoomoney.sdk.kassa.payments.impl.paymentAuth.MONEY_AUTH_RESULT_EXTRA");
            Intrinsics.m151742h(serializable, "null cannot be cast to non-null type ru.yoomoney.sdk.kassa.payments.navigation.Screen.MoneyAuth.Result");
            C27666m c27666m = C27666m.this;
            int i3 = C27666m.f193633n;
            RuntimeViewModel runtimeViewModelM167131a0 = c27666m.m167131a0();
            int iOrdinal = ((AbstractC27426d.c.a) serializable).ordinal();
            if (iOrdinal == 0) {
                obj3 = AbstractC27646h.l.f193547a;
            } else {
                if (iOrdinal != 1) {
                    throw new NoWhenBranchMatchedException();
                }
                obj3 = AbstractC27646h.k.f193546a;
            }
            runtimeViewModelM167131a0.m167267j(obj3);
            return Unit.f175455a;
        }
    }

    /* JADX INFO: renamed from: ru.yoomoney.sdk.kassa.payments.paymentOptionList.m$b */
    /* JADX INFO: loaded from: classes3.dex */
    public static final class b extends Lambda implements Function2<String, Bundle, Unit> {
        public b() {
            super(2);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            Bundle bundle = (Bundle) obj2;
            Intrinsics.m151744j((String) obj, "<anonymous parameter 0>");
            Intrinsics.m151744j(bundle, "bundle");
            Parcelable parcelable = bundle.getParcelable("ru.yoomoney.sdk.kassa.payments.impl.paymentAuth.UNBIND_CARD_RESULT_EXTRA");
            if (parcelable == null) {
                throw new IllegalArgumentException("Required value was null.");
            }
            Intrinsics.m151743i(parcelable, "requireNotNull(bundle.ge…NBIND_CARD_RESULT_EXTRA))");
            C27666m c27666m = C27666m.this;
            String str = ((AbstractC27426d.l.a) parcelable).f192854b;
            int i3 = C27666m.f193633n;
            View view = c27666m.getView();
            if (view != null) {
                String string = c27666m.getString(R.string.f191477H0, StringsKt.m158070F1(str, 4));
                Intrinsics.m151743i(string, "getString(\n             …takeLast(4)\n            )");
                C27270k.m167009b(view, string, R.color.f191132d, R.color.f191135g);
            }
            return Unit.f175455a;
        }
    }

    /* JADX INFO: renamed from: ru.yoomoney.sdk.kassa.payments.paymentOptionList.m$c */
    /* JADX INFO: loaded from: classes10.dex */
    public /* synthetic */ class c extends FunctionReferenceImpl implements Function1<AbstractC27654j, Unit> {
        public c(Object obj) {
            super(1, obj, C27666m.class, "showState", "showState(Lru/yoomoney/sdk/kassa/payments/paymentOptionList/PaymentOptionList$State;)V", 0);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Object obj) {
            AbstractC27654j p2 = (AbstractC27654j) obj;
            Intrinsics.m151744j(p2, "p0");
            C27666m c27666m = (C27666m) this.receiver;
            int i3 = C27666m.f193633n;
            c27666m.getClass();
            Picasso.m119592h().m119600j(Uri.parse(p2.mo167116a())).m119637h(c27666m.m167124Q().f192309c.getLogo().getDrawable()).m119633d(c27666m.m167124Q().f192309c.getLogo());
            boolean zIsTablet = ContextExtensionsKt.isTablet(c27666m);
            C27674o c27674o = new C27674o(p2, c27666m);
            if (zIsTablet) {
                c27674o.invoke();
            } else {
                FrameLayout frameLayout = c27666m.m167124Q().f192308b;
                Intrinsics.m151743i(frameLayout, "binding.contentContainer");
                SharedElementTransitionUtilsKt.changeViewWithAnimation(c27666m, frameLayout, c27674o);
            }
            return Unit.f175455a;
        }
    }

    /* JADX INFO: renamed from: ru.yoomoney.sdk.kassa.payments.paymentOptionList.m$d */
    /* JADX INFO: loaded from: classes12.dex */
    public /* synthetic */ class d extends FunctionReferenceImpl implements Function1<AbstractC27650i, Unit> {
        public d(Object obj) {
            super(1, obj, C27666m.class, "showEffect", "showEffect(Lru/yoomoney/sdk/kassa/payments/paymentOptionList/PaymentOptionList$Effect;)V", 0);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Object obj) {
            InterfaceC27425c interfaceC27425cM167129Z;
            AbstractC27426d abstractC27426d;
            AbstractC27650i p2 = (AbstractC27650i) obj;
            Intrinsics.m151744j(p2, "p0");
            C27666m c27666m = (C27666m) this.receiver;
            int i3 = C27666m.f193633n;
            c27666m.getClass();
            if (p2 instanceof AbstractC27650i.c) {
                AbstractC27650i.c cVar = (AbstractC27650i.c) p2;
                c27666m.m167129Z().mo167043b(new AbstractC27426d.b(cVar.f193573b, cVar.f193572a));
            } else if (p2 instanceof AbstractC27650i.d) {
                c27666m.m167129Z().mo167043b(new AbstractC27426d.i(((AbstractC27650i.d) p2).f193574a));
            } else {
                if (Intrinsics.m151739e(p2, AbstractC27650i.b.f193571a)) {
                    DialogTopBar dialogTopBar = c27666m.m167124Q().f192309c;
                    UiParameters uiParameters = c27666m.f193634b;
                    LoadingView loadingView = null;
                    if (uiParameters == null) {
                        Intrinsics.m151734B("uiParameters");
                        uiParameters = null;
                    }
                    dialogTopBar.setLogoVisible(uiParameters.getShowLogo());
                    LoadingView loadingView2 = c27666m.f193641j;
                    if (loadingView2 == null) {
                        Intrinsics.m151734B("loadingView");
                    } else {
                        loadingView = loadingView2;
                    }
                    View childAt = c27666m.m167124Q().f192308b.getChildAt(0);
                    if (childAt == null) {
                        c27666m.m167124Q().f192308b.addView(loadingView);
                    } else if (childAt != loadingView) {
                        c27666m.m167124Q().f192308b.removeView(childAt);
                        c27666m.m167124Q().f192308b.addView(loadingView);
                    }
                    interfaceC27425cM167129Z = c27666m.m167129Z();
                    abstractC27426d = AbstractC27426d.c.f192836a;
                } else if (p2 instanceof AbstractC27650i.a) {
                    interfaceC27425cM167129Z = c27666m.m167129Z();
                    abstractC27426d = AbstractC27426d.j.f192851a;
                } else if (p2 instanceof AbstractC27650i.g) {
                    c27666m.m167129Z().mo167043b(new AbstractC27426d.m(((AbstractC27650i.g) p2).f193577a));
                } else if (p2 instanceof AbstractC27650i.f) {
                    c27666m.m167129Z().mo167043b(new AbstractC27426d.l(((AbstractC27650i.f) p2).f193576a));
                } else if (p2 instanceof AbstractC27650i.e) {
                    c27666m.m167126S(((AbstractC27650i.e) p2).f193575a, false);
                } else if (p2 instanceof AbstractC27650i.h) {
                    c27666m.m167126S(((AbstractC27650i.h) p2).f193578a, true);
                }
                interfaceC27425cM167129Z.mo167043b(abstractC27426d);
            }
            return Unit.f175455a;
        }
    }

    /* JADX INFO: renamed from: ru.yoomoney.sdk.kassa.payments.paymentOptionList.m$e */
    /* JADX INFO: loaded from: classes8.dex */
    public /* synthetic */ class e extends FunctionReferenceImpl implements Function1<Throwable, Unit> {
        public e(Object obj) {
            super(1, obj, C27666m.class, "showError", "showError(Ljava/lang/Throwable;)V", 0);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Object obj) {
            Throwable p2 = (Throwable) obj;
            Intrinsics.m151744j(p2, "p0");
            C27666m c27666m = (C27666m) this.receiver;
            int i3 = C27666m.f193633n;
            c27666m.m167125R(p2);
            return Unit.f175455a;
        }
    }

    /* JADX INFO: renamed from: ru.yoomoney.sdk.kassa.payments.paymentOptionList.m$f */
    /* JADX INFO: loaded from: classes4.dex */
    public static final class f extends Lambda implements Function0<String> {
        public f() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            Bundle arguments = C27666m.this.getArguments();
            if (arguments != null) {
                return arguments.getString("PAYMENT_METHOD_ID");
            }
            return null;
        }
    }

    /* JADX INFO: renamed from: ru.yoomoney.sdk.kassa.payments.paymentOptionList.m$g */
    /* JADX INFO: loaded from: classes13.dex */
    @SourceDebugExtension
    public static final class g extends Lambda implements Function0<RuntimeViewModel<AbstractC27654j, AbstractC27646h, AbstractC27650i>> {

        /* JADX INFO: renamed from: g */
        public final /* synthetic */ Fragment f193648g;

        /* JADX INFO: renamed from: h */
        public final /* synthetic */ Function0 f193649h;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public g(Fragment fragment, i iVar) {
            super(0);
            this.f193648g = fragment;
            this.f193649h = iVar;
        }

        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            ViewModelStore viewModelStore = this.f193648g.getViewModelStore();
            Intrinsics.m151743i(viewModelStore, "this.viewModelStore");
            return new YooKassaViewModelProvider(viewModelStore, (ViewModelProvider.Factory) this.f193649h.invoke()).get("PaymentOptionList", RuntimeViewModel.class);
        }
    }

    /* JADX INFO: renamed from: ru.yoomoney.sdk.kassa.payments.paymentOptionList.m$h */
    /* JADX INFO: loaded from: classes6.dex */
    public static final class h extends Lambda implements Function0<SwipeItemHelper> {
        public h() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            Resources resources = C27666m.this.requireContext().getResources();
            SwipeConfig swipeConfig = SwipeConfig.INSTANCE.get(resources.getInteger(android.R.integer.config_shortAnimTime), resources.getDimensionPixelSize(R.dimen.f191152k), 1);
            Context contextRequireContext = C27666m.this.requireContext();
            Intrinsics.m151743i(contextRequireContext, "requireContext()");
            return new SwipeItemHelper(contextRequireContext, swipeConfig);
        }
    }

    /* JADX INFO: renamed from: ru.yoomoney.sdk.kassa.payments.paymentOptionList.m$i */
    /* JADX INFO: loaded from: classes7.dex */
    public static final class i extends Lambda implements Function0<ViewModelProvider.Factory> {
        public i() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            C27182b.a aVar = C27666m.this.f193637f;
            if (aVar == null) {
                Intrinsics.m151734B("viewModelFactory");
                aVar = null;
            }
            return aVar.mo166987a(new C27182b.b((String) C27666m.this.f193636d.getValue()));
        }
    }

    /* JADX INFO: renamed from: U */
    public static final void m167119U(C27666m this$0, DialogInterface dialogInterface) {
        Intrinsics.m151744j(this$0, "this$0");
        AbstractC27646h.a aVar = AbstractC27646h.a.f193533a;
        ((SwipeItemHelper) this$0.f193643l.getValue()).forceCancel();
        this$0.m167131a0().m167267j(aVar);
    }

    /* JADX INFO: renamed from: V */
    public static final void m167120V(C27666m this$0, DialogInterface dialogInterface, int i3) {
        Intrinsics.m151744j(this$0, "this$0");
        dialogInterface.dismiss();
        AbstractC27646h.a aVar = AbstractC27646h.a.f193533a;
        ((SwipeItemHelper) this$0.f193643l.getValue()).forceCancel();
        this$0.m167131a0().m167267j(aVar);
    }

    /* JADX INFO: renamed from: W */
    public static final void m167121W(C27666m this$0, View view) {
        Intrinsics.m151744j(this$0, "this$0");
        this$0.m167131a0().m167267j(AbstractC27646h.d.f193537a);
    }

    /* JADX INFO: renamed from: X */
    public static final void m167122X(C27666m this$0, AbstractC27654j.b state, DialogInterface dialogInterface, int i3) {
        Intrinsics.m151744j(this$0, "this$0");
        Intrinsics.m151744j(state, "$state");
        dialogInterface.dismiss();
        AbstractC27646h.b bVar = new AbstractC27646h.b(state.f193592f, state.f193590d);
        ((SwipeItemHelper) this$0.f193643l.getValue()).forceCancel();
        this$0.m167131a0().m167267j(bVar);
    }

    @Override // ru.yoomoney.sdk.kassa.payments.paymentOptionList.C27690s.a
    /* JADX INFO: renamed from: I */
    public final void mo167123I(String str, int i3) {
        m167131a0().m167267j(new AbstractC27646h.j(str, i3));
    }

    /* JADX INFO: renamed from: Q */
    public final C27167e m167124Q() {
        C27167e c27167e = this.f193644m;
        if (c27167e != null) {
            return c27167e;
        }
        throw new IllegalArgumentException("Required value was null.");
    }

    /* JADX INFO: renamed from: R */
    public final void m167125R(Throwable th) {
        ErrorView errorView = this.f193642k;
        ErrorView errorView2 = null;
        if (errorView == null) {
            Intrinsics.m151734B("errorView");
            errorView = null;
        }
        View childAt = m167124Q().f192308b.getChildAt(0);
        if (childAt == null) {
            m167124Q().f192308b.addView(errorView);
        } else if (childAt != errorView) {
            m167124Q().f192308b.removeView(childAt);
            m167124Q().f192308b.addView(errorView);
        }
        ErrorView errorView3 = this.f193642k;
        if (errorView3 == null) {
            Intrinsics.m151734B("errorView");
            errorView3 = null;
        }
        InterfaceC27259b interfaceC27259b = this.f193635c;
        if (interfaceC27259b == null) {
            Intrinsics.m151734B("errorFormatter");
            interfaceC27259b = null;
        }
        errorView3.setErrorText(interfaceC27259b.mo166994a(th));
        ErrorView errorView4 = this.f193642k;
        if (errorView4 == null) {
            Intrinsics.m151734B("errorView");
        } else {
            errorView2 = errorView4;
        }
        errorView2.setErrorButtonListener(new View.OnClickListener() { // from class: ru.yoomoney.sdk.kassa.payments.paymentOptionList.o2
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                C27666m.m167121W(this.f193666b, view);
            }
        });
    }

    /* JADX INFO: renamed from: S */
    public final void m167126S(C27421y c27421y, boolean z2) {
        if (z2) {
            View view = getView();
            if (view != null) {
                String string = getString(R.string.f191477H0, c27421y.f192816c);
                Intrinsics.m151743i(string, "getString(\n             …d.last4\n                )");
                C27270k.m167009b(view, string, R.color.f191132d, R.color.f191135g);
                return;
            }
            return;
        }
        View view2 = getView();
        if (view2 != null) {
            String string2 = getString(R.string.f191475G0, c27421y.f192816c);
            Intrinsics.m151743i(string2, "getString(R.string.ym_un…instrumentBankCard.last4)");
            C27270k.m167009b(view2, string2, R.color.f191132d, R.color.f191130b);
        }
    }

    /* JADX INFO: renamed from: T */
    public final void m167127T(final AbstractC27654j.b bVar) {
        Context contextRequireContext = requireContext();
        Intrinsics.m151743i(contextRequireContext, "requireContext()");
        new AlertDialog.Builder(contextRequireContext, R.style.f191553d).mo586d(contextRequireContext.getString(R.string.f191473F0)).setPositiveButton(R.string.f191471E0, new DialogInterface.OnClickListener() { // from class: ru.yoomoney.sdk.kassa.payments.paymentOptionList.p2
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i3) {
                C27666m.m167122X(this.f193682b, bVar, dialogInterface, i3);
            }
        }).setNegativeButton(R.string.f191499a0, new DialogInterface.OnClickListener() { // from class: ru.yoomoney.sdk.kassa.payments.paymentOptionList.q2
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i3) {
                C27666m.m167120V(this.f193687b, dialogInterface, i3);
            }
        }).mo588f(new DialogInterface.OnCancelListener() { // from class: ru.yoomoney.sdk.kassa.payments.paymentOptionList.r2
            @Override // android.content.DialogInterface.OnCancelListener
            public final void onCancel(DialogInterface dialogInterface) {
                C27666m.m167119U(this.f193694b, dialogInterface);
            }
        }).m592j();
    }

    /* JADX WARN: Code duplicated, block: B:116:0x01a9 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:29:0x00e2  */
    /* JADX WARN: Code duplicated, block: B:73:0x018c A[LOOP:0: B:5:0x001e->B:73:0x018c, LOOP_END] */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r10v10 */
    /* JADX WARN: Type inference failed for: r10v11, types: [android.text.Spannable, java.lang.CharSequence] */
    /* JADX WARN: Type inference failed for: r10v12, types: [android.text.SpannableStringBuilder] */
    /* JADX WARN: Type inference failed for: r10v13 */
    /* JADX WARN: Type inference failed for: r10v22 */
    /* JADX WARN: Type inference failed for: r10v23 */
    /* JADX WARN: Type inference failed for: r10v24 */
    /* JADX WARN: Type inference failed for: r10v4 */
    /* JADX WARN: Type inference failed for: r10v5 */
    /* JADX WARN: Type inference failed for: r10v6 */
    /* JADX WARN: Type inference failed for: r10v9 */
    /* JADX WARN: Type inference failed for: r11v1, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r11v2 */
    /* JADX WARN: Type inference failed for: r11v4, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r12v5 */
    /* JADX WARN: Type inference failed for: r12v6, types: [java.lang.CharSequence] */
    /* JADX WARN: Type inference failed for: r12v8 */
    /* JADX WARN: Type inference failed for: r18v0, types: [java.lang.CharSequence] */
    /* JADX INFO: renamed from: Y */
    public final void m167128Y(AbstractC27686r abstractC27686r) {
        LoadingView loadingView;
        ?? N;
        ?? spannableStringBuilder;
        int i3;
        Drawable insetDrawable;
        if (abstractC27686r instanceof C27694t) {
            List<AbstractC27367a0> list = ((C27694t) abstractC27686r).f193703a;
            int i4 = 10;
            ArrayList arrayList = new ArrayList(CollectionsKt.m151055y(list, 10));
            for (AbstractC27367a0 abstractC27367a0 : list) {
                Context context = requireContext();
                Intrinsics.m151743i(context, "requireContext()");
                BankCardPaymentOption bankCardPaymentOption = abstractC27367a0 instanceof BankCardPaymentOption ? (BankCardPaymentOption) abstractC27367a0 : null;
                if (bankCardPaymentOption != null) {
                    List<C27421y> paymentInstruments = bankCardPaymentOption.getPaymentInstruments();
                    N = new ArrayList(CollectionsKt.m151055y(paymentInstruments, i4));
                    for (C27421y c27421y : paymentInstruments) {
                        int id = bankCardPaymentOption.getId();
                        String str = c27421y.f192815b;
                        String string = context.getResources().getString(R.string.f191496Y);
                        Drawable drawable = ContextCompat.getDrawable(context, C27868c.m167196b(c27421y.f192820h, c27421y.f192819g));
                        if (drawable == null) {
                            throw new IllegalArgumentException("Required value was null.");
                        }
                        String str2 = "•••• " + c27421y.f192816c;
                        Intrinsics.m151743i(drawable, "requireNotNull(\n        …          )\n            )");
                        N.add(new C27678p(id, str, null, drawable, str2, string, false, true, false));
                    }
                } else {
                    N = CollectionsKt.m151042n();
                }
                Collection collection = (Collection) N;
                int id2 = abstractC27367a0.getId();
                String str3 = C27266g.f192604a;
                Intrinsics.m151744j(abstractC27367a0, "<this>");
                Intrinsics.m151744j(context, "context");
                boolean z2 = abstractC27367a0 instanceof Wallet;
                if (z2) {
                    Amount balance = ((Wallet) abstractC27367a0).getBalance();
                    if (balance != null) {
                        spannableStringBuilder = C27260a.m166995a(balance);
                    } else {
                        spannableStringBuilder = 0;
                    }
                } else if (abstractC27367a0 instanceof LinkedCard) {
                    spannableStringBuilder = context.getString(R.string.f191497Z);
                } else {
                    spannableStringBuilder = 0;
                }
                if (spannableStringBuilder != 0) {
                    ?? r12 = z2 ? spannableStringBuilder : 0;
                    if (r12 != 0) {
                        spannableStringBuilder = r12 instanceof Spannable ? (Spannable) r12 : 0;
                        if (spannableStringBuilder == 0) {
                            spannableStringBuilder = new SpannableStringBuilder(r12);
                        }
                        spannableStringBuilder.setSpan(new TextAppearanceSpan(context, R.style.f191552c), 0, spannableStringBuilder.length() - 2, 33);
                    }
                }
                ?? r18 = spannableStringBuilder;
                boolean z3 = abstractC27367a0 instanceof LinkedCard;
                boolean z4 = z3 && ((LinkedCard) abstractC27367a0).isLinkedToWallet();
                CharSequence title = abstractC27367a0.getTitle();
                if (title == null) {
                    title = C27266g.m167002a(abstractC27367a0, context);
                }
                CharSequence charSequence = title;
                String icon = abstractC27367a0.getIcon();
                Intrinsics.m151744j(abstractC27367a0, "<this>");
                Intrinsics.m151744j(context, "context");
                if (abstractC27367a0 instanceof BankCardPaymentOption ? true : abstractC27367a0 instanceof PaymentIdCscConfirmation) {
                    i3 = R.drawable.f191205k;
                } else if (z2 ? true : abstractC27367a0 instanceof AbstractWallet) {
                    i3 = R.drawable.f191222s0;
                } else {
                    if (z3) {
                        LinkedCard linkedCard = (LinkedCard) abstractC27367a0;
                        insetDrawable = new InsetDrawable(AppCompatResources.m875b(context, C27868c.m167196b(linkedCard.getPan(), linkedCard.getBrand())), context.getResources().getDimensionPixelSize(R.dimen.f191151j));
                    } else if (abstractC27367a0 instanceof SberBank) {
                        i3 = R.drawable.f191198g0;
                    } else {
                        if (!(abstractC27367a0 instanceof SBP)) {
                            throw new NoWhenBranchMatchedException();
                        }
                        i3 = R.drawable.f191202i0;
                    }
                    if (insetDrawable != null) {
                        throw new IllegalStateException(("icon not found for " + abstractC27367a0).toString());
                    }
                    Intrinsics.m151743i(insetDrawable, "checkNotNull(\n    when (…on not found for $this\" }");
                    arrayList.add(CollectionsKt.m151107U0(collection, new C27678p(id2, null, icon, insetDrawable, charSequence, r18, z2, z3, z4)));
                    i4 = 10;
                }
                insetDrawable = AppCompatResources.m875b(context, i3);
                if (insetDrawable != null) {
                    throw new IllegalStateException(("icon not found for " + abstractC27367a0).toString());
                }
                Intrinsics.m151743i(insetDrawable, "checkNotNull(\n    when (…on not found for $this\" }");
                arrayList.add(CollectionsKt.m151107U0(collection, new C27678p(id2, null, icon, insetDrawable, charSequence, r18, z2, z3, z4)));
                i4 = 10;
            }
            List listA = CollectionsKt.m151054A(arrayList);
            DialogTopBar dialogTopBar = m167124Q().f192309c;
            UiParameters uiParameters = this.f193634b;
            if (uiParameters == null) {
                Intrinsics.m151734B("uiParameters");
                uiParameters = null;
            }
            dialogTopBar.setLogoVisible(uiParameters.getShowLogo());
            RecyclerView recyclerView = this.f193640i;
            if (recyclerView == null) {
                Intrinsics.m151734B("recyclerView");
                recyclerView = null;
            }
            View childAt = m167124Q().f192308b.getChildAt(0);
            if (childAt == null) {
                m167124Q().f192308b.addView(recyclerView);
            } else if (childAt != recyclerView) {
                m167124Q().f192308b.removeView(childAt);
                m167124Q().f192308b.addView(recyclerView);
            }
            RecyclerView recyclerView2 = this.f193640i;
            if (recyclerView2 == null) {
                Intrinsics.m151734B("recyclerView");
                recyclerView2 = null;
            }
            recyclerView2.setAdapter(new C27690s(this, listA));
            SwipeItemHelper swipeItemHelper = (SwipeItemHelper) this.f193643l.getValue();
            RecyclerView recyclerView3 = this.f193640i;
            if (recyclerView3 == null) {
                Intrinsics.m151734B("recyclerView");
                recyclerView3 = null;
            }
            swipeItemHelper.attachToRecyclerView(recyclerView3);
        } else if ((abstractC27686r instanceof C27682q) && !isStateSaved()) {
            YmAlertDialog.DialogContent dialogContent = new YmAlertDialog.DialogContent(null, getString(R.string.f191507e0), getString(R.string.f191509f0), null, false, false, 57, null);
            CheckoutAlertDialog.Companion companion = CheckoutAlertDialog.INSTANCE;
            FragmentManager childFragmentManager = getChildFragmentManager();
            Intrinsics.m151743i(childFragmentManager, "childFragmentManager");
            CheckoutAlertDialog checkoutAlertDialogCreate = companion.create(childFragmentManager, dialogContent, true, Float.valueOf(0.6f));
            checkoutAlertDialogCreate.attachListener(new C27670n(this));
            FragmentManager childFragmentManager2 = getChildFragmentManager();
            Intrinsics.m151743i(childFragmentManager2, "childFragmentManager");
            checkoutAlertDialogCreate.show(childFragmentManager2);
        }
        LoadingView loadingView2 = this.f193641j;
        if (loadingView2 == null) {
            Intrinsics.m151734B("loadingView");
            loadingView = null;
        } else {
            loadingView = loadingView2;
        }
        ViewGroup.LayoutParams layoutParams = loadingView.getLayoutParams();
        if (layoutParams == null) {
            throw new NullPointerException("null cannot be cast to non-null type android.view.ViewGroup.LayoutParams");
        }
        FrameLayout frameLayout = m167124Q().f192308b;
        Intrinsics.m151743i(frameLayout, "binding.contentContainer");
        layoutParams.height = ViewExtensionsKt.getViewHeight(frameLayout);
        loadingView.setLayoutParams(layoutParams);
    }

    /* JADX INFO: renamed from: Z */
    public final InterfaceC27425c m167129Z() {
        InterfaceC27425c interfaceC27425c = this.f193639h;
        if (interfaceC27425c != null) {
            return interfaceC27425c;
        }
        Intrinsics.m151734B("router");
        return null;
    }

    @Override // ru.yoomoney.sdk.kassa.payments.paymentOptionList.C27690s.a
    /* JADX INFO: renamed from: a */
    public final void mo167130a(String str, int i3) {
        m167131a0().m167267j(new AbstractC27646h.i(str, i3));
    }

    /* JADX INFO: renamed from: a0 */
    public final RuntimeViewModel m167131a0() {
        return (RuntimeViewModel) this.f193638g.getValue();
    }

    @Override // ru.yoomoney.sdk.kassa.payments.paymentOptionList.C27690s.a
    /* JADX INFO: renamed from: b */
    public final void mo167132b(String str, int i3) {
        m167131a0().m167267j(new AbstractC27646h.m(str, i3));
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
        this.f193634b = c27184a.f192379a;
        C27217i0 c27217i0 = c27184a.f192380b;
        C27186c c27186c = c27184a.f192382d;
        Context context2 = c27186c.f192417a;
        InterfaceC27259b errorFormatter = (InterfaceC27259b) c27186c.f192427k.get();
        c27217i0.getClass();
        Intrinsics.m151744j(context2, "context");
        Intrinsics.m151744j(errorFormatter, "errorFormatter");
        this.f193635c = (InterfaceC27259b) Preconditions.m143820e(new C27662l(context2, errorFormatter));
        this.f193637f = (C27182b.a) c27184a.f192393o.get();
        this.f193639h = (InterfaceC27425c) c27184a.f192382d.f192424h.get();
        super.onAttach(context);
    }

    @Override // androidx.fragment.app.Fragment
    public final View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
        Intrinsics.m151744j(inflater, "inflater");
        View viewInflate = inflater.inflate(R.layout.f191409D, viewGroup, false);
        int i3 = R.id.f191232A;
        FrameLayout frameLayout = (FrameLayout) ViewBindings.m41259a(viewInflate, i3);
        if (frameLayout != null) {
            i3 = R.id.f191345i2;
            DialogTopBar dialogTopBar = (DialogTopBar) ViewBindings.m41259a(viewInflate, i3);
            if (dialogTopBar != null) {
                this.f193644m = new C27167e((LinearLayout) viewInflate, frameLayout, dialogTopBar);
                return m167124Q().f192307a;
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(viewInflate.getResources().getResourceName(i3)));
    }

    @Override // androidx.fragment.app.Fragment
    public final void onDestroyView() {
        super.onDestroyView();
        m167124Q().f192308b.removeAllViews();
        ((SwipeItemHelper) this.f193643l.getValue()).detachFromRecyclerView();
        this.f193644m = null;
    }

    @Override // androidx.fragment.app.Fragment
    public final void onViewCreated(View view, Bundle bundle) {
        Intrinsics.m151744j(view, "view");
        super.onViewCreated(view, bundle);
        Resources resources = view.getResources();
        boolean z2 = resources.getBoolean(R.bool.f191128a);
        Integer numValueOf = Integer.valueOf(resources.getDimensionPixelSize(R.dimen.f191158q));
        if (z2) {
            numValueOf = null;
        }
        Integer numValueOf2 = z2 ? null : Integer.valueOf(resources.getDimensionPixelSize(R.dimen.f191150i));
        FragmentKt.m30876c(this, "ru.yoomoney.sdk.kassa.payments.impl.paymentAuth.MONEY_AUTH_RESULT_KEY", new a());
        FragmentKt.m30876c(this, "ru.yoomoney.sdk.kassa.payments.impl.paymentAuth.UNBIND_CARD_RESULT_KEY", new b());
        RecyclerView recyclerView = new RecyclerView(view.getContext());
        recyclerView.setLayoutParams(new FrameLayout.LayoutParams(-1, -1, 17));
        recyclerView.setLayoutManager(new LinearLayoutManager(recyclerView.getContext(), 1, false));
        this.f193640i = recyclerView;
        Context context = view.getContext();
        Intrinsics.m151743i(context, "view.context");
        LoadingView loadingView = new LoadingView(context);
        loadingView.setLayoutParams(new FrameLayout.LayoutParams(-1, numValueOf2 != null ? numValueOf2.intValue() : -1, 17));
        this.f193641j = loadingView;
        Context context2 = view.getContext();
        Intrinsics.m151743i(context2, "view.context");
        ErrorView errorView = new ErrorView(context2);
        errorView.setLayoutParams(new FrameLayout.LayoutParams(-1, numValueOf != null ? numValueOf.intValue() : -1, 17));
        String string = getString(R.string.f191525n0);
        Intrinsics.m151743i(string, "getString(R.string.ym_retry)");
        errorView.setErrorButtonText(string);
        this.f193642k = errorView;
        RuntimeViewModel runtimeViewModelM167131a0 = m167131a0();
        LifecycleOwner viewLifecycleOwner = getViewLifecycleOwner();
        Intrinsics.m151743i(viewLifecycleOwner, "viewLifecycleOwner");
        CodeKt.m167214j(runtimeViewModelM167131a0, viewLifecycleOwner, new c(this), new d(this), new e(this));
    }
}
