package ru.yoomoney.sdk.kassa.payments.userAuth;

import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.core.os.BundleKt;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentKt;
import androidx.p504lifecycle.LifecycleOwner;
import androidx.p504lifecycle.ViewModelProvider;
import androidx.p504lifecycle.ViewModelStore;
import androidx.p504lifecycle.YooKassaViewModelProvider;
import io.appmetrica.analytics.coreutils.internal.StringUtils;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import ru.yoomoney.sdk.auth.Config;
import ru.yoomoney.sdk.auth.RemoteConfig;
import ru.yoomoney.sdk.auth.ThemeScheme;
import ru.yoomoney.sdk.auth.YooMoneyAuth;
import ru.yoomoney.sdk.auth.api.account.model.UserAccount;
import ru.yoomoney.sdk.auth.api.auxAuthorization.model.AuxTokenScope;
import ru.yoomoney.sdk.kassa.payments.R;
import ru.yoomoney.sdk.kassa.payments.checkoutParameters.PaymentParameters;
import ru.yoomoney.sdk.kassa.payments.checkoutParameters.TestParameters;
import ru.yoomoney.sdk.kassa.payments.extensions.C27264e;
import ru.yoomoney.sdk.kassa.payments.http.InterfaceC27271a;
import ru.yoomoney.sdk.kassa.payments.metrics.C27288a0;
import ru.yoomoney.sdk.kassa.payments.metrics.InterfaceC27313f0;
import ru.yoomoney.sdk.kassa.payments.navigation.AbstractC27426d;
import ru.yoomoney.sdk.kassa.payments.p469di.C27181a;
import ru.yoomoney.sdk.kassa.payments.p469di.component.C27184a;
import ru.yoomoney.sdk.kassa.payments.p469di.component.C27186c;
import ru.yoomoney.sdk.kassa.payments.p472ui.color.InMemoryColorSchemeRepository;
import ru.yoomoney.sdk.march.CodeKt;
import ru.yoomoney.sdk.march.RuntimeViewModel;

/* JADX INFO: renamed from: ru.yoomoney.sdk.kassa.payments.userAuth.a0 */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(m150670d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0000\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, m150671d2 = {"Lru/yoomoney/sdk/kassa/payments/userAuth/a0;", "Landroidx/fragment/app/Fragment;", "<init>", "()V", "library_metricaRealRelease"}, m150672k = 1, m150673mv = {1, 8, 0})
@SourceDebugExtension
public final class C27821a0 extends Fragment {

    /* JADX INFO: renamed from: j */
    public static final /* synthetic */ int f194016j = 0;

    /* JADX INFO: renamed from: b */
    public ViewModelProvider.Factory f194017b;

    /* JADX INFO: renamed from: c */
    public InterfaceC27313f0 f194018c;

    /* JADX INFO: renamed from: d */
    public PaymentParameters f194019d;

    /* JADX INFO: renamed from: f */
    public TestParameters f194020f;

    /* JADX INFO: renamed from: g */
    public InterfaceC27271a f194021g;

    /* JADX INFO: renamed from: h */
    public final Lazy f194022h = LazyKt.m150666b(new f());

    /* JADX INFO: renamed from: i */
    public final Lazy f194023i = LazyKt.m150666b(new d(this, new e()));

    /* JADX INFO: renamed from: ru.yoomoney.sdk.kassa.payments.userAuth.a0$a */
    /* JADX INFO: loaded from: classes14.dex */
    public /* synthetic */ class a extends FunctionReferenceImpl implements Function1<AbstractC27837e, Unit> {
        public a(Object obj) {
            super(1, obj, C27821a0.class, "showState", "showState(Lru/yoomoney/sdk/kassa/payments/userAuth/MoneyAuth$State;)V", 0);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Object obj) {
            String strMo167014c;
            AbstractC27837e p2 = (AbstractC27837e) obj;
            Intrinsics.m151744j(p2, "p0");
            C27821a0 c27821a0 = (C27821a0) this.receiver;
            int i3 = C27821a0.f194016j;
            c27821a0.getClass();
            if (p2 instanceof AbstractC27837e.a) {
                AbstractC27825d abstractC27825d = ((AbstractC27837e.a) p2).f194076a;
                if (abstractC27825d instanceof AbstractC27825d.b) {
                    YooMoneyAuth yooMoneyAuth = YooMoneyAuth.INSTANCE;
                    yooMoneyAuth.initAnalyticsLogger(new C27858z(c27821a0));
                    Config.Origin origin = Config.Origin.WALLET;
                    Config.ProcessType processType = Config.ProcessType.LOGIN;
                    PaymentParameters paymentParameters = c27821a0.f194019d;
                    InterfaceC27271a interfaceC27271a = null;
                    if (paymentParameters == null) {
                        Intrinsics.m151734B("paymentParameters");
                        paymentParameters = null;
                    }
                    String authCenterClientId = paymentParameters.getAuthCenterClientId();
                    if (authCenterClientId == null) {
                        throw new IllegalArgumentException("Required value was null.");
                    }
                    TestParameters testParameters = c27821a0.f194020f;
                    if (testParameters == null) {
                        Intrinsics.m151734B("testParameters");
                        testParameters = null;
                    }
                    String yandexClientId = testParameters.getYandexClientId();
                    InterfaceC27271a interfaceC27271a2 = c27821a0.f194021g;
                    if (interfaceC27271a2 == null) {
                        Intrinsics.m151734B("hostProvider");
                        interfaceC27271a2 = null;
                    }
                    String strMo167014c2 = interfaceC27271a2.mo167014c();
                    if (strMo167014c2 == null || strMo167014c2.length() == 0) {
                        strMo167014c = null;
                    } else {
                        InterfaceC27271a interfaceC27271a3 = c27821a0.f194021g;
                        if (interfaceC27271a3 == null) {
                            Intrinsics.m151734B("hostProvider");
                            interfaceC27271a3 = null;
                        }
                        strMo167014c = interfaceC27271a3.mo167014c();
                    }
                    InterfaceC27271a interfaceC27271a4 = c27821a0.f194021g;
                    if (interfaceC27271a4 != null) {
                        interfaceC27271a = interfaceC27271a4;
                    } else {
                        Intrinsics.m151734B("hostProvider");
                    }
                    String strMo167014c3 = interfaceC27271a.mo167014c();
                    boolean z2 = !(strMo167014c3 == null || strMo167014c3.length() == 0);
                    String string = c27821a0.getString(R.string.f191463A0);
                    String string2 = c27821a0.getString(R.string.f191465B0);
                    String string3 = c27821a0.getString(R.string.f191467C0);
                    Context context = c27821a0.requireContext();
                    Intrinsics.m151743i(context, "requireContext()");
                    Intrinsics.m151744j(context, "context");
                    String str = Build.VERSION.RELEASE;
                    StringBuilder sb = new StringBuilder("YooKassa.SDK.Client.Android/6.9.4 Android/");
                    sb.append(str);
                    sb.append(' ');
                    sb.append(C27264e.m167001d(context) ? "tablet" : "smartphone");
                    String string4 = sb.toString();
                    ThemeScheme themeSchemeByAccentColor = ThemeScheme.INSTANCE.byAccentColor(InMemoryColorSchemeRepository.INSTANCE.getColorScheme().getPrimaryColor());
                    String string5 = c27821a0.getString(R.string.f191506e);
                    Intrinsics.m151743i(string5, "getString(R.string.auth_…te_config_offer_no_email)");
                    String string6 = c27821a0.getString(R.string.f191504d);
                    Intrinsics.m151743i(string6, "getString(R.string.auth_…e_config_offer_has_email)");
                    RemoteConfig remoteConfig = new RemoteConfig(false, string5, string6, true, null, null, c27821a0.getString(R.string.f191512h), c27821a0.getString(R.string.f191510g), c27821a0.getString(R.string.f191508f), c27821a0.getString(R.string.f191502c), c27821a0.getString(R.string.f191500b), c27821a0.getString(R.string.f191498a), null, null, null, null, null, null, null, 520240, null);
                    Intrinsics.m151743i(string, "getString(R.string.ym_support_email)");
                    Intrinsics.m151743i(string2, "getString(R.string.ym_support_help_url)");
                    Intrinsics.m151743i(string3, "getString(R.string.ym_support_phone)");
                    Config config = new Config(origin, authCenterClientId, null, yandexClientId, null, null, processType, null, themeSchemeByAccentColor, strMo167014c, z2, string, string2, string3, false, null, null, null, null, string4, remoteConfig, false, null, false, null, null, false, false, 266830004, null);
                    Context contextRequireContext = c27821a0.requireContext();
                    Intrinsics.m151743i(contextRequireContext, "requireContext()");
                    c27821a0.startActivityForResult(yooMoneyAuth.auth(contextRequireContext, config), 1);
                } else if (abstractC27825d instanceof AbstractC27825d.a) {
                    c27821a0.startActivityForResult((Intent) c27821a0.f194022h.getValue(), 317);
                }
            } else if (Intrinsics.m151739e(p2, AbstractC27837e.c.f194078a)) {
                FragmentKt.m30875b(c27821a0, "ru.yoomoney.sdk.kassa.payments.impl.paymentAuth.MONEY_AUTH_RESULT_KEY", BundleKt.m27422b(TuplesKt.m150704a("ru.yoomoney.sdk.kassa.payments.impl.paymentAuth.MONEY_AUTH_RESULT_EXTRA", AbstractC27426d.c.a.SUCCESS)));
            } else if (Intrinsics.m151739e(p2, AbstractC27837e.b.f194077a)) {
                FragmentKt.m30875b(c27821a0, "ru.yoomoney.sdk.kassa.payments.impl.paymentAuth.MONEY_AUTH_RESULT_KEY", BundleKt.m27422b(TuplesKt.m150704a("ru.yoomoney.sdk.kassa.payments.impl.paymentAuth.MONEY_AUTH_RESULT_EXTRA", AbstractC27426d.c.a.CANCEL)));
            } else {
                Intrinsics.m151739e(p2, AbstractC27837e.d.f194079a);
            }
            return Unit.f175455a;
        }
    }

    /* JADX INFO: renamed from: ru.yoomoney.sdk.kassa.payments.userAuth.a0$b */
    /* JADX INFO: loaded from: classes13.dex */
    public static final class b extends Lambda implements Function1<Unit, Unit> {

        /* JADX INFO: renamed from: g */
        public static final b f194024g = new b();

        public b() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Object obj) {
            Unit it = (Unit) obj;
            Intrinsics.m151744j(it, "it");
            return Unit.f175455a;
        }
    }

    /* JADX INFO: renamed from: ru.yoomoney.sdk.kassa.payments.userAuth.a0$c */
    /* JADX INFO: loaded from: classes7.dex */
    public static final class c extends Lambda implements Function1<Throwable, Unit> {

        /* JADX INFO: renamed from: g */
        public static final c f194025g = new c();

        public c() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Object obj) {
            Throwable it = (Throwable) obj;
            Intrinsics.m151744j(it, "it");
            return Unit.f175455a;
        }
    }

    /* JADX INFO: renamed from: ru.yoomoney.sdk.kassa.payments.userAuth.a0$d */
    /* JADX INFO: loaded from: classes11.dex */
    @SourceDebugExtension
    public static final class d extends Lambda implements Function0<RuntimeViewModel<AbstractC27837e, AbstractC27824c, Unit>> {

        /* JADX INFO: renamed from: g */
        public final /* synthetic */ Fragment f194026g;

        /* JADX INFO: renamed from: h */
        public final /* synthetic */ Function0 f194027h;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public d(Fragment fragment, e eVar) {
            super(0);
            this.f194026g = fragment;
            this.f194027h = eVar;
        }

        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            ViewModelStore viewModelStore = this.f194026g.getViewModelStore();
            Intrinsics.m151743i(viewModelStore, "this.viewModelStore");
            return new YooKassaViewModelProvider(viewModelStore, (ViewModelProvider.Factory) this.f194027h.invoke()).get("MoneyAuth", RuntimeViewModel.class);
        }
    }

    /* JADX INFO: renamed from: ru.yoomoney.sdk.kassa.payments.userAuth.a0$e */
    /* JADX INFO: loaded from: classes8.dex */
    public static final class e extends Lambda implements Function0<ViewModelProvider.Factory> {
        public e() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            ViewModelProvider.Factory factory = C27821a0.this.f194017b;
            if (factory != null) {
                return factory;
            }
            Intrinsics.m151734B("viewModelFactory");
            return null;
        }
    }

    /* JADX INFO: renamed from: ru.yoomoney.sdk.kassa.payments.userAuth.a0$f */
    /* JADX INFO: loaded from: classes5.dex */
    public static final class f extends Lambda implements Function0<Intent> {
        public f() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            PaymentParameters paymentParameters = C27821a0.this.f194019d;
            if (paymentParameters == null) {
                Intrinsics.m151734B("paymentParameters");
                paymentParameters = null;
            }
            String authCenterClientId = paymentParameters.getAuthCenterClientId();
            if (authCenterClientId == null) {
                throw new IllegalArgumentException("Required value was null.");
            }
            List scopes = CollectionsKt.m151045q(AuxTokenScope.Wallet.Balance.INSTANCE, AuxTokenScope.UserAuthCenter.AccountInfo.INSTANCE);
            Intrinsics.m151744j(authCenterClientId, "authCenterClientId");
            Intrinsics.m151744j(scopes, "scopes");
            return new Intent("android.intent.action.VIEW", new Uri.Builder().scheme("yoomoney").authority("auxtoken").path("/issue").appendQueryParameter("authCenterClientId", authCenterClientId).appendQueryParameter("scopes", CollectionsKt.m151091E0(scopes, StringUtils.COMMA, null, null, 0, null, null, 62, null)).build());
        }
    }

    @Override // androidx.fragment.app.Fragment
    public final void onActivityResult(int i3, int i4, Intent intent) {
        super.onActivityResult(i3, i4, intent);
        if (i3 == 1) {
            if ((intent != null ? intent.getStringExtra(YooMoneyAuth.KEY_ACCESS_TOKEN) : null) == null) {
                FragmentKt.m30875b(this, "ru.yoomoney.sdk.kassa.payments.impl.paymentAuth.MONEY_AUTH_RESULT_KEY", BundleKt.m27422b(TuplesKt.m150704a("ru.yoomoney.sdk.kassa.payments.impl.paymentAuth.MONEY_AUTH_RESULT_EXTRA", AbstractC27426d.c.a.CANCEL)));
                return;
            } else {
                ((RuntimeViewModel) this.f194023i.getValue()).m167267j(new AbstractC27824c.d(intent.getStringExtra(YooMoneyAuth.KEY_ACCESS_TOKEN), (UserAccount) intent.getParcelableExtra(YooMoneyAuth.KEY_USER_ACCOUNT), intent.getStringExtra(YooMoneyAuth.KEY_TMX_SESSION_ID), new C27288a0()));
                return;
            }
        }
        if (i3 != 317) {
            return;
        }
        String stringExtra = intent != null ? intent.getStringExtra(YooMoneyAuth.KEY_CRYPTOGRAM) : null;
        if (stringExtra == null) {
            FragmentKt.m30875b(this, "ru.yoomoney.sdk.kassa.payments.impl.paymentAuth.MONEY_AUTH_RESULT_KEY", BundleKt.m27422b(TuplesKt.m150704a("ru.yoomoney.sdk.kassa.payments.impl.paymentAuth.MONEY_AUTH_RESULT_EXTRA", AbstractC27426d.c.a.CANCEL)));
        } else {
            ((RuntimeViewModel) this.f194023i.getValue()).m167267j(new AbstractC27824c.e(stringExtra));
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
        this.f194017b = c27184a.m166988a();
        this.f194018c = (InterfaceC27313f0) c27184a.f192382d.f192429m.get();
        this.f194019d = c27184a.f192381c;
        C27186c c27186c = c27184a.f192382d;
        this.f194020f = c27186c.f192418b;
        this.f194021g = (InterfaceC27271a) c27186c.f192442z.get();
        super.onAttach(context);
    }

    @Override // androidx.fragment.app.Fragment
    public final View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
        Intrinsics.m151744j(inflater, "inflater");
        return inflater.inflate(R.layout.f191407B, viewGroup, false);
    }

    @Override // androidx.fragment.app.Fragment
    public final void onViewCreated(View view, Bundle bundle) {
        Intrinsics.m151744j(view, "view");
        super.onViewCreated(view, bundle);
        RuntimeViewModel runtimeViewModel = (RuntimeViewModel) this.f194023i.getValue();
        LifecycleOwner viewLifecycleOwner = getViewLifecycleOwner();
        Intrinsics.m151743i(viewLifecycleOwner, "viewLifecycleOwner");
        CodeKt.m167214j(runtimeViewModel, viewLifecycleOwner, new a(this), b.f194024g, c.f194025g);
    }
}
