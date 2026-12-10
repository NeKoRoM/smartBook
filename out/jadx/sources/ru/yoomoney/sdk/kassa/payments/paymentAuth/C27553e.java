package ru.yoomoney.sdk.kassa.payments.paymentAuth;

import java.util.Arrays;
import kotlin.jvm.internal.Intrinsics;
import ru.yoomoney.sdk.kassa.payments.model.AbstractC27374e;
import ru.yoomoney.sdk.kassa.payments.model.EnumC27372d;

/* JADX INFO: renamed from: ru.yoomoney.sdk.kassa.payments.paymentAuth.e */
/* JADX INFO: loaded from: classes8.dex */
public final class C27553e {

    /* JADX INFO: renamed from: a */
    public final AbstractC27374e[] f193276a;

    /* JADX INFO: renamed from: b */
    public final EnumC27372d f193277b;

    public C27553e(EnumC27372d defaultAuthType, AbstractC27374e[] authTypeStates) {
        Intrinsics.m151744j(authTypeStates, "authTypeStates");
        Intrinsics.m151744j(defaultAuthType, "defaultAuthType");
        this.f193276a = authTypeStates;
        this.f193277b = defaultAuthType;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!Intrinsics.m151739e(C27553e.class, obj != null ? obj.getClass() : null)) {
            return false;
        }
        Intrinsics.m151742h(obj, "null cannot be cast to non-null type ru.yoomoney.sdk.kassa.payments.paymentAuth.CheckoutAuthContextGetResponse");
        C27553e c27553e = (C27553e) obj;
        return Arrays.equals(this.f193276a, c27553e.f193276a) && this.f193277b == c27553e.f193277b;
    }

    public final int hashCode() {
        return this.f193277b.hashCode() + (Arrays.hashCode(this.f193276a) * 31);
    }

    public final String toString() {
        return super.toString();
    }
}
