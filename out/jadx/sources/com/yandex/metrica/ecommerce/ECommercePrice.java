package com.yandex.metrica.ecommerce;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import java.util.List;

/* JADX INFO: loaded from: classes6.dex */
public class ECommercePrice {

    /* JADX INFO: renamed from: a */
    private final ECommerceAmount f144713a;

    /* JADX INFO: renamed from: b */
    private List f144714b;

    public ECommercePrice(@NonNull ECommerceAmount eCommerceAmount) {
        this.f144713a = eCommerceAmount;
    }

    @NonNull
    public ECommerceAmount getFiat() {
        return this.f144713a;
    }

    @Nullable
    public List<ECommerceAmount> getInternalComponents() {
        return this.f144714b;
    }

    public ECommercePrice setInternalComponents(@Nullable List<ECommerceAmount> list) {
        this.f144714b = list;
        return this;
    }

    public String toString() {
        return "ECommercePrice{fiat=" + this.f144713a + ", internalComponents=" + this.f144714b + '}';
    }
}
