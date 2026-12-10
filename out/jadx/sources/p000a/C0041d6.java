package p000a;

import kotlin.jvm.internal.Intrinsics;
import spay.sdk.domain.model.request.SessionIdWithOrderIdRequestBody;

/* JADX INFO: renamed from: a.d6 */
/* JADX INFO: loaded from: classes12.dex */
public final class C0041d6 {

    /* JADX INFO: renamed from: a */
    public final String f304a;

    /* JADX INFO: renamed from: b */
    public final SessionIdWithOrderIdRequestBody f305b;

    public C0041d6(String authorization, SessionIdWithOrderIdRequestBody sessionIdWithOrderIdRequestBody) {
        Intrinsics.m151744j(authorization, "authorization");
        Intrinsics.m151744j(sessionIdWithOrderIdRequestBody, "sessionIdWithOrderIdRequestBody");
        this.f304a = authorization;
        this.f305b = sessionIdWithOrderIdRequestBody;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0041d6)) {
            return false;
        }
        C0041d6 c0041d6 = (C0041d6) obj;
        return Intrinsics.m151739e(this.f304a, c0041d6.f304a) && Intrinsics.m151739e(this.f305b, c0041d6.f305b);
    }

    public final int hashCode() {
        return this.f305b.hashCode() + (this.f304a.hashCode() * 31);
    }

    public final String toString() {
        return "GetSessionIdWithOrderIdUseCaseRequestParams(authorization=" + this.f304a + ", sessionIdWithOrderIdRequestBody=" + this.f305b + ')';
    }
}
