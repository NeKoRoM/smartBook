package ru.yoomoney.sdk.kassa.payments.p472ui;

import android.app.Application;
import android.app.Dialog;
import android.content.Context;
import android.os.Bundle;
import android.os.Parcelable;
import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.FragmentManager;
import javax.inject.Inject;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.SetsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import ru.yoomoney.sdk.kassa.payments.checkoutParameters.Amount;
import ru.yoomoney.sdk.kassa.payments.checkoutParameters.PaymentMethodType;
import ru.yoomoney.sdk.kassa.payments.checkoutParameters.PaymentParameters;
import ru.yoomoney.sdk.kassa.payments.checkoutParameters.SavedBankCardPaymentParameters;
import ru.yoomoney.sdk.kassa.payments.checkoutParameters.TestParameters;
import ru.yoomoney.sdk.kassa.payments.checkoutParameters.UiParameters;
import ru.yoomoney.sdk.kassa.payments.confirmation.sberpay.C27046c0;
import ru.yoomoney.sdk.kassa.payments.errorFormatter.InterfaceC27259b;
import ru.yoomoney.sdk.kassa.payments.metrics.AbstractC27310e0;
import ru.yoomoney.sdk.kassa.payments.metrics.C27289a1;
import ru.yoomoney.sdk.kassa.payments.metrics.C27305c1;
import ru.yoomoney.sdk.kassa.payments.metrics.C27307d0;
import ru.yoomoney.sdk.kassa.payments.metrics.C27315g;
import ru.yoomoney.sdk.kassa.payments.metrics.C27316g0;
import ru.yoomoney.sdk.kassa.payments.metrics.C27319h0;
import ru.yoomoney.sdk.kassa.payments.metrics.C27323i1;
import ru.yoomoney.sdk.kassa.payments.metrics.C27325j0;
import ru.yoomoney.sdk.kassa.payments.metrics.C27328k0;
import ru.yoomoney.sdk.kassa.payments.metrics.C27329l;
import ru.yoomoney.sdk.kassa.payments.metrics.C27331m;
import ru.yoomoney.sdk.kassa.payments.metrics.C27333n;
import ru.yoomoney.sdk.kassa.payments.metrics.C27334n0;
import ru.yoomoney.sdk.kassa.payments.metrics.C27337p;
import ru.yoomoney.sdk.kassa.payments.metrics.C27349v;
import ru.yoomoney.sdk.kassa.payments.metrics.C27358z0;
import ru.yoomoney.sdk.kassa.payments.metrics.InterfaceC27313f0;
import ru.yoomoney.sdk.kassa.payments.metrics.InterfaceC27347u;
import ru.yoomoney.sdk.kassa.payments.model.C27366a;
import ru.yoomoney.sdk.kassa.payments.model.C27412s0;
import ru.yoomoney.sdk.kassa.payments.p469di.C27181a;
import ru.yoomoney.sdk.kassa.payments.p469di.component.C27184a;
import ru.yoomoney.sdk.kassa.payments.p472ui.color.ColorScheme;
import ru.yoomoney.sdk.kassa.payments.p472ui.model.StartScreenData;
import ru.yoomoney.sdk.kassa.payments.secure.C27728i;
import spay.sdk.SPaySdkApp;
import spay.sdk.api.SPayStage;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(m150670d1 = {"\u0000f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u000b\b\u0000\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\bB\u0010CJ\b\u0010\u0003\u001a\u00020\u0002H\u0002J\b\u0010\u0004\u001a\u00020\u0002H\u0002J\u0012\u0010\b\u001a\u0004\u0018\u00010\u00072\u0006\u0010\u0006\u001a\u00020\u0005H\u0002J\b\u0010\t\u001a\u00020\u0002H\u0002J\u0012\u0010\f\u001a\u00020\u00022\b\u0010\u000b\u001a\u0004\u0018\u00010\nH\u0002J\u0010\u0010\u000f\u001a\u00020\u00022\u0006\u0010\u000e\u001a\u00020\rH\u0002J\u0018\u0010\u0013\u001a\u00020\u00022\u0006\u0010\u0010\u001a\u00020\n2\u0006\u0010\u0012\u001a\u00020\u0011H\u0002J\u0012\u0010\u0016\u001a\u00020\u00022\b\u0010\u0015\u001a\u0004\u0018\u00010\u0014H\u0014J\b\u0010\u0017\u001a\u00020\u0002H\u0014R\"\u0010\u0019\u001a\u00020\u00188\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u001b\u0010\u001c\"\u0004\b\u001d\u0010\u001eR\"\u0010\u000e\u001a\u00020\r8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b\u000e\u0010\u001f\u001a\u0004\b \u0010!\"\u0004\b\"\u0010#R\"\u0010%\u001a\u00020$8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b%\u0010&\u001a\u0004\b'\u0010(\"\u0004\b)\u0010*R\"\u0010,\u001a\u00020+8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b,\u0010-\u001a\u0004\b.\u0010/\"\u0004\b0\u00101R\"\u00103\u001a\u0002028\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b3\u00104\u001a\u0004\b5\u00106\"\u0004\b7\u00108R\u001b\u0010>\u001a\u0002098BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b:\u0010;\u001a\u0004\b<\u0010=R\u001b\u0010\u0010\u001a\u00020\n8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b?\u0010;\u001a\u0004\b@\u0010A¨\u0006D"}, m150671d2 = {"Lru/yoomoney/sdk/kassa/payments/ui/CheckoutActivity;", "Landroidx/appcompat/app/AppCompatActivity;", "", "detachMainDialogFragment", "showDialog", "Landroidx/fragment/app/FragmentManager;", "supportFragmentManager", "Lru/yoomoney/sdk/kassa/payments/ui/MainDialogFragment;", "findDialog", "checkStartedWithCreateTokenizeIntent", "Lru/yoomoney/sdk/kassa/payments/checkoutParameters/PaymentParameters;", "shopParameters", "checkParams", "Lru/yoomoney/sdk/kassa/payments/metrics/u;", "exceptionReporter", "throwException", "paymentParameters", "Lru/yoomoney/sdk/kassa/payments/checkoutParameters/UiParameters;", "uiParameters", "sendInitializeAction", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "onDestroy", "Lru/yoomoney/sdk/kassa/payments/errorFormatter/b;", "errorFormatter", "Lru/yoomoney/sdk/kassa/payments/errorFormatter/b;", "getErrorFormatter", "()Lru/yoomoney/sdk/kassa/payments/errorFormatter/b;", "setErrorFormatter", "(Lru/yoomoney/sdk/kassa/payments/errorFormatter/b;)V", "Lru/yoomoney/sdk/kassa/payments/metrics/u;", "getExceptionReporter", "()Lru/yoomoney/sdk/kassa/payments/metrics/u;", "setExceptionReporter", "(Lru/yoomoney/sdk/kassa/payments/metrics/u;)V", "Lru/yoomoney/sdk/kassa/payments/metrics/f0;", "reporter", "Lru/yoomoney/sdk/kassa/payments/metrics/f0;", "getReporter", "()Lru/yoomoney/sdk/kassa/payments/metrics/f0;", "setReporter", "(Lru/yoomoney/sdk/kassa/payments/metrics/f0;)V", "Lru/yoomoney/sdk/kassa/payments/metrics/c1;", "userAuthParamProvider", "Lru/yoomoney/sdk/kassa/payments/metrics/c1;", "getUserAuthParamProvider", "()Lru/yoomoney/sdk/kassa/payments/metrics/c1;", "setUserAuthParamProvider", "(Lru/yoomoney/sdk/kassa/payments/metrics/c1;)V", "Lru/yoomoney/sdk/kassa/payments/secure/i;", "tokensStorage", "Lru/yoomoney/sdk/kassa/payments/secure/i;", "getTokensStorage", "()Lru/yoomoney/sdk/kassa/payments/secure/i;", "setTokensStorage", "(Lru/yoomoney/sdk/kassa/payments/secure/i;)V", "", "payWithoutSaving$delegate", "Lkotlin/Lazy;", "getPayWithoutSaving", "()Z", "payWithoutSaving", "paymentParameters$delegate", "getPaymentParameters", "()Lru/yoomoney/sdk/kassa/payments/checkoutParameters/PaymentParameters;", "<init>", "()V", "library_metricaRealRelease"}, m150672k = 1, m150673mv = {1, 8, 0})
@SourceDebugExtension
public final class CheckoutActivity extends AppCompatActivity {

    @Inject
    public InterfaceC27259b errorFormatter;

    @Inject
    public InterfaceC27347u exceptionReporter;

    /* JADX INFO: renamed from: payWithoutSaving$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy payWithoutSaving = LazyKt.m150666b(new Function0<Boolean>() { // from class: ru.yoomoney.sdk.kassa.payments.ui.CheckoutActivity$payWithoutSaving$2
        {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        @NotNull
        public final Boolean invoke() {
            return Boolean.valueOf(this.this$0.getIntent().hasExtra(CheckoutActivityKt.EXTRA_PAYMENT_PARAMETERS));
        }
    });

    /* JADX INFO: renamed from: paymentParameters$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy paymentParameters = LazyKt.m150666b(new Function0<PaymentParameters>() { // from class: ru.yoomoney.sdk.kassa.payments.ui.CheckoutActivity$paymentParameters$2
        {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        @NotNull
        public final PaymentParameters invoke() {
            if (this.this$0.getPayWithoutSaving()) {
                Parcelable parcelableExtra = this.this$0.getIntent().getParcelableExtra(CheckoutActivityKt.EXTRA_PAYMENT_PARAMETERS);
                if (parcelableExtra != null) {
                    return (PaymentParameters) parcelableExtra;
                }
                throw new IllegalArgumentException("Required value was null.");
            }
            Parcelable parcelableExtra2 = this.this$0.getIntent().getParcelableExtra(CheckoutActivityKt.EXTRA_CSC_PARAMETERS);
            if (parcelableExtra2 == null) {
                throw new IllegalArgumentException("Required value was null.");
            }
            Intrinsics.m151743i(parcelableExtra2, "requireNotNull(intent.ge…s>(EXTRA_CSC_PARAMETERS))");
            SavedBankCardPaymentParameters savedBankCardPaymentParameters = (SavedBankCardPaymentParameters) parcelableExtra2;
            Amount amount = savedBankCardPaymentParameters.getAmount();
            String title = savedBankCardPaymentParameters.getTitle();
            String subtitle = savedBankCardPaymentParameters.getSubtitle();
            String clientApplicationKey = savedBankCardPaymentParameters.getClientApplicationKey();
            String shopId = savedBankCardPaymentParameters.getShopId();
            String gatewayId = savedBankCardPaymentParameters.getGatewayId();
            return new PaymentParameters(amount, title, subtitle, clientApplicationKey, shopId, savedBankCardPaymentParameters.getSavePaymentMethod(), SetsKt.m151241d(PaymentMethodType.BANK_CARD), gatewayId, null, null, null, null, null, 7936, null);
        }
    });

    @Inject
    public InterfaceC27313f0 reporter;

    @Inject
    public C27728i tokensStorage;

    @Inject
    public C27305c1 userAuthParamProvider;

    private final void checkParams(PaymentParameters shopParameters) {
        if (shopParameters == null || !shopParameters.getPaymentMethodTypes().contains(PaymentMethodType.YOO_MONEY)) {
            return;
        }
        String authCenterClientId = shopParameters.getAuthCenterClientId();
        if (authCenterClientId == null || authCenterClientId.length() == 0) {
            throwException(getExceptionReporter());
        }
    }

    private final void checkStartedWithCreateTokenizeIntent() {
        if (!getIntent().hasExtra(CheckoutActivityKt.EXTRA_CREATED_WITH_CHECKOUT_METHOD)) {
            throw new IllegalArgumentException("Intent for CheckoutActivity should be created only with Checkout.createTokenizeIntent().");
        }
    }

    private final void detachMainDialogFragment() {
        Dialog dialog;
        FragmentManager supportFragmentManager = getSupportFragmentManager();
        Intrinsics.m151743i(supportFragmentManager, "supportFragmentManager");
        MainDialogFragment mainDialogFragmentFindDialog = findDialog(supportFragmentManager);
        if (mainDialogFragmentFindDialog == null || (dialog = mainDialogFragmentFindDialog.getDialog()) == null) {
            return;
        }
        dialog.setOnCancelListener(null);
        dialog.setOnDismissListener(null);
    }

    private final MainDialogFragment findDialog(FragmentManager supportFragmentManager) {
        return (MainDialogFragment) supportFragmentManager.m31016m0(CheckoutActivityKt.getTAG_BOTTOM_SHEET());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final boolean getPayWithoutSaving() {
        return ((Boolean) this.payWithoutSaving.getValue()).booleanValue();
    }

    private final PaymentParameters getPaymentParameters() {
        return (PaymentParameters) this.paymentParameters.getValue();
    }

    private final void sendInitializeAction(PaymentParameters paymentParameters, UiParameters uiParameters) {
        AbstractC27310e0 c27333n;
        AbstractC27310e0 c27316g0;
        AbstractC27310e0 c27323i1;
        InterfaceC27313f0 reporter = getReporter();
        C27305c1 userAuthParamProvider = getUserAuthParamProvider();
        if (Intrinsics.m151739e(userAuthParamProvider.f192642b.mo166992a(), C27366a.f192702a)) {
            c27333n = new C27331m();
        } else {
            c27333n = (userAuthParamProvider.f192643c.mo167046d() && userAuthParamProvider.f192643c.mo167047e()) ? new C27333n() : new C27329l();
        }
        Intrinsics.m151744j(paymentParameters, "parameters");
        int i3 = C27325j0.f192663a[paymentParameters.getSavePaymentMethod().ordinal()];
        if (i3 == 1) {
            c27316g0 = new C27316g0();
        } else if (i3 == 2) {
            c27316g0 = new C27319h0();
        } else {
            if (i3 != 3) {
                throw new NoWhenBranchMatchedException();
            }
            c27316g0 = new C27328k0();
        }
        Intrinsics.m151744j(uiParameters, "uiParameters");
        AbstractC27310e0 c27334n0 = uiParameters.getShowLogo() ? new C27334n0() : new C27349v();
        Intrinsics.m151744j(uiParameters, "uiParameters");
        AbstractC27310e0 c27289a1 = uiParameters.getColorScheme().getPrimaryColor() == ColorScheme.INSTANCE.getDefaultPrimaryColor() ? new C27289a1() : new C27358z0();
        C27728i userAuthInfoRepository = getTokensStorage();
        Intrinsics.m151744j(userAuthInfoRepository, "userAuthInfoRepository");
        Intrinsics.m151744j(paymentParameters, "paymentParameters");
        if (paymentParameters.getCustomerId() != null && userAuthInfoRepository.mo167149c() != null) {
            c27323i1 = new C27315g();
        } else if (paymentParameters.getCustomerId() != null) {
            c27323i1 = new C27337p();
        } else {
            c27323i1 = userAuthInfoRepository.mo167149c() != null ? new C27323i1() : new C27307d0();
        }
        reporter.mo167020c("actionSDKInitialised", CollectionsKt.m151045q(c27333n, c27316g0, c27334n0, c27289a1, c27323i1));
    }

    private final void showDialog() {
        String paymentMethodId;
        if (getPayWithoutSaving()) {
            paymentMethodId = null;
        } else {
            Parcelable parcelableExtra = getIntent().getParcelableExtra(CheckoutActivityKt.EXTRA_CSC_PARAMETERS);
            if (parcelableExtra == null) {
                throw new IllegalArgumentException("Required value was null.");
            }
            paymentMethodId = ((SavedBankCardPaymentParameters) parcelableExtra).getPaymentMethodId();
        }
        FragmentManager supportFragmentManager = getSupportFragmentManager();
        Intrinsics.m151743i(supportFragmentManager, "supportFragmentManager");
        if (findDialog(supportFragmentManager) == null) {
            MainDialogFragment.INSTANCE.createFragment(new StartScreenData.BaseScreenData(getPaymentParameters().getPaymentMethodTypes(), paymentMethodId)).show(getSupportFragmentManager(), CheckoutActivityKt.getTAG_BOTTOM_SHEET());
            Unit unit = Unit.f175455a;
        }
    }

    private final void throwException(InterfaceC27347u exceptionReporter) {
        IllegalStateException illegalStateException = new IllegalStateException("You should pass authCenterClientId to PaymentParameters if you want to allow PaymentMethodType.YOO_MONEY. If you don't want to use PaymentMethodType.YOO_MONEY, specify your payment methods explicitly in PaymentParameters.paymentMethodTypes \nVisit https://github.com/yoomoney/yookassa-android-sdk for more information.");
        exceptionReporter.mo167026a(new C27412s0(illegalStateException));
        throw illegalStateException;
    }

    @NotNull
    public final InterfaceC27259b getErrorFormatter() {
        InterfaceC27259b interfaceC27259b = this.errorFormatter;
        if (interfaceC27259b != null) {
            return interfaceC27259b;
        }
        Intrinsics.m151734B("errorFormatter");
        return null;
    }

    @NotNull
    public final InterfaceC27347u getExceptionReporter() {
        InterfaceC27347u interfaceC27347u = this.exceptionReporter;
        if (interfaceC27347u != null) {
            return interfaceC27347u;
        }
        Intrinsics.m151734B("exceptionReporter");
        return null;
    }

    @NotNull
    public final InterfaceC27313f0 getReporter() {
        InterfaceC27313f0 interfaceC27313f0 = this.reporter;
        if (interfaceC27313f0 != null) {
            return interfaceC27313f0;
        }
        Intrinsics.m151734B("reporter");
        return null;
    }

    @NotNull
    public final C27728i getTokensStorage() {
        C27728i c27728i = this.tokensStorage;
        if (c27728i != null) {
            return c27728i;
        }
        Intrinsics.m151734B("tokensStorage");
        return null;
    }

    @NotNull
    public final C27305c1 getUserAuthParamProvider() {
        C27305c1 c27305c1 = this.userAuthParamProvider;
        if (c27305c1 != null) {
            return c27305c1;
        }
        Intrinsics.m151734B("userAuthParamProvider");
        return null;
    }

    @Override // androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(@Nullable Bundle savedInstanceState) {
        checkStartedWithCreateTokenizeIntent();
        Context applicationContext = getApplicationContext();
        Intrinsics.m151742h(applicationContext, "null cannot be cast to non-null type android.app.Application");
        Application app2 = (Application) applicationContext;
        Intrinsics.m151744j(app2, "app");
        if (!C27046c0.f191836a) {
            SPaySdkApp.INSTANCE.getInstance().initialize(app2, false, SPayStage.Prod);
            C27046c0.f191836a = true;
        }
        Parcelable parcelableExtra = getIntent().getParcelableExtra(CheckoutActivityKt.EXTRA_UI_PARAMETERS);
        if (parcelableExtra == null) {
            throw new IllegalArgumentException("Required value was null.");
        }
        UiParameters uiParameters = (UiParameters) parcelableExtra;
        PaymentParameters paymentParameters = getPaymentParameters();
        TestParameters testParameters = (TestParameters) getIntent().getParcelableExtra(CheckoutActivityKt.EXTRA_TEST_PARAMETERS);
        if (testParameters == null) {
            testParameters = new TestParameters(false, false, null, null, null, 31, null);
        }
        C27181a.m166986b(false, this, null, testParameters, uiParameters, paymentParameters, 452);
        Intrinsics.m151744j(this, "activity");
        C27184a c27184a = C27181a.f192358b;
        if (c27184a == null) {
            Intrinsics.m151734B("checkoutComponent");
            c27184a = null;
        }
        CheckoutActivity_MembersInjector.injectErrorFormatter(this, (InterfaceC27259b) c27184a.f192382d.f192427k.get());
        CheckoutActivity_MembersInjector.injectExceptionReporter(this, (InterfaceC27347u) c27184a.f192382d.f192428l.get());
        CheckoutActivity_MembersInjector.injectReporter(this, (InterfaceC27313f0) c27184a.f192382d.f192429m.get());
        CheckoutActivity_MembersInjector.injectUserAuthParamProvider(this, (C27305c1) c27184a.f192384f.get());
        CheckoutActivity_MembersInjector.injectTokensStorage(this, (C27728i) c27184a.f192382d.f192436t.get());
        sendInitializeAction(getPaymentParameters(), uiParameters);
        super.onCreate(savedInstanceState);
        checkParams(getPaymentParameters());
        if (savedInstanceState == null) {
            showDialog();
        } else {
            getReporter().mo167018a("recreatedBySystem", "checkoutActivity");
        }
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onDestroy() {
        detachMainDialogFragment();
        super.onDestroy();
    }

    public final void setErrorFormatter(@NotNull InterfaceC27259b interfaceC27259b) {
        Intrinsics.m151744j(interfaceC27259b, "<set-?>");
        this.errorFormatter = interfaceC27259b;
    }

    public final void setExceptionReporter(@NotNull InterfaceC27347u interfaceC27347u) {
        Intrinsics.m151744j(interfaceC27347u, "<set-?>");
        this.exceptionReporter = interfaceC27347u;
    }

    public final void setReporter(@NotNull InterfaceC27313f0 interfaceC27313f0) {
        Intrinsics.m151744j(interfaceC27313f0, "<set-?>");
        this.reporter = interfaceC27313f0;
    }

    public final void setTokensStorage(@NotNull C27728i c27728i) {
        Intrinsics.m151744j(c27728i, "<set-?>");
        this.tokensStorage = c27728i;
    }

    public final void setUserAuthParamProvider(@NotNull C27305c1 c27305c1) {
        Intrinsics.m151744j(c27305c1, "<set-?>");
        this.userAuthParamProvider = c27305c1;
    }
}
