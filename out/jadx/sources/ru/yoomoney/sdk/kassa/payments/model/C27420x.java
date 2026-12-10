package ru.yoomoney.sdk.kassa.payments.model;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: ru.yoomoney.sdk.kassa.payments.model.x */
/* JADX INFO: loaded from: classes10.dex */
public final class C27420x {

    /* JADX INFO: renamed from: a */
    public final String f192812a;

    /* JADX INFO: renamed from: b */
    public final EnumC27373d0 f192813b;

    /* JADX INFO: renamed from: c */
    public final EnumC27414t0 f192814c;

    public C27420x(String paymentId, EnumC27373d0 status, EnumC27414t0 userPaymentProcess) {
        Intrinsics.m151744j(paymentId, "paymentId");
        Intrinsics.m151744j(status, "status");
        Intrinsics.m151744j(userPaymentProcess, "userPaymentProcess");
        this.f192812a = paymentId;
        this.f192813b = status;
        this.f192814c = userPaymentProcess;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C27420x)) {
            return false;
        }
        C27420x c27420x = (C27420x) obj;
        return Intrinsics.m151739e(this.f192812a, c27420x.f192812a) && this.f192813b == c27420x.f192813b && this.f192814c == c27420x.f192814c;
    }

    public final int hashCode() {
        return this.f192814c.hashCode() + ((this.f192813b.hashCode() + (this.f192812a.hashCode() * 31)) * 31);
    }

    public final String toString() {
        return "PaymentDetails(paymentId=" + this.f192812a + ", status=" + this.f192813b + ", userPaymentProcess=" + this.f192814c + ')';
    }
}
