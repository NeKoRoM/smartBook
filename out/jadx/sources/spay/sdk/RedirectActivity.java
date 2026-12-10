package spay.sdk;

import android.content.Intent;
import android.os.Bundle;
import android.os.Parcelable;
import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.FragmentManager;
import androidx.p504lifecycle.Lifecycle;
import androidx.p504lifecycle.LifecycleOwnerKt;
import androidx.p504lifecycle.ViewModelKt;
import androidx.p504lifecycle.ViewModelProvider;
import dagger.internal.Preconditions;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import okhttp3.Interceptor;
import okhttp3.logging.HttpLoggingInterceptor;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p000a.AbstractC0064f8;
import p000a.C0018b5;
import p000a.C0025c1;
import p000a.C0031c7;
import p000a.C0038d3;
import p000a.C0055f;
import p000a.C0092i6;
import p000a.C0107k1;
import p000a.C0109k3;
import p000a.C0125m;
import p000a.C0148o2;
import p000a.C0182r6;
import p000a.C0194s8;
import p000a.C0198t2;
import p000a.C0206u0;
import p000a.C0216v0;
import p000a.C0259z3;
import p000a.C0260z4;
import p000a.EnumC0095j;
import p000a.InterfaceC0035d0;
import p000a.InterfaceC0214u8;
import p000a.InterfaceC0231w5;
import ru.yoomoney.sdk.kassa.payments.R;
import sberid.sdk.auth.login.SberIDLoginManager;
import sberid.sdk.auth.model.SberIDResultModel;
import spay.sdk.api.MerchantError;
import spay.sdk.api.PaymentResult;
import spay.sdk.api.PaymentTokenResult;
import spay.sdk.domain.model.FakeBankAuthData;
import spay.sdk.domain.model.PaymentModel;
import spay.sdk.domain.model.response.PaymentToolInfo;
import spay.sdk.view.SPayButton;
import timber.log.Timber;

/* JADX INFO: loaded from: classes8.dex */
@Metadata(m150670d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0000\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u0003B\u0007¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, m150671d2 = {"Lspay/sdk/RedirectActivity;", "Landroidx/appcompat/app/AppCompatActivity;", "", "La/u8;", "<init>", "()V", "SPaySDK_release"}, m150672k = 1, m150673mv = {1, 8, 0})
@SourceDebugExtension
public final class RedirectActivity extends AppCompatActivity implements InterfaceC0214u8 {

    /* JADX INFO: renamed from: d */
    public static final /* synthetic */ int f194697d = 0;

    /* JADX INFO: renamed from: a */
    @Inject
    public C0107k1<Object> f194698a;

    /* JADX INFO: renamed from: b */
    public C0038d3 f194699b;

    /* JADX INFO: renamed from: c */
    @NotNull
    public final SberIDLoginManager f194700c = new SberIDLoginManager(null, 1, 0 == true ? 1 : 0);

    @Override // p000a.InterfaceC0214u8
    /* JADX INFO: renamed from: a */
    public final void mo140a() {
        C0038d3 c0038d3 = this.f194699b;
        if (c0038d3 == null) {
            Intrinsics.m151734B("viewModel");
            c0038d3 = null;
        }
        C0031c7 c0031c7 = c0038d3.f280x;
        if (c0031c7 != null) {
            c0031c7.invoke();
        }
    }

    /* JADX INFO: renamed from: a */
    public final void m167458a(AbstractC0064f8 abstractC0064f8) {
        C0109k3 c0109k3;
        FragmentManager supportFragmentManager;
        String str;
        if (abstractC0064f8 instanceof AbstractC0064f8.c) {
            c0109k3 = new C0109k3();
            supportFragmentManager = getSupportFragmentManager();
            Intrinsics.m151743i(supportFragmentManager, "supportFragmentManager");
            str = "SUCCESS_BOTTOM_SHEET_DIALOG_FRAGMENT";
        } else if (abstractC0064f8 instanceof AbstractC0064f8.a) {
            c0109k3 = new C0109k3();
            supportFragmentManager = getSupportFragmentManager();
            Intrinsics.m151743i(supportFragmentManager, "supportFragmentManager");
            str = "FAILURE_BOTTOM_SHEET_DIALOG_FRAGMENT";
        } else {
            if (!(abstractC0064f8 instanceof AbstractC0064f8.b)) {
                return;
            }
            c0109k3 = new C0109k3();
            supportFragmentManager = getSupportFragmentManager();
            Intrinsics.m151743i(supportFragmentManager, "supportFragmentManager");
            str = "PROCESSING_BOTTOM_SHEET_DIALOG_FRAGMENT";
        }
        C0148o2.m127a(c0109k3, supportFragmentManager, str);
    }

    /* JADX INFO: renamed from: a */
    public final void m167459a(@Nullable PaymentToolInfo paymentToolInfo, boolean z2) {
        C0038d3 c0038d3 = this.f194699b;
        if (c0038d3 == null) {
            Intrinsics.m151734B("viewModel");
            c0038d3 = null;
        }
        c0038d3.getClass();
        if (paymentToolInfo != null) {
            BuildersKt__Builders_commonKt.m158294d(ViewModelKt.m31475a(c0038d3), null, null, new C0018b5(c0038d3, paymentToolInfo, z2, null), 3, null);
        }
    }

    /* JADX INFO: renamed from: b */
    public final void m167460b() {
        C0038d3 c0038d3 = this.f194699b;
        if (c0038d3 == null) {
            Intrinsics.m151734B("viewModel");
            c0038d3 = null;
        }
        c0038d3.getClass();
        Function1<PaymentResult, Unit> paymentCallback$SPaySDK_release = SPayButton.INSTANCE.getPaymentCallback$SPaySDK_release();
        if (paymentCallback$SPaySDK_release != null) {
            paymentCallback$SPaySDK_release.invoke(new PaymentResult.Error(MerchantError.SdkClosedByUser.INSTANCE));
        }
    }

    @Override // androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onCreate(@Nullable Bundle bundle) {
        InterfaceC0035d0 paymentSubComponent$SPaySDK_release = SPayButton.INSTANCE.getPaymentSubComponent$SPaySDK_release();
        if (paymentSubComponent$SPaySDK_release != null) {
            C0206u0 c0206u0 = (C0206u0) paymentSubComponent$SPaySDK_release;
            this.f194698a = (C0107k1) c0206u0.f1101w.get();
            C0025c1 c0025c1 = c0206u0.f1080b;
            C0260z4 c0260z4 = c0025c1.f124a;
            InterfaceC0231w5 interfaceC0231w5 = (InterfaceC0231w5) c0025c1.f130g.get();
            C0260z4 c0260z5 = c0025c1.f124a;
            C0216v0 c0216v0 = c0025c1.f125b;
            c0025c1.f126c.getClass();
            C0125m dynatraceUtil = (C0125m) Preconditions.m143820e(new C0125m());
            c0216v0.getClass();
            Intrinsics.m151744j(dynatraceUtil, "dynatraceUtil");
            Interceptor interceptor = (Interceptor) Preconditions.m143820e(c0260z5.m164a((C0055f) Preconditions.m143820e(new C0055f(dynatraceUtil))));
            c0025c1.f124a.getClass();
            HttpLoggingInterceptor httpLoggingInterceptor = (HttpLoggingInterceptor) Preconditions.m143820e(new HttpLoggingInterceptor(new C0194s8()).setLevel(HttpLoggingInterceptor.Level.BODY));
            c0260z4.getClass();
        }
        C0107k1<Object> c0107k1 = this.f194698a;
        C0038d3 c0038d3 = null;
        if (c0107k1 == null) {
            Intrinsics.m151734B("viewModelFactory");
            c0107k1 = null;
        }
        this.f194699b = (C0038d3) new ViewModelProvider(this, c0107k1).get(C0038d3.class);
        super.onCreate(bundle);
        C0038d3 c0038d4 = this.f194699b;
        if (c0038d4 == null) {
            Intrinsics.m151734B("viewModel");
        } else {
            c0038d3 = c0038d4;
        }
        BuildersKt__Builders_commonKt.m158294d(LifecycleOwnerKt.m31350a(this), null, null, new C0198t2(this, Lifecycle.State.STARTED, c0038d3.f278v, null, this), 3, null);
    }

    @Override // androidx.view.ComponentActivity, android.app.Activity
    public final void onNewIntent(@NotNull Intent intent) {
        SberIDResultModel sberIDResultModelM167334d;
        String authCode;
        CoroutineScope coroutineScopeM31475a;
        C0259z3 c0259z3;
        AbstractC0064f8 aVar;
        Intrinsics.m151744j(intent, "intent");
        super.onNewIntent(intent);
        Parcelable parcelableExtra = intent.getParcelableExtra(SPayButton.PAYMENT_RESULT);
        PaymentResult paymentResult = parcelableExtra instanceof PaymentResult ? (PaymentResult) parcelableExtra : null;
        if (paymentResult != null) {
            Intrinsics.m151744j(paymentResult, "<this>");
            if (paymentResult instanceof PaymentResult.Error) {
                aVar = new AbstractC0064f8.a(null);
            } else if (paymentResult instanceof PaymentResult.Processing) {
                aVar = AbstractC0064f8.b.f409a;
            } else {
                if (!(paymentResult instanceof PaymentResult.Success)) {
                    throw new NoWhenBranchMatchedException();
                }
                aVar = AbstractC0064f8.c.f410a;
            }
            m167458a(aVar);
        }
        if (paymentResult != null) {
            return;
        }
        Parcelable parcelableExtra2 = intent.getParcelableExtra(SPayButton.PAYMENT_DATA);
        PaymentModel paymentData = parcelableExtra2 instanceof PaymentModel ? (PaymentModel) parcelableExtra2 : null;
        if (paymentData != null) {
            C0038d3 c0038d3 = this.f194699b;
            if (c0038d3 == null) {
                Intrinsics.m151734B("viewModel");
                c0038d3 = null;
            }
            c0038d3.getClass();
            Intrinsics.m151744j(paymentData, "paymentData");
            BuildersKt__Builders_commonKt.m158294d(ViewModelKt.m31475a(c0038d3), Dispatchers.m158454b(), null, new C0182r6(c0038d3, paymentData, null), 2, null);
            return;
        }
        C0038d3 c0038d4 = this.f194699b;
        if (c0038d4 == null) {
            Intrinsics.m151734B("viewModel");
            c0038d4 = null;
        }
        c0038d4.getClass();
        C0038d3.f259y = false;
        int i3 = C0092i6.f507a;
        if (i3 == 6) {
            Parcelable parcelableExtra3 = intent.getParcelableExtra("FAKE_BANK_AUTH_INTENT_KEY");
            FakeBankAuthData fakeBankAuthData = parcelableExtra3 instanceof FakeBankAuthData ? (FakeBankAuthData) parcelableExtra3 : null;
            sberIDResultModelM167334d = fakeBankAuthData != null ? new SberIDResultModel(Boolean.TRUE, fakeBankAuthData.getState(), fakeBankAuthData.getNonce(), fakeBankAuthData.getAuthCode(), null, null, 48, null) : new SberIDResultModel(Boolean.FALSE, null, null, null, null, null, 62, null);
        } else if (i3 != 7 && (i3 == 5 || i3 == 4)) {
            SberIDResultModel sberIDResultModelM167334d2 = this.f194700c.m167334d(intent);
            sberIDResultModelM167334d = new SberIDResultModel(Boolean.TRUE, sberIDResultModelM167334d2.getState(), sberIDResultModelM167334d2.getNonce(), sberIDResultModelM167334d2.getAuthCode(), null, null, 48, null);
        } else {
            sberIDResultModelM167334d = this.f194700c.m167334d(intent);
        }
        Timber.INSTANCE.mo168040g("RESPONSE FROM BANK APP : " + sberIDResultModelM167334d, new Object[0]);
        if (Intrinsics.m151739e(sberIDResultModelM167334d.getIsSuccess(), Boolean.TRUE)) {
            C0038d3 c0038d5 = this.f194699b;
            if (c0038d5 == null) {
                Intrinsics.m151734B("viewModel");
                c0038d5 = null;
            }
            EnumC0095j message = EnumC0095j.f536l;
            c0038d5.getClass();
            Intrinsics.m151744j(message, "message");
            c0038d5.f275s.getClass();
            C0125m.m115a(message, null);
            C0038d3 c0038d6 = this.f194699b;
            if (c0038d6 == null) {
                Intrinsics.m151734B("viewModel");
                c0038d6 = null;
            }
            String state = sberIDResultModelM167334d.getState();
            Intrinsics.m151744j("-1", "default");
            if (state == null) {
                state = "-1";
            }
            String authCode2 = sberIDResultModelM167334d.getAuthCode();
            Intrinsics.m151744j("-1", "default");
            authCode = authCode2 != null ? authCode2 : "-1";
            c0038d6.getClass();
            Intrinsics.m151744j(state, "state");
            Intrinsics.m151744j(authCode, "authCode");
            coroutineScopeM31475a = ViewModelKt.m31475a(c0038d6);
            c0259z3 = new C0259z3(c0038d6, authCode, state, null);
        } else {
            int i4 = C0092i6.f507a;
            if (i4 != 5 && i4 != 4) {
                C0038d3 c0038d7 = this.f194699b;
                if (c0038d7 == null) {
                    Intrinsics.m151734B("viewModel");
                    c0038d7 = null;
                }
                EnumC0095j message2 = EnumC0095j.f537m;
                c0038d7.getClass();
                Intrinsics.m151744j(message2, "message");
                c0038d7.f275s.getClass();
                C0125m.m115a(message2, null);
                Function1<PaymentTokenResult, Unit> paymentTokenCallback$SPaySDK_release = SPayButton.INSTANCE.getPaymentTokenCallback$SPaySDK_release();
                if (paymentTokenCallback$SPaySDK_release != null) {
                    String string = getString(R.string.f191514i);
                    Intrinsics.m151743i(string, "getString(R.string.spay_bank_auth_error)");
                    paymentTokenCallback$SPaySDK_release.invoke(new PaymentTokenResult.Error(new MerchantError.UnexpectedError(string)));
                }
                C0109k3 c0109k3 = new C0109k3();
                FragmentManager supportFragmentManager = getSupportFragmentManager();
                Intrinsics.m151743i(supportFragmentManager, "supportFragmentManager");
                C0148o2.m127a(c0109k3, supportFragmentManager, "FAILURE_BOTTOM_SHEET_DIALOG_FRAGMENT");
                return;
            }
            C0038d3 c0038d8 = this.f194699b;
            if (c0038d8 == null) {
                Intrinsics.m151734B("viewModel");
                c0038d8 = null;
            }
            EnumC0095j message3 = EnumC0095j.f536l;
            c0038d8.getClass();
            Intrinsics.m151744j(message3, "message");
            c0038d8.f275s.getClass();
            C0125m.m115a(message3, null);
            C0038d3 c0038d9 = this.f194699b;
            if (c0038d9 == null) {
                Intrinsics.m151734B("viewModel");
                c0038d9 = null;
            }
            String state2 = sberIDResultModelM167334d.getState();
            Intrinsics.m151744j("-1", "default");
            if (state2 == null) {
                state2 = "-1";
            }
            String authCode3 = sberIDResultModelM167334d.getAuthCode();
            Intrinsics.m151744j("-1", "default");
            authCode = authCode3 != null ? authCode3 : "-1";
            c0038d9.getClass();
            Intrinsics.m151744j(state2, "state");
            Intrinsics.m151744j(authCode, "authCode");
            coroutineScopeM31475a = ViewModelKt.m31475a(c0038d9);
            c0259z3 = new C0259z3(c0038d9, authCode, state2, null);
        }
        BuildersKt__Builders_commonKt.m158294d(coroutineScopeM31475a, null, null, c0259z3, 3, null);
    }

    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onResume() {
        super.onResume();
        C0038d3 c0038d3 = this.f194699b;
        C0038d3 c0038d4 = null;
        if (c0038d3 == null) {
            Intrinsics.m151734B("viewModel");
            c0038d3 = null;
        }
        c0038d3.getClass();
        if (C0038d3.f259y) {
            C0038d3 c0038d5 = this.f194699b;
            if (c0038d5 == null) {
                Intrinsics.m151734B("viewModel");
            } else {
                c0038d4 = c0038d5;
            }
            c0038d4.getClass();
            C0038d3.f259y = false;
            finish();
        }
    }
}
