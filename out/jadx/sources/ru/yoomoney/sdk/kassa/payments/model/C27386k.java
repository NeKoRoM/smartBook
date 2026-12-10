package ru.yoomoney.sdk.kassa.payments.model;

import kotlin.jvm.internal.Intrinsics;
import p000a.C0245y;

/* JADX INFO: renamed from: ru.yoomoney.sdk.kassa.payments.model.k */
/* JADX INFO: loaded from: classes13.dex */
public final class C27386k {

    /* JADX INFO: renamed from: a */
    public final String f192761a;

    /* JADX INFO: renamed from: b */
    public final String f192762b;

    public C27386k(String paymentId, String url) {
        Intrinsics.m151744j(paymentId, "paymentId");
        Intrinsics.m151744j(url, "url");
        this.f192761a = paymentId;
        this.f192762b = url;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C27386k)) {
            return false;
        }
        C27386k c27386k = (C27386k) obj;
        return Intrinsics.m151739e(this.f192761a, c27386k.f192761a) && Intrinsics.m151739e(this.f192762b, c27386k.f192762b);
    }

    public final int hashCode() {
        return this.f192762b.hashCode() + (this.f192761a.hashCode() * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("ConfirmationDetails(paymentId=");
        sb.append(this.f192761a);
        sb.append(", url=");
        return C0245y.m153a(sb, this.f192762b, ')');
    }
}
