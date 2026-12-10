package io.appmetrica.analytics.ecommerce;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import java.util.List;

/* JADX INFO: loaded from: classes8.dex */
public class ECommercePrice {

    /* JADX INFO: renamed from: a */
    private final ECommerceAmount f162881a;

    /* JADX INFO: renamed from: b */
    private List f162882b;

    public ECommercePrice(@NonNull ECommerceAmount eCommerceAmount) {
        this.f162881a = eCommerceAmount;
    }

    @NonNull
    public ECommerceAmount getFiat() {
        return this.f162881a;
    }

    @Nullable
    public List<ECommerceAmount> getInternalComponents() {
        return this.f162882b;
    }

    public ECommercePrice setInternalComponents(@Nullable List<ECommerceAmount> list) {
        this.f162882b = list;
        return this;
    }

    public String toString() {
        return "ECommercePrice{fiat=" + this.f162881a + ", internalComponents=" + this.f162882b + '}';
    }
}
