package ru.yoomoney.sdk.kassa.payments.confirmation.sberpay;

import android.app.Application;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.pm.ActivityInfo;
import android.content.pm.PackageManager;
import android.content.pm.ResolveInfo;
import android.net.Uri;
import android.os.Bundle;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ViewAnimator;
import androidx.fragment.app.Fragment;
import androidx.p504lifecycle.LifecycleOwner;
import androidx.p504lifecycle.ViewModelProvider;
import androidx.p504lifecycle.ViewModelStore;
import androidx.p504lifecycle.YooKassaViewModelProvider;
import androidx.viewbinding.ViewBindings;
import java.util.List;
import java.util.Locale;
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
import kotlin.text.StringsKt;
import ru.yoomoney.sdk.kassa.payments.R;
import ru.yoomoney.sdk.kassa.payments.checkoutParameters.TestParameters;
import ru.yoomoney.sdk.kassa.payments.databinding.C27174l;
import ru.yoomoney.sdk.kassa.payments.errorFormatter.InterfaceC27259b;
import ru.yoomoney.sdk.kassa.payments.extensions.C27266g;
import ru.yoomoney.sdk.kassa.payments.extensions.C27269j;
import ru.yoomoney.sdk.kassa.payments.navigation.InterfaceC27425c;
import ru.yoomoney.sdk.kassa.payments.p469di.C27181a;
import ru.yoomoney.sdk.kassa.payments.p469di.component.C27185b;
import ru.yoomoney.sdk.kassa.payments.p472ui.MainDialogFragment;
import ru.yoomoney.sdk.kassa.payments.p472ui.SharedElementTransitionUtilsKt;
import ru.yoomoney.sdk.kassa.payments.p472ui.view.ErrorView;
import ru.yoomoney.sdk.kassa.payments.p472ui.view.LoadingView;
import ru.yoomoney.sdk.march.CodeKt;
import ru.yoomoney.sdk.march.RuntimeViewModel;
import spay.sdk.SPaySdkApp;
import spay.sdk.api.SPayStage;
import spay.sdk.view.SPayButton;

/* JADX INFO: renamed from: ru.yoomoney.sdk.kassa.payments.confirmation.sberpay.q */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m150670d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0000\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, m150671d2 = {"Lru/yoomoney/sdk/kassa/payments/confirmation/sberpay/q;", "Landroidx/fragment/app/Fragment;", "<init>", "()V", "library_metricaRealRelease"}, m150672k = 1, m150673mv = {1, 8, 0})
@SourceDebugExtension
public final class C27060q extends Fragment {

    /* JADX INFO: renamed from: l */
    public static final /* synthetic */ int f191872l = 0;

    /* JADX INFO: renamed from: b */
    public C27066w.a f191873b;

    /* JADX INFO: renamed from: c */
    public InterfaceC27259b f191874c;

    /* JADX INFO: renamed from: d */
    public InterfaceC27425c f191875d;

    /* JADX INFO: renamed from: f */
    public TestParameters f191876f;

    /* JADX INFO: renamed from: g */
    public InterfaceC27064u f191877g;

    /* JADX INFO: renamed from: h */
    public final Lazy f191878h = LazyKt.m150666b(new f(this, new g()));

    /* JADX INFO: renamed from: i */
    public final Lazy f191879i = LazyKt.m150666b(new a());

    /* JADX INFO: renamed from: j */
    public final Lazy f191880j = LazyKt.m150666b(new e());

    /* JADX INFO: renamed from: k */
    public C27174l f191881k;

    /* JADX INFO: renamed from: ru.yoomoney.sdk.kassa.payments.confirmation.sberpay.q$a */
    /* JADX INFO: loaded from: classes12.dex */
    public static final class a extends Lambda implements Function0<String> {
        public a() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            Bundle arguments = C27060q.this.getArguments();
            String string = arguments != null ? arguments.getString("CONFIRMATION_DATA") : null;
            if (string == null) {
                throw new IllegalArgumentException("Required value was null.");
            }
            Intrinsics.m151743i(string, "requireNotNull(arguments…tring(CONFIRMATION_DATA))");
            return string;
        }
    }

    /* JADX INFO: renamed from: ru.yoomoney.sdk.kassa.payments.confirmation.sberpay.q$b */
    /* JADX INFO: loaded from: classes4.dex */
    public /* synthetic */ class b extends FunctionReferenceImpl implements Function1<AbstractC27059p, Unit> {
        public b(Object obj) {
            super(1, obj, C27060q.class, "handleState", "handleState(Lru/yoomoney/sdk/kassa/payments/confirmation/sberpay/SberPayConfirmationContract$State;)V", 0);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Object obj) {
            AbstractC27059p p2 = (AbstractC27059p) obj;
            Intrinsics.m151744j(p2, "p0");
            C27060q c27060q = (C27060q) this.receiver;
            int i3 = C27060q.f191872l;
            ViewAnimator viewAnimator = c27060q.m166931Q().f192336d;
            Intrinsics.m151743i(viewAnimator, "binding.rootContainer");
            SharedElementTransitionUtilsKt.changeViewWithMobileAnimation(c27060q, viewAnimator, new C27062s(p2, c27060q));
            return Unit.f175455a;
        }
    }

    /* JADX INFO: renamed from: ru.yoomoney.sdk.kassa.payments.confirmation.sberpay.q$c */
    /* JADX INFO: loaded from: classes6.dex */
    public /* synthetic */ class c extends FunctionReferenceImpl implements Function1<AbstractC27058o, Unit> {
        public c(Object obj) {
            super(1, obj, C27060q.class, "handleEffect", "handleEffect(Lru/yoomoney/sdk/kassa/payments/confirmation/sberpay/SberPayConfirmationContract$Effect;)V", 0);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Object obj) {
            AbstractC27058o p2 = (AbstractC27058o) obj;
            Intrinsics.m151744j(p2, "p0");
            C27060q c27060q = (C27060q) this.receiver;
            int i3 = C27060q.f191872l;
            c27060q.getClass();
            InterfaceC27064u interfaceC27064u = null;
            if (p2 instanceof AbstractC27058o.c) {
                AbstractC27058o.c cVar = (AbstractC27058o.c) p2;
                String str = cVar.f191867a;
                String str2 = cVar.f191868b;
                String str3 = cVar.f191869c;
                Context contextRequireContext = c27060q.requireContext();
                Intrinsics.m151743i(contextRequireContext, "requireContext()");
                SPayButton sPayButton = new SPayButton(contextRequireContext, null);
                String msg = "is ready: " + sPayButton.isReadyForSPaySdk();
                Intrinsics.m151744j(msg, "msg");
                Log.i("YoomoneySberPaySdk", msg);
                if (sPayButton.isReadyForSPaySdk()) {
                    String packageName = c27060q.requireContext().getPackageName();
                    Intrinsics.m151743i(packageName, "requireContext().packageName");
                    sPayButton.payWithBankInvoiceId(str, str2, str3, packageName, Locale.getDefault().getLanguage(), new C27063t(c27060q));
                } else {
                    InterfaceC27064u interfaceC27064u2 = c27060q.f191877g;
                    if (interfaceC27064u2 != null) {
                        interfaceC27064u = interfaceC27064u2;
                    } else {
                        Intrinsics.m151734B("sberPayConfirmationInteractor");
                    }
                    interfaceC27064u.mo166933a();
                    c27060q.m166932S();
                }
            } else if (p2 instanceof AbstractC27058o.a) {
                Fragment parentFragment = c27060q.getParentFragment();
                MainDialogFragment mainDialogFragment = parentFragment instanceof MainDialogFragment ? (MainDialogFragment) parentFragment : null;
                if (mainDialogFragment != null) {
                    mainDialogFragment.dismiss();
                }
            } else if (p2 instanceof AbstractC27058o.b) {
                c27060q.m166932S();
            }
            return Unit.f175455a;
        }
    }

    /* JADX INFO: renamed from: ru.yoomoney.sdk.kassa.payments.confirmation.sberpay.q$d */
    /* JADX INFO: loaded from: classes.dex */
    public /* synthetic */ class d extends FunctionReferenceImpl implements Function1<Throwable, Unit> {
        public d(Object obj) {
            super(1, obj, C27060q.class, "handleFail", "handleFail(Ljava/lang/Throwable;)V", 0);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Object obj) {
            Throwable p2 = (Throwable) obj;
            Intrinsics.m151744j(p2, "p0");
            C27060q.m166930R((C27060q) this.receiver, p2);
            return Unit.f175455a;
        }
    }

    /* JADX INFO: renamed from: ru.yoomoney.sdk.kassa.payments.confirmation.sberpay.q$e */
    /* JADX INFO: loaded from: classes8.dex */
    public static final class e extends Lambda implements Function0<String> {
        public e() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            Bundle arguments = C27060q.this.getArguments();
            String string = arguments != null ? arguments.getString("SHOP_ID") : null;
            if (string == null) {
                throw new IllegalArgumentException("Required value was null.");
            }
            Intrinsics.m151743i(string, "requireNotNull(arguments?.getString(SHOP_ID))");
            return string;
        }
    }

    /* JADX INFO: renamed from: ru.yoomoney.sdk.kassa.payments.confirmation.sberpay.q$f */
    /* JADX INFO: loaded from: classes11.dex */
    @SourceDebugExtension
    public static final class f extends Lambda implements Function0<RuntimeViewModel<AbstractC27059p, AbstractC27056m, AbstractC27058o>> {

        /* JADX INFO: renamed from: g */
        public final /* synthetic */ Fragment f191884g;

        /* JADX INFO: renamed from: h */
        public final /* synthetic */ Function0 f191885h;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public f(Fragment fragment, g gVar) {
            super(0);
            this.f191884g = fragment;
            this.f191885h = gVar;
        }

        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            ViewModelStore viewModelStore = this.f191884g.getViewModelStore();
            Intrinsics.m151743i(viewModelStore, "this.viewModelStore");
            return new YooKassaViewModelProvider(viewModelStore, (ViewModelProvider.Factory) this.f191885h.invoke()).get("SberPayConfirmationViewModel", RuntimeViewModel.class);
        }
    }

    /* JADX INFO: renamed from: ru.yoomoney.sdk.kassa.payments.confirmation.sberpay.q$g */
    /* JADX INFO: loaded from: classes12.dex */
    public static final class g extends Lambda implements Function0<ViewModelProvider.Factory> {
        public g() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            C27066w.a aVar = C27060q.this.f191873b;
            if (aVar == null) {
                Intrinsics.m151734B("viewModelFactory");
                aVar = null;
            }
            return aVar.mo166928a(new C27066w.b((String) C27060q.this.f191879i.getValue(), (String) C27060q.this.f191880j.getValue()));
        }
    }

    /* JADX INFO: renamed from: R */
    public static final void m166930R(C27060q c27060q, Throwable th) {
        ViewAnimator viewAnimator = c27060q.m166931Q().f192336d;
        Intrinsics.m151743i(viewAnimator, "binding.rootContainer");
        ErrorView errorView = c27060q.m166931Q().f192334b;
        Intrinsics.m151743i(errorView, "binding.errorView");
        C27269j.m167007a(viewAnimator, errorView);
        ErrorView errorView2 = c27060q.m166931Q().f192334b;
        InterfaceC27259b interfaceC27259b = c27060q.f191874c;
        if (interfaceC27259b == null) {
            Intrinsics.m151734B("errorFormatter");
            interfaceC27259b = null;
        }
        errorView2.setErrorText(interfaceC27259b.mo166994a(th));
        c27060q.m166931Q().f192334b.setErrorButtonListener(new C27061r(c27060q));
        ErrorView errorView3 = c27060q.m166931Q().f192334b;
        String string = c27060q.getString(R.string.f191525n0);
        Intrinsics.m151743i(string, "getString(R.string.ym_retry)");
        errorView3.setErrorButtonText(string);
    }

    /* JADX INFO: renamed from: Q */
    public final C27174l m166931Q() {
        C27174l c27174l = this.f191881k;
        if (c27174l != null) {
            return c27174l;
        }
        throw new IllegalArgumentException("Required value was null.");
    }

    /* JADX INFO: renamed from: S */
    public final void m166932S() {
        PackageManager packageManager;
        List<ResolveInfo> listQueryIntentActivities;
        Context context = getContext();
        String confirmationUrl = (String) this.f191879i.getValue();
        TestParameters testParameters = this.f191876f;
        Object obj = null;
        if (testParameters == null) {
            Intrinsics.m151734B("testParameters");
            testParameters = null;
        }
        boolean isDevHost = testParameters.getHostParameters().getIsDevHost();
        String str = C27266g.f192604a;
        String sberbankPackage = isDevHost ? "ru.sberbankmobile_alpha" : "ru.sberbankmobile";
        Intrinsics.m151744j(confirmationUrl, "confirmationUrl");
        Intrinsics.m151744j(sberbankPackage, "sberbankPackage");
        Intent intent = new Intent("android.intent.action.VIEW", Uri.parse(confirmationUrl));
        if (context != null && (packageManager = context.getPackageManager()) != null && (listQueryIntentActivities = packageManager.queryIntentActivities(intent, 0)) != null) {
            for (Object obj2 : listQueryIntentActivities) {
                String str2 = ((ResolveInfo) obj2).activityInfo.applicationInfo.packageName;
                Intrinsics.m151743i(str2, "it.activityInfo.applicationInfo.packageName");
                if (StringsKt.m158007W(str2, sberbankPackage, false, 2, null)) {
                    obj = obj2;
                    break;
                }
            }
            ResolveInfo resolveInfo = (ResolveInfo) obj;
            if (resolveInfo != null) {
                ActivityInfo activityInfo = resolveInfo.activityInfo;
                intent.setComponent(new ComponentName(activityInfo.packageName, activityInfo.name));
            }
        }
        startActivity(intent);
    }

    @Override // androidx.fragment.app.Fragment
    public final void onAttach(Context context) {
        Intrinsics.m151744j(context, "context");
        Context applicationContext = requireContext().getApplicationContext();
        Intrinsics.m151742h(applicationContext, "null cannot be cast to non-null type android.app.Application");
        Application app2 = (Application) applicationContext;
        Intrinsics.m151744j(app2, "app");
        if (!C27046c0.f191836a) {
            SPaySdkApp.INSTANCE.getInstance().initialize(app2, false, SPayStage.Prod);
            C27046c0.f191836a = true;
        }
        Intrinsics.m151744j(this, "fragment");
        C27185b c27185b = C27181a.f192359c;
        if (c27185b == null) {
            Intrinsics.m151734B("confirmationSubcomponent");
            c27185b = null;
        }
        this.f191873b = (C27066w.a) c27185b.f192406d.get();
        this.f191874c = (InterfaceC27259b) c27185b.f192403a.f192427k.get();
        this.f191875d = (InterfaceC27425c) c27185b.f192403a.f192424h.get();
        this.f191876f = c27185b.f192403a.f192418b;
        this.f191877g = (InterfaceC27064u) c27185b.f192404b.get();
        super.onAttach(context);
    }

    @Override // androidx.fragment.app.Fragment
    public final View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
        Intrinsics.m151744j(inflater, "inflater");
        View viewInflate = inflater.inflate(R.layout.f191414I, viewGroup, false);
        int i3 = R.id.f191271N;
        ErrorView errorView = (ErrorView) ViewBindings.m41259a(viewInflate, i3);
        if (errorView != null) {
            i3 = R.id.f191304Y;
            LoadingView loadingView = (LoadingView) ViewBindings.m41259a(viewInflate, i3);
            if (loadingView != null) {
                ViewAnimator viewAnimator = (ViewAnimator) viewInflate;
                this.f191881k = new C27174l(viewAnimator, errorView, loadingView, viewAnimator);
                return m166931Q().f192333a;
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(viewInflate.getResources().getResourceName(i3)));
    }

    @Override // androidx.fragment.app.Fragment
    public final void onDestroyView() {
        super.onDestroyView();
        this.f191881k = null;
    }

    @Override // androidx.fragment.app.Fragment
    public final void onViewCreated(View view, Bundle bundle) {
        Intrinsics.m151744j(view, "view");
        super.onViewCreated(view, bundle);
        RuntimeViewModel runtimeViewModel = (RuntimeViewModel) this.f191878h.getValue();
        LifecycleOwner viewLifecycleOwner = getViewLifecycleOwner();
        Intrinsics.m151743i(viewLifecycleOwner, "viewLifecycleOwner");
        CodeKt.m167214j(runtimeViewModel, viewLifecycleOwner, new b(this), new c(this), new d(this));
    }
}
