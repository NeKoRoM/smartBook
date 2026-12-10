package p000a;

import kotlin.jvm.internal.Intrinsics;
import spay.sdk.domain.model.request.PaymentBnplPlanRequestBody;

/* JADX INFO: renamed from: a.z1 */
/* JADX INFO: loaded from: classes7.dex */
public final class C0257z1 {

    /* JADX INFO: renamed from: a */
    public final String f1326a;

    /* JADX INFO: renamed from: b */
    public final PaymentBnplPlanRequestBody f1327b;

    public C0257z1(String authorization, PaymentBnplPlanRequestBody paymentPlanBnplRequestBody) {
        Intrinsics.m151744j(authorization, "authorization");
        Intrinsics.m151744j(paymentPlanBnplRequestBody, "paymentPlanBnplRequestBody");
        this.f1326a = authorization;
        this.f1327b = paymentPlanBnplRequestBody;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0257z1)) {
            return false;
        }
        C0257z1 c0257z1 = (C0257z1) obj;
        return Intrinsics.m151739e(this.f1326a, c0257z1.f1326a) && Intrinsics.m151739e(this.f1327b, c0257z1.f1327b);
    }

    public final int hashCode() {
        return this.f1327b.hashCode() + (this.f1326a.hashCode() * 31);
    }

    public final String toString() {
        return "GetPaymentPlanBnplUseCaseRequestParams(authorization=" + this.f1326a + ", paymentPlanBnplRequestBody=" + this.f1327b + ')';
    }
}
