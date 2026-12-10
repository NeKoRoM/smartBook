package ru.yoomoney.sdk.kassa.payments.confirmation;

import android.app.Dialog;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.FragmentManager;
import java.io.Serializable;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.text.StringsKt;
import ru.yoomoney.sdk.kassa.payments.checkoutParameters.PaymentMethodType;
import ru.yoomoney.sdk.kassa.payments.checkoutParameters.TestParameters;
import ru.yoomoney.sdk.kassa.payments.checkoutParameters.UiParameters;
import ru.yoomoney.sdk.kassa.payments.confirmation.sberpay.InterfaceC27064u;
import ru.yoomoney.sdk.kassa.payments.metrics.C27330l0;
import ru.yoomoney.sdk.kassa.payments.metrics.InterfaceC27313f0;
import ru.yoomoney.sdk.kassa.payments.p469di.C27181a;
import ru.yoomoney.sdk.kassa.payments.p469di.component.C27185b;
import ru.yoomoney.sdk.kassa.payments.p472ui.CheckoutActivityKt;
import ru.yoomoney.sdk.kassa.payments.p472ui.MainDialogFragment;
import ru.yoomoney.sdk.kassa.payments.p472ui.color.ColorScheme;
import ru.yoomoney.sdk.kassa.payments.p472ui.model.StartScreenData;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(m150670d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0000\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, m150671d2 = {"Lru/yoomoney/sdk/kassa/payments/confirmation/ConfirmationActivity;", "Landroidx/appcompat/app/AppCompatActivity;", "<init>", "()V", "library_metricaRealRelease"}, m150672k = 1, m150673mv = {1, 8, 0})
public final class ConfirmationActivity extends AppCompatActivity {

    /* JADX INFO: renamed from: o */
    public static final /* synthetic */ int f191798o = 0;

    /* JADX INFO: renamed from: f */
    public final Lazy f191799f = LazyKt.m150666b(new C27032e());

    /* JADX INFO: renamed from: g */
    public final Lazy f191800g = LazyKt.m150666b(new C27031d());

    /* JADX INFO: renamed from: h */
    public final Lazy f191801h = LazyKt.m150666b(new C27029b());

    /* JADX INFO: renamed from: i */
    public final Lazy f191802i = LazyKt.m150666b(new C27033f());

    /* JADX INFO: renamed from: j */
    public final Lazy f191803j = LazyKt.m150666b(new C27034g());

    /* JADX INFO: renamed from: k */
    public final Lazy f191804k = LazyKt.m150666b(new C27030c());

    /* JADX INFO: renamed from: l */
    public boolean f191805l;

    /* JADX INFO: renamed from: m */
    public InterfaceC27313f0 f191806m;

    /* JADX INFO: renamed from: n */
    public InterfaceC27064u f191807n;

    /* JADX INFO: renamed from: ru.yoomoney.sdk.kassa.payments.confirmation.ConfirmationActivity$a */
    /* JADX INFO: loaded from: classes4.dex */
    public /* synthetic */ class C27028a {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f191808a;

        static {
            int[] iArr = new int[PaymentMethodType.values().length];
            try {
                iArr[PaymentMethodType.SBERBANK.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[PaymentMethodType.SBP.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            f191808a = iArr;
        }
    }

    /* JADX INFO: renamed from: ru.yoomoney.sdk.kassa.payments.confirmation.ConfirmationActivity$b */
    public static final class C27029b extends Lambda implements Function0<String> {
        public C27029b() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return ConfirmationActivity.this.getIntent().getStringExtra("ru.yoomoney.sdk.kassa.payments.extra.EXTRA_CLIENT_APPLICATION_KEY");
        }
    }

    /* JADX INFO: renamed from: ru.yoomoney.sdk.kassa.payments.confirmation.ConfirmationActivity$c */
    /* JADX INFO: loaded from: classes10.dex */
    public static final class C27030c extends Lambda implements Function0<ColorScheme> {
        public C27030c() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return (ColorScheme) ConfirmationActivity.this.getIntent().getParcelableExtra("ru.yoomoney.sdk.kassa.payments.extra.EXTRA_COLOR_SCHEME");
        }
    }

    /* JADX INFO: renamed from: ru.yoomoney.sdk.kassa.payments.confirmation.ConfirmationActivity$d */
    /* JADX INFO: loaded from: classes4.dex */
    public static final class C27031d extends Lambda implements Function0<String> {
        public C27031d() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return ConfirmationActivity.this.getIntent().getStringExtra("ru.yoomoney.sdk.kassa.payments.extra.EXTRA_CONFIRMATION_URL");
        }
    }

    /* JADX INFO: renamed from: ru.yoomoney.sdk.kassa.payments.confirmation.ConfirmationActivity$e */
    public static final class C27032e extends Lambda implements Function0<PaymentMethodType> {
        public C27032e() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            Serializable serializableExtra = ConfirmationActivity.this.getIntent().getSerializableExtra("ru.yoomoney.sdk.kassa.payments.extra.PAYMENT_METHOD_TYPE");
            Intrinsics.m151742h(serializableExtra, "null cannot be cast to non-null type ru.yoomoney.sdk.kassa.payments.checkoutParameters.PaymentMethodType");
            return (PaymentMethodType) serializableExtra;
        }
    }

    /* JADX INFO: renamed from: ru.yoomoney.sdk.kassa.payments.confirmation.ConfirmationActivity$f */
    /* JADX INFO: loaded from: classes9.dex */
    public static final class C27033f extends Lambda implements Function0<String> {
        public C27033f() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return ConfirmationActivity.this.getIntent().getStringExtra("ru.yoomoney.sdk.kassa.payments.extra.EXTRA_SHOP_ID");
        }
    }

    /* JADX INFO: renamed from: ru.yoomoney.sdk.kassa.payments.confirmation.ConfirmationActivity$g */
    /* JADX INFO: loaded from: classes10.dex */
    public static final class C27034g extends Lambda implements Function0<TestParameters> {
        public C27034g() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            TestParameters testParameters = (TestParameters) ConfirmationActivity.this.getIntent().getParcelableExtra(CheckoutActivityKt.EXTRA_TEST_PARAMETERS);
            return testParameters == null ? new TestParameters(false, false, null, null, null, 31, null) : testParameters;
        }
    }

    @Override // androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onCreate(Bundle bundle) {
        StartScreenData sberPayConfirmationData;
        if (((String) this.f191801h.getValue()) == null || ((ColorScheme) this.f191804k.getValue()) == null) {
            super.onCreate(bundle);
            setResult(1);
            finish();
            return;
        }
        String str = (String) this.f191801h.getValue();
        TestParameters testParameters = (TestParameters) this.f191803j.getValue();
        ColorScheme colorScheme = (ColorScheme) this.f191804k.getValue();
        if (colorScheme == null) {
            throw new IllegalArgumentException("Required value was null.");
        }
        InterfaceC27313f0 interfaceC27313f0 = null;
        C27181a.m166986b(true, this, str, testParameters, new UiParameters(false, colorScheme, 1, null), null, 480);
        Intrinsics.m151744j(this, "activity");
        C27185b c27185b = C27181a.f192359c;
        if (c27185b == null) {
            Intrinsics.m151734B("confirmationSubcomponent");
            c27185b = null;
        }
        this.f191806m = (InterfaceC27313f0) c27185b.f192403a.f192429m.get();
        this.f191807n = (InterfaceC27064u) c27185b.f192404b.get();
        super.onCreate(bundle);
        if (bundle != null) {
            InterfaceC27313f0 interfaceC27313f1 = this.f191806m;
            if (interfaceC27313f1 != null) {
                interfaceC27313f0 = interfaceC27313f1;
            } else {
                Intrinsics.m151734B("reporter");
            }
            interfaceC27313f0.mo167018a("recreatedBySystem", "confirmationActivity");
            return;
        }
        PaymentMethodType paymentMethodType = (PaymentMethodType) this.f191799f.getValue();
        if (((String) this.f191800g.getValue()) == null || ((String) this.f191802i.getValue()) == null) {
            setResult(1);
            finish();
        }
        int i3 = paymentMethodType == null ? -1 : C27028a.f191808a[paymentMethodType.ordinal()];
        if (i3 == 1) {
            String str2 = (String) this.f191800g.getValue();
            if (str2 == null) {
                throw new IllegalArgumentException("Required value was null.");
            }
            String str3 = (String) this.f191802i.getValue();
            if (str3 == null) {
                throw new IllegalArgumentException("Required value was null.");
            }
            sberPayConfirmationData = new StartScreenData.SberPayConfirmationData(str2, str3);
            FragmentManager supportFragmentManager = getSupportFragmentManager();
            Intrinsics.m151743i(supportFragmentManager, "supportFragmentManager");
            if (((MainDialogFragment) supportFragmentManager.m31016m0(CheckoutActivityKt.getTAG_BOTTOM_SHEET())) != null) {
                return;
            }
        } else {
            if (i3 != 2) {
                setResult(0);
                finish();
                return;
            }
            String str4 = (String) this.f191800g.getValue();
            if (str4 == null) {
                throw new IllegalArgumentException("Required value was null.");
            }
            sberPayConfirmationData = new StartScreenData.SBPConfirmationData(str4);
            FragmentManager supportFragmentManager2 = getSupportFragmentManager();
            Intrinsics.m151743i(supportFragmentManager2, "supportFragmentManager");
            if (((MainDialogFragment) supportFragmentManager2.m31016m0(CheckoutActivityKt.getTAG_BOTTOM_SHEET())) != null) {
                return;
            }
        }
        MainDialogFragment.INSTANCE.createFragment(sberPayConfirmationData).show(getSupportFragmentManager(), CheckoutActivityKt.getTAG_BOTTOM_SHEET());
        Unit unit = Unit.f175455a;
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onDestroy() {
        Dialog dialog;
        FragmentManager supportFragmentManager = getSupportFragmentManager();
        Intrinsics.m151743i(supportFragmentManager, "supportFragmentManager");
        MainDialogFragment mainDialogFragment = (MainDialogFragment) supportFragmentManager.m31016m0(CheckoutActivityKt.getTAG_BOTTOM_SHEET());
        if (mainDialogFragment != null && (dialog = mainDialogFragment.getDialog()) != null) {
            dialog.setOnCancelListener(null);
            dialog.setOnDismissListener(null);
        }
        super.onDestroy();
    }

    /* JADX WARN: Code duplicated, block: B:15:0x0035  */
    @Override // androidx.view.ComponentActivity, android.app.Activity
    public final void onNewIntent(Intent intent) {
        boolean z2;
        Uri data;
        String path;
        Intrinsics.m151744j(intent, "intent");
        super.onNewIntent(intent);
        Uri data2 = intent.getData();
        InterfaceC27313f0 interfaceC27313f0 = null;
        if (Intrinsics.m151739e(data2 != null ? data2.getAuthority() : null, "invoicing") && (data = intent.getData()) != null && (path = data.getPath()) != null) {
            z2 = StringsKt.m158007W(path, "sberpay", false, 2, null);
        }
        Uri data3 = intent.getData();
        boolean zM151739e = Intrinsics.m151739e(data3 != null ? data3.getAuthority() : null, "sbp-invoicing");
        if (z2) {
            setResult(-1);
            InterfaceC27064u interfaceC27064u = this.f191807n;
            if (interfaceC27064u == null) {
                Intrinsics.m151734B("sberPayConfirmationInteractor");
                interfaceC27064u = null;
            }
            if (!interfaceC27064u.mo166935b()) {
                this.f191805l = false;
            }
            InterfaceC27313f0 interfaceC27313f1 = this.f191806m;
            if (interfaceC27313f1 != null) {
                interfaceC27313f0 = interfaceC27313f1;
            } else {
                Intrinsics.m151734B("reporter");
            }
            interfaceC27313f0.mo167020c("actionSberPayConfirmation", CollectionsKt.m151033e(new C27330l0()));
        } else if (zM151739e) {
            setResult(-1);
            InterfaceC27313f0 interfaceC27313f2 = this.f191806m;
            if (interfaceC27313f2 == null) {
                Intrinsics.m151734B("reporter");
                interfaceC27313f2 = null;
            }
            interfaceC27313f2.mo167020c("actionSBPConfirmation", null);
        } else {
            setResult(0);
        }
        finish();
    }

    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onResume() {
        super.onResume();
        if (((PaymentMethodType) this.f191799f.getValue()) == PaymentMethodType.SBERBANK) {
            if (this.f191805l) {
                InterfaceC27064u interfaceC27064u = this.f191807n;
                if (interfaceC27064u == null) {
                    Intrinsics.m151734B("sberPayConfirmationInteractor");
                    interfaceC27064u = null;
                }
                if (!interfaceC27064u.mo166935b()) {
                    this.f191805l = false;
                    setResult(0);
                    finish();
                    return;
                }
            }
            this.f191805l = true;
        }
    }
}
