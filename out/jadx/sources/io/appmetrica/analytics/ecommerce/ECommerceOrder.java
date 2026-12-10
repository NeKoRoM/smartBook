package io.appmetrica.analytics.ecommerce;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes6.dex */
public class ECommerceOrder {

    /* JADX INFO: renamed from: a */
    private final String f162878a;

    /* JADX INFO: renamed from: b */
    private final List f162879b;

    /* JADX INFO: renamed from: c */
    private Map f162880c;

    public ECommerceOrder(@NonNull String str, @NonNull List<ECommerceCartItem> list) {
        this.f162878a = str;
        this.f162879b = list;
    }

    @NonNull
    public List<ECommerceCartItem> getCartItems() {
        return this.f162879b;
    }

    @NonNull
    public String getIdentifier() {
        return this.f162878a;
    }

    @Nullable
    public Map<String, String> getPayload() {
        return this.f162880c;
    }

    public ECommerceOrder setPayload(@Nullable Map<String, String> map) {
        this.f162880c = map;
        return this;
    }

    public String toString() {
        return "ECommerceOrder{identifier='" + this.f162878a + "', cartItems=" + this.f162879b + ", payload=" + this.f162880c + '}';
    }
}
