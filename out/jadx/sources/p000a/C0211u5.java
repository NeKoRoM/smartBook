package p000a;

import kotlin.jvm.internal.Intrinsics;
import spay.sdk.domain.model.request.ListOfCardsWithOrderIdRequestBody;
import spay.sdk.domain.model.request.ListOfCardsWithPurchaseRequestBody;
import spay.sdk.domain.model.request.PaymentBnplPlanRequestBody;

/* JADX INFO: renamed from: a.u5 */
/* JADX INFO: loaded from: classes12.dex */
public final class C0211u5 {

    /* JADX INFO: renamed from: a */
    public final ListOfCardsWithOrderIdRequestBody f1112a;

    /* JADX INFO: renamed from: b */
    public final ListOfCardsWithPurchaseRequestBody f1113b;

    /* JADX INFO: renamed from: c */
    public final PaymentBnplPlanRequestBody f1114c;

    /* JADX INFO: renamed from: d */
    public final String f1115d;

    public C0211u5(ListOfCardsWithOrderIdRequestBody listOfCardsWithOrderIdRequestBody, ListOfCardsWithPurchaseRequestBody listOfCardsWithPurchaseRequestBody, PaymentBnplPlanRequestBody paymentBnplPlanRequestBody, String authorization) {
        Intrinsics.m151744j(authorization, "authorization");
        this.f1112a = listOfCardsWithOrderIdRequestBody;
        this.f1113b = listOfCardsWithPurchaseRequestBody;
        this.f1114c = paymentBnplPlanRequestBody;
        this.f1115d = authorization;
    }

    public /* synthetic */ C0211u5(ListOfCardsWithOrderIdRequestBody listOfCardsWithOrderIdRequestBody, ListOfCardsWithPurchaseRequestBody listOfCardsWithPurchaseRequestBody, PaymentBnplPlanRequestBody paymentBnplPlanRequestBody, String str, int i3) {
        this((i3 & 1) != 0 ? null : listOfCardsWithOrderIdRequestBody, (i3 & 2) != 0 ? null : listOfCardsWithPurchaseRequestBody, (i3 & 4) != 0 ? null : paymentBnplPlanRequestBody, str);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0211u5)) {
            return false;
        }
        C0211u5 c0211u5 = (C0211u5) obj;
        return Intrinsics.m151739e(this.f1112a, c0211u5.f1112a) && Intrinsics.m151739e(this.f1113b, c0211u5.f1113b) && Intrinsics.m151739e(this.f1114c, c0211u5.f1114c) && Intrinsics.m151739e(this.f1115d, c0211u5.f1115d);
    }

    public final int hashCode() {
        ListOfCardsWithOrderIdRequestBody listOfCardsWithOrderIdRequestBody = this.f1112a;
        int iHashCode = (listOfCardsWithOrderIdRequestBody == null ? 0 : listOfCardsWithOrderIdRequestBody.hashCode()) * 31;
        ListOfCardsWithPurchaseRequestBody listOfCardsWithPurchaseRequestBody = this.f1113b;
        int iHashCode2 = (iHashCode + (listOfCardsWithPurchaseRequestBody == null ? 0 : listOfCardsWithPurchaseRequestBody.hashCode())) * 31;
        PaymentBnplPlanRequestBody paymentBnplPlanRequestBody = this.f1114c;
        return this.f1115d.hashCode() + ((iHashCode2 + (paymentBnplPlanRequestBody != null ? paymentBnplPlanRequestBody.hashCode() : 0)) * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("OrderScreenInteractorRequestParams(listOfCardsWithOrderIdRequestBody=");
        sb.append(this.f1112a);
        sb.append(", listOfCardsWithPurchaseRequestBody=");
        sb.append(this.f1113b);
        sb.append(", paymentPlanBnplRequestBody=");
        sb.append(this.f1114c);
        sb.append(", authorization=");
        return C0245y.m153a(sb, this.f1115d, ')');
    }
}
