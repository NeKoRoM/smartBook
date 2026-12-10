package ru.yoomoney.sdk.kassa.payments.paymentAuth;

import kotlin.jvm.internal.Intrinsics;
import p000a.C0245y;

/* JADX INFO: renamed from: ru.yoomoney.sdk.kassa.payments.paymentAuth.f1 */
/* JADX INFO: loaded from: classes5.dex */
public final class C27558f1 extends AbstractC27570j1 {

    /* JADX INFO: renamed from: a */
    public final String f193287a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C27558f1(String token) {
        super(0);
        Intrinsics.m151744j(token, "token");
        this.f193287a = token;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C27558f1) && Intrinsics.m151739e(this.f193287a, ((C27558f1) obj).f193287a);
    }

    public final int hashCode() {
        return this.f193287a.hashCode();
    }

    public final String toString() {
        return C0245y.m153a(new StringBuilder("PaymentAuthToken(token="), this.f193287a, ')');
    }
}
