package ru.yoomoney.sdk.kassa.payments.model;

import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: ru.yoomoney.sdk.kassa.payments.model.c0 */
/* JADX INFO: loaded from: classes8.dex */
public final class C27371c0 {

    /* JADX INFO: renamed from: a */
    public final List f192706a;

    /* JADX INFO: renamed from: b */
    public final C27408q0 f192707b;

    public C27371c0(List paymentOptions, C27408q0 shopProperties) {
        Intrinsics.m151744j(paymentOptions, "paymentOptions");
        Intrinsics.m151744j(shopProperties, "shopProperties");
        this.f192706a = paymentOptions;
        this.f192707b = shopProperties;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C27371c0)) {
            return false;
        }
        C27371c0 c27371c0 = (C27371c0) obj;
        return Intrinsics.m151739e(this.f192706a, c27371c0.f192706a) && Intrinsics.m151739e(this.f192707b, c27371c0.f192707b);
    }

    public final int hashCode() {
        return this.f192707b.hashCode() + (this.f192706a.hashCode() * 31);
    }

    public final String toString() {
        return "PaymentOptionsResponse(paymentOptions=" + this.f192706a + ", shopProperties=" + this.f192707b + ')';
    }
}
