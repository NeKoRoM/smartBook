package com.yandex.metrica.impl.p356ob;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.VisibleForTesting;
import com.yandex.metrica.ecommerce.ECommerceCartItem;
import java.math.BigDecimal;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.Ab */
/* JADX INFO: loaded from: classes13.dex */
public class C19855Ab {

    /* JADX INFO: renamed from: a */
    @NonNull
    public final C19955Eb f144799a;

    /* JADX INFO: renamed from: b */
    @NonNull
    public final BigDecimal f144800b;

    /* JADX INFO: renamed from: c */
    @NonNull
    public final C19930Db f144801c;

    /* JADX INFO: renamed from: d */
    @Nullable
    public final C20005Gb f144802d;

    public C19855Ab(@NonNull ECommerceCartItem eCommerceCartItem) {
        this(new C19955Eb(eCommerceCartItem.getProduct()), eCommerceCartItem.getQuantity(), new C19930Db(eCommerceCartItem.getRevenue()), eCommerceCartItem.getReferrer() == null ? null : new C20005Gb(eCommerceCartItem.getReferrer()));
    }

    @VisibleForTesting
    public C19855Ab(@NonNull C19955Eb c19955Eb, @NonNull BigDecimal bigDecimal, @NonNull C19930Db c19930Db, @Nullable C20005Gb c20005Gb) {
        this.f144799a = c19955Eb;
        this.f144800b = bigDecimal;
        this.f144801c = c19930Db;
        this.f144802d = c20005Gb;
    }

    @NonNull
    public String toString() {
        return "CartItemWrapper{product=" + this.f144799a + ", quantity=" + this.f144800b + ", revenue=" + this.f144801c + ", referrer=" + this.f144802d + '}';
    }
}
