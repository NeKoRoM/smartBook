package p000a;

import kotlin.jvm.internal.Intrinsics;
import spay.sdk.domain.model.request.PaymentTokenWithOrderIdRequestBody;

/* JADX INFO: renamed from: a.l3 */
/* JADX INFO: loaded from: classes14.dex */
public final class C0119l3 {

    /* JADX INFO: renamed from: a */
    public final String f652a;

    /* JADX INFO: renamed from: b */
    public final PaymentTokenWithOrderIdRequestBody f653b;

    public C0119l3(String authorization, PaymentTokenWithOrderIdRequestBody paymentTokenWithOrderIdRequestBody) {
        Intrinsics.m151744j(authorization, "authorization");
        Intrinsics.m151744j(paymentTokenWithOrderIdRequestBody, "paymentTokenWithOrderIdRequestBody");
        this.f652a = authorization;
        this.f653b = paymentTokenWithOrderIdRequestBody;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0119l3)) {
            return false;
        }
        C0119l3 c0119l3 = (C0119l3) obj;
        return Intrinsics.m151739e(this.f652a, c0119l3.f652a) && Intrinsics.m151739e(this.f653b, c0119l3.f653b);
    }

    public final int hashCode() {
        return this.f653b.hashCode() + (this.f652a.hashCode() * 31);
    }

    public final String toString() {
        return "GetPaymentTokenWithOrderIdUseCaseRequestParams(authorization=" + this.f652a + ", paymentTokenWithOrderIdRequestBody=" + this.f653b + ')';
    }
}
