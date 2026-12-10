package ru.yoomoney.sdk.kassa.payments.model.mapper;

import kotlin.jvm.internal.Intrinsics;
import ru.yoomoney.sdk.kassa.payments.api.model.paymentdetails.PaymentDetailsResponse;
import ru.yoomoney.sdk.kassa.payments.api.model.paymentdetails.PaymentStatusResponse;
import ru.yoomoney.sdk.kassa.payments.api.model.paymentdetails.UserPaymentProcessResponse;
import ru.yoomoney.sdk.kassa.payments.model.C27420x;
import ru.yoomoney.sdk.kassa.payments.model.EnumC27373d0;
import ru.yoomoney.sdk.kassa.payments.model.EnumC27414t0;

/* JADX INFO: renamed from: ru.yoomoney.sdk.kassa.payments.model.mapper.g */
/* JADX INFO: loaded from: classes10.dex */
public final class C27398g {

    /* JADX INFO: renamed from: ru.yoomoney.sdk.kassa.payments.model.mapper.g$a */
    /* JADX INFO: loaded from: classes.dex */
    public /* synthetic */ class a {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f192776a;

        /* JADX INFO: renamed from: b */
        public static final /* synthetic */ int[] f192777b;

        static {
            int[] iArr = new int[PaymentStatusResponse.values().length];
            try {
                iArr[PaymentStatusResponse.CANCELED.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[PaymentStatusResponse.PENDING.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[PaymentStatusResponse.WAITING_FOR_CAPTURE.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[PaymentStatusResponse.SUCCEEDED.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            f192776a = iArr;
            int[] iArr2 = new int[UserPaymentProcessResponse.values().length];
            try {
                iArr2[UserPaymentProcessResponse.IN_PROGRESS.ordinal()] = 1;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr2[UserPaymentProcessResponse.FINISHED.ordinal()] = 2;
            } catch (NoSuchFieldError unused6) {
            }
            f192777b = iArr2;
        }
    }

    /* JADX INFO: renamed from: a */
    public static final C27420x m167039a(PaymentDetailsResponse paymentDetailsResponse) {
        EnumC27373d0 enumC27373d0;
        EnumC27414t0 enumC27414t0;
        Intrinsics.m151744j(paymentDetailsResponse, "<this>");
        String paymentId = paymentDetailsResponse.getPaymentId();
        int i3 = a.f192776a[paymentDetailsResponse.getStatus().ordinal()];
        if (i3 == 1) {
            enumC27373d0 = EnumC27373d0.CANCELED;
        } else if (i3 == 2) {
            enumC27373d0 = EnumC27373d0.PENDING;
        } else if (i3 != 3) {
            enumC27373d0 = i3 != 4 ? EnumC27373d0.UNKNOWN : EnumC27373d0.SUCCEEDED;
        } else {
            enumC27373d0 = EnumC27373d0.WAITING_FOR_CAPTURE;
        }
        int i4 = a.f192777b[paymentDetailsResponse.getUserPaymentProcess().ordinal()];
        if (i4 != 1) {
            enumC27414t0 = i4 != 2 ? EnumC27414t0.UNKNOWN : EnumC27414t0.FINISHED;
        } else {
            enumC27414t0 = EnumC27414t0.IN_PROGRESS;
        }
        return new C27420x(paymentId, enumC27373d0, enumC27414t0);
    }
}
