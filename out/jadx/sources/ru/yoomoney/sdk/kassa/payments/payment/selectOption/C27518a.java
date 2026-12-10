package ru.yoomoney.sdk.kassa.payments.payment.selectOption;

import kotlin.jvm.internal.Intrinsics;
import p000a.C0225w;
import ru.yoomoney.sdk.kassa.payments.model.AbstractC27367a0;
import ru.yoomoney.sdk.kassa.payments.model.C27421y;

/* JADX INFO: renamed from: ru.yoomoney.sdk.kassa.payments.payment.selectOption.a */
/* JADX INFO: loaded from: classes4.dex */
public final class C27518a {

    /* JADX INFO: renamed from: a */
    public final AbstractC27367a0 f193119a;

    /* JADX INFO: renamed from: b */
    public final C27421y f193120b;

    /* JADX INFO: renamed from: c */
    public final boolean f193121c;

    public C27518a(AbstractC27367a0 paymentOption, C27421y c27421y, boolean z2) {
        Intrinsics.m151744j(paymentOption, "paymentOption");
        this.f193119a = paymentOption;
        this.f193120b = c27421y;
        this.f193121c = z2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C27518a)) {
            return false;
        }
        C27518a c27518a = (C27518a) obj;
        return Intrinsics.m151739e(this.f193119a, c27518a.f193119a) && Intrinsics.m151739e(this.f193120b, c27518a.f193120b) && this.f193121c == c27518a.f193121c;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v5, types: [int] */
    /* JADX WARN: Type inference failed for: r1v4, types: [int] */
    /* JADX WARN: Type inference failed for: r1v5 */
    /* JADX WARN: Type inference failed for: r1v7 */
    public final int hashCode() {
        int iHashCode = this.f193119a.hashCode() * 31;
        C27421y c27421y = this.f193120b;
        int iHashCode2 = (iHashCode + (c27421y == null ? 0 : c27421y.hashCode())) * 31;
        boolean z2 = this.f193121c;
        ?? r2 = z2;
        if (z2) {
            r2 = 1;
        }
        return iHashCode2 + r2;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("SelectedPaymentMethodOutputModel(paymentOption=");
        sb.append(this.f193119a);
        sb.append(", instrument=");
        sb.append(this.f193120b);
        sb.append(", walletLinkingPossible=");
        return C0225w.m145a(sb, this.f193121c, ')');
    }
}
