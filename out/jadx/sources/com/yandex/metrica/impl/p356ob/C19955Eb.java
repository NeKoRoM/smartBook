package com.yandex.metrica.impl.p356ob;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.VisibleForTesting;
import com.yandex.metrica.ecommerce.ECommerceProduct;
import java.util.Collection;
import java.util.List;
import java.util.Map;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.Eb */
/* JADX INFO: loaded from: classes7.dex */
public class C19955Eb {

    /* JADX INFO: renamed from: a */
    @NonNull
    public final String f145062a;

    /* JADX INFO: renamed from: b */
    @Nullable
    public final String f145063b;

    /* JADX INFO: renamed from: c */
    @Nullable
    public final List<String> f145064c;

    /* JADX INFO: renamed from: d */
    @Nullable
    public final Map<String, String> f145065d;

    /* JADX INFO: renamed from: e */
    @Nullable
    public final C19930Db f145066e;

    /* JADX INFO: renamed from: f */
    @Nullable
    public final C19930Db f145067f;

    /* JADX INFO: renamed from: g */
    @Nullable
    public final List<String> f145068g;

    public C19955Eb(@NonNull ECommerceProduct eCommerceProduct) {
        this(eCommerceProduct.getSku(), eCommerceProduct.getName(), C20345U2.m131408a((Collection) eCommerceProduct.getCategoriesPath()), C20345U2.m131425c(eCommerceProduct.getPayload()), eCommerceProduct.getActualPrice() == null ? null : new C19930Db(eCommerceProduct.getActualPrice()), eCommerceProduct.getOriginalPrice() == null ? null : new C19930Db(eCommerceProduct.getOriginalPrice()), C20345U2.m131408a((Collection) eCommerceProduct.getPromocodes()));
    }

    @VisibleForTesting
    public C19955Eb(@NonNull String str, @Nullable String str2, @Nullable List<String> list, @Nullable Map<String, String> map, @Nullable C19930Db c19930Db, @Nullable C19930Db c19930Db2, @Nullable List<String> list2) {
        this.f145062a = str;
        this.f145063b = str2;
        this.f145064c = list;
        this.f145065d = map;
        this.f145066e = c19930Db;
        this.f145067f = c19930Db2;
        this.f145068g = list2;
    }

    public String toString() {
        return "ProductWrapper{sku='" + this.f145062a + "', name='" + this.f145063b + "', categoriesPath=" + this.f145064c + ", payload=" + this.f145065d + ", actualPrice=" + this.f145066e + ", originalPrice=" + this.f145067f + ", promocodes=" + this.f145068g + '}';
    }
}
