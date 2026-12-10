package ru.yoomoney.sdk.kassa.payments.model;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: ru.yoomoney.sdk.kassa.payments.model.e0 */
/* JADX INFO: loaded from: classes7.dex */
public final class C27375e0 {

    /* JADX INFO: renamed from: a */
    public final String f192734a;

    /* JADX INFO: renamed from: b */
    public final C27377f0 f192735b;

    public C27375e0(String paymentToken, C27377f0 c27377f0) {
        Intrinsics.m151744j(paymentToken, "paymentToken");
        this.f192734a = paymentToken;
        this.f192735b = c27377f0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C27375e0)) {
            return false;
        }
        C27375e0 c27375e0 = (C27375e0) obj;
        return Intrinsics.m151739e(this.f192734a, c27375e0.f192734a) && Intrinsics.m151739e(this.f192735b, c27375e0.f192735b);
    }

    public final int hashCode() {
        int iHashCode = this.f192734a.hashCode() * 31;
        C27377f0 c27377f0 = this.f192735b;
        return iHashCode + (c27377f0 == null ? 0 : c27377f0.hashCode());
    }

    public final String toString() {
        return "PaymentTokenInfo(paymentToken=" + this.f192734a + ", profilingInfo=" + this.f192735b + ')';
    }
}
