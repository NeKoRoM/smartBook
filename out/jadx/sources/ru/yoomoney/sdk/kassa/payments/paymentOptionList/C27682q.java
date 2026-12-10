package ru.yoomoney.sdk.kassa.payments.paymentOptionList;

import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: ru.yoomoney.sdk.kassa.payments.paymentOptionList.q */
/* JADX INFO: loaded from: classes12.dex */
public final class C27682q extends AbstractC27686r {

    /* JADX INFO: renamed from: a */
    public final List f193684a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C27682q(List options) {
        super(options, 0);
        Intrinsics.m151744j(options, "options");
        this.f193684a = options;
    }

    @Override // ru.yoomoney.sdk.kassa.payments.paymentOptionList.AbstractC27686r
    /* JADX INFO: renamed from: a */
    public final List mo167135a() {
        return this.f193684a;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C27682q) && Intrinsics.m151739e(this.f193684a, ((C27682q) obj).f193684a);
    }

    public final int hashCode() {
        return this.f193684a.hashCode();
    }

    public final String toString() {
        return "PaymentOptionListNoWalletOutputModel(options=" + this.f193684a + ')';
    }
}
