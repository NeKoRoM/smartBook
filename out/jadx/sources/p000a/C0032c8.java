package p000a;

import kotlin.jvm.internal.Intrinsics;
import spay.sdk.domain.model.request.ListOfCardsWithOrderIdRequestBody;

/* JADX INFO: renamed from: a.c8 */
/* JADX INFO: loaded from: classes12.dex */
public final class C0032c8 {

    /* JADX INFO: renamed from: a */
    public final String f252a;

    /* JADX INFO: renamed from: b */
    public final ListOfCardsWithOrderIdRequestBody f253b;

    public C0032c8(String authorization, ListOfCardsWithOrderIdRequestBody listOfCardsWithOrderIdRequestBody) {
        Intrinsics.m151744j(authorization, "authorization");
        Intrinsics.m151744j(listOfCardsWithOrderIdRequestBody, "listOfCardsWithOrderIdRequestBody");
        this.f252a = authorization;
        this.f253b = listOfCardsWithOrderIdRequestBody;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0032c8)) {
            return false;
        }
        C0032c8 c0032c8 = (C0032c8) obj;
        return Intrinsics.m151739e(this.f252a, c0032c8.f252a) && Intrinsics.m151739e(this.f253b, c0032c8.f253b);
    }

    public final int hashCode() {
        return this.f253b.hashCode() + (this.f252a.hashCode() * 31);
    }

    public final String toString() {
        return "GetListOfCardsWithOrderIdUseCaseRequestParams(authorization=" + this.f252a + ", listOfCardsWithOrderIdRequestBody=" + this.f253b + ')';
    }
}
