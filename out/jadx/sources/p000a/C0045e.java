package p000a;

import kotlin.jvm.internal.Intrinsics;
import spay.sdk.domain.model.request.ListOfCardsWithPurchaseRequestBody;

/* JADX INFO: renamed from: a.e */
/* JADX INFO: loaded from: classes12.dex */
public final class C0045e {

    /* JADX INFO: renamed from: a */
    public final String f324a;

    /* JADX INFO: renamed from: b */
    public final ListOfCardsWithPurchaseRequestBody f325b;

    public C0045e(String authorization, ListOfCardsWithPurchaseRequestBody listOfCardsWithPurchaseRequestBody) {
        Intrinsics.m151744j(authorization, "authorization");
        Intrinsics.m151744j(listOfCardsWithPurchaseRequestBody, "listOfCardsWithPurchaseRequestBody");
        this.f324a = authorization;
        this.f325b = listOfCardsWithPurchaseRequestBody;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0045e)) {
            return false;
        }
        C0045e c0045e = (C0045e) obj;
        return Intrinsics.m151739e(this.f324a, c0045e.f324a) && Intrinsics.m151739e(this.f325b, c0045e.f325b);
    }

    public final int hashCode() {
        return this.f325b.hashCode() + (this.f324a.hashCode() * 31);
    }

    public final String toString() {
        return "GetListOfCardsWithPurchaseUseCaseRequestParams(authorization=" + this.f324a + ", listOfCardsWithPurchaseRequestBody=" + this.f325b + ')';
    }
}
