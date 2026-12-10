package io.appmetrica.analytics.impl;

import io.appmetrica.analytics.ecommerce.ECommerceAmount;
import java.math.BigDecimal;

/* JADX INFO: renamed from: io.appmetrica.analytics.impl.W */
/* JADX INFO: loaded from: classes6.dex */
public final class C23860W {

    /* JADX INFO: renamed from: a */
    public final BigDecimal f163974a;

    /* JADX INFO: renamed from: b */
    public final String f163975b;

    public C23860W(ECommerceAmount eCommerceAmount) {
        this(eCommerceAmount.getAmount(), eCommerceAmount.getUnit());
    }

    public C23860W(BigDecimal bigDecimal, String str) {
        this.f163974a = bigDecimal;
        this.f163975b = str;
    }

    public final String toString() {
        return "AmountWrapper{amount=" + this.f163974a + ", unit='" + this.f163975b + "'}";
    }
}
