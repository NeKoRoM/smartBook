package com.yandex.metrica.ecommerce;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.yandex.metrica.impl.p356ob.C20345U2;
import java.math.BigDecimal;

/* JADX INFO: loaded from: classes13.dex */
public class ECommerceCartItem {

    /* JADX INFO: renamed from: a */
    private final ECommerceProduct f144705a;

    /* JADX INFO: renamed from: b */
    private final BigDecimal f144706b;

    /* JADX INFO: renamed from: c */
    private final ECommercePrice f144707c;

    /* JADX INFO: renamed from: d */
    private ECommerceReferrer f144708d;

    public ECommerceCartItem(@NonNull ECommerceProduct eCommerceProduct, @NonNull ECommercePrice eCommercePrice, double d3) {
        this(eCommerceProduct, eCommercePrice, new BigDecimal(C20345U2.m131401a(d3, 0.0d)));
    }

    public ECommerceCartItem(@NonNull ECommerceProduct eCommerceProduct, @NonNull ECommercePrice eCommercePrice, long j3) {
        this(eCommerceProduct, eCommercePrice, C20345U2.m131407a(j3));
    }

    public ECommerceCartItem(@NonNull ECommerceProduct eCommerceProduct, @NonNull ECommercePrice eCommercePrice, @NonNull BigDecimal bigDecimal) {
        this.f144705a = eCommerceProduct;
        this.f144706b = bigDecimal;
        this.f144707c = eCommercePrice;
    }

    @NonNull
    public ECommerceProduct getProduct() {
        return this.f144705a;
    }

    @NonNull
    public BigDecimal getQuantity() {
        return this.f144706b;
    }

    @Nullable
    public ECommerceReferrer getReferrer() {
        return this.f144708d;
    }

    @NonNull
    public ECommercePrice getRevenue() {
        return this.f144707c;
    }

    @NonNull
    public ECommerceCartItem setReferrer(@Nullable ECommerceReferrer eCommerceReferrer) {
        this.f144708d = eCommerceReferrer;
        return this;
    }

    public String toString() {
        return "ECommerceCartItem{product=" + this.f144705a + ", quantity=" + this.f144706b + ", revenue=" + this.f144707c + ", referrer=" + this.f144708d + '}';
    }
}
