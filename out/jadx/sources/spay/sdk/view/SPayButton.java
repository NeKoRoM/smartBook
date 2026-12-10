package spay.sdk.view;

import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.content.res.Resources;
import android.net.Uri;
import android.util.AttributeSet;
import android.view.View;
import android.widget.FrameLayout;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.cardview.widget.CardView;
import androidx.core.content.ContextCompat;
import com.json.mediationsdk.IronSourceSegment;
import dagger.internal.Preconditions;
import java.util.ArrayList;
import java.util.List;
import javax.inject.Inject;
import kotlin.Deprecated;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p000a.C0015b2;
import p000a.C0025c1;
import p000a.C0063f7;
import p000a.C0070g4;
import p000a.C0073g7;
import p000a.C0078h2;
import p000a.C0092i6;
import p000a.C0112k6;
import p000a.C0125m;
import p000a.C0170q4;
import p000a.C0183r7;
import p000a.C0206u0;
import p000a.C0256z0;
import p000a.EnumC0095j;
import p000a.InterfaceC0035d0;
import p000a.InterfaceC0087i1;
import p000a.InterfaceC0192s6;
import ru.yoomoney.sdk.kassa.payments.R;
import spay.sdk.C27904a;
import spay.sdk.RedirectActivity;
import spay.sdk.SPaySdkApp;
import spay.sdk.api.MerchantError;
import spay.sdk.api.PaymentResult;
import spay.sdk.api.PaymentTokenResult;
import spay.sdk.domain.model.PaymentModel;
import spay.sdk.utils.permissions.PermissionsActivity;
import timber.log.Timber;

/* JADX INFO: loaded from: classes10.dex */
@Metadata(m150670d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u0000 82\u00020\u0001:\u00018B\u0019\u0012\u0006\u00103\u001a\u000202\u0012\b\u00105\u001a\u0004\u0018\u000104¢\u0006\u0004\b6\u00107J\u0006\u0010\u0003\u001a\u00020\u0002J\u0099\u0001\u0010\u0016\u001a\u00020\u00142\u0006\u0010\u0005\u001a\u00020\u00042\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00042\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\t\u001a\u00020\u00042\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u000b\u001a\u00020\u00042\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u00042\u0006\u0010\r\u001a\u00020\u00022\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u00072\u0006\u0010\u0010\u001a\u00020\u00042\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u00042\u0012\u0010\u0015\u001a\u000e\u0012\u0004\u0012\u00020\u0013\u0012\u0004\u0012\u00020\u00140\u0012¢\u0006\u0004\b\u0016\u0010\u0017J>\u0010\u001b\u001a\u00020\u00142\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0018\u001a\u00020\u00042\u0006\u0010\u0019\u001a\u00020\u00042\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00042\u0012\u0010\u0015\u001a\u000e\u0012\u0004\u0012\u00020\u001a\u0012\u0004\u0012\u00020\u00140\u0012JL\u0010\u001e\u001a\u00020\u00142\u0006\u0010\u001c\u001a\u00020\u00042\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u001d\u001a\u00020\u00042\u0006\u0010\u0010\u001a\u00020\u00042\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u00042\u0012\u0010\u0015\u001a\u000e\u0012\u0004\u0012\u00020\u001a\u0012\u0004\u0012\u00020\u00140\u0012H\u0007JJ\u0010\u001f\u001a\u00020\u00142\u0006\u0010\u0005\u001a\u00020\u00042\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0018\u001a\u00020\u00042\u0006\u0010\u0010\u001a\u00020\u00042\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u00042\u0012\u0010\u0015\u001a\u000e\u0012\u0004\u0012\u00020\u001a\u0012\u0004\u0012\u00020\u00140\u0012J\u000e\u0010!\u001a\u00020\u00142\u0006\u0010 \u001a\u00020\u001aJ\u000e\u0010#\u001a\u00020\u00142\u0006\u0010\"\u001a\u00020\u0007R\"\u0010%\u001a\u00020$8\u0000@\u0000X\u0081.¢\u0006\u0012\n\u0004\b%\u0010&\u001a\u0004\b'\u0010(\"\u0004\b)\u0010*R\"\u0010,\u001a\u00020+8\u0000@\u0000X\u0081.¢\u0006\u0012\n\u0004\b,\u0010-\u001a\u0004\b.\u0010/\"\u0004\b0\u00101¨\u00069"}, m150671d2 = {"Lspay/sdk/view/SPayButton;", "Landroid/widget/FrameLayout;", "", "isReadyForSPaySdk", "", "apiKey", "merchantLogin", "", "amount", "currency", "mobilePhone", "orderNumber", "orderDescription", "recurrentEnabled", "recurrentExpiry", "recurrentFrequency", "appPackage", "language", "Lkotlin/Function1;", "Lspay/sdk/api/PaymentTokenResult;", "", "callback", "getPaymentToken", "(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZLjava/lang/String;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;Lkotlin/jvm/functions/Function1;)V", "bankInvoiceId", "paymentToken", "Lspay/sdk/api/PaymentResult;", IronSourceSegment.PAYING, "authorization", "orderId", "payWithOrderId", "payWithBankInvoiceId", "paymentResult", "completePayment", "dpRadius", "setCornerRadius", "La/i1;", "sPayDataContract", "La/i1;", "getSPayDataContract$SPaySDK_release", "()La/i1;", "setSPayDataContract$SPaySDK_release", "(La/i1;)V", "La/k6;", "clearSdkUtil", "La/k6;", "getClearSdkUtil$SPaySDK_release", "()La/k6;", "setClearSdkUtil$SPaySDK_release", "(La/k6;)V", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attributeSet", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "Companion", "SPaySDK_release"}, m150672k = 1, m150673mv = {1, 8, 0})
@SourceDebugExtension
public final class SPayButton extends FrameLayout {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    @NotNull
    public static final String PAYMENT_DATA = "payment_data";

    @NotNull
    public static final String PAYMENT_RESULT = "payment_result";

    @NotNull
    public static final String SDK_REDIRECT_URI = "spaysdk://payment";

    /* JADX INFO: renamed from: d */
    @Nullable
    public static Function1<? super PaymentTokenResult, Unit> f194739d;

    /* JADX INFO: renamed from: e */
    @Nullable
    public static Function1<? super PaymentResult, Unit> f194740e;

    /* JADX INFO: renamed from: f */
    @Nullable
    public static InterfaceC0035d0 f194741f;

    /* JADX INFO: renamed from: a */
    @NotNull
    public final View f194742a;

    /* JADX INFO: renamed from: b */
    @Nullable
    public final C0073g7 f194743b;

    /* JADX INFO: renamed from: c */
    @Nullable
    public final C0125m f194744c;

    @Inject
    public C0112k6 clearSdkUtil;

    @Inject
    public InterfaceC0087i1 sPayDataContract;

    /* JADX INFO: loaded from: classes4.dex */
    @Metadata(m150670d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\u0010!\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b\u0007\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b)\u0010\u000eJ \u0010\b\u001a\u0014\u0012\u0004\u0012\u00020\u0005\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00070\u00060\u00042\u0006\u0010\u0003\u001a\u00020\u0002J\"\u0010\f\u001a\u00020\n2\u0006\u0010\u0003\u001a\u00020\u00022\u0012\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\n0\tJ\u000f\u0010\u000f\u001a\u00020\nH\u0000¢\u0006\u0004\b\r\u0010\u000eR0\u0010\u0011\u001a\u0010\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00020\n\u0018\u00010\t8\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014\"\u0004\b\u0015\u0010\u0016R0\u0010\u0018\u001a\u0010\u0012\u0004\u0012\u00020\u0017\u0012\u0004\u0012\u00020\n\u0018\u00010\t8\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b\u0018\u0010\u0012\u001a\u0004\b\u0019\u0010\u0014\"\u0004\b\u001a\u0010\u0016R(\u0010\u001d\u001a\u0004\u0018\u00010\u001b2\b\u0010\u001c\u001a\u0004\u0018\u00010\u001b8\u0000@BX\u0080\u000e¢\u0006\f\n\u0004\b\u001d\u0010\u001e\u001a\u0004\b\u001f\u0010 R\u0014\u0010!\u001a\u00020\u00078\u0002X\u0082T¢\u0006\u0006\n\u0004\b!\u0010\"R\u0014\u0010$\u001a\u00020#8\u0002X\u0082T¢\u0006\u0006\n\u0004\b$\u0010%R\u0014\u0010&\u001a\u00020\u00078\u0000X\u0080T¢\u0006\u0006\n\u0004\b&\u0010\"R\u0014\u0010'\u001a\u00020\u00078\u0000X\u0080T¢\u0006\u0006\n\u0004\b'\u0010\"R\u0014\u0010(\u001a\u00020\u00078\u0000X\u0080T¢\u0006\u0006\n\u0004\b(\u0010\"¨\u0006*"}, m150671d2 = {"Lspay/sdk/view/SPayButton$Companion;", "", "Landroid/content/Context;", "context", "Lkotlin/Pair;", "", "", "", "checkPermissions", "Lkotlin/Function1;", "", "permissionsResult", "requestPermissions", "clearSubComponent$SPaySDK_release", "()V", "clearSubComponent", "Lspay/sdk/api/PaymentTokenResult;", "paymentTokenCallback", "Lkotlin/jvm/functions/Function1;", "getPaymentTokenCallback$SPaySDK_release", "()Lkotlin/jvm/functions/Function1;", "setPaymentTokenCallback$SPaySDK_release", "(Lkotlin/jvm/functions/Function1;)V", "Lspay/sdk/api/PaymentResult;", "paymentCallback", "getPaymentCallback$SPaySDK_release", "setPaymentCallback$SPaySDK_release", "La/d0;", "<set-?>", "paymentSubComponent", "La/d0;", "getPaymentSubComponent$SPaySDK_release", "()La/d0;", "IS_READY_FOR_SPAYSDK", "Ljava/lang/String;", "", "ORDER_ID_LENGTH", "I", "PAYMENT_DATA", "PAYMENT_RESULT", "SDK_REDIRECT_URI", "<init>", "SPaySDK_release"}, m150672k = 1, m150673mv = {1, 8, 0})
    public static final class Companion {

        /* JADX INFO: renamed from: spay.sdk.view.SPayButton$Companion$a */
        /* JADX INFO: loaded from: classes3.dex */
        public static final class C27905a extends Lambda implements Function1<String, Unit> {

            /* JADX INFO: renamed from: a */
            public final /* synthetic */ Function1<String, Unit> f194745a;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            public C27905a(Function1<? super String, Unit> function1) {
                super(1);
                this.f194745a = function1;
            }

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                String it = (String) obj;
                Intrinsics.m151744j(it, "it");
                this.f194745a.invoke(it);
                return Unit.f175455a;
            }
        }

        public Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final Pair<Boolean, List<String>> checkPermissions(@NotNull Context context) {
            Intrinsics.m151744j(context, "context");
            List<String> listQ = CollectionsKt.m151045q("android.permission.ACCESS_FINE_LOCATION", "android.permission.ACCESS_COARSE_LOCATION");
            ArrayList arrayList = new ArrayList();
            for (String str : listQ) {
                if (ContextCompat.checkSelfPermission(context, str) == -1) {
                    arrayList.add(str);
                }
            }
            return new Pair<>(Boolean.valueOf(arrayList.isEmpty()), arrayList);
        }

        public final void clearSubComponent$SPaySDK_release() {
            SPayButton.f194741f = null;
        }

        @Nullable
        public final Function1<PaymentResult, Unit> getPaymentCallback$SPaySDK_release() {
            return SPayButton.f194740e;
        }

        @Nullable
        public final InterfaceC0035d0 getPaymentSubComponent$SPaySDK_release() {
            return SPayButton.f194741f;
        }

        @Nullable
        public final Function1<PaymentTokenResult, Unit> getPaymentTokenCallback$SPaySDK_release() {
            return SPayButton.f194739d;
        }

        public final void requestPermissions(@NotNull Context context, @NotNull Function1<? super String, Unit> permissionsResult) {
            Intrinsics.m151744j(context, "context");
            Intrinsics.m151744j(permissionsResult, "permissionsResult");
            if (((Boolean) checkPermissions(context).m150681e()).booleanValue()) {
                permissionsResult.invoke("action_permissions_granted");
                return;
            }
            context.startActivity(new Intent(context, (Class<?>) PermissionsActivity.class));
            IntentFilter intentFilter = new IntentFilter();
            intentFilter.addAction("action_permissions_granted");
            intentFilter.addAction("action_permissions_denied");
            context.registerReceiver(new C0015b2(new C27905a(permissionsResult)), intentFilter);
        }

        public final void setPaymentCallback$SPaySDK_release(@Nullable Function1<? super PaymentResult, Unit> function1) {
            SPayButton.f194740e = function1;
        }

        public final void setPaymentTokenCallback$SPaySDK_release(@Nullable Function1<? super PaymentTokenResult, Unit> function1) {
            SPayButton.f194739d = function1;
        }
    }

    /* JADX INFO: renamed from: spay.sdk.view.SPayButton$a */
    /* JADX INFO: loaded from: classes7.dex */
    public static final class C27906a extends Lambda implements Function1<String, Unit> {
        public C27906a() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Object obj) {
            String it = (String) obj;
            Intrinsics.m151744j(it, "it");
            SPayButton.this.getContext().startActivity(new Intent("android.intent.action.VIEW", Uri.parse(SPayButton.SDK_REDIRECT_URI), SPayButton.this.getContext(), RedirectActivity.class));
            return Unit.f175455a;
        }
    }

    /* JADX INFO: renamed from: spay.sdk.view.SPayButton$b */
    /* JADX INFO: loaded from: classes8.dex */
    public static final class C27907b extends Lambda implements Function1<PaymentTokenResult, Unit> {

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ C0070g4 f194748b;

        /* JADX INFO: renamed from: c */
        public final /* synthetic */ Function1<PaymentResult, Unit> f194749c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public C27907b(C0070g4 c0070g4, Function1<? super PaymentResult, Unit> function1) {
            super(1);
            this.f194748b = c0070g4;
            this.f194749c = function1;
        }

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Object obj) {
            Function1<PaymentResult, Unit> paymentCallback$SPaySDK_release;
            PaymentTokenResult paymentTokenResult = (PaymentTokenResult) obj;
            Intrinsics.m151744j(paymentTokenResult, "paymentTokenResult");
            if (paymentTokenResult instanceof PaymentTokenResult.Success) {
                SPayButton sPayButton = SPayButton.this;
                C0070g4 c0070g4 = this.f194748b;
                sPayButton.pay(c0070g4.f437b, c0070g4.f439d, ((PaymentTokenResult.Success) paymentTokenResult).getPaymentToken(), this.f194748b.f438c, new C27908a(this.f194749c));
            } else if ((paymentTokenResult instanceof PaymentTokenResult.Error) && (paymentCallback$SPaySDK_release = SPayButton.INSTANCE.getPaymentCallback$SPaySDK_release()) != null) {
                paymentCallback$SPaySDK_release.invoke(new PaymentResult.Error(((PaymentTokenResult.Error) paymentTokenResult).getMerchantError()));
            }
            return Unit.f175455a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SPayButton(@NotNull Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
        Intrinsics.m151744j(context, "context");
        SPaySdkApp.Companion companion = SPaySdkApp.INSTANCE;
        InterfaceC0192s6 sdkComponent$SPaySDK_release = companion.getInstance().getSdkComponent();
        this.f194743b = sdkComponent$SPaySDK_release != null ? ((C0025c1) sdkComponent$SPaySDK_release).m21a() : null;
        InterfaceC0192s6 sdkComponent$SPaySDK_release2 = companion.getInstance().getSdkComponent();
        this.f194744c = sdkComponent$SPaySDK_release2 != null ? ((C0025c1) sdkComponent$SPaySDK_release2).m23c() : null;
        View viewInflate = View.inflate(context, R.layout.f191431m, this);
        Intrinsics.m151743i(viewInflate, "inflate(context, R.layout.spay_button, this)");
        this.f194742a = viewInflate;
        m167480b();
    }

    /* JADX INFO: renamed from: a */
    public static final void m167478a(SPayButton this$0, View view) {
        Intrinsics.m151744j(this$0, "this$0");
        this$0.performClick();
    }

    public static /* synthetic */ void pay$default(SPayButton sPayButton, String str, String str2, String str3, String str4, Function1 function1, int i3, Object obj) {
        if ((i3 & 8) != 0) {
            str4 = null;
        }
        sPayButton.pay(str, str2, str3, str4, function1);
    }

    /* JADX INFO: renamed from: a */
    public final synchronized void m167479a() {
        InterfaceC0192s6 sdkComponent$SPaySDK_release;
        try {
            if (f194741f == null && (sdkComponent$SPaySDK_release = SPaySdkApp.INSTANCE.getInstance().getSdkComponent()) != null) {
                f194741f = new C0206u0(((C0025c1) sdkComponent$SPaySDK_release).f128e, new C0183r7(), new C0063f7(), new C0078h2());
            }
            InterfaceC0035d0 interfaceC0035d0 = f194741f;
            if (interfaceC0035d0 != null) {
                C0206u0 c0206u0 = (C0206u0) interfaceC0035d0;
                this.sPayDataContract = (InterfaceC0087i1) c0206u0.f1080b.f135l.get();
                C0183r7 c0183r7 = c0206u0.f1079a;
                InterfaceC0087i1 dataContract = (InterfaceC0087i1) c0206u0.f1080b.f135l.get();
                c0183r7.getClass();
                Intrinsics.m151744j(dataContract, "dataContract");
                this.clearSdkUtil = (C0112k6) Preconditions.m143820e(new C0112k6(dataContract));
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    /* JADX INFO: renamed from: b */
    public final void m167480b() {
        C27904a.b bVarM167462b;
        CardView cardView = (CardView) this.f194742a.findViewById(R.id.f191291T1);
        AppCompatImageView acivBankLogoClear = (AppCompatImageView) this.f194742a.findViewById(R.id.f191233A0);
        C27904a config$SPaySDK_release = SPaySdkApp.INSTANCE.getInstance().getConfig();
        String strM167468a = (config$SPaySDK_release == null || (bVarM167462b = config$SPaySDK_release.m167462b()) == null) ? null : bVarM167462b.m167468a();
        C0073g7 c0073g7 = this.f194743b;
        if (c0073g7 != null) {
            Intrinsics.m151743i(acivBankLogoClear, "acivBankLogoClear");
            C0073g7.m57a(c0073g7, strM167468a, acivBankLogoClear);
        }
        cardView.setOnClickListener(new View.OnClickListener() { // from class: spay.sdk.view.d
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                SPayButton.m167478a(this.f194755b, view);
            }
        });
    }

    public final void completePayment(@NotNull PaymentResult paymentResult) {
        Intrinsics.m151744j(paymentResult, "paymentResult");
        m167479a();
        getContext().startActivity(new Intent(getContext(), (Class<?>) RedirectActivity.class).putExtra(PAYMENT_RESULT, paymentResult));
    }

    @NotNull
    public final C0112k6 getClearSdkUtil$SPaySDK_release() {
        C0112k6 c0112k6 = this.clearSdkUtil;
        if (c0112k6 != null) {
            return c0112k6;
        }
        Intrinsics.m151734B("clearSdkUtil");
        return null;
    }

    public final void getPaymentToken(@NotNull String apiKey, @Nullable String merchantLogin, int amount, @NotNull String currency, @Nullable String mobilePhone, @NotNull String orderNumber, @Nullable String orderDescription, boolean recurrentEnabled, @Nullable String recurrentExpiry, @Nullable Integer recurrentFrequency, @NotNull String appPackage, @Nullable String language, @NotNull Function1<? super PaymentTokenResult, Unit> callback) {
        Intrinsics.m151744j(apiKey, "apiKey");
        Intrinsics.m151744j(currency, "currency");
        Intrinsics.m151744j(orderNumber, "orderNumber");
        Intrinsics.m151744j(appPackage, "appPackage");
        Intrinsics.m151744j(callback, "callback");
        m167479a();
        f194739d = callback;
        if (recurrentEnabled && (recurrentExpiry == null || recurrentFrequency == null)) {
            if (callback != null) {
                String string = getContext().getResources().getString(R.string.f191534s);
                Intrinsics.m151743i(string, "context.resources.getStr…rrent_enabled_error_text)");
                callback.invoke(new PaymentTokenResult.Error(new MerchantError.RequiredDataNotSent(string)));
                return;
            }
            return;
        }
        C0170q4 c0170q4 = new C0170q4(apiKey, merchantLogin, new C0170q4.b(amount, currency, mobilePhone, orderNumber, orderDescription, new C0170q4.b.C28210b(recurrentEnabled, recurrentExpiry, recurrentFrequency)), language, appPackage);
        if (this.f194744c != null) {
            C0125m.m115a(EnumC0095j.f520D, c0170q4);
        }
        getSPayDataContract$SPaySDK_release().mo88g(c0170q4);
        Companion companion = INSTANCE;
        Context context = getContext();
        Intrinsics.m151743i(context, "context");
        companion.requestPermissions(context, new C27906a());
    }

    @NotNull
    public final InterfaceC0087i1 getSPayDataContract$SPaySDK_release() {
        InterfaceC0087i1 interfaceC0087i1 = this.sPayDataContract;
        if (interfaceC0087i1 != null) {
            return interfaceC0087i1;
        }
        Intrinsics.m151734B("sPayDataContract");
        return null;
    }

    public final boolean isReadyForSPaySdk() {
        C27904a.d dVarM167464d;
        SPaySdkApp.Companion companion = SPaySdkApp.INSTANCE;
        if (companion.getInstance().getConfig() == null) {
            if (this.f194744c != null) {
                C0125m.m115a(EnumC0095j.f519C, String.valueOf(false));
            }
            return false;
        }
        C27904a config$SPaySDK_release = companion.getInstance().getConfig();
        if (new Intent("android.intent.action.VIEW", Uri.parse((config$SPaySDK_release == null || (dVarM167464d = config$SPaySDK_release.m167464d()) == null) ? null : dVarM167464d.m167472a())).resolveActivity(getContext().getPackageManager()) != null || C0092i6.f507a == 6) {
            Timber.INSTANCE.mo168040g("IS_READY_FOR_SPAYSDK : true", new Object[0]);
            if (this.f194744c != null) {
                C0125m.m115a(EnumC0095j.f528c, null);
            }
            return true;
        }
        Timber.INSTANCE.mo168040g("IS_READY_FOR_SPAYSDK : false", new Object[0]);
        if (this.f194744c == null) {
            return false;
        }
        C0125m.m115a(EnumC0095j.f529d, null);
        return false;
    }

    public final void pay(@NotNull String apiKey, @NotNull String bankInvoiceId, @NotNull String paymentToken, @Nullable String merchantLogin, @NotNull Function1<? super PaymentResult, Unit> callback) {
        Intrinsics.m151744j(apiKey, "apiKey");
        Intrinsics.m151744j(bankInvoiceId, "bankInvoiceId");
        Intrinsics.m151744j(paymentToken, "paymentToken");
        Intrinsics.m151744j(callback, "callback");
        m167479a();
        C0070g4 c0070g4Mo71a = getSPayDataContract$SPaySDK_release().mo71a();
        if (c0070g4Mo71a != null) {
            if (!Intrinsics.m151739e(apiKey, c0070g4Mo71a.f437b) || !Intrinsics.m151739e(bankInvoiceId, c0070g4Mo71a.f439d) || !Intrinsics.m151739e(merchantLogin, c0070g4Mo71a.f438c)) {
                InterfaceC0087i1 sPayDataContract$SPaySDK_release = getSPayDataContract$SPaySDK_release();
                InterfaceC0087i1.a aVar = InterfaceC0087i1.a.ALL;
                sPayDataContract$SPaySDK_release.mo73a(aVar);
                getClearSdkUtil$SPaySDK_release().f641a.mo73a(aVar);
                INSTANCE.clearSubComponent$SPaySDK_release();
            }
            m167479a();
        }
        if (bankInvoiceId.length() != 32) {
            callback.invoke(new PaymentResult.Error(new MerchantError.RequiredDataNotSent("Длина bankInvoiceId должна быть 32 символа")));
            return;
        }
        f194740e = callback;
        PaymentModel paymentModel = new PaymentModel(apiKey, bankInvoiceId, paymentToken, merchantLogin);
        if (this.f194744c != null) {
            C0125m.m115a(EnumC0095j.f521E, paymentModel);
        }
        getContext().startActivity(new Intent(getContext(), (Class<?>) RedirectActivity.class).putExtra(PAYMENT_DATA, paymentModel));
    }

    public final void payWithBankInvoiceId(@NotNull String apiKey, @Nullable String merchantLogin, @NotNull String bankInvoiceId, @NotNull String appPackage, @Nullable String language, @NotNull Function1<? super PaymentResult, Unit> callback) {
        Intrinsics.m151744j(apiKey, "apiKey");
        Intrinsics.m151744j(bankInvoiceId, "bankInvoiceId");
        Intrinsics.m151744j(appPackage, "appPackage");
        Intrinsics.m151744j(callback, "callback");
        payWithOrderId(apiKey, merchantLogin, bankInvoiceId, appPackage, language, callback);
    }

    @Deprecated
    public final void payWithOrderId(@NotNull String authorization, @Nullable String merchantLogin, @NotNull String orderId, @NotNull String appPackage, @Nullable String language, @NotNull Function1<? super PaymentResult, Unit> callback) {
        Intrinsics.m151744j(authorization, "authorization");
        Intrinsics.m151744j(orderId, "orderId");
        Intrinsics.m151744j(appPackage, "appPackage");
        Intrinsics.m151744j(callback, "callback");
        m167479a();
        C0070g4 c0070g4Mo71a = getSPayDataContract$SPaySDK_release().mo71a();
        if (c0070g4Mo71a != null) {
            if (!Intrinsics.m151739e(authorization, c0070g4Mo71a.f437b) || !Intrinsics.m151739e(orderId, c0070g4Mo71a.f439d) || !Intrinsics.m151739e(merchantLogin, c0070g4Mo71a.f438c)) {
                InterfaceC0087i1 sPayDataContract$SPaySDK_release = getSPayDataContract$SPaySDK_release();
                InterfaceC0087i1.a aVar = InterfaceC0087i1.a.ALL;
                sPayDataContract$SPaySDK_release.mo73a(aVar);
                getClearSdkUtil$SPaySDK_release().f641a.mo73a(aVar);
                INSTANCE.clearSubComponent$SPaySDK_release();
            }
            m167479a();
        }
        if (orderId.length() != 32) {
            callback.invoke(new PaymentResult.Error(new MerchantError.RequiredDataNotSent("Длина bankInvoiceId должна быть 32 символа")));
            return;
        }
        f194740e = callback;
        C0070g4 c0070g4 = new C0070g4(authorization, merchantLogin, orderId, appPackage, language);
        if (this.f194744c != null) {
            C0125m.m115a(EnumC0095j.f522F, c0070g4);
        }
        getSPayDataContract$SPaySDK_release().mo86f(c0070g4);
        C27907b c27907b = new C27907b(c0070g4, callback);
        m167479a();
        f194739d = c27907b;
        Companion companion = INSTANCE;
        Context context = getContext();
        Intrinsics.m151743i(context, "context");
        companion.requestPermissions(context, new C0256z0(this));
    }

    public final void setClearSdkUtil$SPaySDK_release(@NotNull C0112k6 c0112k6) {
        Intrinsics.m151744j(c0112k6, "<set-?>");
        this.clearSdkUtil = c0112k6;
    }

    public final void setCornerRadius(int dpRadius) {
        ((CardView) this.f194742a.findViewById(R.id.f191291T1)).setRadius((int) (dpRadius * Resources.getSystem().getDisplayMetrics().density));
    }

    public final void setSPayDataContract$SPaySDK_release(@NotNull InterfaceC0087i1 interfaceC0087i1) {
        Intrinsics.m151744j(interfaceC0087i1, "<set-?>");
        this.sPayDataContract = interfaceC0087i1;
    }
}
