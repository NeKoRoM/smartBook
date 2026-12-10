package io.appmetrica.analytics.impl;

import io.appmetrica.analytics.ecommerce.ECommerceCartItem;
import java.math.BigDecimal;

/* JADX INFO: renamed from: io.appmetrica.analytics.impl.B3 */
/* JADX INFO: loaded from: classes11.dex */
public final class C23358B3 {

    /* JADX INFO: renamed from: a */
    public final C23875We f162986a;

    /* JADX INFO: renamed from: b */
    public final BigDecimal f162987b;

    /* JADX INFO: renamed from: c */
    public final C23708Pe f162988c;

    /* JADX INFO: renamed from: d */
    public final C23685Of f162989d;

    public C23358B3(ECommerceCartItem eCommerceCartItem) {
        this(new C23875We(eCommerceCartItem.getProduct()), eCommerceCartItem.getQuantity(), new C23708Pe(eCommerceCartItem.getRevenue()), eCommerceCartItem.getReferrer() == null ? null : new C23685Of(eCommerceCartItem.getReferrer()));
    }

    public C23358B3(C23875We c23875We, BigDecimal bigDecimal, C23708Pe c23708Pe, C23685Of c23685Of) {
        this.f162986a = c23875We;
        this.f162987b = bigDecimal;
        this.f162988c = c23708Pe;
        this.f162989d = c23685Of;
    }

    public final String toString() {
        return "CartItemWrapper{product=" + this.f162986a + ", quantity=" + this.f162987b + ", revenue=" + this.f162988c + ", referrer=" + this.f162989d + '}';
    }
}
