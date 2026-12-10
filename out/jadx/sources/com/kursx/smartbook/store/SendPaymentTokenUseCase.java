package com.kursx.smartbook.store;

import com.applovin.sdk.AppLovinEventParameters;
import com.kursx.smartbook.server.api.Api;
import com.kursx.smartbook.server.response.PaymentResponse;
import com.kursx.smartbook.shared.AnalyticsImpl;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import javax.inject.Provider;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.jvm.internal.Intrinsics;
import ru.yoomoney.sdk.kassa.payments.checkoutParameters.PaymentMethodType;

/* JADX INFO: loaded from: classes8.dex */
@Metadata(m150670d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u00002\u00020\u0001B)\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u000e\b\u0001\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004\u0012\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nJ.\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00100\u000f2\u0006\u0010\u000b\u001a\u00020\u00052\u0006\u0010\f\u001a\u00020\u00052\u0006\u0010\u000e\u001a\u00020\rH\u0096B¢\u0006\u0004\b\u0011\u0010\u0012R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010\u0013R\u001a\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0014\u0010\u0015R\u0014\u0010\b\u001a\u00020\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0016\u0010\u0017¨\u0006\u0018"}, m150671d2 = {"Lcom/kursx/smartbook/store/SendPaymentTokenUseCase;", "Lcom/kursx/smartbook/store/SendPaymentToken;", "Lcom/kursx/smartbook/server/api/Api;", "api", "Ljavax/inject/Provider;", "", "email", "Lcom/kursx/smartbook/shared/AnalyticsImpl;", "analytics", "<init>", "(Lcom/kursx/smartbook/server/api/Api;Ljavax/inject/Provider;Lcom/kursx/smartbook/shared/AnalyticsImpl;)V", "token", AppLovinEventParameters.PRODUCT_IDENTIFIER, "Lru/yoomoney/sdk/kassa/payments/checkoutParameters/PaymentMethodType;", "paymentMethodType", "Lkotlin/Result;", "Lcom/kursx/smartbook/server/response/PaymentResponse;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(Ljava/lang/String;Ljava/lang/String;Lru/yoomoney/sdk/kassa/payments/checkoutParameters/PaymentMethodType;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lcom/kursx/smartbook/server/api/Api;", "c", "Ljavax/inject/Provider;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "Lcom/kursx/smartbook/shared/AnalyticsImpl;", "store_release"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
public final class SendPaymentTokenUseCase implements SendPaymentToken {

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private final Api api;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private final Provider email;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    private final AnalyticsImpl analytics;

    /* JADX INFO: loaded from: classes7.dex */
    @Metadata(m150672k = 3, m150673mv = {2, 0, 0}, m150675xi = 48)
    public /* synthetic */ class WhenMappings {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f119105a;

        static {
            int[] iArr = new int[PaymentMethodType.values().length];
            try {
                iArr[PaymentMethodType.YOO_MONEY.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[PaymentMethodType.GOOGLE_PAY.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[PaymentMethodType.BANK_CARD.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[PaymentMethodType.SBERBANK.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[PaymentMethodType.SBP.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            f119105a = iArr;
        }
    }

    public SendPaymentTokenUseCase(Api api, Provider email, AnalyticsImpl analytics) {
        Intrinsics.m151744j(api, "api");
        Intrinsics.m151744j(email, "email");
        Intrinsics.m151744j(analytics, "analytics");
        this.api = api;
        this.email = email;
        this.analytics = analytics;
    }

    /* JADX WARN: Code duplicated, block: B:8:0x0015  */
    @Override // kotlin.jvm.functions.Function4
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public Object mo2346z(String str, String str2, PaymentMethodType paymentMethodType, Continuation continuation) {
        SendPaymentTokenUseCase$invoke$1 sendPaymentTokenUseCase$invoke$1;
        Object objM150685b;
        String str3;
        if (continuation instanceof SendPaymentTokenUseCase$invoke$1) {
            sendPaymentTokenUseCase$invoke$1 = (SendPaymentTokenUseCase$invoke$1) continuation;
            int i3 = sendPaymentTokenUseCase$invoke$1.f119108n;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                sendPaymentTokenUseCase$invoke$1.f119108n = i3 - Integer.MIN_VALUE;
            } else {
                sendPaymentTokenUseCase$invoke$1 = new SendPaymentTokenUseCase$invoke$1(this, continuation);
            }
        } else {
            sendPaymentTokenUseCase$invoke$1 = new SendPaymentTokenUseCase$invoke$1(this, continuation);
        }
        SendPaymentTokenUseCase$invoke$1 sendPaymentTokenUseCase$invoke$2 = sendPaymentTokenUseCase$invoke$1;
        Object objM106201e = sendPaymentTokenUseCase$invoke$2.f119106l;
        Object objF = IntrinsicsKt.m151432f();
        int i4 = sendPaymentTokenUseCase$invoke$2.f119108n;
        try {
            if (i4 == 0) {
                ResultKt.m150695b(objM106201e);
                Result.Companion companion = Result.INSTANCE;
                this.analytics.mo101014a("API_CALL", TuplesKt.m150704a("path", "payments/create"));
                int i5 = WhenMappings.f119105a[paymentMethodType.ordinal()];
                if (i5 == 1) {
                    str3 = "YOO_MONEY";
                } else if (i5 == 2) {
                    str3 = "GOOGLE_PAY";
                } else if (i5 == 3) {
                    str3 = "BANK_CARD";
                } else if (i5 == 4) {
                    str3 = "SBERBANK";
                } else {
                    if (i5 != 5) {
                        throw new NoWhenBranchMatchedException();
                    }
                    str3 = "SBP";
                }
                String str4 = str3;
                Api api = this.api;
                Object obj = this.email.get();
                Intrinsics.m151743i(obj, "get(...)");
                sendPaymentTokenUseCase$invoke$2.f119108n = 1;
                objM106201e = api.m106201e(str, (String) obj, str2, str4, sendPaymentTokenUseCase$invoke$2);
                if (objM106201e == objF) {
                    return objF;
                }
            } else {
                if (i4 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.m150695b(objM106201e);
            }
            objM150685b = Result.m150685b((PaymentResponse) objM106201e);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            objM150685b = Result.m150685b(ResultKt.m150694a(th));
        }
        return Result.m150684a(objM150685b);
    }
}
