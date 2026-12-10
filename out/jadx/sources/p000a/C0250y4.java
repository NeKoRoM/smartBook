package p000a;

import kotlin.jvm.internal.Intrinsics;
import spay.sdk.domain.model.request.PaymentTokenWithPurchaseRequestBody;

/* JADX INFO: renamed from: a.y4 */
/* JADX INFO: loaded from: classes13.dex */
public final class C0250y4 {

    /* JADX INFO: renamed from: a */
    public final String f1310a;

    /* JADX INFO: renamed from: b */
    public final PaymentTokenWithPurchaseRequestBody f1311b;

    public C0250y4(String authorization, PaymentTokenWithPurchaseRequestBody paymentTokenWithPurchaseRequest) {
        Intrinsics.m151744j(authorization, "authorization");
        Intrinsics.m151744j(paymentTokenWithPurchaseRequest, "paymentTokenWithPurchaseRequest");
        this.f1310a = authorization;
        this.f1311b = paymentTokenWithPurchaseRequest;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0250y4)) {
            return false;
        }
        C0250y4 c0250y4 = (C0250y4) obj;
        return Intrinsics.m151739e(this.f1310a, c0250y4.f1310a) && Intrinsics.m151739e(this.f1311b, c0250y4.f1311b);
    }

    public final int hashCode() {
        return this.f1311b.hashCode() + (this.f1310a.hashCode() * 31);
    }

    public final String toString() {
        return "GetPaymentTokenWithPurchaseUseCaseRequestParams(authorization=" + this.f1310a + ", paymentTokenWithPurchaseRequest=" + this.f1311b + ')';
    }
}
