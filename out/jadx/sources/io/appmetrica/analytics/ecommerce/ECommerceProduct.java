package io.appmetrica.analytics.ecommerce;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes14.dex */
public class ECommerceProduct {

    /* JADX INFO: renamed from: a */
    private final String f162883a;

    /* JADX INFO: renamed from: b */
    private String f162884b;

    /* JADX INFO: renamed from: c */
    private List f162885c;

    /* JADX INFO: renamed from: d */
    private Map f162886d;

    /* JADX INFO: renamed from: e */
    private ECommercePrice f162887e;

    /* JADX INFO: renamed from: f */
    private ECommercePrice f162888f;

    /* JADX INFO: renamed from: g */
    private List f162889g;

    public ECommerceProduct(@NonNull String str) {
        this.f162883a = str;
    }

    @Nullable
    public ECommercePrice getActualPrice() {
        return this.f162887e;
    }

    @Nullable
    public List<String> getCategoriesPath() {
        return this.f162885c;
    }

    @Nullable
    public String getName() {
        return this.f162884b;
    }

    @Nullable
    public ECommercePrice getOriginalPrice() {
        return this.f162888f;
    }

    @Nullable
    public Map<String, String> getPayload() {
        return this.f162886d;
    }

    @Nullable
    public List<String> getPromocodes() {
        return this.f162889g;
    }

    @NonNull
    public String getSku() {
        return this.f162883a;
    }

    @NonNull
    public ECommerceProduct setActualPrice(@Nullable ECommercePrice eCommercePrice) {
        this.f162887e = eCommercePrice;
        return this;
    }

    @NonNull
    public ECommerceProduct setCategoriesPath(@Nullable List<String> list) {
        this.f162885c = list;
        return this;
    }

    @NonNull
    public ECommerceProduct setName(@Nullable String str) {
        this.f162884b = str;
        return this;
    }

    @NonNull
    public ECommerceProduct setOriginalPrice(@Nullable ECommercePrice eCommercePrice) {
        this.f162888f = eCommercePrice;
        return this;
    }

    @NonNull
    public ECommerceProduct setPayload(@Nullable Map<String, String> map) {
        this.f162886d = map;
        return this;
    }

    @NonNull
    public ECommerceProduct setPromocodes(@Nullable List<String> list) {
        this.f162889g = list;
        return this;
    }

    public String toString() {
        return "ECommerceProduct{sku='" + this.f162883a + "', name='" + this.f162884b + "', categoriesPath=" + this.f162885c + ", payload=" + this.f162886d + ", actualPrice=" + this.f162887e + ", originalPrice=" + this.f162888f + ", promocodes=" + this.f162889g + '}';
    }
}
