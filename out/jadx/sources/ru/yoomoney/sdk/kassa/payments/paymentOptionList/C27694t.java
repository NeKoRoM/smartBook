package ru.yoomoney.sdk.kassa.payments.paymentOptionList;

import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: ru.yoomoney.sdk.kassa.payments.paymentOptionList.t */
/* JADX INFO: loaded from: classes5.dex */
public final class C27694t extends AbstractC27686r {

    /* JADX INFO: renamed from: a */
    public final List f193703a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C27694t(List options) {
        super(options, 0);
        Intrinsics.m151744j(options, "options");
        this.f193703a = options;
    }

    @Override // ru.yoomoney.sdk.kassa.payments.paymentOptionList.AbstractC27686r
    /* JADX INFO: renamed from: a */
    public final List mo167135a() {
        return this.f193703a;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C27694t) && Intrinsics.m151739e(this.f193703a, ((C27694t) obj).f193703a);
    }

    public final int hashCode() {
        return this.f193703a.hashCode();
    }

    public final String toString() {
        return "PaymentOptionListSuccessOutputModel(options=" + this.f193703a + ')';
    }
}
