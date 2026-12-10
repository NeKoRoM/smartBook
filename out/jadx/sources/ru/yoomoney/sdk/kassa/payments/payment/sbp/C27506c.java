package ru.yoomoney.sdk.kassa.payments.payment.sbp;

import android.content.ActivityNotFoundException;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.ViewAnimator;
import androidx.fragment.app.Fragment;
import androidx.p504lifecycle.LifecycleOwner;
import androidx.p504lifecycle.ViewModelProvider;
import androidx.p504lifecycle.ViewModelStore;
import androidx.p504lifecycle.YooKassaViewModelProvider;
import androidx.recyclerview.widget.RecyclerView;
import androidx.view.OnBackPressedCallback;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import ru.yoomoney.sdk.kassa.payments.R;
import ru.yoomoney.sdk.kassa.payments.errorFormatter.InterfaceC27259b;
import ru.yoomoney.sdk.kassa.payments.extensions.C27269j;
import ru.yoomoney.sdk.kassa.payments.extensions.C27270k;
import ru.yoomoney.sdk.kassa.payments.navigation.AbstractC27426d;
import ru.yoomoney.sdk.kassa.payments.navigation.InterfaceC27425c;
import ru.yoomoney.sdk.kassa.payments.p469di.C27181a;
import ru.yoomoney.sdk.kassa.payments.p469di.component.C27185b;
import ru.yoomoney.sdk.kassa.payments.p472ui.CheckoutTextInputView;
import ru.yoomoney.sdk.kassa.payments.p472ui.DialogTopBar;
import ru.yoomoney.sdk.kassa.payments.p472ui.MainDialogFragment;
import ru.yoomoney.sdk.kassa.payments.p472ui.SharedElementTransitionUtilsKt;
import ru.yoomoney.sdk.kassa.payments.p472ui.ViewExtensionsKt;
import ru.yoomoney.sdk.kassa.payments.p472ui.view.ErrorView;
import ru.yoomoney.sdk.kassa.payments.p472ui.view.LoadingView;
import ru.yoomoney.sdk.kassa.payments.payment.sbp.bankList.AbstractC27438a;
import ru.yoomoney.sdk.kassa.payments.payment.sbp.bankList.AbstractC27439b;
import ru.yoomoney.sdk.kassa.payments.payment.sbp.bankList.AbstractC27440c;
import ru.yoomoney.sdk.kassa.payments.payment.sbp.bankList.impl.C27461g1;
import ru.yoomoney.sdk.kassa.payments.payment.sbp.bankList.impl.InterfaceC27449c1;
import ru.yoomoney.sdk.kassa.payments.payment.sbp.bankList.model.C27505a;
import ru.yoomoney.sdk.march.CodeKt;
import ru.yoomoney.sdk.march.RuntimeViewModel;

/* JADX INFO: renamed from: ru.yoomoney.sdk.kassa.payments.payment.sbp.c */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m150670d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0000\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, m150671d2 = {"Lru/yoomoney/sdk/kassa/payments/payment/sbp/c;", "Landroidx/fragment/app/Fragment;", "<init>", "()V", "library_metricaRealRelease"}, m150672k = 1, m150673mv = {1, 8, 0})
@SourceDebugExtension
public final class C27506c extends Fragment {

    /* JADX INFO: renamed from: r */
    public static final /* synthetic */ int f193069r = 0;

    /* JADX INFO: renamed from: b */
    public InterfaceC27259b f193070b;

    /* JADX INFO: renamed from: c */
    public C27461g1.a f193071c;

    /* JADX INFO: renamed from: d */
    public InterfaceC27425c f193072d;

    /* JADX INFO: renamed from: f */
    public InterfaceC27449c1 f193073f;

    /* JADX INFO: renamed from: g */
    public final Lazy f193074g;

    /* JADX INFO: renamed from: h */
    public final Lazy f193075h;

    /* JADX INFO: renamed from: i */
    public final Lazy f193076i;

    /* JADX INFO: renamed from: j */
    public DialogTopBar f193077j;

    /* JADX INFO: renamed from: k */
    public RecyclerView f193078k;

    /* JADX INFO: renamed from: l */
    public C27436a f193079l;

    /* JADX INFO: renamed from: m */
    public ViewAnimator f193080m;

    /* JADX INFO: renamed from: n */
    public LoadingView f193081n;

    /* JADX INFO: renamed from: o */
    public ErrorView f193082o;

    /* JADX INFO: renamed from: p */
    public LinearLayout f193083p;

    /* JADX INFO: renamed from: q */
    public CheckoutTextInputView f193084q;

    /* JADX INFO: renamed from: ru.yoomoney.sdk.kassa.payments.payment.sbp.c$a */
    /* JADX INFO: loaded from: classes5.dex */
    public static final class a extends Lambda implements Function0<String> {
        public a() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            Bundle arguments = C27506c.this.getArguments();
            String string = arguments != null ? arguments.getString("CONFIRMATION_URL_KEY") : null;
            return string == null ? "" : string;
        }
    }

    /* JADX INFO: renamed from: ru.yoomoney.sdk.kassa.payments.payment.sbp.c$b */
    /* JADX INFO: loaded from: classes7.dex */
    @SourceDebugExtension
    public static final class b implements TextWatcher {
        public b() {
        }

        @Override // android.text.TextWatcher
        public final void afterTextChanged(Editable editable) {
            C27506c c27506c = C27506c.this;
            int i3 = C27506c.f193069r;
            RuntimeViewModel runtimeViewModelM167067Q = c27506c.m167067Q();
            String string = editable != null ? editable.toString() : null;
            if (string == null) {
                string = "";
            }
            runtimeViewModelM167067Q.m167267j(new AbstractC27438a.m(string));
        }

        @Override // android.text.TextWatcher
        public final void beforeTextChanged(CharSequence charSequence, int i3, int i4, int i5) {
        }

        @Override // android.text.TextWatcher
        public final void onTextChanged(CharSequence charSequence, int i3, int i4, int i5) {
        }
    }

    /* JADX INFO: renamed from: ru.yoomoney.sdk.kassa.payments.payment.sbp.c$c */
    /* JADX INFO: loaded from: classes14.dex */
    public static final class c extends Lambda implements Function1<String, Unit> {
        public c() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Object obj) {
            String it = (String) obj;
            Intrinsics.m151744j(it, "it");
            C27506c c27506c = C27506c.this;
            int i3 = C27506c.f193069r;
            c27506c.m167067Q().m167267j(new AbstractC27438a.n(it));
            return Unit.f175455a;
        }
    }

    /* JADX INFO: renamed from: ru.yoomoney.sdk.kassa.payments.payment.sbp.c$d */
    /* JADX INFO: loaded from: classes10.dex */
    public static final class d extends Lambda implements Function0<Unit> {
        public d() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            C27506c c27506c = C27506c.this;
            int i3 = C27506c.f193069r;
            c27506c.m167067Q().m167267j(AbstractC27438a.g.f192870a);
            return Unit.f175455a;
        }
    }

    /* JADX INFO: renamed from: ru.yoomoney.sdk.kassa.payments.payment.sbp.c$e */
    /* JADX INFO: loaded from: classes13.dex */
    public /* synthetic */ class e extends FunctionReferenceImpl implements Function1<AbstractC27440c, Unit> {
        public e(Object obj) {
            super(1, obj, C27506c.class, "showState", "showState(Lru/yoomoney/sdk/kassa/payments/payment/sbp/bankList/BankList$State;)V", 0);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Object obj) {
            Throwable th;
            Function0 c27510g;
            AbstractC27440c p2 = (AbstractC27440c) obj;
            Intrinsics.m151744j(p2, "p0");
            C27506c c27506c = (C27506c) this.receiver;
            int i3 = C27506c.f193069r;
            c27506c.getClass();
            boolean z2 = p2 instanceof AbstractC27440c.c;
            CheckoutTextInputView checkoutTextInputView = c27506c.f193084q;
            ViewAnimator viewAnimator = null;
            if (checkoutTextInputView == null) {
                Intrinsics.m151734B("searchInputView");
                checkoutTextInputView = null;
            }
            C27270k.m167010c(checkoutTextInputView, z2);
            if (p2 instanceof AbstractC27440c.g ? true : p2 instanceof AbstractC27440c.i ? true : p2 instanceof AbstractC27440c.d) {
                ViewAnimator viewAnimator2 = c27506c.f193080m;
                if (viewAnimator2 == null) {
                    Intrinsics.m151734B("rootContainer");
                } else {
                    viewAnimator = viewAnimator2;
                }
                SharedElementTransitionUtilsKt.changeViewWithMobileAnimation(c27506c, viewAnimator, new C27507d(c27506c));
            } else if (p2 instanceof AbstractC27440c.h) {
                c27506c.m167070T((AbstractC27440c.h) p2);
            } else if (z2) {
                c27506c.m167069S((AbstractC27440c.c) p2);
            } else {
                if (p2 instanceof AbstractC27440c.b) {
                    th = ((AbstractC27440c.b) p2).f192884a;
                    c27510g = new C27508e(c27506c);
                } else if (p2 instanceof AbstractC27440c.f) {
                    th = ((AbstractC27440c.f) p2).f192894a;
                    c27510g = new C27509f(c27506c);
                } else if (p2 instanceof AbstractC27440c.e) {
                    th = ((AbstractC27440c.e) p2).f192891a;
                    c27510g = new C27510g(c27506c);
                } else if (p2 instanceof AbstractC27440c.a) {
                    Throwable th2 = ((AbstractC27440c.a) p2).f192882a;
                    String string = c27506c.getString(R.string.f191479I0);
                    Intrinsics.m151743i(string, "getString(R.string.ym_understand_button)");
                    c27506c.m167068R(th2, string, new C27511h(c27506c));
                }
                String string2 = c27506c.getString(R.string.f191525n0);
                Intrinsics.m151743i(string2, "getString(R.string.ym_retry)");
                c27506c.m167068R(th, string2, c27510g);
            }
            return Unit.f175455a;
        }
    }

    /* JADX INFO: renamed from: ru.yoomoney.sdk.kassa.payments.payment.sbp.c$f */
    /* JADX INFO: loaded from: classes10.dex */
    public /* synthetic */ class f extends FunctionReferenceImpl implements Function1<AbstractC27439b, Unit> {
        public f(Object obj) {
            super(1, obj, C27506c.class, "showEffect", "showEffect(Lru/yoomoney/sdk/kassa/payments/payment/sbp/bankList/BankList$Effect;)V", 0);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Object obj) {
            AbstractC27439b p2 = (AbstractC27439b) obj;
            Intrinsics.m151744j(p2, "p0");
            C27506c c27506c = (C27506c) this.receiver;
            int i3 = C27506c.f193069r;
            c27506c.getClass();
            if (p2 instanceof AbstractC27439b.c) {
                String str = ((AbstractC27439b.c) p2).f192881a;
                try {
                    Intent intent = new Intent("android.intent.action.VIEW");
                    intent.setData(Uri.parse(str));
                    intent.setFlags(268468224);
                    c27506c.startActivity(intent);
                } catch (ActivityNotFoundException e3) {
                    c27506c.m167067Q().m167267j(new AbstractC27438a.a(e3));
                }
            } else {
                InterfaceC27425c interfaceC27425c = null;
                if (p2 instanceof AbstractC27439b.a) {
                    Fragment parentFragment = c27506c.getParentFragment();
                    MainDialogFragment mainDialogFragment = parentFragment instanceof MainDialogFragment ? (MainDialogFragment) parentFragment : null;
                    if (mainDialogFragment != null) {
                        mainDialogFragment.dismiss();
                    }
                } else if (p2 instanceof AbstractC27439b.b) {
                    InterfaceC27425c interfaceC27425c2 = c27506c.f193072d;
                    if (interfaceC27425c2 != null) {
                        interfaceC27425c = interfaceC27425c2;
                    } else {
                        Intrinsics.m151734B("router");
                    }
                    interfaceC27425c.mo167043b(AbstractC27426d.g.f192846a);
                }
            }
            return Unit.f175455a;
        }
    }

    /* JADX INFO: renamed from: ru.yoomoney.sdk.kassa.payments.payment.sbp.c$g */
    public static final class g extends Lambda implements Function1<Throwable, Unit> {

        /* JADX INFO: renamed from: g */
        public static final g f193089g = new g();

        public g() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Object obj) {
            Throwable it = (Throwable) obj;
            Intrinsics.m151744j(it, "it");
            return Unit.f175455a;
        }
    }

    /* JADX INFO: renamed from: ru.yoomoney.sdk.kassa.payments.payment.sbp.c$h */
    /* JADX INFO: loaded from: classes12.dex */
    public static final class h extends OnBackPressedCallback {
        public h() {
            super(true);
        }

        @Override // androidx.view.OnBackPressedCallback
        /* JADX INFO: renamed from: g */
        public final void mo292g() {
            CheckoutTextInputView checkoutTextInputView = C27506c.this.f193084q;
            ViewAnimator viewAnimator = null;
            if (checkoutTextInputView == null) {
                Intrinsics.m151734B("searchInputView");
                checkoutTextInputView = null;
            }
            checkoutTextInputView.setText("");
            ViewAnimator viewAnimator2 = C27506c.this.f193080m;
            if (viewAnimator2 == null) {
                Intrinsics.m151734B("rootContainer");
            } else {
                viewAnimator = viewAnimator2;
            }
            C27270k.m167008a(viewAnimator);
            C27506c.this.m167067Q().m167267j(AbstractC27438a.b.f192863a);
        }
    }

    /* JADX INFO: renamed from: ru.yoomoney.sdk.kassa.payments.payment.sbp.c$i */
    /* JADX INFO: loaded from: classes5.dex */
    public static final class i extends Lambda implements Function0<String> {
        public i() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            Bundle arguments = C27506c.this.getArguments();
            String string = arguments != null ? arguments.getString("PAYMENT_ID_KEY") : null;
            return string == null ? "" : string;
        }
    }

    /* JADX INFO: renamed from: ru.yoomoney.sdk.kassa.payments.payment.sbp.c$j */
    /* JADX INFO: loaded from: classes.dex */
    public static final class j extends Lambda implements Function0<Unit> {

        /* JADX INFO: renamed from: g */
        public final /* synthetic */ Function0 f193092g;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public j(Function0 function0) {
            super(0);
            this.f193092g = function0;
        }

        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            this.f193092g.invoke();
            return Unit.f175455a;
        }
    }

    /* JADX INFO: renamed from: ru.yoomoney.sdk.kassa.payments.payment.sbp.c$k */
    /* JADX INFO: loaded from: classes8.dex */
    public static final class k extends Lambda implements Function0<Unit> {
        public k() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            ViewAnimator viewAnimator = C27506c.this.f193080m;
            ErrorView errorView = null;
            if (viewAnimator == null) {
                Intrinsics.m151734B("rootContainer");
                viewAnimator = null;
            }
            ErrorView errorView2 = C27506c.this.f193082o;
            if (errorView2 == null) {
                Intrinsics.m151734B("errorView");
            } else {
                errorView = errorView2;
            }
            C27269j.m167007a(viewAnimator, errorView);
            return Unit.f175455a;
        }
    }

    /* JADX INFO: renamed from: ru.yoomoney.sdk.kassa.payments.payment.sbp.c$l */
    /* JADX INFO: loaded from: classes9.dex */
    public static final class l extends Lambda implements Function1<View, Unit> {
        public l() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Object obj) {
            View it = (View) obj;
            Intrinsics.m151744j(it, "it");
            CheckoutTextInputView checkoutTextInputView = C27506c.this.f193084q;
            ViewAnimator viewAnimator = null;
            if (checkoutTextInputView == null) {
                Intrinsics.m151734B("searchInputView");
                checkoutTextInputView = null;
            }
            checkoutTextInputView.setText("");
            ViewAnimator viewAnimator2 = C27506c.this.f193080m;
            if (viewAnimator2 == null) {
                Intrinsics.m151734B("rootContainer");
            } else {
                viewAnimator = viewAnimator2;
            }
            C27270k.m167008a(viewAnimator);
            C27506c.this.m167067Q().m167267j(AbstractC27438a.b.f192863a);
            return Unit.f175455a;
        }
    }

    /* JADX INFO: renamed from: ru.yoomoney.sdk.kassa.payments.payment.sbp.c$m */
    /* JADX INFO: loaded from: classes11.dex */
    @SourceDebugExtension
    public static final class m extends Lambda implements Function0<RuntimeViewModel<AbstractC27440c, AbstractC27438a, AbstractC27439b>> {

        /* JADX INFO: renamed from: g */
        public final /* synthetic */ Fragment f193095g;

        /* JADX INFO: renamed from: h */
        public final /* synthetic */ Function0 f193096h;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public m(Fragment fragment, n nVar) {
            super(0);
            this.f193095g = fragment;
            this.f193096h = nVar;
        }

        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            ViewModelStore viewModelStore = this.f193095g.getViewModelStore();
            Intrinsics.m151743i(viewModelStore, "this.viewModelStore");
            return new YooKassaViewModelProvider(viewModelStore, (ViewModelProvider.Factory) this.f193096h.invoke()).get("BankListViewModel", RuntimeViewModel.class);
        }
    }

    /* JADX INFO: renamed from: ru.yoomoney.sdk.kassa.payments.payment.sbp.c$n */
    /* JADX INFO: loaded from: classes14.dex */
    public static final class n extends Lambda implements Function0<ViewModelProvider.Factory> {
        public n() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            C27461g1.a aVar = C27506c.this.f193071c;
            if (aVar == null) {
                Intrinsics.m151734B("viewModelFactory");
                aVar = null;
            }
            return aVar.mo167064a(new C27461g1.b((String) C27506c.this.f193074g.getValue(), (String) C27506c.this.f193075h.getValue()));
        }
    }

    public C27506c() {
        super(R.layout.f191441w);
        this.f193074g = LazyKt.m150666b(new a());
        this.f193075h = LazyKt.m150666b(new i());
        this.f193076i = LazyKt.m150666b(new m(this, new n()));
    }

    /* JADX INFO: renamed from: U */
    public static final void m167065U(C27506c this$0, int i3) {
        Intrinsics.m151744j(this$0, "this$0");
        LinearLayout linearLayout = this$0.f193083p;
        ViewAnimator viewAnimator = null;
        if (linearLayout == null) {
            Intrinsics.m151734B("contentLinear");
            linearLayout = null;
        }
        Intrinsics.m151744j(linearLayout, "<this>");
        if (linearLayout.getVisibility() != 0) {
            ViewAnimator viewAnimator2 = this$0.f193080m;
            if (viewAnimator2 == null) {
                Intrinsics.m151734B("rootContainer");
                viewAnimator2 = null;
            }
            LinearLayout linearLayout2 = this$0.f193083p;
            if (linearLayout2 == null) {
                Intrinsics.m151734B("contentLinear");
                linearLayout2 = null;
            }
            C27269j.m167007a(viewAnimator2, linearLayout2);
        }
        ViewAnimator viewAnimator3 = this$0.f193080m;
        if (viewAnimator3 == null) {
            Intrinsics.m151734B("rootContainer");
            viewAnimator3 = null;
        }
        ViewAnimator viewAnimator4 = this$0.f193080m;
        if (viewAnimator4 == null) {
            Intrinsics.m151734B("rootContainer");
        } else {
            viewAnimator = viewAnimator4;
        }
        SharedElementTransitionUtilsKt.changeHeightWithMobileAnimation(this$0, viewAnimator3, i3, ViewExtensionsKt.getViewHeight(viewAnimator));
    }

    /* JADX INFO: renamed from: V */
    public static final void m167066V(C27506c this$0, int i3) {
        Intrinsics.m151744j(this$0, "this$0");
        ViewAnimator viewAnimator = this$0.f193080m;
        ViewAnimator viewAnimator2 = null;
        if (viewAnimator == null) {
            Intrinsics.m151734B("rootContainer");
            viewAnimator = null;
        }
        LinearLayout linearLayout = this$0.f193083p;
        if (linearLayout == null) {
            Intrinsics.m151734B("contentLinear");
            linearLayout = null;
        }
        C27269j.m167007a(viewAnimator, linearLayout);
        ViewAnimator viewAnimator3 = this$0.f193080m;
        if (viewAnimator3 == null) {
            Intrinsics.m151734B("rootContainer");
            viewAnimator3 = null;
        }
        ViewAnimator viewAnimator4 = this$0.f193080m;
        if (viewAnimator4 == null) {
            Intrinsics.m151734B("rootContainer");
        } else {
            viewAnimator2 = viewAnimator4;
        }
        SharedElementTransitionUtilsKt.changeHeightWithMobileAnimation(this$0, viewAnimator3, i3, ViewExtensionsKt.getViewHeight(viewAnimator2));
    }

    /* JADX INFO: renamed from: Q */
    public final RuntimeViewModel m167067Q() {
        return (RuntimeViewModel) this.f193076i.getValue();
    }

    /* JADX INFO: renamed from: R */
    public final void m167068R(Throwable th, String str, Function0 function0) {
        ErrorView errorView = this.f193082o;
        ViewAnimator viewAnimator = null;
        if (errorView == null) {
            Intrinsics.m151734B("errorView");
            errorView = null;
        }
        InterfaceC27259b interfaceC27259b = this.f193070b;
        if (interfaceC27259b == null) {
            Intrinsics.m151734B("errorFormatter");
            interfaceC27259b = null;
        }
        errorView.setErrorText(interfaceC27259b.mo166994a(th));
        ErrorView errorView2 = this.f193082o;
        if (errorView2 == null) {
            Intrinsics.m151734B("errorView");
            errorView2 = null;
        }
        errorView2.setErrorButtonListener(new j(function0));
        ErrorView errorView3 = this.f193082o;
        if (errorView3 == null) {
            Intrinsics.m151734B("errorView");
            errorView3 = null;
        }
        errorView3.setErrorButtonText(str);
        ViewAnimator viewAnimator2 = this.f193080m;
        if (viewAnimator2 == null) {
            Intrinsics.m151734B("rootContainer");
        } else {
            viewAnimator = viewAnimator2;
        }
        SharedElementTransitionUtilsKt.changeViewWithMobileAnimation(this, viewAnimator, new k());
    }

    /* JADX INFO: renamed from: S */
    public final void m167069S(AbstractC27440c.c cVar) {
        List<C27505a> items;
        C27436a c27436a = null;
        if (cVar.f192886b) {
            DialogTopBar dialogTopBar = this.f193077j;
            if (dialogTopBar == null) {
                Intrinsics.m151734B("topBar");
                dialogTopBar = null;
            }
            dialogTopBar.onBackButton(new l(), true);
        } else {
            DialogTopBar dialogTopBar2 = this.f193077j;
            if (dialogTopBar2 == null) {
                Intrinsics.m151734B("topBar");
                dialogTopBar2 = null;
            }
            dialogTopBar2.onBackButton(null, true);
        }
        ViewAnimator viewAnimator = this.f193080m;
        if (viewAnimator == null) {
            Intrinsics.m151734B("rootContainer");
            viewAnimator = null;
        }
        final int viewHeight = ViewExtensionsKt.getViewHeight(viewAnimator);
        if (cVar.f192887c.length() == 0) {
            LinearLayout linearLayout = this.f193083p;
            if (linearLayout == null) {
                Intrinsics.m151734B("contentLinear");
                linearLayout = null;
            }
            linearLayout.setMinimumHeight(0);
            items = cVar.f192885a;
        } else {
            LinearLayout linearLayout2 = this.f193083p;
            if (linearLayout2 == null) {
                Intrinsics.m151734B("contentLinear");
                linearLayout2 = null;
            }
            ViewAnimator viewAnimator2 = this.f193080m;
            if (viewAnimator2 == null) {
                Intrinsics.m151734B("rootContainer");
                viewAnimator2 = null;
            }
            linearLayout2.setMinimumHeight(ViewExtensionsKt.getViewHeight(viewAnimator2));
            items = cVar.f192888d;
        }
        C27436a c27436a2 = this.f193079l;
        if (c27436a2 == null) {
            Intrinsics.m151734B("bankListAdapter");
        } else {
            c27436a = c27436a2;
        }
        Intrinsics.m151744j(items, "items");
        ArrayList arrayList = new ArrayList();
        for (C27505a c27505a : items) {
            Intrinsics.m151744j(c27505a, "<this>");
            String it = Locale.getDefault().getLanguage();
            if (Intrinsics.m151739e(it, "ru")) {
                Intrinsics.m151743i(it, "it");
            } else {
                it = "en";
            }
            arrayList.add(new AbstractC27512i.a(c27505a.f193065a, Intrinsics.m151739e(it, "ru") ? c27505a.f193066b : c27505a.f193067c, c27505a.f193068d));
            if (!Intrinsics.m151739e(c27505a, CollectionsKt.m151093G0(items))) {
                arrayList.add(AbstractC27512i.b.f193106a);
            }
        }
        if (items.isEmpty()) {
            arrayList.add(AbstractC27512i.c.f193107a);
        }
        c27436a.submitList(arrayList, new Runnable() { // from class: ru.yoomoney.sdk.kassa.payments.payment.sbp.k
            @Override // java.lang.Runnable
            public final void run() {
                C27506c.m167065U(this.f193112b, viewHeight);
            }
        });
    }

    /* JADX INFO: renamed from: T */
    public final void m167070T(AbstractC27440c.h hVar) {
        DialogTopBar dialogTopBar = this.f193077j;
        C27436a c27436a = null;
        if (dialogTopBar == null) {
            Intrinsics.m151734B("topBar");
            dialogTopBar = null;
        }
        dialogTopBar.onBackButton(null, true);
        LinearLayout linearLayout = this.f193083p;
        if (linearLayout == null) {
            Intrinsics.m151734B("contentLinear");
            linearLayout = null;
        }
        linearLayout.setMinimumHeight(0);
        ViewAnimator viewAnimator = this.f193080m;
        if (viewAnimator == null) {
            Intrinsics.m151734B("rootContainer");
            viewAnimator = null;
        }
        final int viewHeight = ViewExtensionsKt.getViewHeight(viewAnimator);
        C27436a c27436a2 = this.f193079l;
        if (c27436a2 == null) {
            Intrinsics.m151734B("bankListAdapter");
        } else {
            c27436a = c27436a2;
        }
        Context context = requireContext();
        Intrinsics.m151743i(context, "requireContext()");
        List<C27505a> items = hVar.f192898a;
        Intrinsics.m151744j(context, "context");
        Intrinsics.m151744j(items, "items");
        ArrayList arrayList = new ArrayList();
        for (C27505a c27505a : items) {
            Intrinsics.m151744j(c27505a, "<this>");
            String it = Locale.getDefault().getLanguage();
            if (Intrinsics.m151739e(it, "ru")) {
                Intrinsics.m151743i(it, "it");
            } else {
                it = "en";
            }
            arrayList.add(new AbstractC27512i.a(c27505a.f193065a, Intrinsics.m151739e(it, "ru") ? c27505a.f193066b : c27505a.f193067c, c27505a.f193068d));
            arrayList.add(AbstractC27512i.b.f193106a);
        }
        String string = context.getString(R.string.f191545x0);
        Intrinsics.m151743i(string, "context.getString(R.stri…_other_bank_button_title)");
        arrayList.add(new AbstractC27512i.d(string));
        c27436a.submitList(arrayList, new Runnable() { // from class: ru.yoomoney.sdk.kassa.payments.payment.sbp.l
            @Override // java.lang.Runnable
            public final void run() {
                C27506c.m167066V(this.f193114b, viewHeight);
            }
        });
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
        this.f193070b = (InterfaceC27259b) c27185b.f192403a.f192427k.get();
        this.f193071c = (C27461g1.a) c27185b.f192408f.get();
        this.f193072d = (InterfaceC27425c) c27185b.f192403a.f192424h.get();
        this.f193073f = (InterfaceC27449c1) c27185b.f192407e.get();
        super.onAttach(context);
    }

    @Override // androidx.fragment.app.Fragment
    public final void onResume() {
        super.onResume();
        InterfaceC27449c1 interfaceC27449c1 = this.f193073f;
        if (interfaceC27449c1 == null) {
            Intrinsics.m151734B("bankListInteractor");
            interfaceC27449c1 = null;
        }
        if (interfaceC27449c1.mo167055a()) {
            m167067Q().m167267j(AbstractC27438a.c.f192864a);
        }
    }

    @Override // androidx.fragment.app.Fragment
    public final void onViewCreated(View view, Bundle bundle) {
        Intrinsics.m151744j(view, "view");
        super.onViewCreated(view, bundle);
        View viewFindViewById = view.findViewById(R.id.f191345i2);
        Intrinsics.m151742h(viewFindViewById, "null cannot be cast to non-null type ru.yoomoney.sdk.kassa.payments.ui.DialogTopBar");
        this.f193077j = (DialogTopBar) viewFindViewById;
        View viewFindViewById2 = view.findViewById(R.id.f191350k);
        Intrinsics.m151742h(viewFindViewById2, "null cannot be cast to non-null type androidx.recyclerview.widget.RecyclerView");
        this.f193078k = (RecyclerView) viewFindViewById2;
        View viewFindViewById3 = view.findViewById(R.id.f191355l0);
        Intrinsics.m151742h(viewFindViewById3, "null cannot be cast to non-null type android.widget.ViewAnimator");
        this.f193080m = (ViewAnimator) viewFindViewById3;
        View viewFindViewById4 = view.findViewById(R.id.f191304Y);
        Intrinsics.m151742h(viewFindViewById4, "null cannot be cast to non-null type ru.yoomoney.sdk.kassa.payments.ui.view.LoadingView");
        this.f193081n = (LoadingView) viewFindViewById4;
        View viewFindViewById5 = view.findViewById(R.id.f191271N);
        Intrinsics.m151742h(viewFindViewById5, "null cannot be cast to non-null type ru.yoomoney.sdk.kassa.payments.ui.view.ErrorView");
        this.f193082o = (ErrorView) viewFindViewById5;
        View viewFindViewById6 = view.findViewById(R.id.f191235B);
        Intrinsics.m151743i(viewFindViewById6, "view.findViewById(R.id.contentLinear)");
        this.f193083p = (LinearLayout) viewFindViewById6;
        View viewFindViewById7 = view.findViewById(R.id.f191401y0);
        Intrinsics.m151743i(viewFindViewById7, "view.findViewById(R.id.searchInputView)");
        this.f193084q = (CheckoutTextInputView) viewFindViewById7;
        DialogTopBar dialogTopBar = this.f193077j;
        CheckoutTextInputView checkoutTextInputView = null;
        if (dialogTopBar == null) {
            Intrinsics.m151734B("topBar");
            dialogTopBar = null;
        }
        dialogTopBar.setTitle(getString(R.string.f191543w0));
        this.f193079l = new C27436a(new c(), new d());
        RecyclerView recyclerView = this.f193078k;
        if (recyclerView == null) {
            Intrinsics.m151734B("banksRecyclerView");
            recyclerView = null;
        }
        C27436a c27436a = this.f193079l;
        if (c27436a == null) {
            Intrinsics.m151734B("bankListAdapter");
            c27436a = null;
        }
        recyclerView.setAdapter(c27436a);
        RecyclerView recyclerView2 = this.f193078k;
        if (recyclerView2 == null) {
            Intrinsics.m151734B("banksRecyclerView");
            recyclerView2 = null;
        }
        recyclerView2.setItemAnimator(null);
        RuntimeViewModel runtimeViewModelM167067Q = m167067Q();
        LifecycleOwner viewLifecycleOwner = getViewLifecycleOwner();
        Intrinsics.m151743i(viewLifecycleOwner, "viewLifecycleOwner");
        CodeKt.m167214j(runtimeViewModelM167067Q, viewLifecycleOwner, new e(this), new f(this), g.f193089g);
        requireActivity().getOnBackPressedDispatcher().m313i(getViewLifecycleOwner(), new h());
        CheckoutTextInputView checkoutTextInputView2 = this.f193084q;
        if (checkoutTextInputView2 == null) {
            Intrinsics.m151734B("searchInputView");
            checkoutTextInputView2 = null;
        }
        checkoutTextInputView2.getEditText().addTextChangedListener(new b());
        CheckoutTextInputView checkoutTextInputView3 = this.f193084q;
        if (checkoutTextInputView3 == null) {
            Intrinsics.m151734B("searchInputView");
        } else {
            checkoutTextInputView = checkoutTextInputView3;
        }
        checkoutTextInputView.setImeOptions(6);
    }
}
