package com.yandex.metrica.ecommerce;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes4.dex */
public class ECommerceOrder {

    /* JADX INFO: renamed from: a */
    private final String f144710a;

    /* JADX INFO: renamed from: b */
    private final List f144711b;

    /* JADX INFO: renamed from: c */
    private Map f144712c;

    public ECommerceOrder(@NonNull String str, @NonNull List<ECommerceCartItem> list) {
        this.f144710a = str;
        this.f144711b = list;
    }

    @NonNull
    public List<ECommerceCartItem> getCartItems() {
        return this.f144711b;
    }

    @NonNull
    public String getIdentifier() {
        return this.f144710a;
    }

    @Nullable
    public Map<String, String> getPayload() {
        return this.f144712c;
    }

    public ECommerceOrder setPayload(@Nullable Map<String, String> map) {
        this.f144712c = map;
        return this;
    }

    public String toString() {
        return "ECommerceOrder{identifier='" + this.f144710a + "', cartItems=" + this.f144711b + ", payload=" + this.f144712c + '}';
    }
}
