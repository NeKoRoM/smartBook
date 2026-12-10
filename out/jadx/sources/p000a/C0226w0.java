package p000a;

import kotlin.jvm.internal.Intrinsics;
import spay.sdk.domain.model.request.PaymentOrderRequestBody;

/* JADX INFO: renamed from: a.w0 */
/* JADX INFO: loaded from: classes13.dex */
public final class C0226w0 {

    /* JADX INFO: renamed from: a */
    public final String f1216a;

    /* JADX INFO: renamed from: b */
    public final PaymentOrderRequestBody f1217b;

    public C0226w0(String authorization, PaymentOrderRequestBody paymentOrderRequestBody) {
        Intrinsics.m151744j(authorization, "authorization");
        Intrinsics.m151744j(paymentOrderRequestBody, "paymentOrderRequestBody");
        this.f1216a = authorization;
        this.f1217b = paymentOrderRequestBody;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0226w0)) {
            return false;
        }
        C0226w0 c0226w0 = (C0226w0) obj;
        return Intrinsics.m151739e(this.f1216a, c0226w0.f1216a) && Intrinsics.m151739e(this.f1217b, c0226w0.f1217b);
    }

    public final int hashCode() {
        return this.f1217b.hashCode() + (this.f1216a.hashCode() * 31);
    }

    public final String toString() {
        return "GetPaymentOrderUseCaseRequestParams(authorization=" + this.f1216a + ", paymentOrderRequestBody=" + this.f1217b + ')';
    }
}
