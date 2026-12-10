package p000a;

import java.util.LinkedHashMap;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: a.l8 */
/* JADX INFO: loaded from: classes5.dex */
public final class C0124l8 {

    /* JADX INFO: renamed from: a */
    public final boolean f669a;

    /* JADX INFO: renamed from: b */
    public final LinkedHashMap f670b;

    public C0124l8(boolean z2, LinkedHashMap notSuccessParams) {
        Intrinsics.m151744j(notSuccessParams, "notSuccessParams");
        this.f669a = z2;
        this.f670b = notSuccessParams;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0124l8)) {
            return false;
        }
        C0124l8 c0124l8 = (C0124l8) obj;
        return this.f669a == c0124l8.f669a && Intrinsics.m151739e(this.f670b, c0124l8.f670b);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v1, types: [int] */
    /* JADX WARN: Type inference failed for: r0v3 */
    /* JADX WARN: Type inference failed for: r0v4 */
    public final int hashCode() {
        boolean z2 = this.f669a;
        ?? r2 = z2;
        if (z2) {
            r2 = 1;
        }
        return this.f670b.hashCode() + (r2 * 31);
    }

    public final String toString() {
        return "DeviceCheckResult(isSecure=" + this.f669a + ", notSuccessParams=" + this.f670b + ')';
    }
}
