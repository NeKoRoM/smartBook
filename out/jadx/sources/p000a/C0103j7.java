package p000a;

import kotlin.jvm.internal.Intrinsics;
import spay.sdk.domain.model.request.SessionIdWithPurchaseRequestBody;

/* JADX INFO: renamed from: a.j7 */
/* JADX INFO: loaded from: classes2.dex */
public final class C0103j7 {

    /* JADX INFO: renamed from: a */
    public final String f569a;

    /* JADX INFO: renamed from: b */
    public final SessionIdWithPurchaseRequestBody f570b;

    public C0103j7(String authorization, SessionIdWithPurchaseRequestBody sessionIdWithPurchaseRequestBody) {
        Intrinsics.m151744j(authorization, "authorization");
        Intrinsics.m151744j(sessionIdWithPurchaseRequestBody, "sessionIdWithPurchaseRequestBody");
        this.f569a = authorization;
        this.f570b = sessionIdWithPurchaseRequestBody;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0103j7)) {
            return false;
        }
        C0103j7 c0103j7 = (C0103j7) obj;
        return Intrinsics.m151739e(this.f569a, c0103j7.f569a) && Intrinsics.m151739e(this.f570b, c0103j7.f570b);
    }

    public final int hashCode() {
        return this.f570b.hashCode() + (this.f569a.hashCode() * 31);
    }

    public final String toString() {
        return "GetSessionIdWithPurchaseUseCaseRequestParams(authorization=" + this.f569a + ", sessionIdWithPurchaseRequestBody=" + this.f570b + ')';
    }
}
