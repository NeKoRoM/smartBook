package io.appmetrica.analytics.ecommerce;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import io.appmetrica.analytics.impl.AbstractC24168hn;
import java.math.BigDecimal;

/* JADX INFO: loaded from: classes9.dex */
public class ECommerceCartItem {

    /* JADX INFO: renamed from: a */
    private final ECommerceProduct f162874a;

    /* JADX INFO: renamed from: b */
    private final BigDecimal f162875b;

    /* JADX INFO: renamed from: c */
    private final ECommercePrice f162876c;

    /* JADX INFO: renamed from: d */
    private ECommerceReferrer f162877d;

    public ECommerceCartItem(@NonNull ECommerceProduct eCommerceProduct, @NonNull ECommercePrice eCommercePrice, double d3) {
        this(eCommerceProduct, eCommercePrice, new BigDecimal(AbstractC24168hn.m145260a(d3)));
    }

    public ECommerceCartItem(@NonNull ECommerceProduct eCommerceProduct, @NonNull ECommercePrice eCommercePrice, long j3) {
        this(eCommerceProduct, eCommercePrice, AbstractC24168hn.m145261a(j3));
    }

    public ECommerceCartItem(@NonNull ECommerceProduct eCommerceProduct, @NonNull ECommercePrice eCommercePrice, @NonNull BigDecimal bigDecimal) {
        this.f162874a = eCommerceProduct;
        this.f162875b = bigDecimal;
        this.f162876c = eCommercePrice;
    }

    @NonNull
    public ECommerceProduct getProduct() {
        return this.f162874a;
    }

    @NonNull
    public BigDecimal getQuantity() {
        return this.f162875b;
    }

    @Nullable
    public ECommerceReferrer getReferrer() {
        return this.f162877d;
    }

    @NonNull
    public ECommercePrice getRevenue() {
        return this.f162876c;
    }

    @NonNull
    public ECommerceCartItem setReferrer(@Nullable ECommerceReferrer eCommerceReferrer) {
        this.f162877d = eCommerceReferrer;
        return this;
    }

    public String toString() {
        return "ECommerceCartItem{product=" + this.f162874a + ", quantity=" + this.f162875b + ", revenue=" + this.f162876c + ", referrer=" + this.f162877d + '}';
    }
}
